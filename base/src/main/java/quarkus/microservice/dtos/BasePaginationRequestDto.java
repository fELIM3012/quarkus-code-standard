package quarkus.microservice.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.QueryParam;
import lombok.Data;

@Data
public abstract class BasePaginationRequestDto {

    @QueryParam("keyword")
    private String keyword;

    @QueryParam("page")
    @DefaultValue("0")
    @Min(value = 0, message = "Page must be >= 0")
    private int page;

    @QueryParam("size")
    @DefaultValue("10")
    @Min(value = 1, message = "Size must be greater than 1")
    @Max(value = 100, message = "Size must be lesser than 100")
    private int size;

    @QueryParam("sortBy")
    @DefaultValue("updatedAt")
    private String sortBy;

    @QueryParam("sortOrder")
    @DefaultValue("desc")
    private String sortOrder;

    public int getFrom() {
        return page * size;
    }

}