package d.b.a.q.r.c;

import a.b.a.g0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import d.b.a.q.k;
import d.b.a.q.l;
import d.b.a.q.p.u;
import d.b.a.q.p.z.e;
import d.b.a.w.j;
import java.io.IOException;

/* compiled from: BitmapDrawableDecoder.java */
/* loaded from: classes.dex */
public class a<DataType> implements l<DataType, BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final l<DataType, Bitmap> f6927a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f6928b;

    public a(Context context, l<DataType, Bitmap> lVar) {
        this(context.getResources(), lVar);
    }

    @Override // d.b.a.q.l
    public boolean a(@g0 DataType datatype, @g0 k kVar) throws IOException {
        return this.f6927a.a(datatype, kVar);
    }

    @Deprecated
    public a(Resources resources, e eVar, l<DataType, Bitmap> lVar) {
        this(resources, lVar);
    }

    @Override // d.b.a.q.l
    public u<BitmapDrawable> a(@g0 DataType datatype, int i2, int i3, @g0 k kVar) throws IOException {
        return t.a(this.f6928b, this.f6927a.a(datatype, i2, i3, kVar));
    }

    public a(@g0 Resources resources, @g0 l<DataType, Bitmap> lVar) {
        this.f6928b = (Resources) j.a(resources);
        this.f6927a = (l) j.a(lVar);
    }
}
