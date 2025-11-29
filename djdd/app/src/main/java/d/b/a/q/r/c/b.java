package d.b.a.q.r.c;

import a.b.a.g0;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import d.b.a.q.c;
import d.b.a.q.k;
import d.b.a.q.m;
import d.b.a.q.p.u;
import d.b.a.q.p.z.e;
import java.io.File;

/* compiled from: BitmapDrawableEncoder.java */
/* loaded from: classes.dex */
public class b implements m<BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final e f6929a;

    /* renamed from: b  reason: collision with root package name */
    private final m<Bitmap> f6930b;

    public b(e eVar, m<Bitmap> mVar) {
        this.f6929a = eVar;
        this.f6930b = mVar;
    }

    public boolean a(@g0 u<BitmapDrawable> uVar, @g0 File file, @g0 k kVar) {
        return this.f6930b.a(new f(uVar.get().getBitmap(), this.f6929a), file, kVar);
    }

    @Override // d.b.a.q.m
    @g0
    public c a(@g0 k kVar) {
        return this.f6930b.a(kVar);
    }
}
