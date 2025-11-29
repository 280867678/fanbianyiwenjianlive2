package com.youdao.sdk.p449a;

import com.youdao.sdk.app.other.EnumC17357x;
import com.youdao.sdk.p449a.p450a.C17308b;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.youdao.sdk.a.c */
/* loaded from: classes5.dex */
public class C17310c {

    /* renamed from: a */
    private byte[] f55037a;

    /* renamed from: b */
    private final int f55038b;

    /* renamed from: c */
    private final long f55039c;

    /* renamed from: d */
    private final Header[] f55040d;

    /* renamed from: e */
    private final JSONObject f55041e;

    public C17310c(HttpResponse httpResponse) {
        Throwable th;
        this.f55037a = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpResponse.getEntity().getContent());
            try {
                C17308b.m18818a(bufferedInputStream2, byteArrayOutputStream);
                this.f55037a = byteArrayOutputStream.toByteArray();
                C17308b.m18819a(bufferedInputStream2);
                C17308b.m18819a(byteArrayOutputStream);
                if (httpResponse.getStatusLine() != null) {
                    this.f55038b = httpResponse.getStatusLine().getStatusCode();
                } else {
                    this.f55038b = 0;
                }
                this.f55039c = this.f55037a.length;
                this.f55040d = httpResponse.getAllHeaders();
                this.f55041e = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                C17308b.m18819a(bufferedInputStream);
                C17308b.m18819a(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public C17310c(JSONObject jSONObject, String str) {
        this.f55037a = new byte[0];
        this.f55040d = null;
        this.f55041e = jSONObject;
        try {
            this.f55037a = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        this.f55039c = this.f55037a.length;
        this.f55038b = 200;
    }

    /* renamed from: a */
    public byte[] m18815a() {
        return this.f55037a;
    }

    /* renamed from: b */
    public int m18813b() {
        return this.f55038b;
    }

    /* renamed from: c */
    public long m18812c() {
        return this.f55039c;
    }

    /* renamed from: d */
    public Header[] m18811d() {
        return this.f55040d;
    }

    /* renamed from: e */
    public JSONObject m18810e() {
        return this.f55041e;
    }

    /* renamed from: a */
    public String m18814a(EnumC17357x xVar) {
        Header[] headerArr = this.f55040d;
        if (headerArr != null) {
            for (Header header : headerArr) {
                if (header.getName().equals(xVar.getKey())) {
                    return header.getValue();
                }
            }
        }
        JSONObject jSONObject = this.f55041e;
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString(xVar.getKey());
        } catch (JSONException e) {
            C17316h.m18782e("json error occured", e);
            return null;
        }
    }
}
