package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;

/* renamed from: c.i.a.a.i2.n0.i0 */
/* loaded from: classes.dex */
public interface AbstractC1987i0 {

    /* renamed from: c.i.a.a.i2.n0.i0$a */
    /* loaded from: classes.dex */
    public static final class C1988a {

        /* renamed from: a */
        public final String f8697a;

        /* renamed from: b */
        public final int f8698b;

        /* renamed from: c */
        public final byte[] f8699c;

        public C1988a(String str, int i, byte[] bArr) {
            this.f8697a = str;
            this.f8698b = i;
            this.f8699c = bArr;
        }
    }

    /* renamed from: c.i.a.a.i2.n0.i0$b */
    /* loaded from: classes.dex */
    public static final class C1989b {

        /* renamed from: a */
        public final int f8700a;

        /* renamed from: b */
        public final String f8701b;

        /* renamed from: c */
        public final List<C1988a> f8702c;

        /* renamed from: d */
        public final byte[] f8703d;

        public C1989b(int i, String str, List<C1988a> list, byte[] bArr) {
            this.f8700a = i;
            this.f8701b = str;
            this.f8702c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f8703d = bArr;
        }
    }

    /* renamed from: c.i.a.a.i2.n0.i0$c */
    /* loaded from: classes.dex */
    public interface AbstractC1990c {
        /* renamed from: a */
        AbstractC1987i0 mo7787a(int i, C1989b c1989b);

        /* renamed from: b */
        SparseArray<AbstractC1987i0> mo7788b();
    }

    /* renamed from: c.i.a.a.i2.n0.i0$d */
    /* loaded from: classes.dex */
    public static final class C1991d {

        /* renamed from: a */
        private final String f8704a;

        /* renamed from: b */
        private final int f8705b;

        /* renamed from: c */
        private final int f8706c;

        /* renamed from: d */
        private int f8707d;

        /* renamed from: e */
        private String f8708e;

        public C1991d(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        public C1991d(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                StringBuilder sb = new StringBuilder(12);
                sb.append(i);
                sb.append("/");
                str = sb.toString();
            } else {
                str = "";
            }
            this.f8704a = str;
            this.f8705b = i2;
            this.f8706c = i3;
            this.f8707d = Integer.MIN_VALUE;
            this.f8708e = "";
        }

        /* renamed from: d */
        private void m9594d() {
            if (this.f8707d != Integer.MIN_VALUE) {
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }

        /* renamed from: a */
        public void mo7789a() {
            int i = this.f8707d;
            int i2 = i == Integer.MIN_VALUE ? this.f8705b : i + this.f8706c;
            this.f8707d = i2;
            String str = this.f8704a;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11);
            sb.append(str);
            sb.append(i2);
            this.f8708e = sb.toString();
        }

        /* renamed from: b */
        public String mo7790b() {
            m9594d();
            return this.f8708e;
        }

        /* renamed from: c */
        public int mo7791c() {
            m9594d();
            return this.f8707d;
        }
    }

    /* renamed from: a */
    void mo7773a(C2449m0 c2449m0, AbstractC1944l abstractC1944l, C1991d c1991d);

    /* renamed from: b */
    void mo7774b(C2419b0 c2419b0, int i);

    /* renamed from: c */
    void mo7775c();
}
