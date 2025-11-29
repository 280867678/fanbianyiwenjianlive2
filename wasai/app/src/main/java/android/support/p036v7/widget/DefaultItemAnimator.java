package android.support.p036v7.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: android.support.v7.widget.aj */
/* loaded from: classes.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {

    /* renamed from: i */
    private static TimeInterpolator f3797i;

    /* renamed from: j */
    private ArrayList<RecyclerView.AbstractC0681x> f3805j = new ArrayList<>();

    /* renamed from: k */
    private ArrayList<RecyclerView.AbstractC0681x> f3806k = new ArrayList<>();

    /* renamed from: l */
    private ArrayList<C0732b> f3807l = new ArrayList<>();

    /* renamed from: m */
    private ArrayList<C0731a> f3808m = new ArrayList<>();

    /* renamed from: a */
    ArrayList<ArrayList<RecyclerView.AbstractC0681x>> f3798a = new ArrayList<>();

    /* renamed from: b */
    ArrayList<ArrayList<C0732b>> f3799b = new ArrayList<>();

    /* renamed from: c */
    ArrayList<ArrayList<C0731a>> f3800c = new ArrayList<>();

    /* renamed from: d */
    ArrayList<RecyclerView.AbstractC0681x> f3801d = new ArrayList<>();

    /* renamed from: e */
    ArrayList<RecyclerView.AbstractC0681x> f3802e = new ArrayList<>();

    /* renamed from: f */
    ArrayList<RecyclerView.AbstractC0681x> f3803f = new ArrayList<>();

    /* renamed from: g */
    ArrayList<RecyclerView.AbstractC0681x> f3804g = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: android.support.v7.widget.aj$b */
    /* loaded from: classes.dex */
    public static class C0732b {

        /* renamed from: a */
        public RecyclerView.AbstractC0681x f3843a;

        /* renamed from: b */
        public int f3844b;

        /* renamed from: c */
        public int f3845c;

        /* renamed from: d */
        public int f3846d;

        /* renamed from: e */
        public int f3847e;

        C0732b(RecyclerView.AbstractC0681x xVar, int i, int i2, int i3, int i4) {
            this.f3843a = xVar;
            this.f3844b = i;
            this.f3845c = i2;
            this.f3846d = i3;
            this.f3847e = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: android.support.v7.widget.aj$a */
    /* loaded from: classes.dex */
    public static class C0731a {

        /* renamed from: a */
        public RecyclerView.AbstractC0681x f3837a;

        /* renamed from: b */
        public RecyclerView.AbstractC0681x f3838b;

        /* renamed from: c */
        public int f3839c;

        /* renamed from: d */
        public int f3840d;

        /* renamed from: e */
        public int f3841e;

        /* renamed from: f */
        public int f3842f;

        private C0731a(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0681x xVar2) {
            this.f3837a = xVar;
            this.f3838b = xVar2;
        }

        C0731a(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0681x xVar2, int i, int i2, int i3, int i4) {
            this(xVar, xVar2);
            this.f3839c = i;
            this.f3840d = i2;
            this.f3841e = i3;
            this.f3842f = i4;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f3837a + ", newHolder=" + this.f3838b + ", fromX=" + this.f3839c + ", fromY=" + this.f3840d + ", toX=" + this.f3841e + ", toY=" + this.f3842f + '}';
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: a */
    public void mo3220a() {
        boolean z = !this.f3805j.isEmpty();
        boolean z2 = !this.f3807l.isEmpty();
        boolean z3 = !this.f3808m.isEmpty();
        boolean z4 = !this.f3806k.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.AbstractC0681x> it2 = this.f3805j.iterator();
            while (it2.hasNext()) {
                m22310u(it2.next());
            }
            this.f3805j.clear();
            if (z2) {
                final ArrayList<C0732b> arrayList = new ArrayList<>();
                arrayList.addAll(this.f3807l);
                this.f3799b.add(arrayList);
                this.f3807l.clear();
                Runnable runnable = new Runnable() { // from class: android.support.v7.widget.aj.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            C0732b bVar = (C0732b) it3.next();
                            DefaultItemAnimator.this.m22314b(bVar.f3843a, bVar.f3844b, bVar.f3845c, bVar.f3846d, bVar.f3847e);
                        }
                        arrayList.clear();
                        DefaultItemAnimator.this.f3799b.remove(arrayList);
                    }
                };
                if (z) {
                    ViewCompat.m23685a(arrayList.get(0).f3843a.itemView, runnable, m22750g());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<C0731a> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f3808m);
                this.f3800c.add(arrayList2);
                this.f3808m.clear();
                Runnable runnable2 = new Runnable() { // from class: android.support.v7.widget.aj.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            DefaultItemAnimator.this.m22318a((C0731a) it3.next());
                        }
                        arrayList2.clear();
                        DefaultItemAnimator.this.f3800c.remove(arrayList2);
                    }
                };
                if (z) {
                    ViewCompat.m23685a(arrayList2.get(0).f3837a.itemView, runnable2, m22750g());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<RecyclerView.AbstractC0681x> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f3806k);
                this.f3798a.add(arrayList3);
                this.f3806k.clear();
                Runnable runnable3 = new Runnable() { // from class: android.support.v7.widget.aj.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            DefaultItemAnimator.this.m22311c((RecyclerView.AbstractC0681x) it3.next());
                        }
                        arrayList3.clear();
                        DefaultItemAnimator.this.f3798a.remove(arrayList3);
                    }
                };
                if (z || z2 || z3) {
                    long j = 0;
                    long g = z ? m22750g() : 0L;
                    long e = z2 ? m22754e() : 0L;
                    if (z3) {
                        j = m22748h();
                    }
                    ViewCompat.m23685a(arrayList3.get(0).itemView, runnable3, g + Math.max(e, j));
                    return;
                }
                runnable3.run();
            }
        }
    }

    @Override // android.support.p036v7.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo3219a(RecyclerView.AbstractC0681x xVar) {
        m22309v(xVar);
        this.f3805j.add(xVar);
        return true;
    }

    /* renamed from: u */
    private void m22310u(final RecyclerView.AbstractC0681x xVar) {
        final View view = xVar.itemView;
        final ViewPropertyAnimator animate = view.animate();
        this.f3803f.add(xVar);
        animate.setDuration(m22750g()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: android.support.v7.widget.aj.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m22066l(xVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                view.setAlpha(1.0f);
                DefaultItemAnimator.this.m22069i(xVar);
                DefaultItemAnimator.this.f3803f.remove(xVar);
                DefaultItemAnimator.this.m22312c();
            }
        }).start();
    }

    @Override // android.support.p036v7.widget.SimpleItemAnimator
    /* renamed from: b */
    public boolean mo3206b(RecyclerView.AbstractC0681x xVar) {
        m22309v(xVar);
        xVar.itemView.setAlpha(0.0f);
        this.f3806k.add(xVar);
        return true;
    }

    /* renamed from: c */
    void m22311c(final RecyclerView.AbstractC0681x xVar) {
        final View view = xVar.itemView;
        final ViewPropertyAnimator animate = view.animate();
        this.f3801d.add(xVar);
        animate.alpha(1.0f).setDuration(m22752f()).setListener(new AnimatorListenerAdapter() { // from class: android.support.v7.widget.aj.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m22064n(xVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                DefaultItemAnimator.this.m22067k(xVar);
                DefaultItemAnimator.this.f3801d.remove(xVar);
                DefaultItemAnimator.this.m22312c();
            }
        }).start();
    }

    @Override // android.support.p036v7.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo3218a(RecyclerView.AbstractC0681x xVar, int i, int i2, int i3, int i4) {
        View view = xVar.itemView;
        int translationX = i + ((int) xVar.itemView.getTranslationX());
        int translationY = i2 + ((int) xVar.itemView.getTranslationY());
        m22309v(xVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m22068j(xVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f3807l.add(new C0732b(xVar, translationX, translationY, i3, i4));
        return true;
    }

    /* renamed from: b */
    void m22314b(final RecyclerView.AbstractC0681x xVar, int i, int i2, int i3, int i4) {
        final View view = xVar.itemView;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator animate = view.animate();
        this.f3802e.add(xVar);
        animate.setDuration(m22754e()).setListener(new AnimatorListenerAdapter() { // from class: android.support.v7.widget.aj.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m22065m(xVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (i5 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i6 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                DefaultItemAnimator.this.m22068j(xVar);
                DefaultItemAnimator.this.f3802e.remove(xVar);
                DefaultItemAnimator.this.m22312c();
            }
        }).start();
    }

    @Override // android.support.p036v7.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo3217a(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0681x xVar2, int i, int i2, int i3, int i4) {
        if (xVar == xVar2) {
            return mo3218a(xVar, i, i2, i3, i4);
        }
        float translationX = xVar.itemView.getTranslationX();
        float translationY = xVar.itemView.getTranslationY();
        float alpha = xVar.itemView.getAlpha();
        m22309v(xVar);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        xVar.itemView.setTranslationX(translationX);
        xVar.itemView.setTranslationY(translationY);
        xVar.itemView.setAlpha(alpha);
        if (xVar2 != null) {
            m22309v(xVar2);
            xVar2.itemView.setTranslationX(-i5);
            xVar2.itemView.setTranslationY(-i6);
            xVar2.itemView.setAlpha(0.0f);
        }
        this.f3808m.add(new C0731a(xVar, xVar2, i, i2, i3, i4));
        return true;
    }

    /* renamed from: a */
    void m22318a(final C0731a aVar) {
        RecyclerView.AbstractC0681x xVar = aVar.f3837a;
        final View view = null;
        final View view2 = xVar == null ? null : xVar.itemView;
        RecyclerView.AbstractC0681x xVar2 = aVar.f3838b;
        if (xVar2 != null) {
            view = xVar2.itemView;
        }
        if (view2 != null) {
            final ViewPropertyAnimator duration = view2.animate().setDuration(m22748h());
            this.f3804g.add(aVar.f3837a);
            duration.translationX(aVar.f3841e - aVar.f3839c);
            duration.translationY(aVar.f3842f - aVar.f3840d);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: android.support.v7.widget.aj.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m22074b(aVar.f3837a, true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m22076a(aVar.f3837a, true);
                    DefaultItemAnimator.this.f3804g.remove(aVar.f3837a);
                    DefaultItemAnimator.this.m22312c();
                }
            }).start();
        }
        if (view != null) {
            final ViewPropertyAnimator animate = view.animate();
            this.f3804g.add(aVar.f3838b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m22748h()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: android.support.v7.widget.aj.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m22074b(aVar.f3838b, false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    animate.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m22076a(aVar.f3838b, false);
                    DefaultItemAnimator.this.f3804g.remove(aVar.f3838b);
                    DefaultItemAnimator.this.m22312c();
                }
            }).start();
        }
    }

    /* renamed from: a */
    private void m22315a(List<C0731a> list, RecyclerView.AbstractC0681x xVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C0731a aVar = list.get(size);
            if (m22317a(aVar, xVar) && aVar.f3837a == null && aVar.f3838b == null) {
                list.remove(aVar);
            }
        }
    }

    /* renamed from: b */
    private void m22313b(C0731a aVar) {
        if (aVar.f3837a != null) {
            m22317a(aVar, aVar.f3837a);
        }
        if (aVar.f3838b != null) {
            m22317a(aVar, aVar.f3838b);
        }
    }

    /* renamed from: a */
    private boolean m22317a(C0731a aVar, RecyclerView.AbstractC0681x xVar) {
        boolean z = false;
        if (aVar.f3838b == xVar) {
            aVar.f3838b = null;
        } else if (aVar.f3837a != xVar) {
            return false;
        } else {
            aVar.f3837a = null;
            z = true;
        }
        xVar.itemView.setAlpha(1.0f);
        xVar.itemView.setTranslationX(0.0f);
        xVar.itemView.setTranslationY(0.0f);
        m22076a(xVar, z);
        return true;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: d */
    public void mo3198d(RecyclerView.AbstractC0681x xVar) {
        View view = xVar.itemView;
        view.animate().cancel();
        int size = this.f3807l.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f3807l.get(size).f3843a == xVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m22068j(xVar);
                this.f3807l.remove(size);
            }
        }
        m22315a(this.f3808m, xVar);
        if (this.f3805j.remove(xVar)) {
            view.setAlpha(1.0f);
            m22069i(xVar);
        }
        if (this.f3806k.remove(xVar)) {
            view.setAlpha(1.0f);
            m22067k(xVar);
        }
        for (int size2 = this.f3800c.size() - 1; size2 >= 0; size2--) {
            ArrayList<C0731a> arrayList = this.f3800c.get(size2);
            m22315a(arrayList, xVar);
            if (arrayList.isEmpty()) {
                this.f3800c.remove(size2);
            }
        }
        for (int size3 = this.f3799b.size() - 1; size3 >= 0; size3--) {
            ArrayList<C0732b> arrayList2 = this.f3799b.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f3843a == xVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m22068j(xVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f3799b.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f3798a.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC0681x> arrayList3 = this.f3798a.get(size5);
            if (arrayList3.remove(xVar)) {
                view.setAlpha(1.0f);
                m22067k(xVar);
                if (arrayList3.isEmpty()) {
                    this.f3798a.remove(size5);
                }
            }
        }
        this.f3803f.remove(xVar);
        this.f3801d.remove(xVar);
        this.f3804g.remove(xVar);
        this.f3802e.remove(xVar);
        m22312c();
    }

    /* renamed from: v */
    private void m22309v(RecyclerView.AbstractC0681x xVar) {
        if (f3797i == null) {
            f3797i = new ValueAnimator().getInterpolator();
        }
        xVar.itemView.animate().setInterpolator(f3797i);
        mo3198d(xVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: b */
    public boolean mo3207b() {
        return !this.f3806k.isEmpty() || !this.f3808m.isEmpty() || !this.f3807l.isEmpty() || !this.f3805j.isEmpty() || !this.f3802e.isEmpty() || !this.f3803f.isEmpty() || !this.f3801d.isEmpty() || !this.f3804g.isEmpty() || !this.f3799b.isEmpty() || !this.f3798a.isEmpty() || !this.f3800c.isEmpty();
    }

    /* renamed from: c */
    void m22312c() {
        if (!mo3207b()) {
            m22747i();
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: d */
    public void mo3199d() {
        int size = this.f3807l.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0732b bVar = this.f3807l.get(size);
            View view = bVar.f3843a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m22068j(bVar.f3843a);
            this.f3807l.remove(size);
        }
        for (int size2 = this.f3805j.size() - 1; size2 >= 0; size2--) {
            m22069i(this.f3805j.get(size2));
            this.f3805j.remove(size2);
        }
        int size3 = this.f3806k.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC0681x xVar = this.f3806k.get(size3);
            xVar.itemView.setAlpha(1.0f);
            m22067k(xVar);
            this.f3806k.remove(size3);
        }
        for (int size4 = this.f3808m.size() - 1; size4 >= 0; size4--) {
            m22313b(this.f3808m.get(size4));
        }
        this.f3808m.clear();
        if (mo3207b()) {
            for (int size5 = this.f3799b.size() - 1; size5 >= 0; size5--) {
                ArrayList<C0732b> arrayList = this.f3799b.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    C0732b bVar2 = arrayList.get(size6);
                    View view2 = bVar2.f3843a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m22068j(bVar2.f3843a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f3799b.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f3798a.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC0681x> arrayList2 = this.f3798a.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC0681x xVar2 = arrayList2.get(size8);
                    xVar2.itemView.setAlpha(1.0f);
                    m22067k(xVar2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f3798a.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f3800c.size() - 1; size9 >= 0; size9--) {
                ArrayList<C0731a> arrayList3 = this.f3800c.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m22313b(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f3800c.remove(arrayList3);
                    }
                }
            }
            m22316a(this.f3803f);
            m22316a(this.f3802e);
            m22316a(this.f3801d);
            m22316a(this.f3804g);
            m22747i();
        }
    }

    /* renamed from: a */
    void m22316a(List<RecyclerView.AbstractC0681x> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: a */
    public boolean mo3216a(RecyclerView.AbstractC0681x xVar, List<Object> list) {
        return !list.isEmpty() || super.mo3216a(xVar, list);
    }
}
