package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.l */
/* loaded from: classes.dex */
public final class DefaultDataSource implements DataSource {

    /* renamed from: a */
    private static final String f20267a = "DefaultDataSource";

    /* renamed from: b */
    private static final String f20268b = "asset";

    /* renamed from: c */
    private static final String f20269c = "content";

    /* renamed from: d */
    private static final String f20270d = "rtmp";

    /* renamed from: e */
    private static final String f20271e = "rawresource";

    /* renamed from: f */
    private final Context f20272f;

    /* renamed from: g */
    private final TransferListener<? super DataSource> f20273g;

    /* renamed from: h */
    private final DataSource f20274h;

    /* renamed from: i */
    private DataSource f20275i;

    /* renamed from: j */
    private DataSource f20276j;

    /* renamed from: k */
    private DataSource f20277k;

    /* renamed from: l */
    private DataSource f20278l;

    /* renamed from: m */
    private DataSource f20279m;

    /* renamed from: n */
    private DataSource f20280n;

    /* renamed from: o */
    private DataSource f20281o;

    public DefaultDataSource(Context context, TransferListener<? super DataSource> wVar, String str, boolean z) {
        this(context, wVar, str, 8000, 8000, z);
    }

    public DefaultDataSource(Context context, TransferListener<? super DataSource> wVar, String str, int i, int i2, boolean z) {
        this(context, wVar, new DefaultHttpDataSource(str, null, wVar, i, i2, z, null));
    }

    public DefaultDataSource(Context context, TransferListener<? super DataSource> wVar, DataSource hVar) {
        this.f20272f = context.getApplicationContext();
        this.f20273g = wVar;
        this.f20274h = (DataSource) Assertions.m22991a(hVar);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws IOException {
        Assertions.m22985b(this.f20281o == null);
        String scheme = dataSpec.f20028c.getScheme();
        if (C2855ab.m22964a(dataSpec.f20028c)) {
            if (dataSpec.f20028c.getPath().startsWith("/android_asset/")) {
                this.f20281o = m23042d();
            } else {
                this.f20281o = m23043c();
            }
        } else if (f20268b.equals(scheme)) {
            this.f20281o = m23042d();
        } else if ("content".equals(scheme)) {
            this.f20281o = m23041e();
        } else if (f20270d.equals(scheme)) {
            this.f20281o = m23040f();
        } else if ("data".equals(scheme)) {
            this.f20281o = m23039g();
        } else if ("rawresource".equals(scheme)) {
            this.f20281o = m23038h();
        } else {
            this.f20281o = this.f20274h;
        }
        return this.f20281o.mo11334a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws IOException {
        return this.f20281o.mo11331a(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        DataSource hVar = this.f20281o;
        if (hVar == null) {
            return null;
        }
        return hVar.mo11330b();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws IOException {
        DataSource hVar = this.f20281o;
        if (hVar != null) {
            try {
                hVar.mo11335a();
            } finally {
                this.f20281o = null;
            }
        }
    }

    /* renamed from: c */
    private DataSource m23043c() {
        if (this.f20275i == null) {
            this.f20275i = new FileDataSource(this.f20273g);
        }
        return this.f20275i;
    }

    /* renamed from: d */
    private DataSource m23042d() {
        if (this.f20276j == null) {
            this.f20276j = new AssetDataSource(this.f20272f, this.f20273g);
        }
        return this.f20276j;
    }

    /* renamed from: e */
    private DataSource m23041e() {
        if (this.f20277k == null) {
            this.f20277k = new ContentDataSource(this.f20272f, this.f20273g);
        }
        return this.f20277k;
    }

    /* renamed from: f */
    private DataSource m23040f() {
        if (this.f20278l == null) {
            try {
                this.f20278l = (DataSource) Class.forName("com.google.android.exoplayer2.c.a.c").getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException unused) {
                Log.w(f20267a, "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.f20278l == null) {
                this.f20278l = this.f20274h;
            }
        }
        return this.f20278l;
    }

    /* renamed from: g */
    private DataSource m23039g() {
        if (this.f20279m == null) {
            this.f20279m = new DataSchemeDataSource();
        }
        return this.f20279m;
    }

    /* renamed from: h */
    private DataSource m23038h() {
        if (this.f20280n == null) {
            this.f20280n = new RawResourceDataSource(this.f20272f, this.f20273g);
        }
        return this.f20280n;
    }
}
