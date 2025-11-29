package p006b.p058q;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p058q.AbstractC1323m;

/* renamed from: b.q.q */
/* loaded from: classes.dex */
public class C1336q extends AbstractC1323m {

    /* renamed from: O */
    int f6277O;

    /* renamed from: M */
    private ArrayList<AbstractC1323m> f6275M = new ArrayList<>();

    /* renamed from: N */
    private boolean f6276N = true;

    /* renamed from: P */
    boolean f6278P = false;

    /* renamed from: Q */
    private int f6279Q = 0;

    /* renamed from: b.q.q$a */
    /* loaded from: classes.dex */
    class C1337a extends C1331n {

        /* renamed from: a */
        final /* synthetic */ AbstractC1323m f6280a;

        C1337a(AbstractC1323m abstractC1323m) {
            C1336q.this = r1;
            this.f6280a = abstractC1323m;
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: c */
        public void mo22006c(AbstractC1323m abstractC1323m) {
            this.f6280a.mo22033Y();
            abstractC1323m.mo22036P(this);
        }
    }

    /* renamed from: b.q.q$b */
    /* loaded from: classes.dex */
    public static class C1338b extends C1331n {

        /* renamed from: a */
        C1336q f6282a;

        C1338b(C1336q c1336q) {
            this.f6282a = c1336q;
        }

        @Override // p006b.p058q.C1331n, p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: a */
        public void mo22007a(AbstractC1323m abstractC1323m) {
            C1336q c1336q = this.f6282a;
            if (!c1336q.f6278P) {
                c1336q.m22062f0();
                this.f6282a.f6278P = true;
            }
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: c */
        public void mo22006c(AbstractC1323m abstractC1323m) {
            C1336q c1336q = this.f6282a;
            int i = c1336q.f6277O - 1;
            c1336q.f6277O = i;
            if (i == 0) {
                c1336q.f6278P = false;
                c1336q.m22058p();
            }
            abstractC1323m.mo22036P(this);
        }
    }

    /* renamed from: k0 */
    private void m22019k0(AbstractC1323m abstractC1323m) {
        this.f6275M.add(abstractC1323m);
        abstractC1323m.f6254u = this;
    }

