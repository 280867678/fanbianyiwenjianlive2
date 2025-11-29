package com.previewlibrary.wight;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.previewlibrary.C11281R;
import com.previewlibrary.view.C11303a;
import uk.p611co.senab2.photoview2.PhotoView;

/* loaded from: classes4.dex */
public class SmoothImageView extends PhotoView {

    /* renamed from: g */
    private static int f38675g = 400;

    /* renamed from: h */
    private static boolean f38676h = false;

    /* renamed from: i */
    private static boolean f38677i = false;

    /* renamed from: z */
    private static final int f38678z = 5;

    /* renamed from: A */
    private AbstractC11310a f38679A;

    /* renamed from: B */
    private AbstractC11311b f38680B;

    /* renamed from: C */
    private C11312c f38681C;

    /* renamed from: D */
    private AbstractC11313d f38682D;

    /* renamed from: a */
    ValueAnimator f38683a;

    /* renamed from: j */
    private Paint f38685j;

    /* renamed from: k */
    private Matrix f38686k;

    /* renamed from: l */
    private C11312c f38687l;

    /* renamed from: m */
    private C11312c f38688m;

    /* renamed from: n */
    private C11312c f38689n;

    /* renamed from: o */
    private Rect f38690o;

    /* renamed from: p */
    private boolean f38691p;

    /* renamed from: q */
    private int f38692q;

    /* renamed from: r */
    private int f38693r;

    /* renamed from: s */
    private boolean f38694s;

    /* renamed from: u */
    private int f38696u;

    /* renamed from: v */
    private int f38697v;

    /* renamed from: f */
    private Status f38684f = Status.STATE_NORMAL;

    /* renamed from: t */
    private float f38695t = 0.5f;

    /* renamed from: w */
    private boolean f38698w = false;

    /* renamed from: x */
    private boolean f38699x = false;

    /* renamed from: y */
    private int f38700y = 0;

    /* loaded from: classes4.dex */
    public enum Status {
        STATE_NORMAL,
        STATE_IN,
        STATE_OUT,
        STATE_MOVE
    }

