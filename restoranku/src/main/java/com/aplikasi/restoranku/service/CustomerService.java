package com.aplikasi.restoranku.service;
import com.aplikasi.restoranku.dto.request.CustomerRequestDTO;
import com.aplikasi.restoranku.dto.response.CustomerResponseDTO;
import com.aplikasi.restoranku.model.Customer;
import com.aplikasi.restoranku.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponseDTO createCustomer(CustomerRequestDTO dto) {
        Customer customer = Customer.builder()
                .fullName(dto.getFullName())
                .phone(dto.getPhone())
                .build();
        Customer saved = customerRepository.save(customer);

        return CustomerResponseDTO.builder()
                .id(saved.getId())
                .fullName(saved.getFullName())
                .phone(saved.getPhone())
                .build();

    }
}
