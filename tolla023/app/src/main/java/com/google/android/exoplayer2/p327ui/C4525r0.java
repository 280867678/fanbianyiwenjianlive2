package com.google.android.exoplayer2.p327ui;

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
public final class C4525r0 {

    /* renamed from: A */
    private boolean f17328A;

    /* renamed from: a */
    private final StyledPlayerControlView f17330a;

    /* renamed from: b */
    private final ViewGroup f17331b;

    /* renamed from: c */
    private final ViewGroup f17332c;

    /* renamed from: d */
    private final ViewGroup f17333d;

    /* renamed from: e */
    private final ViewGroup f17334e;

    /* renamed from: f */
    private final ViewGroup f17335f;

    /* renamed from: g */
    private final ViewGroup f17336g;

    /* renamed from: h */
    private final ViewGroup f17337h;

    /* renamed from: i */
    private final View f17338i;

    /* renamed from: j */
    private final View f17339j;

    /* renamed from: k */
    private final AnimatorSet f17340k;

    /* renamed from: l */
    private final AnimatorSet f17341l;

    /* renamed from: m */
    private final AnimatorSet f17342m;

    /* renamed from: n */
    private final AnimatorSet f17343n;

    /* renamed from: o */
    private final AnimatorSet f17344o;

    /* renamed from: p */
    private final ValueAnimator f17345p;

    /* renamed from: q */
    private final ValueAnimator f17346q;

    /* renamed from: z */
    private boolean f17355z;

    /* renamed from: r */
    private final Runnable f17347r = new Runnable() { // from class: com.google.android.exoplayer2.ui.z
        @Override // java.lang.Runnable
        public final void run() {
            C4525r0.this.m12233a0();
        }
    };

    /* renamed from: s */
    private final Runnable f17348s = new Runnable() { // from class: com.google.android.exoplayer2.ui.s
        @Override // java.lang.Runnable
        public final void run() {
            C4525r0.this.m12216p();
        }
    };

    /* renamed from: t */
    private final Runnable f17349t = new Runnable() { // from class: com.google.android.exoplayer2.ui.v
        @Override // java.lang.Runnable
        public final void run() {
            C4525r0.this.m12212t();
        }
    };

    /* renamed from: u */
    private final Runnable f17350u = new Runnable() { // from class: com.google.android.exoplayer2.ui.y
        @Override // java.lang.Runnable
        public final void run() {
            C4525r0.this.m12213s();
        }
    };

    /* renamed from: v */
    private final Runnable f17351v = new Runnable() { // from class: com.google.android.exoplayer2.ui.t
        @Override // java.lang.Runnable
        public final void run() {
            C4525r0.this.m12215q();
        }
    };

