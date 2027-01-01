package com.pramod.user_api.repositories;

import com.pramod.user_api.entities.Addresses;
import org.springframework.data.repository.CrudRepository;

public interface AddressRepository extends CrudRepository<Addresses,Long> {
}
