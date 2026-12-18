package com.montpay.api.User;

import com.montpay.api.User.DTO.UserFilterDTO;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class UserSpecification {

    public static Specification<User> filter(UserFilterDTO userFilterDTO) {

        return ((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (userFilterDTO.id() != null) {
                predicates.add(
                        criteriaBuilder.equal(root.get("id"), userFilterDTO.id())
                );
            }

            if (userFilterDTO.name() != null) {
                predicates.add(
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("name")),
                                "%" + userFilterDTO.name().toLowerCase() + "%"
                        )
                );
            }

            if (userFilterDTO.username() != null) {
                predicates.add(
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("username")),
                                "%" + userFilterDTO.username().toLowerCase() + "%"
                        )
                );
            }

            if (userFilterDTO.type() != null) {
                predicates.add(
                        criteriaBuilder.equal(root.get("type"), userFilterDTO.type())
                );
            }

            if (userFilterDTO.cpf() != null) {
                predicates.add(
                        criteriaBuilder.equal(root.get("cpf"), userFilterDTO.cpf())
                );
            }

            if (userFilterDTO.email() != null) {
                predicates.add(
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("email")),
                                "%" + userFilterDTO.email().toLowerCase() + "%"
                        )
                );
            }

            if (userFilterDTO.birthdayDate() != null) {
                predicates.add(
                        criteriaBuilder.equal(root.get("birthdayDate"), userFilterDTO.birthdayDate())
                );
            }

            if (userFilterDTO.isActive() != null) {
                predicates.add(
                        criteriaBuilder.equal(root.get("isActive"), userFilterDTO.isActive())
                );
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));

        });

    }

}
