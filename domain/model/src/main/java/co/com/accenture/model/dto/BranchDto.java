package co.com.accenture.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BranchDto {
    private String id;
    private String name;
    private List<ProductDto> productDtos = new ArrayList<>();


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BranchDto branchDto)) return false;
        return Objects.equals(id, branchDto.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