    /* renamed from: w */
    private final View.OnLayoutChangeListener f17352w = new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.u
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            C4525r0.this.m12245P(view, i, i2, i3, i4, i5, i6, i7, i8);
        }
    };

    /* renamed from: B */
    private boolean f17329B = true;

    /* renamed from: y */
    private int f17354y = 0;

    /* renamed from: x */
    private final List<View> f17353x = new ArrayList();

    /* renamed from: com.google.android.exoplayer2.ui.r0$a */
    /* loaded from: classes.dex */
    class C4526a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ View f17356a;

        C4526a(View view) {
            this.f17356a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view = this.f17356a;
            if (view != null) {
                view.setVisibility(4);
            }
            if (C4525r0.this.f17331b != null) {
                C4525r0.this.f17331b.setVisibility(4);
            }
            if (C4525r0.this.f17333d != null) {
                C4525r0.this.f17333d.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(C4525r0.this.f17338i instanceof DefaultTimeBar) || C4525r0.this.f17355z) {
                return;
            }
            ((DefaultTimeBar) C4525r0.this.f17338i).m12576f(250L);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$b */
    /* loaded from: classes.dex */
    class C4527b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ View f17358a;

        C4527b(View view) {
            this.f17358a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = this.f17358a;
            int i = 0;
            if (view != null) {
                view.setVisibility(0);
            }
            if (C4525r0.this.f17331b != null) {
                C4525r0.this.f17331b.setVisibility(0);
            }
            if (C4525r0.this.f17333d != null) {
                ViewGroup viewGroup = C4525r0.this.f17333d;
                if (!C4525r0.this.f17355z) {
                    i = 4;
                }
                viewGroup.setVisibility(i);
            }
            if (!(C4525r0.this.f17338i instanceof DefaultTimeBar) || C4525r0.this.f17355z) {
                return;
            }
            ((DefaultTimeBar) C4525r0.this.f17338i).m12561u(250L);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$c */
    /* loaded from: classes.dex */
    class C4528c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ StyledPlayerControlView f17360a;

        C4528c(StyledPlayerControlView styledPlayerControlView) {
            this.f17360a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4525r0.this.m12237X(1);
            if (C4525r0.this.f17328A) {
                this.f17360a.post(C4525r0.this.f17347r);
                C4525r0.this.f17328A = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4525r0.this.m12237X(3);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$d */
    /* loaded from: classes.dex */
    class C4529d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ StyledPlayerControlView f17362a;

        C4529d(StyledPlayerControlView styledPlayerControlView) {
            this.f17362a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4525r0.this.m12237X(2);
            if (C4525r0.this.f17328A) {
                this.f17362a.post(C4525r0.this.f17347r);
                C4525r0.this.f17328A = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4525r0.this.m12237X(3);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$e */
    /* loaded from: classes.dex */
    class C4530e extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ StyledPlayerControlView f17364a;

        C4530e(StyledPlayerControlView styledPlayerControlView) {
            this.f17364a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4525r0.this.m12237X(2);
            if (C4525r0.this.f17328A) {
                this.f17364a.post(C4525r0.this.f17347r);
                C4525r0.this.f17328A = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4525r0.this.m12237X(3);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$f */
    /* loaded from: classes.dex */
    class C4531f extends AnimatorListenerAdapter {
        C4531f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4525r0.this.m12237X(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4525r0.this.m12237X(4);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$g */
    /* loaded from: classes.dex */
    class C4532g extends AnimatorListenerAdapter {
        C4532g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4525r0.this.m12237X(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4525r0.this.m12237X(4);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$h */
    /* loaded from: classes.dex */
    class C4533h extends AnimatorListenerAdapter {
        C4533h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4525r0.this.f17334e != null) {
                C4525r0.this.f17334e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4525r0.this.f17336g != null) {
                C4525r0.this.f17336g.setVisibility(0);
                C4525r0.this.f17336g.setTranslationX(C4525r0.this.f17336g.getWidth());
                C4525r0.this.f17336g.scrollTo(C4525r0.this.f17336g.getWidth(), 0);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.r0$i */
    /* loaded from: classes.dex */
    class C4534i extends AnimatorListenerAdapter {
        C4534i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4525r0.this.f17336g != null) {
                C4525r0.this.f17336g.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4525r0.this.f17334e != null) {
                C4525r0.this.f17334e.setVisibility(0);
            }
        }
    }

    public C4525r0(StyledPlayerControlView styledPlayerControlView) {
        this.f17330a = styledPlayerControlView;
        final View findViewById = styledPlayerControlView.findViewById(C4505j0.f17167k);
        this.f17331b = (ViewGroup) styledPlayerControlView.findViewById(C4505j0.f17162f);
        this.f17333d = (ViewGroup) styledPlayerControlView.findViewById(C4505j0.f17177u);
        ViewGroup viewGroup = (ViewGroup) styledPlayerControlView.findViewById(C4505j0.f17160d);
        this.f17332c = viewGroup;
        this.f17337h = (ViewGroup) styledPlayerControlView.findViewById(C4505j0.f17155R);
        View findViewById2 = styledPlayerControlView.findViewById(C4505j0.f17143F);
        this.f17338i = findViewById2;
        this.f17334e = (ViewGroup) styledPlayerControlView.findViewById(C4505j0.f17159c);
        this.f17335f = (ViewGroup) styledPlayerControlView.findViewById(C4505j0.f17170n);
        this.f17336g = (ViewGroup) styledPlayerControlView.findViewById(C4505j0.f17171o);
        View findViewById3 = styledPlayerControlView.findViewById(C4505j0.f17181y);
        this.f17339j = findViewById3;
        View findViewById4 = styledPlayerControlView.findViewById(C4505j0.f17180x);
        if (findViewById3 != null && findViewById4 != null) {
            findViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C4525r0.this.m12243R(view);
                }
            });
            findViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C4525r0.this.m12243R(view);
                }
            });
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4525r0.this.m12256E(findViewById, valueAnimator);
            }
        });
        ofFloat.addListener(new C4526a(findViewById));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.r
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4525r0.this.m12254G(findViewById, valueAnimator);
            }
        });
        ofFloat2.addListener(new C4527b(findViewById));
        Resources resources = styledPlayerControlView.getResources();
        int i = C4499g0.f17112b;
        float dimension = resources.getDimension(i) - resources.getDimension(C4499g0.f17113c);
        float dimension2 = resources.getDimension(i);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f17340k = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new C4528c(styledPlayerControlView));
        animatorSet.play(ofFloat).with(m12248M(0.0f, dimension, findViewById2)).with(m12248M(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f17341l = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new C4529d(styledPlayerControlView));
        animatorSet2.play(m12248M(dimension, dimension2, findViewById2)).with(m12248M(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f17342m = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new C4530e(styledPlayerControlView));
        animatorSet3.play(ofFloat).with(m12248M(0.0f, dimension2, findViewById2)).with(m12248M(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f17343n = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new C4531f());
        animatorSet4.play(ofFloat2).with(m12248M(dimension, 0.0f, findViewById2)).with(m12248M(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f17344o = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new C4532g());
        animatorSet5.play(ofFloat2).with(m12248M(dimension2, 0.0f, findViewById2)).with(m12248M(dimension2, 0.0f, viewGroup));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f17345p = ofFloat3;
        ofFloat3.setDuration(250L);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.w
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4525r0.this.m12252I(valueAnimator);
            }
        });
        ofFloat3.addListener(new C4533h());
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f17346q = ofFloat4;
        ofFloat4.setDuration(250L);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4525r0.this.m12250K(valueAnimator);
            }
        });
        ofFloat4.addListener(new C4534i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public /* synthetic */ void m12256E(View view, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (view != null) {
            view.setAlpha(floatValue);
        }
        ViewGroup viewGroup = this.f17331b;
        if (viewGroup != null) {
            viewGroup.setAlpha(floatValue);
        }
        ViewGroup viewGroup2 = this.f17333d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public /* synthetic */ void m12254G(View view, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (view != null) {
            view.setAlpha(floatValue);
        }
        ViewGroup viewGroup = this.f17331b;
        if (viewGroup != null) {
            viewGroup.setAlpha(floatValue);
        }
        ViewGroup viewGroup2 = this.f17333d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public /* synthetic */ void m12252I(ValueAnimator valueAnimator) {
        m12221k(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public /* synthetic */ void m12250K(ValueAnimator valueAnimator) {
        m12221k(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: M */
    private static ObjectAnimator m12248M(float f, float f2, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m12245P(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean m12229c0 = m12229c0();
        if (this.f17355z != m12229c0) {
            this.f17355z = m12229c0;
            view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.o
                @Override // java.lang.Runnable
                public final void run() {
                    C4525r0.this.m12231b0();
                }
            });
        }
        boolean z = i3 - i != i7 - i5;
        if (this.f17355z || !z) {
            return;
        }
        view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.p
            @Override // java.lang.Runnable
            public final void run() {
                C4525r0.this.m12244Q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m12244Q() {
        int i;
        if (this.f17334e == null || this.f17335f == null) {
            return;
        }
        int width = (this.f17330a.getWidth() - this.f17330a.getPaddingLeft()) - this.f17330a.getPaddingRight();
        while (true) {
            if (this.f17335f.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f17335f.getChildCount() - 2;
            View childAt = this.f17335f.getChildAt(childCount);
            this.f17335f.removeViewAt(childCount);
            this.f17334e.addView(childAt, 0);
        }
        View view = this.f17339j;
        if (view != null) {
            view.setVisibility(8);
        }
        int m12218n = m12218n(this.f17337h);
        int childCount2 = this.f17334e.getChildCount() - 1;
        for (int i2 = 0; i2 < childCount2; i2++) {
            m12218n += m12218n(this.f17334e.getChildAt(i2));
        }
        if (m12218n <= width) {
            ViewGroup viewGroup = this.f17336g;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f17346q.isStarted()) {
                return;
            }
            this.f17345p.cancel();
            this.f17346q.start();
            return;
        }
        View view2 = this.f17339j;
        if (view2 != null) {
            view2.setVisibility(0);
            m12218n += m12218n(this.f17339j);
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < childCount2; i3++) {
            View childAt2 = this.f17334e.getChildAt(i3);
            m12218n -= m12218n(childAt2);
            arrayList.add(childAt2);
            if (m12218n <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f17334e.removeViews(0, arrayList.size());
        for (i = 0; i < arrayList.size(); i++) {
            this.f17335f.addView((View) arrayList.get(i), this.f17335f.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m12243R(View view) {
        ValueAnimator valueAnimator;
        m12240U();
        if (view.getId() == C4505j0.f17181y) {
            valueAnimator = this.f17345p;
        } else if (view.getId() != C4505j0.f17180x) {
            return;
        } else {
            valueAnimator = this.f17346q;
        }
        valueAnimator.start();
    }

    /* renamed from: S */
    private void m12242S(Runnable runnable, long j) {
        if (j >= 0) {
            this.f17330a.postDelayed(runnable, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m12237X(int i) {
        StyledPlayerControlView styledPlayerControlView;
        int i2;
        int i3 = this.f17354y;
        this.f17354y = i;
        if (i != 2) {
            if (i3 == 2) {
                styledPlayerControlView = this.f17330a;
                i2 = 0;
            }
            if (i3 != i) {
                return;
            }
            this.f17330a.m12416g0();
            return;
        }
        styledPlayerControlView = this.f17330a;
        i2 = 8;
        styledPlayerControlView.setVisibility(i2);
        if (i3 != i) {
        }
    }

    /* renamed from: Y */
    private boolean m12236Y(View view) {
        int id = view.getId();
        return id == C4505j0.f17160d || id == C4505j0.f17142E || id == C4505j0.f17179w || id == C4505j0.f17146I || id == C4505j0.f17147J || id == C4505j0.f17172p || id == C4505j0.f17173q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public void m12233a0() {
        AnimatorSet animatorSet;
        if (!this.f17329B) {
            m12237X(0);
            m12240U();
            return;
        }
        int i = this.f17354y;
        if (i == 1) {
            animatorSet = this.f17343n;
        } else if (i != 2) {
            if (i == 3) {
                this.f17328A = true;
            } else if (i == 4) {
                return;
            }
            m12240U();
        } else {
            animatorSet = this.f17344o;
        }
        animatorSet.start();
        m12240U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public void m12231b0() {
        ViewGroup viewGroup = this.f17333d;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f17355z ? 0 : 4);
        }
        View view = this.f17338i;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int dimensionPixelSize = this.f17330a.getResources().getDimensionPixelSize(C4499g0.f17114d);
            if (this.f17355z) {
                dimensionPixelSize = 0;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize;
            this.f17338i.setLayoutParams(marginLayoutParams);
            View view2 = this.f17338i;
            if (view2 instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view2;
                if (this.f17355z) {
                    defaultTimeBar.m12575g(true);
                } else {
                    int i = this.f17354y;
                    if (i == 1) {
                        defaultTimeBar.m12575g(false);
                    } else if (i != 3 && i != 4) {
                        defaultTimeBar.m12562t();
                    }
                }
            }
        }
        for (View view3 : this.f17353x) {
            view3.setVisibility((!this.f17355z || !m12236Y(view3)) ? 0 : 4);
        }
    }

    /* renamed from: c0 */
    private boolean m12229c0() {
        int width = (this.f17330a.getWidth() - this.f17330a.getPaddingLeft()) - this.f17330a.getPaddingRight();
        int height = (this.f17330a.getHeight() - this.f17330a.getPaddingBottom()) - this.f17330a.getPaddingTop();
        int m12218n = m12218n(this.f17331b);
        ViewGroup viewGroup = this.f17331b;
        return width <= Math.max(m12218n - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f17331b.getPaddingRight() : 0), m12218n(this.f17337h) + m12218n(this.f17339j)) || height <= m12220l(this.f17331b) + (m12220l(this.f17332c) * 2);
    }

    /* renamed from: k */
    private void m12221k(float f) {
        ViewGroup viewGroup = this.f17336g;
        if (viewGroup != null) {
            this.f17336g.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f)));
        }
        ViewGroup viewGroup2 = this.f17337h;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f);
        }
        ViewGroup viewGroup3 = this.f17334e;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f);
        }
    }

    /* renamed from: l */
    private static int m12220l(View view) {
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
    private static int m12218n(View view) {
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
    public void m12216p() {
        this.f17342m.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m12215q() {
        m12237X(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m12213s() {
        this.f17340k.start();
        m12242S(this.f17349t, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m12212t() {
        this.f17341l.start();
    }

    /* renamed from: N */
    public void m12247N() {
        this.f17330a.addOnLayoutChangeListener(this.f17352w);
    }

    /* renamed from: O */
    public void m12246O() {
        this.f17330a.removeOnLayoutChangeListener(this.f17352w);
    }

    /* renamed from: T */
    public void m12241T() {
        this.f17330a.removeCallbacks(this.f17351v);
        this.f17330a.removeCallbacks(this.f17348s);
        this.f17330a.removeCallbacks(this.f17350u);
        this.f17330a.removeCallbacks(this.f17349t);
    }

    /* renamed from: U */
    public void m12240U() {
        Runnable runnable;
        if (this.f17354y == 3) {
            return;
        }
        m12241T();
        int showTimeoutMs = this.f17330a.getShowTimeoutMs();
        if (showTimeoutMs <= 0) {
            return;
        }
        if (!this.f17329B) {
            runnable = this.f17351v;
        } else if (this.f17354y == 1) {
            m12242S(this.f17349t, 2000L);
            return;
        } else {
            runnable = this.f17350u;
        }
        m12242S(runnable, showTimeoutMs);
    }

    /* renamed from: V */
    public void m12239V(boolean z) {
        this.f17329B = z;
    }

    /* renamed from: W */
    public void m12238W(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (!z) {
            view.setVisibility(8);
            this.f17353x.remove(view);
            return;
        }
        view.setVisibility((!this.f17355z || !m12236Y(view)) ? 0 : 4);
        this.f17353x.add(view);
    }

    /* renamed from: Z */
    public void m12235Z() {
        if (!this.f17330a.m12424c0()) {
            this.f17330a.setVisibility(0);
            this.f17330a.m12394r0();
            this.f17330a.m12404m0();
        }
        m12233a0();
    }

    /* renamed from: m */
    public boolean m12219m(View view) {
        return view != null && this.f17353x.contains(view);
    }

    /* renamed from: o */
    public void m12217o() {
        int i = this.f17354y;
        if (i == 3 || i == 2) {
            return;
        }
        m12241T();
        if (!this.f17329B) {
            m12215q();
        } else if (this.f17354y == 1) {
            m12212t();
        } else {
            m12216p();
        }
    }

    /* renamed from: r */
    public void m12214r() {
        int i = this.f17354y;
        if (i == 3 || i == 2) {
            return;
        }
        m12241T();
        m12215q();
    }

    /* renamed from: u */
    public boolean m12211u() {
        return this.f17354y == 0 && this.f17330a.m12424c0();
    }
}
