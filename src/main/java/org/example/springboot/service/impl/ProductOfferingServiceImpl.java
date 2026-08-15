package org.example.springboot.service.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.example.springboot.common.Status;
import org.example.springboot.dto.request.ProductOfferingCreateResquest;
import org.example.springboot.entity.ProductOfferings;
import org.example.springboot.repository.ProductOfferingRepo;
import org.example.springboot.service.ProductOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductOfferingServiceImpl implements ProductOfferingService {

    private final EntityManager entityManager;
    private final ProductOfferingRepo productOfferingRepo;

    @Override
    public ProductOfferings getById(Long id) {
        Optional<ProductOfferings> product = productOfferingRepo.findById(id);
        if (product.isEmpty()){
            throw new RuntimeException("Khong tim thay product theo id");
        } else {
            return product.get();
        }

    }

    @Override
    public Page<ProductOfferings> getAll(Integer pageSize, Integer pageNumber) {
//        return productOfferingRepo.getAllByPage(pageSize, pageSize * (pageNumber - 1));
        Pageable pageable = PageRequest.of(pageNumber-1, pageSize, Sort.by("price").descending());
        Page<ProductOfferings> productOfferingsPage = productOfferingRepo.findAll(pageable);
        return productOfferingsPage;
    }

    @Override
    public List<ProductOfferings> getByName(String name) {
        return productOfferingRepo.findByName(name);
    }

    @Override
    public List<ProductOfferings> getByNameAndPrice(String name, Long price) {
        return productOfferingRepo.findByNameAndPrice(name, price);
    }

    @Override
    @Transactional
    public ProductOfferings createProducts(ProductOfferingCreateResquest resquest) {
        ProductOfferings productOfferings = new ProductOfferings();
        productOfferings.setPrice(resquest.getPrice());
        productOfferings.setName(resquest.getName());
        productOfferings.setColor(resquest.getColor());
        productOfferings.setStatus(Status.ACTIVE);
        return productOfferingRepo.save(productOfferings);
    }

    @Override
    @Transactional
    public ProductOfferings updateProduct(ProductOfferings productOfferings, Long id) {
        ProductOfferings productOfferings1 = productOfferingRepo.findById(id).get();

        productOfferings1.setColor(productOfferings.getColor());
        productOfferings1.setName(productOfferings.getName());
        productOfferings1.setPrice(productOfferings.getPrice());
        productOfferings1.setStatus(productOfferings.getStatus());

        return productOfferingRepo.save(productOfferings1);
    }

    @Override
    @Transactional
    public List<ProductOfferings> filter(String name, Long minPrice, Long maxPrice, String color, String status) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<ProductOfferings> query = criteriaBuilder.createQuery(ProductOfferings.class);

        Root<ProductOfferings> root =query.from(ProductOfferings.class);

        List<Predicate> predicates = new ArrayList<>();

        if(name != null && !name.isEmpty()){
            Predicate predicate = criteriaBuilder.like(root.get("name"), "%" + name + "%");
            predicates.add(predicate);
        }
        if(color != null && !color.isEmpty()){
            Predicate predicate = criteriaBuilder.like(root.get("color"), "%" + color + "%");
            predicates.add(predicate);
        }

        if (minPrice != null){
            Predicate predicate = criteriaBuilder.greaterThanOrEqualTo(root.get("price"), minPrice);
            predicates.add(predicate);
        }
        if (maxPrice != null){
            Predicate predicate = criteriaBuilder.lessThanOrEqualTo(root.get("price"), maxPrice);
            predicates.add(predicate);
        }

        if(status != null && !status.isEmpty()){
            Predicate predicate = criteriaBuilder.equal(root.get("status"), status);
            predicates.add(predicate);
        }

        query.where(predicates.toArray(new Predicate[0]));

        return entityManager.createQuery(query).getResultList();
    }
}
