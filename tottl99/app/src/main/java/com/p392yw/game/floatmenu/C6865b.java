package com.p392yw.game.floatmenu;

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
import com.p392yw.game.floatmenu.FloatMenuView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.yw.game.floatmenu.b */
/* loaded from: classes2.dex */
public class C6865b {

    /* renamed from: A */
    private int f25855A;

    /* renamed from: B */
    private List<C6864a> f25856B;

    /* renamed from: C */
    private LinearLayout f25857C;

    /* renamed from: D */
    private LinearLayout f25858D;

    /* renamed from: E */
    private ValueAnimator f25859E;

    /* renamed from: F */
    private boolean f25860F;

    /* renamed from: G */
    private Drawable f25861G;

    /* renamed from: H */
    private boolean f25862H;

    /* renamed from: a */
    private int f25863a;

    /* renamed from: b */
    private float f25864b;

    /* renamed from: c */
    private float f25865c;

    /* renamed from: d */
    private float f25866d;

    /* renamed from: e */
    private float f25867e;

    /* renamed from: f */
    private float f25868f;

    /* renamed from: g */
    private float f25869g;

    /* renamed from: h */
    private int f25870h;

    /* renamed from: i */
    private WindowManager f25871i;

    /* renamed from: j */
    private WindowManager.LayoutParams f25872j;

    /* renamed from: k */
    private DotImageView f25873k;

    /* renamed from: l */
    private CountDownTimer f25874l;

    /* renamed from: m */
    private Handler f25875m;

    /* renamed from: n */
    private Interpolator f25876n;

    /* renamed from: o */
    private boolean f25877o;

    /* renamed from: p */
    private int f25878p;

    /* renamed from: q */
    private Runnable f25879q;

    /* renamed from: r */
    private View.OnTouchListener f25880r;

    /* renamed from: s */
    private View.OnTouchListener f25881s;

    /* renamed from: t */
    private int f25882t;

    /* renamed from: u */
    private boolean f25883u;

    /* renamed from: v */
    private boolean f25884v;

    /* renamed from: w */
    private Bitmap f25885w;

    /* renamed from: x */
    private Context f25886x;

    /* renamed from: y */
    private FloatMenuView.AbstractC6863d f25887y;

    /* renamed from: z */
    private int f25888z;

