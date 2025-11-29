package tencent.p522q2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import tencent.p212g2.EncodeStrategy;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceEncoder;
import tencent.p305j2.Resource;
import tencent.p336k2.BitmapPool;

/* renamed from: tencent.q2.b */
/* loaded from: classes.dex */
public class BitmapDrawableEncoder implements ResourceEncoder<BitmapDrawable> {

    /* renamed from: a */
    public final BitmapPool f17560a;

    /* renamed from: b */
    public final ResourceEncoder<Bitmap> f17561b;

    public BitmapDrawableEncoder(BitmapPool dVar, ResourceEncoder<Bitmap> rVar) {
        this.f17560a = dVar;
        this.f17561b = rVar;
    }

    @Override // tencent.p212g2.AbstractC2086d
    /* renamed from: a */
    public boolean mo3147a(Object obj, File file, Options oVar) {
        return this.f17561b.mo3147a(new BitmapResource(((BitmapDrawable) ((Resource) obj).get()).getBitmap(), this.f17560a), file, oVar);
    }

    @Override // tencent.p212g2.ResourceEncoder
    /* renamed from: b */
    public EncodeStrategy mo3146b(Options oVar) {
        return this.f17561b.mo3146b(oVar);
    }
}
