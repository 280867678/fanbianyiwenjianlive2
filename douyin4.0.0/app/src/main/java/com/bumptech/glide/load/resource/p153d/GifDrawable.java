package com.bumptech.glide.load.resource.p153d;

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
import androidx.vectordrawable.p060a.p061a.Animatable2Compat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.p153d.GifFrameLoader;
import com.bumptech.glide.util.C2280k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.resource.d.c */
/* loaded from: classes.dex */
public class GifDrawable extends Drawable implements Animatable, Animatable2Compat, GifFrameLoader.AbstractC2237b {

    /* renamed from: a */
    public static final int f14013a = -1;

    /* renamed from: b */
    public static final int f14014b = 0;

    /* renamed from: c */
    private static final int f14015c = 119;

    /* renamed from: d */
    private final C2235a f14016d;

    /* renamed from: e */
    private boolean f14017e;

    /* renamed from: f */
    private boolean f14018f;

    /* renamed from: g */
    private boolean f14019g;

    /* renamed from: h */
    private boolean f14020h;

    /* renamed from: i */
    private int f14021i;

    /* renamed from: j */
    private int f14022j;

    /* renamed from: k */
    private boolean f14023k;

    /* renamed from: l */
    private Paint f14024l;

    /* renamed from: m */
    private Rect f14025m;

    /* renamed from: n */
    private List<Animatable2Compat.AbstractC1204a> f14026n;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Deprecated
    public GifDrawable(Context context, GifDecoder gifDecoder, BitmapPool eVar, Transformation<Bitmap> iVar, int i, int i2, Bitmap bitmap) {
        this(context, gifDecoder, iVar, i, i2, bitmap);
    }

    public GifDrawable(Context context, GifDecoder gifDecoder, Transformation<Bitmap> iVar, int i, int i2, Bitmap bitmap) {
        this(new C2235a(new GifFrameLoader(Glide.m28640b(context), gifDecoder, i, i2, iVar, bitmap)));
    }

    GifDrawable(C2235a aVar) {
        this.f14020h = true;
        this.f14022j = -1;
        this.f14016d = (C2235a) C2280k.m27322a(aVar);
    }

    @VisibleForTesting
    GifDrawable(GifFrameLoader gVar, Paint paint) {
        this(new C2235a(gVar));
        this.f14024l = paint;
    }

    /* renamed from: b */
    public int m27722b() {
        return this.f14016d.f14027a.m27688e();
    }

    /* renamed from: c */
    public Bitmap m27720c() {
        return this.f14016d.f14027a.m27692b();
    }

    /* renamed from: a */
    public void m27724a(Transformation<Bitmap> iVar, Bitmap bitmap) {
        this.f14016d.f14027a.m27696a(iVar, bitmap);
    }

    /* renamed from: d */
    public Transformation<Bitmap> m27719d() {
        return this.f14016d.f14027a.m27698a();
    }

    /* renamed from: e */
    public ByteBuffer m27718e() {
        return this.f14016d.f14027a.m27686g();
    }

    /* renamed from: f */
    public int m27717f() {
        return this.f14016d.f14027a.m27685h();
    }

    /* renamed from: g */
    public int m27716g() {
        return this.f14016d.f14027a.m27687f();
    }

    /* renamed from: l */
    private void m27712l() {
        this.f14021i = 0;
    }

    /* renamed from: h */
    public void m27715h() {
        C2280k.m27318a(!this.f14017e, "You cannot restart a currently running animation.");
        this.f14016d.f14027a.m27681l();
        start();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f14018f = true;
        m27712l();
        if (this.f14020h) {
            m27711m();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f14018f = false;
        m27710n();
    }

    /* renamed from: m */
    private void m27711m() {
        C2280k.m27318a(!this.f14019g, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f14016d.f14027a.m27685h() == 1) {
            invalidateSelf();
        } else if (!this.f14017e) {
            this.f14017e = true;
            this.f14016d.f14027a.m27694a(this);
            invalidateSelf();
        }
    }

    /* renamed from: n */
    private void m27710n() {
        this.f14017e = false;
        this.f14016d.f14027a.m27691b(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C2280k.m27318a(!this.f14019g, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f14020h = z;
        if (!z) {
            m27710n();
        } else if (this.f14018f) {
            m27711m();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14016d.f14027a.m27690c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14016d.f14027a.m27689d();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f14017e;
    }

    /* renamed from: a */
    void m27723a(boolean z) {
        this.f14017e = z;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f14023k = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (!this.f14019g) {
            if (this.f14023k) {
                Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m27709o());
                this.f14023k = false;
            }
            canvas.drawBitmap(this.f14016d.f14027a.m27682k(), (Rect) null, m27709o(), m27708p());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m27708p().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m27708p().setColorFilter(colorFilter);
    }

    /* renamed from: o */
    private Rect m27709o() {
        if (this.f14025m == null) {
            this.f14025m = new Rect();
        }
        return this.f14025m;
    }

    /* renamed from: p */
    private Paint m27708p() {
        if (this.f14024l == null) {
            this.f14024l = new Paint(2);
        }
        return this.f14024l;
    }

    /* renamed from: q */
    private Drawable.Callback m27707q() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    @Override // com.bumptech.glide.load.resource.p153d.GifFrameLoader.AbstractC2237b
    /* renamed from: i */
    public void mo27673i() {
        if (m27707q() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m27716g() == m27717f() - 1) {
            this.f14021i++;
        }
        int i = this.f14022j;
        if (i != -1 && this.f14021i >= i) {
            m27706r();
            stop();
        }
    }

    /* renamed from: r */
    private void m27706r() {
        List<Animatable2Compat.AbstractC1204a> list = this.f14026n;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f14026n.get(i).m35372b(this);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f14016d;
    }

    /* renamed from: j */
    public void m27714j() {
        this.f14019g = true;
        this.f14016d.f14027a.m27683j();
    }

    /* renamed from: k */
    boolean m27713k() {
        return this.f14019g;
    }

    /* renamed from: a */
    public void m27726a(int i) {
        if (i <= 0 && i != -1 && i != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        } else if (i == 0) {
            int i2 = this.f14016d.f14027a.m27684i();
            if (i2 == 0) {
                i2 = -1;
            }
            this.f14022j = i2;
        } else {
            this.f14022j = i;
        }
    }

    @Override // androidx.vectordrawable.p060a.p061a.Animatable2Compat
    /* renamed from: a */
    public void mo27725a(@NonNull Animatable2Compat.AbstractC1204a aVar) {
        if (aVar != null) {
            if (this.f14026n == null) {
                this.f14026n = new ArrayList();
            }
            this.f14026n.add(aVar);
        }
    }

    @Override // androidx.vectordrawable.p060a.p061a.Animatable2Compat
    /* renamed from: b */
    public boolean mo27721b(@NonNull Animatable2Compat.AbstractC1204a aVar) {
        List<Animatable2Compat.AbstractC1204a> list = this.f14026n;
        if (list == null || aVar == null) {
            return false;
        }
        return list.remove(aVar);
    }

    @Override // androidx.vectordrawable.p060a.p061a.Animatable2Compat
    /* renamed from: a */
    public void mo27727a() {
        List<Animatable2Compat.AbstractC1204a> list = this.f14026n;
        if (list != null) {
            list.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifDrawable.java */
    /* renamed from: com.bumptech.glide.load.resource.d.c$a */
    /* loaded from: classes.dex */
    public static final class C2235a extends Drawable.ConstantState {
        @VisibleForTesting

        /* renamed from: a */
        final GifFrameLoader f14027a;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        C2235a(GifFrameLoader gVar) {
            this.f14027a = gVar;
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
