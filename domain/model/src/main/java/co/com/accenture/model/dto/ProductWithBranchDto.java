package co.com.accenture.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductWithBranchDto {
    private String branchId;
    private String branchName;
    private String productId;
    private String productName;
    private int stock;
}
