package android.support.constraint.solver.widgets;

import java.util.HashSet;
import java.util.Iterator;

/* renamed from: android.support.constraint.solver.widgets.l */
/* loaded from: classes3.dex */
public class C0297l {

    /* renamed from: o */
    public static final int f946o = 0;

    /* renamed from: p */
    public static final int f947p = 1;

    /* renamed from: q */
    public static final int f948q = 2;

    /* renamed from: n */
    HashSet<C0297l> f949n = new HashSet<>(2);

    /* renamed from: r */
    int f950r = 0;

    /* renamed from: a */
    public void mo71704a() {
    }

    /* renamed from: a */
    public void mo71703a(C0296k kVar) {
    }

    /* renamed from: a */
    public void m71702a(C0297l lVar) {
        this.f949n.add(lVar);
    }

    /* renamed from: b */
    public void mo71701b() {
        this.f950r = 0;
        this.f949n.clear();
    }

    /* renamed from: e */
    public void m71700e() {
        this.f950r = 0;
        Iterator<C0297l> it2 = this.f949n.iterator();
        while (it2.hasNext()) {
            it2.next().m71700e();
        }
    }

    /* renamed from: f */
    public void m71699f() {
        if (this instanceof C0295j) {
            this.f950r = 0;
        }
        Iterator<C0297l> it2 = this.f949n.iterator();
        while (it2.hasNext()) {
            it2.next().m71699f();
        }
    }

    /* renamed from: g */
    public void m71698g() {
        this.f950r = 1;
        Iterator<C0297l> it2 = this.f949n.iterator();
        while (it2.hasNext()) {
            it2.next().mo71704a();
        }
    }

    /* renamed from: h */
    public boolean m71697h() {
        return this.f950r == 1;
    }
}
