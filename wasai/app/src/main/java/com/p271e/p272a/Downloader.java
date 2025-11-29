package com.p271e.p272a;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.e.a.j */
/* loaded from: classes.dex */
public interface Downloader {
    /* renamed from: a */
    C2984a mo10102a(Uri uri, int i) throws IOException;

    /* compiled from: Downloader.java */
    /* renamed from: com.e.a.j$b */
    /* loaded from: classes.dex */
    public static class C2985b extends IOException {

        /* renamed from: a */
        final boolean f14679a;

        /* renamed from: b */
        final int f14680b;

        public C2985b(String str, int i, int i2) {
            super(str);
            this.f14679a = NetworkPolicy.m10104c(i);
            this.f14680b = i2;
        }
    }

    /* compiled from: Downloader.java */
    /* renamed from: com.e.a.j$a */
    /* loaded from: classes.dex */
    public static class C2984a {

        /* renamed from: a */
        final InputStream f14675a;

        /* renamed from: b */
        final Bitmap f14676b;

        /* renamed from: c */
        final boolean f14677c;

        /* renamed from: d */
        final long f14678d;

        public C2984a(InputStream inputStream, boolean z, long j) {
            if (inputStream != null) {
                this.f14675a = inputStream;
                this.f14676b = null;
                this.f14677c = z;
                this.f14678d = j;
                return;
            }
            throw new IllegalArgumentException("Stream may not be null.");
        }

        /* renamed from: a */
        public InputStream m10126a() {
            return this.f14675a;
        }

        @Deprecated
        /* renamed from: b */
        public Bitmap m10125b() {
            return this.f14676b;
        }

        /* renamed from: c */
        public long m10124c() {
            return this.f14678d;
        }
    }
}
