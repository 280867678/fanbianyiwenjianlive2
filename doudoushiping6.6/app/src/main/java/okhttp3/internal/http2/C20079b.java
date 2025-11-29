package okhttp3.internal.http2;

import com.alipay.sdk.p084f.AbstractC2772e;
import com.alipay.sdk.widget.C2812j;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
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
import okhttp3.internal.C20026c;
import okio.AbstractC20178e;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20173c;
import okio.C20188o;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.http2.b */
/* loaded from: classes.dex */
public final class C20079b {

    /* renamed from: a */
    static final C20077a[] f61883a = {new C20077a(C20077a.f61879k, ""), new C20077a(C20077a.f61876h, "GET"), new C20077a(C20077a.f61876h, "POST"), new C20077a(C20077a.f61877i, "/"), new C20077a(C20077a.f61877i, "/index.html"), new C20077a(C20077a.f61878j, "http"), new C20077a(C20077a.f61878j, "https"), new C20077a(C20077a.f61875g, "200"), new C20077a(C20077a.f61875g, ConstantUtils.QM_TASK_STATUS_204), new C20077a(C20077a.f61875g, "206"), new C20077a(C20077a.f61875g, "304"), new C20077a(C20077a.f61875g, "400"), new C20077a(C20077a.f61875g, "404"), new C20077a(C20077a.f61875g, "500"), new C20077a("accept-charset", ""), new C20077a("accept-encoding", "gzip, deflate"), new C20077a("accept-language", ""), new C20077a("accept-ranges", ""), new C20077a("accept", ""), new C20077a("access-control-allow-origin", ""), new C20077a("age", ""), new C20077a("allow", ""), new C20077a("authorization", ""), new C20077a("cache-control", ""), new C20077a("content-disposition", ""), new C20077a("content-encoding", ""), new C20077a("content-language", ""), new C20077a("content-length", ""), new C20077a("content-location", ""), new C20077a("content-range", ""), new C20077a(AbstractC2772e.f5647d, ""), new C20077a("cookie", ""), new C20077a("date", ""), new C20077a(TransferTable.f7672p, ""), new C20077a("expect", ""), new C20077a("expires", ""), new C20077a("from", ""), new C20077a("host", ""), new C20077a("if-match", ""), new C20077a("if-modified-since", ""), new C20077a("if-none-match", ""), new C20077a("if-range", ""), new C20077a("if-unmodified-since", ""), new C20077a("last-modified", ""), new C20077a("link", ""), new C20077a(C16310c.f50908v, ""), new C20077a("max-forwards", ""), new C20077a("proxy-authenticate", ""), new C20077a("proxy-authorization", ""), new C20077a("range", ""), new C20077a("referer", ""), new C20077a(C2812j.f5818l, ""), new C20077a("retry-after", ""), new C20077a("server", ""), new C20077a("set-cookie", ""), new C20077a("strict-transport-security", ""), new C20077a("transfer-encoding", ""), new C20077a("user-agent", ""), new C20077a("vary", ""), new C20077a(C16443b.f51488Y, ""), new C20077a("www-authenticate", "")};

    /* renamed from: b */
    static final Map<ByteString, Integer> f61884b = m8129a();

    /* renamed from: c */
    private static final int f61885c = 15;

    /* renamed from: d */
    private static final int f61886d = 31;

    /* renamed from: e */
    private static final int f61887e = 63;

    /* renamed from: f */
    private static final int f61888f = 127;

    private C20079b() {
    }

    /* renamed from: okhttp3.internal.http2.b$a */
    /* loaded from: classes.dex */
    static final class C20080a {

        /* renamed from: a */
        C20077a[] f61889a;

        /* renamed from: b */
        int f61890b;

        /* renamed from: c */
        int f61891c;

        /* renamed from: d */
        int f61892d;

        /* renamed from: e */
        private final List<C20077a> f61893e;

        /* renamed from: f */
        private final AbstractC20178e f61894f;

        /* renamed from: g */
        private final int f61895g;

        /* renamed from: h */
        private int f61896h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C20080a(int i, AbstractC20204w wVar) {
            this(i, i, wVar);
        }

