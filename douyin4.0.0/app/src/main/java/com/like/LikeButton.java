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
import androidx.core.content.ContextCompat;
import com.like.view.C4760R;

/* loaded from: classes2.dex */
public class LikeButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    private static final DecelerateInterpolator f27099a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final AccelerateDecelerateInterpolator f27100b = new AccelerateDecelerateInterpolator();

    /* renamed from: c */
    private static final OvershootInterpolator f27101c = new OvershootInterpolator(4.0f);

    /* renamed from: d */
    private ImageView f27102d;

    /* renamed from: e */
    private DotsView f27103e;

    /* renamed from: f */
    private CircleView f27104f;

    /* renamed from: g */
    private Icon f27105g;

    /* renamed from: h */
    private OnLikeListener f27106h;

    /* renamed from: i */
    private OnAnimationEndListener f27107i;

    /* renamed from: j */
    private int f27108j;

    /* renamed from: k */
    private int f27109k;

    /* renamed from: l */
    private int f27110l;

    /* renamed from: m */
    private int f27111m;

    /* renamed from: n */
    private int f27112n;

    /* renamed from: o */
    private float f27113o;

    /* renamed from: p */
    private boolean f27114p;

    /* renamed from: q */
    private boolean f27115q;

    /* renamed from: r */
    private AnimatorSet f27116r;

    /* renamed from: s */
    private Drawable f27117s;

    /* renamed from: t */
    private Drawable f27118t;

    public LikeButton(Context context) {
        this(context, null);
    }

    public LikeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LikeButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (!isInEditMode()) {
            m14176a(context, attributeSet, i);
        }
    }

    /* renamed from: a */
    private void m14176a(Context context, AttributeSet attributeSet, int i) {
        int i2;
        LayoutInflater.from(getContext()).inflate(C4760R.C4763layout.likeview, (ViewGroup) this, true);
        this.f27102d = (ImageView) findViewById(C4760R.C4762id.icon);
        this.f27103e = (DotsView) findViewById(C4760R.C4762id.dots);
        this.f27104f = (CircleView) findViewById(C4760R.C4762id.circle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4760R.styleable.LikeButton, i, 0);
        this.f27112n = obtainStyledAttributes.getDimensionPixelSize(C4760R.styleable.LikeButton_icon_size, -1);
        if (this.f27112n == -1) {
            this.f27112n = 40;
        }
        String string = obtainStyledAttributes.getString(C4760R.styleable.LikeButton_icon_type);
        this.f27117s = m14175a(obtainStyledAttributes, C4760R.styleable.LikeButton_like_drawable);
        Drawable drawable = this.f27117s;
        if (drawable != null) {
            setLikeDrawable(drawable);
        }
        this.f27118t = m14175a(obtainStyledAttributes, C4760R.styleable.LikeButton_unlike_drawable);
        Drawable drawable2 = this.f27118t;
        if (drawable2 != null) {
            setUnlikeDrawable(drawable2);
        }
        if (string != null && !string.isEmpty()) {
            this.f27105g = m14172a(string);
        }
        this.f27110l = obtainStyledAttributes.getColor(C4760R.styleable.LikeButton_circle_start_color, 0);
        int i3 = this.f27110l;
        if (i3 != 0) {
            this.f27104f.setStartColor(i3);
        }
        this.f27111m = obtainStyledAttributes.getColor(C4760R.styleable.LikeButton_circle_end_color, 0);
        int i4 = this.f27111m;
        if (i4 != 0) {
            this.f27104f.setEndColor(i4);
        }
        this.f27108j = obtainStyledAttributes.getColor(C4760R.styleable.LikeButton_dots_primary_color, 0);
        this.f27109k = obtainStyledAttributes.getColor(C4760R.styleable.LikeButton_dots_secondary_color, 0);
        int i5 = this.f27108j;
        if (!(i5 == 0 || (i2 = this.f27109k) == 0)) {
            this.f27103e.m14188a(i5, i2);
        }
        if (this.f27117s == null && this.f27118t == null) {
            if (this.f27105g != null) {
                m14178a();
            } else {
                setIcon(IconType.Heart);
            }
        }
        setEnabled(obtainStyledAttributes.getBoolean(C4760R.styleable.LikeButton_is_enabled, true));
        Boolean valueOf = Boolean.valueOf(obtainStyledAttributes.getBoolean(C4760R.styleable.LikeButton_liked, false));
        setAnimationScaleFactor(obtainStyledAttributes.getFloat(C4760R.styleable.LikeButton_anim_scale_factor, 3.0f));
        setLiked(valueOf);
        setOnClickListener(this);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private Drawable m14175a(TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, -1);
        if (-1 != resourceId) {
            return ContextCompat.m39737a(getContext(), resourceId);
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f27115q) {
            this.f27114p = !this.f27114p;
            this.f27102d.setImageDrawable(this.f27114p ? this.f27117s : this.f27118t);
            OnLikeListener cVar = this.f27106h;
            if (cVar != null) {
                if (this.f27114p) {
                    cVar.mo8850a(this);
                } else {
                    cVar.mo8849b(this);
                }
            }
            AnimatorSet animatorSet = this.f27116r;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.f27114p) {
                this.f27102d.animate().cancel();
                this.f27102d.setScaleX(0.0f);
                this.f27102d.setScaleY(0.0f);
                this.f27104f.setInnerCircleRadiusProgress(0.0f);
                this.f27104f.setOuterCircleRadiusProgress(0.0f);
                this.f27103e.setCurrentProgress(0.0f);
                this.f27116r = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f27104f, CircleView.f27064b, 0.1f, 1.0f);
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(f27099a);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f27104f, CircleView.f27063a, 0.1f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setStartDelay(200L);
                ofFloat2.setInterpolator(f27099a);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f27102d, ImageView.SCALE_Y, 0.2f, 1.0f);
                ofFloat3.setDuration(350L);
                ofFloat3.setStartDelay(250L);
                ofFloat3.setInterpolator(f27101c);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f27102d, ImageView.SCALE_X, 0.2f, 1.0f);
                ofFloat4.setDuration(350L);
                ofFloat4.setStartDelay(250L);
                ofFloat4.setInterpolator(f27101c);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f27103e, DotsView.f27077a, 0.0f, 1.0f);
                ofFloat5.setDuration(900L);
                ofFloat5.setStartDelay(50L);
                ofFloat5.setInterpolator(f27100b);
                this.f27116r.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
                this.f27116r.addListener(new AnimatorListenerAdapter() { // from class: com.like.LikeButton.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        LikeButton.this.f27104f.setInnerCircleRadiusProgress(0.0f);
                        LikeButton.this.f27104f.setOuterCircleRadiusProgress(0.0f);
                        LikeButton.this.f27103e.setCurrentProgress(0.0f);
                        LikeButton.this.f27102d.setScaleX(1.0f);
                        LikeButton.this.f27102d.setScaleY(1.0f);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (LikeButton.this.f27107i != null) {
                            LikeButton.this.f27107i.m14159a(LikeButton.this);
                        }
                    }
                });
                this.f27116r.start();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f27115q) {
            return true;
        }
        boolean z = false;
        switch (motionEvent.getAction()) {
            case 0:
                setPressed(true);
                break;
            case 1:
                this.f27102d.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).setInterpolator(f27099a);
                this.f27102d.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f27099a);
                if (isPressed()) {
                    performClick();
                    setPressed(false);
                    break;
                }
                break;
            case 2:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (x > 0.0f && x < getWidth() && y > 0.0f && y < getHeight()) {
                    z = true;
                }
                if (isPressed() != z) {
                    setPressed(z);
                    break;
                }
                break;
            case 3:
                setPressed(false);
                break;
        }
        return true;
    }

    public void setLikeDrawableRes(@DrawableRes int i) {
        this.f27117s = ContextCompat.m39737a(getContext(), i);
        if (this.f27112n != 0) {
            Context context = getContext();
            Drawable drawable = this.f27117s;
            int i2 = this.f27112n;
            this.f27117s = C4759d.m14154a(context, drawable, i2, i2);
        }
        if (this.f27114p) {
            this.f27102d.setImageDrawable(this.f27117s);
        }
    }

    public void setLikeDrawable(Drawable drawable) {
        this.f27117s = drawable;
        if (this.f27112n != 0) {
            Context context = getContext();
            int i = this.f27112n;
            this.f27117s = C4759d.m14154a(context, drawable, i, i);
        }
        if (this.f27114p) {
            this.f27102d.setImageDrawable(this.f27117s);
        }
    }

    public void setUnlikeDrawableRes(@DrawableRes int i) {
        this.f27118t = ContextCompat.m39737a(getContext(), i);
        if (this.f27112n != 0) {
            Context context = getContext();
            Drawable drawable = this.f27118t;
            int i2 = this.f27112n;
            this.f27118t = C4759d.m14154a(context, drawable, i2, i2);
        }
        if (!this.f27114p) {
            this.f27102d.setImageDrawable(this.f27118t);
        }
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.f27118t = drawable;
        if (this.f27112n != 0) {
            Context context = getContext();
            int i = this.f27112n;
            this.f27118t = C4759d.m14154a(context, drawable, i, i);
        }
        if (!this.f27114p) {
            this.f27102d.setImageDrawable(this.f27118t);
        }
    }

    public void setIcon(IconType iconType) {
        this.f27105g = m14174a(iconType);
        setLikeDrawableRes(this.f27105g.m14162b());
        setUnlikeDrawableRes(this.f27105g.m14165a());
        this.f27102d.setImageDrawable(this.f27118t);
    }

    /* renamed from: a */
    public void m14178a() {
        setLikeDrawableRes(this.f27105g.m14162b());
        setUnlikeDrawableRes(this.f27105g.m14165a());
        this.f27102d.setImageDrawable(this.f27118t);
    }

    public void setIconSizeDp(int i) {
        setIconSizePx((int) C4759d.m14155a(getContext(), i));
    }

    public void setIconSizePx(int i) {
        this.f27112n = i;
        m14168c();
        this.f27118t = C4759d.m14154a(getContext(), this.f27118t, i, i);
        this.f27117s = C4759d.m14154a(getContext(), this.f27117s, i, i);
    }

    /* renamed from: a */
    private Icon m14172a(String str) {
        for (Icon aVar : C4759d.m14158a()) {
            if (aVar.m14160c().name().toLowerCase().equals(str.toLowerCase())) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: a */
    private Icon m14174a(IconType iconType) {
        for (Icon aVar : C4759d.m14158a()) {
            if (aVar.m14160c().equals(iconType)) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    public void setOnLikeListener(OnLikeListener cVar) {
        this.f27106h = cVar;
    }

    public void setOnAnimationEndListener(OnAnimationEndListener bVar) {
        this.f27107i = bVar;
    }

    /* renamed from: a */
    public void m14177a(@ColorRes int i, @ColorRes int i2) {
        this.f27103e.m14188a(ContextCompat.m39724c(getContext(), i), ContextCompat.m39724c(getContext(), i2));
    }

    /* renamed from: b */
    public void m14170b(@ColorInt int i, @ColorInt int i2) {
        this.f27103e.m14188a(i, i2);
    }

    public void setCircleStartColorRes(@ColorRes int i) {
        this.f27110l = ContextCompat.m39724c(getContext(), i);
        this.f27104f.setStartColor(this.f27110l);
    }

    public void setCircleStartColorInt(@ColorInt int i) {
        this.f27110l = i;
        this.f27104f.setStartColor(i);
    }

    public void setCircleEndColorRes(@ColorRes int i) {
        this.f27111m = ContextCompat.m39724c(getContext(), i);
        this.f27104f.setEndColor(this.f27111m);
    }

    /* renamed from: c */
    private void m14168c() {
        int i = this.f27112n;
        if (i != 0) {
            DotsView dotsView = this.f27103e;
            float f = this.f27113o;
            dotsView.m14185b((int) (i * f), (int) (i * f));
            CircleView circleView = this.f27104f;
            int i2 = this.f27112n;
            circleView.m14195a(i2, i2);
        }
    }

    public void setLiked(Boolean bool) {
        if (bool.booleanValue()) {
            this.f27114p = true;
            this.f27102d.setImageDrawable(this.f27117s);
            return;
        }
        this.f27114p = false;
        this.f27102d.setImageDrawable(this.f27118t);
    }

    /* renamed from: b */
    public boolean m14171b() {
        return this.f27114p;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.f27115q = z;
    }

    public void setAnimationScaleFactor(float f) {
        this.f27113o = f;
        m14168c();
    }
}
