package com.alipay.sdk.p204e;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.net.URL;

/* renamed from: com.alipay.sdk.e.a */
/* loaded from: classes.dex */
public final class C1902a {

    /* renamed from: a */
    public String f8268a;

    /* renamed from: b */
    private Context f8269b;

    public C1902a(Context context, String str) {
        if (context != null) {
            this.f8269b = context.getApplicationContext();
        } else {
            this.f8269b = context;
        }
        this.f8268a = str;
    }

    /* renamed from: a */
    private URL m16436a() {
        try {
            return new URL(this.f8268a);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3 A[Catch: Throwable -> 0x0111, TryCatch #1 {Throwable -> 0x0111, blocks: (B:5:0x0014, B:7:0x0020, B:9:0x0026, B:12:0x0030, B:14:0x0036, B:16:0x0051, B:18:0x005d, B:20:0x0063, B:22:0x0069, B:24:0x006f, B:26:0x0079, B:29:0x0082, B:31:0x0089, B:34:0x008d, B:35:0x00ba, B:37:0x00c3, B:38:0x00c7, B:40:0x00cd, B:41:0x00d7, B:43:0x00e4, B:45:0x00e7, B:47:0x00eb, B:48:0x00f6, B:50:0x00fe, B:52:0x0101, B:54:0x0105), top: B:65:0x0014 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.apache.http.HttpResponse m16435a(byte[] r7, java.util.List<org.apache.http.Header> r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p204e.C1902a.m16435a(byte[], java.util.List):org.apache.http.HttpResponse");
    }

    /* renamed from: b */
    private NetworkInfo m16434b() {
        try {
            return ((ConnectivityManager) this.f8269b.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private String m16433c() {
        try {
            NetworkInfo b = m16434b();
            return (b == null || !b.isAvailable()) ? "none" : b.getType() == 1 ? "wifi" : b.getExtraInfo().toLowerCase();
        } catch (Exception unused) {
            return "none";
        }
    }
}
