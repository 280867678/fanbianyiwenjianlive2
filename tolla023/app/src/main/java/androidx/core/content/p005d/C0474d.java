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
import p006b.p028g.C1024c;

/* renamed from: androidx.core.content.d.d */
/* loaded from: classes.dex */
final class C0474d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.content.d.d$a */
    /* loaded from: classes.dex */
    public static final class C0475a {

        /* renamed from: a */
        final int[] f2802a;

        /* renamed from: b */
        final float[] f2803b;

        C0475a(int i, int i2) {
            this.f2802a = new int[]{i, i2};
            this.f2803b = new float[]{0.0f, 1.0f};
        }

        C0475a(int i, int i2, int i3) {
            this.f2802a = new int[]{i, i2, i3};
            this.f2803b = new float[]{0.0f, 0.5f, 1.0f};
        }

        C0475a(List<Integer> list, List<Float> list2) {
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
    private static C0475a m25635a(C0475a c0475a, int i, int i2, boolean z, int i3) {
        return c0475a != null ? c0475a : z ? new C0475a(i, i3, i2) : new C0475a(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Shader m25634b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray m25607k = C0484g.m25607k(resources, theme, attributeSet, C1024c.f5486w);
        float m25612f = C0484g.m25612f(m25607k, xmlPullParser, "startX", C1024c.f5457F, 0.0f);
        float m25612f2 = C0484g.m25612f(m25607k, xmlPullParser, "startY", C1024c.f5458G, 0.0f);
        float m25612f3 = C0484g.m25612f(m25607k, xmlPullParser, "endX", C1024c.f5459H, 0.0f);
        float m25612f4 = C0484g.m25612f(m25607k, xmlPullParser, "endY", C1024c.f5460I, 0.0f);
        float m25612f5 = C0484g.m25612f(m25607k, xmlPullParser, "centerX", C1024c.f5452A, 0.0f);
        float m25612f6 = C0484g.m25612f(m25607k, xmlPullParser, "centerY", C1024c.f5453B, 0.0f);
        int m25611g = C0484g.m25611g(m25607k, xmlPullParser, "type", C1024c.f5489z, 0);
        int m25616b = C0484g.m25616b(m25607k, xmlPullParser, "startColor", C1024c.f5487x, 0);
        boolean m25608j = C0484g.m25608j(xmlPullParser, "centerColor");
        int m25616b2 = C0484g.m25616b(m25607k, xmlPullParser, "centerColor", C1024c.f5456E, 0);
        int m25616b3 = C0484g.m25616b(m25607k, xmlPullParser, "endColor", C1024c.f5488y, 0);
        int m25611g2 = C0484g.m25611g(m25607k, xmlPullParser, "tileMode", C1024c.f5455D, 0);
        float m25612f7 = C0484g.m25612f(m25607k, xmlPullParser, "gradientRadius", C1024c.f5454C, 0.0f);
        m25607k.recycle();
        C0475a m25635a = m25635a(m25633c(resources, xmlPullParser, attributeSet, theme), m25616b, m25616b3, m25608j, m25616b2);
        if (m25611g != 1) {
            return m25611g != 2 ? new LinearGradient(m25612f, m25612f2, m25612f3, m25612f4, m25635a.f2802a, m25635a.f2803b, m25632d(m25611g2)) : new SweepGradient(m25612f5, m25612f6, m25635a.f2802a, m25635a.f2803b);
        } else if (m25612f7 <= 0.0f) {
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        } else {
            return new RadialGradient(m25612f5, m25612f6, m25612f7, m25635a.f2802a, m25635a.f2803b, m25632d(m25611g2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C0475a m25633c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            } else if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray m25607k = C0484g.m25607k(resources, theme, attributeSet, C1024c.f5461J);
                int i = C1024c.f5462K;
                boolean hasValue = m25607k.hasValue(i);
                int i2 = C1024c.f5463L;
                boolean hasValue2 = m25607k.hasValue(i2);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color = m25607k.getColor(i, 0);
                float f = m25607k.getFloat(i2, 0.0f);
                m25607k.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f));
            }
        }
        if (arrayList2.size() > 0) {
            return new C0475a(arrayList2, arrayList);
        }
        return null;
    }

    /* renamed from: d */
    private static Shader.TileMode m25632d(int i) {
        return i != 1 ? i != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }
}
