package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.h;
import java.io.IOException;

/* compiled from: DummyDataSource.java */
/* loaded from: classes.dex */
public final class p implements h {

    /* renamed from: b  reason: collision with root package name */
    public static final p f5593b = new p();

    /* renamed from: c  reason: collision with root package name */
    public static final h.a f5594c = new a();

    /* compiled from: DummyDataSource.java */
    /* loaded from: classes.dex */
    static class a implements h.a {
        a() {
        }

        @Override // com.google.android.exoplayer2.upstream.h.a
        public h b() {
            return new p(null);
        }
    }

    /* synthetic */ p(a aVar) {
        this();
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws IOException {
        throw new IOException("Dummy source");
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws IOException {
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        throw new UnsupportedOperationException();
    }

    private p() {
    }
}
