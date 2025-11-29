package a.t;

import a.t.j;
import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class p extends j {
    public int A;
    public ArrayList<j> y = new ArrayList<>();
    public boolean z = true;
    public boolean B = false;
    public int C = 0;

    /* loaded from: classes.dex */
    public class a extends m {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ j f1448a;

        public a(p pVar, j jVar) {
            this.f1448a = jVar;
        }

        @Override // a.t.j.d
        public void e(j jVar) {
            this.f1448a.y();
            jVar.v(this);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends m {

        /* renamed from: a  reason: collision with root package name */
        public p f1449a;

        public b(p pVar) {
            this.f1449a = pVar;
        }

        @Override // a.t.m, a.t.j.d
        public void c(j jVar) {
            p pVar = this.f1449a;
            if (!pVar.B) {
                pVar.F();
                this.f1449a.B = true;
            }
        }

        @Override // a.t.j.d
        public void e(j jVar) {
            p pVar = this.f1449a;
            int i = pVar.A - 1;
            pVar.A = i;
            if (i == 0) {
                pVar.B = false;
                pVar.m();
            }
            jVar.v(this);
        }
    }

    @Override // a.t.j
    public void A(j.c cVar) {
        this.t = cVar;
        this.C |= 8;
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).A(cVar);
        }
    }

    @Override // a.t.j
    public j B(TimeInterpolator timeInterpolator) {
        this.C |= 1;
        ArrayList<j> arrayList = this.y;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.y.get(i).B(timeInterpolator);
            }
        }
        this.f1428e = timeInterpolator;
        return this;
    }

    @Override // a.t.j
    public void C(f fVar) {
        this.u = fVar == null ? j.w : fVar;
        this.C |= 4;
        if (this.y != null) {
            for (int i = 0; i < this.y.size(); i++) {
                this.y.get(i).C(fVar);
            }
        }
    }

    @Override // a.t.j
    public void D(o oVar) {
        this.C |= 2;
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).D(oVar);
        }
    }

    @Override // a.t.j
    public j E(long j) {
        this.f1426c = j;
        return this;
    }

    @Override // a.t.j
    public String G(String str) {
        String G = super.G(str);
        for (int i = 0; i < this.y.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(G);
            sb.append("\n");
            sb.append(this.y.get(i).G(str + "  "));
            G = sb.toString();
        }
        return G;
    }

    public p H(j jVar) {
        this.y.add(jVar);
        jVar.j = this;
        long j = this.f1427d;
        if (j >= 0) {
            jVar.z(j);
        }
        if ((this.C & 1) != 0) {
            jVar.B(this.f1428e);
        }
        if ((this.C & 2) != 0) {
            jVar.D(null);
        }
        if ((this.C & 4) != 0) {
            jVar.C(this.u);
        }
        if ((this.C & 8) != 0) {
            jVar.A(this.t);
        }
        return this;
    }

    public j I(int i) {
        if (i < 0 || i >= this.y.size()) {
            return null;
        }
        return this.y.get(i);
    }

    public p J(int i) {
        if (i == 0) {
            this.z = true;
        } else if (i == 1) {
            this.z = false;
        } else {
            throw new AndroidRuntimeException(b.a.a.a.a.b("Invalid parameter for TransitionSet ordering: ", i));
        }
        return this;
    }

    @Override // a.t.j
    public j a(j.d dVar) {
        super.a(dVar);
        return this;
    }

    @Override // a.t.j
    public j b(View view) {
        for (int i = 0; i < this.y.size(); i++) {
            this.y.get(i).b(view);
        }
        this.f1430g.add(view);
        return this;
    }

    @Override // a.t.j
    public void d(r rVar) {
        if (s(rVar.f1454b)) {
            Iterator<j> it = this.y.iterator();
            while (it.hasNext()) {
                j next = it.next();
                if (next.s(rVar.f1454b)) {
                    next.d(rVar);
                    rVar.f1455c.add(next);
                }
            }
        }
    }

    @Override // a.t.j
    public void f(r rVar) {
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).f(rVar);
        }
    }

    @Override // a.t.j
    public void g(r rVar) {
        if (s(rVar.f1454b)) {
            Iterator<j> it = this.y.iterator();
            while (it.hasNext()) {
                j next = it.next();
                if (next.s(rVar.f1454b)) {
                    next.g(rVar);
                    rVar.f1455c.add(next);
                }
            }
        }
    }

    @Override // a.t.j
    /* renamed from: j */
    public j clone() {
        p pVar = (p) super.clone();
        pVar.y = new ArrayList<>();
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            j j = this.y.get(i).clone();
            pVar.y.add(j);
            j.j = pVar;
        }
        return pVar;
    }

    @Override // a.t.j
    public void l(ViewGroup viewGroup, s sVar, s sVar2, ArrayList<r> arrayList, ArrayList<r> arrayList2) {
        long j = this.f1426c;
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            j jVar = this.y.get(i);
            if (j > 0 && (this.z || i == 0)) {
                long j2 = jVar.f1426c;
                if (j2 > 0) {
                    jVar.E(j2 + j);
                } else {
                    jVar.E(j);
                }
            }
            jVar.l(viewGroup, sVar, sVar2, arrayList, arrayList2);
        }
    }

    @Override // a.t.j
    public void u(View view) {
        super.u(view);
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).u(view);
        }
    }

    @Override // a.t.j
    public j v(j.d dVar) {
        super.v(dVar);
        return this;
    }

    @Override // a.t.j
    public j w(View view) {
        for (int i = 0; i < this.y.size(); i++) {
            this.y.get(i).w(view);
        }
        this.f1430g.remove(view);
        return this;
    }

    @Override // a.t.j
    public void x(View view) {
        super.x(view);
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).x(view);
        }
    }

    @Override // a.t.j
    public void y() {
        if (this.y.isEmpty()) {
            F();
            m();
            return;
        }
        b bVar = new b(this);
        Iterator<j> it = this.y.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.A = this.y.size();
        if (!this.z) {
            for (int i = 1; i < this.y.size(); i++) {
                this.y.get(i - 1).a(new a(this, this.y.get(i)));
            }
            j jVar = this.y.get(0);
            if (jVar != null) {
                jVar.y();
                return;
            }
            return;
        }
        Iterator<j> it2 = this.y.iterator();
        while (it2.hasNext()) {
            it2.next().y();
        }
    }

    @Override // a.t.j
    public j z(long j) {
        ArrayList<j> arrayList;
        this.f1427d = j;
        if (j >= 0 && (arrayList = this.y) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.y.get(i).z(j);
            }
        }
        return this;
    }
}
