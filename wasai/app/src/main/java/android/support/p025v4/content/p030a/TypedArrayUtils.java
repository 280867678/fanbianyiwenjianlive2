package android.support.p025v4.content.p030a;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: android.support.v4.content.a.g */
/* loaded from: classes.dex */
public class TypedArrayUtils {
    /* renamed from: a */
    public static boolean m24410a(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* renamed from: a */
    public static float m24413a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, float f) {
        return !m24410a(xmlPullParser, str) ? f : typedArray.getFloat(i, f);
    }

    /* renamed from: a */
    public static boolean m24411a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, boolean z) {
        return !m24410a(xmlPullParser, str) ? z : typedArray.getBoolean(i, z);
    }

    /* renamed from: a */
    public static int m24412a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m24410a(xmlPullParser, str) ? i2 : typedArray.getInt(i, i2);
    }

    /* renamed from: b */
    public static int m24408b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m24410a(xmlPullParser, str) ? i2 : typedArray.getColor(i, i2);
    }

    /* renamed from: a */
    public static ComplexColorCompat m24415a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i, int i2) {
        if (m24410a(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            if (typedValue.type >= 28 && typedValue.type <= 31) {
                return ComplexColorCompat.m24459a(typedValue.data);
            }
            ComplexColorCompat a = ComplexColorCompat.m24457a(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            if (a != null) {
                return a;
            }
        }
        return ComplexColorCompat.m24459a(i2);
    }

    /* renamed from: c */
    public static int m24407c(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m24410a(xmlPullParser, str) ? i2 : typedArray.getResourceId(i, i2);
    }

    /* renamed from: a */
    public static String m24414a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (!m24410a(xmlPullParser, str)) {
            return null;
        }
        return typedArray.getString(i);
    }

    /* renamed from: b */
    public static TypedValue m24409b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (!m24410a(xmlPullParser, str)) {
            return null;
        }
        return typedArray.peekValue(i);
    }

    /* renamed from: a */
    public static TypedArray m24416a(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
