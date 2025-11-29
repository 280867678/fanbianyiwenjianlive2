package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p006b.p028g.p038l.C1158w;

/* renamed from: androidx.recyclerview.widget.d */
/* loaded from: classes.dex */
public class C0722d extends AbstractC0779s {

    /* renamed from: h */
    private static TimeInterpolator f3692h;

    /* renamed from: i */
    private ArrayList<RecyclerView.AbstractC0675d0> f3693i = new ArrayList<>();

    /* renamed from: j */
    private ArrayList<RecyclerView.AbstractC0675d0> f3694j = new ArrayList<>();

    /* renamed from: k */
    private ArrayList<C0732j> f3695k = new ArrayList<>();

    /* renamed from: l */
    private ArrayList<C0731i> f3696l = new ArrayList<>();

    /* renamed from: m */
    ArrayList<ArrayList<RecyclerView.AbstractC0675d0>> f3697m = new ArrayList<>();

    /* renamed from: n */
    ArrayList<ArrayList<C0732j>> f3698n = new ArrayList<>();

    /* renamed from: o */
    ArrayList<ArrayList<C0731i>> f3699o = new ArrayList<>();

    /* renamed from: p */
    ArrayList<RecyclerView.AbstractC0675d0> f3700p = new ArrayList<>();

    /* renamed from: q */
    ArrayList<RecyclerView.AbstractC0675d0> f3701q = new ArrayList<>();

    /* renamed from: r */
    ArrayList<RecyclerView.AbstractC0675d0> f3702r = new ArrayList<>();

    /* renamed from: s */
    ArrayList<RecyclerView.AbstractC0675d0> f3703s = new ArrayList<>();

    /* renamed from: androidx.recyclerview.widget.d$a */
    /* loaded from: classes.dex */
    class RunnableC0723a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3704a;

