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
import androidx.core.graphics.drawable.C0474a;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.C4947b;
import com.google.android.material.theme.p326a.C5011a;
import com.p381uc.crashsdk.export.LogType;
import java.util.List;
import p006b.p028g.p038l.AbstractC1126q;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p177v.C2569c;

/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a */
    static final Handler f19140a;

    /* renamed from: b */
    private static final boolean f19141b;

    /* renamed from: c */
    private static final int[] f19142c;

    /* renamed from: d */
    private static final String f19143d;

    /* renamed from: e */
    private final ViewGroup f19144e;

    /* renamed from: f */
    private final Context f19145f;

    /* renamed from: g */
    protected final SnackbarBaseLayout f19146g;

    /* renamed from: h */
    private final AbstractC4946a f19147h;

    /* renamed from: i */
    private int f19148i;

    /* renamed from: j */
    private boolean f19149j;

    /* renamed from: k */
    private View f19150k;

    /* renamed from: o */
    private Rect f19154o;

    /* renamed from: p */
    private int f19155p;

    /* renamed from: q */
    private int f19156q;

    /* renamed from: r */
    private int f19157r;

    /* renamed from: s */
    private int f19158s;

    /* renamed from: t */
    private int f19159t;

    /* renamed from: u */
    private List<AbstractC4941s<B>> f19160u;

    /* renamed from: v */
    private Behavior f19161v;

    /* renamed from: w */
    private final AccessibilityManager f19162w;

    /* renamed from: l */
    private boolean f19151l = false;

    /* renamed from: m */
    private final ViewTreeObserver.OnGlobalLayoutListener f19152m = new ViewTreeObserver$OnGlobalLayoutListenerC4932k();

    /* renamed from: n */
    private final Runnable f19153n = new RunnableC4933l();

    /* renamed from: x */
    C4947b.AbstractC4949b f19163x = new C4936o();

    /* loaded from: classes.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: k */
        private final C4942t f19164k = new C4942t(this);

        /* renamed from: P */
        public void m22080P(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f19164k.mo17923c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: E */
        public boolean mo16290E(View view) {
            return this.f19164k.mo17921a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: k */
        public boolean mo2557k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f19164k.mo17922b(coordinatorLayout, view, motionEvent);
            return super.mo2557k(coordinatorLayout, view, motionEvent);
        }
    }

    /* loaded from: classes.dex */
    public static class SnackbarBaseLayout extends FrameLayout {

        /* renamed from: a */
        private static final View.OnTouchListener f19165a = new View$OnTouchListenerC4921a();

        /* renamed from: b */
        private AbstractC4944v f19166b;

        /* renamed from: c */
        private AbstractC4943u f19167c;

        /* renamed from: d */
        private int f19168d;

        /* renamed from: e */
        private final float f19169e;

        /* renamed from: f */
        private final float f19170f;

        /* renamed from: g */
        private ColorStateList f19171g;

        /* renamed from: h */
        private PorterDuff.Mode f19172h;

        /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout$a */
        /* loaded from: classes.dex */
        static class View$OnTouchListenerC4921a implements View.OnTouchListener {
            View$OnTouchListenerC4921a() {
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
            super(C5011a.m22460c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C2541l.f11335P6);
            int i = C2541l.f11405W6;
            if (obtainStyledAttributes.hasValue(i)) {
                C1132w.m6335v0(this, obtainStyledAttributes.getDimensionPixelSize(i, 0));
            }
            this.f19168d = obtainStyledAttributes.getInt(C2541l.f11365S6, 0);
            this.f19169e = obtainStyledAttributes.getFloat(C2541l.f11375T6, 1.0f);
            setBackgroundTintList(C2569c.m12773a(context2, obtainStyledAttributes, C2541l.f11385U6));
            setBackgroundTintMode(C4865s.m21739i(obtainStyledAttributes.getInt(C2541l.f11395V6, -1), PorterDuff.Mode.SRC_IN));
            this.f19170f = obtainStyledAttributes.getFloat(C2541l.f11355R6, 1.0f);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f19165a);
            setFocusable(true);
            if (getBackground() == null) {
                C1132w.m6327r0(this, m22083a());
            }
        }

        /* renamed from: a */
        private Drawable m22083a() {
            float dimension = getResources().getDimension(C2533d.f10982m0);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(C2559a.m12745h(this, C2531b.f10907s, C2531b.f10904p, getBackgroundOverlayColorAlpha()));
            if (this.f19171g != null) {
                Drawable m2578r = C0474a.m2578r(gradientDrawable);
                C0474a.m2575o(m2578r, this.f19171g);
                return m2578r;
            }
            return C0474a.m2578r(gradientDrawable);
        }

        float getActionTextColorAlpha() {
            return this.f19170f;
        }

        int getAnimationMode() {
            return this.f19168d;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f19169e;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC4943u abstractC4943u = this.f19167c;
            if (abstractC4943u != null) {
                abstractC4943u.onViewAttachedToWindow(this);
            }
            C1132w.m6313k0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            AbstractC4943u abstractC4943u = this.f19167c;
            if (abstractC4943u != null) {
                abstractC4943u.onViewDetachedFromWindow(this);
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            AbstractC4944v abstractC4944v = this.f19166b;
            if (abstractC4944v != null) {
                abstractC4944v.mo17918a(this, i, i2, i3, i4);
            }
        }

        void setAnimationMode(int i) {
            this.f19168d = i;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f19171g != null) {
                drawable = C0474a.m2578r(drawable.mutate());
                C0474a.m2575o(drawable, this.f19171g);
                C0474a.m2576p(drawable, this.f19172h);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f19171g = colorStateList;
            if (getBackground() != null) {
                Drawable m2578r = C0474a.m2578r(getBackground().mutate());
                C0474a.m2575o(m2578r, colorStateList);
                C0474a.m2576p(m2578r, this.f19172h);
                if (m2578r == getBackground()) {
                    return;
                }
                super.setBackgroundDrawable(m2578r);
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f19172h = mode;
            if (getBackground() != null) {
                Drawable m2578r = C0474a.m2578r(getBackground().mutate());
                C0474a.m2576p(m2578r, mode);
                if (m2578r == getBackground()) {
                    return;
                }
                super.setBackgroundDrawable(m2578r);
            }
        }

        void setOnAttachStateChangeListener(AbstractC4943u abstractC4943u) {
            this.f19167c = abstractC4943u;
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f19165a);
            super.setOnClickListener(onClickListener);
        }

        void setOnLayoutChangeListener(AbstractC4944v abstractC4944v) {
            this.f19166b = abstractC4944v;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    /* loaded from: classes.dex */
    public class RunnableC4922a implements Runnable {
        RunnableC4922a() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f19146g;
            if (snackbarBaseLayout == null) {
                return;
            }
            if (snackbarBaseLayout.getParent() != null) {
                BaseTransientBottomBar.this.f19146g.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f19146g.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.m22037T();
            } else {
                BaseTransientBottomBar.this.m22039V();
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    /* loaded from: classes.dex */
    public class C4923b extends AnimatorListenerAdapter {
        C4923b() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.mo17874L();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    /* loaded from: classes.dex */
    public class C4924c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f19175a;

        C4924c(int i) {
            BaseTransientBottomBar.this = r1;
            this.f19175a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.mo17873K(this.f19175a);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    /* loaded from: classes.dex */
    public class C4925d implements ValueAnimator.AnimatorUpdateListener {
        C4925d() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f19146g.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$e */
    /* loaded from: classes.dex */
    public class C4926e implements ValueAnimator.AnimatorUpdateListener {
        C4926e() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f19146g.setScaleX(floatValue);
            BaseTransientBottomBar.this.f19146g.setScaleY(floatValue);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$f */
    /* loaded from: classes.dex */
    public class C4927f extends AnimatorListenerAdapter {
        C4927f() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.mo17874L();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f19147h.mo17929a(70, 180);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$g */
    /* loaded from: classes.dex */
    public class C4928g implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private int f19180a;

        /* renamed from: b */
        final /* synthetic */ int f19181b;

        C4928g(int i) {
            BaseTransientBottomBar.this = r1;
            this.f19181b = i;
            this.f19180a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f19141b) {
                C1132w.m6290Y(BaseTransientBottomBar.this.f19146g, intValue - this.f19180a);
            } else {
                BaseTransientBottomBar.this.f19146g.setTranslationY(intValue);
            }
            this.f19180a = intValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$h */
    /* loaded from: classes.dex */
    public class C4929h extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f19183a;

        C4929h(int i) {
            BaseTransientBottomBar.this = r1;
            this.f19183a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.mo17873K(this.f19183a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f19147h.mo17930b(0, 180);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$i */
    /* loaded from: classes.dex */
    public class C4930i implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private int f19185a = 0;

        C4930i() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f19141b) {
                C1132w.m6290Y(BaseTransientBottomBar.this.f19146g, intValue - this.f19185a);
            } else {
                BaseTransientBottomBar.this.f19146g.setTranslationY(intValue);
            }
            this.f19185a = intValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$j */
    /* loaded from: classes.dex */
    static class C4931j implements Handler.Callback {
        C4931j() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                ((BaseTransientBottomBar) message.obj).mo17878R();
                return true;
            } else if (i != 1) {
                return false;
            } else {
                ((BaseTransientBottomBar) message.obj).mo17871H(message.arg1);
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$k */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC4932k implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC4932k() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!BaseTransientBottomBar.this.f19151l) {
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            baseTransientBottomBar.f19159t = baseTransientBottomBar.m22061u();
            BaseTransientBottomBar.this.m22041X();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$l */
    /* loaded from: classes.dex */
    public class RunnableC4933l implements Runnable {
        RunnableC4933l() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int m22030B;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f19146g == null || baseTransientBottomBar.f19145f == null || (m22030B = (BaseTransientBottomBar.this.m22030B() - BaseTransientBottomBar.this.m22032F()) + ((int) BaseTransientBottomBar.this.f19146g.getTranslationY())) >= BaseTransientBottomBar.this.f19158s) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f19146g.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.f19143d, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f19158s - m22030B;
            BaseTransientBottomBar.this.f19146g.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$m */
    /* loaded from: classes.dex */
    public class C4934m implements AbstractC1126q {
        C4934m() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1126q
        /* renamed from: a */
        public C1084e0 mo332a(View view, C1084e0 c1084e0) {
            BaseTransientBottomBar.this.f19155p = c1084e0.mo5955e();
            BaseTransientBottomBar.this.f19156q = c1084e0.mo5957f();
            BaseTransientBottomBar.this.f19157r = c1084e0.mo5958g();
            BaseTransientBottomBar.this.m22041X();
            return c1084e0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$n */
    /* loaded from: classes.dex */
    public class C4935n extends C1065a {
        C4935n() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            c1098c.mo6013a(LogType.ANR);
            c1098c.mo6026h0(true);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: j */
        public boolean mo2824j(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                BaseTransientBottomBar.this.mo17880v();
                return true;
            }
            return super.mo2824j(view, i, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$o */
    /* loaded from: classes.dex */
    public class C4936o implements C4947b.AbstractC4949b {
        C4936o() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.snackbar.C4947b.AbstractC4949b
        /* renamed from: a */
        public void mo17913a(int i) {
            Handler handler = BaseTransientBottomBar.f19140a;
            handler.sendMessage(handler.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.C4947b.AbstractC4949b
        public void show() {
            Handler handler = BaseTransientBottomBar.f19140a;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$p */
    /* loaded from: classes.dex */
    public class C4937p implements AbstractC4943u {

        /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$p$a */
        /* loaded from: classes.dex */
        class RunnableC4938a implements Runnable {
            RunnableC4938a() {
                C4937p.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                BaseTransientBottomBar.this.mo17873K(3);
            }
        }

        C4937p() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC4943u
        public void onViewAttachedToWindow(View view) {
            WindowInsets rootWindowInsets;
            if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = BaseTransientBottomBar.this.f19146g.getRootWindowInsets()) == null) {
                return;
            }
            BaseTransientBottomBar.this.f19158s = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            BaseTransientBottomBar.this.m22041X();
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC4943u
        public void onViewDetachedFromWindow(View view) {
            if (BaseTransientBottomBar.this.mo17872I()) {
                BaseTransientBottomBar.f19140a.post(new RunnableC4938a());
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$q */
    /* loaded from: classes.dex */
    public class C4939q implements AbstractC4944v {
        C4939q() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC4944v
        /* renamed from: a */
        public void mo17918a(View view, int i, int i2, int i3, int i4) {
            BaseTransientBottomBar.this.f19146g.setOnLayoutChangeListener(null);
            BaseTransientBottomBar.this.m22036S();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$r */
    /* loaded from: classes.dex */
    public class C4940r implements SwipeDismissBehavior.AbstractC4657c {
        C4940r() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC4657c
        /* renamed from: a */
        public void mo16295a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.mo17881w(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC4657c
        /* renamed from: b */
        public void mo16296b(int i) {
            if (i == 0) {
                C4947b.m22116c().mo17943k(BaseTransientBottomBar.this.f19163x);
            } else if (i != 1 && i != 2) {
            } else {
                C4947b.m22116c().mo17942j(BaseTransientBottomBar.this.f19163x);
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$s */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4941s<B> {
        /* renamed from: a */
        public void mo17919a(B b, int i) {
        }

        /* renamed from: b */
        public void mo17920b(B b) {
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$t */
    /* loaded from: classes.dex */
    public static class C4942t {

        /* renamed from: a */
        private C4947b.AbstractC4949b f19196a;

        public C4942t(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.mo16293L(0.1f);
            swipeDismissBehavior.mo16291J(0.6f);
            swipeDismissBehavior.mo16294M(0);
        }

        /* renamed from: a */
        public boolean mo17921a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        /* renamed from: b */
        public void mo17922b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (!coordinatorLayout.mo2493F(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return;
                }
                C4947b.m22116c().mo17942j(this.f19196a);
            } else if (actionMasked != 1 && actionMasked != 3) {
            } else {
                C4947b.m22116c().mo17943k(this.f19196a);
            }
        }

        /* renamed from: c */
        public void mo17923c(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f19196a = baseTransientBottomBar.f19163x;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$u */
    /* loaded from: classes.dex */
    public interface AbstractC4943u {
        void onViewAttachedToWindow(View view);

        void onViewDetachedFromWindow(View view);
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$v */
    /* loaded from: classes.dex */
    public interface AbstractC4944v {
        /* renamed from: a */
        void mo17918a(View view, int i, int i2, int i3, int i4);
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f19141b = i >= 16 && i <= 19;
        f19142c = new int[]{C2531b.f10875N};
        f19143d = BaseTransientBottomBar.class.getSimpleName();
        f19140a = new Handler(Looper.getMainLooper(), new C4931j());
    }

    public BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, AbstractC4946a abstractC4946a) {
        if (viewGroup != null) {
            if (view == null) {
                throw new IllegalArgumentException("Transient bottom bar must have non-null content");
            }
            if (abstractC4946a == null) {
                throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
            }
            this.f19144e = viewGroup;
            this.f19147h = abstractC4946a;
            this.f19145f = context;
            C4859n.m21710a(context);
            SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(mo17868C(), viewGroup, false);
            this.f19146g = snackbarBaseLayout;
            if (view instanceof SnackbarContentLayout) {
                ((SnackbarContentLayout) view).mo17931c(snackbarBaseLayout.getActionTextColorAlpha());
            }
            snackbarBaseLayout.addView(view);
            ViewGroup.LayoutParams layoutParams = snackbarBaseLayout.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.f19154o = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
            C1132w.m6323p0(snackbarBaseLayout, 1);
            C1132w.m6341y0(snackbarBaseLayout, 1);
            C1132w.m6337w0(snackbarBaseLayout, true);
            C1132w.m6250B0(snackbarBaseLayout, new C4934m());
            C1132w.m6319n0(snackbarBaseLayout, new C4935n());
            this.f19162w = (AccessibilityManager) context.getSystemService("accessibility");
            return;
        }
        throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
    }

    /* renamed from: A */
    private ValueAnimator m22029A(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2542a.f11727d);
        ofFloat.addUpdateListener(new C4926e());
        return ofFloat;
    }

    /* renamed from: B */
    public int m22030B() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.f19145f.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: D */
    private int m22031D() {
        int height = this.f19146g.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f19146g.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* renamed from: F */
    public int m22032F() {
        int[] iArr = new int[2];
        this.f19146g.getLocationOnScreen(iArr);
        return iArr[1] + this.f19146g.getHeight();
    }

    /* renamed from: J */
    private boolean m22033J() {
        ViewGroup.LayoutParams layoutParams = this.f19146g.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.C0414f) && (((CoordinatorLayout.C0414f) layoutParams).mo2581f() instanceof SwipeDismissBehavior);
    }

    /* renamed from: N */
    private void m22034N(CoordinatorLayout.C0414f c0414f) {
        SwipeDismissBehavior<? extends View> swipeDismissBehavior = this.f19161v;
        if (swipeDismissBehavior == null) {
            swipeDismissBehavior = mo17883z();
        }
        if (swipeDismissBehavior instanceof Behavior) {
            ((Behavior) swipeDismissBehavior).m22080P(this);
        }
        swipeDismissBehavior.mo16292K(new C4940r());
        c0414f.mo2589o(swipeDismissBehavior);
        if (this.f19150k == null) {
            c0414f.f2656g = 80;
        }
    }

    /* renamed from: P */
    private boolean m22035P() {
        return this.f19158s > 0 && !this.f19149j && m22033J();
    }

    /* renamed from: S */
    public void m22036S() {
        if (mo17876O()) {
            mo17879s();
            return;
        }
        if (this.f19146g.getParent() != null) {
            this.f19146g.setVisibility(0);
        }
        mo17874L();
    }

    /* renamed from: T */
    public void m22037T() {
        ValueAnimator m22062x = m22062x(0.0f, 1.0f);
        ValueAnimator m22029A = m22029A(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m22062x, m22029A);
        animatorSet.setDuration(150L);
        animatorSet.addListener(new C4923b());
        animatorSet.start();
    }

    /* renamed from: U */
    private void m22038U(int i) {
        ValueAnimator m22062x = m22062x(1.0f, 0.0f);
        m22062x.setDuration(75L);
        m22062x.addListener(new C4924c(i));
        m22062x.start();
    }

    /* renamed from: V */
    public void m22039V() {
        int m22031D = m22031D();
        if (f19141b) {
            C1132w.m6290Y(this.f19146g, m22031D);
        } else {
            this.f19146g.setTranslationY(m22031D);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(m22031D, 0);
        valueAnimator.setInterpolator(C2542a.f11725b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new C4927f());
        valueAnimator.addUpdateListener(new C4928g(m22031D));
        valueAnimator.start();
    }

    /* renamed from: W */
    private void m22040W(int i) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m22031D());
        valueAnimator.setInterpolator(C2542a.f11725b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new C4929h(i));
        valueAnimator.addUpdateListener(new C4930i());
        valueAnimator.start();
    }

    /* renamed from: X */
    public void m22041X() {
        Rect rect;
        ViewGroup.LayoutParams layoutParams = this.f19146g.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = this.f19154o) == null) {
            Log.w(f19143d, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + (this.f19150k != null ? this.f19159t : this.f19155p);
        marginLayoutParams.leftMargin = rect.left + this.f19156q;
        marginLayoutParams.rightMargin = rect.right + this.f19157r;
        this.f19146g.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || !m22035P()) {
            return;
        }
        this.f19146g.removeCallbacks(this.f19153n);
        this.f19146g.post(this.f19153n);
    }

    /* renamed from: t */
    private void m22060t(int i) {
        if (this.f19146g.getAnimationMode() == 1) {
            m22038U(i);
        } else {
            m22040W(i);
        }
    }

    /* renamed from: u */
    public int m22061u() {
        View view = this.f19150k;
        if (view == null) {
            return 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[1];
        int[] iArr2 = new int[2];
        this.f19144e.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f19144e.getHeight()) - i;
    }

    /* renamed from: x */
    private ValueAnimator m22062x(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2542a.f11724a);
        ofFloat.addUpdateListener(new C4925d());
        return ofFloat;
    }

    /* renamed from: C */
    protected int mo17868C() {
        return mo17870G() ? C2537h.f11074B : C2537h.f11080c;
    }

    /* renamed from: E */
    public View mo17869E() {
        return this.f19146g;
    }

    /* renamed from: G */
    protected boolean mo17870G() {
        TypedArray obtainStyledAttributes = this.f19145f.obtainStyledAttributes(f19142c);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    /* renamed from: H */
    final void mo17871H(int i) {
        if (!mo17876O() || this.f19146g.getVisibility() != 0) {
            mo17873K(i);
        } else {
            m22060t(i);
        }
    }

    /* renamed from: I */
    public boolean mo17872I() {
        return C4947b.m22116c().mo17939e(this.f19163x);
    }

    /* renamed from: K */
    void mo17873K(int i) {
        C4947b.m22116c().mo17940h(this.f19163x);
        List<AbstractC4941s<B>> list = this.f19160u;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f19160u.get(size).mo17919a(this, i);
            }
        }
        ViewParent parent = this.f19146g.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f19146g);
        }
    }

    /* renamed from: L */
    void mo17874L() {
        C4947b.m22116c().mo17941i(this.f19163x);
        List<AbstractC4941s<B>> list = this.f19160u;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f19160u.get(size).mo17920b(this);
            }
        }
    }

    /* renamed from: M */
    public B mo17875M(int i) {
        this.f19148i = i;
        return this;
    }

    /* renamed from: O */
    boolean mo17876O() {
        AccessibilityManager accessibilityManager = this.f19162w;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* renamed from: Q */
    public void mo17877Q() {
        C4947b.m22116c().mo17944m(mo17882y(), this.f19163x);
    }

    /* renamed from: R */
    final void mo17878R() {
        this.f19146g.setOnAttachStateChangeListener(new C4937p());
        if (this.f19146g.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f19146g.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0414f) {
                m22034N((CoordinatorLayout.C0414f) layoutParams);
            }
            this.f19159t = m22061u();
            m22041X();
            this.f19146g.setVisibility(4);
            this.f19144e.addView(this.f19146g);
        }
        if (C1132w.m6283S(this.f19146g)) {
            m22036S();
        } else {
            this.f19146g.setOnLayoutChangeListener(new C4939q());
        }
    }

    /* renamed from: s */
    void mo17879s() {
        this.f19146g.post(new RunnableC4922a());
    }

    /* renamed from: v */
    public void mo17880v() {
        mo17881w(3);
    }

    /* renamed from: w */
    public void mo17881w(int i) {
        C4947b.m22116c().mo17937b(this.f19163x, i);
    }

    /* renamed from: y */
    public int mo17882y() {
        return this.f19148i;
    }

    /* renamed from: z */
    protected SwipeDismissBehavior<? extends View> mo17883z() {
        return new Behavior();
    }
}
