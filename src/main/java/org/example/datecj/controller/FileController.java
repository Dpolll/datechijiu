package org.example.datecj.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
public class FileController {

    @Value("${my.upload.dir}")
    private String uploadPath;

    private static final List<String> uploadedNames = new CopyOnWriteArrayList<>();
    // 用于缓存已上传图片的文件名

    @PostMapping("/upload123")
    public String upload(@RequestParam("file") MultipartFile file) throws IOException {
        // 1 设置路径和文件名
        Path dir = Paths.get(uploadPath);
        Files.createDirectories(dir); // 如果目录存在不会抛出异常

        String newFileName = UUID.randomUUID() + ".jpg";
        Path targetPath = dir.resolve(newFileName); //相当于拼接字符串 例如 D:\abc + 123.png = D:\abc\123.png

        // 2
        file.transferTo(targetPath);
        uploadedNames.add(newFileName); // 将图片名临时保存到一个列表
        return newFileName;
    }


    @GetMapping("/uploaded-names")
    public List<String> uploadedNames() {
        return uploadedNames;
    }
}
