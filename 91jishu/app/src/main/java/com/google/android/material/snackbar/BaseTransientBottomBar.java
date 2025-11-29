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
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.C4971b;
import com.google.android.material.theme.p325a.C5035a;
import com.p380uc.crashsdk.export.LogType;
import java.util.List;
import p006b.p028g.p038l.AbstractC1144q;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p177v.C2587c;

/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a */
    static final Handler f19153a;

    /* renamed from: b */
    private static final boolean f19154b;

    /* renamed from: c */
    private static final int[] f19155c;

    /* renamed from: d */
    private static final String f19156d;

    /* renamed from: e */
    private final ViewGroup f19157e;

    /* renamed from: f */
    private final Context f19158f;

    /* renamed from: g */
    protected final SnackbarBaseLayout f19159g;

    /* renamed from: h */
    private final AbstractC4970a f19160h;

    /* renamed from: i */
    private int f19161i;

    /* renamed from: j */
    private boolean f19162j;

    /* renamed from: k */
    private View f19163k;

    /* renamed from: o */
    private Rect f19167o;

    /* renamed from: p */
    private int f19168p;

    /* renamed from: q */
    private int f19169q;

    /* renamed from: r */
    private int f19170r;

    /* renamed from: s */
    private int f19171s;

    /* renamed from: t */
    private int f19172t;

    /* renamed from: u */
    private List<AbstractC4965s<B>> f19173u;

    /* renamed from: v */
    private Behavior f19174v;

    /* renamed from: w */
    private final AccessibilityManager f19175w;

    /* renamed from: l */
    private boolean f19164l = false;

    /* renamed from: m */
    private final ViewTreeObserver.OnGlobalLayoutListener f19165m = new ViewTreeObserver$OnGlobalLayoutListenerC4956k();

    /* renamed from: n */
    private final Runnable f19166n = new RunnableC4957l();

    /* renamed from: x */
    C4971b.AbstractC4973b f19176x = new C4960o();

    /* loaded from: classes.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: k */
        private final C4966t f19177k = new C4966t(this);

        /* renamed from: P */
        public void m8996P(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f19177k.m8985c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: E */
        public boolean mo8998E(View view) {
            return this.f19177k.m8987a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: k */
        public boolean mo8995k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f19177k.m8986b(coordinatorLayout, view, motionEvent);
            return super.mo8995k(coordinatorLayout, view, motionEvent);
        }
    }

    /* loaded from: classes.dex */
    public static class SnackbarBaseLayout extends FrameLayout {

        /* renamed from: a */
        private static final View.OnTouchListener f19178a = new View$OnTouchListenerC4945a();

        /* renamed from: b */
        private AbstractC4968v f19179b;

        /* renamed from: c */
        private AbstractC4967u f19180c;

        /* renamed from: d */
        private int f19181d;

        /* renamed from: e */
        private final float f19182e;

        /* renamed from: f */
        private final float f19183f;

        /* renamed from: g */
        private ColorStateList f19184g;

        /* renamed from: h */
        private PorterDuff.Mode f19185h;

        /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout$a */
        /* loaded from: classes.dex */
        static class View$OnTouchListenerC4945a implements View.OnTouchListener {
            View$OnTouchListenerC4945a() {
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
            super(C5035a.m8626c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C2559l.f11341P6);
            int i = C2559l.f11411W6;
            if (obtainStyledAttributes.hasValue(i)) {
                C1150w.m21513v0(this, obtainStyledAttributes.getDimensionPixelSize(i, 0));
            }
            this.f19181d = obtainStyledAttributes.getInt(C2559l.f11371S6, 0);
            this.f19182e = obtainStyledAttributes.getFloat(C2559l.f11381T6, 1.0f);
            setBackgroundTintList(C2587c.m16646a(context2, obtainStyledAttributes, C2559l.f11391U6));
            setBackgroundTintMode(C4889s.m9286i(obtainStyledAttributes.getInt(C2559l.f11401V6, -1), PorterDuff.Mode.SRC_IN));
            this.f19183f = obtainStyledAttributes.getFloat(C2559l.f11361R6, 1.0f);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f19178a);
            setFocusable(true);
            if (getBackground() == null) {
                C1150w.m21521r0(this, m8994a());
            }
        }

        /* renamed from: a */
        private Drawable m8994a() {
            float dimension = getResources().getDimension(C2551d.f10988m0);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(C2577a.m16671h(this, C2549b.f10913s, C2549b.f10910p, getBackgroundOverlayColorAlpha()));
            if (this.f19184g != null) {
                Drawable m24537r = C0485a.m24537r(gradientDrawable);
                C0485a.m24540o(m24537r, this.f19184g);
                return m24537r;
            }
            return C0485a.m24537r(gradientDrawable);
        }

        float getActionTextColorAlpha() {
            return this.f19183f;
        }

        int getAnimationMode() {
            return this.f19181d;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f19182e;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC4967u abstractC4967u = this.f19180c;
            if (abstractC4967u != null) {
                abstractC4967u.onViewAttachedToWindow(this);
            }
            C1150w.m21535k0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            AbstractC4967u abstractC4967u = this.f19180c;
            if (abstractC4967u != null) {
                abstractC4967u.onViewDetachedFromWindow(this);
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            AbstractC4968v abstractC4968v = this.f19179b;
            if (abstractC4968v != null) {
                abstractC4968v.mo8984a(this, i, i2, i3, i4);
            }
        }

        void setAnimationMode(int i) {
            this.f19181d = i;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f19184g != null) {
                drawable = C0485a.m24537r(drawable.mutate());
                C0485a.m24540o(drawable, this.f19184g);
                C0485a.m24539p(drawable, this.f19185h);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f19184g = colorStateList;
            if (getBackground() != null) {
                Drawable m24537r = C0485a.m24537r(getBackground().mutate());
                C0485a.m24540o(m24537r, colorStateList);
                C0485a.m24539p(m24537r, this.f19185h);
                if (m24537r == getBackground()) {
                    return;
                }
                super.setBackgroundDrawable(m24537r);
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f19185h = mode;
            if (getBackground() != null) {
                Drawable m24537r = C0485a.m24537r(getBackground().mutate());
                C0485a.m24539p(m24537r, mode);
                if (m24537r == getBackground()) {
                    return;
                }
                super.setBackgroundDrawable(m24537r);
            }
        }

        void setOnAttachStateChangeListener(AbstractC4967u abstractC4967u) {
            this.f19180c = abstractC4967u;
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f19178a);
            super.setOnClickListener(onClickListener);
        }

        void setOnLayoutChangeListener(AbstractC4968v abstractC4968v) {
            this.f19179b = abstractC4968v;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    /* loaded from: classes.dex */
    public class RunnableC4946a implements Runnable {
        RunnableC4946a() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f19159g;
            if (snackbarBaseLayout == null) {
                return;
            }
            if (snackbarBaseLayout.getParent() != null) {
                BaseTransientBottomBar.this.f19159g.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f19159g.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.m9027T();
            } else {
                BaseTransientBottomBar.this.m9025V();
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    /* loaded from: classes.dex */
    public class C4947b extends AnimatorListenerAdapter {
        C4947b() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m9034L();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    /* loaded from: classes.dex */
    public class C4948c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f19188a;

        C4948c(int i) {
            BaseTransientBottomBar.this = r1;
            this.f19188a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m9035K(this.f19188a);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    /* loaded from: classes.dex */
    public class C4949d implements ValueAnimator.AnimatorUpdateListener {
        C4949d() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f19159g.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$e */
    /* loaded from: classes.dex */
    public class C4950e implements ValueAnimator.AnimatorUpdateListener {
        C4950e() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f19159g.setScaleX(floatValue);
            BaseTransientBottomBar.this.f19159g.setScaleY(floatValue);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$f */
    /* loaded from: classes.dex */
    public class C4951f extends AnimatorListenerAdapter {
        C4951f() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m9034L();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f19160h.mo8969a(70, 180);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$g */
    /* loaded from: classes.dex */
    public class C4952g implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private int f19193a;

        /* renamed from: b */
        final /* synthetic */ int f19194b;

        C4952g(int i) {
            BaseTransientBottomBar.this = r1;
            this.f19194b = i;
            this.f19193a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f19154b) {
                C1150w.m21558Y(BaseTransientBottomBar.this.f19159g, intValue - this.f19193a);
            } else {
                BaseTransientBottomBar.this.f19159g.setTranslationY(intValue);
            }
            this.f19193a = intValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$h */
    /* loaded from: classes.dex */
    public class C4953h extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f19196a;

        C4953h(int i) {
            BaseTransientBottomBar.this = r1;
            this.f19196a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m9035K(this.f19196a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f19160h.mo8968b(0, 180);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$i */
    /* loaded from: classes.dex */
    public class C4954i implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private int f19198a = 0;

        C4954i() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f19154b) {
                C1150w.m21558Y(BaseTransientBottomBar.this.f19159g, intValue - this.f19198a);
            } else {
                BaseTransientBottomBar.this.f19159g.setTranslationY(intValue);
            }
            this.f19198a = intValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$j */
    /* loaded from: classes.dex */
    static class C4955j implements Handler.Callback {
        C4955j() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                ((BaseTransientBottomBar) message.obj).m9029R();
                return true;
            } else if (i != 1) {
                return false;
            } else {
                ((BaseTransientBottomBar) message.obj).m9038H(message.arg1);
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$k */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC4956k implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC4956k() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!BaseTransientBottomBar.this.f19164l) {
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            baseTransientBottomBar.f19172t = baseTransientBottomBar.m9002u();
            BaseTransientBottomBar.this.m9023X();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$l */
    /* loaded from: classes.dex */
    public class RunnableC4957l implements Runnable {
        RunnableC4957l() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int m9044B;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f19159g == null || baseTransientBottomBar.f19158f == null || (m9044B = (BaseTransientBottomBar.this.m9044B() - BaseTransientBottomBar.this.m9040F()) + ((int) BaseTransientBottomBar.this.f19159g.getTranslationY())) >= BaseTransientBottomBar.this.f19171s) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f19159g.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.f19156d, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f19171s - m9044B;
            BaseTransientBottomBar.this.f19159g.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$m */
    /* loaded from: classes.dex */
    public class C4958m implements AbstractC1144q {
        C4958m() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1144q
        /* renamed from: a */
        public C1102e0 mo8993a(View view, C1102e0 c1102e0) {
            BaseTransientBottomBar.this.f19168p = c1102e0.m21792e();
            BaseTransientBottomBar.this.f19169q = c1102e0.m21791f();
            BaseTransientBottomBar.this.f19170r = c1102e0.m21790g();
            BaseTransientBottomBar.this.m9023X();
            return c1102e0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$n */
    /* loaded from: classes.dex */
    public class C4959n extends C1083a {
        C4959n() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            c1116c.m21720a(LogType.ANR);
            c1116c.m21705h0(true);
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: j */
        public boolean mo8992j(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                BaseTransientBottomBar.this.mo8974v();
                return true;
            }
            return super.mo8992j(view, i, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$o */
    /* loaded from: classes.dex */
    public class C4960o implements C4971b.AbstractC4973b {
        C4960o() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.snackbar.C4971b.AbstractC4973b
        /* renamed from: a */
        public void mo8953a(int i) {
            Handler handler = BaseTransientBottomBar.f19153a;
            handler.sendMessage(handler.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.C4971b.AbstractC4973b
        public void show() {
            Handler handler = BaseTransientBottomBar.f19153a;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$p */
    /* loaded from: classes.dex */
    public class C4961p implements AbstractC4967u {

        /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$p$a */
        /* loaded from: classes.dex */
        class RunnableC4962a implements Runnable {
            RunnableC4962a() {
                C4961p.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                BaseTransientBottomBar.this.m9035K(3);
            }
        }

        C4961p() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC4967u
        public void onViewAttachedToWindow(View view) {
            WindowInsets rootWindowInsets;
            if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = BaseTransientBottomBar.this.f19159g.getRootWindowInsets()) == null) {
                return;
            }
            BaseTransientBottomBar.this.f19171s = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            BaseTransientBottomBar.this.m9023X();
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC4967u
        public void onViewDetachedFromWindow(View view) {
            if (BaseTransientBottomBar.this.m9037I()) {
                BaseTransientBottomBar.f19153a.post(new RunnableC4962a());
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$q */
    /* loaded from: classes.dex */
    public class C4963q implements AbstractC4968v {
        C4963q() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC4968v
        /* renamed from: a */
        public void mo8984a(View view, int i, int i2, int i3, int i4) {
            BaseTransientBottomBar.this.f19159g.setOnLayoutChangeListener(null);
            BaseTransientBottomBar.this.m9028S();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$r */
    /* loaded from: classes.dex */
    public class C4964r implements SwipeDismissBehavior.AbstractC4679c {
        C4964r() {
            BaseTransientBottomBar.this = r1;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC4679c
        /* renamed from: a */
        public void mo8991a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.m9001w(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC4679c
        /* renamed from: b */
        public void mo8990b(int i) {
            if (i == 0) {
                C4971b.m8965c().m8957k(BaseTransientBottomBar.this.f19176x);
            } else if (i != 1 && i != 2) {
            } else {
                C4971b.m8965c().m8958j(BaseTransientBottomBar.this.f19176x);
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$s */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4965s<B> {
        /* renamed from: a */
        public void m8989a(B b, int i) {
        }

        /* renamed from: b */
        public void m8988b(B b) {
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$t */
    /* loaded from: classes.dex */
    public static class C4966t {

        /* renamed from: a */
        private C4971b.AbstractC4973b f19209a;

        public C4966t(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.m10397L(0.1f);
            swipeDismissBehavior.m10399J(0.6f);
            swipeDismissBehavior.m10396M(0);
        }

        /* renamed from: a */
        public boolean m8987a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        /* renamed from: b */
        public void m8986b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (!coordinatorLayout.m24823F(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return;
                }
                C4971b.m8965c().m8958j(this.f19209a);
            } else if (actionMasked != 1 && actionMasked != 3) {
            } else {
                C4971b.m8965c().m8957k(this.f19209a);
            }
        }

        /* renamed from: c */
        public void m8985c(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f19209a = baseTransientBottomBar.f19176x;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$u */
    /* loaded from: classes.dex */
    public interface AbstractC4967u {
        void onViewAttachedToWindow(View view);

        void onViewDetachedFromWindow(View view);
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$v */
    /* loaded from: classes.dex */
    public interface AbstractC4968v {
        /* renamed from: a */
        void mo8984a(View view, int i, int i2, int i3, int i4);
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f19154b = i >= 16 && i <= 19;
        f19155c = new int[]{C2549b.f10881N};
        f19156d = BaseTransientBottomBar.class.getSimpleName();
        f19153a = new Handler(Looper.getMainLooper(), new C4955j());
    }

    public BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, AbstractC4970a abstractC4970a) {
        if (viewGroup != null) {
            if (view == null) {
                throw new IllegalArgumentException("Transient bottom bar must have non-null content");
            }
            if (abstractC4970a == null) {
                throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
            }
            this.f19157e = viewGroup;
            this.f19160h = abstractC4970a;
            this.f19158f = context;
            C4883n.m9311a(context);
            SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(m9043C(), viewGroup, false);
            this.f19159g = snackbarBaseLayout;
            if (view instanceof SnackbarContentLayout) {
                ((SnackbarContentLayout) view).m8972c(snackbarBaseLayout.getActionTextColorAlpha());
            }
            snackbarBaseLayout.addView(view);
            ViewGroup.LayoutParams layoutParams = snackbarBaseLayout.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.f19167o = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
            C1150w.m21525p0(snackbarBaseLayout, 1);
            C1150w.m21507y0(snackbarBaseLayout, 1);
            C1150w.m21511w0(snackbarBaseLayout, true);
            C1150w.m21598B0(snackbarBaseLayout, new C4958m());
            C1150w.m21529n0(snackbarBaseLayout, new C4959n());
            this.f19175w = (AccessibilityManager) context.getSystemService("accessibility");
            return;
        }
        throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
    }

    /* renamed from: A */
    private ValueAnimator m9045A(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2560a.f11733d);
        ofFloat.addUpdateListener(new C4950e());
        return ofFloat;
    }

    /* renamed from: B */
    public int m9044B() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.f19158f.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: D */
    private int m9042D() {
        int height = this.f19159g.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f19159g.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* renamed from: F */
    public int m9040F() {
        int[] iArr = new int[2];
        this.f19159g.getLocationOnScreen(iArr);
        return iArr[1] + this.f19159g.getHeight();
    }

    /* renamed from: J */
    private boolean m9036J() {
        ViewGroup.LayoutParams layoutParams = this.f19159g.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.C0425f) && (((CoordinatorLayout.C0425f) layoutParams).m24767f() instanceof SwipeDismissBehavior);
    }

    /* renamed from: N */
    private void m9032N(CoordinatorLayout.C0425f c0425f) {
        SwipeDismissBehavior<? extends View> swipeDismissBehavior = this.f19174v;
        if (swipeDismissBehavior == null) {
            swipeDismissBehavior = m8999z();
        }
        if (swipeDismissBehavior instanceof Behavior) {
            ((Behavior) swipeDismissBehavior).m8996P(this);
        }
        swipeDismissBehavior.m10398K(new C4964r());
        c0425f.m24758o(swipeDismissBehavior);
        if (this.f19163k == null) {
            c0425f.f2656g = 80;
        }
    }

    /* renamed from: P */
    private boolean m9030P() {
        return this.f19171s > 0 && !this.f19162j && m9036J();
    }

    /* renamed from: S */
    public void m9028S() {
        if (m9031O()) {
            m9004s();
            return;
        }
        if (this.f19159g.getParent() != null) {
            this.f19159g.setVisibility(0);
        }
        m9034L();
    }

    /* renamed from: T */
    public void m9027T() {
        ValueAnimator m9000x = m9000x(0.0f, 1.0f);
        ValueAnimator m9045A = m9045A(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m9000x, m9045A);
        animatorSet.setDuration(150L);
        animatorSet.addListener(new C4947b());
        animatorSet.start();
    }

    /* renamed from: U */
    private void m9026U(int i) {
        ValueAnimator m9000x = m9000x(1.0f, 0.0f);
        m9000x.setDuration(75L);
        m9000x.addListener(new C4948c(i));
        m9000x.start();
    }

    /* renamed from: V */
    public void m9025V() {
        int m9042D = m9042D();
        if (f19154b) {
            C1150w.m21558Y(this.f19159g, m9042D);
        } else {
            this.f19159g.setTranslationY(m9042D);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(m9042D, 0);
        valueAnimator.setInterpolator(C2560a.f11731b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new C4951f());
        valueAnimator.addUpdateListener(new C4952g(m9042D));
        valueAnimator.start();
    }

    /* renamed from: W */
    private void m9024W(int i) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m9042D());
        valueAnimator.setInterpolator(C2560a.f11731b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new C4953h(i));
        valueAnimator.addUpdateListener(new C4954i());
        valueAnimator.start();
    }

    /* renamed from: X */
    public void m9023X() {
        Rect rect;
        ViewGroup.LayoutParams layoutParams = this.f19159g.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = this.f19167o) == null) {
            Log.w(f19156d, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + (this.f19163k != null ? this.f19172t : this.f19168p);
        marginLayoutParams.leftMargin = rect.left + this.f19169q;
        marginLayoutParams.rightMargin = rect.right + this.f19170r;
        this.f19159g.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || !m9030P()) {
            return;
        }
        this.f19159g.removeCallbacks(this.f19166n);
        this.f19159g.post(this.f19166n);
    }

    /* renamed from: t */
    private void m9003t(int i) {
        if (this.f19159g.getAnimationMode() == 1) {
            m9026U(i);
        } else {
            m9024W(i);
        }
    }

    /* renamed from: u */
    public int m9002u() {
        View view = this.f19163k;
        if (view == null) {
            return 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[1];
        int[] iArr2 = new int[2];
        this.f19157e.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f19157e.getHeight()) - i;
    }

    /* renamed from: x */
    private ValueAnimator m9000x(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2560a.f11730a);
        ofFloat.addUpdateListener(new C4949d());
        return ofFloat;
    }

    /* renamed from: C */
    protected int m9043C() {
        return m9039G() ? C2555h.f11080B : C2555h.f11086c;
    }

    /* renamed from: E */
    public View m9041E() {
        return this.f19159g;
    }

    /* renamed from: G */
    protected boolean m9039G() {
        TypedArray obtainStyledAttributes = this.f19158f.obtainStyledAttributes(f19155c);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    /* renamed from: H */
    final void m9038H(int i) {
        if (!m9031O() || this.f19159g.getVisibility() != 0) {
            m9035K(i);
        } else {
            m9003t(i);
        }
    }

    /* renamed from: I */
    public boolean m9037I() {
        return C4971b.m8965c().m8963e(this.f19176x);
    }

    /* renamed from: K */
    void m9035K(int i) {
        C4971b.m8965c().m8960h(this.f19176x);
        List<AbstractC4965s<B>> list = this.f19173u;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f19173u.get(size).m8989a(this, i);
            }
        }
        ViewParent parent = this.f19159g.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f19159g);
        }
    }

    /* renamed from: L */
    void m9034L() {
        C4971b.m8965c().m8959i(this.f19176x);
        List<AbstractC4965s<B>> list = this.f19173u;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f19173u.get(size).m8988b(this);
            }
        }
    }

    /* renamed from: M */
    public B m9033M(int i) {
        this.f19161i = i;
        return this;
    }

    /* renamed from: O */
    boolean m9031O() {
        AccessibilityManager accessibilityManager = this.f19175w;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* renamed from: Q */
    public void mo8983Q() {
        C4971b.m8965c().m8955m(mo8973y(), this.f19176x);
    }

    /* renamed from: R */
    final void m9029R() {
        this.f19159g.setOnAttachStateChangeListener(new C4961p());
        if (this.f19159g.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f19159g.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0425f) {
                m9032N((CoordinatorLayout.C0425f) layoutParams);
            }
            this.f19172t = m9002u();
            m9023X();
            this.f19159g.setVisibility(4);
            this.f19157e.addView(this.f19159g);
        }
        if (C1150w.m21565S(this.f19159g)) {
            m9028S();
        } else {
            this.f19159g.setOnLayoutChangeListener(new C4963q());
        }
    }

    /* renamed from: s */
    void m9004s() {
        this.f19159g.post(new RunnableC4946a());
    }

    /* renamed from: v */
    public void mo8974v() {
        m9001w(3);
    }

    /* renamed from: w */
    public void m9001w(int i) {
        C4971b.m8965c().m8966b(this.f19176x, i);
    }

    /* renamed from: y */
    public int mo8973y() {
        return this.f19161i;
    }

    /* renamed from: z */
    protected SwipeDismissBehavior<? extends View> m8999z() {
        return new Behavior();
    }
}
