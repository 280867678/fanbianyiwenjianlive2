package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0485a;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.C5044b;
import com.google.android.material.theme.p330a.C5108a;
import com.p385uc.crashsdk.export.LogType;
import java.util.List;
import p006b.p028g.p038l.AbstractC1152q;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p179v.C2611c;

/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a */
    static final Handler f19326a;

    /* renamed from: b */
    private static final boolean f19327b;

    /* renamed from: c */
    private static final int[] f19328c;

    /* renamed from: d */
    private static final String f19329d;

    /* renamed from: e */
    private final ViewGroup f19330e;

    /* renamed from: f */
    private final Context f19331f;

    /* renamed from: g */
    protected final SnackbarBaseLayout f19332g;

    /* renamed from: h */
    private final AbstractC5043a f19333h;

    /* renamed from: i */
    private int f19334i;

    /* renamed from: j */
    private boolean f19335j;

    /* renamed from: k */
    private View f19336k;

    /* renamed from: o */
    private Rect f19340o;

    /* renamed from: p */
    private int f19341p;

    /* renamed from: q */
    private int f19342q;

    /* renamed from: r */
    private int f19343r;

    /* renamed from: s */
    private int f19344s;

    /* renamed from: t */
    private int f19345t;

    /* renamed from: u */
    private List<AbstractC5038s<B>> f19346u;

    /* renamed from: v */
    private Behavior f19347v;

    /* renamed from: w */
    private final AccessibilityManager f19348w;

    /* renamed from: l */
    private boolean f19337l = false;

    /* renamed from: m */
    private final ViewTreeObserver.OnGlobalLayoutListener f19338m = new ViewTreeObserver$OnGlobalLayoutListenerC5029k();

    /* renamed from: n */
    private final Runnable f19339n = new RunnableC5030l();

    /* renamed from: x */
    C5044b.AbstractC5046b f19349x = new C5033o();

    /* loaded from: classes.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: k */
        private final C5039t f19350k = new C5039t(this);

        /* renamed from: P */
        public void m9906P(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f19350k.m9895c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: E */
        public boolean mo9908E(View view) {
            return this.f19350k.m9897a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: k */
        public boolean mo9905k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f19350k.m9896b(coordinatorLayout, view, motionEvent);
            return super.mo9905k(coordinatorLayout, view, motionEvent);
        }
    }

    /* loaded from: classes.dex */
    public static class SnackbarBaseLayout extends FrameLayout {

        /* renamed from: a */
        private static final View.OnTouchListener f19351a = new View$OnTouchListenerC5018a();

        /* renamed from: b */
        private AbstractC5041v f19352b;

        /* renamed from: c */
        private AbstractC5040u f19353c;

        /* renamed from: d */
        private int f19354d;

        /* renamed from: e */
        private final float f19355e;

        /* renamed from: f */
        private final float f19356f;

        /* renamed from: g */
        private ColorStateList f19357g;

        /* renamed from: h */
        private PorterDuff.Mode f19358h;

        /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout$a */
        /* loaded from: classes.dex */
        static class View$OnTouchListenerC5018a implements View.OnTouchListener {
            View$OnTouchListenerC5018a() {
            }

            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public SnackbarBaseLayout(Context context) {
            this(context, null);
        }

        public SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
            super(C5108a.m9536c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C2583l.f11369P6);
            int i = C2583l.f11439W6;
            if (obtainStyledAttributes.hasValue(i)) {
                C1158w.m22558v0(this, obtainStyledAttributes.getDimensionPixelSize(i, 0));
            }
            this.f19354d = obtainStyledAttributes.getInt(C2583l.f11399S6, 0);
            this.f19355e = obtainStyledAttributes.getFloat(C2583l.f11409T6, 1.0f);
            setBackgroundTintList(C2611c.m17653a(context2, obtainStyledAttributes, C2583l.f11419U6));
            setBackgroundTintMode(C4962s.m10196i(obtainStyledAttributes.getInt(C2583l.f11429V6, -1), PorterDuff.Mode.SRC_IN));
            this.f19356f = obtainStyledAttributes.getFloat(C2583l.f11389R6, 1.0f);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f19351a);
            setFocusable(true);
            if (getBackground() == null) {
                C1158w.m22566r0(this, m9904a());
            }
        }

        /* renamed from: a */
        private Drawable m9904a() {
            float dimension = getResources().getDimension(C2575d.f11016m0);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(C2601a.m17678h(this, C2573b.f10941s, C2573b.f10938p, getBackgroundOverlayColorAlpha()));
            if (this.f19357g != null) {
                Drawable m25572r = C0485a.m25572r(gradientDrawable);
                C0485a.m25575o(m25572r, this.f19357g);
                return m25572r;
            }
            return C0485a.m25572r(gradientDrawable);
        }

        float getActionTextColorAlpha() {
            return this.f19356f;
        }

        int getAnimationMode() {
            return this.f19354d;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f19355e;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC5040u abstractC5040u = this.f19353c;
            if (abstractC5040u != null) {
                abstractC5040u.onViewAttachedToWindow(this);
            }
            C1158w.m22580k0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            AbstractC5040u abstractC5040u = this.f19353c;
            if (abstractC5040u != null) {
                abstractC5040u.onViewDetachedFromWindow(this);
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            AbstractC5041v abstractC5041v = this.f19352b;
            if (abstractC5041v != null) {
                abstractC5041v.mo9894a(this, i, i2, i3, i4);
            }
        }

        void setAnimationMode(int i) {
            this.f19354d = i;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f19357g != null) {
                drawable = C0485a.m25572r(drawable.mutate());
                C0485a.m25575o(drawable, this.f19357g);
                C0485a.m25574p(drawable, this.f19358h);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f19357g = colorStateList;
            if (getBackground() != null) {
                Drawable m25572r = C0485a.m25572r(getBackground().mutate());
                C0485a.m25575o(m25572r, colorStateList);
                C0485a.m25574p(m25572r, this.f19358h);
                if (m25572r == getBackground()) {
                    return;
                }
                super.setBackgroundDrawable(m25572r);
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f19358h = mode;
            if (getBackground() != null) {
                Drawable m25572r = C0485a.m25572r(getBackground().mutate());
                C0485a.m25574p(m25572r, mode);
                if (m25572r == getBackground()) {
                    return;
                }
                super.setBackgroundDrawable(m25572r);
            }
        }

        void setOnAttachStateChangeListener(AbstractC5040u abstractC5040u) {
            this.f19353c = abstractC5040u;
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f19351a);
            super.setOnClickListener(onClickListener);
        }

        void setOnLayoutChangeListener(AbstractC5041v abstractC5041v) {
            this.f19352b = abstractC5041v;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    /* loaded from: classes.dex */
    public class RunnableC5019a implements Runnable {
        RunnableC5019a() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f19332g;
            if (snackbarBaseLayout == null) {
                return;
            }
            if (snackbarBaseLayout.getParent() != null) {
                BaseTransientBottomBar.this.f19332g.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f19332g.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.m9937T();
            } else {
                BaseTransientBottomBar.this.m9935V();
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    /* loaded from: classes.dex */
    public class C5020b extends AnimatorListenerAdapter {
        C5020b() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m9944L();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    /* loaded from: classes.dex */
    public class C5021c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f19361a;

        C5021c(int i) {
            BaseTransientBottomBar.this = r1;
            this.f19361a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m9945K(this.f19361a);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    /* loaded from: classes.dex */
    public class C5022d implements ValueAnimator.AnimatorUpdateListener {
        C5022d() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f19332g.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$e */
    /* loaded from: classes.dex */
    public class C5023e implements ValueAnimator.AnimatorUpdateListener {
        C5023e() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f19332g.setScaleX(floatValue);
            BaseTransientBottomBar.this.f19332g.setScaleY(floatValue);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$f */
    /* loaded from: classes.dex */
    public class C5024f extends AnimatorListenerAdapter {
        C5024f() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m9944L();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f19333h.mo9879a(70, 180);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$g */
    /* loaded from: classes.dex */
    public class C5025g implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private int f19366a;

        /* renamed from: b */
        final /* synthetic */ int f19367b;

        C5025g(int i) {
            BaseTransientBottomBar.this = r1;
            this.f19367b = i;
            this.f19366a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f19327b) {
                C1158w.m22603Y(BaseTransientBottomBar.this.f19332g, intValue - this.f19366a);
            } else {
                BaseTransientBottomBar.this.f19332g.setTranslationY(intValue);
            }
            this.f19366a = intValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$h */
    /* loaded from: classes.dex */
    public class C5026h extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f19369a;

        C5026h(int i) {
            BaseTransientBottomBar.this = r1;
            this.f19369a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m9945K(this.f19369a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f19333h.mo9878b(0, 180);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$i */
    /* loaded from: classes.dex */
    public class C5027i implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private int f19371a = 0;

        C5027i() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f19327b) {
                C1158w.m22603Y(BaseTransientBottomBar.this.f19332g, intValue - this.f19371a);
            } else {
                BaseTransientBottomBar.this.f19332g.setTranslationY(intValue);
            }
            this.f19371a = intValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$j */
    /* loaded from: classes.dex */
    static class C5028j implements Handler.Callback {
        C5028j() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                ((BaseTransientBottomBar) message.obj).m9939R();
                return true;
            } else if (i != 1) {
                return false;
            } else {
                ((BaseTransientBottomBar) message.obj).m9948H(message.arg1);
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$k */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC5029k implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC5029k() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!BaseTransientBottomBar.this.f19337l) {
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            baseTransientBottomBar.f19345t = baseTransientBottomBar.m9912u();
            BaseTransientBottomBar.this.m9933X();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$l */
    /* loaded from: classes.dex */
    public class RunnableC5030l implements Runnable {
        RunnableC5030l() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int m9954B;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f19332g == null || baseTransientBottomBar.f19331f == null || (m9954B = (BaseTransientBottomBar.this.m9954B() - BaseTransientBottomBar.this.m9950F()) + ((int) BaseTransientBottomBar.this.f19332g.getTranslationY())) >= BaseTransientBottomBar.this.f19344s) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f19332g.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.f19329d, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f19344s - m9954B;
            BaseTransientBottomBar.this.f19332g.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$m */
    /* loaded from: classes.dex */
    public class C5031m implements AbstractC1152q {
        C5031m() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1152q
        /* renamed from: a */
        public C1110e0 mo9903a(View view, C1110e0 c1110e0) {
            BaseTransientBottomBar.this.f19341p = c1110e0.m22837e();
            BaseTransientBottomBar.this.f19342q = c1110e0.m22836f();
            BaseTransientBottomBar.this.f19343r = c1110e0.m22835g();
            BaseTransientBottomBar.this.m9933X();
            return c1110e0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$n */
    /* loaded from: classes.dex */
    public class C5032n extends C1091a {
        C5032n() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            c1124c.m22765a(LogType.ANR);
            c1124c.m22750h0(true);
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: j */
        public boolean mo9902j(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                BaseTransientBottomBar.this.mo9884v();
                return true;
            }
            return super.mo9902j(view, i, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$o */
    /* loaded from: classes.dex */
    public class C5033o implements C5044b.AbstractC5046b {
        C5033o() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.snackbar.C5044b.AbstractC5046b
        /* renamed from: a */
        public void mo9863a(int i) {
            Handler handler = BaseTransientBottomBar.f19326a;
            handler.sendMessage(handler.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.C5044b.AbstractC5046b
        public void show() {
            Handler handler = BaseTransientBottomBar.f19326a;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$p */
    /* loaded from: classes.dex */
    public class C5034p implements AbstractC5040u {

        /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$p$a */
        /* loaded from: classes.dex */
        class RunnableC5035a implements Runnable {
            RunnableC5035a() {
                C5034p.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                BaseTransientBottomBar.this.m9945K(3);
            }
        }

        C5034p() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC5040u
        public void onViewAttachedToWindow(View view) {
            WindowInsets rootWindowInsets;
            if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = BaseTransientBottomBar.this.f19332g.getRootWindowInsets()) == null) {
                return;
            }
            BaseTransientBottomBar.this.f19344s = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            BaseTransientBottomBar.this.m9933X();
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC5040u
        public void onViewDetachedFromWindow(View view) {
            if (BaseTransientBottomBar.this.m9947I()) {
                BaseTransientBottomBar.f19326a.post(new RunnableC5035a());
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$q */
    /* loaded from: classes.dex */
    public class C5036q implements AbstractC5041v {
        C5036q() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC5041v
        /* renamed from: a */
        public void mo9894a(View view, int i, int i2, int i3, int i4) {
            BaseTransientBottomBar.this.f19332g.setOnLayoutChangeListener(null);
            BaseTransientBottomBar.this.m9938S();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$r */
    /* loaded from: classes.dex */
    public class C5037r implements SwipeDismissBehavior.AbstractC4752c {
        C5037r() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC4752c
        /* renamed from: a */
        public void mo9901a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.m9911w(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC4752c
        /* renamed from: b */
        public void mo9900b(int i) {
            if (i == 0) {
                C5044b.m9875c().m9867k(BaseTransientBottomBar.this.f19349x);
            } else if (i != 1 && i != 2) {
            } else {
                C5044b.m9875c().m9868j(BaseTransientBottomBar.this.f19349x);
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$s */
    /* loaded from: classes.dex */
    public static abstract class AbstractC5038s<B> {
        /* renamed from: a */
        public void m9899a(B b, int i) {
        }

        /* renamed from: b */
        public void m9898b(B b) {
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$t */
    /* loaded from: classes.dex */
    public static class C5039t {

        /* renamed from: a */
        private C5044b.AbstractC5046b f19382a;

        public C5039t(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.m11307L(0.1f);
            swipeDismissBehavior.m11309J(0.6f);
            swipeDismissBehavior.m11306M(0);
        }

        /* renamed from: a */
        public boolean m9897a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        /* renamed from: b */
        public void m9896b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (!coordinatorLayout.m25858F(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return;
                }
                C5044b.m9875c().m9868j(this.f19382a);
            } else if (actionMasked != 1 && actionMasked != 3) {
            } else {
                C5044b.m9875c().m9867k(this.f19382a);
            }
        }

        /* renamed from: c */
        public void m9895c(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f19382a = baseTransientBottomBar.f19349x;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$u */
    /* loaded from: classes.dex */
    public interface AbstractC5040u {
        void onViewAttachedToWindow(View view);

        void onViewDetachedFromWindow(View view);
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$v */
    /* loaded from: classes.dex */
    public interface AbstractC5041v {
        /* renamed from: a */
        void mo9894a(View view, int i, int i2, int i3, int i4);
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f19327b = i >= 16 && i <= 19;
        f19328c = new int[]{C2573b.f10909N};
        f19329d = BaseTransientBottomBar.class.getSimpleName();
        f19326a = new Handler(Looper.getMainLooper(), new C5028j());
    }

    public BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, AbstractC5043a abstractC5043a) {
        if (viewGroup != null) {
            if (view == null) {
                throw new IllegalArgumentException("Transient bottom bar must have non-null content");
            }
            if (abstractC5043a == null) {
                throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
            }
            this.f19330e = viewGroup;
            this.f19333h = abstractC5043a;
            this.f19331f = context;
            C4956n.m10221a(context);
            SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(m9953C(), viewGroup, false);
            this.f19332g = snackbarBaseLayout;
            if (view instanceof SnackbarContentLayout) {
                ((SnackbarContentLayout) view).m9882c(snackbarBaseLayout.getActionTextColorAlpha());
            }
            snackbarBaseLayout.addView(view);
            ViewGroup.LayoutParams layoutParams = snackbarBaseLayout.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.f19340o = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
            C1158w.m22570p0(snackbarBaseLayout, 1);
            C1158w.m22552y0(snackbarBaseLayout, 1);
            C1158w.m22556w0(snackbarBaseLayout, true);
            C1158w.m22643B0(snackbarBaseLayout, new C5031m());
            C1158w.m22574n0(snackbarBaseLayout, new C5032n());
            this.f19348w = (AccessibilityManager) context.getSystemService("accessibility");
            return;
        }
        throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
    }

    /* renamed from: A */
    private ValueAnimator m9955A(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2584a.f11761d);
        ofFloat.addUpdateListener(new C5023e());
        return ofFloat;
    }

    /* renamed from: B */
    public int m9954B() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.f19331f.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: D */
    private int m9952D() {
        int height = this.f19332g.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f19332g.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* renamed from: F */
    public int m9950F() {
        int[] iArr = new int[2];
        this.f19332g.getLocationOnScreen(iArr);
        return iArr[1] + this.f19332g.getHeight();
    }

    /* renamed from: J */
    private boolean m9946J() {
        ViewGroup.LayoutParams layoutParams = this.f19332g.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.C0425f) && (((CoordinatorLayout.C0425f) layoutParams).m25802f() instanceof SwipeDismissBehavior);
    }

    /* renamed from: N */
    private void m9942N(CoordinatorLayout.C0425f c0425f) {
        SwipeDismissBehavior<? extends View> swipeDismissBehavior = this.f19347v;
        if (swipeDismissBehavior == null) {
            swipeDismissBehavior = m9909z();
        }
        if (swipeDismissBehavior instanceof Behavior) {
            ((Behavior) swipeDismissBehavior).m9906P(this);
        }
        swipeDismissBehavior.m11308K(new C5037r());
        c0425f.m25793o(swipeDismissBehavior);
        if (this.f19336k == null) {
            c0425f.f2656g = 80;
        }
    }

    /* renamed from: P */
    private boolean m9940P() {
        return this.f19344s > 0 && !this.f19335j && m9946J();
    }

    /* renamed from: S */
    public void m9938S() {
        if (m9941O()) {
            m9914s();
            return;
        }
        if (this.f19332g.getParent() != null) {
            this.f19332g.setVisibility(0);
        }
        m9944L();
    }

    /* renamed from: T */
    public void m9937T() {
        ValueAnimator m9910x = m9910x(0.0f, 1.0f);
        ValueAnimator m9955A = m9955A(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m9910x, m9955A);
        animatorSet.setDuration(150L);
        animatorSet.addListener(new C5020b());
        animatorSet.start();
    }

    /* renamed from: U */
    private void m9936U(int i) {
        ValueAnimator m9910x = m9910x(1.0f, 0.0f);
        m9910x.setDuration(75L);
        m9910x.addListener(new C5021c(i));
        m9910x.start();
    }

    /* renamed from: V */
    public void m9935V() {
        int m9952D = m9952D();
        if (f19327b) {
            C1158w.m22603Y(this.f19332g, m9952D);
        } else {
            this.f19332g.setTranslationY(m9952D);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(m9952D, 0);
        valueAnimator.setInterpolator(C2584a.f11759b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new C5024f());
        valueAnimator.addUpdateListener(new C5025g(m9952D));
        valueAnimator.start();
    }

    /* renamed from: W */
    private void m9934W(int i) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m9952D());
        valueAnimator.setInterpolator(C2584a.f11759b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new C5026h(i));
        valueAnimator.addUpdateListener(new C5027i());
        valueAnimator.start();
    }

    /* renamed from: X */
    public void m9933X() {
        Rect rect;
        ViewGroup.LayoutParams layoutParams = this.f19332g.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = this.f19340o) == null) {
            Log.w(f19329d, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + (this.f19336k != null ? this.f19345t : this.f19341p);
        marginLayoutParams.leftMargin = rect.left + this.f19342q;
        marginLayoutParams.rightMargin = rect.right + this.f19343r;
        this.f19332g.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || !m9940P()) {
            return;
        }
        this.f19332g.removeCallbacks(this.f19339n);
        this.f19332g.post(this.f19339n);
    }

    /* renamed from: t */
    private void m9913t(int i) {
        if (this.f19332g.getAnimationMode() == 1) {
            m9936U(i);
        } else {
            m9934W(i);
        }
    }

    /* renamed from: u */
    public int m9912u() {
        View view = this.f19336k;
        if (view == null) {
            return 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[1];
        int[] iArr2 = new int[2];
        this.f19330e.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f19330e.getHeight()) - i;
    }

    /* renamed from: x */
    private ValueAnimator m9910x(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2584a.f11758a);
        ofFloat.addUpdateListener(new C5022d());
        return ofFloat;
    }

    /* renamed from: C */
    protected int m9953C() {
        return m9949G() ? C2579h.f11108B : C2579h.f11114c;
    }

    /* renamed from: E */
    public View m9951E() {
        return this.f19332g;
    }

    /* renamed from: G */
    protected boolean m9949G() {
        TypedArray obtainStyledAttributes = this.f19331f.obtainStyledAttributes(f19328c);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    /* renamed from: H */
    final void m9948H(int i) {
        if (!m9941O() || this.f19332g.getVisibility() != 0) {
            m9945K(i);
        } else {
            m9913t(i);
        }
    }

    /* renamed from: I */
    public boolean m9947I() {
        return C5044b.m9875c().m9873e(this.f19349x);
    }

    /* renamed from: K */
    void m9945K(int i) {
        C5044b.m9875c().m9870h(this.f19349x);
        List<AbstractC5038s<B>> list = this.f19346u;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f19346u.get(size).m9899a(this, i);
            }
        }
        ViewParent parent = this.f19332g.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f19332g);
        }
    }

    /* renamed from: L */
    void m9944L() {
        C5044b.m9875c().m9869i(this.f19349x);
        List<AbstractC5038s<B>> list = this.f19346u;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f19346u.get(size).m9898b(this);
            }
        }
    }

    /* renamed from: M */
    public B m9943M(int i) {
        this.f19334i = i;
        return this;
    }

    /* renamed from: O */
    boolean m9941O() {
        AccessibilityManager accessibilityManager = this.f19348w;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* renamed from: Q */
    public void mo9893Q() {
        C5044b.m9875c().m9865m(mo9883y(), this.f19349x);
    }

    /* renamed from: R */
    final void m9939R() {
        this.f19332g.setOnAttachStateChangeListener(new C5034p());
        if (this.f19332g.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f19332g.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0425f) {
                m9942N((CoordinatorLayout.C0425f) layoutParams);
            }
            this.f19345t = m9912u();
            m9933X();
            this.f19332g.setVisibility(4);
            this.f19330e.addView(this.f19332g);
        }
        if (C1158w.m22610S(this.f19332g)) {
            m9938S();
        } else {
            this.f19332g.setOnLayoutChangeListener(new C5036q());
        }
    }

    /* renamed from: s */
    void m9914s() {
        this.f19332g.post(new RunnableC5019a());
    }

    /* renamed from: v */
    public void mo9884v() {
        m9911w(3);
    }

    /* renamed from: w */
    public void m9911w(int i) {
        C5044b.m9875c().m9876b(this.f19349x, i);
    }

    /* renamed from: y */
    public int mo9883y() {
        return this.f19334i;
    }

    /* renamed from: z */
    protected SwipeDismissBehavior<? extends View> m9909z() {
        return new Behavior();
    }
}
