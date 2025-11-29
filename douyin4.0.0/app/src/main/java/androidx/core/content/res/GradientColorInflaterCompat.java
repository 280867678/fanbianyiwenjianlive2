package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.C0440R;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.content.res.d */
/* loaded from: classes.dex */
public final class GradientColorInflaterCompat {

    /* renamed from: a */
    private static final int f4706a = 0;

    /* renamed from: b */
    private static final int f4707b = 1;

    /* renamed from: c */
    private static final int f4708c = 2;

    private GradientColorInflaterCompat() {
    }

    /* renamed from: a */
    static Shader m39621a(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m39620a(resources, xmlPullParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Shader m39620a(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("gradient")) {
            TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, C0440R.styleable.GradientColor);
            float a2 = TypedArrayUtils.m39585a(a, xmlPullParser, "startX", C0440R.styleable.GradientColor_android_startX, 0.0f);
            float a3 = TypedArrayUtils.m39585a(a, xmlPullParser, "startY", C0440R.styleable.GradientColor_android_startY, 0.0f);
            float a4 = TypedArrayUtils.m39585a(a, xmlPullParser, "endX", C0440R.styleable.GradientColor_android_endX, 0.0f);
            float a5 = TypedArrayUtils.m39585a(a, xmlPullParser, "endY", C0440R.styleable.GradientColor_android_endY, 0.0f);
            float a6 = TypedArrayUtils.m39585a(a, xmlPullParser, "centerX", C0440R.styleable.GradientColor_android_centerX, 0.0f);
            float a7 = TypedArrayUtils.m39585a(a, xmlPullParser, "centerY", C0440R.styleable.GradientColor_android_centerY, 0.0f);
            int a8 = TypedArrayUtils.m39584a(a, xmlPullParser, "type", C0440R.styleable.GradientColor_android_type, 0);
            int b = TypedArrayUtils.m39577b(a, xmlPullParser, "startColor", C0440R.styleable.GradientColor_android_startColor, 0);
            boolean a9 = TypedArrayUtils.m39581a(xmlPullParser, "centerColor");
            int b2 = TypedArrayUtils.m39577b(a, xmlPullParser, "centerColor", C0440R.styleable.GradientColor_android_centerColor, 0);
            int b3 = TypedArrayUtils.m39577b(a, xmlPullParser, "endColor", C0440R.styleable.GradientColor_android_endColor, 0);
            int a10 = TypedArrayUtils.m39584a(a, xmlPullParser, "tileMode", C0440R.styleable.GradientColor_android_tileMode, 0);
            float a11 = TypedArrayUtils.m39585a(a, xmlPullParser, "gradientRadius", C0440R.styleable.GradientColor_android_gradientRadius, 0.0f);
            a.recycle();
            C0519a a12 = m39619a(m39618b(resources, xmlPullParser, attributeSet, theme), b, b3, a9, b2);
            switch (a8) {
                case 1:
                    if (a11 > 0.0f) {
                        return new RadialGradient(a6, a7, a11, a12.f4709a, a12.f4710b, m39622a(a10));
                    }
                    throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
                case 2:
                    return new SweepGradient(a6, a7, a12.f4709a, a12.f4710b);
                default:
                    return new LinearGradient(a2, a3, a4, a5, a12.f4709a, a12.f4710b, m39622a(a10));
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
    private static androidx.core.content.res.GradientColorInflaterCompat.C0519a m39618b(@androidx.annotation.NonNull android.content.res.Resources r8, @androidx.annotation.NonNull org.xmlpull.v1.XmlPullParser r9, @androidx.annotation.NonNull android.util.AttributeSet r10, @androidx.annotation.Nullable android.content.res.Resources.Theme r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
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
            if (r3 == r1) goto L_0x0085
            int r5 = r9.getDepth()
            if (r5 >= r0) goto L_0x0021
            r6 = 3
            if (r3 == r6) goto L_0x0085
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
            int[] r3 = androidx.core.C0440R.styleable.GradientColorItem
            android.content.res.TypedArray r3 = androidx.core.content.res.TypedArrayUtils.m39592a(r8, r11, r10, r3)
            int r5 = androidx.core.C0440R.styleable.GradientColorItem_android_color
            boolean r5 = r3.hasValue(r5)
            int r6 = androidx.core.C0440R.styleable.GradientColorItem_android_offset
            boolean r6 = r3.hasValue(r6)
            if (r5 == 0) goto L_0x006a
            if (r6 == 0) goto L_0x006a
            int r5 = androidx.core.C0440R.styleable.GradientColorItem_android_color
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            int r6 = androidx.core.C0440R.styleable.GradientColorItem_android_offset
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
            java.lang.String r9 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.<init>(r9)
            throw r8
        L_0x0085:
            int r8 = r4.size()
            if (r8 <= 0) goto L_0x0091
            androidx.core.content.res.d$a r8 = new androidx.core.content.res.d$a
            r8.<init>(r4, r2)
            return r8
        L_0x0091:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GradientColorInflaterCompat.m39618b(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):androidx.core.content.res.d$a");
    }

    /* renamed from: a */
    private static C0519a m39619a(@Nullable C0519a aVar, @ColorInt int i, @ColorInt int i2, boolean z, @ColorInt int i3) {
        if (aVar != null) {
            return aVar;
        }
        if (z) {
            return new C0519a(i, i3, i2);
        }
        return new C0519a(i, i2);
    }

    /* renamed from: a */
    private static Shader.TileMode m39622a(int i) {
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
    /* renamed from: androidx.core.content.res.d$a */
    /* loaded from: classes.dex */
    public static final class C0519a {

        /* renamed from: a */
        final int[] f4709a;

        /* renamed from: b */
        final float[] f4710b;

        C0519a(@NonNull List<Integer> list, @NonNull List<Float> list2) {
            int size = list.size();
            this.f4709a = new int[size];
            this.f4710b = new float[size];
            for (int i = 0; i < size; i++) {
                this.f4709a[i] = list.get(i).intValue();
                this.f4710b[i] = list2.get(i).floatValue();
            }
        }

        C0519a(@ColorInt int i, @ColorInt int i2) {
            this.f4709a = new int[]{i, i2};
            this.f4710b = new float[]{0.0f, 1.0f};
        }

        C0519a(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
            this.f4709a = new int[]{i, i2, i3};
            this.f4710b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
