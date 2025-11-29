package e.f.a.d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: SmartKeyboardManager.java */
/* loaded from: classes.dex */
public class f0 {
    public static final String j = "f0";

    /* renamed from: a  reason: collision with root package name */
    public Activity f8695a;

    /* renamed from: b  reason: collision with root package name */
    public View f8696b;

    /* renamed from: c  reason: collision with root package name */
    public View f8697c;

    /* renamed from: d  reason: collision with root package name */
    public EditText f8698d;

    /* renamed from: e  reason: collision with root package name */
    public View f8699e;

    /* renamed from: f  reason: collision with root package name */
    public InputMethodManager f8700f;

    /* renamed from: g  reason: collision with root package name */
    public h f8701g;

    /* renamed from: h  reason: collision with root package name */
    public int f8702h;

    /* renamed from: i  reason: collision with root package name */
    public int f8703i;

    /* compiled from: SmartKeyboardManager.java */
    /* loaded from: classes.dex */
    public class a extends e.f.a.c.c {
        public a() {
        }

        @Override // e.f.a.c.c
        public void a() {
            if (f0.this.f8697c.isShown()) {
                f0.this.a();
            }
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* loaded from: classes.dex */
    public class b implements View.OnLayoutChangeListener {
        public b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            int i10 = i9 - i5;
            if (i10 == 0) {
                Log.i(f0.j, "不用滚动");
                return;
            }
            String str = f0.j;
            Log.i(str, "滚动距离 -->>>" + i10);
            if (f0.this.f8701g != null) {
                f0.this.f8701g.a(i10);
            }
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* loaded from: classes.dex */
    public class c extends e.f.a.c.c {
        public c() {
        }

        @Override // e.f.a.c.c
        public void a() {
            if (f0.this.f8697c.isShown()) {
                f0.this.a();
                if (f0.this.f8699e instanceof ImageView) {
                    ((ImageView) f0.this.f8699e).setImageResource(f0.this.f8703i);
                }
            } else if (i0.c(f0.this.f8695a)) {
                f0.this.e();
                if (f0.this.f8699e instanceof ImageView) {
                    ((ImageView) f0.this.f8699e).setImageResource(f0.this.f8702h);
                }
            } else {
                f0.this.f();
            }
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f0.this.h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f0.this.c();
            f0.this.b();
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f0.this.f8697c.setVisibility(8);
            f0.this.h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f0.this.c();
            f0.this.g();
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {
        public f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f0.this.b();
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public Activity f8710a;

        /* renamed from: b  reason: collision with root package name */
        public View f8711b;

        /* renamed from: c  reason: collision with root package name */
        public View f8712c;

        /* renamed from: d  reason: collision with root package name */
        public EditText f8713d;

        /* renamed from: e  reason: collision with root package name */
        public View f8714e;

        /* renamed from: f  reason: collision with root package name */
        public InputMethodManager f8715f;

        /* renamed from: g  reason: collision with root package name */
        public h f8716g;

        /* renamed from: h  reason: collision with root package name */
        public int f8717h;

        /* renamed from: i  reason: collision with root package name */
        public int f8718i;

        public g(Activity activity) {
            this.f8710a = activity;
        }

        public g a(View view) {
            this.f8711b = view;
            return this;
        }

        public g b(View view) {
            this.f8712c = view;
            return this;
        }

        public g c(View view) {
            this.f8714e = view;
            return this;
        }

        public g a(int i2) {
            this.f8717h = i2;
            return this;
        }

        public g b(int i2) {
            this.f8718i = i2;
            return this;
        }

        public g a(EditText editText) {
            this.f8713d = editText;
            return this;
        }

        public final void b() {
            this.f8715f = (InputMethodManager) this.f8710a.getSystemService("input_method");
            this.f8710a.getWindow().setSoftInputMode(19);
        }

        public f0 a() {
            b();
            return new f0(this);
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* loaded from: classes.dex */
    public interface h {
        void a(int i2);
    }

    public f0(g gVar) {
        this.f8695a = gVar.f8710a;
        this.f8696b = gVar.f8711b;
        this.f8697c = gVar.f8712c;
        this.f8698d = gVar.f8713d;
        this.f8699e = gVar.f8714e;
        this.f8700f = gVar.f8715f;
        this.f8701g = gVar.f8716g;
        this.f8702h = gVar.f8717h;
        this.f8703i = gVar.f8718i;
        d();
    }

    public final void a() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f8697c, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(new AccelerateInterpolator());
        ofFloat.addListener(new e());
        ofFloat.start();
    }

    public final void b() {
        this.f8700f.hideSoftInputFromWindow(this.f8698d.getWindowToken(), 0);
    }

    public final void c() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f8696b.getLayoutParams();
        layoutParams.height = this.f8696b.getHeight();
        layoutParams.weight = 0.0f;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void d() {
        try {
            this.f8698d.requestFocus();
            this.f8698d.setOnTouchListener(new a());
            this.f8696b.addOnLayoutChangeListener(new b());
            this.f8699e.setOnTouchListener(new c());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void e() {
        this.f8697c.setVisibility(0);
        this.f8697c.getLayoutParams().height = i0.b(this.f8695a);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f8697c, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new d());
        ofFloat.start();
    }

    public final void f() {
        this.f8697c.setVisibility(0);
        this.f8697c.getLayoutParams().height = i0.b(this.f8695a);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f8697c, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new f());
        ofFloat.start();
    }

    public final void g() {
        this.f8698d.requestFocus();
        this.f8700f.showSoftInput(this.f8698d, 0);
    }

    public final void h() {
        ((LinearLayout.LayoutParams) this.f8696b.getLayoutParams()).weight = 1.0f;
    }
}
