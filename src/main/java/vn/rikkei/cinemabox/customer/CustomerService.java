package vn.rikkei.cinemabox.customer;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.rikkei.cinemabox.common.BadRequestException;
import vn.rikkei.cinemabox.common.ConflictException;
import vn.rikkei.cinemabox.common.PageResponse;
import vn.rikkei.cinemabox.common.ResourceNotFoundException;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) { this.repository = repository; }

    public CustomerResponse create(CreateCustomerRequest request) {
        if (repository.existsByEmailIgnoreCase(request.email().trim())) {
            throw new ConflictException("Email đã tồn tại: " + request.email().trim());
        }
        Customer customer = new Customer();
        customer.setFullName(request.fullName().trim());
        customer.setEmail(request.email().trim());
        customer.setPhone(request.phone() == null || request.phone().isBlank() ? null : request.phone().trim());
        customer.setMemberLevel(request.memberLevel() == null || request.memberLevel().isBlank()
                ? "STANDARD" : request.memberLevel());
        return CustomerResponse.from(repository.save(customer));
    }

    @Transactional(readOnly = true)
    public CustomerResponse getById(Long id) {
        return CustomerResponse.from(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng id=" + id)));
    }

    @Transactional(readOnly = true)
    public PageResponse<CustomerResponse> list(int page, int size, String memberLevel) {
        if (page < 0) throw new BadRequestException("page không được âm");
        if (size < 1 || size > 25) throw new BadRequestException("size phải từ 1 đến 25");
        if (memberLevel != null && !memberLevel.equals("STANDARD") && !memberLevel.equals("GOLD")) {
            throw new BadRequestException("memberLevel chỉ nhận STANDARD hoặc GOLD");
        }
        PageRequest pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        var result = (memberLevel == null)
                ? repository.findAll(pageable)
                : repository.findByMemberLevel(memberLevel, pageable);
        return new PageResponse<>(result.getContent().stream().map(CustomerResponse::from).toList(),
                result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages());
    }
}