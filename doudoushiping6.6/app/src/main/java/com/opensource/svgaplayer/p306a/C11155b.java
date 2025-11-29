package com.opensource.svgaplayer.p306a;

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
import com.opensource.svgaplayer.AbstractC11158b;
import com.opensource.svgaplayer.C11175f;
import com.opensource.svgaplayer.C11190i;
import com.opensource.svgaplayer.entities.C11168a;
import com.opensource.svgaplayer.entities.C11169b;
import com.opensource.svgaplayer.entities.SVGAVideoShapeEntity;
import com.opensource.svgaplayer.p306a.C11153a;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.collections.C19309u;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.jvm.p509a.AbstractC19534r;
import kotlin.text.C19769o;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u000267B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0019\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J \u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0016J\u001c\u0010$\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u0010%\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J$\u0010&\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J,\u0010'\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u000e2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010)\u001a\u00020*H\u0002J\"\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020 2\u0010\u0010-\u001a\f\u0012\b\u0012\u00060\u001cR\u00020\u00010.H\u0002J\"\u0010/\u001a\u00020\t2\u0006\u0010,\u001a\u00020 2\u0010\u0010-\u001a\f\u0012\b\u0012\u00060\u001cR\u00020\u00010.H\u0002J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u00020*H\u0002J\u0010\u00103\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u00104\u001a\u00020*2\u0006\u00105\u001a\u00020*H\u0002R\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, m10020e = {"Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer;", "Lcom/opensource/svgaplayer/drawer/SGVADrawer;", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "dynamicItem", "Lcom/opensource/svgaplayer/SVGADynamicEntity;", "(Lcom/opensource/svgaplayer/SVGAVideoEntity;Lcom/opensource/svgaplayer/SVGADynamicEntity;)V", "beginIndexList", "", "", "[Ljava/lang/Boolean;", "drawTextCache", "Ljava/util/HashMap;", "", "Landroid/graphics/Bitmap;", "Lkotlin/collections/HashMap;", "getDynamicItem", "()Lcom/opensource/svgaplayer/SVGADynamicEntity;", "endIndexList", "matrixScaleTempValues", "", "pathCache", "Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer$PathCache;", "sharedValues", "Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer$ShareValues;", "drawDynamic", "", "sprite", "Lcom/opensource/svgaplayer/drawer/SGVADrawer$SVGADrawerSprite;", "canvas", "Landroid/graphics/Canvas;", "frameIndex", "", "drawFrame", "scaleType", "Landroid/widget/ImageView$ScaleType;", "drawImage", "drawShape", "drawSprite", "drawTextOnBitmap", "drawingBitmap", "frameMatrix", "Landroid/graphics/Matrix;", "isMatteBegin", "spriteIndex", "sprites", "", "isMatteEnd", "matrixScale", "", "matrix", "playAudio", "shareFrameMatrix", "transform", "PathCache", "ShareValues", "library_release"})
/* renamed from: com.opensource.svgaplayer.a.b */
/* loaded from: classes4.dex */
public final class C11155b extends C11153a {

    /* renamed from: d */
    private Boolean[] f38133d;

    /* renamed from: e */
    private Boolean[] f38134e;
    @AbstractC21186d

    /* renamed from: g */
    private final C11175f f38136g;

    /* renamed from: a */
    private final C11157b f38130a = new C11157b();

    /* renamed from: b */
    private final HashMap<String, Bitmap> f38131b = new HashMap<>();

    /* renamed from: c */
    private final C11156a f38132c = new C11156a();

    /* renamed from: f */
    private final float[] f38135f = new float[16];

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11155b(@AbstractC21186d C11190i videoItem, @AbstractC21186d C11175f dynamicItem) {
        super(videoItem);
        C19563ae.m10736f(videoItem, "videoItem");
        C19563ae.m10736f(dynamicItem, "dynamicItem");
        this.f38136g = dynamicItem;
    }

    @AbstractC21186d
    /* renamed from: c */
    public final C11175f m34509c() {
        return this.f38136g;
    }