    /* renamed from: com.yw.game.floatmenu.b$a */
    /* loaded from: classes2.dex */
    public class C6866a implements Animator.AnimatorListener {
        C6866a() {
            C6865b.this = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!C6865b.this.f25877o) {
                C6865b.this.f25874l.start();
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
    public class RunnableC6867b implements Runnable {
        RunnableC6867b() {
            C6865b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6865b.this.f25877o = true;
            C6865b.this.m29850w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.b$c */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC6868c implements View.OnTouchListener {
        View$OnTouchListenerC6868c() {
            C6865b.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            C6865b.this.f25877o = false;
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yw.game.floatmenu.b$d */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC6869d implements View.OnTouchListener {
        View$OnTouchListenerC6869d() {
            C6865b.this = r1;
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
                        C6865b.this.m29816B(motionEvent);
                    }
                }
                C6865b.this.m29817C();
            } else {
                C6865b.this.m29815A(motionEvent);
            }
            return true;
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC6870e implements View.OnClickListener {
        View$OnClickListenerC6870e() {
            C6865b.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6865b.this.f25860F) {
                try {
                    C6865b.this.f25871i.removeViewImmediate(C6865b.this.f25858D);
                    C6865b.this.f25871i.addView(C6865b.this.f25873k, C6865b.this.f25872j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C6865b.this.f25860F = false;
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$f */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC6871f implements View.OnClickListener {
        View$OnClickListenerC6871f() {
            C6865b.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6865b.this.f25860F) {
                try {
                    C6865b.this.f25871i.removeViewImmediate(C6865b.this.f25857C);
                    C6865b.this.f25871i.addView(C6865b.this.f25873k, C6865b.this.f25872j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C6865b.this.f25860F = false;
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$g */
    /* loaded from: classes2.dex */
    public class CountDownTimerC6872g extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC6872g(long j, long j2) {
            super(j, j2);
            C6865b.this = r1;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (C6865b.this.f25860F) {
                C6865b.this.f25874l.cancel();
            } else if (C6865b.this.f25877o) {
            } else {
                if (C6865b.this.f25855A == 0) {
                    C6865b.this.f25873k.setStatus(1);
                } else {
                    C6865b.this.f25873k.setStatus(2);
                }
                C6865b.this.f25873k.setDrawDarkBg(true);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (C6865b.this.f25860F) {
                C6865b.this.f25874l.cancel();
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$h */
    /* loaded from: classes2.dex */
    public class C6873h implements FloatMenuView.AbstractC6863d {
        C6873h() {
            C6865b.this = r1;
        }

        @Override // com.p392yw.game.floatmenu.FloatMenuView.AbstractC6863d
        /* renamed from: a */
        public void mo21394a(int i, String str) {
            C6865b.this.f25887y.mo21394a(i, str);
        }

        @Override // com.p392yw.game.floatmenu.FloatMenuView.AbstractC6863d
        public void dismiss() {
            C6865b.this.f25873k.setDrawDarkBg(true);
            C6865b.this.f25887y.dismiss();
            C6865b.this.f25874l.start();
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$i */
    /* loaded from: classes2.dex */
    public class C6874i implements ValueAnimator.AnimatorUpdateListener {
        C6874i() {
            C6865b.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C6865b.this.f25878p = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            C6865b.this.f25875m.post(C6865b.this.f25879q);
        }
    }

    /* renamed from: com.yw.game.floatmenu.b$j */
    /* loaded from: classes2.dex */
    public class C6875j implements Animator.AnimatorListener {
        C6875j() {
            C6865b.this = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (Math.abs(C6865b.this.f25872j.x) < 0) {
                C6865b.this.f25872j.x = 0;
            } else if (Math.abs(C6865b.this.f25872j.x) > C6865b.this.f25870h) {
                C6865b.this.f25872j.x = C6865b.this.f25870h;
            }
            C6865b.this.m29827P();
            C6865b.this.f25877o = false;
            C6865b.this.f25873k.mo24508m(false, 0.0f, true);
            C6865b.this.f25874l.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (Math.abs(C6865b.this.f25872j.x) < 0) {
                C6865b.this.f25872j.x = 0;
            } else if (Math.abs(C6865b.this.f25872j.x) > C6865b.this.f25870h) {
                C6865b.this.f25872j.x = C6865b.this.f25870h;
            }
            C6865b.this.m29827P();
            C6865b.this.f25877o = false;
            C6865b.this.f25873k.mo24508m(false, 0.0f, true);
            C6865b.this.f25874l.start();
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
    public static final class C6876k {

        /* renamed from: a */
        private int f25899a;

        /* renamed from: b */
        private boolean f25900b;

        /* renamed from: c */
        private boolean f25901c;

        /* renamed from: d */
        private Bitmap f25902d;

        /* renamed from: e */
        private int f25903e;

        /* renamed from: f */
        private List<C6864a> f25904f = new ArrayList();

        /* renamed from: g */
        private Context f25905g;

        /* renamed from: h */
        private FloatMenuView.AbstractC6863d f25906h;

        /* renamed from: i */
        private Drawable f25907i;

        /* renamed from: j */
        public C6876k mo24575j(int i) {
            this.f25899a = i;
            return this;
        }

        /* renamed from: k */
        public C6876k mo24576k(int i) {
            this.f25903e = i;
            return this;
        }

        /* renamed from: l */
        public C6876k mo24577l(boolean z) {
            this.f25901c = z;
            return this;
        }

        /* renamed from: m */
        public C6876k mo24578m(boolean z) {
            this.f25900b = z;
            return this;
        }

        /* renamed from: n */
        public C6876k mo24579n(Bitmap bitmap) {
            this.f25902d = bitmap;
            return this;
        }

        /* renamed from: o */
        public C6876k mo24580o(Drawable drawable) {
            this.f25907i = drawable;
            return this;
        }

        /* renamed from: p */
        public C6876k mo24581p(List<C6864a> list) {
            this.f25904f = list;
            return this;
        }

        /* renamed from: q */
        public C6865b mo24582q(FloatMenuView.AbstractC6863d abstractC6863d) {
            this.f25906h = abstractC6863d;
            return new C6865b(this, null);
        }

        /* renamed from: r */
        public C6876k mo24583r(Activity activity) {
            this.f25905g = activity;
            return this;
        }
    }

    private C6865b(C6876k c6876k) {
        this.f25875m = new Handler(Looper.getMainLooper());
        this.f25876n = new LinearInterpolator();
        this.f25877o = false;
        this.f25879q = new RunnableC6867b();
        this.f25880r = new View$OnTouchListenerC6868c();
        this.f25881s = new View$OnTouchListenerC6869d();
        this.f25882t = -1776671;
        this.f25888z = 1;
        this.f25855A = 1;
        this.f25856B = new ArrayList();
        this.f25860F = false;
        this.f25862H = true;
        this.f25882t = c6876k.f25899a;
        this.f25883u = c6876k.f25900b;
        this.f25884v = c6876k.f25901c;
        this.f25885w = c6876k.f25902d;
        this.f25886x = c6876k.f25905g;
        this.f25887y = c6876k.f25906h;
        this.f25888z = c6876k.f25903e;
        this.f25856B = c6876k.f25904f;
        this.f25861G = c6876k.f25907i;
        if (this.f25885w != null) {
            if (this.f25856B.isEmpty()) {
                throw new IllegalArgumentException("At least one menu item!");
            }
            m29822I();
            m29823J();
            m29821H();
            return;
        }
        throw new IllegalArgumentException("No logo found,you can setLogo/showWithLogo to set a FloatLogo ");
    }

    /* synthetic */ C6865b(C6876k c6876k, RunnableC6867b runnableC6867b) {
        this(c6876k);
    }

    /* renamed from: A */
    public void m29815A(MotionEvent motionEvent) {
        this.f25877o = false;
        this.f25874l.cancel();
        if (this.f25873k.getStatus() != 0) {
            this.f25873k.setStatus(0);
        }
        DotImageView dotImageView = this.f25873k;
        if (!dotImageView.f25808r) {
            dotImageView.setDrawDarkBg(true);
        }
        if (this.f25873k.getStatus() != 0) {
            this.f25873k.setStatus(0);
        }
        this.f25868f = motionEvent.getX();
        this.f25869g = motionEvent.getY();
        this.f25866d = motionEvent.getRawX();
        this.f25867e = motionEvent.getRawY();
        this.f25864b = motionEvent.getRawX();
        this.f25865c = motionEvent.getRawY();
    }

    /* renamed from: B */
    public void m29816B(MotionEvent motionEvent) {
        this.f25864b = motionEvent.getRawX();
        this.f25865c = motionEvent.getRawY();
        if (Math.abs(this.f25864b - this.f25866d) <= this.f25873k.getWidth() / 4 && Math.abs(this.f25865c - this.f25867e) <= this.f25873k.getWidth() / 4) {
            this.f25877o = false;
            this.f25873k.mo24508m(false, 0.0f, true);
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f25872j;
        layoutParams.x = (int) (this.f25864b - this.f25868f);
        layoutParams.y = ((int) (this.f25865c - this.f25869g)) - (this.f25873k.getHeight() / 2);
        m29827P();
        double d = this.f25870h / 2;
        this.f25873k.mo24508m(this.f25877o, (float) ((d - Math.abs(this.f25872j.x - d)) / d), false);
    }

    /* renamed from: C */
    public void m29817C() {
        if (this.f25864b < this.f25870h / 2) {
            this.f25855A = 0;
        } else {
            this.f25855A = 1;
        }
        if (this.f25859E == null) {
            ValueAnimator ofInt = ValueAnimator.ofInt(64);
            this.f25859E = ofInt;
            ofInt.setInterpolator(this.f25876n);
            this.f25859E.setDuration(1000L);
            this.f25859E.addUpdateListener(new C6874i());
            this.f25859E.addListener(new C6875j());
        }
        if (!this.f25859E.isRunning()) {
            this.f25859E.start();
        }
        if (Math.abs(this.f25864b - this.f25866d) > this.f25873k.getWidth() / 5 || Math.abs(this.f25865c - this.f25867e) > this.f25873k.getHeight() / 5) {
            this.f25877o = false;
        } else {
            m29824K();
        }
    }

    /* renamed from: D */
    private void m29818D() {
        DotImageView dotImageView = new DotImageView(this.f25886x, this.f25885w);
        dotImageView.setLayoutParams(new WindowManager.LayoutParams(m29851y(50.0f, this.f25886x), m29851y(50.0f, this.f25886x)));
        dotImageView.setDrawNum(this.f25883u);
        dotImageView.setDrawDarkBg(false);
        LinearLayout linearLayout = new LinearLayout(this.f25886x);
        this.f25858D = linearLayout;
        linearLayout.setOrientation(0);
        this.f25858D.setGravity(17);
        this.f25858D.setLayoutParams(new LinearLayout.LayoutParams(-2, m29851y(50.0f, this.f25886x)));
        this.f25858D.setBackgroundDrawable(this.f25861G);
        FloatMenuView mo24540a = new FloatMenuView.C6861b(this.f25886x).mo24544e(this.f25856B).mo24542c(0).mo24543d(this.f25884v).mo24546g(3).mo24545f(0).mo24541b(this.f25883u).mo24540a();
        m29826N(mo24540a);
        this.f25858D.addView(dotImageView);
        this.f25858D.addView(mo24540a);
        dotImageView.setOnClickListener(new View$OnClickListenerC6870e());
    }

    /* renamed from: E */
    private void m29819E() {
        DotImageView dotImageView = new DotImageView(this.f25886x, this.f25885w);
        dotImageView.setLayoutParams(new WindowManager.LayoutParams(m29851y(50.0f, this.f25886x), m29851y(50.0f, this.f25886x)));
        dotImageView.setDrawNum(this.f25883u);
        dotImageView.setDrawDarkBg(false);
        dotImageView.setOnClickListener(new View$OnClickListenerC6871f());
        LinearLayout linearLayout = new LinearLayout(this.f25886x);
        this.f25857C = linearLayout;
        linearLayout.setOrientation(0);
        this.f25857C.setGravity(17);
        this.f25857C.setLayoutParams(new LinearLayout.LayoutParams(-2, m29851y(50.0f, this.f25886x)));
        this.f25857C.setBackgroundDrawable(this.f25861G);
        FloatMenuView mo24540a = new FloatMenuView.C6861b(this.f25886x).mo24544e(this.f25856B).mo24542c(0).mo24543d(this.f25884v).mo24546g(4).mo24545f(0).mo24541b(this.f25883u).mo24540a();
        m29826N(mo24540a);
        this.f25857C.addView(mo24540a);
        this.f25857C.addView(dotImageView);
    }

    /* renamed from: F */
    private int m29820F(String str, int i) {
        try {
            return this.f25886x.getSharedPreferences("qdloginsdk", 0).getInt(str, i);
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    /* renamed from: H */
    private void m29821H() {
        m29818D();
        m29819E();
        DotImageView dotImageView = new DotImageView(this.f25886x, this.f25885w);
        this.f25873k = dotImageView;
        dotImageView.setLayoutParams(new WindowManager.LayoutParams(m29851y(50.0f, this.f25886x), m29851y(50.0f, this.f25886x)));
        this.f25873k.setDrawNum(this.f25883u);
        this.f25873k.setBgColor(this.f25882t);
        this.f25873k.setDrawDarkBg(true);
        m29849v();
        m29852z();
        try {
            this.f25871i.addView(this.f25873k, this.f25872j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: I */
    private void m29822I() {
        if (this.f25886x instanceof Activity) {
            Log.e("", "传入的上下文是activity");
            this.f25871i = ((Activity) this.f25886x).getWindowManager();
            this.f25862H = false;
        } else {
            Log.e("", "传入的上下文不是activity");
            this.f25862H = true;
            this.f25871i = (WindowManager) this.f25886x.getSystemService("window");
        }
        this.f25870h = this.f25871i.getDefaultDisplay().getWidth();
        int height = this.f25871i.getDefaultDisplay().getHeight();
        this.f25863a = m29851y(25.0f, this.f25886x);
        this.f25872j = new WindowManager.LayoutParams();
        if (this.f25862H) {
            Log.e("", "传入的上下文不是activity");
            int i = Build.VERSION.SDK_INT;
            if (i < 19 || i > 23) {
                this.f25872j.type = 2002;
            } else {
                this.f25872j.type = 2005;
            }
        }
        WindowManager.LayoutParams layoutParams = this.f25872j;
        layoutParams.format = 1;
        layoutParams.gravity = 51;
        layoutParams.flags = 264;
        this.f25855A = m29820F("hintLocation", this.f25888z);
        int i2 = ((height - this.f25863a) / 2) / 3;
        int m29820F = m29820F("locationY", i2);
        if (this.f25855A == 0) {
            this.f25872j.x = 0;
        } else {
            this.f25872j.x = this.f25870h;
        }
        if (m29820F == 0 || m29820F == i2) {
            this.f25872j.y = i2;
        } else {
            this.f25872j.y = m29820F;
        }
        WindowManager.LayoutParams layoutParams2 = this.f25872j;
        layoutParams2.alpha = 1.0f;
        layoutParams2.width = -2;
        layoutParams2.height = -2;
    }

    /* renamed from: J */
    private void m29823J() {
        this.f25874l = new CountDownTimerC6872g(2000L, 10L);
    }

    /* renamed from: K */
    private void m29824K() {
        WindowManager windowManager;
        LinearLayout linearLayout;
        WindowManager.LayoutParams layoutParams;
        if (this.f25877o) {
            return;
        }
        if (this.f25860F) {
            this.f25873k.setDrawDarkBg(true);
            if (this.f25860F) {
                try {
                    this.f25871i.removeViewImmediate(this.f25855A == 0 ? this.f25858D : this.f25857C);
                    this.f25871i.addView(this.f25873k, this.f25872j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.f25860F = false;
            }
            this.f25874l.start();
            return;
        }
        this.f25873k.setDrawDarkBg(false);
        try {
            this.f25871i.removeViewImmediate(this.f25873k);
            if (this.f25855A == 1) {
                windowManager = this.f25871i;
                linearLayout = this.f25857C;
                layoutParams = this.f25872j;
            } else {
                windowManager = this.f25871i;
                linearLayout = this.f25858D;
                layoutParams = this.f25872j;
            }
            windowManager.addView(linearLayout, layoutParams);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f25860F = true;
        this.f25874l.cancel();
    }

    /* renamed from: M */
    private void m29825M(int i) {
        this.f25873k.mo24507l(i, new C6866a());
    }

    /* renamed from: N */
    private void m29826N(FloatMenuView floatMenuView) {
        floatMenuView.setOnMenuClickListener(new C6873h());
    }

    /* renamed from: P */
    public void m29827P() {
        this.f25877o = true;
        try {
            if (this.f25860F) {
                return;
            }
            if (this.f25872j.y - (this.f25873k.getHeight() / 2) <= 0) {
                this.f25872j.y = this.f25863a;
                this.f25877o = true;
            }
            this.f25871i.updateViewLayout(this.f25873k, this.f25872j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: v */
    private void m29849v() {
        int i = 0;
        for (C6864a c6864a : this.f25856B) {
            if (!TextUtils.isEmpty(c6864a.mo24550a())) {
                i += Integer.parseInt(c6864a.mo24550a());
            }
        }
        this.f25873k.setDrawNum(this.f25883u);
        m29825M(i);
    }

    /* renamed from: w */
    public void m29850w() {
        WindowManager.LayoutParams layoutParams = this.f25872j;
        int i = layoutParams.x;
        if (i > 0 && i < this.f25870h) {
            layoutParams.x = this.f25855A == 0 ? i - this.f25878p : i + this.f25878p;
            m29827P();
            double d = this.f25870h / 2;
            this.f25873k.mo24508m(this.f25877o, (float) ((d - Math.abs(this.f25872j.x - d)) / d), true);
            return;
        }
        if (Math.abs(i) < 0) {
            this.f25872j.x = 0;
        } else {
            int abs = Math.abs(this.f25872j.x);
            int i2 = this.f25870h;
            if (abs > i2) {
                this.f25872j.x = i2;
            }
        }
        if (this.f25859E.isRunning()) {
            this.f25859E.cancel();
        }
        m29827P();
        this.f25877o = false;
    }

    /* renamed from: y */
    public static int m29851y(float f, Context context) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: z */
    private void m29852z() {
        this.f25873k.setOnTouchListener(this.f25881s);
    }

    /* renamed from: G */
    public void mo24555G() {
        mo24558x();
    }

    /* renamed from: L */
    public void mo24556L(String str, int i) {
        try {
            SharedPreferences.Editor edit = this.f25886x.getSharedPreferences("qdloginsdk", 0).edit();
            edit.putInt(str, i);
            edit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: O */
    public void mo24557O() {
        WindowManager.LayoutParams layoutParams;
        DotImageView dotImageView;
        try {
            WindowManager windowManager = this.f25871i;
            if (windowManager != null && (layoutParams = this.f25872j) != null && (dotImageView = this.f25873k) != null) {
                windowManager.addView(dotImageView, layoutParams);
            }
            CountDownTimer countDownTimer = this.f25874l;
            if (countDownTimer == null) {
                m29823J();
                countDownTimer = this.f25874l;
            }
            countDownTimer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: x */
    public void mo24558x() {
        WindowManager windowManager;
        View view;
        mo24556L("hintLocation", this.f25855A);
        mo24556L("locationY", this.f25872j.y);
        this.f25873k.clearAnimation();
        try {
            this.f25874l.cancel();
            if (this.f25860F) {
                windowManager = this.f25871i;
                view = this.f25855A == 0 ? this.f25858D : this.f25857C;
            } else {
                windowManager = this.f25871i;
                view = this.f25873k;
            }
            windowManager.removeViewImmediate(view);
            this.f25860F = false;
            this.f25877o = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
