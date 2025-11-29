package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.p */
/* loaded from: classes.dex */
public final class DummyDataSource implements DataSource {

    /* renamed from: a */
    public static final DummyDataSource f20313a = new DummyDataSource();

    /* renamed from: b */
    public static final DataSource.AbstractC2848a f20314b = new DataSource.AbstractC2848a() { // from class: com.google.android.exoplayer2.upstream.p.1
        @Override // com.google.android.exoplayer2.upstream.DataSource.AbstractC2848a
        /* renamed from: a */
        public DataSource mo23015a() {
            return new DummyDataSource();
        }
    };

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws IOException {
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return null;
    }

    private DummyDataSource() {
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws IOException {
        throw new IOException("Dummy source");
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws IOException {
        throw new UnsupportedOperationException();
    }
}
