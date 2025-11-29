package com.bumptech.glide.load.resource.p146d;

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
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.p058a.p059a.Animatable2Compat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.p146d.GifFrameLoader;
import com.bumptech.glide.util.C1995k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.resource.d.c */
/* loaded from: classes.dex */
public class GifDrawable extends Drawable implements Animatable, Animatable2Compat, GifFrameLoader.AbstractC1952b {

    /* renamed from: a */
    public static final int f12269a = -1;

    /* renamed from: b */
    public static final int f12270b = 0;

    /* renamed from: c */
    private static final int f12271c = 119;

    /* renamed from: d */
    private final C1950a f12272d;

    /* renamed from: e */
    private boolean f12273e;

    /* renamed from: f */
    private boolean f12274f;

    /* renamed from: g */
    private boolean f12275g;

    /* renamed from: h */
    private boolean f12276h;

    /* renamed from: i */
    private int f12277i;

    /* renamed from: j */
    private int f12278j;

    /* renamed from: k */
    private boolean f12279k;

    /* renamed from: l */
    private Paint f12280l;

    /* renamed from: m */
    private Rect f12281m;

    /* renamed from: n */
    private List<Animatable2Compat.AbstractC1043a> f12282n;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Deprecated
    public GifDrawable(Context context, GifDecoder gifDecoder, BitmapPool eVar, Transformation<Bitmap> iVar, int i, int i2, Bitmap bitmap) {
        this(context, gifDecoder, iVar, i, i2, bitmap);
    }

    public GifDrawable(Context context, GifDecoder gifDecoder, Transformation<Bitmap> iVar, int i, int i2, Bitmap bitmap) {
        this(new C1950a(new GifFrameLoader(Glide.m25507b(context), gifDecoder, i, i2, iVar, bitmap)));
    }

    GifDrawable(C1950a aVar) {
        this.f12276h = true;
        this.f12278j = -1;
        this.f12272d = (C1950a) C1995k.m24189a(aVar);
    }

    @VisibleForTesting
    GifDrawable(GifFrameLoader gVar, Paint paint) {
        this(new C1950a(gVar));
        this.f12280l = paint;
    }

    /* renamed from: b */
    public int m24589b() {
        return this.f12272d.f12283a.m24555e();
    }

    /* renamed from: c */
    public Bitmap m24587c() {
        return this.f12272d.f12283a.m24559b();
    }

    /* renamed from: a */
    public void m24591a(Transformation<Bitmap> iVar, Bitmap bitmap) {
        this.f12272d.f12283a.m24563a(iVar, bitmap);
    }

    /* renamed from: d */
    public Transformation<Bitmap> m24586d() {
        return this.f12272d.f12283a.m24565a();
    }

    /* renamed from: e */
    public ByteBuffer m24585e() {
        return this.f12272d.f12283a.m24553g();
    }

    /* renamed from: f */
    public int m24584f() {
        return this.f12272d.f12283a.m24552h();
    }

    /* renamed from: g */
    public int m24583g() {
        return this.f12272d.f12283a.m24554f();
    }

    /* renamed from: l */
    private void m24579l() {
        this.f12277i = 0;
    }

    /* renamed from: h */
    public void m24582h() {
        C1995k.m24185a(!this.f12273e, "You cannot restart a currently running animation.");
        this.f12272d.f12283a.m24548l();
        start();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f12274f = true;
        m24579l();
        if (this.f12276h) {
            m24578m();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f12274f = false;
        m24577n();
    }

    /* renamed from: m */
    private void m24578m() {
        C1995k.m24185a(!this.f12275g, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f12272d.f12283a.m24552h() == 1) {
            invalidateSelf();
        } else if (!this.f12273e) {
            this.f12273e = true;
            this.f12272d.f12283a.m24561a(this);
            invalidateSelf();
        }
    }

    /* renamed from: n */
    private void m24577n() {
        this.f12273e = false;
        this.f12272d.f12283a.m24558b(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C1995k.m24185a(!this.f12275g, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f12276h = z;
        if (!z) {
            m24577n();
        } else if (this.f12274f) {
            m24578m();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f12272d.f12283a.m24557c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f12272d.f12283a.m24556d();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f12273e;
    }

    /* renamed from: a */
    void m24590a(boolean z) {
        this.f12273e = z;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f12279k = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (!this.f12275g) {
            if (this.f12279k) {
                Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m24576o());
                this.f12279k = false;
            }
            canvas.drawBitmap(this.f12272d.f12283a.m24549k(), (Rect) null, m24576o(), m24575p());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m24575p().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m24575p().setColorFilter(colorFilter);
    }

    /* renamed from: o */
    private Rect m24576o() {
        if (this.f12281m == null) {
            this.f12281m = new Rect();
        }
        return this.f12281m;
    }

    /* renamed from: p */
    private Paint m24575p() {
        if (this.f12280l == null) {
            this.f12280l = new Paint(2);
        }
        return this.f12280l;
    }

    /* renamed from: q */
    private Drawable.Callback m24574q() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    @Override // com.bumptech.glide.load.resource.p146d.GifFrameLoader.AbstractC1952b
    /* renamed from: i */
    public void mo24540i() {
        if (m24574q() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m24583g() == m24584f() - 1) {
            this.f12277i++;
        }
        int i = this.f12278j;
        if (i != -1 && this.f12277i >= i) {
            m24573r();
            stop();
        }
    }

    /* renamed from: r */
    private void m24573r() {
        List<Animatable2Compat.AbstractC1043a> list = this.f12282n;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f12282n.get(i).m31386b(this);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f12272d;
    }

    /* renamed from: j */
    public void m24581j() {
        this.f12275g = true;
        this.f12272d.f12283a.m24550j();
    }

    /* renamed from: k */
    boolean m24580k() {
        return this.f12275g;
    }

    /* renamed from: a */
    public void m24593a(int i) {
        if (i <= 0 && i != -1 && i != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        } else if (i == 0) {
            int i2 = this.f12272d.f12283a.m24551i();
            if (i2 == 0) {
                i2 = -1;
            }
            this.f12278j = i2;
        } else {
            this.f12278j = i;
        }
    }

    @Override // androidx.vectordrawable.p058a.p059a.Animatable2Compat
    /* renamed from: a */
    public void mo24592a(@NonNull Animatable2Compat.AbstractC1043a aVar) {
        if (aVar != null) {
            if (this.f12282n == null) {
                this.f12282n = new ArrayList();
            }
            this.f12282n.add(aVar);
        }
    }

    @Override // androidx.vectordrawable.p058a.p059a.Animatable2Compat
    /* renamed from: b */
    public boolean mo24588b(@NonNull Animatable2Compat.AbstractC1043a aVar) {
        List<Animatable2Compat.AbstractC1043a> list = this.f12282n;
        if (list == null || aVar == null) {
            return false;
        }
        return list.remove(aVar);
    }

    @Override // androidx.vectordrawable.p058a.p059a.Animatable2Compat
    /* renamed from: a */
    public void mo24594a() {
        List<Animatable2Compat.AbstractC1043a> list = this.f12282n;
        if (list != null) {
            list.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifDrawable.java */
    /* renamed from: com.bumptech.glide.load.resource.d.c$a */
    /* loaded from: classes.dex */
    public static final class C1950a extends Drawable.ConstantState {
        @VisibleForTesting

        /* renamed from: a */
        final GifFrameLoader f12283a;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        C1950a(GifFrameLoader gVar) {
            this.f12283a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }
    }
}
