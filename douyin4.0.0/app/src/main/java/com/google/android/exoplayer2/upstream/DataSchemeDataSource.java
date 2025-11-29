package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.IOException;
import java.net.URLDecoder;

/* renamed from: com.google.android.exoplayer2.upstream.f */
/* loaded from: classes.dex */
public final class DataSchemeDataSource implements DataSource {

    /* renamed from: a */
    public static final String f20225a = "data";

    /* renamed from: b */
    private DataSpec f20226b;

    /* renamed from: c */
    private int f20227c;

    /* renamed from: d */
    private byte[] f20228d;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws IOException {
        this.f20226b = dataSpec;
        Uri uri = dataSpec.f20028c;
        String scheme = uri.getScheme();
        if ("data".equals(scheme)) {
            String[] a = C2855ab.m22952a(uri.getSchemeSpecificPart(), ",");
            if (a.length == 2) {
                String str = a[1];
                if (a[0].contains(";base64")) {
                    try {
                        this.f20228d = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e) {
                        throw new ParserException("Error while parsing Base64 encoded string: " + str, e);
                    }
                } else {
                    this.f20228d = URLDecoder.decode(str, C2423C.f15175i).getBytes();
                }
                return this.f20228d.length;
            }
            throw new ParserException("Unexpected URI format: " + uri);
        }
        throw new ParserException("Unsupported scheme: " + scheme);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int length = this.f20228d.length - this.f20227c;
        if (length == 0) {
            return -1;
        }
        int min = Math.min(i2, length);
        System.arraycopy(this.f20228d, this.f20227c, bArr, i, min);
        this.f20227c += min;
        return min;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        DataSpec dataSpec = this.f20226b;
        if (dataSpec != null) {
            return dataSpec.f20028c;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws IOException {
        this.f20226b = null;
        this.f20228d = null;
    }
}
