package com.tencent.smtt.sdk;

import android.util.Pair;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.UrlRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import org.eclipse.jetty.http.HttpHeaders;

/* loaded from: classes9.dex */
public class UrlRequestBuilderImpl extends UrlRequest.Builder {

    /* renamed from: a */
    private static final String f3583a = "UrlRequestBuilderImpl";

    /* renamed from: b */
    private final String f3584b;

    /* renamed from: c */
    private final UrlRequest.Callback f3585c;

    /* renamed from: d */
    private final Executor f3586d;

    /* renamed from: e */
    private String f3587e;

    /* renamed from: g */
    private boolean f3589g;

    /* renamed from: i */
    private String f3591i;

    /* renamed from: j */
    private byte[] f3592j;

    /* renamed from: k */
    private String f3593k;

    /* renamed from: l */
    private String f3594l;

    /* renamed from: f */
    private final ArrayList<Pair<String, String>> f3588f = new ArrayList<>();

    /* renamed from: h */
    private int f3590h = 3;

    public UrlRequestBuilderImpl(String str, UrlRequest.Callback callback, Executor executor) {
        if (str == null) {
            throw new NullPointerException("URL is required.");
        } else if (callback == null) {
            throw new NullPointerException("Callback is required.");
        } else if (executor != null) {
            this.f3584b = str;
            this.f3585c = callback;
            this.f3586d = executor;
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
        } else if (HttpHeaders.ACCEPT_ENCODING.equalsIgnoreCase(str)) {
            return this;
        } else {
            this.f3588f.add(Pair.create(str, str2));
            return this;
        }
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest build() throws NullPointerException {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            return null;
        }
        DexLoader b = a.m521c().m503b();
        UrlRequest urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f3584b, Integer.valueOf(this.f3590h), this.f3585c, this.f3586d, Boolean.valueOf(this.f3589g), this.f3587e, this.f3588f, this.f3591i, this.f3592j, this.f3593k, this.f3594l);
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class}, this.f3584b, Integer.valueOf(this.f3590h), this.f3585c, this.f3586d, Boolean.valueOf(this.f3589g), this.f3587e, this.f3588f, this.f3591i);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class}, this.f3584b, Integer.valueOf(this.f3590h), this.f3585c, this.f3586d, Boolean.valueOf(this.f3589g), this.f3587e, this.f3588f);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "UrlRequest_getX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f3584b, Integer.valueOf(this.f3590h), this.f3585c, this.f3586d, Boolean.valueOf(this.f3589g), this.f3587e, this.f3588f, this.f3591i, this.f3592j, this.f3593k, this.f3594l);
        }
        if (urlRequest != null) {
            return urlRequest;
        }
        throw new NullPointerException("UrlRequest build fail");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl disableCache() {
        this.f3589g = true;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setDns(String str, String str2) {
        if (str == null || str2 == null) {
            throw new NullPointerException("host and address are required.");
        }
        this.f3593k = str;
        this.f3594l = str2;
        try {
            C8615w a = C8615w.m526a();
            if (a != null && a.m523b()) {
                a.m521c().m503b().invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "setDns", new Class[]{String.class, String.class}, this.f3593k, this.f3594l);
            }
        } catch (Exception unused) {
        }
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setHttpMethod(String str) {
        if (str != null) {
            this.f3587e = str;
            return this;
        }
        throw new NullPointerException("Method is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setPriority(int i) {
        this.f3590h = i;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBody(String str) {
        if (str != null) {
            this.f3591i = str;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBodyBytes(byte[] bArr) {
        if (bArr != null) {
            this.f3592j = bArr;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }
}
