package master.flame.danmaku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.HashMap;
import java.util.Map;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.C19914r;
import master.flame.danmaku.danmaku.model.android.C19878a;

/* renamed from: master.flame.danmaku.danmaku.model.android.i */
/* loaded from: classes.dex */
public class C19888i extends AbstractC19880b {

    /* renamed from: a */
    private static final Map<Float, Float> f60848a = new HashMap();

    /* renamed from: a */
    protected void m8939a(AbstractC19894d dVar, Canvas canvas, float f, float f2) {
    }

    /* renamed from: a */
    protected Float m8938a(AbstractC19894d dVar, Paint paint) {
        Float valueOf = Float.valueOf(paint.getTextSize());
        Float f = f60848a.get(valueOf);
        if (f != null) {
            return f;
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        Float valueOf2 = Float.valueOf((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading);
        f60848a.put(valueOf, valueOf2);
        return valueOf2;
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void measure(AbstractC19894d dVar, TextPaint textPaint, boolean z) {
        String[] strArr;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (dVar.f60887n == null) {
            if (dVar.f60886m != null) {
                f = textPaint.measureText(dVar.f60886m.toString());
                valueOf = m8938a(dVar, textPaint);
            }
            dVar.f60899z = f;
            dVar.f60862A = valueOf.floatValue();
            return;
        }
        Float a = m8938a(dVar, textPaint);
        for (String str : dVar.f60887n) {
            if (str.length() > 0) {
                f = Math.max(textPaint.measureText(str), f);
            }
        }
        dVar.f60899z = f;
        dVar.f60862A = dVar.f60887n.length * a.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo8937a(AbstractC19894d dVar, String str, Canvas canvas, float f, float f2, Paint paint) {
        if (str != null) {
            canvas.drawText(str, f, f2, paint);
        } else {
            canvas.drawText(dVar.f60886m.toString(), f, f2, paint);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo8936a(AbstractC19894d dVar, String str, Canvas canvas, float f, float f2, TextPaint textPaint, boolean z) {
        if (z && (dVar instanceof C19914r)) {
            textPaint.setAlpha(255);
        }
        if (str != null) {
            canvas.drawText(str, f, f2, textPaint);
        } else {
            canvas.drawText(dVar.f60886m.toString(), f, f2, textPaint);
        }
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void clearCaches() {
        f60848a.clear();
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void drawDanmaku(AbstractC19894d dVar, Canvas canvas, float f, float f2, boolean z, C19878a.C19879a aVar) {
        float f3;
        float f4;
        String[] strArr;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9 = f + dVar.f60897x;
        float f10 = f2 + dVar.f60897x;
        if (dVar.f60896w != 0) {
            f9 += 4.0f;
            f10 += 4.0f;
        }
        float f11 = f9;
        float f12 = f10;
        aVar.m8988b(z);
        TextPaint a = aVar.m8995a(dVar, z);
        m8939a(dVar, canvas, f, f2);
        boolean z2 = true;
        if (dVar.f60887n != null) {
            String[] strArr2 = dVar.f60887n;
            if (strArr2.length == 1) {
                if (aVar.m8998a(dVar)) {
                    aVar.m8996a(dVar, (Paint) a, true);
                    float ascent = f12 - a.ascent();
                    if (aVar.f60774j) {
                        f8 = aVar.f60769e + f11;
                        f7 = ascent + aVar.f60770f;
                    } else {
                        f7 = ascent;
                        f8 = f11;
                    }
                    mo8937a(dVar, strArr2[0], canvas, f8, f7, a);
                }
                aVar.m8996a(dVar, (Paint) a, false);
                mo8936a(dVar, strArr2[0], canvas, f11, f12 - a.ascent(), a, z);
            } else {
                float length = (dVar.f60862A - (dVar.f60897x * 2)) / strArr2.length;
                int i2 = 0;
                while (i2 < strArr2.length) {
                    if (strArr2[i2] == null || strArr2[i2].length() == 0) {
                        i = i2;
                        strArr = strArr2;
                    } else {
                        if (aVar.m8998a(dVar)) {
                            aVar.m8996a(dVar, a, z2);
                            float ascent2 = ((i2 * length) + f12) - a.ascent();
                            if (aVar.f60774j) {
                                f6 = aVar.f60769e + f11;
                                f5 = ascent2 + aVar.f60770f;
                            } else {
                                f5 = ascent2;
                                f6 = f11;
                            }
                            i = i2;
                            mo8937a(dVar, strArr2[i2], canvas, f6, f5, a);
                        } else {
                            i = i2;
                        }
                        aVar.m8996a(dVar, (Paint) a, false);
                        strArr = strArr2;
                        mo8936a(dVar, strArr2[i], canvas, f11, ((i * length) + f12) - a.ascent(), a, z);
                    }
                    i2 = i + 1;
                    strArr2 = strArr;
                    z2 = true;
                }
            }
        } else {
            if (aVar.m8998a(dVar)) {
                aVar.m8996a(dVar, (Paint) a, true);
                float ascent3 = f12 - a.ascent();
                if (aVar.f60774j) {
                    f4 = aVar.f60769e + f11;
                    f3 = ascent3 + aVar.f60770f;
                } else {
                    f3 = ascent3;
                    f4 = f11;
                }
                mo8937a(dVar, null, canvas, f4, f3, a);
            }
            aVar.m8996a(dVar, (Paint) a, false);
            mo8936a(dVar, null, canvas, f11, f12 - a.ascent(), a, z);
        }
        if (dVar.f60894u != 0) {
            Paint c = aVar.m8985c(dVar);
            float f13 = (f2 + dVar.f60862A) - aVar.f60768c;
            canvas.drawLine(f, f13, f + dVar.f60899z, f13, c);
        }
        if (dVar.f60896w != 0) {
            canvas.drawRect(f, f2, f + dVar.f60899z, f2 + dVar.f60862A, aVar.m8989b(dVar));
        }
    }
}
