package d.b.a.q.p.c0;

import a.b.a.w0;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import d.b.a.q.p.a0.j;
import d.b.a.q.p.c0.d;
import d.b.a.q.p.z.e;
import d.b.a.w.l;
import java.util.HashMap;

/* compiled from: BitmapPreFiller.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final j f6586a;

    /* renamed from: b  reason: collision with root package name */
    private final e f6587b;

    /* renamed from: c  reason: collision with root package name */
    private final d.b.a.q.b f6588c;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f6589d = new Handler(Looper.getMainLooper());

    /* renamed from: e  reason: collision with root package name */
    private a f6590e;

    public b(j jVar, e eVar, d.b.a.q.b bVar) {
        this.f6586a = jVar;
        this.f6587b = eVar;
        this.f6588c = bVar;
    }

    public void a(d.a... aVarArr) {
        a aVar = this.f6590e;
        if (aVar != null) {
            aVar.b();
        }
        d[] dVarArr = new d[aVarArr.length];
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            d.a aVar2 = aVarArr[i2];
            if (aVar2.b() == null) {
                d.b.a.q.b bVar = this.f6588c;
                aVar2.a((bVar == d.b.a.q.b.PREFER_ARGB_8888 || bVar == d.b.a.q.b.PREFER_ARGB_8888_DISALLOW_HARDWARE) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            }
            dVarArr[i2] = aVar2.a();
        }
        this.f6590e = new a(this.f6587b, this.f6586a, a(dVarArr));
        this.f6589d.post(this.f6590e);
    }

    @w0
    c a(d... dVarArr) {
        long b2 = (this.f6586a.b() - this.f6586a.c()) + this.f6587b.b();
        int i2 = 0;
        for (d dVar : dVarArr) {
            i2 += dVar.c();
        }
        float f2 = ((float) b2) / i2;
        HashMap hashMap = new HashMap();
        for (d dVar2 : dVarArr) {
            hashMap.put(dVar2, Integer.valueOf(Math.round(dVar2.c() * f2) / a(dVar2)));
        }
        return new c(hashMap);
    }

    private static int a(d dVar) {
        return l.a(dVar.d(), dVar.b(), dVar.a());
    }
}
