package com.ra.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.ra.exception.CustomException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public class CloudinaryService {
    @Autowired
    private Cloudinary cloudinary;
    public String upload(MultipartFile file) {
        if (file.isEmpty()) {
            throw new CustomException("file is empty");
        }
        try {//emptyMap sinh ra map rỗng để cloudinary tự động tạo key-value, muốn tự set thì dùng Asmap
            Map<String,Object> rs=cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
        return rs.get("secure_url").toString();
        } catch (Exception e) {
            throw new CustomException(e.getMessage());
        }

    }
}
