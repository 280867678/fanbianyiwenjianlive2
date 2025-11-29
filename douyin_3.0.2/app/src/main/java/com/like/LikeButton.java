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
import com.like.view.C4371R;

/* loaded from: classes.dex */
public class LikeButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    private static final DecelerateInterpolator f24915a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final AccelerateDecelerateInterpolator f24916b = new AccelerateDecelerateInterpolator();

    /* renamed from: c */
    private static final OvershootInterpolator f24917c = new OvershootInterpolator(4.0f);

    /* renamed from: d */
    private ImageView f24918d;

    /* renamed from: e */
    private DotsView f24919e;

    /* renamed from: f */
    private CircleView f24920f;

    /* renamed from: g */
    private Icon f24921g;

    /* renamed from: h */
    private OnLikeListener f24922h;

    /* renamed from: i */
    private OnAnimationEndListener f24923i;

    /* renamed from: j */
    private int f24924j;

    /* renamed from: k */
    private int f24925k;

    /* renamed from: l */
    private int f24926l;

    /* renamed from: m */
    private int f24927m;

    /* renamed from: n */
    private int f24928n;

    /* renamed from: o */
    private float f24929o;

    /* renamed from: p */
    private boolean f24930p;

    /* renamed from: q */
    private boolean f24931q;

    /* renamed from: r */
    private AnimatorSet f24932r;

    /* renamed from: s */
    private Drawable f24933s;

    /* renamed from: t */
    private Drawable f24934t;

    public LikeButton(Context context) {
        this(context, null);
    }

    public LikeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LikeButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (!isInEditMode()) {
            m11774a(context, attributeSet, i);
        }
    }

    /* renamed from: a */
    private void m11774a(Context context, AttributeSet attributeSet, int i) {
        int i2;
        LayoutInflater.from(getContext()).inflate(C4371R.C4374layout.likeview, (ViewGroup) this, true);
        this.f24918d = (ImageView) findViewById(C4371R.C4373id.icon);
        this.f24919e = (DotsView) findViewById(C4371R.C4373id.dots);
        this.f24920f = (CircleView) findViewById(C4371R.C4373id.circle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4371R.styleable.LikeButton, i, 0);
        this.f24928n = obtainStyledAttributes.getDimensionPixelSize(C4371R.styleable.LikeButton_icon_size, -1);
        if (this.f24928n == -1) {
            this.f24928n = 40;
        }
        String string = obtainStyledAttributes.getString(C4371R.styleable.LikeButton_icon_type);
        this.f24933s = m11773a(obtainStyledAttributes, C4371R.styleable.LikeButton_like_drawable);
        Drawable drawable = this.f24933s;
        if (drawable != null) {
            setLikeDrawable(drawable);
        }
        this.f24934t = m11773a(obtainStyledAttributes, C4371R.styleable.LikeButton_unlike_drawable);
        Drawable drawable2 = this.f24934t;
        if (drawable2 != null) {
            setUnlikeDrawable(drawable2);
        }
        if (string != null && !string.isEmpty()) {
            this.f24921g = m11770a(string);
        }
        this.f24926l = obtainStyledAttributes.getColor(C4371R.styleable.LikeButton_circle_start_color, 0);
        int i3 = this.f24926l;
        if (i3 != 0) {
            this.f24920f.setStartColor(i3);
        }
        this.f24927m = obtainStyledAttributes.getColor(C4371R.styleable.LikeButton_circle_end_color, 0);
        int i4 = this.f24927m;
        if (i4 != 0) {
            this.f24920f.setEndColor(i4);
        }
        this.f24924j = obtainStyledAttributes.getColor(C4371R.styleable.LikeButton_dots_primary_color, 0);
        this.f24925k = obtainStyledAttributes.getColor(C4371R.styleable.LikeButton_dots_secondary_color, 0);
        int i5 = this.f24924j;
        if (!(i5 == 0 || (i2 = this.f24925k) == 0)) {
            this.f24919e.m11786a(i5, i2);
        }
        if (this.f24933s == null && this.f24934t == null) {
            if (this.f24921g != null) {
                m11776a();
            } else {
                setIcon(IconType.Heart);
            }
        }
        setEnabled(obtainStyledAttributes.getBoolean(C4371R.styleable.LikeButton_is_enabled, true));
        Boolean valueOf = Boolean.valueOf(obtainStyledAttributes.getBoolean(C4371R.styleable.LikeButton_liked, false));
        setAnimationScaleFactor(obtainStyledAttributes.getFloat(C4371R.styleable.LikeButton_anim_scale_factor, 3.0f));
        setLiked(valueOf);
        setOnClickListener(this);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private Drawable m11773a(TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, -1);
        if (-1 != resourceId) {
            return ContextCompat.m35941a(getContext(), resourceId);
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f24931q) {
            this.f24930p = !this.f24930p;
            this.f24918d.setImageDrawable(this.f24930p ? this.f24933s : this.f24934t);
            OnLikeListener cVar = this.f24922h;
            if (cVar != null) {
                if (this.f24930p) {
                    cVar.mo7848a(this);
                } else {
                    cVar.mo7847b(this);
                }
            }
            AnimatorSet animatorSet = this.f24932r;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.f24930p) {
                this.f24918d.animate().cancel();
                this.f24918d.setScaleX(0.0f);
                this.f24918d.setScaleY(0.0f);
                this.f24920f.setInnerCircleRadiusProgress(0.0f);
                this.f24920f.setOuterCircleRadiusProgress(0.0f);
                this.f24919e.setCurrentProgress(0.0f);
                this.f24932r = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f24920f, CircleView.f24880b, 0.1f, 1.0f);
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(f24915a);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f24920f, CircleView.f24879a, 0.1f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setStartDelay(200L);
                ofFloat2.setInterpolator(f24915a);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f24918d, ImageView.SCALE_Y, 0.2f, 1.0f);
                ofFloat3.setDuration(350L);
                ofFloat3.setStartDelay(250L);
                ofFloat3.setInterpolator(f24917c);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f24918d, ImageView.SCALE_X, 0.2f, 1.0f);
                ofFloat4.setDuration(350L);
                ofFloat4.setStartDelay(250L);
                ofFloat4.setInterpolator(f24917c);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f24919e, DotsView.f24893a, 0.0f, 1.0f);
                ofFloat5.setDuration(900L);
                ofFloat5.setStartDelay(50L);
                ofFloat5.setInterpolator(f24916b);
                this.f24932r.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
                this.f24932r.addListener(new AnimatorListenerAdapter() { // from class: com.like.LikeButton.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        LikeButton.this.f24920f.setInnerCircleRadiusProgress(0.0f);
                        LikeButton.this.f24920f.setOuterCircleRadiusProgress(0.0f);
                        LikeButton.this.f24919e.setCurrentProgress(0.0f);
                        LikeButton.this.f24918d.setScaleX(1.0f);
                        LikeButton.this.f24918d.setScaleY(1.0f);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (LikeButton.this.f24923i != null) {
                            LikeButton.this.f24923i.m11757a(LikeButton.this);
                        }
                    }
                });
                this.f24932r.start();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f24931q) {
            return true;
        }
        boolean z = false;
        switch (motionEvent.getAction()) {
            case 0:
                setPressed(true);
                break;
            case 1:
                this.f24918d.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).setInterpolator(f24915a);
                this.f24918d.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f24915a);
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
        this.f24933s = ContextCompat.m35941a(getContext(), i);
        if (this.f24928n != 0) {
            Context context = getContext();
            Drawable drawable = this.f24933s;
            int i2 = this.f24928n;
            this.f24933s = C4370d.m11752a(context, drawable, i2, i2);
        }
        if (this.f24930p) {
            this.f24918d.setImageDrawable(this.f24933s);
        }
    }

    public void setLikeDrawable(Drawable drawable) {
        this.f24933s = drawable;
        if (this.f24928n != 0) {
            Context context = getContext();
            int i = this.f24928n;
            this.f24933s = C4370d.m11752a(context, drawable, i, i);
        }
        if (this.f24930p) {
            this.f24918d.setImageDrawable(this.f24933s);
        }
    }

    public void setUnlikeDrawableRes(@DrawableRes int i) {
        this.f24934t = ContextCompat.m35941a(getContext(), i);
        if (this.f24928n != 0) {
            Context context = getContext();
            Drawable drawable = this.f24934t;
            int i2 = this.f24928n;
            this.f24934t = C4370d.m11752a(context, drawable, i2, i2);
        }
        if (!this.f24930p) {
            this.f24918d.setImageDrawable(this.f24934t);
        }
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.f24934t = drawable;
        if (this.f24928n != 0) {
            Context context = getContext();
            int i = this.f24928n;
            this.f24934t = C4370d.m11752a(context, drawable, i, i);
        }
        if (!this.f24930p) {
            this.f24918d.setImageDrawable(this.f24934t);
        }
    }

    public void setIcon(IconType iconType) {
        this.f24921g = m11772a(iconType);
        setLikeDrawableRes(this.f24921g.m11760b());
        setUnlikeDrawableRes(this.f24921g.m11763a());
        this.f24918d.setImageDrawable(this.f24934t);
    }

    /* renamed from: a */
    public void m11776a() {
        setLikeDrawableRes(this.f24921g.m11760b());
        setUnlikeDrawableRes(this.f24921g.m11763a());
        this.f24918d.setImageDrawable(this.f24934t);
    }

    public void setIconSizeDp(int i) {
        setIconSizePx((int) C4370d.m11753a(getContext(), i));
    }

    public void setIconSizePx(int i) {
        this.f24928n = i;
        m11766c();
        this.f24934t = C4370d.m11752a(getContext(), this.f24934t, i, i);
        this.f24933s = C4370d.m11752a(getContext(), this.f24933s, i, i);
    }

    /* renamed from: a */
    private Icon m11770a(String str) {
        for (Icon aVar : C4370d.m11756a()) {
            if (aVar.m11758c().name().toLowerCase().equals(str.toLowerCase())) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: a */
    private Icon m11772a(IconType iconType) {
        for (Icon aVar : C4370d.m11756a()) {
            if (aVar.m11758c().equals(iconType)) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    public void setOnLikeListener(OnLikeListener cVar) {
        this.f24922h = cVar;
    }

    public void setOnAnimationEndListener(OnAnimationEndListener bVar) {
        this.f24923i = bVar;
    }

    /* renamed from: a */
    public void m11775a(@ColorRes int i, @ColorRes int i2) {
        this.f24919e.m11786a(ContextCompat.m35928c(getContext(), i), ContextCompat.m35928c(getContext(), i2));
    }

    /* renamed from: b */
    public void m11768b(@ColorInt int i, @ColorInt int i2) {
        this.f24919e.m11786a(i, i2);
    }

    public void setCircleStartColorRes(@ColorRes int i) {
        this.f24926l = ContextCompat.m35928c(getContext(), i);
        this.f24920f.setStartColor(this.f24926l);
    }

    public void setCircleStartColorInt(@ColorInt int i) {
        this.f24926l = i;
        this.f24920f.setStartColor(i);
    }

    public void setCircleEndColorRes(@ColorRes int i) {
        this.f24927m = ContextCompat.m35928c(getContext(), i);
        this.f24920f.setEndColor(this.f24927m);
    }

    /* renamed from: c */
    private void m11766c() {
        int i = this.f24928n;
        if (i != 0) {
            DotsView dotsView = this.f24919e;
            float f = this.f24929o;
            dotsView.m11783b((int) (i * f), (int) (i * f));
            CircleView circleView = this.f24920f;
            int i2 = this.f24928n;
            circleView.m11793a(i2, i2);
        }
    }

    public void setLiked(Boolean bool) {
        if (bool.booleanValue()) {
            this.f24930p = true;
            this.f24918d.setImageDrawable(this.f24933s);
            return;
        }
        this.f24930p = false;
        this.f24918d.setImageDrawable(this.f24934t);
    }

    /* renamed from: b */
    public boolean m11769b() {
        return this.f24930p;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.f24931q = z;
    }

    public void setAnimationScaleFactor(float f) {
        this.f24929o = f;
        m11766c();
    }
}
