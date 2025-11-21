package co.com.accenture.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FranchiseDto {
    private String id;
    private String name;
    private List<BranchDto> branches = new ArrayList<>();
}
