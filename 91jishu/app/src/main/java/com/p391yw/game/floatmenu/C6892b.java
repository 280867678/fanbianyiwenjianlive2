package com.p391yw.game.floatmenu;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import com.p391yw.game.floatmenu.FloatMenuView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.yw.game.floatmenu.b */
/* loaded from: classes2.dex */
public class C6892b {

    /* renamed from: A */
    private int f28704A;

    /* renamed from: B */
    private List<C6891a> f28705B;

    /* renamed from: C */
    private LinearLayout f28706C;

    /* renamed from: D */
    private LinearLayout f28707D;

    /* renamed from: E */
    private ValueAnimator f28708E;

    /* renamed from: F */
    private boolean f28709F;

    /* renamed from: G */
    private Drawable f28710G;

    /* renamed from: H */
    private boolean f28711H;

    /* renamed from: a */
    private int f28712a;

    /* renamed from: b */
    private float f28713b;

    /* renamed from: c */
    private float f28714c;

    /* renamed from: d */
    private float f28715d;

    /* renamed from: e */
    private float f28716e;

    /* renamed from: f */
    private float f28717f;

    /* renamed from: g */
    private float f28718g;

    /* renamed from: h */
    private int f28719h;

    /* renamed from: i */
    private WindowManager f28720i;

    /* renamed from: j */
    private WindowManager.LayoutParams f28721j;

    /* renamed from: k */
    private DotImageView f28722k;

    /* renamed from: l */
    private CountDownTimer f28723l;

    /* renamed from: m */
    private Handler f28724m;

    /* renamed from: n */
    private Interpolator f28725n;

    /* renamed from: o */
    private boolean f28726o;

    /* renamed from: p */
    private int f28727p;

    /* renamed from: q */
    private Runnable f28728q;

    /* renamed from: r */
    private View.OnTouchListener f28729r;

    /* renamed from: s */
    private View.OnTouchListener f28730s;

    /* renamed from: t */
    private int f28731t;

    /* renamed from: u */
    private boolean f28732u;

    /* renamed from: v */
    private boolean f28733v;

    /* renamed from: w */
    private Bitmap f28734w;

    /* renamed from: x */
    private Context f28735x;

    /* renamed from: y */
    private FloatMenuView.AbstractC6890d f28736y;

    /* renamed from: z */
    private int f28737z;

