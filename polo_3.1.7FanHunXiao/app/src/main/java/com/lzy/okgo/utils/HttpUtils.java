package com.lzy.okgo.utils;

import android.text.TextUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpParams;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.util.List;
import java.util.Map;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: classes.dex */
public class HttpUtils {
    public static Request.Builder appendHeaders(Request.Builder builder, HttpHeaders httpHeaders) {
        if (httpHeaders.headersMap.isEmpty()) {
            return builder;
        }
        Headers.Builder builder2 = new Headers.Builder();
        try {
            for (Map.Entry<String, String> entry : httpHeaders.headersMap.entrySet()) {
                builder2.add(entry.getKey(), entry.getValue());
            }
        } catch (Exception e) {
            OkLogger.printStackTrace(e);
        }
        builder.headers(builder2.build());
        return builder;
    }

    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032 A[Catch: UnsupportedEncodingException -> 0x0077, TryCatch #0 {UnsupportedEncodingException -> 0x0077, blocks: (B:2:0x0000, B:6:0x0014, B:9:0x001b, B:10:0x0021, B:11:0x0024, B:12:0x002c, B:14:0x0032, B:15:0x0042, B:17:0x0048, B:18:0x0069), top: B:23:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String createUrlFromParams(java.lang.String r6, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r7) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: UnsupportedEncodingException -> 0x0077
            r0.<init>()     // Catch: UnsupportedEncodingException -> 0x0077
            r0.append(r6)     // Catch: UnsupportedEncodingException -> 0x0077
            r1 = 38
            int r1 = r6.indexOf(r1)     // Catch: UnsupportedEncodingException -> 0x0077
            java.lang.String r2 = "&"
            if (r1 > 0) goto L_0x0021
            r1 = 63
            int r1 = r6.indexOf(r1)     // Catch: UnsupportedEncodingException -> 0x0077
            if (r1 <= 0) goto L_0x001b
            goto L_0x0021
        L_0x001b:
            java.lang.String r1 = "?"
            r0.append(r1)     // Catch: UnsupportedEncodingException -> 0x0077
            goto L_0x0024
        L_0x0021:
            r0.append(r2)     // Catch: UnsupportedEncodingException -> 0x0077
        L_0x0024:
            java.util.Set r7 = r7.entrySet()     // Catch: UnsupportedEncodingException -> 0x0077
            java.util.Iterator r7 = r7.iterator()     // Catch: UnsupportedEncodingException -> 0x0077
        L_0x002c:
            boolean r1 = r7.hasNext()     // Catch: UnsupportedEncodingException -> 0x0077
            if (r1 == 0) goto L_0x0069
            java.lang.Object r1 = r7.next()     // Catch: UnsupportedEncodingException -> 0x0077
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: UnsupportedEncodingException -> 0x0077
            java.lang.Object r3 = r1.getValue()     // Catch: UnsupportedEncodingException -> 0x0077
            java.util.List r3 = (java.util.List) r3     // Catch: UnsupportedEncodingException -> 0x0077
            java.util.Iterator r3 = r3.iterator()     // Catch: UnsupportedEncodingException -> 0x0077
        L_0x0042:
            boolean r4 = r3.hasNext()     // Catch: UnsupportedEncodingException -> 0x0077
            if (r4 == 0) goto L_0x002c
            java.lang.Object r4 = r3.next()     // Catch: UnsupportedEncodingException -> 0x0077
            java.lang.String r4 = (java.lang.String) r4     // Catch: UnsupportedEncodingException -> 0x0077
            java.lang.String r5 = "UTF-8"
            java.lang.String r4 = java.net.URLEncoder.encode(r4, r5)     // Catch: UnsupportedEncodingException -> 0x0077
            java.lang.Object r5 = r1.getKey()     // Catch: UnsupportedEncodingException -> 0x0077
            java.lang.String r5 = (java.lang.String) r5     // Catch: UnsupportedEncodingException -> 0x0077
            r0.append(r5)     // Catch: UnsupportedEncodingException -> 0x0077
            java.lang.String r5 = "="
            r0.append(r5)     // Catch: UnsupportedEncodingException -> 0x0077
            r0.append(r4)     // Catch: UnsupportedEncodingException -> 0x0077
            r0.append(r2)     // Catch: UnsupportedEncodingException -> 0x0077
            goto L_0x0042
        L_0x0069:
            int r7 = r0.length()     // Catch: UnsupportedEncodingException -> 0x0077
            int r7 = r7 + (-1)
            r0.deleteCharAt(r7)     // Catch: UnsupportedEncodingException -> 0x0077
            java.lang.String r6 = r0.toString()     // Catch: UnsupportedEncodingException -> 0x0077
            return r6
        L_0x0077:
            r7 = move-exception
            com.lzy.okgo.utils.OkLogger.printStackTrace(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzy.okgo.utils.HttpUtils.createUrlFromParams(java.lang.String, java.util.Map):java.lang.String");
    }

    public static boolean deleteFile(String str) {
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
        OkLogger.m18559e("deleteFile:" + delete + " path:" + str);
        return delete;
    }

    public static RequestBody generateMultipartRequestBody(HttpParams httpParams, boolean z) {
        if (!httpParams.fileParamsMap.isEmpty() || z) {
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            if (!httpParams.urlParamsMap.isEmpty()) {
                for (Map.Entry<String, List<String>> entry : httpParams.urlParamsMap.entrySet()) {
                    for (String str : entry.getValue()) {
                        type.addFormDataPart(entry.getKey(), str);
                    }
                }
            }
            for (Map.Entry<String, List<HttpParams.FileWrapper>> entry2 : httpParams.fileParamsMap.entrySet()) {
                for (HttpParams.FileWrapper fileWrapper : entry2.getValue()) {
                    type.addFormDataPart(entry2.getKey(), fileWrapper.fileName, RequestBody.create(fileWrapper.contentType, fileWrapper.file));
                }
            }
            return type.build();
        }
        FormBody.Builder builder = new FormBody.Builder();
        for (String str2 : httpParams.urlParamsMap.keySet()) {
            for (String str3 : httpParams.urlParamsMap.get(str2)) {
                builder.add(str2, str3);
            }
        }
        return builder.build();
    }

    public static String getHeaderFileName(Response response) {
        String header = response.header("Content-Disposition");
        if (header == null) {
            return null;
        }
        String replaceAll = header.replaceAll("\"", "");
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

    public static String getNetFileName(Response response, String str) {
        String headerFileName = getHeaderFileName(response);
        if (TextUtils.isEmpty(headerFileName)) {
            headerFileName = getUrlFileName(str);
        }
        if (TextUtils.isEmpty(headerFileName)) {
            headerFileName = "unknownfile_" + System.currentTimeMillis();
        }
        try {
            return URLDecoder.decode(headerFileName, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            OkLogger.printStackTrace(e);
            return headerFileName;
        }
    }

    public static String getUrlFileName(String str) {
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

    public static MediaType guessMimeType(String str) {
        String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(str.replace("#", ""));
        if (contentTypeFor == null) {
            return HttpParams.MEDIA_TYPE_STREAM;
        }
        return MediaType.parse(contentTypeFor);
    }

    public static void runOnUiThread(Runnable runnable) {
        OkGo.getInstance().getDelivery().post(runnable);
    }
}
