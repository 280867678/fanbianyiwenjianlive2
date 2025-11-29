package com.squareup.okhttp.internal.spdy;

import com.alipay.sdk.p084f.AbstractC2772e;
import com.alipay.sdk.widget.C2812j;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.squareup.okhttp.internal.AbstractC11830a;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p418c.C16310c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.AbstractC20178e;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20173c;
import okio.C20188o;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.squareup.okhttp.internal.spdy.d */
/* loaded from: classes5.dex */
public final class C11898d {

    /* renamed from: a */
    private static final int f40418a = 15;

    /* renamed from: b */
    private static final int f40419b = 63;

    /* renamed from: c */
    private static final int f40420c = 127;

    /* renamed from: d */
    private static final C11897c[] f40421d = {new C11897c(C11897c.f40412e, ""), new C11897c(C11897c.f40409b, "GET"), new C11897c(C11897c.f40409b, "POST"), new C11897c(C11897c.f40410c, "/"), new C11897c(C11897c.f40410c, "/index.html"), new C11897c(C11897c.f40411d, "http"), new C11897c(C11897c.f40411d, "https"), new C11897c(C11897c.f40408a, "200"), new C11897c(C11897c.f40408a, ConstantUtils.QM_TASK_STATUS_204), new C11897c(C11897c.f40408a, "206"), new C11897c(C11897c.f40408a, "304"), new C11897c(C11897c.f40408a, "400"), new C11897c(C11897c.f40408a, "404"), new C11897c(C11897c.f40408a, "500"), new C11897c("accept-charset", ""), new C11897c("accept-encoding", ""), new C11897c("accept-language", ""), new C11897c("accept-ranges", ""), new C11897c("accept", ""), new C11897c("access-control-allow-origin", ""), new C11897c("age", ""), new C11897c("allow", ""), new C11897c("authorization", ""), new C11897c("cache-control", ""), new C11897c("content-disposition", ""), new C11897c("content-encoding", ""), new C11897c("content-language", ""), new C11897c("content-length", ""), new C11897c("content-location", ""), new C11897c("content-range", ""), new C11897c(AbstractC2772e.f5647d, ""), new C11897c("cookie", ""), new C11897c("date", ""), new C11897c(TransferTable.f7672p, ""), new C11897c("expect", ""), new C11897c("expires", ""), new C11897c("from", ""), new C11897c("host", ""), new C11897c("if-match", ""), new C11897c("if-modified-since", ""), new C11897c("if-none-match", ""), new C11897c("if-range", ""), new C11897c("if-unmodified-since", ""), new C11897c("last-modified", ""), new C11897c("link", ""), new C11897c(C16310c.f50908v, ""), new C11897c("max-forwards", ""), new C11897c("proxy-authenticate", ""), new C11897c("proxy-authorization", ""), new C11897c("range", ""), new C11897c("referer", ""), new C11897c(C2812j.f5818l, ""), new C11897c("retry-after", ""), new C11897c("server", ""), new C11897c("set-cookie", ""), new C11897c("strict-transport-security", ""), new C11897c("transfer-encoding", ""), new C11897c("user-agent", ""), new C11897c("vary", ""), new C11897c(C16443b.f51488Y, ""), new C11897c("www-authenticate", "")};

    /* renamed from: e */
    private static final Map<ByteString, Integer> f40422e = m32346c();

    private C11898d() {
    }

    /* renamed from: com.squareup.okhttp.internal.spdy.d$a */
    /* loaded from: classes5.dex */
    static final class C11899a {

        /* renamed from: h */
        private final AbstractC20178e f40430h;

        /* renamed from: i */
        private int f40431i;

        /* renamed from: j */
        private int f40432j;

        /* renamed from: g */
        private final List<C11897c> f40429g = new ArrayList();

        /* renamed from: a */
        C11897c[] f40423a = new C11897c[8];

        /* renamed from: b */
        int f40424b = this.f40423a.length - 1;

        /* renamed from: c */
        int f40425c = 0;

        /* renamed from: d */
        AbstractC11830a f40426d = new AbstractC11830a.C11832a();

        /* renamed from: e */
        AbstractC11830a f40427e = new AbstractC11830a.C11832a();

        /* renamed from: f */
        int f40428f = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C11899a(int i, AbstractC20204w wVar) {
            this.f40431i = i;
            this.f40432j = i;
            this.f40430h = C20188o.m7401a(wVar);
        }

