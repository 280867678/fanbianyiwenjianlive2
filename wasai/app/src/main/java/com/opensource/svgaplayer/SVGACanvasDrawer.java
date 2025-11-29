package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.TextPaint;
import android.widget.ImageView;
import com.opensource.svgaplayer.SGVADrawer;
import com.opensource.svgaplayer.SVGAVideoShapeEntity;
import com.tencent.imsdk.TIMImageElem;
import java.util.HashMap;
import p044b.TypeCastException;
import p044b.Unit;
import p044b.p047c.p049b.Intrinsics;
import p044b.p052f.C0823h;

/* renamed from: com.opensource.svgaplayer.d */
/* loaded from: classes.dex */
public final class SVGACanvasDrawer extends SGVADrawer {

    /* renamed from: a */
    private Canvas f17188a;

    /* renamed from: c */
    private boolean f17190c;

    /* renamed from: i */
    private final SVGADynamicEntity f17196i;

    /* renamed from: b */
    private float f17189b = 1.0f;

    /* renamed from: d */
    private final Paint f17191d = new Paint();

    /* renamed from: e */
    private final Path f17192e = new Path();

    /* renamed from: f */
    private final Path f17193f = new Path();

    /* renamed from: g */
    private final Matrix f17194g = new Matrix();

    /* renamed from: h */
    private final float[] f17195h = new float[16];

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGACanvasDrawer(SVGAVideoEntity nVar, SVGADynamicEntity gVar) {
        super(nVar);
        Intrinsics.m21617b(nVar, "videoItem");
        Intrinsics.m21617b(gVar, "dynamicItem");
        this.f17196i = gVar;
    }

    /* renamed from: a */
    public final void m6885a(Canvas canvas) {
        this.f17188a = canvas;
    }

    @Override // com.opensource.svgaplayer.SGVADrawer
    /* renamed from: a */
    public void mo6887a(int i, ImageView.ScaleType scaleType) {
        Intrinsics.m21617b(scaleType, "scaleType");
        super.mo6887a(i, scaleType);
        for (SGVADrawer.C3694a aVar : m6894a(i)) {
            m6883a(aVar, scaleType);
        }
    }

