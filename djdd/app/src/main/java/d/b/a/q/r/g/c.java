package d.b.a.q.r.g;

import a.b.a.g0;
import a.b.a.w0;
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
import d.b.a.q.n;
import d.b.a.q.p.z.e;
import d.b.a.q.r.g.g;
import d.b.a.w.j;
import java.nio.ByteBuffer;

/* compiled from: GifDrawable.java */
/* loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable {
    public static final int LOOP_FOREVER = -1;
    public static final int LOOP_INTRINSIC = 0;

    /* renamed from: k  reason: collision with root package name */
    private static final int f7039k = 119;

    /* renamed from: a  reason: collision with root package name */
    private final a f7040a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f7041b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7042c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f7043d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f7044e;

    /* renamed from: f  reason: collision with root package name */
    private int f7045f;

    /* renamed from: g  reason: collision with root package name */
    private int f7046g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f7047h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f7048i;

    /* renamed from: j  reason: collision with root package name */
    private Rect f7049j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifDrawable.java */
    /* loaded from: classes.dex */
    public static final class a extends Drawable.ConstantState {
        @w0

        /* renamed from: a  reason: collision with root package name */
        final g f7050a;

        a(g gVar) {
            this.f7050a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @g0
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @g0
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    @Deprecated
    public c(Context context, d.b.a.p.a aVar, e eVar, n<Bitmap> nVar, int i2, int i3, Bitmap bitmap) {
        this(context, aVar, nVar, i2, i3, bitmap);
    }

    private Drawable.Callback l() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect m() {
        if (this.f7049j == null) {
            this.f7049j = new Rect();
        }
        return this.f7049j;
    }

    private Paint n() {
        if (this.f7048i == null) {
            this.f7048i = new Paint(2);
        }
        return this.f7048i;
    }

    private void o() {
        this.f7045f = 0;
    }

    private void p() {
        j.a(!this.f7043d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f7040a.f7050a.f() == 1) {
            invalidateSelf();
        } else if (!this.f7041b) {
            this.f7041b = true;
            this.f7040a.f7050a.a(this);
            invalidateSelf();
        }
    }

    private void q() {
        this.f7041b = false;
        this.f7040a.f7050a.b(this);
    }

    public void a(n<Bitmap> nVar, Bitmap bitmap) {
        this.f7040a.f7050a.a(nVar, bitmap);
    }

    @Override // d.b.a.q.r.g.g.b
    public void b() {
        if (l() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (f() == e() - 1) {
            this.f7045f++;
        }
        int i2 = this.f7046g;
        if (i2 != -1 && this.f7045f >= i2) {
            stop();
        }
    }

    public ByteBuffer c() {
        return this.f7040a.f7050a.b();
    }

    public Bitmap d() {
        return this.f7040a.f7050a.e();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@g0 Canvas canvas) {
        if (!this.f7043d) {
            if (this.f7047h) {
                Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m());
                this.f7047h = false;
            }
            canvas.drawBitmap(this.f7040a.f7050a.c(), (Rect) null, m(), n());
        }
    }

    public int e() {
        return this.f7040a.f7050a.f();
    }

    public int f() {
        return this.f7040a.f7050a.d();
    }

    public n<Bitmap> g() {
        return this.f7040a.f7050a.g();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f7040a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f7040a.f7050a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f7040a.f7050a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int h() {
        return this.f7040a.f7050a.j();
    }

    boolean i() {
        return this.f7043d;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f7041b;
    }

    public void j() {
        this.f7043d = true;
        this.f7040a.f7050a.a();
    }

    public void k() {
        j.a(!this.f7041b, "You cannot restart a currently running animation.");
        this.f7040a.f7050a.l();
        start();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f7047h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        n().setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        n().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        j.a(!this.f7043d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f7044e = z;
        if (!z) {
            q();
        } else if (this.f7042c) {
            p();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f7042c = true;
        o();
        if (this.f7044e) {
            p();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f7042c = false;
        q();
    }

    public c(Context context, d.b.a.p.a aVar, n<Bitmap> nVar, int i2, int i3, Bitmap bitmap) {
        this(new a(new g(d.b.a.c.b(context), aVar, i2, i3, nVar, bitmap)));
    }

    void a(boolean z) {
        this.f7041b = z;
    }

    public void a(int i2) {
        if (i2 <= 0 && i2 != -1 && i2 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        } else if (i2 == 0) {
            int i3 = this.f7040a.f7050a.i();
            if (i3 == 0) {
                i3 = -1;
            }
            this.f7046g = i3;
        } else {
            this.f7046g = i2;
        }
    }

    c(a aVar) {
        this.f7044e = true;
        this.f7046g = -1;
        this.f7040a = (a) j.a(aVar);
    }

    @w0
    c(g gVar, Paint paint) {
        this(new a(gVar));
        this.f7048i = paint;
    }
}