        /* renamed from: a */
        int m32345a() {
            return this.f40432j;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m32344a(int i) {
            this.f40431i = i;
            this.f40432j = this.f40431i;
            m32333f();
        }

        /* renamed from: f */
        private void m32333f() {
            int i = this.f40432j;
            int i2 = this.f40428f;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                m32331g();
            } else {
                m32340b(i2 - i);
            }
        }

        /* renamed from: g */
        private void m32331g() {
            m32329h();
            Arrays.fill(this.f40423a, (Object) null);
            this.f40424b = this.f40423a.length - 1;
            this.f40425c = 0;
            this.f40428f = 0;
        }

        /* renamed from: b */
        private int m32340b(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f40423a.length;
                while (true) {
                    length--;
                    if (length < this.f40424b || i <= 0) {
                        break;
                    }
                    i -= this.f40423a[length].f40417j;
                    this.f40428f -= this.f40423a[length].f40417j;
                    this.f40425c--;
                    i2++;
                }
                this.f40426d.mo32640d(i2);
                this.f40427e.mo32640d(i2);
                C11897c[] cVarArr = this.f40423a;
                int i3 = this.f40424b;
                System.arraycopy(cVarArr, i3 + 1, cVarArr, i3 + 1 + i2, this.f40425c);
                this.f40424b += i2;
            }
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void m32341b() throws IOException {
            while (!this.f40430h.mo7343f()) {
                int i = this.f40430h.mo7339i() & 255;
                if (i == 128) {
                    throw new IOException("index == 0");
                } else if ((i & 128) == 128) {
                    m32338c(m32343a(i, 127) - 1);
                } else if (i == 64) {
                    m32326j();
                } else if ((i & 64) == 64) {
                    m32332f(m32343a(i, 63) - 1);
                } else if ((i & 32) == 32) {
                    if ((i & 16) != 16) {
                        this.f40432j = m32343a(i, 15);
                        int i2 = this.f40432j;
                        if (i2 < 0 || i2 > this.f40431i) {
                            throw new IOException("Invalid header table byte count " + this.f40432j);
                        }
                        m32333f();
                    } else if ((i & 15) == 0) {
                        m32329h();
                    } else {
                        throw new IOException("Invalid header table state change " + i);
                    }
                } else if (i == 16 || i == 0) {
                    m32327i();
                } else {
                    m32334e(m32343a(i, 15) - 1);
                }
            }
        }

