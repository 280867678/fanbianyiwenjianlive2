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
import android.support.p001v4.content.ContextCompat;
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
import p067e.p265o.C4723d;
import p067e.p265o.Icon;
import p067e.p265o.OnAnimationEndListener;
import p067e.p265o.OnLikeListener;

/* loaded from: classes.dex */
public class LikeButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: s */
    public static final DecelerateInterpolator f3991s = new DecelerateInterpolator();

    /* renamed from: t */
    public static final AccelerateDecelerateInterpolator f3992t = new AccelerateDecelerateInterpolator();

    /* renamed from: u */
    public static final OvershootInterpolator f3993u = new OvershootInterpolator(4.0f);

    /* renamed from: b */
    public ImageView f3994b;

    /* renamed from: c */
    public DotsView f3995c;

    /* renamed from: d */
    public CircleView f3996d;

    /* renamed from: e */
    public Icon f3997e;

    /* renamed from: f */
    public OnLikeListener f3998f;

    /* renamed from: g */
    public OnAnimationEndListener f3999g;

    /* renamed from: h */
    public int f4000h;

    /* renamed from: i */
    public int f4001i;

    /* renamed from: j */
    public int f4002j;

    /* renamed from: k */
    public int f4003k;

    /* renamed from: l */
    public int f4004l;

    /* renamed from: m */
    public float f4005m;

    /* renamed from: n */
    public boolean f4006n;

    /* renamed from: o */
    public boolean f4007o;

    /* renamed from: p */
    public AnimatorSet f4008p;

    /* renamed from: q */
    public Drawable f4009q;

    /* renamed from: r */
    public Drawable f4010r;

    /* renamed from: com.like.LikeButton$a */
    /* loaded from: classes.dex */
    public class C1637a extends AnimatorListenerAdapter {
        public C1637a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            LikeButton.this.f3996d.setInnerCircleRadiusProgress(0.0f);
            LikeButton.this.f3996d.setOuterCircleRadiusProgress(0.0f);
            LikeButton.this.f3995c.setCurrentProgress(0.0f);
            LikeButton.this.f3994b.setScaleX(1.0f);
            LikeButton.this.f3994b.setScaleY(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (LikeButton.this.f3999g != null) {
                LikeButton.this.f3999g.m4918a(LikeButton.this);
            }
        }
    }

    public LikeButton(Context context) {
        this(context, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f4007o) {
            this.f4006n = !this.f4006n;
            this.f3994b.setImageDrawable(this.f4006n ? this.f4009q : this.f4010r);
            OnLikeListener cVar = this.f3998f;
            if (cVar != null) {
                if (this.f4006n) {
                    cVar.mo4917a(this);
                } else {
                    cVar.mo4916b(this);
                }
            }
            AnimatorSet animatorSet = this.f4008p;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.f4006n) {
                this.f3994b.animate().cancel();
                this.f3994b.setScaleX(0.0f);
                this.f3994b.setScaleY(0.0f);
                this.f3996d.setInnerCircleRadiusProgress(0.0f);
                this.f3996d.setOuterCircleRadiusProgress(0.0f);
                this.f3995c.setCurrentProgress(0.0f);
                this.f4008p = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f3996d, CircleView.f3959o, 0.1f, 1.0f);
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(f3991s);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f3996d, CircleView.f3958n, 0.1f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setStartDelay(200L);
                ofFloat2.setInterpolator(f3991s);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f3994b, ImageView.SCALE_Y, 0.2f, 1.0f);
                ofFloat3.setDuration(350L);
                ofFloat3.setStartDelay(250L);
                ofFloat3.setInterpolator(f3993u);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f3994b, ImageView.SCALE_X, 0.2f, 1.0f);
                ofFloat4.setDuration(350L);
                ofFloat4.setStartDelay(250L);
                ofFloat4.setInterpolator(f3993u);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f3995c, DotsView.f3972t, 0.0f, 1.0f);
                ofFloat5.setDuration(900L);
                ofFloat5.setStartDelay(50L);
                ofFloat5.setInterpolator(f3992t);
                this.f4008p.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
                this.f4008p.addListener(new C1637a());
                this.f4008p.start();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f4007o) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = false;
            if (action == 1) {
                this.f3994b.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).setInterpolator(f3991s);
                this.f3994b.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f3991s);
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
        this.f4005m = f;
        m18710a();
    }

    public void setCircleEndColorRes(@ColorRes int i) {
        this.f4003k = ContextCompat.getColor(getContext(), i);
        this.f3996d.setEndColor(this.f4003k);
    }

    public void setCircleStartColorInt(@ColorInt int i) {
        this.f4002j = i;
        this.f3996d.setStartColor(i);
    }

    public void setCircleStartColorRes(@ColorRes int i) {
        this.f4002j = ContextCompat.getColor(getContext(), i);
        this.f3996d.setStartColor(this.f4002j);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.f4007o = z;
    }

    public void setExplodingDotColorsInt(@ColorInt int i, @ColorInt int i2) {
        this.f3995c.setColors(i, i2);
    }

    public void setExplodingDotColorsRes(@ColorRes int i, @ColorRes int i2) {
        this.f3995c.setColors(ContextCompat.getColor(getContext(), i), ContextCompat.getColor(getContext(), i2));
    }

    public void setIcon(IconType iconType) {
        this.f3997e = m18707a(iconType);
        setLikeDrawableRes(this.f3997e.m4919c());
        setUnlikeDrawableRes(this.f3997e.m4920b());
        this.f3994b.setImageDrawable(this.f4010r);
    }

    public void setIconSizeDp(int i) {
        setIconSizePx((int) C4723d.m4912a(getContext(), i));
    }

    public void setIconSizePx(int i) {
        this.f4004l = i;
        m18710a();
        this.f4010r = C4723d.m4911a(getContext(), this.f4010r, i, i);
        this.f4009q = C4723d.m4911a(getContext(), this.f4009q, i, i);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.f4009q = drawable;
        if (this.f4004l != 0) {
            Context context = getContext();
            int i = this.f4004l;
            this.f4009q = C4723d.m4911a(context, drawable, i, i);
        }
        if (this.f4006n) {
            this.f3994b.setImageDrawable(this.f4009q);
        }
    }

    public void setLikeDrawableRes(@DrawableRes int i) {
        this.f4009q = ContextCompat.getDrawable(getContext(), i);
        if (this.f4004l != 0) {
            Context context = getContext();
            Drawable drawable = this.f4009q;
            int i2 = this.f4004l;
            this.f4009q = C4723d.m4911a(context, drawable, i2, i2);
        }
        if (this.f4006n) {
            this.f3994b.setImageDrawable(this.f4009q);
        }
    }

    public void setLiked(Boolean bool) {
        if (bool.booleanValue()) {
            this.f4006n = true;
            this.f3994b.setImageDrawable(this.f4009q);
            return;
        }
        this.f4006n = false;
        this.f3994b.setImageDrawable(this.f4010r);
    }

    public void setOnAnimationEndListener(OnAnimationEndListener bVar) {
        this.f3999g = bVar;
    }

    public void setOnLikeListener(OnLikeListener cVar) {
        this.f3998f = cVar;
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.f4010r = drawable;
        if (this.f4004l != 0) {
            Context context = getContext();
            int i = this.f4004l;
            this.f4010r = C4723d.m4911a(context, drawable, i, i);
        }
        if (!this.f4006n) {
            this.f3994b.setImageDrawable(this.f4010r);
        }
    }

    public void setUnlikeDrawableRes(@DrawableRes int i) {
        this.f4010r = ContextCompat.getDrawable(getContext(), i);
        if (this.f4004l != 0) {
            Context context = getContext();
            Drawable drawable = this.f4010r;
            int i2 = this.f4004l;
            this.f4010r = C4723d.m4911a(context, drawable, i2, i2);
        }
        if (!this.f4006n) {
            this.f3994b.setImageDrawable(this.f4010r);
        }
    }

    public LikeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m18709a(Context context, AttributeSet attributeSet, int i) {
        int i2;
        LayoutInflater.from(getContext()).inflate(R$layout.likeview, (ViewGroup) this, true);
        this.f3994b = (ImageView) findViewById(R$id.icon);
        this.f3995c = (DotsView) findViewById(R$id.dots);
        this.f3996d = (CircleView) findViewById(R$id.circle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.LikeButton, i, 0);
        this.f4004l = obtainStyledAttributes.getDimensionPixelSize(R$styleable.LikeButton_icon_size, -1);
        if (this.f4004l == -1) {
            this.f4004l = 40;
        }
        String string = obtainStyledAttributes.getString(R$styleable.LikeButton_icon_type);
        this.f4009q = m18708a(obtainStyledAttributes, R$styleable.LikeButton_like_drawable);
        Drawable drawable = this.f4009q;
        if (drawable != null) {
            setLikeDrawable(drawable);
        }
        this.f4010r = m18708a(obtainStyledAttributes, R$styleable.LikeButton_unlike_drawable);
        Drawable drawable2 = this.f4010r;
        if (drawable2 != null) {
            setUnlikeDrawable(drawable2);
        }
        if (string != null && !string.isEmpty()) {
            this.f3997e = m18705a(string);
        }
        this.f4002j = obtainStyledAttributes.getColor(R$styleable.LikeButton_circle_start_color, 0);
        int i3 = this.f4002j;
        if (i3 != 0) {
            this.f3996d.setStartColor(i3);
        }
        this.f4003k = obtainStyledAttributes.getColor(R$styleable.LikeButton_circle_end_color, 0);
        int i4 = this.f4003k;
        if (i4 != 0) {
            this.f3996d.setEndColor(i4);
        }
        this.f4000h = obtainStyledAttributes.getColor(R$styleable.LikeButton_dots_primary_color, 0);
        this.f4001i = obtainStyledAttributes.getColor(R$styleable.LikeButton_dots_secondary_color, 0);
        int i5 = this.f4000h;
        if (!(i5 == 0 || (i2 = this.f4001i) == 0)) {
            this.f3995c.setColors(i5, i2);
        }
        if (this.f4009q == null && this.f4010r == null) {
            if (this.f3997e != null) {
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

    public LikeButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (!isInEditMode()) {
            m18709a(context, attributeSet, i);
        }
    }

    public void setIcon() {
        setLikeDrawableRes(this.f3997e.m4919c());
        setUnlikeDrawableRes(this.f3997e.m4920b());
        this.f3994b.setImageDrawable(this.f4010r);
    }

    /* renamed from: a */
    public final Drawable m18708a(TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, -1);
        if (-1 != resourceId) {
            return ContextCompat.getDrawable(getContext(), resourceId);
        }
        return null;
    }

    /* renamed from: a */
    public final Icon m18705a(String str) {
        for (Icon aVar : C4723d.m4915a()) {
            if (aVar.m4921a().name().toLowerCase().equals(str.toLowerCase())) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: a */
    public final Icon m18707a(IconType iconType) {
        for (Icon aVar : C4723d.m4915a()) {
            if (aVar.m4921a().equals(iconType)) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: a */
    public final void m18710a() {
        int i = this.f4004l;
        if (i != 0) {
            DotsView dotsView = this.f3995c;
            float f = this.f4005m;
            dotsView.setSize((int) (i * f), (int) (i * f));
            CircleView circleView = this.f3996d;
            int i2 = this.f4004l;
            circleView.setSize(i2, i2);
        }
    }
}
