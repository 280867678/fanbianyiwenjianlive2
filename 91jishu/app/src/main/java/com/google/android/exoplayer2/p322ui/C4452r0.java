package com.google.android.exoplayer2.p322ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.r0 */
/* loaded from: classes.dex */
public final class C4452r0 {

    /* renamed from: A */
    private boolean f17155A;

    /* renamed from: a */
    private final StyledPlayerControlView f17157a;

    /* renamed from: b */
    private final ViewGroup f17158b;

    /* renamed from: c */
    private final ViewGroup f17159c;

    /* renamed from: d */
    private final ViewGroup f17160d;

    /* renamed from: e */
    private final ViewGroup f17161e;

    /* renamed from: f */
    private final ViewGroup f17162f;

    /* renamed from: g */
    private final ViewGroup f17163g;

    /* renamed from: h */
    private final ViewGroup f17164h;

    /* renamed from: i */
    private final View f17165i;

    /* renamed from: j */
    private final View f17166j;

    /* renamed from: k */
    private final AnimatorSet f17167k;

    /* renamed from: l */
    private final AnimatorSet f17168l;

    /* renamed from: m */
    private final AnimatorSet f17169m;

    /* renamed from: n */
    private final AnimatorSet f17170n;

    /* renamed from: o */
    private final AnimatorSet f17171o;

    /* renamed from: p */
    private final ValueAnimator f17172p;

    /* renamed from: q */
    private final ValueAnimator f17173q;

    /* renamed from: z */
    private boolean f17182z;

    /* renamed from: r */
    private final Runnable f17174r = new Runnable() { // from class: com.google.android.exoplayer2.ui.z
        @Override // java.lang.Runnable
        public final void run() {
            C4452r0.this.m11323a0();
        }
    };

    /* renamed from: s */
    private final Runnable f17175s = new Runnable() { // from class: com.google.android.exoplayer2.ui.s
        @Override // java.lang.Runnable
        public final void run() {
            C4452r0.this.m11306p();
        }
    };

    /* renamed from: t */
    private final Runnable f17176t = new Runnable() { // from class: com.google.android.exoplayer2.ui.v
        @Override // java.lang.Runnable
        public final void run() {
            C4452r0.this.m11302t();
        }
    };

    /* renamed from: u */
    private final Runnable f17177u = new Runnable() { // from class: com.google.android.exoplayer2.ui.y
        @Override // java.lang.Runnable
        public final void run() {
            C4452r0.this.m11303s();
        }
    };

    /* renamed from: v */
    private final Runnable f17178v = new Runnable() { // from class: com.google.android.exoplayer2.ui.t
        @Override // java.lang.Runnable
        public final void run() {
            C4452r0.this.m11305q();
        }
    };

