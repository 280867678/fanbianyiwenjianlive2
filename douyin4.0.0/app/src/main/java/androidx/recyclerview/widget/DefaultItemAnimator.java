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

/* renamed from: androidx.recyclerview.widget.h */
/* loaded from: classes.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {

    /* renamed from: n */
    private static final boolean f7776n = false;

    /* renamed from: o */
    private static TimeInterpolator f7777o;

    /* renamed from: p */
    private ArrayList<RecyclerView.AbstractC0959t> f7785p = new ArrayList<>();

    /* renamed from: q */
    private ArrayList<RecyclerView.AbstractC0959t> f7786q = new ArrayList<>();

    /* renamed from: r */
    private ArrayList<C1012b> f7787r = new ArrayList<>();

    /* renamed from: s */
    private ArrayList<C1011a> f7788s = new ArrayList<>();

    /* renamed from: a */
    ArrayList<ArrayList<RecyclerView.AbstractC0959t>> f7778a = new ArrayList<>();

    /* renamed from: b */
    ArrayList<ArrayList<C1012b>> f7779b = new ArrayList<>();

    /* renamed from: c */
    ArrayList<ArrayList<C1011a>> f7780c = new ArrayList<>();

    /* renamed from: d */
    ArrayList<RecyclerView.AbstractC0959t> f7781d = new ArrayList<>();

    /* renamed from: e */
    ArrayList<RecyclerView.AbstractC0959t> f7782e = new ArrayList<>();

    /* renamed from: f */
    ArrayList<RecyclerView.AbstractC0959t> f7783f = new ArrayList<>();

    /* renamed from: g */
    ArrayList<RecyclerView.AbstractC0959t> f7784g = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.h$b */
    /* loaded from: classes.dex */
    public static class C1012b {

        /* renamed from: a */
        public RecyclerView.AbstractC0959t f7823a;

        /* renamed from: b */
        public int f7824b;

        /* renamed from: c */
        public int f7825c;

        /* renamed from: d */
        public int f7826d;

        /* renamed from: e */
        public int f7827e;

        C1012b(RecyclerView.AbstractC0959t tVar, int i, int i2, int i3, int i4) {
            this.f7823a = tVar;
            this.f7824b = i;
            this.f7825c = i2;
            this.f7826d = i3;
            this.f7827e = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.h$a */
    /* loaded from: classes.dex */
    public static class C1011a {

        /* renamed from: a */
        public RecyclerView.AbstractC0959t f7817a;

        /* renamed from: b */
        public RecyclerView.AbstractC0959t f7818b;

        /* renamed from: c */
        public int f7819c;

        /* renamed from: d */
        public int f7820d;

        /* renamed from: e */
        public int f7821e;

        /* renamed from: f */
        public int f7822f;

        private C1011a(RecyclerView.AbstractC0959t tVar, RecyclerView.AbstractC0959t tVar2) {
            this.f7817a = tVar;
            this.f7818b = tVar2;
        }

        C1011a(RecyclerView.AbstractC0959t tVar, RecyclerView.AbstractC0959t tVar2, int i, int i2, int i3, int i4) {
            this(tVar, tVar2);
            this.f7819c = i;
            this.f7820d = i2;
            this.f7821e = i3;
            this.f7822f = i4;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f7817a + ", newHolder=" + this.f7818b + ", fromX=" + this.f7819c + ", fromY=" + this.f7820d + ", toX=" + this.f7821e + ", toY=" + this.f7822f + '}';
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public void mo36260a() {
        boolean z = !this.f7785p.isEmpty();
        boolean z2 = !this.f7787r.isEmpty();
        boolean z3 = !this.f7788s.isEmpty();
        boolean z4 = !this.f7786q.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.AbstractC0959t> it = this.f7785p.iterator();
            while (it.hasNext()) {
                m36243w(it.next());
            }
            this.f7785p.clear();
            if (z2) {
                final ArrayList<C1012b> arrayList = new ArrayList<>();
                arrayList.addAll(this.f7787r);
                this.f7779b.add(arrayList);
                this.f7787r.clear();
                Runnable runnable = new Runnable() { // from class: androidx.recyclerview.widget.h.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            C1012b bVar = (C1012b) it2.next();
                            DefaultItemAnimator.this.m36249b(bVar.f7823a, bVar.f7824b, bVar.f7825c, bVar.f7826d, bVar.f7827e);
                        }
                        arrayList.clear();
                        DefaultItemAnimator.this.f7779b.remove(arrayList);
                    }
                };
                if (z) {
                    ViewCompat.m39050a(arrayList.get(0).f7823a.itemView, runnable, m36742g());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<C1011a> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f7788s);
                this.f7780c.add(arrayList2);
                this.f7788s.clear();
                Runnable runnable2 = new Runnable() { // from class: androidx.recyclerview.widget.h.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            DefaultItemAnimator.this.m36255a((C1011a) it2.next());
                        }
                        arrayList2.clear();
                        DefaultItemAnimator.this.f7780c.remove(arrayList2);
                    }
                };
                if (z) {
                    ViewCompat.m39050a(arrayList2.get(0).f7817a.itemView, runnable2, m36742g());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<RecyclerView.AbstractC0959t> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f7786q);
                this.f7778a.add(arrayList3);
                this.f7786q.clear();
                Runnable runnable3 = new Runnable() { // from class: androidx.recyclerview.widget.h.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            DefaultItemAnimator.this.m36246c((RecyclerView.AbstractC0959t) it2.next());
                        }
                        arrayList3.clear();
                        DefaultItemAnimator.this.f7778a.remove(arrayList3);
                    }
                };
                if (z || z2 || z3) {
                    long j = 0;
                    long g = z ? m36742g() : 0L;
                    long e = z2 ? m36746e() : 0L;
                    if (z3) {
                        j = m36740h();
                    }
                    ViewCompat.m39050a(arrayList3.get(0).itemView, runnable3, g + Math.max(e, j));
                    return;
                }
                runnable3.run();
            }
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo36259a(RecyclerView.AbstractC0959t tVar) {
        m36242x(tVar);
        this.f7785p.add(tVar);
        return true;
    }

    /* renamed from: w */
    private void m36243w(final RecyclerView.AbstractC0959t tVar) {
        final View view = tVar.itemView;
        final ViewPropertyAnimator animate = view.animate();
        this.f7783f.add(tVar);
        animate.setDuration(m36742g()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.h.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m36427n(tVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                view.setAlpha(1.0f);
                DefaultItemAnimator.this.m36430k(tVar);
                DefaultItemAnimator.this.f7783f.remove(tVar);
                DefaultItemAnimator.this.m36247c();
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: b */
    public boolean mo36250b(RecyclerView.AbstractC0959t tVar) {
        m36242x(tVar);
        tVar.itemView.setAlpha(0.0f);
        this.f7786q.add(tVar);
        return true;
    }

    /* renamed from: c */
    void m36246c(final RecyclerView.AbstractC0959t tVar) {
        final View view = tVar.itemView;
        final ViewPropertyAnimator animate = view.animate();
        this.f7781d.add(tVar);
        animate.alpha(1.0f).setDuration(m36744f()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.h.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m36425p(tVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                DefaultItemAnimator.this.m36428m(tVar);
                DefaultItemAnimator.this.f7781d.remove(tVar);
                DefaultItemAnimator.this.m36247c();
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo36258a(RecyclerView.AbstractC0959t tVar, int i, int i2, int i3, int i4) {
        View view = tVar.itemView;
        int translationX = i + ((int) tVar.itemView.getTranslationX());
        int translationY = i2 + ((int) tVar.itemView.getTranslationY());
        m36242x(tVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m36429l(tVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f7787r.add(new C1012b(tVar, translationX, translationY, i3, i4));
        return true;
    }

    /* renamed from: b */
    void m36249b(final RecyclerView.AbstractC0959t tVar, int i, int i2, int i3, int i4) {
        final View view = tVar.itemView;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator animate = view.animate();
        this.f7782e.add(tVar);
        animate.setDuration(m36746e()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.h.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m36426o(tVar);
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
                DefaultItemAnimator.this.m36429l(tVar);
                DefaultItemAnimator.this.f7782e.remove(tVar);
                DefaultItemAnimator.this.m36247c();
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo36257a(RecyclerView.AbstractC0959t tVar, RecyclerView.AbstractC0959t tVar2, int i, int i2, int i3, int i4) {
        if (tVar == tVar2) {
            return mo36258a(tVar, i, i2, i3, i4);
        }
        float translationX = tVar.itemView.getTranslationX();
        float translationY = tVar.itemView.getTranslationY();
        float alpha = tVar.itemView.getAlpha();
        m36242x(tVar);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        tVar.itemView.setTranslationX(translationX);
        tVar.itemView.setTranslationY(translationY);
        tVar.itemView.setAlpha(alpha);
        if (tVar2 != null) {
            m36242x(tVar2);
            tVar2.itemView.setTranslationX(-i5);
            tVar2.itemView.setTranslationY(-i6);
            tVar2.itemView.setAlpha(0.0f);
        }
        this.f7788s.add(new C1011a(tVar, tVar2, i, i2, i3, i4));
        return true;
    }

    /* renamed from: a */
    void m36255a(final C1011a aVar) {
        RecyclerView.AbstractC0959t tVar = aVar.f7817a;
        final View view = null;
        final View view2 = tVar == null ? null : tVar.itemView;
        RecyclerView.AbstractC0959t tVar2 = aVar.f7818b;
        if (tVar2 != null) {
            view = tVar2.itemView;
        }
        if (view2 != null) {
            final ViewPropertyAnimator duration = view2.animate().setDuration(m36740h());
            this.f7784g.add(aVar.f7817a);
            duration.translationX(aVar.f7821e - aVar.f7819c);
            duration.translationY(aVar.f7822f - aVar.f7820d);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.h.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m36436b(aVar.f7817a, true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m36439a(aVar.f7817a, true);
                    DefaultItemAnimator.this.f7784g.remove(aVar.f7817a);
                    DefaultItemAnimator.this.m36247c();
                }
            }).start();
        }
        if (view != null) {
            final ViewPropertyAnimator animate = view.animate();
            this.f7784g.add(aVar.f7818b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m36740h()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.h.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m36436b(aVar.f7818b, false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    animate.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m36439a(aVar.f7818b, false);
                    DefaultItemAnimator.this.f7784g.remove(aVar.f7818b);
                    DefaultItemAnimator.this.m36247c();
                }
            }).start();
        }
    }

    /* renamed from: a */
    private void m36252a(List<C1011a> list, RecyclerView.AbstractC0959t tVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C1011a aVar = list.get(size);
            if (m36254a(aVar, tVar) && aVar.f7817a == null && aVar.f7818b == null) {
                list.remove(aVar);
            }
        }
    }

    /* renamed from: b */
    private void m36248b(C1011a aVar) {
        if (aVar.f7817a != null) {
            m36254a(aVar, aVar.f7817a);
        }
        if (aVar.f7818b != null) {
            m36254a(aVar, aVar.f7818b);
        }
    }

    /* renamed from: a */
    private boolean m36254a(C1011a aVar, RecyclerView.AbstractC0959t tVar) {
        boolean z = false;
        if (aVar.f7818b == tVar) {
            aVar.f7818b = null;
        } else if (aVar.f7817a != tVar) {
            return false;
        } else {
            aVar.f7817a = null;
            z = true;
        }
        tVar.itemView.setAlpha(1.0f);
        tVar.itemView.setTranslationX(0.0f);
        tVar.itemView.setTranslationY(0.0f);
        m36439a(tVar, z);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: d */
    public void mo36244d(RecyclerView.AbstractC0959t tVar) {
        View view = tVar.itemView;
        view.animate().cancel();
        int size = this.f7787r.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f7787r.get(size).f7823a == tVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m36429l(tVar);
                this.f7787r.remove(size);
            }
        }
        m36252a(this.f7788s, tVar);
        if (this.f7785p.remove(tVar)) {
            view.setAlpha(1.0f);
            m36430k(tVar);
        }
        if (this.f7786q.remove(tVar)) {
            view.setAlpha(1.0f);
            m36428m(tVar);
        }
        for (int size2 = this.f7780c.size() - 1; size2 >= 0; size2--) {
            ArrayList<C1011a> arrayList = this.f7780c.get(size2);
            m36252a(arrayList, tVar);
            if (arrayList.isEmpty()) {
                this.f7780c.remove(size2);
            }
        }
        for (int size3 = this.f7779b.size() - 1; size3 >= 0; size3--) {
            ArrayList<C1012b> arrayList2 = this.f7779b.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f7823a == tVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m36429l(tVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f7779b.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f7778a.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC0959t> arrayList3 = this.f7778a.get(size5);
            if (arrayList3.remove(tVar)) {
                view.setAlpha(1.0f);
                m36428m(tVar);
                if (arrayList3.isEmpty()) {
                    this.f7778a.remove(size5);
                }
            }
        }
        this.f7783f.remove(tVar);
        this.f7781d.remove(tVar);
        this.f7784g.remove(tVar);
        this.f7782e.remove(tVar);
        m36247c();
    }

    /* renamed from: x */
    private void m36242x(RecyclerView.AbstractC0959t tVar) {
        if (f7777o == null) {
            f7777o = new ValueAnimator().getInterpolator();
        }
        tVar.itemView.animate().setInterpolator(f7777o);
        mo36244d(tVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: b */
    public boolean mo36251b() {
        return !this.f7786q.isEmpty() || !this.f7788s.isEmpty() || !this.f7787r.isEmpty() || !this.f7785p.isEmpty() || !this.f7782e.isEmpty() || !this.f7783f.isEmpty() || !this.f7781d.isEmpty() || !this.f7784g.isEmpty() || !this.f7779b.isEmpty() || !this.f7778a.isEmpty() || !this.f7780c.isEmpty();
    }

    /* renamed from: c */
    void m36247c() {
        if (!mo36251b()) {
            m36738i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: d */
    public void mo36245d() {
        int size = this.f7787r.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1012b bVar = this.f7787r.get(size);
            View view = bVar.f7823a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m36429l(bVar.f7823a);
            this.f7787r.remove(size);
        }
        for (int size2 = this.f7785p.size() - 1; size2 >= 0; size2--) {
            m36430k(this.f7785p.get(size2));
            this.f7785p.remove(size2);
        }
        int size3 = this.f7786q.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC0959t tVar = this.f7786q.get(size3);
            tVar.itemView.setAlpha(1.0f);
            m36428m(tVar);
            this.f7786q.remove(size3);
        }
        for (int size4 = this.f7788s.size() - 1; size4 >= 0; size4--) {
            m36248b(this.f7788s.get(size4));
        }
        this.f7788s.clear();
        if (mo36251b()) {
            for (int size5 = this.f7779b.size() - 1; size5 >= 0; size5--) {
                ArrayList<C1012b> arrayList = this.f7779b.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    C1012b bVar2 = arrayList.get(size6);
                    View view2 = bVar2.f7823a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m36429l(bVar2.f7823a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f7779b.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f7778a.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC0959t> arrayList2 = this.f7778a.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC0959t tVar2 = arrayList2.get(size8);
                    tVar2.itemView.setAlpha(1.0f);
                    m36428m(tVar2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f7778a.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f7780c.size() - 1; size9 >= 0; size9--) {
                ArrayList<C1011a> arrayList3 = this.f7780c.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m36248b(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f7780c.remove(arrayList3);
                    }
                }
            }
            m36253a(this.f7783f);
            m36253a(this.f7782e);
            m36253a(this.f7781d);
            m36253a(this.f7784g);
            m36738i();
        }
    }

    /* renamed from: a */
    void m36253a(List<RecyclerView.AbstractC0959t> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public boolean mo36256a(@NonNull RecyclerView.AbstractC0959t tVar, @NonNull List<Object> list) {
        return !list.isEmpty() || super.mo36256a(tVar, list);
    }
}
