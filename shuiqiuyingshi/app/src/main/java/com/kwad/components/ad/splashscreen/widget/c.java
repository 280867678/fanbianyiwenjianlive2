package com.kwad.components.ad.splashscreen.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimationDrawable;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class c extends AnimationDrawable {

    /* renamed from: a  reason: collision with root package name */
    private Bitmap f2471a;

    /* renamed from: b  reason: collision with root package name */
    private Bitmap f2472b;
    private Bitmap c;
    private Bitmap d;
    private Bitmap e;
    private Bitmap f;
    private int g;
    private RectF h;
    private Paint i;
    private Paint j;
    private PorterDuffXfermode k;
    private final int l;
    private final int m;
    private float n;
    private float o;
    private RectF p;
    private Paint q;
    private int r;
    private int s;
    private ValueAnimator t;
    private final float u = 6.0f;
    private final float v = 11.0f;
    private float w;
    private float x;
    private Context y;
    private int z;

    public c(Context context, int i) {
        this.y = context;
        this.l = com.kwad.sdk.b.kwai.a.a(context, 51.0f);
        this.m = com.kwad.sdk.b.kwai.a.a(context, 61.0f);
        this.z = i;
        a();
    }

    private void a() {
        float f;
        float f2;
        Matrix matrix;
        float f3;
        this.f2471a = BitmapFactory.decodeResource(this.y.getResources(), R.drawable.ksad_splash_hand);
        this.f2472b = BitmapFactory.decodeResource(this.y.getResources(), R.drawable.ksad_splash_hand_lt);
        this.c = BitmapFactory.decodeResource(this.y.getResources(), R.drawable.ksad_splash_hand_lb);
        this.d = BitmapFactory.decodeResource(this.y.getResources(), R.drawable.ksad_splash_hand_rt);
        this.e = BitmapFactory.decodeResource(this.y.getResources(), R.drawable.ksad_splash_hand_rb);
        Bitmap decodeResource = BitmapFactory.decodeResource(this.y.getResources(), R.drawable.ksad_splash_side_bg);
        int i = this.z;
        if (i != 0) {
            if (i == 1) {
                matrix = new Matrix();
                f3 = 270.0f;
            } else if (i == 2) {
                matrix = new Matrix();
                f3 = 90.0f;
            }
            matrix.postRotate(f3);
            this.f = Bitmap.createBitmap(decodeResource, 0, 0, decodeResource.getWidth(), decodeResource.getHeight(), matrix, true);
        } else {
            this.f = decodeResource;
        }
        this.g = com.kwad.sdk.b.kwai.a.a(this.y, 10.0f);
        this.q = new Paint(1);
        int i2 = this.z;
        if (i2 == 0) {
            this.s = (int) this.y.getResources().getDimension(R.dimen.ksad_splash_hand_bgh);
            int dimension = (int) this.y.getResources().getDimension(R.dimen.ksad_splash_hand_bgw);
            this.r = dimension;
            this.n = (-this.m) * 0.22f;
            f = dimension;
            f2 = 0.08f;
        } else if (i2 != 1) {
            if (i2 == 2) {
                this.s = (int) this.y.getResources().getDimension(R.dimen.ksad_splash_hand_bgw);
                this.r = (int) this.y.getResources().getDimension(R.dimen.ksad_splash_hand_bgh);
                this.n = this.s * 0.09f;
                f = -this.l;
                f2 = 0.5f;
            }
            this.p = new RectF(0.0f, 0.0f, this.r, this.s);
            this.i = new Paint(3);
            Paint paint = new Paint(3);
            this.j = paint;
            paint.setDither(true);
            this.h = new RectF(this.p.right - this.l, 0.0f, this.p.right, this.m);
            this.k = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 6.0f, 11.0f);
            this.t = ofFloat;
            ofFloat.setDuration(1100L);
            this.t.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.splashscreen.widget.c.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    c.this.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    c cVar = c.this;
                    cVar.a(cVar.w);
                    c.this.invalidateSelf();
                }
            });
            this.t.setRepeatCount(-1);
        } else {
            this.s = (int) this.y.getResources().getDimension(R.dimen.ksad_splash_hand_bgw);
            this.r = (int) this.y.getResources().getDimension(R.dimen.ksad_splash_hand_bgh);
            this.n = this.s * 0.09f;
            f = -this.l;
            f2 = 0.2f;
        }
        this.o = f * f2;
        this.p = new RectF(0.0f, 0.0f, this.r, this.s);
        this.i = new Paint(3);
        Paint paint2 = new Paint(3);
        this.j = paint2;
        paint2.setDither(true);
        this.h = new RectF(this.p.right - this.l, 0.0f, this.p.right, this.m);
        this.k = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 6.0f, 11.0f);
        this.t = ofFloat2;
        ofFloat2.setDuration(1100L);
        this.t.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.splashscreen.widget.c.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c.this.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c cVar = c.this;
                cVar.a(cVar.w);
                c.this.invalidateSelf();
            }
        });
        this.t.setRepeatCount(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f) {
        if (f <= 6.0f) {
            float f2 = f / 6.0f;
            int i = this.z;
            if (i == 0) {
                this.p.top = this.s * (1.0f - f2);
                this.h.offsetTo(this.p.left + this.o, this.p.top + this.n);
                this.x = (f2 * 30.0f) + 290.0f;
            } else if (i == 1) {
                float f3 = 1.0f - f2;
                this.p.left = this.r * f3;
                this.h.offsetTo(this.p.left + this.o, this.p.top + this.n);
                this.x = f3 * 30.0f;
            } else if (i != 2) {
            } else {
                this.p.right = this.r * f2;
                this.h.offsetTo(this.p.right + this.o, this.p.top + this.n);
                this.x = (f2 * 30.0f) + 330.0f;
            }
        }
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (this.p == null) {
            return;
        }
        canvas.save();
        canvas.translate((getIntrinsicWidth() - this.r) / 2, (getIntrinsicHeight() - this.s) / 2);
        float f = this.w;
        if (f <= 6.0f) {
            this.q.setAlpha((int) ((f * 255.0f) / 6.0f));
            this.j.setAlpha(255);
        } else {
            int i = (int) ((1.0f - ((f - 6.0f) / 5.0f)) * 255.0f);
            this.q.setAlpha(i);
            this.j.setAlpha(i);
        }
        int save = canvas.save();
        int saveLayer = canvas.saveLayer(this.p, this.q, 31);
        canvas.drawBitmap(this.f, (Rect) null, this.p, this.q);
        canvas.rotate(this.x, this.h.centerX(), this.h.centerY());
        this.i.setXfermode(this.k);
        int i2 = this.z;
        if (i2 != 0) {
            if (i2 == 1) {
                canvas.drawBitmap(this.f2472b, (Rect) null, this.h, this.i);
                bitmap = this.c;
            }
            canvas.drawBitmap(this.f2471a, (Rect) null, this.h, this.i);
            canvas.restoreToCount(saveLayer);
            canvas.rotate(this.x, this.h.centerX(), this.h.centerY());
            canvas.drawBitmap(this.f2471a, (Rect) null, this.h, this.j);
            canvas.restoreToCount(save);
            canvas.restore();
        }
        canvas.drawBitmap(this.d, (Rect) null, this.h, this.i);
        bitmap = this.e;
        canvas.drawBitmap(bitmap, (Rect) null, this.h, this.i);
        canvas.drawBitmap(this.f2471a, (Rect) null, this.h, this.i);
        canvas.restoreToCount(saveLayer);
        canvas.rotate(this.x, this.h.centerX(), this.h.centerY());
        canvas.drawBitmap(this.f2471a, (Rect) null, this.h, this.j);
        canvas.restoreToCount(save);
        canvas.restore();
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.s + this.m + this.g;
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.r + this.l;
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            return valueAnimator.isRunning();
        }
        return false;
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final void stop() {
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }
}
