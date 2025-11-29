package p063c.p120j.p121a.p122a.p128g2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p063c.p120j.p121a.p122a.p128g2.C1860t;

/* renamed from: c.j.a.a.g2.d0 */
/* loaded from: classes.dex */
public interface AbstractC1818d0 {

    /* renamed from: c.j.a.a.g2.d0$a */
    /* loaded from: classes.dex */
    public static final class C1819a {

        /* renamed from: a */
        private final byte[] f7832a;

        /* renamed from: b */
        private final String f7833b;

        /* renamed from: c */
        private final int f7834c;

        public C1819a(byte[] bArr, String str, int i) {
            this.f7832a = bArr;
            this.f7833b = str;
            this.f7834c = i;
        }

        /* renamed from: a */
        public byte[] m20761a() {
            return this.f7832a;
        }

        /* renamed from: b */
        public String m20760b() {
            return this.f7833b;
        }
    }

    /* renamed from: c.j.a.a.g2.d0$b */
    /* loaded from: classes.dex */
    public interface AbstractC1820b {
        /* renamed from: a */
        void mo20674a(AbstractC1818d0 abstractC1818d0, byte[] bArr, int i, int i2, byte[] bArr2);
    }

    /* renamed from: c.j.a.a.g2.d0$c */
    /* loaded from: classes.dex */
    public interface AbstractC1821c {
        /* renamed from: a */
        AbstractC1818d0 mo20727a(UUID uuid);
    }

    /* renamed from: c.j.a.a.g2.d0$d */
    /* loaded from: classes.dex */
    public static final class C1822d {

        /* renamed from: a */
        private final byte[] f7835a;

        /* renamed from: b */
        private final String f7836b;

        public C1822d(byte[] bArr, String str) {
            this.f7835a = bArr;
            this.f7836b = str;
        }

        /* renamed from: a */
        public byte[] m20759a() {
            return this.f7835a;
        }

        /* renamed from: b */
        public String m20758b() {
            return this.f7836b;
        }
    }

    /* renamed from: a */
    Class<? extends AbstractC1816c0> mo20757a();

    /* renamed from: b */
    Map<String, String> mo20756b(byte[] bArr);

    /* renamed from: c */
    AbstractC1816c0 mo20755c(byte[] bArr);

    /* renamed from: d */
    C1822d mo20754d();

    /* renamed from: e */
    byte[] mo20753e();

    /* renamed from: f */
    void mo20752f(byte[] bArr, byte[] bArr2);

    /* renamed from: g */
    void mo20751g(byte[] bArr);

    /* renamed from: h */
    void mo20750h(AbstractC1820b abstractC1820b);

    /* renamed from: i */
    byte[] mo20749i(byte[] bArr, byte[] bArr2);

    /* renamed from: j */
    void mo20748j(byte[] bArr);

    /* renamed from: k */
    C1819a mo20747k(byte[] bArr, List<C1860t.C1862b> list, int i, HashMap<String, String> hashMap);

    void release();
}
