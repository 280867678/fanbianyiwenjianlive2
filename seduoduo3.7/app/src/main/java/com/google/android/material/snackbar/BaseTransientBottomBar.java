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
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.SnackbarManager;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {
    @NonNull

    /* renamed from: a */
    public static final Handler f23568a;

    /* renamed from: b */
    public static final boolean f23569b;

    /* renamed from: c */
    public static final int[] f23570c;

    /* renamed from: d */
    public static final String f23571d;
    @NonNull

    /* renamed from: e */
    public final ViewGroup f23572e;

    /* renamed from: f */
    public final Context f23573f;
    @NonNull

    /* renamed from: g */
    public final SnackbarBaseLayout f23574g;
    @NonNull

    /* renamed from: h */
    public final com.google.android.material.snackbar.ContentViewCallback f23575h;

    /* renamed from: i */
    public int f23576i;

    /* renamed from: j */
    public boolean f23577j;
    @Nullable

    /* renamed from: k */
    public View f23578k;
    @Nullable

    /* renamed from: o */
    public Rect f23582o;

    /* renamed from: p */
    public int f23583p;

    /* renamed from: q */
    public int f23584q;

    /* renamed from: r */
    public int f23585r;

    /* renamed from: s */
    public int f23586s;

    /* renamed from: t */
    public int f23587t;

    /* renamed from: u */
    public List<BaseCallback<B>> f23588u;

    /* renamed from: v */
    public Behavior f23589v;
    @Nullable

    /* renamed from: w */
    public final AccessibilityManager f23590w;

    /* renamed from: l */
    public boolean f23579l = false;

    /* renamed from: m */
    public final ViewTreeObserver.OnGlobalLayoutListener f23580m = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.2
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (BaseTransientBottomBar.this.f23579l) {
                BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
                baseTransientBottomBar.f23587t = baseTransientBottomBar.m19909d();
                BaseTransientBottomBar.this.m19879w();
            }
        }
    };

    /* renamed from: n */
    public final Runnable f23581n = new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.3
        @Override // java.lang.Runnable
        public void run() {
            int h;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f23574g != null && baseTransientBottomBar.f23573f != null && (h = (BaseTransientBottomBar.this.m19897h() - BaseTransientBottomBar.this.m19891k()) + ((int) BaseTransientBottomBar.this.f23574g.getTranslationY())) < BaseTransientBottomBar.this.f23586s) {
                ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f23574g.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    Log.w(BaseTransientBottomBar.f23571d, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                    return;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f23586s - h;
                BaseTransientBottomBar.this.f23574g.requestLayout();
            }
        }
    };
    @NonNull

    /* renamed from: x */
    public SnackbarManager.Callback f23591x = new SnackbarManager.Callback() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.6
        @Override // com.google.android.material.snackbar.SnackbarManager.Callback
        /* renamed from: a */
        public void mo19833a(int i) {
            Handler handler = BaseTransientBottomBar.f23568a;
            handler.sendMessage(handler.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.SnackbarManager.Callback
        public void show() {
            Handler handler = BaseTransientBottomBar.f23568a;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AnimationMode {
    }

    /* loaded from: classes.dex */
    public static abstract class BaseCallback<B> {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface DismissEvent {
        }

        /* renamed from: a */
        public void mo19854a(B b) {
        }

        /* renamed from: a */
        public void mo19853a(B b, int i) {
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {
        @NonNull

        /* renamed from: k */
        public final BehaviorDelegate f23597k = new BehaviorDelegate(this);

        /* renamed from: a */
        public final void m19871a(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f23597k.m19868a(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: a */
        public boolean mo19874a(View view) {
            return this.f23597k.m19870a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo19873a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            this.f23597k.m19869a(coordinatorLayout, view, motionEvent);
            return super.mo19873a(coordinatorLayout, (CoordinatorLayout) view, motionEvent);
        }
    }

    /* loaded from: classes.dex */
    public static class BehaviorDelegate {

        /* renamed from: a */
        public SnackbarManager.Callback f23598a;

        public BehaviorDelegate(@NonNull SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.m21602b(0.1f);
            swipeDismissBehavior.m21608a(0.6f);
            swipeDismissBehavior.m21606a(0);
        }

        /* renamed from: a */
        public void m19868a(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f23598a = baseTransientBottomBar.f23591x;
        }

        /* renamed from: a */
        public boolean m19870a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        /* renamed from: a */
        public void m19869a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    SnackbarManager.m19847a().m19834g(this.f23598a);
                }
            } else if (coordinatorLayout.m40433a(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                SnackbarManager.m19847a().m19835f(this.f23598a);
            }
        }
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface ContentViewCallback extends com.google.android.material.snackbar.ContentViewCallback {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Duration {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public interface OnAttachStateChangeListener {
        void onViewAttachedToWindow(View view);

        void onViewDetachedFromWindow(View view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public interface OnLayoutChangeListener {
        /* renamed from: a */
        void mo19867a(View view, int i, int i2, int i3, int i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SnackbarBaseLayout extends FrameLayout {

        /* renamed from: a */
        public static final View.OnTouchListener f23599a = new View.OnTouchListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout.1
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        };

        /* renamed from: b */
        public OnLayoutChangeListener f23600b;

        /* renamed from: c */
        public OnAttachStateChangeListener f23601c;

        /* renamed from: d */
        public int f23602d;

        /* renamed from: e */
        public final float f23603e;

        /* renamed from: f */
        public final float f23604f;

        /* renamed from: g */
        public ColorStateList f23605g;

        /* renamed from: h */
        public PorterDuff.Mode f23606h;

        public SnackbarBaseLayout(@NonNull Context context) {
            this(context, null);
        }

        @NonNull
        /* renamed from: a */
        public final Drawable m19866a() {
            float dimension = getResources().getDimension(C3162R.dimen.mtrl_snackbar_background_corner_radius);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(MaterialColors.m21054a(this, C3162R.attr.colorSurface, C3162R.attr.colorOnSurface, getBackgroundOverlayColorAlpha()));
            if (this.f23605g == null) {
                return DrawableCompat.m39953i(gradientDrawable);
            }
            Drawable i = DrawableCompat.m39953i(gradientDrawable);
            DrawableCompat.m39966a(i, this.f23605g);
            return i;
        }

        public float getActionTextColorAlpha() {
            return this.f23604f;
        }

        public int getAnimationMode() {
            return this.f23602d;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f23603e;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            OnAttachStateChangeListener onAttachStateChangeListener = this.f23601c;
            if (onAttachStateChangeListener != null) {
                onAttachStateChangeListener.onViewAttachedToWindow(this);
            }
            ViewCompat.m39661P(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            OnAttachStateChangeListener onAttachStateChangeListener = this.f23601c;
            if (onAttachStateChangeListener != null) {
                onAttachStateChangeListener.onViewDetachedFromWindow(this);
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            OnLayoutChangeListener onLayoutChangeListener = this.f23600b;
            if (onLayoutChangeListener != null) {
                onLayoutChangeListener.mo19867a(this, i, i2, i3, i4);
            }
        }

        public void setAnimationMode(int i) {
            this.f23602d = i;
        }

        @Override // android.view.View
        public void setBackground(@Nullable Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(@Nullable Drawable drawable) {
            if (!(drawable == null || this.f23605g == null)) {
                drawable = DrawableCompat.m39953i(drawable.mutate());
                DrawableCompat.m39966a(drawable, this.f23605g);
                DrawableCompat.m39963a(drawable, this.f23606h);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
            this.f23605g = colorStateList;
            if (getBackground() != null) {
                Drawable i = DrawableCompat.m39953i(getBackground().mutate());
                DrawableCompat.m39966a(i, colorStateList);
                DrawableCompat.m39963a(i, this.f23606h);
                if (i != getBackground()) {
                    super.setBackgroundDrawable(i);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
            this.f23606h = mode;
            if (getBackground() != null) {
                Drawable i = DrawableCompat.m39953i(getBackground().mutate());
                DrawableCompat.m39963a(i, mode);
                if (i != getBackground()) {
                    super.setBackgroundDrawable(i);
                }
            }
        }

        public void setOnAttachStateChangeListener(OnAttachStateChangeListener onAttachStateChangeListener) {
            this.f23601c = onAttachStateChangeListener;
        }

        @Override // android.view.View
        public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f23599a);
            super.setOnClickListener(onClickListener);
        }

        public void setOnLayoutChangeListener(OnLayoutChangeListener onLayoutChangeListener) {
            this.f23600b = onLayoutChangeListener;
        }

        public SnackbarBaseLayout(@NonNull Context context, AttributeSet attributeSet) {
            super(MaterialThemeOverlay.m19522b(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C3162R.styleable.SnackbarLayout);
            if (obtainStyledAttributes.hasValue(C3162R.styleable.SnackbarLayout_elevation)) {
                ViewCompat.m39654a(this, obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.SnackbarLayout_elevation, 0));
            }
            this.f23602d = obtainStyledAttributes.getInt(C3162R.styleable.SnackbarLayout_animationMode, 0);
            this.f23603e = obtainStyledAttributes.getFloat(C3162R.styleable.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(MaterialResources.m20256a(context2, obtainStyledAttributes, C3162R.styleable.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(ViewUtils.m20482a(obtainStyledAttributes.getInt(C3162R.styleable.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.f23604f = obtainStyledAttributes.getFloat(C3162R.styleable.SnackbarLayout_actionTextColorAlpha, 1.0f);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f23599a);
            setFocusable(true);
            if (getBackground() == null) {
                ViewCompat.m39644a(this, m19866a());
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f23569b = i >= 16 && i <= 19;
        f23570c = new int[]{C3162R.attr.snackbarStyle};
        f23571d = BaseTransientBottomBar.class.getSimpleName();
        f23568a = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                int i2 = message.what;
                if (i2 == 0) {
                    ((BaseTransientBottomBar) message.obj).m19883s();
                    return true;
                } else if (i2 != 1) {
                    return false;
                } else {
                    ((BaseTransientBottomBar) message.obj).m19912c(message.arg1);
                    return true;
                }
            }
        });
    }

    public BaseTransientBottomBar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull View view, @NonNull com.google.android.material.snackbar.ContentViewCallback contentViewCallback) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        } else if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        } else if (contentViewCallback != null) {
            this.f23572e = viewGroup;
            this.f23575h = contentViewCallback;
            this.f23573f = context;
            ThemeEnforcement.m20504a(context);
            this.f23574g = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(m19895i(), this.f23572e, false);
            if (view instanceof SnackbarContentLayout) {
                ((SnackbarContentLayout) view).m19852a(this.f23574g.getActionTextColorAlpha());
            }
            this.f23574g.addView(view);
            ViewGroup.LayoutParams layoutParams = this.f23574g.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.f23582o = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
            ViewCompat.m39604g(this.f23574g, 1);
            ViewCompat.m39602h(this.f23574g, 1);
            ViewCompat.m39620b((View) this.f23574g, true);
            ViewCompat.m39640a(this.f23574g, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.4
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                @NonNull
                /* renamed from: a */
                public WindowInsetsCompat mo19878a(View view2, @NonNull WindowInsetsCompat windowInsetsCompat) {
                    BaseTransientBottomBar.this.f23583p = windowInsetsCompat.m39484g();
                    BaseTransientBottomBar.this.f23584q = windowInsetsCompat.m39483h();
                    BaseTransientBottomBar.this.f23585r = windowInsetsCompat.m39482i();
                    BaseTransientBottomBar.this.m19879w();
                    return windowInsetsCompat;
                }
            });
            ViewCompat.m39642a(this.f23574g, new AccessibilityDelegateCompat() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.5
                @Override // androidx.core.view.AccessibilityDelegateCompat
                /* renamed from: a */
                public void mo19505a(View view2, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    super.mo19505a(view2, accessibilityNodeInfoCompat);
                    accessibilityNodeInfoCompat.m39432a(SKWinNTUtils.MEM_TOP_DOWN);
                    accessibilityNodeInfoCompat.m39385f(true);
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                /* renamed from: a */
                public boolean mo19877a(View view2, int i, Bundle bundle) {
                    if (i != 1048576) {
                        return super.mo19877a(view2, i, bundle);
                    }
                    BaseTransientBottomBar.this.mo19859e();
                    return true;
                }
            });
            this.f23590w = (AccessibilityManager) context.getSystemService("accessibility");
        } else {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
    }

    /* renamed from: l */
    public boolean m19889l() {
        TypedArray obtainStyledAttributes = this.f23573f.obtainStyledAttributes(f23570c);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    /* renamed from: m */
    public boolean m19888m() {
        return SnackbarManager.m19847a().m19845a(this.f23591x);
    }

    /* renamed from: n */
    public final boolean m19887n() {
        ViewGroup.LayoutParams layoutParams = this.f23574g.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.LayoutParams) && (((CoordinatorLayout.LayoutParams) layoutParams).m40371d() instanceof SwipeDismissBehavior);
    }

    /* renamed from: o */
    public void m19886o() {
        SnackbarManager.m19847a().m19836e(this.f23591x);
        List<BaseCallback<B>> list = this.f23588u;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f23588u.get(size).mo19854a(this);
            }
        }
    }

    /* renamed from: p */
    public boolean m19885p() {
        AccessibilityManager accessibilityManager = this.f23590w;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* renamed from: q */
    public final boolean m19884q() {
        return this.f23586s > 0 && !this.f23577j && m19887n();
    }

    /* renamed from: r */
    public void mo19857r() {
        SnackbarManager.m19847a().m19846a(mo19858f(), this.f23591x);
    }

    /* renamed from: s */
    public final void m19883s() {
        this.f23574g.setOnAttachStateChangeListener(new OnAttachStateChangeListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.7
            @Override // com.google.android.material.snackbar.BaseTransientBottomBar.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                WindowInsets rootWindowInsets;
                if (Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = BaseTransientBottomBar.this.f23574g.getRootWindowInsets()) != null) {
                    BaseTransientBottomBar.this.f23586s = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
                    BaseTransientBottomBar.this.m19879w();
                }
            }

            @Override // com.google.android.material.snackbar.BaseTransientBottomBar.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (BaseTransientBottomBar.this.m19888m()) {
                    BaseTransientBottomBar.f23568a.post(new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseTransientBottomBar.this.m19908d(3);
                        }
                    });
                }
            }
        });
        if (this.f23574g.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f23574g.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                m19922a((CoordinatorLayout.LayoutParams) layoutParams);
            }
            this.f23587t = m19909d();
            m19879w();
            this.f23574g.setVisibility(4);
            this.f23572e.addView(this.f23574g);
        }
        if (ViewCompat.m39666K(this.f23574g)) {
            m19882t();
        } else {
            this.f23574g.setOnLayoutChangeListener(new OnLayoutChangeListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.8
                @Override // com.google.android.material.snackbar.BaseTransientBottomBar.OnLayoutChangeListener
                /* renamed from: a */
                public void mo19867a(View view, int i, int i2, int i3, int i4) {
                    BaseTransientBottomBar.this.f23574g.setOnLayoutChangeListener(null);
                    BaseTransientBottomBar.this.m19882t();
                }
            });
        }
    }

    /* renamed from: t */
    public final void m19882t() {
        if (m19885p()) {
            m19913c();
            return;
        }
        if (this.f23574g.getParent() != null) {
            this.f23574g.setVisibility(0);
        }
        m19886o();
    }

    /* renamed from: u */
    public final void m19881u() {
        ValueAnimator a = m19919a(0.0f, 1.0f);
        ValueAnimator b = m19914b(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(a, b);
        animatorSet.setDuration(150L);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.11
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m19886o();
            }
        });
        animatorSet.start();
    }

    /* renamed from: v */
    public final void m19880v() {
        final int j = m19893j();
        if (f23569b) {
            ViewCompat.m39609e(this.f23574g, j);
        } else {
            this.f23574g.setTranslationY(j);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(j, 0);
        valueAnimator.setInterpolator(AnimationUtils.f22133b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.15
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m19886o();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.f23575h.mo19851a(70, 180);
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.16

            /* renamed from: a */
            public int f23593a;

            {
                this.f23593a = j;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator2) {
                int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f23569b) {
                    ViewCompat.m39609e(BaseTransientBottomBar.this.f23574g, intValue - this.f23593a);
                } else {
                    BaseTransientBottomBar.this.f23574g.setTranslationY(intValue);
                }
                this.f23593a = intValue;
            }
        });
        valueAnimator.start();
    }

    /* renamed from: w */
    public final void m19879w() {
        ViewGroup.LayoutParams layoutParams = this.f23574g.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || this.f23582o == null) {
            Log.w(f23571d, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        int i = this.f23578k != null ? this.f23587t : this.f23583p;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = this.f23582o;
        marginLayoutParams.bottomMargin = rect.bottom + i;
        marginLayoutParams.leftMargin = rect.left + this.f23584q;
        marginLayoutParams.rightMargin = rect.right + this.f23585r;
        this.f23574g.requestLayout();
        if (Build.VERSION.SDK_INT >= 29 && m19884q()) {
            this.f23574g.removeCallbacks(this.f23581n);
            this.f23574g.post(this.f23581n);
        }
    }

    /* renamed from: f */
    public int mo19858f() {
        return this.f23576i;
    }

    @NonNull
    /* renamed from: g */
    public SwipeDismissBehavior<? extends View> m19900g() {
        return new Behavior();
    }

    /* renamed from: h */
    public final int m19897h() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.f23573f.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    @LayoutRes
    /* renamed from: i */
    public int m19895i() {
        return m19889l() ? C3162R.C3168layout.mtrl_layout_snackbar : C3162R.C3168layout.design_layout_snackbar;
    }

    /* renamed from: j */
    public final int m19893j() {
        int height = this.f23574g.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f23574g.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* renamed from: k */
    public final int m19891k() {
        int[] iArr = new int[2];
        this.f23574g.getLocationOnScreen(iArr);
        return iArr[1] + this.f23574g.getHeight();
    }

    /* renamed from: c */
    public void m19913c() {
        this.f23574g.post(new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.10
            @Override // java.lang.Runnable
            public void run() {
                SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f23574g;
                if (snackbarBaseLayout != null) {
                    if (snackbarBaseLayout.getParent() != null) {
                        BaseTransientBottomBar.this.f23574g.setVisibility(0);
                    }
                    if (BaseTransientBottomBar.this.f23574g.getAnimationMode() == 1) {
                        BaseTransientBottomBar.this.m19881u();
                    } else {
                        BaseTransientBottomBar.this.m19880v();
                    }
                }
            }
        });
    }

    /* renamed from: d */
    public final int m19909d() {
        View view = this.f23578k;
        if (view == null) {
            return 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[1];
        int[] iArr2 = new int[2];
        this.f23572e.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f23572e.getHeight()) - i;
    }

    @NonNull
    /* renamed from: e */
    public B m19905e(int i) {
        this.f23576i = i;
        return this;
    }

    /* renamed from: f */
    public final void m19902f(final int i) {
        ValueAnimator a = m19919a(1.0f, 0.0f);
        a.setDuration(75L);
        a.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.12
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m19908d(i);
            }
        });
        a.start();
    }

    /* renamed from: g */
    public final void m19899g(final int i) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m19893j());
        valueAnimator.setInterpolator(AnimationUtils.f22133b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.17
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m19908d(i);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.f23575h.mo19848b(0, 180);
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.18

            /* renamed from: a */
            public int f23596a = 0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator2) {
                int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f23569b) {
                    ViewCompat.m39609e(BaseTransientBottomBar.this.f23574g, intValue - this.f23596a);
                } else {
                    BaseTransientBottomBar.this.f23574g.setTranslationY(intValue);
                }
                this.f23596a = intValue;
            }
        });
        valueAnimator.start();
    }

    /* renamed from: a */
    public final void m19922a(CoordinatorLayout.LayoutParams layoutParams) {
        SwipeDismissBehavior<? extends View> swipeDismissBehavior = this.f23589v;
        if (swipeDismissBehavior == null) {
            swipeDismissBehavior = m19900g();
        }
        if (swipeDismissBehavior instanceof Behavior) {
            ((Behavior) swipeDismissBehavior).m19871a((BaseTransientBottomBar<?>) this);
        }
        swipeDismissBehavior.m21603a(new SwipeDismissBehavior.OnDismissListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.9
            @Override // com.google.android.material.behavior.SwipeDismissBehavior.OnDismissListener
            /* renamed from: a */
            public void mo19875a(@NonNull View view) {
                if (view.getParent() != null) {
                    view.setVisibility(8);
                }
                BaseTransientBottomBar.this.m19917b(0);
            }

            @Override // com.google.android.material.behavior.SwipeDismissBehavior.OnDismissListener
            /* renamed from: a */
            public void mo19876a(int i) {
                if (i == 0) {
                    SnackbarManager.m19847a().m19834g(BaseTransientBottomBar.this.f23591x);
                } else if (i == 1 || i == 2) {
                    SnackbarManager.m19847a().m19835f(BaseTransientBottomBar.this.f23591x);
                }
            }
        });
        layoutParams.m40380a(swipeDismissBehavior);
        if (this.f23578k == null) {
            layoutParams.f2944g = 80;
        }
    }

    /* renamed from: b */
    public void m19917b(int i) {
        SnackbarManager.m19847a().m19844a(this.f23591x, i);
    }

    /* renamed from: c */
    public final void m19912c(int i) {
        if (!m19885p() || this.f23574g.getVisibility() != 0) {
            m19908d(i);
        } else {
            m19923a(i);
        }
    }

    /* renamed from: e */
    public void mo19859e() {
        m19917b(3);
    }

    /* renamed from: b */
    public final ValueAnimator m19914b(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(AnimationUtils.f22135d);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.14
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BaseTransientBottomBar.this.f23574g.setScaleX(floatValue);
                BaseTransientBottomBar.this.f23574g.setScaleY(floatValue);
            }
        });
        return ofFloat;
    }

    /* renamed from: d */
    public void m19908d(int i) {
        SnackbarManager.m19847a().m19837d(this.f23591x);
        List<BaseCallback<B>> list = this.f23588u;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f23588u.get(size).mo19853a(this, i);
            }
        }
        ViewParent parent = this.f23574g.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f23574g);
        }
    }

    /* renamed from: a */
    public final void m19923a(int i) {
        if (this.f23574g.getAnimationMode() == 1) {
            m19902f(i);
        } else {
            m19899g(i);
        }
    }

    /* renamed from: a */
    public final ValueAnimator m19919a(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(AnimationUtils.f22132a);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.13
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                BaseTransientBottomBar.this.f23574g.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        return ofFloat;
    }
}
