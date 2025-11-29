package d.b.a.q.r.h;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import d.b.a.q.k;
import d.b.a.q.p.u;
import d.b.a.q.p.z.e;
import d.b.a.q.r.c.t;
import d.b.a.w.j;

/* compiled from: BitmapDrawableTranscoder.java */
/* loaded from: classes.dex */
public class b implements e<Bitmap, BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final Resources f7078a;

    public b(@g0 Context context) {
        this(context.getResources());
    }

    @Override // d.b.a.q.r.h.e
    @h0
    public u<BitmapDrawable> a(@g0 u<Bitmap> uVar, @g0 k kVar) {
        return t.a(this.f7078a, uVar);
    }

    @Deprecated
    public b(@g0 Resources resources, e eVar) {
        this(resources);
    }

    public b(@g0 Resources resources) {
        this.f7078a = (Resources) j.a(resources);
    }
}
