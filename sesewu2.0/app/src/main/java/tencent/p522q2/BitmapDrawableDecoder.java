package tencent.p522q2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;

/* renamed from: tencent.q2.a */
/* loaded from: classes.dex */
public class BitmapDrawableDecoder<DataType> implements ResourceDecoder<DataType, BitmapDrawable> {

    /* renamed from: a */
    public final ResourceDecoder<DataType, Bitmap> f17554a;

    /* renamed from: b */
    public final Resources f17555b;

    public BitmapDrawableDecoder(Resources resources, ResourceDecoder<DataType, Bitmap> qVar) {
        this.f17555b = resources;
        this.f17554a = qVar;
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<BitmapDrawable> mo3134a(DataType datatype, int i, int i2, Options oVar) {
        return LazyBitmapDrawableResource.m4740d(this.f17555b, this.f17554a.mo3134a(datatype, i, i2, oVar));
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public boolean mo3133b(DataType datatype, Options oVar) {
        return this.f17554a.mo3133b(datatype, oVar);
    }
}