    /* renamed from: a */
    private final void m6884a(ImageView.ScaleType scaleType) {
        Canvas canvas = this.f17188a;
        if (canvas != null && canvas.getWidth() != 0 && canvas.getHeight() != 0 && m6895a().m6839b().m6845a() != 0.0d && m6895a().m6839b().m6844b() != 0.0d) {
            boolean z = false;
            switch (C3695e.f17197a[scaleType.ordinal()]) {
                case 1:
                    this.f17194g.postTranslate((float) ((canvas.getWidth() - m6895a().m6839b().m6845a()) / 2.0d), (float) ((canvas.getHeight() - m6895a().m6839b().m6844b()) / 2.0d));
                    return;
                case 2:
                    if (m6895a().m6839b().m6845a() / m6895a().m6839b().m6844b() > canvas.getWidth() / canvas.getHeight()) {
                        this.f17189b = (float) (canvas.getHeight() / m6895a().m6839b().m6844b());
                        this.f17190c = false;
                        this.f17194g.postScale((float) (canvas.getHeight() / m6895a().m6839b().m6844b()), (float) (canvas.getHeight() / m6895a().m6839b().m6844b()));
                        this.f17194g.postTranslate((float) ((canvas.getWidth() - (m6895a().m6839b().m6845a() * (canvas.getHeight() / m6895a().m6839b().m6844b()))) / 2.0d), 0.0f);
                        return;
                    }
                    this.f17189b = (float) (canvas.getWidth() / m6895a().m6839b().m6845a());
                    this.f17190c = true;
                    this.f17194g.postScale((float) (canvas.getWidth() / m6895a().m6839b().m6845a()), (float) (canvas.getWidth() / m6895a().m6839b().m6845a()));
                    this.f17194g.postTranslate(0.0f, (float) ((canvas.getHeight() - (m6895a().m6839b().m6844b() * (canvas.getWidth() / m6895a().m6839b().m6845a()))) / 2.0d));
                    return;
                case 3:
                    if (m6895a().m6839b().m6845a() < canvas.getWidth() && m6895a().m6839b().m6844b() < canvas.getHeight()) {
                        this.f17194g.postTranslate((float) ((canvas.getWidth() - m6895a().m6839b().m6845a()) / 2.0d), (float) ((canvas.getHeight() - m6895a().m6839b().m6844b()) / 2.0d));
                        return;
                    } else if (m6895a().m6839b().m6845a() / m6895a().m6839b().m6844b() > canvas.getWidth() / canvas.getHeight()) {
                        this.f17189b = (float) (canvas.getWidth() / m6895a().m6839b().m6845a());
                        this.f17190c = true;
                        this.f17194g.postScale((float) (canvas.getWidth() / m6895a().m6839b().m6845a()), (float) (canvas.getWidth() / m6895a().m6839b().m6845a()));
                        this.f17194g.postTranslate(0.0f, (float) ((canvas.getHeight() - (m6895a().m6839b().m6844b() * (canvas.getWidth() / m6895a().m6839b().m6845a()))) / 2.0d));
                        return;
                    } else {
                        this.f17189b = (float) (canvas.getHeight() / m6895a().m6839b().m6844b());
                        this.f17190c = false;
                        this.f17194g.postScale((float) (canvas.getHeight() / m6895a().m6839b().m6844b()), (float) (canvas.getHeight() / m6895a().m6839b().m6844b()));
                        this.f17194g.postTranslate((float) ((canvas.getWidth() - (m6895a().m6839b().m6845a() * (canvas.getHeight() / m6895a().m6839b().m6844b()))) / 2.0d), 0.0f);
                        return;
                    }
                case 4:
                    if (m6895a().m6839b().m6845a() / m6895a().m6839b().m6844b() > canvas.getWidth() / canvas.getHeight()) {
                        this.f17189b = (float) (canvas.getWidth() / m6895a().m6839b().m6845a());
                        this.f17190c = true;
                        this.f17194g.postScale((float) (canvas.getWidth() / m6895a().m6839b().m6845a()), (float) (canvas.getWidth() / m6895a().m6839b().m6845a()));
                        this.f17194g.postTranslate(0.0f, (float) ((canvas.getHeight() - (m6895a().m6839b().m6844b() * (canvas.getWidth() / m6895a().m6839b().m6845a()))) / 2.0d));
                        return;
                    }
                    this.f17189b = (float) (canvas.getHeight() / m6895a().m6839b().m6844b());
                    this.f17190c = false;
                    this.f17194g.postScale((float) (canvas.getHeight() / m6895a().m6839b().m6844b()), (float) (canvas.getHeight() / m6895a().m6839b().m6844b()));
                    this.f17194g.postTranslate((float) ((canvas.getWidth() - (m6895a().m6839b().m6845a() * (canvas.getHeight() / m6895a().m6839b().m6844b()))) / 2.0d), 0.0f);
                    return;
                case 5:
                    if (m6895a().m6839b().m6845a() / m6895a().m6839b().m6844b() > canvas.getWidth() / canvas.getHeight()) {
                        this.f17189b = (float) (canvas.getWidth() / m6895a().m6839b().m6845a());
                        this.f17190c = true;
                        this.f17194g.postScale((float) (canvas.getWidth() / m6895a().m6839b().m6845a()), (float) (canvas.getWidth() / m6895a().m6839b().m6845a()));
                        return;
                    }
                    this.f17189b = (float) (canvas.getHeight() / m6895a().m6839b().m6844b());
                    this.f17190c = false;
                    this.f17194g.postScale((float) (canvas.getHeight() / m6895a().m6839b().m6844b()), (float) (canvas.getHeight() / m6895a().m6839b().m6844b()));
                    return;
                case 6:
                    if (m6895a().m6839b().m6845a() / m6895a().m6839b().m6844b() > canvas.getWidth() / canvas.getHeight()) {
                        this.f17189b = (float) (canvas.getWidth() / m6895a().m6839b().m6845a());
                        this.f17190c = true;
                        this.f17194g.postScale((float) (canvas.getWidth() / m6895a().m6839b().m6845a()), (float) (canvas.getWidth() / m6895a().m6839b().m6845a()));
                        this.f17194g.postTranslate(0.0f, (float) (canvas.getHeight() - (m6895a().m6839b().m6844b() * (canvas.getWidth() / m6895a().m6839b().m6845a()))));
                        return;
                    }
                    this.f17189b = (float) (canvas.getHeight() / m6895a().m6839b().m6844b());
                    this.f17190c = false;
                    this.f17194g.postScale((float) (canvas.getHeight() / m6895a().m6839b().m6844b()), (float) (canvas.getHeight() / m6895a().m6839b().m6844b()));
                    this.f17194g.postTranslate((float) (canvas.getWidth() - (m6895a().m6839b().m6845a() * (canvas.getHeight() / m6895a().m6839b().m6844b()))), 0.0f);
                    return;
                case 7:
                    this.f17189b = Math.max((float) (canvas.getWidth() / m6895a().m6839b().m6845a()), (float) (canvas.getHeight() / m6895a().m6839b().m6844b()));
                    if (((float) (canvas.getWidth() / m6895a().m6839b().m6845a())) > ((float) (canvas.getHeight() / m6895a().m6839b().m6844b()))) {
                        z = true;
                    }
                    this.f17190c = z;
                    this.f17194g.postScale((float) (canvas.getWidth() / m6895a().m6839b().m6845a()), (float) (canvas.getHeight() / m6895a().m6839b().m6844b()));
                    return;
                default:
                    this.f17189b = (float) (canvas.getWidth() / m6895a().m6839b().m6845a());
                    this.f17190c = true;
                    this.f17194g.postScale((float) (canvas.getWidth() / m6895a().m6839b().m6845a()), (float) (canvas.getWidth() / m6895a().m6839b().m6845a()));
                    return;
            }
        }
    }

