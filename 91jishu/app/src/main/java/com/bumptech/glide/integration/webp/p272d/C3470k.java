package com.bumptech.glide.integration.webp.p272d;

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
import com.bumptech.glide.integration.webp.p272d.C3478o;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.p295t.C3956j;
import java.nio.ByteBuffer;
import java.util.List;
import p006b.p059r.p060a.p061a.AbstractC1343b;

/* renamed from: com.bumptech.glide.integration.webp.d.k */
/* loaded from: classes.dex */
public class C3470k extends Drawable implements C3478o.AbstractC3480b, Animatable {

    /* renamed from: a */
    private final C3471a f13944a;

    /* renamed from: b */
    private boolean f13945b;

    /* renamed from: c */
    private boolean f13946c;

    /* renamed from: d */
    private boolean f13947d;

    /* renamed from: e */
    private boolean f13948e;

    /* renamed from: f */
    private int f13949f;

    /* renamed from: g */
    private int f13950g;

    /* renamed from: h */
    private boolean f13951h;

    /* renamed from: i */
    private Paint f13952i;

    /* renamed from: j */
    private Rect f13953j;

    /* renamed from: k */
    private List<AbstractC1343b> f13954k;

    /* renamed from: com.bumptech.glide.integration.webp.d.k$a */
    /* loaded from: classes.dex */
    public static class C3471a extends Drawable.ConstantState {

        /* renamed from: a */
        final AbstractC3559e f13955a;

        /* renamed from: b */
        final C3478o f13956b;

        public C3471a(AbstractC3559e abstractC3559e, C3478o c3478o) {
            this.f13955a = abstractC3559e;
            this.f13956b = c3478o;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C3470k(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public C3470k(Context context, C3466i c3466i, AbstractC3559e abstractC3559e, AbstractC3546n<Bitmap> abstractC3546n, int i, int i2, Bitmap bitmap) {
        this(new C3471a(abstractC3559e, new C3478o(ComponentCallbacks2C3436c.m14189d(context), c3466i, i, i2, abstractC3546n, bitmap)));
    }

    C3470k(C3471a c3471a) {
        this.f13948e = true;
        this.f13950g = -1;
        this.f13948e = true;
        this.f13950g = -1;
        this.f13944a = (C3471a) C3956j.m12961d(c3471a);
    }

    /* renamed from: b */
    private Drawable.Callback m14088b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* renamed from: d */
    private Rect m14086d() {
        if (this.f13953j == null) {
            this.f13953j = new Rect();
        }
        return this.f13953j;
    }

    /* renamed from: h */
    private Paint m14082h() {
        if (this.f13952i == null) {
            this.f13952i = new Paint(2);
        }
        return this.f13952i;
    }

    /* renamed from: k */
    private void m14079k() {
        List<AbstractC1343b> list = this.f13954k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f13954k.get(i).mo9249a(this);
            }
        }
    }

    /* renamed from: m */
    private void m14077m() {
        this.f13949f = 0;
    }

    /* renamed from: n */
    private void m14076n() {
        C3956j.m12964a(!this.f13947d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f13944a.f13956b.m14059f() != 1) {
            if (this.f13945b) {
                return;
            }
            this.f13945b = true;
            this.f13944a.f13956b.m14047r(this);
        }
        invalidateSelf();
    }

    /* renamed from: o */
    private void m14075o() {
        this.f13945b = false;
        this.f13944a.f13956b.m14046s(this);
    }

    @Override // com.bumptech.glide.integration.webp.p272d.C3478o.AbstractC3480b
    /* renamed from: a */
    public void mo14043a() {
        if (m14088b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m14083g() == m14084f() - 1) {
            this.f13949f++;
        }
        int i = this.f13950g;
        if (i == -1 || this.f13949f < i) {
            return;
        }
        stop();
        m14079k();
    }

    /* renamed from: c */
    public ByteBuffer m14087c() {
        return this.f13944a.f13956b.m14063b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (m14080j()) {
            return;
        }
        if (this.f13951h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m14086d());
            this.f13951h = false;
        }
        canvas.drawBitmap(this.f13944a.f13956b.m14062c(), (Rect) null, m14086d(), m14082h());
    }

    /* renamed from: e */
    public Bitmap m14085e() {
        return this.f13944a.f13956b.m14060e();
    }

    /* renamed from: f */
    public int m14084f() {
        return this.f13944a.f13956b.m14059f();
    }

    /* renamed from: g */
    public int m14083g() {
        return this.f13944a.f13956b.m14061d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f13944a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f13944a.f13956b.m14057h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f13944a.f13956b.m14054k();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -2;
    }

    /* renamed from: i */
    public int m14081i() {
        return this.f13944a.f13956b.m14055j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13945b;
    }

    /* renamed from: j */
    boolean m14080j() {
        return this.f13947d;
    }

    /* renamed from: l */
    public void m14078l() {
        this.f13947d = true;
        this.f13944a.f13956b.m14064a();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f13951h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m14082h().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m14082h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C3956j.m12964a(!this.f13947d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f13948e = z;
        if (!z) {
            m14075o();
        } else if (this.f13946c) {
            m14076n();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f13946c = true;
        m14077m();
        if (this.f13948e) {
            m14076n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f13946c = false;
        m14075o();
    }
}
