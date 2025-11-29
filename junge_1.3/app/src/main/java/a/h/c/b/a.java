package a.h.c.b;

import android.content.res.ColorStateList;
import android.graphics.Shader;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final Shader f771a;

    /* renamed from: b  reason: collision with root package name */
    public final ColorStateList f772b;

    /* renamed from: c  reason: collision with root package name */
    public int f773c;

    public a(Shader shader, ColorStateList colorStateList, int i) {
        this.f771a = shader;
        this.f772b = colorStateList;
        this.f773c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x01c1, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r2.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List, float, java.util.ArrayList] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static a.h.c.b.a a(android.content.res.Resources r29, int r30, android.content.res.Resources.Theme r31) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.h.c.b.a.a(android.content.res.Resources, int, android.content.res.Resources$Theme):a.h.c.b.a");
    }

    public boolean b() {
        return this.f771a != null;
    }

    public boolean c() {
        ColorStateList colorStateList;
        return this.f771a == null && (colorStateList = this.f772b) != null && colorStateList.isStateful();
    }

    public boolean d(int[] iArr) {
        if (c()) {
            ColorStateList colorStateList = this.f772b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f773c) {
                this.f773c = colorForState;
                return true;
            }
        }
        return false;
    }
}
