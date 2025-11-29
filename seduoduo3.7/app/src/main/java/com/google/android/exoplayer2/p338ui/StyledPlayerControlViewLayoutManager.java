package com.google.android.exoplayer2.p338ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.p338ui.StyledPlayerControlViewLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager */
/* loaded from: classes.dex */
public final class StyledPlayerControlViewLayoutManager {

    /* renamed from: A */
    public boolean f18940A;

    /* renamed from: B */
    public boolean f18941B;

    /* renamed from: a */
    public final StyledPlayerControlView f18943a;
    @Nullable

    /* renamed from: b */
    public final View f18944b;
    @Nullable

    /* renamed from: c */
    public final ViewGroup f18945c;
    @Nullable

    /* renamed from: d */
    public final ViewGroup f18946d;
    @Nullable

    /* renamed from: e */
    public final ViewGroup f18947e;
    @Nullable

    /* renamed from: f */
    public final ViewGroup f18948f;
    @Nullable

    /* renamed from: g */
    public final ViewGroup f18949g;
    @Nullable

    /* renamed from: h */
    public final ViewGroup f18950h;
    @Nullable

    /* renamed from: i */
    public final ViewGroup f18951i;
    @Nullable

    /* renamed from: j */
    public final View f18952j;
    @Nullable

    /* renamed from: k */
    public final View f18953k;

    /* renamed from: l */
    public final AnimatorSet f18954l;

    /* renamed from: m */
    public final AnimatorSet f18955m;

    /* renamed from: n */
    public final AnimatorSet f18956n;

    /* renamed from: o */
    public final AnimatorSet f18957o;

    /* renamed from: p */
    public final AnimatorSet f18958p;

    /* renamed from: q */
    public final ValueAnimator f18959q;

    /* renamed from: r */
    public final ValueAnimator f18960r;

    /* renamed from: s */
    public final Runnable f18961s = new Runnable() { // from class: c.b.a.a.n.A
        @Override // java.lang.Runnable
        public final void run() {
            StyledPlayerControlViewLayoutManager.this.m26119n();
        }
    };

    /* renamed from: t */
    public final Runnable f18962t = new Runnable() { // from class: c.b.a.a.n.b
        @Override // java.lang.Runnable
        public final void run() {
            StyledPlayerControlViewLayoutManager.this.m26146b();
        }
    };

    /* renamed from: u */
    public final Runnable f18963u = new Runnable() { // from class: c.b.a.a.n.g
        @Override // java.lang.Runnable
        public final void run() {
            StyledPlayerControlViewLayoutManager.this.m26131f();
        }
    };

    /* renamed from: v */
    public final Runnable f18964v = new Runnable() { // from class: c.b.a.a.n.B
        @Override // java.lang.Runnable
        public final void run() {
            StyledPlayerControlViewLayoutManager.this.m26134e();
        }
    };

    /* renamed from: w */
    public final Runnable f18965w = new Runnable() { // from class: c.b.a.a.n.x
        @Override // java.lang.Runnable
        public final void run() {
            StyledPlayerControlViewLayoutManager.this.m26142c();
        }
    };

