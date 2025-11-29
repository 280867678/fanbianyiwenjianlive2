package com.google.android.exoplayer2.upstream.cache;

import android.support.p004v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ReusableBufferedOutputStream;
import com.google.android.exoplayer2.util.Util;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class CacheDataSink implements DataSink {

    /* renamed from: a */
    public final Cache f19290a;

    /* renamed from: b */
    public final long f19291b;

    /* renamed from: c */
    public final int f19292c;
    @Nullable

    /* renamed from: d */
    public DataSpec f19293d;

    /* renamed from: e */
    public long f19294e;
    @Nullable

    /* renamed from: f */
    public File f19295f;
    @Nullable

    /* renamed from: g */
    public OutputStream f19296g;

    /* renamed from: h */
    public long f19297h;

    /* renamed from: i */
    public long f19298i;

    /* renamed from: j */
    public ReusableBufferedOutputStream f19299j;

    /* loaded from: classes.dex */
    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    /* loaded from: classes.dex */
    public static final class Factory implements DataSink.Factory {

        /* renamed from: a */
        public Cache f19300a;

        /* renamed from: b */
        public long f19301b = 5242880;

        /* renamed from: c */
        public int f19302c = 20480;

        /* renamed from: a */
        public Factory m25898a(Cache cache) {
            this.f19300a = cache;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.DataSink.Factory
        /* renamed from: a */
        public DataSink mo25897a() {
            Cache cache = this.f19300a;
            Assertions.m25717a(cache);
            return new CacheDataSink(cache, this.f19301b, this.f19302c);
        }
    }

    public CacheDataSink(Cache cache, long j, int i) {
        Assertions.m25709b(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        if (i2 != 0 && j < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) {
            Log.m25592d("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        Assertions.m25717a(cache);
        this.f19290a = cache;
        this.f19291b = i2 == 0 ? Long.MAX_VALUE : j;
        this.f19292c = i;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo25725a(DataSpec dataSpec) throws CacheDataSinkException {
        Assertions.m25717a(dataSpec.f19114i);
        if (dataSpec.f19113h != -1 || !dataSpec.m26009b(2)) {
            this.f19293d = dataSpec;
            this.f19294e = dataSpec.m26009b(4) ? this.f19291b : Long.MAX_VALUE;
            this.f19298i = 0L;
            try {
                m25899b(dataSpec);
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        } else {
            this.f19293d = null;
        }
    }

    /* renamed from: b */
    public final void m25899b(DataSpec dataSpec) throws IOException {
        long j = dataSpec.f19113h;
        long j2 = -1;
        if (j != -1) {
            j2 = Math.min(j - this.f19298i, this.f19294e);
        }
        Cache cache = this.f19290a;
        String str = dataSpec.f19114i;
        Util.m25335a(str);
        this.f19295f = cache.mo25757a(str, dataSpec.f19112g + this.f19298i, j2);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f19295f);
        int i = this.f19292c;
        if (i > 0) {
            ReusableBufferedOutputStream reusableBufferedOutputStream = this.f19299j;
            if (reusableBufferedOutputStream == null) {
                this.f19299j = new ReusableBufferedOutputStream(fileOutputStream, i);
            } else {
                reusableBufferedOutputStream.m25459a(fileOutputStream);
            }
            this.f19296g = this.f19299j;
        } else {
            this.f19296g = fileOutputStream;
        }
        this.f19297h = 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void close() throws CacheDataSinkException {
        if (this.f19293d != null) {
            try {
                m25900a();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void write(byte[] bArr, int i, int i2) throws CacheDataSinkException {
        DataSpec dataSpec = this.f19293d;
        if (dataSpec != null) {
            int i3 = 0;
            while (i3 < i2) {
                try {
                    if (this.f19297h == this.f19294e) {
                        m25900a();
                        m25899b(dataSpec);
                    }
                    int min = (int) Math.min(i2 - i3, this.f19294e - this.f19297h);
                    OutputStream outputStream = this.f19296g;
                    Util.m25335a(outputStream);
                    outputStream.write(bArr, i + i3, min);
                    i3 += min;
                    long j = min;
                    this.f19297h += j;
                    this.f19298i += j;
                } catch (IOException e) {
                    throw new CacheDataSinkException(e);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m25900a() throws IOException {
        OutputStream outputStream = this.f19296g;
        if (outputStream != null) {
            try {
                outputStream.flush();
                Util.m25338a((Closeable) this.f19296g);
                this.f19296g = null;
                File file = this.f19295f;
                Util.m25335a(file);
                this.f19295f = null;
                this.f19290a.mo25760a(file, this.f19297h);
            } catch (Throwable th) {
                Util.m25338a((Closeable) this.f19296g);
                this.f19296g = null;
                File file2 = this.f19295f;
                Util.m25335a(file2);
                this.f19295f = null;
                file2.delete();
                throw th;
            }
        }
    }
}
