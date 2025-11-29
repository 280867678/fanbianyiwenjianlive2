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
import androidx.core.view.p034a.AccessibilityManagerCompat;
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import com.google.android.material.C4209R;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p222a.C4213a;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.C4334b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a */
    public static final int f24547a = -2;

    /* renamed from: b */
    public static final int f24548b = -1;

    /* renamed from: c */
    public static final int f24549c = 0;

    /* renamed from: d */
    static final int f24550d = 250;

    /* renamed from: e */
    static final int f24551e = 180;

    /* renamed from: f */
    static final Handler f24552f;

    /* renamed from: g */
    static final int f24553g = 0;

    /* renamed from: h */
    static final int f24554h = 1;

    /* renamed from: k */
    private static final boolean f24555k;

    /* renamed from: l */
    private static final int[] f24556l;

    /* renamed from: i */
    protected final SnackbarBaseLayout f24557i;

    /* renamed from: j */
    final C4334b.AbstractC4336a f24558j = new C4334b.AbstractC4336a() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.6
        @Override // com.google.android.material.snackbar.C4334b.AbstractC4336a
        /* renamed from: a */
        public void mo17122a() {
            BaseTransientBottomBar.f24552f.sendMessage(BaseTransientBottomBar.f24552f.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.C4334b.AbstractC4336a
        /* renamed from: a */
        public void mo17121a(int i) {
            BaseTransientBottomBar.f24552f.sendMessage(BaseTransientBottomBar.f24552f.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }
    };

    /* renamed from: m */
    private final ViewGroup f24559m;

    /* renamed from: n */
    private final Context f24560n;

    /* renamed from: o */
    private final ContentViewCallback f24561o;

    /* renamed from: p */
    private int f24562p;

    /* renamed from: q */
    private List<BaseCallback<B>> f24563q;

    /* renamed from: r */
    private Behavior f24564r;

    /* renamed from: s */
    private final AccessibilityManager f24565s;

    /* loaded from: classes.dex */
    public static abstract class BaseCallback<B> {

        /* renamed from: a */
        public static final int f24581a = 0;

        /* renamed from: b */
        public static final int f24582b = 1;

        /* renamed from: c */
        public static final int f24583c = 2;

        /* renamed from: d */
        public static final int f24584d = 3;

        /* renamed from: e */
        public static final int f24585e = 4;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* loaded from: classes.dex */
        public @interface DismissEvent {
        }

        /* renamed from: a */
        public void mo17143a(B b) {
        }

        /* renamed from: a */
        public void mo17142a(B b, int i) {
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
    public interface AbstractC4329b extends ContentViewCallback {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    /* loaded from: classes.dex */
    public interface AbstractC4330c {
        /* renamed from: a */
        void mo17163a(View view);

        /* renamed from: b */
        void mo17162b(View view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    /* loaded from: classes.dex */
    public interface AbstractC4331d {
        /* renamed from: a */
        void mo17161a(View view, int i, int i2, int i3, int i4);
    }

    static {
        f24555k = Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT <= 19;
        f24556l = new int[]{C4209R.attr.snackbarStyle};
        f24552f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                switch (message.what) {
                    case 0:
                        ((BaseTransientBottomBar) message.obj).m17180l();
                        return true;
                    case 1:
                        ((BaseTransientBottomBar) message.obj).m17188c(message.arg1);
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
            this.f24559m = viewGroup;
            this.f24561o = aVar;
            this.f24560n = viewGroup.getContext();
            ThemeEnforcement.m17222a(this.f24560n);
            this.f24557i = (SnackbarBaseLayout) LayoutInflater.from(this.f24560n).inflate(m17196a(), this.f24559m, false);
            this.f24557i.addView(view);
            ViewCompat.m38969j((View) this.f24557i, 1);
            ViewCompat.m38990e((View) this.f24557i, 1);
            ViewCompat.m39004b((View) this.f24557i, true);
            ViewCompat.m39054a(this.f24557i, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.4
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat anVar) {
                    view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), anVar.m38533d());
                    return anVar;
                }
            });
            ViewCompat.m39058a(this.f24557i, new AccessibilityDelegateCompat() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.5
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat dVar) {
                    super.onInitializeAccessibilityNodeInfo(view2, dVar);
                    dVar.m38808d(1048576);
                    dVar.m38749q(true);
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public boolean performAccessibilityAction(View view2, int i, Bundle bundle) {
                    if (i != 1048576) {
                        return super.performAccessibilityAction(view2, i, bundle);
                    }
                    BaseTransientBottomBar.this.mo17147h();
                    return true;
                }
            });
            this.f24565s = (AccessibilityManager) this.f24560n.getSystemService("accessibility");
        } else {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
    }

    @LayoutRes
    /* renamed from: a */
    protected int m17196a() {
        return m17191b() ? C4209R.C4212layout.mtrl_layout_snackbar : C4209R.C4212layout.design_layout_snackbar;
    }

    /* renamed from: b */
    protected boolean m17191b() {
        TypedArray obtainStyledAttributes = this.f24560n.obtainStyledAttributes(f24556l);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    @NonNull
    /* renamed from: a */
    public B m17195a(int i) {
        this.f24562p = i;
        return this;
    }

    /* renamed from: c */
    public int mo17151c() {
        return this.f24562p;
    }

    /* renamed from: a */
    public B m17193a(Behavior behavior) {
        this.f24564r = behavior;
        return this;
    }

    /* renamed from: d */
    public Behavior m17187d() {
        return this.f24564r;
    }

    @NonNull
    /* renamed from: e */
    public Context m17185e() {
        return this.f24560n;
    }

    @NonNull
    /* renamed from: f */
    public View m17183f() {
        return this.f24557i;
    }

    /* renamed from: g */
    public void mo17148g() {
        C4334b.m17137a().m17136a(mo17151c(), this.f24558j);
    }

    /* renamed from: h */
    public void mo17147h() {
        m17190b(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m17190b(int i) {
        C4334b.m17137a().m17134a(this.f24558j, i);
    }

    @NonNull
    /* renamed from: a */
    public B m17194a(@NonNull BaseCallback<B> baseCallback) {
        if (baseCallback == null) {
            return this;
        }
        if (this.f24563q == null) {
            this.f24563q = new ArrayList();
        }
        this.f24563q.add(baseCallback);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public B m17189b(@NonNull BaseCallback<B> baseCallback) {
        List<BaseCallback<B>> list;
        if (baseCallback == null || (list = this.f24563q) == null) {
            return this;
        }
        list.remove(baseCallback);
        return this;
    }

    /* renamed from: i */
    public boolean mo17146i() {
        return C4334b.m17137a().m17126e(this.f24558j);
    }

    /* renamed from: j */
    public boolean m17182j() {
        return C4334b.m17137a().m17125f(this.f24558j);
    }

    /* renamed from: k */
    protected SwipeDismissBehavior<? extends View> m17181k() {
        return new Behavior();
    }

    /* renamed from: l */
    final void m17180l() {
        if (this.f24557i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f24557i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0437c) {
                CoordinatorLayout.C0437c cVar = (CoordinatorLayout.C0437c) layoutParams;
                SwipeDismissBehavior<? extends View> swipeDismissBehavior = this.f24564r;
                if (swipeDismissBehavior == null) {
                    swipeDismissBehavior = m17181k();
                }
                if (swipeDismissBehavior instanceof Behavior) {
                    ((Behavior) swipeDismissBehavior).m17170a((BaseTransientBottomBar<?>) this);
                }
                swipeDismissBehavior.m17958a(new SwipeDismissBehavior.AbstractC4227a() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.7
                    @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC4227a
                    /* renamed from: a */
                    public void mo17173a(View view) {
                        view.setVisibility(8);
                        BaseTransientBottomBar.this.m17190b(0);
                    }

                    @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC4227a
                    /* renamed from: a */
                    public void mo17174a(int i) {
                        switch (i) {
                            case 0:
                                C4334b.m17137a().m17127d(BaseTransientBottomBar.this.f24558j);
                                return;
                            case 1:
                            case 2:
                                C4334b.m17137a().m17128c(BaseTransientBottomBar.this.f24558j);
                                return;
                            default:
                                return;
                        }
                    }
                });
                cVar.m40377a(swipeDismissBehavior);
                cVar.f4037g = 80;
            }
            this.f24559m.addView(this.f24557i);
        }
        this.f24557i.setOnAttachStateChangeListener(new AbstractC4330c() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.8
            @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC4330c
            /* renamed from: a */
            public void mo17163a(View view) {
            }

            @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC4330c
            /* renamed from: b */
            public void mo17162b(View view) {
                if (BaseTransientBottomBar.this.m17182j()) {
                    BaseTransientBottomBar.f24552f.post(new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseTransientBottomBar.this.m17186d(3);
                        }
                    });
                }
            }
        });
        if (!ViewCompat.m39035ag(this.f24557i)) {
            this.f24557i.setOnLayoutChangeListener(new AbstractC4331d() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.9
                @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC4331d
                /* renamed from: a */
                public void mo17161a(View view, int i, int i2, int i3, int i4) {
                    BaseTransientBottomBar.this.f24557i.setOnLayoutChangeListener(null);
                    if (BaseTransientBottomBar.this.m17177o()) {
                        BaseTransientBottomBar.this.m17179m();
                    } else {
                        BaseTransientBottomBar.this.m17178n();
                    }
                }
            });
        } else if (m17177o()) {
            m17179m();
        } else {
            m17178n();
        }
    }

    /* renamed from: m */
    void m17179m() {
        final int q = m17175q();
        if (f24555k) {
            ViewCompat.m38957n((View) this.f24557i, q);
        } else {
            this.f24557i.setTranslationY(q);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(q, 0);
        valueAnimator.setInterpolator(C4213a.f23704b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.10
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.f24561o.mo17139a(70, 180);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m17178n();
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.11

            /* renamed from: c */
            private int f24569c;

            {
                this.f24569c = q;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f24555k) {
                    ViewCompat.m38957n((View) BaseTransientBottomBar.this.f24557i, intValue - this.f24569c);
                } else {
                    BaseTransientBottomBar.this.f24557i.setTranslationY(intValue);
                }
                this.f24569c = intValue;
            }
        });
        valueAnimator.start();
    }

    /* renamed from: e */
    private void m17184e(final int i) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m17175q());
        valueAnimator.setInterpolator(C4213a.f23704b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.f24561o.mo17138b(0, 180);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m17186d(i);
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.3

            /* renamed from: b */
            private int f24573b = 0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f24555k) {
                    ViewCompat.m38957n((View) BaseTransientBottomBar.this.f24557i, intValue - this.f24573b);
                } else {
                    BaseTransientBottomBar.this.f24557i.setTranslationY(intValue);
                }
                this.f24573b = intValue;
            }
        });
        valueAnimator.start();
    }

    /* renamed from: q */
    private int m17175q() {
        int height = this.f24557i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f24557i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* renamed from: c */
    final void m17188c(int i) {
        if (!m17177o() || this.f24557i.getVisibility() != 0) {
            m17186d(i);
        } else {
            m17184e(i);
        }
    }

    /* renamed from: n */
    void m17178n() {
        C4334b.m17137a().m17130b(this.f24558j);
        List<BaseCallback<B>> list = this.f24563q;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f24563q.get(size).mo17143a(this);
            }
        }
    }

    /* renamed from: d */
    void m17186d(int i) {
        C4334b.m17137a().m17135a(this.f24558j);
        List<BaseCallback<B>> list = this.f24563q;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f24563q.get(size).mo17142a(this, i);
            }
        }
        ViewParent parent = this.f24557i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f24557i);
        }
    }

    /* renamed from: o */
    boolean m17177o() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.f24565s.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class SnackbarBaseLayout extends FrameLayout {

        /* renamed from: a */
        private final AccessibilityManager f24587a;

        /* renamed from: b */
        private final AccessibilityManagerCompat.AbstractC0595d f24588b;

        /* renamed from: c */
        private AbstractC4331d f24589c;

        /* renamed from: d */
        private AbstractC4330c f24590d;

        /* JADX INFO: Access modifiers changed from: protected */
        public SnackbarBaseLayout(Context context) {
            this(context, null);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4209R.styleable.SnackbarLayout);
            if (obtainStyledAttributes.hasValue(C4209R.styleable.SnackbarLayout_elevation)) {
                ViewCompat.m38961m(this, obtainStyledAttributes.getDimensionPixelSize(C4209R.styleable.SnackbarLayout_elevation, 0));
            }
            obtainStyledAttributes.recycle();
            this.f24587a = (AccessibilityManager) context.getSystemService("accessibility");
            this.f24588b = new AccessibilityManagerCompat.AbstractC0595d() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout.1
                @Override // androidx.core.view.p034a.AccessibilityManagerCompat.AbstractC0595d
                /* renamed from: a */
                public void mo17167a(boolean z) {
                    SnackbarBaseLayout.this.setClickableOrFocusableBasedOnAccessibility(z);
                }
            };
            AccessibilityManagerCompat.m38889a(this.f24587a, this.f24588b);
            setClickableOrFocusableBasedOnAccessibility(this.f24587a.isTouchExplorationEnabled());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClickableOrFocusableBasedOnAccessibility(boolean z) {
            setClickable(!z);
            setFocusable(z);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            AbstractC4331d dVar = this.f24589c;
            if (dVar != null) {
                dVar.mo17161a(this, i, i2, i3, i4);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC4330c cVar = this.f24590d;
            if (cVar != null) {
                cVar.mo17163a(this);
            }
            ViewCompat.m39098T(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            AbstractC4330c cVar = this.f24590d;
            if (cVar != null) {
                cVar.mo17162b(this);
            }
            AccessibilityManagerCompat.m38886b(this.f24587a, this.f24588b);
        }

        void setOnLayoutChangeListener(AbstractC4331d dVar) {
            this.f24589c = dVar;
        }

        void setOnAttachStateChangeListener(AbstractC4330c cVar) {
            this.f24590d = cVar;
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: a */
        private final C4328a f24586a = new C4328a(this);

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m17170a(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f24586a.m17164a(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: b */
        public boolean mo17169b(View view) {
            return this.f24586a.m17166a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo17172a(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f24586a.m17165a(coordinatorLayout, view, motionEvent);
            return super.mo17172a(coordinatorLayout, (CoordinatorLayout) view, motionEvent);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    /* loaded from: classes.dex */
    public static class C4328a {

        /* renamed from: a */
        private C4334b.AbstractC4336a f24592a;

        public C4328a(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.m17956b(0.1f);
            swipeDismissBehavior.m17954c(0.6f);
            swipeDismissBehavior.m17961a(0);
        }

        /* renamed from: a */
        public void m17164a(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f24592a = baseTransientBottomBar.f24558j;
        }

        /* renamed from: a */
        public boolean m17166a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        /* renamed from: a */
        public void m17165a(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 3) {
                switch (actionMasked) {
                    case 0:
                        if (coordinatorLayout.m40432a(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                            C4334b.m17137a().m17128c(this.f24592a);
                            return;
                        }
                        return;
                    case 1:
                        break;
                    default:
                        return;
                }
            }
            C4334b.m17137a().m17127d(this.f24592a);
        }
    }
}