        /* renamed from: h */
        private void m32329h() {
            this.f40426d.mo32646a();
            this.f40427e.mo32646a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public void m32339c() {
            int length = this.f40423a.length;
            while (true) {
                length--;
                if (length == this.f40424b) {
                    return;
                }
                if (this.f40426d.mo32641c(length) && !this.f40427e.mo32641c(length)) {
                    this.f40429g.add(this.f40423a[length]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public List<C11897c> m32337d() {
            ArrayList arrayList = new ArrayList(this.f40429g);
            this.f40429g.clear();
            this.f40427e.mo32646a();
            return arrayList;
        }

        /* renamed from: c */
        private void m32338c(int i) throws IOException {
            if (m32328h(i)) {
                int i2 = i - this.f40425c;
                if (i2 <= C11898d.f40421d.length - 1) {
                    C11897c cVar = C11898d.f40421d[i2];
                    if (this.f40432j == 0) {
                        this.f40429g.add(cVar);
                    } else {
                        m32342a(-1, cVar);
                    }
                } else {
                    throw new IOException("Header index too large " + (i2 + 1));
                }
            } else {
                int d = m32336d(i);
                if (!this.f40426d.mo32641c(d)) {
                    this.f40429g.add(this.f40423a[d]);
                    this.f40427e.mo32645a(d);
                }
                this.f40426d.mo32642b(d);
            }
        }

        /* renamed from: d */
        private int m32336d(int i) {
            return this.f40424b + 1 + i;
        }

        /* renamed from: e */
        private void m32334e(int i) throws IOException {
            this.f40429g.add(new C11897c(m32330g(i), m32335e()));
        }

        /* renamed from: i */
        private void m32327i() throws IOException {
            this.f40429g.add(new C11897c(C11898d.m32347b(m32335e()), m32335e()));
        }

        /* renamed from: f */
        private void m32332f(int i) throws IOException {
            m32342a(-1, new C11897c(m32330g(i), m32335e()));
        }

        /* renamed from: j */
        private void m32326j() throws IOException {
            m32342a(-1, new C11897c(C11898d.m32347b(m32335e()), m32335e()));
        }

        /* renamed from: g */
        private ByteString m32330g(int i) {
            if (m32328h(i)) {
                return C11898d.f40421d[i - this.f40425c].f40415h;
            }
            return this.f40423a[m32336d(i)].f40415h;
        }

        /* renamed from: h */
        private boolean m32328h(int i) {
            return i >= this.f40425c;
        }

        /* renamed from: a */
        private void m32342a(int i, C11897c cVar) {
            int i2 = cVar.f40417j;
            if (i != -1) {
                i2 -= this.f40423a[m32336d(i)].f40417j;
            }
            int i3 = this.f40432j;
            if (i2 > i3) {
                m32331g();
                this.f40429g.add(cVar);
                return;
            }
            int b = m32340b((this.f40428f + i2) - i3);
            if (i == -1) {
                int i4 = this.f40425c + 1;
                C11897c[] cVarArr = this.f40423a;
                if (i4 > cVarArr.length) {
                    C11897c[] cVarArr2 = new C11897c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    if (cVarArr2.length == 64) {
                        this.f40426d = ((AbstractC11830a.C11832a) this.f40426d).m32649b();
                        this.f40427e = ((AbstractC11830a.C11832a) this.f40427e).m32649b();
                    }
                    this.f40426d.mo32640d(this.f40423a.length);
                    this.f40427e.mo32640d(this.f40423a.length);
                    this.f40424b = this.f40423a.length - 1;
                    this.f40423a = cVarArr2;
                }
                int i5 = this.f40424b;
                this.f40424b = i5 - 1;
                this.f40426d.mo32645a(i5);
                this.f40423a[i5] = cVar;
                this.f40425c++;
            } else {
                int d = i + m32336d(i) + b;
                this.f40426d.mo32645a(d);
                this.f40423a[d] = cVar;
            }
            this.f40428f += i2;
        }

        /* renamed from: k */
        private int m32325k() throws IOException {
            return this.f40430h.mo7339i() & 255;
        }

        /* renamed from: a */
        int m32343a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int k = m32325k();
                if ((k & 128) == 0) {
                    return i2 + (k << i4);
                }
                i2 += (k & 127) << i4;
                i4 += 7;
            }
        }

        /* renamed from: e */
        ByteString m32335e() throws IOException {
            int k = m32325k();
            boolean z = (k & 128) == 128;
            int a = m32343a(k, 127);
            if (z) {
                return ByteString.m7513of(C11906f.m32292a().m32287b(this.f40430h.mo7340h(a)));
            }
            return this.f40430h.mo7345d(a);
        }
    }

    /* renamed from: c */
    private static Map<ByteString, Integer> m32346c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f40421d.length);
        int i = 0;
        while (true) {
            C11897c[] cVarArr = f40421d;
            if (i >= cVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(cVarArr[i].f40415h)) {
                linkedHashMap.put(f40421d[i].f40415h, Integer.valueOf(i));
            }
            i++;
        }
    }

    /* renamed from: com.squareup.okhttp.internal.spdy.d$b */
    /* loaded from: classes5.dex */
    static final class C11900b {

        /* renamed from: a */
        private final C20173c f40433a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C11900b(C20173c cVar) {
            this.f40433a = cVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m32323a(List<C11897c> list) throws IOException {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ByteString asciiLowercase = list.get(i).f40415h.toAsciiLowercase();
                Integer num = (Integer) C11898d.f40422e.get(asciiLowercase);
                if (num != null) {
                    m32324a(num.intValue() + 1, 15, 0);
                    m32322a(list.get(i).f40416i);
                } else {
                    this.f40433a.mo7371m(0);
                    m32322a(asciiLowercase);
                    m32322a(list.get(i).f40416i);
                }
            }
        }

        /* renamed from: a */
        void m32324a(int i, int i2, int i3) throws IOException {
            if (i < i2) {
                this.f40433a.mo7371m(i | i3);
                return;
            }
            this.f40433a.mo7371m(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f40433a.mo7371m(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f40433a.mo7371m(i4);
        }

        /* renamed from: a */
        void m32322a(ByteString byteString) throws IOException {
            m32324a(byteString.size(), 127, 0);
            this.f40433a.mo7376g(byteString);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static ByteString m32347b(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i = 0; i < size; i++) {
            byte b = byteString.getByte(i);
            if (b >= 65 && b <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }
}
