package io.fabric.sdk.android.services.network;

import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.TreeMap;

/* renamed from: io.fabric.sdk.android.services.network.h */
/* loaded from: classes.dex */
public final class C17696h {

    /* renamed from: a */
    public static final String f56151a = "UTF8";

    private C17696h() {
    }

    /* renamed from: a */
    public static TreeMap<String, String> m17478a(URI uri, boolean z) {
        return m17479a(uri.getRawQuery(), z);
    }

    /* renamed from: a */
    public static TreeMap<String, String> m17479a(String str, boolean z) {
        TreeMap<String, String> treeMap = new TreeMap<>();
        if (str == null) {
            return treeMap;
        }
        for (String str2 : str.split(C2773a.f5664b)) {
            String[] split = str2.split("=");
            if (split.length == 2) {
                if (z) {
                    treeMap.put(m17477b(split[0]), m17477b(split[1]));
                } else {
                    treeMap.put(split[0], split[1]);
                }
            } else if (!TextUtils.isEmpty(split[0])) {
                if (z) {
                    treeMap.put(m17477b(split[0]), "");
                } else {
                    treeMap.put(split[0], "");
                }
            }
        }
        return treeMap;
    }

    /* renamed from: a */
    public static String m17480a(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    /* renamed from: b */
    public static String m17477b(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    /* renamed from: c */
    public static String m17476c(String str) {
        int i;
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String a = m17480a(str);
        int length = a.length();
        int i2 = 0;
        while (i2 < length) {
            char charAt = a.charAt(i2);
            if (charAt == '*') {
                sb.append("%2A");
            } else if (charAt == '+') {
                sb.append("%20");
            } else if (charAt == '%' && (i = i2 + 2) < length && a.charAt(i2 + 1) == '7' && a.charAt(i) == 'E') {
                sb.append('~');
                i2 = i;
            } else {
                sb.append(charAt);
            }
            i2++;
        }
        return sb.toString();
    }
}
