package com.bumptech.glide.integration.webp.p273d;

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
import com.bumptech.glide.integration.webp.p273d.C3460o;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.p296t.C3938j;
import java.nio.ByteBuffer;
import java.util.List;
import p006b.p059r.p060a.p061a.AbstractC1325b;

/* renamed from: com.bumptech.glide.integration.webp.d.k */
/* loaded from: classes.dex */
public class C3452k extends Drawable implements C3460o.AbstractC3462b, Animatable {

    /* renamed from: a */
    private final C3453a f13938a;

    /* renamed from: b */
    private boolean f13939b;

    /* renamed from: c */
    private boolean f13940c;

    /* renamed from: d */
    private boolean f13941d;

    /* renamed from: e */
    private boolean f13942e;

    /* renamed from: f */
    private int f13943f;

    /* renamed from: g */
    private int f13944g;

    /* renamed from: h */
    private boolean f13945h;

    /* renamed from: i */
    private Paint f13946i;

    /* renamed from: j */
    private Rect f13947j;

    /* renamed from: k */
    private List<AbstractC1325b> f13948k;

    /* renamed from: com.bumptech.glide.integration.webp.d.k$a */
    /* loaded from: classes.dex */
    public static class C3453a extends Drawable.ConstantState {

        /* renamed from: a */
        final AbstractC3541e f13949a;

        /* renamed from: b */
        final C3460o f13950b;

        public C3453a(AbstractC3541e abstractC3541e, C3460o c3460o) {
            this.f13949a = abstractC3541e;
            this.f13950b = c3460o;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C3452k(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public C3452k(Context context, C3448i c3448i, AbstractC3541e abstractC3541e, AbstractC3528n<Bitmap> abstractC3528n, int i, int i2, Bitmap bitmap) {
        this(new C3453a(abstractC3541e, new C3460o(ComponentCallbacks2C3418c.m15641d(context), c3448i, i, i2, abstractC3528n, bitmap)));
    }

    C3452k(C3453a c3453a) {
        this.f13942e = true;
        this.f13944g = -1;
        this.f13942e = true;
        this.f13944g = -1;
        this.f13938a = (C3453a) C3938j.m17439d(c3453a);
    }

    /* renamed from: b */
    private Drawable.Callback m15777b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* renamed from: d */
    private Rect m15778d() {
        if (this.f13947j == null) {
            this.f13947j = new Rect();
        }
        return this.f13947j;
    }

    /* renamed from: h */
    private Paint m15779h() {
        if (this.f13946i == null) {
            this.f13946i = new Paint(2);
        }
        return this.f13946i;
    }

    /* renamed from: k */
    private void m15780k() {
        List<AbstractC1325b> list = this.f13948k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f13948k.get(i).mo6521a(this);
            }
        }
    }

    /* renamed from: m */
    private void m15781m() {
        this.f13943f = 0;
    }

    /* renamed from: n */
    private void m15782n() {
        C3938j.m17436a(!this.f13941d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f13938a.f13950b.mo12853f() != 1) {
            if (this.f13939b) {
                return;
            }
            this.f13939b = true;
            this.f13938a.f13950b.mo12859r(this);
        }
        invalidateSelf();
    }

    /* renamed from: o */
    private void m15783o() {
        this.f13939b = false;
        this.f13938a.f13950b.mo12860s(this);
    }

    @Override // com.bumptech.glide.integration.webp.p273d.C3460o.AbstractC3462b
    /* renamed from: a */
    public void mo12815a() {
        if (m15777b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (mo12820g() == mo12819f() - 1) {
            this.f13943f++;
        }
        int i = this.f13944g;
        if (i == -1 || this.f13943f < i) {
            return;
        }
        stop();
        m15780k();
    }

    /* renamed from: c */
    public ByteBuffer mo12816c() {
        return this.f13938a.f13950b.mo12849b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (mo12827j()) {
            return;
        }
        if (this.f13945h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m15778d());
            this.f13945h = false;
        }
        canvas.drawBitmap(this.f13938a.f13950b.mo12850c(), (Rect) null, m15778d(), m15779h());
    }

    /* renamed from: e */
    public Bitmap mo12818e() {
        return this.f13938a.f13950b.mo12852e();
    }

    /* renamed from: f */
    public int mo12819f() {
        return this.f13938a.f13950b.mo12853f();
    }

    /* renamed from: g */
    public int mo12820g() {
        return this.f13938a.f13950b.mo12851d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f13938a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f13938a.f13950b.mo12854h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f13938a.f13950b.mo12856k();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -2;
    }

    /* renamed from: i */
    public int mo12825i() {
        return this.f13938a.f13950b.mo12855j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13939b;
    }

    /* renamed from: j */
    boolean mo12827j() {
        return this.f13941d;
    }

    /* renamed from: l */
    public void mo12828l() {
        this.f13941d = true;
        this.f13938a.f13950b.mo12848a();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f13945h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m15779h().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m15779h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C3938j.m17436a(!this.f13941d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f13942e = z;
        if (!z) {
            m15783o();
        } else if (this.f13940c) {
            m15782n();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f13940c = true;
        m15781m();
        if (this.f13942e) {
            m15782n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f13940c = false;
        m15783o();
    }
}
