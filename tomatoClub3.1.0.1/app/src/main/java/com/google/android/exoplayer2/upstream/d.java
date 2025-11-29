package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.a0;
import java.io.IOException;
import java.net.URLDecoder;

/* compiled from: DataSchemeDataSource.java */
/* loaded from: classes.dex */
public final class d implements e {
    private g a;
    private int b;
    private byte[] c;

    @Override // com.google.android.exoplayer2.upstream.e
    public long a(g gVar) throws IOException {
        this.a = gVar;
        Uri uri = gVar.a;
        String scheme = uri.getScheme();
        if (JThirdPlatFormInterface.KEY_DATA.equals(scheme)) {
            String[] a = a0.a(uri.getSchemeSpecificPart(), ",");
            if (a.length == 2) {
                String str = a[1];
                if (a[0].contains(";base64")) {
                    try {
                        this.c = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e) {
                        throw new ParserException("Error while parsing Base64 encoded string: " + str, e);
                    }
                } else {
                    this.c = URLDecoder.decode(str, "US-ASCII").getBytes();
                }
                return this.c.length;
            }
            throw new ParserException("Unexpected URI format: " + uri);
        }
        throw new ParserException("Unsupported scheme: " + scheme);
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public void close() throws IOException {
        this.a = null;
        this.c = null;
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int length = this.c.length - this.b;
        if (length == 0) {
            return -1;
        }
        int min = Math.min(i2, length);
        System.arraycopy(this.c, this.b, bArr, i, min);
        this.b += min;
        return min;
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public Uri a() {
        g gVar = this.a;
        if (gVar != null) {
            return gVar.a;
        }
        return null;
    }
}
