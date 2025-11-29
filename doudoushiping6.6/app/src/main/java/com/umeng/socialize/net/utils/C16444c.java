package com.umeng.socialize.net.utils;

import android.text.TextUtils;
import com.umeng.socialize.Config;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16508g;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.utils.c */
/* loaded from: classes5.dex */
public class C16444c {

    /* renamed from: a */
    private static final String f51515a = "UClient";

    /* renamed from: b */
    private static final String f51516b = "\r\n";

    /* renamed from: a */
    public <T extends AbstractC16446d> T m22806a(URequest uRequest, Class<T> cls) {
        C16445a aVar;
        uRequest.mo22825d();
        String trim = uRequest.mo22820h().trim();
        m22799a(trim);
        if (URequest.f51447m.equals(trim)) {
            aVar = m22795b(uRequest);
        } else {
            aVar = URequest.f51446l.equals(trim) ? m22808a(uRequest) : null;
        }
        return (T) m22803a(aVar, cls);
    }

    /* renamed from: a */
    protected <T extends AbstractC16446d> T m22803a(C16445a aVar, Class<T> cls) {
        if (aVar == null) {
            return null;
        }
        try {
            return cls.getConstructor(Integer.class, JSONObject.class).newInstance(Integer.valueOf(aVar.f51518b), aVar.f51517a);
        } catch (IllegalAccessException e) {
            C16504c.m22576b(f51515a, "IllegalAccessException", e);
            return null;
        } catch (IllegalArgumentException e2) {
            C16504c.m22576b(f51515a, "IllegalArgumentException", e2);
            return null;
        } catch (InstantiationException e3) {
            C16504c.m22576b(f51515a, "InstantiationException", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            C16504c.m22576b(f51515a, "NoSuchMethodException", e4);
            return null;
        } catch (SecurityException e5) {
            C16504c.m22576b(f51515a, "SecurityException", e5);
            return null;
        } catch (InvocationTargetException e6) {
            C16504c.m22576b(f51515a, "InvocationTargetException", e6);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d6  */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.umeng.socialize.net.utils.c] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.OutputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.umeng.socialize.net.utils.C16444c.C16445a m22808a(com.umeng.socialize.net.utils.URequest r11) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.socialize.net.utils.C16444c.m22808a(com.umeng.socialize.net.utils.URequest):com.umeng.socialize.net.utils.c$a");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.umeng.socialize.net.utils.c] */
    /* renamed from: b */
    private C16445a m22795b(URequest uRequest) {
        Throwable th;
        Closeable closeable;
        Exception e;
        InputStream inputStream;
        ?? sb = new StringBuilder();
        sb.append("URequest  = ");
        ?? name = uRequest.getClass().getName();
        sb.append(name);
        C16504c.m22562i(sb.toString());
        try {
            try {
                name = m22794c(uRequest);
                if (name == 0) {
                    m22802a(null);
                    if (name != 0) {
                        name.disconnect();
                    }
                    return null;
                }
                try {
                    int responseCode = name.getResponseCode();
                    C16445a aVar = new C16445a();
                    aVar.f51518b = responseCode;
                    if (responseCode == 200) {
                        inputStream = name.getInputStream();
                        try {
                            JSONObject a = m22804a(uRequest, name.getRequestMethod(), name.getContentEncoding(), inputStream);
                            aVar.f51517a = a;
                            C16504c.m22562i("result  = " + a);
                            m22802a(inputStream);
                            if (name != 0) {
                                name.disconnect();
                            }
                            return aVar;
                        } catch (Exception e2) {
                            e = e2;
                            C16504c.m22576b(f51515a, "Caught Exception in httpGetRequest()", e);
                            m22802a(inputStream);
                            if (name != 0) {
                                name.disconnect();
                            }
                            return null;
                        }
                    } else {
                        m22802a(null);
                        if (name != 0) {
                            name.disconnect();
                        }
                        return null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    inputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = null;
                    m22802a(closeable);
                    if (name != 0) {
                        name.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            e = e4;
            name = 0;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            name = 0;
            closeable = null;
        }
    }

    /* renamed from: c */
    private HttpURLConnection m22794c(URequest uRequest) throws IOException {
        String str;
        HttpURLConnection httpURLConnection;
        String trim = uRequest.mo22820h().trim();
        if (URequest.f51447m.equals(trim)) {
            str = uRequest.mo22826c();
        } else {
            str = URequest.f51446l.equals(trim) ? uRequest.f51457p : null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        URL url = new URL(str);
        if ("https".equals(url.getProtocol())) {
            httpURLConnection = (HttpsURLConnection) url.openConnection();
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpURLConnection.setConnectTimeout(Config.connectionTimeOut);
        httpURLConnection.setReadTimeout(Config.readSocketTimeOut);
        httpURLConnection.setRequestMethod(trim);
        if (URequest.f51447m.equals(trim)) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            if (uRequest.f51451f != null && uRequest.f51451f.size() > 0) {
                for (String str2 : uRequest.f51451f.keySet()) {
                    httpURLConnection.setRequestProperty(str2, uRequest.f51451f.get(str2));
                }
            }
        } else if (URequest.f51446l.equals(trim)) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
        }
        return httpURLConnection;
    }

    /* renamed from: a */
    private void m22799a(String str) {
        if (TextUtils.isEmpty(str) || !(URequest.f51447m.equals(str.trim()) ^ URequest.f51446l.equals(str.trim()))) {
            throw new RuntimeException(C16508g.m22511a(str));
        }
    }

    /* renamed from: a */
    private void m22807a(URequest uRequest, OutputStream outputStream, String str) throws IOException {
        boolean z;
        StringBuilder sb = new StringBuilder();
        Map<String, Object> f = uRequest.mo22824f();
        for (String str2 : f.keySet()) {
            if (f.get(str2) != null) {
                m22796a(sb, str2, f.get(str2).toString(), str);
            }
        }
        if (sb.length() > 0) {
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            dataOutputStream.write(sb.toString().getBytes());
            outputStream = dataOutputStream;
            z = true;
        } else {
            z = false;
        }
        Map<String, URequest.C16441a> g = uRequest.mo22822g();
        if (g != null && g.size() > 0) {
            for (String str3 : g.keySet()) {
                URequest.C16441a aVar = g.get(str3);
                byte[] bArr = aVar.f51462b;
                if (bArr != null && bArr.length >= 1) {
                    m22797a(aVar.f51461a, bArr, str, outputStream);
                    z = true;
                }
            }
        }
        if (z) {
            m22800a(outputStream, str);
        }
    }

    /* renamed from: a */
    private void m22796a(StringBuilder sb, String str, String str2, String str3) {
        sb.append("--");
        sb.append(str3);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"");
        sb.append("\r\n");
        sb.append("Content-Type: text/plain; charset=");
        sb.append("UTF-8");
        sb.append("\r\n");
        sb.append("\r\n");
        sb.append(str2);
        sb.append("\r\n");
    }

    /* renamed from: a */
    private void m22797a(String str, byte[] bArr, String str2, OutputStream outputStream) throws IOException {
        outputStream.write(("--" + str2 + "\r\nContent-Disposition: form-data; name=\"pic\"; filename=\"" + str + "\"\r\nContent-Type: application/octet-stream\r\nContent-Transfer-Encoding: binary\r\n\r\n").getBytes());
        outputStream.write(bArr);
        outputStream.write("\r\n".getBytes());
    }

    /* renamed from: a */
    private void m22800a(OutputStream outputStream, String str) throws IOException {
        outputStream.write("\r\n".getBytes());
        outputStream.write(("--" + str + "--").getBytes());
        outputStream.write("\r\n".getBytes());
        outputStream.flush();
        outputStream.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.umeng.socialize.net.utils.c] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* renamed from: a */
    protected JSONObject m22804a(URequest uRequest, String str, String str2, InputStream inputStream) {
        Throwable th;
        InputStream inputStream2;
        IOException e;
        String a;
        try {
            try {
                inputStream2 = m22798a(str2, inputStream);
                try {
                    a = m22801a(inputStream2);
                    C16504c.m22562i("requestMethod:" + str + ";origin data:" + a);
                } catch (IOException e2) {
                    e = e2;
                    C16504c.m22576b(f51515a, "Caught IOException in parseResult()", e);
                    m22802a(inputStream2);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                m22802a(str2);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            inputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            str2 = 0;
            m22802a(str2);
            throw th;
        }
        if ("POST".equals(str)) {
            try {
                JSONObject jSONObject = new JSONObject(a);
                m22802a(inputStream2);
                return jSONObject;
            } catch (Exception unused) {
                JSONObject a2 = m22805a(uRequest, a);
                m22802a(inputStream2);
                return a2;
            }
        } else {
            if ("GET".equals(str)) {
                if (TextUtils.isEmpty(a)) {
                    m22802a(inputStream2);
                    return null;
                }
                JSONObject a3 = m22805a(uRequest, a);
                m22802a(inputStream2);
                return a3;
            }
            m22802a(inputStream2);
            return null;
        }
    }

    /* renamed from: a */
    protected InputStream m22798a(String str, InputStream inputStream) throws IOException {
        if (str == null || "identity".equalsIgnoreCase(str)) {
            return inputStream;
        }
        if ("gzip".equalsIgnoreCase(str)) {
            return new GZIPInputStream(inputStream);
        }
        if ("deflate".equalsIgnoreCase(str)) {
            return new InflaterInputStream(inputStream, new Inflater(false), 512);
        }
        throw new RuntimeException("unsupported content-encoding: " + str);
    }

    /* renamed from: a */
    protected String m22801a(InputStream inputStream) {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader, 512);
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append(readLine + "\n");
                    } else {
                        m22802a(inputStreamReader);
                        m22802a(bufferedReader);
                        return sb.toString();
                    }
                } catch (IOException e) {
                    C16504c.m22576b(f51515a, "Caught IOException in convertStreamToString()", e);
                    m22802a(inputStreamReader);
                    m22802a(bufferedReader);
                    return null;
                }
            } catch (Throwable th) {
                m22802a(inputStreamReader);
                m22802a(bufferedReader);
                throw th;
            }
        }
    }

    /* renamed from: a */
    private JSONObject m22805a(URequest uRequest, String str) {
        try {
            return new JSONObject(uRequest.mo22819h(str));
        } catch (Exception e) {
            C16504c.m22576b(f51515a, "Caught Exception in decryptData()", e);
            return null;
        }
    }

    /* renamed from: a */
    protected void m22802a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                C16504c.m22576b(f51515a, "Caught IOException in closeQuietly()", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.umeng.socialize.net.utils.c$a */
    /* loaded from: classes5.dex */
    public static class C16445a {

        /* renamed from: a */
        public JSONObject f51517a;

        /* renamed from: b */
        public int f51518b;

        protected C16445a() {
        }
    }
}
