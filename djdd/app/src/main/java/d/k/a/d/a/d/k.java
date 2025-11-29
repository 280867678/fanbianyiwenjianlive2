package d.k.a.d.a.d;

import com.ss.android.socialbase.downloader.f.c;
import com.ss.android.socialbase.downloader.notification.a;
import com.ss.android.socialbase.downloader.notification.b;

/* compiled from: AbsNotificationListener.java */
/* loaded from: classes.dex */
public abstract class k extends i {
    private void j(c cVar) {
        if (cVar != null && cVar.x()) {
            a d2 = b.a().d(cVar.q0());
            if (d2 == null) {
                b.a().a(a());
                return;
            }
            d2.a(cVar);
        }
    }

    private void k(c cVar) {
        if (cVar != null && cVar.x() && cVar.A0() == 4) {
            a d2 = b.a().d(cVar.q0());
            if (d2 == null) {
                d2 = a();
            }
            d2.a(cVar.q(), cVar.s());
        }
    }

    protected abstract a a();

    @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void a(c cVar) {
        super.a(cVar);
        j(cVar);
        a(1, cVar, null, true);
    }

    @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void b(c cVar) {
        super.b(cVar);
        a(2, cVar, null, false);
    }

    @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void c(c cVar) {
        super.c(cVar);
        k(cVar);
    }

    @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void g(c cVar) {
        super.g(cVar);
        a(-2, cVar, null, false);
    }

    @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void h(c cVar) {
        super.h(cVar);
        a(-3, cVar, null, false);
    }

    @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
    public void a(c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        super.a(cVar, aVar);
        a(-1, cVar, aVar, false);
    }

    private void a(int i2, c cVar, com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        if (cVar != null && cVar.x() && i2 != 4) {
            a d2 = b.a().d(cVar.q0());
            if (d2 == null) {
                d2 = a();
            }
            d2.b(cVar.s());
            if (i2 == -3) {
                d2.a(cVar.s());
            } else {
                d2.a(cVar.q());
            }
            d2.a(i2, aVar, z);
        }
    }
}
