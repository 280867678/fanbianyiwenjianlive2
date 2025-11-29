package e.t.a.h.f.k.b0.g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.lzy.okgo.cache.CacheEntity;
import g.i.b.d;

/* compiled from: SVGABitmapByteArrayDecoder.kt */
/* loaded from: classes2.dex */
public final class b extends c<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public static final b f13165a = new b();

    public Bitmap a(byte[] bArr, BitmapFactory.Options options) {
        d.b(bArr, CacheEntity.DATA);
        d.b(options, "ops");
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
    }
}
