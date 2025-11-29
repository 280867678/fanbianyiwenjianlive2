package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import java.io.IOException;
import java.net.URLDecoder;

/* loaded from: classes.dex */
public final class DataSchemeDataSource extends BaseDataSource {
    @Nullable

    /* renamed from: e */
    public DataSpec f19101e;
    @Nullable

    /* renamed from: f */
    public byte[] f19102f;

    /* renamed from: g */
    public int f19103g;

    /* renamed from: h */
    public int f19104h;

    public DataSchemeDataSource() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        m26017b(dataSpec);
        this.f19101e = dataSpec;
        Uri uri = dataSpec.f19106a;
        String scheme = uri.getScheme();
        if (!"data".equals(scheme)) {
            String valueOf = String.valueOf(scheme);
            throw new ParserException(valueOf.length() != 0 ? "Unsupported scheme: ".concat(valueOf) : new String("Unsupported scheme: "));
        }
        String[] a = Util.m25330a(uri.getSchemeSpecificPart(), ",");
        if (a.length == 2) {
            String str = a[1];
            if (a[0].contains(";base64")) {
                try {
                    this.f19102f = Base64.decode(str, 0);
                } catch (IllegalArgumentException e) {
                    String valueOf2 = String.valueOf(str);
                    throw new ParserException(valueOf2.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(valueOf2) : new String("Error while parsing Base64 encoded string: "), e);
                }
            } else {
                this.f19102f = Util.m25278c(URLDecoder.decode(str, Charsets.f24388a.name()));
            }
            long j = dataSpec.f19112g;
            byte[] bArr = this.f19102f;
            if (j <= bArr.length) {
                this.f19103g = (int) j;
                this.f19104h = bArr.length - this.f19103g;
                long j2 = dataSpec.f19113h;
                if (j2 != -1) {
                    this.f19104h = (int) Math.min(this.f19104h, j2);
                }
                m26016c(dataSpec);
                long j3 = dataSpec.f19113h;
                return j3 != -1 ? j3 : this.f19104h;
            }
            this.f19102f = null;
            throw new DataSourceException(0);
        }
        String valueOf3 = String.valueOf(uri);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf3).length() + 23);
        sb.append("Unexpected URI format: ");
        sb.append(valueOf3);
        throw new ParserException(sb.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        if (this.f19102f != null) {
            this.f19102f = null;
            m26015e();
        }
        this.f19101e = null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        DataSpec dataSpec = this.f19101e;
        if (dataSpec != null) {
            return dataSpec.f19106a;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f19104h;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        byte[] bArr2 = this.f19102f;
        Util.m25335a(bArr2);
        System.arraycopy(bArr2, this.f19103g, bArr, i, min);
        this.f19103g += min;
        this.f19104h -= min;
        m26018a(min);
        return min;
    }
}