    /* renamed from: x */
    public final View.OnLayoutChangeListener f18966x = new View.OnLayoutChangeListener() { // from class: c.b.a.a.n.d
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            StyledPlayerControlViewLayoutManager.this.m26154a(view, i, i2, i3, i4, i5, i6, i7, i8);
        }
    };

    /* renamed from: C */
    public boolean f18942C = true;

    /* renamed from: z */
    public int f18968z = 0;

    /* renamed from: y */
    public final List<View> f18967y = new ArrayList();

    public StyledPlayerControlViewLayoutManager(final StyledPlayerControlView styledPlayerControlView) {
        this.f18943a = styledPlayerControlView;
        this.f18944b = styledPlayerControlView.findViewById(C3120R.C3123id.exo_controls_background);
        this.f18945c = (ViewGroup) styledPlayerControlView.findViewById(C3120R.C3123id.exo_center_controls);
        this.f18947e = (ViewGroup) styledPlayerControlView.findViewById(C3120R.C3123id.exo_minimal_controls);
        this.f18946d = (ViewGroup) styledPlayerControlView.findViewById(C3120R.C3123id.exo_bottom_bar);
        this.f18951i = (ViewGroup) styledPlayerControlView.findViewById(C3120R.C3123id.exo_time);
        this.f18952j = styledPlayerControlView.findViewById(C3120R.C3123id.exo_progress);
        this.f18948f = (ViewGroup) styledPlayerControlView.findViewById(C3120R.C3123id.exo_basic_controls);
        this.f18949g = (ViewGroup) styledPlayerControlView.findViewById(C3120R.C3123id.exo_extra_controls);
        this.f18950h = (ViewGroup) styledPlayerControlView.findViewById(C3120R.C3123id.exo_extra_controls_scroll_view);
        this.f18953k = styledPlayerControlView.findViewById(C3120R.C3123id.exo_overflow_show);
        View findViewById = styledPlayerControlView.findViewById(C3120R.C3123id.exo_overflow_hide);
        View view = this.f18953k;
        if (!(view == null || findViewById == null)) {
            view.setOnClickListener(new View.OnClickListener() { // from class: c.b.a.a.n.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlViewLayoutManager.this.m26136d(view2);
                }
            });
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: c.b.a.a.n.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlViewLayoutManager.this.m26136d(view2);
                }
            });
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c.b.a.a.n.p
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StyledPlayerControlViewLayoutManager.this.m26156a(valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (StyledPlayerControlViewLayoutManager.this.f18944b != null) {
                    StyledPlayerControlViewLayoutManager.this.f18944b.setVisibility(4);
                }
                if (StyledPlayerControlViewLayoutManager.this.f18945c != null) {
                    StyledPlayerControlViewLayoutManager.this.f18945c.setVisibility(4);
                }
                if (StyledPlayerControlViewLayoutManager.this.f18947e != null) {
                    StyledPlayerControlViewLayoutManager.this.f18947e.setVisibility(4);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if ((StyledPlayerControlViewLayoutManager.this.f18952j instanceof DefaultTimeBar) && !StyledPlayerControlViewLayoutManager.this.f18940A) {
                    ((DefaultTimeBar) StyledPlayerControlViewLayoutManager.this.f18952j).m26412a(250L);
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c.b.a.a.n.r
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StyledPlayerControlViewLayoutManager.this.m26145b(valueAnimator);
            }
        });
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                int i = 0;
                if (StyledPlayerControlViewLayoutManager.this.f18944b != null) {
                    StyledPlayerControlViewLayoutManager.this.f18944b.setVisibility(0);
                }
                if (StyledPlayerControlViewLayoutManager.this.f18945c != null) {
                    StyledPlayerControlViewLayoutManager.this.f18945c.setVisibility(0);
                }
                if (StyledPlayerControlViewLayoutManager.this.f18947e != null) {
                    ViewGroup viewGroup = StyledPlayerControlViewLayoutManager.this.f18947e;
                    if (!StyledPlayerControlViewLayoutManager.this.f18940A) {
                        i = 4;
                    }
                    viewGroup.setVisibility(i);
                }
                if ((StyledPlayerControlViewLayoutManager.this.f18952j instanceof DefaultTimeBar) && !StyledPlayerControlViewLayoutManager.this.f18940A) {
                    ((DefaultTimeBar) StyledPlayerControlViewLayoutManager.this.f18952j).m26399c(250L);
                }
            }
        });
        Resources resources = styledPlayerControlView.getResources();
        float dimension = resources.getDimension(C3120R.dimen.exo_styled_bottom_bar_height) - resources.getDimension(C3120R.dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(C3120R.dimen.exo_styled_bottom_bar_height);
        this.f18954l = new AnimatorSet();
        this.f18954l.setDuration(250L);
        this.f18954l.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                StyledPlayerControlViewLayoutManager.this.m26157a(1);
                if (StyledPlayerControlViewLayoutManager.this.f18941B) {
                    styledPlayerControlView.post(StyledPlayerControlViewLayoutManager.this.f18961s);
                    StyledPlayerControlViewLayoutManager.this.f18941B = false;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                StyledPlayerControlViewLayoutManager.this.m26157a(3);
            }
        });
        this.f18954l.play(ofFloat).with(m26158a(0.0f, dimension, this.f18952j)).with(m26158a(0.0f, dimension, this.f18946d));
        this.f18955m = new AnimatorSet();
        this.f18955m.setDuration(250L);
        this.f18955m.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                StyledPlayerControlViewLayoutManager.this.m26157a(2);
                if (StyledPlayerControlViewLayoutManager.this.f18941B) {
                    styledPlayerControlView.post(StyledPlayerControlViewLayoutManager.this.f18961s);
                    StyledPlayerControlViewLayoutManager.this.f18941B = false;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                StyledPlayerControlViewLayoutManager.this.m26157a(3);
            }
        });
        this.f18955m.play(m26158a(dimension, dimension2, this.f18952j)).with(m26158a(dimension, dimension2, this.f18946d));
        this.f18956n = new AnimatorSet();
        this.f18956n.setDuration(250L);
        this.f18956n.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                StyledPlayerControlViewLayoutManager.this.m26157a(2);
                if (StyledPlayerControlViewLayoutManager.this.f18941B) {
                    styledPlayerControlView.post(StyledPlayerControlViewLayoutManager.this.f18961s);
                    StyledPlayerControlViewLayoutManager.this.f18941B = false;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                StyledPlayerControlViewLayoutManager.this.m26157a(3);
            }
        });
        this.f18956n.play(ofFloat).with(m26158a(0.0f, dimension2, this.f18952j)).with(m26158a(0.0f, dimension2, this.f18946d));
        this.f18957o = new AnimatorSet();
        this.f18957o.setDuration(250L);
        this.f18957o.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                StyledPlayerControlViewLayoutManager.this.m26157a(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                StyledPlayerControlViewLayoutManager.this.m26157a(4);
            }
        });
        this.f18957o.play(ofFloat2).with(m26158a(dimension, 0.0f, this.f18952j)).with(m26158a(dimension, 0.0f, this.f18946d));
        this.f18958p = new AnimatorSet();
        this.f18958p.setDuration(250L);
        this.f18958p.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                StyledPlayerControlViewLayoutManager.this.m26157a(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                StyledPlayerControlViewLayoutManager.this.m26157a(4);
            }
        });
        this.f18958p.play(ofFloat2).with(m26158a(dimension2, 0.0f, this.f18952j)).with(m26158a(dimension2, 0.0f, this.f18946d));
        this.f18959q = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f18959q.setDuration(250L);
        this.f18959q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c.b.a.a.n.q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StyledPlayerControlViewLayoutManager.this.m26141c(valueAnimator);
            }
        });
        this.f18959q.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (StyledPlayerControlViewLayoutManager.this.f18948f != null) {
                    StyledPlayerControlViewLayoutManager.this.f18948f.setVisibility(4);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (StyledPlayerControlViewLayoutManager.this.f18950h != null) {
                    StyledPlayerControlViewLayoutManager.this.f18950h.setVisibility(0);
                    StyledPlayerControlViewLayoutManager.this.f18950h.setTranslationX(StyledPlayerControlViewLayoutManager.this.f18950h.getWidth());
                    StyledPlayerControlViewLayoutManager.this.f18950h.scrollTo(StyledPlayerControlViewLayoutManager.this.f18950h.getWidth(), 0);
                }
            }
        });
        this.f18960r = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f18960r.setDuration(250L);
        this.f18960r.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c.b.a.a.n.s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StyledPlayerControlViewLayoutManager.this.m26137d(valueAnimator);
            }
        });
        this.f18960r.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager.9
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (StyledPlayerControlViewLayoutManager.this.f18950h != null) {
                    StyledPlayerControlViewLayoutManager.this.f18950h.setVisibility(4);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (StyledPlayerControlViewLayoutManager.this.f18948f != null) {
                    StyledPlayerControlViewLayoutManager.this.f18948f.setVisibility(0);
                }
            }
        });
    }

    /* renamed from: j */
    public final void m26123j() {
        int i;
        if (!(this.f18948f == null || this.f18949g == null)) {
            int width = (this.f18943a.getWidth() - this.f18943a.getPaddingLeft()) - this.f18943a.getPaddingRight();
            while (true) {
                if (this.f18949g.getChildCount() <= 1) {
                    break;
                }
                int childCount = this.f18949g.getChildCount() - 2;
                View childAt = this.f18949g.getChildAt(childCount);
                this.f18949g.removeViewAt(childCount);
                this.f18948f.addView(childAt, 0);
            }
            View view = this.f18953k;
            if (view != null) {
                view.setVisibility(8);
            }
            int c = m26140c(this.f18951i);
            int childCount2 = this.f18948f.getChildCount() - 1;
            for (int i2 = 0; i2 < childCount2; i2++) {
                c += m26140c(this.f18948f.getChildAt(i2));
            }
            if (c > width) {
                View view2 = this.f18953k;
                if (view2 != null) {
                    view2.setVisibility(0);
                    c += m26140c(this.f18953k);
                }
                ArrayList arrayList = new ArrayList();
                int i3 = c;
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.f18948f.getChildAt(i4);
                    i3 -= m26140c(childAt2);
                    arrayList.add(childAt2);
                    if (i3 <= width) {
                        break;
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.f18948f.removeViews(0, arrayList.size());
                    for (i = 0; i < arrayList.size(); i++) {
                        this.f18949g.addView((View) arrayList.get(i), this.f18949g.getChildCount() - 1);
                    }
                    return;
                }
                return;
            }
            ViewGroup viewGroup = this.f18950h;
            if (!(viewGroup == null || viewGroup.getVisibility() != 0 || this.f18960r.isStarted())) {
                this.f18959q.cancel();
                this.f18960r.start();
            }
        }
    }

    /* renamed from: k */
    public void m26122k() {
        this.f18943a.removeCallbacks(this.f18965w);
        this.f18943a.removeCallbacks(this.f18962t);
        this.f18943a.removeCallbacks(this.f18964v);
        this.f18943a.removeCallbacks(this.f18963u);
    }

    /* renamed from: l */
    public void m26121l() {
        if (this.f18968z != 3) {
            m26122k();
            int showTimeoutMs = this.f18943a.getShowTimeoutMs();
            if (showTimeoutMs <= 0) {
                return;
            }
            if (!this.f18942C) {
                m26149a(this.f18965w, showTimeoutMs);
            } else if (this.f18968z == 1) {
                m26149a(this.f18963u, 2000L);
            } else {
                m26149a(this.f18964v, showTimeoutMs);
            }
        }
    }

    /* renamed from: m */
    public void m26120m() {
        if (!this.f18943a.m26219e()) {
            this.f18943a.setVisibility(0);
            this.f18943a.m26209j();
            this.f18943a.m26215g();
        }
        m26119n();
    }

    /* renamed from: n */
    public final void m26119n() {
        if (!this.f18942C) {
            m26157a(0);
            m26121l();
            return;
        }
        int i = this.f18968z;
        if (i == 1) {
            this.f18957o.start();
        } else if (i == 2) {
            this.f18958p.start();
        } else if (i == 3) {
            this.f18941B = true;
        } else if (i == 4) {
            return;
        }
        m26121l();
    }

    /* renamed from: o */
    public final void m26118o() {
        ViewGroup viewGroup = this.f18947e;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f18940A ? 0 : 4);
        }
        View view = this.f18952j;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int dimensionPixelSize = this.f18943a.getResources().getDimensionPixelSize(C3120R.dimen.exo_styled_progress_margin_bottom);
            if (this.f18940A) {
                dimensionPixelSize = 0;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize;
            this.f18952j.setLayoutParams(marginLayoutParams);
            View view2 = this.f18952j;
            if (view2 instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view2;
                if (this.f18940A) {
                    defaultTimeBar.m26406a(true);
                } else {
                    int i = this.f18968z;
                    if (i == 1) {
                        defaultTimeBar.m26406a(false);
                    } else if (i != 3) {
                        defaultTimeBar.m26405b();
                    }
                }
            }
        }
        for (View view3 : this.f18967y) {
            view3.setVisibility((!this.f18940A || !m26133e(view3)) ? 0 : 4);
        }
    }

    /* renamed from: p */
    public final boolean m26117p() {
        int width = (this.f18943a.getWidth() - this.f18943a.getPaddingLeft()) - this.f18943a.getPaddingRight();
        int height = (this.f18943a.getHeight() - this.f18943a.getPaddingBottom()) - this.f18943a.getPaddingTop();
        int c = m26140c(this.f18945c);
        ViewGroup viewGroup = this.f18945c;
        int paddingLeft = c - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f18945c.getPaddingRight() : 0);
        int a = m26155a(this.f18945c);
        ViewGroup viewGroup2 = this.f18945c;
        return width <= Math.max(paddingLeft, m26140c(this.f18951i) + m26140c(this.f18953k)) || height <= (a - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f18945c.getPaddingBottom() : 0)) + (m26155a(this.f18946d) * 2);
    }

    /* renamed from: b */
    public /* synthetic */ void m26145b(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = this.f18944b;
        if (view != null) {
            view.setAlpha(floatValue);
        }
        ViewGroup viewGroup = this.f18945c;
        if (viewGroup != null) {
            viewGroup.setAlpha(floatValue);
        }
        ViewGroup viewGroup2 = this.f18947e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(floatValue);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m26141c(ValueAnimator valueAnimator) {
        m26159a(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: d */
    public /* synthetic */ void m26137d(ValueAnimator valueAnimator) {
        m26159a(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: e */
    public final void m26134e() {
        this.f18954l.start();
        m26149a(this.f18963u, 2000L);
    }

    /* renamed from: f */
    public final void m26131f() {
        this.f18955m.start();
    }

    /* renamed from: g */
    public boolean m26129g() {
        return this.f18968z == 0 && this.f18943a.m26219e();
    }

    /* renamed from: h */
    public void m26127h() {
        this.f18943a.addOnLayoutChangeListener(this.f18966x);
    }

    /* renamed from: i */
    public void m26125i() {
        this.f18943a.removeOnLayoutChangeListener(this.f18966x);
    }

    /* renamed from: c */
    public final void m26142c() {
        m26157a(2);
    }

    /* renamed from: d */
    public void m26138d() {
        int i = this.f18968z;
        if (i != 3 && i != 2) {
            m26122k();
            m26142c();
        }
    }

    /* renamed from: c */
    public static int m26140c(@Nullable View view) {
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

    /* renamed from: a */
    public /* synthetic */ void m26156a(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = this.f18944b;
        if (view != null) {
            view.setAlpha(floatValue);
        }
        ViewGroup viewGroup = this.f18945c;
        if (viewGroup != null) {
            viewGroup.setAlpha(floatValue);
        }
        ViewGroup viewGroup2 = this.f18947e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(floatValue);
        }
    }

    /* renamed from: e */
    public final boolean m26133e(View view) {
        int id = view.getId();
        return id == C3120R.C3123id.exo_bottom_bar || id == C3120R.C3123id.exo_prev || id == C3120R.C3123id.exo_next || id == C3120R.C3123id.exo_rew || id == C3120R.C3123id.exo_rew_with_amount || id == C3120R.C3123id.exo_ffwd || id == C3120R.C3123id.exo_ffwd_with_amount;
    }

    /* renamed from: d */
    public final void m26136d(View view) {
        m26121l();
        if (view.getId() == C3120R.C3123id.exo_overflow_show) {
            this.f18959q.start();
        } else if (view.getId() == C3120R.C3123id.exo_overflow_hide) {
            this.f18960r.start();
        }
    }

    /* renamed from: b */
    public boolean m26144b(@Nullable View view) {
        return view != null && this.f18967y.contains(view);
    }

    /* renamed from: b */
    public final void m26146b() {
        this.f18956n.start();
    }

    /* renamed from: a */
    public void m26160a() {
        int i = this.f18968z;
        if (i != 3 && i != 2) {
            m26122k();
            if (!this.f18942C) {
                m26142c();
            } else if (this.f18968z == 1) {
                m26131f();
            } else {
                m26146b();
            }
        }
    }

    /* renamed from: a */
    public void m26148a(boolean z) {
        this.f18942C = z;
    }

    /* renamed from: a */
    public void m26153a(@Nullable View view, boolean z) {
        if (view != null) {
            if (!z) {
                view.setVisibility(8);
                this.f18967y.remove(view);
                return;
            }
            if (!this.f18940A || !m26133e(view)) {
                view.setVisibility(0);
            } else {
                view.setVisibility(4);
            }
            this.f18967y.add(view);
        }
    }

    /* renamed from: a */
    public final void m26157a(int i) {
        int i2 = this.f18968z;
        this.f18968z = i;
        if (i == 2) {
            this.f18943a.setVisibility(8);
        } else if (i2 == 2) {
            this.f18943a.setVisibility(0);
        }
        if (i2 != i) {
            this.f18943a.m26217f();
        }
    }

    /* renamed from: a */
    public void m26147a(boolean z, int i, int i2, int i3, int i4) {
        View view = this.f18944b;
        if (view != null) {
            view.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    /* renamed from: a */
    public final void m26154a(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean p = m26117p();
        if (this.f18940A != p) {
            this.f18940A = p;
            view.post(new Runnable() { // from class: c.b.a.a.n.v
                @Override // java.lang.Runnable
                public final void run() {
                    StyledPlayerControlViewLayoutManager.this.m26118o();
                }
            });
        }
        boolean z = i3 - i != i7 - i5;
        if (!this.f18940A && z) {
            view.post(new Runnable() { // from class: c.b.a.a.n.h
                @Override // java.lang.Runnable
                public final void run() {
                    StyledPlayerControlViewLayoutManager.this.m26123j();
                }
            });
        }
    }

    /* renamed from: a */
    public static ObjectAnimator m26158a(float f, float f2, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    /* renamed from: a */
    public final void m26149a(Runnable runnable, long j) {
        if (j >= 0) {
            this.f18943a.postDelayed(runnable, j);
        }
    }

    /* renamed from: a */
    public final void m26159a(float f) {
        ViewGroup viewGroup = this.f18950h;
        if (viewGroup != null) {
            this.f18950h.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f)));
        }
        ViewGroup viewGroup2 = this.f18951i;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f);
        }
        ViewGroup viewGroup3 = this.f18948f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f);
        }
    }

    /* renamed from: a */
    public static int m26155a(@Nullable View view) {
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
}
