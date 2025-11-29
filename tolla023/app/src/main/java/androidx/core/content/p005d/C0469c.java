package androidx.core.content.p005d;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p028g.C1024c;
import p006b.p028g.p035i.C1051a;

/* renamed from: androidx.core.content.d.c */
/* loaded from: classes.dex */
public class C0469c {

    /* renamed from: androidx.core.content.d.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC0470a {
    }

    /* renamed from: androidx.core.content.d.c$b */
    /* loaded from: classes.dex */
    public static final class C0471b implements AbstractC0470a {

        /* renamed from: a */
        private final C0472c[] f2792a;

        public C0471b(C0472c[] c0472cArr) {
            this.f2792a = c0472cArr;
        }

        /* renamed from: a */
        public C0472c[] m25645a() {
            return this.f2792a;
        }
    }

    /* renamed from: androidx.core.content.d.c$c */
    /* loaded from: classes.dex */
    public static final class C0472c {

        /* renamed from: a */
        private final String f2793a;

        /* renamed from: b */
        private int f2794b;

        /* renamed from: c */
        private boolean f2795c;

        /* renamed from: d */
        private String f2796d;

        /* renamed from: e */
        private int f2797e;

        /* renamed from: f */
        private int f2798f;

        public C0472c(String str, int i, boolean z, String str2, int i2, int i3) {
            this.f2793a = str;
            this.f2794b = i;
            this.f2795c = z;
            this.f2796d = str2;
            this.f2797e = i2;
            this.f2798f = i3;
        }

        /* renamed from: a */
        public String m25644a() {
            return this.f2793a;
        }

        /* renamed from: b */
        public int m25643b() {
            return this.f2798f;
        }

        /* renamed from: c */
        public int m25642c() {
            return this.f2797e;
        }

        /* renamed from: d */
        public String m25641d() {
            return this.f2796d;
        }

        /* renamed from: e */
        public int m25640e() {
            return this.f2794b;
        }

        /* renamed from: f */
        public boolean m25639f() {
            return this.f2795c;
        }
    }

    /* renamed from: androidx.core.content.d.c$d */
    /* loaded from: classes.dex */
    public static final class C0473d implements AbstractC0470a {

        /* renamed from: a */
        private final C1051a f2799a;

        /* renamed from: b */
        private final int f2800b;

        /* renamed from: c */
        private final int f2801c;

        public C0473d(C1051a c1051a, int i, int i2) {
            this.f2799a = c1051a;
            this.f2801c = i;
            this.f2800b = i2;
        }

        /* renamed from: a */
        public int m25638a() {
            return this.f2801c;
        }

        /* renamed from: b */
        public C1051a m25637b() {
            return this.f2799a;
        }

        /* renamed from: c */
        public int m25636c() {
            return this.f2800b;
        }
    }

    /* renamed from: a */
    private static int m25653a(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    /* renamed from: b */
    public static AbstractC0470a m25652b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m25650d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* renamed from: c */
    public static List<List<byte[]>> m25651c(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (m25653a(obtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(m25646h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m25646h(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* renamed from: d */
    private static AbstractC0470a m25650d(XmlPullParser xmlPullParser, Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m25649e(xmlPullParser, resources);
        }
        m25647g(xmlPullParser);
        return null;
    }

    /* renamed from: e */
    private static AbstractC0470a m25649e(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1024c.f5468e);
        String string = obtainAttributes.getString(C1024c.f5469f);
        String string2 = obtainAttributes.getString(C1024c.f5473j);
        String string3 = obtainAttributes.getString(C1024c.f5474k);
        int resourceId = obtainAttributes.getResourceId(C1024c.f5470g, 0);
        int integer = obtainAttributes.getInteger(C1024c.f5471h, 1);
        int integer2 = obtainAttributes.getInteger(C1024c.f5472i, 500);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                m25647g(xmlPullParser);
            }
            return new C0473d(new C1051a(string, string2, string3, m25651c(resources, resourceId)), integer, integer2);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(m25648f(xmlPullParser, resources));
                } else {
                    m25647g(xmlPullParser);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return new C0471b((C0472c[]) arrayList.toArray(new C0472c[arrayList.size()]));
        }
        return null;
    }

    /* renamed from: f */
    private static C0472c m25648f(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1024c.f5475l);
        int i = C1024c.f5484u;
        if (!obtainAttributes.hasValue(i)) {
            i = C1024c.f5477n;
        }
        int i2 = obtainAttributes.getInt(i, 400);
        int i3 = C1024c.f5482s;
        if (!obtainAttributes.hasValue(i3)) {
            i3 = C1024c.f5478o;
        }
        boolean z = 1 == obtainAttributes.getInt(i3, 0);
        int i4 = C1024c.f5485v;
        if (!obtainAttributes.hasValue(i4)) {
            i4 = C1024c.f5479p;
        }
        int i5 = C1024c.f5483t;
        if (!obtainAttributes.hasValue(i5)) {
            i5 = C1024c.f5480q;
        }
        String string = obtainAttributes.getString(i5);
        int i6 = obtainAttributes.getInt(i4, 0);
        int i7 = C1024c.f5481r;
        if (!obtainAttributes.hasValue(i7)) {
            i7 = C1024c.f5476m;
        }
        int resourceId = obtainAttributes.getResourceId(i7, 0);
        String string2 = obtainAttributes.getString(i7);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m25647g(xmlPullParser);
        }
        return new C0472c(string2, i2, z, string, i6, resourceId);
    }

    /* renamed from: g */
    private static void m25647g(XmlPullParser xmlPullParser) {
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

    /* renamed from: h */
    private static List<byte[]> m25646h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
