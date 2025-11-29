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
import p006b.p028g.p038l.C1132w;

/* renamed from: androidx.recyclerview.widget.d */
/* loaded from: classes.dex */
public class C0705d extends AbstractC0755s {

    /* renamed from: h */
    private static TimeInterpolator f3689h;

    /* renamed from: i */
    private ArrayList<RecyclerView.AbstractC0658d0> f3690i = new ArrayList<>();

    /* renamed from: j */
    private ArrayList<RecyclerView.AbstractC0658d0> f3691j = new ArrayList<>();

    /* renamed from: k */
    private ArrayList<C0715j> f3692k = new ArrayList<>();

    /* renamed from: l */
    private ArrayList<C0714i> f3693l = new ArrayList<>();

    /* renamed from: m */
    ArrayList<ArrayList<RecyclerView.AbstractC0658d0>> f3694m = new ArrayList<>();

    /* renamed from: n */
    ArrayList<ArrayList<C0715j>> f3695n = new ArrayList<>();

    /* renamed from: o */
    ArrayList<ArrayList<C0714i>> f3696o = new ArrayList<>();

    /* renamed from: p */
    ArrayList<RecyclerView.AbstractC0658d0> f3697p = new ArrayList<>();

    /* renamed from: q */
    ArrayList<RecyclerView.AbstractC0658d0> f3698q = new ArrayList<>();

    /* renamed from: r */
    ArrayList<RecyclerView.AbstractC0658d0> f3699r = new ArrayList<>();

    /* renamed from: s */
    ArrayList<RecyclerView.AbstractC0658d0> f3700s = new ArrayList<>();

    /* renamed from: androidx.recyclerview.widget.d$a */
    /* loaded from: classes.dex */
    class RunnableC0706a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3701a;

