package com.bumptech.glide.load.l.g;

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
import androidx.vectordrawable.a.a.b;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.l.g.g;
import com.bumptech.glide.util.k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: GifDrawable.java */
/* loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable, b {
    public static final int A0 = 0;
    private static final int B0 = 119;
    public static final int z0 = -1;
    private final a o0;
    private boolean p0;
    private boolean q0;
    private boolean r0;
    private boolean s0;
    private int t0;
    private int u0;
    private boolean v0;
    private Paint w0;
    private Rect x0;
    private List<b.a> y0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifDrawable.java */
    /* loaded from: classes.dex */
    public static final class a extends Drawable.ConstantState {
        @VisibleForTesting

        /* renamed from: a  reason: collision with root package name */
        final g f4039a;

        a(g gVar) {
            this.f4039a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    @Deprecated
    public c(Context context, GifDecoder gifDecoder, e eVar, i<Bitmap> iVar, int i, int i2, Bitmap bitmap) {
        this(context, gifDecoder, iVar, i, i2, bitmap);
    }

    private Drawable.Callback l() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect m() {
        if (this.x0 == null) {
            this.x0 = new Rect();
        }
        return this.x0;
    }

    private Paint n() {
        if (this.w0 == null) {
            this.w0 = new Paint(2);
        }
        return this.w0;
    }

    private void o() {
        List<b.a> list = this.y0;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.y0.get(i).a(this);
            }
        }
    }

    private void p() {
        this.t0 = 0;
    }

    private void q() {
        k.a(!this.r0, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.o0.f4039a.f() == 1) {
            invalidateSelf();
        } else if (!this.p0) {
            this.p0 = true;
            this.o0.f4039a.a(this);
            invalidateSelf();
        }
    }

    private void r() {
        this.p0 = false;
        this.o0.f4039a.b(this);
    }

    public void a(i<Bitmap> iVar, Bitmap bitmap) {
        this.o0.f4039a.a(iVar, bitmap);
    }

    @Override // com.bumptech.glide.load.l.g.g.b
    public void b() {
        if (l() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (f() == e() - 1) {
            this.t0++;
        }
        int i = this.u0;
        if (i != -1 && this.t0 >= i) {
            o();
            stop();
        }
    }

    public ByteBuffer c() {
        return this.o0.f4039a.b();
    }

    public Bitmap d() {
        return this.o0.f4039a.e();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (!this.r0) {
            if (this.v0) {
                Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m());
                this.v0 = false;
            }
            canvas.drawBitmap(this.o0.f4039a.c(), (Rect) null, m(), n());
        }
    }

    public int e() {
        return this.o0.f4039a.f();
    }

    public int f() {
        return this.o0.f4039a.d();
    }

    public i<Bitmap> g() {
        return this.o0.f4039a.g();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.o0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.o0.f4039a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.o0.f4039a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int h() {
        return this.o0.f4039a.j();
    }

    boolean i() {
        return this.r0;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.p0;
    }

    public void j() {
        this.r0 = true;
        this.o0.f4039a.a();
    }

    public void k() {
        k.a(!this.p0, "You cannot restart a currently running animation.");
        this.o0.f4039a.l();
        start();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.v0 = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        n().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        n().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        k.a(!this.r0, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.s0 = z;
        if (!z) {
            r();
        } else if (this.q0) {
            q();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.q0 = true;
        p();
        if (this.s0) {
            q();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.q0 = false;
        r();
    }

    public c(Context context, GifDecoder gifDecoder, i<Bitmap> iVar, int i, int i2, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.c.a(context), gifDecoder, i, i2, iVar, bitmap)));
    }

    void a(boolean z) {
        this.p0 = z;
    }

    public void a(int i) {
        if (i <= 0 && i != -1 && i != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        } else if (i == 0) {
            int i2 = this.o0.f4039a.i();
            if (i2 == 0) {
                i2 = -1;
            }
            this.u0 = i2;
        } else {
            this.u0 = i;
        }
    }

    c(a aVar) {
        this.s0 = true;
        this.u0 = -1;
        this.o0 = (a) k.a(aVar);
    }

    @Override // androidx.vectordrawable.a.a.b
    public void a(@NonNull b.a aVar) {
        if (aVar != null) {
            if (this.y0 == null) {
                this.y0 = new ArrayList();
            }
            this.y0.add(aVar);
        }
    }

    @VisibleForTesting
    c(g gVar, Paint paint) {
        this(new a(gVar));
        this.w0 = paint;
    }

    @Override // androidx.vectordrawable.a.a.b
    public void a() {
        List<b.a> list = this.y0;
        if (list != null) {
            list.clear();
        }
    }

    @Override // androidx.vectordrawable.a.a.b
    public boolean b(@NonNull b.a aVar) {
        List<b.a> list = this.y0;
        if (list == null || aVar == null) {
            return false;
        }
        return list.remove(aVar);
    }
}
