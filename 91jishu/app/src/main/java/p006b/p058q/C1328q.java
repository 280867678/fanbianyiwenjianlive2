package p006b.p058q;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p058q.AbstractC1315m;

/* renamed from: b.q.q */
/* loaded from: classes.dex */
public class C1328q extends AbstractC1315m {

    /* renamed from: O */
    int f6290O;

    /* renamed from: M */
    private ArrayList<AbstractC1315m> f6288M = new ArrayList<>();

    /* renamed from: N */
    private boolean f6289N = true;

    /* renamed from: P */
    boolean f6291P = false;

    /* renamed from: Q */
    private int f6292Q = 0;

    /* renamed from: b.q.q$a */
    /* loaded from: classes.dex */
    class C1329a extends C1323n {

        /* renamed from: a */
        final /* synthetic */ AbstractC1315m f6293a;

        C1329a(AbstractC1315m abstractC1315m) {
            C1328q.this = r1;
            this.f6293a = abstractC1315m;
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: c */
        public void mo20961c(AbstractC1315m abstractC1315m) {
            this.f6293a.mo20988Y();
            abstractC1315m.mo20991P(this);
        }
    }

    /* renamed from: b.q.q$b */
    /* loaded from: classes.dex */
    public static class C1330b extends C1323n {

        /* renamed from: a */
        C1328q f6295a;

        C1330b(C1328q c1328q) {
            this.f6295a = c1328q;
        }

        @Override // p006b.p058q.C1323n, p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: a */
        public void mo20962a(AbstractC1315m abstractC1315m) {
            C1328q c1328q = this.f6295a;
            if (!c1328q.f6291P) {
                c1328q.m21017f0();
                this.f6295a.f6291P = true;
            }
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: c */
        public void mo20961c(AbstractC1315m abstractC1315m) {
            C1328q c1328q = this.f6295a;
            int i = c1328q.f6290O - 1;
            c1328q.f6290O = i;
            if (i == 0) {
                c1328q.f6291P = false;
                c1328q.m21013p();
            }
            abstractC1315m.mo20991P(this);
        }
    }

    /* renamed from: k0 */
    private void m20974k0(AbstractC1315m abstractC1315m) {
        this.f6288M.add(abstractC1315m);
        abstractC1315m.f6267u = this;
    }

