package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class DefaultDataSource implements DataSource {

    /* renamed from: a */
    public final Context f19163a;

    /* renamed from: b */
    public final List<TransferListener> f19164b = new ArrayList();

    /* renamed from: c */
    public final DataSource f19165c;
    @Nullable

    /* renamed from: d */
    public DataSource f19166d;
    @Nullable

    /* renamed from: e */
    public DataSource f19167e;
    @Nullable

    /* renamed from: f */
    public DataSource f19168f;
    @Nullable

    /* renamed from: g */
    public DataSource f19169g;
    @Nullable

    /* renamed from: h */
    public DataSource f19170h;
    @Nullable

    /* renamed from: i */
    public DataSource f19171i;
    @Nullable

    /* renamed from: j */
    public DataSource f19172j;
    @Nullable

    /* renamed from: k */
    public DataSource f19173k;

    public DefaultDataSource(Context context, DataSource dataSource) {
        this.f19163a = context.getApplicationContext();
        Assertions.m25717a(dataSource);
        this.f19165c = dataSource;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo25724a(TransferListener transferListener) {
        Assertions.m25717a(transferListener);
        this.f19165c.mo25724a(transferListener);
        this.f19164b.add(transferListener);
        m25974a(this.f19166d, transferListener);
        m25974a(this.f19167e, transferListener);
        m25974a(this.f19168f, transferListener);
        m25974a(this.f19169g, transferListener);
        m25974a(this.f19170h, transferListener);
        m25974a(this.f19171i, transferListener);
        m25974a(this.f19172j, transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        DataSource dataSource = this.f19173k;
        if (dataSource != null) {
            try {
                dataSource.close();
            } finally {
                this.f19173k = null;
            }
        }
    }

    /* renamed from: e */
    public final DataSource m25973e() {
        if (this.f19167e == null) {
            this.f19167e = new AssetDataSource(this.f19163a);
            m25975a(this.f19167e);
        }
        return this.f19167e;
    }

    /* renamed from: f */
    public final DataSource m25972f() {
        if (this.f19168f == null) {
            this.f19168f = new ContentDataSource(this.f19163a);
            m25975a(this.f19168f);
        }
        return this.f19168f;
    }

    /* renamed from: g */
    public final DataSource m25971g() {
        if (this.f19171i == null) {
            this.f19171i = new DataSchemeDataSource();
            m25975a(this.f19171i);
        }
        return this.f19171i;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        DataSource dataSource = this.f19173k;
        if (dataSource == null) {
            return null;
        }
        return dataSource.getUri();
    }

    /* renamed from: h */
    public final DataSource m25970h() {
        if (this.f19166d == null) {
            this.f19166d = new FileDataSource();
            m25975a(this.f19166d);
        }
        return this.f19166d;
    }

    /* renamed from: i */
    public final DataSource m25969i() {
        if (this.f19172j == null) {
            this.f19172j = new RawResourceDataSource(this.f19163a);
            m25975a(this.f19172j);
        }
        return this.f19172j;
    }

    /* renamed from: j */
    public final DataSource m25968j() {
        if (this.f19169g == null) {
            try {
                this.f19169g = (DataSource) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                m25975a(this.f19169g);
            } catch (ClassNotFoundException unused) {
                Log.m25592d("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.f19169g == null) {
                this.f19169g = this.f19165c;
            }
        }
        return this.f19169g;
    }

    /* renamed from: k */
    public final DataSource m25967k() {
        if (this.f19170h == null) {
            this.f19170h = new UdpDataSource();
            m25975a(this.f19170h);
        }
        return this.f19170h;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        DataSource dataSource = this.f19173k;
        Assertions.m25717a(dataSource);
        return dataSource.read(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        Assertions.m25710b(this.f19173k == null);
        String scheme = dataSpec.f19106a.getScheme();
        if (Util.m25280c(dataSpec.f19106a)) {
            String path = dataSpec.f19106a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f19173k = m25970h();
            } else {
                this.f19173k = m25973e();
            }
        } else if ("asset".equals(scheme)) {
            this.f19173k = m25973e();
        } else if ("content".equals(scheme)) {
            this.f19173k = m25972f();
        } else if ("rtmp".equals(scheme)) {
            this.f19173k = m25968j();
        } else if ("udp".equals(scheme)) {
            this.f19173k = m25967k();
        } else if ("data".equals(scheme)) {
            this.f19173k = m25971g();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f19173k = m25969i();
        } else {
            this.f19173k = this.f19165c;
        }
        return this.f19173k.mo12514a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        DataSource dataSource = this.f19173k;
        return dataSource == null ? Collections.emptyMap() : dataSource.mo12515a();
    }

    /* renamed from: a */
    public final void m25975a(DataSource dataSource) {
        for (int i = 0; i < this.f19164b.size(); i++) {
            dataSource.mo25724a(this.f19164b.get(i));
        }
    }

    /* renamed from: a */
    public final void m25974a(@Nullable DataSource dataSource, TransferListener transferListener) {
        if (dataSource != null) {
            dataSource.mo25724a(transferListener);
        }
    }
}
