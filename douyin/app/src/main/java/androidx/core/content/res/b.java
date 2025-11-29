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
import androidx.annotation.RestrictTo;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ComplexColorCompat.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d  reason: collision with root package name */
    private static final String f861d = "ComplexColorCompat";

    /* renamed from: a  reason: collision with root package name */
    private final Shader f862a;

    /* renamed from: b  reason: collision with root package name */
    private final ColorStateList f863b;

    /* renamed from: c  reason: collision with root package name */
    private int f864c;

    private b(Shader shader, ColorStateList colorStateList, @ColorInt int i) {
        this.f862a = shader;
        this.f863b = colorStateList;
        this.f864c = i;
    }

    static b a(@NonNull Shader shader) {
        return new b(shader, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b b(@ColorInt int i) {
        return new b(null, null, i);
    }

    public boolean c() {
        return this.f862a != null;
    }

    public boolean d() {
        ColorStateList colorStateList;
        return this.f862a == null && (colorStateList = this.f863b) != null && colorStateList.isStateful();
    }

    public boolean e() {
        return c() || this.f864c != 0;
    }

    static b a(@NonNull ColorStateList colorStateList) {
        return new b(null, colorStateList, colorStateList.getDefaultColor());
    }

    @Nullable
    public Shader b() {
        return this.f862a;
    }

    @Nullable
    public static b b(@NonNull Resources resources, @ColorRes int i, @Nullable Resources.Theme theme) {
        try {
            return a(resources, i, theme);
        } catch (Exception e) {
            Log.e(f861d, "Failed to inflate ComplexColor.", e);
            return null;
        }
    }

    @ColorInt
    public int a() {
        return this.f864c;
    }

    public void a(@ColorInt int i) {
        this.f864c = i;
    }

    public boolean a(int[] iArr) {
        if (d()) {
            ColorStateList colorStateList = this.f863b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f864c) {
                this.f864c = colorForState;
                return true;
            }
        }
        return false;
    }

    @NonNull
    private static b a(@NonNull Resources resources, @ColorRes int i, @Nullable Resources.Theme theme) throws IOException, XmlPullParserException {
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
            char c2 = 65535;
            int hashCode = name.hashCode();
            if (hashCode != 89650992) {
                if (hashCode == 1191572447 && name.equals("selector")) {
                    c2 = 0;
                }
            } else if (name.equals("gradient")) {
                c2 = 1;
            }
            if (c2 == 0) {
                return a(a.a(resources, xml, asAttributeSet, theme));
            }
            if (c2 == 1) {
                return a(d.a(resources, xml, asAttributeSet, theme));
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        throw new XmlPullParserException("No start tag found");
    }
}
