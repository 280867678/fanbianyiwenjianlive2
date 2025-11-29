package com.tencent.smtt.sdk;

import android.util.Pair;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.UrlRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes5.dex */
public class UrlRequestBuilderImpl extends UrlRequest.Builder {

    /* renamed from: a */
    private static final String f46040a = "UrlRequestBuilderImpl";

    /* renamed from: b */
    private final String f46041b;

    /* renamed from: c */
    private final UrlRequest.Callback f46042c;

    /* renamed from: d */
    private final Executor f46043d;

    /* renamed from: e */
    private String f46044e;

    /* renamed from: g */
    private boolean f46046g;

    /* renamed from: i */
    private String f46048i;

    /* renamed from: j */
    private byte[] f46049j;

    /* renamed from: k */
    private String f46050k;

    /* renamed from: l */
    private String f46051l;

    /* renamed from: f */
    private final ArrayList<Pair<String, String>> f46045f = new ArrayList<>();

    /* renamed from: h */
    private int f46047h = 3;

    public UrlRequestBuilderImpl(String str, UrlRequest.Callback callback, Executor executor) {
        if (str == null) {
            throw new NullPointerException("URL is required.");
        } else if (callback == null) {
            throw new NullPointerException("Callback is required.");
        } else if (executor != null) {
            this.f46041b = str;
            this.f46042c = callback;
            this.f46043d = executor;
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
            this.f46045f.add(Pair.create(str, str2));
            return this;
        }
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest build() throws NullPointerException {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            return null;
        }
        DexLoader b = a.m26722c().m26704b();
        UrlRequest urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f46041b, Integer.valueOf(this.f46047h), this.f46042c, this.f46043d, Boolean.valueOf(this.f46046g), this.f46044e, this.f46045f, this.f46048i, this.f46049j, this.f46050k, this.f46051l);
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class}, this.f46041b, Integer.valueOf(this.f46047h), this.f46042c, this.f46043d, Boolean.valueOf(this.f46046g), this.f46044e, this.f46045f, this.f46048i);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class}, this.f46041b, Integer.valueOf(this.f46047h), this.f46042c, this.f46043d, Boolean.valueOf(this.f46046g), this.f46044e, this.f46045f);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "UrlRequest_getX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f46041b, Integer.valueOf(this.f46047h), this.f46042c, this.f46043d, Boolean.valueOf(this.f46046g), this.f46044e, this.f46045f, this.f46048i, this.f46049j, this.f46050k, this.f46051l);
        }
        if (urlRequest != null) {
            return urlRequest;
        }
        throw new NullPointerException("UrlRequest build fail");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl disableCache() {
        this.f46046g = true;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setDns(String str, String str2) {
        if (str == null || str2 == null) {
            throw new NullPointerException("host and address are required.");
        }
        this.f46050k = str;
        this.f46051l = str2;
        try {
            C13253w a = C13253w.m26727a();
            if (a != null && a.m26724b()) {
                a.m26722c().m26704b().invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "setDns", new Class[]{String.class, String.class}, this.f46050k, this.f46051l);
            }
        } catch (Exception unused) {
        }
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setHttpMethod(String str) {
        if (str != null) {
            this.f46044e = str;
            return this;
        }
        throw new NullPointerException("Method is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setPriority(int i) {
        this.f46047h = i;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBody(String str) {
        if (str != null) {
            this.f46048i = str;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBodyBytes(byte[] bArr) {
        if (bArr != null) {
            this.f46049j = bArr;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }
}
