package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class ComplexColorCompat {

    /* renamed from: a */
    public final Shader f3209a;

    /* renamed from: b */
    public final ColorStateList f3210b;

    /* renamed from: c */
    public int f3211c;

    public ComplexColorCompat(Shader shader, ColorStateList colorStateList, @ColorInt int i) {
        this.f3209a = shader;
        this.f3210b = colorStateList;
        this.f3211c = i;
    }

    /* renamed from: a */
    public static ComplexColorCompat m40115a(@NonNull Shader shader) {
        return new ComplexColorCompat(shader, null, 0);
    }

    @Nullable
    /* renamed from: b */
    public Shader m40113b() {
        return this.f3209a;
    }

    /* renamed from: c */
    public boolean m40110c() {
        return this.f3209a != null;
    }

    /* renamed from: d */
    public boolean m40109d() {
        ColorStateList colorStateList;
        return this.f3209a == null && (colorStateList = this.f3210b) != null && colorStateList.isStateful();
    }

    /* renamed from: e */
    public boolean m40108e() {
        return m40110c() || this.f3211c != 0;
    }

    /* renamed from: a */
    public static ComplexColorCompat m40117a(@NonNull ColorStateList colorStateList) {
        return new ComplexColorCompat(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* renamed from: b */
    public void m40112b(@ColorInt int i) {
        this.f3211c = i;
    }

    /* renamed from: a */
    public static ComplexColorCompat m40118a(@ColorInt int i) {
        return new ComplexColorCompat(null, null, i);
    }

    @Nullable
    /* renamed from: b */
    public static ComplexColorCompat m40111b(@NonNull Resources resources, @ColorRes int i, @Nullable Resources.Theme theme) {
        try {
            return m40116a(resources, i, theme);
        } catch (Exception e) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
            return null;
        }
    }

    @ColorInt
    /* renamed from: a */
    public int m40119a() {
        return this.f3211c;
    }

    /* renamed from: a */
    public boolean m40114a(int[] iArr) {
        if (m40109d()) {
            ColorStateList colorStateList = this.f3210b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f3211c) {
                this.f3211c = colorForState;
                return true;
            }
        }
        return false;
    }

    @NonNull
    /* renamed from: a */
    public static ComplexColorCompat m40116a(@NonNull Resources resources, @ColorRes int i, @Nullable Resources.Theme theme) throws IOException, XmlPullParserException {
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
            char c = 65535;
            int hashCode = name.hashCode();
            if (hashCode != 89650992) {
                if (hashCode == 1191572447 && name.equals("selector")) {
                    c = 0;
                }
            } else if (name.equals("gradient")) {
                c = 1;
            }
            if (c == 0) {
                return m40117a(ColorStateListInflaterCompat.m40121a(resources, xml, asAttributeSet, theme));
            }
            if (c == 1) {
                return m40115a(GradientColorInflaterCompat.m40087a(resources, xml, asAttributeSet, theme));
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        throw new XmlPullParserException("No start tag found");
    }
}
