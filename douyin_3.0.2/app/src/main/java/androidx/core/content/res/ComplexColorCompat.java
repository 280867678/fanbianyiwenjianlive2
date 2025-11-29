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
    private static final String f3344a = "ComplexColorCompat";

    /* renamed from: b */
    private final Shader f3345b;

    /* renamed from: c */
    private final ColorStateList f3346c;

    /* renamed from: d */
    private int f3347d;

    private ComplexColorCompat(Shader shader, ColorStateList colorStateList, @ColorInt int i) {
        this.f3345b = shader;
        this.f3346c = colorStateList;
        this.f3347d = i;
    }

    /* renamed from: a */
    static ComplexColorCompat m35838a(@NonNull Shader shader) {
        return new ComplexColorCompat(shader, null, 0);
    }

    /* renamed from: a */
    static ComplexColorCompat m35840a(@NonNull ColorStateList colorStateList) {
        return new ComplexColorCompat(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ComplexColorCompat m35841a(@ColorInt int i) {
        return new ComplexColorCompat(null, null, i);
    }

    @Nullable
    /* renamed from: a */
    public Shader m35842a() {
        return this.f3345b;
    }

    @ColorInt
    /* renamed from: b */
    public int m35836b() {
        return this.f3347d;
    }

    /* renamed from: b */
    public void m35835b(@ColorInt int i) {
        this.f3347d = i;
    }

    /* renamed from: c */
    public boolean m35833c() {
        return this.f3345b != null;
    }

    /* renamed from: d */
    public boolean m35832d() {
        ColorStateList colorStateList;
        return this.f3345b == null && (colorStateList = this.f3346c) != null && colorStateList.isStateful();
    }

    /* renamed from: a */
    public boolean m35837a(int[] iArr) {
        if (m35832d()) {
            ColorStateList colorStateList = this.f3346c;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f3347d) {
                this.f3347d = colorForState;
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public boolean m35831e() {
        return m35833c() || this.f3347d != 0;
    }

    @Nullable
    /* renamed from: a */
    public static ComplexColorCompat m35839a(@NonNull Resources resources, @ColorRes int i, @Nullable Resources.Theme theme) {
        try {
            return m35834b(resources, i, theme);
        } catch (Exception e) {
            Log.e(f3344a, "Failed to inflate ComplexColor.", e);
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
    private static androidx.core.content.res.ComplexColorCompat m35834b(@androidx.annotation.NonNull android.content.res.Resources r6, @androidx.annotation.ColorRes int r7, @androidx.annotation.Nullable android.content.res.Resources.Theme r8) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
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
            android.graphics.Shader r6 = androidx.core.content.res.GradientColorInflaterCompat.m35827a(r6, r7, r0, r8)
            androidx.core.content.res.b r6 = m35838a(r6)
            return r6
        L_0x0067:
            android.content.res.ColorStateList r6 = androidx.core.content.res.ColorStateListInflaterCompat.m35844a(r6, r7, r0, r8)
            androidx.core.content.res.b r6 = m35840a(r6)
            return r6
        L_0x0070:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r7 = "No start tag found"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ComplexColorCompat.m35834b(android.content.res.Resources, int, android.content.res.Resources$Theme):androidx.core.content.res.b");
    }
}
