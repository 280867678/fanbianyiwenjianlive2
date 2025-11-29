package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p013c.p017b.p018a.p019a.p054o.C0998a;

/* loaded from: classes.dex */
public final class DummyDataSource implements DataSource {

    /* renamed from: a */
    public static final DummyDataSource f19204a = new DummyDataSource();

    /* renamed from: b */
    public static final DataSource.Factory f19205b = C0998a.f6923a;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        throw new IOException("DummyDataSource cannot be opened");
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public /* synthetic */ Map<String, List<String>> mo12515a() {
        return p013c.p017b.p018a.p019a.p054o.DataSource.m35929a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo25724a(TransferListener transferListener) {
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
