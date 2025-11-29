package com.tencent.smtt.sdk;

import android.util.Pair;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.UrlRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class UrlRequestBuilderImpl extends UrlRequest.Builder {

    /* renamed from: a  reason: collision with root package name */
    public static final String f6931a = "UrlRequestBuilderImpl";

    /* renamed from: b  reason: collision with root package name */
    public final String f6932b;

    /* renamed from: c  reason: collision with root package name */
    public final UrlRequest.Callback f6933c;

    /* renamed from: d  reason: collision with root package name */
    public final Executor f6934d;

    /* renamed from: e  reason: collision with root package name */
    public String f6935e;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6937g;

    /* renamed from: i  reason: collision with root package name */
    public String f6939i;
    public byte[] j;
    public String k;
    public String l;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList<Pair<String, String>> f6936f = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    public int f6938h = 3;

    public UrlRequestBuilderImpl(String str, UrlRequest.Callback callback, Executor executor) {
        if (str == null) {
            throw new NullPointerException("URL is required.");
        } else if (callback == null) {
            throw new NullPointerException("Callback is required.");
        } else if (executor != null) {
            this.f6932b = str;
            this.f6933c = callback;
            this.f6934d = executor;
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
            this.f6936f.add(Pair.create(str, str2));
            return this;
        }
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest build() throws NullPointerException {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            return null;
        }
        DexLoader b2 = a2.c().b();
        UrlRequest urlRequest = (UrlRequest) b2.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f6932b, Integer.valueOf(this.f6938h), this.f6933c, this.f6934d, Boolean.valueOf(this.f6937g), this.f6935e, this.f6936f, this.f6939i, this.j, this.k, this.l);
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b2.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class}, this.f6932b, Integer.valueOf(this.f6938h), this.f6933c, this.f6934d, Boolean.valueOf(this.f6937g), this.f6935e, this.f6936f, this.f6939i);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b2.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class}, this.f6932b, Integer.valueOf(this.f6938h), this.f6933c, this.f6934d, Boolean.valueOf(this.f6937g), this.f6935e, this.f6936f);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b2.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "UrlRequest_getX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f6932b, Integer.valueOf(this.f6938h), this.f6933c, this.f6934d, Boolean.valueOf(this.f6937g), this.f6935e, this.f6936f, this.f6939i, this.j, this.k, this.l);
        }
        if (urlRequest != null) {
            return urlRequest;
        }
        throw new NullPointerException("UrlRequest build fail");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl disableCache() {
        this.f6937g = true;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setDns(String str, String str2) {
        if (str == null || str2 == null) {
            throw new NullPointerException("host and address are required.");
        }
        this.k = str;
        this.l = str2;
        try {
            w a2 = w.a();
            if (a2 != null && a2.b()) {
                a2.c().b().invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "setDns", new Class[]{String.class, String.class}, this.k, this.l);
            }
        } catch (Exception unused) {
        }
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setHttpMethod(String str) {
        if (str != null) {
            this.f6935e = str;
            return this;
        }
        throw new NullPointerException("Method is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setPriority(int i2) {
        this.f6938h = i2;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBody(String str) {
        if (str != null) {
            this.f6939i = str;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBodyBytes(byte[] bArr) {
        if (bArr != null) {
            this.j = bArr;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }
}
