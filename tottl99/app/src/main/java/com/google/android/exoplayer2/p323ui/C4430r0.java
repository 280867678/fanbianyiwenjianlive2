package com.google.android.exoplayer2.p323ui;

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
public final class C4430r0 {

    /* renamed from: A */
    private boolean f17142A;

    /* renamed from: a */
    private final StyledPlayerControlView f17144a;

    /* renamed from: b */
    private final ViewGroup f17145b;

    /* renamed from: c */
    private final ViewGroup f17146c;

    /* renamed from: d */
    private final ViewGroup f17147d;

    /* renamed from: e */
    private final ViewGroup f17148e;

    /* renamed from: f */
    private final ViewGroup f17149f;

    /* renamed from: g */
    private final ViewGroup f17150g;

    /* renamed from: h */
    private final ViewGroup f17151h;

    /* renamed from: i */
    private final View f17152i;

    /* renamed from: j */
    private final View f17153j;

    /* renamed from: k */
    private final AnimatorSet f17154k;

    /* renamed from: l */
    private final AnimatorSet f17155l;

    /* renamed from: m */
    private final AnimatorSet f17156m;

    /* renamed from: n */
    private final AnimatorSet f17157n;

    /* renamed from: o */
    private final AnimatorSet f17158o;

    /* renamed from: p */
    private final ValueAnimator f17159p;

    /* renamed from: q */
    private final ValueAnimator f17160q;

    /* renamed from: z */
    private boolean f17169z;

    /* renamed from: r */
    private final Runnable f17161r = new Runnable() { // from class: com.google.android.exoplayer2.ui.z
        @Override // java.lang.Runnable
        public final void run() {
            C4430r0.this.m19334a0();
        }
    };

    /* renamed from: s */
    private final Runnable f17162s = new Runnable() { // from class: com.google.android.exoplayer2.ui.s
        @Override // java.lang.Runnable
        public final void run() {
            C4430r0.this.m19349p();
        }
    };

    /* renamed from: t */
    private final Runnable f17163t = new Runnable() { // from class: com.google.android.exoplayer2.ui.v
        @Override // java.lang.Runnable
        public final void run() {
            C4430r0.this.m19352t();
        }
    };

    /* renamed from: u */
    private final Runnable f17164u = new Runnable() { // from class: com.google.android.exoplayer2.ui.y
        @Override // java.lang.Runnable
        public final void run() {
            C4430r0.this.m19351s();
        }
    };

    /* renamed from: v */
    private final Runnable f17165v = new Runnable() { // from class: com.google.android.exoplayer2.ui.t
        @Override // java.lang.Runnable
        public final void run() {
            C4430r0.this.m19350q();
        }
    };

