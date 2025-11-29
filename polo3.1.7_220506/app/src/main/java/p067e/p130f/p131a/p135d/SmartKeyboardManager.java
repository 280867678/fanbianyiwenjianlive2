package p067e.p130f.p131a.p135d;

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
import p067e.p130f.p131a.p134c.ThrottleTouchListener;

/* renamed from: e.f.a.d.f0 */
/* loaded from: classes.dex */
public class SmartKeyboardManager {

    /* renamed from: j */
    public static final String f13168j = "f0";

    /* renamed from: a */
    public Activity f13169a;

    /* renamed from: b */
    public View f13170b;

    /* renamed from: c */
    public View f13171c;

    /* renamed from: d */
    public EditText f13172d;

    /* renamed from: e */
    public View f13173e;

    /* renamed from: f */
    public InputMethodManager f13174f;

    /* renamed from: g */
    public AbstractC4320h f13175g;

    /* renamed from: h */
    public int f13176h;

    /* renamed from: i */
    public int f13177i;

    /* compiled from: SmartKeyboardManager.java */
    /* renamed from: e.f.a.d.f0$a */
    /* loaded from: classes.dex */
    public class C4313a extends ThrottleTouchListener {
        public C4313a() {
        }

        @Override // p067e.p130f.p131a.p134c.ThrottleTouchListener
        /* renamed from: a */
        public void mo9176a() {
            if (SmartKeyboardManager.this.f13171c.isShown()) {
                SmartKeyboardManager.this.m9198a();
            }
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* renamed from: e.f.a.d.f0$b */
    /* loaded from: classes.dex */
    public class View$OnLayoutChangeListenerC4314b implements View.OnLayoutChangeListener {
        public View$OnLayoutChangeListenerC4314b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i8 - i4;
            if (i9 == 0) {
                Log.i(SmartKeyboardManager.f13168j, "不用滚动");
                return;
            }
            String str = SmartKeyboardManager.f13168j;
            Log.i(str, "滚动距离 -->>>" + i9);
            if (SmartKeyboardManager.this.f13175g != null) {
                SmartKeyboardManager.this.f13175g.m9158a(i9);
            }
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* renamed from: e.f.a.d.f0$c */
    /* loaded from: classes.dex */
    public class C4315c extends ThrottleTouchListener {
        public C4315c() {
        }

        @Override // p067e.p130f.p131a.p134c.ThrottleTouchListener
        /* renamed from: a */
        public void mo9176a() {
            if (SmartKeyboardManager.this.f13171c.isShown()) {
                SmartKeyboardManager.this.m9198a();
                if (SmartKeyboardManager.this.f13173e instanceof ImageView) {
                    ((ImageView) SmartKeyboardManager.this.f13173e).setImageResource(SmartKeyboardManager.this.f13177i);
                }
            } else if (SupportSoftKeyboardUtil.m9127c(SmartKeyboardManager.this.f13169a)) {
                SmartKeyboardManager.this.m9190e();
                if (SmartKeyboardManager.this.f13173e instanceof ImageView) {
                    ((ImageView) SmartKeyboardManager.this.f13173e).setImageResource(SmartKeyboardManager.this.f13176h);
                }
            } else {
                SmartKeyboardManager.this.m9188f();
            }
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* renamed from: e.f.a.d.f0$d */
    /* loaded from: classes.dex */
    public class C4316d extends AnimatorListenerAdapter {
        public C4316d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SmartKeyboardManager.this.m9184h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SmartKeyboardManager.this.m9194c();
            SmartKeyboardManager.this.m9196b();
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* renamed from: e.f.a.d.f0$e */
    /* loaded from: classes.dex */
    public class C4317e extends AnimatorListenerAdapter {
        public C4317e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SmartKeyboardManager.this.f13171c.setVisibility(8);
            SmartKeyboardManager.this.m9184h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SmartKeyboardManager.this.m9194c();
            SmartKeyboardManager.this.m9186g();
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* renamed from: e.f.a.d.f0$f */
    /* loaded from: classes.dex */
    public class C4318f extends AnimatorListenerAdapter {
        public C4318f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SmartKeyboardManager.this.m9196b();
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* renamed from: e.f.a.d.f0$g */
    /* loaded from: classes.dex */
    public static class C4319g {

        /* renamed from: a */
        public Activity f13184a;

        /* renamed from: b */
        public View f13185b;

        /* renamed from: c */
        public View f13186c;

        /* renamed from: d */
        public EditText f13187d;

        /* renamed from: e */
        public View f13188e;

        /* renamed from: f */
        public InputMethodManager f13189f;

        /* renamed from: g */
        public AbstractC4320h f13190g;

        /* renamed from: h */
        public int f13191h;

        /* renamed from: i */
        public int f13192i;

        public C4319g(Activity activity) {
            this.f13184a = activity;
        }

        /* renamed from: a */
        public C4319g m9173a(View view) {
            this.f13185b = view;
            return this;
        }

        /* renamed from: b */
        public C4319g m9168b(View view) {
            this.f13186c = view;
            return this;
        }

        /* renamed from: c */
        public C4319g m9166c(View view) {
            this.f13188e = view;
            return this;
        }

        /* renamed from: a */
        public C4319g m9174a(int i) {
            this.f13191h = i;
            return this;
        }

        /* renamed from: b */
        public C4319g m9169b(int i) {
            this.f13192i = i;
            return this;
        }

        /* renamed from: a */
        public C4319g m9172a(EditText editText) {
            this.f13187d = editText;
            return this;
        }

        /* renamed from: b */
        public final void m9170b() {
            this.f13189f = (InputMethodManager) this.f13184a.getSystemService("input_method");
            this.f13184a.getWindow().setSoftInputMode(19);
        }

        /* renamed from: a */
        public SmartKeyboardManager m9175a() {
            m9170b();
            return new SmartKeyboardManager(this);
        }
    }

    /* compiled from: SmartKeyboardManager.java */
    /* renamed from: e.f.a.d.f0$h */
    /* loaded from: classes.dex */
    public interface AbstractC4320h {
        /* renamed from: a */
        void m9158a(int i);
    }

    public SmartKeyboardManager(C4319g gVar) {
        this.f13169a = gVar.f13184a;
        this.f13170b = gVar.f13185b;
        this.f13171c = gVar.f13186c;
        this.f13172d = gVar.f13187d;
        this.f13173e = gVar.f13188e;
        this.f13174f = gVar.f13189f;
        this.f13175g = gVar.f13190g;
        this.f13176h = gVar.f13191h;
        this.f13177i = gVar.f13192i;
        m9192d();
    }

    /* renamed from: a */
    public final void m9198a() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f13171c, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(new AccelerateInterpolator());
        ofFloat.addListener(new C4317e());
        ofFloat.start();
    }

    /* renamed from: b */
    public final void m9196b() {
        this.f13174f.hideSoftInputFromWindow(this.f13172d.getWindowToken(), 0);
    }

    /* renamed from: c */
    public final void m9194c() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f13170b.getLayoutParams();
        layoutParams.height = this.f13170b.getHeight();
        layoutParams.weight = 0.0f;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: d */
    public final void m9192d() {
        try {
            this.f13172d.requestFocus();
            this.f13172d.setOnTouchListener(new C4313a());
            this.f13170b.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC4314b());
            this.f13173e.setOnTouchListener(new C4315c());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    public final void m9190e() {
        this.f13171c.setVisibility(0);
        this.f13171c.getLayoutParams().height = SupportSoftKeyboardUtil.m9128b(this.f13169a);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f13171c, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new C4316d());
        ofFloat.start();
    }

    /* renamed from: f */
    public final void m9188f() {
        this.f13171c.setVisibility(0);
        this.f13171c.getLayoutParams().height = SupportSoftKeyboardUtil.m9128b(this.f13169a);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f13171c, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new C4318f());
        ofFloat.start();
    }

    /* renamed from: g */
    public final void m9186g() {
        this.f13172d.requestFocus();
        this.f13174f.showSoftInput(this.f13172d, 0);
    }

    /* renamed from: h */
    public final void m9184h() {
        ((LinearLayout.LayoutParams) this.f13170b.getLayoutParams()).weight = 1.0f;
    }
}
