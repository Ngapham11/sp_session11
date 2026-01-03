package com.ra.controller;

import com.ra.model.dto.requestDto.ProductRequestDto;
import com.ra.model.dto.responseDto.DataResponse;
import com.ra.model.entity.Product;
import com.ra.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping
    public ResponseEntity<DataResponse<Page<Product>>> findAllAndSearch(
            @RequestParam(name = "page",defaultValue = "0")int page,
            @RequestParam(name = "size",defaultValue = "2")int size,
            @RequestParam(name = "search",required = false) String search){
       return productService.findAllAndSearch(PageRequest.of(page,size),search);
    }
    @PostMapping("/add")
    //nếu dùng MultipartFile thì phải dùng @ModelAttribute , nếu không image luôn luôn null
    public ResponseEntity<DataResponse<?>> addProduct(@Valid @ModelAttribute ProductRequestDto productRequestDto, BindingResult result){
       if (result.hasErrors()){
          Map<String, String> errors = new HashMap<>();
          result.getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
          return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(DataResponse.builder()
                          .message("Bad Request")
                          .status(HttpStatus.BAD_REQUEST.value())
                          .data(errors)
                  .build());
       }
       return  productService.addProduct(productRequestDto);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<DataResponse<?>> updateProduct(@Valid @ModelAttribute ProductRequestDto productRequestDto,@PathVariable long id) {
       return productService.update(productRequestDto, id);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<DataResponse<?>> deleteProduct(@PathVariable long id) {
        return productService.deleteProduct(id);
    }
}
/*Lỗi hôm nay gặp:
* 1-Lúc test trong postman bị truy cập sai URl
* 2-chưa set kích thước ảnh ở file resources-application.properties
* 3-khi dùng @ModelAttribute thì trong postman nhập qua Body->From-data
* */