    /* renamed from: w */
    private final View.OnLayoutChangeListener f17166w = new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.u
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            C4430r0.this.m19327P(view, i, i2, i3, i4, i5, i6, i7, i8);
        }
    };

    /* renamed from: B */
    private boolean f17143B = true;

    /* renamed from: y */
    private int f17168y = 0;

    /* renamed from: x */
    private final List<View> f17167x = new ArrayList();

    /* renamed from: com.google.android.exoplayer2.ui.r0$a */
    /* loaded from: classes.dex */
    class C4431a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ View f17170a;

        C4431a(View view) {
            this.f17170a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view = this.f17170a;
            if (view != null) {
                view.setVisibility(4);
            }
            if (C4430r0.this.f17145b != null) {
                C4430r0.this.f17145b.setVisibility(4);
            }
            if (C4430r0.this.f17147d != null) {
                C4430r0.this.f17147d.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(C4430r0.this.f17152i instanceof DefaultTimeBar) || C4430r0.this.f17169z) {
                return;
            }
            ((DefaultTimeBar) C4430r0.this.f17152i).mo15354f(250L);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$b */
    /* loaded from: classes.dex */
    class C4432b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ View f17172a;

        C4432b(View view) {
            this.f17172a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = this.f17172a;
            int i = 0;
            if (view != null) {
                view.setVisibility(0);
            }
            if (C4430r0.this.f17145b != null) {
                C4430r0.this.f17145b.setVisibility(0);
            }
            if (C4430r0.this.f17147d != null) {
                ViewGroup viewGroup = C4430r0.this.f17147d;
                if (!C4430r0.this.f17169z) {
                    i = 4;
                }
                viewGroup.setVisibility(i);
            }
            if (!(C4430r0.this.f17152i instanceof DefaultTimeBar) || C4430r0.this.f17169z) {
                return;
            }
            ((DefaultTimeBar) C4430r0.this.f17152i).mo15383u(250L);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$c */
    /* loaded from: classes.dex */
    class C4433c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ StyledPlayerControlView f17174a;

        C4433c(StyledPlayerControlView styledPlayerControlView) {
            this.f17174a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4430r0.this.m19331X(1);
            if (C4430r0.this.f17142A) {
                this.f17174a.post(C4430r0.this.f17161r);
                C4430r0.this.f17142A = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4430r0.this.m19331X(3);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$d */
    /* loaded from: classes.dex */
    class C4434d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ StyledPlayerControlView f17176a;

        C4434d(StyledPlayerControlView styledPlayerControlView) {
            this.f17176a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4430r0.this.m19331X(2);
            if (C4430r0.this.f17142A) {
                this.f17176a.post(C4430r0.this.f17161r);
                C4430r0.this.f17142A = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4430r0.this.m19331X(3);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$e */
    /* loaded from: classes.dex */
    class C4435e extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ StyledPlayerControlView f17178a;

        C4435e(StyledPlayerControlView styledPlayerControlView) {
            this.f17178a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4430r0.this.m19331X(2);
            if (C4430r0.this.f17142A) {
                this.f17178a.post(C4430r0.this.f17161r);
                C4430r0.this.f17142A = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4430r0.this.m19331X(3);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$f */
    /* loaded from: classes.dex */
    class C4436f extends AnimatorListenerAdapter {
        C4436f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4430r0.this.m19331X(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4430r0.this.m19331X(4);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$g */
    /* loaded from: classes.dex */
    class C4437g extends AnimatorListenerAdapter {
        C4437g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4430r0.this.m19331X(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4430r0.this.m19331X(4);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$h */
    /* loaded from: classes.dex */
    class C4438h extends AnimatorListenerAdapter {
        C4438h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4430r0.this.f17148e != null) {
                C4430r0.this.f17148e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4430r0.this.f17150g != null) {
                C4430r0.this.f17150g.setVisibility(0);
                C4430r0.this.f17150g.setTranslationX(C4430r0.this.f17150g.getWidth());
                C4430r0.this.f17150g.scrollTo(C4430r0.this.f17150g.getWidth(), 0);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$i */
    /* loaded from: classes.dex */
    class C4439i extends AnimatorListenerAdapter {
        C4439i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4430r0.this.f17150g != null) {
                C4430r0.this.f17150g.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4430r0.this.f17148e != null) {
                C4430r0.this.f17148e.setVisibility(0);
            }
        }
    }

    public C4430r0(StyledPlayerControlView styledPlayerControlView) {
        this.f17144a = styledPlayerControlView;
        final View findViewById = styledPlayerControlView.findViewById(C4410j0.f16981k);
        this.f17145b = (ViewGroup) styledPlayerControlView.findViewById(C4410j0.f16976f);
        this.f17147d = (ViewGroup) styledPlayerControlView.findViewById(C4410j0.f16991u);
        ViewGroup viewGroup = (ViewGroup) styledPlayerControlView.findViewById(C4410j0.f16974d);
        this.f17146c = viewGroup;
        this.f17151h = (ViewGroup) styledPlayerControlView.findViewById(C4410j0.f16969R);
        View findViewById2 = styledPlayerControlView.findViewById(C4410j0.f16957F);
        this.f17152i = findViewById2;
        this.f17148e = (ViewGroup) styledPlayerControlView.findViewById(C4410j0.f16973c);
        this.f17149f = (ViewGroup) styledPlayerControlView.findViewById(C4410j0.f16984n);
        this.f17150g = (ViewGroup) styledPlayerControlView.findViewById(C4410j0.f16985o);
        View findViewById3 = styledPlayerControlView.findViewById(C4410j0.f16995y);
        this.f17153j = findViewById3;
        View findViewById4 = styledPlayerControlView.findViewById(C4410j0.f16994x);
        if (findViewById3 != null && findViewById4 != null) {
            findViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C4430r0.this.m19329R(view);
                }
            });
            findViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C4430r0.this.m19329R(view);
                }
            });
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4430r0.this.mo15631E(findViewById, valueAnimator);
            }
        });
        ofFloat.addListener(new C4431a(findViewById));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.r
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4430r0.this.mo15632G(findViewById, valueAnimator);
            }
        });
        ofFloat2.addListener(new C4432b(findViewById));
        Resources resources = styledPlayerControlView.getResources();
        int i = C4404g0.f16926b;
        float dimension = resources.getDimension(i) - resources.getDimension(C4404g0.f16927c);
        float dimension2 = resources.getDimension(i);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f17154k = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new C4433c(styledPlayerControlView));
        animatorSet.play(ofFloat).with(m19326M(0.0f, dimension, findViewById2)).with(m19326M(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f17155l = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new C4434d(styledPlayerControlView));
        animatorSet2.play(m19326M(dimension, dimension2, findViewById2)).with(m19326M(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f17156m = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new C4435e(styledPlayerControlView));
        animatorSet3.play(ofFloat).with(m19326M(0.0f, dimension2, findViewById2)).with(m19326M(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f17157n = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new C4436f());
        animatorSet4.play(ofFloat2).with(m19326M(dimension, 0.0f, findViewById2)).with(m19326M(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f17158o = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new C4437g());
        animatorSet5.play(ofFloat2).with(m19326M(dimension2, 0.0f, findViewById2)).with(m19326M(dimension2, 0.0f, viewGroup));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f17159p = ofFloat3;
        ofFloat3.setDuration(250L);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.w
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4430r0.this.mo15633I(valueAnimator);
            }
        });
        ofFloat3.addListener(new C4438h());
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f17160q = ofFloat4;
        ofFloat4.setDuration(250L);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4430r0.this.mo15634K(valueAnimator);
            }
        });
        ofFloat4.addListener(new C4439i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public /* synthetic */ void mo15631E(View view, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (view != null) {
            view.setAlpha(floatValue);
        }
        ViewGroup viewGroup = this.f17145b;
        if (viewGroup != null) {
            viewGroup.setAlpha(floatValue);
        }
        ViewGroup viewGroup2 = this.f17147d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public /* synthetic */ void mo15632G(View view, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (view != null) {
            view.setAlpha(floatValue);
        }
        ViewGroup viewGroup = this.f17145b;
        if (viewGroup != null) {
            viewGroup.setAlpha(floatValue);
        }
        ViewGroup viewGroup2 = this.f17147d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public /* synthetic */ void mo15633I(ValueAnimator valueAnimator) {
        m19346k(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public /* synthetic */ void mo15634K(ValueAnimator valueAnimator) {
        m19346k(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: M */
    private static ObjectAnimator m19326M(float f, float f2, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m19327P(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean m19338c0 = m19338c0();
        if (this.f17169z != m19338c0) {
            this.f17169z = m19338c0;
            view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.o
                @Override // java.lang.Runnable
                public final void run() {
                    C4430r0.this.m19336b0();
                }
            });
        }
        boolean z = i3 - i != i7 - i5;
        if (this.f17169z || !z) {
            return;
        }
        view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.p
            @Override // java.lang.Runnable
            public final void run() {
                C4430r0.this.m19328Q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m19328Q() {
        int i;
        if (this.f17148e == null || this.f17149f == null) {
            return;
        }
        int width = (this.f17144a.getWidth() - this.f17144a.getPaddingLeft()) - this.f17144a.getPaddingRight();
        while (true) {
            if (this.f17149f.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f17149f.getChildCount() - 2;
            View childAt = this.f17149f.getChildAt(childCount);
            this.f17149f.removeViewAt(childCount);
            this.f17148e.addView(childAt, 0);
        }
        View view = this.f17153j;
        if (view != null) {
            view.setVisibility(8);
        }
        int m19348n = m19348n(this.f17151h);
        int childCount2 = this.f17148e.getChildCount() - 1;
        for (int i2 = 0; i2 < childCount2; i2++) {
            m19348n += m19348n(this.f17148e.getChildAt(i2));
        }
        if (m19348n <= width) {
            ViewGroup viewGroup = this.f17150g;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f17160q.isStarted()) {
                return;
            }
            this.f17159p.cancel();
            this.f17160q.start();
            return;
        }
        View view2 = this.f17153j;
        if (view2 != null) {
            view2.setVisibility(0);
            m19348n += m19348n(this.f17153j);
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < childCount2; i3++) {
            View childAt2 = this.f17148e.getChildAt(i3);
            m19348n -= m19348n(childAt2);
            arrayList.add(childAt2);
            if (m19348n <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f17148e.removeViews(0, arrayList.size());
        for (i = 0; i < arrayList.size(); i++) {
            this.f17149f.addView((View) arrayList.get(i), this.f17149f.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m19329R(View view) {
        ValueAnimator valueAnimator;
        mo15638U();
        if (view.getId() == C4410j0.f16995y) {
            valueAnimator = this.f17159p;
        } else if (view.getId() != C4410j0.f16994x) {
            return;
        } else {
            valueAnimator = this.f17160q;
        }
        valueAnimator.start();
    }

    /* renamed from: S */
    private void m19330S(Runnable runnable, long j) {
        if (j >= 0) {
            this.f17144a.postDelayed(runnable, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m19331X(int i) {
        StyledPlayerControlView styledPlayerControlView;
        int i2;
        int i3 = this.f17168y;
        this.f17168y = i;
        if (i != 2) {
            if (i3 == 2) {
                styledPlayerControlView = this.f17144a;
                i2 = 0;
            }
            if (i3 != i) {
                return;
            }
            this.f17144a.mo15485g0();
            return;
        }
        styledPlayerControlView = this.f17144a;
        i2 = 8;
        styledPlayerControlView.setVisibility(i2);
        if (i3 != i) {
        }
    }

    /* renamed from: Y */
    private boolean m19332Y(View view) {
        int id = view.getId();
        return id == C4410j0.f16974d || id == C4410j0.f16956E || id == C4410j0.f16993w || id == C4410j0.f16960I || id == C4410j0.f16961J || id == C4410j0.f16986p || id == C4410j0.f16987q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public void m19334a0() {
        AnimatorSet animatorSet;
        if (!this.f17143B) {
            m19331X(0);
            mo15638U();
            return;
        }
        int i = this.f17168y;
        if (i == 1) {
            animatorSet = this.f17157n;
        } else if (i != 2) {
            if (i == 3) {
                this.f17142A = true;
            } else if (i == 4) {
                return;
            }
            mo15638U();
        } else {
            animatorSet = this.f17158o;
        }
        animatorSet.start();
        mo15638U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public void m19336b0() {
        ViewGroup viewGroup = this.f17147d;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f17169z ? 0 : 4);
        }
        View view = this.f17152i;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int dimensionPixelSize = this.f17144a.getResources().getDimensionPixelSize(C4404g0.f16928d);
            if (this.f17169z) {
                dimensionPixelSize = 0;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize;
            this.f17152i.setLayoutParams(marginLayoutParams);
            View view2 = this.f17152i;
            if (view2 instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view2;
                if (this.f17169z) {
                    defaultTimeBar.mo15355g(true);
                } else {
                    int i = this.f17168y;
                    if (i == 1) {
                        defaultTimeBar.mo15355g(false);
                    } else if (i != 3 && i != 4) {
                        defaultTimeBar.mo15382t();
                    }
                }
            }
        }
        for (View view3 : this.f17167x) {
            view3.setVisibility((!this.f17169z || !m19332Y(view3)) ? 0 : 4);
        }
    }

    /* renamed from: c0 */
    private boolean m19338c0() {
        int width = (this.f17144a.getWidth() - this.f17144a.getPaddingLeft()) - this.f17144a.getPaddingRight();
        int height = (this.f17144a.getHeight() - this.f17144a.getPaddingBottom()) - this.f17144a.getPaddingTop();
        int m19348n = m19348n(this.f17145b);
        ViewGroup viewGroup = this.f17145b;
        return width <= Math.max(m19348n - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f17145b.getPaddingRight() : 0), m19348n(this.f17151h) + m19348n(this.f17153j)) || height <= m19347l(this.f17145b) + (m19347l(this.f17146c) * 2);
    }

    /* renamed from: k */
    private void m19346k(float f) {
        ViewGroup viewGroup = this.f17150g;
        if (viewGroup != null) {
            this.f17150g.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f)));
        }
        ViewGroup viewGroup2 = this.f17151h;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f);
        }
        ViewGroup viewGroup3 = this.f17148e;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f);
        }
    }

    /* renamed from: l */
    private static int m19347l(View view) {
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
    private static int m19348n(View view) {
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
    public void m19349p() {
        this.f17156m.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m19350q() {
        m19331X(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m19351s() {
        this.f17154k.start();
        m19330S(this.f17163t, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m19352t() {
        this.f17155l.start();
    }

    /* renamed from: N */
    public void mo15635N() {
        this.f17144a.addOnLayoutChangeListener(this.f17166w);
    }

    /* renamed from: O */
    public void mo15636O() {
        this.f17144a.removeOnLayoutChangeListener(this.f17166w);
    }

    /* renamed from: T */
    public void mo15637T() {
        this.f17144a.removeCallbacks(this.f17165v);
        this.f17144a.removeCallbacks(this.f17162s);
        this.f17144a.removeCallbacks(this.f17164u);
        this.f17144a.removeCallbacks(this.f17163t);
    }

    /* renamed from: U */
    public void mo15638U() {
        Runnable runnable;
        if (this.f17168y == 3) {
            return;
        }
        mo15637T();
        int showTimeoutMs = this.f17144a.getShowTimeoutMs();
        if (showTimeoutMs <= 0) {
            return;
        }
        if (!this.f17143B) {
            runnable = this.f17165v;
        } else if (this.f17168y == 1) {
            m19330S(this.f17163t, 2000L);
            return;
        } else {
            runnable = this.f17164u;
        }
        m19330S(runnable, showTimeoutMs);
    }

    /* renamed from: V */
    public void mo15639V(boolean z) {
        this.f17143B = z;
    }

    /* renamed from: W */
    public void mo15640W(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (!z) {
            view.setVisibility(8);
            this.f17167x.remove(view);
            return;
        }
        view.setVisibility((!this.f17169z || !m19332Y(view)) ? 0 : 4);
        this.f17167x.add(view);
    }

    /* renamed from: Z */
    public void mo15641Z() {
        if (!this.f17144a.mo15483c0()) {
            this.f17144a.setVisibility(0);
            this.f17144a.mo15497r0();
            this.f17144a.mo15493m0();
        }
        m19334a0();
    }

    /* renamed from: m */
    public boolean mo15642m(View view) {
        return view != null && this.f17167x.contains(view);
    }

    /* renamed from: o */
    public void mo15643o() {
        int i = this.f17168y;
        if (i == 3 || i == 2) {
            return;
        }
        mo15637T();
        if (!this.f17143B) {
            m19350q();
        } else if (this.f17168y == 1) {
            m19352t();
        } else {
            m19349p();
        }
    }

    /* renamed from: r */
    public void mo15644r() {
        int i = this.f17168y;
        if (i == 3 || i == 2) {
            return;
        }
        mo15637T();
        m19350q();
    }

    /* renamed from: u */
    public boolean mo15645u() {
        return this.f17168y == 0 && this.f17144a.mo15483c0();
    }
}
