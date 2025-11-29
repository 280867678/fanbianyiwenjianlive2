package com;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: ۢۖۖۢۖۢۢۖۖۖۢۖۢۖۖۢۢۖۢۖۢۖۢۖۖۖۖۖۖۖ */
/* renamed from: com.rh */
/* loaded from: classes6.dex */
public final class C11454rh {

    /* renamed from: a */
    public final String f39177a;

    /* renamed from: b */
    public final long[] f39178b;

    /* renamed from: c */
    public File[] f39179c;

    /* renamed from: d */
    public File[] f39180d;

    /* renamed from: e */
    public boolean f39181e;

    /* renamed from: f */
    public C11453rg f39182f;

    /* renamed from: g */
    public long f39183g;

    /* renamed from: h */
    public final /* synthetic */ C11456rj f39184h;

    public /* synthetic */ C11454rh(C11456rj rjVar, String str, CallableC11451re reVar) {
        this.f39184h = rjVar;
        this.f39177a = str;
        int i = rjVar.f39192g;
        this.f39178b = new long[i];
        this.f39179c = new File[i];
        this.f39180d = new File[i];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i2 = 0; i2 < rjVar.f39192g; i2++) {
            sb.append(i2);
            this.f39179c[i2] = new File(rjVar.f39186a, sb.toString());
            sb.append(".tmp");
            this.f39180d[i2] = new File(rjVar.f39186a, sb.toString());
            sb.setLength(length);
        }
    }

    /* renamed from: a */
    public final IOException m33530a(String[] strArr) {
        StringBuilder a = C7565hQ.m44562a("unexpected journal line: ");
        a.append(Arrays.toString(strArr));
        throw new IOException(a.toString());
    }

    /* renamed from: a */
    public String m33531a() {
        long[] jArr;
        StringBuilder sb = new StringBuilder();
        for (long j : this.f39178b) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }
}
