package p067e.p304t.p305a.p316h.p328f.p343i.p344b;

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
import com.slzhibo.library.p018ui.view.sticker.core.IMGMode;
import com.slzhibo.library.p018ui.view.sticker.core.clip.IMGClip;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p343i.p344b.p346f.IMGClipWindow;
import p067e.p304t.p305a.p316h.p328f.p343i.p344b.p347g.IMGHoming;
import p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGSticker;
import p067e.p304t.p305a.p316h.p328f.p343i.p344b.p349i.IMGUtils;

/* renamed from: e.t.a.h.f.i.b.a */
/* loaded from: classes2.dex */
public class IMGImage {

    /* renamed from: y */
    public static final Bitmap f18997y = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);

    /* renamed from: a */
    public Bitmap f18998a;

    /* renamed from: b */
    public Bitmap f18999b;

    /* renamed from: k */
    public IMGClip.Anchor f19008k;

    /* renamed from: p */
    public boolean f19013p;

    /* renamed from: q */
    public RectF f19014q;

    /* renamed from: r */
    public boolean f19015r;

    /* renamed from: s */
    public IMGSticker f19016s;

    /* renamed from: t */
    public List<IMGSticker> f19017t;

    /* renamed from: u */
    public Paint f19018u;

    /* renamed from: v */
    public Paint f19019v;

    /* renamed from: w */
    public Paint f19020w;

    /* renamed from: x */
    public Matrix f19021x;

    /* renamed from: c */
    public RectF f19000c = new RectF();

    /* renamed from: d */
    public RectF f19001d = new RectF();

    /* renamed from: e */
    public RectF f19002e = new RectF();

    /* renamed from: f */
    public RectF f19003f = new RectF();

    /* renamed from: g */
    public float f19004g = 0.0f;

    /* renamed from: h */
    public float f19005h = 0.0f;

    /* renamed from: i */
    public boolean f19006i = false;

    /* renamed from: j */
    public boolean f19007j = false;

    /* renamed from: l */
    public boolean f19009l = true;

    /* renamed from: m */
    public Path f19010m = new Path();

    /* renamed from: n */
    public IMGClipWindow f19011n = new IMGClipWindow();

    /* renamed from: o */
    public IMGMode f19012o = IMGMode.NONE;

    public IMGImage() {
        this.f19013p = this.f19012o == IMGMode.CLIP;
        this.f19014q = new RectF();
        this.f19015r = false;
        this.f19017t = new ArrayList();
        new ArrayList();
        new ArrayList();
        this.f19021x = new Matrix();
        this.f19010m.setFillType(Path.FillType.WINDING);
        this.f19018u = new Paint(1);
        this.f19018u.setStyle(Paint.Style.STROKE);
        this.f19018u.setStrokeWidth(20.0f);
        this.f19018u.setColor(-65536);
        this.f19018u.setPathEffect(new CornerPathEffect(20.0f));
        this.f19018u.setStrokeCap(Paint.Cap.ROUND);
        this.f19018u.setStrokeJoin(Paint.Join.ROUND);
        this.f18998a = f18997y;
        if (this.f19012o == IMGMode.CLIP) {
            m2905f();
        }
    }

    /* renamed from: a */
    public void m2931a(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f18998a = bitmap;
            Bitmap bitmap2 = this.f18999b;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.f18999b = null;
            m2901h();
            m2898j();
        }
    }

    /* renamed from: b */
    public IMGMode m2925b() {
        return this.f19012o;
    }

    /* renamed from: c */
    public IMGHoming m2916c(float f, float f2) {
        return new IMGHoming(f, f2, m2912d(), m2918c());
    }

    /* renamed from: d */
    public void m2909d(IMGSticker aVar) {
        if (this.f19016s == aVar) {
            this.f19016s = null;
        } else {
            this.f19017t.remove(aVar);
        }
    }

    /* renamed from: e */
    public void m2906e(IMGSticker aVar) {
        if (this.f19016s != aVar) {
            m2920b(aVar);
        }
    }

    /* renamed from: f */
    public final void m2905f() {
        if (this.f19020w == null) {
            this.f19020w = new Paint(1);
            this.f19020w.setColor(-872415232);
            this.f19020w.setStyle(Paint.Style.FILL);
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        Bitmap bitmap = f18997y;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    /* renamed from: g */
    public void m2902g(float f, float f2) {
        if (this.f19008k != null) {
            this.f19008k = null;
        }
    }

    /* renamed from: h */
    public final void m2901h() {
        Bitmap bitmap;
        if (this.f18999b == null && (bitmap = this.f18998a) != null && this.f19012o == IMGMode.MOSAIC) {
            int round = Math.round(bitmap.getWidth() / 64.0f);
            int round2 = Math.round(this.f18998a.getHeight() / 64.0f);
            int max = Math.max(round, 8);
            int max2 = Math.max(round2, 8);
            if (this.f19019v == null) {
                this.f19019v = new Paint(1);
                this.f19019v.setFilterBitmap(false);
                this.f19019v.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            }
            this.f18999b = Bitmap.createScaledBitmap(this.f18998a, max, max2, false);
        }
    }

    /* renamed from: i */
    public boolean m2899i() {
        return this.f19011n.m2878b();
    }

    /* renamed from: j */
    public final void m2898j() {
        Log.i("meme", "onImageChanged...mWindow.width=" + this.f19014q.width() + " mWindow.height" + this.f19014q.height());
        this.f19015r = false;
        m2900h(this.f19014q.width(), this.f19014q.height());
        if (this.f19012o == IMGMode.CLIP) {
            this.f19011n.m2880a(this.f19001d, m2908e());
        }
    }

    /* renamed from: k */
    public final void m2897k() {
        if (this.f19012o == IMGMode.CLIP) {
            this.f19011n.m2880a(this.f19001d, m2908e());
        }
    }

    /* renamed from: l */
    public void m2896l() {
    }

    /* renamed from: m */
    public void m2895m() {
    }

    /* renamed from: n */
    public void m2894n() {
        Bitmap bitmap = this.f18998a;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f18998a.recycle();
        }
    }

    /* renamed from: o */
    public final void m2893o() {
        if (!this.f19001d.isEmpty()) {
            float min = Math.min(this.f19014q.width() / this.f19001d.width(), this.f19014q.height() / this.f19001d.height());
            this.f19021x.setScale(min, min, this.f19001d.centerX(), this.f19001d.centerY());
            this.f19021x.postTranslate(this.f19014q.centerX() - this.f19001d.centerX(), this.f19014q.centerY() - this.f19001d.centerY());
            this.f19021x.mapRect(this.f19000c);
            this.f19021x.mapRect(this.f19001d);
        }
    }

    /* renamed from: b */
    public final void m2924b(float f) {
        this.f19021x.setRotate(f, this.f19001d.centerX(), this.f19001d.centerY());
        for (IMGSticker aVar : this.f19017t) {
            this.f19021x.mapRect(aVar.getFrame());
            aVar.setRotation(aVar.getRotation() + f);
            aVar.setX(aVar.getFrame().centerX() - aVar.getPivotX());
            aVar.setY(aVar.getFrame().centerY() - aVar.getPivotY());
        }
    }

    /* renamed from: c */
    public void m2914c(IMGSticker aVar) {
        m2927a(aVar);
    }

    /* renamed from: c */
    public void m2915c(Canvas canvas) {
        if (!this.f19017t.isEmpty()) {
            canvas.save();
            for (IMGSticker aVar : this.f19017t) {
                if (!aVar.isShowing()) {
                    float x = aVar.getX() + aVar.getPivotX();
                    float y = aVar.getY() + aVar.getPivotY();
                    canvas.save();
                    this.f19021x.setTranslate(aVar.getX(), aVar.getY());
                    this.f19021x.postScale(aVar.getScale(), aVar.getScale(), x, y);
                    this.f19021x.postRotate(aVar.getRotation(), x, y);
                    canvas.concat(this.f19021x);
                    aVar.mo2860a(canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    /* renamed from: e */
    public void m2907e(float f, float f2) {
        this.f19009l = true;
        m2899i();
        this.f19011n.m2870d(true);
    }

    /* renamed from: g */
    public boolean m2903g() {
        return this.f19013p;
    }

    /* renamed from: d */
    public final void m2910d(float f, float f2) {
        this.f19000c.set(0.0f, 0.0f, f, f2);
        Log.i("meme", "onInitialHoming: mFrame ==> width=" + f + " height=" + f2);
        this.f19001d.set(this.f19000c);
        this.f19011n.m2871d(f, f2);
        if (!this.f19001d.isEmpty()) {
            m2893o();
            this.f19015r = true;
            m2897k();
        }
    }

    /* renamed from: f */
    public void m2904f(float f, float f2) {
        this.f19009l = false;
        m2927a(this.f19016s);
        if (this.f19012o == IMGMode.CLIP) {
            this.f19008k = this.f19011n.m2882a(f, f2);
        }
    }

    /* renamed from: e */
    public float m2908e() {
        return this.f19005h;
    }

    /* renamed from: a */
    public void m2928a(IMGMode iMGMode) {
        if (this.f19012o != iMGMode) {
            m2927a(this.f19016s);
            if (iMGMode == IMGMode.CLIP) {
                m2913c(true);
            }
            this.f19012o = iMGMode;
            IMGMode iMGMode2 = this.f19012o;
            if (iMGMode2 == IMGMode.CLIP) {
                m2905f();
                m2918c();
                this.f19003f.set(this.f19001d);
                float d = 1.0f / m2912d();
                Matrix matrix = this.f19021x;
                RectF rectF = this.f19000c;
                matrix.setTranslate(-rectF.left, -rectF.top);
                this.f19021x.postScale(d, d);
                this.f19021x.mapRect(this.f19003f);
                this.f19011n.m2880a(this.f19001d, m2908e());
                return;
            }
            if (iMGMode2 == IMGMode.MOSAIC) {
                m2901h();
            }
            this.f19011n.m2879a(false);
        }
    }

    /* renamed from: b */
    public IMGHoming m2923b(float f, float f2) {
        IMGHoming aVar = new IMGHoming(f, f2, m2912d(), m2908e());
        if (this.f19012o == IMGMode.CLIP) {
            RectF rectF = new RectF(this.f19011n.m2884a());
            rectF.offset(f, f2);
            if (this.f19011n.m2869e()) {
                RectF rectF2 = new RectF();
                this.f19021x.setRotate(m2908e(), this.f19001d.centerX(), this.f19001d.centerY());
                this.f19021x.mapRect(rectF2, this.f19001d);
                aVar.m2867a(IMGUtils.m2851b(rectF, rectF2));
            } else {
                RectF rectF3 = new RectF();
                if (this.f19011n.m2872d()) {
                    this.f19021x.setRotate(m2908e() - m2918c(), this.f19001d.centerX(), this.f19001d.centerY());
                    this.f19021x.mapRect(rectF3, this.f19011n.m2877b(f, f2));
                    aVar.m2867a(IMGUtils.m2850b(rectF, rectF3, this.f19001d.centerX(), this.f19001d.centerY()));
                } else {
                    this.f19021x.setRotate(m2908e(), this.f19001d.centerX(), this.f19001d.centerY());
                    this.f19021x.mapRect(rectF3, this.f19000c);
                    aVar.m2867a(IMGUtils.m2854a(rectF, rectF3, this.f19001d.centerX(), this.f19001d.centerY()));
                }
            }
        } else {
            RectF rectF4 = new RectF();
            this.f19021x.setRotate(m2908e(), this.f19001d.centerX(), this.f19001d.centerY());
            this.f19021x.mapRect(rectF4, this.f19001d);
            RectF rectF5 = new RectF(this.f19014q);
            rectF5.offset(f, f2);
            aVar.m2867a(IMGUtils.m2852a(rectF5, rectF4, this.f19006i));
            this.f19006i = false;
        }
        return aVar;
    }

    /* renamed from: d */
    public float m2912d() {
        return (this.f19000c.width() * 1.0f) / this.f18998a.getWidth();
    }

    /* renamed from: h */
    public void m2900h(float f, float f2) {
        Log.i("meme", "onWindowChanged: width=" + f + " height=" + f2);
        if (f != 0.0f && f2 != 0.0f) {
            this.f19014q.set(0.0f, 0.0f, f, f2);
            if (!this.f19015r) {
                m2910d(f, f2);
            } else {
                this.f19021x.setTranslate(this.f19014q.centerX() - this.f19001d.centerX(), this.f19014q.centerY() - this.f19001d.centerY());
                this.f19021x.mapRect(this.f19000c);
                this.f19021x.mapRect(this.f19001d);
            }
            this.f19011n.m2871d(f, f2);
        }
    }

    /* renamed from: d */
    public void m2911d(float f) {
        m2922b(f, this.f19001d.centerX(), this.f19001d.centerY());
    }

    /* renamed from: c */
    public float m2918c() {
        return this.f19004g;
    }

    /* renamed from: c */
    public void m2917c(float f) {
        this.f19004g = f;
    }

    /* renamed from: c */
    public final void m2913c(boolean z) {
        if (z != this.f19013p) {
            m2924b(z ? -m2918c() : m2908e());
            this.f19013p = z;
        }
    }

    /* renamed from: a */
    public RectF m2936a() {
        return this.f19001d;
    }

    /* renamed from: a */
    public IMGHoming m2934a(float f, float f2) {
        RectF b = this.f19011n.m2877b(f, f2);
        this.f19021x.setRotate(-m2918c(), this.f19001d.centerX(), this.f19001d.centerY());
        this.f19021x.mapRect(this.f19001d, b);
        return new IMGHoming(f + (this.f19001d.centerX() - b.centerX()), f2 + (this.f19001d.centerY() - b.centerY()), m2912d(), m2918c());
    }

    /* renamed from: b */
    public final void m2920b(IMGSticker aVar) {
        if (aVar != null) {
            m2927a(this.f19016s);
            if (aVar.isShowing()) {
                this.f19016s = aVar;
                this.f19017t.remove(aVar);
                return;
            }
            aVar.show();
        }
    }

    /* renamed from: a */
    public final void m2927a(IMGSticker aVar) {
        if (aVar != null) {
            if (!aVar.isShowing()) {
                if (!this.f19017t.contains(aVar)) {
                    this.f19017t.add(aVar);
                }
                if (this.f19016s == aVar) {
                    this.f19016s = null;
                    return;
                }
                return;
            }
            aVar.dismiss();
        }
    }

    /* renamed from: b */
    public void m2921b(Canvas canvas) {
        this.f19021x.setRotate(m2918c(), this.f19001d.centerX(), this.f19001d.centerY());
        this.f19021x.mapRect(this.f19002e, this.f19011n.m2875c() ? this.f19000c : this.f19001d);
        canvas.clipRect(this.f19002e);
    }

    /* renamed from: a */
    public void m2930a(Canvas canvas) {
        if (this.f19012o == IMGMode.CLIP && this.f19009l) {
            this.f19010m.reset();
            Path path = this.f19010m;
            RectF rectF = this.f19000c;
            path.addRect(rectF.left - 2.0f, rectF.top - 2.0f, rectF.right + 2.0f, rectF.bottom + 2.0f, Path.Direction.CW);
            this.f19010m.addRect(this.f19001d, Path.Direction.CCW);
            canvas.drawPath(this.f19010m, this.f19020w);
        }
    }

    /* renamed from: b */
    public void m2922b(float f, float f2, float f3) {
        m2933a(f / m2912d(), f2, f3);
    }

    /* renamed from: b */
    public void m2919b(boolean z) {
        this.f19007j = false;
    }

    /* renamed from: a */
    public void m2929a(Canvas canvas, float f, float f2) {
        if (this.f19012o == IMGMode.CLIP) {
            this.f19011n.m2881a(canvas);
        }
    }

    /* renamed from: a */
    public void m2933a(float f, float f2, float f3) {
        if (f != 1.0f) {
            if (Math.max(this.f19001d.width(), this.f19001d.height()) >= 10000.0f || Math.min(this.f19001d.width(), this.f19001d.height()) <= 500.0f) {
                f += (1.0f - f) / 2.0f;
            }
            this.f19021x.setScale(f, f, f2, f3);
            this.f19021x.mapRect(this.f19000c);
            this.f19021x.mapRect(this.f19001d);
            this.f19000c.contains(this.f19001d);
            for (IMGSticker aVar : this.f19017t) {
                this.f19021x.mapRect(aVar.getFrame());
                float x = aVar.getX() + aVar.getPivotX();
                float y = aVar.getY() + aVar.getPivotY();
                aVar.mo2887a(f);
                aVar.setX((aVar.getX() + aVar.getFrame().centerX()) - x);
                aVar.setY((aVar.getY() + aVar.getFrame().centerY()) - y);
            }
        }
    }

    /* renamed from: a */
    public void m2935a(float f) {
        this.f19011n.m2883a(f);
    }

    /* renamed from: a */
    public boolean m2932a(float f, float f2, boolean z) {
        if (this.f19012o == IMGMode.CLIP) {
            boolean z2 = !this.f19007j;
            this.f19011n.m2876b(false);
            this.f19011n.m2879a(true);
            this.f19011n.m2873c(false);
            return z2;
        }
        if (this.f19013p && !this.f19007j) {
            m2913c(false);
        }
        return false;
    }

    /* renamed from: a */
    public void m2926a(boolean z) {
        this.f19007j = true;
        Log.d("IMGImage", "Homing cancel");
    }
}
