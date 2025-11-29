package p054c.p055a.p060e;

import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import com.zhihu.matisse.filter.Filter;
import io.agora.rtc.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import p054c.p055a.Util;
import p462d.Buffer;
import p462d.BufferedSource;
import p462d.ByteString;
import p462d.Okio;
import p462d.Source;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.a.e.d */
/* loaded from: classes.dex */
public final class Hpack {

    /* renamed from: a */
    static final Header[] f4598a = {new Header(Header.f4594f, ""), new Header(Header.f4591c, "GET"), new Header(Header.f4591c, "POST"), new Header(Header.f4592d, "/"), new Header(Header.f4592d, "/index.html"), new Header(Header.f4593e, "http"), new Header(Header.f4593e, HttpConstants.Scheme.HTTPS), new Header(Header.f4590b, "200"), new Header(Header.f4590b, "204"), new Header(Header.f4590b, "206"), new Header(Header.f4590b, "304"), new Header(Header.f4590b, "400"), new Header(Header.f4590b, "404"), new Header(Header.f4590b, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header(TUIKitConstants.ProfileType.FROM, ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};

    /* renamed from: b */
    static final Map<ByteString, Integer> f4599b = m21411a();

    /* compiled from: Hpack.java */
    /* renamed from: c.a.e.d$a */
    /* loaded from: classes.dex */
    static final class C0842a {

        /* renamed from: a */
        Header[] f4600a;

        /* renamed from: b */
        int f4601b;

        /* renamed from: c */
        int f4602c;

        /* renamed from: d */
        int f4603d;

        /* renamed from: e */
        private final List<Header> f4604e;

        /* renamed from: f */
        private final BufferedSource f4605f;

        /* renamed from: g */
        private final int f4606g;

        /* renamed from: h */
        private int f4607h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0842a(int i, Source sVar) {
            this(i, i, sVar);
        }

        C0842a(int i, int i2, Source sVar) {
            this.f4604e = new ArrayList();
            this.f4600a = new Header[8];
            this.f4601b = this.f4600a.length - 1;
            this.f4602c = 0;
            this.f4603d = 0;
            this.f4606g = i;
            this.f4607h = i2;
            this.f4605f = Okio.m259a(sVar);
        }

        /* renamed from: d */
        private void m21401d() {
            int i = this.f4607h;
            int i2 = this.f4603d;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                m21399e();
            } else {
                m21408a(i2 - i);
            }
        }

        /* renamed from: e */
        private void m21399e() {
            Arrays.fill(this.f4600a, (Object) null);
            this.f4601b = this.f4600a.length - 1;
            this.f4602c = 0;
            this.f4603d = 0;
        }

        /* renamed from: a */
        private int m21408a(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f4600a.length;
                while (true) {
                    length--;
                    if (length < this.f4601b || i <= 0) {
                        break;
                    }
                    i -= this.f4600a[length].f4597i;
                    this.f4603d -= this.f4600a[length].f4597i;
                    this.f4602c--;
                    i2++;
                }
                Header[] cVarArr = this.f4600a;
                int i3 = this.f4601b;
                System.arraycopy(cVarArr, i3 + 1, cVarArr, i3 + 1 + i2, this.f4602c);
                this.f4601b += i2;
            }
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m21409a() throws IOException {
            while (!this.f4605f.mo221d()) {
                int g = this.f4605f.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
                if (g == 128) {
                    throw new IOException("index == 0");
                } else if ((g & 128) == 128) {
                    m21404b(m21407a(g, Constants.ERR_WATERMARKR_INFO) - 1);
                } else if (g == 64) {
                    m21395g();
                } else if ((g & 64) == 64) {
                    m21398e(m21407a(g, 63) - 1);
                } else if ((g & 32) == 32) {
                    this.f4607h = m21407a(g, 31);
                    int i = this.f4607h;
                    if (i < 0 || i > this.f4606g) {
                        throw new IOException("Invalid dynamic table size update " + this.f4607h);
                    }
                    m21401d();
                } else if (g == 16 || g == 0) {
                    m21397f();
                } else {
                    m21400d(m21407a(g, 15) - 1);
                }
            }
        }

        /* renamed from: b */
        public List<Header> m21405b() {
            ArrayList arrayList = new ArrayList(this.f4604e);
            this.f4604e.clear();
            return arrayList;
        }

        /* renamed from: b */
        private void m21404b(int i) throws IOException {
            if (m21394g(i)) {
                this.f4604e.add(Hpack.f4598a[i]);
                return;
            }
            int c = m21402c(i - Hpack.f4598a.length);
            if (c >= 0) {
                Header[] cVarArr = this.f4600a;
                if (c <= cVarArr.length - 1) {
                    this.f4604e.add(cVarArr[c]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: c */
        private int m21402c(int i) {
            return this.f4601b + 1 + i;
        }

        /* renamed from: d */
        private void m21400d(int i) throws IOException {
            this.f4604e.add(new Header(m21396f(i), m21403c()));
        }

        /* renamed from: f */
        private void m21397f() throws IOException {
            this.f4604e.add(new Header(Hpack.m21410a(m21403c()), m21403c()));
        }

        /* renamed from: e */
        private void m21398e(int i) throws IOException {
            m21406a(-1, new Header(m21396f(i), m21403c()));
        }

        /* renamed from: g */
        private void m21395g() throws IOException {
            m21406a(-1, new Header(Hpack.m21410a(m21403c()), m21403c()));
        }

        /* renamed from: f */
        private ByteString m21396f(int i) {
            if (m21394g(i)) {
                return Hpack.f4598a[i].f4595g;
            }
            return this.f4600a[m21402c(i - Hpack.f4598a.length)].f4595g;
        }

        /* renamed from: g */
        private boolean m21394g(int i) {
            return i >= 0 && i <= Hpack.f4598a.length - 1;
        }

        /* renamed from: a */
        private void m21406a(int i, Header cVar) {
            this.f4604e.add(cVar);
            int i2 = cVar.f4597i;
            if (i != -1) {
                i2 -= this.f4600a[m21402c(i)].f4597i;
            }
            int i3 = this.f4607h;
            if (i2 > i3) {
                m21399e();
                return;
            }
            int a = m21408a((this.f4603d + i2) - i3);
            if (i == -1) {
                int i4 = this.f4602c + 1;
                Header[] cVarArr = this.f4600a;
                if (i4 > cVarArr.length) {
                    Header[] cVarArr2 = new Header[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f4601b = this.f4600a.length - 1;
                    this.f4600a = cVarArr2;
                }
                int i5 = this.f4601b;
                this.f4601b = i5 - 1;
                this.f4600a[i5] = cVar;
                this.f4602c++;
            } else {
                this.f4600a[i + m21402c(i) + a] = cVar;
            }
            this.f4603d += i2;
        }

        /* renamed from: h */
        private int m21393h() throws IOException {
            return this.f4605f.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
        }

        /* renamed from: a */
        int m21407a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int h = m21393h();
                if ((h & 128) == 0) {
                    return i2 + (h << i4);
                }
                i2 += (h & Constants.ERR_WATERMARKR_INFO) << i4;
                i4 += 7;
            }
        }

        /* renamed from: c */
        ByteString m21403c() throws IOException {
            int h = m21393h();
            boolean z = (h & 128) == 128;
            int a = m21407a(h, Constants.ERR_WATERMARKR_INFO);
            if (z) {
                return ByteString.m272a(Huffman.m21274a().m21270a(this.f4605f.mo215h(a)));
            }
            return this.f4605f.mo220d(a);
        }
    }

    /* renamed from: a */
    private static Map<ByteString, Integer> m21411a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f4598a.length);
        int i = 0;
        while (true) {
            Header[] cVarArr = f4598a;
            if (i >= cVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(cVarArr[i].f4595g)) {
                linkedHashMap.put(f4598a[i].f4595g, Integer.valueOf(i));
            }
            i++;
        }
    }

    /* compiled from: Hpack.java */
    /* renamed from: c.a.e.d$b */
    /* loaded from: classes.dex */
    static final class C0843b {

        /* renamed from: a */
        int f4608a;

        /* renamed from: b */
        int f4609b;

        /* renamed from: c */
        Header[] f4610c;

        /* renamed from: d */
        int f4611d;

        /* renamed from: e */
        int f4612e;

        /* renamed from: f */
        int f4613f;

        /* renamed from: g */
        private final Buffer f4614g;

        /* renamed from: h */
        private final boolean f4615h;

        /* renamed from: i */
        private int f4616i;

        /* renamed from: j */
        private boolean f4617j;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0843b(Buffer cVar) {
            this(4096, true, cVar);
        }

        C0843b(int i, boolean z, Buffer cVar) {
            this.f4616i = Filter.MAX;
            this.f4610c = new Header[8];
            this.f4611d = this.f4610c.length - 1;
            this.f4612e = 0;
            this.f4613f = 0;
            this.f4608a = i;
            this.f4609b = i;
            this.f4615h = z;
            this.f4614g = cVar;
        }

        /* renamed from: a */
        private void m21392a() {
            Arrays.fill(this.f4610c, (Object) null);
            this.f4611d = this.f4610c.length - 1;
            this.f4612e = 0;
            this.f4613f = 0;
        }

        /* renamed from: b */
        private int m21385b(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f4610c.length;
                while (true) {
                    length--;
                    if (length < this.f4611d || i <= 0) {
                        break;
                    }
                    i -= this.f4610c[length].f4597i;
                    this.f4613f -= this.f4610c[length].f4597i;
                    this.f4612e--;
                    i2++;
                }
                Header[] cVarArr = this.f4610c;
                int i3 = this.f4611d;
                System.arraycopy(cVarArr, i3 + 1, cVarArr, i3 + 1 + i2, this.f4612e);
                Header[] cVarArr2 = this.f4610c;
                int i4 = this.f4611d;
                Arrays.fill(cVarArr2, i4 + 1, i4 + 1 + i2, (Object) null);
                this.f4611d += i2;
            }
            return i2;
        }

        /* renamed from: a */
        private void m21389a(Header cVar) {
            int i = cVar.f4597i;
            int i2 = this.f4609b;
            if (i > i2) {
                m21392a();
                return;
            }
            m21385b((this.f4613f + i) - i2);
            int i3 = this.f4612e + 1;
            Header[] cVarArr = this.f4610c;
            if (i3 > cVarArr.length) {
                Header[] cVarArr2 = new Header[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f4611d = this.f4610c.length - 1;
                this.f4610c = cVarArr2;
            }
            int i4 = this.f4611d;
            this.f4611d = i4 - 1;
            this.f4610c[i4] = cVar;
            this.f4612e++;
            this.f4613f += i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m21387a(List<Header> list) throws IOException {
            int i;
            int i2;
            if (this.f4617j) {
                int i3 = this.f4616i;
                if (i3 < this.f4609b) {
                    m21390a(i3, 31, 32);
                }
                this.f4617j = false;
                this.f4616i = Filter.MAX;
                m21390a(this.f4609b, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                Header cVar = list.get(i4);
                ByteString f = cVar.f4595g.mo188f();
                ByteString fVar = cVar.f4596h;
                Integer num = Hpack.f4599b.get(f);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (i2 > 1 && i2 < 8) {
                        if (Util.m21477a(Hpack.f4598a[i2 - 1].f4596h, fVar)) {
                            i = i2;
                        } else if (Util.m21477a(Hpack.f4598a[i2].f4596h, fVar)) {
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
                    int i5 = this.f4611d + 1;
                    int length = this.f4610c.length;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (Util.m21477a(this.f4610c[i5].f4595g, f)) {
                            if (Util.m21477a(this.f4610c[i5].f4596h, fVar)) {
                                i2 = Hpack.f4598a.length + (i5 - this.f4611d);
                                break;
                            } else if (i == -1) {
                                i = (i5 - this.f4611d) + Hpack.f4598a.length;
                            }
                        }
                        i5++;
                    }
                }
                if (i2 != -1) {
                    m21390a(i2, Constants.ERR_WATERMARKR_INFO, 128);
                } else if (i == -1) {
                    this.f4614g.mo237k(64);
                    m21388a(f);
                    m21388a(fVar);
                    m21389a(cVar);
                } else if (!f.m275a(Header.f4589a) || Header.f4594f.equals(f)) {
                    m21390a(i, 63, 64);
                    m21388a(fVar);
                    m21389a(cVar);
                } else {
                    m21390a(i, 15, 0);
                    m21388a(fVar);
                }
            }
        }

        /* renamed from: a */
        void m21390a(int i, int i2, int i3) {
            if (i < i2) {
                this.f4614g.mo237k(i | i3);
                return;
            }
            this.f4614g.mo237k(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f4614g.mo237k(128 | (i4 & Constants.ERR_WATERMARKR_INFO));
                i4 >>>= 7;
            }
            this.f4614g.mo237k(i4);
        }

        /* renamed from: a */
        void m21388a(ByteString fVar) throws IOException {
            if (!this.f4615h || Huffman.m21274a().m21272a(fVar) >= fVar.mo187g()) {
                m21390a(fVar.mo187g(), Constants.ERR_WATERMARKR_INFO, 0);
                this.f4614g.mo244b(fVar);
                return;
            }
            Buffer cVar = new Buffer();
            Huffman.m21274a().m21271a(fVar, cVar);
            ByteString o = cVar.m283o();
            m21390a(o.mo187g(), Constants.ERR_WATERMARKR_INFO, 128);
            this.f4614g.mo244b(o);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m21391a(int i) {
            this.f4608a = i;
            int min = Math.min(i, 16384);
            int i2 = this.f4609b;
            if (i2 != min) {
                if (min < i2) {
                    this.f4616i = Math.min(this.f4616i, min);
                }
                this.f4617j = true;
                this.f4609b = min;
                m21386b();
            }
        }

        /* renamed from: b */
        private void m21386b() {
            int i = this.f4609b;
            int i2 = this.f4613f;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                m21392a();
            } else {
                m21385b(i2 - i);
            }
        }
    }

    /* renamed from: a */
    static ByteString m21410a(ByteString fVar) throws IOException {
        int g = fVar.mo187g();
        for (int i = 0; i < g; i++) {
            byte a = fVar.mo198a(i);
            if (a >= 65 && a <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.mo199a());
            }
        }
        return fVar;
    }
}
