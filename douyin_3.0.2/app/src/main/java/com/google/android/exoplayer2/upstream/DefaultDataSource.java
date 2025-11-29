package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.l */
/* loaded from: classes.dex */
public final class DefaultDataSource implements DataSource {

    /* renamed from: a */
    private static final String f18241a = "DefaultDataSource";

    /* renamed from: b */
    private static final String f18242b = "asset";

    /* renamed from: c */
    private static final String f18243c = "content";

    /* renamed from: d */
    private static final String f18244d = "rtmp";

    /* renamed from: e */
    private static final String f18245e = "rawresource";

    /* renamed from: f */
    private final Context f18246f;

    /* renamed from: g */
    private final TransferListener<? super DataSource> f18247g;

    /* renamed from: h */
    private final DataSource f18248h;

    /* renamed from: i */
    private DataSource f18249i;

    /* renamed from: j */
    private DataSource f18250j;

    /* renamed from: k */
    private DataSource f18251k;

    /* renamed from: l */
    private DataSource f18252l;

    /* renamed from: m */
    private DataSource f18253m;

    /* renamed from: n */
    private DataSource f18254n;

    /* renamed from: o */
    private DataSource f18255o;

    public DefaultDataSource(Context context, TransferListener<? super DataSource> wVar, String str, boolean z) {
        this(context, wVar, str, 8000, 8000, z);
    }

    public DefaultDataSource(Context context, TransferListener<? super DataSource> wVar, String str, int i, int i2, boolean z) {
        this(context, wVar, new DefaultHttpDataSource(str, null, wVar, i, i2, z, null));
    }

    public DefaultDataSource(Context context, TransferListener<? super DataSource> wVar, DataSource hVar) {
        this.f18246f = context.getApplicationContext();
        this.f18247g = wVar;
        this.f18248h = (DataSource) Assertions.m20406a(hVar);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws IOException {
        Assertions.m20400b(this.f18255o == null);
        String scheme = dataSpec.f18002c.getScheme();
        if (C2493ab.m20379a(dataSpec.f18002c)) {
            if (dataSpec.f18002c.getPath().startsWith("/android_asset/")) {
                this.f18255o = m20457d();
            } else {
                this.f18255o = m20458c();
            }
        } else if (f18242b.equals(scheme)) {
            this.f18255o = m20457d();
        } else if ("content".equals(scheme)) {
            this.f18255o = m20456e();
        } else if (f18244d.equals(scheme)) {
            this.f18255o = m20455f();
        } else if ("data".equals(scheme)) {
            this.f18255o = m20454g();
        } else if ("rawresource".equals(scheme)) {
            this.f18255o = m20453h();
        } else {
            this.f18255o = this.f18248h;
        }
        return this.f18255o.mo9037a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws IOException {
        return this.f18255o.mo9034a(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        DataSource hVar = this.f18255o;
        if (hVar == null) {
            return null;
        }
        return hVar.mo9033b();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws IOException {
        DataSource hVar = this.f18255o;
        if (hVar != null) {
            try {
                hVar.mo9038a();
            } finally {
                this.f18255o = null;
            }
        }
    }

    /* renamed from: c */
    private DataSource m20458c() {
        if (this.f18249i == null) {
            this.f18249i = new FileDataSource(this.f18247g);
        }
        return this.f18249i;
    }

    /* renamed from: d */
    private DataSource m20457d() {
        if (this.f18250j == null) {
            this.f18250j = new AssetDataSource(this.f18246f, this.f18247g);
        }
        return this.f18250j;
    }

    /* renamed from: e */
    private DataSource m20456e() {
        if (this.f18251k == null) {
            this.f18251k = new ContentDataSource(this.f18246f, this.f18247g);
        }
        return this.f18251k;
    }

    /* renamed from: f */
    private DataSource m20455f() {
        if (this.f18252l == null) {
            try {
                this.f18252l = (DataSource) Class.forName("com.google.android.exoplayer2.c.a.c").getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException unused) {
                Log.w(f18241a, "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.f18252l == null) {
                this.f18252l = this.f18248h;
            }
        }
        return this.f18252l;
    }

    /* renamed from: g */
    private DataSource m20454g() {
        if (this.f18253m == null) {
            this.f18253m = new DataSchemeDataSource();
        }
        return this.f18253m;
    }

    /* renamed from: h */
    private DataSource m20453h() {
        if (this.f18254n == null) {
            this.f18254n = new RawResourceDataSource(this.f18246f, this.f18247g);
        }
        return this.f18254n;
    }
}
