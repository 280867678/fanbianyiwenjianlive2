package org.fourthline.cling.model;

import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;

public class ServerClientTokens {
    public static final String UNKNOWN_PLACEHOLDER = "UNKNOWN";
    private int majorVersion = 1;
    private int minorVersion = 0;
    private String osName;
    private String osVersion;
    private String productName;
    private String productVersion;

    public ServerClientTokens() {
        String str = "";
        String str2 = "[^a-zA-Z0-9\\.\\-_]";
        this.osName = System.getProperty("os.name").replaceAll(str2, str);
        this.osVersion = System.getProperty("os.version").replaceAll(str2, str);
        this.productName = UserConstants.PRODUCT_TOKEN_NAME;
        this.productVersion = UserConstants.PRODUCT_TOKEN_VERSION;
    }

    public ServerClientTokens(int i, int i2) {
        String str = "";
        String str2 = "[^a-zA-Z0-9\\.\\-_]";
        this.osName = System.getProperty("os.name").replaceAll(str2, str);
        this.osVersion = System.getProperty("os.version").replaceAll(str2, str);
        this.productName = UserConstants.PRODUCT_TOKEN_NAME;
        this.productVersion = UserConstants.PRODUCT_TOKEN_VERSION;
        this.majorVersion = i;
        this.minorVersion = i2;
    }

    public ServerClientTokens(String str, String str2) {
        String str3 = "";
        String str4 = "[^a-zA-Z0-9\\.\\-_]";
        this.osName = System.getProperty("os.name").replaceAll(str4, str3);
        this.osVersion = System.getProperty("os.version").replaceAll(str4, str3);
        this.productName = UserConstants.PRODUCT_TOKEN_NAME;
        this.productVersion = UserConstants.PRODUCT_TOKEN_VERSION;
        this.productName = str;
        this.productVersion = str2;
    }

    public ServerClientTokens(int i, int i2, String str, String str2, String str3, String str4) {
        String str5 = "";
        String str6 = "[^a-zA-Z0-9\\.\\-_]";
        this.osName = System.getProperty("os.name").replaceAll(str6, str5);
        this.osVersion = System.getProperty("os.version").replaceAll(str6, str5);
        this.productName = UserConstants.PRODUCT_TOKEN_NAME;
        this.productVersion = UserConstants.PRODUCT_TOKEN_VERSION;
        this.majorVersion = i;
        this.minorVersion = i2;
        this.osName = str;
        this.osVersion = str2;
        this.productName = str3;
        this.productVersion = str4;
    }

    public int getMajorVersion() {
        return this.majorVersion;
    }

    public void setMajorVersion(int i) {
        this.majorVersion = i;
    }

    public int getMinorVersion() {
        return this.minorVersion;
    }

    public void setMinorVersion(int i) {
        this.minorVersion = i;
    }

    public String getOsName() {
        return this.osName;
    }

    public void setOsName(String str) {
        this.osName = str;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public String getProductName() {
        return this.productName;
    }

    public void setProductName(String str) {
        this.productName = str;
    }

    public String getProductVersion() {
        return this.productVersion;
    }

    public void setProductVersion(String str) {
        this.productVersion = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getOsName());
        String str = "/";
        stringBuilder.append(str);
        stringBuilder.append(getOsVersion());
        stringBuilder.append(" UPnP/");
        stringBuilder.append(getMajorVersion());
        stringBuilder.append(".");
        stringBuilder.append(getMinorVersion());
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(getProductName());
        stringBuilder.append(str);
        stringBuilder.append(getProductVersion());
        return stringBuilder.toString();
    }

    public String getHttpToken() {
        StringBuilder stringBuilder = new StringBuilder(256);
        stringBuilder.append(this.osName.indexOf(32) != -1 ? this.osName.replace(' ', '_') : this.osName);
        stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
        stringBuilder.append(this.osVersion.indexOf(32) != -1 ? this.osVersion.replace(' ', '_') : this.osVersion);
        stringBuilder.append(" UPnP/");
        stringBuilder.append(this.majorVersion);
        stringBuilder.append('.');
        stringBuilder.append(this.minorVersion);
        stringBuilder.append(' ');
        stringBuilder.append(this.productName.indexOf(32) != -1 ? this.productName.replace(' ', '_') : this.productName);
        stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
        stringBuilder.append(this.productVersion.indexOf(32) != -1 ? this.productVersion.replace(' ', '_') : this.productVersion);
        return stringBuilder.toString();
    }

    public String getOsToken() {
        StringBuilder stringBuilder = new StringBuilder();
        String osName = getOsName();
        String str = "_";
        String str2 = ConstantUtils.PLACEHOLDER_STR_ONE;
        stringBuilder.append(osName.replaceAll(str2, str));
        stringBuilder.append("/");
        stringBuilder.append(getOsVersion().replaceAll(str2, str));
        return stringBuilder.toString();
    }

    public String getProductToken() {
        StringBuilder stringBuilder = new StringBuilder();
        String productName = getProductName();
        String str = "_";
        String str2 = ConstantUtils.PLACEHOLDER_STR_ONE;
        stringBuilder.append(productName.replaceAll(str2, str));
        stringBuilder.append("/");
        stringBuilder.append(getProductVersion().replaceAll(str2, str));
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (ServerClientTokens.class == obj.getClass()) {
                ServerClientTokens serverClientTokens = (ServerClientTokens) obj;
                return this.majorVersion == serverClientTokens.majorVersion && this.minorVersion == serverClientTokens.minorVersion && this.osName.equals(serverClientTokens.osName) && this.osVersion.equals(serverClientTokens.osVersion) && this.productName.equals(serverClientTokens.productName) && this.productVersion.equals(serverClientTokens.productVersion) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.majorVersion * 31) + this.minorVersion) * 31) + this.osName.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.productName.hashCode()) * 31) + this.productVersion.hashCode();
    }
}
