package com.example.portfolio.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CertResponse {

    private Long certId;
    private String certName;
    private Long displayOrder;

    public CertResponse(Long certId, String certName) {
        this.certId = certId;
        this.certName = certName;
    }
}
