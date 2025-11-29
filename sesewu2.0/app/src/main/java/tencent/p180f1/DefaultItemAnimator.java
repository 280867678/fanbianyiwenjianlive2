package tencent.p180f1;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p583s1.outline;

/* renamed from: tencent.f1.c */
/* loaded from: classes.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {

    /* renamed from: s */
    public static TimeInterpolator f8619s;

    /* renamed from: h */
    public ArrayList<RecyclerView.AbstractC0155d0> f8620h = new ArrayList<>();

    /* renamed from: i */
    public ArrayList<RecyclerView.AbstractC0155d0> f8621i = new ArrayList<>();

    /* renamed from: j */
    public ArrayList<C1804e> f8622j = new ArrayList<>();

    /* renamed from: k */
    public ArrayList<C1803d> f8623k = new ArrayList<>();

    /* renamed from: l */
    public ArrayList<ArrayList<RecyclerView.AbstractC0155d0>> f8624l = new ArrayList<>();

    /* renamed from: m */
    public ArrayList<ArrayList<C1804e>> f8625m = new ArrayList<>();

    /* renamed from: n */
    public ArrayList<ArrayList<C1803d>> f8626n = new ArrayList<>();

    /* renamed from: o */
    public ArrayList<RecyclerView.AbstractC0155d0> f8627o = new ArrayList<>();

    /* renamed from: p */
    public ArrayList<RecyclerView.AbstractC0155d0> f8628p = new ArrayList<>();

    /* renamed from: q */
    public ArrayList<RecyclerView.AbstractC0155d0> f8629q = new ArrayList<>();

    /* renamed from: r */
    public ArrayList<RecyclerView.AbstractC0155d0> f8630r = new ArrayList<>();

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: tencent.f1.c$a */
    /* loaded from: classes.dex */
    public class RunnableC1800a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f8631a;

        public RunnableC1800a(ArrayList arrayList) {
            this.f8631a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f8631a.iterator();
            while (it.hasNext()) {
                C1804e eVar = (C1804e) it.next();
                DefaultItemAnimator cVar = DefaultItemAnimator.this;
                RecyclerView.AbstractC0155d0 d0Var = eVar.f8640a;
                int i = eVar.f8641b;
                int i2 = eVar.f8642c;
                int i3 = eVar.f8643d;
                int i4 = eVar.f8644e;
                Objects.requireNonNull(cVar);
                View view = d0Var.itemView;
                int i5 = i3 - i;
                int i6 = i4 - i2;
                if (i5 != 0) {
                    view.animate().translationX(0.0f);
                }
                if (i6 != 0) {
                    view.animate().translationY(0.0f);
                }
                ViewPropertyAnimator animate = view.animate();
                cVar.f8628p.add(d0Var);
                animate.setDuration(cVar.f1034e).setListener(new C1807f(cVar, d0Var, i5, view, i6, animate)).start();
            }
            this.f8631a.clear();
            DefaultItemAnimator.this.f8625m.remove(this.f8631a);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: tencent.f1.c$b */
    /* loaded from: classes.dex */
    public class RunnableC1801b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f8632a;

        public RunnableC1801b(ArrayList arrayList) {
            this.f8632a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f8632a.iterator();
            while (it.hasNext()) {
                C1803d dVar = (C1803d) it.next();
                DefaultItemAnimator cVar = DefaultItemAnimator.this;
                Objects.requireNonNull(cVar);
                RecyclerView.AbstractC0155d0 d0Var = dVar.f8634a;
                View view = null;
                View view2 = d0Var == null ? null : d0Var.itemView;
                RecyclerView.AbstractC0155d0 d0Var2 = dVar.f8635b;
                if (d0Var2 != null) {
                    view = d0Var2.itemView;
                }
                if (view2 != null) {
                    ViewPropertyAnimator duration = view2.animate().setDuration(cVar.f1035f);
                    cVar.f8630r.add(dVar.f8634a);
                    duration.translationX(dVar.f8638e - dVar.f8636c);
                    duration.translationY(dVar.f8639f - dVar.f8637d);
                    duration.alpha(0.0f).setListener(new C1808g(cVar, dVar, duration, view2)).start();
                }
                if (view != null) {
                    ViewPropertyAnimator animate = view.animate();
                    cVar.f8630r.add(dVar.f8635b);
                    animate.translationX(0.0f).translationY(0.0f).setDuration(cVar.f1035f).alpha(1.0f).setListener(new C1809h(cVar, dVar, animate, view)).start();
                }
            }
            this.f8632a.clear();
            DefaultItemAnimator.this.f8626n.remove(this.f8632a);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: tencent.f1.c$c */
    /* loaded from: classes.dex */
    public class RunnableC1802c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f8633a;

        public RunnableC1802c(ArrayList arrayList) {
            this.f8633a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f8633a.iterator();
            while (it.hasNext()) {
                RecyclerView.AbstractC0155d0 d0Var = (RecyclerView.AbstractC0155d0) it.next();
                DefaultItemAnimator cVar = DefaultItemAnimator.this;
                Objects.requireNonNull(cVar);
                View view = d0Var.itemView;
                ViewPropertyAnimator animate = view.animate();
                cVar.f8627o.add(d0Var);
                animate.alpha(1.0f).setDuration(cVar.f1032c).setListener(new C1806e(cVar, d0Var, view, animate)).start();
            }
            this.f8633a.clear();
            DefaultItemAnimator.this.f8624l.remove(this.f8633a);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: tencent.f1.c$d */
    /* loaded from: classes.dex */
    public static class C1803d {

        /* renamed from: a */
        public RecyclerView.AbstractC0155d0 f8634a;

        /* renamed from: b */
        public RecyclerView.AbstractC0155d0 f8635b;

        /* renamed from: c */
        public int f8636c;

        /* renamed from: d */
        public int f8637d;

        /* renamed from: e */
        public int f8638e;

        /* renamed from: f */
        public int f8639f;

        public C1803d(RecyclerView.AbstractC0155d0 d0Var, RecyclerView.AbstractC0155d0 d0Var2, int i, int i2, int i3, int i4) {
            this.f8634a = d0Var;
            this.f8635b = d0Var2;
            this.f8636c = i;
            this.f8637d = i2;
            this.f8638e = i3;
            this.f8639f = i4;
        }

        public String toString() {
            StringBuilder T = outline.m3646T("ChangeInfo{oldHolder=");
            T.append(this.f8634a);
            T.append(", newHolder=");
            T.append(this.f8635b);
            T.append(", fromX=");
            T.append(this.f8636c);
            T.append(", fromY=");
            T.append(this.f8637d);
            T.append(", toX=");
            T.append(this.f8638e);
            T.append(", toY=");
            return outline.m3658H(T, this.f8639f, '}');
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: tencent.f1.c$e */
    /* loaded from: classes.dex */
    public static class C1804e {

        /* renamed from: a */
        public RecyclerView.AbstractC0155d0 f8640a;

        /* renamed from: b */
        public int f8641b;

        /* renamed from: c */
        public int f8642c;

        /* renamed from: d */
        public int f8643d;

        /* renamed from: e */
        public int f8644e;

        public C1804e(RecyclerView.AbstractC0155d0 d0Var, int i, int i2, int i3, int i4) {
            this.f8640a = d0Var;
            this.f8641b = i;
            this.f8642c = i2;
            this.f8643d = i3;
            this.f8644e = i4;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0163l
    /* renamed from: c */
    public boolean mo8814c(RecyclerView.AbstractC0155d0 d0Var, List<Object> list) {
        return !list.isEmpty() || super.mo8814c(d0Var, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0163l
    /* renamed from: f */
    public void mo8813f(RecyclerView.AbstractC0155d0 d0Var) {
        View view = d0Var.itemView;
        view.animate().cancel();
        int size = this.f8622j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f8622j.get(size).f8640a == d0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m12227d(d0Var);
                this.f8622j.remove(size);
            }
        }
        m8807q(this.f8623k, d0Var);
        if (this.f8620h.remove(d0Var)) {
            view.setAlpha(1.0f);
            m12227d(d0Var);
        }
        if (this.f8621i.remove(d0Var)) {
            view.setAlpha(1.0f);
            m12227d(d0Var);
        }
        for (int size2 = this.f8626n.size() - 1; size2 >= 0; size2--) {
            ArrayList<C1803d> arrayList = this.f8626n.get(size2);
            m8807q(arrayList, d0Var);
            if (arrayList.isEmpty()) {
                this.f8626n.remove(size2);
            }
        }
        for (int size3 = this.f8625m.size() - 1; size3 >= 0; size3--) {
            ArrayList<C1804e> arrayList2 = this.f8625m.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f8640a == d0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m12227d(d0Var);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f8625m.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f8624l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC0155d0> arrayList3 = this.f8624l.get(size5);
            if (arrayList3.remove(d0Var)) {
                view.setAlpha(1.0f);
                m12227d(d0Var);
                if (arrayList3.isEmpty()) {
                    this.f8624l.remove(size5);
                }
            }
        }
        this.f8629q.remove(d0Var);
        this.f8627o.remove(d0Var);
        this.f8630r.remove(d0Var);
        this.f8628p.remove(d0Var);
        m8808p();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0163l
    /* renamed from: g */
    public void mo8812g() {
        int size = this.f8622j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1804e eVar = this.f8622j.get(size);
            View view = eVar.f8640a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m12227d(eVar.f8640a);
            this.f8622j.remove(size);
        }
        int size2 = this.f8620h.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            m12227d(this.f8620h.get(size2));
            this.f8620h.remove(size2);
        }
        int size3 = this.f8621i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC0155d0 d0Var = this.f8621i.get(size3);
            d0Var.itemView.setAlpha(1.0f);
            m12227d(d0Var);
            this.f8621i.remove(size3);
        }
        int size4 = this.f8623k.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            C1803d dVar = this.f8623k.get(size4);
            RecyclerView.AbstractC0155d0 d0Var2 = dVar.f8634a;
            if (d0Var2 != null) {
                m8806r(dVar, d0Var2);
            }
            RecyclerView.AbstractC0155d0 d0Var3 = dVar.f8635b;
            if (d0Var3 != null) {
                m8806r(dVar, d0Var3);
            }
        }
        this.f8623k.clear();
        if (mo8811h()) {
            int size5 = this.f8625m.size();
            while (true) {
                size5--;
                if (size5 < 0) {
                    break;
                }
                ArrayList<C1804e> arrayList = this.f8625m.get(size5);
                int size6 = arrayList.size();
                while (true) {
                    size6--;
                    if (size6 >= 0) {
                        C1804e eVar2 = arrayList.get(size6);
                        View view2 = eVar2.f8640a.itemView;
                        view2.setTranslationY(0.0f);
                        view2.setTranslationX(0.0f);
                        m12227d(eVar2.f8640a);
                        arrayList.remove(size6);
                        if (arrayList.isEmpty()) {
                            this.f8625m.remove(arrayList);
                        }
                    }
                }
            }
            int size7 = this.f8624l.size();
            while (true) {
                size7--;
                if (size7 < 0) {
                    break;
                }
                ArrayList<RecyclerView.AbstractC0155d0> arrayList2 = this.f8624l.get(size7);
                int size8 = arrayList2.size();
                while (true) {
                    size8--;
                    if (size8 >= 0) {
                        RecyclerView.AbstractC0155d0 d0Var4 = arrayList2.get(size8);
                        d0Var4.itemView.setAlpha(1.0f);
                        m12227d(d0Var4);
                        arrayList2.remove(size8);
                        if (arrayList2.isEmpty()) {
                            this.f8624l.remove(arrayList2);
                        }
                    }
                }
            }
            int size9 = this.f8626n.size();
            while (true) {
                size9--;
                if (size9 >= 0) {
                    ArrayList<C1803d> arrayList3 = this.f8626n.get(size9);
                    int size10 = arrayList3.size();
                    while (true) {
                        size10--;
                        if (size10 >= 0) {
                            C1803d dVar2 = arrayList3.get(size10);
                            RecyclerView.AbstractC0155d0 d0Var5 = dVar2.f8634a;
                            if (d0Var5 != null) {
                                m8806r(dVar2, d0Var5);
                            }
                            RecyclerView.AbstractC0155d0 d0Var6 = dVar2.f8635b;
                            if (d0Var6 != null) {
                                m8806r(dVar2, d0Var6);
                            }
                            if (arrayList3.isEmpty()) {
                                this.f8626n.remove(arrayList3);
                            }
                        }
                    }
                } else {
                    m8809o(this.f8629q);
                    m8809o(this.f8628p);
                    m8809o(this.f8627o);
                    m8809o(this.f8630r);
                    m12226e();
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0163l
    /* renamed from: h */
    public boolean mo8811h() {
        return !this.f8621i.isEmpty() || !this.f8623k.isEmpty() || !this.f8622j.isEmpty() || !this.f8620h.isEmpty() || !this.f8628p.isEmpty() || !this.f8629q.isEmpty() || !this.f8627o.isEmpty() || !this.f8630r.isEmpty() || !this.f8625m.isEmpty() || !this.f8624l.isEmpty() || !this.f8626n.isEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0163l
    /* renamed from: j */
    public void mo8810j() {
        boolean z = !this.f8620h.isEmpty();
        boolean z2 = !this.f8622j.isEmpty();
        boolean z3 = !this.f8623k.isEmpty();
        boolean z4 = !this.f8621i.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.AbstractC0155d0> it = this.f8620h.iterator();
            while (it.hasNext()) {
                RecyclerView.AbstractC0155d0 next = it.next();
                View view = next.itemView;
                ViewPropertyAnimator animate = view.animate();
                this.f8629q.add(next);
                animate.setDuration(this.f1033d).alpha(0.0f).setListener(new C1805d(this, next, animate, view)).start();
            }
            this.f8620h.clear();
            if (z2) {
                ArrayList<C1804e> arrayList = new ArrayList<>();
                arrayList.addAll(this.f8622j);
                this.f8625m.add(arrayList);
                this.f8622j.clear();
                RunnableC1800a aVar = new RunnableC1800a(arrayList);
                if (z) {
                    View view2 = arrayList.get(0).f8640a.itemView;
                    long j = this.f1033d;
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    view2.postOnAnimationDelayed(aVar, j);
                } else {
                    aVar.run();
                }
            }
            if (z3) {
                ArrayList<C1803d> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f8623k);
                this.f8626n.add(arrayList2);
                this.f8623k.clear();
                RunnableC1801b bVar = new RunnableC1801b(arrayList2);
                if (z) {
                    View view3 = arrayList2.get(0).f8634a.itemView;
                    long j2 = this.f1033d;
                    AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                    view3.postOnAnimationDelayed(bVar, j2);
                } else {
                    bVar.run();
                }
            }
            if (z4) {
                ArrayList<RecyclerView.AbstractC0155d0> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f8621i);
                this.f8624l.add(arrayList3);
                this.f8621i.clear();
                RunnableC1802c cVar = new RunnableC1802c(arrayList3);
                if (z || z2 || z3) {
                    long j3 = 0;
                    long j4 = z ? this.f1033d : 0L;
                    long j5 = z2 ? this.f1034e : 0L;
                    if (z3) {
                        j3 = this.f1035f;
                    }
                    View view4 = arrayList3.get(0).itemView;
                    AtomicInteger atomicInteger3 = ViewCompat.f15283a;
                    view4.postOnAnimationDelayed(cVar, Math.max(j5, j3) + j4);
                    return;
                }
                cVar.run();
            }
        }
    }

    @Override // tencent.p180f1.SimpleItemAnimator
    /* renamed from: k */
    public boolean mo8771k(RecyclerView.AbstractC0155d0 d0Var) {
        m8805s(d0Var);
        d0Var.itemView.setAlpha(0.0f);
        this.f8621i.add(d0Var);
        return true;
    }

    @Override // tencent.p180f1.SimpleItemAnimator
    /* renamed from: l */
    public boolean mo8770l(RecyclerView.AbstractC0155d0 d0Var, RecyclerView.AbstractC0155d0 d0Var2, int i, int i2, int i3, int i4) {
        if (d0Var == d0Var2) {
            return mo8769m(d0Var, i, i2, i3, i4);
        }
        float translationX = d0Var.itemView.getTranslationX();
        float translationY = d0Var.itemView.getTranslationY();
        float alpha = d0Var.itemView.getAlpha();
        m8805s(d0Var);
        d0Var.itemView.setTranslationX(translationX);
        d0Var.itemView.setTranslationY(translationY);
        d0Var.itemView.setAlpha(alpha);
        m8805s(d0Var2);
        d0Var2.itemView.setTranslationX(-((int) ((i3 - i) - translationX)));
        d0Var2.itemView.setTranslationY(-((int) ((i4 - i2) - translationY)));
        d0Var2.itemView.setAlpha(0.0f);
        this.f8623k.add(new C1803d(d0Var, d0Var2, i, i2, i3, i4));
        return true;
    }

    @Override // tencent.p180f1.SimpleItemAnimator
    /* renamed from: m */
    public boolean mo8769m(RecyclerView.AbstractC0155d0 d0Var, int i, int i2, int i3, int i4) {
        View view = d0Var.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) d0Var.itemView.getTranslationY());
        m8805s(d0Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m12227d(d0Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f8622j.add(new C1804e(d0Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // tencent.p180f1.SimpleItemAnimator
    /* renamed from: n */
    public boolean mo8768n(RecyclerView.AbstractC0155d0 d0Var) {
        m8805s(d0Var);
        this.f8620h.add(d0Var);
        return true;
    }

    /* renamed from: o */
    public void m8809o(List<RecyclerView.AbstractC0155d0> list) {
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                list.get(size).itemView.animate().cancel();
            } else {
                return;
            }
        }
    }

    /* renamed from: p */
    public void m8808p() {
        if (!mo8811h()) {
            m12226e();
        }
    }

    /* renamed from: q */
    public final void m8807q(List<C1803d> list, RecyclerView.AbstractC0155d0 d0Var) {
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                C1803d dVar = list.get(size);
                if (m8806r(dVar, d0Var) && dVar.f8634a == null && dVar.f8635b == null) {
                    list.remove(dVar);
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: r */
    public final boolean m8806r(C1803d dVar, RecyclerView.AbstractC0155d0 d0Var) {
        if (dVar.f8635b == d0Var) {
            dVar.f8635b = null;
        } else if (dVar.f8634a != d0Var) {
            return false;
        } else {
            dVar.f8634a = null;
        }
        d0Var.itemView.setAlpha(1.0f);
        d0Var.itemView.setTranslationX(0.0f);
        d0Var.itemView.setTranslationY(0.0f);
        m12227d(d0Var);
        return true;
    }

    /* renamed from: s */
    public final void m8805s(RecyclerView.AbstractC0155d0 d0Var) {
        if (f8619s == null) {
            f8619s = new ValueAnimator().getInterpolator();
        }
        d0Var.itemView.animate().setInterpolator(f8619s);
        mo8813f(d0Var);
    }
}
