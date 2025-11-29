package com.tencent.cos.xml.utils;

import com.tencent.cos.xml.exception.CosXmlClientException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes.dex */
public class URLEncodeUtils {
    public static String cosPathEncode(String str) throws CosXmlClientException {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String[] split = str.split("/");
        for (int i = 0; i < split.length - 1; i++) {
            try {
                sb.append(URLEncoder.encode(split[i], "utf-8"));
                sb.append("/");
            } catch (UnsupportedEncodingException e) {
                throw new CosXmlClientException(e);
            }
        }
        if (!str.endsWith("/")) {
            sb.append(URLEncoder.encode(split[split.length - 1], "utf-8"));
        } else {
            sb.append(URLEncoder.encode(split[split.length - 1], "utf-8"));
            sb.append("/");
        }
        return sb.toString();
    }
}
