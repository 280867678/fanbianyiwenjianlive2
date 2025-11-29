package e.t.a.h.f.k.b0.g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.lzy.okgo.cache.CacheEntity;

/* compiled from: SVGABitmapFileDecoder.kt */
/* loaded from: classes2.dex */
public final class d extends c<String> {

    /* renamed from: a  reason: collision with root package name */
    public static final d f13166a = new d();

    public Bitmap a(String str, BitmapFactory.Options options) {
        g.i.b.d.b(str, CacheEntity.DATA);
        g.i.b.d.b(options, "ops");
        return BitmapFactory.decodeFile(str, options);
    }
}
