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
    public static boolean m25617a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, boolean z) {
        return !m25608j(xmlPullParser, str) ? z : typedArray.getBoolean(i, z);
    }

    /* renamed from: b */
    public static int m25616b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m25608j(xmlPullParser, str) ? i2 : typedArray.getColor(i, i2);
    }

    /* renamed from: c */
    public static ColorStateList m25615c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        if (m25608j(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 != 2) {
                return (i2 < 28 || i2 > 31) ? C0467a.m25669c(typedArray.getResources(), typedArray.getResourceId(i, 0), theme) : m25614d(typedValue);
            }
            throw new UnsupportedOperationException("Failed to resolve attribute at index " + i + ": " + typedValue);
        }
        return null;
    }

    /* renamed from: d */
    private static ColorStateList m25614d(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    /* renamed from: e */
    public static C0468b m25613e(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i, int i2) {
        if (m25608j(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return C0468b.m25664b(typedValue.data);
            }
            C0468b m25659g = C0468b.m25659g(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            if (m25659g != null) {
                return m25659g;
            }
        }
        return C0468b.m25664b(i2);
    }

    /* renamed from: f */
    public static float m25612f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, float f) {
        return !m25608j(xmlPullParser, str) ? f : typedArray.getFloat(i, f);
    }

    /* renamed from: g */
    public static int m25611g(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m25608j(xmlPullParser, str) ? i2 : typedArray.getInt(i, i2);
    }

    /* renamed from: h */
    public static int m25610h(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m25608j(xmlPullParser, str) ? i2 : typedArray.getResourceId(i, i2);
    }

    /* renamed from: i */
    public static String m25609i(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (!m25608j(xmlPullParser, str)) {
            return null;
        }
        return typedArray.getString(i);
    }

    /* renamed from: j */
    public static boolean m25608j(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* renamed from: k */
    public static TypedArray m25607k(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* renamed from: l */
    public static TypedValue m25606l(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (!m25608j(xmlPullParser, str)) {
            return null;
        }
        return typedArray.peekValue(i);
    }
}
