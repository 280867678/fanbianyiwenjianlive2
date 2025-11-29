package android.support.p019v4.content.res;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0222ar;
import android.support.annotation.AbstractC0229c;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.RestrictTo;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.support.v4.content.res.TypedArrayUtils */
/* loaded from: classes3.dex */
public class TypedArrayUtils {
    private static final String NAMESPACE = "http://schemas.android.com/apk/res/android";

    public static boolean hasAttribute(@AbstractC0208af XmlPullParser xmlPullParser, @AbstractC0208af String str) {
        return xmlPullParser.getAttributeValue(NAMESPACE, str) != null;
    }

    public static float getNamedFloat(@AbstractC0208af TypedArray typedArray, @AbstractC0208af XmlPullParser xmlPullParser, @AbstractC0208af String str, @AbstractC0222ar int i, float f) {
        return !hasAttribute(xmlPullParser, str) ? f : typedArray.getFloat(i, f);
    }

    public static boolean getNamedBoolean(@AbstractC0208af TypedArray typedArray, @AbstractC0208af XmlPullParser xmlPullParser, @AbstractC0208af String str, @AbstractC0222ar int i, boolean z) {
        return !hasAttribute(xmlPullParser, str) ? z : typedArray.getBoolean(i, z);
    }

    public static int getNamedInt(@AbstractC0208af TypedArray typedArray, @AbstractC0208af XmlPullParser xmlPullParser, @AbstractC0208af String str, @AbstractC0222ar int i, int i2) {
        return !hasAttribute(xmlPullParser, str) ? i2 : typedArray.getInt(i, i2);
    }

    @AbstractC0237k
    public static int getNamedColor(@AbstractC0208af TypedArray typedArray, @AbstractC0208af XmlPullParser xmlPullParser, @AbstractC0208af String str, @AbstractC0222ar int i, @AbstractC0237k int i2) {
        return !hasAttribute(xmlPullParser, str) ? i2 : typedArray.getColor(i, i2);
    }

    public static ComplexColorCompat getNamedComplexColor(@AbstractC0208af TypedArray typedArray, @AbstractC0208af XmlPullParser xmlPullParser, @AbstractC0209ag Resources.Theme theme, @AbstractC0208af String str, @AbstractC0222ar int i, @AbstractC0237k int i2) {
        if (hasAttribute(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            if (typedValue.type >= 28 && typedValue.type <= 31) {
                return ComplexColorCompat.from(typedValue.data);
            }
            ComplexColorCompat inflate = ComplexColorCompat.inflate(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            if (inflate != null) {
                return inflate;
            }
        }
        return ComplexColorCompat.from(i2);
    }

    @AbstractC0229c
    public static int getNamedResourceId(@AbstractC0208af TypedArray typedArray, @AbstractC0208af XmlPullParser xmlPullParser, @AbstractC0208af String str, @AbstractC0222ar int i, @AbstractC0229c int i2) {
        return !hasAttribute(xmlPullParser, str) ? i2 : typedArray.getResourceId(i, i2);
    }

    @AbstractC0209ag
    public static String getNamedString(@AbstractC0208af TypedArray typedArray, @AbstractC0208af XmlPullParser xmlPullParser, @AbstractC0208af String str, @AbstractC0222ar int i) {
        if (!hasAttribute(xmlPullParser, str)) {
            return null;
        }
        return typedArray.getString(i);
    }

    @AbstractC0209ag
    public static TypedValue peekNamedValue(@AbstractC0208af TypedArray typedArray, @AbstractC0208af XmlPullParser xmlPullParser, @AbstractC0208af String str, int i) {
        if (!hasAttribute(xmlPullParser, str)) {
            return null;
        }
        return typedArray.peekValue(i);
    }

    @AbstractC0208af
    public static TypedArray obtainAttributes(@AbstractC0208af Resources resources, @AbstractC0209ag Resources.Theme theme, @AbstractC0208af AttributeSet attributeSet, @AbstractC0208af int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static boolean getBoolean(@AbstractC0208af TypedArray typedArray, @AbstractC0222ar int i, @AbstractC0222ar int i2, boolean z) {
        return typedArray.getBoolean(i, typedArray.getBoolean(i2, z));
    }

    @AbstractC0209ag
    public static Drawable getDrawable(@AbstractC0208af TypedArray typedArray, @AbstractC0222ar int i, @AbstractC0222ar int i2) {
        Drawable drawable = typedArray.getDrawable(i);
        return drawable == null ? typedArray.getDrawable(i2) : drawable;
    }

    public static int getInt(@AbstractC0208af TypedArray typedArray, @AbstractC0222ar int i, @AbstractC0222ar int i2, int i3) {
        return typedArray.getInt(i, typedArray.getInt(i2, i3));
    }

    @AbstractC0229c
    public static int getResourceId(@AbstractC0208af TypedArray typedArray, @AbstractC0222ar int i, @AbstractC0222ar int i2, @AbstractC0229c int i3) {
        return typedArray.getResourceId(i, typedArray.getResourceId(i2, i3));
    }

    @AbstractC0209ag
    public static String getString(@AbstractC0208af TypedArray typedArray, @AbstractC0222ar int i, @AbstractC0222ar int i2) {
        String string = typedArray.getString(i);
        return string == null ? typedArray.getString(i2) : string;
    }

    @AbstractC0209ag
    public static CharSequence getText(@AbstractC0208af TypedArray typedArray, @AbstractC0222ar int i, @AbstractC0222ar int i2) {
        CharSequence text = typedArray.getText(i);
        return text == null ? typedArray.getText(i2) : text;
    }

    @AbstractC0209ag
    public static CharSequence[] getTextArray(@AbstractC0208af TypedArray typedArray, @AbstractC0222ar int i, @AbstractC0222ar int i2) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        return textArray == null ? typedArray.getTextArray(i2) : textArray;
    }

    public static int getAttr(@AbstractC0208af Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    private TypedArrayUtils() {
    }
}
