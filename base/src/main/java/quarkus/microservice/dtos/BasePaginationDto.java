package quarkus.microservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class BasePaginationDto<T> {
    private List<T> data;
    private Integer page;
    private Integer size;
    private Long totalItems;
    private Integer totalPages;
}
