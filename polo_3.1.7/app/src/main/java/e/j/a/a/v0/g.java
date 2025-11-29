package e.j.a.a.v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import android.util.Base64;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.google.android.exoplayer2.ParserException;
import com.lzy.okgo.cache.CacheEntity;
import e.j.a.a.w0.i0;
import java.io.IOException;
import java.net.URLDecoder;

/* compiled from: DataSchemeDataSource.java */
/* loaded from: classes.dex */
public final class g extends f {
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public l f10741e;

    /* renamed from: f  reason: collision with root package name */
    public int f10742f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public byte[] f10743g;

    public g() {
        super(false);
    }

    @Override // e.j.a.a.v0.j
    public long a(l lVar) throws IOException {
        b(lVar);
        this.f10741e = lVar;
        Uri uri = lVar.f10750a;
        String scheme = uri.getScheme();
        if (CacheEntity.DATA.equals(scheme)) {
            String[] a2 = i0.a(uri.getSchemeSpecificPart(), ",");
            if (a2.length == 2) {
                String str = a2[1];
                if (a2[0].contains(DataUrlLoader.BASE64_TAG)) {
                    try {
                        this.f10743g = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e2) {
                        throw new ParserException("Error while parsing Base64 encoded string: " + str, e2);
                    }
                } else {
                    this.f10743g = i0.c(URLDecoder.decode(str, "US-ASCII"));
                }
                c(lVar);
                return this.f10743g.length;
            }
            throw new ParserException("Unexpected URI format: " + uri);
        }
        throw new ParserException("Unsupported scheme: " + scheme);
    }

    @Override // e.j.a.a.v0.j
    @Nullable
    public Uri b() {
        l lVar = this.f10741e;
        if (lVar != null) {
            return lVar.f10750a;
        }
        return null;
    }

    @Override // e.j.a.a.v0.j
    public void close() throws IOException {
        if (this.f10743g != null) {
            this.f10743g = null;
            c();
        }
        this.f10741e = null;
    }

    @Override // e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        int length = this.f10743g.length - this.f10742f;
        if (length == 0) {
            return -1;
        }
        int min = Math.min(i3, length);
        System.arraycopy(this.f10743g, this.f10742f, bArr, i2, min);
        this.f10742f += min;
        a(min);
        return min;
    }
}
