package tencent.p646u2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import tencent.p085c2.Glide;
import tencent.p149e2.GifDecoder;
import tencent.p212g2.Transformation;
import tencent.p646u2.GifFrameLoader;
import tencent.p676v1.C5708a;

/* renamed from: tencent.u2.c */
/* loaded from: classes.dex */
public class GifDrawable extends Drawable implements GifFrameLoader.AbstractC5557b, Animatable {

    /* renamed from: a */
    public final C5555a f20988a;

    /* renamed from: b */
    public boolean f20989b;

    /* renamed from: c */
    public boolean f20990c;

    /* renamed from: d */
    public boolean f20991d;

    /* renamed from: f */
    public int f20993f;

    /* renamed from: h */
    public boolean f20995h;

    /* renamed from: i */
    public Paint f20996i;

    /* renamed from: j */
    public Rect f20997j;

    /* renamed from: e */
    public boolean f20992e = true;

    /* renamed from: g */
    public int f20994g = -1;

    /* compiled from: GifDrawable.java */
    /* renamed from: tencent.u2.c$a */
    /* loaded from: classes.dex */
    public static final class C5555a extends Drawable.ConstantState {

        /* renamed from: a */
        public final GifFrameLoader f20998a;

        public C5555a(GifFrameLoader gVar) {
            this.f20998a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new GifDrawable(this);
        }
    }

    public GifDrawable(Context context, GifDecoder aVar, Transformation<Bitmap> sVar, int i, int i2, Bitmap bitmap) {
        C5555a aVar2 = new C5555a(new GifFrameLoader(Glide.m9552b(context), aVar, i, i2, sVar, bitmap));
        this.f20988a = aVar2;
    }

    @Override // tencent.p646u2.GifFrameLoader.AbstractC5557b
    /* renamed from: a */
    public void mo3135a() {
        GifFrameLoader gVar;
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        GifFrameLoader.C5556a aVar = this.f20988a.f20998a.f21008i;
        if ((aVar != null ? aVar.f21018e : -1) == gVar.f21000a.mo8959d() - 1) {
            this.f20993f++;
        }
        int i = this.f20994g;
        if (i != -1 && this.f20993f >= i) {
            stop();
        }
    }

    /* renamed from: b */
    public Bitmap m3151b() {
        return this.f20988a.f20998a.f21011l;
    }

    /* renamed from: c */
    public final Paint m3150c() {
        if (this.f20996i == null) {
            this.f20996i = new Paint(2);
        }
        return this.f20996i;
    }

    /* renamed from: d */
    public final void m3149d() {
        C5708a.m2927G(!this.f20991d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f20988a.f20998a.f21000a.mo8959d() == 1) {
            invalidateSelf();
        } else if (!this.f20989b) {
            this.f20989b = true;
            GifFrameLoader gVar = this.f20988a.f20998a;
            if (gVar.f21009j) {
                throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
            } else if (!gVar.f21002c.contains(this)) {
                boolean isEmpty = gVar.f21002c.isEmpty();
                gVar.f21002c.add(this);
                if (isEmpty && !gVar.f21005f) {
                    gVar.f21005f = true;
                    gVar.f21009j = false;
                    gVar.m3140a();
                }
                invalidateSelf();
            } else {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!this.f20991d) {
            if (this.f20995h) {
                int intrinsicWidth = getIntrinsicWidth();
                int intrinsicHeight = getIntrinsicHeight();
                Rect bounds = getBounds();
                if (this.f20997j == null) {
                    this.f20997j = new Rect();
                }
                Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f20997j);
                this.f20995h = false;
            }
            GifFrameLoader gVar = this.f20988a.f20998a;
            GifFrameLoader.C5556a aVar = gVar.f21008i;
            if (aVar != null) {
                bitmap = aVar.f21020g;
            } else {
                bitmap = gVar.f21011l;
            }
            if (this.f20997j == null) {
                this.f20997j = new Rect();
            }
            canvas.drawBitmap(bitmap, (Rect) null, this.f20997j, m3150c());
        }
    }

    /* renamed from: e */
    public final void m3148e() {
        this.f20989b = false;
        GifFrameLoader gVar = this.f20988a.f20998a;
        gVar.f21002c.remove(this);
        if (gVar.f21002c.isEmpty()) {
            gVar.f21005f = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f20988a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f20988a.f20998a.f21016q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f20988a.f20998a.f21015p;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f20989b;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f20995h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m3150c().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m3150c().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C5708a.m2927G(!this.f20991d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f20992e = z;
        if (!z) {
            m3148e();
        } else if (this.f20990c) {
            m3149d();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f20990c = true;
        this.f20993f = 0;
        if (this.f20992e) {
            m3149d();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f20990c = false;
        m3148e();
    }

    public GifDrawable(C5555a aVar) {
        this.f20988a = aVar;
    }
}
