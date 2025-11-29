package d.b.a.q.r.c;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import d.b.a.q.k;
import d.b.a.q.l;
import d.b.a.q.p.u;
import d.b.a.q.r.e.e;

/* compiled from: ResourceBitmapDecoder.java */
/* loaded from: classes.dex */
public class v implements l<Uri, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final e f7001a;

    /* renamed from: b  reason: collision with root package name */
    private final d.b.a.q.p.z.e f7002b;

    public v(e eVar, d.b.a.q.p.z.e eVar2) {
        this.f7001a = eVar;
        this.f7002b = eVar2;
    }

    public boolean a(@g0 Uri uri, @g0 k kVar) {
        return "android.resource".equals(uri.getScheme());
    }

    @h0
    public u<Bitmap> a(@g0 Uri uri, int i2, int i3, @g0 k kVar) {
        u<Drawable> a2 = this.f7001a.a(uri, i2, i3, kVar);
        if (a2 == null) {
            return null;
        }
        return p.a(this.f7002b, a2.get(), i2, i3);
    }
}
