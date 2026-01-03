package com.ra.service;

import com.ra.model.dto.requestDto.ProductRequestDto;
import com.ra.model.dto.responseDto.DataResponse;
import com.ra.model.entity.Product;
import com.ra.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.function.EntityResponse;

import java.util.NoSuchElementException;

@Slf4j
@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CloudinaryService cloudinaryService;
    public ResponseEntity<DataResponse<?>> addProduct(ProductRequestDto productRequestDto) {
        Product product=convertToEntity(productRequestDto);
          productRepository.save(product);
      return ResponseEntity.status(HttpStatus.CREATED).body(DataResponse.builder()
                      .data(product)
                      .message("Image can not null or empty")
                      .status(HttpStatus.CREATED.value())
              .build());
  }


    public ResponseEntity<DataResponse<?>> update(ProductRequestDto productRequestDto, long id) {
     Product OldProduct=findById(id);
     if (OldProduct==null){
         log.error("Product not found");
         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(DataResponse.builder()
                 .message("Product Not Found")
                 .status(HttpStatus.NOT_FOUND.value())
                 .build());
     }
     Product updateProduct=convertToEntity(productRequestDto);
     updateProduct.setId(id);
     if (productRequestDto.getImage()==null || productRequestDto.getImage().isEmpty()){
         updateProduct.setImage(OldProduct.getImage());
     }
         productRepository.save(updateProduct);
     log.info("Product successfully updated");
         return ResponseEntity.status(HttpStatus.OK).body(DataResponse.builder()
                         .status(HttpStatus.OK.value())
                 .message("Product successfully updated")
                 .data(updateProduct)
                 .build());
     }
public ResponseEntity<DataResponse<?>> deleteProduct(long id) {
        Product deleteProduct=findById(id);
        if (deleteProduct==null){
            log.error("Product Not Found");
             return ResponseEntity.status(HttpStatus.NOT_FOUND).body(DataResponse.builder()
                    .message("Product Not Found.Cannot delete")
                    .status(HttpStatus.NOT_FOUND.value())
                    .build());
        }
        productRepository.delete(deleteProduct);
        log.info("Product successfully deleted");
        return ResponseEntity.status(HttpStatus.OK).body(DataResponse.builder()
                .status(HttpStatus.OK.value())
                .message("Product successfully deleted")
                .build());
}
public ResponseEntity<DataResponse<Page<Product>>> findAllAndSearch(Pageable pageable,String search) {
        Page<Product> page=productRepository.findAllAndSearchName(search,pageable);
        return ResponseEntity.status(HttpStatus.OK).body(DataResponse.<Page<Product>>builder()
                        .status(HttpStatus.OK.value())
                .data(page)
                        .message("Products retrieved successfully")
                .build());
}
    public Product convertToEntity(ProductRequestDto productRequestDto){
        return Product.builder()
                .productName(productRequestDto.getProductName())
                .price(productRequestDto.getPrice())
                .stock(productRequestDto.getStock())
                .image(cloudinaryService.upload(productRequestDto.getImage()))
                .build();
    }
    public Product findById(long id){
        return productRepository.findById(id).orElseThrow(()->new NoSuchElementException("Product not found"));
    }
}
