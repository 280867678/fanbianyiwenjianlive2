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
    private static final boolean f6492n = false;

    /* renamed from: o */
    private static TimeInterpolator f6493o;

    /* renamed from: p */
    private ArrayList<RecyclerView.AbstractC0832u> f6501p = new ArrayList<>();

    /* renamed from: q */
    private ArrayList<RecyclerView.AbstractC0832u> f6502q = new ArrayList<>();

    /* renamed from: r */
    private ArrayList<C0871b> f6503r = new ArrayList<>();

    /* renamed from: s */
    private ArrayList<C0870a> f6504s = new ArrayList<>();

    /* renamed from: a */
    ArrayList<ArrayList<RecyclerView.AbstractC0832u>> f6494a = new ArrayList<>();

    /* renamed from: b */
    ArrayList<ArrayList<C0871b>> f6495b = new ArrayList<>();

    /* renamed from: c */
    ArrayList<ArrayList<C0870a>> f6496c = new ArrayList<>();

    /* renamed from: d */
    ArrayList<RecyclerView.AbstractC0832u> f6497d = new ArrayList<>();

    /* renamed from: e */
    ArrayList<RecyclerView.AbstractC0832u> f6498e = new ArrayList<>();

    /* renamed from: f */
    ArrayList<RecyclerView.AbstractC0832u> f6499f = new ArrayList<>();

    /* renamed from: g */
    ArrayList<RecyclerView.AbstractC0832u> f6500g = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.h$b */
    /* loaded from: classes.dex */
    public static class C0871b {

        /* renamed from: a */
        public RecyclerView.AbstractC0832u f6539a;

        /* renamed from: b */
        public int f6540b;

        /* renamed from: c */
        public int f6541c;

        /* renamed from: d */
        public int f6542d;

        /* renamed from: e */
        public int f6543e;

        C0871b(RecyclerView.AbstractC0832u uVar, int i, int i2, int i3, int i4) {
            this.f6539a = uVar;
            this.f6540b = i;
            this.f6541c = i2;
            this.f6542d = i3;
            this.f6543e = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.h$a */
    /* loaded from: classes.dex */
    public static class C0870a {

        /* renamed from: a */
        public RecyclerView.AbstractC0832u f6533a;

        /* renamed from: b */
        public RecyclerView.AbstractC0832u f6534b;

        /* renamed from: c */
        public int f6535c;

        /* renamed from: d */
        public int f6536d;

        /* renamed from: e */
        public int f6537e;

        /* renamed from: f */
        public int f6538f;

        private C0870a(RecyclerView.AbstractC0832u uVar, RecyclerView.AbstractC0832u uVar2) {
            this.f6533a = uVar;
            this.f6534b = uVar2;
        }

        C0870a(RecyclerView.AbstractC0832u uVar, RecyclerView.AbstractC0832u uVar2, int i, int i2, int i3, int i4) {
            this(uVar, uVar2);
            this.f6535c = i;
            this.f6536d = i2;
            this.f6537e = i3;
            this.f6538f = i4;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f6533a + ", newHolder=" + this.f6534b + ", fromX=" + this.f6535c + ", fromY=" + this.f6536d + ", toX=" + this.f6537e + ", toY=" + this.f6538f + '}';
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public void mo32199a() {
        boolean z = !this.f6501p.isEmpty();
        boolean z2 = !this.f6503r.isEmpty();
        boolean z3 = !this.f6504s.isEmpty();
        boolean z4 = !this.f6502q.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.AbstractC0832u> it = this.f6501p.iterator();
            while (it.hasNext()) {
                m32182w(it.next());
            }
            this.f6501p.clear();
            if (z2) {
                final ArrayList<C0871b> arrayList = new ArrayList<>();
                arrayList.addAll(this.f6503r);
                this.f6495b.add(arrayList);
                this.f6503r.clear();
                Runnable runnable = new Runnable() { // from class: androidx.recyclerview.widget.h.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            C0871b bVar = (C0871b) it2.next();
                            DefaultItemAnimator.this.m32188b(bVar.f6539a, bVar.f6540b, bVar.f6541c, bVar.f6542d, bVar.f6543e);
                        }
                        arrayList.clear();
                        DefaultItemAnimator.this.f6495b.remove(arrayList);
                    }
                };
                if (z) {
                    ViewCompat.m35284a(arrayList.get(0).f6539a.f6243a, runnable, m32863g());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<C0870a> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f6504s);
                this.f6496c.add(arrayList2);
                this.f6504s.clear();
                Runnable runnable2 = new Runnable() { // from class: androidx.recyclerview.widget.h.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            DefaultItemAnimator.this.m32194a((C0870a) it2.next());
                        }
                        arrayList2.clear();
                        DefaultItemAnimator.this.f6496c.remove(arrayList2);
                    }
                };
                if (z) {
                    ViewCompat.m35284a(arrayList2.get(0).f6533a.f6243a, runnable2, m32863g());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<RecyclerView.AbstractC0832u> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f6502q);
                this.f6494a.add(arrayList3);
                this.f6502q.clear();
                Runnable runnable3 = new Runnable() { // from class: androidx.recyclerview.widget.h.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            DefaultItemAnimator.this.m32185c((RecyclerView.AbstractC0832u) it2.next());
                        }
                        arrayList3.clear();
                        DefaultItemAnimator.this.f6494a.remove(arrayList3);
                    }
                };
                if (z || z2 || z3) {
                    long j = 0;
                    long g = z ? m32863g() : 0L;
                    long e = z2 ? m32867e() : 0L;
                    if (z3) {
                        j = m32861h();
                    }
                    ViewCompat.m35284a(arrayList3.get(0).f6243a, runnable3, g + Math.max(e, j));
                    return;
                }
                runnable3.run();
            }
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo32198a(RecyclerView.AbstractC0832u uVar) {
        m32181x(uVar);
        this.f6501p.add(uVar);
        return true;
    }

    /* renamed from: w */
    private void m32182w(final RecyclerView.AbstractC0832u uVar) {
        final View view = uVar.f6243a;
        final ViewPropertyAnimator animate = view.animate();
        this.f6499f.add(uVar);
        animate.setDuration(m32863g()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.h.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m32357n(uVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                view.setAlpha(1.0f);
                DefaultItemAnimator.this.m32360k(uVar);
                DefaultItemAnimator.this.f6499f.remove(uVar);
                DefaultItemAnimator.this.m32186c();
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: b */
    public boolean mo32189b(RecyclerView.AbstractC0832u uVar) {
        m32181x(uVar);
        uVar.f6243a.setAlpha(0.0f);
        this.f6502q.add(uVar);
        return true;
    }

    /* renamed from: c */
    void m32185c(final RecyclerView.AbstractC0832u uVar) {
        final View view = uVar.f6243a;
        final ViewPropertyAnimator animate = view.animate();
        this.f6497d.add(uVar);
        animate.alpha(1.0f).setDuration(m32865f()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.h.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m32355p(uVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                DefaultItemAnimator.this.m32358m(uVar);
                DefaultItemAnimator.this.f6497d.remove(uVar);
                DefaultItemAnimator.this.m32186c();
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo32197a(RecyclerView.AbstractC0832u uVar, int i, int i2, int i3, int i4) {
        View view = uVar.f6243a;
        int translationX = i + ((int) uVar.f6243a.getTranslationX());
        int translationY = i2 + ((int) uVar.f6243a.getTranslationY());
        m32181x(uVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m32359l(uVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f6503r.add(new C0871b(uVar, translationX, translationY, i3, i4));
        return true;
    }

    /* renamed from: b */
    void m32188b(final RecyclerView.AbstractC0832u uVar, int i, int i2, int i3, int i4) {
        final View view = uVar.f6243a;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator animate = view.animate();
        this.f6498e.add(uVar);
        animate.setDuration(m32867e()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.h.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m32356o(uVar);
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
                DefaultItemAnimator.this.m32359l(uVar);
                DefaultItemAnimator.this.f6498e.remove(uVar);
                DefaultItemAnimator.this.m32186c();
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo32196a(RecyclerView.AbstractC0832u uVar, RecyclerView.AbstractC0832u uVar2, int i, int i2, int i3, int i4) {
        if (uVar == uVar2) {
            return mo32197a(uVar, i, i2, i3, i4);
        }
        float translationX = uVar.f6243a.getTranslationX();
        float translationY = uVar.f6243a.getTranslationY();
        float alpha = uVar.f6243a.getAlpha();
        m32181x(uVar);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        uVar.f6243a.setTranslationX(translationX);
        uVar.f6243a.setTranslationY(translationY);
        uVar.f6243a.setAlpha(alpha);
        if (uVar2 != null) {
            m32181x(uVar2);
            uVar2.f6243a.setTranslationX(-i5);
            uVar2.f6243a.setTranslationY(-i6);
            uVar2.f6243a.setAlpha(0.0f);
        }
        this.f6504s.add(new C0870a(uVar, uVar2, i, i2, i3, i4));
        return true;
    }

    /* renamed from: a */
    void m32194a(final C0870a aVar) {
        RecyclerView.AbstractC0832u uVar = aVar.f6533a;
        final View view = null;
        final View view2 = uVar == null ? null : uVar.f6243a;
        RecyclerView.AbstractC0832u uVar2 = aVar.f6534b;
        if (uVar2 != null) {
            view = uVar2.f6243a;
        }
        if (view2 != null) {
            final ViewPropertyAnimator duration = view2.animate().setDuration(m32861h());
            this.f6500g.add(aVar.f6533a);
            duration.translationX(aVar.f6537e - aVar.f6535c);
            duration.translationY(aVar.f6538f - aVar.f6536d);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.h.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m32366b(aVar.f6533a, true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m32369a(aVar.f6533a, true);
                    DefaultItemAnimator.this.f6500g.remove(aVar.f6533a);
                    DefaultItemAnimator.this.m32186c();
                }
            }).start();
        }
        if (view != null) {
            final ViewPropertyAnimator animate = view.animate();
            this.f6500g.add(aVar.f6534b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m32861h()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.h.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m32366b(aVar.f6534b, false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    animate.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m32369a(aVar.f6534b, false);
                    DefaultItemAnimator.this.f6500g.remove(aVar.f6534b);
                    DefaultItemAnimator.this.m32186c();
                }
            }).start();
        }
    }

    /* renamed from: a */
    private void m32191a(List<C0870a> list, RecyclerView.AbstractC0832u uVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C0870a aVar = list.get(size);
            if (m32193a(aVar, uVar) && aVar.f6533a == null && aVar.f6534b == null) {
                list.remove(aVar);
            }
        }
    }

    /* renamed from: b */
    private void m32187b(C0870a aVar) {
        if (aVar.f6533a != null) {
            m32193a(aVar, aVar.f6533a);
        }
        if (aVar.f6534b != null) {
            m32193a(aVar, aVar.f6534b);
        }
    }

    /* renamed from: a */
    private boolean m32193a(C0870a aVar, RecyclerView.AbstractC0832u uVar) {
        boolean z = false;
        if (aVar.f6534b == uVar) {
            aVar.f6534b = null;
        } else if (aVar.f6533a != uVar) {
            return false;
        } else {
            aVar.f6533a = null;
            z = true;
        }
        uVar.f6243a.setAlpha(1.0f);
        uVar.f6243a.setTranslationX(0.0f);
        uVar.f6243a.setTranslationY(0.0f);
        m32369a(uVar, z);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: d */
    public void mo32183d(RecyclerView.AbstractC0832u uVar) {
        View view = uVar.f6243a;
        view.animate().cancel();
        int size = this.f6503r.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f6503r.get(size).f6539a == uVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m32359l(uVar);
                this.f6503r.remove(size);
            }
        }
        m32191a(this.f6504s, uVar);
        if (this.f6501p.remove(uVar)) {
            view.setAlpha(1.0f);
            m32360k(uVar);
        }
        if (this.f6502q.remove(uVar)) {
            view.setAlpha(1.0f);
            m32358m(uVar);
        }
        for (int size2 = this.f6496c.size() - 1; size2 >= 0; size2--) {
            ArrayList<C0870a> arrayList = this.f6496c.get(size2);
            m32191a(arrayList, uVar);
            if (arrayList.isEmpty()) {
                this.f6496c.remove(size2);
            }
        }
        for (int size3 = this.f6495b.size() - 1; size3 >= 0; size3--) {
            ArrayList<C0871b> arrayList2 = this.f6495b.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f6539a == uVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m32359l(uVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f6495b.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f6494a.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC0832u> arrayList3 = this.f6494a.get(size5);
            if (arrayList3.remove(uVar)) {
                view.setAlpha(1.0f);
                m32358m(uVar);
                if (arrayList3.isEmpty()) {
                    this.f6494a.remove(size5);
                }
            }
        }
        this.f6499f.remove(uVar);
        this.f6497d.remove(uVar);
        this.f6500g.remove(uVar);
        this.f6498e.remove(uVar);
        m32186c();
    }

    /* renamed from: x */
    private void m32181x(RecyclerView.AbstractC0832u uVar) {
        if (f6493o == null) {
            f6493o = new ValueAnimator().getInterpolator();
        }
        uVar.f6243a.animate().setInterpolator(f6493o);
        mo32183d(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: b */
    public boolean mo32190b() {
        return !this.f6502q.isEmpty() || !this.f6504s.isEmpty() || !this.f6503r.isEmpty() || !this.f6501p.isEmpty() || !this.f6498e.isEmpty() || !this.f6499f.isEmpty() || !this.f6497d.isEmpty() || !this.f6500g.isEmpty() || !this.f6495b.isEmpty() || !this.f6494a.isEmpty() || !this.f6496c.isEmpty();
    }

    /* renamed from: c */
    void m32186c() {
        if (!mo32190b()) {
            m32859i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: d */
    public void mo32184d() {
        int size = this.f6503r.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0871b bVar = this.f6503r.get(size);
            View view = bVar.f6539a.f6243a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m32359l(bVar.f6539a);
            this.f6503r.remove(size);
        }
        for (int size2 = this.f6501p.size() - 1; size2 >= 0; size2--) {
            m32360k(this.f6501p.get(size2));
            this.f6501p.remove(size2);
        }
        int size3 = this.f6502q.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC0832u uVar = this.f6502q.get(size3);
            uVar.f6243a.setAlpha(1.0f);
            m32358m(uVar);
            this.f6502q.remove(size3);
        }
        for (int size4 = this.f6504s.size() - 1; size4 >= 0; size4--) {
            m32187b(this.f6504s.get(size4));
        }
        this.f6504s.clear();
        if (mo32190b()) {
            for (int size5 = this.f6495b.size() - 1; size5 >= 0; size5--) {
                ArrayList<C0871b> arrayList = this.f6495b.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    C0871b bVar2 = arrayList.get(size6);
                    View view2 = bVar2.f6539a.f6243a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m32359l(bVar2.f6539a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f6495b.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f6494a.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC0832u> arrayList2 = this.f6494a.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC0832u uVar2 = arrayList2.get(size8);
                    uVar2.f6243a.setAlpha(1.0f);
                    m32358m(uVar2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f6494a.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f6496c.size() - 1; size9 >= 0; size9--) {
                ArrayList<C0870a> arrayList3 = this.f6496c.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m32187b(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f6496c.remove(arrayList3);
                    }
                }
            }
            m32192a(this.f6499f);
            m32192a(this.f6498e);
            m32192a(this.f6497d);
            m32192a(this.f6500g);
            m32859i();
        }
    }

    /* renamed from: a */
    void m32192a(List<RecyclerView.AbstractC0832u> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f6243a.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public boolean mo32195a(@NonNull RecyclerView.AbstractC0832u uVar, @NonNull List<Object> list) {
        return !list.isEmpty() || super.mo32195a(uVar, list);
    }
}
