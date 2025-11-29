package android.support.design.widget;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.design.C0101a;
import android.support.design.p015a.AnimationUtils;
import android.support.design.p023h.ContentViewCallback;
import android.support.design.widget.BaseTransientBottomBar;
import android.support.design.widget.CoordinatorLayout;
import android.support.design.widget.SnackbarManager;
import android.support.design.widget.SwipeDismissBehavior;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.p034a.AccessibilityManagerCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a */
    static final Handler f1070a;

    /* renamed from: d */
    private static final boolean f1071d;

    /* renamed from: e */
    private static final int[] f1072e;

    /* renamed from: b */
    protected final C0161e f1073b;

    /* renamed from: c */
    final SnackbarManager.AbstractC0218a f1074c;

    /* renamed from: f */
    private final ViewGroup f1075f;

    /* renamed from: g */
    private final ContentViewCallback f1076g;

    /* renamed from: h */
    private List<AbstractC0157a<B>> f1077h;

    /* renamed from: i */
    private Behavior f1078i;

    /* renamed from: j */
    private final AccessibilityManager f1079j;

    /* renamed from: android.support.design.widget.BaseTransientBottomBar$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0157a<B> {
        /* renamed from: a */
        public void m25364a(B b) {
        }

        /* renamed from: a */
        public void m25363a(B b, int i) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: android.support.design.widget.BaseTransientBottomBar$c */
    /* loaded from: classes.dex */
    public interface AbstractC0159c {
        /* renamed from: a */
        void mo25359a(View view);

        /* renamed from: b */
        void mo25358b(View view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: android.support.design.widget.BaseTransientBottomBar$d */
    /* loaded from: classes.dex */
    public interface AbstractC0160d {
        /* renamed from: a */
        void mo25357a(View view, int i, int i2, int i3, int i4);
    }

    static {
        f1071d = Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT <= 19;
        f1072e = new int[]{C0101a.C0103b.snackbarStyle};
        f1070a = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: android.support.design.widget.BaseTransientBottomBar.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                switch (message.what) {
                    case 0:
                        ((BaseTransientBottomBar) message.obj).m25374c();
                        return true;
                    case 1:
                        ((BaseTransientBottomBar) message.obj).m25375b(message.arg1);
                        return true;
                    default:
                        return false;
                }
            }
        });
    }

    /* renamed from: a */
    protected void m25378a(int i) {
        SnackbarManager.m24965a().m24963a(this.f1074c, i);
    }

    /* renamed from: a */
    public boolean m25379a() {
        return SnackbarManager.m24965a().m24955e(this.f1074c);
    }

    /* renamed from: b */
    protected SwipeDismissBehavior<? extends View> m25376b() {
        return new Behavior();
    }

    /* renamed from: c */
    final void m25374c() {
        if (this.f1073b.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f1073b.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0179e) {
                CoordinatorLayout.C0179e eVar = (CoordinatorLayout.C0179e) layoutParams;
                SwipeDismissBehavior<? extends View> swipeDismissBehavior = this.f1078i;
                if (swipeDismissBehavior == null) {
                    swipeDismissBehavior = m25376b();
                }
                if (swipeDismissBehavior instanceof Behavior) {
                    ((Behavior) swipeDismissBehavior).m25365a((BaseTransientBottomBar<?>) this);
                }
                swipeDismissBehavior.m25189a(new SwipeDismissBehavior.AbstractC0188a() { // from class: android.support.design.widget.BaseTransientBottomBar.4
                    @Override // android.support.design.widget.SwipeDismissBehavior.AbstractC0188a
                    /* renamed from: a */
                    public void mo25182a(View view) {
                        view.setVisibility(8);
                        BaseTransientBottomBar.this.m25378a(0);
                    }

                    @Override // android.support.design.widget.SwipeDismissBehavior.AbstractC0188a
                    /* renamed from: a */
                    public void mo25183a(int i) {
                        switch (i) {
                            case 0:
                                SnackbarManager.m24965a().m24956d(BaseTransientBottomBar.this.f1074c);
                                return;
                            case 1:
                            case 2:
                                SnackbarManager.m24965a().m24957c(BaseTransientBottomBar.this.f1074c);
                                return;
                            default:
                                return;
                        }
                    }
                });
                eVar.m25247a(swipeDismissBehavior);
                eVar.f1196g = 80;
            }
            this.f1075f.addView(this.f1073b);
        }
        this.f1073b.setOnAttachStateChangeListener(new AbstractC0159c() { // from class: android.support.design.widget.BaseTransientBottomBar.5
            @Override // android.support.design.widget.BaseTransientBottomBar.AbstractC0159c
            /* renamed from: a */
            public void mo25359a(View view) {
            }

            @Override // android.support.design.widget.BaseTransientBottomBar.AbstractC0159c
            /* renamed from: b */
            public void mo25358b(View view) {
                if (BaseTransientBottomBar.this.m25379a()) {
                    BaseTransientBottomBar.f1070a.post(new Runnable() { // from class: android.support.design.widget.BaseTransientBottomBar.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseTransientBottomBar.this.m25373c(3);
                        }
                    });
                }
            }
        });
        if (!ViewCompat.m23651w(this.f1073b)) {
            this.f1073b.setOnLayoutChangeListener(new AbstractC0160d() { // from class: android.support.design.widget.BaseTransientBottomBar.6
                @Override // android.support.design.widget.BaseTransientBottomBar.AbstractC0160d
                /* renamed from: a */
                public void mo25357a(View view, int i, int i2, int i3, int i4) {
                    BaseTransientBottomBar.this.f1073b.setOnLayoutChangeListener(null);
                    if (BaseTransientBottomBar.this.m25369f()) {
                        BaseTransientBottomBar.this.m25372d();
                    } else {
                        BaseTransientBottomBar.this.m25370e();
                    }
                }
            });
        } else if (m25369f()) {
            m25372d();
        } else {
            m25370e();
        }
    }

    /* renamed from: d */
    void m25372d() {
        final int h = m25367h();
        if (f1071d) {
            ViewCompat.m23672e(this.f1073b, h);
        } else {
            this.f1073b.setTranslationY(h);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(h, 0);
        valueAnimator.setInterpolator(AnimationUtils.f823b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.BaseTransientBottomBar.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.f1076g.mo25197a(70, 180);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m25370e();
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.BaseTransientBottomBar.8

            /* renamed from: c */
            private int f1091c;

            {
                this.f1091c = h;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f1071d) {
                    ViewCompat.m23672e(BaseTransientBottomBar.this.f1073b, intValue - this.f1091c);
                } else {
                    BaseTransientBottomBar.this.f1073b.setTranslationY(intValue);
                }
                this.f1091c = intValue;
            }
        });
        valueAnimator.start();
    }

    /* renamed from: d */
    private void m25371d(final int i) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m25367h());
        valueAnimator.setInterpolator(AnimationUtils.f823b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.BaseTransientBottomBar.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.f1076g.mo25194b(0, 180);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m25373c(i);
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.BaseTransientBottomBar.3

            /* renamed from: b */
            private int f1083b = 0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f1071d) {
                    ViewCompat.m23672e(BaseTransientBottomBar.this.f1073b, intValue - this.f1083b);
                } else {
                    BaseTransientBottomBar.this.f1073b.setTranslationY(intValue);
                }
                this.f1083b = intValue;
            }
        });
        valueAnimator.start();
    }

    /* renamed from: h */
    private int m25367h() {
        int height = this.f1073b.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f1073b.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* renamed from: b */
    final void m25375b(int i) {
        if (!m25369f() || this.f1073b.getVisibility() != 0) {
            m25373c(i);
        } else {
            m25371d(i);
        }
    }

    /* renamed from: e */
    void m25370e() {
        SnackbarManager.m24965a().m24959b(this.f1074c);
        List<AbstractC0157a<B>> list = this.f1077h;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f1077h.get(size).m25364a(this);
            }
        }
    }

    /* renamed from: c */
    void m25373c(int i) {
        SnackbarManager.m24965a().m24964a(this.f1074c);
        List<AbstractC0157a<B>> list = this.f1077h;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f1077h.get(size).m25363a(this, i);
            }
        }
        ViewParent parent = this.f1073b.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f1073b);
        }
    }

    /* renamed from: f */
    boolean m25369f() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.f1079j.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: android.support.design.widget.BaseTransientBottomBar$e */
    /* loaded from: classes.dex */
    public static class C0161e extends FrameLayout {

        /* renamed from: a */
        private final AccessibilityManager f1094a;

        /* renamed from: b */
        private final AccessibilityManagerCompat.AbstractC0476a f1095b;

        /* renamed from: c */
        private AbstractC0160d f1096c;

        /* renamed from: d */
        private AbstractC0159c f1097d;

        /* JADX INFO: Access modifiers changed from: protected */
        public C0161e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0101a.C0110i.SnackbarLayout);
            if (obtainStyledAttributes.hasValue(C0101a.C0110i.SnackbarLayout_elevation)) {
                ViewCompat.m23700a(this, obtainStyledAttributes.getDimensionPixelSize(C0101a.C0110i.SnackbarLayout_elevation, 0));
            }
            obtainStyledAttributes.recycle();
            this.f1094a = (AccessibilityManager) context.getSystemService("accessibility");
            this.f1095b = new AccessibilityManagerCompat.AbstractC0476a() { // from class: android.support.design.widget.BaseTransientBottomBar.e.1
                @Override // android.support.p025v4.view.p034a.AccessibilityManagerCompat.AbstractC0476a
                /* renamed from: a */
                public void mo23816a(boolean z) {
                    C0161e.this.setClickableOrFocusableBasedOnAccessibility(z);
                }
            };
            AccessibilityManagerCompat.m23818a(this.f1094a, this.f1095b);
            setClickableOrFocusableBasedOnAccessibility(this.f1094a.isTouchExplorationEnabled());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClickableOrFocusableBasedOnAccessibility(boolean z) {
            setClickable(!z);
            setFocusable(z);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            AbstractC0160d dVar = this.f1096c;
            if (dVar != null) {
                dVar.mo25357a(this, i, i2, i3, i4);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC0159c cVar = this.f1097d;
            if (cVar != null) {
                cVar.mo25359a(this);
            }
            ViewCompat.m23659o(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            AbstractC0159c cVar = this.f1097d;
            if (cVar != null) {
                cVar.mo25358b(this);
            }
            AccessibilityManagerCompat.m23817b(this.f1094a, this.f1095b);
        }

        void setOnLayoutChangeListener(AbstractC0160d dVar) {
            this.f1096c = dVar;
        }

        void setOnAttachStateChangeListener(AbstractC0159c cVar) {
            this.f1097d = cVar;
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: g */
        private final C0158b f1092g = new C0158b(this);

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m25365a(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f1092g.m25362a(baseTransientBottomBar);
        }

        @Override // android.support.design.widget.SwipeDismissBehavior
        /* renamed from: a */
        public boolean mo25188a(View view) {
            return this.f1092g.m25360a(view);
        }

        @Override // android.support.design.widget.SwipeDismissBehavior, android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: b */
        public boolean mo24997b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f1092g.m25361a(coordinatorLayout, view, motionEvent);
            return super.mo24997b(coordinatorLayout, (CoordinatorLayout) view, motionEvent);
        }
    }

    /* renamed from: android.support.design.widget.BaseTransientBottomBar$b */
    /* loaded from: classes.dex */
    public static class C0158b {

        /* renamed from: a */
        private SnackbarManager.AbstractC0218a f1093a;

        public C0158b(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.m25193a(0.1f);
            swipeDismissBehavior.m25186b(0.6f);
            swipeDismissBehavior.m25191a(0);
        }

        /* renamed from: a */
        public void m25362a(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f1093a = baseTransientBottomBar.f1074c;
        }

        /* renamed from: a */
        public boolean m25360a(View view) {
            return view instanceof C0161e;
        }

        /* renamed from: a */
        public void m25361a(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 3) {
                switch (actionMasked) {
                    case 0:
                        if (coordinatorLayout.m25306a(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                            SnackbarManager.m24965a().m24957c(this.f1093a);
                            return;
                        }
                        return;
                    case 1:
                        break;
                    default:
                        return;
                }
            }
            SnackbarManager.m24965a().m24956d(this.f1093a);
        }
    }
}
