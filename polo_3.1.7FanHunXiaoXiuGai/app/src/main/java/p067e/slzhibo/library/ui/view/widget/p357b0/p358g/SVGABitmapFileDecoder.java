package p067e.slzhibo.library.ui.view.widget.p357b0.p358g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.lzy.okgo.cache.CacheEntity;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.t.a.h.f.k.b0.g.d */
/* loaded from: classes2.dex */
public final class SVGABitmapFileDecoder extends SVGABitmapDecoder<String> {

    /* renamed from: a */
    public static final SVGABitmapFileDecoder f19091a = new SVGABitmapFileDecoder();

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Bitmap mo2802a(String str, BitmapFactory.Options options) {
        Intrinsics.m373b(str, CacheEntity.DATA);
        Intrinsics.m373b(options, "ops");
        return BitmapFactory.decodeFile(str, options);
    }
}
