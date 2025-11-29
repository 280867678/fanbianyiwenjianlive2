package android.support.design.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0250x;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.design.widget.BaseTransientBottomBar;
import android.support.design.widget.C0444j;
import android.support.design.widget.CoordinatorLayout;
import android.support.design.widget.SwipeDismissBehavior;
import android.support.p019v4.view.OnApplyWindowInsetsListener;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.WindowInsetsCompat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a */
    public static final int f1106a = -2;

    /* renamed from: b */
    public static final int f1107b = -1;

    /* renamed from: c */
    public static final int f1108c = 0;

    /* renamed from: d */
    static final int f1109d = 250;

    /* renamed from: e */
    static final int f1110e = 180;

    /* renamed from: f */
    static final Handler f1111f;

    /* renamed from: g */
    static final int f1112g = 0;

    /* renamed from: h */
    static final int f1113h = 1;

    /* renamed from: k */
    private static final boolean f1114k;

    /* renamed from: i */
    final SnackbarBaseLayout f1115i;

    /* renamed from: j */
    final C0444j.AbstractC0446a f1116j = new C0444j.AbstractC0446a() { // from class: android.support.design.widget.BaseTransientBottomBar.6
        @Override // android.support.design.widget.C0444j.AbstractC0446a
        /* renamed from: a */
        public void mo71150a() {
            BaseTransientBottomBar.f1111f.sendMessage(BaseTransientBottomBar.f1111f.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // android.support.design.widget.C0444j.AbstractC0446a
        /* renamed from: a */
        public void mo71149a(int i) {
            BaseTransientBottomBar.f1111f.sendMessage(BaseTransientBottomBar.f1111f.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }
    };

    /* renamed from: l */
    private final ViewGroup f1117l;

    /* renamed from: m */
    private final Context f1118m;

    /* renamed from: n */
    private final AbstractC0364c f1119n;

    /* renamed from: o */
    private int f1120o;

    /* renamed from: p */
    private List<AbstractC0361a<B>> f1121p;

    /* renamed from: q */
    private final AccessibilityManager f1122q;

    /* renamed from: android.support.design.widget.BaseTransientBottomBar$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC0361a<B> {

        /* renamed from: a */
        public static final int f1142a = 0;

        /* renamed from: b */
        public static final int f1143b = 1;

        /* renamed from: c */
        public static final int f1144c = 2;

        /* renamed from: d */
        public static final int f1145d = 3;

        /* renamed from: e */
        public static final int f1146e = 4;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: android.support.design.widget.BaseTransientBottomBar$a$a */
        /* loaded from: classes3.dex */
        public @interface AbstractC0362a {
        }

        /* renamed from: a */
        public void mo71349a(B b) {
        }

        /* renamed from: a */
        public void mo71348a(B b, int i) {
        }
    }

    /* renamed from: android.support.design.widget.BaseTransientBottomBar$c */
    /* loaded from: classes3.dex */
    public interface AbstractC0364c {
        /* renamed from: a */
        void mo71563a(int i, int i2);

        /* renamed from: b */
        void mo71562b(int i, int i2);
    }

    @AbstractC0250x(m72204a = 1)
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: android.support.design.widget.BaseTransientBottomBar$d */
    /* loaded from: classes3.dex */
    public @interface AbstractC0365d {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: android.support.design.widget.BaseTransientBottomBar$e */
    /* loaded from: classes3.dex */
    public interface AbstractC0366e {
        /* renamed from: a */
        void mo71561a(View view);

        /* renamed from: b */
        void mo71560b(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: android.support.design.widget.BaseTransientBottomBar$f */
    /* loaded from: classes3.dex */
    public interface AbstractC0367f {
        /* renamed from: a */
        void mo71559a(View view, int i, int i2, int i3, int i4);
    }

    static {
        f1114k = Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT <= 19;
        f1111f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: android.support.design.widget.BaseTransientBottomBar.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ((BaseTransientBottomBar) message.obj).m71569h();
                    return true;
                } else if (i != 1) {
                    return false;
                } else {
                    ((BaseTransientBottomBar) message.obj).m71576c(message.arg1);
                    return true;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseTransientBottomBar(@AbstractC0208af ViewGroup viewGroup, @AbstractC0208af View view, @AbstractC0208af AbstractC0364c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        } else if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        } else if (cVar != null) {
            this.f1117l = viewGroup;
            this.f1119n = cVar;
            this.f1118m = viewGroup.getContext();
            C0451l.m71142a(this.f1118m);
            this.f1115i = (SnackbarBaseLayout) LayoutInflater.from(this.f1118m).inflate(C0318R.C0322layout.design_layout_snackbar, this.f1117l, false);
            this.f1115i.addView(view);
            ViewCompat.setAccessibilityLiveRegion(this.f1115i, 1);
            ViewCompat.setImportantForAccessibility(this.f1115i, 1);
            ViewCompat.setFitsSystemWindows(this.f1115i, true);
            ViewCompat.setOnApplyWindowInsetsListener(this.f1115i, new OnApplyWindowInsetsListener() { // from class: android.support.design.widget.BaseTransientBottomBar.5
                @Override // android.support.p019v4.view.OnApplyWindowInsetsListener
                public WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), windowInsetsCompat.getSystemWindowInsetBottom());
                    return windowInsetsCompat;
                }
            });
            this.f1122q = (AccessibilityManager) this.f1118m.getSystemService("accessibility");
        } else {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
    }

    @AbstractC0208af
    /* renamed from: a */
    public B m71583a(int i) {
        this.f1120o = i;
        return this;
    }

    /* renamed from: a */
    public int m71584a() {
        return this.f1120o;
    }

    @AbstractC0208af
    /* renamed from: b */
    public Context m71580b() {
        return this.f1118m;
    }

    @AbstractC0208af
    /* renamed from: c */
    public View m71577c() {
        return this.f1115i;
    }

    /* renamed from: d */
    public void m71575d() {
        C0444j.m71165a().m71164a(this.f1120o, this.f1116j);
    }

    /* renamed from: e */
    public void m71573e() {
        m71579b(3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m71579b(int i) {
        C0444j.m71165a().m71162a(this.f1116j, i);
    }

    @AbstractC0208af
    /* renamed from: a */
    public B m71582a(@AbstractC0208af AbstractC0361a<B> aVar) {
        if (aVar == null) {
            return this;
        }
        if (this.f1121p == null) {
            this.f1121p = new ArrayList();
        }
        this.f1121p.add(aVar);
        return this;
    }

    @AbstractC0208af
    /* renamed from: b */
    public B m71578b(@AbstractC0208af AbstractC0361a<B> aVar) {
        List<AbstractC0361a<B>> list;
        if (aVar == null || (list = this.f1121p) == null) {
            return this;
        }
        list.remove(aVar);
        return this;
    }

    /* renamed from: f */
    public boolean m71571f() {
        return C0444j.m71165a().m71154e(this.f1116j);
    }

    /* renamed from: g */
    public boolean m71570g() {
        return C0444j.m71165a().m71153f(this.f1116j);
    }

    /* renamed from: h */
    final void m71569h() {
        if (this.f1115i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f1115i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0393e) {
                CoordinatorLayout.C0393e eVar = (CoordinatorLayout.C0393e) layoutParams;
                C0363b bVar = new C0363b();
                bVar.m71339b(0.1f);
                bVar.m71337c(0.6f);
                bVar.m71344a(0);
                bVar.setListener(new SwipeDismissBehavior.AbstractC0407a() { // from class: android.support.design.widget.BaseTransientBottomBar.7
                    @Override // android.support.design.widget.SwipeDismissBehavior.AbstractC0407a
                    /* renamed from: a */
                    public void mo71333a(View view) {
                        view.setVisibility(8);
                        BaseTransientBottomBar.this.m71579b(0);
                    }

                    @Override // android.support.design.widget.SwipeDismissBehavior.AbstractC0407a
                    /* renamed from: a */
                    public void mo71334a(int i) {
                        if (i == 0) {
                            C0444j.m71165a().m71155d(BaseTransientBottomBar.this.f1116j);
                        } else if (i == 1 || i == 2) {
                            C0444j.m71165a().m71156c(BaseTransientBottomBar.this.f1116j);
                        }
                    }
                });
                eVar.m71433a(bVar);
                eVar.f1281g = 80;
            }
            this.f1117l.addView(this.f1115i);
        }
        this.f1115i.setOnAttachStateChangeListener(new AbstractC0366e() { // from class: android.support.design.widget.BaseTransientBottomBar.8
            @Override // android.support.design.widget.BaseTransientBottomBar.AbstractC0366e
            /* renamed from: a */
            public void mo71561a(View view) {
            }

            @Override // android.support.design.widget.BaseTransientBottomBar.AbstractC0366e
            /* renamed from: b */
            public void mo71560b(View view) {
                if (BaseTransientBottomBar.this.m71570g()) {
                    BaseTransientBottomBar.f1111f.post(new Runnable() { // from class: android.support.design.widget.BaseTransientBottomBar.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseTransientBottomBar.this.m71574d(3);
                        }
                    });
                }
            }
        });
        if (!ViewCompat.isLaidOut(this.f1115i)) {
            this.f1115i.setOnLayoutChangeListener(new AbstractC0367f() { // from class: android.support.design.widget.BaseTransientBottomBar.9
                @Override // android.support.design.widget.BaseTransientBottomBar.AbstractC0367f
                /* renamed from: a */
                public void mo71559a(View view, int i, int i2, int i3, int i4) {
                    BaseTransientBottomBar.this.f1115i.setOnLayoutChangeListener(null);
                    if (BaseTransientBottomBar.this.m71566k()) {
                        BaseTransientBottomBar.this.m71568i();
                    } else {
                        BaseTransientBottomBar.this.m71567j();
                    }
                }
            });
        } else if (m71566k()) {
            m71568i();
        } else {
            m71567j();
        }
    }

    /* renamed from: i */
    void m71568i() {
        if (Build.VERSION.SDK_INT >= 12) {
            final int height = this.f1115i.getHeight();
            if (f1114k) {
                ViewCompat.offsetTopAndBottom(this.f1115i, height);
            } else {
                this.f1115i.setTranslationY(height);
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(height, 0);
            valueAnimator.setInterpolator(C0426a.f1475b);
            valueAnimator.setDuration(250L);
            valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.BaseTransientBottomBar.10
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    BaseTransientBottomBar.this.f1119n.mo71563a(70, 180);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    BaseTransientBottomBar.this.m71567j();
                }
            });
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.BaseTransientBottomBar.11

                /* renamed from: c */
                private int f1126c;

                {
                    this.f1126c = height;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                    if (BaseTransientBottomBar.f1114k) {
                        ViewCompat.offsetTopAndBottom(BaseTransientBottomBar.this.f1115i, intValue - this.f1126c);
                    } else {
                        BaseTransientBottomBar.this.f1115i.setTranslationY(intValue);
                    }
                    this.f1126c = intValue;
                }
            });
            valueAnimator.start();
            return;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f1115i.getContext(), C0318R.C0319anim.design_snackbar_in);
        loadAnimation.setInterpolator(C0426a.f1475b);
        loadAnimation.setDuration(250L);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: android.support.design.widget.BaseTransientBottomBar.12
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                BaseTransientBottomBar.this.m71567j();
            }
        });
        this.f1115i.startAnimation(loadAnimation);
    }

    /* renamed from: e */
    private void m71572e(final int i) {
        if (Build.VERSION.SDK_INT >= 12) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(0, this.f1115i.getHeight());
            valueAnimator.setInterpolator(C0426a.f1475b);
            valueAnimator.setDuration(250L);
            valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.BaseTransientBottomBar.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    BaseTransientBottomBar.this.f1119n.mo71562b(0, 180);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    BaseTransientBottomBar.this.m71574d(i);
                }
            });
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.BaseTransientBottomBar.3

                /* renamed from: b */
                private int f1131b = 0;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                    if (BaseTransientBottomBar.f1114k) {
                        ViewCompat.offsetTopAndBottom(BaseTransientBottomBar.this.f1115i, intValue - this.f1131b);
                    } else {
                        BaseTransientBottomBar.this.f1115i.setTranslationY(intValue);
                    }
                    this.f1131b = intValue;
                }
            });
            valueAnimator.start();
            return;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f1115i.getContext(), C0318R.C0319anim.design_snackbar_out);
        loadAnimation.setInterpolator(C0426a.f1475b);
        loadAnimation.setDuration(250L);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: android.support.design.widget.BaseTransientBottomBar.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                BaseTransientBottomBar.this.m71574d(i);
            }
        });
        this.f1115i.startAnimation(loadAnimation);
    }

    /* renamed from: c */
    final void m71576c(int i) {
        if (!m71566k() || this.f1115i.getVisibility() != 0) {
            m71574d(i);
        } else {
            m71572e(i);
        }
    }

    /* renamed from: j */
    void m71567j() {
        C0444j.m71165a().m71158b(this.f1116j);
        List<AbstractC0361a<B>> list = this.f1121p;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f1121p.get(size).mo71349a(this);
            }
        }
    }

    /* renamed from: d */
    void m71574d(int i) {
        C0444j.m71165a().m71163a(this.f1116j);
        List<AbstractC0361a<B>> list = this.f1121p;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f1121p.get(size).mo71348a(this, i);
            }
        }
        if (Build.VERSION.SDK_INT < 11) {
            this.f1115i.setVisibility(8);
        }
        ViewParent parent = this.f1115i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f1115i);
        }
    }

    /* renamed from: k */
    boolean m71566k() {
        return !this.f1122q.isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes3.dex */
    public static class SnackbarBaseLayout extends FrameLayout {

        /* renamed from: a */
        private AbstractC0367f f1140a;

        /* renamed from: b */
        private AbstractC0366e f1141b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public SnackbarBaseLayout(Context context) {
            this(context, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.SnackbarLayout);
            if (obtainStyledAttributes.hasValue(C0318R.styleable.SnackbarLayout_elevation)) {
                ViewCompat.setElevation(this, obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.SnackbarLayout_elevation, 0));
            }
            obtainStyledAttributes.recycle();
            setClickable(true);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            AbstractC0367f fVar = this.f1140a;
            if (fVar != null) {
                fVar.mo71559a(this, i, i2, i3, i4);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC0366e eVar = this.f1141b;
            if (eVar != null) {
                eVar.mo71561a(this);
            }
            ViewCompat.requestApplyInsets(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            AbstractC0366e eVar = this.f1141b;
            if (eVar != null) {
                eVar.mo71560b(this);
            }
        }

        void setOnLayoutChangeListener(AbstractC0367f fVar) {
            this.f1140a = fVar;
        }

        void setOnAttachStateChangeListener(AbstractC0366e eVar) {
            this.f1141b = eVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.design.widget.BaseTransientBottomBar$b */
    /* loaded from: classes3.dex */
    public final class C0363b extends SwipeDismissBehavior<SnackbarBaseLayout> {
        C0363b() {
        }

        @Override // android.support.design.widget.SwipeDismissBehavior
        /* renamed from: a */
        public boolean mo71341a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        /* renamed from: a */
        public boolean mo71342a(CoordinatorLayout coordinatorLayout, SnackbarBaseLayout snackbarBaseLayout, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    C0444j.m71165a().m71155d(BaseTransientBottomBar.this.f1116j);
                }
            } else if (coordinatorLayout.m71494a(snackbarBaseLayout, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                C0444j.m71165a().m71156c(BaseTransientBottomBar.this.f1116j);
            }
            return super.mo71342a(coordinatorLayout, (CoordinatorLayout) snackbarBaseLayout, motionEvent);
        }
    }
}
