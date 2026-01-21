package com.leads.clientregistrationopenarchitecture.repository;

import com.leads.clientregistrationopenarchitecture.dto.response.LookupResponse;
import com.leads.clientregistrationopenarchitecture.exception.DatabaseException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

@Repository
public class LookupRepository {

    private final JdbcTemplate jdbcTemplate;

    public LookupRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public List<LookupResponse> getCountries() {
        try {
            return jdbcTemplate.execute((CallableStatementCreator) connection -> {
                CallableStatement cs = connection.prepareCall(
                        "{call pkg_lookup_rafi1.get_countries(?)}"
                );
                cs.registerOutParameter(1, Types.REF_CURSOR);
                return cs;
            }, (CallableStatementCallback<List<LookupResponse>>) cs -> {
                cs.execute();
                ResultSet rs = (ResultSet) cs.getObject(1);
                List<LookupResponse> countries = new ArrayList<>();

                while (rs.next()) {
                    Long id = rs.getLong(1);
                    String name = rs.getString(2);
                    countries.add(new LookupResponse(id, name));
                }

                rs.close();
                return countries;
            });
        } catch (Exception e) {
            throw new DatabaseException("Failed to fetch countries: " + e.getMessage(), e);
        }
    }


    public List<LookupResponse> getDivisions(Long countryId) {
        try {
            return jdbcTemplate.execute((CallableStatementCreator) connection -> {
                CallableStatement cs = connection.prepareCall(
                        "{call pkg_lookup_rafi1.get_divisions(?, ?)}"
                );
                cs.setLong(1, countryId);
                cs.registerOutParameter(2, Types.REF_CURSOR);
                return cs;
            }, (CallableStatementCallback<List<LookupResponse>>) cs -> {
                cs.execute();
                ResultSet rs = (ResultSet) cs.getObject(2);
                List<LookupResponse> divisions = new ArrayList<>();

                while (rs.next()) {
                    Long id = rs.getLong(1);
                    String name = rs.getString(2);
                    divisions.add(new LookupResponse(id, name));
                }

                rs.close();
                return divisions;
            });
        } catch (Exception e) {
            throw new DatabaseException("Failed to fetch divisions for country ID " + countryId + ": " + e.getMessage(), e);
        }
    }


    public List<LookupResponse> getDistricts(Long divisionId) {
        try {
            return jdbcTemplate.execute((CallableStatementCreator) connection -> {
                CallableStatement cs = connection.prepareCall(
                        "{call pkg_lookup_rafi1.get_districts(?, ?)}"
                );
                cs.setLong(1, divisionId);
                cs.registerOutParameter(2, Types.REF_CURSOR);
                return cs;
            }, (CallableStatementCallback<List<LookupResponse>>) cs -> {
                cs.execute();
                ResultSet rs = (ResultSet) cs.getObject(2);
                List<LookupResponse> districts = new ArrayList<>();

                while (rs.next()) {
                    Long id = rs.getLong(1);
                    String name = rs.getString(2);
                    districts.add(new LookupResponse(id, name));
                }

                rs.close();
                return districts;
            });
        } catch (Exception e) {
            throw new DatabaseException("Failed to fetch districts for division ID " + divisionId + ": " + e.getMessage(), e);
        }
    }


    public List<LookupResponse> getThanas(Long districtId) {
        try {
            return jdbcTemplate.execute((CallableStatementCreator) connection -> {
                CallableStatement cs = connection.prepareCall(
                        "{call pkg_lookup_rafi1.get_thanas(?, ?)}"
                );
                cs.setLong(1, districtId);
                cs.registerOutParameter(2, Types.REF_CURSOR);
                return cs;
            }, (CallableStatementCallback<List<LookupResponse>>) cs -> {
                cs.execute();
                ResultSet rs = (ResultSet) cs.getObject(2);
                List<LookupResponse> thanas = new ArrayList<>();

                while (rs.next()) {
                    Long id = rs.getLong(1);
                    String name = rs.getString(2);
                    thanas.add(new LookupResponse(id, name));
                }

                rs.close();
                return thanas;
            });
        } catch (Exception e) {
            throw new DatabaseException("Failed to fetch thanas for district ID " + districtId + ": " + e.getMessage(), e);
        }
    }


    public List<LookupResponse> getAddressTypes() {
        try {
            return jdbcTemplate.execute((CallableStatementCreator) connection -> {
                CallableStatement cs = connection.prepareCall(
                        "{call pkg_lookup_rafi1.get_address_types(?)}"
                );
                cs.registerOutParameter(1, Types.REF_CURSOR);
                return cs;
            }, (CallableStatementCallback<List<LookupResponse>>) cs -> {
                cs.execute();
                ResultSet rs = (ResultSet) cs.getObject(1);
                List<LookupResponse> addressTypes = new ArrayList<>();

                while (rs.next()) {
                    // Use column index instead of column name to avoid ORA-17006
                    Long id = rs.getLong(1);      // First column
                    String name = rs.getString(2); // Second column
                    addressTypes.add(new LookupResponse(id, name));
                }

                rs.close();
                return addressTypes;
            });
        } catch (Exception e) {
            throw new DatabaseException("Failed to fetch address types: " + e.getMessage(), e);
        }
    }


    private List<LookupResponse> parseLookupResults(ResultSet rs) throws Exception {
        List<LookupResponse> results = new ArrayList<>();
        while (rs.next()) {
            String combined = rs.getString(1);
            String[] parts = combined.split("-", 2);
            if (parts.length == 2) {
                Long id = Long.parseLong(parts[0].trim());
                String name = parts[1].trim();
                results.add(new LookupResponse(id, name));
            }
        }
        rs.close();
        return results;
    }
}