package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.p031a.AccessibilityManagerCompat;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import com.google.android.material.C3846R;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p202a.C3850a;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.C3971b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a */
    public static final int f22521a = -2;

    /* renamed from: b */
    public static final int f22522b = -1;

    /* renamed from: c */
    public static final int f22523c = 0;

    /* renamed from: d */
    static final int f22524d = 250;

    /* renamed from: e */
    static final int f22525e = 180;

    /* renamed from: f */
    static final Handler f22526f;

    /* renamed from: g */
    static final int f22527g = 0;

    /* renamed from: h */
    static final int f22528h = 1;

    /* renamed from: k */
    private static final boolean f22529k;

    /* renamed from: l */
    private static final int[] f22530l;

    /* renamed from: i */
    protected final SnackbarBaseLayout f22531i;

    /* renamed from: j */
    final C3971b.AbstractC3973a f22532j = new C3971b.AbstractC3973a() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.6
        @Override // com.google.android.material.snackbar.C3971b.AbstractC3973a
        /* renamed from: a */
        public void mo14537a() {
            BaseTransientBottomBar.f22526f.sendMessage(BaseTransientBottomBar.f22526f.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.C3971b.AbstractC3973a
        /* renamed from: a */
        public void mo14536a(int i) {
            BaseTransientBottomBar.f22526f.sendMessage(BaseTransientBottomBar.f22526f.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }
    };

    /* renamed from: m */
    private final ViewGroup f22533m;

    /* renamed from: n */
    private final Context f22534n;

    /* renamed from: o */
    private final ContentViewCallback f22535o;

    /* renamed from: p */
    private int f22536p;

    /* renamed from: q */
    private List<BaseCallback<B>> f22537q;

    /* renamed from: r */
    private Behavior f22538r;

    /* renamed from: s */
    private final AccessibilityManager f22539s;

    /* loaded from: classes.dex */
    public static abstract class BaseCallback<B> {

        /* renamed from: a */
        public static final int f22555a = 0;

        /* renamed from: b */
        public static final int f22556b = 1;

        /* renamed from: c */
        public static final int f22557c = 2;

        /* renamed from: d */
        public static final int f22558d = 3;

        /* renamed from: e */
        public static final int f22559e = 4;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* loaded from: classes.dex */
        public @interface DismissEvent {
        }

        /* renamed from: a */
        public void mo14558a(B b) {
        }

        /* renamed from: a */
        public void mo14557a(B b, int i) {
        }
    }

    @IntRange(from = 1)
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Duration {
    }

    @Deprecated
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    /* loaded from: classes.dex */
    public interface AbstractC3966b extends ContentViewCallback {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    /* loaded from: classes.dex */
    public interface AbstractC3967c {
        /* renamed from: a */
        void mo14578a(View view);

        /* renamed from: b */
        void mo14577b(View view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    /* loaded from: classes.dex */
    public interface AbstractC3968d {
        /* renamed from: a */
        void mo14576a(View view, int i, int i2, int i3, int i4);
    }

    static {
        f22529k = Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT <= 19;
        f22530l = new int[]{C3846R.attr.snackbarStyle};
        f22526f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                switch (message.what) {
                    case 0:
                        ((BaseTransientBottomBar) message.obj).m14595l();
                        return true;
                    case 1:
                        ((BaseTransientBottomBar) message.obj).m14603c(message.arg1);
                        return true;
                    default:
                        return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseTransientBottomBar(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull ContentViewCallback aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        } else if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        } else if (aVar != null) {
            this.f22533m = viewGroup;
            this.f22535o = aVar;
            this.f22534n = viewGroup.getContext();
            ThemeEnforcement.m14637a(this.f22534n);
            this.f22531i = (SnackbarBaseLayout) LayoutInflater.from(this.f22534n).inflate(m14611a(), this.f22533m, false);
            this.f22531i.addView(view);
            ViewCompat.m35207j((View) this.f22531i, 1);
            ViewCompat.m35228e((View) this.f22531i, 1);
            ViewCompat.m35242b((View) this.f22531i, true);
            ViewCompat.m35289a(this.f22531i, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.4
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat amVar) {
                    view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), amVar.m34783d());
                    return amVar;
                }
            });
            ViewCompat.m35291a(this.f22531i, new AccessibilityDelegateCompat() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.5
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat dVar) {
                    super.onInitializeAccessibilityNodeInfo(view2, dVar);
                    dVar.m35051d(1048576);
                    dVar.m34991q(true);
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public boolean performAccessibilityAction(View view2, int i, Bundle bundle) {
                    if (i != 1048576) {
                        return super.performAccessibilityAction(view2, i, bundle);
                    }
                    BaseTransientBottomBar.this.mo14562h();
                    return true;
                }
            });
            this.f22539s = (AccessibilityManager) this.f22534n.getSystemService("accessibility");
        } else {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
    }

    @LayoutRes
    /* renamed from: a */
    protected int m14611a() {
        return m14606b() ? C3846R.C3849layout.mtrl_layout_snackbar : C3846R.C3849layout.design_layout_snackbar;
    }

    /* renamed from: b */
    protected boolean m14606b() {
        TypedArray obtainStyledAttributes = this.f22534n.obtainStyledAttributes(f22530l);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    @NonNull
    /* renamed from: a */
    public B m14610a(int i) {
        this.f22536p = i;
        return this;
    }

    /* renamed from: c */
    public int mo14566c() {
        return this.f22536p;
    }

    /* renamed from: a */
    public B m14608a(Behavior behavior) {
        this.f22538r = behavior;
        return this;
    }

    /* renamed from: d */
    public Behavior m14602d() {
        return this.f22538r;
    }

    @NonNull
    /* renamed from: e */
    public Context m14600e() {
        return this.f22534n;
    }

    @NonNull
    /* renamed from: f */
    public View m14598f() {
        return this.f22531i;
    }

    /* renamed from: g */
    public void mo14563g() {
        C3971b.m14552a().m14551a(mo14566c(), this.f22532j);
    }

    /* renamed from: h */
    public void mo14562h() {
        m14605b(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m14605b(int i) {
        C3971b.m14552a().m14549a(this.f22532j, i);
    }

    @NonNull
    /* renamed from: a */
    public B m14609a(@NonNull BaseCallback<B> baseCallback) {
        if (baseCallback == null) {
            return this;
        }
        if (this.f22537q == null) {
            this.f22537q = new ArrayList();
        }
        this.f22537q.add(baseCallback);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public B m14604b(@NonNull BaseCallback<B> baseCallback) {
        List<BaseCallback<B>> list;
        if (baseCallback == null || (list = this.f22537q) == null) {
            return this;
        }
        list.remove(baseCallback);
        return this;
    }

    /* renamed from: i */
    public boolean mo14561i() {
        return C3971b.m14552a().m14541e(this.f22532j);
    }

    /* renamed from: j */
    public boolean m14597j() {
        return C3971b.m14552a().m14540f(this.f22532j);
    }

    /* renamed from: k */
    protected SwipeDismissBehavior<? extends View> m14596k() {
        return new Behavior();
    }

    /* renamed from: l */
    final void m14595l() {
        if (this.f22531i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f22531i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0324c) {
                CoordinatorLayout.C0324c cVar = (CoordinatorLayout.C0324c) layoutParams;
                SwipeDismissBehavior<? extends View> swipeDismissBehavior = this.f22538r;
                if (swipeDismissBehavior == null) {
                    swipeDismissBehavior = m14596k();
                }
                if (swipeDismissBehavior instanceof Behavior) {
                    ((Behavior) swipeDismissBehavior).m14585a((BaseTransientBottomBar<?>) this);
                }
                swipeDismissBehavior.m15373a(new SwipeDismissBehavior.AbstractC3864a() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.7
                    @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC3864a
                    /* renamed from: a */
                    public void mo14588a(View view) {
                        view.setVisibility(8);
                        BaseTransientBottomBar.this.m14605b(0);
                    }

                    @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC3864a
                    /* renamed from: a */
                    public void mo14589a(int i) {
                        switch (i) {
                            case 0:
                                C3971b.m14552a().m14542d(BaseTransientBottomBar.this.f22532j);
                                return;
                            case 1:
                            case 2:
                                C3971b.m14552a().m14543c(BaseTransientBottomBar.this.f22532j);
                                return;
                            default:
                                return;
                        }
                    }
                });
                cVar.m36542a(swipeDismissBehavior);
                cVar.f2709g = 80;
            }
            this.f22533m.addView(this.f22531i);
        }
        this.f22531i.setOnAttachStateChangeListener(new AbstractC3967c() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.8
            @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC3967c
            /* renamed from: a */
            public void mo14578a(View view) {
            }

            @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC3967c
            /* renamed from: b */
            public void mo14577b(View view) {
                if (BaseTransientBottomBar.this.m14597j()) {
                    BaseTransientBottomBar.f22526f.post(new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseTransientBottomBar.this.m14601d(3);
                        }
                    });
                }
            }
        });
        if (!ViewCompat.m35274ae(this.f22531i)) {
            this.f22531i.setOnLayoutChangeListener(new AbstractC3968d() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.9
                @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC3968d
                /* renamed from: a */
                public void mo14576a(View view, int i, int i2, int i3, int i4) {
                    BaseTransientBottomBar.this.f22531i.setOnLayoutChangeListener(null);
                    if (BaseTransientBottomBar.this.m14592o()) {
                        BaseTransientBottomBar.this.m14594m();
                    } else {
                        BaseTransientBottomBar.this.m14593n();
                    }
                }
            });
        } else if (m14592o()) {
            m14594m();
        } else {
            m14593n();
        }
    }

    /* renamed from: m */
    void m14594m() {
        final int q = m14590q();
        if (f22529k) {
            ViewCompat.m35195n((View) this.f22531i, q);
        } else {
            this.f22531i.setTranslationY(q);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(q, 0);
        valueAnimator.setInterpolator(C3850a.f21678b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.10
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.f22535o.mo14554a(70, 180);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m14593n();
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.11

            /* renamed from: c */
            private int f22543c;

            {
                this.f22543c = q;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f22529k) {
                    ViewCompat.m35195n((View) BaseTransientBottomBar.this.f22531i, intValue - this.f22543c);
                } else {
                    BaseTransientBottomBar.this.f22531i.setTranslationY(intValue);
                }
                this.f22543c = intValue;
            }
        });
        valueAnimator.start();
    }

    /* renamed from: e */
    private void m14599e(final int i) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m14590q());
        valueAnimator.setInterpolator(C3850a.f21678b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.f22535o.mo14553b(0, 180);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m14601d(i);
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.3

            /* renamed from: b */
            private int f22547b = 0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f22529k) {
                    ViewCompat.m35195n((View) BaseTransientBottomBar.this.f22531i, intValue - this.f22547b);
                } else {
                    BaseTransientBottomBar.this.f22531i.setTranslationY(intValue);
                }
                this.f22547b = intValue;
            }
        });
        valueAnimator.start();
    }

    /* renamed from: q */
    private int m14590q() {
        int height = this.f22531i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f22531i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* renamed from: c */
    final void m14603c(int i) {
        if (!m14592o() || this.f22531i.getVisibility() != 0) {
            m14601d(i);
        } else {
            m14599e(i);
        }
    }

    /* renamed from: n */
    void m14593n() {
        C3971b.m14552a().m14545b(this.f22532j);
        List<BaseCallback<B>> list = this.f22537q;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f22537q.get(size).mo14558a(this);
            }
        }
    }

    /* renamed from: d */
    void m14601d(int i) {
        C3971b.m14552a().m14550a(this.f22532j);
        List<BaseCallback<B>> list = this.f22537q;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f22537q.get(size).mo14557a(this, i);
            }
        }
        ViewParent parent = this.f22531i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f22531i);
        }
    }

    /* renamed from: o */
    boolean m14592o() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.f22539s.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class SnackbarBaseLayout extends FrameLayout {

        /* renamed from: a */
        private final AccessibilityManager f22561a;

        /* renamed from: b */
        private final AccessibilityManagerCompat.AbstractC0472d f22562b;

        /* renamed from: c */
        private AbstractC3968d f22563c;

        /* renamed from: d */
        private AbstractC3967c f22564d;

        /* JADX INFO: Access modifiers changed from: protected */
        public SnackbarBaseLayout(Context context) {
            this(context, null);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3846R.styleable.SnackbarLayout);
            if (obtainStyledAttributes.hasValue(C3846R.styleable.SnackbarLayout_elevation)) {
                ViewCompat.m35199m(this, obtainStyledAttributes.getDimensionPixelSize(C3846R.styleable.SnackbarLayout_elevation, 0));
            }
            obtainStyledAttributes.recycle();
            this.f22561a = (AccessibilityManager) context.getSystemService("accessibility");
            this.f22562b = new AccessibilityManagerCompat.AbstractC0472d() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout.1
                @Override // androidx.core.view.p031a.AccessibilityManagerCompat.AbstractC0472d
                /* renamed from: a */
                public void mo14582a(boolean z) {
                    SnackbarBaseLayout.this.setClickableOrFocusableBasedOnAccessibility(z);
                }
            };
            AccessibilityManagerCompat.m35130a(this.f22561a, this.f22562b);
            setClickableOrFocusableBasedOnAccessibility(this.f22561a.isTouchExplorationEnabled());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClickableOrFocusableBasedOnAccessibility(boolean z) {
            setClickable(!z);
            setFocusable(z);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            AbstractC3968d dVar = this.f22563c;
            if (dVar != null) {
                dVar.mo14576a(this, i, i2, i3, i4);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC3967c cVar = this.f22564d;
            if (cVar != null) {
                cVar.mo14578a(this);
            }
            ViewCompat.m35330T(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            AbstractC3967c cVar = this.f22564d;
            if (cVar != null) {
                cVar.mo14577b(this);
            }
            AccessibilityManagerCompat.m35127b(this.f22561a, this.f22562b);
        }

        void setOnLayoutChangeListener(AbstractC3968d dVar) {
            this.f22563c = dVar;
        }

        void setOnAttachStateChangeListener(AbstractC3967c cVar) {
            this.f22564d = cVar;
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: a */
        private final C3965a f22560a = new C3965a(this);

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14585a(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f22560a.m14579a(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: b */
        public boolean mo14584b(View view) {
            return this.f22560a.m14581a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo14587a(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f22560a.m14580a(coordinatorLayout, view, motionEvent);
            return super.mo14587a(coordinatorLayout, (CoordinatorLayout) view, motionEvent);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    /* loaded from: classes.dex */
    public static class C3965a {

        /* renamed from: a */
        private C3971b.AbstractC3973a f22566a;

        public C3965a(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.m15371b(0.1f);
            swipeDismissBehavior.m15369c(0.6f);
            swipeDismissBehavior.m15376a(0);
        }

        /* renamed from: a */
        public void m14579a(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f22566a = baseTransientBottomBar.f22532j;
        }

        /* renamed from: a */
        public boolean m14581a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        /* renamed from: a */
        public void m14580a(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 3) {
                switch (actionMasked) {
                    case 0:
                        if (coordinatorLayout.m36597a(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                            C3971b.m14552a().m14543c(this.f22566a);
                            return;
                        }
                        return;
                    case 1:
                        break;
                    default:
                        return;
                }
            }
            C3971b.m14552a().m14542d(this.f22566a);
        }
    }
}
