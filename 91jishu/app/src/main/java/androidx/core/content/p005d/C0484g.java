package androidx.core.content.p005d;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: androidx.core.content.d.g */
/* loaded from: classes.dex */
public class C0484g {
    /* renamed from: a */
    public static boolean m24582a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, boolean z) {
        return !m24573j(xmlPullParser, str) ? z : typedArray.getBoolean(i, z);
    }

    /* renamed from: b */
    public static int m24581b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m24573j(xmlPullParser, str) ? i2 : typedArray.getColor(i, i2);
    }

    /* renamed from: c */
    public static ColorStateList m24580c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        if (m24573j(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 != 2) {
                return (i2 < 28 || i2 > 31) ? C0467a.m24634c(typedArray.getResources(), typedArray.getResourceId(i, 0), theme) : m24579d(typedValue);
            }
            throw new UnsupportedOperationException("Failed to resolve attribute at index " + i + ": " + typedValue);
        }
        return null;
    }

    /* renamed from: d */
    private static ColorStateList m24579d(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    /* renamed from: e */
    public static C0468b m24578e(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i, int i2) {
        if (m24573j(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return C0468b.m24629b(typedValue.data);
            }
            C0468b m24624g = C0468b.m24624g(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            if (m24624g != null) {
                return m24624g;
            }
        }
        return C0468b.m24629b(i2);
    }

    /* renamed from: f */
    public static float m24577f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, float f) {
        return !m24573j(xmlPullParser, str) ? f : typedArray.getFloat(i, f);
    }

    /* renamed from: g */
    public static int m24576g(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m24573j(xmlPullParser, str) ? i2 : typedArray.getInt(i, i2);
    }

    /* renamed from: h */
    public static int m24575h(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m24573j(xmlPullParser, str) ? i2 : typedArray.getResourceId(i, i2);
    }

    /* renamed from: i */
    public static String m24574i(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (!m24573j(xmlPullParser, str)) {
            return null;
        }
        return typedArray.getString(i);
    }

    /* renamed from: j */
    public static boolean m24573j(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* renamed from: k */
    public static TypedArray m24572k(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* renamed from: l */
    public static TypedValue m24571l(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (!m24573j(xmlPullParser, str)) {
            return null;
        }
        return typedArray.peekValue(i);
    }
}
