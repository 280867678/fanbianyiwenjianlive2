package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.io.IOException;

/* compiled from: DefaultDataSource.java */
/* loaded from: classes.dex */
public final class l implements h {
    private static final String l = "DefaultDataSource";
    private static final String m = "asset";
    private static final String n = "content";
    private static final String o = "rtmp";
    private static final String p = "rawresource";

    /* renamed from: b  reason: collision with root package name */
    private final Context f5581b;

    /* renamed from: c  reason: collision with root package name */
    private final w<? super h> f5582c;

    /* renamed from: d  reason: collision with root package name */
    private final h f5583d;
    private h e;
    private h f;
    private h g;
    private h h;
    private h i;
    private h j;
    private h k;

    public l(Context context, w<? super h> wVar, String str, boolean z) {
        this(context, wVar, str, 8000, 8000, z);
    }

    private h d() {
        if (this.f == null) {
            this.f = new AssetDataSource(this.f5581b, this.f5582c);
        }
        return this.f;
    }

    private h e() {
        if (this.g == null) {
            this.g = new ContentDataSource(this.f5581b, this.f5582c);
        }
        return this.g;
    }

    private h f() {
        if (this.i == null) {
            this.i = new f();
        }
        return this.i;
    }

    private h g() {
        if (this.e == null) {
            this.e = new FileDataSource(this.f5582c);
        }
        return this.e;
    }

    private h h() {
        if (this.j == null) {
            this.j = new RawResourceDataSource(this.f5581b, this.f5582c);
        }
        return this.j;
    }

    private h i() {
        if (this.h == null) {
            try {
                this.h = (h) Class.forName("com.google.android.exoplayer2.d0.a.c").getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException unused) {
                Log.w(l, "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.h == null) {
                this.h = this.f5583d;
            }
        }
        return this.h;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws IOException {
        a.b(this.k == null);
        String scheme = dataSpec.f5500a.getScheme();
        if (b0.b(dataSpec.f5500a)) {
            if (dataSpec.f5500a.getPath().startsWith("/android_asset/")) {
                this.k = d();
            } else {
                this.k = g();
            }
        } else if (m.equals(scheme)) {
            this.k = d();
        } else if ("content".equals(scheme)) {
            this.k = e();
        } else if (o.equals(scheme)) {
            this.k = i();
        } else if ("data".equals(scheme)) {
            this.k = f();
        } else if ("rawresource".equals(scheme)) {
            this.k = h();
        } else {
            this.k = this.f5583d;
        }
        return this.k.a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        h hVar = this.k;
        if (hVar == null) {
            return null;
        }
        return hVar.c();
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws IOException {
        h hVar = this.k;
        if (hVar != null) {
            try {
                hVar.close();
            } finally {
                this.k = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.k.read(bArr, i, i2);
    }

    public l(Context context, w<? super h> wVar, String str, int i, int i2, boolean z) {
        this(context, wVar, new n(str, null, wVar, i, i2, z, null));
    }

    public l(Context context, w<? super h> wVar, h hVar) {
        this.f5581b = context.getApplicationContext();
        this.f5582c = wVar;
        this.f5583d = (h) a.a(hVar);
    }
}
