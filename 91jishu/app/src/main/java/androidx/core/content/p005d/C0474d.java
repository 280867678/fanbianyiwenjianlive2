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
import p006b.p028g.C1016c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.core.content.d.d */
/* loaded from: classes.dex */
public final class C0474d {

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
    private static C0475a m24600a(C0475a c0475a, int i, int i2, boolean z, int i3) {
        return c0475a != null ? c0475a : z ? new C0475a(i, i3, i2) : new C0475a(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Shader m24599b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1016c.f5501w);
        float m24577f = C0484g.m24577f(m24572k, xmlPullParser, "startX", C1016c.f5472F, 0.0f);
        float m24577f2 = C0484g.m24577f(m24572k, xmlPullParser, "startY", C1016c.f5473G, 0.0f);
        float m24577f3 = C0484g.m24577f(m24572k, xmlPullParser, "endX", C1016c.f5474H, 0.0f);
        float m24577f4 = C0484g.m24577f(m24572k, xmlPullParser, "endY", C1016c.f5475I, 0.0f);
        float m24577f5 = C0484g.m24577f(m24572k, xmlPullParser, "centerX", C1016c.f5467A, 0.0f);
        float m24577f6 = C0484g.m24577f(m24572k, xmlPullParser, "centerY", C1016c.f5468B, 0.0f);
        int m24576g = C0484g.m24576g(m24572k, xmlPullParser, "type", C1016c.f5504z, 0);
        int m24581b = C0484g.m24581b(m24572k, xmlPullParser, "startColor", C1016c.f5502x, 0);
        boolean m24573j = C0484g.m24573j(xmlPullParser, "centerColor");
        int m24581b2 = C0484g.m24581b(m24572k, xmlPullParser, "centerColor", C1016c.f5471E, 0);
        int m24581b3 = C0484g.m24581b(m24572k, xmlPullParser, "endColor", C1016c.f5503y, 0);
        int m24576g2 = C0484g.m24576g(m24572k, xmlPullParser, "tileMode", C1016c.f5470D, 0);
        float m24577f7 = C0484g.m24577f(m24572k, xmlPullParser, "gradientRadius", C1016c.f5469C, 0.0f);
        m24572k.recycle();
        C0475a m24600a = m24600a(m24598c(resources, xmlPullParser, attributeSet, theme), m24581b, m24581b3, m24573j, m24581b2);
        if (m24576g != 1) {
            return m24576g != 2 ? new LinearGradient(m24577f, m24577f2, m24577f3, m24577f4, m24600a.f2802a, m24600a.f2803b, m24597d(m24576g2)) : new SweepGradient(m24577f5, m24577f6, m24600a.f2802a, m24600a.f2803b);
        } else if (m24577f7 <= 0.0f) {
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        } else {
            return new RadialGradient(m24577f5, m24577f6, m24577f7, m24600a.f2802a, m24600a.f2803b, m24597d(m24576g2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C0475a m24598c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            } else if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1016c.f5476J);
                int i = C1016c.f5477K;
                boolean hasValue = m24572k.hasValue(i);
                int i2 = C1016c.f5478L;
                boolean hasValue2 = m24572k.hasValue(i2);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color = m24572k.getColor(i, 0);
                float f = m24572k.getFloat(i2, 0.0f);
                m24572k.recycle();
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
    private static Shader.TileMode m24597d(int i) {
        return i != 1 ? i != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }
}
