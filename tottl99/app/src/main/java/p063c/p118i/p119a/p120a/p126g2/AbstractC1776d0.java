package p063c.p118i.p119a.p120a.p126g2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p063c.p118i.p119a.p120a.p126g2.C1818t;

/* renamed from: c.i.a.a.g2.d0 */
/* loaded from: classes.dex */
public interface AbstractC1776d0 {

    /* renamed from: c.i.a.a.g2.d0$a */
    /* loaded from: classes.dex */
    public static final class C1777a {

        /* renamed from: a */
        private final byte[] f7798a;

        /* renamed from: b */
        private final String f7799b;

        /* renamed from: c */
        private final int f7800c;

        public C1777a(byte[] bArr, String str, int i) {
            this.f7798a = bArr;
            this.f7799b = str;
            this.f7800c = i;
        }

        /* renamed from: a */
        public byte[] mo7475a() {
            return this.f7798a;
        }

        /* renamed from: b */
        public String mo7476b() {
            return this.f7799b;
        }
    }

    /* renamed from: c.i.a.a.g2.d0$b */
    /* loaded from: classes.dex */
    public interface AbstractC1778b {
        /* renamed from: a */
        void mo7477a(AbstractC1776d0 abstractC1776d0, byte[] bArr, int i, int i2, byte[] bArr2);
    }

    /* renamed from: c.i.a.a.g2.d0$c */
    /* loaded from: classes.dex */
    public interface AbstractC1779c {
        /* renamed from: a */
        AbstractC1776d0 mo7478a(UUID uuid);
    }

    /* renamed from: c.i.a.a.g2.d0$d */
    /* loaded from: classes.dex */
    public static final class C1780d {

        /* renamed from: a */
        private final byte[] f7801a;

        /* renamed from: b */
        private final String f7802b;

        public C1780d(byte[] bArr, String str) {
            this.f7801a = bArr;
            this.f7802b = str;
        }

        /* renamed from: a */
        public byte[] mo7479a() {
            return this.f7801a;
        }

        /* renamed from: b */
        public String mo7480b() {
            return this.f7802b;
        }
    }

    /* renamed from: a */
    Class<? extends AbstractC1774c0> mo7454a();

    /* renamed from: b */
    Map<String, String> mo7455b(byte[] bArr);

    /* renamed from: c */
    AbstractC1774c0 mo7456c(byte[] bArr);

    /* renamed from: d */
    C1780d mo7457d();

    /* renamed from: e */
    byte[] mo7458e();

    /* renamed from: f */
    void mo7459f(byte[] bArr, byte[] bArr2);

    /* renamed from: g */
    void mo7460g(byte[] bArr);

    /* renamed from: h */
    void mo7461h(AbstractC1778b abstractC1778b);

    /* renamed from: i */
    byte[] mo7462i(byte[] bArr, byte[] bArr2);

    /* renamed from: j */
    void mo7463j(byte[] bArr);

    /* renamed from: k */
    C1777a mo7464k(byte[] bArr, List<C1818t.C1820b> list, int i, HashMap<String, String> hashMap);

    void release();
}
