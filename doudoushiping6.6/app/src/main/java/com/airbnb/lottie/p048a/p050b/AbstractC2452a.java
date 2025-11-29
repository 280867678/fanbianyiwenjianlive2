package com.airbnb.lottie.p048a.p050b;

import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0243q;
import com.airbnb.lottie.p054e.C2523a;
import com.airbnb.lottie.p054e.C2532j;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.b.a */
/* loaded from: classes2.dex */
public abstract class AbstractC2452a<K, A> {
    @AbstractC0209ag

    /* renamed from: b */
    protected C2532j<A> f4722b;

    /* renamed from: d */
    private final List<? extends C2523a<K>> f4724d;
    @AbstractC0209ag

    /* renamed from: f */
    private C2523a<K> f4726f;

    /* renamed from: a */
    final List<AbstractC2453a> f4721a = new ArrayList();

    /* renamed from: c */
    private boolean f4723c = false;

    /* renamed from: e */
    private float f4725e = 0.0f;

    /* renamed from: com.airbnb.lottie.a.b.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2453a {
        /* renamed from: a */
        void mo67215a();
    }

    /* renamed from: a */
    abstract A mo67665a(C2523a<K> aVar, float f);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2452a(List<? extends C2523a<K>> list) {
        this.f4724d = list;
    }

    /* renamed from: a */
    public void m67698a() {
        this.f4723c = true;
    }

    /* renamed from: a */
    public void m67697a(AbstractC2453a aVar) {
        this.f4721a.add(aVar);
    }

    /* renamed from: a */
    public void mo67678a(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        if (f < m67691i()) {
            f = m67691i();
        } else if (f > mo67663d()) {
            f = mo67663d();
        }
        if (f != this.f4725e) {
            this.f4725e = f;
            mo67664b();
        }
    }

    /* renamed from: b */
    public void mo67664b() {
        for (int i = 0; i < this.f4721a.size(); i++) {
            this.f4721a.get(i).mo67215a();
        }
    }

    /* renamed from: g */
    private C2523a<K> m67693g() {
        List<? extends C2523a<K>> list;
        C2523a<K> aVar = this.f4726f;
        if (aVar != null && aVar.m67521a(this.f4725e)) {
            return this.f4726f;
        }
        C2523a<K> aVar2 = this.f4724d.get(list.size() - 1);
        if (this.f4725e < aVar2.m67520b()) {
            for (int size = this.f4724d.size() - 1; size >= 0; size--) {
                aVar2 = this.f4724d.get(size);
                if (aVar2.m67521a(this.f4725e)) {
                    break;
                }
            }
        }
        this.f4726f = aVar2;
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m67695c() {
        if (this.f4723c) {
            return 0.0f;
        }
        C2523a<K> g = m67693g();
        if (g.m67518d()) {
            return 0.0f;
        }
        return (this.f4725e - g.m67520b()) / (g.m67519c() - g.m67520b());
    }

    /* renamed from: h */
    private float m67692h() {
        C2523a<K> g = m67693g();
        if (g.m67518d()) {
            return 0.0f;
        }
        return g.f4807c.getInterpolation(m67695c());
    }

    @AbstractC0243q(m72211a = 0.0d, m72210b = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    /* renamed from: i */
    private float m67691i() {
        if (this.f4724d.isEmpty()) {
            return 0.0f;
        }
        return this.f4724d.get(0).m67520b();
    }

    @AbstractC0243q(m72211a = 0.0d, m72210b = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    /* renamed from: d */
    float mo67663d() {
        if (this.f4724d.isEmpty()) {
            return 1.0f;
        }
        List<? extends C2523a<K>> list = this.f4724d;
        return list.get(list.size() - 1).m67519c();
    }

    /* renamed from: e */
    public A mo67662e() {
        return mo67665a(m67693g(), m67692h());
    }

    /* renamed from: f */
    public float m67694f() {
        return this.f4725e;
    }

    /* renamed from: a */
    public void m67696a(@AbstractC0209ag C2532j<A> jVar) {
        C2532j<A> jVar2 = this.f4722b;
        if (jVar2 != null) {
            jVar2.m67498a((AbstractC2452a<?, ?>) null);
        }
        this.f4722b = jVar;
        if (jVar != null) {
            jVar.m67498a((AbstractC2452a<?, ?>) this);
        }
    }
}
