package p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p359h;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.media.SoundPool;
import android.os.Build;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.p018ui.view.widget.svga.entities.SVGAVideoShapeEntity;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TypeCastException;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.IClickAreaListener;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGADynamicEntity;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p359h.SGVADrawer;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p360i.SVGAAudioEntity;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p360i.SVGAPathEntity;
import p509g.p510f.Collections;
import p509g.p514i.p515a.AbstractC6238c;
import p509g.p514i.p515a.AbstractC6240e;
import p509g.p514i.p516b.Intrinsics;
import p509g.p521m.StringsJVM;

/* renamed from: e.t.a.h.f.k.b0.h.b */
/* loaded from: classes2.dex */
public final class SVGACanvasDrawer extends SGVADrawer {

    /* renamed from: f */
    public Boolean[] f19100f;

    /* renamed from: g */
    public Boolean[] f19101g;

    /* renamed from: i */
    public final SVGADynamicEntity f19103i;

    /* renamed from: c */
    public final C5798b f19097c = new C5798b();

    /* renamed from: d */
    public final HashMap<String, Bitmap> f19098d = new HashMap<>();

    /* renamed from: e */
    public final C5797a f19099e = new C5797a();

    /* renamed from: h */
    public final float[] f19102h = new float[16];

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGACanvasDrawer(SVGAVideoEntity sVGAVideoEntity, SVGADynamicEntity eVar) {
        super(sVGAVideoEntity);
        Intrinsics.m373b(sVGAVideoEntity, "videoItem");
        Intrinsics.m373b(eVar, "dynamicItem");
        this.f19103i = eVar;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p359h.SGVADrawer
    /* renamed from: a */
    public void mo2793a(Canvas canvas, int i, ImageView.ScaleType scaleType) {
        int i2;
        SGVADrawer.C5796a aVar;
        int i3;
        SGVADrawer.C5796a aVar2;
        Intrinsics.m373b(canvas, "canvas");
        Intrinsics.m373b(scaleType, "scaleType");
        super.mo2793a(canvas, i, scaleType);
        m2788b(i);
        this.f19099e.m2783a(canvas);
        List<SGVADrawer.C5796a> a = m2799a(i);
        if (a.size() > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object obj = null;
            this.f19100f = null;
            this.f19101g = null;
            boolean z = false;
            String b = a.get(0).m2796b();
            int i4 = 2;
            boolean a2 = b != null ? StringsJVM.m330a(b, ".matte", false, 2, null) : false;
            int i5 = -1;
            int i6 = 0;
            for (Object obj2 : a) {
                i6++;
                if (i6 >= 0) {
                    SGVADrawer.C5796a aVar3 = (SGVADrawer.C5796a) obj2;
                    String b2 = aVar3.m2796b();
                    if (b2 != null) {
                        if (!a2 || Build.VERSION.SDK_INT < 21) {
                            m2784b(aVar3, canvas, i);
                        } else if (StringsJVM.m330a(b2, ".matte", z, i4, obj)) {
                            linkedHashMap.put(b2, aVar3);
                        }
                        obj = null;
                        z = false;
                        i4 = 2;
                    }
                    if (!m2794a(i6, a)) {
                        aVar = aVar3;
                        i2 = i6;
                        i3 = -1;
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        aVar = aVar3;
                        i2 = i6;
                        i3 = -1;
                        i5 = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
                    } else {
                        aVar = aVar3;
                        i2 = i6;
                        i3 = -1;
                        canvas.save();
                    }
                    m2784b(aVar, canvas, i);
                    if (m2787b(i2, a) && (aVar2 = (SGVADrawer.C5796a) linkedHashMap.get(aVar.m2795c())) != null) {
                        Canvas a3 = this.f19097c.m2780a(canvas.getWidth(), canvas.getHeight());
                        if (a3 != null) {
                            m2784b(aVar2, a3, i);
                        }
                        canvas.drawBitmap(this.f19097c.m2777d(), 0.0f, 0.0f, this.f19097c.m2781a());
                        if (i5 != i3) {
                            canvas.restoreToCount(i5);
                        } else {
                            canvas.restore();
                        }
                    }
                    obj = null;
                    z = false;
                    i4 = 2;
                } else {
                    Collections.m411b();
                    throw null;
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m2787b(int i, List<SGVADrawer.C5796a> list) {
        Boolean bool;
        String c;
        if (this.f19101g == null) {
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i2 = 0; i2 < size; i2++) {
                boolArr[i2] = false;
            }
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 >= 0) {
                    SGVADrawer.C5796a aVar = (SGVADrawer.C5796a) obj;
                    String b = aVar.m2796b();
                    if ((b == null || !StringsJVM.m330a(b, ".matte", false, 2, null)) && (c = aVar.m2795c()) != null && c.length() > 0) {
                        if (i3 == list.size() - 1) {
                            boolArr[i3] = true;
                        } else {
                            SGVADrawer.C5796a aVar2 = list.get(i4);
                            if (aVar2 != null) {
                                if (aVar2.m2795c() == null || aVar2.m2795c().length() == 0) {
                                    boolArr[i3] = true;
                                } else if (!Intrinsics.m378a((Object) aVar2.m2795c(), (Object) aVar.m2795c())) {
                                    boolArr[i3] = true;
                                }
                            }
                        }
                    }
                    i3 = i4;
                } else {
                    Collections.m411b();
                    throw null;
                }
            }
            this.f19101g = boolArr;
        }
        Boolean[] boolArr2 = this.f19101g;
        if (boolArr2 == null || (bool = boolArr2[i]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* compiled from: SVGACanvasDrawer.kt */
    /* renamed from: e.t.a.h.f.k.b0.h.b$b */
    /* loaded from: classes2.dex */
    public static final class C5798b {

        /* renamed from: a */
        public final Paint f19107a = new Paint();

        /* renamed from: b */
        public final Path f19108b = new Path();

        /* renamed from: c */
        public final Path f19109c = new Path();

        /* renamed from: d */
        public final Matrix f19110d = new Matrix();

        /* renamed from: e */
        public final Matrix f19111e = new Matrix();

        /* renamed from: f */
        public final Paint f19112f = new Paint();

        /* renamed from: g */
        public Canvas f19113g;

        /* renamed from: h */
        public Bitmap f19114h;

        /* renamed from: a */
        public final Paint m2781a() {
            this.f19112f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            return this.f19112f;
        }

        /* renamed from: b */
        public final Matrix m2779b() {
            this.f19110d.reset();
            return this.f19110d;
        }

        /* renamed from: c */
        public final Matrix m2778c() {
            this.f19111e.reset();
            return this.f19111e;
        }

        /* renamed from: d */
        public final Bitmap m2777d() {
            Bitmap bitmap = this.f19114h;
            if (bitmap != null) {
                return bitmap;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
        }

        /* renamed from: e */
        public final Paint m2776e() {
            this.f19107a.reset();
            return this.f19107a;
        }

        /* renamed from: f */
        public final Path m2775f() {
            this.f19108b.reset();
            return this.f19108b;
        }

        /* renamed from: g */
        public final Path m2774g() {
            this.f19109c.reset();
            return this.f19109c;
        }

        /* renamed from: a */
        public final Canvas m2780a(int i, int i2) {
            if (this.f19113g == null) {
                this.f19114h = Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
            }
            Bitmap bitmap = this.f19114h;
            if (bitmap != null) {
                return new Canvas(bitmap);
            }
            return null;
        }
    }

    /* compiled from: SVGACanvasDrawer.kt */
    /* renamed from: e.t.a.h.f.k.b0.h.b$a */
    /* loaded from: classes2.dex */
    public static final class C5797a {

        /* renamed from: a */
        public int f19104a;

        /* renamed from: b */
        public int f19105b;

        /* renamed from: c */
        public final HashMap<SVGAVideoShapeEntity, Path> f19106c = new HashMap<>();

        /* renamed from: a */
        public final void m2783a(Canvas canvas) {
            Intrinsics.m373b(canvas, "canvas");
            if (!(this.f19104a == canvas.getWidth() && this.f19105b == canvas.getHeight())) {
                this.f19106c.clear();
            }
            this.f19104a = canvas.getWidth();
            this.f19105b = canvas.getHeight();
        }

        /* renamed from: a */
        public final Path m2782a(SVGAVideoShapeEntity sVGAVideoShapeEntity) {
            Intrinsics.m373b(sVGAVideoShapeEntity, "shape");
            if (!this.f19106c.containsKey(sVGAVideoShapeEntity)) {
                Path path = new Path();
                Path b = sVGAVideoShapeEntity.m13309b();
                if (b != null) {
                    path.set(b);
                }
                this.f19106c.put(sVGAVideoShapeEntity, path);
            }
            Path path2 = this.f19106c.get(sVGAVideoShapeEntity);
            if (path2 != null) {
                return path2;
            }
            Intrinsics.m379a();
            throw null;
        }
    }

    /* renamed from: b */
    public final void m2788b(int i) {
        SoundPool g;
        Integer c;
        for (SVGAAudioEntity aVar : m2798b().m13323c()) {
            if (!(aVar.m2768d() != i || (g = m2798b().m13315g()) == null || (c = aVar.m2769c()) == null)) {
                aVar.m2772a(Integer.valueOf(g.play(c.intValue(), 1.0f, 1.0f, 1, 0, 1.0f)));
            }
            if (aVar.m2773a() <= i) {
                Integer b = aVar.m2771b();
                if (b != null) {
                    int intValue = b.intValue();
                    SoundPool g2 = m2798b().m13315g();
                    if (g2 != null) {
                        g2.stop(intValue);
                    }
                }
                aVar.m2772a(null);
            }
        }
    }

    /* renamed from: b */
    public final Matrix m2786b(Matrix matrix) {
        Matrix b = this.f19097c.m2779b();
        b.postScale(m2800a().m2746b(), m2800a().m2745c());
        b.postTranslate(m2800a().m2744d(), m2800a().m2743e());
        b.preConcat(matrix);
        return b;
    }

    /* renamed from: a */
    public final boolean m2794a(int i, List<SGVADrawer.C5796a> list) {
        Boolean bool;
        String c;
        SGVADrawer.C5796a aVar;
        if (this.f19100f == null) {
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i2 = 0; i2 < size; i2++) {
                boolArr[i2] = false;
            }
            int i3 = 0;
            for (Object obj : list) {
                i3++;
                if (i3 >= 0) {
                    SGVADrawer.C5796a aVar2 = (SGVADrawer.C5796a) obj;
                    String b = aVar2.m2796b();
                    if ((b == null || !StringsJVM.m330a(b, ".matte", false, 2, null)) && (c = aVar2.m2795c()) != null && c.length() > 0 && (aVar = list.get(i3 - 1)) != null) {
                        if (aVar.m2795c() == null || aVar.m2795c().length() == 0) {
                            boolArr[i3] = true;
                        } else if (!Intrinsics.m378a((Object) aVar.m2795c(), (Object) aVar2.m2795c())) {
                            boolArr[i3] = true;
                        }
                    }
                } else {
                    Collections.m411b();
                    throw null;
                }
            }
            this.f19100f = boolArr;
        }
        Boolean[] boolArr2 = this.f19100f;
        if (boolArr2 == null || (bool = boolArr2[i]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: b */
    public final void m2784b(SGVADrawer.C5796a aVar, Canvas canvas, int i) {
        m2790a(aVar, canvas);
        m2785b(aVar, canvas);
        m2789a(aVar, canvas, i);
    }

    /* renamed from: b */
    public final void m2785b(SGVADrawer.C5796a aVar, Canvas canvas) {
        SVGAVideoShapeEntity.C3045a c;
        float[] c2;
        String d;
        String b;
        int a;
        Matrix b2 = m2786b(aVar.m2797a().m2755e());
        for (SVGAVideoShapeEntity sVGAVideoShapeEntity : aVar.m2797a().m2756d()) {
            sVGAVideoShapeEntity.m13312a();
            if (sVGAVideoShapeEntity.m13309b() != null) {
                Paint e = this.f19097c.m2776e();
                e.reset();
                e.setAntiAlias(m2798b().m13327b());
                double a2 = aVar.m2797a().m2760a();
                double d2 = 255;
                Double.isNaN(d2);
                e.setAlpha((int) (a2 * d2));
                Path f = this.f19097c.m2775f();
                f.reset();
                f.addPath(this.f19099e.m2782a(sVGAVideoShapeEntity));
                Matrix c3 = this.f19097c.m2778c();
                c3.reset();
                Matrix d3 = sVGAVideoShapeEntity.m13303d();
                if (d3 != null) {
                    c3.postConcat(d3);
                }
                c3.postConcat(b2);
                f.transform(c3);
                SVGAVideoShapeEntity.C3045a c4 = sVGAVideoShapeEntity.m13306c();
                if (!(c4 == null || (a = c4.m13299a()) == 0)) {
                    e.setStyle(Paint.Style.FILL);
                    e.setColor(a);
                    double a3 = aVar.m2797a().m2760a();
                    Double.isNaN(d2);
                    e.setAlpha(Math.min(255, Math.max(0, (int) (a3 * d2))));
                    if (aVar.m2797a().m2757c() != null) {
                        canvas.save();
                    }
                    SVGAPathEntity c5 = aVar.m2797a().m2757c();
                    if (c5 != null) {
                        Path g = this.f19097c.m2774g();
                        c5.m2767a(g);
                        g.transform(b2);
                        canvas.clipPath(g);
                    }
                    canvas.drawPath(f, e);
                    if (aVar.m2797a().m2757c() != null) {
                        canvas.restore();
                    }
                }
                SVGAVideoShapeEntity.C3045a c6 = sVGAVideoShapeEntity.m13306c();
                if (c6 != null) {
                    float f2 = 0;
                    if (c6.m13286g() > f2) {
                        e.setStyle(Paint.Style.STROKE);
                        SVGAVideoShapeEntity.C3045a c7 = sVGAVideoShapeEntity.m13306c();
                        if (c7 != null) {
                            e.setColor(c7.m13287f());
                            double a4 = aVar.m2797a().m2760a();
                            Double.isNaN(d2);
                            e.setAlpha(Math.min(255, Math.max(0, (int) (a4 * d2))));
                        }
                        float a5 = m2791a(b2);
                        SVGAVideoShapeEntity.C3045a c8 = sVGAVideoShapeEntity.m13306c();
                        if (c8 != null) {
                            e.setStrokeWidth(c8.m13286g() * a5);
                        }
                        SVGAVideoShapeEntity.C3045a c9 = sVGAVideoShapeEntity.m13306c();
                        if (!(c9 == null || (b = c9.m13294b()) == null)) {
                            if (StringsJVM.m329b(b, "butt", true)) {
                                e.setStrokeCap(Paint.Cap.BUTT);
                            } else if (StringsJVM.m329b(b, "round", true)) {
                                e.setStrokeCap(Paint.Cap.ROUND);
                            } else if (StringsJVM.m329b(b, "square", true)) {
                                e.setStrokeCap(Paint.Cap.SQUARE);
                            }
                        }
                        SVGAVideoShapeEntity.C3045a c10 = sVGAVideoShapeEntity.m13306c();
                        if (!(c10 == null || (d = c10.m13289d()) == null)) {
                            if (StringsJVM.m329b(d, "miter", true)) {
                                e.setStrokeJoin(Paint.Join.MITER);
                            } else if (StringsJVM.m329b(d, "round", true)) {
                                e.setStrokeJoin(Paint.Join.ROUND);
                            } else if (StringsJVM.m329b(d, "bevel", true)) {
                                e.setStrokeJoin(Paint.Join.BEVEL);
                            }
                        }
                        if (sVGAVideoShapeEntity.m13306c() != null) {
                            e.setStrokeMiter(c.m13288e() * a5);
                        }
                        SVGAVideoShapeEntity.C3045a c11 = sVGAVideoShapeEntity.m13306c();
                        if (c11 != null && (c2 = c11.m13291c()) != null && c2.length == 3 && (c2[0] > f2 || c2[1] > f2)) {
                            float[] fArr = new float[2];
                            float f3 = 1.0f;
                            if (c2[0] >= 1.0f) {
                                f3 = c2[0];
                            }
                            fArr[0] = f3 * a5;
                            float f4 = 0.1f;
                            if (c2[1] >= 0.1f) {
                                f4 = c2[1];
                            }
                            fArr[1] = f4 * a5;
                            e.setPathEffect(new DashPathEffect(fArr, c2[2] * a5));
                        }
                        if (aVar.m2797a().m2757c() != null) {
                            canvas.save();
                        }
                        SVGAPathEntity c12 = aVar.m2797a().m2757c();
                        if (c12 != null) {
                            Path g2 = this.f19097c.m2774g();
                            c12.m2767a(g2);
                            g2.transform(b2);
                            canvas.clipPath(g2);
                        }
                        canvas.drawPath(f, e);
                        if (aVar.m2797a().m2757c() != null) {
                            canvas.restore();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final void m2790a(SGVADrawer.C5796a aVar, Canvas canvas) {
        String b = aVar.m2796b();
        if (b != null && !Intrinsics.m378a((Object) this.f19103i.m2816d().get(b), (Object) true)) {
            String a = StringsJVM.m332a(b, ".matte", "", false, 4, (Object) null);
            Bitmap bitmap = this.f19103i.m2814f().get(a);
            if (bitmap == null) {
                bitmap = m2798b().m13316f().get(a);
            }
            if (bitmap != null) {
                Matrix b2 = m2786b(aVar.m2797a().m2755e());
                Paint e = this.f19097c.m2776e();
                e.setAntiAlias(m2798b().m13327b());
                e.setFilterBitmap(m2798b().m13327b());
                double a2 = aVar.m2797a().m2760a();
                double d = 255;
                Double.isNaN(d);
                e.setAlpha((int) (a2 * d));
                if (aVar.m2797a().m2757c() != null) {
                    SVGAPathEntity c = aVar.m2797a().m2757c();
                    if (c != null) {
                        canvas.save();
                        Path f = this.f19097c.m2775f();
                        c.m2767a(f);
                        f.transform(b2);
                        canvas.clipPath(f);
                        double b3 = aVar.m2797a().m2758b().m2749b();
                        double width = bitmap.getWidth();
                        Double.isNaN(width);
                        double b4 = aVar.m2797a().m2758b().m2749b();
                        double width2 = bitmap.getWidth();
                        Double.isNaN(width2);
                        b2.preScale((float) (b3 / width), (float) (b4 / width2));
                        if (!bitmap.isRecycled()) {
                            canvas.drawBitmap(bitmap, b2, e);
                        }
                        canvas.restore();
                    } else {
                        return;
                    }
                } else {
                    double b5 = aVar.m2797a().m2758b().m2749b();
                    double width3 = bitmap.getWidth();
                    Double.isNaN(width3);
                    double b6 = aVar.m2797a().m2758b().m2749b();
                    double width4 = bitmap.getWidth();
                    Double.isNaN(width4);
                    b2.preScale((float) (b5 / width3), (float) (b6 / width4));
                    if (!bitmap.isRecycled()) {
                        canvas.drawBitmap(bitmap, b2, e);
                    }
                }
                IClickAreaListener aVar2 = this.f19103i.m2815e().get(b);
                if (aVar2 != null) {
                    float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                    b2.getValues(fArr);
                    aVar2.m2834a(b, (int) fArr[2], (int) fArr[5], (int) ((bitmap.getWidth() * fArr[0]) + fArr[2]), (int) ((bitmap.getHeight() * fArr[4]) + fArr[5]));
                }
                m2792a(canvas, bitmap, aVar, b2);
            }
        }
    }

    /* renamed from: a */
    public final void m2792a(Canvas canvas, Bitmap bitmap, SGVADrawer.C5796a aVar, Matrix matrix) {
        Bitmap bitmap2;
        int i;
        StaticLayout build;
        TextPaint textPaint;
        if (this.f19103i.m2809k()) {
            this.f19098d.clear();
            this.f19103i.m2819a(false);
        }
        String b = aVar.m2796b();
        if (b != null) {
            String str = this.f19103i.m2812h().get(b);
            if (str == null || (textPaint = this.f19103i.m2811i().get(b)) == null) {
                bitmap2 = null;
            } else {
                bitmap2 = this.f19098d.get(b);
                if (bitmap2 == null) {
                    bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                    Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    if (bitmap2 != null) {
                        Canvas canvas2 = new Canvas(bitmap2);
                        Intrinsics.m377a((Object) textPaint, "drawingTextPaint");
                        textPaint.setAntiAlias(true);
                        textPaint.setStyle(Paint.Style.FILL);
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                        float f = 2;
                        canvas2.drawText(str, rect.centerX(), (rect.centerY() - (fontMetrics.top / f)) - (fontMetrics.bottom / f), textPaint);
                        HashMap<String, Bitmap> hashMap = this.f19098d;
                        if (bitmap2 != null) {
                            hashMap.put(b, bitmap2);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                        }
                    } else {
                        Intrinsics.m379a();
                        throw null;
                    }
                }
            }
            BoringLayout boringLayout = this.f19103i.m2822a().get(b);
            if (boringLayout != null && (bitmap2 = this.f19098d.get(b)) == null) {
                Intrinsics.m377a((Object) boringLayout, "it");
                TextPaint paint = boringLayout.getPaint();
                Intrinsics.m377a((Object) paint, "it.paint");
                paint.setAntiAlias(true);
                bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                if (bitmap2 != null) {
                    Canvas canvas3 = new Canvas(bitmap2);
                    canvas3.translate(0.0f, (bitmap.getHeight() - boringLayout.getHeight()) / 2);
                    boringLayout.draw(canvas3);
                    HashMap<String, Bitmap> hashMap2 = this.f19098d;
                    if (bitmap2 != null) {
                        hashMap2.put(b, bitmap2);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                    }
                } else {
                    Intrinsics.m379a();
                    throw null;
                }
            }
            StaticLayout staticLayout = this.f19103i.m2813g().get(b);
            if (staticLayout != null && (bitmap2 = this.f19098d.get(b)) == null) {
                Intrinsics.m377a((Object) staticLayout, "it");
                TextPaint paint2 = staticLayout.getPaint();
                Intrinsics.m377a((Object) paint2, "it.paint");
                paint2.setAntiAlias(true);
                if (Build.VERSION.SDK_INT >= 23) {
                    try {
                        Field declaredField = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");
                        Intrinsics.m377a((Object) declaredField, "field");
                        declaredField.setAccessible(true);
                        i = declaredField.getInt(staticLayout);
                    } catch (Exception unused) {
                        i = Integer.MAX_VALUE;
                    }
                    build = StaticLayout.Builder.obtain(staticLayout.getText(), 0, staticLayout.getText().length(), staticLayout.getPaint(), bitmap.getWidth()).setAlignment(staticLayout.getAlignment()).setMaxLines(i).setEllipsize(TextUtils.TruncateAt.END).build();
                } else {
                    build = new StaticLayout(staticLayout.getText(), 0, staticLayout.getText().length(), staticLayout.getPaint(), bitmap.getWidth(), staticLayout.getAlignment(), staticLayout.getSpacingMultiplier(), staticLayout.getSpacingAdd(), false);
                }
                Intrinsics.m377a((Object) build, "if (Build.VERSION.SDK_IN… false)\n                }");
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                if (createBitmap != null) {
                    Canvas canvas4 = new Canvas(createBitmap);
                    canvas4.translate(0.0f, (bitmap.getHeight() - build.getHeight()) / 2);
                    build.draw(canvas4);
                    HashMap<String, Bitmap> hashMap3 = this.f19098d;
                    if (createBitmap != null) {
                        hashMap3.put(b, createBitmap);
                        bitmap2 = createBitmap;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                    }
                } else {
                    Intrinsics.m379a();
                    throw null;
                }
            }
            if (bitmap2 != null) {
                Paint e = this.f19097c.m2776e();
                e.setAntiAlias(m2798b().m13327b());
                double a = aVar.m2797a().m2760a();
                double d = 255;
                Double.isNaN(d);
                e.setAlpha((int) (a * d));
                if (aVar.m2797a().m2757c() != null) {
                    SVGAPathEntity c = aVar.m2797a().m2757c();
                    if (c != null) {
                        canvas.save();
                        canvas.concat(matrix);
                        canvas.clipRect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                        e.setShader(new BitmapShader(bitmap2, tileMode, tileMode));
                        Path f2 = this.f19097c.m2775f();
                        c.m2767a(f2);
                        canvas.drawPath(f2, e);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                e.setFilterBitmap(m2798b().m13327b());
                canvas.drawBitmap(bitmap2, matrix, e);
            }
        }
    }

    /* renamed from: a */
    public final float m2791a(Matrix matrix) {
        matrix.getValues(this.f19102h);
        float[] fArr = this.f19102h;
        if (fArr[0] == 0.0f) {
            return 0.0f;
        }
        double d = fArr[0];
        double d2 = fArr[3];
        double d3 = fArr[1];
        double d4 = fArr[4];
        Double.isNaN(d);
        Double.isNaN(d4);
        Double.isNaN(d2);
        Double.isNaN(d3);
        if (d * d4 == d2 * d3) {
            return 0.0f;
        }
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d2);
        Double.isNaN(d2);
        double sqrt = Math.sqrt((d * d) + (d2 * d2));
        Double.isNaN(d);
        double d5 = d / sqrt;
        Double.isNaN(d2);
        double d6 = d2 / sqrt;
        Double.isNaN(d3);
        Double.isNaN(d4);
        double d7 = (d5 * d3) + (d6 * d4);
        Double.isNaN(d3);
        double d8 = d3 - (d5 * d7);
        Double.isNaN(d4);
        double d9 = d4 - (d7 * d6);
        double sqrt2 = Math.sqrt((d8 * d8) + (d9 * d9));
        if (d5 * (d9 / sqrt2) < d6 * (d8 / sqrt2)) {
            sqrt = -sqrt;
        }
        return Math.abs(m2800a().m2748a() ? (float) sqrt : (float) sqrt2);
    }

    /* renamed from: a */
    public final void m2789a(SGVADrawer.C5796a aVar, Canvas canvas, int i) {
        String b = aVar.m2796b();
        if (b != null) {
            AbstractC6238c<Canvas, Integer, Boolean> cVar = this.f19103i.m2818b().get(b);
            if (cVar != null) {
                Matrix b2 = m2786b(aVar.m2797a().m2755e());
                canvas.save();
                canvas.concat(b2);
                cVar.invoke(canvas, Integer.valueOf(i));
                canvas.restore();
            }
            AbstractC6240e<Canvas, Integer, Integer, Integer, Boolean> eVar = this.f19103i.m2817c().get(b);
            if (eVar != null) {
                Matrix b3 = m2786b(aVar.m2797a().m2755e());
                canvas.save();
                canvas.concat(b3);
                eVar.m382a(canvas, Integer.valueOf(i), Integer.valueOf((int) aVar.m2797a().m2758b().m2749b()), Integer.valueOf((int) aVar.m2797a().m2758b().m2750a()));
                canvas.restore();
            }
        }
    }
}
