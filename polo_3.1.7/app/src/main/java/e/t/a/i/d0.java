package e.t.a.i;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.LayoutAnimationController;
import com.slzhibo.library.R$anim;

/* compiled from: SwipeAnimationController.java */
/* loaded from: classes2.dex */
public class d0 {

    /* renamed from: a  reason: collision with root package name */
    public Context f13850a;

    /* renamed from: b  reason: collision with root package name */
    public ViewGroup f13851b;

    /* renamed from: c  reason: collision with root package name */
    public float f13852c;

    /* renamed from: d  reason: collision with root package name */
    public float f13853d;

    /* renamed from: f  reason: collision with root package name */
    public float f13855f;

    /* renamed from: g  reason: collision with root package name */
    public float f13856g;

    /* renamed from: i  reason: collision with root package name */
    public Animation f13858i;
    public LayoutAnimationController j;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13854e = false;

    /* renamed from: h  reason: collision with root package name */
    public ValueAnimator f13857h = new ValueAnimator();

    /* compiled from: SwipeAnimationController.java */
    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            d0.this.f13851b.setTranslationX(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public d0(Context context, ViewGroup viewGroup) {
        this.f13850a = context;
        this.f13851b = viewGroup;
        this.f13856g = context.getResources().getDisplayMetrics().widthPixels;
        this.f13855f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f13857h.setInterpolator(new AnticipateOvershootInterpolator());
        this.f13857h.setDuration(200L);
        this.f13857h.addUpdateListener(new a());
        this.f13858i = AnimationUtils.loadAnimation(this.f13850a, R$anim.fq_anim_slice_in_right);
        this.f13858i.setDuration(150L);
        this.f13858i.setInterpolator(new AccelerateDecelerateInterpolator());
        this.j = new LayoutAnimationController(this.f13858i);
        this.j.setOrder(1);
    }

    public void b() {
        if (this.f13851b.getTranslationX() < 0.0f) {
            this.f13851b.setLayoutAnimation(null);
            this.f13851b.setTranslationX((int) this.f13856g);
            this.f13851b.setLayoutAnimation(this.j);
            this.f13851b.startLayoutAnimation();
            this.f13851b.setTranslationX(0.0f);
            this.f13854e = false;
            this.f13852c = 0.0f;
            this.f13853d = 0.0f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (r3 != 3) goto L_0x00f3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.i.d0.a(android.view.MotionEvent):boolean");
    }

    public void a() {
        ValueAnimator valueAnimator = this.f13857h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f13857h.removeAllUpdateListeners();
        }
        Animation animation = this.f13858i;
        if (animation != null) {
            animation.cancel();
        }
    }
}
