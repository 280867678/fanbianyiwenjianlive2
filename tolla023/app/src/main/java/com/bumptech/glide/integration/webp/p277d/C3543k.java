package com.bumptech.glide.integration.webp.p277d;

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
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.integration.webp.p277d.C3551o;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.p300t.C4029j;
import java.nio.ByteBuffer;
import java.util.List;
import p006b.p059r.p060a.p061a.AbstractC1351b;

/* renamed from: com.bumptech.glide.integration.webp.d.k */
/* loaded from: classes.dex */
public class C3543k extends Drawable implements C3551o.AbstractC3553b, Animatable {

    /* renamed from: a */
    private final C3544a f14117a;

    /* renamed from: b */
    private boolean f14118b;

    /* renamed from: c */
    private boolean f14119c;

    /* renamed from: d */
    private boolean f14120d;

    /* renamed from: e */
    private boolean f14121e;

    /* renamed from: f */
    private int f14122f;

    /* renamed from: g */
    private int f14123g;

    /* renamed from: h */
    private boolean f14124h;

    /* renamed from: i */
    private Paint f14125i;

    /* renamed from: j */
    private Rect f14126j;

    /* renamed from: k */
    private List<AbstractC1351b> f14127k;

    /* renamed from: com.bumptech.glide.integration.webp.d.k$a */
    /* loaded from: classes.dex */
    public static class C3544a extends Drawable.ConstantState {

        /* renamed from: a */
        final AbstractC3632e f14128a;

        /* renamed from: b */
        final C3551o f14129b;

        public C3544a(AbstractC3632e abstractC3632e, C3551o c3551o) {
            this.f14128a = abstractC3632e;
            this.f14129b = c3551o;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C3543k(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public C3543k(Context context, C3539i c3539i, AbstractC3632e abstractC3632e, AbstractC3619n<Bitmap> abstractC3619n, int i, int i2, Bitmap bitmap) {
        this(new C3544a(abstractC3632e, new C3551o(ComponentCallbacks2C3509c.m15100d(context), c3539i, i, i2, abstractC3619n, bitmap)));
    }

    C3543k(C3544a c3544a) {
        this.f14121e = true;
        this.f14123g = -1;
        this.f14121e = true;
        this.f14123g = -1;
        this.f14117a = (C3544a) C4029j.m13872d(c3544a);
    }

    /* renamed from: b */
    private Drawable.Callback m14999b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* renamed from: d */
    private Rect m14997d() {
        if (this.f14126j == null) {
            this.f14126j = new Rect();
        }
        return this.f14126j;
    }

    /* renamed from: h */
    private Paint m14993h() {
        if (this.f14125i == null) {
            this.f14125i = new Paint(2);
        }
        return this.f14125i;
    }

    /* renamed from: k */
    private void m14990k() {
        List<AbstractC1351b> list = this.f14127k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f14127k.get(i).mo10159a(this);
            }
        }
    }

    /* renamed from: m */
    private void m14988m() {
        this.f14122f = 0;
    }

    /* renamed from: n */
    private void m14987n() {
        C4029j.m13875a(!this.f14120d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f14117a.f14129b.m14970f() != 1) {
            if (this.f14118b) {
                return;
            }
            this.f14118b = true;
            this.f14117a.f14129b.m14958r(this);
        }
        invalidateSelf();
    }

    /* renamed from: o */
    private void m14986o() {
        this.f14118b = false;
        this.f14117a.f14129b.m14957s(this);
    }

    @Override // com.bumptech.glide.integration.webp.p277d.C3551o.AbstractC3553b
    /* renamed from: a */
    public void mo14954a() {
        if (m14999b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m14994g() == m14995f() - 1) {
            this.f14122f++;
        }
        int i = this.f14123g;
        if (i == -1 || this.f14122f < i) {
            return;
        }
        stop();
        m14990k();
    }

    /* renamed from: c */
    public ByteBuffer m14998c() {
        return this.f14117a.f14129b.m14974b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (m14991j()) {
            return;
        }
        if (this.f14124h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m14997d());
            this.f14124h = false;
        }
        canvas.drawBitmap(this.f14117a.f14129b.m14973c(), (Rect) null, m14997d(), m14993h());
    }

    /* renamed from: e */
    public Bitmap m14996e() {
        return this.f14117a.f14129b.m14971e();
    }

    /* renamed from: f */
    public int m14995f() {
        return this.f14117a.f14129b.m14970f();
    }

    /* renamed from: g */
    public int m14994g() {
        return this.f14117a.f14129b.m14972d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f14117a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14117a.f14129b.m14968h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14117a.f14129b.m14965k();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -2;
    }

    /* renamed from: i */
    public int m14992i() {
        return this.f14117a.f14129b.m14966j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f14118b;
    }

    /* renamed from: j */
    boolean m14991j() {
        return this.f14120d;
    }

    /* renamed from: l */
    public void m14989l() {
        this.f14120d = true;
        this.f14117a.f14129b.m14975a();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f14124h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m14993h().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m14993h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C4029j.m13875a(!this.f14120d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f14121e = z;
        if (!z) {
            m14986o();
        } else if (this.f14119c) {
            m14987n();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f14119c = true;
        m14988m();
        if (this.f14121e) {
            m14987n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f14119c = false;
        m14986o();
    }
}
