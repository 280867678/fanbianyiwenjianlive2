package e.t.a.h.f.i.b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.Log;
import com.slzhibo.library.ui.view.sticker.core.IMGMode;
import com.slzhibo.library.ui.view.sticker.core.clip.IMGClip;
import java.util.ArrayList;
import java.util.List;

/* compiled from: IMGImage.java */
/* loaded from: classes2.dex */
public class a {
    public static final Bitmap y = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f13098a;

    /* renamed from: b  reason: collision with root package name */
    public Bitmap f13099b;
    public IMGClip.Anchor k;
    public boolean p;
    public RectF q;
    public boolean r;
    public e.t.a.h.f.i.b.h.a s;
    public List<e.t.a.h.f.i.b.h.a> t;
    public Paint u;
    public Paint v;
    public Paint w;
    public Matrix x;

    /* renamed from: c  reason: collision with root package name */
    public RectF f13100c = new RectF();

    /* renamed from: d  reason: collision with root package name */
    public RectF f13101d = new RectF();

    /* renamed from: e  reason: collision with root package name */
    public RectF f13102e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    public RectF f13103f = new RectF();

    /* renamed from: g  reason: collision with root package name */
    public float f13104g = 0.0f;

    /* renamed from: h  reason: collision with root package name */
    public float f13105h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    public boolean f13106i = false;
    public boolean j = false;
    public boolean l = true;
    public Path m = new Path();
    public e.t.a.h.f.i.b.f.a n = new e.t.a.h.f.i.b.f.a();
    public IMGMode o = IMGMode.NONE;

    public a() {
        this.p = this.o == IMGMode.CLIP;
        this.q = new RectF();
        this.r = false;
        this.t = new ArrayList();
        new ArrayList();
        new ArrayList();
        this.x = new Matrix();
        this.m.setFillType(Path.FillType.WINDING);
        this.u = new Paint(1);
        this.u.setStyle(Paint.Style.STROKE);
        this.u.setStrokeWidth(20.0f);
        this.u.setColor(-65536);
        this.u.setPathEffect(new CornerPathEffect(20.0f));
        this.u.setStrokeCap(Paint.Cap.ROUND);
        this.u.setStrokeJoin(Paint.Join.ROUND);
        this.f13098a = y;
        if (this.o == IMGMode.CLIP) {
            f();
        }
    }

