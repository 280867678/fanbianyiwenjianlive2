package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Shader;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.content.res.b */
/* loaded from: classes.dex */
public final class ComplexColorCompat {

    /* renamed from: a */
    private static final String f4702a = "ComplexColorCompat";

    /* renamed from: b */
    private final Shader f4703b;

    /* renamed from: c */
    private final ColorStateList f4704c;

    /* renamed from: d */
    private int f4705d;

    private ComplexColorCompat(Shader shader, ColorStateList colorStateList, @ColorInt int i) {
        this.f4703b = shader;
        this.f4704c = colorStateList;
        this.f4705d = i;
    }

    /* renamed from: a */
    static ComplexColorCompat m39631a(@NonNull Shader shader) {
        return new ComplexColorCompat(shader, null, 0);
    }

    /* renamed from: a */
    static ComplexColorCompat m39633a(@NonNull ColorStateList colorStateList) {
        return new ComplexColorCompat(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ComplexColorCompat m39634a(@ColorInt int i) {
        return new ComplexColorCompat(null, null, i);
    }

    @Nullable
    /* renamed from: a */
    public Shader m39635a() {
        return this.f4703b;
    }

    @ColorInt
    /* renamed from: b */
    public int m39629b() {
        return this.f4705d;
    }

    /* renamed from: b */
    public void m39628b(@ColorInt int i) {
        this.f4705d = i;
    }

    /* renamed from: c */
    public boolean m39626c() {
        return this.f4703b != null;
    }

    /* renamed from: d */
    public boolean m39625d() {
        ColorStateList colorStateList;
        return this.f4703b == null && (colorStateList = this.f4704c) != null && colorStateList.isStateful();
    }

    /* renamed from: a */
    public boolean m39630a(int[] iArr) {
        if (m39625d()) {
            ColorStateList colorStateList = this.f4704c;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f4705d) {
                this.f4705d = colorForState;
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public boolean m39624e() {
        return m39626c() || this.f4705d != 0;
    }

    @Nullable
    /* renamed from: a */
    public static ComplexColorCompat m39632a(@NonNull Resources resources, @ColorRes int i, @Nullable Resources.Theme theme) {
        try {
            return m39627b(resources, i, theme);
        } catch (Exception e) {
            Log.e(f4702a, "Failed to inflate ComplexColor.", e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
        if (r1.equals("gradient") != false) goto L_0x003d;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    @androidx.annotation.NonNull
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.core.content.res.ComplexColorCompat m39627b(@androidx.annotation.NonNull android.content.res.Resources r6, @androidx.annotation.ColorRes int r7, @androidx.annotation.Nullable android.content.res.Resources.Theme r8) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
        /*
            android.content.res.XmlResourceParser r7 = r6.getXml(r7)
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r7)
        L_0x0008:
            int r1 = r7.next()
            r2 = 1
            r3 = 2
            if (r1 == r3) goto L_0x0013
            if (r1 == r2) goto L_0x0013
            goto L_0x0008
        L_0x0013:
            if (r1 != r3) goto L_0x0070
            java.lang.String r1 = r7.getName()
            r3 = -1
            int r4 = r1.hashCode()
            r5 = 89650992(0x557f730, float:1.01546526E-35)
            if (r4 == r5) goto L_0x0033
            r2 = 1191572447(0x4705f3df, float:34291.87)
            if (r4 == r2) goto L_0x0029
            goto L_0x003c
        L_0x0029:
            java.lang.String r2 = "selector"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x003c
            r2 = 0
            goto L_0x003d
        L_0x0033:
            java.lang.String r4 = "gradient"
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L_0x003c
            goto L_0x003d
        L_0x003c:
            r2 = -1
        L_0x003d:
            switch(r2) {
                case 0: goto L_0x0067;
                case 1: goto L_0x005e;
                default: goto L_0x0040;
            }
        L_0x0040:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r7 = r7.getPositionDescription()
            r8.append(r7)
            java.lang.String r7 = ": unsupported complex color tag "
            r8.append(r7)
            r8.append(r1)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7)
            throw r6
        L_0x005e:
            android.graphics.Shader r6 = androidx.core.content.res.GradientColorInflaterCompat.m39620a(r6, r7, r0, r8)
            androidx.core.content.res.b r6 = m39631a(r6)
            return r6
        L_0x0067:
            android.content.res.ColorStateList r6 = androidx.core.content.res.ColorStateListInflaterCompat.m39637a(r6, r7, r0, r8)
            androidx.core.content.res.b r6 = m39633a(r6)
            return r6
        L_0x0070:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r7 = "No start tag found"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ComplexColorCompat.m39627b(android.content.res.Resources, int, android.content.res.Resources$Theme):androidx.core.content.res.b");
    }
}
