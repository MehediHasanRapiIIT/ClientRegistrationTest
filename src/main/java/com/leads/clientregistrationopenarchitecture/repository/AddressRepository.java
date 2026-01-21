package com.leads.clientregistrationopenarchitecture.repository;

import com.leads.clientregistrationopenarchitecture.dto.request.AddressRequest;
import com.leads.clientregistrationopenarchitecture.dto.response.AddressResponse;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Types;

@Repository
public class AddressRepository {

    private final JdbcTemplate jdbcTemplate;

    public AddressRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public AddressResponse saveAddress(AddressRequest request, String recordUserId) {

        return jdbcTemplate.execute((ConnectionCallback<AddressResponse>) connection -> {

            CallableStatement cs = connection.prepareCall(
                    "{ call pkg_md_address_rafi.save_address(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) }"
            );


            cs.setLong(1, request.getClientId());
            cs.setLong(2, request.getAddressTypeId());
            cs.setString(3, request.getAddress());
            cs.setLong(4, request.getCountryId());
            cs.setLong(5, request.getDivisionId());
            cs.setLong(6, request.getDistrictId());
            cs.setLong(7, request.getThanaId());
            cs.setString(8, request.getCity());
            cs.setString(9, request.getZipCode());
            cs.setString(10, request.getMobileNumber());
            cs.setString(11, request.getEmail());
            cs.setString(12, recordUserId);


            cs.registerOutParameter(13, Types.VARCHAR);
            cs.registerOutParameter(14, Types.VARCHAR);

            cs.execute();

            return new AddressResponse(
                    cs.getString(13),
                    cs.getString(14)
            );
        });
    }
}