    public void a(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f13098a = bitmap;
            Bitmap bitmap2 = this.f13099b;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.f13099b = null;
            h();
            j();
        }
    }

    public IMGMode b() {
        return this.o;
    }

    public e.t.a.h.f.i.b.g.a c(float f2, float f3) {
        return new e.t.a.h.f.i.b.g.a(f2, f3, d(), c());
    }

    public void d(e.t.a.h.f.i.b.h.a aVar) {
        if (this.s == aVar) {
            this.s = null;
        } else {
            this.t.remove(aVar);
        }
    }

    public void e(e.t.a.h.f.i.b.h.a aVar) {
        if (this.s != aVar) {
            b(aVar);
        }
    }

    public final void f() {
        if (this.w == null) {
            this.w = new Paint(1);
            this.w.setColor(-872415232);
            this.w.setStyle(Paint.Style.FILL);
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        Bitmap bitmap = y;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    public void g(float f2, float f3) {
        if (this.k != null) {
            this.k = null;
        }
    }

    public final void h() {
        Bitmap bitmap;
        if (this.f13099b == null && (bitmap = this.f13098a) != null && this.o == IMGMode.MOSAIC) {
            int round = Math.round(bitmap.getWidth() / 64.0f);
            int round2 = Math.round(this.f13098a.getHeight() / 64.0f);
            int max = Math.max(round, 8);
            int max2 = Math.max(round2, 8);
            if (this.v == null) {
                this.v = new Paint(1);
                this.v.setFilterBitmap(false);
                this.v.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            }
            this.f13099b = Bitmap.createScaledBitmap(this.f13098a, max, max2, false);
        }
    }

    public boolean i() {
        return this.n.b();
    }

    public final void j() {
        Log.i("meme", "onImageChanged...mWindow.width=" + this.q.width() + " mWindow.height" + this.q.height());
        this.r = false;
        h(this.q.width(), this.q.height());
        if (this.o == IMGMode.CLIP) {
            this.n.a(this.f13101d, e());
        }
    }

    public final void k() {
        if (this.o == IMGMode.CLIP) {
            this.n.a(this.f13101d, e());
        }
    }

    public void l() {
    }

    public void m() {
    }

    public void n() {
        Bitmap bitmap = this.f13098a;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f13098a.recycle();
        }
    }

    public final void o() {
        if (!this.f13101d.isEmpty()) {
            float min = Math.min(this.q.width() / this.f13101d.width(), this.q.height() / this.f13101d.height());
            this.x.setScale(min, min, this.f13101d.centerX(), this.f13101d.centerY());
            this.x.postTranslate(this.q.centerX() - this.f13101d.centerX(), this.q.centerY() - this.f13101d.centerY());
            this.x.mapRect(this.f13100c);
            this.x.mapRect(this.f13101d);
        }
    }

    public final void b(float f2) {
        this.x.setRotate(f2, this.f13101d.centerX(), this.f13101d.centerY());
        for (e.t.a.h.f.i.b.h.a aVar : this.t) {
            this.x.mapRect(aVar.getFrame());
            aVar.setRotation(aVar.getRotation() + f2);
            aVar.setX(aVar.getFrame().centerX() - aVar.getPivotX());
            aVar.setY(aVar.getFrame().centerY() - aVar.getPivotY());
        }
    }

    public void c(e.t.a.h.f.i.b.h.a aVar) {
        a(aVar);
    }

    public void c(Canvas canvas) {
        if (!this.t.isEmpty()) {
            canvas.save();
            for (e.t.a.h.f.i.b.h.a aVar : this.t) {
                if (!aVar.isShowing()) {
                    float x = aVar.getX() + aVar.getPivotX();
                    float y2 = aVar.getY() + aVar.getPivotY();
                    canvas.save();
                    this.x.setTranslate(aVar.getX(), aVar.getY());
                    this.x.postScale(aVar.getScale(), aVar.getScale(), x, y2);
                    this.x.postRotate(aVar.getRotation(), x, y2);
                    canvas.concat(this.x);
                    aVar.a(canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public void e(float f2, float f3) {
        this.l = true;
        i();
        this.n.d(true);
    }

    public boolean g() {
        return this.p;
    }

    public final void d(float f2, float f3) {
        this.f13100c.set(0.0f, 0.0f, f2, f3);
        Log.i("meme", "onInitialHoming: mFrame ==> width=" + f2 + " height=" + f3);
        this.f13101d.set(this.f13100c);
        this.n.d(f2, f3);
        if (!this.f13101d.isEmpty()) {
            o();
            this.r = true;
            k();
        }
    }

    public void f(float f2, float f3) {
        this.l = false;
        a(this.s);
        if (this.o == IMGMode.CLIP) {
            this.k = this.n.a(f2, f3);
        }
    }

    public float e() {
        return this.f13105h;
    }

    public void a(IMGMode iMGMode) {
        if (this.o != iMGMode) {
            a(this.s);
            if (iMGMode == IMGMode.CLIP) {
                c(true);
            }
            this.o = iMGMode;
            IMGMode iMGMode2 = this.o;
            if (iMGMode2 == IMGMode.CLIP) {
                f();
                c();
                this.f13103f.set(this.f13101d);
                float d2 = 1.0f / d();
                Matrix matrix = this.x;
                RectF rectF = this.f13100c;
                matrix.setTranslate(-rectF.left, -rectF.top);
                this.x.postScale(d2, d2);
                this.x.mapRect(this.f13103f);
                this.n.a(this.f13101d, e());
                return;
            }
            if (iMGMode2 == IMGMode.MOSAIC) {
                h();
            }
            this.n.a(false);
        }
    }

    public e.t.a.h.f.i.b.g.a b(float f2, float f3) {
        e.t.a.h.f.i.b.g.a aVar = new e.t.a.h.f.i.b.g.a(f2, f3, d(), e());
        if (this.o == IMGMode.CLIP) {
            RectF rectF = new RectF(this.n.a());
            rectF.offset(f2, f3);
            if (this.n.e()) {
                RectF rectF2 = new RectF();
                this.x.setRotate(e(), this.f13101d.centerX(), this.f13101d.centerY());
                this.x.mapRect(rectF2, this.f13101d);
                aVar.a(e.t.a.h.f.i.b.i.a.b(rectF, rectF2));
            } else {
                RectF rectF3 = new RectF();
                if (this.n.d()) {
                    this.x.setRotate(e() - c(), this.f13101d.centerX(), this.f13101d.centerY());
                    this.x.mapRect(rectF3, this.n.b(f2, f3));
                    aVar.a(e.t.a.h.f.i.b.i.a.b(rectF, rectF3, this.f13101d.centerX(), this.f13101d.centerY()));
                } else {
                    this.x.setRotate(e(), this.f13101d.centerX(), this.f13101d.centerY());
                    this.x.mapRect(rectF3, this.f13100c);
                    aVar.a(e.t.a.h.f.i.b.i.a.a(rectF, rectF3, this.f13101d.centerX(), this.f13101d.centerY()));
                }
            }
        } else {
            RectF rectF4 = new RectF();
            this.x.setRotate(e(), this.f13101d.centerX(), this.f13101d.centerY());
            this.x.mapRect(rectF4, this.f13101d);
            RectF rectF5 = new RectF(this.q);
            rectF5.offset(f2, f3);
            aVar.a(e.t.a.h.f.i.b.i.a.a(rectF5, rectF4, this.f13106i));
            this.f13106i = false;
        }
        return aVar;
    }

    public float d() {
        return (this.f13100c.width() * 1.0f) / this.f13098a.getWidth();
    }

    public void h(float f2, float f3) {
        Log.i("meme", "onWindowChanged: width=" + f2 + " height=" + f3);
        if (f2 != 0.0f && f3 != 0.0f) {
            this.q.set(0.0f, 0.0f, f2, f3);
            if (!this.r) {
                d(f2, f3);
            } else {
                this.x.setTranslate(this.q.centerX() - this.f13101d.centerX(), this.q.centerY() - this.f13101d.centerY());
                this.x.mapRect(this.f13100c);
                this.x.mapRect(this.f13101d);
            }
            this.n.d(f2, f3);
        }
    }

    public void d(float f2) {
        b(f2, this.f13101d.centerX(), this.f13101d.centerY());
    }

    public float c() {
        return this.f13104g;
    }

    public void c(float f2) {
        this.f13104g = f2;
    }

    public final void c(boolean z) {
        if (z != this.p) {
            b(z ? -c() : e());
            this.p = z;
        }
    }

    public RectF a() {
        return this.f13101d;
    }

    public e.t.a.h.f.i.b.g.a a(float f2, float f3) {
        RectF b2 = this.n.b(f2, f3);
        this.x.setRotate(-c(), this.f13101d.centerX(), this.f13101d.centerY());
        this.x.mapRect(this.f13101d, b2);
        return new e.t.a.h.f.i.b.g.a(f2 + (this.f13101d.centerX() - b2.centerX()), f3 + (this.f13101d.centerY() - b2.centerY()), d(), c());
    }

    public final void b(e.t.a.h.f.i.b.h.a aVar) {
        if (aVar != null) {
            a(this.s);
            if (aVar.isShowing()) {
                this.s = aVar;
                this.t.remove(aVar);
                return;
            }
            aVar.show();
        }
    }

    public final void a(e.t.a.h.f.i.b.h.a aVar) {
        if (aVar != null) {
            if (!aVar.isShowing()) {
                if (!this.t.contains(aVar)) {
                    this.t.add(aVar);
                }
                if (this.s == aVar) {
                    this.s = null;
                    return;
                }
                return;
            }
            aVar.dismiss();
        }
    }

    public void b(Canvas canvas) {
        this.x.setRotate(c(), this.f13101d.centerX(), this.f13101d.centerY());
        this.x.mapRect(this.f13102e, this.n.c() ? this.f13100c : this.f13101d);
        canvas.clipRect(this.f13102e);
    }

    public void a(Canvas canvas) {
        if (this.o == IMGMode.CLIP && this.l) {
            this.m.reset();
            Path path = this.m;
            RectF rectF = this.f13100c;
            path.addRect(rectF.left - 2.0f, rectF.top - 2.0f, rectF.right + 2.0f, rectF.bottom + 2.0f, Path.Direction.CW);
            this.m.addRect(this.f13101d, Path.Direction.CCW);
            canvas.drawPath(this.m, this.w);
        }
    }

    public void b(float f2, float f3, float f4) {
        a(f2 / d(), f3, f4);
    }

    public void b(boolean z) {
        this.j = false;
    }

    public void a(Canvas canvas, float f2, float f3) {
        if (this.o == IMGMode.CLIP) {
            this.n.a(canvas);
        }
    }

    public void a(float f2, float f3, float f4) {
        if (f2 != 1.0f) {
            if (Math.max(this.f13101d.width(), this.f13101d.height()) >= 10000.0f || Math.min(this.f13101d.width(), this.f13101d.height()) <= 500.0f) {
                f2 += (1.0f - f2) / 2.0f;
            }
            this.x.setScale(f2, f2, f3, f4);
            this.x.mapRect(this.f13100c);
            this.x.mapRect(this.f13101d);
            this.f13100c.contains(this.f13101d);
            for (e.t.a.h.f.i.b.h.a aVar : this.t) {
                this.x.mapRect(aVar.getFrame());
                float x = aVar.getX() + aVar.getPivotX();
                float y2 = aVar.getY() + aVar.getPivotY();
                aVar.a(f2);
                aVar.setX((aVar.getX() + aVar.getFrame().centerX()) - x);
                aVar.setY((aVar.getY() + aVar.getFrame().centerY()) - y2);
            }
        }
    }

    public void a(float f2) {
        this.n.a(f2);
    }

    public boolean a(float f2, float f3, boolean z) {
        if (this.o == IMGMode.CLIP) {
            boolean z2 = !this.j;
            this.n.b(false);
            this.n.a(true);
            this.n.c(false);
            return z2;
        }
        if (this.p && !this.j) {
            c(false);
        }
        return false;
    }

    public void a(boolean z) {
        this.j = true;
        Log.d("IMGImage", "Homing cancel");
    }
}
