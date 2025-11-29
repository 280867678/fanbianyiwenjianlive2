package tencent.p522q2;

import android.graphics.Bitmap;
import java.util.Objects;
import tencent.p118d3.C1479j;
import tencent.p305j2.Initializable;
import tencent.p305j2.Resource;
import tencent.p336k2.BitmapPool;

/* renamed from: tencent.q2.e */
/* loaded from: classes.dex */
public class BitmapResource implements Resource<Bitmap>, Initializable {

    /* renamed from: a */
    public final Bitmap f17580a;

    /* renamed from: b */
    public final BitmapPool f17581b;

    public BitmapResource(Bitmap bitmap, BitmapPool dVar) {
        Objects.requireNonNull(bitmap, "Bitmap must not be null");
        this.f17580a = bitmap;
        Objects.requireNonNull(dVar, "BitmapPool must not be null");
        this.f17581b = dVar;
    }

    /* renamed from: d */
    public static BitmapResource m4775d(Bitmap bitmap, BitmapPool dVar) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapResource(bitmap, dVar);
    }

    @Override // tencent.p305j2.Initializable
    /* renamed from: a */
    public void mo3145a() {
        this.f17580a.prepareToDraw();
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: b */
    public Class<Bitmap> mo3144b() {
        return Bitmap.class;
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: c */
    public void mo3143c() {
        this.f17581b.mo4750e(this.f17580a);
    }

    @Override // tencent.p305j2.Resource
    public Bitmap get() {
        return this.f17580a;
    }

    @Override // tencent.p305j2.Resource
    public int getSize() {
        return C1479j.m9253d(this.f17580a);
    }
}
