package org.eclipse.jetty.util.security;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.cli.HelpFormatter;

public class Constraint implements Cloneable, Serializable {
    public static final String ANY_ROLE = "*";
    public static final int DC_CONFIDENTIAL = 2;
    public static final int DC_FORBIDDEN = 3;
    public static final int DC_INTEGRAL = 1;
    public static final int DC_NONE = 0;
    public static final int DC_UNSET = -1;
    public static final String NONE = "NONE";
    public static final String __BASIC_AUTH = "BASIC";
    public static final String __CERT_AUTH = "CLIENT_CERT";
    public static final String __CERT_AUTH2 = "CLIENT-CERT";
    public static final String __DIGEST_AUTH = "DIGEST";
    public static final String __FORM_AUTH = "FORM";
    public static final String __NEGOTIATE_AUTH = "NEGOTIATE";
    public static final String __SPNEGO_AUTH = "SPNEGO";
    private boolean _anyRole = false;
    private boolean _authenticate = false;
    private int _dataConstraint = -1;
    private String _name;
    private String[] _roles;

    public static boolean validateMethod(String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        str = str.trim();
        if (str.equals("FORM") || str.equals("BASIC") || str.equals("DIGEST") || str.equals("CLIENT_CERT") || str.equals(__CERT_AUTH2) || str.equals(__SPNEGO_AUTH) || str.equals(__NEGOTIATE_AUTH) != null) {
            z = true;
        }
        return z;
    }

    public Constraint(String str, String str2) {
        setName(str);
        setRoles(new String[]{str2});
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void setName(String str) {
        this._name = str;
    }

    public void setRoles(String[] strArr) {
        this._roles = strArr;
        this._anyRole = false;
        if (strArr != null) {
            int length = strArr.length;
            while (true) {
                boolean z = this._anyRole;
                if (!z) {
                    int i = length - 1;
                    if (length > 0) {
                        this._anyRole = "*".equals(strArr[i]) | z;
                        length = i;
                    } else {
                        return;
                    }
                }
                return;
            }
        }
    }

    public boolean isAnyRole() {
        return this._anyRole;
    }

    public String[] getRoles() {
        return this._roles;
    }

    public boolean hasRole(String str) {
        if (this._anyRole) {
            return true;
        }
        String[] strArr = this._roles;
        if (strArr != null) {
            int length = strArr.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    break;
                } else if (str.equals(this._roles[i])) {
                    return true;
                } else {
                    length = i;
                }
            }
        }
        return null;
    }

    public void setAuthenticate(boolean z) {
        this._authenticate = z;
    }

    public boolean getAuthenticate() {
        return this._authenticate;
    }

    public boolean isForbidden() {
        if (this._authenticate && !this._anyRole) {
            String[] strArr = this._roles;
            if (strArr == null || strArr.length == 0) {
                return true;
            }
        }
        return false;
    }

    public void setDataConstraint(int i) {
        if (i < 0 || i > 2) {
            throw new IllegalArgumentException("Constraint out of range");
        }
        this._dataConstraint = i;
    }

    public int getDataConstraint() {
        return this._dataConstraint;
    }

    public boolean hasDataConstraint() {
        return this._dataConstraint >= 0;
    }

    public String toString() {
        String str;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SC{");
        stringBuilder.append(this._name);
        String str2 = ",";
        stringBuilder.append(str2);
        if (this._anyRole) {
            str = "*";
        } else {
            String[] strArr = this._roles;
            str = strArr == null ? HelpFormatter.DEFAULT_OPT_PREFIX : Arrays.asList(strArr).toString();
        }
        stringBuilder.append(str);
        stringBuilder.append(str2);
        int i = this._dataConstraint;
        str2 = i == -1 ? "DC_UNSET}" : i == 0 ? "NONE}" : i == 1 ? "INTEGRAL}" : "CONFIDENTIAL}";
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }
}
