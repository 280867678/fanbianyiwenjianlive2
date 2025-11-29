package com.p054pm.liquidlink.p056b;

import com.alipay.sdk.sys.C1031a;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.Map;

/* renamed from: com.pm.liquidlink.b.d */
/* loaded from: classes8.dex */
public class C3574d {
    /* renamed from: a */
    public static String m1266a(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, EncryptUtil.CHARSET));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb.append(readLine);
            } else {
                bufferedReader.close();
                return sb.toString();
            }
        }
    }

    /* renamed from: a */
    public static String m1265a(Map map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            sb.append(URLEncoder.encode((String) entry.getKey(), EncryptUtil.CHARSET));
            sb.append("=");
            sb.append(URLEncoder.encode(entry.getValue() == null ? "" : (String) entry.getValue(), EncryptUtil.CHARSET));
            sb.append(C1031a.f565b);
        }
        String sb2 = sb.toString();
        return sb2.length() > 0 ? sb2.substring(0, sb2.length() - 1) : sb2;
    }
}
