package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: classes.dex */
public class h extends c0 {
    private static TimeInterpolator A;
    private static final boolean z = false;
    private ArrayList<RecyclerView.a0> o = new ArrayList<>();
    private ArrayList<RecyclerView.a0> p = new ArrayList<>();
    private ArrayList<j> q = new ArrayList<>();
    private ArrayList<i> r = new ArrayList<>();
    ArrayList<ArrayList<RecyclerView.a0>> s = new ArrayList<>();
    ArrayList<ArrayList<j>> t = new ArrayList<>();
    ArrayList<ArrayList<i>> u = new ArrayList<>();
    ArrayList<RecyclerView.a0> v = new ArrayList<>();
    ArrayList<RecyclerView.a0> w = new ArrayList<>();
    ArrayList<RecyclerView.a0> x = new ArrayList<>();
    ArrayList<RecyclerView.a0> y = new ArrayList<>();

    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ ArrayList o0;

        a(ArrayList arrayList) {
            this.o0 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.o0.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                h.this.b(jVar.f1673a, jVar.f1674b, jVar.f1675c, jVar.f1676d, jVar.e);
            }
            this.o0.clear();
            h.this.t.remove(this.o0);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        final /* synthetic */ ArrayList o0;

        b(ArrayList arrayList) {
            this.o0 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.o0.iterator();
            while (it.hasNext()) {
                h.this.a((i) it.next());
            }
            this.o0.clear();
            h.this.u.remove(this.o0);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    class c implements Runnable {
        final /* synthetic */ ArrayList o0;

        c(ArrayList arrayList) {
            this.o0 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.o0.iterator();
            while (it.hasNext()) {
                h.this.v((RecyclerView.a0) it.next());
            }
            this.o0.clear();
            h.this.s.remove(this.o0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {
        final /* synthetic */ RecyclerView.a0 o0;
        final /* synthetic */ ViewPropertyAnimator p0;
        final /* synthetic */ View q0;

        d(RecyclerView.a0 a0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.o0 = a0Var;
            this.p0 = viewPropertyAnimator;
            this.q0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.p0.setListener(null);
            this.q0.setAlpha(1.0f);
            h.this.n(this.o0);
            h.this.x.remove(this.o0);
            h.this.k();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            h.this.o(this.o0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {
        final /* synthetic */ RecyclerView.a0 o0;
        final /* synthetic */ View p0;
        final /* synthetic */ ViewPropertyAnimator q0;

        e(RecyclerView.a0 a0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.o0 = a0Var;
            this.p0 = view;
            this.q0 = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.p0.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.q0.setListener(null);
            h.this.j(this.o0);
            h.this.v.remove(this.o0);
            h.this.k();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            h.this.k(this.o0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {
        final /* synthetic */ RecyclerView.a0 o0;
        final /* synthetic */ int p0;
        final /* synthetic */ View q0;
        final /* synthetic */ int r0;
        final /* synthetic */ ViewPropertyAnimator s0;

        f(RecyclerView.a0 a0Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
            this.o0 = a0Var;
            this.p0 = i;
            this.q0 = view;
            this.r0 = i2;
            this.s0 = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.p0 != 0) {
                this.q0.setTranslationX(0.0f);
            }
            if (this.r0 != 0) {
                this.q0.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.s0.setListener(null);
            h.this.l(this.o0);
            h.this.w.remove(this.o0);
            h.this.k();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            h.this.m(this.o0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    public class g extends AnimatorListenerAdapter {
        final /* synthetic */ i o0;
        final /* synthetic */ ViewPropertyAnimator p0;
        final /* synthetic */ View q0;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.o0 = iVar;
            this.p0 = viewPropertyAnimator;
            this.q0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.p0.setListener(null);
            this.q0.setAlpha(1.0f);
            this.q0.setTranslationX(0.0f);
            this.q0.setTranslationY(0.0f);
            h.this.a(this.o0.f1669a, true);
            h.this.y.remove(this.o0.f1669a);
            h.this.k();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            h.this.b(this.o0.f1669a, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0051h extends AnimatorListenerAdapter {
        final /* synthetic */ i o0;
        final /* synthetic */ ViewPropertyAnimator p0;
        final /* synthetic */ View q0;

        C0051h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.o0 = iVar;
            this.p0 = viewPropertyAnimator;
            this.q0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.p0.setListener(null);
            this.q0.setAlpha(1.0f);
            this.q0.setTranslationX(0.0f);
            this.q0.setTranslationY(0.0f);
            h.this.a(this.o0.f1670b, false);
            h.this.y.remove(this.o0.f1670b);
            h.this.k();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            h.this.b(this.o0.f1670b, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.a0 f1673a;

        /* renamed from: b  reason: collision with root package name */
        public int f1674b;

        /* renamed from: c  reason: collision with root package name */
        public int f1675c;

        /* renamed from: d  reason: collision with root package name */
        public int f1676d;
        public int e;

        j(RecyclerView.a0 a0Var, int i, int i2, int i3, int i4) {
            this.f1673a = a0Var;
            this.f1674b = i;
            this.f1675c = i2;
            this.f1676d = i3;
            this.e = i4;
        }
    }

    private void w(RecyclerView.a0 a0Var) {
        View view = a0Var.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.x.add(a0Var);
        animate.setDuration(f()).alpha(0.0f).setListener(new d(a0Var, animate, view)).start();
    }

    private void x(RecyclerView.a0 a0Var) {
        if (A == null) {
            A = new ValueAnimator().getInterpolator();
        }
        a0Var.itemView.animate().setInterpolator(A);
        d(a0Var);
    }

    @Override // androidx.recyclerview.widget.c0
    public boolean a(RecyclerView.a0 a0Var, int i2, int i3, int i4, int i5) {
        View view = a0Var.itemView;
        int translationX = i2 + ((int) view.getTranslationX());
        int translationY = i3 + ((int) a0Var.itemView.getTranslationY());
        x(a0Var);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            l(a0Var);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        this.q.add(new j(a0Var, translationX, translationY, i4, i5));
        return true;
    }

    void b(RecyclerView.a0 a0Var, int i2, int i3, int i4, int i5) {
        View view = a0Var.itemView;
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        if (i6 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i7 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.w.add(a0Var);
        animate.setDuration(e()).setListener(new f(a0Var, i6, view, i7, animate)).start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void d(RecyclerView.a0 a0Var) {
        View view = a0Var.itemView;
        view.animate().cancel();
        int size = this.q.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.q.get(size).f1673a == a0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                l(a0Var);
                this.q.remove(size);
            }
        }
        a(this.r, a0Var);
        if (this.o.remove(a0Var)) {
            view.setAlpha(1.0f);
            n(a0Var);
        }
        if (this.p.remove(a0Var)) {
            view.setAlpha(1.0f);
            j(a0Var);
        }
        for (int size2 = this.u.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.u.get(size2);
            a(arrayList, a0Var);
            if (arrayList.isEmpty()) {
                this.u.remove(size2);
            }
        }
        for (int size3 = this.t.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.t.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f1673a == a0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    l(a0Var);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.t.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.s.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.a0> arrayList3 = this.s.get(size5);
            if (arrayList3.remove(a0Var)) {
                view.setAlpha(1.0f);
                j(a0Var);
                if (arrayList3.isEmpty()) {
                    this.s.remove(size5);
                }
            }
        }
        this.x.remove(a0Var);
        this.v.remove(a0Var);
        this.y.remove(a0Var);
        this.w.remove(a0Var);
        k();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean g() {
        return !this.p.isEmpty() || !this.r.isEmpty() || !this.q.isEmpty() || !this.o.isEmpty() || !this.w.isEmpty() || !this.x.isEmpty() || !this.v.isEmpty() || !this.y.isEmpty() || !this.t.isEmpty() || !this.s.isEmpty() || !this.u.isEmpty();
    }

    @Override // androidx.recyclerview.widget.c0
    public boolean h(RecyclerView.a0 a0Var) {
        x(a0Var);
        a0Var.itemView.setAlpha(0.0f);
        this.p.add(a0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void i() {
        boolean z2 = !this.o.isEmpty();
        boolean z3 = !this.q.isEmpty();
        boolean z4 = !this.r.isEmpty();
        boolean z5 = !this.p.isEmpty();
        if (z2 || z3 || z5 || z4) {
            Iterator<RecyclerView.a0> it = this.o.iterator();
            while (it.hasNext()) {
                w(it.next());
            }
            this.o.clear();
            if (z3) {
                ArrayList<j> arrayList = new ArrayList<>();
                arrayList.addAll(this.q);
                this.t.add(arrayList);
                this.q.clear();
                a aVar = new a(arrayList);
                if (z2) {
                    ViewCompat.a(arrayList.get(0).f1673a.itemView, aVar, f());
                } else {
                    aVar.run();
                }
            }
            if (z4) {
                ArrayList<i> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.r);
                this.u.add(arrayList2);
                this.r.clear();
                b bVar = new b(arrayList2);
                if (z2) {
                    ViewCompat.a(arrayList2.get(0).f1669a.itemView, bVar, f());
                } else {
                    bVar.run();
                }
            }
            if (z5) {
                ArrayList<RecyclerView.a0> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.p);
                this.s.add(arrayList3);
                this.p.clear();
                c cVar = new c(arrayList3);
                if (z2 || z3 || z4) {
                    long j2 = 0;
                    long f2 = z2 ? f() : 0L;
                    long e2 = z3 ? e() : 0L;
                    if (z4) {
                        j2 = d();
                    }
                    ViewCompat.a(arrayList3.get(0).itemView, cVar, f2 + Math.max(e2, j2));
                    return;
                }
                cVar.run();
            }
        }
    }

    void k() {
        if (!g()) {
            a();
        }
    }

    void v(RecyclerView.a0 a0Var) {
        View view = a0Var.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.v.add(a0Var);
        animate.alpha(1.0f).setDuration(c()).setListener(new e(a0Var, view, animate)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.a0 f1669a;

        /* renamed from: b  reason: collision with root package name */
        public RecyclerView.a0 f1670b;

        /* renamed from: c  reason: collision with root package name */
        public int f1671c;

        /* renamed from: d  reason: collision with root package name */
        public int f1672d;
        public int e;
        public int f;

        private i(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2) {
            this.f1669a = a0Var;
            this.f1670b = a0Var2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f1669a + ", newHolder=" + this.f1670b + ", fromX=" + this.f1671c + ", fromY=" + this.f1672d + ", toX=" + this.e + ", toY=" + this.f + '}';
        }

        i(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, int i, int i2, int i3, int i4) {
            this(a0Var, a0Var2);
            this.f1671c = i;
            this.f1672d = i2;
            this.e = i3;
            this.f = i4;
        }
    }

    private void b(i iVar) {
        RecyclerView.a0 a0Var = iVar.f1669a;
        if (a0Var != null) {
            a(iVar, a0Var);
        }
        RecyclerView.a0 a0Var2 = iVar.f1670b;
        if (a0Var2 != null) {
            a(iVar, a0Var2);
        }
    }

    @Override // androidx.recyclerview.widget.c0
    public boolean a(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, int i2, int i3, int i4, int i5) {
        if (a0Var == a0Var2) {
            return a(a0Var, i2, i3, i4, i5);
        }
        float translationX = a0Var.itemView.getTranslationX();
        float translationY = a0Var.itemView.getTranslationY();
        float alpha = a0Var.itemView.getAlpha();
        x(a0Var);
        int i6 = (int) ((i4 - i2) - translationX);
        int i7 = (int) ((i5 - i3) - translationY);
        a0Var.itemView.setTranslationX(translationX);
        a0Var.itemView.setTranslationY(translationY);
        a0Var.itemView.setAlpha(alpha);
        if (a0Var2 != null) {
            x(a0Var2);
            a0Var2.itemView.setTranslationX(-i6);
            a0Var2.itemView.setTranslationY(-i7);
            a0Var2.itemView.setAlpha(0.0f);
        }
        this.r.add(new i(a0Var, a0Var2, i2, i3, i4, i5));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void b() {
        int size = this.q.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.q.get(size);
            View view = jVar.f1673a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            l(jVar.f1673a);
            this.q.remove(size);
        }
        for (int size2 = this.o.size() - 1; size2 >= 0; size2--) {
            n(this.o.get(size2));
            this.o.remove(size2);
        }
        int size3 = this.p.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.a0 a0Var = this.p.get(size3);
            a0Var.itemView.setAlpha(1.0f);
            j(a0Var);
            this.p.remove(size3);
        }
        for (int size4 = this.r.size() - 1; size4 >= 0; size4--) {
            b(this.r.get(size4));
        }
        this.r.clear();
        if (g()) {
            for (int size5 = this.t.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.t.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f1673a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    l(jVar2.f1673a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.t.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.s.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.a0> arrayList2 = this.s.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.a0 a0Var2 = arrayList2.get(size8);
                    a0Var2.itemView.setAlpha(1.0f);
                    j(a0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.s.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.u.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.u.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    b(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.u.remove(arrayList3);
                    }
                }
            }
            a(this.x);
            a(this.w);
            a(this.v);
            a(this.y);
            a();
        }
    }

    void a(i iVar) {
        RecyclerView.a0 a0Var = iVar.f1669a;
        View view = null;
        View view2 = a0Var == null ? null : a0Var.itemView;
        RecyclerView.a0 a0Var2 = iVar.f1670b;
        if (a0Var2 != null) {
            view = a0Var2.itemView;
        }
        if (view2 != null) {
            ViewPropertyAnimator duration = view2.animate().setDuration(d());
            this.y.add(iVar.f1669a);
            duration.translationX(iVar.e - iVar.f1671c);
            duration.translationY(iVar.f - iVar.f1672d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view2)).start();
        }
        if (view != null) {
            ViewPropertyAnimator animate = view.animate();
            this.y.add(iVar.f1670b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(d()).alpha(1.0f).setListener(new C0051h(iVar, animate, view)).start();
        }
    }

    @Override // androidx.recyclerview.widget.c0
    public boolean i(RecyclerView.a0 a0Var) {
        x(a0Var);
        this.o.add(a0Var);
        return true;
    }

    private void a(List<i> list, RecyclerView.a0 a0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (a(iVar, a0Var) && iVar.f1669a == null && iVar.f1670b == null) {
                list.remove(iVar);
            }
        }
    }

    private boolean a(i iVar, RecyclerView.a0 a0Var) {
        boolean z2 = false;
        if (iVar.f1670b == a0Var) {
            iVar.f1670b = null;
        } else if (iVar.f1669a != a0Var) {
            return false;
        } else {
            iVar.f1669a = null;
            z2 = true;
        }
        a0Var.itemView.setAlpha(1.0f);
        a0Var.itemView.setTranslationX(0.0f);
        a0Var.itemView.setTranslationY(0.0f);
        a(a0Var, z2);
        return true;
    }

    void a(List<RecyclerView.a0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean a(@NonNull RecyclerView.a0 a0Var, @NonNull List<Object> list) {
        return !list.isEmpty() || super.a(a0Var, list);
    }
}
