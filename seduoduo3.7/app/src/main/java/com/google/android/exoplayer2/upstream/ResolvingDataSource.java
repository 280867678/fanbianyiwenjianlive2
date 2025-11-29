package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ResolvingDataSource implements DataSource {

    /* renamed from: a */
    public final DataSource f19267a;

    /* renamed from: b */
    public final Resolver f19268b;

    /* renamed from: c */
    public boolean f19269c;

    /* loaded from: classes.dex */
    public static final class Factory implements DataSource.Factory {

        /* renamed from: a */
        public final DataSource.Factory f19270a;

        /* renamed from: b */
        public final Resolver f19271b;

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        public ResolvingDataSource createDataSource() {
            return new ResolvingDataSource(this.f19270a.createDataSource(), this.f19271b);
        }
    }

    /* loaded from: classes.dex */
    public interface Resolver {
        /* renamed from: a */
        Uri m25911a(Uri uri);

        /* renamed from: a */
        DataSpec m25910a(DataSpec dataSpec) throws IOException;
    }

    public ResolvingDataSource(DataSource dataSource, Resolver resolver) {
        this.f19267a = dataSource;
        this.f19268b = resolver;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo25724a(TransferListener transferListener) {
        Assertions.m25717a(transferListener);
        this.f19267a.mo25724a(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        if (this.f19269c) {
            this.f19269c = false;
            this.f19267a.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        Uri uri = this.f19267a.getUri();
        if (uri == null) {
            return null;
        }
        return this.f19268b.m25911a(uri);
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.f19267a.read(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        DataSpec a = this.f19268b.m25910a(dataSpec);
        this.f19269c = true;
        return this.f19267a.mo12514a(a);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        return this.f19267a.mo12515a();
    }
}