    /* renamed from: com.yw.game.floatmenu.b$a */
    /* loaded from: classes2.dex */
    public class C6893a implements Animator.AnimatorListener {
        C6893a() {
            C6892b.this = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!C6892b.this.f28726o) {
                C6892b.this.f28723l.start();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.b$b */
    /* loaded from: classes2.dex */
    public class RunnableC6894b implements Runnable {
        RunnableC6894b() {
            C6892b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6892b.this.f28726o = true;
            C6892b.this.m2496w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.b$c */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC6895c implements View.OnTouchListener {
        View$OnTouchListenerC6895c() {
            C6892b.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            C6892b.this.f28726o = false;
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.b$d */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC6896d implements View.OnTouchListener {
        View$OnTouchListenerC6896d() {
            C6892b.this = r1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
            if (r3 != 3) goto L8;
         */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        C6892b.this.m2533B(motionEvent);
                    }
                }
                C6892b.this.m2532C();
            } else {
                C6892b.this.m2534A(motionEvent);
            }
            return true;
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC6897e implements View.OnClickListener {
        View$OnClickListenerC6897e() {
            C6892b.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6892b.this.f28709F) {
                try {
                    C6892b.this.f28720i.removeViewImmediate(C6892b.this.f28707D);
                    C6892b.this.f28720i.addView(C6892b.this.f28722k, C6892b.this.f28721j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C6892b.this.f28709F = false;
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$f */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC6898f implements View.OnClickListener {
        View$OnClickListenerC6898f() {
            C6892b.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6892b.this.f28709F) {
                try {
                    C6892b.this.f28720i.removeViewImmediate(C6892b.this.f28706C);
                    C6892b.this.f28720i.addView(C6892b.this.f28722k, C6892b.this.f28721j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C6892b.this.f28709F = false;
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$g */
    /* loaded from: classes2.dex */
    public class CountDownTimerC6899g extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC6899g(long j, long j2) {
            super(j, j2);
            C6892b.this = r1;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (C6892b.this.f28709F) {
                C6892b.this.f28723l.cancel();
            } else if (C6892b.this.f28726o) {
            } else {
                if (C6892b.this.f28704A == 0) {
                    C6892b.this.f28722k.setStatus(1);
                } else {
                    C6892b.this.f28722k.setStatus(2);
                }
                C6892b.this.f28722k.setDrawDarkBg(true);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (C6892b.this.f28709F) {
                C6892b.this.f28723l.cancel();
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$h */
    /* loaded from: classes2.dex */
    public class C6900h implements FloatMenuView.AbstractC6890d {
        C6900h() {
            C6892b.this = r1;
        }

        @Override // com.p391yw.game.floatmenu.FloatMenuView.AbstractC6890d
        /* renamed from: a */
        public void mo2492a(int i, String str) {
            C6892b.this.f28736y.mo2492a(i, str);
        }

        @Override // com.p391yw.game.floatmenu.FloatMenuView.AbstractC6890d
        public void dismiss() {
            C6892b.this.f28722k.setDrawDarkBg(true);
            C6892b.this.f28736y.dismiss();
            C6892b.this.f28723l.start();
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$i */
    /* loaded from: classes2.dex */
    public class C6901i implements ValueAnimator.AnimatorUpdateListener {
        C6901i() {
            C6892b.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C6892b.this.f28727p = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            C6892b.this.f28724m.post(C6892b.this.f28728q);
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$j */
    /* loaded from: classes2.dex */
    public class C6902j implements Animator.AnimatorListener {
        C6902j() {
            C6892b.this = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (Math.abs(C6892b.this.f28721j.x) < 0) {
                C6892b.this.f28721j.x = 0;
            } else if (Math.abs(C6892b.this.f28721j.x) > C6892b.this.f28719h) {
                C6892b.this.f28721j.x = C6892b.this.f28719h;
            }
            C6892b.this.m2519P();
            C6892b.this.f28726o = false;
            C6892b.this.f28722k.m2561m(false, 0.0f, true);
            C6892b.this.f28723l.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (Math.abs(C6892b.this.f28721j.x) < 0) {
                C6892b.this.f28721j.x = 0;
            } else if (Math.abs(C6892b.this.f28721j.x) > C6892b.this.f28719h) {
                C6892b.this.f28721j.x = C6892b.this.f28719h;
            }
            C6892b.this.m2519P();
            C6892b.this.f28726o = false;
            C6892b.this.f28722k.m2561m(false, 0.0f, true);
            C6892b.this.f28723l.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$k */
    /* loaded from: classes2.dex */
    public static final class C6903k {

        /* renamed from: a */
        private int f28748a;

        /* renamed from: b */
        private boolean f28749b;

        /* renamed from: c */
        private boolean f28750c;

        /* renamed from: d */
        private Bitmap f28751d;

        /* renamed from: e */
        private int f28752e;

        /* renamed from: f */
        private List<C6891a> f28753f = new ArrayList();

        /* renamed from: g */
        private Context f28754g;

        /* renamed from: h */
        private FloatMenuView.AbstractC6890d f28755h;

        /* renamed from: i */
        private Drawable f28756i;

        /* renamed from: j */
        public C6903k m2482j(int i) {
            this.f28748a = i;
            return this;
        }

        /* renamed from: k */
        public C6903k m2481k(int i) {
            this.f28752e = i;
            return this;
        }

        /* renamed from: l */
        public C6903k m2480l(boolean z) {
            this.f28750c = z;
            return this;
        }

        /* renamed from: m */
        public C6903k m2479m(boolean z) {
            this.f28749b = z;
            return this;
        }

        /* renamed from: n */
        public C6903k m2478n(Bitmap bitmap) {
            this.f28751d = bitmap;
            return this;
        }

        /* renamed from: o */
        public C6903k m2477o(Drawable drawable) {
            this.f28756i = drawable;
            return this;
        }

        /* renamed from: p */
        public C6903k m2476p(List<C6891a> list) {
            this.f28753f = list;
            return this;
        }

        /* renamed from: q */
        public C6892b m2475q(FloatMenuView.AbstractC6890d abstractC6890d) {
            this.f28755h = abstractC6890d;
            return new C6892b(this, null);
        }

        /* renamed from: r */
        public C6903k m2474r(Activity activity) {
            this.f28754g = activity;
            return this;
        }
    }

    private C6892b(C6903k c6903k) {
        this.f28724m = new Handler(Looper.getMainLooper());
        this.f28725n = new LinearInterpolator();
        this.f28726o = false;
        this.f28728q = new RunnableC6894b();
        this.f28729r = new View$OnTouchListenerC6895c();
        this.f28730s = new View$OnTouchListenerC6896d();
        this.f28731t = -1776671;
        this.f28737z = 1;
        this.f28704A = 1;
        this.f28705B = new ArrayList();
        this.f28709F = false;
        this.f28711H = true;
        this.f28731t = c6903k.f28748a;
        this.f28732u = c6903k.f28749b;
        this.f28733v = c6903k.f28750c;
        this.f28734w = c6903k.f28751d;
        this.f28735x = c6903k.f28754g;
        this.f28736y = c6903k.f28755h;
        this.f28737z = c6903k.f28752e;
        this.f28705B = c6903k.f28753f;
        this.f28710G = c6903k.f28756i;
        if (this.f28734w != null) {
            if (this.f28705B.isEmpty()) {
                throw new IllegalArgumentException("At least one menu item!");
            }
            m2526I();
            m2525J();
            m2527H();
            return;
        }
        throw new IllegalArgumentException("No logo found,you can setLogo/showWithLogo to set a FloatLogo ");
    }

    /* synthetic */ C6892b(C6903k c6903k, RunnableC6894b runnableC6894b) {
        this(c6903k);
    }

    /* renamed from: A */
    public void m2534A(MotionEvent motionEvent) {
        this.f28726o = false;
        this.f28723l.cancel();
        if (this.f28722k.getStatus() != 0) {
            this.f28722k.setStatus(0);
        }
        DotImageView dotImageView = this.f28722k;
        if (!dotImageView.f28657r) {
            dotImageView.setDrawDarkBg(true);
        }
        if (this.f28722k.getStatus() != 0) {
            this.f28722k.setStatus(0);
        }
        this.f28717f = motionEvent.getX();
        this.f28718g = motionEvent.getY();
        this.f28715d = motionEvent.getRawX();
        this.f28716e = motionEvent.getRawY();
        this.f28713b = motionEvent.getRawX();
        this.f28714c = motionEvent.getRawY();
    }

    /* renamed from: B */
    public void m2533B(MotionEvent motionEvent) {
        this.f28713b = motionEvent.getRawX();
        this.f28714c = motionEvent.getRawY();
        if (Math.abs(this.f28713b - this.f28715d) <= this.f28722k.getWidth() / 4 && Math.abs(this.f28714c - this.f28716e) <= this.f28722k.getWidth() / 4) {
            this.f28726o = false;
            this.f28722k.m2561m(false, 0.0f, true);
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f28721j;
        layoutParams.x = (int) (this.f28713b - this.f28717f);
        layoutParams.y = ((int) (this.f28714c - this.f28718g)) - (this.f28722k.getHeight() / 2);
        m2519P();
        double d = this.f28719h / 2;
        this.f28722k.m2561m(this.f28726o, (float) ((d - Math.abs(this.f28721j.x - d)) / d), false);
    }

    /* renamed from: C */
    public void m2532C() {
        if (this.f28713b < this.f28719h / 2) {
            this.f28704A = 0;
        } else {
            this.f28704A = 1;
        }
        if (this.f28708E == null) {
            ValueAnimator ofInt = ValueAnimator.ofInt(64);
            this.f28708E = ofInt;
            ofInt.setInterpolator(this.f28725n);
            this.f28708E.setDuration(1000L);
            this.f28708E.addUpdateListener(new C6901i());
            this.f28708E.addListener(new C6902j());
        }
        if (!this.f28708E.isRunning()) {
            this.f28708E.start();
        }
        if (Math.abs(this.f28713b - this.f28715d) > this.f28722k.getWidth() / 5 || Math.abs(this.f28714c - this.f28716e) > this.f28722k.getHeight() / 5) {
            this.f28726o = false;
        } else {
            m2524K();
        }
    }

    /* renamed from: D */
    private void m2531D() {
        DotImageView dotImageView = new DotImageView(this.f28735x, this.f28734w);
        dotImageView.setLayoutParams(new WindowManager.LayoutParams(m2494y(50.0f, this.f28735x), m2494y(50.0f, this.f28735x)));
        dotImageView.setDrawNum(this.f28732u);
        dotImageView.setDrawDarkBg(false);
        LinearLayout linearLayout = new LinearLayout(this.f28735x);
        this.f28707D = linearLayout;
        linearLayout.setOrientation(0);
        this.f28707D.setGravity(17);
        this.f28707D.setLayoutParams(new LinearLayout.LayoutParams(-2, m2494y(50.0f, this.f28735x)));
        this.f28707D.setBackgroundDrawable(this.f28710G);
        FloatMenuView m2543a = new FloatMenuView.C6888b(this.f28735x).m2539e(this.f28705B).m2541c(0).m2540d(this.f28733v).m2537g(3).m2538f(0).m2542b(this.f28732u).m2543a();
        m2521N(m2543a);
        this.f28707D.addView(dotImageView);
        this.f28707D.addView(m2543a);
        dotImageView.setOnClickListener(new View$OnClickListenerC6897e());
    }

    /* renamed from: E */
    private void m2530E() {
        DotImageView dotImageView = new DotImageView(this.f28735x, this.f28734w);
        dotImageView.setLayoutParams(new WindowManager.LayoutParams(m2494y(50.0f, this.f28735x), m2494y(50.0f, this.f28735x)));
        dotImageView.setDrawNum(this.f28732u);
        dotImageView.setDrawDarkBg(false);
        dotImageView.setOnClickListener(new View$OnClickListenerC6898f());
        LinearLayout linearLayout = new LinearLayout(this.f28735x);
        this.f28706C = linearLayout;
        linearLayout.setOrientation(0);
        this.f28706C.setGravity(17);
        this.f28706C.setLayoutParams(new LinearLayout.LayoutParams(-2, m2494y(50.0f, this.f28735x)));
        this.f28706C.setBackgroundDrawable(this.f28710G);
        FloatMenuView m2543a = new FloatMenuView.C6888b(this.f28735x).m2539e(this.f28705B).m2541c(0).m2540d(this.f28733v).m2537g(4).m2538f(0).m2542b(this.f28732u).m2543a();
        m2521N(m2543a);
        this.f28706C.addView(m2543a);
        this.f28706C.addView(dotImageView);
    }

    /* renamed from: F */
    private int m2529F(String str, int i) {
        try {
            return this.f28735x.getSharedPreferences("qdloginsdk", 0).getInt(str, i);
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    /* renamed from: H */
    private void m2527H() {
        m2531D();
        m2530E();
        DotImageView dotImageView = new DotImageView(this.f28735x, this.f28734w);
        this.f28722k = dotImageView;
        dotImageView.setLayoutParams(new WindowManager.LayoutParams(m2494y(50.0f, this.f28735x), m2494y(50.0f, this.f28735x)));
        this.f28722k.setDrawNum(this.f28732u);
        this.f28722k.setBgColor(this.f28731t);
        this.f28722k.setDrawDarkBg(true);
        m2497v();
        m2493z();
        try {
            this.f28720i.addView(this.f28722k, this.f28721j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: I */
    private void m2526I() {
        if (this.f28735x instanceof Activity) {
            Log.e("", "传入的上下文是activity");
            this.f28720i = ((Activity) this.f28735x).getWindowManager();
            this.f28711H = false;
        } else {
            Log.e("", "传入的上下文不是activity");
            this.f28711H = true;
            this.f28720i = (WindowManager) this.f28735x.getSystemService("window");
        }
        this.f28719h = this.f28720i.getDefaultDisplay().getWidth();
        int height = this.f28720i.getDefaultDisplay().getHeight();
        this.f28712a = m2494y(25.0f, this.f28735x);
        this.f28721j = new WindowManager.LayoutParams();
        if (this.f28711H) {
            Log.e("", "传入的上下文不是activity");
            int i = Build.VERSION.SDK_INT;
            if (i < 19 || i > 23) {
                this.f28721j.type = 2002;
            } else {
                this.f28721j.type = 2005;
            }
        }
        WindowManager.LayoutParams layoutParams = this.f28721j;
        layoutParams.format = 1;
        layoutParams.gravity = 51;
        layoutParams.flags = 264;
        this.f28704A = m2529F("hintLocation", this.f28737z);
        int i2 = ((height - this.f28712a) / 2) / 3;
        int m2529F = m2529F("locationY", i2);
        if (this.f28704A == 0) {
            this.f28721j.x = 0;
        } else {
            this.f28721j.x = this.f28719h;
        }
        if (m2529F == 0 || m2529F == i2) {
            this.f28721j.y = i2;
        } else {
            this.f28721j.y = m2529F;
        }
        WindowManager.LayoutParams layoutParams2 = this.f28721j;
        layoutParams2.alpha = 1.0f;
        layoutParams2.width = -2;
        layoutParams2.height = -2;
    }

    /* renamed from: J */
    private void m2525J() {
        this.f28723l = new CountDownTimerC6899g(2000L, 10L);
    }

    /* renamed from: K */
    private void m2524K() {
        WindowManager windowManager;
        LinearLayout linearLayout;
        WindowManager.LayoutParams layoutParams;
        if (this.f28726o) {
            return;
        }
        if (this.f28709F) {
            this.f28722k.setDrawDarkBg(true);
            if (this.f28709F) {
                try {
                    this.f28720i.removeViewImmediate(this.f28704A == 0 ? this.f28707D : this.f28706C);
                    this.f28720i.addView(this.f28722k, this.f28721j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.f28709F = false;
            }
            this.f28723l.start();
            return;
        }
        this.f28722k.setDrawDarkBg(false);
        try {
            this.f28720i.removeViewImmediate(this.f28722k);
            if (this.f28704A == 1) {
                windowManager = this.f28720i;
                linearLayout = this.f28706C;
                layoutParams = this.f28721j;
            } else {
                windowManager = this.f28720i;
                linearLayout = this.f28707D;
                layoutParams = this.f28721j;
            }
            windowManager.addView(linearLayout, layoutParams);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f28709F = true;
        this.f28723l.cancel();
    }

    /* renamed from: M */
    private void m2522M(int i) {
        this.f28722k.m2562l(i, new C6893a());
    }

    /* renamed from: N */
    private void m2521N(FloatMenuView floatMenuView) {
        floatMenuView.setOnMenuClickListener(new C6900h());
    }

    /* renamed from: P */
    public void m2519P() {
        this.f28726o = true;
        try {
            if (this.f28709F) {
                return;
            }
            if (this.f28721j.y - (this.f28722k.getHeight() / 2) <= 0) {
                this.f28721j.y = this.f28712a;
                this.f28726o = true;
            }
            this.f28720i.updateViewLayout(this.f28722k, this.f28721j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: v */
    private void m2497v() {
        int i = 0;
        for (C6891a c6891a : this.f28705B) {
            if (!TextUtils.isEmpty(c6891a.m2536a())) {
                i += Integer.parseInt(c6891a.m2536a());
            }
        }
        this.f28722k.setDrawNum(this.f28732u);
        m2522M(i);
    }

    /* renamed from: w */
    public void m2496w() {
        WindowManager.LayoutParams layoutParams = this.f28721j;
        int i = layoutParams.x;
        if (i > 0 && i < this.f28719h) {
            layoutParams.x = this.f28704A == 0 ? i - this.f28727p : i + this.f28727p;
            m2519P();
            double d = this.f28719h / 2;
            this.f28722k.m2561m(this.f28726o, (float) ((d - Math.abs(this.f28721j.x - d)) / d), true);
            return;
        }
        if (Math.abs(i) < 0) {
            this.f28721j.x = 0;
        } else {
            int abs = Math.abs(this.f28721j.x);
            int i2 = this.f28719h;
            if (abs > i2) {
                this.f28721j.x = i2;
            }
        }
        if (this.f28708E.isRunning()) {
            this.f28708E.cancel();
        }
        m2519P();
        this.f28726o = false;
    }

    /* renamed from: y */
    public static int m2494y(float f, Context context) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: z */
    private void m2493z() {
        this.f28722k.setOnTouchListener(this.f28730s);
    }

    /* renamed from: G */
    public void m2528G() {
        m2495x();
    }

    /* renamed from: L */
    public void m2523L(String str, int i) {
        try {
            SharedPreferences.Editor edit = this.f28735x.getSharedPreferences("qdloginsdk", 0).edit();
            edit.putInt(str, i);
            edit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: O */
    public void m2520O() {
        WindowManager.LayoutParams layoutParams;
        DotImageView dotImageView;
        try {
            WindowManager windowManager = this.f28720i;
            if (windowManager != null && (layoutParams = this.f28721j) != null && (dotImageView = this.f28722k) != null) {
                windowManager.addView(dotImageView, layoutParams);
            }
            CountDownTimer countDownTimer = this.f28723l;
            if (countDownTimer == null) {
                m2525J();
                countDownTimer = this.f28723l;
            }
            countDownTimer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: x */
    public void m2495x() {
        WindowManager windowManager;
        View view;
        m2523L("hintLocation", this.f28704A);
        m2523L("locationY", this.f28721j.y);
        this.f28722k.clearAnimation();
        try {
            this.f28723l.cancel();
            if (this.f28709F) {
                windowManager = this.f28720i;
                view = this.f28704A == 0 ? this.f28707D : this.f28706C;
            } else {
                windowManager = this.f28720i;
                view = this.f28722k;
            }
            windowManager.removeViewImmediate(view);
            this.f28709F = false;
            this.f28726o = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
