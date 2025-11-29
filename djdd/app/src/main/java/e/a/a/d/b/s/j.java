package e.a.a.d.b.s;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import e.a.a.d.b.d;
import e.a.a.d.b.r;
import e.a.a.d.b.s.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SimpleTextCacheStuffer.java */
/* loaded from: classes.dex */
public class j extends b {

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Float, Float> f11325b = new HashMap();

    protected Float a(d dVar, Paint paint) {
        Float valueOf = Float.valueOf(paint.getTextSize());
        Float f2 = f11325b.get(valueOf);
        if (f2 != null) {
            return f2;
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        Float valueOf2 = Float.valueOf((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading);
        f11325b.put(valueOf, valueOf2);
        return valueOf2;
    }

    protected void a(d dVar, Canvas canvas, float f2, float f3) {
    }

    @Override // e.a.a.d.b.s.b
    public void a(d dVar, TextPaint textPaint, boolean z) {
        String[] strArr;
        float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
        Float valueOf = Float.valueOf((float) CropImageView.DEFAULT_ASPECT_RATIO);
        if (dVar.f11212d == null) {
            CharSequence charSequence = dVar.f11211c;
            if (charSequence != null) {
                f2 = textPaint.measureText(charSequence.toString());
                valueOf = a(dVar, textPaint);
            }
            dVar.p = f2;
            dVar.q = valueOf.floatValue();
            return;
        }
        Float a2 = a(dVar, textPaint);
        for (String str : dVar.f11212d) {
            if (str.length() > 0) {
                f2 = Math.max(textPaint.measureText(str), f2);
            }
        }
        dVar.p = f2;
        dVar.q = dVar.f11212d.length * a2.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(d dVar, String str, Canvas canvas, float f2, float f3, Paint paint) {
        if (str != null) {
            canvas.drawText(str, f2, f3, paint);
        } else {
            canvas.drawText(dVar.f11211c.toString(), f2, f3, paint);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(d dVar, String str, Canvas canvas, float f2, float f3, TextPaint textPaint, boolean z) {
        if (z && (dVar instanceof r)) {
            textPaint.setAlpha(ISdkLite.REGION_UNSET);
        }
        if (str != null) {
            canvas.drawText(str, f2, f3, textPaint);
        } else {
            canvas.drawText(dVar.f11211c.toString(), f2, f3, textPaint);
        }
    }

    @Override // e.a.a.d.b.s.b
    public void a() {
        f11325b.clear();
    }

    @Override // e.a.a.d.b.s.b
    public void a(d dVar, Canvas canvas, float f2, float f3, boolean z, a.C0318a aVar) {
        float f4;
        float f5;
        int i2;
        float f6;
        float f7;
        float f8;
        float f9;
        int i3 = dVar.n;
        float f10 = f2 + i3;
        float f11 = f3 + i3;
        if (dVar.m != 0) {
            f10 += 4.0f;
            f11 += 4.0f;
        }
        aVar.a(z);
        TextPaint a2 = aVar.a(dVar, z);
        a(dVar, canvas, f2, f3);
        String[] strArr = dVar.f11212d;
        boolean z2 = true;
        boolean z3 = false;
        if (strArr == null) {
            if (aVar.c(dVar)) {
                aVar.a(dVar, (Paint) a2, true);
                float ascent = f11 - a2.ascent();
                if (aVar.s) {
                    f5 = aVar.f11269k + f10;
                    f4 = ascent + aVar.l;
                } else {
                    f4 = ascent;
                    f5 = f10;
                }
                a(dVar, (String) null, canvas, f5, f4, a2);
            }
            aVar.a(dVar, (Paint) a2, false);
            a(dVar, null, canvas, f10, f11 - a2.ascent(), a2, z);
        } else if (strArr.length == 1) {
            if (aVar.c(dVar)) {
                aVar.a(dVar, (Paint) a2, true);
                float ascent2 = f11 - a2.ascent();
                if (aVar.s) {
                    f9 = aVar.f11269k + f10;
                    f8 = ascent2 + aVar.l;
                } else {
                    f8 = ascent2;
                    f9 = f10;
                }
                a(dVar, strArr[0], canvas, f9, f8, a2);
            }
            aVar.a(dVar, (Paint) a2, false);
            a(dVar, strArr[0], canvas, f10, f11 - a2.ascent(), a2, z);
        } else {
            float length = (dVar.q - (dVar.n * 2)) / strArr.length;
            int i4 = 0;
            while (i4 < strArr.length) {
                if (strArr[i4] == null || strArr[i4].length() == 0) {
                    i2 = i4;
                } else {
                    if (aVar.c(dVar)) {
                        aVar.a(dVar, a2, z2);
                        float ascent3 = ((i4 * length) + f11) - a2.ascent();
                        if (aVar.s) {
                            f7 = aVar.f11269k + f10;
                            f6 = ascent3 + aVar.l;
                        } else {
                            f6 = ascent3;
                            f7 = f10;
                        }
                        i2 = i4;
                        a(dVar, strArr[i4], canvas, f7, f6, a2);
                    } else {
                        i2 = i4;
                    }
                    aVar.a(dVar, a2, z3);
                    a(dVar, strArr[i2], canvas, f10, ((i2 * length) + f11) - a2.ascent(), a2, z);
                }
                i4 = i2 + 1;
                z3 = false;
                z2 = true;
            }
        }
        if (dVar.f11219k != 0) {
            Paint b2 = aVar.b(dVar);
            float f12 = (f3 + dVar.q) - aVar.f11266h;
            canvas.drawLine(f2, f12, f2 + dVar.p, f12, b2);
        }
        if (dVar.m != 0) {
            canvas.drawRect(f2, f3, f2 + dVar.p, f3 + dVar.q, aVar.a(dVar));
        }
    }
}
