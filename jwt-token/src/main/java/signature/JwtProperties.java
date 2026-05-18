package signature;

// 通过配置文件自定义JWT相关属性
// @ConditionalOnProperty(prefix = "jwt", name = "enabled")
// @ConfigurationProperties(prefix = "jwt", ignoreUnknownFields = false)
public class JwtProperties {

    private String enabled;
    private Long validityPeriodInSeconds;
    private String signatureAlgorithm;
    private String keyStoreType;
    private String keyStoreLocation;
    private String keyStorePassword;
    private String keyStoreDefaultKey;
    private String keyStorePrivatePasswordsKey;
    private String keyStorePrivatePasswordsValue;

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }

    public Long getValidityPeriodInSeconds() {
        return validityPeriodInSeconds;
    }

    public void setValidityPeriodInSeconds(Long validityPeriodInSeconds) {
        this.validityPeriodInSeconds = validityPeriodInSeconds;
    }

    public String getSignatureAlgorithm() {
        return signatureAlgorithm;
    }

    public void setSignatureAlgorithm(String signatureAlgorithm) {
        this.signatureAlgorithm = signatureAlgorithm;
    }

    public String getKeyStoreType() {
        return keyStoreType;
    }

    public void setKeyStoreType(String keyStoreType) {
        this.keyStoreType = keyStoreType;
    }

    public String getKeyStoreLocation() {
        return keyStoreLocation;
    }

    public void setKeyStoreLocation(String keyStoreLocation) {
        this.keyStoreLocation = keyStoreLocation;
    }

    public String getKeyStorePassword() {
        return keyStorePassword;
    }

    public void setKeyStorePassword(String keyStorePassword) {
        this.keyStorePassword = keyStorePassword;
    }

    public String getKeyStoreDefaultKey() {
        return keyStoreDefaultKey;
    }

    public void setKeyStoreDefaultKey(String keyStoreDefaultKey) {
        this.keyStoreDefaultKey = keyStoreDefaultKey;
    }

    public String getKeyStorePrivatePasswordsKey() {
        return keyStorePrivatePasswordsKey;
    }

    public void setKeyStorePrivatePasswordsKey(String keyStorePrivatePasswordsKey) {
        this.keyStorePrivatePasswordsKey = keyStorePrivatePasswordsKey;
    }

    public String getKeyStorePrivatePasswordsValue() {
        return keyStorePrivatePasswordsValue;
    }

    public void setKeyStorePrivatePasswordsValue(String keyStorePrivatePasswordsValue) {
        this.keyStorePrivatePasswordsValue = keyStorePrivatePasswordsValue;
    }
}