    /* renamed from: t0 */
    private void m22008t0() {
        C1338b c1338b = new C1338b(this);
        Iterator<AbstractC1323m> it = this.f6275M.iterator();
        while (it.hasNext()) {
            it.next().mo22031a(c1338b);
        }
        this.f6277O = this.f6275M.size();
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: N */
    public void mo22037N(View view) {
        super.mo22037N(view);
        int size = this.f6275M.size();
        for (int i = 0; i < size; i++) {
            this.f6275M.get(i).mo22037N(view);
        }
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: R */
    public void mo22034R(View view) {
        super.mo22034R(view);
        int size = this.f6275M.size();
        for (int i = 0; i < size; i++) {
            this.f6275M.get(i).mo22034R(view);
        }
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: Y */
    public void mo22033Y() {
        if (this.f6275M.isEmpty()) {
            m22062f0();
            m22058p();
            return;
        }
        m22008t0();
        if (this.f6276N) {
            Iterator<AbstractC1323m> it = this.f6275M.iterator();
            while (it.hasNext()) {
                it.next().mo22033Y();
            }
            return;
        }
        for (int i = 1; i < this.f6275M.size(); i++) {
            this.f6275M.get(i - 1).mo22031a(new C1337a(this.f6275M.get(i)));
        }
        AbstractC1323m abstractC1323m = this.f6275M.get(0);
        if (abstractC1323m == null) {
            return;
        }
        abstractC1323m.mo22033Y();
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: a0 */
    public void mo22030a0(AbstractC1323m.AbstractC1328e abstractC1328e) {
        super.mo22030a0(abstractC1328e);
        this.f6279Q |= 8;
        int size = this.f6275M.size();
        for (int i = 0; i < size; i++) {
            this.f6275M.get(i).mo22030a0(abstractC1328e);
        }
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: c0 */
    public void mo22027c0(AbstractC1308g abstractC1308g) {
        super.mo22027c0(abstractC1308g);
        this.f6279Q |= 4;
        if (this.f6275M != null) {
            for (int i = 0; i < this.f6275M.size(); i++) {
                this.f6275M.get(i).mo22027c0(abstractC1308g);
            }
        }
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: d0 */
    public void mo22026d0(AbstractC1335p abstractC1335p) {
        super.mo22026d0(abstractC1335p);
        this.f6279Q |= 2;
        int size = this.f6275M.size();
        for (int i = 0; i < size; i++) {
            this.f6275M.get(i).mo22026d0(abstractC1335p);
        }
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: f */
    public void mo10225f(C1340s c1340s) {
        if (m22074G(c1340s.f6287b)) {
            Iterator<AbstractC1323m> it = this.f6275M.iterator();
            while (it.hasNext()) {
                AbstractC1323m next = it.next();
                if (next.m22074G(c1340s.f6287b)) {
                    next.mo10225f(c1340s);
                    c1340s.f6288c.add(next);
                }
            }
        }
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: g0 */
    public String mo22024g0(String str) {
        String mo22024g0 = super.mo22024g0(str);
        for (int i = 0; i < this.f6275M.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(mo22024g0);
            sb.append("\n");
            sb.append(this.f6275M.get(i).mo22024g0(str + "  "));
            mo22024g0 = sb.toString();
        }
        return mo22024g0;
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: h */
    public void mo22023h(C1340s c1340s) {
        super.mo22023h(c1340s);
        int size = this.f6275M.size();
        for (int i = 0; i < size; i++) {
            this.f6275M.get(i).mo22023h(c1340s);
        }
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: h0 */
    public C1336q mo22031a(AbstractC1323m.AbstractC1329f abstractC1329f) {
        return (C1336q) super.mo22031a(abstractC1329f);
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: i */
    public void mo10223i(C1340s c1340s) {
        if (m22074G(c1340s.f6287b)) {
            Iterator<AbstractC1323m> it = this.f6275M.iterator();
            while (it.hasNext()) {
                AbstractC1323m next = it.next();
                if (next.m22074G(c1340s.f6287b)) {
                    next.mo10223i(c1340s);
                    c1340s.f6288c.add(next);
                }
            }
        }
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: i0 */
    public C1336q mo22029b(View view) {
        for (int i = 0; i < this.f6275M.size(); i++) {
            this.f6275M.get(i).mo22029b(view);
        }
        return (C1336q) super.mo22029b(view);
    }

    /* renamed from: j0 */
    public C1336q m22020j0(AbstractC1323m abstractC1323m) {
        m22019k0(abstractC1323m);
        long j = this.f6239f;
        if (j >= 0) {
            abstractC1323m.mo22032Z(j);
        }
        if ((this.f6279Q & 1) != 0) {
            abstractC1323m.mo22028b0(m22055s());
        }
        if ((this.f6279Q & 2) != 0) {
            abstractC1323m.mo22026d0(m22051w());
        }
        if ((this.f6279Q & 4) != 0) {
            abstractC1323m.mo22027c0(m22052v());
        }
        if ((this.f6279Q & 8) != 0) {
            abstractC1323m.mo22030a0(m22056r());
        }
        return this;
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: l */
    public AbstractC1323m clone() {
        C1336q c1336q = (C1336q) super.clone();
        c1336q.f6275M = new ArrayList<>();
        int size = this.f6275M.size();
        for (int i = 0; i < size; i++) {
            c1336q.m22019k0(this.f6275M.get(i).clone());
        }
        return c1336q;
    }

    /* renamed from: l0 */
    public AbstractC1323m m22017l0(int i) {
        if (i < 0 || i >= this.f6275M.size()) {
            return null;
        }
        return this.f6275M.get(i);
    }

    /* renamed from: m0 */
    public int m22016m0() {
        return this.f6275M.size();
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: n0 */
    public C1336q mo22036P(AbstractC1323m.AbstractC1329f abstractC1329f) {
        return (C1336q) super.mo22036P(abstractC1329f);
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: o */
    public void mo22014o(ViewGroup viewGroup, C1341t c1341t, C1341t c1341t2, ArrayList<C1340s> arrayList, ArrayList<C1340s> arrayList2) {
        long m22049y = m22049y();
        int size = this.f6275M.size();
        for (int i = 0; i < size; i++) {
            AbstractC1323m abstractC1323m = this.f6275M.get(i);
            if (m22049y > 0 && (this.f6276N || i == 0)) {
                long m22049y2 = abstractC1323m.m22049y();
                if (m22049y2 > 0) {
                    abstractC1323m.mo22025e0(m22049y2 + m22049y);
                } else {
                    abstractC1323m.mo22025e0(m22049y);
                }
            }
            abstractC1323m.mo22014o(viewGroup, c1341t, c1341t2, arrayList, arrayList2);
        }
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: o0 */
    public C1336q mo22035Q(View view) {
        for (int i = 0; i < this.f6275M.size(); i++) {
            this.f6275M.get(i).mo22035Q(view);
        }
        return (C1336q) super.mo22035Q(view);
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: p0 */
    public C1336q mo22032Z(long j) {
        ArrayList<AbstractC1323m> arrayList;
        super.mo22032Z(j);
        if (this.f6239f >= 0 && (arrayList = this.f6275M) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6275M.get(i).mo22032Z(j);
            }
        }
        return this;
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: q0 */
    public C1336q mo22028b0(TimeInterpolator timeInterpolator) {
        this.f6279Q |= 1;
        ArrayList<AbstractC1323m> arrayList = this.f6275M;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6275M.get(i).mo22028b0(timeInterpolator);
            }
        }
        return (C1336q) super.mo22028b0(timeInterpolator);
    }

    /* renamed from: r0 */
    public C1336q m22010r0(int i) {
        if (i == 0) {
            this.f6276N = true;
        } else if (i != 1) {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        } else {
            this.f6276N = false;
        }
        return this;
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: s0 */
    public C1336q mo22025e0(long j) {
        return (C1336q) super.mo22025e0(j);
    }
}
