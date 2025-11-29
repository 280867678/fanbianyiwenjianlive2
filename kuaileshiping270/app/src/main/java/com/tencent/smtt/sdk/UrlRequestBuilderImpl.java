package com.tencent.smtt.sdk;

import android.util.Pair;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.UrlRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class UrlRequestBuilderImpl extends UrlRequest.Builder {

    /* renamed from: a */
    public static final String f1553a = "UrlRequestBuilderImpl";

    /* renamed from: b */
    public final String f1554b;

    /* renamed from: c */
    public final UrlRequest.Callback f1555c;

    /* renamed from: d */
    public final Executor f1556d;

    /* renamed from: e */
    public String f1557e;

    /* renamed from: g */
    public boolean f1559g;

    /* renamed from: i */
    public String f1561i;

    /* renamed from: j */
    public byte[] f1562j;

    /* renamed from: k */
    public String f1563k;

    /* renamed from: l */
    public String f1564l;

    /* renamed from: f */
    public final ArrayList<Pair<String, String>> f1558f = new ArrayList<>();

    /* renamed from: h */
    public int f1560h = 3;

    public UrlRequestBuilderImpl(String str, UrlRequest.Callback callback, Executor executor) {
        if (str == null) {
            throw new NullPointerException("URL is required.");
        } else if (callback == null) {
            throw new NullPointerException("Callback is required.");
        } else if (executor != null) {
            this.f1554b = str;
            this.f1555c = callback;
            this.f1556d = executor;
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
            this.f1558f.add(Pair.create(str, str2));
            return this;
        }
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest build() throws NullPointerException {
        int i;
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            return null;
        }
        DexLoader b = a.m349c().m331b();
        UrlRequest urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f1554b, Integer.valueOf(this.f1560h), this.f1555c, this.f1556d, Boolean.valueOf(this.f1559g), this.f1557e, this.f1558f, this.f1561i, this.f1562j, this.f1563k, this.f1564l);
        if (urlRequest == null) {
            i = 7;
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class}, this.f1554b, Integer.valueOf(this.f1560h), this.f1555c, this.f1556d, Boolean.valueOf(this.f1559g), this.f1557e, this.f1558f, this.f1561i);
        } else {
            i = 7;
        }
        if (urlRequest == null) {
            Class<?>[] clsArr = new Class[i];
            clsArr[0] = String.class;
            clsArr[1] = Integer.TYPE;
            clsArr[2] = UrlRequest.Callback.class;
            clsArr[3] = Executor.class;
            clsArr[4] = Boolean.TYPE;
            clsArr[5] = String.class;
            clsArr[6] = ArrayList.class;
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "GetX5UrlRequestProvider", clsArr, this.f1554b, Integer.valueOf(this.f1560h), this.f1555c, this.f1556d, Boolean.valueOf(this.f1559g), this.f1557e, this.f1558f);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "UrlRequest_getX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, UrlRequest.Callback.class, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, this.f1554b, Integer.valueOf(this.f1560h), this.f1555c, this.f1556d, Boolean.valueOf(this.f1559g), this.f1557e, this.f1558f, this.f1561i, this.f1562j, this.f1563k, this.f1564l);
        }
        if (urlRequest != null) {
            return urlRequest;
        }
        throw new NullPointerException("UrlRequest build fail");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl disableCache() {
        this.f1559g = true;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setDns(String str, String str2) {
        if (str == null || str2 == null) {
            throw new NullPointerException("host and address are required.");
        }
        this.f1563k = str;
        this.f1564l = str2;
        try {
            C2661x a = C2661x.m354a();
            if (a != null && a.m351b()) {
                a.m349c().m331b().invokeStaticMethod("com.tencent.smtt.net.X5UrlRequestProvider", "setDns", new Class[]{String.class, String.class}, this.f1563k, this.f1564l);
            }
        } catch (Exception unused) {
        }
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setHttpMethod(String str) {
        if (str != null) {
            this.f1557e = str;
            return this;
        }
        throw new NullPointerException("Method is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequestBuilderImpl setPriority(int i) {
        this.f1560h = i;
        return this;
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBody(String str) {
        if (str != null) {
            this.f1561i = str;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }

    @Override // com.tencent.smtt.export.external.interfaces.UrlRequest.Builder
    public UrlRequest.Builder setRequestBodyBytes(byte[] bArr) {
        if (bArr != null) {
            this.f1562j = bArr;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }
}
