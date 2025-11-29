package com.bumptech.glide.load.p252d.p257e;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.support.p010c.p011a.Animatable2Compat;
import android.view.Gravity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p252d.p257e.GifFrameLoader;
import com.bumptech.glide.p234b.GifDecoder;
import com.bumptech.glide.p241g.C2725j;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.d.e.c */
/* loaded from: classes.dex */
public class GifDrawable extends Drawable implements Animatable, Animatable2Compat, GifFrameLoader.AbstractC2896b {

    /* renamed from: a */
    private final C2894a f14289a;

    /* renamed from: b */
    private boolean f14290b;

    /* renamed from: c */
    private boolean f14291c;

    /* renamed from: d */
    private boolean f14292d;

    /* renamed from: e */
    private boolean f14293e;

    /* renamed from: f */
    private int f14294f;

    /* renamed from: g */
    private int f14295g;

    /* renamed from: h */
    private boolean f14296h;

    /* renamed from: i */
    private Paint f14297i;

    /* renamed from: j */
    private Rect f14298j;

    /* renamed from: k */
    private List<Animatable2Compat.AbstractC0028a> f14299k;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public GifDrawable(Context context, GifDecoder aVar, Transformation<Bitmap> mVar, int i, int i2, Bitmap bitmap) {
        this(new C2894a(new GifFrameLoader(Glide.m11479a(context), aVar, i, i2, mVar, bitmap)));
    }

    GifDrawable(C2894a aVar) {
        this.f14293e = true;
        this.f14295g = -1;
        this.f14289a = (C2894a) C2725j.m11214a(aVar);
    }

    /* renamed from: a */
    public int m10546a() {
        return this.f14289a.f14300a.m10518d();
    }

    /* renamed from: b */
    public Bitmap m10544b() {
        return this.f14289a.f14300a.m10526a();
    }

    /* renamed from: a */
    public void m10545a(Transformation<Bitmap> mVar, Bitmap bitmap) {
        this.f14289a.f14300a.m10522a(mVar, bitmap);
    }

    /* renamed from: c */
    public ByteBuffer m10543c() {
        return this.f14289a.f14300a.m10516f();
    }

    /* renamed from: d */
    public int m10542d() {
        return this.f14289a.f14300a.m10515g();
    }

    /* renamed from: e */
    public int m10541e() {
        return this.f14289a.f14300a.m10517e();
    }

    /* renamed from: h */
    private void m10539h() {
        this.f14294f = 0;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f14291c = true;
        m10539h();
        if (this.f14293e) {
            m10538i();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f14291c = false;
        m10537j();
    }

    /* renamed from: i */
    private void m10538i() {
        C2725j.m11210a(!this.f14292d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f14289a.f14300a.m10515g() == 1) {
            invalidateSelf();
        } else if (!this.f14290b) {
            this.f14290b = true;
            this.f14289a.f14300a.m10523a(this);
            invalidateSelf();
        }
    }

    /* renamed from: j */
    private void m10537j() {
        this.f14290b = false;
        this.f14289a.f14300a.m10520b(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C2725j.m11210a(!this.f14292d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f14293e = z;
        if (!z) {
            m10537j();
        } else if (this.f14291c) {
            m10538i();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14289a.f14300a.m10521b();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14289a.f14300a.m10519c();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f14290b;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f14296h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.f14292d) {
            if (this.f14296h) {
                Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m10536k());
                this.f14296h = false;
            }
            canvas.drawBitmap(this.f14289a.f14300a.m10513i(), (Rect) null, m10536k(), m10535l());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m10535l().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m10535l().setColorFilter(colorFilter);
    }

    /* renamed from: k */
    private Rect m10536k() {
        if (this.f14298j == null) {
            this.f14298j = new Rect();
        }
        return this.f14298j;
    }

    /* renamed from: l */
    private Paint m10535l() {
        if (this.f14297i == null) {
            this.f14297i = new Paint(2);
        }
        return this.f14297i;
    }

    /* renamed from: m */
    private Drawable.Callback m10534m() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    @Override // com.bumptech.glide.load.p252d.p257e.GifFrameLoader.AbstractC2896b
    /* renamed from: f */
    public void mo10504f() {
        if (m10534m() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m10541e() == m10542d() - 1) {
            this.f14294f++;
        }
        int i = this.f14295g;
        if (i != -1 && this.f14294f >= i) {
            m10533n();
            stop();
        }
    }

    /* renamed from: n */
    private void m10533n() {
        List<Animatable2Compat.AbstractC0028a> list = this.f14299k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f14299k.get(i).m26186a(this);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f14289a;
    }

    /* renamed from: g */
    public void m10540g() {
        this.f14292d = true;
        this.f14289a.f14300a.m10514h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifDrawable.java */
    /* renamed from: com.bumptech.glide.load.d.e.c$a */
    /* loaded from: classes.dex */
    public static final class C2894a extends Drawable.ConstantState {

        /* renamed from: a */
        final GifFrameLoader f14300a;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        C2894a(GifFrameLoader gVar) {
            this.f14300a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }
    }
}
