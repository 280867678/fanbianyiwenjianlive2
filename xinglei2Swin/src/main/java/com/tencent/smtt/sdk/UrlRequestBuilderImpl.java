package com.tencent.smtt.sdk;

import android.util.Pair;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.UrlRequest;
import com.tencent.smtt.export.external.interfaces.UrlRequest.Builder;
import com.tencent.smtt.export.external.interfaces.UrlRequest.Callback;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import org.eclipse.jetty.http.HttpHeaders;

public class UrlRequestBuilderImpl extends Builder {
    private static final String a = "UrlRequestBuilderImpl";
    private final String b;
    private final Callback c;
    private final Executor d;
    private String e;
    private final ArrayList<Pair<String, String>> f = new ArrayList();
    private boolean g;
    private int h = 3;
    private String i;
    private byte[] j;
    private String k;
    private String l;

    public UrlRequestBuilderImpl(String str, Callback callback, Executor executor) {
        if (str == null) {
            throw new NullPointerException("URL is required.");
        } else if (callback == null) {
            throw new NullPointerException("Callback is required.");
        } else if (executor != null) {
            this.b = str;
            this.c = callback;
            this.d = executor;
        } else {
            throw new NullPointerException("Executor is required.");
        }
    }

    public UrlRequestBuilderImpl addHeader(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Invalid header name.");
        } else if (str2 == null) {
            throw new NullPointerException("Invalid header value.");
        } else if (HttpHeaders.ACCEPT_ENCODING.equalsIgnoreCase(str)) {
            return this;
        } else {
            this.f.add(Pair.create(str, str2));
            return this;
        }
    }

    public UrlRequest build() throws NullPointerException {
        UrlRequestBuilderImpl urlRequestBuilderImpl = this;
        Class cls = Callback.class;
        w a = w.a();
        if (a == null || !a.b()) {
            return null;
        }
        DexLoader b = a.c().b();
        String str = "GetX5UrlRequestProvider";
        String str2 = "com.tencent.smtt.net.X5UrlRequestProvider";
        UrlRequest urlRequest = (UrlRequest) b.invokeStaticMethod(str2, str, new Class[]{String.class, Integer.TYPE, cls, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, urlRequestBuilderImpl.b, Integer.valueOf(urlRequestBuilderImpl.h), urlRequestBuilderImpl.c, urlRequestBuilderImpl.d, Boolean.valueOf(urlRequestBuilderImpl.g), urlRequestBuilderImpl.e, urlRequestBuilderImpl.f, urlRequestBuilderImpl.i, urlRequestBuilderImpl.j, urlRequestBuilderImpl.k, urlRequestBuilderImpl.l);
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod(str2, str, new Class[]{String.class, Integer.TYPE, cls, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class}, urlRequestBuilderImpl.b, Integer.valueOf(urlRequestBuilderImpl.h), urlRequestBuilderImpl.c, urlRequestBuilderImpl.d, Boolean.valueOf(urlRequestBuilderImpl.g), urlRequestBuilderImpl.e, urlRequestBuilderImpl.f, urlRequestBuilderImpl.i);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod(str2, str, new Class[]{String.class, Integer.TYPE, cls, Executor.class, Boolean.TYPE, String.class, ArrayList.class}, urlRequestBuilderImpl.b, Integer.valueOf(urlRequestBuilderImpl.h), urlRequestBuilderImpl.c, urlRequestBuilderImpl.d, Boolean.valueOf(urlRequestBuilderImpl.g), urlRequestBuilderImpl.e, urlRequestBuilderImpl.f);
        }
        if (urlRequest == null) {
            urlRequest = (UrlRequest) b.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "UrlRequest_getX5UrlRequestProvider", new Class[]{String.class, Integer.TYPE, cls, Executor.class, Boolean.TYPE, String.class, ArrayList.class, String.class, byte[].class, String.class, String.class}, urlRequestBuilderImpl.b, Integer.valueOf(urlRequestBuilderImpl.h), urlRequestBuilderImpl.c, urlRequestBuilderImpl.d, Boolean.valueOf(urlRequestBuilderImpl.g), urlRequestBuilderImpl.e, urlRequestBuilderImpl.f, urlRequestBuilderImpl.i, urlRequestBuilderImpl.j, urlRequestBuilderImpl.k, urlRequestBuilderImpl.l);
        }
        if (urlRequest != null) {
            return urlRequest;
        }
        throw new NullPointerException("UrlRequest build fail");
    }

    public UrlRequestBuilderImpl disableCache() {
        this.g = true;
        return this;
    }

    public com.tencent.smtt.sdk.UrlRequestBuilderImpl setDns(java.lang.String r7, java.lang.String r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        if (r7 == 0) goto L_0x003b;
    L_0x0002:
        if (r8 == 0) goto L_0x003b;
    L_0x0004:
        r6.k = r7;
        r6.l = r8;
        r7 = com.tencent.smtt.sdk.w.a();	 Catch:{ Exception -> 0x003a }
        if (r7 == 0) goto L_0x003a;	 Catch:{ Exception -> 0x003a }
    L_0x000e:
        r8 = r7.b();	 Catch:{ Exception -> 0x003a }
        if (r8 == 0) goto L_0x003a;	 Catch:{ Exception -> 0x003a }
    L_0x0014:
        r7 = r7.c();	 Catch:{ Exception -> 0x003a }
        r7 = r7.b();	 Catch:{ Exception -> 0x003a }
        r8 = "com.tencent.smtt.net.X5UrlRequestProvider";	 Catch:{ Exception -> 0x003a }
        r0 = "setDns";	 Catch:{ Exception -> 0x003a }
        r1 = 2;	 Catch:{ Exception -> 0x003a }
        r2 = new java.lang.Class[r1];	 Catch:{ Exception -> 0x003a }
        r3 = java.lang.String.class;	 Catch:{ Exception -> 0x003a }
        r4 = 0;	 Catch:{ Exception -> 0x003a }
        r2[r4] = r3;	 Catch:{ Exception -> 0x003a }
        r3 = java.lang.String.class;	 Catch:{ Exception -> 0x003a }
        r5 = 1;	 Catch:{ Exception -> 0x003a }
        r2[r5] = r3;	 Catch:{ Exception -> 0x003a }
        r1 = new java.lang.Object[r1];	 Catch:{ Exception -> 0x003a }
        r3 = r6.k;	 Catch:{ Exception -> 0x003a }
        r1[r4] = r3;	 Catch:{ Exception -> 0x003a }
        r3 = r6.l;	 Catch:{ Exception -> 0x003a }
        r1[r5] = r3;	 Catch:{ Exception -> 0x003a }
        r7.invokeStaticMethod(r8, r0, r2, r1);	 Catch:{ Exception -> 0x003a }
    L_0x003a:
        return r6;
    L_0x003b:
        r7 = new java.lang.NullPointerException;
        r8 = "host and address are required.";
        r7.<init>(r8);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.UrlRequestBuilderImpl.setDns(java.lang.String, java.lang.String):com.tencent.smtt.sdk.UrlRequestBuilderImpl");
    }

    public Builder setHttpMethod(String str) {
        if (str != null) {
            this.e = str;
            return this;
        }
        throw new NullPointerException("Method is required.");
    }

    public UrlRequestBuilderImpl setPriority(int i) {
        this.h = i;
        return this;
    }

    public Builder setRequestBody(String str) {
        if (str != null) {
            this.i = str;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }

    public Builder setRequestBodyBytes(byte[] bArr) {
        if (bArr != null) {
            this.j = bArr;
            return this;
        }
        throw new NullPointerException("Body is required.");
    }
}
