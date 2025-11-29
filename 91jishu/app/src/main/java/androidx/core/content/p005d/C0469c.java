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
import p006b.p028g.C1016c;
import p006b.p028g.p035i.C1043a;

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
        public C0472c[] m24610a() {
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
        public String m24609a() {
            return this.f2793a;
        }

        /* renamed from: b */
        public int m24608b() {
            return this.f2798f;
        }

        /* renamed from: c */
        public int m24607c() {
            return this.f2797e;
        }

        /* renamed from: d */
        public String m24606d() {
            return this.f2796d;
        }

        /* renamed from: e */
        public int m24605e() {
            return this.f2794b;
        }

        /* renamed from: f */
        public boolean m24604f() {
            return this.f2795c;
        }
    }

    /* renamed from: androidx.core.content.d.c$d */
    /* loaded from: classes.dex */
    public static final class C0473d implements AbstractC0470a {

        /* renamed from: a */
        private final C1043a f2799a;

        /* renamed from: b */
        private final int f2800b;

        /* renamed from: c */
        private final int f2801c;

        public C0473d(C1043a c1043a, int i, int i2) {
            this.f2799a = c1043a;
            this.f2801c = i;
            this.f2800b = i2;
        }

        /* renamed from: a */
        public int m24603a() {
            return this.f2801c;
        }

        /* renamed from: b */
        public C1043a m24602b() {
            return this.f2799a;
        }

        /* renamed from: c */
        public int m24601c() {
            return this.f2800b;
        }
    }

    /* renamed from: a */
    private static int m24618a(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    /* renamed from: b */
    public static AbstractC0470a m24617b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m24615d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* renamed from: c */
    public static List<List<byte[]>> m24616c(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (m24618a(obtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(m24611h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m24611h(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* renamed from: d */
    private static AbstractC0470a m24615d(XmlPullParser xmlPullParser, Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m24614e(xmlPullParser, resources);
        }
        m24612g(xmlPullParser);
        return null;
    }

    /* renamed from: e */
    private static AbstractC0470a m24614e(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1016c.f5483e);
        String string = obtainAttributes.getString(C1016c.f5484f);
        String string2 = obtainAttributes.getString(C1016c.f5488j);
        String string3 = obtainAttributes.getString(C1016c.f5489k);
        int resourceId = obtainAttributes.getResourceId(C1016c.f5485g, 0);
        int integer = obtainAttributes.getInteger(C1016c.f5486h, 1);
        int integer2 = obtainAttributes.getInteger(C1016c.f5487i, 500);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                m24612g(xmlPullParser);
            }
            return new C0473d(new C1043a(string, string2, string3, m24616c(resources, resourceId)), integer, integer2);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(m24613f(xmlPullParser, resources));
                } else {
                    m24612g(xmlPullParser);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return new C0471b((C0472c[]) arrayList.toArray(new C0472c[arrayList.size()]));
        }
        return null;
    }

    /* renamed from: f */
    private static C0472c m24613f(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1016c.f5490l);
        int i = C1016c.f5499u;
        if (!obtainAttributes.hasValue(i)) {
            i = C1016c.f5492n;
        }
        int i2 = obtainAttributes.getInt(i, 400);
        int i3 = C1016c.f5497s;
        if (!obtainAttributes.hasValue(i3)) {
            i3 = C1016c.f5493o;
        }
        boolean z = 1 == obtainAttributes.getInt(i3, 0);
        int i4 = C1016c.f5500v;
        if (!obtainAttributes.hasValue(i4)) {
            i4 = C1016c.f5494p;
        }
        int i5 = C1016c.f5498t;
        if (!obtainAttributes.hasValue(i5)) {
            i5 = C1016c.f5495q;
        }
        String string = obtainAttributes.getString(i5);
        int i6 = obtainAttributes.getInt(i4, 0);
        int i7 = C1016c.f5496r;
        if (!obtainAttributes.hasValue(i7)) {
            i7 = C1016c.f5491m;
        }
        int resourceId = obtainAttributes.getResourceId(i7, 0);
        String string2 = obtainAttributes.getString(i7);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m24612g(xmlPullParser);
        }
        return new C0472c(string2, i2, z, string, i6, resourceId);
    }

    /* renamed from: g */
    private static void m24612g(XmlPullParser xmlPullParser) {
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
    private static List<byte[]> m24611h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