    @Override // com.opensource.svgaplayer.p306a.C11153a
    /* renamed from: a */
    public void mo34519a(@AbstractC21186d Canvas canvas, int i, @AbstractC21186d ImageView.ScaleType scaleType) {
        int i2;
        int i3;
        C11153a.C11154a aVar;
        C11153a.C11154a aVar2;
        C19563ae.m10736f(canvas, "canvas");
        C19563ae.m10736f(scaleType, "scaleType");
        super.mo34519a(canvas, i, scaleType);
        m34514b(i);
        this.f38132c.m34508a(canvas);
        List<C11153a.C11154a> a = m34525a(i);
        if (a.size() > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object obj = null;
            Boolean[] boolArr = null;
            this.f38133d = boolArr;
            this.f38134e = boolArr;
            boolean z = false;
            String b = a.get(0).m34522b();
            int i4 = 2;
            boolean c = b != null ? C19769o.m9754c(b, ".matte", false, 2, (Object) null) : false;
            int i5 = -1;
            int i6 = 0;
            for (Object obj2 : a) {
                i6++;
                if (i6 < 0) {
                    C19309u.m11533b();
                }
                C11153a.C11154a aVar3 = (C11153a.C11154a) obj2;
                String b2 = aVar3.m34522b();
                if (b2 != null) {
                    if (!c || Build.VERSION.SDK_INT < 21) {
                        m34515a(aVar3, canvas, i);
                    } else if (C19769o.m9754c(b2, ".matte", z, i4, obj)) {
                        linkedHashMap.put(b2, aVar3);
                    }
                    obj = null;
                    z = false;
                    i4 = 2;
                }
                if (!m34520a(i6, a)) {
                    aVar = aVar3;
                    i3 = i6;
                    i2 = -1;
                } else if (Build.VERSION.SDK_INT >= 21) {
                    aVar = aVar3;
                    i3 = i6;
                    i2 = -1;
                    i5 = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
                } else {
                    aVar = aVar3;
                    i3 = i6;
                    i2 = -1;
                    canvas.save();
                }
                m34515a(aVar, canvas, i);
                if (m34513b(i3, a) && (aVar2 = (C11153a.C11154a) linkedHashMap.get(aVar.m34523a())) != null) {
                    m34515a(aVar2, this.f38130a.m34505a(canvas.getWidth(), canvas.getHeight()), i);
                    canvas.drawBitmap(this.f38130a.m34499g(), 0.0f, 0.0f, this.f38130a.m34500f());
                    if (i5 != i2) {
                        canvas.restoreToCount(i5);
                    } else {
                        canvas.restore();
                    }
                }
                obj = null;
                z = false;
                i4 = 2;
            }
        }
    }

