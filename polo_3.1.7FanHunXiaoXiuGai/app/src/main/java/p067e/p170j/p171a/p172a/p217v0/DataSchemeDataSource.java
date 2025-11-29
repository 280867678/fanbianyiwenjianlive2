package p067e.p170j.p171a.p172a.p217v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import android.util.Base64;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.google.android.exoplayer2.ParserException;
import com.lzy.okgo.cache.CacheEntity;
import java.io.IOException;
import java.net.URLDecoder;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.v0.g */
/* loaded from: classes.dex */
public final class DataSchemeDataSource extends BaseDataSource {
    @Nullable

    /* renamed from: e */
    public DataSpec f16286e;

    /* renamed from: f */
    public int f16287f;
    @Nullable

    /* renamed from: g */
    public byte[] f16288g;

    public DataSchemeDataSource() {
        super(false);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws IOException {
        m6470b(lVar);
        this.f16286e = lVar;
        Uri uri = lVar.f16295a;
        String scheme = uri.getScheme();
        if (CacheEntity.DATA.equals(scheme)) {
            String[] a = C4643i0.m6260a(uri.getSchemeSpecificPart(), ",");
            if (a.length == 2) {
                String str = a[1];
                if (a[0].contains(DataUrlLoader.BASE64_TAG)) {
                    try {
                        this.f16288g = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e) {
                        throw new ParserException("Error while parsing Base64 encoded string: " + str, e);
                    }
                } else {
                    this.f16288g = C4643i0.m6231c(URLDecoder.decode(str, "US-ASCII"));
                }
                m6468c(lVar);
                return this.f16288g.length;
            }
            throw new ParserException("Unexpected URI format: " + uri);
        }
        throw new ParserException("Unsupported scheme: " + scheme);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        DataSpec lVar = this.f16286e;
        if (lVar != null) {
            return lVar.f16295a;
        }
        return null;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws IOException {
        if (this.f16288g != null) {
            this.f16288g = null;
            m6469c();
        }
        this.f16286e = null;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int length = this.f16288g.length - this.f16287f;
        if (length == 0) {
            return -1;
        }
        int min = Math.min(i2, length);
        System.arraycopy(this.f16288g, this.f16287f, bArr, i, min);
        this.f16287f += min;
        m6471a(min);
        return min;
    }
}