        RunnableC0706a(ArrayList arrayList) {
            this.f3701a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3701a.iterator();
            while (it.hasNext()) {
                C0715j c0715j = (C0715j) it.next();
                C0705d.this.mo4414T(c0715j.f3735a, c0715j.f3736b, c0715j.f3737c, c0715j.f3738d, c0715j.f3739e);
            }
            this.f3701a.clear();
            C0705d.this.f3695n.remove(this.f3701a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.d$b */
    /* loaded from: classes.dex */
    class RunnableC0707b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3703a;

        RunnableC0707b(ArrayList arrayList) {
            this.f3703a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3703a.iterator();
            while (it.hasNext()) {
                C0705d.this.mo4413S((C0714i) it.next());
            }
            this.f3703a.clear();
            C0705d.this.f3696o.remove(this.f3703a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.d$c */
    /* loaded from: classes.dex */
    class RunnableC0708c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f3705a;

        RunnableC0708c(ArrayList arrayList) {
            this.f3705a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3705a.iterator();
            while (it.hasNext()) {
                C0705d.this.mo4412R((RecyclerView.AbstractC0658d0) it.next());
            }
            this.f3705a.clear();
            C0705d.this.f3694m.remove(this.f3705a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.d$d */
    /* loaded from: classes.dex */
    public class C0709d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC0658d0 f3707a;

        /* renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f3708b;

        /* renamed from: c */
        final /* synthetic */ View f3709c;

        C0709d(RecyclerView.AbstractC0658d0 abstractC0658d0, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3707a = abstractC0658d0;
            this.f3708b = viewPropertyAnimator;
            this.f3709c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3708b.setListener(null);
            this.f3709c.setAlpha(1.0f);
            C0705d.this.mo4566G(this.f3707a);
            C0705d.this.f3699r.remove(this.f3707a);
            C0705d.this.mo4416W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0705d.this.mo4567H(this.f3707a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.d$e */
    /* loaded from: classes.dex */
    public class C0710e extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC0658d0 f3711a;

        /* renamed from: b */
        final /* synthetic */ View f3712b;

        /* renamed from: c */
        final /* synthetic */ ViewPropertyAnimator f3713c;

        C0710e(RecyclerView.AbstractC0658d0 abstractC0658d0, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f3711a = abstractC0658d0;
            this.f3712b = view;
            this.f3713c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3712b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3713c.setListener(null);
            C0705d.this.mo4560A(this.f3711a);
            C0705d.this.f3697p.remove(this.f3711a);
            C0705d.this.mo4416W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0705d.this.mo4561B(this.f3711a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.d$f */
    /* loaded from: classes.dex */
    public class C0711f extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC0658d0 f3715a;

        /* renamed from: b */
        final /* synthetic */ int f3716b;

        /* renamed from: c */
        final /* synthetic */ View f3717c;

        /* renamed from: d */
        final /* synthetic */ int f3718d;

        /* renamed from: e */
        final /* synthetic */ ViewPropertyAnimator f3719e;

        C0711f(RecyclerView.AbstractC0658d0 abstractC0658d0, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
            this.f3715a = abstractC0658d0;
            this.f3716b = i;
            this.f3717c = view;
            this.f3718d = i2;
            this.f3719e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f3716b != 0) {
                this.f3717c.setTranslationX(0.0f);
            }
            if (this.f3718d != 0) {
                this.f3717c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3719e.setListener(null);
            C0705d.this.mo4564E(this.f3715a);
            C0705d.this.f3698q.remove(this.f3715a);
            C0705d.this.mo4416W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0705d.this.mo4565F(this.f3715a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.d$g */
    /* loaded from: classes.dex */
    public class C0712g extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C0714i f3721a;

        /* renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f3722b;

        /* renamed from: c */
        final /* synthetic */ View f3723c;

        C0712g(C0714i c0714i, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3721a = c0714i;
            this.f3722b = viewPropertyAnimator;
            this.f3723c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3722b.setListener(null);
            this.f3723c.setAlpha(1.0f);
            this.f3723c.setTranslationX(0.0f);
            this.f3723c.setTranslationY(0.0f);
            C0705d.this.mo4562C(this.f3721a.f3729a, true);
            C0705d.this.f3700s.remove(this.f3721a.f3729a);
            C0705d.this.mo4416W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0705d.this.mo4563D(this.f3721a.f3729a, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.d$h */
    /* loaded from: classes.dex */
    public class C0713h extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C0714i f3725a;

        /* renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f3726b;

        /* renamed from: c */
        final /* synthetic */ View f3727c;

        C0713h(C0714i c0714i, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3725a = c0714i;
            this.f3726b = viewPropertyAnimator;
            this.f3727c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3726b.setListener(null);
            this.f3727c.setAlpha(1.0f);
            this.f3727c.setTranslationX(0.0f);
            this.f3727c.setTranslationY(0.0f);
            C0705d.this.mo4562C(this.f3725a.f3730b, false);
            C0705d.this.f3700s.remove(this.f3725a.f3730b);
            C0705d.this.mo4416W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0705d.this.mo4563D(this.f3725a.f3730b, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.d$i */
    /* loaded from: classes.dex */
    public static class C0714i {

        /* renamed from: a */
        public RecyclerView.AbstractC0658d0 f3729a;

        /* renamed from: b */
        public RecyclerView.AbstractC0658d0 f3730b;

        /* renamed from: c */
        public int f3731c;

        /* renamed from: d */
        public int f3732d;

        /* renamed from: e */
        public int f3733e;

        /* renamed from: f */
        public int f3734f;

        private C0714i(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0658d0 abstractC0658d02) {
            this.f3729a = abstractC0658d0;
            this.f3730b = abstractC0658d02;
        }

        C0714i(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0658d0 abstractC0658d02, int i, int i2, int i3, int i4) {
            this(abstractC0658d0, abstractC0658d02);
            this.f3731c = i;
            this.f3732d = i2;
            this.f3733e = i3;
            this.f3734f = i4;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f3729a + ", newHolder=" + this.f3730b + ", fromX=" + this.f3731c + ", fromY=" + this.f3732d + ", toX=" + this.f3733e + ", toY=" + this.f3734f + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.d$j */
    /* loaded from: classes.dex */
    public static class C0715j {

        /* renamed from: a */
        public RecyclerView.AbstractC0658d0 f3735a;

        /* renamed from: b */
        public int f3736b;

        /* renamed from: c */
        public int f3737c;

        /* renamed from: d */
        public int f3738d;

        /* renamed from: e */
        public int f3739e;

        C0715j(RecyclerView.AbstractC0658d0 abstractC0658d0, int i, int i2, int i3, int i4) {
            this.f3735a = abstractC0658d0;
            this.f3736b = i;
            this.f3737c = i2;
            this.f3738d = i3;
            this.f3739e = i4;
        }
    }

    /* renamed from: U */
    private void m4194U(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        View view = abstractC0658d0.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.f3699r.add(abstractC0658d0);
        animate.setDuration(mo4171o()).alpha(0.0f).setListener(new C0709d(abstractC0658d0, animate, view)).start();
    }

    /* renamed from: X */
    private void m4195X(List<C0714i> list, RecyclerView.AbstractC0658d0 abstractC0658d0) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C0714i c0714i = list.get(size);
            if (m4197Z(c0714i, abstractC0658d0) && c0714i.f3729a == null && c0714i.f3730b == null) {
                list.remove(c0714i);
            }
        }
    }

    /* renamed from: Y */
    private void m4196Y(C0714i c0714i) {
        RecyclerView.AbstractC0658d0 abstractC0658d0 = c0714i.f3729a;
        if (abstractC0658d0 != null) {
            m4197Z(c0714i, abstractC0658d0);
        }
        RecyclerView.AbstractC0658d0 abstractC0658d02 = c0714i.f3730b;
        if (abstractC0658d02 != null) {
            m4197Z(c0714i, abstractC0658d02);
        }
    }

    /* renamed from: Z */
    private boolean m4197Z(C0714i c0714i, RecyclerView.AbstractC0658d0 abstractC0658d0) {
        boolean z = false;
        if (c0714i.f3730b == abstractC0658d0) {
            c0714i.f3730b = null;
        } else if (c0714i.f3729a != abstractC0658d0) {
            return false;
        } else {
            c0714i.f3729a = null;
            z = true;
        }
        abstractC0658d0.itemView.setAlpha(1.0f);
        abstractC0658d0.itemView.setTranslationX(0.0f);
        abstractC0658d0.itemView.setTranslationY(0.0f);
        mo4562C(abstractC0658d0, z);
        return true;
    }

    /* renamed from: a0 */
    private void m4198a0(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        if (f3689h == null) {
            f3689h = new ValueAnimator().getInterpolator();
        }
        abstractC0658d0.itemView.animate().setInterpolator(f3689h);
        mo4166j(abstractC0658d0);
    }

    /* renamed from: R */
    void mo4412R(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        View view = abstractC0658d0.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.f3697p.add(abstractC0658d0);
        animate.alpha(1.0f).setDuration(mo4168l()).setListener(new C0710e(abstractC0658d0, view, animate)).start();
    }

    /* renamed from: S */
    void mo4413S(C0714i c0714i) {
        RecyclerView.AbstractC0658d0 abstractC0658d0 = c0714i.f3729a;
        View view = null;
        View view2 = abstractC0658d0 == null ? null : abstractC0658d0.itemView;
        RecyclerView.AbstractC0658d0 abstractC0658d02 = c0714i.f3730b;
        if (abstractC0658d02 != null) {
            view = abstractC0658d02.itemView;
        }
        if (view2 != null) {
            ViewPropertyAnimator duration = view2.animate().setDuration(mo4169m());
            this.f3700s.add(c0714i.f3729a);
            duration.translationX(c0714i.f3733e - c0714i.f3731c);
            duration.translationY(c0714i.f3734f - c0714i.f3732d);
            duration.alpha(0.0f).setListener(new C0712g(c0714i, duration, view2)).start();
        }
        if (view != null) {
            ViewPropertyAnimator animate = view.animate();
            this.f3700s.add(c0714i.f3730b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(mo4169m()).alpha(1.0f).setListener(new C0713h(c0714i, animate, view)).start();
        }
    }

    /* renamed from: T */
    void mo4414T(RecyclerView.AbstractC0658d0 abstractC0658d0, int i, int i2, int i3, int i4) {
        View view = abstractC0658d0.itemView;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.f3698q.add(abstractC0658d0);
        animate.setDuration(mo4170n()).setListener(new C0711f(abstractC0658d0, i5, view, i6, animate)).start();
    }

    /* renamed from: V */
    void mo4415V(List<RecyclerView.AbstractC0658d0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    /* renamed from: W */
    void mo4416W() {
        if (!mo4172p()) {
            mo4165i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m
    /* renamed from: g */
    public boolean mo4163g(RecyclerView.AbstractC0658d0 abstractC0658d0, List<Object> list) {
        return !list.isEmpty() || super.mo4163g(abstractC0658d0, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m
    /* renamed from: j */
    public void mo4166j(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        View view = abstractC0658d0.itemView;
        view.animate().cancel();
        int size = this.f3692k.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f3692k.get(size).f3735a == abstractC0658d0) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                mo4564E(abstractC0658d0);
                this.f3692k.remove(size);
            }
        }
        m4195X(this.f3693l, abstractC0658d0);
        if (this.f3690i.remove(abstractC0658d0)) {
            view.setAlpha(1.0f);
            mo4566G(abstractC0658d0);
        }
        if (this.f3691j.remove(abstractC0658d0)) {
            view.setAlpha(1.0f);
            mo4560A(abstractC0658d0);
        }
        for (int size2 = this.f3696o.size() - 1; size2 >= 0; size2--) {
            ArrayList<C0714i> arrayList = this.f3696o.get(size2);
            m4195X(arrayList, abstractC0658d0);
            if (arrayList.isEmpty()) {
                this.f3696o.remove(size2);
            }
        }
        for (int size3 = this.f3695n.size() - 1; size3 >= 0; size3--) {
            ArrayList<C0715j> arrayList2 = this.f3695n.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f3735a == abstractC0658d0) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    mo4564E(abstractC0658d0);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f3695n.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f3694m.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC0658d0> arrayList3 = this.f3694m.get(size5);
            if (arrayList3.remove(abstractC0658d0)) {
                view.setAlpha(1.0f);
                mo4560A(abstractC0658d0);
                if (arrayList3.isEmpty()) {
                    this.f3694m.remove(size5);
                }
            }
        }
        this.f3699r.remove(abstractC0658d0);
        this.f3697p.remove(abstractC0658d0);
        this.f3700s.remove(abstractC0658d0);
        this.f3698q.remove(abstractC0658d0);
        mo4416W();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m
    /* renamed from: k */
    public void mo4167k() {
        int size = this.f3692k.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0715j c0715j = this.f3692k.get(size);
            View view = c0715j.f3735a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            mo4564E(c0715j.f3735a);
            this.f3692k.remove(size);
        }
        for (int size2 = this.f3690i.size() - 1; size2 >= 0; size2--) {
            mo4566G(this.f3690i.get(size2));
            this.f3690i.remove(size2);
        }
        int size3 = this.f3691j.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC0658d0 abstractC0658d0 = this.f3691j.get(size3);
            abstractC0658d0.itemView.setAlpha(1.0f);
            mo4560A(abstractC0658d0);
            this.f3691j.remove(size3);
        }
        for (int size4 = this.f3693l.size() - 1; size4 >= 0; size4--) {
            m4196Y(this.f3693l.get(size4));
        }
        this.f3693l.clear();
        if (!mo4172p()) {
            return;
        }
        for (int size5 = this.f3695n.size() - 1; size5 >= 0; size5--) {
            ArrayList<C0715j> arrayList = this.f3695n.get(size5);
            for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                C0715j c0715j2 = arrayList.get(size6);
                View view2 = c0715j2.f3735a.itemView;
                view2.setTranslationY(0.0f);
                view2.setTranslationX(0.0f);
                mo4564E(c0715j2.f3735a);
                arrayList.remove(size6);
                if (arrayList.isEmpty()) {
                    this.f3695n.remove(arrayList);
                }
            }
        }
        for (int size7 = this.f3694m.size() - 1; size7 >= 0; size7--) {
            ArrayList<RecyclerView.AbstractC0658d0> arrayList2 = this.f3694m.get(size7);
            for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                RecyclerView.AbstractC0658d0 abstractC0658d02 = arrayList2.get(size8);
                abstractC0658d02.itemView.setAlpha(1.0f);
                mo4560A(abstractC0658d02);
                arrayList2.remove(size8);
                if (arrayList2.isEmpty()) {
                    this.f3694m.remove(arrayList2);
                }
            }
        }
        for (int size9 = this.f3696o.size() - 1; size9 >= 0; size9--) {
            ArrayList<C0714i> arrayList3 = this.f3696o.get(size9);
            for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                m4196Y(arrayList3.get(size10));
                if (arrayList3.isEmpty()) {
                    this.f3696o.remove(arrayList3);
                }
            }
        }
        mo4415V(this.f3699r);
        mo4415V(this.f3698q);
        mo4415V(this.f3697p);
        mo4415V(this.f3700s);
        mo4165i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m
    /* renamed from: p */
    public boolean mo4172p() {
        return !this.f3691j.isEmpty() || !this.f3693l.isEmpty() || !this.f3692k.isEmpty() || !this.f3690i.isEmpty() || !this.f3698q.isEmpty() || !this.f3699r.isEmpty() || !this.f3697p.isEmpty() || !this.f3700s.isEmpty() || !this.f3695n.isEmpty() || !this.f3694m.isEmpty() || !this.f3696o.isEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m
    /* renamed from: u */
    public void mo4177u() {
        boolean z = !this.f3690i.isEmpty();
        boolean z2 = !this.f3692k.isEmpty();
        boolean z3 = !this.f3693l.isEmpty();
        boolean z4 = !this.f3691j.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.AbstractC0658d0> it = this.f3690i.iterator();
            while (it.hasNext()) {
                m4194U(it.next());
            }
            this.f3690i.clear();
            if (z2) {
                ArrayList<C0715j> arrayList = new ArrayList<>();
                arrayList.addAll(this.f3692k);
                this.f3695n.add(arrayList);
                this.f3692k.clear();
                RunnableC0706a runnableC0706a = new RunnableC0706a(arrayList);
                if (z) {
                    C1132w.m6305g0(arrayList.get(0).f3735a.itemView, runnableC0706a, mo4171o());
                } else {
                    runnableC0706a.run();
                }
            }
            if (z3) {
                ArrayList<C0714i> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f3693l);
                this.f3696o.add(arrayList2);
                this.f3693l.clear();
                RunnableC0707b runnableC0707b = new RunnableC0707b(arrayList2);
                if (z) {
                    C1132w.m6305g0(arrayList2.get(0).f3729a.itemView, runnableC0707b, mo4171o());
                } else {
                    runnableC0707b.run();
                }
            }
            if (!z4) {
                return;
            }
            ArrayList<RecyclerView.AbstractC0658d0> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.f3691j);
            this.f3694m.add(arrayList3);
            this.f3691j.clear();
            RunnableC0708c runnableC0708c = new RunnableC0708c(arrayList3);
            if (!z && !z2 && !z3) {
                runnableC0708c.run();
                return;
            }
            long j = 0;
            long mo4171o = z ? mo4171o() : 0L;
            long mo4170n = z2 ? mo4170n() : 0L;
            if (z3) {
                j = mo4169m();
            }
            C1132w.m6305g0(arrayList3.get(0).itemView, runnableC0708c, mo4171o + Math.max(mo4170n, j));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0755s
    /* renamed from: w */
    public boolean mo4417w(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        m4198a0(abstractC0658d0);
        abstractC0658d0.itemView.setAlpha(0.0f);
        this.f3691j.add(abstractC0658d0);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0755s
    /* renamed from: x */
    public boolean mo4418x(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0658d0 abstractC0658d02, int i, int i2, int i3, int i4) {
        if (abstractC0658d0 == abstractC0658d02) {
            return mo4419y(abstractC0658d0, i, i2, i3, i4);
        }
        float translationX = abstractC0658d0.itemView.getTranslationX();
        float translationY = abstractC0658d0.itemView.getTranslationY();
        float alpha = abstractC0658d0.itemView.getAlpha();
        m4198a0(abstractC0658d0);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        abstractC0658d0.itemView.setTranslationX(translationX);
        abstractC0658d0.itemView.setTranslationY(translationY);
        abstractC0658d0.itemView.setAlpha(alpha);
        if (abstractC0658d02 != null) {
            m4198a0(abstractC0658d02);
            abstractC0658d02.itemView.setTranslationX(-i5);
            abstractC0658d02.itemView.setTranslationY(-i6);
            abstractC0658d02.itemView.setAlpha(0.0f);
        }
        this.f3693l.add(new C0714i(abstractC0658d0, abstractC0658d02, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0755s
    /* renamed from: y */
    public boolean mo4419y(RecyclerView.AbstractC0658d0 abstractC0658d0, int i, int i2, int i3, int i4) {
        View view = abstractC0658d0.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) abstractC0658d0.itemView.getTranslationY());
        m4198a0(abstractC0658d0);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            mo4564E(abstractC0658d0);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f3692k.add(new C0715j(abstractC0658d0, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0755s
    /* renamed from: z */
    public boolean mo4420z(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        m4198a0(abstractC0658d0);
        this.f3690i.add(abstractC0658d0);
        return true;
    }
}
