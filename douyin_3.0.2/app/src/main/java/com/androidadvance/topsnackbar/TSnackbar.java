package com.androidadvance.topsnackbar;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import com.androidadvance.topsnackbar.SnackbarManager;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class TSnackbar {

    /* renamed from: a */
    public static final int f10114a = -2;

    /* renamed from: b */
    public static final int f10115b = -1;

    /* renamed from: c */
    public static final int f10116c = 0;

    /* renamed from: d */
    private static final int f10117d = 250;

    /* renamed from: e */
    private static final int f10118e = 180;

    /* renamed from: f */
    private static final Handler f10119f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.androidadvance.topsnackbar.TSnackbar.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    ((TSnackbar) message.obj).m28506g();
                    return true;
                case 1:
                    ((TSnackbar) message.obj).m28507f(message.arg1);
                    return true;
                default:
                    return false;
            }
        }
    });

    /* renamed from: g */
    private static final int f10120g = 0;

    /* renamed from: h */
    private static final int f10121h = 1;

    /* renamed from: i */
    private final ViewGroup f10122i;

    /* renamed from: j */
    private final Context f10123j;

    /* renamed from: k */
    private final SnackbarLayout f10124k;

    /* renamed from: l */
    private int f10125l;

    /* renamed from: m */
    private Callback f10126m;

    /* renamed from: n */
    private final SnackbarManager.AbstractC1548a f10127n = new SnackbarManager.AbstractC1548a() { // from class: com.androidadvance.topsnackbar.TSnackbar.4
        @Override // com.androidadvance.topsnackbar.SnackbarManager.AbstractC1548a
        /* renamed from: a */
        public void mo28468a() {
            TSnackbar.f10119f.sendMessage(TSnackbar.f10119f.obtainMessage(0, TSnackbar.this));
        }

        @Override // com.androidadvance.topsnackbar.SnackbarManager.AbstractC1548a
        /* renamed from: a */
        public void mo28467a(int i) {
            TSnackbar.f10119f.sendMessage(TSnackbar.f10119f.obtainMessage(1, i, 0, TSnackbar.this));
        }
    };

    /* loaded from: classes.dex */
    public static abstract class Callback {

        /* renamed from: a */
        public static final int f10141a = 0;

        /* renamed from: b */
        public static final int f10142b = 1;

        /* renamed from: c */
        public static final int f10143c = 2;

        /* renamed from: d */
        public static final int f10144d = 3;

        /* renamed from: e */
        public static final int f10145e = 4;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface DismissEvent {
        }

        /* renamed from: a */
        public void m28497a(TSnackbar tSnackbar) {
        }

        /* renamed from: a */
        public void m28496a(TSnackbar tSnackbar, int i) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Duration {
    }

    private TSnackbar(ViewGroup viewGroup) {
        this.f10122i = viewGroup;
        this.f10123j = viewGroup.getContext();
        this.f10124k = (SnackbarLayout) LayoutInflater.from(this.f10123j).inflate(C1527R.C1530layout.tsnackbar_layout, this.f10122i, false);
    }

    @NonNull
    /* renamed from: a */
    public static TSnackbar m28527a(@NonNull View view, @NonNull CharSequence charSequence, int i) {
        TSnackbar tSnackbar = new TSnackbar(m28529a(view));
        tSnackbar.m28523a(charSequence);
        tSnackbar.m28509e(i);
        return tSnackbar;
    }

    @NonNull
    /* renamed from: a */
    public static TSnackbar m28528a(@NonNull View view, @StringRes int i, int i2) {
        return m28527a(view, view.getResources().getText(i), i2);
    }

    /* renamed from: a */
    private static ViewGroup m28529a(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                    continue;
                } else {
                    view = null;
                    continue;
                }
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    @Deprecated
    /* renamed from: a */
    public TSnackbar m28535a(int i, int i2) {
        this.f10124k.getMessageView().setCompoundDrawablesWithIntrinsicBounds(new BitmapDrawable(Bitmap.createScaledBitmap(((BitmapDrawable) this.f10123j.getResources().getDrawable(i)).getBitmap(), i2, i2, true)), (Drawable) null, (Drawable) null, (Drawable) null);
        return this;
    }

    /* renamed from: a */
    public TSnackbar m28537a(int i) {
        this.f10124k.getMessageView().setCompoundDrawablePadding(i);
        return this;
    }

    /* renamed from: a */
    public TSnackbar m28536a(@DrawableRes int i, float f) {
        TextView messageView = this.f10124k.getMessageView();
        Drawable a = ContextCompat.m35941a(this.f10123j, i);
        if (a != null) {
            Drawable a2 = m28531a(a, (int) m28538a(f, this.f10123j));
            Drawable[] compoundDrawables = messageView.getCompoundDrawables();
            messageView.setCompoundDrawables(a2, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
            return this;
        }
        throw new IllegalArgumentException("resource_id is not a valid drawable!");
    }

    /* renamed from: b */
    public TSnackbar m28519b(@DrawableRes int i, float f) {
        TextView messageView = this.f10124k.getMessageView();
        Drawable a = ContextCompat.m35941a(this.f10123j, i);
        if (a != null) {
            Drawable a2 = m28531a(a, (int) m28538a(f, this.f10123j));
            Drawable[] compoundDrawables = messageView.getCompoundDrawables();
            messageView.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], a2, compoundDrawables[3]);
            return this;
        }
        throw new IllegalArgumentException("resource_id is not a valid drawable!");
    }

    /* renamed from: b */
    public TSnackbar m28520b(int i) {
        this.f10124k.f10148c = i;
        return this;
    }

    /* renamed from: a */
    private Drawable m28531a(Drawable drawable, int i) {
        if (!(drawable.getIntrinsicWidth() == i && drawable.getIntrinsicHeight() == i) && (drawable instanceof BitmapDrawable)) {
            drawable = new BitmapDrawable(this.f10123j.getResources(), Bitmap.createScaledBitmap(m28532a(drawable), i, i, true));
        }
        drawable.setBounds(0, 0, i, i);
        return drawable;
    }

    /* renamed from: a */
    private static float m28538a(float f, Context context) {
        return f * (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    @TargetApi(21)
    /* renamed from: a */
    private static Bitmap m28530a(VectorDrawable vectorDrawable) {
        Bitmap createBitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    private static Bitmap m28532a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof VectorDrawable) {
            return m28530a((VectorDrawable) drawable);
        }
        throw new IllegalArgumentException("unsupported drawable type");
    }

    @NonNull
    /* renamed from: a */
    public TSnackbar m28534a(@StringRes int i, View.OnClickListener onClickListener) {
        return m28522a(this.f10123j.getText(i), onClickListener);
    }

    @NonNull
    /* renamed from: a */
    public TSnackbar m28522a(CharSequence charSequence, final View.OnClickListener onClickListener) {
        Button actionView = this.f10124k.getActionView();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
        } else {
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new View.OnClickListener() { // from class: com.androidadvance.topsnackbar.TSnackbar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    onClickListener.onClick(view);
                    TSnackbar.this.m28505g(1);
                }
            });
        }
        return this;
    }

    @NonNull
    /* renamed from: a */
    public TSnackbar m28533a(ColorStateList colorStateList) {
        this.f10124k.getActionView().setTextColor(colorStateList);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public TSnackbar m28515c(@ColorInt int i) {
        this.f10124k.getActionView().setTextColor(i);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public TSnackbar m28523a(@NonNull CharSequence charSequence) {
        this.f10124k.getMessageView().setText(charSequence);
        return this;
    }

    @NonNull
    /* renamed from: d */
    public TSnackbar m28512d(@StringRes int i) {
        return m28523a(this.f10123j.getText(i));
    }

    @NonNull
    /* renamed from: e */
    public TSnackbar m28509e(int i) {
        this.f10125l = i;
        return this;
    }

    /* renamed from: a */
    public int m28539a() {
        return this.f10125l;
    }

    @NonNull
    /* renamed from: b */
    public View m28521b() {
        return this.f10124k;
    }

    /* renamed from: c */
    public void m28516c() {
        SnackbarManager.m28484a().m28483a(this.f10125l, this.f10127n);
    }

    /* renamed from: d */
    public void m28513d() {
        m28505g(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m28505g(int i) {
        SnackbarManager.m28484a().m28481a(this.f10127n, i);
    }

    @NonNull
    /* renamed from: a */
    public TSnackbar m28526a(Callback callback) {
        this.f10126m = callback;
        return this;
    }

    /* renamed from: e */
    public boolean m28510e() {
        return SnackbarManager.m28484a().m28472e(this.f10127n);
    }

    /* renamed from: f */
    public boolean m28508f() {
        return SnackbarManager.m28484a().m28471f(this.f10127n);
    }

    /* renamed from: g */
    final void m28506g() {
        if (this.f10124k.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f10124k.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0324c) {
                C1544a aVar = new C1544a();
                aVar.m15371b(0.1f);
                aVar.m15369c(0.6f);
                aVar.m15376a(0);
                aVar.m15373a(new SwipeDismissBehavior.AbstractC3864a() { // from class: com.androidadvance.topsnackbar.TSnackbar.5
                    @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC3864a
                    /* renamed from: a */
                    public void mo14588a(View view) {
                        TSnackbar.this.m28505g(0);
                    }

                    @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC3864a
                    /* renamed from: a */
                    public void mo14589a(int i) {
                        switch (i) {
                            case 0:
                                SnackbarManager.m28484a().m28473d(TSnackbar.this.f10127n);
                                return;
                            case 1:
                            case 2:
                                SnackbarManager.m28484a().m28474c(TSnackbar.this.f10127n);
                                return;
                            default:
                                return;
                        }
                    }
                });
                ((CoordinatorLayout.C0324c) layoutParams).m36542a(aVar);
            }
            this.f10122i.addView(this.f10124k);
        }
        this.f10124k.setOnAttachStateChangeListener(new SnackbarLayout.AbstractC1542a() { // from class: com.androidadvance.topsnackbar.TSnackbar.6
            @Override // com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.AbstractC1542a
            /* renamed from: a */
            public void mo28490a(View view) {
            }

            @Override // com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.AbstractC1542a
            /* renamed from: b */
            public void mo28489b(View view) {
                if (TSnackbar.this.m28508f()) {
                    TSnackbar.f10119f.post(new Runnable() { // from class: com.androidadvance.topsnackbar.TSnackbar.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TSnackbar.this.m28501i(3);
                        }
                    });
                }
            }
        });
        if (ViewCompat.m35274ae(this.f10124k)) {
            m28502i();
        } else {
            this.f10124k.setOnLayoutChangeListener(new SnackbarLayout.AbstractC1543b() { // from class: com.androidadvance.topsnackbar.TSnackbar.7
                @Override // com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.AbstractC1543b
                /* renamed from: a */
                public void mo28488a(View view, int i, int i2, int i3, int i4) {
                    TSnackbar.this.m28502i();
                    TSnackbar.this.f10124k.setOnLayoutChangeListener(null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m28502i() {
        if (Build.VERSION.SDK_INT >= 14) {
            SnackbarLayout snackbarLayout = this.f10124k;
            ViewCompat.m35251b(snackbarLayout, -snackbarLayout.getHeight());
            ViewCompat.m35344F(this.f10124k).m34816d(0.0f).m34827a(AnimationUtils.f10154b).m34829a(250L).m34826a(new ViewPropertyAnimatorListenerAdapter() { // from class: com.androidadvance.topsnackbar.TSnackbar.8
                @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                /* renamed from: a */
                public void mo28499a(View view) {
                    TSnackbar.this.f10124k.m28495a(70, 180);
                }

                @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                /* renamed from: b */
                public void mo28498b(View view) {
                    if (TSnackbar.this.f10126m != null) {
                        TSnackbar.this.f10126m.m28497a(TSnackbar.this);
                    }
                    SnackbarManager.m28484a().m28476b(TSnackbar.this.f10127n);
                }
            }).m34815e();
            return;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f10124k.getContext(), C1527R.anim.top_in);
        loadAnimation.setInterpolator(AnimationUtils.f10154b);
        loadAnimation.setDuration(250L);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.androidadvance.topsnackbar.TSnackbar.9
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (TSnackbar.this.f10126m != null) {
                    TSnackbar.this.f10126m.m28497a(TSnackbar.this);
                }
                SnackbarManager.m28484a().m28476b(TSnackbar.this.f10127n);
            }
        });
        this.f10124k.startAnimation(loadAnimation);
    }

    /* renamed from: h */
    private void m28503h(final int i) {
        if (Build.VERSION.SDK_INT >= 14) {
            ViewCompat.m35344F(this.f10124k).m34816d(-this.f10124k.getHeight()).m34827a(AnimationUtils.f10154b).m34829a(250L).m34826a(new ViewPropertyAnimatorListenerAdapter() { // from class: com.androidadvance.topsnackbar.TSnackbar.10
                @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                /* renamed from: a */
                public void mo28499a(View view) {
                    TSnackbar.this.f10124k.m28491b(0, 180);
                }

                @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                /* renamed from: b */
                public void mo28498b(View view) {
                    TSnackbar.this.m28501i(i);
                }
            }).m34815e();
            return;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f10124k.getContext(), C1527R.anim.top_out);
        loadAnimation.setInterpolator(AnimationUtils.f10154b);
        loadAnimation.setDuration(250L);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.androidadvance.topsnackbar.TSnackbar.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                TSnackbar.this.m28501i(i);
            }
        });
        this.f10124k.startAnimation(loadAnimation);
    }

    /* renamed from: f */
    final void m28507f(int i) {
        if (this.f10124k.getVisibility() != 0 || m28500j()) {
            m28501i(i);
        } else {
            m28503h(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m28501i(int i) {
        SnackbarManager.m28484a().m28482a(this.f10127n);
        Callback callback = this.f10126m;
        if (callback != null) {
            callback.m28496a(this, i);
        }
        ViewParent parent = this.f10124k.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f10124k);
        }
    }

    /* renamed from: j */
    private boolean m28500j() {
        ViewGroup.LayoutParams layoutParams = this.f10124k.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0324c) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0324c) layoutParams).m36538b();
            return (b instanceof SwipeDismissBehavior) && ((SwipeDismissBehavior) b).m15372b() != 0;
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static class SnackbarLayout extends LinearLayout {

        /* renamed from: a */
        private TextView f10146a;

        /* renamed from: b */
        private Button f10147b;

        /* renamed from: c */
        private int f10148c;

        /* renamed from: d */
        private int f10149d;

        /* renamed from: e */
        private AbstractC1543b f10150e;

        /* renamed from: f */
        private AbstractC1542a f10151f;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.androidadvance.topsnackbar.TSnackbar$SnackbarLayout$a */
        /* loaded from: classes.dex */
        public interface AbstractC1542a {
            /* renamed from: a */
            void mo28490a(View view);

            /* renamed from: b */
            void mo28489b(View view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.androidadvance.topsnackbar.TSnackbar$SnackbarLayout$b */
        /* loaded from: classes.dex */
        public interface AbstractC1543b {
            /* renamed from: a */
            void mo28488a(View view, int i, int i2, int i3, int i4);
        }

        public SnackbarLayout(Context context) {
            this(context, null);
        }

        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1527R.styleable.SnackbarLayout);
            this.f10148c = obtainStyledAttributes.getDimensionPixelSize(C1527R.styleable.SnackbarLayout_android_maxWidth, -1);
            this.f10149d = obtainStyledAttributes.getDimensionPixelSize(C1527R.styleable.SnackbarLayout_maxActionInlineWidth, -1);
            if (obtainStyledAttributes.hasValue(C1527R.styleable.SnackbarLayout_elevation)) {
                ViewCompat.m35199m(this, obtainStyledAttributes.getDimensionPixelSize(C1527R.styleable.SnackbarLayout_elevation, 0));
            }
            obtainStyledAttributes.recycle();
            setClickable(true);
            LayoutInflater.from(context).inflate(C1527R.C1530layout.tsnackbar_layout_include, this);
            ViewCompat.m35207j((View) this, 1);
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            this.f10146a = (TextView) findViewById(C1527R.C1529id.snackbar_text);
            this.f10147b = (Button) findViewById(C1527R.C1529id.snackbar_action);
        }

        TextView getMessageView() {
            return this.f10146a;
        }

        Button getActionView() {
            return this.f10147b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
            if (m28494a(1, r0, r0 - r1) != false) goto L_0x0062;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
            if (m28494a(0, r0, r0) != false) goto L_0x0062;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
            r4 = false;
         */
        @Override // android.widget.LinearLayout, android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        protected void onMeasure(int r8, int r9) {
            /*
                r7 = this;
                super.onMeasure(r8, r9)
                int r0 = r7.f10148c
                if (r0 <= 0) goto L_0x0018
                int r0 = r7.getMeasuredWidth()
                int r1 = r7.f10148c
                if (r0 <= r1) goto L_0x0018
                r8 = 1073741824(0x40000000, float:2.0)
                int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
                super.onMeasure(r8, r9)
            L_0x0018:
                android.content.res.Resources r0 = r7.getResources()
                int r1 = com.androidadvance.topsnackbar.C1527R.dimen.design_snackbar_padding_vertical_2lines
                int r0 = r0.getDimensionPixelSize(r1)
                android.content.res.Resources r1 = r7.getResources()
                int r2 = com.androidadvance.topsnackbar.C1527R.dimen.design_snackbar_padding_vertical
                int r1 = r1.getDimensionPixelSize(r2)
                android.widget.TextView r2 = r7.f10146a
                android.text.Layout r2 = r2.getLayout()
                int r2 = r2.getLineCount()
                r3 = 0
                r4 = 1
                if (r2 <= r4) goto L_0x003c
                r2 = 1
                goto L_0x003d
            L_0x003c:
                r2 = 0
            L_0x003d:
                if (r2 == 0) goto L_0x0056
                int r5 = r7.f10149d
                if (r5 <= 0) goto L_0x0056
                android.widget.Button r5 = r7.f10147b
                int r5 = r5.getMeasuredWidth()
                int r6 = r7.f10149d
                if (r5 <= r6) goto L_0x0056
                int r1 = r0 - r1
                boolean r0 = r7.m28494a(r4, r0, r1)
                if (r0 == 0) goto L_0x0061
                goto L_0x0062
            L_0x0056:
                if (r2 == 0) goto L_0x0059
                goto L_0x005a
            L_0x0059:
                r0 = r1
            L_0x005a:
                boolean r0 = r7.m28494a(r3, r0, r0)
                if (r0 == 0) goto L_0x0061
                goto L_0x0062
            L_0x0061:
                r4 = 0
            L_0x0062:
                if (r4 == 0) goto L_0x0067
                super.onMeasure(r8, r9)
            L_0x0067:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.onMeasure(int, int):void");
        }

        /* renamed from: a */
        void m28495a(int i, int i2) {
            ViewCompat.m35239c((View) this.f10146a, 0.0f);
            long j = i2;
            long j2 = i;
            ViewCompat.m35344F(this.f10146a).m34830a(1.0f).m34829a(j).m34821b(j2).m34815e();
            if (this.f10147b.getVisibility() == 0) {
                ViewCompat.m35239c((View) this.f10147b, 0.0f);
                ViewCompat.m35344F(this.f10147b).m34830a(1.0f).m34829a(j).m34821b(j2).m34815e();
            }
        }

        /* renamed from: b */
        void m28491b(int i, int i2) {
            ViewCompat.m35239c((View) this.f10146a, 1.0f);
            long j = i2;
            long j2 = i;
            ViewCompat.m35344F(this.f10146a).m34830a(0.0f).m34829a(j).m34821b(j2).m34815e();
            if (this.f10147b.getVisibility() == 0) {
                ViewCompat.m35239c((View) this.f10147b, 1.0f);
                ViewCompat.m35344F(this.f10147b).m34830a(0.0f).m34829a(j).m34821b(j2).m34815e();
            }
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            AbstractC1543b bVar;
            super.onLayout(z, i, i2, i3, i4);
            if (z && (bVar = this.f10150e) != null) {
                bVar.mo28488a(this, i, i2, i3, i4);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC1542a aVar = this.f10151f;
            if (aVar != null) {
                aVar.mo28490a(this);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            AbstractC1542a aVar = this.f10151f;
            if (aVar != null) {
                aVar.mo28489b(this);
            }
        }

        void setOnLayoutChangeListener(AbstractC1543b bVar) {
            this.f10150e = bVar;
        }

        void setOnAttachStateChangeListener(AbstractC1542a aVar) {
            this.f10151f = aVar;
        }

        /* renamed from: a */
        private boolean m28494a(int i, int i2, int i3) {
            boolean z;
            if (i != getOrientation()) {
                setOrientation(i);
                z = true;
            } else {
                z = false;
            }
            if (this.f10146a.getPaddingTop() == i2 && this.f10146a.getPaddingBottom() == i3) {
                return z;
            }
            m28493a(this.f10146a, i2, i3);
            return true;
        }

        /* renamed from: a */
        private static void m28493a(View view, int i, int i2) {
            if (ViewCompat.m35326X(view)) {
                ViewCompat.m35248b(view, ViewCompat.m35179w(view), i, ViewCompat.m35178x(view), i2);
            } else {
                view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.androidadvance.topsnackbar.TSnackbar$a */
    /* loaded from: classes.dex */
    public final class C1544a extends SwipeDismissBehavior<SnackbarLayout> {
        C1544a() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: b */
        public boolean mo14584b(View view) {
            return view instanceof SnackbarLayout;
        }

        /* renamed from: a */
        public boolean mo14587a(CoordinatorLayout coordinatorLayout, SnackbarLayout snackbarLayout, MotionEvent motionEvent) {
            if (coordinatorLayout.m36597a(snackbarLayout, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 3) {
                    switch (actionMasked) {
                        case 0:
                            SnackbarManager.m28484a().m28474c(TSnackbar.this.f10127n);
                            break;
                    }
                }
                SnackbarManager.m28484a().m28473d(TSnackbar.this.f10127n);
            }
            return super.mo14587a(coordinatorLayout, (CoordinatorLayout) snackbarLayout, motionEvent);
        }
    }
}
