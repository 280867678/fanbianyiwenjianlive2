package tencent.p681v6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.google.android.exoplayer2.p002ui.DefaultTimeBar;
import com.google.android.exoplayer2.p002ui.StyledPlayerControlView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* renamed from: tencent.v6.k0 */
/* loaded from: classes.dex */
public final class StyledPlayerControlViewLayoutManager {

    /* renamed from: A */
    public boolean f22384A;

    /* renamed from: B */
    public boolean f22385B;

    /* renamed from: a */
    public final StyledPlayerControlView f22387a;

    /* renamed from: b */
    public final View f22388b;

    /* renamed from: c */
    public final ViewGroup f22389c;

    /* renamed from: d */
    public final ViewGroup f22390d;

    /* renamed from: e */
    public final ViewGroup f22391e;

    /* renamed from: f */
    public final ViewGroup f22392f;

    /* renamed from: g */
    public final ViewGroup f22393g;

    /* renamed from: h */
    public final ViewGroup f22394h;

    /* renamed from: i */
    public final ViewGroup f22395i;

    /* renamed from: j */
    public final View f22396j;

    /* renamed from: k */
    public final View f22397k;

    /* renamed from: l */
    public final AnimatorSet f22398l;

    /* renamed from: m */
    public final AnimatorSet f22399m;

    /* renamed from: n */
    public final AnimatorSet f22400n;

    /* renamed from: o */
    public final AnimatorSet f22401o;

    /* renamed from: p */
    public final AnimatorSet f22402p;

    /* renamed from: q */
    public final ValueAnimator f22403q;

    /* renamed from: r */
    public final ValueAnimator f22404r;

    /* renamed from: s */
    public final Runnable f22405s = new Runnable() { // from class: tencent.v6.z
        @Override // java.lang.Runnable
        public final void run() {
            StyledPlayerControlViewLayoutManager.this.m2396l();
        }
    };

    /* renamed from: t */
    public final Runnable f22406t = new Runnable() { // from class: tencent.v6.r
        @Override // java.lang.Runnable
        public final void run() {
            StyledPlayerControlViewLayoutManager.this.f22400n.start();
        }
    };

    /* renamed from: u */
    public final Runnable f22407u = new Runnable() { // from class: tencent.v6.v
        @Override // java.lang.Runnable
        public final void run() {
            StyledPlayerControlViewLayoutManager.this.f22399m.start();
        }
    };

    /* renamed from: v */
    public final Runnable f22408v = new Runnable() { // from class: tencent.v6.y
        @Override // java.lang.Runnable
        public final void run() {
            StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
            k0Var.f22398l.start();
            k0Var.m2402f(k0Var.f22407u, 2000L);
        }
    };

    /* renamed from: w */
    public final Runnable f22409w = new Runnable() { // from class: tencent.v6.s
        @Override // java.lang.Runnable
        public final void run() {
            StyledPlayerControlViewLayoutManager.this.m2398j(2);
        }
    };

