package p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.HashMap;
import java.util.Map;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.SpecialDanmaku;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.AndroidDisplayer;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.i */
/* loaded from: classes2.dex */
public class SimpleTextCacheStuffer extends BaseCacheStuffer {

    /* renamed from: b */
    public static final Map<Float, Float> f19489b = new HashMap();

    /* renamed from: a */
    public Float m2311a(BaseDanmaku dVar, Paint paint) {
        Float valueOf = Float.valueOf(paint.getTextSize());
        Float f = f19489b.get(valueOf);
        if (f != null) {
            return f;
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        Float valueOf2 = Float.valueOf((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading);
        f19489b.put(valueOf, valueOf2);
        return valueOf2;
    }

    /* renamed from: a */
    public void m2312a(BaseDanmaku dVar, Canvas canvas, float f, float f2) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.BaseCacheStuffer
    /* renamed from: a */
    public void mo2302a(BaseDanmaku dVar, TextPaint textPaint, boolean z) {
        String[] strArr;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (dVar.f19325d == null) {
            CharSequence charSequence = dVar.f19324c;
            if (charSequence != null) {
                f = textPaint.measureText(charSequence.toString());
                valueOf = m2311a(dVar, textPaint);
            }
            dVar.f19336o = f;
            dVar.f19337p = valueOf.floatValue();
            return;
        }
        Float a = m2311a(dVar, textPaint);
        for (String str : dVar.f19325d) {
            if (str.length() > 0) {
                f = Math.max(textPaint.measureText(str), f);
            }
        }
        dVar.f19336o = f;
        dVar.f19337p = dVar.f19325d.length * a.floatValue();
    }

    /* renamed from: a */
    public void m2310a(BaseDanmaku dVar, String str, Canvas canvas, float f, float f2, Paint paint) {
        if (str != null) {
            canvas.drawText(str, f, f2, paint);
        } else {
            canvas.drawText(dVar.f19324c.toString(), f, f2, paint);
        }
    }

    /* renamed from: a */
    public void m2309a(BaseDanmaku dVar, String str, Canvas canvas, float f, float f2, TextPaint textPaint, boolean z) {
        if (z && (dVar instanceof SpecialDanmaku)) {
            textPaint.setAlpha(255);
        }
        if (str != null) {
            canvas.drawText(str, f, f2, textPaint);
        } else {
            canvas.drawText(dVar.f19324c.toString(), f, f2, textPaint);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.BaseCacheStuffer
    /* renamed from: a */
    public void mo2308a() {
        f19489b.clear();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.BaseCacheStuffer
    /* renamed from: a */
    public void mo2303a(BaseDanmaku dVar, Canvas canvas, float f, float f2, boolean z, AndroidDisplayer.C5867a aVar) {
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        int i2 = dVar.f19334m;
        float f9 = f + i2;
        float f10 = f2 + i2;
        if (dVar.f19333l != 0) {
            f9 += 4.0f;
            f10 += 4.0f;
        }
        aVar.m2367a(z);
        TextPaint a = aVar.m2369a(dVar, z);
        m2312a(dVar, canvas, f, f2);
        String[] strArr = dVar.f19325d;
        boolean z2 = true;
        boolean z3 = false;
        if (strArr == null) {
            if (aVar.m2362c(dVar)) {
                aVar.m2370a(dVar, a, true);
                float ascent = f10 - a.ascent();
                if (aVar.f19439s) {
                    f4 = aVar.f19431k + f9;
                    f3 = ascent + aVar.f19432l;
                } else {
                    f3 = ascent;
                    f4 = f9;
                }
                m2310a(dVar, (String) null, canvas, f4, f3, a);
            }
            aVar.m2370a(dVar, a, false);
            m2309a(dVar, null, canvas, f9, f10 - a.ascent(), a, z);
        } else if (strArr.length == 1) {
            if (aVar.m2362c(dVar)) {
                aVar.m2370a(dVar, a, true);
                float ascent2 = f10 - a.ascent();
                if (aVar.f19439s) {
                    f8 = aVar.f19431k + f9;
                    f7 = ascent2 + aVar.f19432l;
                } else {
                    f7 = ascent2;
                    f8 = f9;
                }
                m2310a(dVar, strArr[0], canvas, f8, f7, a);
            }
            aVar.m2370a(dVar, a, false);
            m2309a(dVar, strArr[0], canvas, f9, f10 - a.ascent(), a, z);
        } else {
            float length = (dVar.f19337p - (dVar.f19334m * 2)) / strArr.length;
            int i3 = 0;
            while (i3 < strArr.length) {
                if (strArr[i3] == null || strArr[i3].length() == 0) {
                    i = i3;
                } else {
                    if (aVar.m2362c(dVar)) {
                        aVar.m2370a(dVar, a, z2);
                        float ascent3 = ((i3 * length) + f10) - a.ascent();
                        if (aVar.f19439s) {
                            f6 = aVar.f19431k + f9;
                            f5 = ascent3 + aVar.f19432l;
                        } else {
                            f5 = ascent3;
                            f6 = f9;
                        }
                        i = i3;
                        m2310a(dVar, strArr[i3], canvas, f6, f5, a);
                    } else {
                        i = i3;
                    }
                    aVar.m2370a(dVar, a, z3);
                    m2309a(dVar, strArr[i], canvas, f9, ((i * length) + f10) - a.ascent(), a, z);
                }
                i3 = i + 1;
                z3 = false;
                z2 = true;
            }
        }
        if (dVar.f19331j != 0) {
            Paint b = aVar.m2365b(dVar);
            float f11 = (f2 + dVar.f19337p) - aVar.f19428h;
            canvas.drawLine(f, f11, f + dVar.f19336o, f11, b);
        }
        if (dVar.f19333l != 0) {
            canvas.drawRect(f, f2, f + dVar.f19336o, f2 + dVar.f19337p, aVar.m2372a(dVar));
        }
    }
}
