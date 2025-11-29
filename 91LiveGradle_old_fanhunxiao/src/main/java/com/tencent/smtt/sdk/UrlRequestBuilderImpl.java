package com.tencent.smtt.sdk;

import android.util.Pair;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.UrlRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;

public class UrlRequestBuilderImpl extends UrlRequest.Builder {

    /* renamed from: a */
    private static final String f2333a = "UrlRequestBuilderImpl";

    /* renamed from: b */
    private final String f2334b;

    /* renamed from: c */
    private final UrlRequest.Callback f2335c;

    /* renamed from: d */
    private final Executor f2336d;

    /* renamed from: e */
    private String f2337e;

    /* renamed from: f */
    private final ArrayList<Pair<String, String>> f2338f = new ArrayList<>();

    /* renamed from: g */
    private boolean f2339g;

    /* renamed from: h */
    private int f2340h = 3;

    /* renamed from: i */
    private String f2341i;

    /* renamed from: j */
    private byte[] f2342j;

    /* renamed from: k */
    private String f2343k;

    /* renamed from: l */
    private String f2344l;

    public UrlRequestBuilderImpl(String str, UrlRequest.Callback callback, Executor executor) {
        if (str == null) {
            throw new NullPointerException("URL is required.");
        } else if (callback == null) {
            throw new NullPointerException("Callback is required.");
        } else if (executor != null) {
            this.f2334b = str;
            this.f2335c = callback;
            this.f2336d = executor;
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
        } else if ("Accept-Encoding".equalsIgnoreCase(str)) {
            return this;
        } else {
            this.f2338f.add(Pair.create(str, str2));
            return this;
        }
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest build() throws NullPointerException {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            return null;
        }
        DexLoader b = a.mo52501c().mo52519b();
        UrlRequest urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f2334b, Integer.valueOf(this.f2340h), this.f2335c, this.f2336d, Boolean.valueOf(this.f2339g), this.f2337e, this.f2338f, this.f2341i, this.f2342j, this.f2343k, this.f2344l);
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class}, this.f2334b, Integer.valueOf(this.f2340h), this.f2335c, this.f2336d, Boolean.valueOf(this.f2339g), this.f2337e, this.f2338f, this.f2341i);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class}, this.f2334b, Integer.valueOf(this.f2340h), this.f2335c, this.f2336d, Boolean.valueOf(this.f2339g), this.f2337e, this.f2338f);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "UrlRequest_getX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f2334b, Integer.valueOf(this.f2340h), this.f2335c, this.f2336d, Boolean.valueOf(this.f2339g), this.f2337e, this.f2338f, this.f2341i, this.f2342j, this.f2343k, this.f2344l);
        }
        if (urlRequest != null) {
            return urlRequest;
        }
        throw new NullPointerException("UrlRequest build fail");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl disableCache() {
        this.f2339g = true;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setDns(String str, String str2) {
        if (str == null || str2 == null) {
            throw new NullPointerException("host and address are required.");
        }
        this.f2343k = str;
        this.f2344l = str2;
        try {
            C4714w a = C4714w.m2839a();
            if (a != null && a.mo52500b()) {
                a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "setDns", new Class[]{String.class, String.class}, this.f2343k, this.f2344l);
            }
        } catch (Exception unused) {
        }
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setHttpMethod(String str) {
        if (str != null) {
            this.f2337e = str;
            return this;
        }
        throw new NullPointerException("Method is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setPriority(int i) {
        this.f2340h = i;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBody(String str) {
        if (str != null) {
            this.f2341i = str;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBodyBytes(byte[] bArr) {
        if (bArr != null) {
            this.f2342j = bArr;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }
}
