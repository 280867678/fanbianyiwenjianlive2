package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.C0236R;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class GradientColorInflaterCompat {
    /* renamed from: a */
    public static Shader m40087a(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("gradient")) {
            TypedArray a = TypedArrayUtils.m40068a(resources, theme, attributeSet, C0236R.styleable.GradientColor);
            float a2 = TypedArrayUtils.m40064a(a, xmlPullParser, "startX", C0236R.styleable.GradientColor_android_startX, 0.0f);
            float a3 = TypedArrayUtils.m40064a(a, xmlPullParser, "startY", C0236R.styleable.GradientColor_android_startY, 0.0f);
            float a4 = TypedArrayUtils.m40064a(a, xmlPullParser, "endX", C0236R.styleable.GradientColor_android_endX, 0.0f);
            float a5 = TypedArrayUtils.m40064a(a, xmlPullParser, "endY", C0236R.styleable.GradientColor_android_endY, 0.0f);
            float a6 = TypedArrayUtils.m40064a(a, xmlPullParser, "centerX", C0236R.styleable.GradientColor_android_centerX, 0.0f);
            float a7 = TypedArrayUtils.m40064a(a, xmlPullParser, "centerY", C0236R.styleable.GradientColor_android_centerY, 0.0f);
            int b = TypedArrayUtils.m40058b(a, xmlPullParser, "type", C0236R.styleable.GradientColor_android_type, 0);
            int a8 = TypedArrayUtils.m40063a(a, xmlPullParser, "startColor", C0236R.styleable.GradientColor_android_startColor, 0);
            boolean a9 = TypedArrayUtils.m40060a(xmlPullParser, "centerColor");
            int a10 = TypedArrayUtils.m40063a(a, xmlPullParser, "centerColor", C0236R.styleable.GradientColor_android_centerColor, 0);
            int a11 = TypedArrayUtils.m40063a(a, xmlPullParser, "endColor", C0236R.styleable.GradientColor_android_endColor, 0);
            int b2 = TypedArrayUtils.m40058b(a, xmlPullParser, "tileMode", C0236R.styleable.GradientColor_android_tileMode, 0);
            float a12 = TypedArrayUtils.m40064a(a, xmlPullParser, "gradientRadius", C0236R.styleable.GradientColor_android_gradientRadius, 0.0f);
            a.recycle();
            ColorStops a13 = m40086a(m40085b(resources, xmlPullParser, attributeSet, theme), a8, a11, a9, a10);
            if (b != 1) {
                if (b != 2) {
                    return new LinearGradient(a2, a3, a4, a5, a13.f3223a, a13.f3224b, m40088a(b2));
                }
                return new SweepGradient(a6, a7, a13.f3223a, a13.f3224b);
            } else if (a12 > 0.0f) {
                return new RadialGradient(a6, a7, a12, a13.f3223a, a13.f3224b, m40088a(b2));
            } else {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0084, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r9.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.core.content.res.GradientColorInflaterCompat.ColorStops m40085b(@androidx.annotation.NonNull android.content.res.Resources r8, @androidx.annotation.NonNull org.xmlpull.v1.XmlPullParser r9, @androidx.annotation.NonNull android.util.AttributeSet r10, @androidx.annotation.Nullable android.content.res.Resources.Theme r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            int r0 = r9.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L12:
            int r3 = r9.next()
            if (r3 == r1) goto L85
            int r5 = r9.getDepth()
            if (r5 >= r0) goto L21
            r6 = 3
            if (r3 == r6) goto L85
        L21:
            r6 = 2
            if (r3 == r6) goto L25
            goto L12
        L25:
            if (r5 > r0) goto L12
            java.lang.String r3 = r9.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L34
            goto L12
        L34:
            int[] r3 = androidx.core.C0236R.styleable.GradientColorItem
            android.content.res.TypedArray r3 = androidx.core.content.res.TypedArrayUtils.m40068a(r8, r11, r10, r3)
            int r5 = androidx.core.C0236R.styleable.GradientColorItem_android_color
            boolean r5 = r3.hasValue(r5)
            int r6 = androidx.core.C0236R.styleable.GradientColorItem_android_offset
            boolean r6 = r3.hasValue(r6)
            if (r5 == 0) goto L6a
            if (r6 == 0) goto L6a
            int r5 = androidx.core.C0236R.styleable.GradientColorItem_android_color
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            int r6 = androidx.core.C0236R.styleable.GradientColorItem_android_offset
            r7 = 0
            float r6 = r3.getFloat(r6, r7)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L12
        L6a:
            org.xmlpull.v1.XmlPullParserException r8 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r9 = r9.getPositionDescription()
            r10.append(r9)
            java.lang.String r9 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.<init>(r9)
            throw r8
        L85:
            int r8 = r4.size()
            if (r8 <= 0) goto L91
            androidx.core.content.res.GradientColorInflaterCompat$ColorStops r8 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops
            r8.<init>(r4, r2)
            return r8
        L91:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GradientColorInflaterCompat.m40085b(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):androidx.core.content.res.GradientColorInflaterCompat$ColorStops");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ColorStops {

        /* renamed from: a */
        public final int[] f3223a;

        /* renamed from: b */
        public final float[] f3224b;

        public ColorStops(@NonNull List<Integer> list, @NonNull List<Float> list2) {
            int size = list.size();
            this.f3223a = new int[size];
            this.f3224b = new float[size];
            for (int i = 0; i < size; i++) {
                this.f3223a[i] = list.get(i).intValue();
                this.f3224b[i] = list2.get(i).floatValue();
            }
        }

        public ColorStops(@ColorInt int i, @ColorInt int i2) {
            this.f3223a = new int[]{i, i2};
            this.f3224b = new float[]{0.0f, 1.0f};
        }

        public ColorStops(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
            this.f3223a = new int[]{i, i2, i3};
            this.f3224b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }

    /* renamed from: a */
    public static ColorStops m40086a(@Nullable ColorStops colorStops, @ColorInt int i, @ColorInt int i2, boolean z, @ColorInt int i3) {
        if (colorStops != null) {
            return colorStops;
        }
        if (z) {
            return new ColorStops(i, i3, i2);
        }
        return new ColorStops(i, i2);
    }

    /* renamed from: a */
    public static Shader.TileMode m40088a(int i) {
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i != 2) {
            return Shader.TileMode.CLAMP;
        }
        return Shader.TileMode.MIRROR;
    }
}
