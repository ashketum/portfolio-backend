package com.example.portfolio.DTO;


import com.example.portfolio.Model.enums.ProjectType;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDTO {

    private Long id;
    private ProjectType projectType;

    private String title;

    private String description;

    private String repoLink;
    private String liveLink;

    private MultipartFile thumbnail;
    private String apkDownloadLink;
}
