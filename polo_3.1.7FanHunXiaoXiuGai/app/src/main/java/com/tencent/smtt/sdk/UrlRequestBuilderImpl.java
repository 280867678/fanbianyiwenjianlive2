package com.tencent.smtt.sdk;

import android.util.Pair;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.UrlRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class UrlRequestBuilderImpl extends UrlRequest.Builder {

    /* renamed from: a */
    public static final String f10988a = "UrlRequestBuilderImpl";

    /* renamed from: b */
    public final String f10989b;

    /* renamed from: c */
    public final UrlRequest.Callback f10990c;

    /* renamed from: d */
    public final Executor f10991d;

    /* renamed from: e */
    public String f10992e;

    /* renamed from: g */
    public boolean f10994g;

    /* renamed from: i */
    public String f10996i;

    /* renamed from: j */
    public byte[] f10997j;

    /* renamed from: k */
    public String f10998k;

    /* renamed from: l */
    public String f10999l;

    /* renamed from: f */
    public final ArrayList<Pair<String, String>> f10993f = new ArrayList<>();

    /* renamed from: h */
    public int f10995h = 3;

    public UrlRequestBuilderImpl(String str, UrlRequest.Callback callback, Executor executor) {
        if (str == null) {
            throw new NullPointerException("URL is required.");
        } else if (callback == null) {
            throw new NullPointerException("Callback is required.");
        } else if (executor != null) {
            this.f10989b = str;
            this.f10990c = callback;
            this.f10991d = executor;
        } else {
            throw new NullPointerException("Executor is required.");
        }
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl addHeader(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Invalid header name.");
        } else if (str2 == null) {
            throw new NullPointerException("Invalid header value.");
        } else if (HttpHeaders.HEAD_KEY_ACCEPT_ENCODING.equalsIgnoreCase(str)) {
            return this;
        } else {
            this.f10993f.add(Pair.create(str, str2));
            return this;
        }
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest build() throws NullPointerException {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            return null;
        }
        DexLoader b = a.m11461c().m11443b();
        UrlRequest urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f10989b, Integer.valueOf(this.f10995h), this.f10990c, this.f10991d, Boolean.valueOf(this.f10994g), this.f10992e, this.f10993f, this.f10996i, this.f10997j, this.f10998k, this.f10999l);
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class}, this.f10989b, Integer.valueOf(this.f10995h), this.f10990c, this.f10991d, Boolean.valueOf(this.f10994g), this.f10992e, this.f10993f, this.f10996i);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class}, this.f10989b, Integer.valueOf(this.f10995h), this.f10990c, this.f10991d, Boolean.valueOf(this.f10994g), this.f10992e, this.f10993f);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "UrlRequest_getX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f10989b, Integer.valueOf(this.f10995h), this.f10990c, this.f10991d, Boolean.valueOf(this.f10994g), this.f10992e, this.f10993f, this.f10996i, this.f10997j, this.f10998k, this.f10999l);
        }
        if (urlRequest != null) {
            return urlRequest;
        }
        throw new NullPointerException("UrlRequest build fail");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl disableCache() {
        this.f10994g = true;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setDns(String str, String str2) {
        if (str == null || str2 == null) {
            throw new NullPointerException("host and address are required.");
        }
        this.f10998k = str;
        this.f10999l = str2;
        try {
            C3777w a = C3777w.m11466a();
            if (a != null && a.m11463b()) {
                a.m11461c().m11443b().invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "setDns", new Class[]{String.class, String.class}, this.f10998k, this.f10999l);
            }
        } catch (Exception unused) {
        }
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setHttpMethod(String str) {
        if (str != null) {
            this.f10992e = str;
            return this;
        }
        throw new NullPointerException("Method is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setPriority(int i) {
        this.f10995h = i;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBody(String str) {
        if (str != null) {
            this.f10996i = str;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBodyBytes(byte[] bArr) {
        if (bArr != null) {
            this.f10997j = bArr;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }
}
