package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.C6812ad;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.net.URLDecoder;

/* renamed from: com.google.android.exoplayer2.upstream.f */
/* loaded from: classes4.dex */
public final class C6779f implements AbstractC6782h {

    /* renamed from: a */
    public static final String f22339a = "data";

    /* renamed from: b */
    private C6785j f22340b;

    /* renamed from: c */
    private int f22341c;

    /* renamed from: d */
    private byte[] f22342d;

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws IOException {
        this.f22340b = jVar;
        Uri uri = jVar.f22351c;
        String scheme = uri.getScheme();
        if ("data".equals(scheme)) {
            String[] a = C6812ad.m47775a(uri.getSchemeSpecificPart(), C16737c.f52602r);
            if (a.length == 2) {
                String str = a[1];
                if (a[0].contains(";base64")) {
                    try {
                        this.f22342d = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e) {
                        throw new ParserException("Error while parsing Base64 encoded string: " + str, e);
                    }
                } else {
                    this.f22342d = URLDecoder.decode(str, C6011c.f17781i).getBytes();
                }
                return this.f22342d.length;
            }
            throw new ParserException("Unexpected URI format: " + uri);
        }
        throw new ParserException("Unsupported scheme: " + scheme);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int length = this.f22342d.length - this.f22341c;
        if (length == 0) {
            return -1;
        }
        int min = Math.min(i2, length);
        System.arraycopy(this.f22342d, this.f22341c, bArr, i, min);
        this.f22341c += min;
        return min;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        C6785j jVar = this.f22340b;
        if (jVar != null) {
            return jVar.f22351c;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws IOException {
        this.f22340b = null;
        this.f22342d = null;
    }
}
