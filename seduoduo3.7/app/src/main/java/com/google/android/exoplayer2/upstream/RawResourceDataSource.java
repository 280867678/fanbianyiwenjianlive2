package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class RawResourceDataSource extends BaseDataSource {

    /* renamed from: e */
    public final Resources f19260e;

    /* renamed from: f */
    public final String f19261f;
    @Nullable

    /* renamed from: g */
    public Uri f19262g;
    @Nullable

    /* renamed from: h */
    public AssetFileDescriptor f19263h;
    @Nullable

    /* renamed from: i */
    public InputStream f19264i;

    /* renamed from: j */
    public long f19265j;

    /* renamed from: k */
    public boolean f19266k;

    /* loaded from: classes.dex */
    public static class RawResourceDataSourceException extends IOException {
        public RawResourceDataSourceException(String str) {
            super(str);
        }

        public RawResourceDataSourceException(Throwable th) {
            super(th);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f19260e = context.getResources();
        this.f19261f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("rawresource:///");
        sb.append(i);
        return Uri.parse(sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
        if (r1.matches("\\d+") != false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015c  */
    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo12514a(com.google.android.exoplayer2.upstream.DataSpec r14) throws com.google.android.exoplayer2.upstream.RawResourceDataSource.RawResourceDataSourceException {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.RawResourceDataSource.mo12514a(com.google.android.exoplayer2.upstream.DataSpec):long");
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws RawResourceDataSourceException {
        this.f19262g = null;
        try {
            try {
                if (this.f19264i != null) {
                    this.f19264i.close();
                }
                this.f19264i = null;
                try {
                    try {
                        if (this.f19263h != null) {
                            this.f19263h.close();
                        }
                    } catch (IOException e) {
                        throw new RawResourceDataSourceException(e);
                    }
                } finally {
                    this.f19263h = null;
                    if (this.f19266k) {
                        this.f19266k = false;
                        m26015e();
                    }
                }
            } catch (IOException e2) {
                throw new RawResourceDataSourceException(e2);
            }
        } catch (Throwable th) {
            this.f19264i = null;
            try {
                try {
                    if (this.f19263h != null) {
                        this.f19263h.close();
                    }
                    this.f19263h = null;
                    if (this.f19266k) {
                        this.f19266k = false;
                        m26015e();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new RawResourceDataSourceException(e3);
                }
            } finally {
                this.f19263h = null;
                if (this.f19266k) {
                    this.f19266k = false;
                    m26015e();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19262g;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws RawResourceDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f19265j;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new RawResourceDataSourceException(e);
            }
        }
        InputStream inputStream = this.f19264i;
        Util.m25335a(inputStream);
        int read = inputStream.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f19265j;
            if (j2 != -1) {
                this.f19265j = j2 - read;
            }
            m26018a(read);
            return read;
        } else if (this.f19265j == -1) {
            return -1;
        } else {
            throw new RawResourceDataSourceException(new EOFException());
        }
    }
}
