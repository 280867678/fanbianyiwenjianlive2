package com.like;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.annotation.ColorInt;
import android.support.annotation.ColorRes;
import android.support.annotation.DrawableRes;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.like.view.R$id;
import com.like.view.R$layout;
import com.like.view.R$styleable;
import e.o.b;
import e.o.c;
import e.o.d;

/* loaded from: classes.dex */
public class LikeButton extends FrameLayout implements View.OnClickListener {
    public static final DecelerateInterpolator s = new DecelerateInterpolator();
    public static final AccelerateDecelerateInterpolator t = new AccelerateDecelerateInterpolator();
    public static final OvershootInterpolator u = new OvershootInterpolator(4.0f);

    /* renamed from: b  reason: collision with root package name */
    public ImageView f2809b;

    /* renamed from: c  reason: collision with root package name */
    public DotsView f2810c;

    /* renamed from: d  reason: collision with root package name */
    public CircleView f2811d;

    /* renamed from: e  reason: collision with root package name */
    public e.o.a f2812e;

    /* renamed from: f  reason: collision with root package name */
    public c f2813f;

    /* renamed from: g  reason: collision with root package name */
    public b f2814g;

    /* renamed from: h  reason: collision with root package name */
    public int f2815h;

    /* renamed from: i  reason: collision with root package name */
    public int f2816i;
    public int j;
    public int k;
    public int l;
    public float m;
    public boolean n;
    public boolean o;
    public AnimatorSet p;
    public Drawable q;
    public Drawable r;

    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            LikeButton.this.f2811d.setInnerCircleRadiusProgress(0.0f);
            LikeButton.this.f2811d.setOuterCircleRadiusProgress(0.0f);
            LikeButton.this.f2810c.setCurrentProgress(0.0f);
            LikeButton.this.f2809b.setScaleX(1.0f);
            LikeButton.this.f2809b.setScaleY(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (LikeButton.this.f2814g != null) {
                LikeButton.this.f2814g.a(LikeButton.this);
            }
        }
    }

    public LikeButton(Context context) {
        this(context, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.o) {
            this.n = !this.n;
            this.f2809b.setImageDrawable(this.n ? this.q : this.r);
            c cVar = this.f2813f;
            if (cVar != null) {
                if (this.n) {
                    cVar.a(this);
                } else {
                    cVar.b(this);
                }
            }
            AnimatorSet animatorSet = this.p;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.n) {
                this.f2809b.animate().cancel();
                this.f2809b.setScaleX(0.0f);
                this.f2809b.setScaleY(0.0f);
                this.f2811d.setInnerCircleRadiusProgress(0.0f);
                this.f2811d.setOuterCircleRadiusProgress(0.0f);
                this.f2810c.setCurrentProgress(0.0f);
                this.p = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f2811d, CircleView.o, 0.1f, 1.0f);
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(s);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f2811d, CircleView.n, 0.1f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setStartDelay(200L);
                ofFloat2.setInterpolator(s);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f2809b, ImageView.SCALE_Y, 0.2f, 1.0f);
                ofFloat3.setDuration(350L);
                ofFloat3.setStartDelay(250L);
                ofFloat3.setInterpolator(u);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f2809b, ImageView.SCALE_X, 0.2f, 1.0f);
                ofFloat4.setDuration(350L);
                ofFloat4.setStartDelay(250L);
                ofFloat4.setInterpolator(u);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f2810c, DotsView.t, 0.0f, 1.0f);
                ofFloat5.setDuration(900L);
                ofFloat5.setStartDelay(50L);
                ofFloat5.setInterpolator(t);
                this.p.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
                this.p.addListener(new a());
                this.p.start();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.o) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = false;
            if (action == 1) {
                this.f2809b.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).setInterpolator(s);
                this.f2809b.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(s);
                if (isPressed()) {
                    performClick();
                    setPressed(false);
                }
            } else if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (x > 0.0f && x < getWidth() && y > 0.0f && y < getHeight()) {
                    z = true;
                }
                if (isPressed() != z) {
                    setPressed(z);
                }
            } else if (action == 3) {
                setPressed(false);
            }
        } else {
            setPressed(true);
        }
        return true;
    }

    public void setAnimationScaleFactor(float f2) {
        this.m = f2;
        a();
    }

    public void setCircleEndColorRes(@ColorRes int i2) {
        this.k = ContextCompat.getColor(getContext(), i2);
        this.f2811d.setEndColor(this.k);
    }

    public void setCircleStartColorInt(@ColorInt int i2) {
        this.j = i2;
        this.f2811d.setStartColor(i2);
    }

    public void setCircleStartColorRes(@ColorRes int i2) {
        this.j = ContextCompat.getColor(getContext(), i2);
        this.f2811d.setStartColor(this.j);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.o = z;
    }

    public void setExplodingDotColorsInt(@ColorInt int i2, @ColorInt int i3) {
        this.f2810c.setColors(i2, i3);
    }

    public void setExplodingDotColorsRes(@ColorRes int i2, @ColorRes int i3) {
        this.f2810c.setColors(ContextCompat.getColor(getContext(), i2), ContextCompat.getColor(getContext(), i3));
    }

    public void setIcon(IconType iconType) {
        this.f2812e = a(iconType);
        setLikeDrawableRes(this.f2812e.c());
        setUnlikeDrawableRes(this.f2812e.b());
        this.f2809b.setImageDrawable(this.r);
    }

    public void setIconSizeDp(int i2) {
        setIconSizePx((int) d.a(getContext(), i2));
    }

    public void setIconSizePx(int i2) {
        this.l = i2;
        a();
        this.r = d.a(getContext(), this.r, i2, i2);
        this.q = d.a(getContext(), this.q, i2, i2);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.q = drawable;
        if (this.l != 0) {
            Context context = getContext();
            int i2 = this.l;
            this.q = d.a(context, drawable, i2, i2);
        }
        if (this.n) {
            this.f2809b.setImageDrawable(this.q);
        }
    }

    public void setLikeDrawableRes(@DrawableRes int i2) {
        this.q = ContextCompat.getDrawable(getContext(), i2);
        if (this.l != 0) {
            Context context = getContext();
            Drawable drawable = this.q;
            int i3 = this.l;
            this.q = d.a(context, drawable, i3, i3);
        }
        if (this.n) {
            this.f2809b.setImageDrawable(this.q);
        }
    }

    public void setLiked(Boolean bool) {
        if (bool.booleanValue()) {
            this.n = true;
            this.f2809b.setImageDrawable(this.q);
            return;
        }
        this.n = false;
        this.f2809b.setImageDrawable(this.r);
    }

    public void setOnAnimationEndListener(b bVar) {
        this.f2814g = bVar;
    }

    public void setOnLikeListener(c cVar) {
        this.f2813f = cVar;
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.r = drawable;
        if (this.l != 0) {
            Context context = getContext();
            int i2 = this.l;
            this.r = d.a(context, drawable, i2, i2);
        }
        if (!this.n) {
            this.f2809b.setImageDrawable(this.r);
        }
    }

    public void setUnlikeDrawableRes(@DrawableRes int i2) {
        this.r = ContextCompat.getDrawable(getContext(), i2);
        if (this.l != 0) {
            Context context = getContext();
            Drawable drawable = this.r;
            int i3 = this.l;
            this.r = d.a(context, drawable, i3, i3);
        }
        if (!this.n) {
            this.f2809b.setImageDrawable(this.r);
        }
    }

    public LikeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i2) {
        int i3;
        LayoutInflater.from(getContext()).inflate(R$layout.likeview, (ViewGroup) this, true);
        this.f2809b = (ImageView) findViewById(R$id.icon);
        this.f2810c = (DotsView) findViewById(R$id.dots);
        this.f2811d = (CircleView) findViewById(R$id.circle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.LikeButton, i2, 0);
        this.l = obtainStyledAttributes.getDimensionPixelSize(R$styleable.LikeButton_icon_size, -1);
        if (this.l == -1) {
            this.l = 40;
        }
        String string = obtainStyledAttributes.getString(R$styleable.LikeButton_icon_type);
        this.q = a(obtainStyledAttributes, R$styleable.LikeButton_like_drawable);
        Drawable drawable = this.q;
        if (drawable != null) {
            setLikeDrawable(drawable);
        }
        this.r = a(obtainStyledAttributes, R$styleable.LikeButton_unlike_drawable);
        Drawable drawable2 = this.r;
        if (drawable2 != null) {
            setUnlikeDrawable(drawable2);
        }
        if (string != null && !string.isEmpty()) {
            this.f2812e = a(string);
        }
        this.j = obtainStyledAttributes.getColor(R$styleable.LikeButton_circle_start_color, 0);
        int i4 = this.j;
        if (i4 != 0) {
            this.f2811d.setStartColor(i4);
        }
        this.k = obtainStyledAttributes.getColor(R$styleable.LikeButton_circle_end_color, 0);
        int i5 = this.k;
        if (i5 != 0) {
            this.f2811d.setEndColor(i5);
        }
        this.f2815h = obtainStyledAttributes.getColor(R$styleable.LikeButton_dots_primary_color, 0);
        this.f2816i = obtainStyledAttributes.getColor(R$styleable.LikeButton_dots_secondary_color, 0);
        int i6 = this.f2815h;
        if (!(i6 == 0 || (i3 = this.f2816i) == 0)) {
            this.f2810c.setColors(i6, i3);
        }
        if (this.q == null && this.r == null) {
            if (this.f2812e != null) {
                setIcon();
            } else {
                setIcon(IconType.Heart);
            }
        }
        setEnabled(obtainStyledAttributes.getBoolean(R$styleable.LikeButton_is_enabled, true));
        Boolean valueOf = Boolean.valueOf(obtainStyledAttributes.getBoolean(R$styleable.LikeButton_liked, false));
        setAnimationScaleFactor(obtainStyledAttributes.getFloat(R$styleable.LikeButton_anim_scale_factor, 3.0f));
        setLiked(valueOf);
        setOnClickListener(this);
        obtainStyledAttributes.recycle();
    }

    public LikeButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        if (!isInEditMode()) {
            a(context, attributeSet, i2);
        }
    }

    public void setIcon() {
        setLikeDrawableRes(this.f2812e.c());
        setUnlikeDrawableRes(this.f2812e.b());
        this.f2809b.setImageDrawable(this.r);
    }

    public final Drawable a(TypedArray typedArray, int i2) {
        int resourceId = typedArray.getResourceId(i2, -1);
        if (-1 != resourceId) {
            return ContextCompat.getDrawable(getContext(), resourceId);
        }
        return null;
    }

    public final e.o.a a(String str) {
        for (e.o.a aVar : d.a()) {
            if (aVar.a().name().toLowerCase().equals(str.toLowerCase())) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    public final e.o.a a(IconType iconType) {
        for (e.o.a aVar : d.a()) {
            if (aVar.a().equals(iconType)) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    public final void a() {
        int i2 = this.l;
        if (i2 != 0) {
            DotsView dotsView = this.f2810c;
            float f2 = this.m;
            dotsView.setSize((int) (i2 * f2), (int) (i2 * f2));
            CircleView circleView = this.f2811d;
            int i3 = this.l;
            circleView.setSize(i3, i3);
        }
    }
}
