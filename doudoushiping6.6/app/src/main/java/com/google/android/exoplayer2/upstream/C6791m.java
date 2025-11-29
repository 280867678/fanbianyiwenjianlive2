package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.m */
/* loaded from: classes4.dex */
public final class C6791m implements AbstractC6782h {

    /* renamed from: a */
    private static final String f22390a = "DefaultDataSource";

    /* renamed from: b */
    private static final String f22391b = "asset";

    /* renamed from: c */
    private static final String f22392c = "content";

    /* renamed from: d */
    private static final String f22393d = "rtmp";

    /* renamed from: e */
    private static final String f22394e = "rawresource";

    /* renamed from: f */
    private final Context f22395f;

    /* renamed from: g */
    private final AbstractC6805x<? super AbstractC6782h> f22396g;

    /* renamed from: h */
    private final AbstractC6782h f22397h;

    /* renamed from: i */
    private AbstractC6782h f22398i;

    /* renamed from: j */
    private AbstractC6782h f22399j;

    /* renamed from: k */
    private AbstractC6782h f22400k;

    /* renamed from: l */
    private AbstractC6782h f22401l;

    /* renamed from: m */
    private AbstractC6782h f22402m;

    /* renamed from: n */
    private AbstractC6782h f22403n;

    /* renamed from: o */
    private AbstractC6782h f22404o;

    public C6791m(Context context, AbstractC6805x<? super AbstractC6782h> xVar, String str, boolean z) {
        this(context, xVar, str, 8000, 8000, z);
    }

    public C6791m(Context context, AbstractC6805x<? super AbstractC6782h> xVar, String str, int i, int i2, boolean z) {
        this(context, xVar, new C6793o(str, null, xVar, i, i2, z, null));
    }

    public C6791m(Context context, AbstractC6805x<? super AbstractC6782h> xVar, AbstractC6782h hVar) {
        this.f22395f = context.getApplicationContext();
        this.f22396g = xVar;
        this.f22397h = (AbstractC6782h) C6808a.m47828a(hVar);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws IOException {
        C6808a.m47822b(this.f22404o == null);
        String scheme = jVar.f22351c.getScheme();
        if (C6812ad.m47787a(jVar.f22351c)) {
            if (jVar.f22351c.getPath().startsWith("/android_asset/")) {
                this.f22404o = m47884d();
            } else {
                this.f22404o = m47885c();
            }
        } else if (f22391b.equals(scheme)) {
            this.f22404o = m47884d();
        } else if ("content".equals(scheme)) {
            this.f22404o = m47883e();
        } else if (f22393d.equals(scheme)) {
            this.f22404o = m47882f();
        } else if ("data".equals(scheme)) {
            this.f22404o = m47881g();
        } else if ("rawresource".equals(scheme)) {
            this.f22404o = m47880h();
        } else {
            this.f22404o = this.f22397h;
        }
        return this.f22404o.mo47849a(jVar);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws IOException {
        return this.f22404o.mo47848a(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        AbstractC6782h hVar = this.f22404o;
        if (hVar == null) {
            return null;
        }
        return hVar.mo47847b();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws IOException {
        AbstractC6782h hVar = this.f22404o;
        if (hVar != null) {
            try {
                hVar.mo47850a();
            } finally {
                this.f22404o = null;
            }
        }
    }

    /* renamed from: c */
    private AbstractC6782h m47885c() {
        if (this.f22398i == null) {
            this.f22398i = new FileDataSource(this.f22396g);
        }
        return this.f22398i;
    }

    /* renamed from: d */
    private AbstractC6782h m47884d() {
        if (this.f22399j == null) {
            this.f22399j = new AssetDataSource(this.f22395f, this.f22396g);
        }
        return this.f22399j;
    }

    /* renamed from: e */
    private AbstractC6782h m47883e() {
        if (this.f22400k == null) {
            this.f22400k = new ContentDataSource(this.f22395f, this.f22396g);
        }
        return this.f22400k;
    }

    /* renamed from: f */
    private AbstractC6782h m47882f() {
        if (this.f22401l == null) {
            try {
                this.f22401l = (AbstractC6782h) Class.forName("com.google.android.exoplayer2.d.a.c").getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException unused) {
                Log.w(f22390a, "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.f22401l == null) {
                this.f22401l = this.f22397h;
            }
        }
        return this.f22401l;
    }

    /* renamed from: g */
    private AbstractC6782h m47881g() {
        if (this.f22402m == null) {
            this.f22402m = new C6779f();
        }
        return this.f22402m;
    }

    /* renamed from: h */
    private AbstractC6782h m47880h() {
        if (this.f22403n == null) {
            this.f22403n = new RawResourceDataSource(this.f22395f, this.f22396g);
        }
        return this.f22403n;
    }
}
