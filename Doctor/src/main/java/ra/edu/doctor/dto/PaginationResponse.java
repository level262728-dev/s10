package ra.edu.doctor.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaginationResponse<T> {
    private List<T> data;
    private int totalPage;
    private long totalElement;
    private int currentPage;
}