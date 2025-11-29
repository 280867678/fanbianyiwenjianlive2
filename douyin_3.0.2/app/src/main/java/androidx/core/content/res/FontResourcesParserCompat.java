package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.C0327R;
import androidx.core.provider.FontRequest;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class FontResourcesParserCompat {

    /* renamed from: a */
    public static final int f3328a = 0;

    /* renamed from: b */
    public static final int f3329b = 1;

    /* renamed from: c */
    public static final int f3330c = -1;

    /* renamed from: d */
    private static final int f3331d = 400;

    /* renamed from: e */
    private static final int f3332e = 1;

    /* renamed from: f */
    private static final int f3333f = 500;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FetchStrategy {
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$a */
    /* loaded from: classes.dex */
    public interface AbstractC0399a {
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$d */
    /* loaded from: classes.dex */
    public static final class C0402d implements AbstractC0399a {
        @NonNull

        /* renamed from: a */
        private final FontRequest f3341a;

        /* renamed from: b */
        private final int f3342b;

        /* renamed from: c */
        private final int f3343c;

        public C0402d(@NonNull FontRequest aVar, int i, int i2) {
            this.f3341a = aVar;
            this.f3343c = i;
            this.f3342b = i2;
        }

        @NonNull
        /* renamed from: a */
        public FontRequest m35851a() {
            return this.f3341a;
        }

        /* renamed from: b */
        public int m35850b() {
            return this.f3343c;
        }

        /* renamed from: c */
        public int m35849c() {
            return this.f3342b;
        }
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$c */
    /* loaded from: classes.dex */
    public static final class C0401c {
        @NonNull

        /* renamed from: a */
        private final String f3335a;

        /* renamed from: b */
        private int f3336b;

        /* renamed from: c */
        private boolean f3337c;

        /* renamed from: d */
        private String f3338d;

        /* renamed from: e */
        private int f3339e;

        /* renamed from: f */
        private int f3340f;

        public C0401c(@NonNull String str, int i, boolean z, @Nullable String str2, int i2, int i3) {
            this.f3335a = str;
            this.f3336b = i;
            this.f3337c = z;
            this.f3338d = str2;
            this.f3339e = i2;
            this.f3340f = i3;
        }

        @NonNull
        /* renamed from: a */
        public String m35857a() {
            return this.f3335a;
        }

        /* renamed from: b */
        public int m35856b() {
            return this.f3336b;
        }

        /* renamed from: c */
        public boolean m35855c() {
            return this.f3337c;
        }

        @Nullable
        /* renamed from: d */
        public String m35854d() {
            return this.f3338d;
        }

        /* renamed from: e */
        public int m35853e() {
            return this.f3339e;
        }

        /* renamed from: f */
        public int m35852f() {
            return this.f3340f;
        }
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$b */
    /* loaded from: classes.dex */
    public static final class C0400b implements AbstractC0399a {
        @NonNull

        /* renamed from: a */
        private final C0401c[] f3334a;

        public C0400b(@NonNull C0401c[] cVarArr) {
            this.f3334a = cVarArr;
        }

        @NonNull
        /* renamed from: a */
        public C0401c[] m35858a() {
            return this.f3334a;
        }
    }

    @Nullable
    /* renamed from: a */
    public static AbstractC0399a m35863a(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m35861b(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    @Nullable
    /* renamed from: b */
    private static AbstractC0399a m35861b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m35860c(xmlPullParser, resources);
        }
        m35864a(xmlPullParser);
        return null;
    }

    @Nullable
    /* renamed from: c */
    private static AbstractC0399a m35860c(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C0327R.styleable.FontFamily);
        String string = obtainAttributes.getString(C0327R.styleable.FontFamily_fontProviderAuthority);
        String string2 = obtainAttributes.getString(C0327R.styleable.FontFamily_fontProviderPackage);
        String string3 = obtainAttributes.getString(C0327R.styleable.FontFamily_fontProviderQuery);
        int resourceId = obtainAttributes.getResourceId(C0327R.styleable.FontFamily_fontProviderCerts, 0);
        int integer = obtainAttributes.getInteger(C0327R.styleable.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = obtainAttributes.getInteger(C0327R.styleable.FontFamily_fontProviderFetchTimeout, 500);
        obtainAttributes.recycle();
        if (string == null || string2 == null || string3 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(m35859d(xmlPullParser, resources));
                    } else {
                        m35864a(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new C0400b((C0401c[]) arrayList.toArray(new C0401c[arrayList.size()]));
        }
        while (xmlPullParser.next() != 3) {
            m35864a(xmlPullParser);
        }
        return new C0402d(new FontRequest(string, string2, string3, m35866a(resources, resourceId)), integer, integer2);
    }

    /* renamed from: a */
    private static int m35865a(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    /* renamed from: a */
    public static List<List<byte[]>> m35866a(Resources resources, @ArrayRes int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (m35865a(obtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(m35862a(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m35862a(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* renamed from: a */
    private static List<byte[]> m35862a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    /* renamed from: d */
    private static C0401c m35859d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C0327R.styleable.FontFamilyFont);
        int i = obtainAttributes.getInt(obtainAttributes.hasValue(C0327R.styleable.FontFamilyFont_fontWeight) ? C0327R.styleable.FontFamilyFont_fontWeight : C0327R.styleable.FontFamilyFont_android_fontWeight, f3331d);
        boolean z = 1 == obtainAttributes.getInt(obtainAttributes.hasValue(C0327R.styleable.FontFamilyFont_fontStyle) ? C0327R.styleable.FontFamilyFont_fontStyle : C0327R.styleable.FontFamilyFont_android_fontStyle, 0);
        int i2 = obtainAttributes.hasValue(C0327R.styleable.FontFamilyFont_ttcIndex) ? C0327R.styleable.FontFamilyFont_ttcIndex : C0327R.styleable.FontFamilyFont_android_ttcIndex;
        String string = obtainAttributes.getString(obtainAttributes.hasValue(C0327R.styleable.FontFamilyFont_fontVariationSettings) ? C0327R.styleable.FontFamilyFont_fontVariationSettings : C0327R.styleable.FontFamilyFont_android_fontVariationSettings);
        int i3 = obtainAttributes.getInt(i2, 0);
        int i4 = obtainAttributes.hasValue(C0327R.styleable.FontFamilyFont_font) ? C0327R.styleable.FontFamilyFont_font : C0327R.styleable.FontFamilyFont_android_font;
        int resourceId = obtainAttributes.getResourceId(i4, 0);
        String string2 = obtainAttributes.getString(i4);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m35864a(xmlPullParser);
        }
        return new C0401c(string2, i, z, string, i3, resourceId);
    }

    /* renamed from: a */
    private static void m35864a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            switch (xmlPullParser.next()) {
                case 2:
                    i++;
                    break;
                case 3:
                    i--;
                    break;
            }
        }
    }

    private FontResourcesParserCompat() {
    }
}
