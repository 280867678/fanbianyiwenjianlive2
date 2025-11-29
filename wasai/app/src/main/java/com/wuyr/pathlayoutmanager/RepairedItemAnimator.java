package com.wuyr.pathlayoutmanager;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.widget.RecyclerView;
import android.support.p036v7.widget.SimpleItemAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.wuyr.pathlayoutmanager.a */
/* loaded from: classes2.dex */
public class RepairedItemAnimator extends SimpleItemAnimator {

    /* renamed from: a */
    private static TimeInterpolator f23670a;

    /* renamed from: b */
    private ArrayList<RecyclerView.AbstractC0681x> f23671b;

    /* renamed from: c */
    private ArrayList<RecyclerView.AbstractC0681x> f23672c;

    /* renamed from: d */
    private ArrayList<C6184b> f23673d;

    /* renamed from: e */
    private ArrayList<C6183a> f23674e;

    /* renamed from: f */
    private ArrayList<ArrayList<RecyclerView.AbstractC0681x>> f23675f;

    /* renamed from: g */
    private ArrayList<ArrayList<C6184b>> f23676g;

    /* renamed from: i */
    private ArrayList<ArrayList<C6183a>> f23677i;

    /* renamed from: j */
    private ArrayList<RecyclerView.AbstractC0681x> f23678j;

    /* renamed from: k */
    private ArrayList<RecyclerView.AbstractC0681x> f23679k;

    /* renamed from: l */
    private ArrayList<RecyclerView.AbstractC0681x> f23680l;

    /* renamed from: m */
    private ArrayList<RecyclerView.AbstractC0681x> f23681m;

    /* renamed from: n */
    private AbstractC6185c f23682n;