    /* renamed from: w */
    private final View.OnLayoutChangeListener f17179w = new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.u
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            C4452r0.this.m11335P(view, i, i2, i3, i4, i5, i6, i7, i8);
        }
    };

    /* renamed from: B */
    private boolean f17156B = true;

    /* renamed from: y */
    private int f17181y = 0;

    /* renamed from: x */
    private final List<View> f17180x = new ArrayList();

    /* renamed from: com.google.android.exoplayer2.ui.r0$a */
    /* loaded from: classes.dex */
    class C4453a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ View f17183a;

        C4453a(View view) {
            this.f17183a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view = this.f17183a;
            if (view != null) {
                view.setVisibility(4);
            }
            if (C4452r0.this.f17158b != null) {
                C4452r0.this.f17158b.setVisibility(4);
            }
            if (C4452r0.this.f17160d != null) {
                C4452r0.this.f17160d.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(C4452r0.this.f17165i instanceof DefaultTimeBar) || C4452r0.this.f17182z) {
                return;
            }
            ((DefaultTimeBar) C4452r0.this.f17165i).m11666f(250L);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$b */
    /* loaded from: classes.dex */
    class C4454b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ View f17185a;

        C4454b(View view) {
            this.f17185a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = this.f17185a;
            int i = 0;
            if (view != null) {
                view.setVisibility(0);
            }
            if (C4452r0.this.f17158b != null) {
                C4452r0.this.f17158b.setVisibility(0);
            }
            if (C4452r0.this.f17160d != null) {
                ViewGroup viewGroup = C4452r0.this.f17160d;
                if (!C4452r0.this.f17182z) {
                    i = 4;
                }
                viewGroup.setVisibility(i);
            }
            if (!(C4452r0.this.f17165i instanceof DefaultTimeBar) || C4452r0.this.f17182z) {
                return;
            }
            ((DefaultTimeBar) C4452r0.this.f17165i).m11651u(250L);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$c */
    /* loaded from: classes.dex */
    class C4455c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ StyledPlayerControlView f17187a;

        C4455c(StyledPlayerControlView styledPlayerControlView) {
            this.f17187a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4452r0.this.m11327X(1);
            if (C4452r0.this.f17155A) {
                this.f17187a.post(C4452r0.this.f17174r);
                C4452r0.this.f17155A = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4452r0.this.m11327X(3);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$d */
    /* loaded from: classes.dex */
    class C4456d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ StyledPlayerControlView f17189a;

        C4456d(StyledPlayerControlView styledPlayerControlView) {
            this.f17189a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4452r0.this.m11327X(2);
            if (C4452r0.this.f17155A) {
                this.f17189a.post(C4452r0.this.f17174r);
                C4452r0.this.f17155A = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4452r0.this.m11327X(3);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$e */
    /* loaded from: classes.dex */
    class C4457e extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ StyledPlayerControlView f17191a;

        C4457e(StyledPlayerControlView styledPlayerControlView) {
            this.f17191a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4452r0.this.m11327X(2);
            if (C4452r0.this.f17155A) {
                this.f17191a.post(C4452r0.this.f17174r);
                C4452r0.this.f17155A = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4452r0.this.m11327X(3);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$f */
    /* loaded from: classes.dex */
    class C4458f extends AnimatorListenerAdapter {
        C4458f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4452r0.this.m11327X(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4452r0.this.m11327X(4);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$g */
    /* loaded from: classes.dex */
    class C4459g extends AnimatorListenerAdapter {
        C4459g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4452r0.this.m11327X(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4452r0.this.m11327X(4);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$h */
    /* loaded from: classes.dex */
    class C4460h extends AnimatorListenerAdapter {
        C4460h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4452r0.this.f17161e != null) {
                C4452r0.this.f17161e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4452r0.this.f17163g != null) {
                C4452r0.this.f17163g.setVisibility(0);
                C4452r0.this.f17163g.setTranslationX(C4452r0.this.f17163g.getWidth());
                C4452r0.this.f17163g.scrollTo(C4452r0.this.f17163g.getWidth(), 0);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$i */
    /* loaded from: classes.dex */
    class C4461i extends AnimatorListenerAdapter {
        C4461i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4452r0.this.f17163g != null) {
                C4452r0.this.f17163g.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4452r0.this.f17161e != null) {
                C4452r0.this.f17161e.setVisibility(0);
            }
        }
    }

    public C4452r0(StyledPlayerControlView styledPlayerControlView) {
        this.f17157a = styledPlayerControlView;
        final View findViewById = styledPlayerControlView.findViewById(C4432j0.f16994k);
        this.f17158b = (ViewGroup) styledPlayerControlView.findViewById(C4432j0.f16989f);
        this.f17160d = (ViewGroup) styledPlayerControlView.findViewById(C4432j0.f17004u);
        ViewGroup viewGroup = (ViewGroup) styledPlayerControlView.findViewById(C4432j0.f16987d);
        this.f17159c = viewGroup;
        this.f17164h = (ViewGroup) styledPlayerControlView.findViewById(C4432j0.f16982R);
        View findViewById2 = styledPlayerControlView.findViewById(C4432j0.f16970F);
        this.f17165i = findViewById2;
        this.f17161e = (ViewGroup) styledPlayerControlView.findViewById(C4432j0.f16986c);
        this.f17162f = (ViewGroup) styledPlayerControlView.findViewById(C4432j0.f16997n);
        this.f17163g = (ViewGroup) styledPlayerControlView.findViewById(C4432j0.f16998o);
        View findViewById3 = styledPlayerControlView.findViewById(C4432j0.f17008y);
        this.f17166j = findViewById3;
        View findViewById4 = styledPlayerControlView.findViewById(C4432j0.f17007x);
        if (findViewById3 != null && findViewById4 != null) {
            findViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C4452r0.this.m11333R(view);
                }
            });
            findViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C4452r0.this.m11333R(view);
                }
            });
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4452r0.this.m11346E(findViewById, valueAnimator);
            }
        });
        ofFloat.addListener(new C4453a(findViewById));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.r
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4452r0.this.m11344G(findViewById, valueAnimator);
            }
        });
        ofFloat2.addListener(new C4454b(findViewById));
        Resources resources = styledPlayerControlView.getResources();
        int i = C4426g0.f16939b;
        float dimension = resources.getDimension(i) - resources.getDimension(C4426g0.f16940c);
        float dimension2 = resources.getDimension(i);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f17167k = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new C4455c(styledPlayerControlView));
        animatorSet.play(ofFloat).with(m11338M(0.0f, dimension, findViewById2)).with(m11338M(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f17168l = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new C4456d(styledPlayerControlView));
        animatorSet2.play(m11338M(dimension, dimension2, findViewById2)).with(m11338M(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f17169m = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new C4457e(styledPlayerControlView));
        animatorSet3.play(ofFloat).with(m11338M(0.0f, dimension2, findViewById2)).with(m11338M(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f17170n = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new C4458f());
        animatorSet4.play(ofFloat2).with(m11338M(dimension, 0.0f, findViewById2)).with(m11338M(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f17171o = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new C4459g());
        animatorSet5.play(ofFloat2).with(m11338M(dimension2, 0.0f, findViewById2)).with(m11338M(dimension2, 0.0f, viewGroup));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f17172p = ofFloat3;
        ofFloat3.setDuration(250L);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.w
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4452r0.this.m11342I(valueAnimator);
            }
        });
        ofFloat3.addListener(new C4460h());
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f17173q = ofFloat4;
        ofFloat4.setDuration(250L);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4452r0.this.m11340K(valueAnimator);
            }
        });
        ofFloat4.addListener(new C4461i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public /* synthetic */ void m11346E(View view, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (view != null) {
            view.setAlpha(floatValue);
        }
        ViewGroup viewGroup = this.f17158b;
        if (viewGroup != null) {
            viewGroup.setAlpha(floatValue);
        }
        ViewGroup viewGroup2 = this.f17160d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public /* synthetic */ void m11344G(View view, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (view != null) {
            view.setAlpha(floatValue);
        }
        ViewGroup viewGroup = this.f17158b;
        if (viewGroup != null) {
            viewGroup.setAlpha(floatValue);
        }
        ViewGroup viewGroup2 = this.f17160d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public /* synthetic */ void m11342I(ValueAnimator valueAnimator) {
        m11311k(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public /* synthetic */ void m11340K(ValueAnimator valueAnimator) {
        m11311k(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: M */
    private static ObjectAnimator m11338M(float f, float f2, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m11335P(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean m11319c0 = m11319c0();
        if (this.f17182z != m11319c0) {
            this.f17182z = m11319c0;
            view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.o
                @Override // java.lang.Runnable
                public final void run() {
                    C4452r0.this.m11321b0();
                }
            });
        }
        boolean z = i3 - i != i7 - i5;
        if (this.f17182z || !z) {
            return;
        }
        view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.p
            @Override // java.lang.Runnable
            public final void run() {
                C4452r0.this.m11334Q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m11334Q() {
        int i;
        if (this.f17161e == null || this.f17162f == null) {
            return;
        }
        int width = (this.f17157a.getWidth() - this.f17157a.getPaddingLeft()) - this.f17157a.getPaddingRight();
        while (true) {
            if (this.f17162f.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f17162f.getChildCount() - 2;
            View childAt = this.f17162f.getChildAt(childCount);
            this.f17162f.removeViewAt(childCount);
            this.f17161e.addView(childAt, 0);
        }
        View view = this.f17166j;
        if (view != null) {
            view.setVisibility(8);
        }
        int m11308n = m11308n(this.f17164h);
        int childCount2 = this.f17161e.getChildCount() - 1;
        for (int i2 = 0; i2 < childCount2; i2++) {
            m11308n += m11308n(this.f17161e.getChildAt(i2));
        }
        if (m11308n <= width) {
            ViewGroup viewGroup = this.f17163g;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f17173q.isStarted()) {
                return;
            }
            this.f17172p.cancel();
            this.f17173q.start();
            return;
        }
        View view2 = this.f17166j;
        if (view2 != null) {
            view2.setVisibility(0);
            m11308n += m11308n(this.f17166j);
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < childCount2; i3++) {
            View childAt2 = this.f17161e.getChildAt(i3);
            m11308n -= m11308n(childAt2);
            arrayList.add(childAt2);
            if (m11308n <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f17161e.removeViews(0, arrayList.size());
        for (i = 0; i < arrayList.size(); i++) {
            this.f17162f.addView((View) arrayList.get(i), this.f17162f.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m11333R(View view) {
        ValueAnimator valueAnimator;
        m11330U();
        if (view.getId() == C4432j0.f17008y) {
            valueAnimator = this.f17172p;
        } else if (view.getId() != C4432j0.f17007x) {
            return;
        } else {
            valueAnimator = this.f17173q;
        }
        valueAnimator.start();
    }

    /* renamed from: S */
    private void m11332S(Runnable runnable, long j) {
        if (j >= 0) {
            this.f17157a.postDelayed(runnable, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m11327X(int i) {
        StyledPlayerControlView styledPlayerControlView;
        int i2;
        int i3 = this.f17181y;
        this.f17181y = i;
        if (i != 2) {
            if (i3 == 2) {
                styledPlayerControlView = this.f17157a;
                i2 = 0;
            }
            if (i3 != i) {
                return;
            }
            this.f17157a.m11506g0();
            return;
        }
        styledPlayerControlView = this.f17157a;
        i2 = 8;
        styledPlayerControlView.setVisibility(i2);
        if (i3 != i) {
        }
    }

    /* renamed from: Y */
    private boolean m11326Y(View view) {
        int id = view.getId();
        return id == C4432j0.f16987d || id == C4432j0.f16969E || id == C4432j0.f17006w || id == C4432j0.f16973I || id == C4432j0.f16974J || id == C4432j0.f16999p || id == C4432j0.f17000q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public void m11323a0() {
        AnimatorSet animatorSet;
        if (!this.f17156B) {
            m11327X(0);
            m11330U();
            return;
        }
        int i = this.f17181y;
        if (i == 1) {
            animatorSet = this.f17170n;
        } else if (i != 2) {
            if (i == 3) {
                this.f17155A = true;
            } else if (i == 4) {
                return;
            }
            m11330U();
        } else {
            animatorSet = this.f17171o;
        }
        animatorSet.start();
        m11330U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public void m11321b0() {
        ViewGroup viewGroup = this.f17160d;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f17182z ? 0 : 4);
        }
        View view = this.f17165i;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int dimensionPixelSize = this.f17157a.getResources().getDimensionPixelSize(C4426g0.f16941d);
            if (this.f17182z) {
                dimensionPixelSize = 0;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize;
            this.f17165i.setLayoutParams(marginLayoutParams);
            View view2 = this.f17165i;
            if (view2 instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view2;
                if (this.f17182z) {
                    defaultTimeBar.m11665g(true);
                } else {
                    int i = this.f17181y;
                    if (i == 1) {
                        defaultTimeBar.m11665g(false);
                    } else if (i != 3 && i != 4) {
                        defaultTimeBar.m11652t();
                    }
                }
            }
        }
        for (View view3 : this.f17180x) {
            view3.setVisibility((!this.f17182z || !m11326Y(view3)) ? 0 : 4);
        }
    }

    /* renamed from: c0 */
    private boolean m11319c0() {
        int width = (this.f17157a.getWidth() - this.f17157a.getPaddingLeft()) - this.f17157a.getPaddingRight();
        int height = (this.f17157a.getHeight() - this.f17157a.getPaddingBottom()) - this.f17157a.getPaddingTop();
        int m11308n = m11308n(this.f17158b);
        ViewGroup viewGroup = this.f17158b;
        return width <= Math.max(m11308n - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f17158b.getPaddingRight() : 0), m11308n(this.f17164h) + m11308n(this.f17166j)) || height <= m11310l(this.f17158b) + (m11310l(this.f17159c) * 2);
    }

    /* renamed from: k */
    private void m11311k(float f) {
        ViewGroup viewGroup = this.f17163g;
        if (viewGroup != null) {
            this.f17163g.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f)));
        }
        ViewGroup viewGroup2 = this.f17164h;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f);
        }
        ViewGroup viewGroup3 = this.f17161e;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f);
        }
    }

    /* renamed from: l */
    private static int m11310l(View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: n */
    private static int m11308n(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m11306p() {
        this.f17169m.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m11305q() {
        m11327X(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m11303s() {
        this.f17167k.start();
        m11332S(this.f17176t, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m11302t() {
        this.f17168l.start();
    }

    /* renamed from: N */
    public void m11337N() {
        this.f17157a.addOnLayoutChangeListener(this.f17179w);
    }

    /* renamed from: O */
    public void m11336O() {
        this.f17157a.removeOnLayoutChangeListener(this.f17179w);
    }

    /* renamed from: T */
    public void m11331T() {
        this.f17157a.removeCallbacks(this.f17178v);
        this.f17157a.removeCallbacks(this.f17175s);
        this.f17157a.removeCallbacks(this.f17177u);
        this.f17157a.removeCallbacks(this.f17176t);
    }

    /* renamed from: U */
    public void m11330U() {
        Runnable runnable;
        if (this.f17181y == 3) {
            return;
        }
        m11331T();
        int showTimeoutMs = this.f17157a.getShowTimeoutMs();
        if (showTimeoutMs <= 0) {
            return;
        }
        if (!this.f17156B) {
            runnable = this.f17178v;
        } else if (this.f17181y == 1) {
            m11332S(this.f17176t, 2000L);
            return;
        } else {
            runnable = this.f17177u;
        }
        m11332S(runnable, showTimeoutMs);
    }

    /* renamed from: V */
    public void m11329V(boolean z) {
        this.f17156B = z;
    }

    /* renamed from: W */
    public void m11328W(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (!z) {
            view.setVisibility(8);
            this.f17180x.remove(view);
            return;
        }
        view.setVisibility((!this.f17182z || !m11326Y(view)) ? 0 : 4);
        this.f17180x.add(view);
    }

    /* renamed from: Z */
    public void m11325Z() {
        if (!this.f17157a.m11514c0()) {
            this.f17157a.setVisibility(0);
            this.f17157a.m11484r0();
            this.f17157a.m11494m0();
        }
        m11323a0();
    }

    /* renamed from: m */
    public boolean m11309m(View view) {
        return view != null && this.f17180x.contains(view);
    }

    /* renamed from: o */
    public void m11307o() {
        int i = this.f17181y;
        if (i == 3 || i == 2) {
            return;
        }
        m11331T();
        if (!this.f17156B) {
            m11305q();
        } else if (this.f17181y == 1) {
            m11302t();
        } else {
            m11306p();
        }
    }

    /* renamed from: r */
    public void m11304r() {
        int i = this.f17181y;
        if (i == 3 || i == 2) {
            return;
        }
        m11331T();
        m11305q();
    }

    /* renamed from: u */
    public boolean m11301u() {
        return this.f17181y == 0 && this.f17157a.m11514c0();
    }
}
