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
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.c;
import com.like.view.R;

/* loaded from: classes2.dex */
public class LikeButton extends FrameLayout implements View.OnClickListener {
    private static final DecelerateInterpolator F0 = new DecelerateInterpolator();
    private static final AccelerateDecelerateInterpolator G0 = new AccelerateDecelerateInterpolator();
    private static final OvershootInterpolator H0 = new OvershootInterpolator(4.0f);
    private boolean A0;
    private boolean B0;
    private AnimatorSet C0;
    private Drawable D0;
    private Drawable E0;
    private ImageView o0;
    private DotsView p0;
    private CircleView q0;
    private com.like.a r0;
    private c s0;
    private b t0;
    private int u0;
    private int v0;
    private int w0;
    private int x0;
    private int y0;
    private float z0;

    /* loaded from: classes2.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            LikeButton.this.q0.setInnerCircleRadiusProgress(0.0f);
            LikeButton.this.q0.setOuterCircleRadiusProgress(0.0f);
            LikeButton.this.p0.setCurrentProgress(0.0f);
            LikeButton.this.o0.setScaleX(1.0f);
            LikeButton.this.o0.setScaleY(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (LikeButton.this.t0 != null) {
                LikeButton.this.t0.a(LikeButton.this);
            }
        }
    }

    public LikeButton(Context context) {
        this(context, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.B0) {
            this.A0 = !this.A0;
            this.o0.setImageDrawable(this.A0 ? this.D0 : this.E0);
            c cVar = this.s0;
            if (cVar != null) {
                if (this.A0) {
                    cVar.a(this);
                } else {
                    cVar.b(this);
                }
            }
            AnimatorSet animatorSet = this.C0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.A0) {
                this.o0.animate().cancel();
                this.o0.setScaleX(0.0f);
                this.o0.setScaleY(0.0f);
                this.q0.setInnerCircleRadiusProgress(0.0f);
                this.q0.setOuterCircleRadiusProgress(0.0f);
                this.p0.setCurrentProgress(0.0f);
                this.C0 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.q0, CircleView.B0, 0.1f, 1.0f);
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(F0);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.q0, CircleView.A0, 0.1f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setStartDelay(200L);
                ofFloat2.setInterpolator(F0);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.o0, ImageView.SCALE_Y, 0.2f, 1.0f);
                ofFloat3.setDuration(350L);
                ofFloat3.setStartDelay(250L);
                ofFloat3.setInterpolator(H0);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.o0, ImageView.SCALE_X, 0.2f, 1.0f);
                ofFloat4.setDuration(350L);
                ofFloat4.setStartDelay(250L);
                ofFloat4.setInterpolator(H0);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.p0, DotsView.I0, 0.0f, 1.0f);
                ofFloat5.setDuration(900L);
                ofFloat5.setStartDelay(50L);
                ofFloat5.setInterpolator(G0);
                this.C0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
                this.C0.addListener(new a());
                this.C0.start();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.B0) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = false;
            if (action == 1) {
                this.o0.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).setInterpolator(F0);
                this.o0.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(F0);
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

    public void setAnimationScaleFactor(float f) {
        this.z0 = f;
        c();
    }

    public void setCircleEndColorRes(@ColorRes int i) {
        this.x0 = c.a(getContext(), i);
        this.q0.setEndColor(this.x0);
    }

    public void setCircleStartColorInt(@ColorInt int i) {
        this.w0 = i;
        this.q0.setStartColor(i);
    }

    public void setCircleStartColorRes(@ColorRes int i) {
        this.w0 = c.a(getContext(), i);
        this.q0.setStartColor(this.w0);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.B0 = z;
    }

    public void setIcon(IconType iconType) {
        this.r0 = a(iconType);
        setLikeDrawableRes(this.r0.c());
        setUnlikeDrawableRes(this.r0.b());
        this.o0.setImageDrawable(this.E0);
    }

    public void setIconSizeDp(int i) {
        setIconSizePx((int) d.a(getContext(), i));
    }

    public void setIconSizePx(int i) {
        this.y0 = i;
        c();
        this.E0 = d.a(getContext(), this.E0, i, i);
        this.D0 = d.a(getContext(), this.D0, i, i);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.D0 = drawable;
        if (this.y0 != 0) {
            Context context = getContext();
            int i = this.y0;
            this.D0 = d.a(context, drawable, i, i);
        }
        if (this.A0) {
            this.o0.setImageDrawable(this.D0);
        }
    }

    public void setLikeDrawableRes(@DrawableRes int i) {
        this.D0 = c.c(getContext(), i);
        if (this.y0 != 0) {
            Context context = getContext();
            Drawable drawable = this.D0;
            int i2 = this.y0;
            this.D0 = d.a(context, drawable, i2, i2);
        }
        if (this.A0) {
            this.o0.setImageDrawable(this.D0);
        }
    }

    public void setLiked(Boolean bool) {
        if (bool.booleanValue()) {
            this.A0 = true;
            this.o0.setImageDrawable(this.D0);
            return;
        }
        this.A0 = false;
        this.o0.setImageDrawable(this.E0);
    }

    public void setOnAnimationEndListener(b bVar) {
        this.t0 = bVar;
    }

    public void setOnLikeListener(c cVar) {
        this.s0 = cVar;
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.E0 = drawable;
        if (this.y0 != 0) {
            Context context = getContext();
            int i = this.y0;
            this.E0 = d.a(context, drawable, i, i);
        }
        if (!this.A0) {
            this.o0.setImageDrawable(this.E0);
        }
    }

    public void setUnlikeDrawableRes(@DrawableRes int i) {
        this.E0 = c.c(getContext(), i);
        if (this.y0 != 0) {
            Context context = getContext();
            Drawable drawable = this.E0;
            int i2 = this.y0;
            this.E0 = d.a(context, drawable, i2, i2);
        }
        if (!this.A0) {
            this.o0.setImageDrawable(this.E0);
        }
    }

    public LikeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context, AttributeSet attributeSet, int i) {
        int i2;
        LayoutInflater.from(getContext()).inflate(R.layout.likeview, (ViewGroup) this, true);
        this.o0 = (ImageView) findViewById(R.id.icon);
        this.p0 = (DotsView) findViewById(R.id.dots);
        this.q0 = (CircleView) findViewById(R.id.circle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LikeButton, i, 0);
        this.y0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.LikeButton_icon_size, -1);
        if (this.y0 == -1) {
            this.y0 = 40;
        }
        String string = obtainStyledAttributes.getString(R.styleable.LikeButton_icon_type);
        this.D0 = a(obtainStyledAttributes, R.styleable.LikeButton_like_drawable);
        Drawable drawable = this.D0;
        if (drawable != null) {
            setLikeDrawable(drawable);
        }
        this.E0 = a(obtainStyledAttributes, R.styleable.LikeButton_unlike_drawable);
        Drawable drawable2 = this.E0;
        if (drawable2 != null) {
            setUnlikeDrawable(drawable2);
        }
        if (string != null && !string.isEmpty()) {
            this.r0 = a(string);
        }
        this.w0 = obtainStyledAttributes.getColor(R.styleable.LikeButton_circle_start_color, 0);
        int i3 = this.w0;
        if (i3 != 0) {
            this.q0.setStartColor(i3);
        }
        this.x0 = obtainStyledAttributes.getColor(R.styleable.LikeButton_circle_end_color, 0);
        int i4 = this.x0;
        if (i4 != 0) {
            this.q0.setEndColor(i4);
        }
        this.u0 = obtainStyledAttributes.getColor(R.styleable.LikeButton_dots_primary_color, 0);
        this.v0 = obtainStyledAttributes.getColor(R.styleable.LikeButton_dots_secondary_color, 0);
        int i5 = this.u0;
        if (!(i5 == 0 || (i2 = this.v0) == 0)) {
            this.p0.a(i5, i2);
        }
        if (this.D0 == null && this.E0 == null) {
            if (this.r0 != null) {
                b();
            } else {
                setIcon(IconType.Heart);
            }
        }
        setEnabled(obtainStyledAttributes.getBoolean(R.styleable.LikeButton_is_enabled, true));
        Boolean valueOf = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.LikeButton_liked, false));
        setAnimationScaleFactor(obtainStyledAttributes.getFloat(R.styleable.LikeButton_anim_scale_factor, 3.0f));
        setLiked(valueOf);
        setOnClickListener(this);
        obtainStyledAttributes.recycle();
    }

    private void c() {
        int i = this.y0;
        if (i != 0) {
            DotsView dotsView = this.p0;
            float f = this.z0;
            dotsView.b((int) (i * f), (int) (i * f));
            CircleView circleView = this.q0;
            int i2 = this.y0;
            circleView.a(i2, i2);
        }
    }

    public void b() {
        setLikeDrawableRes(this.r0.c());
        setUnlikeDrawableRes(this.r0.b());
        this.o0.setImageDrawable(this.E0);
    }

    public LikeButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (!isInEditMode()) {
            a(context, attributeSet, i);
        }
    }

    public void b(@ColorRes int i, @ColorRes int i2) {
        this.p0.a(c.a(getContext(), i), c.a(getContext(), i2));
    }

    private Drawable a(TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, -1);
        if (-1 != resourceId) {
            return c.c(getContext(), resourceId);
        }
        return null;
    }

    private com.like.a a(String str) {
        for (com.like.a aVar : d.a()) {
            if (aVar.a().name().toLowerCase().equals(str.toLowerCase())) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    private com.like.a a(IconType iconType) {
        for (com.like.a aVar : d.a()) {
            if (aVar.a().equals(iconType)) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    public void a(@ColorInt int i, @ColorInt int i2) {
        this.p0.a(i, i2);
    }

    public boolean a() {
        return this.A0;
    }
}
