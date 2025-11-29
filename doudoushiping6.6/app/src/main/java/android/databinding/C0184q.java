package android.databinding;

import android.databinding.AbstractC0191t;
import android.databinding.C0175i;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.util.Pools;

/* renamed from: android.databinding.q */
/* loaded from: classes3.dex */
public class C0184q extends C0175i<AbstractC0191t.AbstractC0192a, AbstractC0191t, C0186a> {

    /* renamed from: b */
    private static final int f205b = 0;

    /* renamed from: c */
    private static final int f206c = 1;

    /* renamed from: d */
    private static final int f207d = 2;

    /* renamed from: e */
    private static final int f208e = 3;

    /* renamed from: f */
    private static final int f209f = 4;

    /* renamed from: a */
    private static final Pools.SynchronizedPool<C0186a> f204a = new Pools.SynchronizedPool<>(10);

    /* renamed from: g */
    private static final C0175i.AbstractC0176a<AbstractC0191t.AbstractC0192a, AbstractC0191t, C0186a> f210g = new C0175i.AbstractC0176a<AbstractC0191t.AbstractC0192a, AbstractC0191t, C0186a>() { // from class: android.databinding.q.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo72245a(AbstractC0191t.AbstractC0192a aVar, AbstractC0191t tVar, int i, C0186a aVar2) {
            if (i == 1) {
                aVar.mo72257a(tVar, aVar2.f211a, aVar2.f212b);
            } else if (i == 2) {
                aVar.mo72255b(tVar, aVar2.f211a, aVar2.f212b);
            } else if (i == 3) {
                aVar.mo72256a(tVar, aVar2.f211a, aVar2.f213c, aVar2.f212b);
            } else if (i != 4) {
                aVar.mo72258a(tVar);
            } else {
                aVar.mo72254c(tVar, aVar2.f211a, aVar2.f212b);
            }
        }
    };

    /* renamed from: a */
    public void m72269a(@AbstractC0208af AbstractC0191t tVar) {
        mo72265a(tVar, 0, (C0186a) null);
    }

    /* renamed from: a */
    public void m72268a(@AbstractC0208af AbstractC0191t tVar, int i, int i2) {
        mo72265a(tVar, 1, m72270a(i, 0, i2));
    }

    /* renamed from: b */
    public void m72264b(@AbstractC0208af AbstractC0191t tVar, int i, int i2) {
        mo72265a(tVar, 2, m72270a(i, 0, i2));
    }

    /* renamed from: a */
    public void m72267a(@AbstractC0208af AbstractC0191t tVar, int i, int i2, int i3) {
        mo72265a(tVar, 3, m72270a(i, i2, i3));
    }

    /* renamed from: c */
    public void m72263c(@AbstractC0208af AbstractC0191t tVar, int i, int i2) {
        mo72265a(tVar, 4, m72270a(i, 0, i2));
    }

    /* renamed from: a */
    private static C0186a m72270a(int i, int i2, int i3) {
        C0186a acquire = f204a.acquire();
        if (acquire == null) {
            acquire = new C0186a();
        }
        acquire.f211a = i;
        acquire.f213c = i2;
        acquire.f212b = i3;
        return acquire;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo72265a(@AbstractC0208af AbstractC0191t tVar, int i, C0186a aVar) {
        super.mo72265a((C0184q) tVar, i, (int) aVar);
        if (aVar != null) {
            f204a.release(aVar);
        }
    }

    public C0184q() {
        super(f210g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.databinding.q$a */
    /* loaded from: classes3.dex */
    public static class C0186a {

        /* renamed from: a */
        public int f211a;

        /* renamed from: b */
        public int f212b;

        /* renamed from: c */
        public int f213c;

        C0186a() {
        }
    }
}
