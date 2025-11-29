package e.j0.g;

import e.a;
import e.h0;
import e.j0.g.m;
import e.j0.j.b;
import e.j0.j.u;
import e.t;
import e.x;
import java.io.IOException;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public m.a f3092a;

    /* renamed from: b  reason: collision with root package name */
    public m f3093b;

    /* renamed from: c  reason: collision with root package name */
    public int f3094c;

    /* renamed from: d  reason: collision with root package name */
    public int f3095d;

    /* renamed from: e  reason: collision with root package name */
    public int f3096e;

    /* renamed from: f  reason: collision with root package name */
    public h0 f3097f;

    /* renamed from: g  reason: collision with root package name */
    public final j f3098g;
    public final a h;
    public final e i;
    public final t j;

    public d(j jVar, a aVar, e eVar, t tVar) {
        d.j.b.d.d(jVar, "connectionPool");
        d.j.b.d.d(aVar, "address");
        d.j.b.d.d(eVar, "call");
        d.j.b.d.d(tVar, "eventListener");
        this.f3098g = jVar;
        this.h = aVar;
        this.i = eVar;
        this.j = tVar;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0299 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02fd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final e.j0.g.i a(int r16, int r17, int r18, int r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.g.d.a(int, int, int, int, boolean, boolean):e.j0.g.i");
    }

    public final boolean b(x xVar) {
        d.j.b.d.d(xVar, "url");
        x xVar2 = this.h.f2948a;
        return xVar.f3411f == xVar2.f3411f && d.j.b.d.a(xVar.f3410e, xVar2.f3410e);
    }

    public final void c(IOException iOException) {
        d.j.b.d.d(iOException, "e");
        this.f3097f = null;
        if ((iOException instanceof u) && ((u) iOException).f3314b == b.REFUSED_STREAM) {
            this.f3094c++;
        } else if (iOException instanceof e.j0.j.a) {
            this.f3095d++;
        } else {
            this.f3096e++;
        }
    }
}
