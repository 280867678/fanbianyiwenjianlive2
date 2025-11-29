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

/* loaded from: classes.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {

    /* renamed from: h */
    public static TimeInterpolator f4990h;

    /* renamed from: i */
    public ArrayList<RecyclerView.ViewHolder> f4991i = new ArrayList<>();

    /* renamed from: j */
    public ArrayList<RecyclerView.ViewHolder> f4992j = new ArrayList<>();

    /* renamed from: k */
    public ArrayList<MoveInfo> f4993k = new ArrayList<>();

    /* renamed from: l */
    public ArrayList<ChangeInfo> f4994l = new ArrayList<>();

    /* renamed from: m */
    public ArrayList<ArrayList<RecyclerView.ViewHolder>> f4995m = new ArrayList<>();

    /* renamed from: n */
    public ArrayList<ArrayList<MoveInfo>> f4996n = new ArrayList<>();

    /* renamed from: o */
    public ArrayList<ArrayList<ChangeInfo>> f4997o = new ArrayList<>();

    /* renamed from: p */
    public ArrayList<RecyclerView.ViewHolder> f4998p = new ArrayList<>();

    /* renamed from: q */
    public ArrayList<RecyclerView.ViewHolder> f4999q = new ArrayList<>();

    /* renamed from: r */
    public ArrayList<RecyclerView.ViewHolder> f5000r = new ArrayList<>();

    /* renamed from: s */
    public ArrayList<RecyclerView.ViewHolder> f5001s = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class MoveInfo {

        /* renamed from: a */
        public RecyclerView.ViewHolder f5028a;

        /* renamed from: b */
        public int f5029b;

        /* renamed from: c */
        public int f5030c;

        /* renamed from: d */
        public int f5031d;

        /* renamed from: e */
        public int f5032e;

        public MoveInfo(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            this.f5028a = viewHolder;
            this.f5029b = i;
            this.f5030c = i2;
            this.f5031d = i3;
            this.f5032e = i4;
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo37180a(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) viewHolder.itemView.getTranslationY());
        m37864v(viewHolder);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m37165j(viewHolder);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f4993k.add(new MoveInfo(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    /* renamed from: b */
    public void m37868b(final RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        final View view = viewHolder.itemView;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator animate = view.animate();
        this.f4999q.add(viewHolder);
        animate.setDuration(m37402e()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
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
                DefaultItemAnimator.this.m37165j(viewHolder);
                DefaultItemAnimator.this.f4999q.remove(viewHolder);
                DefaultItemAnimator.this.m37867j();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m37164k(viewHolder);
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: d */
    public void mo37403d(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        int size = this.f4993k.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f4993k.get(size).f5028a == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m37165j(viewHolder);
                this.f4993k.remove(size);
            }
        }
        m37870a(this.f4994l, viewHolder);
        if (this.f4991i.remove(viewHolder)) {
            view.setAlpha(1.0f);
            m37163l(viewHolder);
        }
        if (this.f4992j.remove(viewHolder)) {
            view.setAlpha(1.0f);
            m37167h(viewHolder);
        }
        for (int size2 = this.f4997o.size() - 1; size2 >= 0; size2--) {
            ArrayList<ChangeInfo> arrayList = this.f4997o.get(size2);
            m37870a(arrayList, viewHolder);
            if (arrayList.isEmpty()) {
                this.f4997o.remove(size2);
            }
        }
        for (int size3 = this.f4996n.size() - 1; size3 >= 0; size3--) {
            ArrayList<MoveInfo> arrayList2 = this.f4996n.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f5028a == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m37165j(viewHolder);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f4996n.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f4995m.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.ViewHolder> arrayList3 = this.f4995m.get(size5);
            if (arrayList3.remove(viewHolder)) {
                view.setAlpha(1.0f);
                m37167h(viewHolder);
                if (arrayList3.isEmpty()) {
                    this.f4995m.remove(size5);
                }
            }
        }
        this.f5000r.remove(viewHolder);
        this.f4998p.remove(viewHolder);
        this.f5001s.remove(viewHolder);
        this.f4999q.remove(viewHolder);
        m37867j();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: f */
    public boolean mo37169f(RecyclerView.ViewHolder viewHolder) {
        m37864v(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.f4992j.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: g */
    public boolean mo37168g(RecyclerView.ViewHolder viewHolder) {
        m37864v(viewHolder);
        this.f4991i.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: i */
    public void mo37397i() {
        boolean z = !this.f4991i.isEmpty();
        boolean z2 = !this.f4993k.isEmpty();
        boolean z3 = !this.f4994l.isEmpty();
        boolean z4 = !this.f4992j.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.ViewHolder> it = this.f4991i.iterator();
            while (it.hasNext()) {
                m37865u(it.next());
            }
            this.f4991i.clear();
            if (z2) {
                final ArrayList<MoveInfo> arrayList = new ArrayList<>();
                arrayList.addAll(this.f4993k);
                this.f4996n.add(arrayList);
                this.f4993k.clear();
                Runnable runnable = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            MoveInfo moveInfo = (MoveInfo) it2.next();
                            DefaultItemAnimator.this.m37868b(moveInfo.f5028a, moveInfo.f5029b, moveInfo.f5030c, moveInfo.f5031d, moveInfo.f5032e);
                        }
                        arrayList.clear();
                        DefaultItemAnimator.this.f4996n.remove(arrayList);
                    }
                };
                if (z) {
                    ViewCompat.m39630a(arrayList.get(0).f5028a.itemView, runnable, m37400f());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<ChangeInfo> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f4994l);
                this.f4997o.add(arrayList2);
                this.f4994l.clear();
                Runnable runnable2 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            DefaultItemAnimator.this.m37873a((ChangeInfo) it2.next());
                        }
                        arrayList2.clear();
                        DefaultItemAnimator.this.f4997o.remove(arrayList2);
                    }
                };
                if (z) {
                    ViewCompat.m39630a(arrayList2.get(0).f5022a.itemView, runnable2, m37400f());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<RecyclerView.ViewHolder> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f4992j);
                this.f4995m.add(arrayList3);
                this.f4992j.clear();
                Runnable runnable3 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            DefaultItemAnimator.this.m37866t((RecyclerView.ViewHolder) it2.next());
                        }
                        arrayList3.clear();
                        DefaultItemAnimator.this.f4995m.remove(arrayList3);
                    }
                };
                if (z || z2 || z3) {
                    long j = 0;
                    long f = z ? m37400f() : 0L;
                    long e = z2 ? m37402e() : 0L;
                    if (z3) {
                        j = m37404d();
                    }
                    ViewCompat.m39630a(arrayList3.get(0).itemView, runnable3, f + Math.max(e, j));
                    return;
                }
                runnable3.run();
            }
        }
    }

    /* renamed from: j */
    public void m37867j() {
        if (!mo37399g()) {
            m37414a();
        }
    }

    /* renamed from: t */
    public void m37866t(final RecyclerView.ViewHolder viewHolder) {
        final View view = viewHolder.itemView;
        final ViewPropertyAnimator animate = view.animate();
        this.f4998p.add(viewHolder);
        animate.alpha(1.0f).setDuration(m37406c()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                DefaultItemAnimator.this.m37167h(viewHolder);
                DefaultItemAnimator.this.f4998p.remove(viewHolder);
                DefaultItemAnimator.this.m37867j();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m37166i(viewHolder);
            }
        }).start();
    }

    /* renamed from: u */
    public final void m37865u(final RecyclerView.ViewHolder viewHolder) {
        final View view = viewHolder.itemView;
        final ViewPropertyAnimator animate = view.animate();
        this.f5000r.add(viewHolder);
        animate.setDuration(m37400f()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                view.setAlpha(1.0f);
                DefaultItemAnimator.this.m37163l(viewHolder);
                DefaultItemAnimator.this.f5000r.remove(viewHolder);
                DefaultItemAnimator.this.m37867j();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m37162m(viewHolder);
            }
        }).start();
    }

    /* renamed from: v */
    public final void m37864v(RecyclerView.ViewHolder viewHolder) {
        if (f4990h == null) {
            f4990h = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(f4990h);
        mo37403d(viewHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ChangeInfo {

        /* renamed from: a */
        public RecyclerView.ViewHolder f5022a;

        /* renamed from: b */
        public RecyclerView.ViewHolder f5023b;

        /* renamed from: c */
        public int f5024c;

        /* renamed from: d */
        public int f5025d;

        /* renamed from: e */
        public int f5026e;

        /* renamed from: f */
        public int f5027f;

        public ChangeInfo(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            this.f5022a = viewHolder;
            this.f5023b = viewHolder2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f5022a + ", newHolder=" + this.f5023b + ", fromX=" + this.f5024c + ", fromY=" + this.f5025d + ", toX=" + this.f5026e + ", toY=" + this.f5027f + '}';
        }

        public ChangeInfo(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            this(viewHolder, viewHolder2);
            this.f5024c = i;
            this.f5025d = i2;
            this.f5026e = i3;
            this.f5027f = i4;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: g */
    public boolean mo37399g() {
        return !this.f4992j.isEmpty() || !this.f4994l.isEmpty() || !this.f4993k.isEmpty() || !this.f4991i.isEmpty() || !this.f4999q.isEmpty() || !this.f5000r.isEmpty() || !this.f4998p.isEmpty() || !this.f5001s.isEmpty() || !this.f4996n.isEmpty() || !this.f4995m.isEmpty() || !this.f4997o.isEmpty();
    }

    /* renamed from: b */
    public final void m37869b(ChangeInfo changeInfo) {
        RecyclerView.ViewHolder viewHolder = changeInfo.f5022a;
        if (viewHolder != null) {
            m37872a(changeInfo, viewHolder);
        }
        RecyclerView.ViewHolder viewHolder2 = changeInfo.f5023b;
        if (viewHolder2 != null) {
            m37872a(changeInfo, viewHolder2);
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* renamed from: a */
    public boolean mo37178a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return mo37180a(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        m37864v(viewHolder);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            m37864v(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i5);
            viewHolder2.itemView.setTranslationY(-i6);
            viewHolder2.itemView.setAlpha(0.0f);
        }
        this.f4994l.add(new ChangeInfo(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: b */
    public void mo37407b() {
        int size = this.f4993k.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            MoveInfo moveInfo = this.f4993k.get(size);
            View view = moveInfo.f5028a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m37165j(moveInfo.f5028a);
            this.f4993k.remove(size);
        }
        for (int size2 = this.f4991i.size() - 1; size2 >= 0; size2--) {
            m37163l(this.f4991i.get(size2));
            this.f4991i.remove(size2);
        }
        int size3 = this.f4992j.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = this.f4992j.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            m37167h(viewHolder);
            this.f4992j.remove(size3);
        }
        for (int size4 = this.f4994l.size() - 1; size4 >= 0; size4--) {
            m37869b(this.f4994l.get(size4));
        }
        this.f4994l.clear();
        if (mo37399g()) {
            for (int size5 = this.f4996n.size() - 1; size5 >= 0; size5--) {
                ArrayList<MoveInfo> arrayList = this.f4996n.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    MoveInfo moveInfo2 = arrayList.get(size6);
                    View view2 = moveInfo2.f5028a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m37165j(moveInfo2.f5028a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f4996n.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f4995m.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.ViewHolder> arrayList2 = this.f4995m.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.ViewHolder viewHolder2 = arrayList2.get(size8);
                    viewHolder2.itemView.setAlpha(1.0f);
                    m37167h(viewHolder2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f4995m.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f4997o.size() - 1; size9 >= 0; size9--) {
                ArrayList<ChangeInfo> arrayList3 = this.f4997o.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m37869b(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f4997o.remove(arrayList3);
                    }
                }
            }
            m37871a(this.f5000r);
            m37871a(this.f4999q);
            m37871a(this.f4998p);
            m37871a(this.f5001s);
            m37414a();
        }
    }

    /* renamed from: a */
    public void m37873a(final ChangeInfo changeInfo) {
        RecyclerView.ViewHolder viewHolder = changeInfo.f5022a;
        final View view = null;
        final View view2 = viewHolder == null ? null : viewHolder.itemView;
        RecyclerView.ViewHolder viewHolder2 = changeInfo.f5023b;
        if (viewHolder2 != null) {
            view = viewHolder2.itemView;
        }
        if (view2 != null) {
            final ViewPropertyAnimator duration = view2.animate().setDuration(m37404d());
            this.f5001s.add(changeInfo.f5022a);
            duration.translationX(changeInfo.f5026e - changeInfo.f5024c);
            duration.translationY(changeInfo.f5027f - changeInfo.f5025d);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m37176a(changeInfo.f5022a, true);
                    DefaultItemAnimator.this.f5001s.remove(changeInfo.f5022a);
                    DefaultItemAnimator.this.m37867j();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m37173b(changeInfo.f5022a, true);
                }
            }).start();
        }
        if (view != null) {
            final ViewPropertyAnimator animate = view.animate();
            this.f5001s.add(changeInfo.f5023b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m37404d()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    animate.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m37176a(changeInfo.f5023b, false);
                    DefaultItemAnimator.this.f5001s.remove(changeInfo.f5023b);
                    DefaultItemAnimator.this.m37867j();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m37173b(changeInfo.f5023b, false);
                }
            }).start();
        }
    }

    /* renamed from: a */
    public final void m37870a(List<ChangeInfo> list, RecyclerView.ViewHolder viewHolder) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ChangeInfo changeInfo = list.get(size);
            if (m37872a(changeInfo, viewHolder) && changeInfo.f5022a == null && changeInfo.f5023b == null) {
                list.remove(changeInfo);
            }
        }
    }

    /* renamed from: a */
    public final boolean m37872a(ChangeInfo changeInfo, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (changeInfo.f5023b == viewHolder) {
            changeInfo.f5023b = null;
        } else if (changeInfo.f5022a != viewHolder) {
            return false;
        } else {
            changeInfo.f5022a = null;
            z = true;
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        m37176a(viewHolder, z);
        return true;
    }

    /* renamed from: a */
    public void m37871a(List<RecyclerView.ViewHolder> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public boolean mo37408a(@NonNull RecyclerView.ViewHolder viewHolder, @NonNull List<Object> list) {
        return !list.isEmpty() || super.mo37408a(viewHolder, list);
    }
}