    /* renamed from: com.previewlibrary.wight.SmoothImageView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11310a {
        /* renamed from: a */
        void mo33957a(int i);
    }

    /* renamed from: com.previewlibrary.wight.SmoothImageView$b */
    /* loaded from: classes4.dex */
    public interface AbstractC11311b {
        /* renamed from: a */
        void mo33956a();
    }

    /* renamed from: com.previewlibrary.wight.SmoothImageView$d */
    /* loaded from: classes4.dex */
    public interface AbstractC11313d {
        /* renamed from: a */
        void mo33954a(Status status);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // uk.p611co.senab2.photoview2.PhotoView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f38692q = 0;
        this.f38693r = 0;
        this.f38690o = null;
        f38676h = false;
        ValueAnimator valueAnimator = this.f38683a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f38683a.clone();
            this.f38683a = null;
        }
    }

    /* renamed from: e */
    private void m33964e() {
        this.f38685j = new Paint();
        this.f38685j.setStyle(Paint.Style.FILL);
        this.f38685j.setColor(-16777216);
        this.f38686k = new Matrix();
        setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    /* renamed from: a */
    public boolean m33974a() {
        if (getScale() == 1.0f) {
            return true;
        }
        setScale(1.0f, true);
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (getDrawable() != null) {
            if (this.f38684f == Status.STATE_OUT || this.f38684f == Status.STATE_IN) {
                if (this.f38687l == null || this.f38688m == null || this.f38689n == null) {
                    m33958k();
                }
                C11312c cVar = this.f38689n;
                if (cVar == null) {
                    super.onDraw(canvas);
                    return;
                }
                this.f38685j.setAlpha(cVar.f38714e);
                canvas.drawPaint(this.f38685j);
                int saveCount = canvas.getSaveCount();
                this.f38686k.setScale(this.f38689n.f38715f, this.f38689n.f38715f);
                this.f38686k.postTranslate((-((this.f38692q * this.f38689n.f38715f) - this.f38689n.f38712c)) / 2.0f, (-((this.f38693r * this.f38689n.f38715f) - this.f38689n.f38713d)) / 2.0f);
                canvas.translate(this.f38689n.f38710a, this.f38689n.f38711b);
                canvas.clipRect(0.0f, 0.0f, this.f38689n.f38712c, this.f38689n.f38713d);
                canvas.concat(this.f38686k);
                getDrawable().draw(canvas);
                canvas.restoreToCount(saveCount);
                if (this.f38691p) {
                    m33959j();
                }
            } else if (this.f38684f == Status.STATE_MOVE) {
                this.f38685j.setAlpha(0);
                canvas.drawPaint(this.f38685j);
                super.onDraw(canvas);
            } else {
                this.f38685j.setAlpha(255);
                canvas.drawPaint(this.f38685j);
                super.onDraw(canvas);
            }
        }
    }

    /* renamed from: a */
    private void m33973a(MotionEvent motionEvent) {
        this.f38696u = (int) motionEvent.getX();
        this.f38697v = (int) motionEvent.getY();
        if (this.f38681C == null) {
            m33958k();
        }
        this.f38699x = false;
        C11312c cVar = this.f38681C;
        if (cVar != null) {
            int i = (int) cVar.f38711b;
            int i2 = (int) (this.f38681C.f38713d + this.f38681C.f38711b);
            int i3 = this.f38697v;
            if (i3 >= i && i2 >= i3) {
                this.f38699x = true;
            }
        }
        this.f38698w = false;
    }

    /* renamed from: b */
    private boolean m33969b(MotionEvent motionEvent) {
        if (!this.f38699x && motionEvent.getPointerCount() == 1) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int x = ((int) motionEvent.getX()) - this.f38696u;
        int y = ((int) motionEvent.getY()) - this.f38697v;
        if (!this.f38698w && (Math.abs(x) > Math.abs(y) || Math.abs(y) < 5)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.f38694s) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getPointerCount() != 1) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.f38684f = Status.STATE_MOVE;
        offsetLeftAndRight(x);
        offsetTopAndBottom(y);
        float h = m33961h();
        float f = 1.0f - (0.1f * h);
        setScaleY(f);
        setScaleX(f);
        this.f38698w = true;
        this.f38700y = (int) ((1.0f - (h * 0.5f)) * 255.0f);
        invalidate();
        if (this.f38700y < 0) {
            this.f38700y = 0;
        }
        AbstractC11310a aVar = this.f38679A;
        if (aVar != null) {
            aVar.mo33957a(this.f38700y);
        }
        return true;
    }

    /* renamed from: f */
    private boolean m33963f() {
        if (m33961h() <= this.f38695t) {
            m33962g();
        } else {
            m33960i();
            setTag(C11281R.C11284id.item_image_key, true);
            AbstractC11311b bVar = this.f38680B;
            if (bVar != null) {
                bVar.mo33956a();
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004d, code lost:
        if (r0 != 3) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
        if (r0 != 3) goto L17;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            boolean r1 = com.previewlibrary.wight.SmoothImageView.f38677i
            r2 = 2
            r3 = 3
            r4 = 1
            if (r1 == 0) goto L47
            float r1 = r6.getScale()
            r5 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L34
            if (r0 == 0) goto L2c
            if (r0 == r4) goto L23
            if (r0 == r2) goto L1e
            if (r0 == r3) goto L23
            goto L2f
        L1e:
            boolean r7 = r6.m33969b(r7)
            return r7
        L23:
            boolean r0 = r6.f38698w
            if (r0 == 0) goto L2f
            boolean r7 = r6.m33963f()
            return r7
        L2c:
            r6.m33973a(r7)
        L2f:
            boolean r7 = super.dispatchTouchEvent(r7)
            return r7
        L34:
            if (r0 == r4) goto L39
            if (r0 == r3) goto L39
            goto L42
        L39:
            boolean r0 = r6.f38698w
            if (r0 == 0) goto L42
            boolean r7 = r6.m33963f()
            return r7
        L42:
            boolean r7 = super.dispatchTouchEvent(r7)
            return r7
        L47:
            if (r0 == 0) goto L5e
            if (r0 == r4) goto L55
            if (r0 == r2) goto L50
            if (r0 == r3) goto L55
            goto L61
        L50:
            boolean r7 = r6.m33969b(r7)
            return r7
        L55:
            boolean r0 = r6.f38698w
            if (r0 == 0) goto L61
            boolean r7 = r6.m33963f()
            return r7
        L5e:
            r6.m33973a(r7)
        L61:
            boolean r7 = super.dispatchTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.previewlibrary.wight.SmoothImageView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: g */
    private void m33962g() {
        ValueAnimator ofInt = ValueAnimator.ofInt(getTop(), 0);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.previewlibrary.wight.SmoothImageView.1

            /* renamed from: a */
            int f38701a = 0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i = this.f38701a;
                if (i != 0) {
                    SmoothImageView.this.offsetTopAndBottom(intValue - i);
                }
                this.f38701a = intValue;
            }
        });
        ValueAnimator ofInt2 = ValueAnimator.ofInt(getLeft(), 0);
        ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.previewlibrary.wight.SmoothImageView.2

            /* renamed from: a */
            int f38703a = 0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i = this.f38703a;
                if (i != 0) {
                    SmoothImageView.this.offsetLeftAndRight(intValue - i);
                }
                this.f38703a = intValue;
            }
        });
        ValueAnimator ofInt3 = ValueAnimator.ofInt(this.f38700y, 255);
        ofInt3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.previewlibrary.wight.SmoothImageView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (SmoothImageView.this.f38679A != null) {
                    SmoothImageView.this.f38679A.mo33957a(((Integer) valueAnimator.getAnimatedValue()).intValue());
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(getScaleX(), 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.previewlibrary.wight.SmoothImageView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                SmoothImageView.this.setScaleX(floatValue);
                SmoothImageView.this.setScaleY(floatValue);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(f38675g);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.playTogether(ofInt, ofInt2, ofFloat, ofInt3);
        animatorSet.start();
    }

    /* renamed from: h */
    private float m33961h() {
        if (this.f38681C == null) {
            m33958k();
        }
        return Math.abs(getTop() / this.f38681C.f38713d);
    }

    public void setTransformOutListener(AbstractC11311b bVar) {
        this.f38680B = bVar;
    }

    public void setAlphaChangeListener(AbstractC11310a aVar) {
        this.f38679A = aVar;
    }

    /* renamed from: i */
    private void m33960i() {
        C11312c cVar = this.f38681C;
        if (cVar != null) {
            C11312c a = cVar.clone();
            a.f38711b = this.f38681C.f38711b + getTop();
            a.f38710a = this.f38681C.f38710a + getLeft();
            a.f38714e = this.f38700y;
            a.f38715f = this.f38681C.f38715f - ((1.0f - getScaleX()) * this.f38681C.f38715f);
            this.f38689n = a.clone();
            this.f38688m = a.clone();
        }
    }

    /* renamed from: j */
    private void m33959j() {
        this.f38691p = false;
        if (this.f38689n != null) {
            this.f38683a = new ValueAnimator();
            this.f38683a.setDuration(f38675g);
            this.f38683a.setInterpolator(new AccelerateDecelerateInterpolator());
            if (this.f38684f == Status.STATE_IN) {
                this.f38683a.setValues(PropertyValuesHolder.ofFloat("animScale", this.f38687l.f38715f, this.f38688m.f38715f), PropertyValuesHolder.ofInt("animAlpha", this.f38687l.f38714e, this.f38688m.f38714e), PropertyValuesHolder.ofFloat("animLeft", this.f38687l.f38710a, this.f38688m.f38710a), PropertyValuesHolder.ofFloat("animTop", this.f38687l.f38711b, this.f38688m.f38711b), PropertyValuesHolder.ofFloat("animWidth", this.f38687l.f38712c, this.f38688m.f38712c), PropertyValuesHolder.ofFloat("animHeight", this.f38687l.f38713d, this.f38688m.f38713d));
            } else if (this.f38684f == Status.STATE_OUT) {
                this.f38683a.setValues(PropertyValuesHolder.ofFloat("animScale", this.f38688m.f38715f, this.f38687l.f38715f), PropertyValuesHolder.ofInt("animAlpha", this.f38688m.f38714e, this.f38687l.f38714e), PropertyValuesHolder.ofFloat("animLeft", this.f38688m.f38710a, this.f38687l.f38710a), PropertyValuesHolder.ofFloat("animTop", this.f38688m.f38711b, this.f38687l.f38711b), PropertyValuesHolder.ofFloat("animWidth", this.f38688m.f38712c, this.f38687l.f38712c), PropertyValuesHolder.ofFloat("animHeight", this.f38688m.f38713d, this.f38687l.f38713d));
            }
            this.f38683a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.previewlibrary.wight.SmoothImageView.5
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SmoothImageView.this.f38689n.f38714e = ((Integer) valueAnimator.getAnimatedValue("animAlpha")).intValue();
                    SmoothImageView.this.f38689n.f38715f = ((Float) valueAnimator.getAnimatedValue("animScale")).floatValue();
                    SmoothImageView.this.f38689n.f38710a = ((Float) valueAnimator.getAnimatedValue("animLeft")).floatValue();
                    SmoothImageView.this.f38689n.f38711b = ((Float) valueAnimator.getAnimatedValue("animTop")).floatValue();
                    SmoothImageView.this.f38689n.f38712c = ((Float) valueAnimator.getAnimatedValue("animWidth")).floatValue();
                    SmoothImageView.this.f38689n.f38713d = ((Float) valueAnimator.getAnimatedValue("animHeight")).floatValue();
                    SmoothImageView.this.invalidate();
                }
            });
            this.f38683a.addListener(new AnimatorListenerAdapter() { // from class: com.previewlibrary.wight.SmoothImageView.6
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (SmoothImageView.this.getTag(C11281R.C11284id.item_image_key) != null) {
                        SmoothImageView.this.setTag(C11281R.C11284id.item_image_key, null);
                        SmoothImageView.this.setOnLongClickListener(null);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (SmoothImageView.this.f38682D != null) {
                        SmoothImageView.this.f38682D.mo33954a(SmoothImageView.this.f38684f);
                    }
                    if (SmoothImageView.this.f38684f == Status.STATE_IN) {
                        SmoothImageView.this.f38684f = Status.STATE_NORMAL;
                    }
                }
            });
            this.f38683a.start();
        }
    }

    /* renamed from: a */
    public void m33972a(AbstractC11313d dVar) {
        setOnTransformListener(dVar);
        this.f38691p = true;
        this.f38684f = Status.STATE_IN;
        invalidate();
    }

    /* renamed from: b */
    public void m33968b(AbstractC11313d dVar) {
        if (getTop() != 0) {
            offsetTopAndBottom(-getTop());
        }
        if (getLeft() != 0) {
            offsetLeftAndRight(-getLeft());
        }
        if (getScaleX() != 1.0f) {
            setScaleX(1.0f);
            setScaleY(1.0f);
        }
        setOnTransformListener(dVar);
        this.f38691p = true;
        this.f38684f = Status.STATE_OUT;
        invalidate();
    }

    public void setThumbRect(Rect rect) {
        this.f38690o = rect;
    }

    /* renamed from: k */
    private void m33958k() {
        if (getDrawable() != null) {
            if ((this.f38687l == null || this.f38688m == null || this.f38689n == null) && getWidth() != 0 && getHeight() != 0) {
                if (getDrawable() instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) getDrawable()).getBitmap();
                    this.f38692q = bitmap.getWidth();
                    this.f38693r = bitmap.getHeight();
                } else if (getDrawable() instanceof ColorDrawable) {
                    ColorDrawable colorDrawable = (ColorDrawable) getDrawable();
                    this.f38692q = colorDrawable.getIntrinsicWidth();
                    this.f38693r = colorDrawable.getIntrinsicHeight();
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight(), Bitmap.Config.RGB_565);
                    this.f38692q = createBitmap.getWidth();
                    this.f38693r = createBitmap.getHeight();
                }
                this.f38687l = new C11312c();
                this.f38687l.f38714e = 0;
                if (this.f38690o == null) {
                    this.f38690o = new Rect();
                }
                this.f38687l.f38710a = this.f38690o.left;
                if (f38676h) {
                    this.f38687l.f38711b = this.f38690o.top;
                } else {
                    this.f38687l.f38711b = this.f38690o.top - C11303a.m33985a(getContext().getApplicationContext());
                }
                this.f38687l.f38712c = this.f38690o.width();
                this.f38687l.f38713d = this.f38690o.height();
                float width = this.f38690o.width() / this.f38692q;
                float height = this.f38690o.height() / this.f38693r;
                C11312c cVar = this.f38687l;
                if (width <= height) {
                    width = height;
                }
                cVar.f38715f = width;
                float width2 = getWidth() / this.f38692q;
                float height2 = getHeight() / this.f38693r;
                this.f38688m = new C11312c();
                C11312c cVar2 = this.f38688m;
                if (width2 >= height2) {
                    width2 = height2;
                }
                cVar2.f38715f = width2;
                C11312c cVar3 = this.f38688m;
                cVar3.f38714e = 255;
                int i = (int) (cVar3.f38715f * this.f38692q);
                int i2 = (int) (this.f38688m.f38715f * this.f38693r);
                this.f38688m.f38710a = (getWidth() - i) / 2;
                this.f38688m.f38711b = (getHeight() - i2) / 2;
                C11312c cVar4 = this.f38688m;
                cVar4.f38712c = i;
                cVar4.f38713d = i2;
                if (this.f38684f == Status.STATE_IN) {
                    this.f38689n = this.f38687l.clone();
                } else if (this.f38684f == Status.STATE_OUT) {
                    this.f38689n = this.f38688m.clone();
                }
                this.f38681C = this.f38688m;
            }
        }
    }

    public void setOnTransformListener(AbstractC11313d dVar) {
        this.f38682D = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.previewlibrary.wight.SmoothImageView$c */
    /* loaded from: classes4.dex */
    public class C11312c implements Cloneable {

        /* renamed from: a */
        float f38710a;

        /* renamed from: b */
        float f38711b;

        /* renamed from: c */
        float f38712c;

        /* renamed from: d */
        float f38713d;

        /* renamed from: e */
        int f38714e;

        /* renamed from: f */
        float f38715f;

        private C11312c() {
        }

        /* renamed from: a */
        public C11312c clone() {
            try {
                return (C11312c) super.clone();
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public SmoothImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m33964e();
    }

    public SmoothImageView(Context context) {
        super(context);
        m33964e();
    }

    public void setDrag(boolean z, float f) {
        this.f38694s = z;
        this.f38695t = f;
    }

    public static void setDuration(int i) {
        f38675g = i;
    }

    public static int getDuration() {
        return f38675g;
    }

    public static void setFullscreen(boolean z) {
        f38676h = z;
    }

    public static void setIsScale(boolean z) {
        f38677i = z;
    }
}
