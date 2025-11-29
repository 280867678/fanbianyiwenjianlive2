package com.p396yw.game.floatmenu;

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
import com.p396yw.game.floatmenu.FloatMenuView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.yw.game.floatmenu.b */
/* loaded from: classes2.dex */
public class C7234b {

    /* renamed from: A */
    private int f29462A;

    /* renamed from: B */
    private List<C7233a> f29463B;

    /* renamed from: C */
    private LinearLayout f29464C;

    /* renamed from: D */
    private LinearLayout f29465D;

    /* renamed from: E */
    private ValueAnimator f29466E;

    /* renamed from: F */
    private boolean f29467F;

    /* renamed from: G */
    private Drawable f29468G;

    /* renamed from: H */
    private boolean f29469H;

    /* renamed from: a */
    private int f29470a;

    /* renamed from: b */
    private float f29471b;

    /* renamed from: c */
    private float f29472c;

    /* renamed from: d */
    private float f29473d;

    /* renamed from: e */
    private float f29474e;

    /* renamed from: f */
    private float f29475f;

    /* renamed from: g */
    private float f29476g;

    /* renamed from: h */
    private int f29477h;

    /* renamed from: i */
    private WindowManager f29478i;

    /* renamed from: j */
    private WindowManager.LayoutParams f29479j;

    /* renamed from: k */
    private DotImageView f29480k;

    /* renamed from: l */
    private CountDownTimer f29481l;

    /* renamed from: m */
    private Handler f29482m;

    /* renamed from: n */
    private Interpolator f29483n;

    /* renamed from: o */
    private boolean f29484o;

    /* renamed from: p */
    private int f29485p;

    /* renamed from: q */
    private Runnable f29486q;

    /* renamed from: r */
    private View.OnTouchListener f29487r;

    /* renamed from: s */
    private View.OnTouchListener f29488s;

    /* renamed from: t */
    private int f29489t;

    /* renamed from: u */
    private boolean f29490u;

    /* renamed from: v */
    private boolean f29491v;

    /* renamed from: w */
    private Bitmap f29492w;

    /* renamed from: x */
    private Context f29493x;

    /* renamed from: y */
    private FloatMenuView.AbstractC7232d f29494y;

    /* renamed from: z */
    private int f29495z;