    /* renamed from: x */
    public final View.OnLayoutChangeListener f22410x = new View.OnLayoutChangeListener() { // from class: tencent.v6.t
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            final StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
            int width = (k0Var.f22387a.getWidth() - k0Var.f22387a.getPaddingLeft()) - k0Var.f22387a.getPaddingRight();
            int height = (k0Var.f22387a.getHeight() - k0Var.f22387a.getPaddingBottom()) - k0Var.f22387a.getPaddingTop();
            int d = StyledPlayerControlViewLayoutManager.m2404d(k0Var.f22389c);
            ViewGroup viewGroup = k0Var.f22389c;
            boolean z = false;
            int paddingRight = d - (viewGroup != null ? k0Var.f22389c.getPaddingRight() + viewGroup.getPaddingLeft() : 0);
            int b = StyledPlayerControlViewLayoutManager.m2406b(k0Var.f22389c);
            ViewGroup viewGroup2 = k0Var.f22389c;
            boolean z2 = width <= Math.max(paddingRight, StyledPlayerControlViewLayoutManager.m2404d(k0Var.f22397k) + StyledPlayerControlViewLayoutManager.m2404d(k0Var.f22395i)) || height <= (StyledPlayerControlViewLayoutManager.m2406b(k0Var.f22390d) * 2) + (b - (viewGroup2 != null ? k0Var.f22389c.getPaddingBottom() + viewGroup2.getPaddingTop() : 0));
            if (k0Var.f22384A != z2) {
                k0Var.f22384A = z2;
                view.post(new Runnable() { // from class: tencent.v6.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        StyledPlayerControlViewLayoutManager k0Var2 = StyledPlayerControlViewLayoutManager.this;
                        ViewGroup viewGroup3 = k0Var2.f22391e;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(k0Var2.f22384A ? 0 : 4);
                        }
                        View view2 = k0Var2.f22396j;
                        if (view2 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                            int dimensionPixelSize = k0Var2.f22387a.getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
                            if (k0Var2.f22384A) {
                                dimensionPixelSize = 0;
                            }
                            marginLayoutParams.bottomMargin = dimensionPixelSize;
                            k0Var2.f22396j.setLayoutParams(marginLayoutParams);
                            View view3 = k0Var2.f22396j;
                            if (view3 instanceof DefaultTimeBar) {
                                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view3;
                                if (k0Var2.f22384A) {
                                    defaultTimeBar.m12006d(true);
                                } else {
                                    int i9 = k0Var2.f22412z;
                                    if (i9 == 1) {
                                        defaultTimeBar.m12006d(false);
                                    } else if (i9 != 3) {
                                        if (defaultTimeBar.f1589O.isStarted()) {
                                            defaultTimeBar.f1589O.cancel();
                                        }
                                        defaultTimeBar.f1591Q = false;
                                        defaultTimeBar.f1590P = 1.0f;
                                        defaultTimeBar.invalidate(defaultTimeBar.f1598a);
                                    }
                                }
                            }
                        }
                        for (View view4 : k0Var2.f22411y) {
                            view4.setVisibility((!k0Var2.f22384A || !k0Var2.m2397k(view4)) ? 0 : 4);
                        }
                    }
                });
            }
            if (i3 - i != i7 - i5) {
                z = true;
            }
            if (!k0Var.f22384A && z) {
                view.post(new Runnable() { // from class: tencent.v6.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i9;
                        StyledPlayerControlViewLayoutManager k0Var2 = StyledPlayerControlViewLayoutManager.this;
                        if (!(k0Var2.f22392f == null || k0Var2.f22393g == null)) {
                            int width2 = (k0Var2.f22387a.getWidth() - k0Var2.f22387a.getPaddingLeft()) - k0Var2.f22387a.getPaddingRight();
                            while (true) {
                                if (k0Var2.f22393g.getChildCount() <= 1) {
                                    break;
                                }
                                int childCount = k0Var2.f22393g.getChildCount() - 2;
                                View childAt = k0Var2.f22393g.getChildAt(childCount);
                                k0Var2.f22393g.removeViewAt(childCount);
                                k0Var2.f22392f.addView(childAt, 0);
                            }
                            View view2 = k0Var2.f22397k;
                            if (view2 != null) {
                                view2.setVisibility(8);
                            }
                            int d2 = StyledPlayerControlViewLayoutManager.m2404d(k0Var2.f22395i);
                            int childCount2 = k0Var2.f22392f.getChildCount() - 1;
                            for (int i10 = 0; i10 < childCount2; i10++) {
                                d2 += StyledPlayerControlViewLayoutManager.m2404d(k0Var2.f22392f.getChildAt(i10));
                            }
                            if (d2 > width2) {
                                View view3 = k0Var2.f22397k;
                                if (view3 != null) {
                                    view3.setVisibility(0);
                                    d2 += StyledPlayerControlViewLayoutManager.m2404d(k0Var2.f22397k);
                                }
                                ArrayList arrayList = new ArrayList();
                                for (int i11 = 0; i11 < childCount2; i11++) {
                                    View childAt2 = k0Var2.f22392f.getChildAt(i11);
                                    d2 -= StyledPlayerControlViewLayoutManager.m2404d(childAt2);
                                    arrayList.add(childAt2);
                                    if (d2 <= width2) {
                                        break;
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    k0Var2.f22392f.removeViews(0, arrayList.size());
                                    for (i9 = 0; i9 < arrayList.size(); i9++) {
                                        k0Var2.f22393g.addView((View) arrayList.get(i9), k0Var2.f22393g.getChildCount() - 1);
                                    }
                                    return;
                                }
                                return;
                            }
                            ViewGroup viewGroup3 = k0Var2.f22394h;
                            if (!(viewGroup3 == null || viewGroup3.getVisibility() != 0 || k0Var2.f22404r.isStarted())) {
                                k0Var2.f22403q.cancel();
                                k0Var2.f22404r.start();
                            }
                        }
                    }
                });
            }
        }
    };

    /* renamed from: C */
    public boolean f22386C = true;

    /* renamed from: z */
    public int f22412z = 0;

    /* renamed from: y */
    public final List<View> f22411y = new ArrayList();

    /* compiled from: StyledPlayerControlViewLayoutManager.java */
    /* renamed from: tencent.v6.k0$a */
    /* loaded from: classes.dex */
    public class C5826a extends AnimatorListenerAdapter {
        public C5826a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view = StyledPlayerControlViewLayoutManager.this.f22388b;
            if (view != null) {
                view.setVisibility(4);
            }
            ViewGroup viewGroup = StyledPlayerControlViewLayoutManager.this.f22389c;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
            ViewGroup viewGroup2 = StyledPlayerControlViewLayoutManager.this.f22391e;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
            View view = k0Var.f22396j;
            if ((view instanceof DefaultTimeBar) && !k0Var.f22384A) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view;
                if (defaultTimeBar.f1589O.isStarted()) {
                    defaultTimeBar.f1589O.cancel();
                }
                defaultTimeBar.f1589O.setFloatValues(defaultTimeBar.f1590P, 0.0f);
                defaultTimeBar.f1589O.setDuration(250L);
                defaultTimeBar.f1589O.start();
            }
        }
    }

    /* compiled from: StyledPlayerControlViewLayoutManager.java */
    /* renamed from: tencent.v6.k0$b */
    /* loaded from: classes.dex */
    public class C5827b extends AnimatorListenerAdapter {
        public C5827b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = StyledPlayerControlViewLayoutManager.this.f22388b;
            if (view != null) {
                view.setVisibility(0);
            }
            ViewGroup viewGroup = StyledPlayerControlViewLayoutManager.this.f22389c;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
            ViewGroup viewGroup2 = k0Var.f22391e;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(k0Var.f22384A ? 0 : 4);
            }
            StyledPlayerControlViewLayoutManager k0Var2 = StyledPlayerControlViewLayoutManager.this;
            View view2 = k0Var2.f22396j;
            if ((view2 instanceof DefaultTimeBar) && !k0Var2.f22384A) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view2;
                if (defaultTimeBar.f1589O.isStarted()) {
                    defaultTimeBar.f1589O.cancel();
                }
                defaultTimeBar.f1591Q = false;
                defaultTimeBar.f1589O.setFloatValues(defaultTimeBar.f1590P, 1.0f);
                defaultTimeBar.f1589O.setDuration(250L);
                defaultTimeBar.f1589O.start();
            }
        }
    }

    /* compiled from: StyledPlayerControlViewLayoutManager.java */
    /* renamed from: tencent.v6.k0$c */
    /* loaded from: classes.dex */
    public class C5828c extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ StyledPlayerControlView f22413a;

        public C5828c(StyledPlayerControlView styledPlayerControlView) {
            this.f22413a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            StyledPlayerControlViewLayoutManager.this.m2398j(1);
            StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
            if (k0Var.f22385B) {
                this.f22413a.post(k0Var.f22405s);
                StyledPlayerControlViewLayoutManager.this.f22385B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            StyledPlayerControlViewLayoutManager.this.m2398j(3);
        }
    }

    /* compiled from: StyledPlayerControlViewLayoutManager.java */
    /* renamed from: tencent.v6.k0$d */
    /* loaded from: classes.dex */
    public class C5829d extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ StyledPlayerControlView f22414a;

        public C5829d(StyledPlayerControlView styledPlayerControlView) {
            this.f22414a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            StyledPlayerControlViewLayoutManager.this.m2398j(2);
            StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
            if (k0Var.f22385B) {
                this.f22414a.post(k0Var.f22405s);
                StyledPlayerControlViewLayoutManager.this.f22385B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            StyledPlayerControlViewLayoutManager.this.m2398j(3);
        }
    }

    /* compiled from: StyledPlayerControlViewLayoutManager.java */
    /* renamed from: tencent.v6.k0$e */
    /* loaded from: classes.dex */
    public class C5830e extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ StyledPlayerControlView f22415a;

        public C5830e(StyledPlayerControlView styledPlayerControlView) {
            this.f22415a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            StyledPlayerControlViewLayoutManager.this.m2398j(2);
            StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
            if (k0Var.f22385B) {
                this.f22415a.post(k0Var.f22405s);
                StyledPlayerControlViewLayoutManager.this.f22385B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            StyledPlayerControlViewLayoutManager.this.m2398j(3);
        }
    }

    /* compiled from: StyledPlayerControlViewLayoutManager.java */
    /* renamed from: tencent.v6.k0$f */
    /* loaded from: classes.dex */
    public class C5831f extends AnimatorListenerAdapter {
        public C5831f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            StyledPlayerControlViewLayoutManager.this.m2398j(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            StyledPlayerControlViewLayoutManager.this.m2398j(4);
        }
    }

    /* compiled from: StyledPlayerControlViewLayoutManager.java */
    /* renamed from: tencent.v6.k0$g */
    /* loaded from: classes.dex */
    public class C5832g extends AnimatorListenerAdapter {
        public C5832g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            StyledPlayerControlViewLayoutManager.this.m2398j(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            StyledPlayerControlViewLayoutManager.this.m2398j(4);
        }
    }

    /* compiled from: StyledPlayerControlViewLayoutManager.java */
    /* renamed from: tencent.v6.k0$h */
    /* loaded from: classes.dex */
    public class C5833h extends AnimatorListenerAdapter {
        public C5833h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewGroup viewGroup = StyledPlayerControlViewLayoutManager.this.f22392f;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ViewGroup viewGroup = StyledPlayerControlViewLayoutManager.this.f22394h;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                ViewGroup viewGroup2 = StyledPlayerControlViewLayoutManager.this.f22394h;
                viewGroup2.setTranslationX(viewGroup2.getWidth());
                ViewGroup viewGroup3 = StyledPlayerControlViewLayoutManager.this.f22394h;
                viewGroup3.scrollTo(viewGroup3.getWidth(), 0);
            }
        }
    }

    /* compiled from: StyledPlayerControlViewLayoutManager.java */
    /* renamed from: tencent.v6.k0$i */
    /* loaded from: classes.dex */
    public class C5834i extends AnimatorListenerAdapter {
        public C5834i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewGroup viewGroup = StyledPlayerControlViewLayoutManager.this.f22394h;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ViewGroup viewGroup = StyledPlayerControlViewLayoutManager.this.f22392f;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
        }
    }

    public StyledPlayerControlViewLayoutManager(StyledPlayerControlView styledPlayerControlView) {
        this.f22387a = styledPlayerControlView;
        this.f22388b = styledPlayerControlView.findViewById(R.id.exo_controls_background);
        this.f22389c = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_center_controls);
        this.f22391e = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_bottom_bar);
        this.f22390d = viewGroup;
        this.f22395i = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_time);
        View findViewById = styledPlayerControlView.findViewById(R.id.exo_progress);
        this.f22396j = findViewById;
        this.f22392f = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_basic_controls);
        this.f22393g = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_extra_controls);
        this.f22394h = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_extra_controls_scroll_view);
        View findViewById2 = styledPlayerControlView.findViewById(R.id.exo_overflow_show);
        this.f22397k = findViewById2;
        View findViewById3 = styledPlayerControlView.findViewById(R.id.exo_overflow_hide);
        if (!(findViewById2 == null || findViewById3 == null)) {
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: tencent.v6.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
                    k0Var.m2400h();
                    if (view.getId() == R.id.exo_overflow_show) {
                        k0Var.f22403q.start();
                    } else if (view.getId() == R.id.exo_overflow_hide) {
                        k0Var.f22404r.start();
                    }
                }
            });
            findViewById3.setOnClickListener(new View.OnClickListener() { // from class: tencent.v6.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
                    k0Var.m2400h();
                    if (view.getId() == R.id.exo_overflow_show) {
                        k0Var.f22403q.start();
                    } else if (view.getId() == R.id.exo_overflow_hide) {
                        k0Var.f22404r.start();
                    }
                }
            });
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tencent.v6.u
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
                Objects.requireNonNull(k0Var);
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = k0Var.f22388b;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                ViewGroup viewGroup2 = k0Var.f22389c;
                if (viewGroup2 != null) {
                    viewGroup2.setAlpha(floatValue);
                }
                ViewGroup viewGroup3 = k0Var.f22391e;
                if (viewGroup3 != null) {
                    viewGroup3.setAlpha(floatValue);
                }
            }
        });
        ofFloat.addListener(new C5826a());
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tencent.v6.q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
                Objects.requireNonNull(k0Var);
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = k0Var.f22388b;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                ViewGroup viewGroup2 = k0Var.f22389c;
                if (viewGroup2 != null) {
                    viewGroup2.setAlpha(floatValue);
                }
                ViewGroup viewGroup3 = k0Var.f22391e;
                if (viewGroup3 != null) {
                    viewGroup3.setAlpha(floatValue);
                }
            }
        });
        ofFloat2.addListener(new C5827b());
        Resources resources = styledPlayerControlView.getResources();
        float dimension = resources.getDimension(R.dimen.exo_styled_bottom_bar_height) - resources.getDimension(R.dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(R.dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f22398l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new C5828c(styledPlayerControlView));
        animatorSet.play(ofFloat).with(m2403e(0.0f, dimension, findViewById)).with(m2403e(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f22399m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new C5829d(styledPlayerControlView));
        animatorSet2.play(m2403e(dimension, dimension2, findViewById)).with(m2403e(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f22400n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new C5830e(styledPlayerControlView));
        animatorSet3.play(ofFloat).with(m2403e(0.0f, dimension2, findViewById)).with(m2403e(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f22401o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new C5831f());
        animatorSet4.play(ofFloat2).with(m2403e(dimension, 0.0f, findViewById)).with(m2403e(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f22402p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new C5832g());
        animatorSet5.play(ofFloat2).with(m2403e(dimension2, 0.0f, findViewById)).with(m2403e(dimension2, 0.0f, viewGroup));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f22403q = ofFloat3;
        ofFloat3.setDuration(250L);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tencent.v6.w
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
                Objects.requireNonNull(k0Var);
                k0Var.m2407a(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat3.addListener(new C5833h());
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f22404r = ofFloat4;
        ofFloat4.setDuration(250L);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tencent.v6.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StyledPlayerControlViewLayoutManager k0Var = StyledPlayerControlViewLayoutManager.this;
                Objects.requireNonNull(k0Var);
                k0Var.m2407a(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat4.addListener(new C5834i());
    }

    /* renamed from: b */
    public static int m2406b(View view) {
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

    /* renamed from: d */
    public static int m2404d(View view) {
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

    /* renamed from: e */
    public static ObjectAnimator m2403e(float f, float f2, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    /* renamed from: a */
    public final void m2407a(float f) {
        ViewGroup viewGroup = this.f22394h;
        if (viewGroup != null) {
            this.f22394h.setTranslationX((int) ((1.0f - f) * viewGroup.getWidth()));
        }
        ViewGroup viewGroup2 = this.f22395i;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f);
        }
        ViewGroup viewGroup3 = this.f22392f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f);
        }
    }

    /* renamed from: c */
    public boolean m2405c(View view) {
        return view != null && this.f22411y.contains(view);
    }

    /* renamed from: f */
    public final void m2402f(Runnable runnable, long j) {
        if (j >= 0) {
            this.f22387a.postDelayed(runnable, j);
        }
    }

    /* renamed from: g */
    public void m2401g() {
        this.f22387a.removeCallbacks(this.f22409w);
        this.f22387a.removeCallbacks(this.f22406t);
        this.f22387a.removeCallbacks(this.f22408v);
        this.f22387a.removeCallbacks(this.f22407u);
    }

    /* renamed from: h */
    public void m2400h() {
        if (this.f22412z != 3) {
            m2401g();
            int showTimeoutMs = this.f22387a.getShowTimeoutMs();
            if (showTimeoutMs <= 0) {
                return;
            }
            if (!this.f22386C) {
                m2402f(this.f22409w, showTimeoutMs);
            } else if (this.f22412z == 1) {
                m2402f(this.f22407u, 2000L);
            } else {
                m2402f(this.f22408v, showTimeoutMs);
            }
        }
    }

    /* renamed from: i */
    public void m2399i(View view, boolean z) {
        if (view != null) {
            if (!z) {
                view.setVisibility(8);
                this.f22411y.remove(view);
                return;
            }
            if (!this.f22384A || !m2397k(view)) {
                view.setVisibility(0);
            } else {
                view.setVisibility(4);
            }
            this.f22411y.add(view);
        }
    }

    /* renamed from: j */
    public final void m2398j(int i) {
        int i2 = this.f22412z;
        this.f22412z = i;
        if (i == 2) {
            this.f22387a.setVisibility(8);
        } else if (i2 == 2) {
            this.f22387a.setVisibility(0);
        }
        if (i2 != i) {
            StyledPlayerControlView styledPlayerControlView = this.f22387a;
            Iterator<StyledPlayerControlView.AbstractC0324m> it = styledPlayerControlView.f1740b.iterator();
            while (it.hasNext()) {
                it.next().mo11924a(styledPlayerControlView.getVisibility());
            }
        }
    }

    /* renamed from: k */
    public final boolean m2397k(View view) {
        int id = view.getId();
        return id == R.id.exo_bottom_bar || id == R.id.exo_prev || id == R.id.exo_next || id == R.id.exo_rew || id == R.id.exo_rew_with_amount || id == R.id.exo_ffwd || id == R.id.exo_ffwd_with_amount;
    }

    /* renamed from: l */
    public final void m2396l() {
        if (!this.f22386C) {
            m2398j(0);
            m2400h();
            return;
        }
        int i = this.f22412z;
        if (i == 1) {
            this.f22401o.start();
        } else if (i == 2) {
            this.f22402p.start();
        } else if (i == 3) {
            this.f22385B = true;
        } else if (i == 4) {
            return;
        }
        m2400h();
    }
}
