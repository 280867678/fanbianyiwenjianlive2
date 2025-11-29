package p006b.p007a.p014o;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p028g.p038l.AbstractC1092b0;
import p006b.p028g.p038l.C1085a0;
import p006b.p028g.p038l.C1094c0;

/* renamed from: b.a.o.h */
/* loaded from: classes.dex */
public class C0904h {

    /* renamed from: c */
    private Interpolator f4835c;

    /* renamed from: d */
    AbstractC1092b0 f4836d;

    /* renamed from: e */
    private boolean f4837e;

    /* renamed from: b */
    private long f4834b = -1;

    /* renamed from: f */
    private final C1094c0 f4838f = new C0905a();

    /* renamed from: a */
    final ArrayList<C1085a0> f4833a = new ArrayList<>();

    /* renamed from: b.a.o.h$a */
    /* loaded from: classes.dex */
    class C0905a extends C1094c0 {

        /* renamed from: a */
        private boolean f4839a = false;

        /* renamed from: b */
        private int f4840b = 0;

        C0905a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: b */
        public void mo21811b(View view) {
            int i = this.f4840b + 1;
            this.f4840b = i;
            if (i == C0904h.this.f4833a.size()) {
                AbstractC1092b0 abstractC1092b0 = C0904h.this.f4836d;
                if (abstractC1092b0 != null) {
                    abstractC1092b0.mo21811b(null);
                }
                m22613d();
            }
        }

        @Override // p006b.p028g.p038l.C1094c0, p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: c */
        public void mo21808c(View view) {
            if (this.f4839a) {
                return;
            }
            this.f4839a = true;
            AbstractC1092b0 abstractC1092b0 = C0904h.this.f4836d;
            if (abstractC1092b0 == null) {
                return;
            }
            abstractC1092b0.mo21808c(null);
        }

        /* renamed from: d */
        void m22613d() {
            this.f4840b = 0;
            this.f4839a = false;
            C0904h.this.m22620b();
        }
    }

    /* renamed from: a */
    public void m22621a() {
        if (!this.f4837e) {
            return;
        }
        Iterator<C1085a0> it = this.f4833a.iterator();
        while (it.hasNext()) {
            it.next().m21834b();
        }
        this.f4837e = false;
    }

    /* renamed from: b */
    void m22620b() {
        this.f4837e = false;
    }

    /* renamed from: c */
    public C0904h m22619c(C1085a0 c1085a0) {
        if (!this.f4837e) {
            this.f4833a.add(c1085a0);
        }
        return this;
    }

    /* renamed from: d */
    public C0904h m22618d(C1085a0 c1085a0, C1085a0 c1085a02) {
        this.f4833a.add(c1085a0);
        c1085a02.m21828h(c1085a0.m21833c());
        this.f4833a.add(c1085a02);
        return this;
    }

    /* renamed from: e */
    public C0904h m22617e(long j) {
        if (!this.f4837e) {
            this.f4834b = j;
        }
        return this;
    }

    /* renamed from: f */
    public C0904h m22616f(Interpolator interpolator) {
        if (!this.f4837e) {
            this.f4835c = interpolator;
        }
        return this;
    }

    /* renamed from: g */
    public C0904h m22615g(AbstractC1092b0 abstractC1092b0) {
        if (!this.f4837e) {
            this.f4836d = abstractC1092b0;
        }
        return this;
    }

    /* renamed from: h */
    public void m22614h() {
        if (this.f4837e) {
            return;
        }
        Iterator<C1085a0> it = this.f4833a.iterator();
        while (it.hasNext()) {
            C1085a0 next = it.next();
            long j = this.f4834b;
            if (j >= 0) {
                next.m21832d(j);
            }
            Interpolator interpolator = this.f4835c;
            if (interpolator != null) {
                next.m21831e(interpolator);
            }
            if (this.f4836d != null) {
                next.m21830f(this.f4838f);
            }
            next.m21826j();
        }
        this.f4837e = true;
    }
}