    /* renamed from: com.yw.game.floatmenu.b$a */
    /* loaded from: classes2.dex */
    public class C7235a implements Animator.AnimatorListener {
        C7235a() {
            C7234b.this = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!C7234b.this.f29484o) {
                C7234b.this.f29481l.start();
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
    public class RunnableC7236b implements Runnable {
        RunnableC7236b() {
            C7234b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7234b.this.f29484o = true;
            C7234b.this.m2625w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.b$c */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC7237c implements View.OnTouchListener {
        View$OnTouchListenerC7237c() {
            C7234b.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            C7234b.this.f29484o = false;
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.b$d */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC7238d implements View.OnTouchListener {
        View$OnTouchListenerC7238d() {
            C7234b.this = r1;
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
                        C7234b.this.m2662B(motionEvent);
                    }
                }
                C7234b.this.m2661C();
            } else {
                C7234b.this.m2663A(motionEvent);
            }
            return true;
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC7239e implements View.OnClickListener {
        View$OnClickListenerC7239e() {
            C7234b.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7234b.this.f29467F) {
                try {
                    C7234b.this.f29478i.removeViewImmediate(C7234b.this.f29465D);
                    C7234b.this.f29478i.addView(C7234b.this.f29480k, C7234b.this.f29479j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C7234b.this.f29467F = false;
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$f */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC7240f implements View.OnClickListener {
        View$OnClickListenerC7240f() {
            C7234b.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7234b.this.f29467F) {
                try {
                    C7234b.this.f29478i.removeViewImmediate(C7234b.this.f29464C);
                    C7234b.this.f29478i.addView(C7234b.this.f29480k, C7234b.this.f29479j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C7234b.this.f29467F = false;
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$g */
    /* loaded from: classes2.dex */
    public class CountDownTimerC7241g extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC7241g(long j, long j2) {
            super(j, j2);
            C7234b.this = r1;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (C7234b.this.f29467F) {
                C7234b.this.f29481l.cancel();
            } else if (C7234b.this.f29484o) {
            } else {
                if (C7234b.this.f29462A == 0) {
                    C7234b.this.f29480k.setStatus(1);
                } else {
                    C7234b.this.f29480k.setStatus(2);
                }
                C7234b.this.f29480k.setDrawDarkBg(true);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (C7234b.this.f29467F) {
                C7234b.this.f29481l.cancel();
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$h */
    /* loaded from: classes2.dex */
    public class C7242h implements FloatMenuView.AbstractC7232d {
        C7242h() {
            C7234b.this = r1;
        }

        @Override // com.p396yw.game.floatmenu.FloatMenuView.AbstractC7232d
        /* renamed from: a */
        public void mo2621a(int i, String str) {
            C7234b.this.f29494y.mo2621a(i, str);
        }

        @Override // com.p396yw.game.floatmenu.FloatMenuView.AbstractC7232d
        public void dismiss() {
            C7234b.this.f29480k.setDrawDarkBg(true);
            C7234b.this.f29494y.dismiss();
            C7234b.this.f29481l.start();
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$i */
    /* loaded from: classes2.dex */
    public class C7243i implements ValueAnimator.AnimatorUpdateListener {
        C7243i() {
            C7234b.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C7234b.this.f29485p = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            C7234b.this.f29482m.post(C7234b.this.f29486q);
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$j */
    /* loaded from: classes2.dex */
    public class C7244j implements Animator.AnimatorListener {
        C7244j() {
            C7234b.this = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (Math.abs(C7234b.this.f29479j.x) < 0) {
                C7234b.this.f29479j.x = 0;
            } else if (Math.abs(C7234b.this.f29479j.x) > C7234b.this.f29477h) {
                C7234b.this.f29479j.x = C7234b.this.f29477h;
            }
            C7234b.this.m2648P();
            C7234b.this.f29484o = false;
            C7234b.this.f29480k.m2690m(false, 0.0f, true);
            C7234b.this.f29481l.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (Math.abs(C7234b.this.f29479j.x) < 0) {
                C7234b.this.f29479j.x = 0;
            } else if (Math.abs(C7234b.this.f29479j.x) > C7234b.this.f29477h) {
                C7234b.this.f29479j.x = C7234b.this.f29477h;
            }
            C7234b.this.m2648P();
            C7234b.this.f29484o = false;
            C7234b.this.f29480k.m2690m(false, 0.0f, true);
            C7234b.this.f29481l.start();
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
    public static final class C7245k {

        /* renamed from: a */
        private int f29506a;

        /* renamed from: b */
        private boolean f29507b;

        /* renamed from: c */
        private boolean f29508c;

        /* renamed from: d */
        private Bitmap f29509d;

        /* renamed from: e */
        private int f29510e;

        /* renamed from: f */
        private List<C7233a> f29511f = new ArrayList();

        /* renamed from: g */
        private Context f29512g;

        /* renamed from: h */
        private FloatMenuView.AbstractC7232d f29513h;

        /* renamed from: i */
        private Drawable f29514i;

        /* renamed from: j */
        public C7245k m2611j(int i) {
            this.f29506a = i;
            return this;
        }

        /* renamed from: k */
        public C7245k m2610k(int i) {
            this.f29510e = i;
            return this;
        }

        /* renamed from: l */
        public C7245k m2609l(boolean z) {
            this.f29508c = z;
            return this;
        }

        /* renamed from: m */
        public C7245k m2608m(boolean z) {
            this.f29507b = z;
            return this;
        }

        /* renamed from: n */
        public C7245k m2607n(Bitmap bitmap) {
            this.f29509d = bitmap;
            return this;
        }

        /* renamed from: o */
        public C7245k m2606o(Drawable drawable) {
            this.f29514i = drawable;
            return this;
        }

        /* renamed from: p */
        public C7245k m2605p(List<C7233a> list) {
            this.f29511f = list;
            return this;
        }

        /* renamed from: q */
        public C7234b m2604q(FloatMenuView.AbstractC7232d abstractC7232d) {
            this.f29513h = abstractC7232d;
            return new C7234b(this, null);
        }

        /* renamed from: r */
        public C7245k m2603r(Activity activity) {
            this.f29512g = activity;
            return this;
        }
    }

    private C7234b(C7245k c7245k) {
        this.f29482m = new Handler(Looper.getMainLooper());
        this.f29483n = new LinearInterpolator();
        this.f29484o = false;
        this.f29486q = new RunnableC7236b();
        this.f29487r = new View$OnTouchListenerC7237c();
        this.f29488s = new View$OnTouchListenerC7238d();
        this.f29489t = -1776671;
        this.f29495z = 1;
        this.f29462A = 1;
        this.f29463B = new ArrayList();
        this.f29467F = false;
        this.f29469H = true;
        this.f29489t = c7245k.f29506a;
        this.f29490u = c7245k.f29507b;
        this.f29491v = c7245k.f29508c;
        this.f29492w = c7245k.f29509d;
        this.f29493x = c7245k.f29512g;
        this.f29494y = c7245k.f29513h;
        this.f29495z = c7245k.f29510e;
        this.f29463B = c7245k.f29511f;
        this.f29468G = c7245k.f29514i;
        if (this.f29492w != null) {
            if (this.f29463B.isEmpty()) {
                throw new IllegalArgumentException("At least one menu item!");
            }
            m2655I();
            m2654J();
            m2656H();
            return;
        }
        throw new IllegalArgumentException("No logo found,you can setLogo/showWithLogo to set a FloatLogo ");
    }

    /* synthetic */ C7234b(C7245k c7245k, RunnableC7236b runnableC7236b) {
        this(c7245k);
    }

    /* renamed from: A */
    public void m2663A(MotionEvent motionEvent) {
        this.f29484o = false;
        this.f29481l.cancel();
        if (this.f29480k.getStatus() != 0) {
            this.f29480k.setStatus(0);
        }
        DotImageView dotImageView = this.f29480k;
        if (!dotImageView.f29415r) {
            dotImageView.setDrawDarkBg(true);
        }
        if (this.f29480k.getStatus() != 0) {
            this.f29480k.setStatus(0);
        }
        this.f29475f = motionEvent.getX();
        this.f29476g = motionEvent.getY();
        this.f29473d = motionEvent.getRawX();
        this.f29474e = motionEvent.getRawY();
        this.f29471b = motionEvent.getRawX();
        this.f29472c = motionEvent.getRawY();
    }

    /* renamed from: B */
    public void m2662B(MotionEvent motionEvent) {
        this.f29471b = motionEvent.getRawX();
        this.f29472c = motionEvent.getRawY();
        if (Math.abs(this.f29471b - this.f29473d) <= this.f29480k.getWidth() / 4 && Math.abs(this.f29472c - this.f29474e) <= this.f29480k.getWidth() / 4) {
            this.f29484o = false;
            this.f29480k.m2690m(false, 0.0f, true);
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f29479j;
        layoutParams.x = (int) (this.f29471b - this.f29475f);
        layoutParams.y = ((int) (this.f29472c - this.f29476g)) - (this.f29480k.getHeight() / 2);
        m2648P();
        double d = this.f29477h / 2;
        this.f29480k.m2690m(this.f29484o, (float) ((d - Math.abs(this.f29479j.x - d)) / d), false);
    }

    /* renamed from: C */
    public void m2661C() {
        if (this.f29471b < this.f29477h / 2) {
            this.f29462A = 0;
        } else {
            this.f29462A = 1;
        }
        if (this.f29466E == null) {
            ValueAnimator ofInt = ValueAnimator.ofInt(64);
            this.f29466E = ofInt;
            ofInt.setInterpolator(this.f29483n);
            this.f29466E.setDuration(1000L);
            this.f29466E.addUpdateListener(new C7243i());
            this.f29466E.addListener(new C7244j());
        }
        if (!this.f29466E.isRunning()) {
            this.f29466E.start();
        }
        if (Math.abs(this.f29471b - this.f29473d) > this.f29480k.getWidth() / 5 || Math.abs(this.f29472c - this.f29474e) > this.f29480k.getHeight() / 5) {
            this.f29484o = false;
        } else {
            m2653K();
        }
    }

    /* renamed from: D */
    private void m2660D() {
        DotImageView dotImageView = new DotImageView(this.f29493x, this.f29492w);
        dotImageView.setLayoutParams(new WindowManager.LayoutParams(m2623y(50.0f, this.f29493x), m2623y(50.0f, this.f29493x)));
        dotImageView.setDrawNum(this.f29490u);
        dotImageView.setDrawDarkBg(false);
        LinearLayout linearLayout = new LinearLayout(this.f29493x);
        this.f29465D = linearLayout;
        linearLayout.setOrientation(0);
        this.f29465D.setGravity(17);
        this.f29465D.setLayoutParams(new LinearLayout.LayoutParams(-2, m2623y(50.0f, this.f29493x)));
        this.f29465D.setBackgroundDrawable(this.f29468G);
        FloatMenuView m2672a = new FloatMenuView.C7230b(this.f29493x).m2668e(this.f29463B).m2670c(0).m2669d(this.f29491v).m2666g(3).m2667f(0).m2671b(this.f29490u).m2672a();
        m2650N(m2672a);
        this.f29465D.addView(dotImageView);
        this.f29465D.addView(m2672a);
        dotImageView.setOnClickListener(new View$OnClickListenerC7239e());
    }

    /* renamed from: E */
    private void m2659E() {
        DotImageView dotImageView = new DotImageView(this.f29493x, this.f29492w);
        dotImageView.setLayoutParams(new WindowManager.LayoutParams(m2623y(50.0f, this.f29493x), m2623y(50.0f, this.f29493x)));
        dotImageView.setDrawNum(this.f29490u);
        dotImageView.setDrawDarkBg(false);
        dotImageView.setOnClickListener(new View$OnClickListenerC7240f());
        LinearLayout linearLayout = new LinearLayout(this.f29493x);
        this.f29464C = linearLayout;
        linearLayout.setOrientation(0);
        this.f29464C.setGravity(17);
        this.f29464C.setLayoutParams(new LinearLayout.LayoutParams(-2, m2623y(50.0f, this.f29493x)));
        this.f29464C.setBackgroundDrawable(this.f29468G);
        FloatMenuView m2672a = new FloatMenuView.C7230b(this.f29493x).m2668e(this.f29463B).m2670c(0).m2669d(this.f29491v).m2666g(4).m2667f(0).m2671b(this.f29490u).m2672a();
        m2650N(m2672a);
        this.f29464C.addView(m2672a);
        this.f29464C.addView(dotImageView);
    }

    /* renamed from: F */
    private int m2658F(String str, int i) {
        try {
            return this.f29493x.getSharedPreferences("qdloginsdk", 0).getInt(str, i);
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    /* renamed from: H */
    private void m2656H() {
        m2660D();
        m2659E();
        DotImageView dotImageView = new DotImageView(this.f29493x, this.f29492w);
        this.f29480k = dotImageView;
        dotImageView.setLayoutParams(new WindowManager.LayoutParams(m2623y(50.0f, this.f29493x), m2623y(50.0f, this.f29493x)));
        this.f29480k.setDrawNum(this.f29490u);
        this.f29480k.setBgColor(this.f29489t);
        this.f29480k.setDrawDarkBg(true);
        m2626v();
        m2622z();
        try {
            this.f29478i.addView(this.f29480k, this.f29479j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: I */
    private void m2655I() {
        if (this.f29493x instanceof Activity) {
            Log.e("", "传入的上下文是activity");
            this.f29478i = ((Activity) this.f29493x).getWindowManager();
            this.f29469H = false;
        } else {
            Log.e("", "传入的上下文不是activity");
            this.f29469H = true;
            this.f29478i = (WindowManager) this.f29493x.getSystemService("window");
        }
        this.f29477h = this.f29478i.getDefaultDisplay().getWidth();
        int height = this.f29478i.getDefaultDisplay().getHeight();
        this.f29470a = m2623y(25.0f, this.f29493x);
        this.f29479j = new WindowManager.LayoutParams();
        if (this.f29469H) {
            Log.e("", "传入的上下文不是activity");
            int i = Build.VERSION.SDK_INT;
            if (i < 19 || i > 23) {
                this.f29479j.type = 2002;
            } else {
                this.f29479j.type = 2005;
            }
        }
        WindowManager.LayoutParams layoutParams = this.f29479j;
        layoutParams.format = 1;
        layoutParams.gravity = 51;
        layoutParams.flags = 264;
        this.f29462A = m2658F("hintLocation", this.f29495z);
        int i2 = ((height - this.f29470a) / 2) / 3;
        int m2658F = m2658F("locationY", i2);
        if (this.f29462A == 0) {
            this.f29479j.x = 0;
        } else {
            this.f29479j.x = this.f29477h;
        }
        if (m2658F == 0 || m2658F == i2) {
            this.f29479j.y = i2;
        } else {
            this.f29479j.y = m2658F;
        }
        WindowManager.LayoutParams layoutParams2 = this.f29479j;
        layoutParams2.alpha = 1.0f;
        layoutParams2.width = -2;
        layoutParams2.height = -2;
    }

    /* renamed from: J */
    private void m2654J() {
        this.f29481l = new CountDownTimerC7241g(2000L, 10L);
    }

    /* renamed from: K */
    private void m2653K() {
        WindowManager windowManager;
        LinearLayout linearLayout;
        WindowManager.LayoutParams layoutParams;
        if (this.f29484o) {
            return;
        }
        if (this.f29467F) {
            this.f29480k.setDrawDarkBg(true);
            if (this.f29467F) {
                try {
                    this.f29478i.removeViewImmediate(this.f29462A == 0 ? this.f29465D : this.f29464C);
                    this.f29478i.addView(this.f29480k, this.f29479j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.f29467F = false;
            }
            this.f29481l.start();
            return;
        }
        this.f29480k.setDrawDarkBg(false);
        try {
            this.f29478i.removeViewImmediate(this.f29480k);
            if (this.f29462A == 1) {
                windowManager = this.f29478i;
                linearLayout = this.f29464C;
                layoutParams = this.f29479j;
            } else {
                windowManager = this.f29478i;
                linearLayout = this.f29465D;
                layoutParams = this.f29479j;
            }
            windowManager.addView(linearLayout, layoutParams);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f29467F = true;
        this.f29481l.cancel();
    }

    /* renamed from: M */
    private void m2651M(int i) {
        this.f29480k.m2691l(i, new C7235a());
    }

    /* renamed from: N */
    private void m2650N(FloatMenuView floatMenuView) {
        floatMenuView.setOnMenuClickListener(new C7242h());
    }

    /* renamed from: P */
    public void m2648P() {
        this.f29484o = true;
        try {
            if (this.f29467F) {
                return;
            }
            if (this.f29479j.y - (this.f29480k.getHeight() / 2) <= 0) {
                this.f29479j.y = this.f29470a;
                this.f29484o = true;
            }
            this.f29478i.updateViewLayout(this.f29480k, this.f29479j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: v */
    private void m2626v() {
        int i = 0;
        for (C7233a c7233a : this.f29463B) {
            if (!TextUtils.isEmpty(c7233a.m2665a())) {
                i += Integer.parseInt(c7233a.m2665a());
            }
        }
        this.f29480k.setDrawNum(this.f29490u);
        m2651M(i);
    }

    /* renamed from: w */
    public void m2625w() {
        WindowManager.LayoutParams layoutParams = this.f29479j;
        int i = layoutParams.x;
        if (i > 0 && i < this.f29477h) {
            layoutParams.x = this.f29462A == 0 ? i - this.f29485p : i + this.f29485p;
            m2648P();
            double d = this.f29477h / 2;
            this.f29480k.m2690m(this.f29484o, (float) ((d - Math.abs(this.f29479j.x - d)) / d), true);
            return;
        }
        if (Math.abs(i) < 0) {
            this.f29479j.x = 0;
        } else {
            int abs = Math.abs(this.f29479j.x);
            int i2 = this.f29477h;
            if (abs > i2) {
                this.f29479j.x = i2;
            }
        }
        if (this.f29466E.isRunning()) {
            this.f29466E.cancel();
        }
        m2648P();
        this.f29484o = false;
    }

    /* renamed from: y */
    public static int m2623y(float f, Context context) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: z */
    private void m2622z() {
        this.f29480k.setOnTouchListener(this.f29488s);
    }

    /* renamed from: G */
    public void m2657G() {
        m2624x();
    }

    /* renamed from: L */
    public void m2652L(String str, int i) {
        try {
            SharedPreferences.Editor edit = this.f29493x.getSharedPreferences("qdloginsdk", 0).edit();
            edit.putInt(str, i);
            edit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: O */
    public void m2649O() {
        WindowManager.LayoutParams layoutParams;
        DotImageView dotImageView;
        try {
            WindowManager windowManager = this.f29478i;
            if (windowManager != null && (layoutParams = this.f29479j) != null && (dotImageView = this.f29480k) != null) {
                windowManager.addView(dotImageView, layoutParams);
            }
            CountDownTimer countDownTimer = this.f29481l;
            if (countDownTimer == null) {
                m2654J();
                countDownTimer = this.f29481l;
            }
            countDownTimer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: x */
    public void m2624x() {
        WindowManager windowManager;
        View view;
        m2652L("hintLocation", this.f29462A);
        m2652L("locationY", this.f29479j.y);
        this.f29480k.clearAnimation();
        try {
            this.f29481l.cancel();
            if (this.f29467F) {
                windowManager = this.f29478i;
                view = this.f29462A == 0 ? this.f29465D : this.f29464C;
            } else {
                windowManager = this.f29478i;
                view = this.f29480k;
            }
            windowManager.removeViewImmediate(view);
            this.f29467F = false;
            this.f29484o = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
