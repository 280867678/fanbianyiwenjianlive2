package p063c.p120j.p121a.p122a.p131i2.p141n0;

import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;

/* renamed from: c.j.a.a.i2.n0.i0 */
/* loaded from: classes.dex */
public interface AbstractC2029i0 {

    /* renamed from: c.j.a.a.i2.n0.i0$a */
    /* loaded from: classes.dex */
    public static final class C2030a {

        /* renamed from: a */
        public final String f8731a;

        /* renamed from: b */
        public final int f8732b;

        /* renamed from: c */
        public final byte[] f8733c;

        public C2030a(String str, int i, byte[] bArr) {
            this.f8731a = str;
            this.f8732b = i;
            this.f8733c = bArr;
        }
    }

    /* renamed from: c.j.a.a.i2.n0.i0$b */
    /* loaded from: classes.dex */
    public static final class C2031b {

        /* renamed from: a */
        public final int f8734a;

        /* renamed from: b */
        public final String f8735b;

        /* renamed from: c */
        public final List<C2030a> f8736c;

        /* renamed from: d */
        public final byte[] f8737d;

        public C2031b(int i, String str, List<C2030a> list, byte[] bArr) {
            this.f8734a = i;
            this.f8735b = str;
            this.f8736c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f8737d = bArr;
        }
    }

    /* renamed from: c.j.a.a.i2.n0.i0$c */
    /* loaded from: classes.dex */
    public interface AbstractC2032c {
        /* renamed from: a */
        AbstractC2029i0 mo20047a(int i, C2031b c2031b);

        /* renamed from: b */
        SparseArray<AbstractC2029i0> mo20046b();
    }

    /* renamed from: c.j.a.a.i2.n0.i0$d */
    /* loaded from: classes.dex */
    public static final class C2033d {

        /* renamed from: a */
        private final String f8738a;

        /* renamed from: b */
        private final int f8739b;

        /* renamed from: c */
        private final int f8740c;

        /* renamed from: d */
        private int f8741d;

        /* renamed from: e */
        private String f8742e;

        public C2033d(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        public C2033d(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                StringBuilder sb = new StringBuilder(12);
                sb.append(i);
                sb.append("/");
                str = sb.toString();
            } else {
                str = "";
            }
            this.f8738a = str;
            this.f8739b = i2;
            this.f8740c = i3;
            this.f8741d = Integer.MIN_VALUE;
            this.f8742e = "";
        }

        /* renamed from: d */
        private void m20077d() {
            if (this.f8741d != Integer.MIN_VALUE) {
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }

        /* renamed from: a */
        public void m20080a() {
            int i = this.f8741d;
            int i2 = i == Integer.MIN_VALUE ? this.f8739b : i + this.f8740c;
            this.f8741d = i2;
            String str = this.f8738a;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11);
            sb.append(str);
            sb.append(i2);
            this.f8742e = sb.toString();
        }

        /* renamed from: b */
        public String m20079b() {
            m20077d();
            return this.f8742e;
        }

        /* renamed from: c */
        public int m20078c() {
            m20077d();
            return this.f8741d;
        }
    }

    /* renamed from: a */
    void mo19969a(C2491m0 c2491m0, AbstractC1986l abstractC1986l, C2033d c2033d);

    /* renamed from: b */
    void mo19968b(C2461b0 c2461b0, int i);

    /* renamed from: c */
    void mo19967c();
}
