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
import p006b.p028g.C0998c;
import p006b.p028g.p035i.C1025a;

/* renamed from: androidx.core.content.d.c */
/* loaded from: classes.dex */
public class C0458c {

    /* renamed from: androidx.core.content.d.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC0459a {
    }

    /* renamed from: androidx.core.content.d.c$b */
    /* loaded from: classes.dex */
    public static final class C0460b implements AbstractC0459a {

        /* renamed from: a */
        private final C0461c[] f2792a;

        public C0460b(C0461c[] c0461cArr) {
            this.f2792a = c0461cArr;
        }

        /* renamed from: a */
        public C0461c[] mo2686a() {
            return this.f2792a;
        }
    }

    /* renamed from: androidx.core.content.d.c$c */
    /* loaded from: classes.dex */
    public static final class C0461c {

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

        public C0461c(String str, int i, boolean z, String str2, int i2, int i3) {
            this.f2793a = str;
            this.f2794b = i;
            this.f2795c = z;
            this.f2796d = str2;
            this.f2797e = i2;
            this.f2798f = i3;
        }

        /* renamed from: a */
        public String mo2687a() {
            return this.f2793a;
        }

        /* renamed from: b */
        public int mo2688b() {
            return this.f2798f;
        }

        /* renamed from: c */
        public int mo2689c() {
            return this.f2797e;
        }

        /* renamed from: d */
        public String mo2690d() {
            return this.f2796d;
        }

        /* renamed from: e */
        public int mo2691e() {
            return this.f2794b;
        }

        /* renamed from: f */
        public boolean mo2692f() {
            return this.f2795c;
        }
    }

    /* renamed from: androidx.core.content.d.c$d */
    /* loaded from: classes.dex */
    public static final class C0462d implements AbstractC0459a {

        /* renamed from: a */
        private final C1025a f2799a;

        /* renamed from: b */
        private final int f2800b;

        /* renamed from: c */
        private final int f2801c;

        public C0462d(C1025a c1025a, int i, int i2) {
            this.f2799a = c1025a;
            this.f2801c = i;
            this.f2800b = i2;
        }

        /* renamed from: a */
        public int mo2693a() {
            return this.f2801c;
        }

        /* renamed from: b */
        public C1025a mo2694b() {
            return this.f2799a;
        }

        /* renamed from: c */
        public int mo2695c() {
            return this.f2800b;
        }
    }

    /* renamed from: a */
    private static int m2495a(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    /* renamed from: b */
    public static AbstractC0459a m2496b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m2498d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* renamed from: c */
    public static List<List<byte[]>> m2497c(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (m2495a(obtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(m2502h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m2502h(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* renamed from: d */
    private static AbstractC0459a m2498d(XmlPullParser xmlPullParser, Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m2499e(xmlPullParser, resources);
        }
        m2501g(xmlPullParser);
        return null;
    }

    /* renamed from: e */
    private static AbstractC0459a m2499e(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C0998c.f5477e);
        String string = obtainAttributes.getString(C0998c.f5478f);
        String string2 = obtainAttributes.getString(C0998c.f5482j);
        String string3 = obtainAttributes.getString(C0998c.f5483k);
        int resourceId = obtainAttributes.getResourceId(C0998c.f5479g, 0);
        int integer = obtainAttributes.getInteger(C0998c.f5480h, 1);
        int integer2 = obtainAttributes.getInteger(C0998c.f5481i, 500);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                m2501g(xmlPullParser);
            }
            return new C0462d(new C1025a(string, string2, string3, m2497c(resources, resourceId)), integer, integer2);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(m2500f(xmlPullParser, resources));
                } else {
                    m2501g(xmlPullParser);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return new C0460b((C0461c[]) arrayList.toArray(new C0461c[arrayList.size()]));
        }
        return null;
    }

    /* renamed from: f */
    private static C0461c m2500f(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C0998c.f5484l);
        int i = C0998c.f5493u;
        if (!obtainAttributes.hasValue(i)) {
            i = C0998c.f5486n;
        }
        int i2 = obtainAttributes.getInt(i, 400);
        int i3 = C0998c.f5491s;
        if (!obtainAttributes.hasValue(i3)) {
            i3 = C0998c.f5487o;
        }
        boolean z = 1 == obtainAttributes.getInt(i3, 0);
        int i4 = C0998c.f5494v;
        if (!obtainAttributes.hasValue(i4)) {
            i4 = C0998c.f5488p;
        }
        int i5 = C0998c.f5492t;
        if (!obtainAttributes.hasValue(i5)) {
            i5 = C0998c.f5489q;
        }
        String string = obtainAttributes.getString(i5);
        int i6 = obtainAttributes.getInt(i4, 0);
        int i7 = C0998c.f5490r;
        if (!obtainAttributes.hasValue(i7)) {
            i7 = C0998c.f5485m;
        }
        int resourceId = obtainAttributes.getResourceId(i7, 0);
        String string2 = obtainAttributes.getString(i7);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m2501g(xmlPullParser);
        }
        return new C0461c(string2, i2, z, string, i6, resourceId);
    }

    /* renamed from: g */
    private static void m2501g(XmlPullParser xmlPullParser) {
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
    private static List<byte[]> m2502h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
