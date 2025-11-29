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
import androidx.core.C0440R;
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
    public static final int f4686a = 0;

    /* renamed from: b */
    public static final int f4687b = 1;

    /* renamed from: c */
    public static final int f4688c = -1;

    /* renamed from: d */
    private static final int f4689d = 400;

    /* renamed from: e */
    private static final int f4690e = 1;

    /* renamed from: f */
    private static final int f4691f = 500;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FetchStrategy {
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$a */
    /* loaded from: classes.dex */
    public interface AbstractC0515a {
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$d */
    /* loaded from: classes.dex */
    public static final class C0518d implements AbstractC0515a {
        @NonNull

        /* renamed from: a */
        private final FontRequest f4699a;

        /* renamed from: b */
        private final int f4700b;

        /* renamed from: c */
        private final int f4701c;

        public C0518d(@NonNull FontRequest aVar, int i, int i2) {
            this.f4699a = aVar;
            this.f4701c = i;
            this.f4700b = i2;
        }

        @NonNull
        /* renamed from: a */
        public FontRequest m39644a() {
            return this.f4699a;
        }

        /* renamed from: b */
        public int m39643b() {
            return this.f4701c;
        }

        /* renamed from: c */
        public int m39642c() {
            return this.f4700b;
        }
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$c */
    /* loaded from: classes.dex */
    public static final class C0517c {
        @NonNull

        /* renamed from: a */
        private final String f4693a;

        /* renamed from: b */
        private int f4694b;

        /* renamed from: c */
        private boolean f4695c;

        /* renamed from: d */
        private String f4696d;

        /* renamed from: e */
        private int f4697e;

        /* renamed from: f */
        private int f4698f;

        public C0517c(@NonNull String str, int i, boolean z, @Nullable String str2, int i2, int i3) {
            this.f4693a = str;
            this.f4694b = i;
            this.f4695c = z;
            this.f4696d = str2;
            this.f4697e = i2;
            this.f4698f = i3;
        }

        @NonNull
        /* renamed from: a */
        public String m39650a() {
            return this.f4693a;
        }

        /* renamed from: b */
        public int m39649b() {
            return this.f4694b;
        }

        /* renamed from: c */
        public boolean m39648c() {
            return this.f4695c;
        }

        @Nullable
        /* renamed from: d */
        public String m39647d() {
            return this.f4696d;
        }

        /* renamed from: e */
        public int m39646e() {
            return this.f4697e;
        }

        /* renamed from: f */
        public int m39645f() {
            return this.f4698f;
        }
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$b */
    /* loaded from: classes.dex */
    public static final class C0516b implements AbstractC0515a {
        @NonNull

        /* renamed from: a */
        private final C0517c[] f4692a;

        public C0516b(@NonNull C0517c[] cVarArr) {
            this.f4692a = cVarArr;
        }

        @NonNull
        /* renamed from: a */
        public C0517c[] m39651a() {
            return this.f4692a;
        }
    }

    @Nullable
    /* renamed from: a */
    public static AbstractC0515a m39656a(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m39654b(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    @Nullable
    /* renamed from: b */
    private static AbstractC0515a m39654b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m39653c(xmlPullParser, resources);
        }
        m39657a(xmlPullParser);
        return null;
    }

    @Nullable
    /* renamed from: c */
    private static AbstractC0515a m39653c(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C0440R.styleable.FontFamily);
        String string = obtainAttributes.getString(C0440R.styleable.FontFamily_fontProviderAuthority);
        String string2 = obtainAttributes.getString(C0440R.styleable.FontFamily_fontProviderPackage);
        String string3 = obtainAttributes.getString(C0440R.styleable.FontFamily_fontProviderQuery);
        int resourceId = obtainAttributes.getResourceId(C0440R.styleable.FontFamily_fontProviderCerts, 0);
        int integer = obtainAttributes.getInteger(C0440R.styleable.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = obtainAttributes.getInteger(C0440R.styleable.FontFamily_fontProviderFetchTimeout, 500);
        obtainAttributes.recycle();
        if (string == null || string2 == null || string3 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(m39652d(xmlPullParser, resources));
                    } else {
                        m39657a(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new C0516b((C0517c[]) arrayList.toArray(new C0517c[arrayList.size()]));
        }
        while (xmlPullParser.next() != 3) {
            m39657a(xmlPullParser);
        }
        return new C0518d(new FontRequest(string, string2, string3, m39659a(resources, resourceId)), integer, integer2);
    }

    /* renamed from: a */
    private static int m39658a(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    /* renamed from: a */
    public static List<List<byte[]>> m39659a(Resources resources, @ArrayRes int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (m39658a(obtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(m39655a(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m39655a(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* renamed from: a */
    private static List<byte[]> m39655a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    /* renamed from: d */
    private static C0517c m39652d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C0440R.styleable.FontFamilyFont);
        if (obtainAttributes.hasValue(C0440R.styleable.FontFamilyFont_fontWeight)) {
            i = C0440R.styleable.FontFamilyFont_fontWeight;
        } else {
            i = C0440R.styleable.FontFamilyFont_android_fontWeight;
        }
        int i6 = obtainAttributes.getInt(i, f4689d);
        if (obtainAttributes.hasValue(C0440R.styleable.FontFamilyFont_fontStyle)) {
            i2 = C0440R.styleable.FontFamilyFont_fontStyle;
        } else {
            i2 = C0440R.styleable.FontFamilyFont_android_fontStyle;
        }
        boolean z = 1 == obtainAttributes.getInt(i2, 0);
        if (obtainAttributes.hasValue(C0440R.styleable.FontFamilyFont_ttcIndex)) {
            i3 = C0440R.styleable.FontFamilyFont_ttcIndex;
        } else {
            i3 = C0440R.styleable.FontFamilyFont_android_ttcIndex;
        }
        if (obtainAttributes.hasValue(C0440R.styleable.FontFamilyFont_fontVariationSettings)) {
            i4 = C0440R.styleable.FontFamilyFont_fontVariationSettings;
        } else {
            i4 = C0440R.styleable.FontFamilyFont_android_fontVariationSettings;
        }
        String string = obtainAttributes.getString(i4);
        int i7 = obtainAttributes.getInt(i3, 0);
        if (obtainAttributes.hasValue(C0440R.styleable.FontFamilyFont_font)) {
            i5 = C0440R.styleable.FontFamilyFont_font;
        } else {
            i5 = C0440R.styleable.FontFamilyFont_android_font;
        }
        int resourceId = obtainAttributes.getResourceId(i5, 0);
        String string2 = obtainAttributes.getString(i5);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m39657a(xmlPullParser);
        }
        return new C0517c(string2, i6, z, string, i7, resourceId);
    }

    /* renamed from: a */
    private static void m39657a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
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
