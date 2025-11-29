package com.bumptech.glide.load.p281q.p286h;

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
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.p281q.p286h.C3818g;
import com.bumptech.glide.p289o.AbstractC3869a;
import com.bumptech.glide.p296t.C3938j;
import java.nio.ByteBuffer;
import java.util.List;
import p006b.p059r.p060a.p061a.AbstractC1325b;

/* renamed from: com.bumptech.glide.load.q.h.c */
/* loaded from: classes.dex */
public class C3813c extends Drawable implements C3818g.AbstractC3820b, Animatable {

    /* renamed from: a */
    private final C3814a f14643a;

    /* renamed from: b */
    private boolean f14644b;

    /* renamed from: c */
    private boolean f14645c;

    /* renamed from: d */
    private boolean f14646d;

    /* renamed from: e */
    private boolean f14647e;

    /* renamed from: f */
    private int f14648f;

    /* renamed from: g */
    private int f14649g;

    /* renamed from: h */
    private boolean f14650h;

    /* renamed from: i */
    private Paint f14651i;

    /* renamed from: j */
    private Rect f14652j;

    /* renamed from: k */
    private List<AbstractC1325b> f14653k;

    /* renamed from: com.bumptech.glide.load.q.h.c$a */
    /* loaded from: classes.dex */
    public static final class C3814a extends Drawable.ConstantState {

        /* renamed from: a */
        final C3818g f14654a;

        C3814a(C3818g c3818g) {
            this.f14654a = c3818g;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C3813c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public C3813c(Context context, AbstractC3869a abstractC3869a, AbstractC3528n<Bitmap> abstractC3528n, int i, int i2, Bitmap bitmap) {
        this(new C3814a(new C3818g(ComponentCallbacks2C3418c.m15641d(context), abstractC3869a, i, i2, abstractC3528n, bitmap)));
    }

    C3813c(C3814a c3814a) {
        this.f14647e = true;
        this.f14649g = -1;
        this.f14643a = (C3814a) C3938j.m17439d(c3814a);
    }

    /* renamed from: b */
    private Drawable.Callback m16885b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* renamed from: d */
    private Rect m16886d() {
        if (this.f14652j == null) {
            this.f14652j = new Rect();
        }
        return this.f14652j;
    }

    /* renamed from: h */
    private Paint m16887h() {
        if (this.f14651i == null) {
            this.f14651i = new Paint(2);
        }
        return this.f14651i;
    }

    /* renamed from: j */
    private void m16888j() {
        List<AbstractC1325b> list = this.f14653k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f14653k.get(i).mo6521a(this);
            }
        }
    }

    /* renamed from: l */
    private void m16889l() {
        this.f14648f = 0;
    }

    /* renamed from: n */
    private void m16890n() {
        C3938j.m17436a(!this.f14646d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f14643a.f14654a.mo13470f() != 1) {
            if (this.f14644b) {
                return;
            }
            this.f14644b = true;
            this.f14643a.f14654a.mo13476r(this);
        }
        invalidateSelf();
    }

    /* renamed from: o */
    private void m16891o() {
        this.f14644b = false;
        this.f14643a.f14654a.mo13477s(this);
    }

    @Override // com.bumptech.glide.load.p281q.p286h.C3818g.AbstractC3820b
    /* renamed from: a */
    public void mo13441a() {
        if (m16885b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (mo13446g() == mo13445f() - 1) {
            this.f14648f++;
        }
        int i = this.f14649g;
        if (i == -1 || this.f14648f < i) {
            return;
        }
        m16888j();
        stop();
    }

    /* renamed from: c */
    public ByteBuffer mo13442c() {
        return this.f14643a.f14654a.mo13466b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f14646d) {
            return;
        }
        if (this.f14650h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m16886d());
            this.f14650h = false;
        }
        canvas.drawBitmap(this.f14643a.f14654a.mo13467c(), (Rect) null, m16886d(), m16887h());
    }

    /* renamed from: e */
    public Bitmap mo13444e() {
        return this.f14643a.f14654a.mo13469e();
    }

    /* renamed from: f */
    public int mo13445f() {
        return this.f14643a.f14654a.mo13470f();
    }

    /* renamed from: g */
    public int mo13446g() {
        return this.f14643a.f14654a.mo13468d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f14643a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14643a.f14654a.mo13471h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14643a.f14654a.mo13473k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* renamed from: i */
    public int mo13451i() {
        return this.f14643a.f14654a.mo13472j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f14644b;
    }

    /* renamed from: k */
    public void mo13453k() {
        this.f14646d = true;
        this.f14643a.f14654a.mo13465a();
    }

    /* renamed from: m */
    public void mo13454m(AbstractC3528n<Bitmap> abstractC3528n, Bitmap bitmap) {
        this.f14643a.f14654a.mo13475o(abstractC3528n, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f14650h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m16887h().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m16887h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C3938j.m17436a(!this.f14646d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f14647e = z;
        if (!z) {
            m16891o();
        } else if (this.f14645c) {
            m16890n();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f14645c = true;
        m16889l();
        if (this.f14647e) {
            m16890n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f14645c = false;
        m16891o();
    }
}
