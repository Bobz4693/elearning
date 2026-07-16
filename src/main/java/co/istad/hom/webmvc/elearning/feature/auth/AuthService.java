package co.istad.hom.webmvc.elearning.feature.auth;


import co.istad.hom.webmvc.elearning.feature.auth.dto.RegisterRequest;
import co.istad.hom.webmvc.elearning.feature.auth.dto.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest registerRequest);

}