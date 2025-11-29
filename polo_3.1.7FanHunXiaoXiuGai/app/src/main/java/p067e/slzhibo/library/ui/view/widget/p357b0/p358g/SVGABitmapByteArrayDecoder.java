package p067e.slzhibo.library.ui.view.widget.p357b0.p358g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.lzy.okgo.cache.CacheEntity;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.t.a.h.f.k.b0.g.b */
/* loaded from: classes2.dex */
public final class SVGABitmapByteArrayDecoder extends SVGABitmapDecoder<byte[]> {

    /* renamed from: a */
    public static final SVGABitmapByteArrayDecoder f19090a = new SVGABitmapByteArrayDecoder();

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Bitmap mo2802a(byte[] bArr, BitmapFactory.Options options) {
        Intrinsics.m373b(bArr, CacheEntity.DATA);
        Intrinsics.m373b(options, "ops");
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
    }
}