        C20080a(int i, int i2, AbstractC20204w wVar) {
            this.f61893e = new ArrayList();
            this.f61889a = new C20077a[8];
            this.f61890b = this.f61889a.length - 1;
            this.f61891c = 0;
            this.f61892d = 0;
            this.f61895g = i;
            this.f61896h = i2;
            this.f61894f = C20188o.m7401a(wVar);
        }

        /* renamed from: a */
        int m8127a() {
            return this.f61896h;
        }

        /* renamed from: e */
        private void m8117e() {
            int i = this.f61896h;
            int i2 = this.f61892d;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                m8115f();
            } else {
                m8126a(i2 - i);
            }
        }

        /* renamed from: f */
        private void m8115f() {
            Arrays.fill(this.f61889a, (Object) null);
            this.f61890b = this.f61889a.length - 1;
            this.f61891c = 0;
            this.f61892d = 0;
        }

        /* renamed from: a */
        private int m8126a(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f61889a.length;
                while (true) {
                    length--;
                    if (length < this.f61890b || i <= 0) {
                        break;
                    }
                    i -= this.f61889a[length].f61882n;
                    this.f61892d -= this.f61889a[length].f61882n;
                    this.f61891c--;
                    i2++;
                }
                C20077a[] aVarArr = this.f61889a;
                int i3 = this.f61890b;
                System.arraycopy(aVarArr, i3 + 1, aVarArr, i3 + 1 + i2, this.f61891c);
                this.f61890b += i2;
            }
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void m8123b() throws IOException {
            while (!this.f61894f.mo7343f()) {
                int i = this.f61894f.mo7339i() & 255;
                if (i == 128) {
                    throw new IOException("index == 0");
                } else if ((i & 128) == 128) {
                    m8122b(m8125a(i, 127) - 1);
                } else if (i == 64) {
                    m8111h();
                } else if ((i & 64) == 64) {
                    m8116e(m8125a(i, 63) - 1);
                } else if ((i & 32) == 32) {
                    this.f61896h = m8125a(i, 31);
                    int i2 = this.f61896h;
                    if (i2 < 0 || i2 > this.f61895g) {
                        throw new IOException("Invalid dynamic table size update " + this.f61896h);
                    }
                    m8117e();
                } else if (i == 16 || i == 0) {
                    m8113g();
                } else {
                    m8118d(m8125a(i, 15) - 1);
                }
            }
        }

        /* renamed from: c */
        public List<C20077a> m8121c() {
            ArrayList arrayList = new ArrayList(this.f61893e);
            this.f61893e.clear();
            return arrayList;
        }

