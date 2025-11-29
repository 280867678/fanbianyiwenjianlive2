package p006b.p058q;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p058q.AbstractC1297m;

/* renamed from: b.q.q */
/* loaded from: classes.dex */
public class C1310q extends AbstractC1297m {

    /* renamed from: O */
    int f6284O;

    /* renamed from: M */
    private ArrayList<AbstractC1297m> f6282M = new ArrayList<>();

    /* renamed from: N */
    private boolean f6283N = true;

    /* renamed from: P */
    boolean f6285P = false;

    /* renamed from: Q */
    private int f6286Q = 0;

    /* renamed from: b.q.q$a */
    /* loaded from: classes.dex */
    class C1311a extends C1305n {

        /* renamed from: a */
        final /* synthetic */ AbstractC1297m f6287a;

        C1311a(AbstractC1297m abstractC1297m) {
            C1310q.this = r1;
            this.f6287a = abstractC1297m;
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: c */
        public void mo6402c(AbstractC1297m abstractC1297m) {
            this.f6287a.mo6458Y();
            abstractC1297m.mo6455P(this);
        }
    }

    /* renamed from: b.q.q$b */
    /* loaded from: classes.dex */
    public static class C1312b extends C1305n {

        /* renamed from: a */
        C1310q f6289a;

        C1312b(C1310q c1310q) {
            this.f6289a = c1310q;
        }

        @Override // p006b.p058q.C1305n, p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: a */
        public void mo6423a(AbstractC1297m abstractC1297m) {
            C1310q c1310q = this.f6289a;
            if (!c1310q.f6285P) {
                c1310q.mo6470f0();
                this.f6289a.f6285P = true;
            }
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: c */
        public void mo6402c(AbstractC1297m abstractC1297m) {
            C1310q c1310q = this.f6289a;
            int i = c1310q.f6284O - 1;
            c1310q.f6284O = i;
            if (i == 0) {
                c1310q.f6285P = false;
                c1310q.mo6477p();
            }
            abstractC1297m.mo6455P(this);
        }
    }

    /* renamed from: k0 */
    private void m7023k0(AbstractC1297m abstractC1297m) {
        this.f6282M.add(abstractC1297m);
        abstractC1297m.f6261u = this;
    }

