package com.leads.clientregistrationopenarchitecture.repository;

import com.leads.clientregistrationopenarchitecture.dto.request.ClientDetailsRequest;
import com.leads.clientregistrationopenarchitecture.dto.response.ClientDetailsResponse;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.Types;

@Repository
public class ClientDetailsRepository {

    private final JdbcTemplate jdbcTemplate;

    public ClientDetailsRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public ClientDetailsResponse saveClientDetails(ClientDetailsRequest request, String recordUserId) {

        return jdbcTemplate.execute((ConnectionCallback<ClientDetailsResponse>) connection -> {

            CallableStatement cs = connection.prepareCall(
                    "{ call pkg_mreg_client_details_rafi.save_details(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) }"
            );


            cs.setLong(1, Long.parseLong(request.getClientId()));
            cs.setString(2, request.getFatherName());
            cs.setString(3, request.getMotherName());
            cs.setString(4, request.getGender());
            cs.setDate(5, Date.valueOf(request.getDateOfBirth()));
            cs.setString(6, request.getMaritalStatus());
            cs.setString(7, request.getSpouseName());
            cs.setString(8, request.getNidNumber());
            cs.setString(9, recordUserId);


            cs.registerOutParameter(10, Types.VARCHAR);
            cs.registerOutParameter(11, Types.VARCHAR);

            cs.execute();

            String status = cs.getString(10);
            String message = cs.getString(11);

            return new ClientDetailsResponse(
                    Long.parseLong(request.getClientId()),
                    message,
                    status
            );
        });
    }
}
