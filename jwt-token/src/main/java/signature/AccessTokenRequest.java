package signature;

import java.util.List;
import java.util.Map;

public class AccessTokenRequest {

    private String username;
    private String email;

    private List<String> sessionIndexes;
    private String bearer;
    private String password; // only for agent

    private String tenantUuId;
    private String tenantDomain;

    private Map<String, Object> details;
    private String roleCode;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getSessionIndexes() {
        return sessionIndexes;
    }

    public void setSessionIndexes(List<String> sessionIndexes) {
        this.sessionIndexes = sessionIndexes;
    }

    public String getBearer() {
        return bearer;
    }

    public void setBearer(String bearer) {
        this.bearer = bearer;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTenantUuId() {
        return tenantUuId;
    }

    public void setTenantUuId(String tenantUuId) {
        this.tenantUuId = tenantUuId;
    }

    public String getTenantDomain() {
        return tenantDomain;
    }

    public void setTenantDomain(String tenantDomain) {
        this.tenantDomain = tenantDomain;
    }

    public Map<String, Object> getDetails() {
        return details;
    }

    public void setDetails(Map<String, Object> details) {
        this.details = details;
    }

    public String getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }
}
