package androidx.core.content.p005d;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p028g.C0998c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.core.content.d.d */
/* loaded from: classes.dex */
public final class C0463d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.content.d.d$a */
    /* loaded from: classes.dex */
    public static final class C0464a {

        /* renamed from: a */
        final int[] f2802a;

        /* renamed from: b */
        final float[] f2803b;

        C0464a(int i, int i2) {
            this.f2802a = new int[]{i, i2};
            this.f2803b = new float[]{0.0f, 1.0f};
        }

        C0464a(int i, int i2, int i3) {
            this.f2802a = new int[]{i, i2, i3};
            this.f2803b = new float[]{0.0f, 0.5f, 1.0f};
        }

        C0464a(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f2802a = new int[size];
            this.f2803b = new float[size];
            for (int i = 0; i < size; i++) {
                this.f2802a[i] = list.get(i).intValue();
                this.f2803b[i] = list2.get(i).floatValue();
            }
        }
    }

    /* renamed from: a */
    private static C0464a m2513a(C0464a c0464a, int i, int i2, boolean z, int i3) {
        return c0464a != null ? c0464a : z ? new C0464a(i, i3, i2) : new C0464a(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Shader m2514b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray m2543k = C0473g.m2543k(resources, theme, attributeSet, C0998c.f5495w);
        float m2538f = C0473g.m2538f(m2543k, xmlPullParser, "startX", C0998c.f5466F, 0.0f);
        float m2538f2 = C0473g.m2538f(m2543k, xmlPullParser, "startY", C0998c.f5467G, 0.0f);
        float m2538f3 = C0473g.m2538f(m2543k, xmlPullParser, "endX", C0998c.f5468H, 0.0f);
        float m2538f4 = C0473g.m2538f(m2543k, xmlPullParser, "endY", C0998c.f5469I, 0.0f);
        float m2538f5 = C0473g.m2538f(m2543k, xmlPullParser, "centerX", C0998c.f5461A, 0.0f);
        float m2538f6 = C0473g.m2538f(m2543k, xmlPullParser, "centerY", C0998c.f5462B, 0.0f);
        int m2539g = C0473g.m2539g(m2543k, xmlPullParser, "type", C0998c.f5498z, 0);
        int m2534b = C0473g.m2534b(m2543k, xmlPullParser, "startColor", C0998c.f5496x, 0);
        boolean m2542j = C0473g.m2542j(xmlPullParser, "centerColor");
        int m2534b2 = C0473g.m2534b(m2543k, xmlPullParser, "centerColor", C0998c.f5465E, 0);
        int m2534b3 = C0473g.m2534b(m2543k, xmlPullParser, "endColor", C0998c.f5497y, 0);
        int m2539g2 = C0473g.m2539g(m2543k, xmlPullParser, "tileMode", C0998c.f5464D, 0);
        float m2538f7 = C0473g.m2538f(m2543k, xmlPullParser, "gradientRadius", C0998c.f5463C, 0.0f);
        m2543k.recycle();
        C0464a m2513a = m2513a(m2515c(resources, xmlPullParser, attributeSet, theme), m2534b, m2534b3, m2542j, m2534b2);
        if (m2539g != 1) {
            return m2539g != 2 ? new LinearGradient(m2538f, m2538f2, m2538f3, m2538f4, m2513a.f2802a, m2513a.f2803b, m2516d(m2539g2)) : new SweepGradient(m2538f5, m2538f6, m2513a.f2802a, m2513a.f2803b);
        } else if (m2538f7 <= 0.0f) {
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        } else {
            return new RadialGradient(m2538f5, m2538f6, m2538f7, m2513a.f2802a, m2513a.f2803b, m2516d(m2539g2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C0464a m2515c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            } else if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray m2543k = C0473g.m2543k(resources, theme, attributeSet, C0998c.f5470J);
                int i = C0998c.f5471K;
                boolean hasValue = m2543k.hasValue(i);
                int i2 = C0998c.f5472L;
                boolean hasValue2 = m2543k.hasValue(i2);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color = m2543k.getColor(i, 0);
                float f = m2543k.getFloat(i2, 0.0f);
                m2543k.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f));
            }
        }
        if (arrayList2.size() > 0) {
            return new C0464a(arrayList2, arrayList);
        }
        return null;
    }

    /* renamed from: d */
    private static Shader.TileMode m2516d(int i) {
        return i != 1 ? i != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }
}
