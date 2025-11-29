package com.tencent.wxop.stat;

import android.content.Context;
import cd.AbstractC23039;
import com.tencent.p352a.p353a.p354a.p355a.C12165g;
import com.tencent.p352a.p353a.p354a.p355a.C12166h;
import com.tencent.wxop.stat.common.C13397e;
import com.tencent.wxop.stat.common.C13398f;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.AbstractC13417e;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPOutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.util.EntityUtils;
import org.eclipse.jetty.http.C20552k;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.i */
/* loaded from: classes5.dex */
public class C13427i {

    /* renamed from: d */
    private static StatLogger f46974d = C13404l.m26245b();

    /* renamed from: e */
    private static C13427i f46975e = null;

    /* renamed from: f */
    private static Context f46976f = null;

    /* renamed from: a */
    DefaultHttpClient f46977a;

    /* renamed from: b */
    C13397e f46978b;

    /* renamed from: c */
    StringBuilder f46979c = new StringBuilder(4096);

    /* renamed from: g */
    private long f46980g;

    private C13427i(Context context) {
        this.f46977a = null;
        this.f46978b = null;
        this.f46980g = 0L;
        try {
            f46976f = context.getApplicationContext();
            this.f46980g = System.currentTimeMillis() / 1000;
            this.f46978b = new C13397e();
            if (StatConfig.isDebugEnable()) {
                try {
                    Logger.getLogger("org.apache.http.wire").setLevel(Level.FINER);
                    Logger.getLogger("org.apache.http.headers").setLevel(Level.FINER);
                    System.setProperty("org.apache.commons.logging.Log", "org.apache.commons.logging.impl.SimpleLog");
                    System.setProperty("org.apache.commons.logging.simplelog.showdatetime", "true");
                    System.setProperty("org.apache.commons.logging.simplelog.log.httpclient.wire", "debug");
                    System.setProperty("org.apache.commons.logging.simplelog.log.org.apache.http", "debug");
                    System.setProperty("org.apache.commons.logging.simplelog.log.org.apache.http.headers", "debug");
                } catch (Throwable unused) {
                }
            }
            BasicHttpParams basicHttpParams = new BasicHttpParams();
            HttpConnectionParams.setStaleCheckingEnabled(basicHttpParams, false);
            HttpConnectionParams.setConnectionTimeout(basicHttpParams, 10000);
            HttpConnectionParams.setSoTimeout(basicHttpParams, 10000);
            this.f46977a = new DefaultHttpClient(basicHttpParams);
            this.f46977a.setKeepAliveStrategy(new C13428j(this));
        } catch (Throwable th) {
            f46974d.m26286e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Context m26164a() {
        return f46976f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m26163a(Context context) {
        f46976f = context.getApplicationContext();
    }

    /* renamed from: a */
    private void m26160a(JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("mid");
            if (C12166h.m31133c(optString)) {
                if (StatConfig.isDebugEnable()) {
                    StatLogger statLogger = f46974d;
                    statLogger.m26285i("update mid:" + optString);
                }
                C12165g.m31143C(f46976f).m31142a(optString);
            }
            if (!jSONObject.isNull("cfg")) {
                StatConfig.m26391a(f46976f, jSONObject.getJSONObject("cfg"));
            }
            if (!jSONObject.isNull("ncts")) {
                int i = jSONObject.getInt("ncts");
                int currentTimeMillis = (int) (i - (System.currentTimeMillis() / 1000));
                if (StatConfig.isDebugEnable()) {
                    StatLogger statLogger2 = f46974d;
                    statLogger2.m26285i("server time:" + i + ", diff time:" + currentTimeMillis);
                }
                C13404l.m26214x(f46976f);
                C13404l.m26252a(f46976f, currentTimeMillis);
            }
        } catch (Throwable th) {
            f46974d.m26283w(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C13427i m26159b(Context context) {
        if (f46975e == null) {
            synchronized (C13427i.class) {
                if (f46975e == null) {
                    f46975e = new C13427i(context);
                }
            }
        }
        return f46975e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26162a(AbstractC13417e eVar, AbstractC13426h hVar) {
        m26158b(Arrays.asList(eVar.m26174g()), hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26161a(List<?> list, AbstractC13426h hVar) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        HttpResponse execute;
        HttpEntity entity;
        int statusCode;
        long contentLength;
        if (!(list == null || list.isEmpty())) {
            int size = list.size();
            list.get(0);
            try {
                this.f46979c.delete(0, this.f46979c.length());
                this.f46979c.append("[");
                for (int i = 0; i < size; i++) {
                    this.f46979c.append(list.get(i).toString());
                    if (i != size - 1) {
                        this.f46979c.append(C16737c.f52602r);
                    }
                }
                this.f46979c.append("]");
                String sb = this.f46979c.toString();
                int length = sb.length();
                String str = StatConfig.getStatReportUrl() + "/?index=" + this.f46980g;
                this.f46980g++;
                if (StatConfig.isDebugEnable()) {
                    f46974d.m26285i("[" + str + "]Send request(" + length + "bytes), content:" + sb);
                }
                HttpPost httpPost = new HttpPost(str);
                httpPost.addHeader("Accept-Encoding", "gzip");
                httpPost.setHeader("Connection", C20552k.f63461J);
                httpPost.removeHeaders("Cache-Control");
                HttpHost a = C13360a.m26352a(f46976f).m26353a();
                httpPost.addHeader("Content-Encoding", "rc4");
                if (a == null) {
                    this.f46977a.getParams().removeParameter("http.route.default-proxy");
                } else {
                    if (StatConfig.isDebugEnable()) {
                        f46974d.m26288d("proxy:" + a.toHostString());
                    }
                    httpPost.addHeader("X-Content-Encoding", "rc4");
                    this.f46977a.getParams().setParameter("http.route.default-proxy", a);
                    httpPost.addHeader("X-Online-Host", StatConfig.f46701k);
                    httpPost.addHeader("Accept", AbstractC23039.f69749);
                    httpPost.addHeader("Content-Type", "json");
                }
                byteArrayOutputStream = new ByteArrayOutputStream(length);
                byte[] bytes = sb.getBytes("UTF-8");
                int length2 = bytes.length;
                if (length > StatConfig.f46705o) {
                    httpPost.removeHeaders("Content-Encoding");
                    String str2 = "rc4,gzip";
                    httpPost.addHeader("Content-Encoding", str2);
                    if (a != null) {
                        httpPost.removeHeaders("X-Content-Encoding");
                        httpPost.addHeader("X-Content-Encoding", str2);
                    }
                    byteArrayOutputStream.write(new byte[4]);
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    gZIPOutputStream.write(bytes);
                    gZIPOutputStream.close();
                    bytes = byteArrayOutputStream.toByteArray();
                    ByteBuffer.wrap(bytes, 0, 4).putInt(length2);
                    if (StatConfig.isDebugEnable()) {
                        f46974d.m26288d("before Gzip:" + length2 + " bytes, after Gzip:" + bytes.length + " bytes");
                    }
                }
                httpPost.setEntity(new ByteArrayEntity(C13398f.m26271a(bytes)));
                execute = this.f46977a.execute(httpPost);
                entity = execute.getEntity();
                statusCode = execute.getStatusLine().getStatusCode();
                contentLength = entity.getContentLength();
                if (StatConfig.isDebugEnable()) {
                    f46974d.m26285i("http recv response status code:" + statusCode + ", content length:" + contentLength);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (contentLength <= 0) {
                f46974d.m26287e("Server response no data.");
                if (hVar != null) {
                    hVar.mo26156b();
                }
                EntityUtils.toString(entity);
                return;
            }
            if (contentLength > 0) {
                InputStream content = entity.getContent();
                DataInputStream dataInputStream = new DataInputStream(content);
                byte[] bArr = new byte[(int) entity.getContentLength()];
                dataInputStream.readFully(bArr);
                content.close();
                dataInputStream.close();
                Header firstHeader = execute.getFirstHeader("Content-Encoding");
                if (firstHeader != null) {
                    if (firstHeader.getValue().equalsIgnoreCase("gzip,rc4")) {
                        bArr = C13398f.m26269b(C13404l.m26246a(bArr));
                    } else if (firstHeader.getValue().equalsIgnoreCase("rc4,gzip")) {
                        bArr = C13404l.m26246a(C13398f.m26269b(bArr));
                    } else if (firstHeader.getValue().equalsIgnoreCase("gzip")) {
                        bArr = C13404l.m26246a(bArr);
                    } else if (firstHeader.getValue().equalsIgnoreCase("rc4")) {
                        bArr = C13398f.m26269b(bArr);
                    }
                }
                String str3 = new String(bArr, "UTF-8");
                if (StatConfig.isDebugEnable()) {
                    f46974d.m26285i("http get response data:" + str3);
                }
                JSONObject jSONObject = new JSONObject(str3);
                if (statusCode == 200) {
                    m26160a(jSONObject);
                    if (hVar != null) {
                        if (jSONObject.optInt("ret") == 0) {
                            hVar.mo26157a();
                        } else {
                            f46974d.error("response error data.");
                            hVar.mo26156b();
                        }
                    }
                    content.close();
                } else {
                    f46974d.error("Server response error code:" + statusCode + ", error:" + new String(bArr, "UTF-8"));
                    if (hVar != null) {
                        hVar.mo26156b();
                    }
                    content.close();
                }
            } else {
                EntityUtils.toString(entity);
            }
            byteArrayOutputStream.close();
            th = null;
            if (th != null) {
                f46974d.error(th);
                if (hVar != null) {
                    try {
                        hVar.mo26156b();
                    } catch (Throwable th3) {
                        f46974d.m26286e(th3);
                    }
                }
                if (th instanceof OutOfMemoryError) {
                    System.gc();
                    this.f46979c = null;
                    this.f46979c = new StringBuilder(2048);
                }
                C13360a.m26352a(f46976f).m26346d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m26158b(List<?> list, AbstractC13426h hVar) {
        C13397e eVar = this.f46978b;
        if (eVar != null) {
            eVar.m26273a(new RunnableC13429k(this, list, hVar));
        }
    }
}
