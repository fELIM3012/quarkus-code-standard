package quarkus.microservice.exceptions.mappers;

import jakarta.ws.rs.NotAuthorizedException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import quarkus.microservice.dtos.BaseResponse;

@Provider
public class NotAuthorizedExceptionMapper implements ExceptionMapper<NotAuthorizedException> {

    @Override
    public Response toResponse(NotAuthorizedException e) {
        BaseResponse<String> response = BaseResponse.<String>builder()
                .data("access denied")
                .message("there is a missing token")
                .success(false)
                .build();

        return Response.status(401)
                .entity(response)
                .build();
    }
}
