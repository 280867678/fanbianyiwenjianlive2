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
    public static final int f11644a = -2;

    /* renamed from: b */
    public static final int f11645b = -1;

    /* renamed from: c */
    public static final int f11646c = 0;

    /* renamed from: d */
    private static final int f11647d = 250;

    /* renamed from: e */
    private static final int f11648e = 180;

    /* renamed from: f */
    private static final Handler f11649f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.androidadvance.topsnackbar.TSnackbar.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    ((TSnackbar) message.obj).m32350g();
                    return true;
                case 1:
                    ((TSnackbar) message.obj).m32351f(message.arg1);
                    return true;
                default:
                    return false;
            }
        }
    });

    /* renamed from: g */
    private static final int f11650g = 0;

    /* renamed from: h */
    private static final int f11651h = 1;

    /* renamed from: i */
    private final ViewGroup f11652i;

    /* renamed from: j */
    private final Context f11653j;

    /* renamed from: k */
    private final SnackbarLayout f11654k;

    /* renamed from: l */
    private int f11655l;

    /* renamed from: m */
    private Callback f11656m;

    /* renamed from: n */
    private final SnackbarManager.AbstractC1760a f11657n = new SnackbarManager.AbstractC1760a() { // from class: com.androidadvance.topsnackbar.TSnackbar.4
        @Override // com.androidadvance.topsnackbar.SnackbarManager.AbstractC1760a
        /* renamed from: a */
        public void mo32312a() {
            TSnackbar.f11649f.sendMessage(TSnackbar.f11649f.obtainMessage(0, TSnackbar.this));
        }

        @Override // com.androidadvance.topsnackbar.SnackbarManager.AbstractC1760a
        /* renamed from: a */
        public void mo32311a(int i) {
            TSnackbar.f11649f.sendMessage(TSnackbar.f11649f.obtainMessage(1, i, 0, TSnackbar.this));
        }
    };

    /* loaded from: classes.dex */
    public static abstract class Callback {

        /* renamed from: a */
        public static final int f11671a = 0;

        /* renamed from: b */
        public static final int f11672b = 1;

        /* renamed from: c */
        public static final int f11673c = 2;

        /* renamed from: d */
        public static final int f11674d = 3;

        /* renamed from: e */
        public static final int f11675e = 4;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface DismissEvent {
        }

        /* renamed from: a */
        public void m32341a(TSnackbar tSnackbar) {
        }

        /* renamed from: a */
        public void m32340a(TSnackbar tSnackbar, int i) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Duration {
    }

    private TSnackbar(ViewGroup viewGroup) {
        this.f11652i = viewGroup;
        this.f11653j = viewGroup.getContext();
        this.f11654k = (SnackbarLayout) LayoutInflater.from(this.f11653j).inflate(C1739R.C1742layout.tsnackbar_layout, this.f11652i, false);
    }

    @NonNull
    /* renamed from: a */
    public static TSnackbar m32371a(@NonNull View view, @NonNull CharSequence charSequence, int i) {
        TSnackbar tSnackbar = new TSnackbar(m32373a(view));
        tSnackbar.m32367a(charSequence);
        tSnackbar.m32353e(i);
        return tSnackbar;
    }

    @NonNull
    /* renamed from: a */
    public static TSnackbar m32372a(@NonNull View view, @StringRes int i, int i2) {
        return m32371a(view, view.getResources().getText(i), i2);
    }

    /* renamed from: a */
    private static ViewGroup m32373a(View view) {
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
    public TSnackbar m32379a(int i, int i2) {
        this.f11654k.getMessageView().setCompoundDrawablesWithIntrinsicBounds(new BitmapDrawable(Bitmap.createScaledBitmap(((BitmapDrawable) this.f11653j.getResources().getDrawable(i)).getBitmap(), i2, i2, true)), (Drawable) null, (Drawable) null, (Drawable) null);
        return this;
    }

    /* renamed from: a */
    public TSnackbar m32381a(int i) {
        this.f11654k.getMessageView().setCompoundDrawablePadding(i);
        return this;
    }

    /* renamed from: a */
    public TSnackbar m32380a(@DrawableRes int i, float f) {
        TextView messageView = this.f11654k.getMessageView();
        Drawable a = ContextCompat.m39737a(this.f11653j, i);
        if (a != null) {
            Drawable a2 = m32375a(a, (int) m32382a(f, this.f11653j));
            Drawable[] compoundDrawables = messageView.getCompoundDrawables();
            messageView.setCompoundDrawables(a2, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
            return this;
        }
        throw new IllegalArgumentException("resource_id is not a valid drawable!");
    }

    /* renamed from: b */
    public TSnackbar m32363b(@DrawableRes int i, float f) {
        TextView messageView = this.f11654k.getMessageView();
        Drawable a = ContextCompat.m39737a(this.f11653j, i);
        if (a != null) {
            Drawable a2 = m32375a(a, (int) m32382a(f, this.f11653j));
            Drawable[] compoundDrawables = messageView.getCompoundDrawables();
            messageView.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], a2, compoundDrawables[3]);
            return this;
        }
        throw new IllegalArgumentException("resource_id is not a valid drawable!");
    }

    /* renamed from: b */
    public TSnackbar m32364b(int i) {
        this.f11654k.f11678c = i;
        return this;
    }

    /* renamed from: a */
    private Drawable m32375a(Drawable drawable, int i) {
        if (!(drawable.getIntrinsicWidth() == i && drawable.getIntrinsicHeight() == i) && (drawable instanceof BitmapDrawable)) {
            drawable = new BitmapDrawable(this.f11653j.getResources(), Bitmap.createScaledBitmap(m32376a(drawable), i, i, true));
        }
        drawable.setBounds(0, 0, i, i);
        return drawable;
    }

    /* renamed from: a */
    private static float m32382a(float f, Context context) {
        return f * (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    @TargetApi(21)
    /* renamed from: a */
    private static Bitmap m32374a(VectorDrawable vectorDrawable) {
        Bitmap createBitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    private static Bitmap m32376a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof VectorDrawable) {
            return m32374a((VectorDrawable) drawable);
        }
        throw new IllegalArgumentException("unsupported drawable type");
    }

    @NonNull
    /* renamed from: a */
    public TSnackbar m32378a(@StringRes int i, View.OnClickListener onClickListener) {
        return m32366a(this.f11653j.getText(i), onClickListener);
    }

    @NonNull
    /* renamed from: a */
    public TSnackbar m32366a(CharSequence charSequence, final View.OnClickListener onClickListener) {
        Button actionView = this.f11654k.getActionView();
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
                    TSnackbar.this.m32349g(1);
                }
            });
        }
        return this;
    }

    @NonNull
    /* renamed from: a */
    public TSnackbar m32377a(ColorStateList colorStateList) {
        this.f11654k.getActionView().setTextColor(colorStateList);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public TSnackbar m32359c(@ColorInt int i) {
        this.f11654k.getActionView().setTextColor(i);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public TSnackbar m32367a(@NonNull CharSequence charSequence) {
        this.f11654k.getMessageView().setText(charSequence);
        return this;
    }

    @NonNull
    /* renamed from: d */
    public TSnackbar m32356d(@StringRes int i) {
        return m32367a(this.f11653j.getText(i));
    }

    @NonNull
    /* renamed from: e */
    public TSnackbar m32353e(int i) {
        this.f11655l = i;
        return this;
    }

    /* renamed from: a */
    public int m32383a() {
        return this.f11655l;
    }

    @NonNull
    /* renamed from: b */
    public View m32365b() {
        return this.f11654k;
    }

    /* renamed from: c */
    public void m32360c() {
        SnackbarManager.m32328a().m32327a(this.f11655l, this.f11657n);
    }

    /* renamed from: d */
    public void m32357d() {
        m32349g(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m32349g(int i) {
        SnackbarManager.m32328a().m32325a(this.f11657n, i);
    }

    @NonNull
    /* renamed from: a */
    public TSnackbar m32370a(Callback callback) {
        this.f11656m = callback;
        return this;
    }

    /* renamed from: e */
    public boolean m32354e() {
        return SnackbarManager.m32328a().m32316e(this.f11657n);
    }

    /* renamed from: f */
    public boolean m32352f() {
        return SnackbarManager.m32328a().m32315f(this.f11657n);
    }

    /* renamed from: g */
    final void m32350g() {
        if (this.f11654k.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f11654k.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0437c) {
                C1756a aVar = new C1756a();
                aVar.m17956b(0.1f);
                aVar.m17954c(0.6f);
                aVar.m17961a(0);
                aVar.m17958a(new SwipeDismissBehavior.AbstractC4227a() { // from class: com.androidadvance.topsnackbar.TSnackbar.5
                    @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC4227a
                    /* renamed from: a */
                    public void mo17173a(View view) {
                        TSnackbar.this.m32349g(0);
                    }

                    @Override // com.google.android.material.behavior.SwipeDismissBehavior.AbstractC4227a
                    /* renamed from: a */
                    public void mo17174a(int i) {
                        switch (i) {
                            case 0:
                                SnackbarManager.m32328a().m32317d(TSnackbar.this.f11657n);
                                return;
                            case 1:
                            case 2:
                                SnackbarManager.m32328a().m32318c(TSnackbar.this.f11657n);
                                return;
                            default:
                                return;
                        }
                    }
                });
                ((CoordinatorLayout.C0437c) layoutParams).m40377a(aVar);
            }
            this.f11652i.addView(this.f11654k);
        }
        this.f11654k.setOnAttachStateChangeListener(new SnackbarLayout.AbstractC1754a() { // from class: com.androidadvance.topsnackbar.TSnackbar.6
            @Override // com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.AbstractC1754a
            /* renamed from: a */
            public void mo32334a(View view) {
            }

            @Override // com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.AbstractC1754a
            /* renamed from: b */
            public void mo32333b(View view) {
                if (TSnackbar.this.m32352f()) {
                    TSnackbar.f11649f.post(new Runnable() { // from class: com.androidadvance.topsnackbar.TSnackbar.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TSnackbar.this.m32345i(3);
                        }
                    });
                }
            }
        });
        if (ViewCompat.m39035ag(this.f11654k)) {
            m32346i();
        } else {
            this.f11654k.setOnLayoutChangeListener(new SnackbarLayout.AbstractC1755b() { // from class: com.androidadvance.topsnackbar.TSnackbar.7
                @Override // com.androidadvance.topsnackbar.TSnackbar.SnackbarLayout.AbstractC1755b
                /* renamed from: a */
                public void mo32332a(View view, int i, int i2, int i3, int i4) {
                    TSnackbar.this.m32346i();
                    TSnackbar.this.f11654k.setOnLayoutChangeListener(null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m32346i() {
        if (Build.VERSION.SDK_INT >= 14) {
            SnackbarLayout snackbarLayout = this.f11654k;
            ViewCompat.m39013b(snackbarLayout, -snackbarLayout.getHeight());
            ViewCompat.m39112F(this.f11654k).m38568d(0.0f).m38579a(AnimationUtils.f11684b).m38581a(250L).m38578a(new ViewPropertyAnimatorListenerAdapter() { // from class: com.androidadvance.topsnackbar.TSnackbar.8
                @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                /* renamed from: a */
                public void mo32343a(View view) {
                    TSnackbar.this.f11654k.m32339a(70, 180);
                }

                @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                /* renamed from: b */
                public void mo32342b(View view) {
                    if (TSnackbar.this.f11656m != null) {
                        TSnackbar.this.f11656m.m32341a(TSnackbar.this);
                    }
                    SnackbarManager.m32328a().m32320b(TSnackbar.this.f11657n);
                }
            }).m38567e();
            return;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f11654k.getContext(), C1739R.anim.top_in);
        loadAnimation.setInterpolator(AnimationUtils.f11684b);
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
                if (TSnackbar.this.f11656m != null) {
                    TSnackbar.this.f11656m.m32341a(TSnackbar.this);
                }
                SnackbarManager.m32328a().m32320b(TSnackbar.this.f11657n);
            }
        });
        this.f11654k.startAnimation(loadAnimation);
    }

    /* renamed from: h */
    private void m32347h(final int i) {
        if (Build.VERSION.SDK_INT >= 14) {
            ViewCompat.m39112F(this.f11654k).m38568d(-this.f11654k.getHeight()).m38579a(AnimationUtils.f11684b).m38581a(250L).m38578a(new ViewPropertyAnimatorListenerAdapter() { // from class: com.androidadvance.topsnackbar.TSnackbar.10
                @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                /* renamed from: a */
                public void mo32343a(View view) {
                    TSnackbar.this.f11654k.m32335b(0, 180);
                }

                @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                /* renamed from: b */
                public void mo32342b(View view) {
                    TSnackbar.this.m32345i(i);
                }
            }).m38567e();
            return;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f11654k.getContext(), C1739R.anim.top_out);
        loadAnimation.setInterpolator(AnimationUtils.f11684b);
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
                TSnackbar.this.m32345i(i);
            }
        });
        this.f11654k.startAnimation(loadAnimation);
    }

    /* renamed from: f */
    final void m32351f(int i) {
        if (this.f11654k.getVisibility() != 0 || m32344j()) {
            m32345i(i);
        } else {
            m32347h(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m32345i(int i) {
        SnackbarManager.m32328a().m32326a(this.f11657n);
        Callback callback = this.f11656m;
        if (callback != null) {
            callback.m32340a(this, i);
        }
        ViewParent parent = this.f11654k.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f11654k);
        }
    }

    /* renamed from: j */
    private boolean m32344j() {
        ViewGroup.LayoutParams layoutParams = this.f11654k.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0437c) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0437c) layoutParams).m40373b();
            return (b instanceof SwipeDismissBehavior) && ((SwipeDismissBehavior) b).m17957b() != 0;
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static class SnackbarLayout extends LinearLayout {

        /* renamed from: a */
        private TextView f11676a;

        /* renamed from: b */
        private Button f11677b;

        /* renamed from: c */
        private int f11678c;

        /* renamed from: d */
        private int f11679d;

        /* renamed from: e */
        private AbstractC1755b f11680e;

        /* renamed from: f */
        private AbstractC1754a f11681f;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.androidadvance.topsnackbar.TSnackbar$SnackbarLayout$a */
        /* loaded from: classes.dex */
        public interface AbstractC1754a {
            /* renamed from: a */
            void mo32334a(View view);

            /* renamed from: b */
            void mo32333b(View view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.androidadvance.topsnackbar.TSnackbar$SnackbarLayout$b */
        /* loaded from: classes.dex */
        public interface AbstractC1755b {
            /* renamed from: a */
            void mo32332a(View view, int i, int i2, int i3, int i4);
        }

        public SnackbarLayout(Context context) {
            this(context, null);
        }

        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1739R.styleable.SnackbarLayout);
            this.f11678c = obtainStyledAttributes.getDimensionPixelSize(C1739R.styleable.SnackbarLayout_android_maxWidth, -1);
            this.f11679d = obtainStyledAttributes.getDimensionPixelSize(C1739R.styleable.SnackbarLayout_maxActionInlineWidth, -1);
            if (obtainStyledAttributes.hasValue(C1739R.styleable.SnackbarLayout_elevation)) {
                ViewCompat.m38961m(this, obtainStyledAttributes.getDimensionPixelSize(C1739R.styleable.SnackbarLayout_elevation, 0));
            }
            obtainStyledAttributes.recycle();
            setClickable(true);
            LayoutInflater.from(context).inflate(C1739R.C1742layout.tsnackbar_layout_include, this);
            ViewCompat.m38969j((View) this, 1);
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            this.f11676a = (TextView) findViewById(C1739R.C1741id.snackbar_text);
            this.f11677b = (Button) findViewById(C1739R.C1741id.snackbar_action);
        }

        TextView getMessageView() {
            return this.f11676a;
        }

        Button getActionView() {
            return this.f11677b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
            if (m32338a(1, r0, r0 - r1) != false) goto L_0x0062;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
            if (m32338a(0, r0, r0) != false) goto L_0x0062;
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
                int r0 = r7.f11678c
                if (r0 <= 0) goto L_0x0018
                int r0 = r7.getMeasuredWidth()
                int r1 = r7.f11678c
                if (r0 <= r1) goto L_0x0018
                r8 = 1073741824(0x40000000, float:2.0)
                int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
                super.onMeasure(r8, r9)
            L_0x0018:
                android.content.res.Resources r0 = r7.getResources()
                int r1 = com.androidadvance.topsnackbar.C1739R.dimen.design_snackbar_padding_vertical_2lines
                int r0 = r0.getDimensionPixelSize(r1)
                android.content.res.Resources r1 = r7.getResources()
                int r2 = com.androidadvance.topsnackbar.C1739R.dimen.design_snackbar_padding_vertical
                int r1 = r1.getDimensionPixelSize(r2)
                android.widget.TextView r2 = r7.f11676a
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
                int r5 = r7.f11679d
                if (r5 <= 0) goto L_0x0056
                android.widget.Button r5 = r7.f11677b
                int r5 = r5.getMeasuredWidth()
                int r6 = r7.f11679d
                if (r5 <= r6) goto L_0x0056
                int r1 = r0 - r1
                boolean r0 = r7.m32338a(r4, r0, r1)
                if (r0 == 0) goto L_0x0061
                goto L_0x0062
            L_0x0056:
                if (r2 == 0) goto L_0x0059
                goto L_0x005a
            L_0x0059:
                r0 = r1
            L_0x005a:
                boolean r0 = r7.m32338a(r3, r0, r0)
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
        void m32339a(int i, int i2) {
            ViewCompat.m39001c((View) this.f11676a, 0.0f);
            long j = i2;
            long j2 = i;
            ViewCompat.m39112F(this.f11676a).m38582a(1.0f).m38581a(j).m38573b(j2).m38567e();
            if (this.f11677b.getVisibility() == 0) {
                ViewCompat.m39001c((View) this.f11677b, 0.0f);
                ViewCompat.m39112F(this.f11677b).m38582a(1.0f).m38581a(j).m38573b(j2).m38567e();
            }
        }

        /* renamed from: b */
        void m32335b(int i, int i2) {
            ViewCompat.m39001c((View) this.f11676a, 1.0f);
            long j = i2;
            long j2 = i;
            ViewCompat.m39112F(this.f11676a).m38582a(0.0f).m38581a(j).m38573b(j2).m38567e();
            if (this.f11677b.getVisibility() == 0) {
                ViewCompat.m39001c((View) this.f11677b, 1.0f);
                ViewCompat.m39112F(this.f11677b).m38582a(0.0f).m38581a(j).m38573b(j2).m38567e();
            }
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            AbstractC1755b bVar;
            super.onLayout(z, i, i2, i3, i4);
            if (z && (bVar = this.f11680e) != null) {
                bVar.mo32332a(this, i, i2, i3, i4);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC1754a aVar = this.f11681f;
            if (aVar != null) {
                aVar.mo32334a(this);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            AbstractC1754a aVar = this.f11681f;
            if (aVar != null) {
                aVar.mo32333b(this);
            }
        }

        void setOnLayoutChangeListener(AbstractC1755b bVar) {
            this.f11680e = bVar;
        }

        void setOnAttachStateChangeListener(AbstractC1754a aVar) {
            this.f11681f = aVar;
        }

        /* renamed from: a */
        private boolean m32338a(int i, int i2, int i3) {
            boolean z;
            if (i != getOrientation()) {
                setOrientation(i);
                z = true;
            } else {
                z = false;
            }
            if (this.f11676a.getPaddingTop() == i2 && this.f11676a.getPaddingBottom() == i3) {
                return z;
            }
            m32337a(this.f11676a, i2, i3);
            return true;
        }

        /* renamed from: a */
        private static void m32337a(View view, int i, int i2) {
            if (ViewCompat.m39092Z(view)) {
                ViewCompat.m39010b(view, ViewCompat.m38941w(view), i, ViewCompat.m38940x(view), i2);
            } else {
                view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.androidadvance.topsnackbar.TSnackbar$a */
    /* loaded from: classes.dex */
    public final class C1756a extends SwipeDismissBehavior<SnackbarLayout> {
        C1756a() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: b */
        public boolean mo17169b(View view) {
            return view instanceof SnackbarLayout;
        }

        /* renamed from: a */
        public boolean mo17172a(CoordinatorLayout coordinatorLayout, SnackbarLayout snackbarLayout, MotionEvent motionEvent) {
            if (coordinatorLayout.m40432a(snackbarLayout, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 3) {
                    switch (actionMasked) {
                        case 0:
                            SnackbarManager.m32328a().m32318c(TSnackbar.this.f11657n);
                            break;
                    }
                }
                SnackbarManager.m32328a().m32317d(TSnackbar.this.f11657n);
            }
            return super.mo17172a(coordinatorLayout, (CoordinatorLayout) snackbarLayout, motionEvent);
        }
    }
}
