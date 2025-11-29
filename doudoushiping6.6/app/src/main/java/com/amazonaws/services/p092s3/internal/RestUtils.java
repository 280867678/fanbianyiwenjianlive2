package com.amazonaws.services.p092s3.internal;

import com.alipay.sdk.p084f.AbstractC2772e;
import com.amazonaws.Request;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.model.ResponseHeaderOverrides;
import com.amazonaws.util.StringUtils;
import com.umeng.socialize.p418c.C16310c;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.text.C19749ac;

/* renamed from: com.amazonaws.services.s3.internal.RestUtils */
/* loaded from: classes2.dex */
public class RestUtils {

    /* renamed from: a */
    private static final List<String> f8420a = Arrays.asList("acl", "torrent", "logging", C16310c.f50908v, "policy", "requestPayment", "versioning", "versions", "versionId", TransferService.f7606c, "uploadId", "uploads", "partNumber", "website", "delete", "lifecycle", "tagging", "cors", "restore", "replication", "accelerate", "inventory", "analytics", "metrics", ResponseHeaderOverrides.f8773d, ResponseHeaderOverrides.f8774e, ResponseHeaderOverrides.f8775f, ResponseHeaderOverrides.f8771b, ResponseHeaderOverrides.f8770a, ResponseHeaderOverrides.f8772c);

    /* renamed from: a */
    public static <T> String m63284a(String str, String str2, Request<T> request, String str3) {
        return m63283a(str, str2, request, str3, null);
    }

    /* renamed from: a */
    public static <T> String m63283a(String str, String str2, Request<T> request, String str3, Collection<String> collection) {
        StringBuilder sb = new StringBuilder();
        sb.append(str + "\n");
        Map<String, String> b = request.mo66326b();
        TreeMap treeMap = new TreeMap();
        if (b != null && b.size() > 0) {
            for (Map.Entry<String, String> entry : b.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null) {
                    String d = StringUtils.m61888d(key);
                    if (AbstractC2772e.f5647d.equals(d) || "content-md5".equals(d) || "date".equals(d) || d.startsWith(Headers.f8290n)) {
                        treeMap.put(d, value);
                    }
                }
            }
        }
        if (treeMap.containsKey(Headers.f8292p)) {
            treeMap.put("date", "");
        }
        if (str3 != null) {
            treeMap.put("date", str3);
        }
        if (!treeMap.containsKey(AbstractC2772e.f5647d)) {
            treeMap.put(AbstractC2772e.f5647d, "");
        }
        if (!treeMap.containsKey("content-md5")) {
            treeMap.put("content-md5", "");
        }
        for (Map.Entry<String, String> entry2 : request.mo66320d().entrySet()) {
            if (entry2.getKey().startsWith(Headers.f8290n)) {
                treeMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        for (Map.Entry entry3 : treeMap.entrySet()) {
            String str4 = (String) entry3.getKey();
            String str5 = (String) entry3.getValue();
            if (str4.startsWith(Headers.f8290n)) {
                sb.append(str4);
                sb.append(':');
                if (str5 != null) {
                    sb.append(str5);
                }
            } else if (str5 != null) {
                sb.append(str5);
            }
            sb.append("\n");
        }
        sb.append(str2);
        String[] strArr = (String[]) request.mo66320d().keySet().toArray(new String[request.mo66320d().size()]);
        Arrays.sort(strArr);
        char c = '?';
        for (String str6 : strArr) {
            if (f8420a.contains(str6) || (collection != null && collection.contains(str6))) {
                if (sb.length() == 0) {
                    sb.append(c);
                }
                sb.append(str6);
                String str7 = request.mo66320d().get(str6);
                if (str7 != null) {
                    sb.append("=");
                    sb.append(str7);
                }
                c = C19749ac.f60353c;
            }
        }
        return sb.toString();
    }
}
