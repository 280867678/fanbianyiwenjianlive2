package androidx.core.content.p005d;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.core.content.d.b */
/* loaded from: classes.dex */
public final class C0468b {

    /* renamed from: a */
    private final Shader f2789a;

    /* renamed from: b */
    private final ColorStateList f2790b;

    /* renamed from: c */
    private int f2791c;

    private C0468b(Shader shader, ColorStateList colorStateList, int i) {
        this.f2789a = shader;
        this.f2790b = colorStateList;
        this.f2791c = i;
    }

    /* renamed from: a */
    private static C0468b m24630a(Resources resources, int i, Resources.Theme theme) {
        int next;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            String name = xml.getName();
            name.hashCode();
            if (name.equals("gradient")) {
                return m24627d(C0474d.m24599b(resources, xml, asAttributeSet, theme));
            }
            if (name.equals("selector")) {
                return m24628c(C0467a.m24635b(resources, xml, asAttributeSet, theme));
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C0468b m24629b(int i) {
        return new C0468b(null, null, i);
    }

    /* renamed from: c */
    static C0468b m24628c(ColorStateList colorStateList) {
        return new C0468b(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* renamed from: d */
    static C0468b m24627d(Shader shader) {
        return new C0468b(shader, null, 0);
    }

    /* renamed from: g */
    public static C0468b m24624g(Resources resources, int i, Resources.Theme theme) {
        try {
            return m24630a(resources, i, theme);
        } catch (Exception e) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
            return null;
        }
    }

    /* renamed from: e */
    public int m24626e() {
        return this.f2791c;
    }

    /* renamed from: f */
    public Shader m24625f() {
        return this.f2789a;
    }

    /* renamed from: h */
    public boolean m24623h() {
        return this.f2789a != null;
    }

    /* renamed from: i */
    public boolean m24622i() {
        ColorStateList colorStateList;
        return this.f2789a == null && (colorStateList = this.f2790b) != null && colorStateList.isStateful();
    }

    /* renamed from: j */
    public boolean m24621j(int[] iArr) {
        if (m24622i()) {
            ColorStateList colorStateList = this.f2790b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f2791c) {
                this.f2791c = colorForState;
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public void m24620k(int i) {
        this.f2791c = i;
    }

    /* renamed from: l */
    public boolean m24619l() {
        return m24623h() || this.f2791c != 0;
    }
}
