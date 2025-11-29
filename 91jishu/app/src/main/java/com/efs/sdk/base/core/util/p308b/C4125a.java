package com.efs.sdk.base.core.util.p308b;

import com.efs.sdk.base.core.util.C4124b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.http.IHttpUtil;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.util.b.a */
/* loaded from: classes.dex */
public final class C4125a implements IHttpUtil {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.efs.sdk.base.core.util.b.a$a */
    /* loaded from: classes.dex */
    public static class C4126a {

        /* renamed from: a */
        private static final C4125a f15300a = new C4125a((byte) 0);
    }

    private C4125a() {
    }

    /* synthetic */ C4125a(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4125a m12535a() {
        return C4126a.f15300a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: a */
    private static HttpResponse m12533a(String str, Map<String, String> map, File file, byte[] bArr) {
        FileInputStream fileInputStream;
        OutputStream outputStream;
        DataOutputStream dataOutputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3;
        String str2;
        FileInputStream fileInputStream4;
        HttpResponse httpResponse = new HttpResponse();
        ?? r4 = 0;
        r4 = null;
        r4 = null;
        r4 = null;
        ?? r42 = null;
        HttpURLConnection httpURLConnection = null;
        HttpURLConnection httpURLConnection2 = null;
        HttpURLConnection httpURLConnection3 = null;
        try {
            try {
                HttpURLConnection m12534a = m12534a(str, map);
                try {
                    m12534a.setRequestMethod("POST");
                    m12534a.setRequestProperty("Connection", "close");
                    m12534a.setRequestProperty("Content-Type", "multipart/form-data;boundary=----WebKitFormBoundaryP0Rfzlf32iRoMhmb");
                    outputStream = m12534a.getOutputStream();
                    try {
                        dataOutputStream = new DataOutputStream(outputStream);
                        try {
                            dataOutputStream.writeBytes("------WebKitFormBoundaryP0Rfzlf32iRoMhmb\r\n");
                            if (bArr == 0) {
                                if (file != null && file.exists()) {
                                    dataOutputStream.writeBytes("Content-Disposition: form-data;name=\"file\";filename=\"" + file.getName() + "\"\r\n");
                                    dataOutputStream.writeBytes("\r\n");
                                    fileInputStream4 = new FileInputStream(file);
                                    try {
                                        byte[] bArr2 = new byte[4096];
                                        while (true) {
                                            int read = fileInputStream4.read(bArr2);
                                            if (read == -1) {
                                                break;
                                            }
                                            dataOutputStream.write(bArr2, 0, read);
                                        }
                                        r42 = fileInputStream4;
                                    } catch (SocketTimeoutException e) {
                                        e = e;
                                        httpURLConnection = m12534a;
                                        fileInputStream3 = fileInputStream4;
                                        httpResponse.setHttpCode(-3);
                                        str2 = "post file '" + str + "' error";
                                        r4 = httpURLConnection;
                                        bArr = fileInputStream3;
                                        Log.m12574e("efs.util.http", str2, e);
                                        m12531b(r4);
                                        C4124b.m12546a(outputStream);
                                        C4124b.m12546a(dataOutputStream);
                                        C4124b.m12546a((Closeable) bArr);
                                        httpResponse.setReqUrl(str);
                                        return httpResponse;
                                    } catch (UnknownHostException e2) {
                                        e = e2;
                                        httpURLConnection2 = m12534a;
                                        fileInputStream2 = fileInputStream4;
                                        httpResponse.setHttpCode(-2);
                                        str2 = "post file '" + str + "' error， maybe network is disconnect";
                                        r4 = httpURLConnection2;
                                        bArr = fileInputStream2;
                                        Log.m12574e("efs.util.http", str2, e);
                                        m12531b(r4);
                                        C4124b.m12546a(outputStream);
                                        C4124b.m12546a(dataOutputStream);
                                        C4124b.m12546a((Closeable) bArr);
                                        httpResponse.setReqUrl(str);
                                        return httpResponse;
                                    } catch (Throwable th) {
                                        e = th;
                                        httpURLConnection3 = m12534a;
                                        fileInputStream = fileInputStream4;
                                        str2 = "post file '" + str + "' error";
                                        r4 = httpURLConnection3;
                                        bArr = fileInputStream;
                                        Log.m12574e("efs.util.http", str2, e);
                                        m12531b(r4);
                                        C4124b.m12546a(outputStream);
                                        C4124b.m12546a(dataOutputStream);
                                        C4124b.m12546a((Closeable) bArr);
                                        httpResponse.setReqUrl(str);
                                        return httpResponse;
                                    }
                                }
                                return httpResponse;
                            }
                            dataOutputStream.writeBytes("Content-Disposition: form-data;name=\"file\";filename=\"f\"\r\n");
                            dataOutputStream.writeBytes("\r\n");
                            dataOutputStream.write(bArr, 0, bArr.length);
                            dataOutputStream.writeBytes("\r\n");
                            dataOutputStream.writeBytes("------WebKitFormBoundaryP0Rfzlf32iRoMhmb--\r\n");
                            httpResponse = m12532a(m12534a);
                        } catch (SocketTimeoutException e3) {
                            e = e3;
                            fileInputStream4 = r42;
                        } catch (UnknownHostException e4) {
                            e = e4;
                            fileInputStream4 = r42;
                        } catch (Throwable th2) {
                            e = th2;
                            fileInputStream4 = r42;
                        }
                    } catch (SocketTimeoutException e5) {
                        e = e5;
                        fileInputStream4 = null;
                        dataOutputStream = null;
                    } catch (UnknownHostException e6) {
                        e = e6;
                        fileInputStream4 = null;
                        dataOutputStream = null;
                    } catch (Throwable th3) {
                        e = th3;
                        fileInputStream4 = null;
                        dataOutputStream = null;
                    }
                } catch (SocketTimeoutException e7) {
                    e = e7;
                    fileInputStream4 = null;
                    outputStream = null;
                    dataOutputStream = null;
                } catch (UnknownHostException e8) {
                    e = e8;
                    fileInputStream4 = null;
                    outputStream = null;
                    dataOutputStream = null;
                } catch (Throwable th4) {
                    e = th4;
                    fileInputStream4 = null;
                    outputStream = null;
                    dataOutputStream = null;
                }
            } finally {
                m12531b(r4);
                C4124b.m12546a(outputStream);
                C4124b.m12546a(dataOutputStream);
                C4124b.m12546a((Closeable) bArr);
            }
        } catch (SocketTimeoutException e9) {
            e = e9;
            fileInputStream3 = null;
            outputStream = null;
            dataOutputStream = null;
        } catch (UnknownHostException e10) {
            e = e10;
            fileInputStream2 = null;
            outputStream = null;
            dataOutputStream = null;
        } catch (Throwable th5) {
            e = th5;
            fileInputStream = null;
            outputStream = null;
            dataOutputStream = null;
        }
        httpResponse.setReqUrl(str);
        return httpResponse;
    }

    /* renamed from: a */
    private static HttpResponse m12532a(HttpURLConnection httpURLConnection) {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        InputStream inputStream;
        HttpResponse httpResponse = new HttpResponse();
        if (httpURLConnection == null) {
            return httpResponse;
        }
        try {
            httpResponse.setHttpCode(httpURLConnection.getResponseCode());
            inputStream = httpURLConnection.getInputStream();
            try {
                byte[] bArr = new byte[1024];
                byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available());
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            Log.m12574e("efs.util.http", "get response error", th);
                            return httpResponse;
                        } finally {
                            C4124b.m12546a(inputStream);
                            C4124b.m12546a(byteArrayOutputStream);
                        }
                    }
                }
                httpResponse.data = byteArrayOutputStream.toString();
            } catch (Throwable th3) {
                byteArrayOutputStream = null;
                th = th3;
            }
        } catch (Throwable th4) {
            byteArrayOutputStream = null;
            th = th4;
            inputStream = null;
        }
        return httpResponse;
    }

    /* renamed from: a */
    private static HttpURLConnection m12534a(String str, Map<String, String> map) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        if (map == null) {
            map = Collections.emptyMap();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        return httpURLConnection;
    }

    /* renamed from: b */
    private static void m12531b(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            try {
                C4124b.m12546a(httpURLConnection.getInputStream());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.efs.sdk.base.http.IHttpUtil
    public final HttpResponse get(String str, Map<String, String> map) {
        HttpURLConnection httpURLConnection;
        String str2;
        HttpResponse httpResponse = new HttpResponse();
        while (true) {
            if (0 >= 3) {
                break;
            }
            httpURLConnection = null;
            try {
                try {
                    httpURLConnection = m12534a(str, map);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setRequestProperty("Connection", "close");
                    httpURLConnection.connect();
                    httpResponse = m12532a(httpURLConnection);
                    m12531b(httpURLConnection);
                    break;
                } catch (UnknownHostException e) {
                    e = e;
                    httpResponse.setHttpCode(-2);
                    str2 = "get request '" + str + "' error， maybe network is disconnect";
                    Log.m12574e("efs.util.http", str2, e);
                    m12531b(httpURLConnection);
                }
            } catch (SocketTimeoutException e2) {
                e = e2;
                try {
                    httpResponse.setHttpCode(-3);
                    str2 = "post file '" + str + "' error";
                    Log.m12574e("efs.util.http", str2, e);
                    m12531b(httpURLConnection);
                }
            }
            m12531b(httpURLConnection);
        }
        httpResponse.setReqUrl(str);
        return httpResponse;
    }

    @Override // com.efs.sdk.base.http.IHttpUtil
    public final HttpResponse post(String str, Map<String, String> map, File file) {
        return m12533a(str, map, file, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.Map<java.lang.String, java.lang.String>, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // com.efs.sdk.base.http.IHttpUtil
    public final HttpResponse post(String str, Map<String, String> map, byte[] bArr) {
        HttpURLConnection httpURLConnection;
        String str2;
        HttpURLConnection httpURLConnection2;
        HttpResponse httpResponse = new HttpResponse();
        OutputStream outputStream = null;
        try {
            try {
                httpURLConnection = m12534a(str, map);
                try {
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Connection", "close");
                    outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(bArr);
                    httpResponse = m12532a(httpURLConnection);
                    httpURLConnection2 = httpURLConnection;
                } catch (SocketTimeoutException e) {
                    e = e;
                    httpResponse.setHttpCode(-3);
                    str2 = "post file '" + str + "' error";
                    map = httpURLConnection;
                    Log.m12574e("efs.util.http", str2, e);
                    httpURLConnection2 = map;
                    httpResponse.setReqUrl(str);
                    return httpResponse;
                } catch (UnknownHostException e2) {
                    e = e2;
                    httpResponse.setHttpCode(-2);
                    str2 = "post data to '" + str + "' error， maybe network is disconnect";
                    map = httpURLConnection;
                    Log.m12574e("efs.util.http", str2, e);
                    httpURLConnection2 = map;
                    httpResponse.setReqUrl(str);
                    return httpResponse;
                } catch (Throwable th) {
                    e = th;
                    str2 = "post data '" + str + "' error";
                    map = httpURLConnection;
                    Log.m12574e("efs.util.http", str2, e);
                    httpURLConnection2 = map;
                    httpResponse.setReqUrl(str);
                    return httpResponse;
                }
            } finally {
                C4124b.m12546a(outputStream);
                m12531b(map);
            }
        } catch (SocketTimeoutException e3) {
            e = e3;
            httpURLConnection = null;
        } catch (UnknownHostException e4) {
            e = e4;
            httpURLConnection = null;
        } catch (Throwable th2) {
            e = th2;
            httpURLConnection = null;
        }
        httpResponse.setReqUrl(str);
        return httpResponse;
    }

    @Override // com.efs.sdk.base.http.IHttpUtil
    public final HttpResponse postAsFile(String str, Map<String, String> map, byte[] bArr) {
        return m12533a(str, map, null, bArr);
    }
}