    /* compiled from: RepairedItemAnimator.java */
    /* renamed from: com.wuyr.pathlayoutmanager.a$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6185c {
        /* renamed from: a */
        void m3182a(RecyclerView.AbstractC0681x xVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RepairedItemAnimator.java */
    /* renamed from: com.wuyr.pathlayoutmanager.a$b */
    /* loaded from: classes2.dex */
    public static class C6184b {

        /* renamed from: a */
        RecyclerView.AbstractC0681x f23717a;

        /* renamed from: b */
        int f23718b;

        /* renamed from: c */
        int f23719c;

        /* renamed from: d */
        int f23720d;

        /* renamed from: e */
        int f23721e;

        C6184b(RecyclerView.AbstractC0681x xVar, int i, int i2, int i3, int i4) {
            this.f23717a = xVar;
            this.f23718b = i;
            this.f23719c = i2;
            this.f23720d = i3;
            this.f23721e = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RepairedItemAnimator.java */
    /* renamed from: com.wuyr.pathlayoutmanager.a$a */
    /* loaded from: classes2.dex */
    public static class C6183a {

        /* renamed from: a */
        public RecyclerView.AbstractC0681x f23711a;

        /* renamed from: b */
        public RecyclerView.AbstractC0681x f23712b;

        /* renamed from: c */
        int f23713c;

        /* renamed from: d */
        int f23714d;

        /* renamed from: e */
        int f23715e;

        /* renamed from: f */
        int f23716f;

        private C6183a(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0681x xVar2) {
            this.f23711a = xVar;
            this.f23712b = xVar2;
        }

        C6183a(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0681x xVar2, int i, int i2, int i3, int i4) {
            this(xVar, xVar2);
            this.f23713c = i;
            this.f23714d = i2;
            this.f23715e = i3;
            this.f23716f = i4;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f23711a + ", newHolder=" + this.f23712b + ", fromX=" + this.f23713c + ", fromY=" + this.f23714d + ", toX=" + this.f23715e + ", toY=" + this.f23716f + '}';
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: a */
    public void mo3220a() {
        boolean z = !this.f23671b.isEmpty();
        boolean z2 = !this.f23673d.isEmpty();
        boolean z3 = !this.f23674e.isEmpty();
        boolean z4 = !this.f23672c.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.AbstractC0681x> it2 = this.f23671b.iterator();
            while (it2.hasNext()) {
                m3201c(it2.next());
            }
            this.f23671b.clear();
            if (z2) {
                final ArrayList<C6184b> arrayList = new ArrayList<>(this.f23673d);
                this.f23676g.add(arrayList);
                this.f23673d.clear();
                Runnable runnable = new Runnable() { // from class: com.wuyr.pathlayoutmanager.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            C6184b bVar = (C6184b) it3.next();
                            RepairedItemAnimator.this.m3205b(bVar.f23717a, bVar.f23718b, bVar.f23719c, bVar.f23720d, bVar.f23721e);
                        }
                        arrayList.clear();
                        RepairedItemAnimator.this.f23676g.remove(arrayList);
                    }
                };
                if (z) {
                    ViewCompat.m23685a(arrayList.get(0).f23717a.itemView, runnable, m22750g());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<C6183a> arrayList2 = new ArrayList<>(this.f23674e);
                this.f23677i.add(arrayList2);
                this.f23674e.clear();
                Runnable runnable2 = new Runnable() { // from class: com.wuyr.pathlayoutmanager.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            RepairedItemAnimator.this.m3215a((C6183a) it3.next());
                        }
                        arrayList2.clear();
                        RepairedItemAnimator.this.f23677i.remove(arrayList2);
                    }
                };
                if (z) {
                    ViewCompat.m23685a(arrayList2.get(0).f23711a.itemView, runnable2, m22750g());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<RecyclerView.AbstractC0681x> arrayList3 = new ArrayList<>(this.f23672c);
                this.f23675f.add(arrayList3);
                this.f23672c.clear();
                Runnable runnable3 = new Runnable() { // from class: com.wuyr.pathlayoutmanager.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            RepairedItemAnimator.this.m3191u((RecyclerView.AbstractC0681x) it3.next());
                        }
                        arrayList3.clear();
                        RepairedItemAnimator.this.f23675f.remove(arrayList3);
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
        m3190v(xVar);
        this.f23671b.add(xVar);
        return true;
    }

    /* renamed from: c */
    private void m3201c(final RecyclerView.AbstractC0681x xVar) {
        final View view = xVar.itemView;
        final ViewPropertyAnimator animate = view.animate();
        this.f23680l.add(xVar);
        animate.setDuration(m22750g()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.wuyr.pathlayoutmanager.a.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                RepairedItemAnimator.this.m22066l(xVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                view.setAlpha(1.0f);
                try {
                    RepairedItemAnimator.this.m22069i(xVar);
                } catch (Exception unused) {
                    if (RepairedItemAnimator.this.f23682n != null) {
                        RepairedItemAnimator.this.f23682n.m3182a(xVar);
                    }
                }
                RepairedItemAnimator.this.f23680l.remove(xVar);
                RepairedItemAnimator.this.m3202c();
            }
        }).start();
    }

    @Override // android.support.p036v7.widget.SimpleItemAnimator
    /* renamed from: b */
    public boolean mo3206b(RecyclerView.AbstractC0681x xVar) {
        m3190v(xVar);
        xVar.itemView.setAlpha(0.0f);
        this.f23672c.add(xVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m3191u(final RecyclerView.AbstractC0681x xVar) {
        final View view = xVar.itemView;
        final ViewPropertyAnimator animate = view.animate();
        this.f23678j.add(xVar);
        animate.alpha(1.0f).setDuration(m22752f()).setListener(new AnimatorListenerAdapter() { // from class: com.wuyr.pathlayoutmanager.a.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                RepairedItemAnimator.this.m22064n(xVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                try {
                    RepairedItemAnimator.this.m22067k(xVar);
                } catch (Exception unused) {
                    if (RepairedItemAnimator.this.f23682n != null) {
                        RepairedItemAnimator.this.f23682n.m3182a(xVar);
                    }
                }
                RepairedItemAnimator.this.f23678j.remove(xVar);
                RepairedItemAnimator.this.m3202c();
            }
        }).start();
    }

    @Override // android.support.p036v7.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo3218a(RecyclerView.AbstractC0681x xVar, int i, int i2, int i3, int i4) {
        View view = xVar.itemView;
        int translationX = i + ((int) xVar.itemView.getTranslationX());
        int translationY = i2 + ((int) xVar.itemView.getTranslationY());
        m3190v(xVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            try {
                m22068j(xVar);
                return false;
            } catch (Exception unused) {
                AbstractC6185c cVar = this.f23682n;
                if (cVar == null) {
                    return false;
                }
                cVar.m3182a(xVar);
                return false;
            }
        } else {
            if (i5 != 0) {
                view.setTranslationX(-i5);
            }
            if (i6 != 0) {
                view.setTranslationY(-i6);
            }
            this.f23673d.add(new C6184b(xVar, translationX, translationY, i3, i4));
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3205b(final RecyclerView.AbstractC0681x xVar, int i, int i2, int i3, int i4) {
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
        this.f23679k.add(xVar);
        animate.setDuration(m22754e()).setListener(new AnimatorListenerAdapter() { // from class: com.wuyr.pathlayoutmanager.a.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                RepairedItemAnimator.this.m22065m(xVar);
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
                try {
                    RepairedItemAnimator.this.m22068j(xVar);
                } catch (Exception unused) {
                    if (RepairedItemAnimator.this.f23682n != null) {
                        RepairedItemAnimator.this.f23682n.m3182a(xVar);
                    }
                }
                RepairedItemAnimator.this.f23679k.remove(xVar);
                RepairedItemAnimator.this.m3202c();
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
        m3190v(xVar);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        xVar.itemView.setTranslationX(translationX);
        xVar.itemView.setTranslationY(translationY);
        xVar.itemView.setAlpha(alpha);
        if (xVar2 != null) {
            m3190v(xVar2);
            xVar2.itemView.setTranslationX(-i5);
            xVar2.itemView.setTranslationY(-i6);
            xVar2.itemView.setAlpha(0.0f);
        }
        this.f23674e.add(new C6183a(xVar, xVar2, i, i2, i3, i4));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3215a(final C6183a aVar) {
        RecyclerView.AbstractC0681x xVar = aVar.f23711a;
        final View view = null;
        final View view2 = xVar == null ? null : xVar.itemView;
        RecyclerView.AbstractC0681x xVar2 = aVar.f23712b;
        if (xVar2 != null) {
            view = xVar2.itemView;
        }
        if (view2 != null) {
            final ViewPropertyAnimator duration = view2.animate().setDuration(m22748h());
            this.f23681m.add(aVar.f23711a);
            duration.translationX(aVar.f23715e - aVar.f23713c);
            duration.translationY(aVar.f23716f - aVar.f23714d);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.wuyr.pathlayoutmanager.a.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    RepairedItemAnimator.this.m22074b(aVar.f23711a, true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    try {
                        RepairedItemAnimator.this.m22076a(aVar.f23711a, true);
                    } catch (Exception unused) {
                        if (RepairedItemAnimator.this.f23682n != null) {
                            RepairedItemAnimator.this.f23682n.m3182a(aVar.f23711a);
                        }
                    }
                    RepairedItemAnimator.this.f23681m.remove(aVar.f23711a);
                    RepairedItemAnimator.this.m3202c();
                }
            }).start();
        }
        if (view != null) {
            final ViewPropertyAnimator animate = view.animate();
            this.f23681m.add(aVar.f23712b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m22748h()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.wuyr.pathlayoutmanager.a.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    RepairedItemAnimator.this.m22074b(aVar.f23712b, false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    animate.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    try {
                        RepairedItemAnimator.this.m22076a(aVar.f23712b, false);
                    } catch (Exception unused) {
                        if (RepairedItemAnimator.this.f23682n != null) {
                            RepairedItemAnimator.this.f23682n.m3182a(aVar.f23712b);
                        }
                    }
                    RepairedItemAnimator.this.f23681m.remove(aVar.f23712b);
                    RepairedItemAnimator.this.m3202c();
                }
            }).start();
        }
    }

    /* renamed from: a */
    private void m3208a(List<C6183a> list, RecyclerView.AbstractC0681x xVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C6183a aVar = list.get(size);
            if (m3214a(aVar, xVar) && aVar.f23711a == null && aVar.f23712b == null) {
                list.remove(aVar);
            }
        }
    }

    /* renamed from: b */
    private void m3204b(C6183a aVar) {
        if (aVar.f23711a != null) {
            m3214a(aVar, aVar.f23711a);
        }
        if (aVar.f23712b != null) {
            m3214a(aVar, aVar.f23712b);
        }
    }

    /* renamed from: a */
    private boolean m3214a(C6183a aVar, RecyclerView.AbstractC0681x xVar) {
        boolean z = false;
        if (aVar.f23712b == xVar) {
            aVar.f23712b = null;
        } else if (aVar.f23711a != xVar) {
            return false;
        } else {
            aVar.f23711a = null;
            z = true;
        }
        xVar.itemView.setAlpha(1.0f);
        xVar.itemView.setTranslationX(0.0f);
        xVar.itemView.setTranslationY(0.0f);
        try {
            m22076a(xVar, z);
        } catch (Exception unused) {
            AbstractC6185c cVar = this.f23682n;
            if (cVar != null) {
                cVar.m3182a(xVar);
            }
        }
        return true;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: d */
    public void mo3198d(RecyclerView.AbstractC0681x xVar) {
        View view = xVar.itemView;
        view.animate().cancel();
        int size = this.f23673d.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f23673d.get(size).f23717a == xVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                try {
                    m22068j(xVar);
                } catch (Exception unused) {
                    AbstractC6185c cVar = this.f23682n;
                    if (cVar != null) {
                        cVar.m3182a(xVar);
                    }
                }
                this.f23673d.remove(size);
            }
        }
        m3208a(this.f23674e, xVar);
        if (this.f23671b.remove(xVar)) {
            view.setAlpha(1.0f);
            try {
                m22069i(xVar);
            } catch (Exception unused2) {
                AbstractC6185c cVar2 = this.f23682n;
                if (cVar2 != null) {
                    cVar2.m3182a(xVar);
                }
            }
        }
        if (this.f23672c.remove(xVar)) {
            view.setAlpha(1.0f);
            try {
                m22067k(xVar);
            } catch (Exception unused3) {
                AbstractC6185c cVar3 = this.f23682n;
                if (cVar3 != null) {
                    cVar3.m3182a(xVar);
                }
            }
        }
        for (int size2 = this.f23677i.size() - 1; size2 >= 0; size2--) {
            ArrayList<C6183a> arrayList = this.f23677i.get(size2);
            m3208a(arrayList, xVar);
            if (arrayList.isEmpty()) {
                this.f23677i.remove(size2);
            }
        }
        for (int size3 = this.f23676g.size() - 1; size3 >= 0; size3--) {
            ArrayList<C6184b> arrayList2 = this.f23676g.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f23717a == xVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    try {
                        m22068j(xVar);
                    } catch (Exception unused4) {
                        AbstractC6185c cVar4 = this.f23682n;
                        if (cVar4 != null) {
                            cVar4.m3182a(xVar);
                        }
                    }
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f23676g.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f23675f.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC0681x> arrayList3 = this.f23675f.get(size5);
            if (arrayList3.remove(xVar)) {
                view.setAlpha(1.0f);
                try {
                    m22067k(xVar);
                } catch (Exception unused5) {
                    AbstractC6185c cVar5 = this.f23682n;
                    if (cVar5 != null) {
                        cVar5.m3182a(xVar);
                    }
                }
                if (arrayList3.isEmpty()) {
                    this.f23675f.remove(size5);
                }
            }
        }
        this.f23680l.remove(xVar);
        this.f23678j.remove(xVar);
        this.f23681m.remove(xVar);
        this.f23679k.remove(xVar);
        m3202c();
    }

    /* renamed from: v */
    private void m3190v(RecyclerView.AbstractC0681x xVar) {
        if (f23670a == null) {
            f23670a = new ValueAnimator().getInterpolator();
        }
        xVar.itemView.animate().setInterpolator(f23670a);
        mo3198d(xVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: b */
    public boolean mo3207b() {
        return !this.f23672c.isEmpty() || !this.f23674e.isEmpty() || !this.f23673d.isEmpty() || !this.f23671b.isEmpty() || !this.f23679k.isEmpty() || !this.f23680l.isEmpty() || !this.f23678j.isEmpty() || !this.f23681m.isEmpty() || !this.f23676g.isEmpty() || !this.f23675f.isEmpty() || !this.f23677i.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3202c() {
        if (!mo3207b()) {
            m22747i();
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: d */
    public void mo3199d() {
        int size = this.f23673d.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C6184b bVar = this.f23673d.get(size);
            View view = bVar.f23717a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            try {
                m22068j(bVar.f23717a);
            } catch (Exception unused) {
                AbstractC6185c cVar = this.f23682n;
                if (cVar != null) {
                    cVar.m3182a(bVar.f23717a);
                }
            }
            this.f23673d.remove(size);
        }
        for (int size2 = this.f23671b.size() - 1; size2 >= 0; size2--) {
            RecyclerView.AbstractC0681x xVar = this.f23671b.get(size2);
            try {
                m22069i(xVar);
            } catch (Exception unused2) {
                AbstractC6185c cVar2 = this.f23682n;
                if (cVar2 != null) {
                    cVar2.m3182a(xVar);
                }
            }
            this.f23671b.remove(size2);
        }
        int size3 = this.f23672c.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC0681x xVar2 = this.f23672c.get(size3);
            xVar2.itemView.setAlpha(1.0f);
            try {
                m22067k(xVar2);
            } catch (Exception unused3) {
                AbstractC6185c cVar3 = this.f23682n;
                if (cVar3 != null) {
                    cVar3.m3182a(xVar2);
                }
            }
            this.f23672c.remove(size3);
        }
        for (int size4 = this.f23674e.size() - 1; size4 >= 0; size4--) {
            m3204b(this.f23674e.get(size4));
        }
        this.f23674e.clear();
        if (mo3207b()) {
            for (int size5 = this.f23676g.size() - 1; size5 >= 0; size5--) {
                ArrayList<C6184b> arrayList = this.f23676g.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    C6184b bVar2 = arrayList.get(size6);
                    View view2 = bVar2.f23717a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    try {
                        m22068j(bVar2.f23717a);
                    } catch (Exception unused4) {
                        AbstractC6185c cVar4 = this.f23682n;
                        if (cVar4 != null) {
                            cVar4.m3182a(bVar2.f23717a);
                        }
                    }
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f23676g.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f23675f.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC0681x> arrayList2 = this.f23675f.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC0681x xVar3 = arrayList2.get(size8);
                    xVar3.itemView.setAlpha(1.0f);
                    try {
                        m22067k(xVar3);
                    } catch (Exception unused5) {
                        AbstractC6185c cVar5 = this.f23682n;
                        if (cVar5 != null) {
                            cVar5.m3182a(xVar3);
                        }
                    }
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f23675f.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f23677i.size() - 1; size9 >= 0; size9--) {
                ArrayList<C6183a> arrayList3 = this.f23677i.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m3204b(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f23677i.remove(arrayList3);
                    }
                }
            }
            m3209a(this.f23680l);
            m3209a(this.f23679k);
            m3209a(this.f23678j);
            m3209a(this.f23681m);
            m22747i();
        }
    }

    /* renamed from: a */
    private void m3209a(List<RecyclerView.AbstractC0681x> list) {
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
