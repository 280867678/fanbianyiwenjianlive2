package org.aspectj.p543b.p546b;

import java.lang.ref.SoftReference;
import java.util.StringTokenizer;
import kotlin.text.C19749ac;
import org.aspectj.lang.AbstractC20328e;

/* renamed from: org.aspectj.b.b.l */
/* loaded from: classes.dex */
abstract class AbstractC20298l implements AbstractC20328e {

    /* renamed from: a */
    private static boolean f62618a = true;

    /* renamed from: k */
    static final char f62619k = '-';

    /* renamed from: l */
    static String[] f62620l = new String[0];

    /* renamed from: m */
    static Class[] f62621m = new Class[0];

    /* renamed from: n */
    static final String f62622n = ":";

    /* renamed from: b */
    private String f62623b;

    /* renamed from: e */
    int f62624e;

    /* renamed from: f */
    String f62625f;

    /* renamed from: g */
    String f62626g;

    /* renamed from: h */
    Class f62627h;

    /* renamed from: i */
    AbstractC20299a f62628i;

    /* renamed from: j */
    ClassLoader f62629j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.aspectj.b.b.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC20299a {
        /* renamed from: a */
        String mo7126a(int i);

        /* renamed from: a */
        void mo7125a(int i, String str);
    }

    /* renamed from: a */
    protected abstract String mo7114a(C20302n nVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC20298l(int i, String str, Class cls) {
        this.f62624e = -1;
        this.f62629j = null;
        this.f62624e = i;
        this.f62625f = str;
        this.f62627h = cls;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m7134b(org.aspectj.p543b.p546b.C20302n r3) {
        /*
            r2 = this;
            boolean r0 = org.aspectj.p543b.p546b.AbstractC20298l.f62618a
            if (r0 == 0) goto L1b
            org.aspectj.b.b.l$a r0 = r2.f62628i
            if (r0 != 0) goto L14
            org.aspectj.b.b.l$b r0 = new org.aspectj.b.b.l$b     // Catch: java.lang.Throwable -> L10
            r0.<init>()     // Catch: java.lang.Throwable -> L10
            r2.f62628i = r0     // Catch: java.lang.Throwable -> L10
            goto L1b
        L10:
            r0 = 0
            org.aspectj.p543b.p546b.AbstractC20298l.f62618a = r0
            goto L1b
        L14:
            int r1 = r3.f62645i
            java.lang.String r0 = r0.mo7126a(r1)
            goto L1c
        L1b:
            r0 = 0
        L1c:
            if (r0 != 0) goto L22
            java.lang.String r0 = r2.mo7114a(r3)
        L22:
            boolean r1 = org.aspectj.p543b.p546b.AbstractC20298l.f62618a
            if (r1 == 0) goto L2d
            org.aspectj.b.b.l$a r1 = r2.f62628i
            int r3 = r3.f62645i
            r1.mo7125a(r3, r0)
        L2d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.p543b.p546b.AbstractC20298l.m7134b(org.aspectj.b.b.n):java.lang.String");
    }

    @Override // org.aspectj.lang.AbstractC20328e
    public final String toString() {
        return m7134b(C20302n.f62635k);
    }

    @Override // org.aspectj.lang.AbstractC20328e
    /* renamed from: a */
    public final String mo7036a() {
        return m7134b(C20302n.f62634j);
    }

    @Override // org.aspectj.lang.AbstractC20328e
    /* renamed from: b */
    public final String mo7035b() {
        return m7134b(C20302n.f62636l);
    }

    @Override // org.aspectj.lang.AbstractC20328e
    /* renamed from: d */
    public int mo7033d() {
        if (this.f62624e == -1) {
            this.f62624e = m7137b(0);
        }
        return this.f62624e;
    }

    @Override // org.aspectj.lang.AbstractC20328e
    /* renamed from: c */
    public String mo7034c() {
        if (this.f62625f == null) {
            this.f62625f = m7143a(1);
        }
        return this.f62625f;
    }

    @Override // org.aspectj.lang.AbstractC20328e
    /* renamed from: e */
    public Class mo7032e() {
        if (this.f62627h == null) {
            this.f62627h = m7133c(2);
        }
        return this.f62627h;
    }

    @Override // org.aspectj.lang.AbstractC20328e
    /* renamed from: f */
    public String mo7031f() {
        if (this.f62626g == null) {
            this.f62626g = mo7032e().getName();
        }
        return this.f62626g;
    }

    /* renamed from: a */
    String m7142a(Class cls) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (!cls.isArray()) {
            return cls.getName().replace(C19749ac.f60352b, '.');
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(m7142a(cls.getComponentType()));
        stringBuffer.append("[]");
        return stringBuffer.toString();
    }

    /* renamed from: a */
    String m7140a(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    /* renamed from: b */
    String m7136b(Class cls) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (!cls.isArray()) {
            return m7140a(cls.getName()).replace(C19749ac.f60352b, '.');
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(m7136b(cls.getComponentType()));
        stringBuffer.append("[]");
        return stringBuffer.toString();
    }

    /* renamed from: a */
    void m7139a(StringBuffer stringBuffer, Class[] clsArr) {
        for (int i = 0; i < clsArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(m7142a(clsArr[i]));
        }
    }

    /* renamed from: b */
    void m7135b(StringBuffer stringBuffer, Class[] clsArr) {
        for (int i = 0; i < clsArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(m7136b(clsArr[i]));
        }
    }

    /* renamed from: c */
    void m7132c(StringBuffer stringBuffer, Class[] clsArr) {
        m7139a(stringBuffer, clsArr);
    }

    /* renamed from: a */
    public void m7141a(ClassLoader classLoader) {
        this.f62629j = classLoader;
    }

    /* renamed from: g */
    private ClassLoader m7129g() {
        if (this.f62629j == null) {
            this.f62629j = getClass().getClassLoader();
        }
        return this.f62629j;
    }

    public AbstractC20298l(String str) {
        this.f62624e = -1;
        this.f62629j = null;
        this.f62623b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m7143a(int i) {
        int indexOf = this.f62623b.indexOf(45);
        int i2 = 0;
        while (true) {
            i--;
            if (i <= 0) {
                break;
            }
            i2 = indexOf + 1;
            indexOf = this.f62623b.indexOf(45, i2);
        }
        if (indexOf == -1) {
            indexOf = this.f62623b.length();
        }
        return this.f62623b.substring(i2, indexOf);
    }

    /* renamed from: b */
    int m7137b(int i) {
        return Integer.parseInt(m7143a(i), 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Class m7133c(int i) {
        return C20289e.m7177a(m7143a(i), m7129g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public String[] m7131d(int i) {
        StringTokenizer stringTokenizer = new StringTokenizer(m7143a(i), ":");
        int countTokens = stringTokenizer.countTokens();
        String[] strArr = new String[countTokens];
        for (int i2 = 0; i2 < countTokens; i2++) {
            strArr[i2] = stringTokenizer.nextToken();
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Class[] m7130e(int i) {
        StringTokenizer stringTokenizer = new StringTokenizer(m7143a(i), ":");
        int countTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[countTokens];
        for (int i2 = 0; i2 < countTokens; i2++) {
            clsArr[i2] = C20289e.m7177a(stringTokenizer.nextToken(), m7129g());
        }
        return clsArr;
    }

    /* renamed from: a */
    static void m7138a(boolean z) {
        f62618a = z;
    }

    /* renamed from: l */
    static boolean m7128l() {
        return f62618a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.aspectj.b.b.l$b */
    /* loaded from: classes.dex */
    public static final class C20300b implements AbstractC20299a {

        /* renamed from: a */
        private SoftReference f62630a;

        public C20300b() {
            m7124b();
        }

        @Override // org.aspectj.p543b.p546b.AbstractC20298l.AbstractC20299a
        /* renamed from: a */
        public String mo7126a(int i) {
            String[] a = m7127a();
            if (a == null) {
                return null;
            }
            return a[i];
        }

        @Override // org.aspectj.p543b.p546b.AbstractC20298l.AbstractC20299a
        /* renamed from: a */
        public void mo7125a(int i, String str) {
            String[] a = m7127a();
            if (a == null) {
                a = m7124b();
            }
            a[i] = str;
        }

        /* renamed from: a */
        private String[] m7127a() {
            return (String[]) this.f62630a.get();
        }

        /* renamed from: b */
        private String[] m7124b() {
            String[] strArr = new String[3];
            this.f62630a = new SoftReference(strArr);
            return strArr;
        }
    }
}
