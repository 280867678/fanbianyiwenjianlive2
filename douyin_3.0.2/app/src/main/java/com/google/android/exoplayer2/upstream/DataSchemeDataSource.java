package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.IOException;
import java.net.URLDecoder;

/* renamed from: com.google.android.exoplayer2.upstream.f */
/* loaded from: classes.dex */
public final class DataSchemeDataSource implements DataSource {

    /* renamed from: a */
    public static final String f18199a = "data";

    /* renamed from: b */
    private DataSpec f18200b;

    /* renamed from: c */
    private int f18201c;

    /* renamed from: d */
    private byte[] f18202d;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws IOException {
        this.f18200b = dataSpec;
        Uri uri = dataSpec.f18002c;
        String scheme = uri.getScheme();
        if ("data".equals(scheme)) {
            String[] a = C2493ab.m20367a(uri.getSchemeSpecificPart(), ",");
            if (a.length == 2) {
                String str = a[1];
                if (a[0].contains(";base64")) {
                    try {
                        this.f18202d = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e) {
                        throw new ParserException("Error while parsing Base64 encoded string: " + str, e);
                    }
                } else {
                    this.f18202d = URLDecoder.decode(str, C2061C.f13149i).getBytes();
                }
                return this.f18202d.length;
            }
            throw new ParserException("Unexpected URI format: " + uri);
        }
        throw new ParserException("Unsupported scheme: " + scheme);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int length = this.f18202d.length - this.f18201c;
        if (length == 0) {
            return -1;
        }
        int min = Math.min(i2, length);
        System.arraycopy(this.f18202d, this.f18201c, bArr, i, min);
        this.f18201c += min;
        return min;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        DataSpec dataSpec = this.f18200b;
        if (dataSpec != null) {
            return dataSpec.f18002c;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws IOException {
        this.f18200b = null;
        this.f18202d = null;
    }
}
