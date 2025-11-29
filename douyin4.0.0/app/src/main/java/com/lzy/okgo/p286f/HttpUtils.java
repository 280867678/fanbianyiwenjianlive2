package com.lzy.okgo.p286f;

import android.text.TextUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpParams;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.C7580u;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* renamed from: com.lzy.okgo.f.b */
/* loaded from: classes2.dex */
public class HttpUtils {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[Catch: UnsupportedEncodingException -> 0x0079, TryCatch #0 {UnsupportedEncodingException -> 0x0079, blocks: (B:2:0x0000, B:4:0x0010, B:7:0x0019, B:8:0x001f, B:9:0x0024, B:10:0x002c, B:12:0x0032, B:13:0x0042, B:15:0x0048, B:16:0x006b), top: B:21:0x0000 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m12618a(java.lang.String r5, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r6) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: UnsupportedEncodingException -> 0x0079
            r0.<init>()     // Catch: UnsupportedEncodingException -> 0x0079
            r0.append(r5)     // Catch: UnsupportedEncodingException -> 0x0079
            r1 = 38
            int r1 = r5.indexOf(r1)     // Catch: UnsupportedEncodingException -> 0x0079
            if (r1 > 0) goto L_0x001f
            r1 = 63
            int r1 = r5.indexOf(r1)     // Catch: UnsupportedEncodingException -> 0x0079
            if (r1 <= 0) goto L_0x0019
            goto L_0x001f
        L_0x0019:
            java.lang.String r1 = "?"
            r0.append(r1)     // Catch: UnsupportedEncodingException -> 0x0079
            goto L_0x0024
        L_0x001f:
            java.lang.String r1 = "&"
            r0.append(r1)     // Catch: UnsupportedEncodingException -> 0x0079
        L_0x0024:
            java.util.Set r6 = r6.entrySet()     // Catch: UnsupportedEncodingException -> 0x0079
            java.util.Iterator r6 = r6.iterator()     // Catch: UnsupportedEncodingException -> 0x0079
        L_0x002c:
            boolean r1 = r6.hasNext()     // Catch: UnsupportedEncodingException -> 0x0079
            if (r1 == 0) goto L_0x006b
            java.lang.Object r1 = r6.next()     // Catch: UnsupportedEncodingException -> 0x0079
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: UnsupportedEncodingException -> 0x0079
            java.lang.Object r2 = r1.getValue()     // Catch: UnsupportedEncodingException -> 0x0079
            java.util.List r2 = (java.util.List) r2     // Catch: UnsupportedEncodingException -> 0x0079
            java.util.Iterator r2 = r2.iterator()     // Catch: UnsupportedEncodingException -> 0x0079
        L_0x0042:
            boolean r3 = r2.hasNext()     // Catch: UnsupportedEncodingException -> 0x0079
            if (r3 == 0) goto L_0x002c
            java.lang.Object r3 = r2.next()     // Catch: UnsupportedEncodingException -> 0x0079
            java.lang.String r3 = (java.lang.String) r3     // Catch: UnsupportedEncodingException -> 0x0079
            java.lang.String r4 = "UTF-8"
            java.lang.String r3 = java.net.URLEncoder.encode(r3, r4)     // Catch: UnsupportedEncodingException -> 0x0079
            java.lang.Object r4 = r1.getKey()     // Catch: UnsupportedEncodingException -> 0x0079
            java.lang.String r4 = (java.lang.String) r4     // Catch: UnsupportedEncodingException -> 0x0079
            r0.append(r4)     // Catch: UnsupportedEncodingException -> 0x0079
            java.lang.String r4 = "="
            r0.append(r4)     // Catch: UnsupportedEncodingException -> 0x0079
            r0.append(r3)     // Catch: UnsupportedEncodingException -> 0x0079
            java.lang.String r3 = "&"
            r0.append(r3)     // Catch: UnsupportedEncodingException -> 0x0079
            goto L_0x0042
        L_0x006b:
            int r6 = r0.length()     // Catch: UnsupportedEncodingException -> 0x0079
            int r6 = r6 + (-1)
            r0.deleteCharAt(r6)     // Catch: UnsupportedEncodingException -> 0x0079
            java.lang.String r5 = r0.toString()     // Catch: UnsupportedEncodingException -> 0x0079
            return r5
        L_0x0079:
            r6 = move-exception
            com.lzy.okgo.p286f.OkLogger.m12547a(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzy.okgo.p286f.HttpUtils.m12618a(java.lang.String, java.util.Map):java.lang.String");
    }

    /* renamed from: a */
    public static C7478ab.C7479a m12617a(C7478ab.C7479a aVar, HttpHeaders httpHeaders) {
        if (httpHeaders.headersMap.isEmpty()) {
            return aVar;
        }
        C7580u.C7581a aVar2 = new C7580u.C7581a();
        try {
            for (Map.Entry<String, String> entry : httpHeaders.headersMap.entrySet()) {
                aVar2.m1048a(entry.getKey(), entry.getValue());
            }
        } catch (Exception e) {
            OkLogger.m12547a(e);
        }
        aVar.m1872a(aVar2.m1050a());
        return aVar;
    }

    /* renamed from: a */
    public static RequestBody m12622a(HttpParams httpParams, boolean z) {
        if (!httpParams.fileParamsMap.isEmpty() || z) {
            MultipartBody.C7584a a = new MultipartBody.C7584a().m920a(MultipartBody.f37351e);
            if (!httpParams.urlParamsMap.isEmpty()) {
                for (Map.Entry<String, List<String>> entry : httpParams.urlParamsMap.entrySet()) {
                    for (String str : entry.getValue()) {
                        a.m924a(entry.getKey(), str);
                    }
                }
            }
            for (Map.Entry<String, List<HttpParams.FileWrapper>> entry2 : httpParams.fileParamsMap.entrySet()) {
                for (HttpParams.FileWrapper fileWrapper : entry2.getValue()) {
                    a.m923a(entry2.getKey(), m12613c(fileWrapper.fileName), RequestBody.m1862a(fileWrapper.contentType, fileWrapper.file));
                }
            }
            return a.m925a();
        }
        FormBody.C7579a aVar = new FormBody.C7579a();
        for (String str2 : httpParams.urlParamsMap.keySet()) {
            for (String str3 : httpParams.urlParamsMap.get(str2)) {
                aVar.m1074b(str2, str3);
            }
        }
        return aVar.m1076a();
    }

    /* renamed from: c */
    private static String m12613c(String str) {
        if (str == null) {
            return "null";
        }
        String replace = str.replace("\n", "");
        int length = replace.length();
        for (int i = 0; i < length; i++) {
            char charAt = replace.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                try {
                    return URLEncoder.encode(replace, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        }
        return replace;
    }

    /* renamed from: a */
    public static String m12615a(C7483ad adVar, String str) {
        String a = m12616a(adVar);
        if (TextUtils.isEmpty(a)) {
            a = m12612d(str);
        }
        if (TextUtils.isEmpty(a)) {
            a = "unknownfile_" + System.currentTimeMillis();
        }
        try {
            return URLDecoder.decode(a, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            OkLogger.m12547a(e);
            return a;
        }
    }

    /* renamed from: a */
    private static String m12616a(C7483ad adVar) {
        String b = adVar.m1852b(HttpHeaders.HEAD_KEY_CONTENT_DISPOSITION);
        if (b == null) {
            return null;
        }
        String replaceAll = b.replaceAll("\"", "");
        int indexOf = replaceAll.indexOf("filename=");
        if (indexOf != -1) {
            return replaceAll.substring(indexOf + 9, replaceAll.length());
        }
        int indexOf2 = replaceAll.indexOf("filename*=");
        if (indexOf2 == -1) {
            return null;
        }
        String substring = replaceAll.substring(indexOf2 + 10, replaceAll.length());
        return substring.startsWith("UTF-8''") ? substring.substring(7, substring.length()) : substring;
    }

    /* renamed from: d */
    private static String m12612d(String str) {
        int indexOf;
        String[] split = str.split("/");
        for (String str2 : split) {
            if (str2.contains("?") && (indexOf = str2.indexOf("?")) != -1) {
                return str2.substring(0, indexOf);
            }
        }
        if (split.length > 0) {
            return split[split.length - 1];
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m12619a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (!file.isFile()) {
            return false;
        }
        boolean delete = file.delete();
        OkLogger.m12539e("deleteFile:" + delete + " path:" + str);
        return delete;
    }

    /* renamed from: b */
    public static MediaType m12614b(String str) {
        String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(str.replace("#", ""));
        if (contentTypeFor == null) {
            return HttpParams.MEDIA_TYPE_STREAM;
        }
        return MediaType.m937b(contentTypeFor);
    }

    /* renamed from: a */
    public static <T> T m12621a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: a */
    public static void m12620a(Runnable runnable) {
        OkGo.m12789a().m12775c().post(runnable);
    }
}
