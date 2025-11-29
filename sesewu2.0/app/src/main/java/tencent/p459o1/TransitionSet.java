package tencent.p459o1;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import tencent.p459o1.AbstractC3628h;
import tencent.p583s1.outline;

/* renamed from: tencent.o1.n */
/* loaded from: classes.dex */
public class TransitionSet extends AbstractC3628h {

    /* renamed from: z */
    public int f15391z;

    /* renamed from: x */
    public ArrayList<AbstractC3628h> f15389x = new ArrayList<>();

    /* renamed from: y */
    public boolean f15390y = true;

    /* renamed from: A */
    public boolean f15387A = false;

    /* renamed from: B */
    public int f15388B = 0;

    /* compiled from: TransitionSet.java */
    /* renamed from: tencent.o1.n$a */
    /* loaded from: classes.dex */
    public class C3637a extends TransitionListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ AbstractC3628h f15392a;

        public C3637a(TransitionSet nVar, AbstractC3628h hVar) {
            this.f15392a = hVar;
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: e */
        public void mo6435e(AbstractC3628h hVar) {
            this.f15392a.mo6451y();
            hVar.mo6454v(this);
        }
    }

    /* compiled from: TransitionSet.java */
    /* renamed from: tencent.o1.n$b */
    /* loaded from: classes.dex */
    public static class C3638b extends TransitionListenerAdapter {

        /* renamed from: a */
        public TransitionSet f15393a;

        public C3638b(TransitionSet nVar) {
            this.f15393a = nVar;
        }

