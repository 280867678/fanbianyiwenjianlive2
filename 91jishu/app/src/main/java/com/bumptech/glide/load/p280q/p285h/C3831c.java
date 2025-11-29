package com.bumptech.glide.load.p280q.p285h;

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
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.p280q.p285h.C3836g;
import com.bumptech.glide.p288o.AbstractC3887a;
import com.bumptech.glide.p295t.C3956j;
import java.nio.ByteBuffer;
import java.util.List;
import p006b.p059r.p060a.p061a.AbstractC1343b;

/* renamed from: com.bumptech.glide.load.q.h.c */
/* loaded from: classes.dex */
public class C3831c extends Drawable implements C3836g.AbstractC3838b, Animatable {

    /* renamed from: a */
    private final C3832a f14649a;

    /* renamed from: b */
    private boolean f14650b;

    /* renamed from: c */
    private boolean f14651c;

    /* renamed from: d */
    private boolean f14652d;

    /* renamed from: e */
    private boolean f14653e;

    /* renamed from: f */
    private int f14654f;

    /* renamed from: g */
    private int f14655g;

    /* renamed from: h */
    private boolean f14656h;

    /* renamed from: i */
    private Paint f14657i;

    /* renamed from: j */
    private Rect f14658j;

    /* renamed from: k */
    private List<AbstractC1343b> f14659k;

    /* renamed from: com.bumptech.glide.load.q.h.c$a */
    /* loaded from: classes.dex */
    public static final class C3832a extends Drawable.ConstantState {

        /* renamed from: a */
        final C3836g f14660a;

        C3832a(C3836g c3836g) {
            this.f14660a = c3836g;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C3831c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public C3831c(Context context, AbstractC3887a abstractC3887a, AbstractC3546n<Bitmap> abstractC3546n, int i, int i2, Bitmap bitmap) {
        this(new C3832a(new C3836g(ComponentCallbacks2C3436c.m14189d(context), abstractC3887a, i, i2, abstractC3546n, bitmap)));
    }

    C3831c(C3832a c3832a) {
        this.f14653e = true;
        this.f14655g = -1;
        this.f14649a = (C3832a) C3956j.m12961d(c3832a);
    }

    /* renamed from: b */
    private Drawable.Callback m13387b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* renamed from: d */
    private Rect m13385d() {
        if (this.f14658j == null) {
            this.f14658j = new Rect();
        }
        return this.f14658j;
    }

    /* renamed from: h */
    private Paint m13381h() {
        if (this.f14657i == null) {
            this.f14657i = new Paint(2);
        }
        return this.f14657i;
    }

    /* renamed from: j */
    private void m13379j() {
        List<AbstractC1343b> list = this.f14659k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f14659k.get(i).mo9249a(this);
            }
        }
    }

    /* renamed from: l */
    private void m13377l() {
        this.f14654f = 0;
    }

    /* renamed from: n */
    private void m13375n() {
        C3956j.m12964a(!this.f14652d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f14649a.f14660a.m13363f() != 1) {
            if (this.f14650b) {
                return;
            }
            this.f14650b = true;
            this.f14649a.f14660a.m13351r(this);
        }
        invalidateSelf();
    }

    /* renamed from: o */
    private void m13374o() {
        this.f14650b = false;
        this.f14649a.f14660a.m13350s(this);
    }

    @Override // com.bumptech.glide.load.p280q.p285h.C3836g.AbstractC3838b
    /* renamed from: a */
    public void mo13347a() {
        if (m13387b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m13382g() == m13383f() - 1) {
            this.f14654f++;
        }
        int i = this.f14655g;
        if (i == -1 || this.f14654f < i) {
            return;
        }
        m13379j();
        stop();
    }

    /* renamed from: c */
    public ByteBuffer m13386c() {
        return this.f14649a.f14660a.m13367b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f14652d) {
            return;
        }
        if (this.f14656h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m13385d());
            this.f14656h = false;
        }
        canvas.drawBitmap(this.f14649a.f14660a.m13366c(), (Rect) null, m13385d(), m13381h());
    }

    /* renamed from: e */
    public Bitmap m13384e() {
        return this.f14649a.f14660a.m13364e();
    }

    /* renamed from: f */
    public int m13383f() {
        return this.f14649a.f14660a.m13363f();
    }

    /* renamed from: g */
    public int m13382g() {
        return this.f14649a.f14660a.m13365d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f14649a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14649a.f14660a.m13361h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14649a.f14660a.m13358k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* renamed from: i */
    public int m13380i() {
        return this.f14649a.f14660a.m13359j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f14650b;
    }

    /* renamed from: k */
    public void m13378k() {
        this.f14652d = true;
        this.f14649a.f14660a.m13368a();
    }

    /* renamed from: m */
    public void m13376m(AbstractC3546n<Bitmap> abstractC3546n, Bitmap bitmap) {
        this.f14649a.f14660a.m13354o(abstractC3546n, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f14656h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m13381h().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m13381h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C3956j.m12964a(!this.f14652d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f14653e = z;
        if (!z) {
            m13374o();
        } else if (this.f14651c) {
            m13375n();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f14651c = true;
        m13377l();
        if (this.f14653e) {
            m13375n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f14651c = false;
        m13374o();
    }
}
