package co.tinode.tinodesdk.model;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.C4767a;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.StringTokenizer;

/* loaded from: classes2.dex */
public class AuthScheme implements Serializable {
    public static final String LOGIN_BASIC = "basic";
    public static final String LOGIN_RESET = "reset";
    public static final String LOGIN_TOKEN = "token";
    public String scheme;
    public String secret;

    public AuthScheme() {
    }

    public AuthScheme(String str, String str2) {
        this.scheme = str;
        this.secret = str2;
    }

    public String toString() {
        return this.scheme + C16737c.f52579I + this.secret;
    }

    public static AuthScheme parse(String str) {
        if (str == null) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, C16737c.f52579I);
        if (stringTokenizer.countTokens() == 2) {
            String nextToken = stringTokenizer.nextToken();
            if (nextToken.contentEquals(LOGIN_BASIC) || nextToken.contentEquals("token")) {
                return new AuthScheme(nextToken, stringTokenizer.nextToken());
            }
            return null;
        }
        throw new IllegalArgumentException();
    }

    public static String encodeBasicToken(String str, String str2) {
        try {
            if (!str.contains(C16737c.f52579I)) {
                if (str2 == null) {
                    str2 = "";
                }
                Base64Variant a = C4767a.m54792a();
                return a.encode((str + C16737c.f52579I + str2).getBytes("UTF-8"));
            }
            throw new IllegalArgumentException("illegal character ':' in user name '" + str + "'");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static String encodeResetSecret(String str, String str2, String str3) {
        if (str == null || str2 == null || str3 == null) {
            throw new IllegalArgumentException("illegal 'null' parameter");
        } else if (str.contains(C16737c.f52579I) || str2.contains(C16737c.f52579I) || str3.contains(C16737c.f52579I)) {
            throw new IllegalArgumentException("illegal character ':' in parameter");
        } else {
            try {
                Base64Variant a = C4767a.m54792a();
                return a.encode((str + C16737c.f52579I + str2 + C16737c.f52579I + str3).getBytes("UTF-8"));
            } catch (UnsupportedEncodingException unused) {
                return null;
            }
        }
    }

    public static String[] decodeBasicToken(String str) {
        String str2;
        int indexOf;
        String[] strArr = null;
        try {
            str2 = new String(C4767a.m54792a().decode(str), "UTF-8");
            indexOf = str2.indexOf(58);
        } catch (UnsupportedEncodingException unused) {
        }
        if (indexOf <= 0) {
            return null;
        }
        strArr = new String[2];
        strArr[0] = str2.substring(0, indexOf);
        strArr[1] = indexOf == str2.length() - 1 ? "" : str2.substring(indexOf + 1, str2.length() - 1);
        return strArr;
    }

    public static AuthScheme basicInstance(String str, String str2) {
        return new AuthScheme(LOGIN_BASIC, encodeBasicToken(str, str2));
    }

    public static AuthScheme tokenInstance(String str) {
        return new AuthScheme("token", str);
    }
}
