package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.b0;
import java.io.IOException;
import java.net.URLDecoder;

/* compiled from: DataSchemeDataSource.java */
/* loaded from: classes.dex */
public final class f implements h {
    public static final String e = "data";

    /* renamed from: b  reason: collision with root package name */
    private DataSpec f5566b;

    /* renamed from: c  reason: collision with root package name */
    private int f5567c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f5568d;

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws IOException {
        this.f5566b = dataSpec;
        Uri uri = dataSpec.f5500a;
        String scheme = uri.getScheme();
        if ("data".equals(scheme)) {
            String[] a2 = b0.a(uri.getSchemeSpecificPart(), ",");
            if (a2.length == 2) {
                String str = a2[1];
                if (a2[0].contains(";base64")) {
                    try {
                        this.f5568d = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e2) {
                        throw new ParserException("Error while parsing Base64 encoded string: " + str, e2);
                    }
                } else {
                    this.f5568d = URLDecoder.decode(str, C.i).getBytes();
                }
                return this.f5568d.length;
            }
            throw new ParserException("Unexpected URI format: " + uri);
        }
        throw new ParserException("Unsupported scheme: " + scheme);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        DataSpec dataSpec = this.f5566b;
        if (dataSpec != null) {
            return dataSpec.f5500a;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws IOException {
        this.f5566b = null;
        this.f5568d = null;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int length = this.f5568d.length - this.f5567c;
        if (length == 0) {
            return -1;
        }
        int min = Math.min(i2, length);
        System.arraycopy(this.f5568d, this.f5567c, bArr, i, min);
        this.f5567c += min;
        return min;
    }
}
