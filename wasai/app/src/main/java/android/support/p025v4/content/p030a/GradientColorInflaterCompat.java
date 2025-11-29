package android.support.p025v4.content.p030a;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.support.p008a.R;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.content.a.d */
/* loaded from: classes.dex */
public final class GradientColorInflaterCompat {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Shader m24429a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("gradient")) {
            TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, R.C0023d.GradientColor);
            float a2 = TypedArrayUtils.m24413a(a, xmlPullParser, "startX", R.C0023d.GradientColor_android_startX, 0.0f);
            float a3 = TypedArrayUtils.m24413a(a, xmlPullParser, "startY", R.C0023d.GradientColor_android_startY, 0.0f);
            float a4 = TypedArrayUtils.m24413a(a, xmlPullParser, "endX", R.C0023d.GradientColor_android_endX, 0.0f);
            float a5 = TypedArrayUtils.m24413a(a, xmlPullParser, "endY", R.C0023d.GradientColor_android_endY, 0.0f);
            float a6 = TypedArrayUtils.m24413a(a, xmlPullParser, "centerX", R.C0023d.GradientColor_android_centerX, 0.0f);
            float a7 = TypedArrayUtils.m24413a(a, xmlPullParser, "centerY", R.C0023d.GradientColor_android_centerY, 0.0f);
            int a8 = TypedArrayUtils.m24412a(a, xmlPullParser, "type", R.C0023d.GradientColor_android_type, 0);
            int b = TypedArrayUtils.m24408b(a, xmlPullParser, "startColor", R.C0023d.GradientColor_android_startColor, 0);
            boolean a9 = TypedArrayUtils.m24410a(xmlPullParser, "centerColor");
            int b2 = TypedArrayUtils.m24408b(a, xmlPullParser, "centerColor", R.C0023d.GradientColor_android_centerColor, 0);
            int b3 = TypedArrayUtils.m24408b(a, xmlPullParser, "endColor", R.C0023d.GradientColor_android_endColor, 0);
            int a10 = TypedArrayUtils.m24412a(a, xmlPullParser, "tileMode", R.C0023d.GradientColor_android_tileMode, 0);
            float a11 = TypedArrayUtils.m24413a(a, xmlPullParser, "gradientRadius", R.C0023d.GradientColor_android_gradientRadius, 0.0f);
            a.recycle();
            C0315a a12 = m24428a(m24427b(resources, xmlPullParser, attributeSet, theme), b, b3, a9, b2);
            switch (a8) {
                case 1:
                    if (a11 > 0.0f) {
                        return new RadialGradient(a6, a7, a11, a12.f1923a, a12.f1924b, m24430a(a10));
                    }
                    throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
                case 2:
                    return new SweepGradient(a6, a7, a12.f1923a, a12.f1924b);
                default:
                    return new LinearGradient(a2, a3, a4, a5, a12.f1923a, a12.f1924b, m24430a(a10));
            }
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0089, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r9.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.support.p025v4.content.p030a.GradientColorInflaterCompat.C0315a m24427b(android.content.res.Resources r8, org.xmlpull.v1.XmlPullParser r9, android.util.AttributeSet r10, android.content.res.Resources.Theme r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            int r0 = r9.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L_0x0012:
            int r3 = r9.next()
            if (r3 == r1) goto L_0x008a
            int r5 = r9.getDepth()
            if (r5 >= r0) goto L_0x0021
            r6 = 3
            if (r3 == r6) goto L_0x008a
        L_0x0021:
            r6 = 2
            if (r3 == r6) goto L_0x0025
            goto L_0x0012
        L_0x0025:
            if (r5 > r0) goto L_0x0012
            java.lang.String r3 = r9.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x0034
            goto L_0x0012
        L_0x0034:
            int[] r3 = android.support.p008a.R.C0023d.GradientColorItem
            android.content.res.TypedArray r3 = android.support.p025v4.content.p030a.TypedArrayUtils.m24416a(r8, r11, r10, r3)
            int r5 = android.support.p008a.R.C0023d.GradientColorItem_android_color
            boolean r5 = r3.hasValue(r5)
            int r6 = android.support.p008a.R.C0023d.GradientColorItem_android_offset
            boolean r6 = r3.hasValue(r6)
            if (r5 == 0) goto L_0x006a
            if (r6 == 0) goto L_0x006a
            int r5 = android.support.p008a.R.C0023d.GradientColorItem_android_color
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            int r6 = android.support.p008a.R.C0023d.GradientColorItem_android_offset
            r7 = 0
            float r6 = r3.getFloat(r6, r7)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L_0x0012
        L_0x006a:
            org.xmlpull.v1.XmlPullParserException r8 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r9 = r9.getPositionDescription()
            r10.append(r9)
            java.lang.String r9 = ": <item> tag requires a 'color' attribute and a 'offset' "
            r10.append(r9)
            java.lang.String r9 = "attribute!"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.<init>(r9)
            throw r8
        L_0x008a:
            int r8 = r4.size()
            if (r8 <= 0) goto L_0x0096
            android.support.v4.content.a.d$a r8 = new android.support.v4.content.a.d$a
            r8.<init>(r4, r2)
            return r8
        L_0x0096:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p025v4.content.p030a.GradientColorInflaterCompat.m24427b(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):android.support.v4.content.a.d$a");
    }

    /* renamed from: a */
    private static C0315a m24428a(C0315a aVar, int i, int i2, boolean z, int i3) {
        if (aVar != null) {
            return aVar;
        }
        if (z) {
            return new C0315a(i, i3, i2);
        }
        return new C0315a(i, i2);
    }

    /* renamed from: a */
    private static Shader.TileMode m24430a(int i) {
        switch (i) {
            case 1:
                return Shader.TileMode.REPEAT;
            case 2:
                return Shader.TileMode.MIRROR;
            default:
                return Shader.TileMode.CLAMP;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GradientColorInflaterCompat.java */
    /* renamed from: android.support.v4.content.a.d$a */
    /* loaded from: classes.dex */
    public static final class C0315a {

        /* renamed from: a */
        final int[] f1923a;

        /* renamed from: b */
        final float[] f1924b;

        C0315a(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f1923a = new int[size];
            this.f1924b = new float[size];
            for (int i = 0; i < size; i++) {
                this.f1923a[i] = list.get(i).intValue();
                this.f1924b[i] = list2.get(i).floatValue();
            }
        }

        C0315a(int i, int i2) {
            this.f1923a = new int[]{i, i2};
            this.f1924b = new float[]{0.0f, 1.0f};
        }

        C0315a(int i, int i2, int i3) {
            this.f1923a = new int[]{i, i2, i3};
            this.f1924b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
