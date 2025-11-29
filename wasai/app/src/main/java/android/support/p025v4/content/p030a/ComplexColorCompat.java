package android.support.p025v4.content.p030a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Shader;
import android.util.Log;

/* renamed from: android.support.v4.content.a.b */
/* loaded from: classes.dex */
public final class ComplexColorCompat {

    /* renamed from: a */
    private final Shader f1910a;

    /* renamed from: b */
    private final ColorStateList f1911b;

    /* renamed from: c */
    private int f1912c;

    private ComplexColorCompat(Shader shader, ColorStateList colorStateList, int i) {
        this.f1910a = shader;
        this.f1911b = colorStateList;
        this.f1912c = i;
    }

    /* renamed from: a */
    static ComplexColorCompat m24456a(Shader shader) {
        return new ComplexColorCompat(shader, null, 0);
    }

    /* renamed from: a */
    static ComplexColorCompat m24458a(ColorStateList colorStateList) {
        return new ComplexColorCompat(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ComplexColorCompat m24459a(int i) {
        return new ComplexColorCompat(null, null, i);
    }

    /* renamed from: a */
    public Shader m24460a() {
        return this.f1910a;
    }

    /* renamed from: b */
    public int m24454b() {
        return this.f1912c;
    }

    /* renamed from: b */
    public void m24453b(int i) {
        this.f1912c = i;
    }

    /* renamed from: c */
    public boolean m24451c() {
        return this.f1910a != null;
    }

    /* renamed from: d */
    public boolean m24450d() {
        ColorStateList colorStateList;
        return this.f1910a == null && (colorStateList = this.f1911b) != null && colorStateList.isStateful();
    }

    /* renamed from: a */
    public boolean m24455a(int[] iArr) {
        if (m24450d()) {
            ColorStateList colorStateList = this.f1911b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f1912c) {
                this.f1912c = colorForState;
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public boolean m24449e() {
        return m24451c() || this.f1912c != 0;
    }

    /* renamed from: a */
    public static ComplexColorCompat m24457a(Resources resources, int i, Resources.Theme theme) {
        try {
            return m24452b(resources, i, theme);
        } catch (Exception e) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
        if (r1.equals("gradient") != false) goto L_0x003d;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.support.p025v4.content.p030a.ComplexColorCompat m24452b(android.content.res.Resources r6, int r7, android.content.res.Resources.Theme r8) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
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
            android.graphics.Shader r6 = android.support.p025v4.content.p030a.GradientColorInflaterCompat.m24429a(r6, r7, r0, r8)
            android.support.v4.content.a.b r6 = m24456a(r6)
            return r6
        L_0x0067:
            android.content.res.ColorStateList r6 = android.support.p025v4.content.p030a.ColorStateListInflaterCompat.m24463a(r6, r7, r0, r8)
            android.support.v4.content.a.b r6 = m24458a(r6)
            return r6
        L_0x0070:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r7 = "No start tag found"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p025v4.content.p030a.ComplexColorCompat.m24452b(android.content.res.Resources, int, android.content.res.Resources$Theme):android.support.v4.content.a.b");
    }
}
