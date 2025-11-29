package tencent.p522q2;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;
import tencent.p336k2.BitmapPool;
import tencent.p584s2.DrawableResource;
import tencent.p584s2.ResourceDrawableDecoder;

/* renamed from: tencent.q2.y */
/* loaded from: classes.dex */
public class ResourceBitmapDecoder implements ResourceDecoder<Uri, Bitmap> {

    /* renamed from: a */
    public final ResourceDrawableDecoder f17647a;

    /* renamed from: b */
    public final BitmapPool f17648b;

    public ResourceBitmapDecoder(ResourceDrawableDecoder dVar, BitmapPool dVar2) {
        this.f17647a = dVar;
        this.f17648b = dVar2;
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo3134a(Uri uri, int i, int i2, Options oVar) {
        Resource c = this.f17647a.m3588c(uri);
        if (c == null) {
            return null;
        }
        return DrawableToBitmapConverter.m4751a(this.f17648b, (Drawable) ((DrawableResource) c).get(), i, i2);
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public boolean mo3133b(Uri uri, Options oVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
