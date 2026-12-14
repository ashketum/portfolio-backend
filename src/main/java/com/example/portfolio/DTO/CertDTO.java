package com.example.portfolio.DTO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class CertDTO {

    private Long certId;

    private String certName;
    private Long displayOrder;

    private MultipartFile certThumbnail;

    private MultipartFile certPdf;

    public CertDTO(Long certId, String certName, Long displayOrder) {
        this.certId = certId;
        this.certName = certName;
        this.displayOrder = displayOrder;
    }

    public CertDTO(Long certId, String certName, Long displayOrder, MultipartFile certPdf) {
        this.certId = certId;
        this.certName = certName;
        this.displayOrder = displayOrder;
        this.certPdf = certPdf;
    }
}
