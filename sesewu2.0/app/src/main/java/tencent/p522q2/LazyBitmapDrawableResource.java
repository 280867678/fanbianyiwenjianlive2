package tencent.p522q2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.Objects;
import tencent.p305j2.Initializable;
import tencent.p305j2.Resource;

/* renamed from: tencent.q2.v */
/* loaded from: classes.dex */
public final class LazyBitmapDrawableResource implements Resource<BitmapDrawable>, Initializable {

    /* renamed from: a */
    public final Resources f17638a;

    /* renamed from: b */
    public final Resource<Bitmap> f17639b;

    public LazyBitmapDrawableResource(Resources resources, Resource<Bitmap> wVar) {
        Objects.requireNonNull(resources, "Argument must not be null");
        this.f17638a = resources;
        this.f17639b = wVar;
    }

    /* renamed from: d */
    public static Resource<BitmapDrawable> m4740d(Resources resources, Resource<Bitmap> wVar) {
        if (wVar == null) {
            return null;
        }
        return new LazyBitmapDrawableResource(resources, wVar);
    }

    @Override // tencent.p305j2.Initializable
    /* renamed from: a */
    public void mo3145a() {
        Resource<Bitmap> wVar = this.f17639b;
        if (wVar instanceof Initializable) {
            ((Initializable) wVar).mo3145a();
        }
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: b */
    public Class<BitmapDrawable> mo3144b() {
        return BitmapDrawable.class;
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: c */
    public void mo3143c() {
        this.f17639b.mo3143c();
    }

    @Override // tencent.p305j2.Resource
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f17638a, this.f17639b.get());
    }

    @Override // tencent.p305j2.Resource
    public int getSize() {
        return this.f17639b.getSize();
    }
}
