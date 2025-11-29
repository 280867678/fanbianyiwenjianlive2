package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class IcyDataSource implements DataSource {

    /* renamed from: a */
    public final DataSource f16585a;

    /* renamed from: b */
    public final int f16586b;

    /* renamed from: c */
    public final Listener f16587c;

    /* renamed from: d */
    public final byte[] f16588d;

    /* renamed from: e */
    public int f16589e;

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo28082a(ParsableByteArray parsableByteArray);
    }

    public IcyDataSource(DataSource dataSource, int i, Listener listener) {
        Assertions.m25714a(i > 0);
        this.f16585a = dataSource;
        this.f16586b = i;
        this.f16587c = listener;
        this.f16588d = new byte[1];
        this.f16589e = i;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo25724a(TransferListener transferListener) {
        Assertions.m25717a(transferListener);
        this.f16585a.mo25724a(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: e */
    public final boolean m28209e() throws IOException {
        if (this.f16585a.read(this.f16588d, 0, 1) == -1) {
            return false;
        }
        int i = (this.f16588d[0] & 255) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int read = this.f16585a.read(bArr, i3, i2);
            if (read == -1) {
                return false;
            }
            i3 += read;
            i2 -= read;
        }
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        if (i > 0) {
            this.f16587c.mo28082a(new ParsableByteArray(bArr, i));
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f16585a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f16589e == 0) {
            if (!m28209e()) {
                return -1;
            }
            this.f16589e = this.f16586b;
        }
        int read = this.f16585a.read(bArr, i, Math.min(this.f16589e, i2));
        if (read != -1) {
            this.f16589e -= read;
        }
        return read;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        return this.f16585a.mo12515a();
    }
}
