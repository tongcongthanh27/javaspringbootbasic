package org.example.springboot.repository;

import org.example.springboot.entity.ProductOfferings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductOfferingRepo extends JpaRepository<ProductOfferings, Long> {
    List<ProductOfferings> findByName(String name);

    List<ProductOfferings> findByNameAndPrice(String name, Long price);

//    tuc la viet cau lenh sql ung voi tung csdl o phia duoi be dung
//    @Query(value = "select * from product_offerings\n" +
//            "where id in (select product_offerings_id from product_offering_detail where product_detail_id=1)" , nativeQuery = true)
    @Query("select po from ProductOfferings po \n" +
    "where po.id in (select pod.productOfferings.id from ProductOfferingDetail pod where pod.productDetail.id=1)")
    List<ProductOfferings> findByDetailId(Long id);

//    @Query(value = "select * from product_offerings order by id limit :pageSize offset :offsetValue",nativeQuery = true)
//    List<ProductOfferings> getAllByPage(Integer pageSize, Integer offsetValue);
}
