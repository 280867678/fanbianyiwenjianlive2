package android.support.p025v4.content.p030a;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.support.p008a.R;
import android.support.p025v4.p031d.FontRequest;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import com.tencent.imsdk.TIMGroupMemberRoleType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: android.support.v4.content.a.c */
/* loaded from: classes.dex */
public class FontResourcesParserCompat {

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: android.support.v4.content.a.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC0311a {
    }

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: android.support.v4.content.a.c$d */
    /* loaded from: classes.dex */
    public static final class C0314d implements AbstractC0311a {

        /* renamed from: a */
        private final FontRequest f1920a;

        /* renamed from: b */
        private final int f1921b;

        /* renamed from: c */
        private final int f1922c;

        public C0314d(FontRequest aVar, int i, int i2) {
            this.f1920a = aVar;
            this.f1922c = i;
            this.f1921b = i2;
        }

        /* renamed from: a */
        public FontRequest m24433a() {
            return this.f1920a;
        }

        /* renamed from: b */
        public int m24432b() {
            return this.f1922c;
        }

        /* renamed from: c */
        public int m24431c() {
            return this.f1921b;
        }
    }

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: android.support.v4.content.a.c$c */
    /* loaded from: classes.dex */
    public static final class C0313c {

        /* renamed from: a */
        private final String f1914a;

        /* renamed from: b */
        private int f1915b;

        /* renamed from: c */
        private boolean f1916c;

        /* renamed from: d */
        private String f1917d;

        /* renamed from: e */
        private int f1918e;

        /* renamed from: f */
        private int f1919f;

        public C0313c(String str, int i, boolean z, String str2, int i2, int i3) {
            this.f1914a = str;
            this.f1915b = i;
            this.f1916c = z;
            this.f1917d = str2;
            this.f1918e = i2;
            this.f1919f = i3;
        }

        /* renamed from: a */
        public String m24439a() {
            return this.f1914a;
        }

        /* renamed from: b */
        public int m24438b() {
            return this.f1915b;
        }

        /* renamed from: c */
        public boolean m24437c() {
            return this.f1916c;
        }

        /* renamed from: d */
        public String m24436d() {
            return this.f1917d;
        }

        /* renamed from: e */
        public int m24435e() {
            return this.f1918e;
        }

        /* renamed from: f */
        public int m24434f() {
            return this.f1919f;
        }
    }

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: android.support.v4.content.a.c$b */
    /* loaded from: classes.dex */
    public static final class C0312b implements AbstractC0311a {

        /* renamed from: a */
        private final C0313c[] f1913a;

        public C0312b(C0313c[] cVarArr) {
            this.f1913a = cVarArr;
        }

        /* renamed from: a */
        public C0313c[] m24440a() {
            return this.f1913a;
        }
    }

    /* renamed from: a */
    public static AbstractC0311a m24445a(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m24443b(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* renamed from: b */
    private static AbstractC0311a m24443b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m24442c(xmlPullParser, resources);
        }
        m24446a(xmlPullParser);
        return null;
    }

    /* renamed from: c */
    private static AbstractC0311a m24442c(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), R.C0023d.FontFamily);
        String string = obtainAttributes.getString(R.C0023d.FontFamily_fontProviderAuthority);
        String string2 = obtainAttributes.getString(R.C0023d.FontFamily_fontProviderPackage);
        String string3 = obtainAttributes.getString(R.C0023d.FontFamily_fontProviderQuery);
        int resourceId = obtainAttributes.getResourceId(R.C0023d.FontFamily_fontProviderCerts, 0);
        int integer = obtainAttributes.getInteger(R.C0023d.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = obtainAttributes.getInteger(R.C0023d.FontFamily_fontProviderFetchTimeout, 500);
        obtainAttributes.recycle();
        if (string == null || string2 == null || string3 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(m24441d(xmlPullParser, resources));
                    } else {
                        m24446a(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new C0312b((C0313c[]) arrayList.toArray(new C0313c[arrayList.size()]));
        }
        while (xmlPullParser.next() != 3) {
            m24446a(xmlPullParser);
        }
        return new C0314d(new FontRequest(string, string2, string3, m24448a(resources, resourceId)), integer, integer2);
    }

    /* renamed from: a */
    private static int m24447a(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    /* renamed from: a */
    public static List<List<byte[]>> m24448a(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (m24447a(obtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(m24444a(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m24444a(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* renamed from: a */
    private static List<byte[]> m24444a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    /* renamed from: d */
    private static C0313c m24441d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), R.C0023d.FontFamilyFont);
        int i = obtainAttributes.getInt(obtainAttributes.hasValue(R.C0023d.FontFamilyFont_fontWeight) ? R.C0023d.FontFamilyFont_fontWeight : R.C0023d.FontFamilyFont_android_fontWeight, TIMGroupMemberRoleType.ROLE_TYPE_OWNER);
        boolean z = 1 == obtainAttributes.getInt(obtainAttributes.hasValue(R.C0023d.FontFamilyFont_fontStyle) ? R.C0023d.FontFamilyFont_fontStyle : R.C0023d.FontFamilyFont_android_fontStyle, 0);
        int i2 = obtainAttributes.hasValue(R.C0023d.FontFamilyFont_ttcIndex) ? R.C0023d.FontFamilyFont_ttcIndex : R.C0023d.FontFamilyFont_android_ttcIndex;
        String string = obtainAttributes.getString(obtainAttributes.hasValue(R.C0023d.FontFamilyFont_fontVariationSettings) ? R.C0023d.FontFamilyFont_fontVariationSettings : R.C0023d.FontFamilyFont_android_fontVariationSettings);
        int i3 = obtainAttributes.getInt(i2, 0);
        int i4 = obtainAttributes.hasValue(R.C0023d.FontFamilyFont_font) ? R.C0023d.FontFamilyFont_font : R.C0023d.FontFamilyFont_android_font;
        int resourceId = obtainAttributes.getResourceId(i4, 0);
        String string2 = obtainAttributes.getString(i4);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m24446a(xmlPullParser);
        }
        return new C0313c(string2, i, z, string, i3, resourceId);
    }

    /* renamed from: a */
    private static void m24446a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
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
}
