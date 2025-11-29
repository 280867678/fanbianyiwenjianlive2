package com.like;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.C0453b;
import com.like.p334f.C5268b;
import com.like.p334f.C5269c;
import com.like.p334f.C5270d;

/* loaded from: classes.dex */
public class LikeButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    private static final DecelerateInterpolator f20261a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final AccelerateDecelerateInterpolator f20262b = new AccelerateDecelerateInterpolator();

    /* renamed from: c */
    private static final OvershootInterpolator f20263c = new OvershootInterpolator(4.0f);

    /* renamed from: d */
    private ImageView f20264d;

    /* renamed from: e */
    private DotsView f20265e;

    /* renamed from: f */
    private CircleView f20266f;

    /* renamed from: g */
    private C5262a f20267g;

    /* renamed from: h */
    private AbstractC5265d f20268h;

    /* renamed from: i */
    private AbstractC5264c f20269i;

    /* renamed from: j */
    private int f20270j;

    /* renamed from: k */
    private int f20271k;

    /* renamed from: l */
    private int f20272l;

    /* renamed from: m */
    private int f20273m;

    /* renamed from: n */
    private int f20274n;

    /* renamed from: o */
    private float f20275o;

    /* renamed from: p */
    private boolean f20276p;

    /* renamed from: q */
    private boolean f20277q;

    /* renamed from: r */
    private AnimatorSet f20278r;

    /* renamed from: s */
    private Drawable f20279s;

    /* renamed from: t */
    private Drawable f20280t;

    /* renamed from: com.like.LikeButton$a */
    /* loaded from: classes.dex */
    class C5261a extends AnimatorListenerAdapter {
        C5261a() {
            LikeButton.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            LikeButton.this.f20266f.setInnerCircleRadiusProgress(0.0f);
            LikeButton.this.f20266f.setOuterCircleRadiusProgress(0.0f);
            LikeButton.this.f20265e.setCurrentProgress(0.0f);
            LikeButton.this.f20264d.setScaleX(1.0f);
            LikeButton.this.f20264d.setScaleY(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (LikeButton.this.f20269i != null) {
                LikeButton.this.f20269i.mo19217a(LikeButton.this);
            }
        }
    }

    public LikeButton(Context context) {
        this(context, null);
    }

    public LikeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LikeButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (!isInEditMode()) {
            m23352f(context, attributeSet, i);
        }
    }

    /* renamed from: e */
    private Drawable m23351e(TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, -1);
        if (-1 != resourceId) {
            return C0453b.m2468d(getContext(), resourceId);
        }
        return null;
    }

    /* renamed from: f */
    private void m23352f(Context context, AttributeSet attributeSet, int i) {
        LayoutInflater.from(getContext()).inflate(C5269c.f20294a, (ViewGroup) this, true);
        this.f20264d = (ImageView) findViewById(C5268b.f20293c);
        this.f20265e = (DotsView) findViewById(C5268b.f20292b);
        this.f20266f = (CircleView) findViewById(C5268b.f20291a);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5270d.f20323n, i, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C5270d.f20329t, -1);
        this.f20274n = dimensionPixelSize;
        if (dimensionPixelSize == -1) {
            this.f20274n = 40;
        }
        String string = obtainStyledAttributes.getString(C5270d.f20330u);
        Drawable m23351e = m23351e(obtainStyledAttributes, C5270d.f20332w);
        this.f20279s = m23351e;
        if (m23351e != null) {
            setLikeDrawable(m23351e);
        }
        Drawable m23351e2 = m23351e(obtainStyledAttributes, C5270d.f20334y);
        this.f20280t = m23351e2;
        if (m23351e2 != null) {
            setUnlikeDrawable(m23351e2);
        }
        if (string != null && !string.isEmpty()) {
            this.f20267g = m23354h(string);
        }
        int color = obtainStyledAttributes.getColor(C5270d.f20326q, 0);
        this.f20272l = color;
        if (color != 0) {
            this.f20266f.setStartColor(color);
        }
        int color2 = obtainStyledAttributes.getColor(C5270d.f20325p, 0);
        this.f20273m = color2;
        if (color2 != 0) {
            this.f20266f.setEndColor(color2);
        }
        this.f20270j = obtainStyledAttributes.getColor(C5270d.f20327r, 0);
        int color3 = obtainStyledAttributes.getColor(C5270d.f20328s, 0);
        this.f20271k = color3;
        int i2 = this.f20270j;
        if (i2 != 0 && color3 != 0) {
            this.f20265e.mo19183d(i2, color3);
        }
        if (this.f20279s == null && this.f20280t == null) {
            if (this.f20267g != null) {
                mo19194j();
            } else {
                setIcon(EnumC5263b.Heart);
            }
        }
        setEnabled(obtainStyledAttributes.getBoolean(C5270d.f20331v, true));
        Boolean valueOf = Boolean.valueOf(obtainStyledAttributes.getBoolean(C5270d.f20333x, false));
        setAnimationScaleFactor(obtainStyledAttributes.getFloat(C5270d.f20324o, 3.0f));
        setLiked(valueOf);
        setOnClickListener(this);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: g */
    private C5262a m23353g(EnumC5263b enumC5263b) {
        for (C5262a c5262a : C5266e.m23368f()) {
            if (c5262a.mo19214a().equals(enumC5263b)) {
                return c5262a;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: h */
    private C5262a m23354h(String str) {
        for (C5262a c5262a : C5266e.m23368f()) {
            if (c5262a.mo19214a().name().toLowerCase().equals(str.toLowerCase())) {
                return c5262a;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: i */
    private void m23355i() {
        int i = this.f20274n;
        if (i != 0) {
            DotsView dotsView = this.f20265e;
            float f = this.f20275o;
            dotsView.mo19184e((int) (i * f), (int) (i * f));
            CircleView circleView = this.f20266f;
            int i2 = this.f20274n;
            circleView.mo19165b(i2, i2);
        }
    }

    /* renamed from: j */
    public void mo19194j() {
        setLikeDrawableRes(this.f20267g.mo19216c());
        setUnlikeDrawableRes(this.f20267g.mo19215b());
        this.f20264d.setImageDrawable(this.f20280t);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!this.f20277q) {
            return;
        }
        boolean z = !this.f20276p;
        this.f20276p = z;
        this.f20264d.setImageDrawable(z ? this.f20279s : this.f20280t);
        AbstractC5265d abstractC5265d = this.f20268h;
        if (abstractC5265d != null) {
            if (this.f20276p) {
                abstractC5265d.mo19218e(this);
            } else {
                abstractC5265d.mo19219o(this);
            }
        }
        AnimatorSet animatorSet = this.f20278r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!this.f20276p) {
            return;
        }
        this.f20264d.animate().cancel();
        this.f20264d.setScaleX(0.0f);
        this.f20264d.setScaleY(0.0f);
        this.f20266f.setInnerCircleRadiusProgress(0.0f);
        this.f20266f.setOuterCircleRadiusProgress(0.0f);
        this.f20265e.setCurrentProgress(0.0f);
        this.f20278r = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20266f, CircleView.f20229b, 0.1f, 1.0f);
        ofFloat.setDuration(250L);
        DecelerateInterpolator decelerateInterpolator = f20261a;
        ofFloat.setInterpolator(decelerateInterpolator);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20266f, CircleView.f20228a, 0.1f, 1.0f);
        ofFloat2.setDuration(200L);
        ofFloat2.setStartDelay(200L);
        ofFloat2.setInterpolator(decelerateInterpolator);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f20264d, ImageView.SCALE_Y, 0.2f, 1.0f);
        ofFloat3.setDuration(350L);
        ofFloat3.setStartDelay(250L);
        OvershootInterpolator overshootInterpolator = f20263c;
        ofFloat3.setInterpolator(overshootInterpolator);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f20264d, ImageView.SCALE_X, 0.2f, 1.0f);
        ofFloat4.setDuration(350L);
        ofFloat4.setStartDelay(250L);
        ofFloat4.setInterpolator(overshootInterpolator);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f20265e, DotsView.f20242a, 0.0f, 1.0f);
        ofFloat5.setDuration(900L);
        ofFloat5.setStartDelay(50L);
        ofFloat5.setInterpolator(f20262b);
        this.f20278r.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
        this.f20278r.addListener(new C5261a());
        this.f20278r.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0013, code lost:
        if (r0 != 3) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
        if (isPressed() != r2) goto L13;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f20277q) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = false;
            if (action == 1) {
                ViewPropertyAnimator duration = this.f20264d.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L);
                DecelerateInterpolator decelerateInterpolator = f20261a;
                duration.setInterpolator(decelerateInterpolator);
                this.f20264d.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(decelerateInterpolator);
                if (isPressed()) {
                    performClick();
                    setPressed(z);
                }
            } else if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (x > 0.0f && x < getWidth() && y > 0.0f && y < getHeight()) {
                    z = true;
                }
            }
        } else {
            setPressed(true);
        }
        return true;
    }

    public void setAnimationScaleFactor(float f) {
        this.f20275o = f;
        m23355i();
    }

    public void setCircleEndColorRes(int i) {
        int m2466b = C0453b.m2466b(getContext(), i);
        this.f20273m = m2466b;
        this.f20266f.setEndColor(m2466b);
    }

    public void setCircleStartColorInt(int i) {
        this.f20272l = i;
        this.f20266f.setStartColor(i);
    }

    public void setCircleStartColorRes(int i) {
        int m2466b = C0453b.m2466b(getContext(), i);
        this.f20272l = m2466b;
        this.f20266f.setStartColor(m2466b);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.f20277q = z;
    }

    public void setIcon(EnumC5263b enumC5263b) {
        C5262a m23353g = m23353g(enumC5263b);
        this.f20267g = m23353g;
        setLikeDrawableRes(m23353g.mo19216c());
        setUnlikeDrawableRes(this.f20267g.mo19215b());
        this.f20264d.setImageDrawable(this.f20280t);
    }

    public void setIconSizeDp(int i) {
        setIconSizePx((int) C5266e.m23364b(getContext(), i));
    }

    public void setIconSizePx(int i) {
        this.f20274n = i;
        m23355i();
        this.f20280t = C5266e.m23370h(getContext(), this.f20280t, i, i);
        this.f20279s = C5266e.m23370h(getContext(), this.f20279s, i, i);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.f20279s = drawable;
        if (this.f20274n != 0) {
            Context context = getContext();
            int i = this.f20274n;
            this.f20279s = C5266e.m23370h(context, drawable, i, i);
        }
        if (this.f20276p) {
            this.f20264d.setImageDrawable(this.f20279s);
        }
    }

    public void setLikeDrawableRes(int i) {
        this.f20279s = C0453b.m2468d(getContext(), i);
        if (this.f20274n != 0) {
            Context context = getContext();
            Drawable drawable = this.f20279s;
            int i2 = this.f20274n;
            this.f20279s = C5266e.m23370h(context, drawable, i2, i2);
        }
        if (this.f20276p) {
            this.f20264d.setImageDrawable(this.f20279s);
        }
    }

    public void setLiked(Boolean bool) {
        ImageView imageView;
        Drawable drawable;
        if (bool.booleanValue()) {
            this.f20276p = true;
            imageView = this.f20264d;
            drawable = this.f20279s;
        } else {
            this.f20276p = false;
            imageView = this.f20264d;
            drawable = this.f20280t;
        }
        imageView.setImageDrawable(drawable);
    }

    public void setOnAnimationEndListener(AbstractC5264c abstractC5264c) {
        this.f20269i = abstractC5264c;
    }

    public void setOnLikeListener(AbstractC5265d abstractC5265d) {
        this.f20268h = abstractC5265d;
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.f20280t = drawable;
        if (this.f20274n != 0) {
            Context context = getContext();
            int i = this.f20274n;
            this.f20280t = C5266e.m23370h(context, drawable, i, i);
        }
        if (!this.f20276p) {
            this.f20264d.setImageDrawable(this.f20280t);
        }
    }

    public void setUnlikeDrawableRes(int i) {
        this.f20280t = C0453b.m2468d(getContext(), i);
        if (this.f20274n != 0) {
            Context context = getContext();
            Drawable drawable = this.f20280t;
            int i2 = this.f20274n;
            this.f20280t = C5266e.m23370h(context, drawable, i2, i2);
        }
        if (!this.f20276p) {
            this.f20264d.setImageDrawable(this.f20280t);
        }
    }
}
