package e.t.a.h.f.k.b0.h;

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
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity;
import e.t.a.h.f.k.b0.e;
import e.t.a.h.f.k.b0.h.a;
import g.f.i;
import g.i.a.c;
import g.i.b.d;
import g.m.k;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TypeCastException;

/* compiled from: SVGACanvasDrawer.kt */
/* loaded from: classes2.dex */
public final class b extends e.t.a.h.f.k.b0.h.a {

    /* renamed from: f  reason: collision with root package name */
    public Boolean[] f13175f;

    /* renamed from: g  reason: collision with root package name */
    public Boolean[] f13176g;

    /* renamed from: i  reason: collision with root package name */
    public final e f13178i;

    /* renamed from: c  reason: collision with root package name */
    public final C0137b f13172c = new C0137b();

    /* renamed from: d  reason: collision with root package name */
    public final HashMap<String, Bitmap> f13173d = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    public final a f13174e = new a();

    /* renamed from: h  reason: collision with root package name */
    public final float[] f13177h = new float[16];

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(SVGAVideoEntity sVGAVideoEntity, e eVar) {
        super(sVGAVideoEntity);
        d.b(sVGAVideoEntity, "videoItem");
        d.b(eVar, "dynamicItem");
        this.f13178i = eVar;
    }

    @Override // e.t.a.h.f.k.b0.h.a
    public void a(Canvas canvas, int i2, ImageView.ScaleType scaleType) {
        int i3;
        a.C0136a aVar;
        int i4;
        a.C0136a aVar2;
        d.b(canvas, "canvas");
        d.b(scaleType, "scaleType");
        super.a(canvas, i2, scaleType);
        b(i2);
        this.f13174e.a(canvas);
        List<a.C0136a> a2 = a(i2);
        if (a2.size() > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object obj = null;
            this.f13175f = null;
            this.f13176g = null;
            boolean z = false;
            String b2 = a2.get(0).b();
            int i5 = 2;
            boolean a3 = b2 != null ? k.a(b2, ".matte", false, 2, null) : false;
            int i6 = -1;
            int i7 = 0;
            for (Object obj2 : a2) {
                i7++;
                if (i7 >= 0) {
                    a.C0136a aVar3 = (a.C0136a) obj2;
                    String b3 = aVar3.b();
                    if (b3 != null) {
                        if (!a3 || Build.VERSION.SDK_INT < 21) {
                            b(aVar3, canvas, i2);
                        } else if (k.a(b3, ".matte", z, i5, obj)) {
                            linkedHashMap.put(b3, aVar3);
                        }
                        obj = null;
                        z = false;
                        i5 = 2;
                    }
                    if (!a(i7, a2)) {
                        aVar = aVar3;
                        i3 = i7;
                        i4 = -1;
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        aVar = aVar3;
                        i3 = i7;
                        i4 = -1;
                        i6 = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
                    } else {
                        aVar = aVar3;
                        i3 = i7;
                        i4 = -1;
                        canvas.save();
                    }
                    b(aVar, canvas, i2);
                    if (b(i3, a2) && (aVar2 = (a.C0136a) linkedHashMap.get(aVar.c())) != null) {
                        Canvas a4 = this.f13172c.a(canvas.getWidth(), canvas.getHeight());
                        if (a4 != null) {
                            b(aVar2, a4, i2);
                        }
                        canvas.drawBitmap(this.f13172c.d(), 0.0f, 0.0f, this.f13172c.a());
                        if (i6 != i4) {
                            canvas.restoreToCount(i6);
                        } else {
                            canvas.restore();
                        }
                    }
                    obj = null;
                    z = false;
                    i5 = 2;
                } else {
                    i.b();
                    throw null;
                }
            }
        }
    }