        @Override // tencent.p459o1.TransitionListenerAdapter, tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: a */
        public void mo6449a(AbstractC3628h hVar) {
            TransitionSet nVar = this.f15393a;
            if (!nVar.f15387A) {
                nVar.m6491F();
                this.f15393a.f15387A = true;
            }
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: e */
        public void mo6435e(AbstractC3628h hVar) {
            TransitionSet nVar = this.f15393a;
            int i = nVar.f15391z - 1;
            nVar.f15391z = i;
            if (i == 0) {
                nVar.f15387A = false;
                nVar.m6485m();
            }
            hVar.mo6454v(this);
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: A */
    public void mo6473A(AbstractC3628h.AbstractC3631c cVar) {
        this.f15373s = cVar;
        this.f15388B |= 8;
        int size = this.f15389x.size();
        for (int i = 0; i < size; i++) {
            this.f15389x.get(i).mo6473A(cVar);
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: B */
    public /* bridge */ /* synthetic */ AbstractC3628h mo6472B(TimeInterpolator timeInterpolator) {
        m6464K(timeInterpolator);
        return this;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: C */
    public void mo6471C(PathMotion eVar) {
        if (eVar == null) {
            this.f15374t = AbstractC3628h.f15353v;
        } else {
            this.f15374t = eVar;
        }
        this.f15388B |= 4;
        if (this.f15389x != null) {
            for (int i = 0; i < this.f15389x.size(); i++) {
                this.f15389x.get(i).mo6471C(eVar);
            }
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: D */
    public void mo6470D(TransitionPropagation mVar) {
        this.f15388B |= 2;
        int size = this.f15389x.size();
        for (int i = 0; i < size; i++) {
            this.f15389x.get(i).mo6470D(mVar);
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: E */
    public AbstractC3628h mo6469E(long j) {
        this.f15356b = j;
        return this;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: G */
    public String mo6468G(String str) {
        String G = super.mo6468G(str);
        for (int i = 0; i < this.f15389x.size(); i++) {
            StringBuilder V = outline.m3644V(G, "\n");
            V.append(this.f15389x.get(i).mo6468G(str + "  "));
            G = V.toString();
        }
        return G;
    }

    /* renamed from: H */
    public TransitionSet m6467H(AbstractC3628h hVar) {
        this.f15389x.add(hVar);
        hVar.f15363i = this;
        long j = this.f15357c;
        if (j >= 0) {
            hVar.mo6450z(j);
        }
        if ((this.f15388B & 1) != 0) {
            hVar.mo6472B(this.f15358d);
        }
        if ((this.f15388B & 2) != 0) {
            hVar.mo6470D(null);
        }
        if ((this.f15388B & 4) != 0) {
            hVar.mo6471C(this.f15374t);
        }
        if ((this.f15388B & 8) != 0) {
            hVar.mo6473A(this.f15373s);
        }
        return this;
    }

    /* renamed from: I */
    public AbstractC3628h m6466I(int i) {
        if (i < 0 || i >= this.f15389x.size()) {
            return null;
        }
        return this.f15389x.get(i);
    }

    /* renamed from: J */
    public TransitionSet m6465J(long j) {
        ArrayList<AbstractC3628h> arrayList;
        this.f15357c = j;
        if (j >= 0 && (arrayList = this.f15389x) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f15389x.get(i).mo6450z(j);
            }
        }
        return this;
    }

    /* renamed from: K */
    public TransitionSet m6464K(TimeInterpolator timeInterpolator) {
        this.f15388B |= 1;
        ArrayList<AbstractC3628h> arrayList = this.f15389x;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f15389x.get(i).mo6472B(timeInterpolator);
            }
        }
        this.f15358d = timeInterpolator;
        return this;
    }

    /* renamed from: L */
    public TransitionSet m6463L(int i) {
        if (i == 0) {
            this.f15390y = true;
        } else if (i == 1) {
            this.f15390y = false;
        } else {
            throw new AndroidRuntimeException(outline.m3595w("Invalid parameter for TransitionSet ordering: ", i));
        }
        return this;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: a */
    public AbstractC3628h mo6462a(AbstractC3628h.AbstractC3632d dVar) {
        super.mo6462a(dVar);
        return this;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: b */
    public AbstractC3628h mo6461b(View view) {
        for (int i = 0; i < this.f15389x.size(); i++) {
            this.f15389x.get(i).mo6461b(view);
        }
        this.f15360f.add(view);
        return this;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: d */
    public void mo6460d(TransitionValues pVar) {
        if (m6479s(pVar.f15398b)) {
            Iterator<AbstractC3628h> it = this.f15389x.iterator();
            while (it.hasNext()) {
                AbstractC3628h next = it.next();
                if (next.m6479s(pVar.f15398b)) {
                    next.mo6460d(pVar);
                    pVar.f15399c.add(next);
                }
            }
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: f */
    public void mo6459f(TransitionValues pVar) {
        int size = this.f15389x.size();
        for (int i = 0; i < size; i++) {
            this.f15389x.get(i).mo6459f(pVar);
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: g */
    public void mo6458g(TransitionValues pVar) {
        if (m6479s(pVar.f15398b)) {
            Iterator<AbstractC3628h> it = this.f15389x.iterator();
            while (it.hasNext()) {
                AbstractC3628h next = it.next();
                if (next.m6479s(pVar.f15398b)) {
                    next.mo6458g(pVar);
                    pVar.f15399c.add(next);
                }
            }
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: j */
    public AbstractC3628h clone() {
        TransitionSet nVar = (TransitionSet) super.clone();
        nVar.f15389x = new ArrayList<>();
        int size = this.f15389x.size();
        for (int i = 0; i < size; i++) {
            AbstractC3628h j = this.f15389x.get(i).clone();
            nVar.f15389x.add(j);
            j.f15363i = nVar;
        }
        return nVar;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: l */
    public void mo6456l(ViewGroup viewGroup, TransitionValuesMaps qVar, TransitionValuesMaps qVar2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        long j = this.f15356b;
        int size = this.f15389x.size();
        for (int i = 0; i < size; i++) {
            AbstractC3628h hVar = this.f15389x.get(i);
            if (j > 0 && (this.f15390y || i == 0)) {
                long j2 = hVar.f15356b;
                if (j2 > 0) {
                    hVar.mo6469E(j2 + j);
                } else {
                    hVar.mo6469E(j);
                }
            }
            hVar.mo6456l(viewGroup, qVar, qVar2, arrayList, arrayList2);
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: u */
    public void mo6455u(View view) {
        super.mo6455u(view);
        int size = this.f15389x.size();
        for (int i = 0; i < size; i++) {
            this.f15389x.get(i).mo6455u(view);
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: v */
    public AbstractC3628h mo6454v(AbstractC3628h.AbstractC3632d dVar) {
        super.mo6454v(dVar);
        return this;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: w */
    public AbstractC3628h mo6453w(View view) {
        for (int i = 0; i < this.f15389x.size(); i++) {
            this.f15389x.get(i).mo6453w(view);
        }
        this.f15360f.remove(view);
        return this;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: x */
    public void mo6452x(View view) {
        super.mo6452x(view);
        int size = this.f15389x.size();
        for (int i = 0; i < size; i++) {
            this.f15389x.get(i).mo6452x(view);
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: y */
    public void mo6451y() {
        if (this.f15389x.isEmpty()) {
            m6491F();
            m6485m();
            return;
        }
        C3638b bVar = new C3638b(this);
        Iterator<AbstractC3628h> it = this.f15389x.iterator();
        while (it.hasNext()) {
            it.next().mo6462a(bVar);
        }
        this.f15391z = this.f15389x.size();
        if (!this.f15390y) {
            for (int i = 1; i < this.f15389x.size(); i++) {
                this.f15389x.get(i - 1).mo6462a(new C3637a(this, this.f15389x.get(i)));
            }
            AbstractC3628h hVar = this.f15389x.get(0);
            if (hVar != null) {
                hVar.mo6451y();
                return;
            }
            return;
        }
        Iterator<AbstractC3628h> it2 = this.f15389x.iterator();
        while (it2.hasNext()) {
            it2.next().mo6451y();
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: z */
    public /* bridge */ /* synthetic */ AbstractC3628h mo6450z(long j) {
        m6465J(j);
        return this;
    }
}
