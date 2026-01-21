package com.leads.clientregistrationopenarchitecture.repository;

import com.leads.clientregistrationopenarchitecture.dto.response.ClientResponse;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Types;

@Repository
public class ClientRepository {

    private final JdbcTemplate jdbcTemplate;

    public ClientRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public ClientResponse createClient(String clientName, String recordUserId) {

        return jdbcTemplate.execute((ConnectionCallback<ClientResponse>) connection -> {

            CallableStatement cs = connection.prepareCall(
                    "{ call pkg_mreg_client_rafi.create_client(?, ?, ?, ?, ?) }"
            );

            // IN parameters
            cs.setString(1, clientName);
            cs.setString(2, recordUserId);

            // OUT parameters
            cs.registerOutParameter(3, Types.NUMERIC);   // p_client_id
            cs.registerOutParameter(4, Types.VARCHAR);   // p_status
            cs.registerOutParameter(5, Types.VARCHAR);   // p_message

            // Execute procedure
            cs.execute();

            // Get OUT parameter values
            Long clientId = cs.getLong(3);
            String status = cs.getString(4);
            String message = cs.getString(5);

            return new ClientResponse(clientId, message);
        });
    }
}