    public final boolean b(int i2, List<a.C0136a> list) {
        Boolean bool;
        String c2;
        if (this.f13176g == null) {
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i3 = 0; i3 < size; i3++) {
                boolArr[i3] = false;
            }
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 >= 0) {
                    a.C0136a aVar = (a.C0136a) obj;
                    String b2 = aVar.b();
                    if ((b2 == null || !k.a(b2, ".matte", false, 2, null)) && (c2 = aVar.c()) != null && c2.length() > 0) {
                        if (i4 == list.size() - 1) {
                            boolArr[i4] = true;
                        } else {
                            a.C0136a aVar2 = list.get(i5);
                            if (aVar2 != null) {
                                if (aVar2.c() == null || aVar2.c().length() == 0) {
                                    boolArr[i4] = true;
                                } else if (!d.a((Object) aVar2.c(), (Object) aVar.c())) {
                                    boolArr[i4] = true;
                                }
                            }
                        }
                    }
                    i4 = i5;
                } else {
                    i.b();
                    throw null;
                }
            }
            this.f13176g = boolArr;
        }
        Boolean[] boolArr2 = this.f13176g;
        if (boolArr2 == null || (bool = boolArr2[i2]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* compiled from: SVGACanvasDrawer.kt */
    /* renamed from: e.t.a.h.f.k.b0.h.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0137b {

        /* renamed from: a  reason: collision with root package name */
        public final Paint f13182a = new Paint();

        /* renamed from: b  reason: collision with root package name */
        public final Path f13183b = new Path();

        /* renamed from: c  reason: collision with root package name */
        public final Path f13184c = new Path();

        /* renamed from: d  reason: collision with root package name */
        public final Matrix f13185d = new Matrix();

        /* renamed from: e  reason: collision with root package name */
        public final Matrix f13186e = new Matrix();

        /* renamed from: f  reason: collision with root package name */
        public final Paint f13187f = new Paint();

        /* renamed from: g  reason: collision with root package name */
        public Canvas f13188g;

        /* renamed from: h  reason: collision with root package name */
        public Bitmap f13189h;

        public final Paint a() {
            this.f13187f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            return this.f13187f;
        }

        public final Matrix b() {
            this.f13185d.reset();
            return this.f13185d;
        }

        public final Matrix c() {
            this.f13186e.reset();
            return this.f13186e;
        }

        public final Bitmap d() {
            Bitmap bitmap = this.f13189h;
            if (bitmap != null) {
                return bitmap;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
        }

        public final Paint e() {
            this.f13182a.reset();
            return this.f13182a;
        }

        public final Path f() {
            this.f13183b.reset();
            return this.f13183b;
        }

        public final Path g() {
            this.f13184c.reset();
            return this.f13184c;
        }

        public final Canvas a(int i2, int i3) {
            if (this.f13188g == null) {
                this.f13189h = Bitmap.createBitmap(i2, i3, Bitmap.Config.ALPHA_8);
            }
            Bitmap bitmap = this.f13189h;
            if (bitmap != null) {
                return new Canvas(bitmap);
            }
            return null;
        }
    }

    /* compiled from: SVGACanvasDrawer.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f13179a;

        /* renamed from: b  reason: collision with root package name */
        public int f13180b;

        /* renamed from: c  reason: collision with root package name */
        public final HashMap<SVGAVideoShapeEntity, Path> f13181c = new HashMap<>();

        public final void a(Canvas canvas) {
            d.b(canvas, "canvas");
            if (!(this.f13179a == canvas.getWidth() && this.f13180b == canvas.getHeight())) {
                this.f13181c.clear();
            }
            this.f13179a = canvas.getWidth();
            this.f13180b = canvas.getHeight();
        }

        public final Path a(SVGAVideoShapeEntity sVGAVideoShapeEntity) {
            d.b(sVGAVideoShapeEntity, "shape");
            if (!this.f13181c.containsKey(sVGAVideoShapeEntity)) {
                Path path = new Path();
                Path b2 = sVGAVideoShapeEntity.b();
                if (b2 != null) {
                    path.set(b2);
                }
                this.f13181c.put(sVGAVideoShapeEntity, path);
            }
            Path path2 = this.f13181c.get(sVGAVideoShapeEntity);
            if (path2 != null) {
                return path2;
            }
            d.a();
            throw null;
        }
    }

    public final void b(int i2) {
        SoundPool g2;
        Integer c2;
        for (e.t.a.h.f.k.b0.i.a aVar : b().c()) {
            if (!(aVar.d() != i2 || (g2 = b().g()) == null || (c2 = aVar.c()) == null)) {
                aVar.a(Integer.valueOf(g2.play(c2.intValue(), 1.0f, 1.0f, 1, 0, 1.0f)));
            }
            if (aVar.a() <= i2) {
                Integer b2 = aVar.b();
                if (b2 != null) {
                    int intValue = b2.intValue();
                    SoundPool g3 = b().g();
                    if (g3 != null) {
                        g3.stop(intValue);
                    }
                }
                aVar.a(null);
            }
        }
    }

    public final Matrix b(Matrix matrix) {
        Matrix b2 = this.f13172c.b();
        b2.postScale(a().b(), a().c());
        b2.postTranslate(a().d(), a().e());
        b2.preConcat(matrix);
        return b2;
    }

    public final boolean a(int i2, List<a.C0136a> list) {
        Boolean bool;
        String c2;
        a.C0136a aVar;
        if (this.f13175f == null) {
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i3 = 0; i3 < size; i3++) {
                boolArr[i3] = false;
            }
            int i4 = 0;
            for (Object obj : list) {
                i4++;
                if (i4 >= 0) {
                    a.C0136a aVar2 = (a.C0136a) obj;
                    String b2 = aVar2.b();
                    if ((b2 == null || !k.a(b2, ".matte", false, 2, null)) && (c2 = aVar2.c()) != null && c2.length() > 0 && (aVar = list.get(i4 - 1)) != null) {
                        if (aVar.c() == null || aVar.c().length() == 0) {
                            boolArr[i4] = true;
                        } else if (!d.a((Object) aVar.c(), (Object) aVar2.c())) {
                            boolArr[i4] = true;
                        }
                    }
                } else {
                    i.b();
                    throw null;
                }
            }
            this.f13175f = boolArr;
        }
        Boolean[] boolArr2 = this.f13175f;
        if (boolArr2 == null || (bool = boolArr2[i2]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void b(a.C0136a aVar, Canvas canvas, int i2) {
        a(aVar, canvas);
        b(aVar, canvas);
        a(aVar, canvas, i2);
    }

    public final void b(a.C0136a aVar, Canvas canvas) {
        SVGAVideoShapeEntity.a c2;
        float[] c3;
        String d2;
        String b2;
        int a2;
        Matrix b3 = b(aVar.a().e());
        for (SVGAVideoShapeEntity sVGAVideoShapeEntity : aVar.a().d()) {
            sVGAVideoShapeEntity.a();
            if (sVGAVideoShapeEntity.b() != null) {
                Paint e2 = this.f13172c.e();
                e2.reset();
                e2.setAntiAlias(b().b());
                double a3 = aVar.a().a();
                double d3 = 255;
                Double.isNaN(d3);
                e2.setAlpha((int) (a3 * d3));
                Path f2 = this.f13172c.f();
                f2.reset();
                f2.addPath(this.f13174e.a(sVGAVideoShapeEntity));
                Matrix c4 = this.f13172c.c();
                c4.reset();
                Matrix d4 = sVGAVideoShapeEntity.d();
                if (d4 != null) {
                    c4.postConcat(d4);
                }
                c4.postConcat(b3);
                f2.transform(c4);
                SVGAVideoShapeEntity.a c5 = sVGAVideoShapeEntity.c();
                if (!(c5 == null || (a2 = c5.a()) == 0)) {
                    e2.setStyle(Paint.Style.FILL);
                    e2.setColor(a2);
                    double a4 = aVar.a().a();
                    Double.isNaN(d3);
                    e2.setAlpha(Math.min(255, Math.max(0, (int) (a4 * d3))));
                    if (aVar.a().c() != null) {
                        canvas.save();
                    }
                    e.t.a.h.f.k.b0.i.b c6 = aVar.a().c();
                    if (c6 != null) {
                        Path g2 = this.f13172c.g();
                        c6.a(g2);
                        g2.transform(b3);
                        canvas.clipPath(g2);
                    }
                    canvas.drawPath(f2, e2);
                    if (aVar.a().c() != null) {
                        canvas.restore();
                    }
                }
                SVGAVideoShapeEntity.a c7 = sVGAVideoShapeEntity.c();
                if (c7 != null) {
                    float f3 = 0;
                    if (c7.g() > f3) {
                        e2.setStyle(Paint.Style.STROKE);
                        SVGAVideoShapeEntity.a c8 = sVGAVideoShapeEntity.c();
                        if (c8 != null) {
                            e2.setColor(c8.f());
                            double a5 = aVar.a().a();
                            Double.isNaN(d3);
                            e2.setAlpha(Math.min(255, Math.max(0, (int) (a5 * d3))));
                        }
                        float a6 = a(b3);
                        SVGAVideoShapeEntity.a c9 = sVGAVideoShapeEntity.c();
                        if (c9 != null) {
                            e2.setStrokeWidth(c9.g() * a6);
                        }
                        SVGAVideoShapeEntity.a c10 = sVGAVideoShapeEntity.c();
                        if (!(c10 == null || (b2 = c10.b()) == null)) {
                            if (k.b(b2, "butt", true)) {
                                e2.setStrokeCap(Paint.Cap.BUTT);
                            } else if (k.b(b2, "round", true)) {
                                e2.setStrokeCap(Paint.Cap.ROUND);
                            } else if (k.b(b2, "square", true)) {
                                e2.setStrokeCap(Paint.Cap.SQUARE);
                            }
                        }
                        SVGAVideoShapeEntity.a c11 = sVGAVideoShapeEntity.c();
                        if (!(c11 == null || (d2 = c11.d()) == null)) {
                            if (k.b(d2, "miter", true)) {
                                e2.setStrokeJoin(Paint.Join.MITER);
                            } else if (k.b(d2, "round", true)) {
                                e2.setStrokeJoin(Paint.Join.ROUND);
                            } else if (k.b(d2, "bevel", true)) {
                                e2.setStrokeJoin(Paint.Join.BEVEL);
                            }
                        }
                        if (sVGAVideoShapeEntity.c() != null) {
                            e2.setStrokeMiter(c2.e() * a6);
                        }
                        SVGAVideoShapeEntity.a c12 = sVGAVideoShapeEntity.c();
                        if (c12 != null && (c3 = c12.c()) != null && c3.length == 3 && (c3[0] > f3 || c3[1] > f3)) {
                            float[] fArr = new float[2];
                            float f4 = 1.0f;
                            if (c3[0] >= 1.0f) {
                                f4 = c3[0];
                            }
                            fArr[0] = f4 * a6;
                            float f5 = 0.1f;
                            if (c3[1] >= 0.1f) {
                                f5 = c3[1];
                            }
                            fArr[1] = f5 * a6;
                            e2.setPathEffect(new DashPathEffect(fArr, c3[2] * a6));
                        }
                        if (aVar.a().c() != null) {
                            canvas.save();
                        }
                        e.t.a.h.f.k.b0.i.b c13 = aVar.a().c();
                        if (c13 != null) {
                            Path g3 = this.f13172c.g();
                            c13.a(g3);
                            g3.transform(b3);
                            canvas.clipPath(g3);
                        }
                        canvas.drawPath(f2, e2);
                        if (aVar.a().c() != null) {
                            canvas.restore();
                        }
                    }
                }
            }
        }
    }

    public final void a(a.C0136a aVar, Canvas canvas) {
        String b2 = aVar.b();
        if (b2 != null && !d.a((Object) this.f13178i.d().get(b2), (Object) true)) {
            String a2 = k.a(b2, ".matte", "", false, 4, (Object) null);
            Bitmap bitmap = this.f13178i.f().get(a2);
            if (bitmap == null) {
                bitmap = b().f().get(a2);
            }
            if (bitmap != null) {
                Matrix b3 = b(aVar.a().e());
                Paint e2 = this.f13172c.e();
                e2.setAntiAlias(b().b());
                e2.setFilterBitmap(b().b());
                double a3 = aVar.a().a();
                double d2 = 255;
                Double.isNaN(d2);
                e2.setAlpha((int) (a3 * d2));
                if (aVar.a().c() != null) {
                    e.t.a.h.f.k.b0.i.b c2 = aVar.a().c();
                    if (c2 != null) {
                        canvas.save();
                        Path f2 = this.f13172c.f();
                        c2.a(f2);
                        f2.transform(b3);
                        canvas.clipPath(f2);
                        double b4 = aVar.a().b().b();
                        double width = bitmap.getWidth();
                        Double.isNaN(width);
                        double b5 = aVar.a().b().b();
                        double width2 = bitmap.getWidth();
                        Double.isNaN(width2);
                        b3.preScale((float) (b4 / width), (float) (b5 / width2));
                        if (!bitmap.isRecycled()) {
                            canvas.drawBitmap(bitmap, b3, e2);
                        }
                        canvas.restore();
                    } else {
                        return;
                    }
                } else {
                    double b6 = aVar.a().b().b();
                    double width3 = bitmap.getWidth();
                    Double.isNaN(width3);
                    double b7 = aVar.a().b().b();
                    double width4 = bitmap.getWidth();
                    Double.isNaN(width4);
                    b3.preScale((float) (b6 / width3), (float) (b7 / width4));
                    if (!bitmap.isRecycled()) {
                        canvas.drawBitmap(bitmap, b3, e2);
                    }
                }
                e.t.a.h.f.k.b0.a aVar2 = this.f13178i.e().get(b2);
                if (aVar2 != null) {
                    float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                    b3.getValues(fArr);
                    aVar2.a(b2, (int) fArr[2], (int) fArr[5], (int) ((bitmap.getWidth() * fArr[0]) + fArr[2]), (int) ((bitmap.getHeight() * fArr[4]) + fArr[5]));
                }
                a(canvas, bitmap, aVar, b3);
            }
        }
    }

    public final void a(Canvas canvas, Bitmap bitmap, a.C0136a aVar, Matrix matrix) {
        Bitmap bitmap2;
        int i2;
        StaticLayout build;
        TextPaint textPaint;
        if (this.f13178i.k()) {
            this.f13173d.clear();
            this.f13178i.a(false);
        }
        String b2 = aVar.b();
        if (b2 != null) {
            String str = this.f13178i.h().get(b2);
            if (str == null || (textPaint = this.f13178i.i().get(b2)) == null) {
                bitmap2 = null;
            } else {
                bitmap2 = this.f13173d.get(b2);
                if (bitmap2 == null) {
                    bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                    Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    if (bitmap2 != null) {
                        Canvas canvas2 = new Canvas(bitmap2);
                        d.a((Object) textPaint, "drawingTextPaint");
                        textPaint.setAntiAlias(true);
                        textPaint.setStyle(Paint.Style.FILL);
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                        float f2 = 2;
                        canvas2.drawText(str, rect.centerX(), (rect.centerY() - (fontMetrics.top / f2)) - (fontMetrics.bottom / f2), textPaint);
                        HashMap<String, Bitmap> hashMap = this.f13173d;
                        if (bitmap2 != null) {
                            hashMap.put(b2, bitmap2);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                        }
                    } else {
                        d.a();
                        throw null;
                    }
                }
            }
            BoringLayout boringLayout = this.f13178i.a().get(b2);
            if (boringLayout != null && (bitmap2 = this.f13173d.get(b2)) == null) {
                d.a((Object) boringLayout, "it");
                TextPaint paint = boringLayout.getPaint();
                d.a((Object) paint, "it.paint");
                paint.setAntiAlias(true);
                bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                if (bitmap2 != null) {
                    Canvas canvas3 = new Canvas(bitmap2);
                    canvas3.translate(0.0f, (bitmap.getHeight() - boringLayout.getHeight()) / 2);
                    boringLayout.draw(canvas3);
                    HashMap<String, Bitmap> hashMap2 = this.f13173d;
                    if (bitmap2 != null) {
                        hashMap2.put(b2, bitmap2);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                    }
                } else {
                    d.a();
                    throw null;
                }
            }
            StaticLayout staticLayout = this.f13178i.g().get(b2);
            if (staticLayout != null && (bitmap2 = this.f13173d.get(b2)) == null) {
                d.a((Object) staticLayout, "it");
                TextPaint paint2 = staticLayout.getPaint();
                d.a((Object) paint2, "it.paint");
                paint2.setAntiAlias(true);
                if (Build.VERSION.SDK_INT >= 23) {
                    try {
                        Field declaredField = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");
                        d.a((Object) declaredField, "field");
                        declaredField.setAccessible(true);
                        i2 = declaredField.getInt(staticLayout);
                    } catch (Exception unused) {
                        i2 = Integer.MAX_VALUE;
                    }
                    build = StaticLayout.Builder.obtain(staticLayout.getText(), 0, staticLayout.getText().length(), staticLayout.getPaint(), bitmap.getWidth()).setAlignment(staticLayout.getAlignment()).setMaxLines(i2).setEllipsize(TextUtils.TruncateAt.END).build();
                } else {
                    build = new StaticLayout(staticLayout.getText(), 0, staticLayout.getText().length(), staticLayout.getPaint(), bitmap.getWidth(), staticLayout.getAlignment(), staticLayout.getSpacingMultiplier(), staticLayout.getSpacingAdd(), false);
                }
                d.a((Object) build, "if (Build.VERSION.SDK_IN… false)\n                }");
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                if (createBitmap != null) {
                    Canvas canvas4 = new Canvas(createBitmap);
                    canvas4.translate(0.0f, (bitmap.getHeight() - build.getHeight()) / 2);
                    build.draw(canvas4);
                    HashMap<String, Bitmap> hashMap3 = this.f13173d;
                    if (createBitmap != null) {
                        hashMap3.put(b2, createBitmap);
                        bitmap2 = createBitmap;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                    }
                } else {
                    d.a();
                    throw null;
                }
            }
            if (bitmap2 != null) {
                Paint e2 = this.f13172c.e();
                e2.setAntiAlias(b().b());
                double a2 = aVar.a().a();
                double d2 = 255;
                Double.isNaN(d2);
                e2.setAlpha((int) (a2 * d2));
                if (aVar.a().c() != null) {
                    e.t.a.h.f.k.b0.i.b c2 = aVar.a().c();
                    if (c2 != null) {
                        canvas.save();
                        canvas.concat(matrix);
                        canvas.clipRect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                        e2.setShader(new BitmapShader(bitmap2, tileMode, tileMode));
                        Path f3 = this.f13172c.f();
                        c2.a(f3);
                        canvas.drawPath(f3, e2);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                e2.setFilterBitmap(b().b());
                canvas.drawBitmap(bitmap2, matrix, e2);
            }
        }
    }

    public final float a(Matrix matrix) {
        matrix.getValues(this.f13177h);
        float[] fArr = this.f13177h;
        if (fArr[0] == 0.0f) {
            return 0.0f;
        }
        double d2 = fArr[0];
        double d3 = fArr[3];
        double d4 = fArr[1];
        double d5 = fArr[4];
        Double.isNaN(d2);
        Double.isNaN(d5);
        Double.isNaN(d3);
        Double.isNaN(d4);
        if (d2 * d5 == d3 * d4) {
            return 0.0f;
        }
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d3);
        Double.isNaN(d3);
        double sqrt = Math.sqrt((d2 * d2) + (d3 * d3));
        Double.isNaN(d2);
        double d6 = d2 / sqrt;
        Double.isNaN(d3);
        double d7 = d3 / sqrt;
        Double.isNaN(d4);
        Double.isNaN(d5);
        double d8 = (d6 * d4) + (d7 * d5);
        Double.isNaN(d4);
        double d9 = d4 - (d6 * d8);
        Double.isNaN(d5);
        double d10 = d5 - (d8 * d7);
        double sqrt2 = Math.sqrt((d9 * d9) + (d10 * d10));
        if (d6 * (d10 / sqrt2) < d7 * (d9 / sqrt2)) {
            sqrt = -sqrt;
        }
        return Math.abs(a().a() ? (float) sqrt : (float) sqrt2);
    }

    public final void a(a.C0136a aVar, Canvas canvas, int i2) {
        String b2 = aVar.b();
        if (b2 != null) {
            c<Canvas, Integer, Boolean> cVar = this.f13178i.b().get(b2);
            if (cVar != null) {
                Matrix b3 = b(aVar.a().e());
                canvas.save();
                canvas.concat(b3);
                cVar.invoke(canvas, Integer.valueOf(i2));
                canvas.restore();
            }
            g.i.a.e<Canvas, Integer, Integer, Integer, Boolean> eVar = this.f13178i.c().get(b2);
            if (eVar != null) {
                Matrix b4 = b(aVar.a().e());
                canvas.save();
                canvas.concat(b4);
                eVar.a(canvas, Integer.valueOf(i2), Integer.valueOf((int) aVar.a().b().b()), Integer.valueOf((int) aVar.a().b().a()));
                canvas.restore();
            }
        }
    }
}
