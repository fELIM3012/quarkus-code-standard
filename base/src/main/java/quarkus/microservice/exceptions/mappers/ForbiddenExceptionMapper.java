package quarkus.microservice.exceptions.mappers;

import io.quarkus.security.ForbiddenException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import quarkus.microservice.dtos.BaseResponse;

@Provider
public class ForbiddenExceptionMapper implements ExceptionMapper<ForbiddenException> {
    @Override
    public Response toResponse(ForbiddenException e) {
        BaseResponse<String> response = BaseResponse.<String>builder()
                .data("Authorization required")
                .message("you don't have any permission for this path")
                .success(false)
                .build();

        return Response.status(403)
                .entity(response)
                .build();
    }
}