    /* renamed from: a */
    private final boolean m34520a(int i, List<C11153a.C11154a> list) {
        Boolean bool;
        String a;
        C11153a.C11154a aVar;
        if (this.f38133d == null) {
            Boolean[] boolArr = new Boolean[list.size()];
            int length = boolArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                boolArr[i2] = false;
            }
            int i3 = 0;
            for (Object obj : list) {
                i3++;
                if (i3 < 0) {
                    C19309u.m11533b();
                }
                C11153a.C11154a aVar2 = (C11153a.C11154a) obj;
                String b = aVar2.m34522b();
                if ((b == null || !C19769o.m9754c(b, ".matte", false, 2, (Object) null)) && (a = aVar2.m34523a()) != null && a.length() > 0 && (aVar = list.get(i3 - 1)) != null) {
                    if (aVar.m34523a() == null || aVar.m34523a().length() == 0) {
                        boolArr[i3] = true;
                    } else if (!C19563ae.m10758a((Object) aVar.m34523a(), (Object) aVar2.m34523a())) {
                        boolArr[i3] = true;
                    }
                }
            }
            this.f38133d = boolArr;
        }
        Boolean[] boolArr2 = this.f38133d;
        if (boolArr2 == null || (bool = boolArr2[i]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: b */
    private final boolean m34513b(int i, List<C11153a.C11154a> list) {
        Boolean bool;
        String a;
        if (this.f38134e == null) {
            List<C11153a.C11154a> list2 = list;
            Boolean[] boolArr = new Boolean[list2.size()];
            int length = boolArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                boolArr[i2] = false;
            }
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    C19309u.m11533b();
                }
                C11153a.C11154a aVar = (C11153a.C11154a) obj;
                String b = aVar.m34522b();
                if ((b == null || !C19769o.m9754c(b, ".matte", false, 2, (Object) null)) && (a = aVar.m34523a()) != null && a.length() > 0) {
                    if (i3 == list2.size() - 1) {
                        boolArr[i3] = true;
                    } else {
                        C11153a.C11154a aVar2 = list.get(i4);
                        if (aVar2 != null) {
                            if (aVar2.m34523a() == null || aVar2.m34523a().length() == 0) {
                                boolArr[i3] = true;
                            } else if (!C19563ae.m10758a((Object) aVar2.m34523a(), (Object) aVar.m34523a())) {
                                boolArr[i3] = true;
                            }
                        }
                    }
                }
                i3 = i4;
            }
            this.f38134e = boolArr;
        }
        Boolean[] boolArr2 = this.f38134e;
        if (boolArr2 == null || (bool = boolArr2[i]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: b */
    private final void m34514b(int i) {
        SoundPool g;
        Integer f;
        for (C11168a aVar : m34524b().m34310f()) {
            if (!(aVar.m34430b() != i || (g = m34524b().m34309g()) == null || (f = aVar.m34425f()) == null)) {
                aVar.m34429b(Integer.valueOf(g.play(f.intValue(), 1.0f, 1.0f, 1, 0, 1.0f)));
            }
            if (aVar.m34428c() <= i) {
                Integer g2 = aVar.m34424g();
                if (g2 != null) {
                    int intValue = g2.intValue();
                    SoundPool g3 = m34524b().m34309g();
                    if (g3 != null) {
                        g3.stop(intValue);
                    }
                }
                aVar.m34429b(null);
            }
        }
    }

    /* renamed from: a */
    private final Matrix m34517a(Matrix matrix) {
        Matrix d = this.f38130a.m34502d();
        d.postScale(m34526a().m34483c(), m34526a().m34481d());
        d.postTranslate(m34526a().m34489a(), m34526a().m34485b());
        d.preConcat(matrix);
        return d;
    }

    /* renamed from: a */
    private final void m34515a(C11153a.C11154a aVar, Canvas canvas, int i) {
        m34516a(aVar, canvas);
        m34511b(aVar, canvas);
        m34510b(aVar, canvas, i);
    }

    /* renamed from: a */
    private final void m34516a(C11153a.C11154a aVar, Canvas canvas) {
        String b = aVar.m34522b();
        if (b != null && !C19563ae.m10758a((Object) this.f38136g.m34406a().get(b), (Object) true)) {
            String a = C19769o.m9794a(b, ".matte", "", false, 4, (Object) null);
            Bitmap bitmap = this.f38136g.m34393b().get(a);
            if (bitmap == null) {
                bitmap = m34524b().m34308h().get(a);
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                Matrix a2 = m34517a(aVar.m34521c().m34409c());
                Paint a3 = this.f38130a.m34506a();
                a3.setAntiAlias(m34524b().m34330a());
                a3.setFilterBitmap(m34524b().m34330a());
                double a4 = aVar.m34521c().m34416a();
                double d = 255;
                Double.isNaN(d);
                a3.setAlpha((int) (a4 * d));
                if (aVar.m34521c().m34408d() != null) {
                    C11169b d2 = aVar.m34521c().m34408d();
                    if (d2 != null) {
                        canvas.save();
                        Path b2 = this.f38130a.m34504b();
                        d2.m34423a(b2);
                        b2.transform(a2);
                        canvas.clipPath(b2);
                        double c = aVar.m34521c().m34410b().m34491c();
                        double width = bitmap2.getWidth();
                        Double.isNaN(width);
                        double c2 = aVar.m34521c().m34410b().m34491c();
                        double width2 = bitmap2.getWidth();
                        Double.isNaN(width2);
                        a2.preScale((float) (c / width), (float) (c2 / width2));
                        if (!bitmap2.isRecycled()) {
                            canvas.drawBitmap(bitmap2, a2, a3);
                        }
                        canvas.restore();
                    } else {
                        return;
                    }
                } else {
                    double c3 = aVar.m34521c().m34410b().m34491c();
                    double width3 = bitmap2.getWidth();
                    Double.isNaN(width3);
                    double c4 = aVar.m34521c().m34410b().m34491c();
                    double width4 = bitmap2.getWidth();
                    Double.isNaN(width4);
                    a2.preScale((float) (c3 / width3), (float) (c4 / width4));
                    if (!bitmap2.isRecycled()) {
                        canvas.drawBitmap(bitmap2, a2, a3);
                    }
                }
                AbstractC11158b bVar = this.f38136g.m34379i().get(b);
                if (bVar != null) {
                    float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                    a2.getValues(fArr);
                    bVar.mo34373a(b, (int) fArr[2], (int) fArr[5], (int) ((bitmap2.getWidth() * fArr[0]) + fArr[2]), (int) ((bitmap2.getHeight() * fArr[4]) + fArr[5]));
                }
                m34518a(canvas, bitmap2, aVar, a2);
            }
        }
    }

    /* renamed from: a */
    private final void m34518a(Canvas canvas, Bitmap bitmap, C11153a.C11154a aVar, Matrix matrix) {
        int i;
        StaticLayout layout;
        TextPaint drawingTextPaint;
        if (this.f38136g.m34375k()) {
            this.f38131b.clear();
            this.f38136g.m34395a(false);
        }
        String b = aVar.m34522b();
        if (b != null) {
            Bitmap bitmap2 = null;
            String str = this.f38136g.m34391c().get(b);
            if (!(str == null || (drawingTextPaint = this.f38136g.m34389d().get(b)) == null || (bitmap2 = this.f38131b.get(b)) != null)) {
                bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                Canvas canvas2 = new Canvas(bitmap2);
                C19563ae.m10749b(drawingTextPaint, "drawingTextPaint");
                drawingTextPaint.setAntiAlias(true);
                drawingTextPaint.setStyle(Paint.Style.FILL);
                drawingTextPaint.setTextAlign(Paint.Align.CENTER);
                Paint.FontMetrics fontMetrics = drawingTextPaint.getFontMetrics();
                float f = 2;
                canvas2.drawText(str, rect.centerX(), (rect.centerY() - (fontMetrics.top / f)) - (fontMetrics.bottom / f), drawingTextPaint);
                HashMap<String, Bitmap> hashMap = this.f38131b;
                if (bitmap2 != null) {
                    hashMap.put(b, bitmap2);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                }
            }
            BoringLayout it2 = this.f38136g.m34385f().get(b);
            if (it2 != null && (bitmap2 = this.f38131b.get(b)) == null) {
                C19563ae.m10749b(it2, "it");
                TextPaint paint = it2.getPaint();
                C19563ae.m10749b(paint, "it.paint");
                paint.setAntiAlias(true);
                bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas3 = new Canvas(bitmap2);
                canvas3.translate(0.0f, (bitmap.getHeight() - it2.getHeight()) / 2);
                it2.draw(canvas3);
                HashMap<String, Bitmap> hashMap2 = this.f38131b;
                if (bitmap2 != null) {
                    hashMap2.put(b, bitmap2);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                }
            }
            StaticLayout it3 = this.f38136g.m34387e().get(b);
            if (it3 != null && (bitmap2 = this.f38131b.get(b)) == null) {
                C19563ae.m10749b(it3, "it");
                TextPaint paint2 = it3.getPaint();
                C19563ae.m10749b(paint2, "it.paint");
                paint2.setAntiAlias(true);
                if (Build.VERSION.SDK_INT >= 23) {
                    try {
                        Field field = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");
                        C19563ae.m10749b(field, "field");
                        field.setAccessible(true);
                        i = field.getInt(it3);
                    } catch (Exception unused) {
                        i = Integer.MAX_VALUE;
                    }
                    layout = StaticLayout.Builder.obtain(it3.getText(), 0, it3.getText().length(), it3.getPaint(), bitmap.getWidth()).setAlignment(it3.getAlignment()).setMaxLines(i).setEllipsize(TextUtils.TruncateAt.END).build();
                } else {
                    layout = new StaticLayout(it3.getText(), 0, it3.getText().length(), it3.getPaint(), bitmap.getWidth(), it3.getAlignment(), it3.getSpacingMultiplier(), it3.getSpacingAdd(), false);
                }
                bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas4 = new Canvas(bitmap2);
                int height = bitmap.getHeight();
                C19563ae.m10749b(layout, "layout");
                canvas4.translate(0.0f, (height - layout.getHeight()) / 2);
                layout.draw(canvas4);
                HashMap<String, Bitmap> hashMap3 = this.f38131b;
                if (bitmap2 != null) {
                    hashMap3.put(b, bitmap2);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                }
            }
            if (bitmap2 != null) {
                Paint a = this.f38130a.m34506a();
                a.setAntiAlias(m34524b().m34330a());
                double a2 = aVar.m34521c().m34416a();
                double d = 255;
                Double.isNaN(d);
                a.setAlpha((int) (a2 * d));
                if (aVar.m34521c().m34408d() != null) {
                    C11169b d2 = aVar.m34521c().m34408d();
                    if (d2 != null) {
                        canvas.save();
                        canvas.concat(matrix);
                        canvas.clipRect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        a.setShader(new BitmapShader(bitmap2, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT));
                        Path b2 = this.f38130a.m34504b();
                        d2.m34423a(b2);
                        canvas.drawPath(b2, a);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                a.setFilterBitmap(m34524b().m34330a());
                canvas.drawBitmap(bitmap2, matrix, a);
            }
        }
    }

    /* renamed from: b */
    private final void m34511b(C11153a.C11154a aVar, Canvas canvas) {
        SVGAVideoShapeEntity.C11167a c;
        float[] g;
        String e;
        String d;
        int a;
        Matrix a2 = m34517a(aVar.m34521c().m34409c());
        for (SVGAVideoShapeEntity sVGAVideoShapeEntity : aVar.m34521c().m34407e()) {
            sVGAVideoShapeEntity.m34447g();
            if (sVGAVideoShapeEntity.m34448f() != null) {
                Paint a3 = this.f38130a.m34506a();
                a3.reset();
                a3.setAntiAlias(m34524b().m34330a());
                double a4 = aVar.m34521c().m34416a();
                double d2 = 255;
                Double.isNaN(d2);
                a3.setAlpha((int) (a4 * d2));
                Path b = this.f38130a.m34504b();
                b.reset();
                b.addPath(this.f38132c.m34507a(sVGAVideoShapeEntity));
                Matrix e2 = this.f38130a.m34501e();
                e2.reset();
                Matrix d3 = sVGAVideoShapeEntity.m34452d();
                if (d3 != null) {
                    e2.postConcat(d3);
                }
                e2.postConcat(a2);
                b.transform(e2);
                SVGAVideoShapeEntity.C11167a c2 = sVGAVideoShapeEntity.m34455c();
                if (!(c2 == null || (a = c2.m34446a()) == 0)) {
                    a3.setStyle(Paint.Style.FILL);
                    a3.setColor(a);
                    double a5 = aVar.m34521c().m34416a();
                    Double.isNaN(d2);
                    a3.setAlpha(Math.min(255, Math.max(0, (int) (a5 * d2))));
                    if (aVar.m34521c().m34408d() != null) {
                        canvas.save();
                    }
                    C11169b d4 = aVar.m34521c().m34408d();
                    if (d4 != null) {
                        Path c3 = this.f38130a.m34503c();
                        d4.m34423a(c3);
                        c3.transform(a2);
                        canvas.clipPath(c3);
                    }
                    canvas.drawPath(b, a3);
                    if (aVar.m34521c().m34408d() != null) {
                        canvas.restore();
                    }
                }
                SVGAVideoShapeEntity.C11167a c4 = sVGAVideoShapeEntity.m34455c();
                if (c4 != null) {
                    float f = 0;
                    if (c4.m34438c() > f) {
                        a3.setStyle(Paint.Style.STROKE);
                        SVGAVideoShapeEntity.C11167a c5 = sVGAVideoShapeEntity.m34455c();
                        if (c5 != null) {
                            a3.setColor(c5.m34441b());
                            double a6 = aVar.m34521c().m34416a();
                            Double.isNaN(d2);
                            a3.setAlpha(Math.min(255, Math.max(0, (int) (a6 * d2))));
                        }
                        float b2 = m34512b(a2);
                        SVGAVideoShapeEntity.C11167a c6 = sVGAVideoShapeEntity.m34455c();
                        if (c6 != null) {
                            a3.setStrokeWidth(c6.m34438c() * b2);
                        }
                        SVGAVideoShapeEntity.C11167a c7 = sVGAVideoShapeEntity.m34455c();
                        if (!(c7 == null || (d = c7.m34436d()) == null)) {
                            if (C19769o.m9793a(d, "butt", true)) {
                                a3.setStrokeCap(Paint.Cap.BUTT);
                            } else if (C19769o.m9793a(d, "round", true)) {
                                a3.setStrokeCap(Paint.Cap.ROUND);
                            } else if (C19769o.m9793a(d, "square", true)) {
                                a3.setStrokeCap(Paint.Cap.SQUARE);
                            }
                        }
                        SVGAVideoShapeEntity.C11167a c8 = sVGAVideoShapeEntity.m34455c();
                        if (!(c8 == null || (e = c8.m34435e()) == null)) {
                            if (C19769o.m9793a(e, "miter", true)) {
                                a3.setStrokeJoin(Paint.Join.MITER);
                            } else if (C19769o.m9793a(e, "round", true)) {
                                a3.setStrokeJoin(Paint.Join.ROUND);
                            } else if (C19769o.m9793a(e, "bevel", true)) {
                                a3.setStrokeJoin(Paint.Join.BEVEL);
                            }
                        }
                        if (sVGAVideoShapeEntity.m34455c() != null) {
                            a3.setStrokeMiter(c.m34434f() * b2);
                        }
                        SVGAVideoShapeEntity.C11167a c9 = sVGAVideoShapeEntity.m34455c();
                        if (c9 != null && (g = c9.m34433g()) != null && g.length == 3 && (g[0] > f || g[1] > f)) {
                            float[] fArr = new float[2];
                            float f2 = 1.0f;
                            if (g[0] >= 1.0f) {
                                f2 = g[0];
                            }
                            fArr[0] = f2 * b2;
                            float f3 = 0.1f;
                            if (g[1] >= 0.1f) {
                                f3 = g[1];
                            }
                            fArr[1] = f3 * b2;
                            a3.setPathEffect(new DashPathEffect(fArr, g[2] * b2));
                        }
                        if (aVar.m34521c().m34408d() != null) {
                            canvas.save();
                        }
                        C11169b d5 = aVar.m34521c().m34408d();
                        if (d5 != null) {
                            Path c10 = this.f38130a.m34503c();
                            d5.m34423a(c10);
                            c10.transform(a2);
                            canvas.clipPath(c10);
                        }
                        canvas.drawPath(b, a3);
                        if (aVar.m34521c().m34408d() != null) {
                            canvas.restore();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private final float m34512b(Matrix matrix) {
        matrix.getValues(this.f38135f);
        float[] fArr = this.f38135f;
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
        return Math.abs(m34526a().m34477f() ? (float) sqrt : (float) sqrt2);
    }

    /* renamed from: b */
    private final void m34510b(C11153a.C11154a aVar, Canvas canvas, int i) {
        String b = aVar.m34522b();
        if (b != null) {
            AbstractC19529m<Canvas, Integer, Boolean> mVar = this.f38136g.m34383g().get(b);
            if (mVar != null) {
                Matrix a = m34517a(aVar.m34521c().m34409c());
                canvas.save();
                canvas.concat(a);
                mVar.invoke(canvas, Integer.valueOf(i));
                canvas.restore();
            }
            AbstractC19534r<Canvas, Integer, Integer, Integer, Boolean> rVar = this.f38136g.m34377j().get(b);
            if (rVar != null) {
                Matrix a2 = m34517a(aVar.m34521c().m34409c());
                canvas.save();
                canvas.concat(a2);
                rVar.invoke(canvas, Integer.valueOf(i), Integer.valueOf((int) aVar.m34521c().m34410b().m34491c()), Integer.valueOf((int) aVar.m34521c().m34410b().m34490d()));
                canvas.restore();
            }
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m10020e = {"Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer$ShareValues;", "", "()V", "shareMatteCanvas", "Landroid/graphics/Canvas;", "shareMattePaint", "Landroid/graphics/Paint;", "sharedMatrix", "Landroid/graphics/Matrix;", "sharedMatrix2", "sharedMatteBitmap", "Landroid/graphics/Bitmap;", "sharedPaint", "sharedPath", "Landroid/graphics/Path;", "sharedPath2", "width", "", "height", "library_release"})
    /* renamed from: com.opensource.svgaplayer.a.b$b */
    /* loaded from: classes4.dex */
    public static final class C11157b {

        /* renamed from: a */
        private final Paint f38140a = new Paint();

        /* renamed from: b */
        private final Path f38141b = new Path();

        /* renamed from: c */
        private final Path f38142c = new Path();

        /* renamed from: d */
        private final Matrix f38143d = new Matrix();

        /* renamed from: e */
        private final Matrix f38144e = new Matrix();

        /* renamed from: f */
        private final Paint f38145f = new Paint();

        /* renamed from: g */
        private Canvas f38146g;

        /* renamed from: h */
        private Bitmap f38147h;

        @AbstractC21186d
        /* renamed from: a */
        public final Paint m34506a() {
            this.f38140a.reset();
            return this.f38140a;
        }

        @AbstractC21186d
        /* renamed from: b */
        public final Path m34504b() {
            this.f38141b.reset();
            return this.f38141b;
        }

        @AbstractC21186d
        /* renamed from: c */
        public final Path m34503c() {
            this.f38142c.reset();
            return this.f38142c;
        }

        @AbstractC21186d
        /* renamed from: d */
        public final Matrix m34502d() {
            this.f38143d.reset();
            return this.f38143d;
        }

        @AbstractC21186d
        /* renamed from: e */
        public final Matrix m34501e() {
            this.f38144e.reset();
            return this.f38144e;
        }

        @AbstractC21186d
        /* renamed from: f */
        public final Paint m34500f() {
            this.f38145f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            return this.f38145f;
        }

        @AbstractC21186d
        /* renamed from: g */
        public final Bitmap m34499g() {
            Bitmap bitmap = this.f38147h;
            if (bitmap != null) {
                return bitmap;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Canvas m34505a(int i, int i2) {
            if (this.f38146g == null) {
                this.f38147h = Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
            }
            return new Canvas(this.f38147h);
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m10020e = {"Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer$PathCache;", "", "()V", "cache", "Ljava/util/HashMap;", "Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity;", "Landroid/graphics/Path;", "Lkotlin/collections/HashMap;", "canvasHeight", "", "canvasWidth", "buildPath", "shape", "onSizeChanged", "", "canvas", "Landroid/graphics/Canvas;", "library_release"})
    /* renamed from: com.opensource.svgaplayer.a.b$a */
    /* loaded from: classes4.dex */
    public static final class C11156a {

        /* renamed from: a */
        private int f38137a;

        /* renamed from: b */
        private int f38138b;

        /* renamed from: c */
        private final HashMap<SVGAVideoShapeEntity, Path> f38139c = new HashMap<>();

        /* renamed from: a */
        public final void m34508a(@AbstractC21186d Canvas canvas) {
            C19563ae.m10736f(canvas, "canvas");
            if (!(this.f38137a == canvas.getWidth() && this.f38138b == canvas.getHeight())) {
                this.f38139c.clear();
            }
            this.f38137a = canvas.getWidth();
            this.f38138b = canvas.getHeight();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Path m34507a(@AbstractC21186d SVGAVideoShapeEntity shape) {
            C19563ae.m10736f(shape, "shape");
            if (!this.f38139c.containsKey(shape)) {
                Path path = new Path();
                path.set(shape.m34448f());
                this.f38139c.put(shape, path);
            }
            Path path2 = this.f38139c.get(shape);
            if (path2 == null) {
                C19563ae.m10770a();
            }
            return path2;
        }
    }
}
