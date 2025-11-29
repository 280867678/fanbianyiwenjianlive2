package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;

/* renamed from: c.i.a.a.i2.n0.i0 */
/* loaded from: classes.dex */
public interface AbstractC2005i0 {

    /* renamed from: c.i.a.a.i2.n0.i0$a */
    /* loaded from: classes.dex */
    public static final class C2006a {

        /* renamed from: a */
        public final String f8703a;

        /* renamed from: b */
        public final int f8704b;

        /* renamed from: c */
        public final byte[] f8705c;

        public C2006a(String str, int i, byte[] bArr) {
            this.f8703a = str;
            this.f8704b = i;
            this.f8705c = bArr;
        }
    }

    /* renamed from: c.i.a.a.i2.n0.i0$b */
    /* loaded from: classes.dex */
    public static final class C2007b {

        /* renamed from: a */
        public final int f8706a;

        /* renamed from: b */
        public final String f8707b;

        /* renamed from: c */
        public final List<C2006a> f8708c;

        /* renamed from: d */
        public final byte[] f8709d;

        public C2007b(int i, String str, List<C2006a> list, byte[] bArr) {
            this.f8706a = i;
            this.f8707b = str;
            this.f8708c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f8709d = bArr;
        }
    }

    /* renamed from: c.i.a.a.i2.n0.i0$c */
    /* loaded from: classes.dex */
    public interface AbstractC2008c {
        /* renamed from: a */
        AbstractC2005i0 mo19040a(int i, C2007b c2007b);

        /* renamed from: b */
        SparseArray<AbstractC2005i0> mo19039b();
    }

    /* renamed from: c.i.a.a.i2.n0.i0$d */
    /* loaded from: classes.dex */
    public static final class C2009d {

        /* renamed from: a */
        private final String f8710a;

        /* renamed from: b */
        private final int f8711b;

        /* renamed from: c */
        private final int f8712c;

        /* renamed from: d */
        private int f8713d;

        /* renamed from: e */
        private String f8714e;

        public C2009d(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        public C2009d(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                StringBuilder sb = new StringBuilder(12);
                sb.append(i);
                sb.append("/");
                str = sb.toString();
            } else {
                str = "";
            }
            this.f8710a = str;
            this.f8711b = i2;
            this.f8712c = i3;
            this.f8713d = Integer.MIN_VALUE;
            this.f8714e = "";
        }

        /* renamed from: d */
        private void m19070d() {
            if (this.f8713d != Integer.MIN_VALUE) {
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }

        /* renamed from: a */
        public void m19073a() {
            int i = this.f8713d;
            int i2 = i == Integer.MIN_VALUE ? this.f8711b : i + this.f8712c;
            this.f8713d = i2;
            String str = this.f8710a;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11);
            sb.append(str);
            sb.append(i2);
            this.f8714e = sb.toString();
        }

        /* renamed from: b */
        public String m19072b() {
            m19070d();
            return this.f8714e;
        }

        /* renamed from: c */
        public int m19071c() {
            m19070d();
            return this.f8713d;
        }
    }

    /* renamed from: a */
    void mo18962a(C2467m0 c2467m0, AbstractC1962l abstractC1962l, C2009d c2009d);

    /* renamed from: b */
    void mo18961b(C2437b0 c2437b0, int i);

    /* renamed from: c */
    void mo18960c();
}
