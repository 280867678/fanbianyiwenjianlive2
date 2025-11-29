package com.huawei.hms.p329g;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;

/* renamed from: com.huawei.hms.g.ae */
/* loaded from: classes.dex */
public class C3331ae {

    /* renamed from: a */
    private static final String[] f15797a = {"e2f856b9f9a4fd4cb2795aeaf83268e4bff189aaec05d691ffde76e075b82648", "173cf86fe9894a0f70dadd09d4fd88c380836099d4939f8c3754361bdc16a32b", "b368b110e3b565fe97c91f786e11bc48754cc8e4e6f21d8a94a68ac6ad67aaaf", "db48223fd9e143f7e133c57f5d08a4e38549ce3ebd921fe3b4003c26e5e35bed", "4bdecdf772491e35c4e8b48f88aee22bae1311984f2e1da4dfad0b78ee7f5163", "3081a0adab3018d57165e6dd24074bdbac640f6dbe21a9e24d3474a87ebf38b8", "db53fcdc9ab71e9bdd4eab257fe1aba7989ad2b24fbe3a85dfef72ea1dd6bae2", "d80f18e8081b624cc64985f87f70118f1702985d2e10dbc985ee7be334fd3c7d", "5fed96c85bd58c58aadbd465c172a4c9a794d8eb2f86cbc7bcee6caf4c7a2c5f", "07ff9b7aeeff969173c45b285fe0fecdbaae244576ff7a2796a36f1c0c11adb4", "92974c6802419e4d18b5ec536cbfa167b8e8eff09ec4c8510a5b95750b1e0c82", "403f14ad2f0e5eb3c4f3a0bcd5c1592cc4492662ad53191c92905255d4990656", "4230baa077b401374d0fc012375047e79ea0790d58d095ef18d97d95470c738d"};

    /* renamed from: a */
    private static String m8709a(String str, int i) {
        if (TextUtils.isEmpty(str) || i <= 0) {
            C3385g.m8415b("UriUtil", "url is null");
            return str;
        }
        String[] split = str.split("\\.");
        if (split.length < i) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(split[split.length - i]);
        for (int i2 = 1; i2 < i; i2++) {
            stringBuffer.append(".");
            stringBuffer.append(split[(split.length - i) + i2]);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static boolean m8710a(String str) {
        if (C3348at.f15832a.booleanValue()) {
            return true;
        }
        for (String str2 : f15797a) {
            if (m8708a(str, str2, 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m8708a(String str, String str2, int i) {
        String b = m8707b(str);
        if (TextUtils.isEmpty(b) || TextUtils.isEmpty(str2)) {
            C3385g.m8411d("UriUtil", "url or whitelistHash is null");
            return false;
        }
        String a = m8709a(b, i);
        if (TextUtils.isEmpty(a)) {
            C3385g.m8411d("UriUtil", "get urlLastNStr is null");
            return false;
        } else if (str2.equals(C3355az.m8605a().m8603a(b))) {
            return true;
        } else {
            if (str2.equals(C3355az.m8605a().m8603a(a))) {
                try {
                    String substring = b.substring(0, b.length() - a.length());
                    if (!substring.endsWith(".")) {
                        return false;
                    }
                    return substring.matches("^[A-Za-z0-9.-]+$");
                } catch (IndexOutOfBoundsException e) {
                    C3385g.m8411d("UriUtil", "IndexOutOfBoundsException" + e.getMessage());
                } catch (Exception e2) {
                    C3385g.m8411d("UriUtil", "Exception : " + e2.getMessage());
                    return false;
                }
            }
            return false;
        }
    }

    @TargetApi(9)
    /* renamed from: b */
    public static String m8707b(String str) {
        if (TextUtils.isEmpty(str)) {
            C3385g.m8415b("UriUtil", "url is null");
            return str;
        }
        try {
            if (URLUtil.isNetworkUrl(str) && !str.toLowerCase(Locale.US).startsWith("http:")) {
                return new URI(str).getHost();
            }
            C3385g.m8411d("UriUtil", "url don't starts with https");
            return null;
        } catch (URISyntaxException e) {
            C3385g.m8411d("UriUtil", "getHostByURI error : " + e.getMessage());
            return null;
        }
    }
}
