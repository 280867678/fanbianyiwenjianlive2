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
import androidx.core.content.C0464b;
import com.like.p338f.C5366b;
import com.like.p338f.C5367c;
import com.like.p338f.C5368d;

/* loaded from: classes.dex */
public class LikeButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    private static final DecelerateInterpolator f20715a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final AccelerateDecelerateInterpolator f20716b = new AccelerateDecelerateInterpolator();

    /* renamed from: c */
    private static final OvershootInterpolator f20717c = new OvershootInterpolator(4.0f);

    /* renamed from: d */
    private ImageView f20718d;

    /* renamed from: e */
    private DotsView f20719e;

    /* renamed from: f */
    private CircleView f20720f;

    /* renamed from: g */
    private C5360a f20721g;

    /* renamed from: h */
    private AbstractC5363d f20722h;

    /* renamed from: i */
    private AbstractC5362c f20723i;

    /* renamed from: j */
    private int f20724j;

    /* renamed from: k */
    private int f20725k;

    /* renamed from: l */
    private int f20726l;

    /* renamed from: m */
    private int f20727m;

    /* renamed from: n */
    private int f20728n;

    /* renamed from: o */
    private float f20729o;

    /* renamed from: p */
    private boolean f20730p;

    /* renamed from: q */
    private boolean f20731q;

    /* renamed from: r */
    private AnimatorSet f20732r;

    /* renamed from: s */
    private Drawable f20733s;

    /* renamed from: t */
    private Drawable f20734t;

    /* renamed from: com.like.LikeButton$a */
    /* loaded from: classes.dex */
    class C5359a extends AnimatorListenerAdapter {
        C5359a() {
            LikeButton.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            LikeButton.this.f20720f.setInnerCircleRadiusProgress(0.0f);
            LikeButton.this.f20720f.setOuterCircleRadiusProgress(0.0f);
            LikeButton.this.f20719e.setCurrentProgress(0.0f);
            LikeButton.this.f20718d.setScaleX(1.0f);
            LikeButton.this.f20718d.setScaleY(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (LikeButton.this.f20723i != null) {
                LikeButton.this.f20723i.m8781a(LikeButton.this);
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
            m8789f(context, attributeSet, i);
        }
    }

    /* renamed from: e */
    private Drawable m8790e(TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, -1);
        if (-1 != resourceId) {
            return C0464b.m25680d(getContext(), resourceId);
        }
        return null;
    }

    /* renamed from: f */
    private void m8789f(Context context, AttributeSet attributeSet, int i) {
        LayoutInflater.from(getContext()).inflate(C5367c.f20748a, (ViewGroup) this, true);
        this.f20718d = (ImageView) findViewById(C5366b.f20747c);
        this.f20719e = (DotsView) findViewById(C5366b.f20746b);
        this.f20720f = (CircleView) findViewById(C5366b.f20745a);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5368d.f20777n, i, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C5368d.f20783t, -1);
        this.f20728n = dimensionPixelSize;
        if (dimensionPixelSize == -1) {
            this.f20728n = 40;
        }
        String string = obtainStyledAttributes.getString(C5368d.f20784u);
        Drawable m8790e = m8790e(obtainStyledAttributes, C5368d.f20786w);
        this.f20733s = m8790e;
        if (m8790e != null) {
            setLikeDrawable(m8790e);
        }
        Drawable m8790e2 = m8790e(obtainStyledAttributes, C5368d.f20788y);
        this.f20734t = m8790e2;
        if (m8790e2 != null) {
            setUnlikeDrawable(m8790e2);
        }
        if (string != null && !string.isEmpty()) {
            this.f20721g = m8787h(string);
        }
        int color = obtainStyledAttributes.getColor(C5368d.f20780q, 0);
        this.f20726l = color;
        if (color != 0) {
            this.f20720f.setStartColor(color);
        }
        int color2 = obtainStyledAttributes.getColor(C5368d.f20779p, 0);
        this.f20727m = color2;
        if (color2 != 0) {
            this.f20720f.setEndColor(color2);
        }
        this.f20724j = obtainStyledAttributes.getColor(C5368d.f20781r, 0);
        int color3 = obtainStyledAttributes.getColor(C5368d.f20782s, 0);
        this.f20725k = color3;
        int i2 = this.f20724j;
        if (i2 != 0 && color3 != 0) {
            this.f20719e.m8802d(i2, color3);
        }
        if (this.f20733s == null && this.f20734t == null) {
            if (this.f20721g != null) {
                m8785j();
            } else {
                setIcon(EnumC5361b.Heart);
            }
        }
        setEnabled(obtainStyledAttributes.getBoolean(C5368d.f20785v, true));
        Boolean valueOf = Boolean.valueOf(obtainStyledAttributes.getBoolean(C5368d.f20787x, false));
        setAnimationScaleFactor(obtainStyledAttributes.getFloat(C5368d.f20778o, 3.0f));
        setLiked(valueOf);
        setOnClickListener(this);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: g */
    private C5360a m8788g(EnumC5361b enumC5361b) {
        for (C5360a c5360a : C5364e.m8775f()) {
            if (c5360a.m8784a().equals(enumC5361b)) {
                return c5360a;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: h */
    private C5360a m8787h(String str) {
        for (C5360a c5360a : C5364e.m8775f()) {
            if (c5360a.m8784a().name().toLowerCase().equals(str.toLowerCase())) {
                return c5360a;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: i */
    private void m8786i() {
        int i = this.f20728n;
        if (i != 0) {
            DotsView dotsView = this.f20719e;
            float f = this.f20729o;
            dotsView.m8801e((int) (i * f), (int) (i * f));
            CircleView circleView = this.f20720f;
            int i2 = this.f20728n;
            circleView.m8811b(i2, i2);
        }
    }

    /* renamed from: j */
    public void m8785j() {
        setLikeDrawableRes(this.f20721g.m8782c());
        setUnlikeDrawableRes(this.f20721g.m8783b());
        this.f20718d.setImageDrawable(this.f20734t);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!this.f20731q) {
            return;
        }
        boolean z = !this.f20730p;
        this.f20730p = z;
        this.f20718d.setImageDrawable(z ? this.f20733s : this.f20734t);
        AbstractC5363d abstractC5363d = this.f20722h;
        if (abstractC5363d != null) {
            if (this.f20730p) {
                abstractC5363d.mo7155e(this);
            } else {
                abstractC5363d.mo7153k(this);
            }
        }
        AnimatorSet animatorSet = this.f20732r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!this.f20730p) {
            return;
        }
        this.f20718d.animate().cancel();
        this.f20718d.setScaleX(0.0f);
        this.f20718d.setScaleY(0.0f);
        this.f20720f.setInnerCircleRadiusProgress(0.0f);
        this.f20720f.setOuterCircleRadiusProgress(0.0f);
        this.f20719e.setCurrentProgress(0.0f);
        this.f20732r = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20720f, CircleView.f20683b, 0.1f, 1.0f);
        ofFloat.setDuration(250L);
        DecelerateInterpolator decelerateInterpolator = f20715a;
        ofFloat.setInterpolator(decelerateInterpolator);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20720f, CircleView.f20682a, 0.1f, 1.0f);
        ofFloat2.setDuration(200L);
        ofFloat2.setStartDelay(200L);
        ofFloat2.setInterpolator(decelerateInterpolator);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f20718d, ImageView.SCALE_Y, 0.2f, 1.0f);
        ofFloat3.setDuration(350L);
        ofFloat3.setStartDelay(250L);
        OvershootInterpolator overshootInterpolator = f20717c;
        ofFloat3.setInterpolator(overshootInterpolator);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f20718d, ImageView.SCALE_X, 0.2f, 1.0f);
        ofFloat4.setDuration(350L);
        ofFloat4.setStartDelay(250L);
        ofFloat4.setInterpolator(overshootInterpolator);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f20719e, DotsView.f20696a, 0.0f, 1.0f);
        ofFloat5.setDuration(900L);
        ofFloat5.setStartDelay(50L);
        ofFloat5.setInterpolator(f20716b);
        this.f20732r.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
        this.f20732r.addListener(new C5359a());
        this.f20732r.start();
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
        if (!this.f20731q) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = false;
            if (action == 1) {
                ViewPropertyAnimator duration = this.f20718d.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L);
                DecelerateInterpolator decelerateInterpolator = f20715a;
                duration.setInterpolator(decelerateInterpolator);
                this.f20718d.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(decelerateInterpolator);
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
        this.f20729o = f;
        m8786i();
    }

    public void setCircleEndColorRes(int i) {
        int m25682b = C0464b.m25682b(getContext(), i);
        this.f20727m = m25682b;
        this.f20720f.setEndColor(m25682b);
    }

    public void setCircleStartColorInt(int i) {
        this.f20726l = i;
        this.f20720f.setStartColor(i);
    }

    public void setCircleStartColorRes(int i) {
        int m25682b = C0464b.m25682b(getContext(), i);
        this.f20726l = m25682b;
        this.f20720f.setStartColor(m25682b);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.f20731q = z;
    }

    public void setIcon(EnumC5361b enumC5361b) {
        C5360a m8788g = m8788g(enumC5361b);
        this.f20721g = m8788g;
        setLikeDrawableRes(m8788g.m8782c());
        setUnlikeDrawableRes(this.f20721g.m8783b());
        this.f20718d.setImageDrawable(this.f20734t);
    }

    public void setIconSizeDp(int i) {
        setIconSizePx((int) C5364e.m8779b(getContext(), i));
    }

    public void setIconSizePx(int i) {
        this.f20728n = i;
        m8786i();
        this.f20734t = C5364e.m8773h(getContext(), this.f20734t, i, i);
        this.f20733s = C5364e.m8773h(getContext(), this.f20733s, i, i);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.f20733s = drawable;
        if (this.f20728n != 0) {
            Context context = getContext();
            int i = this.f20728n;
            this.f20733s = C5364e.m8773h(context, drawable, i, i);
        }
        if (this.f20730p) {
            this.f20718d.setImageDrawable(this.f20733s);
        }
    }

    public void setLikeDrawableRes(int i) {
        this.f20733s = C0464b.m25680d(getContext(), i);
        if (this.f20728n != 0) {
            Context context = getContext();
            Drawable drawable = this.f20733s;
            int i2 = this.f20728n;
            this.f20733s = C5364e.m8773h(context, drawable, i2, i2);
        }
        if (this.f20730p) {
            this.f20718d.setImageDrawable(this.f20733s);
        }
    }

    public void setLiked(Boolean bool) {
        ImageView imageView;
        Drawable drawable;
        if (bool.booleanValue()) {
            this.f20730p = true;
            imageView = this.f20718d;
            drawable = this.f20733s;
        } else {
            this.f20730p = false;
            imageView = this.f20718d;
            drawable = this.f20734t;
        }
        imageView.setImageDrawable(drawable);
    }

    public void setOnAnimationEndListener(AbstractC5362c abstractC5362c) {
        this.f20723i = abstractC5362c;
    }

    public void setOnLikeListener(AbstractC5363d abstractC5363d) {
        this.f20722h = abstractC5363d;
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.f20734t = drawable;
        if (this.f20728n != 0) {
            Context context = getContext();
            int i = this.f20728n;
            this.f20734t = C5364e.m8773h(context, drawable, i, i);
        }
        if (!this.f20730p) {
            this.f20718d.setImageDrawable(this.f20734t);
        }
    }

    public void setUnlikeDrawableRes(int i) {
        this.f20734t = C0464b.m25680d(getContext(), i);
        if (this.f20728n != 0) {
            Context context = getContext();
            Drawable drawable = this.f20734t;
            int i2 = this.f20728n;
            this.f20734t = C5364e.m8773h(context, drawable, i2, i2);
        }
        if (!this.f20730p) {
            this.f20718d.setImageDrawable(this.f20734t);
        }
    }
}
