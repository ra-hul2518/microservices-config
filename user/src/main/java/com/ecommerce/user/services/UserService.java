package com.ecommerce.user.services;

import com.ecommerce.user.dto.AddressDTO;
import com.ecommerce.user.dto.UserRequest;
import com.ecommerce.user.dto.UserResponse;
import com.ecommerce.user.models.Address;
import com.ecommerce.user.models.User;
import com.ecommerce.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

//    Long idd= 1L;
//    private List<User>userList=new ArrayList<>();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> fetchAllUsers(){

        return userRepository.findAll().stream()
                .map(user->mapToUserResponse(user))
                .collect(Collectors.toList());

    }
    public void addUser(UserRequest userRequest){

    User user = new User();
    updateUserFromRequest(user,userRequest);
        userRepository.save(user);

    }

    private void updateUserFromRequest(User user, UserRequest userRequest) {

        if (userRequest.getFirstName() != null) {
            user.setFirstName(userRequest.getFirstName());
        }

        if (userRequest.getLastName() != null) {
            user.setLastName(userRequest.getLastName());
        }

        if (userRequest.getEmail() != null) {
            user.setEmail(userRequest.getEmail());
        }

        if (userRequest.getPhone() != null) {
            user.setPhone(userRequest.getPhone());
        }

        if (userRequest.getAddress() != null) {

            Address address = user.getAddress();

            if (address == null) {
                address = new Address();
            }

            if (userRequest.getAddress().getStreet() != null)
                address.setStreet(userRequest.getAddress().getStreet());

            if (userRequest.getAddress().getCity() != null)
                address.setCity(userRequest.getAddress().getCity());

            if (userRequest.getAddress().getState() != null)
                address.setState(userRequest.getAddress().getState());

            if (userRequest.getAddress().getCountry() != null)
                address.setCountry(userRequest.getAddress().getCountry());

            if (userRequest.getAddress().getZipcode() != null)
                address.setZipcode(userRequest.getAddress().getZipcode());

            user.setAddress(address);
        }
    }

    public Optional<UserResponse> fetchUserById(String id){
        return userRepository.findById(String.valueOf(id))
                .map(user->mapToUserResponse(user));
    }

    public boolean updateUser(UserRequest updatedUser, String id){
        return userRepository.findById(String.valueOf(id))
                .map(existingUser->{
                    updateUserFromRequest(existingUser,updatedUser);
                    userRepository.save(existingUser);
                    return true;
                })
                .orElse(false);
    }

    private UserResponse mapToUserResponse(User user){
        UserResponse response=new UserResponse();


        response.setId(String.valueOf(user.getId()));
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());

        if (user.getAddress() != null) {
            AddressDTO addressResponse = new AddressDTO();

            addressResponse.setStreet(user.getAddress().getStreet());
            addressResponse.setCity(user.getAddress().getCity());
            addressResponse.setState(user.getAddress().getState());
            addressResponse.setCountry(user.getAddress().getCountry());
            addressResponse.setZipcode(user.getAddress().getZipcode());

            response.setAddress(addressResponse);
        }

        return response;
    }
}
