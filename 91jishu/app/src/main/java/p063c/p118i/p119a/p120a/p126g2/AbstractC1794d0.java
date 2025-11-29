package p063c.p118i.p119a.p120a.p126g2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p063c.p118i.p119a.p120a.p126g2.C1836t;

/* renamed from: c.i.a.a.g2.d0 */
/* loaded from: classes.dex */
public interface AbstractC1794d0 {

    /* renamed from: c.i.a.a.g2.d0$a */
    /* loaded from: classes.dex */
    public static final class C1795a {

        /* renamed from: a */
        private final byte[] f7804a;

        /* renamed from: b */
        private final String f7805b;

        /* renamed from: c */
        private final int f7806c;

        public C1795a(byte[] bArr, String str, int i) {
            this.f7804a = bArr;
            this.f7805b = str;
            this.f7806c = i;
        }

        /* renamed from: a */
        public byte[] m19754a() {
            return this.f7804a;
        }

        /* renamed from: b */
        public String m19753b() {
            return this.f7805b;
        }
    }

    /* renamed from: c.i.a.a.g2.d0$b */
    /* loaded from: classes.dex */
    public interface AbstractC1796b {
        /* renamed from: a */
        void mo19667a(AbstractC1794d0 abstractC1794d0, byte[] bArr, int i, int i2, byte[] bArr2);
    }

    /* renamed from: c.i.a.a.g2.d0$c */
    /* loaded from: classes.dex */
    public interface AbstractC1797c {
        /* renamed from: a */
        AbstractC1794d0 mo19720a(UUID uuid);
    }

    /* renamed from: c.i.a.a.g2.d0$d */
    /* loaded from: classes.dex */
    public static final class C1798d {

        /* renamed from: a */
        private final byte[] f7807a;

        /* renamed from: b */
        private final String f7808b;

        public C1798d(byte[] bArr, String str) {
            this.f7807a = bArr;
            this.f7808b = str;
        }

        /* renamed from: a */
        public byte[] m19752a() {
            return this.f7807a;
        }

        /* renamed from: b */
        public String m19751b() {
            return this.f7808b;
        }
    }

    /* renamed from: a */
    Class<? extends AbstractC1792c0> mo19750a();

    /* renamed from: b */
    Map<String, String> mo19749b(byte[] bArr);

    /* renamed from: c */
    AbstractC1792c0 mo19748c(byte[] bArr);

    /* renamed from: d */
    C1798d mo19747d();

    /* renamed from: e */
    byte[] mo19746e();

    /* renamed from: f */
    void mo19745f(byte[] bArr, byte[] bArr2);

    /* renamed from: g */
    void mo19744g(byte[] bArr);

    /* renamed from: h */
    void mo19743h(AbstractC1796b abstractC1796b);

    /* renamed from: i */
    byte[] mo19742i(byte[] bArr, byte[] bArr2);

    /* renamed from: j */
    void mo19741j(byte[] bArr);

    /* renamed from: k */
    C1795a mo19740k(byte[] bArr, List<C1836t.C1838b> list, int i, HashMap<String, String> hashMap);

    void release();
}