    /* renamed from: t0 */
    private void m7024t0() {
        C1312b c1312b = new C1312b(this);
        Iterator<AbstractC1297m> it = this.f6282M.iterator();
        while (it.hasNext()) {
            it.next().mo6460a(c1312b);
        }
        this.f6284O = this.f6282M.size();
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: N */
    public void mo6453N(View view) {
        super.mo6453N(view);
        int size = this.f6282M.size();
        for (int i = 0; i < size; i++) {
            this.f6282M.get(i).mo6453N(view);
        }
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: R */
    public void mo6457R(View view) {
        super.mo6457R(view);
        int size = this.f6282M.size();
        for (int i = 0; i < size; i++) {
            this.f6282M.get(i).mo6457R(view);
        }
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: Y */
    public void mo6458Y() {
        if (this.f6282M.isEmpty()) {
            mo6470f0();
            mo6477p();
            return;
        }
        m7024t0();
        if (this.f6283N) {
            Iterator<AbstractC1297m> it = this.f6282M.iterator();
            while (it.hasNext()) {
                it.next().mo6458Y();
            }
            return;
        }
        for (int i = 1; i < this.f6282M.size(); i++) {
            this.f6282M.get(i - 1).mo6460a(new C1311a(this.f6282M.get(i)));
        }
        AbstractC1297m abstractC1297m = this.f6282M.get(0);
        if (abstractC1297m == null) {
            return;
        }
        abstractC1297m.mo6458Y();
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: a0 */
    public void mo6461a0(AbstractC1297m.AbstractC1302e abstractC1302e) {
        super.mo6461a0(abstractC1302e);
        this.f6286Q |= 8;
        int size = this.f6282M.size();
        for (int i = 0; i < size; i++) {
            this.f6282M.get(i).mo6461a0(abstractC1302e);
        }
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: c0 */
    public void mo6464c0(AbstractC1282g abstractC1282g) {
        super.mo6464c0(abstractC1282g);
        this.f6286Q |= 4;
        if (this.f6282M != null) {
            for (int i = 0; i < this.f6282M.size(); i++) {
                this.f6282M.get(i).mo6464c0(abstractC1282g);
            }
        }
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: d0 */
    public void mo6467d0(AbstractC1309p abstractC1309p) {
        super.mo6467d0(abstractC1309p);
        this.f6286Q |= 2;
        int size = this.f6282M.size();
        for (int i = 0; i < size; i++) {
            this.f6282M.get(i).mo6467d0(abstractC1309p);
        }
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: f */
    public void mo6371f(C1314s c1314s) {
        if (mo6452G(c1314s.f6294b)) {
            Iterator<AbstractC1297m> it = this.f6282M.iterator();
            while (it.hasNext()) {
                AbstractC1297m next = it.next();
                if (next.mo6452G(c1314s.f6294b)) {
                    next.mo6371f(c1314s);
                    c1314s.f6295c.add(next);
                }
            }
        }
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: g0 */
    public String mo6471g0(String str) {
        String mo6471g0 = super.mo6471g0(str);
        for (int i = 0; i < this.f6282M.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(mo6471g0);
            sb.append("\n");
            sb.append(this.f6282M.get(i).mo6471g0(str + "  "));
            mo6471g0 = sb.toString();
        }
        return mo6471g0;
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: h */
    public void mo6472h(C1314s c1314s) {
        super.mo6472h(c1314s);
        int size = this.f6282M.size();
        for (int i = 0; i < size; i++) {
            this.f6282M.get(i).mo6472h(c1314s);
        }
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: h0 */
    public C1310q mo6460a(AbstractC1297m.AbstractC1303f abstractC1303f) {
        return (C1310q) super.mo6460a(abstractC1303f);
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: i */
    public void mo6372i(C1314s c1314s) {
        if (mo6452G(c1314s.f6294b)) {
            Iterator<AbstractC1297m> it = this.f6282M.iterator();
            while (it.hasNext()) {
                AbstractC1297m next = it.next();
                if (next.mo6452G(c1314s.f6294b)) {
                    next.mo6372i(c1314s);
                    c1314s.f6295c.add(next);
                }
            }
        }
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: i0 */
    public C1310q mo6462b(View view) {
        for (int i = 0; i < this.f6282M.size(); i++) {
            this.f6282M.get(i).mo6462b(view);
        }
        return (C1310q) super.mo6462b(view);
    }

    /* renamed from: j0 */
    public C1310q mo6496j0(AbstractC1297m abstractC1297m) {
        m7023k0(abstractC1297m);
        long j = this.f6246f;
        if (j >= 0) {
            abstractC1297m.mo6459Z(j);
        }
        if ((this.f6286Q & 1) != 0) {
            abstractC1297m.mo6463b0(mo6480s());
        }
        if ((this.f6286Q & 2) != 0) {
            abstractC1297m.mo6467d0(mo6485w());
        }
        if ((this.f6286Q & 4) != 0) {
            abstractC1297m.mo6464c0(mo6484v());
        }
        if ((this.f6286Q & 8) != 0) {
            abstractC1297m.mo6461a0(mo6479r());
        }
        return this;
    }

    /* renamed from: l0 */
    public AbstractC1297m mo6497l0(int i) {
        if (i < 0 || i >= this.f6282M.size()) {
            return null;
        }
        return this.f6282M.get(i);
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: m */
    public AbstractC1297m clone() {
        C1310q c1310q = (C1310q) super.clone();
        c1310q.f6282M = new ArrayList<>();
        int size = this.f6282M.size();
        for (int i = 0; i < size; i++) {
            c1310q.m7023k0(this.f6282M.get(i).clone());
        }
        return c1310q;
    }

    /* renamed from: m0 */
    public int mo6498m0() {
        return this.f6282M.size();
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: n0 */
    public C1310q mo6455P(AbstractC1297m.AbstractC1303f abstractC1303f) {
        return (C1310q) super.mo6455P(abstractC1303f);
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: o */
    public void mo6476o(ViewGroup viewGroup, C1315t c1315t, C1315t c1315t2, ArrayList<C1314s> arrayList, ArrayList<C1314s> arrayList2) {
        long mo6486y = mo6486y();
        int size = this.f6282M.size();
        for (int i = 0; i < size; i++) {
            AbstractC1297m abstractC1297m = this.f6282M.get(i);
            if (mo6486y > 0 && (this.f6283N || i == 0)) {
                long mo6486y2 = abstractC1297m.mo6486y();
                if (mo6486y2 > 0) {
                    abstractC1297m.mo6469e0(mo6486y2 + mo6486y);
                } else {
                    abstractC1297m.mo6469e0(mo6486y);
                }
            }
            abstractC1297m.mo6476o(viewGroup, c1315t, c1315t2, arrayList, arrayList2);
        }
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: o0 */
    public C1310q mo6456Q(View view) {
        for (int i = 0; i < this.f6282M.size(); i++) {
            this.f6282M.get(i).mo6456Q(view);
        }
        return (C1310q) super.mo6456Q(view);
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: p0 */
    public C1310q mo6459Z(long j) {
        ArrayList<AbstractC1297m> arrayList;
        super.mo6459Z(j);
        if (this.f6246f >= 0 && (arrayList = this.f6282M) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6282M.get(i).mo6459Z(j);
            }
        }
        return this;
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: q0 */
    public C1310q mo6463b0(TimeInterpolator timeInterpolator) {
        this.f6286Q |= 1;
        ArrayList<AbstractC1297m> arrayList = this.f6282M;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6282M.get(i).mo6463b0(timeInterpolator);
            }
        }
        return (C1310q) super.mo6463b0(timeInterpolator);
    }

    /* renamed from: r0 */
    public C1310q mo6503r0(int i) {
        if (i == 0) {
            this.f6283N = true;
        } else if (i != 1) {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        } else {
            this.f6283N = false;
        }
        return this;
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: s0 */
    public C1310q mo6469e0(long j) {
        return (C1310q) super.mo6469e0(j);
    }
}