        /* renamed from: b */
        private void m8122b(int i) throws IOException {
            if (m8112g(i)) {
                this.f61893e.add(C20079b.f61883a[i]);
                return;
            }
            int c = m8120c(i - C20079b.f61883a.length);
            if (c >= 0) {
                C20077a[] aVarArr = this.f61889a;
                if (c < aVarArr.length) {
                    this.f61893e.add(aVarArr[c]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: c */
        private int m8120c(int i) {
            return this.f61890b + 1 + i;
        }

        /* renamed from: d */
        private void m8118d(int i) throws IOException {
            this.f61893e.add(new C20077a(m8114f(i), m8119d()));
        }

        /* renamed from: g */
        private void m8113g() throws IOException {
            this.f61893e.add(new C20077a(C20079b.m8128a(m8119d()), m8119d()));
        }

        /* renamed from: e */
        private void m8116e(int i) throws IOException {
            m8124a(-1, new C20077a(m8114f(i), m8119d()));
        }

        /* renamed from: h */
        private void m8111h() throws IOException {
            m8124a(-1, new C20077a(C20079b.m8128a(m8119d()), m8119d()));
        }

        /* renamed from: f */
        private ByteString m8114f(int i) throws IOException {
            if (m8112g(i)) {
                return C20079b.f61883a[i].f61880l;
            }
            int c = m8120c(i - C20079b.f61883a.length);
            if (c >= 0) {
                C20077a[] aVarArr = this.f61889a;
                if (c < aVarArr.length) {
                    return aVarArr[c].f61880l;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: g */
        private boolean m8112g(int i) {
            return i >= 0 && i <= C20079b.f61883a.length - 1;
        }

        /* renamed from: a */
        private void m8124a(int i, C20077a aVar) {
            this.f61893e.add(aVar);
            int i2 = aVar.f61882n;
            if (i != -1) {
                i2 -= this.f61889a[m8120c(i)].f61882n;
            }
            int i3 = this.f61896h;
            if (i2 > i3) {
                m8115f();
                return;
            }
            int a = m8126a((this.f61892d + i2) - i3);
            if (i == -1) {
                int i4 = this.f61891c + 1;
                C20077a[] aVarArr = this.f61889a;
                if (i4 > aVarArr.length) {
                    C20077a[] aVarArr2 = new C20077a[aVarArr.length * 2];
                    System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                    this.f61890b = this.f61889a.length - 1;
                    this.f61889a = aVarArr2;
                }
                int i5 = this.f61890b;
                this.f61890b = i5 - 1;
                this.f61889a[i5] = aVar;
                this.f61891c++;
            } else {
                this.f61889a[i + m8120c(i) + a] = aVar;
            }
            this.f61892d += i2;
        }

        /* renamed from: i */
        private int m8110i() throws IOException {
            return this.f61894f.mo7339i() & 255;
        }

        /* renamed from: a */
        int m8125a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int i5 = m8110i();
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }

        /* renamed from: d */
        ByteString m8119d() throws IOException {
            int i = m8110i();
            boolean z = (i & 128) == 128;
            int a = m8125a(i, 127);
            if (z) {
                return ByteString.m7513of(C20108i.m7967a().m7963a(this.f61894f.mo7340h(a)));
            }
            return this.f61894f.mo7345d(a);
        }
    }

    /* renamed from: a */
    private static Map<ByteString, Integer> m8129a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f61883a.length);
        int i = 0;
        while (true) {
            C20077a[] aVarArr = f61883a;
            if (i >= aVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(aVarArr[i].f61880l)) {
                linkedHashMap.put(f61883a[i].f61880l, Integer.valueOf(i));
            }
            i++;
        }
    }

    /* renamed from: okhttp3.internal.http2.b$b */
    /* loaded from: classes.dex */
    static final class C20081b {

        /* renamed from: g */
        private static final int f61897g = 4096;

        /* renamed from: h */
        private static final int f61898h = 16384;

        /* renamed from: a */
        int f61899a;

        /* renamed from: b */
        int f61900b;

        /* renamed from: c */
        C20077a[] f61901c;

        /* renamed from: d */
        int f61902d;

        /* renamed from: e */
        int f61903e;

        /* renamed from: f */
        int f61904f;

        /* renamed from: i */
        private final C20173c f61905i;

        /* renamed from: j */
        private final boolean f61906j;

        /* renamed from: k */
        private int f61907k;

        /* renamed from: l */
        private boolean f61908l;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C20081b(C20173c cVar) {
            this(4096, true, cVar);
        }

        C20081b(int i, boolean z, C20173c cVar) {
            this.f61907k = Integer.MAX_VALUE;
            this.f61901c = new C20077a[8];
            this.f61902d = this.f61901c.length - 1;
            this.f61903e = 0;
            this.f61904f = 0;
            this.f61899a = i;
            this.f61900b = i;
            this.f61906j = z;
            this.f61905i = cVar;
        }

        /* renamed from: a */
        private void m8109a() {
            Arrays.fill(this.f61901c, (Object) null);
            this.f61902d = this.f61901c.length - 1;
            this.f61903e = 0;
            this.f61904f = 0;
        }

        /* renamed from: b */
        private int m8102b(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f61901c.length;
                while (true) {
                    length--;
                    if (length < this.f61902d || i <= 0) {
                        break;
                    }
                    i -= this.f61901c[length].f61882n;
                    this.f61904f -= this.f61901c[length].f61882n;
                    this.f61903e--;
                    i2++;
                }
                C20077a[] aVarArr = this.f61901c;
                int i3 = this.f61902d;
                System.arraycopy(aVarArr, i3 + 1, aVarArr, i3 + 1 + i2, this.f61903e);
                C20077a[] aVarArr2 = this.f61901c;
                int i4 = this.f61902d;
                Arrays.fill(aVarArr2, i4 + 1, i4 + 1 + i2, (Object) null);
                this.f61902d += i2;
            }
            return i2;
        }

        /* renamed from: a */
        private void m8105a(C20077a aVar) {
            int i = aVar.f61882n;
            int i2 = this.f61900b;
            if (i > i2) {
                m8109a();
                return;
            }
            m8102b((this.f61904f + i) - i2);
            int i3 = this.f61903e + 1;
            C20077a[] aVarArr = this.f61901c;
            if (i3 > aVarArr.length) {
                C20077a[] aVarArr2 = new C20077a[aVarArr.length * 2];
                System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                this.f61902d = this.f61901c.length - 1;
                this.f61901c = aVarArr2;
            }
            int i4 = this.f61902d;
            this.f61902d = i4 - 1;
            this.f61901c[i4] = aVar;
            this.f61903e++;
            this.f61904f += i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m8106a(List<C20077a> list) throws IOException {
            int i;
            int i2;
            if (this.f61908l) {
                int i3 = this.f61907k;
                if (i3 < this.f61900b) {
                    m8107a(i3, 31, 32);
                }
                this.f61908l = false;
                this.f61907k = Integer.MAX_VALUE;
                m8107a(this.f61900b, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C20077a aVar = list.get(i4);
                ByteString asciiLowercase = aVar.f61880l.toAsciiLowercase();
                ByteString byteString = aVar.f61881m;
                Integer num = C20079b.f61884b.get(asciiLowercase);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (i2 > 1 && i2 < 8) {
                        if (C20026c.m8334a(C20079b.f61883a[i2 - 1].f61881m, byteString)) {
                            i = i2;
                        } else if (C20026c.m8334a(C20079b.f61883a[i2].f61881m, byteString)) {
                            i2++;
                            i = i2;
                        }
                    }
                    i = i2;
                    i2 = -1;
                } else {
                    i2 = -1;
                    i = -1;
                }
                if (i2 == -1) {
                    int i5 = this.f61902d + 1;
                    int length = this.f61901c.length;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (C20026c.m8334a(this.f61901c[i5].f61880l, asciiLowercase)) {
                            if (C20026c.m8334a(this.f61901c[i5].f61881m, byteString)) {
                                i2 = C20079b.f61883a.length + (i5 - this.f61902d);
                                break;
                            } else if (i == -1) {
                                i = (i5 - this.f61902d) + C20079b.f61883a.length;
                            }
                        }
                        i5++;
                    }
                }
                if (i2 != -1) {
                    m8107a(i2, 127, 128);
                } else if (i == -1) {
                    this.f61905i.mo7371m(64);
                    m8104a(asciiLowercase);
                    m8104a(byteString);
                    m8105a(aVar);
                } else if (!asciiLowercase.startsWith(C20077a.f61869a) || C20077a.f61879k.equals(asciiLowercase)) {
                    m8107a(i, 63, 64);
                    m8104a(byteString);
                    m8105a(aVar);
                } else {
                    m8107a(i, 15, 0);
                    m8104a(byteString);
                }
            }
        }

        /* renamed from: a */
        void m8107a(int i, int i2, int i3) {
            if (i < i2) {
                this.f61905i.mo7371m(i | i3);
                return;
            }
            this.f61905i.mo7371m(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f61905i.mo7371m(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f61905i.mo7371m(i4);
        }

        /* renamed from: a */
        void m8104a(ByteString byteString) throws IOException {
            if (!this.f61906j || C20108i.m7967a().m7965a(byteString) >= byteString.size()) {
                m8107a(byteString.size(), 127, 0);
                this.f61905i.mo7376g(byteString);
                return;
            }
            C20173c cVar = new C20173c();
            C20108i.m7967a().m7964a(byteString, cVar);
            ByteString r = cVar.mo7329r();
            m8107a(r.size(), 127, 128);
            this.f61905i.mo7376g(r);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m8108a(int i) {
            this.f61899a = i;
            int min = Math.min(i, 16384);
            int i2 = this.f61900b;
            if (i2 != min) {
                if (min < i2) {
                    this.f61907k = Math.min(this.f61907k, min);
                }
                this.f61908l = true;
                this.f61900b = min;
                m8103b();
            }
        }

        /* renamed from: b */
        private void m8103b() {
            int i = this.f61900b;
            int i2 = this.f61904f;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                m8109a();
            } else {
                m8102b(i2 - i);
            }
        }
    }

    /* renamed from: a */
    static ByteString m8128a(ByteString byteString) throws IOException {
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
