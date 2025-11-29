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
import com.like.p333f.C5293b;
import com.like.p333f.C5294c;
import com.like.p333f.C5295d;

/* loaded from: classes.dex */
public class LikeButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    private static final DecelerateInterpolator f20542a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final AccelerateDecelerateInterpolator f20543b = new AccelerateDecelerateInterpolator();

    /* renamed from: c */
    private static final OvershootInterpolator f20544c = new OvershootInterpolator(4.0f);

    /* renamed from: d */
    private ImageView f20545d;

    /* renamed from: e */
    private DotsView f20546e;

    /* renamed from: f */
    private CircleView f20547f;

    /* renamed from: g */
    private C5287a f20548g;

    /* renamed from: h */
    private AbstractC5290d f20549h;

    /* renamed from: i */
    private AbstractC5289c f20550i;

    /* renamed from: j */
    private int f20551j;

    /* renamed from: k */
    private int f20552k;

    /* renamed from: l */
    private int f20553l;

    /* renamed from: m */
    private int f20554m;

    /* renamed from: n */
    private int f20555n;

    /* renamed from: o */
    private float f20556o;

    /* renamed from: p */
    private boolean f20557p;

    /* renamed from: q */
    private boolean f20558q;

    /* renamed from: r */
    private AnimatorSet f20559r;

    /* renamed from: s */
    private Drawable f20560s;

    /* renamed from: t */
    private Drawable f20561t;

    /* renamed from: com.like.LikeButton$a */
    /* loaded from: classes.dex */
    class C5286a extends AnimatorListenerAdapter {
        C5286a() {
            LikeButton.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            LikeButton.this.f20547f.setInnerCircleRadiusProgress(0.0f);
            LikeButton.this.f20547f.setOuterCircleRadiusProgress(0.0f);
            LikeButton.this.f20546e.setCurrentProgress(0.0f);
            LikeButton.this.f20545d.setScaleX(1.0f);
            LikeButton.this.f20545d.setScaleY(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (LikeButton.this.f20550i != null) {
                LikeButton.this.f20550i.m7871a(LikeButton.this);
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
            m7879f(context, attributeSet, i);
        }
    }

    /* renamed from: e */
    private Drawable m7880e(TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, -1);
        if (-1 != resourceId) {
            return C0464b.m24645d(getContext(), resourceId);
        }
        return null;
    }

    /* renamed from: f */
    private void m7879f(Context context, AttributeSet attributeSet, int i) {
        LayoutInflater.from(getContext()).inflate(C5294c.f20575a, (ViewGroup) this, true);
        this.f20545d = (ImageView) findViewById(C5293b.f20574c);
        this.f20546e = (DotsView) findViewById(C5293b.f20573b);
        this.f20547f = (CircleView) findViewById(C5293b.f20572a);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5295d.f20604n, i, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C5295d.f20610t, -1);
        this.f20555n = dimensionPixelSize;
        if (dimensionPixelSize == -1) {
            this.f20555n = 40;
        }
        String string = obtainStyledAttributes.getString(C5295d.f20611u);
        Drawable m7880e = m7880e(obtainStyledAttributes, C5295d.f20613w);
        this.f20560s = m7880e;
        if (m7880e != null) {
            setLikeDrawable(m7880e);
        }
        Drawable m7880e2 = m7880e(obtainStyledAttributes, C5295d.f20615y);
        this.f20561t = m7880e2;
        if (m7880e2 != null) {
            setUnlikeDrawable(m7880e2);
        }
        if (string != null && !string.isEmpty()) {
            this.f20548g = m7877h(string);
        }
        int color = obtainStyledAttributes.getColor(C5295d.f20607q, 0);
        this.f20553l = color;
        if (color != 0) {
            this.f20547f.setStartColor(color);
        }
        int color2 = obtainStyledAttributes.getColor(C5295d.f20606p, 0);
        this.f20554m = color2;
        if (color2 != 0) {
            this.f20547f.setEndColor(color2);
        }
        this.f20551j = obtainStyledAttributes.getColor(C5295d.f20608r, 0);
        int color3 = obtainStyledAttributes.getColor(C5295d.f20609s, 0);
        this.f20552k = color3;
        int i2 = this.f20551j;
        if (i2 != 0 && color3 != 0) {
            this.f20546e.m7892d(i2, color3);
        }
        if (this.f20560s == null && this.f20561t == null) {
            if (this.f20548g != null) {
                m7875j();
            } else {
                setIcon(EnumC5288b.Heart);
            }
        }
        setEnabled(obtainStyledAttributes.getBoolean(C5295d.f20612v, true));
        Boolean valueOf = Boolean.valueOf(obtainStyledAttributes.getBoolean(C5295d.f20614x, false));
        setAnimationScaleFactor(obtainStyledAttributes.getFloat(C5295d.f20605o, 3.0f));
        setLiked(valueOf);
        setOnClickListener(this);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: g */
    private C5287a m7878g(EnumC5288b enumC5288b) {
        for (C5287a c5287a : C5291e.m7865f()) {
            if (c5287a.m7874a().equals(enumC5288b)) {
                return c5287a;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: h */
    private C5287a m7877h(String str) {
        for (C5287a c5287a : C5291e.m7865f()) {
            if (c5287a.m7874a().name().toLowerCase().equals(str.toLowerCase())) {
                return c5287a;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: i */
    private void m7876i() {
        int i = this.f20555n;
        if (i != 0) {
            DotsView dotsView = this.f20546e;
            float f = this.f20556o;
            dotsView.m7891e((int) (i * f), (int) (i * f));
            CircleView circleView = this.f20547f;
            int i2 = this.f20555n;
            circleView.m7901b(i2, i2);
        }
    }

    /* renamed from: j */
    public void m7875j() {
        setLikeDrawableRes(this.f20548g.m7872c());
        setUnlikeDrawableRes(this.f20548g.m7873b());
        this.f20545d.setImageDrawable(this.f20561t);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!this.f20558q) {
            return;
        }
        boolean z = !this.f20557p;
        this.f20557p = z;
        this.f20545d.setImageDrawable(z ? this.f20560s : this.f20561t);
        AbstractC5290d abstractC5290d = this.f20549h;
        if (abstractC5290d != null) {
            if (this.f20557p) {
                abstractC5290d.mo6600e(this);
            } else {
                abstractC5290d.mo6599o(this);
            }
        }
        AnimatorSet animatorSet = this.f20559r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!this.f20557p) {
            return;
        }
        this.f20545d.animate().cancel();
        this.f20545d.setScaleX(0.0f);
        this.f20545d.setScaleY(0.0f);
        this.f20547f.setInnerCircleRadiusProgress(0.0f);
        this.f20547f.setOuterCircleRadiusProgress(0.0f);
        this.f20546e.setCurrentProgress(0.0f);
        this.f20559r = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f20547f, CircleView.f20510b, 0.1f, 1.0f);
        ofFloat.setDuration(250L);
        DecelerateInterpolator decelerateInterpolator = f20542a;
        ofFloat.setInterpolator(decelerateInterpolator);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f20547f, CircleView.f20509a, 0.1f, 1.0f);
        ofFloat2.setDuration(200L);
        ofFloat2.setStartDelay(200L);
        ofFloat2.setInterpolator(decelerateInterpolator);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f20545d, ImageView.SCALE_Y, 0.2f, 1.0f);
        ofFloat3.setDuration(350L);
        ofFloat3.setStartDelay(250L);
        OvershootInterpolator overshootInterpolator = f20544c;
        ofFloat3.setInterpolator(overshootInterpolator);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f20545d, ImageView.SCALE_X, 0.2f, 1.0f);
        ofFloat4.setDuration(350L);
        ofFloat4.setStartDelay(250L);
        ofFloat4.setInterpolator(overshootInterpolator);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f20546e, DotsView.f20523a, 0.0f, 1.0f);
        ofFloat5.setDuration(900L);
        ofFloat5.setStartDelay(50L);
        ofFloat5.setInterpolator(f20543b);
        this.f20559r.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
        this.f20559r.addListener(new C5286a());
        this.f20559r.start();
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
        if (!this.f20558q) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = false;
            if (action == 1) {
                ViewPropertyAnimator duration = this.f20545d.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L);
                DecelerateInterpolator decelerateInterpolator = f20542a;
                duration.setInterpolator(decelerateInterpolator);
                this.f20545d.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(decelerateInterpolator);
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
        this.f20556o = f;
        m7876i();
    }

    public void setCircleEndColorRes(int i) {
        int m24647b = C0464b.m24647b(getContext(), i);
        this.f20554m = m24647b;
        this.f20547f.setEndColor(m24647b);
    }

    public void setCircleStartColorInt(int i) {
        this.f20553l = i;
        this.f20547f.setStartColor(i);
    }

    public void setCircleStartColorRes(int i) {
        int m24647b = C0464b.m24647b(getContext(), i);
        this.f20553l = m24647b;
        this.f20547f.setStartColor(m24647b);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.f20558q = z;
    }

    public void setIcon(EnumC5288b enumC5288b) {
        C5287a m7878g = m7878g(enumC5288b);
        this.f20548g = m7878g;
        setLikeDrawableRes(m7878g.m7872c());
        setUnlikeDrawableRes(this.f20548g.m7873b());
        this.f20545d.setImageDrawable(this.f20561t);
    }

    public void setIconSizeDp(int i) {
        setIconSizePx((int) C5291e.m7869b(getContext(), i));
    }

    public void setIconSizePx(int i) {
        this.f20555n = i;
        m7876i();
        this.f20561t = C5291e.m7863h(getContext(), this.f20561t, i, i);
        this.f20560s = C5291e.m7863h(getContext(), this.f20560s, i, i);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.f20560s = drawable;
        if (this.f20555n != 0) {
            Context context = getContext();
            int i = this.f20555n;
            this.f20560s = C5291e.m7863h(context, drawable, i, i);
        }
        if (this.f20557p) {
            this.f20545d.setImageDrawable(this.f20560s);
        }
    }

    public void setLikeDrawableRes(int i) {
        this.f20560s = C0464b.m24645d(getContext(), i);
        if (this.f20555n != 0) {
            Context context = getContext();
            Drawable drawable = this.f20560s;
            int i2 = this.f20555n;
            this.f20560s = C5291e.m7863h(context, drawable, i2, i2);
        }
        if (this.f20557p) {
            this.f20545d.setImageDrawable(this.f20560s);
        }
    }

    public void setLiked(Boolean bool) {
        ImageView imageView;
        Drawable drawable;
        if (bool.booleanValue()) {
            this.f20557p = true;
            imageView = this.f20545d;
            drawable = this.f20560s;
        } else {
            this.f20557p = false;
            imageView = this.f20545d;
            drawable = this.f20561t;
        }
        imageView.setImageDrawable(drawable);
    }

    public void setOnAnimationEndListener(AbstractC5289c abstractC5289c) {
        this.f20550i = abstractC5289c;
    }

    public void setOnLikeListener(AbstractC5290d abstractC5290d) {
        this.f20549h = abstractC5290d;
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.f20561t = drawable;
        if (this.f20555n != 0) {
            Context context = getContext();
            int i = this.f20555n;
            this.f20561t = C5291e.m7863h(context, drawable, i, i);
        }
        if (!this.f20557p) {
            this.f20545d.setImageDrawable(this.f20561t);
        }
    }

    public void setUnlikeDrawableRes(int i) {
        this.f20561t = C0464b.m24645d(getContext(), i);
        if (this.f20555n != 0) {
            Context context = getContext();
            Drawable drawable = this.f20561t;
            int i2 = this.f20555n;
            this.f20561t = C5291e.m7863h(context, drawable, i2, i2);
        }
        if (!this.f20557p) {
            this.f20545d.setImageDrawable(this.f20561t);
        }
    }
}