        RunnableC0723a(ArrayList arrayList) {
            this.f3704a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3704a.iterator();
            while (it.hasNext()) {
                C0732j c0732j = (C0732j) it.next();
                C0722d.this.m24289U(c0732j.f3738a, c0732j.f3739b, c0732j.f3740c, c0732j.f3741d, c0732j.f3742e);
            }
            this.f3704a.clear();
            C0722d.this.f3698n.remove(this.f3704a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.d$b */
    /* loaded from: classes.dex */
    class RunnableC0724b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3706a;

        RunnableC0724b(ArrayList arrayList) {
            this.f3706a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3706a.iterator();
            while (it.hasNext()) {
                C0722d.this.m24290T((C0731i) it.next());
            }
            this.f3706a.clear();
            C0722d.this.f3699o.remove(this.f3706a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.d$c */
    /* loaded from: classes.dex */
    class RunnableC0725c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3708a;

        RunnableC0725c(ArrayList arrayList) {
            this.f3708a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3708a.iterator();
            while (it.hasNext()) {
                C0722d.this.m24291S((RecyclerView.AbstractC0675d0) it.next());
            }
            this.f3708a.clear();
            C0722d.this.f3697m.remove(this.f3708a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.d$d */
    /* loaded from: classes.dex */
    public class C0726d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC0675d0 f3710a;

        /* renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f3711b;

        /* renamed from: c */
        final /* synthetic */ View f3712c;

        C0726d(RecyclerView.AbstractC0675d0 abstractC0675d0, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3710a = abstractC0675d0;
            this.f3711b = viewPropertyAnimator;
            this.f3712c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3711b.setListener(null);
            this.f3712c.setAlpha(1.0f);
            C0722d.this.m24113H(this.f3710a);
            C0722d.this.f3702r.remove(this.f3710a);
            C0722d.this.m24286X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0722d.this.m24112I(this.f3710a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.d$e */
    /* loaded from: classes.dex */
    public class C0727e extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC0675d0 f3714a;

        /* renamed from: b */
        final /* synthetic */ View f3715b;

        /* renamed from: c */
        final /* synthetic */ ViewPropertyAnimator f3716c;

        C0727e(RecyclerView.AbstractC0675d0 abstractC0675d0, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f3714a = abstractC0675d0;
            this.f3715b = view;
            this.f3716c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3715b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3716c.setListener(null);
            C0722d.this.m24119B(this.f3714a);
            C0722d.this.f3700p.remove(this.f3714a);
            C0722d.this.m24286X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0722d.this.m24118C(this.f3714a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.d$f */
    /* loaded from: classes.dex */
    public class C0728f extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC0675d0 f3718a;

        /* renamed from: b */
        final /* synthetic */ int f3719b;

        /* renamed from: c */
        final /* synthetic */ View f3720c;

        /* renamed from: d */
        final /* synthetic */ int f3721d;

        /* renamed from: e */
        final /* synthetic */ ViewPropertyAnimator f3722e;

        C0728f(RecyclerView.AbstractC0675d0 abstractC0675d0, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
            this.f3718a = abstractC0675d0;
            this.f3719b = i;
            this.f3720c = view;
            this.f3721d = i2;
            this.f3722e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f3719b != 0) {
                this.f3720c.setTranslationX(0.0f);
            }
            if (this.f3721d != 0) {
                this.f3720c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3722e.setListener(null);
            C0722d.this.m24115F(this.f3718a);
            C0722d.this.f3701q.remove(this.f3718a);
            C0722d.this.m24286X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0722d.this.m24114G(this.f3718a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.d$g */
    /* loaded from: classes.dex */
    public class C0729g extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C0731i f3724a;

        /* renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f3725b;

        /* renamed from: c */
        final /* synthetic */ View f3726c;

        C0729g(C0731i c0731i, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3724a = c0731i;
            this.f3725b = viewPropertyAnimator;
            this.f3726c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3725b.setListener(null);
            this.f3726c.setAlpha(1.0f);
            this.f3726c.setTranslationX(0.0f);
            this.f3726c.setTranslationY(0.0f);
            C0722d.this.m24117D(this.f3724a.f3732a, true);
            C0722d.this.f3703s.remove(this.f3724a.f3732a);
            C0722d.this.m24286X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0722d.this.m24116E(this.f3724a.f3732a, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.d$h */
    /* loaded from: classes.dex */
    public class C0730h extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C0731i f3728a;

        /* renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f3729b;

        /* renamed from: c */
        final /* synthetic */ View f3730c;

        C0730h(C0731i c0731i, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3728a = c0731i;
            this.f3729b = viewPropertyAnimator;
            this.f3730c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3729b.setListener(null);
            this.f3730c.setAlpha(1.0f);
            this.f3730c.setTranslationX(0.0f);
            this.f3730c.setTranslationY(0.0f);
            C0722d.this.m24117D(this.f3728a.f3733b, false);
            C0722d.this.f3703s.remove(this.f3728a.f3733b);
            C0722d.this.m24286X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0722d.this.m24116E(this.f3728a.f3733b, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.d$i */
    /* loaded from: classes.dex */
    public static class C0731i {

        /* renamed from: a */
        public RecyclerView.AbstractC0675d0 f3732a;

        /* renamed from: b */
        public RecyclerView.AbstractC0675d0 f3733b;

        /* renamed from: c */
        public int f3734c;

        /* renamed from: d */
        public int f3735d;

        /* renamed from: e */
        public int f3736e;

        /* renamed from: f */
        public int f3737f;

        private C0731i(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02) {
            this.f3732a = abstractC0675d0;
            this.f3733b = abstractC0675d02;
        }

        C0731i(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02, int i, int i2, int i3, int i4) {
            this(abstractC0675d0, abstractC0675d02);
            this.f3734c = i;
            this.f3735d = i2;
            this.f3736e = i3;
            this.f3737f = i4;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f3732a + ", newHolder=" + this.f3733b + ", fromX=" + this.f3734c + ", fromY=" + this.f3735d + ", toX=" + this.f3736e + ", toY=" + this.f3737f + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.d$j */
    /* loaded from: classes.dex */
    public static class C0732j {

        /* renamed from: a */
        public RecyclerView.AbstractC0675d0 f3738a;

        /* renamed from: b */
        public int f3739b;

        /* renamed from: c */
        public int f3740c;

        /* renamed from: d */
        public int f3741d;

        /* renamed from: e */
        public int f3742e;

        C0732j(RecyclerView.AbstractC0675d0 abstractC0675d0, int i, int i2, int i3, int i4) {
            this.f3738a = abstractC0675d0;
            this.f3739b = i;
            this.f3740c = i2;
            this.f3741d = i3;
            this.f3742e = i4;
        }
    }

    /* renamed from: V */
    private void m24288V(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        View view = abstractC0675d0.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.f3702r.add(abstractC0675d0);
        animate.setDuration(m24582o()).alpha(0.0f).setListener(new C0726d(abstractC0675d0, animate, view)).start();
    }

    /* renamed from: Y */
    private void m24285Y(List<C0731i> list, RecyclerView.AbstractC0675d0 abstractC0675d0) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C0731i c0731i = list.get(size);
            if (m24283a0(c0731i, abstractC0675d0) && c0731i.f3732a == null && c0731i.f3733b == null) {
                list.remove(c0731i);
            }
        }
    }

    /* renamed from: Z */
    private void m24284Z(C0731i c0731i) {
        RecyclerView.AbstractC0675d0 abstractC0675d0 = c0731i.f3732a;
        if (abstractC0675d0 != null) {
            m24283a0(c0731i, abstractC0675d0);
        }
        RecyclerView.AbstractC0675d0 abstractC0675d02 = c0731i.f3733b;
        if (abstractC0675d02 != null) {
            m24283a0(c0731i, abstractC0675d02);
        }
    }

    /* renamed from: a0 */
    private boolean m24283a0(C0731i c0731i, RecyclerView.AbstractC0675d0 abstractC0675d0) {
        boolean z = false;
        if (c0731i.f3733b == abstractC0675d0) {
            c0731i.f3733b = null;
        } else if (c0731i.f3732a != abstractC0675d0) {
            return false;
        } else {
            c0731i.f3732a = null;
            z = true;
        }
        abstractC0675d0.itemView.setAlpha(1.0f);
        abstractC0675d0.itemView.setTranslationX(0.0f);
        abstractC0675d0.itemView.setTranslationY(0.0f);
        m24117D(abstractC0675d0, z);
        return true;
    }

    /* renamed from: b0 */
    private void m24282b0(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        if (f3692h == null) {
            f3692h = new ValueAnimator().getInterpolator();
        }
        abstractC0675d0.itemView.animate().setInterpolator(f3692h);
        mo24280j(abstractC0675d0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0779s
    /* renamed from: A */
    public boolean mo24120A(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m24282b0(abstractC0675d0);
        this.f3693i.add(abstractC0675d0);
        return true;
    }

    /* renamed from: S */
    void m24291S(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        View view = abstractC0675d0.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.f3700p.add(abstractC0675d0);
        animate.alpha(1.0f).setDuration(m24585l()).setListener(new C0727e(abstractC0675d0, view, animate)).start();
    }

    /* renamed from: T */
    void m24290T(C0731i c0731i) {
        RecyclerView.AbstractC0675d0 abstractC0675d0 = c0731i.f3732a;
        View view = null;
        View view2 = abstractC0675d0 == null ? null : abstractC0675d0.itemView;
        RecyclerView.AbstractC0675d0 abstractC0675d02 = c0731i.f3733b;
        if (abstractC0675d02 != null) {
            view = abstractC0675d02.itemView;
        }
        if (view2 != null) {
            ViewPropertyAnimator duration = view2.animate().setDuration(m24584m());
            this.f3703s.add(c0731i.f3732a);
            duration.translationX(c0731i.f3736e - c0731i.f3734c);
            duration.translationY(c0731i.f3737f - c0731i.f3735d);
            duration.alpha(0.0f).setListener(new C0729g(c0731i, duration, view2)).start();
        }
        if (view != null) {
            ViewPropertyAnimator animate = view.animate();
            this.f3703s.add(c0731i.f3733b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m24584m()).alpha(1.0f).setListener(new C0730h(c0731i, animate, view)).start();
        }
    }

    /* renamed from: U */
    void m24289U(RecyclerView.AbstractC0675d0 abstractC0675d0, int i, int i2, int i3, int i4) {
        View view = abstractC0675d0.itemView;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.f3701q.add(abstractC0675d0);
        animate.setDuration(m24583n()).setListener(new C0728f(abstractC0675d0, i5, view, i6, animate)).start();
    }

    /* renamed from: W */
    void m24287W(List<RecyclerView.AbstractC0675d0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    /* renamed from: X */
    void m24286X() {
        if (!mo24278p()) {
            m24586i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: g */
    public boolean mo24281g(RecyclerView.AbstractC0675d0 abstractC0675d0, List<Object> list) {
        return !list.isEmpty() || super.mo24281g(abstractC0675d0, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: j */
    public void mo24280j(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        View view = abstractC0675d0.itemView;
        view.animate().cancel();
        int size = this.f3695k.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f3695k.get(size).f3738a == abstractC0675d0) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m24115F(abstractC0675d0);
                this.f3695k.remove(size);
            }
        }
        m24285Y(this.f3696l, abstractC0675d0);
        if (this.f3693i.remove(abstractC0675d0)) {
            view.setAlpha(1.0f);
            m24113H(abstractC0675d0);
        }
        if (this.f3694j.remove(abstractC0675d0)) {
            view.setAlpha(1.0f);
            m24119B(abstractC0675d0);
        }
        for (int size2 = this.f3699o.size() - 1; size2 >= 0; size2--) {
            ArrayList<C0731i> arrayList = this.f3699o.get(size2);
            m24285Y(arrayList, abstractC0675d0);
            if (arrayList.isEmpty()) {
                this.f3699o.remove(size2);
            }
        }
        for (int size3 = this.f3698n.size() - 1; size3 >= 0; size3--) {
            ArrayList<C0732j> arrayList2 = this.f3698n.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f3738a == abstractC0675d0) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m24115F(abstractC0675d0);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f3698n.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f3697m.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC0675d0> arrayList3 = this.f3697m.get(size5);
            if (arrayList3.remove(abstractC0675d0)) {
                view.setAlpha(1.0f);
                m24119B(abstractC0675d0);
                if (arrayList3.isEmpty()) {
                    this.f3697m.remove(size5);
                }
            }
        }
        this.f3702r.remove(abstractC0675d0);
        this.f3700p.remove(abstractC0675d0);
        this.f3703s.remove(abstractC0675d0);
        this.f3701q.remove(abstractC0675d0);
        m24286X();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: k */
    public void mo24279k() {
        int size = this.f3695k.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0732j c0732j = this.f3695k.get(size);
            View view = c0732j.f3738a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m24115F(c0732j.f3738a);
            this.f3695k.remove(size);
        }
        for (int size2 = this.f3693i.size() - 1; size2 >= 0; size2--) {
            m24113H(this.f3693i.get(size2));
            this.f3693i.remove(size2);
        }
        int size3 = this.f3694j.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC0675d0 abstractC0675d0 = this.f3694j.get(size3);
            abstractC0675d0.itemView.setAlpha(1.0f);
            m24119B(abstractC0675d0);
            this.f3694j.remove(size3);
        }
        for (int size4 = this.f3696l.size() - 1; size4 >= 0; size4--) {
            m24284Z(this.f3696l.get(size4));
        }
        this.f3696l.clear();
        if (!mo24278p()) {
            return;
        }
        for (int size5 = this.f3698n.size() - 1; size5 >= 0; size5--) {
            ArrayList<C0732j> arrayList = this.f3698n.get(size5);
            for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                C0732j c0732j2 = arrayList.get(size6);
                View view2 = c0732j2.f3738a.itemView;
                view2.setTranslationY(0.0f);
                view2.setTranslationX(0.0f);
                m24115F(c0732j2.f3738a);
                arrayList.remove(size6);
                if (arrayList.isEmpty()) {
                    this.f3698n.remove(arrayList);
                }
            }
        }
        for (int size7 = this.f3697m.size() - 1; size7 >= 0; size7--) {
            ArrayList<RecyclerView.AbstractC0675d0> arrayList2 = this.f3697m.get(size7);
            for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                RecyclerView.AbstractC0675d0 abstractC0675d02 = arrayList2.get(size8);
                abstractC0675d02.itemView.setAlpha(1.0f);
                m24119B(abstractC0675d02);
                arrayList2.remove(size8);
                if (arrayList2.isEmpty()) {
                    this.f3697m.remove(arrayList2);
                }
            }
        }
        for (int size9 = this.f3699o.size() - 1; size9 >= 0; size9--) {
            ArrayList<C0731i> arrayList3 = this.f3699o.get(size9);
            for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                m24284Z(arrayList3.get(size10));
                if (arrayList3.isEmpty()) {
                    this.f3699o.remove(arrayList3);
                }
            }
        }
        m24287W(this.f3702r);
        m24287W(this.f3701q);
        m24287W(this.f3700p);
        m24287W(this.f3703s);
        m24586i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: p */
    public boolean mo24278p() {
        return !this.f3694j.isEmpty() || !this.f3696l.isEmpty() || !this.f3695k.isEmpty() || !this.f3693i.isEmpty() || !this.f3701q.isEmpty() || !this.f3702r.isEmpty() || !this.f3700p.isEmpty() || !this.f3703s.isEmpty() || !this.f3698n.isEmpty() || !this.f3697m.isEmpty() || !this.f3699o.isEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: v */
    public void mo24277v() {
        boolean z = !this.f3693i.isEmpty();
        boolean z2 = !this.f3695k.isEmpty();
        boolean z3 = !this.f3696l.isEmpty();
        boolean z4 = !this.f3694j.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.AbstractC0675d0> it = this.f3693i.iterator();
            while (it.hasNext()) {
                m24288V(it.next());
            }
            this.f3693i.clear();
            if (z2) {
                ArrayList<C0732j> arrayList = new ArrayList<>();
                arrayList.addAll(this.f3695k);
                this.f3698n.add(arrayList);
                this.f3695k.clear();
                RunnableC0723a runnableC0723a = new RunnableC0723a(arrayList);
                if (z) {
                    C1158w.m22588g0(arrayList.get(0).f3738a.itemView, runnableC0723a, m24582o());
                } else {
                    runnableC0723a.run();
                }
            }
            if (z3) {
                ArrayList<C0731i> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f3696l);
                this.f3699o.add(arrayList2);
                this.f3696l.clear();
                RunnableC0724b runnableC0724b = new RunnableC0724b(arrayList2);
                if (z) {
                    C1158w.m22588g0(arrayList2.get(0).f3732a.itemView, runnableC0724b, m24582o());
                } else {
                    runnableC0724b.run();
                }
            }
            if (!z4) {
                return;
            }
            ArrayList<RecyclerView.AbstractC0675d0> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.f3694j);
            this.f3697m.add(arrayList3);
            this.f3694j.clear();
            RunnableC0725c runnableC0725c = new RunnableC0725c(arrayList3);
            if (!z && !z2 && !z3) {
                runnableC0725c.run();
                return;
            }
            long j = 0;
            long m24582o = z ? m24582o() : 0L;
            long m24583n = z2 ? m24583n() : 0L;
            if (z3) {
                j = m24584m();
            }
            C1158w.m22588g0(arrayList3.get(0).itemView, runnableC0725c, m24582o + Math.max(m24583n, j));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0779s
    /* renamed from: x */
    public boolean mo24097x(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m24282b0(abstractC0675d0);
        abstractC0675d0.itemView.setAlpha(0.0f);
        this.f3694j.add(abstractC0675d0);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0779s
    /* renamed from: y */
    public boolean mo24096y(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02, int i, int i2, int i3, int i4) {
        if (abstractC0675d0 == abstractC0675d02) {
            return mo24095z(abstractC0675d0, i, i2, i3, i4);
        }
        float translationX = abstractC0675d0.itemView.getTranslationX();
        float translationY = abstractC0675d0.itemView.getTranslationY();
        float alpha = abstractC0675d0.itemView.getAlpha();
        m24282b0(abstractC0675d0);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        abstractC0675d0.itemView.setTranslationX(translationX);
        abstractC0675d0.itemView.setTranslationY(translationY);
        abstractC0675d0.itemView.setAlpha(alpha);
        if (abstractC0675d02 != null) {
            m24282b0(abstractC0675d02);
            abstractC0675d02.itemView.setTranslationX(-i5);
            abstractC0675d02.itemView.setTranslationY(-i6);
            abstractC0675d02.itemView.setAlpha(0.0f);
        }
        this.f3696l.add(new C0731i(abstractC0675d0, abstractC0675d02, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0779s
    /* renamed from: z */
    public boolean mo24095z(RecyclerView.AbstractC0675d0 abstractC0675d0, int i, int i2, int i3, int i4) {
        View view = abstractC0675d0.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) abstractC0675d0.itemView.getTranslationY());
        m24282b0(abstractC0675d0);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m24115F(abstractC0675d0);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f3695k.add(new C0732j(abstractC0675d0, translationX, translationY, i3, i4));
        return true;
    }
}
