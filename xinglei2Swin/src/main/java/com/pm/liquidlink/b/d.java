package com.pm.liquidlink.b;

import com.alipay.sdk.sys.a;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Map.Entry;

public class d {
    public static String a(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, EncryptUtil.CHARSET));
        StringBuilder stringBuilder = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                stringBuilder.append(readLine);
            } else {
                bufferedReader.close();
                return stringBuilder.toString();
            }
        }
    }

    public static String a(Map map) {
        String str = "";
        if (map == null) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = EncryptUtil.CHARSET;
            stringBuilder.append(URLEncoder.encode(str2, str3));
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode(entry.getValue() == null ? str : (String) entry.getValue(), str3));
            stringBuilder.append(a.b);
        }
        String stringBuilder2 = stringBuilder.toString();
        if (stringBuilder2.length() > 0) {
            stringBuilder2 = stringBuilder2.substring(0, stringBuilder2.length() - 1);
        }
        return stringBuilder2;
    }
}