    /* renamed from: a */
    private final void m6883a(SGVADrawer.C3694a aVar, ImageView.ScaleType scaleType) {
        m6880b(aVar, scaleType);
        m6879c(aVar, scaleType);
    }

    /* renamed from: b */
    private final void m6880b(SGVADrawer.C3694a aVar, ImageView.ScaleType scaleType) {
        Canvas canvas = this.f17188a;
        if (canvas != null) {
            HashMap<String, Bitmap> a = this.f17196i.m6873a();
            String a2 = aVar.m6893a();
            if (a != null) {
                Bitmap bitmap = a.get(a2);
                if (bitmap == null) {
                    HashMap<String, Bitmap> f = m6895a().m6833f();
                    String a3 = aVar.m6893a();
                    if (f != null) {
                        bitmap = f.get(a3);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
                    }
                }
                if (bitmap != null) {
                    Bitmap bitmap2 = bitmap;
                    this.f17191d.reset();
                    this.f17194g.reset();
                    this.f17191d.setAntiAlias(m6895a().m6843a());
                    this.f17191d.setAlpha((int) (aVar.m6892b().m6802a() * ((double) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN)));
                    m6884a(scaleType);
                    this.f17194g.preConcat(aVar.m6892b().m6799c());
                    this.f17194g.preScale((float) (aVar.m6892b().m6800b().m6845a() / bitmap2.getWidth()), (float) (aVar.m6892b().m6800b().m6845a() / bitmap2.getWidth()));
                    if (aVar.m6892b().m6798d() != null) {
                        SVGAPath d = aVar.m6892b().m6798d();
                        if (d != null) {
                            canvas.save();
                            this.f17192e.reset();
                            d.m6851a(this.f17192e);
                            this.f17192e.transform(this.f17194g);
                            canvas.clipPath(this.f17192e);
                            canvas.drawBitmap(bitmap2, this.f17194g, this.f17191d);
                            canvas.restore();
                        }
                        Unit cVar = Unit.f4363a;
                        return;
                    }
                    canvas.drawBitmap(bitmap2, this.f17194g, this.f17191d);
                    m6886a(bitmap2, aVar);
                    Unit cVar2 = Unit.f4363a;
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
        }
    }

    /* renamed from: a */
    private final void m6886a(Bitmap bitmap, SGVADrawer.C3694a aVar) {
        Unit cVar;
        Canvas canvas = this.f17188a;
        if (canvas != null) {
            HashMap<String, String> b = this.f17196i.m6872b();
            String a = aVar.m6893a();
            if (b != null) {
                String str = b.get(a);
                if (str != null) {
                    String str2 = str;
                    HashMap<String, TextPaint> c = this.f17196i.m6871c();
                    String a2 = aVar.m6893a();
                    if (c != null) {
                        TextPaint textPaint = c.get(a2);
                        if (textPaint != null) {
                            TextPaint textPaint2 = textPaint;
                            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas2 = new Canvas(createBitmap);
                            textPaint2.setAntiAlias(true);
                            Rect rect = new Rect();
                            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
                            canvas2.drawText(str2, (float) ((bitmap.getWidth() - rect.width()) / 2.0d), (((bitmap.getHeight() + 0) - textPaint2.getFontMetrics().bottom) - textPaint2.getFontMetrics().top) / 2, textPaint2);
                            if (aVar.m6892b().m6798d() != null) {
                                SVGAPath d = aVar.m6892b().m6798d();
                                if (d != null) {
                                    canvas.save();
                                    canvas.concat(this.f17194g);
                                    canvas.clipRect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                                    this.f17191d.setShader(new BitmapShader(createBitmap, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT));
                                    this.f17191d.setAntiAlias(true);
                                    this.f17192e.reset();
                                    d.m6851a(this.f17192e);
                                    canvas.drawPath(this.f17192e, this.f17191d);
                                    canvas.restore();
                                }
                            } else {
                                canvas.drawBitmap(createBitmap, this.f17194g, this.f17191d);
                            }
                            cVar = Unit.f4363a;
                        } else {
                            cVar = null;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
        }
    }

    /* renamed from: c */
    private final void m6879c(SGVADrawer.C3694a aVar, ImageView.ScaleType scaleType) {
        Canvas canvas = this.f17188a;
        if (canvas != null) {
            this.f17194g.reset();
            m6884a(scaleType);
            this.f17194g.preConcat(aVar.m6892b().m6799c());
            for (SVGAVideoShapeEntity oVar : aVar.m6892b().m6797e()) {
                this.f17192e.reset();
                oVar.m6820e();
                Path d = oVar.m6823d();
                if (d != null) {
                    this.f17192e.addPath(d);
                    Unit cVar = Unit.f4363a;
                }
                if (!this.f17192e.isEmpty()) {
                    Matrix matrix = new Matrix();
                    Matrix b = oVar.m6829b();
                    if (b != null) {
                        matrix.postConcat(b);
                    }
                    matrix.postConcat(this.f17194g);
                    this.f17192e.transform(matrix);
                    SVGAVideoShapeEntity.C3713a a = oVar.m6832a();
                    if (a != null) {
                        int a2 = a.m6819a();
                        if (a2 != 0) {
                            this.f17191d.reset();
                            this.f17191d.setColor(a2);
                            this.f17191d.setAlpha((int) (aVar.m6892b().m6802a() * ((double) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN)));
                            this.f17191d.setAntiAlias(true);
                            if (aVar.m6892b().m6798d() != null) {
                                canvas.save();
                            }
                            SVGAPath d2 = aVar.m6892b().m6798d();
                            if (d2 != null) {
                                this.f17193f.reset();
                                d2.m6851a(this.f17193f);
                                this.f17193f.transform(this.f17194g);
                                canvas.clipPath(this.f17193f);
                            }
                            canvas.drawPath(this.f17192e, this.f17191d);
                            if (aVar.m6892b().m6798d() != null) {
                                canvas.restore();
                            }
                        }
                        Unit cVar2 = Unit.f4363a;
                    }
                    SVGAVideoShapeEntity.C3713a a3 = oVar.m6832a();
                    if (a3 != null) {
                        if (a3.m6811c() > 0) {
                            this.f17191d.reset();
                            this.f17191d.setAlpha((int) (aVar.m6892b().m6802a() * ((double) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN)));
                            m6882a(oVar);
                            if (aVar.m6892b().m6798d() != null) {
                                canvas.save();
                            }
                            SVGAPath d3 = aVar.m6892b().m6798d();
                            if (d3 != null) {
                                this.f17193f.reset();
                                d3.m6851a(this.f17193f);
                                this.f17193f.transform(this.f17194g);
                                canvas.clipPath(this.f17193f);
                            }
                            canvas.drawPath(this.f17192e, this.f17191d);
                            if (aVar.m6892b().m6798d() != null) {
                                canvas.restore();
                            }
                        }
                        Unit cVar3 = Unit.f4363a;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private final float m6881b() {
        float f;
        float f2;
        this.f17194g.getValues(this.f17195h);
        float[] fArr = this.f17195h;
        if (fArr[0] == 0.0f) {
            return 0.0f;
        }
        double d = fArr[0];
        double d2 = fArr[3];
        double d3 = fArr[1];
        double d4 = fArr[4];
        if (d * d4 == d2 * d3) {
            return 0.0f;
        }
        double sqrt = Math.sqrt((d * d) + (d2 * d2));
        double d5 = d / sqrt;
        double d6 = d2 / sqrt;
        double d7 = (d5 * d3) + (d6 * d4);
        double d8 = d3 - (d5 * d7);
        double d9 = d4 - (d7 * d6);
        double sqrt2 = Math.sqrt((d8 * d8) + (d9 * d9));
        if (d5 * (d9 / sqrt2) < d6 * (d8 / sqrt2)) {
            sqrt = -sqrt;
        }
        if (this.f17190c) {
            f2 = this.f17189b;
            f = (float) sqrt;
        } else {
            f2 = this.f17189b;
            f = (float) sqrt2;
        }
        return f2 / Math.abs(f);
    }

    /* renamed from: a */
    private final void m6882a(SVGAVideoShapeEntity oVar) {
        float[] g;
        String e;
        String d;
        this.f17191d.reset();
        this.f17191d.setAntiAlias(true);
        this.f17191d.setStyle(Paint.Style.STROKE);
        SVGAVideoShapeEntity.C3713a a = oVar.m6832a();
        if (a != null) {
            this.f17191d.setColor(a.m6814b());
            Unit cVar = Unit.f4363a;
        }
        SVGAVideoShapeEntity.C3713a a2 = oVar.m6832a();
        if (a2 != null) {
            this.f17191d.setStrokeWidth(a2.m6811c() * m6881b());
            Unit cVar2 = Unit.f4363a;
        }
        SVGAVideoShapeEntity.C3713a a3 = oVar.m6832a();
        if (!(a3 == null || (d = a3.m6809d()) == null)) {
            String str = d;
            if (C0823h.m21595a(str, "butt", true)) {
                this.f17191d.setStrokeCap(Paint.Cap.BUTT);
            } else if (C0823h.m21595a(str, "round", true)) {
                this.f17191d.setStrokeCap(Paint.Cap.ROUND);
            } else if (C0823h.m21595a(str, "square", true)) {
                this.f17191d.setStrokeCap(Paint.Cap.SQUARE);
            }
            Unit cVar3 = Unit.f4363a;
        }
        SVGAVideoShapeEntity.C3713a a4 = oVar.m6832a();
        if (!(a4 == null || (e = a4.m6808e()) == null)) {
            String str2 = e;
            if (C0823h.m21595a(str2, "miter", true)) {
                this.f17191d.setStrokeJoin(Paint.Join.MITER);
            } else if (C0823h.m21595a(str2, "round", true)) {
                this.f17191d.setStrokeJoin(Paint.Join.ROUND);
            } else if (C0823h.m21595a(str2, "bevel", true)) {
                this.f17191d.setStrokeJoin(Paint.Join.BEVEL);
            }
            Unit cVar4 = Unit.f4363a;
        }
        SVGAVideoShapeEntity.C3713a a5 = oVar.m6832a();
        if (a5 != null) {
            this.f17191d.setStrokeMiter(a5.m6807f() * m6881b());
            Unit cVar5 = Unit.f4363a;
        }
        SVGAVideoShapeEntity.C3713a a6 = oVar.m6832a();
        if (a6 != null && (g = a6.m6806g()) != null) {
            float[] fArr = g;
            if (fArr.length == 3) {
                Paint paint = this.f17191d;
                float[] fArr2 = new float[2];
                float f = 1.0f;
                if (fArr[0] >= 1.0f) {
                    f = fArr[0];
                }
                fArr2[0] = f * m6881b();
                float f2 = 0.1f;
                if (fArr[1] >= 0.1f) {
                    f2 = fArr[1];
                }
                fArr2[1] = f2 * m6881b();
                paint.setPathEffect(new DashPathEffect(fArr2, fArr[2] * m6881b()));
            }
            Unit cVar6 = Unit.f4363a;
        }
    }
}
