package quarkus.microservice.exceptions.mappers;

import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import quarkus.microservice.dtos.BaseResponse;

@Provider
public class NotFoundExceptionMapper implements ExceptionMapper<NotFoundException> {

    @Override
    public Response toResponse(NotFoundException e) {
        BaseResponse<String> response = BaseResponse.<String>builder()
                .data("Not found")
                .message(e.getMessage())
                .success(false)
                .build();

        return Response.status(404)
                .entity(response)
                .build();
    }
}
