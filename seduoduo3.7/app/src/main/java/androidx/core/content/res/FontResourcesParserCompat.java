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
import androidx.core.C0236R;
import androidx.core.provider.FontRequest;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class FontResourcesParserCompat {

    /* loaded from: classes.dex */
    public interface FamilyResourceEntry {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FetchStrategy {
    }

    /* loaded from: classes.dex */
    public static final class FontFamilyFilesResourceEntry implements FamilyResourceEntry {
        @NonNull

        /* renamed from: a */
        public final FontFileResourceEntry[] f3212a;

        public FontFamilyFilesResourceEntry(@NonNull FontFileResourceEntry[] fontFileResourceEntryArr) {
            this.f3212a = fontFileResourceEntryArr;
        }

        @NonNull
        /* renamed from: a */
        public FontFileResourceEntry[] m40099a() {
            return this.f3212a;
        }
    }

    /* loaded from: classes.dex */
    public static final class FontFileResourceEntry {
        @NonNull

        /* renamed from: a */
        public final String f3213a;

        /* renamed from: b */
        public int f3214b;

        /* renamed from: c */
        public boolean f3215c;

        /* renamed from: d */
        public String f3216d;

        /* renamed from: e */
        public int f3217e;

        /* renamed from: f */
        public int f3218f;

        public FontFileResourceEntry(@NonNull String str, int i, boolean z, @Nullable String str2, int i2, int i3) {
            this.f3213a = str;
            this.f3214b = i;
            this.f3215c = z;
            this.f3216d = str2;
            this.f3217e = i2;
            this.f3218f = i3;
        }

        @NonNull
        /* renamed from: a */
        public String m40098a() {
            return this.f3213a;
        }

        /* renamed from: b */
        public int m40097b() {
            return this.f3218f;
        }

        /* renamed from: c */
        public int m40096c() {
            return this.f3217e;
        }

        @Nullable
        /* renamed from: d */
        public String m40095d() {
            return this.f3216d;
        }

        /* renamed from: e */
        public int m40094e() {
            return this.f3214b;
        }

        /* renamed from: f */
        public boolean m40093f() {
            return this.f3215c;
        }
    }

    /* loaded from: classes.dex */
    public static final class ProviderResourceEntry implements FamilyResourceEntry {
        @NonNull

        /* renamed from: a */
        public final FontRequest f3219a;

        /* renamed from: b */
        public final int f3220b;

        /* renamed from: c */
        public final int f3221c;
        @Nullable

        /* renamed from: d */
        public final String f3222d;

        public ProviderResourceEntry(@NonNull FontRequest fontRequest, int i, int i2, @Nullable String str) {
            this.f3219a = fontRequest;
            this.f3221c = i;
            this.f3220b = i2;
            this.f3222d = str;
        }

        /* renamed from: a */
        public int m40092a() {
            return this.f3221c;
        }

        @NonNull
        /* renamed from: b */
        public FontRequest m40091b() {
            return this.f3219a;
        }

        @Nullable
        /* renamed from: c */
        public String m40090c() {
            return this.f3222d;
        }

        /* renamed from: d */
        public int m40089d() {
            return this.f3220b;
        }
    }

    @Nullable
    /* renamed from: a */
    public static FamilyResourceEntry m40104a(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m40102b(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    @Nullable
    /* renamed from: b */
    public static FamilyResourceEntry m40102b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m40101c(xmlPullParser, resources);
        }
        m40105a(xmlPullParser);
        return null;
    }

    @Nullable
    /* renamed from: c */
    public static FamilyResourceEntry m40101c(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C0236R.styleable.FontFamily);
        String string = obtainAttributes.getString(C0236R.styleable.FontFamily_fontProviderAuthority);
        String string2 = obtainAttributes.getString(C0236R.styleable.FontFamily_fontProviderPackage);
        String string3 = obtainAttributes.getString(C0236R.styleable.FontFamily_fontProviderQuery);
        int resourceId = obtainAttributes.getResourceId(C0236R.styleable.FontFamily_fontProviderCerts, 0);
        int integer = obtainAttributes.getInteger(C0236R.styleable.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = obtainAttributes.getInteger(C0236R.styleable.FontFamily_fontProviderFetchTimeout, TbsListener.ErrorCode.INFO_CODE_MINIQB);
        String string4 = obtainAttributes.getString(C0236R.styleable.FontFamily_fontProviderSystemFontFamily);
        obtainAttributes.recycle();
        if (string == null || string2 == null || string3 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(m40100d(xmlPullParser, resources));
                    } else {
                        m40105a(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new FontFamilyFilesResourceEntry((FontFileResourceEntry[]) arrayList.toArray(new FontFileResourceEntry[arrayList.size()]));
        }
        while (xmlPullParser.next() != 3) {
            m40105a(xmlPullParser);
        }
        return new ProviderResourceEntry(new FontRequest(string, string2, string3, m40107a(resources, resourceId)), integer, integer2, string4);
    }

    /* renamed from: d */
    public static FontFileResourceEntry m40100d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C0236R.styleable.FontFamilyFont);
        if (obtainAttributes.hasValue(C0236R.styleable.FontFamilyFont_fontWeight)) {
            i = C0236R.styleable.FontFamilyFont_fontWeight;
        } else {
            i = C0236R.styleable.FontFamilyFont_android_fontWeight;
        }
        int i6 = obtainAttributes.getInt(i, TbsListener.ErrorCode.INFO_CODE_BASE);
        if (obtainAttributes.hasValue(C0236R.styleable.FontFamilyFont_fontStyle)) {
            i2 = C0236R.styleable.FontFamilyFont_fontStyle;
        } else {
            i2 = C0236R.styleable.FontFamilyFont_android_fontStyle;
        }
        boolean z = 1 == obtainAttributes.getInt(i2, 0);
        if (obtainAttributes.hasValue(C0236R.styleable.FontFamilyFont_ttcIndex)) {
            i3 = C0236R.styleable.FontFamilyFont_ttcIndex;
        } else {
            i3 = C0236R.styleable.FontFamilyFont_android_ttcIndex;
        }
        if (obtainAttributes.hasValue(C0236R.styleable.FontFamilyFont_fontVariationSettings)) {
            i4 = C0236R.styleable.FontFamilyFont_fontVariationSettings;
        } else {
            i4 = C0236R.styleable.FontFamilyFont_android_fontVariationSettings;
        }
        String string = obtainAttributes.getString(i4);
        int i7 = obtainAttributes.getInt(i3, 0);
        if (obtainAttributes.hasValue(C0236R.styleable.FontFamilyFont_font)) {
            i5 = C0236R.styleable.FontFamilyFont_font;
        } else {
            i5 = C0236R.styleable.FontFamilyFont_android_font;
        }
        int resourceId = obtainAttributes.getResourceId(i5, 0);
        String string2 = obtainAttributes.getString(i5);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m40105a(xmlPullParser);
        }
        return new FontFileResourceEntry(string2, i6, z, string, i7, resourceId);
    }

    /* renamed from: a */
    public static int m40106a(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    /* renamed from: a */
    public static List<List<byte[]>> m40107a(Resources resources, @ArrayRes int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (m40106a(obtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(m40103a(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m40103a(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* renamed from: a */
    public static List<byte[]> m40103a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m40105a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }
}
