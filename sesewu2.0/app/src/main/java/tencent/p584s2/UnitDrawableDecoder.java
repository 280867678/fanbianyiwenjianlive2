package tencent.p584s2;

import android.graphics.drawable.Drawable;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;

/* renamed from: tencent.s2.e */
/* loaded from: classes.dex */
public class UnitDrawableDecoder implements ResourceDecoder<Drawable, Drawable> {
    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<Drawable> mo3134a(Drawable drawable, int i, int i2, Options oVar) {
        Drawable drawable2 = drawable;
        if (drawable2 != null) {
            return new NonOwnedDrawableResource(drawable2);
        }
        return null;
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo3133b(Drawable drawable, Options oVar) {
        return true;
    }
}