    /* renamed from: t0 */
    private void m20963t0() {
        C1330b c1330b = new C1330b(this);
        Iterator<AbstractC1315m> it = this.f6288M.iterator();
        while (it.hasNext()) {
            it.next().mo20986a(c1330b);
        }
        this.f6290O = this.f6288M.size();
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: N */
    public void mo20992N(View view) {
        super.mo20992N(view);
        int size = this.f6288M.size();
        for (int i = 0; i < size; i++) {
            this.f6288M.get(i).mo20992N(view);
        }
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: R */
    public void mo20989R(View view) {
        super.mo20989R(view);
        int size = this.f6288M.size();
        for (int i = 0; i < size; i++) {
            this.f6288M.get(i).mo20989R(view);
        }
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: Y */
    public void mo20988Y() {
        if (this.f6288M.isEmpty()) {
            m21017f0();
            m21013p();
            return;
        }
        m20963t0();
        if (this.f6289N) {
            Iterator<AbstractC1315m> it = this.f6288M.iterator();
            while (it.hasNext()) {
                it.next().mo20988Y();
            }
            return;
        }
        for (int i = 1; i < this.f6288M.size(); i++) {
            this.f6288M.get(i - 1).mo20986a(new C1329a(this.f6288M.get(i)));
        }
        AbstractC1315m abstractC1315m = this.f6288M.get(0);
        if (abstractC1315m == null) {
            return;
        }
        abstractC1315m.mo20988Y();
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: a0 */
    public void mo20985a0(AbstractC1315m.AbstractC1320e abstractC1320e) {
        super.mo20985a0(abstractC1320e);
        this.f6292Q |= 8;
        int size = this.f6288M.size();
        for (int i = 0; i < size; i++) {
            this.f6288M.get(i).mo20985a0(abstractC1320e);
        }
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: c0 */
    public void mo20982c0(AbstractC1300g abstractC1300g) {
        super.mo20982c0(abstractC1300g);
        this.f6292Q |= 4;
        if (this.f6288M != null) {
            for (int i = 0; i < this.f6288M.size(); i++) {
                this.f6288M.get(i).mo20982c0(abstractC1300g);
            }
        }
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: d0 */
    public void mo20981d0(AbstractC1327p abstractC1327p) {
        super.mo20981d0(abstractC1327p);
        this.f6292Q |= 2;
        int size = this.f6288M.size();
        for (int i = 0; i < size; i++) {
            this.f6288M.get(i).mo20981d0(abstractC1327p);
        }
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: f */
    public void mo9315f(C1332s c1332s) {
        if (m21029G(c1332s.f6300b)) {
            Iterator<AbstractC1315m> it = this.f6288M.iterator();
            while (it.hasNext()) {
                AbstractC1315m next = it.next();
                if (next.m21029G(c1332s.f6300b)) {
                    next.mo9315f(c1332s);
                    c1332s.f6301c.add(next);
                }
            }
        }
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: g0 */
    public String mo20979g0(String str) {
        String mo20979g0 = super.mo20979g0(str);
        for (int i = 0; i < this.f6288M.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(mo20979g0);
            sb.append("\n");
            sb.append(this.f6288M.get(i).mo20979g0(str + "  "));
            mo20979g0 = sb.toString();
        }
        return mo20979g0;
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: h */
    public void mo20978h(C1332s c1332s) {
        super.mo20978h(c1332s);
        int size = this.f6288M.size();
        for (int i = 0; i < size; i++) {
            this.f6288M.get(i).mo20978h(c1332s);
        }
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: h0 */
    public C1328q mo20986a(AbstractC1315m.AbstractC1321f abstractC1321f) {
        return (C1328q) super.mo20986a(abstractC1321f);
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: i */
    public void mo9313i(C1332s c1332s) {
        if (m21029G(c1332s.f6300b)) {
            Iterator<AbstractC1315m> it = this.f6288M.iterator();
            while (it.hasNext()) {
                AbstractC1315m next = it.next();
                if (next.m21029G(c1332s.f6300b)) {
                    next.mo9313i(c1332s);
                    c1332s.f6301c.add(next);
                }
            }
        }
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: i0 */
    public C1328q mo20984b(View view) {
        for (int i = 0; i < this.f6288M.size(); i++) {
            this.f6288M.get(i).mo20984b(view);
        }
        return (C1328q) super.mo20984b(view);
    }

    /* renamed from: j0 */
    public C1328q m20975j0(AbstractC1315m abstractC1315m) {
        m20974k0(abstractC1315m);
        long j = this.f6252f;
        if (j >= 0) {
            abstractC1315m.mo20987Z(j);
        }
        if ((this.f6292Q & 1) != 0) {
            abstractC1315m.mo20983b0(m21010s());
        }
        if ((this.f6292Q & 2) != 0) {
            abstractC1315m.mo20981d0(m21006w());
        }
        if ((this.f6292Q & 4) != 0) {
            abstractC1315m.mo20982c0(m21007v());
        }
        if ((this.f6292Q & 8) != 0) {
            abstractC1315m.mo20985a0(m21011r());
        }
        return this;
    }

    /* renamed from: l0 */
    public AbstractC1315m m20973l0(int i) {
        if (i < 0 || i >= this.f6288M.size()) {
            return null;
        }
        return this.f6288M.get(i);
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: m */
    public AbstractC1315m clone() {
        C1328q c1328q = (C1328q) super.clone();
        c1328q.f6288M = new ArrayList<>();
        int size = this.f6288M.size();
        for (int i = 0; i < size; i++) {
            c1328q.m20974k0(this.f6288M.get(i).clone());
        }
        return c1328q;
    }

    /* renamed from: m0 */
    public int m20971m0() {
        return this.f6288M.size();
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: n0 */
    public C1328q mo20991P(AbstractC1315m.AbstractC1321f abstractC1321f) {
        return (C1328q) super.mo20991P(abstractC1321f);
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: o */
    public void mo20969o(ViewGroup viewGroup, C1333t c1333t, C1333t c1333t2, ArrayList<C1332s> arrayList, ArrayList<C1332s> arrayList2) {
        long m21004y = m21004y();
        int size = this.f6288M.size();
        for (int i = 0; i < size; i++) {
            AbstractC1315m abstractC1315m = this.f6288M.get(i);
            if (m21004y > 0 && (this.f6289N || i == 0)) {
                long m21004y2 = abstractC1315m.m21004y();
                if (m21004y2 > 0) {
                    abstractC1315m.mo20980e0(m21004y2 + m21004y);
                } else {
                    abstractC1315m.mo20980e0(m21004y);
                }
            }
            abstractC1315m.mo20969o(viewGroup, c1333t, c1333t2, arrayList, arrayList2);
        }
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: o0 */
    public C1328q mo20990Q(View view) {
        for (int i = 0; i < this.f6288M.size(); i++) {
            this.f6288M.get(i).mo20990Q(view);
        }
        return (C1328q) super.mo20990Q(view);
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: p0 */
    public C1328q mo20987Z(long j) {
        ArrayList<AbstractC1315m> arrayList;
        super.mo20987Z(j);
        if (this.f6252f >= 0 && (arrayList = this.f6288M) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6288M.get(i).mo20987Z(j);
            }
        }
        return this;
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: q0 */
    public C1328q mo20983b0(TimeInterpolator timeInterpolator) {
        this.f6292Q |= 1;
        ArrayList<AbstractC1315m> arrayList = this.f6288M;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6288M.get(i).mo20983b0(timeInterpolator);
            }
        }
        return (C1328q) super.mo20983b0(timeInterpolator);
    }

    /* renamed from: r0 */
    public C1328q m20965r0(int i) {
        if (i == 0) {
            this.f6289N = true;
        } else if (i != 1) {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        } else {
            this.f6289N = false;
        }
        return this;
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: s0 */
    public C1328q mo20980e0(long j) {
        return (C1328q) super.mo20980e0(j);
    }
}
