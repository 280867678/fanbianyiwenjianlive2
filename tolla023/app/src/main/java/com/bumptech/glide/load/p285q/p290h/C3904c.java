package com.bumptech.glide.load.p285q.p290h;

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
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.p285q.p290h.C3909g;
import com.bumptech.glide.p293o.AbstractC3960a;
import com.bumptech.glide.p300t.C4029j;
import java.nio.ByteBuffer;
import java.util.List;
import p006b.p059r.p060a.p061a.AbstractC1351b;

/* renamed from: com.bumptech.glide.load.q.h.c */
/* loaded from: classes.dex */
public class C3904c extends Drawable implements C3909g.AbstractC3911b, Animatable {

    /* renamed from: a */
    private final C3905a f14822a;

    /* renamed from: b */
    private boolean f14823b;

    /* renamed from: c */
    private boolean f14824c;

    /* renamed from: d */
    private boolean f14825d;

    /* renamed from: e */
    private boolean f14826e;

    /* renamed from: f */
    private int f14827f;

    /* renamed from: g */
    private int f14828g;

    /* renamed from: h */
    private boolean f14829h;

    /* renamed from: i */
    private Paint f14830i;

    /* renamed from: j */
    private Rect f14831j;

    /* renamed from: k */
    private List<AbstractC1351b> f14832k;

    /* renamed from: com.bumptech.glide.load.q.h.c$a */
    /* loaded from: classes.dex */
    public static final class C3905a extends Drawable.ConstantState {

        /* renamed from: a */
        final C3909g f14833a;

        C3905a(C3909g c3909g) {
            this.f14833a = c3909g;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C3904c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public C3904c(Context context, AbstractC3960a abstractC3960a, AbstractC3619n<Bitmap> abstractC3619n, int i, int i2, Bitmap bitmap) {
        this(new C3905a(new C3909g(ComponentCallbacks2C3509c.m15100d(context), abstractC3960a, i, i2, abstractC3619n, bitmap)));
    }

    C3904c(C3905a c3905a) {
        this.f14826e = true;
        this.f14828g = -1;
        this.f14822a = (C3905a) C4029j.m13872d(c3905a);
    }

    /* renamed from: b */
    private Drawable.Callback m14298b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* renamed from: d */
    private Rect m14296d() {
        if (this.f14831j == null) {
            this.f14831j = new Rect();
        }
        return this.f14831j;
    }

    /* renamed from: h */
    private Paint m14292h() {
        if (this.f14830i == null) {
            this.f14830i = new Paint(2);
        }
        return this.f14830i;
    }

    /* renamed from: j */
    private void m14290j() {
        List<AbstractC1351b> list = this.f14832k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f14832k.get(i).mo10159a(this);
            }
        }
    }

    /* renamed from: l */
    private void m14288l() {
        this.f14827f = 0;
    }

    /* renamed from: n */
    private void m14286n() {
        C4029j.m13875a(!this.f14825d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f14822a.f14833a.m14274f() != 1) {
            if (this.f14823b) {
                return;
            }
            this.f14823b = true;
            this.f14822a.f14833a.m14262r(this);
        }
        invalidateSelf();
    }

    /* renamed from: o */
    private void m14285o() {
        this.f14823b = false;
        this.f14822a.f14833a.m14261s(this);
    }

    @Override // com.bumptech.glide.load.p285q.p290h.C3909g.AbstractC3911b
    /* renamed from: a */
    public void mo14258a() {
        if (m14298b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m14293g() == m14294f() - 1) {
            this.f14827f++;
        }
        int i = this.f14828g;
        if (i == -1 || this.f14827f < i) {
            return;
        }
        m14290j();
        stop();
    }

    /* renamed from: c */
    public ByteBuffer m14297c() {
        return this.f14822a.f14833a.m14278b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f14825d) {
            return;
        }
        if (this.f14829h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m14296d());
            this.f14829h = false;
        }
        canvas.drawBitmap(this.f14822a.f14833a.m14277c(), (Rect) null, m14296d(), m14292h());
    }

    /* renamed from: e */
    public Bitmap m14295e() {
        return this.f14822a.f14833a.m14275e();
    }

    /* renamed from: f */
    public int m14294f() {
        return this.f14822a.f14833a.m14274f();
    }

    /* renamed from: g */
    public int m14293g() {
        return this.f14822a.f14833a.m14276d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f14822a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14822a.f14833a.m14272h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14822a.f14833a.m14269k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* renamed from: i */
    public int m14291i() {
        return this.f14822a.f14833a.m14270j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f14823b;
    }

    /* renamed from: k */
    public void m14289k() {
        this.f14825d = true;
        this.f14822a.f14833a.m14279a();
    }

    /* renamed from: m */
    public void m14287m(AbstractC3619n<Bitmap> abstractC3619n, Bitmap bitmap) {
        this.f14822a.f14833a.m14265o(abstractC3619n, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f14829h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m14292h().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m14292h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C4029j.m13875a(!this.f14825d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f14826e = z;
        if (!z) {
            m14285o();
        } else if (this.f14824c) {
            m14286n();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f14824c = true;
        m14288l();
        if (this.f14826e) {
            m14286n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f14824c = false;
        m14285o();
    }
}
