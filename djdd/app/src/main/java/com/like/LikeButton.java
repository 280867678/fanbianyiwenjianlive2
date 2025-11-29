package com.like;

import a.b.a.k;
import a.b.a.m;
import a.b.a.p;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.v4.content.c;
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
import com.like.f.b;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class LikeButton extends FrameLayout implements View.OnClickListener {
    private static final DecelerateInterpolator r = new DecelerateInterpolator();
    private static final AccelerateDecelerateInterpolator s = new AccelerateDecelerateInterpolator();
    private static final OvershootInterpolator t = new OvershootInterpolator(4.0f);

    /* renamed from: a  reason: collision with root package name */
    private ImageView f5514a;

    /* renamed from: b  reason: collision with root package name */
    private DotsView f5515b;

    /* renamed from: c  reason: collision with root package name */
    private CircleView f5516c;

    /* renamed from: d  reason: collision with root package name */
    private com.like.a f5517d;

    /* renamed from: e  reason: collision with root package name */
    private d f5518e;

    /* renamed from: f  reason: collision with root package name */
    private c f5519f;

    /* renamed from: g  reason: collision with root package name */
    private int f5520g;

    /* renamed from: h  reason: collision with root package name */
    private int f5521h;

    /* renamed from: i  reason: collision with root package name */
    private int f5522i;

    /* renamed from: j  reason: collision with root package name */
    private int f5523j;

    /* renamed from: k  reason: collision with root package name */
    private int f5524k;
    private float l;
    private boolean m;
    private boolean n;
    private AnimatorSet o;
    private Drawable p;
    private Drawable q;

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        /* renamed from: ًًًًًٌٌٌٍََِِِّّّٕٕٕٟٕٖٕٕٗٗ٘ٞٛٝ٘ٗٚٞٞٗٛٔٞ  reason: not valid java name and contains not printable characters */
        private static String m4545(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62908));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 58116));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25381));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍََُُُُّْْٖٜٖٜٟٟٟٜٕٕٜٖٝٝٚٝٝٛٝٛٛٙٓٞٔٙٚ  reason: not valid java name and contains not printable characters */
        private static int m4546(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-127111750);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            LikeButton.this.f5516c.setInnerCircleRadiusProgress(CropImageView.DEFAULT_ASPECT_RATIO);
            LikeButton.this.f5516c.setOuterCircleRadiusProgress(CropImageView.DEFAULT_ASPECT_RATIO);
            LikeButton.this.f5515b.setCurrentProgress(CropImageView.DEFAULT_ASPECT_RATIO);
            LikeButton.this.f5514a.setScaleX(1.0f);
            LikeButton.this.f5514a.setScaleY(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (LikeButton.this.f5519f != null) {
                LikeButton.this.f5519f.a(LikeButton.this);
            }
        }
    }

    public LikeButton(Context context) {
        this(context, null);
    }

    /* renamed from: ًًٌٌٌٌٍٍُُُُُِِّّْٟٖٕٜٚٛٔٞٝٚٓٔٔٛٚٙٛٚٞٙٛٛ  reason: not valid java name and contains not printable characters */
    private static int m4543(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1344369161;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌََُُِِّّّْْٖٟٜٜٟٜٕٜٟٙٚٞٙٗٞٙٗٙٞٚ٘ٝٝٗٝ  reason: not valid java name and contains not printable characters */
    private static String m4544(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2981));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6691));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35382));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.n) {
            this.m = !this.m;
            this.f5514a.setImageDrawable(this.m ? this.p : this.q);
            d dVar = this.f5518e;
            if (dVar != null) {
                if (this.m) {
                    dVar.a(this);
                } else {
                    dVar.b(this);
                }
            }
            AnimatorSet animatorSet = this.o;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.m) {
                this.f5514a.animate().cancel();
                this.f5514a.setScaleX(CropImageView.DEFAULT_ASPECT_RATIO);
                this.f5514a.setScaleY(CropImageView.DEFAULT_ASPECT_RATIO);
                this.f5516c.setInnerCircleRadiusProgress(CropImageView.DEFAULT_ASPECT_RATIO);
                this.f5516c.setOuterCircleRadiusProgress(CropImageView.DEFAULT_ASPECT_RATIO);
                this.f5515b.setCurrentProgress(CropImageView.DEFAULT_ASPECT_RATIO);
                this.o = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f5516c, CircleView.OUTER_CIRCLE_RADIUS_PROGRESS, 0.1f, 1.0f);
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(r);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f5516c, CircleView.INNER_CIRCLE_RADIUS_PROGRESS, 0.1f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setStartDelay(200L);
                ofFloat2.setInterpolator(r);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f5514a, ImageView.SCALE_Y, 0.2f, 1.0f);
                ofFloat3.setDuration(350L);
                ofFloat3.setStartDelay(250L);
                ofFloat3.setInterpolator(t);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f5514a, ImageView.SCALE_X, 0.2f, 1.0f);
                ofFloat4.setDuration(350L);
                ofFloat4.setStartDelay(250L);
                ofFloat4.setInterpolator(t);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f5515b, DotsView.DOTS_PROGRESS, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                ofFloat5.setDuration(900L);
                ofFloat5.setStartDelay(50L);
                ofFloat5.setInterpolator(s);
                this.o.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
                this.o.addListener(new a());
                this.o.start();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.n) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = false;
            if (action == 1) {
                this.f5514a.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).setInterpolator(r);
                this.f5514a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(r);
                if (isPressed()) {
                    performClick();
                    setPressed(false);
                }
            } else if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (x > CropImageView.DEFAULT_ASPECT_RATIO && x < getWidth() && y > CropImageView.DEFAULT_ASPECT_RATIO && y < getHeight()) {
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
        this.l = f2;
        b();
    }

    public void setCircleEndColorRes(@m int i2) {
        this.f5523j = c.a(getContext(), i2);
        this.f5516c.setEndColor(this.f5523j);
    }

    public void setCircleStartColorInt(@k int i2) {
        this.f5522i = i2;
        this.f5516c.setStartColor(i2);
    }

    public void setCircleStartColorRes(@m int i2) {
        this.f5522i = c.a(getContext(), i2);
        this.f5516c.setStartColor(this.f5522i);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.n = z;
    }

    public void setExplodingDotColorsInt(@k int i2, @k int i3) {
        this.f5515b.setColors(i2, i3);
    }

    public void setExplodingDotColorsRes(@m int i2, @m int i3) {
        this.f5515b.setColors(c.a(getContext(), i2), c.a(getContext(), i3));
    }

    public void setIcon(b bVar) {
        this.f5517d = a(bVar);
        setLikeDrawableRes(this.f5517d.c());
        setUnlikeDrawableRes(this.f5517d.b());
        this.f5514a.setImageDrawable(this.q);
    }

    public void setIconSizeDp(int i2) {
        setIconSizePx((int) e.a(getContext(), i2));
    }

    public void setIconSizePx(int i2) {
        this.f5524k = i2;
        b();
        this.q = e.a(getContext(), this.q, i2, i2);
        this.p = e.a(getContext(), this.p, i2, i2);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.p = drawable;
        if (this.f5524k != 0) {
            Context context = getContext();
            int i2 = this.f5524k;
            this.p = e.a(context, drawable, i2, i2);
        }
        if (this.m) {
            this.f5514a.setImageDrawable(this.p);
        }
    }

    public void setLikeDrawableRes(@p int i2) {
        this.p = c.c(getContext(), i2);
        if (this.f5524k != 0) {
            Context context = getContext();
            Drawable drawable = this.p;
            int i3 = this.f5524k;
            this.p = e.a(context, drawable, i3, i3);
        }
        if (this.m) {
            this.f5514a.setImageDrawable(this.p);
        }
    }

    public void setLiked(Boolean bool) {
        if (bool.booleanValue()) {
            this.m = true;
            this.f5514a.setImageDrawable(this.p);
            return;
        }
        this.m = false;
        this.f5514a.setImageDrawable(this.q);
    }

    public void setOnAnimationEndListener(c cVar) {
        this.f5519f = cVar;
    }

    public void setOnLikeListener(d dVar) {
        this.f5518e = dVar;
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.q = drawable;
        if (this.f5524k != 0) {
            Context context = getContext();
            int i2 = this.f5524k;
            this.q = e.a(context, drawable, i2, i2);
        }
        if (!this.m) {
            this.f5514a.setImageDrawable(this.q);
        }
    }

    public void setUnlikeDrawableRes(@p int i2) {
        this.q = c.c(getContext(), i2);
        if (this.f5524k != 0) {
            Context context = getContext();
            Drawable drawable = this.q;
            int i3 = this.f5524k;
            this.q = e.a(context, drawable, i3, i3);
        }
        if (!this.m) {
            this.f5514a.setImageDrawable(this.q);
        }
    }

    public LikeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context, AttributeSet attributeSet, int i2) {
        int i3;
        LayoutInflater.from(getContext()).inflate(b.i.likeview, (ViewGroup) this, true);
        this.f5514a = (ImageView) findViewById(b.g.icon);
        this.f5515b = (DotsView) findViewById(b.g.dots);
        this.f5516c = (CircleView) findViewById(b.g.circle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.l.LikeButton, i2, 0);
        this.f5524k = obtainStyledAttributes.getDimensionPixelSize(b.l.LikeButton_icon_size, -1);
        if (this.f5524k == -1) {
            this.f5524k = 40;
        }
        String string = obtainStyledAttributes.getString(b.l.LikeButton_icon_type);
        this.p = a(obtainStyledAttributes, b.l.LikeButton_like_drawable);
        Drawable drawable = this.p;
        if (drawable != null) {
            setLikeDrawable(drawable);
        }
        this.q = a(obtainStyledAttributes, b.l.LikeButton_unlike_drawable);
        Drawable drawable2 = this.q;
        if (drawable2 != null) {
            setUnlikeDrawable(drawable2);
        }
        if (string != null && !string.isEmpty()) {
            this.f5517d = a(string);
        }
        this.f5522i = obtainStyledAttributes.getColor(b.l.LikeButton_circle_start_color, 0);
        int i4 = this.f5522i;
        if (i4 != 0) {
            this.f5516c.setStartColor(i4);
        }
        this.f5523j = obtainStyledAttributes.getColor(b.l.LikeButton_circle_end_color, 0);
        int i5 = this.f5523j;
        if (i5 != 0) {
            this.f5516c.setEndColor(i5);
        }
        this.f5520g = obtainStyledAttributes.getColor(b.l.LikeButton_dots_primary_color, 0);
        this.f5521h = obtainStyledAttributes.getColor(b.l.LikeButton_dots_secondary_color, 0);
        int i6 = this.f5520g;
        if (!(i6 == 0 || (i3 = this.f5521h) == 0)) {
            this.f5515b.setColors(i6, i3);
        }
        if (this.p == null && this.q == null) {
            if (this.f5517d != null) {
                setIcon();
            } else {
                setIcon(b.Heart);
            }
        }
        setEnabled(obtainStyledAttributes.getBoolean(b.l.LikeButton_is_enabled, true));
        Boolean valueOf = Boolean.valueOf(obtainStyledAttributes.getBoolean(b.l.LikeButton_liked, false));
        setAnimationScaleFactor(obtainStyledAttributes.getFloat(b.l.LikeButton_anim_scale_factor, 3.0f));
        setLiked(valueOf);
        setOnClickListener(this);
        obtainStyledAttributes.recycle();
    }

    private void b() {
        int i2 = this.f5524k;
        if (i2 != 0) {
            DotsView dotsView = this.f5515b;
            float f2 = this.l;
            dotsView.setSize((int) (i2 * f2), (int) (i2 * f2));
            CircleView circleView = this.f5516c;
            int i3 = this.f5524k;
            circleView.setSize(i3, i3);
        }
    }

    public LikeButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        if (!isInEditMode()) {
            a(context, attributeSet, i2);
        }
    }

    public void setIcon() {
        setLikeDrawableRes(this.f5517d.c());
        setUnlikeDrawableRes(this.f5517d.b());
        this.f5514a.setImageDrawable(this.q);
    }

    private Drawable a(TypedArray typedArray, int i2) {
        int resourceId = typedArray.getResourceId(i2, -1);
        if (-1 != resourceId) {
            return c.c(getContext(), resourceId);
        }
        return null;
    }

    private com.like.a a(String str) {
        for (com.like.a aVar : e.a()) {
            if (aVar.a().name().toLowerCase().equals(str.toLowerCase())) {
                return aVar;
            }
        }
        throw new IllegalArgumentException(m4544("௦ᩌ詄ﾍீᩀ詂\uffdfௌᩀ詙ﾑஅᩗ詏ﾏீᨃ詘ﾐ\u0bd1ᨃ詅ﾏீᩀ詟ﾙௌᩆ詒\uffd1").intern());
    }

    private com.like.a a(b bVar) {
        for (com.like.a aVar : e.a()) {
            if (aVar.a().equals(bVar)) {
                return aVar;
            }
        }
        throw new IllegalArgumentException(m4544("௦ᩌ詄ﾍீᩀ詂\uffdfௌᩀ詙ﾑஅᩗ詏ﾏீᨃ詘ﾐ\u0bd1ᨃ詅ﾏீᩀ詟ﾙௌᩆ詒\uffd1").intern());
    }

    public boolean a() {
        return this.m;
    }
}
