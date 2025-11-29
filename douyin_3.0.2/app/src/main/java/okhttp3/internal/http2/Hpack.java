package okhttp3.internal.http2;

import com.alipay.sdk.p106a.C1423b;
import com.alipay.sdk.p112f.AbstractC1472e;
import com.alipay.sdk.widget.C1509d;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.Progress;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.C6448c;
import okio.AbstractC6539x;
import okio.BufferedSource;
import okio.ByteString;
import okio.C6525c;
import okio.Okio;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.http2.b */
/* loaded from: classes2.dex */
public final class Hpack {

    /* renamed from: a */
    static final Header[] f33429a = {new Header(Header.f33425k, ""), new Header(Header.f33422h, "GET"), new Header(Header.f33422h, "POST"), new Header(Header.f33423i, "/"), new Header(Header.f33423i, "/index.html"), new Header(Header.f33424j, "http"), new Header(Header.f33424j, C1423b.f9588a), new Header(Header.f33421g, "200"), new Header(Header.f33421g, "204"), new Header(Header.f33421g, "206"), new Header(Header.f33421g, "304"), new Header(Header.f33421g, "400"), new Header(Header.f33421g, "404"), new Header(Header.f33421g, "500"), new Header("accept-charset", ""), new Header("accept-encoding", HttpHeaders.HEAD_VALUE_ACCEPT_ENCODING), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header(AbstractC1472e.f9891d, ""), new Header(SerializableCookie.COOKIE, ""), new Header(Progress.DATE, ""), new Header(FileDownloadModel.f25366l, ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header(FirebaseAnalytics.C4012b.f22927p, ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header(C1509d.f10060n, ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};

    /* renamed from: b */
    static final Map<ByteString, Integer> f33430b = m1422a();

    /* renamed from: c */
    private static final int f33431c = 15;

    /* renamed from: d */
    private static final int f33432d = 31;

    /* renamed from: e */
    private static final int f33433e = 63;

    /* renamed from: f */
    private static final int f33434f = 127;

    private Hpack() {
    }

    /* compiled from: Hpack.java */
    /* renamed from: okhttp3.internal.http2.b$a */
    /* loaded from: classes2.dex */
    static final class C6470a {

        /* renamed from: a */
        Header[] f33435a;

        /* renamed from: b */
        int f33436b;

        /* renamed from: c */
        int f33437c;

        /* renamed from: d */
        int f33438d;

        /* renamed from: e */
        private final List<Header> f33439e;

        /* renamed from: f */
        private final BufferedSource f33440f;

        /* renamed from: g */
        private final int f33441g;

        /* renamed from: h */
        private int f33442h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C6470a(int i, AbstractC6539x xVar) {
            this(i, i, xVar);
        }

        C6470a(int i, int i2, AbstractC6539x xVar) {
            this.f33439e = new ArrayList();
            this.f33435a = new Header[8];
            this.f33436b = this.f33435a.length - 1;
            this.f33437c = 0;
            this.f33438d = 0;
            this.f33441g = i;
            this.f33442h = i2;
            this.f33440f = Okio.m707a(xVar);
        }

        /* renamed from: a */
        int m1420a() {
            return this.f33442h;
        }

        /* renamed from: e */
        private void m1410e() {
            int i = this.f33442h;
            int i2 = this.f33438d;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                m1408f();
            } else {
                m1419a(i2 - i);
            }
        }

        /* renamed from: f */
        private void m1408f() {
            Arrays.fill(this.f33435a, (Object) null);
            this.f33436b = this.f33435a.length - 1;
            this.f33437c = 0;
            this.f33438d = 0;
        }

        /* renamed from: a */
        private int m1419a(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f33435a.length;
                while (true) {
                    length--;
                    if (length < this.f33436b || i <= 0) {
                        break;
                    }
                    i -= this.f33435a[length].f33428n;
                    this.f33438d -= this.f33435a[length].f33428n;
                    this.f33437c--;
                    i2++;
                }
                Header[] aVarArr = this.f33435a;
                int i3 = this.f33436b;
                System.arraycopy(aVarArr, i3 + 1, aVarArr, i3 + 1 + i2, this.f33437c);
                this.f33436b += i2;
            }
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void m1416b() throws IOException {
            while (!this.f33440f.mo648g()) {
                int j = this.f33440f.mo644j() & 255;
                if (j == 128) {
                    throw new IOException("index == 0");
                } else if ((j & 128) == 128) {
                    m1415b(m1418a(j, 127) - 1);
                } else if (j == 64) {
                    m1404h();
                } else if ((j & 64) == 64) {
                    m1409e(m1418a(j, 63) - 1);
                } else if ((j & 32) == 32) {
                    this.f33442h = m1418a(j, 31);
                    int i = this.f33442h;
                    if (i < 0 || i > this.f33441g) {
                        throw new IOException("Invalid dynamic table size update " + this.f33442h);
                    }
                    m1410e();
                } else if (j == 16 || j == 0) {
                    m1406g();
                } else {
                    m1411d(m1418a(j, 15) - 1);
                }
            }
        }

        /* renamed from: c */
        public List<Header> m1414c() {
            ArrayList arrayList = new ArrayList(this.f33439e);
            this.f33439e.clear();
            return arrayList;
        }

        /* renamed from: b */
        private void m1415b(int i) throws IOException {
            if (m1405g(i)) {
                this.f33439e.add(Hpack.f33429a[i]);
                return;
            }
            int c = m1413c(i - Hpack.f33429a.length);
            if (c >= 0) {
                Header[] aVarArr = this.f33435a;
                if (c < aVarArr.length) {
                    this.f33439e.add(aVarArr[c]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: c */
        private int m1413c(int i) {
            return this.f33436b + 1 + i;
        }

        /* renamed from: d */
        private void m1411d(int i) throws IOException {
            this.f33439e.add(new Header(m1407f(i), m1412d()));
        }

        /* renamed from: g */
        private void m1406g() throws IOException {
            this.f33439e.add(new Header(Hpack.m1421a(m1412d()), m1412d()));
        }

        /* renamed from: e */
        private void m1409e(int i) throws IOException {
            m1417a(-1, new Header(m1407f(i), m1412d()));
        }

        /* renamed from: h */
        private void m1404h() throws IOException {
            m1417a(-1, new Header(Hpack.m1421a(m1412d()), m1412d()));
        }

        /* renamed from: f */
        private ByteString m1407f(int i) throws IOException {
            if (m1405g(i)) {
                return Hpack.f33429a[i].f33426l;
            }
            int c = m1413c(i - Hpack.f33429a.length);
            if (c >= 0) {
                Header[] aVarArr = this.f33435a;
                if (c < aVarArr.length) {
                    return aVarArr[c].f33426l;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: g */
        private boolean m1405g(int i) {
            return i >= 0 && i <= Hpack.f33429a.length - 1;
        }

        /* renamed from: a */
        private void m1417a(int i, Header aVar) {
            this.f33439e.add(aVar);
            int i2 = aVar.f33428n;
            if (i != -1) {
                i2 -= this.f33435a[m1413c(i)].f33428n;
            }
            int i3 = this.f33442h;
            if (i2 > i3) {
                m1408f();
                return;
            }
            int a = m1419a((this.f33438d + i2) - i3);
            if (i == -1) {
                int i4 = this.f33437c + 1;
                Header[] aVarArr = this.f33435a;
                if (i4 > aVarArr.length) {
                    Header[] aVarArr2 = new Header[aVarArr.length * 2];
                    System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                    this.f33436b = this.f33435a.length - 1;
                    this.f33435a = aVarArr2;
                }
                int i5 = this.f33436b;
                this.f33436b = i5 - 1;
                this.f33435a[i5] = aVar;
                this.f33437c++;
            } else {
                this.f33435a[i + m1413c(i) + a] = aVar;
            }
            this.f33438d += i2;
        }

        /* renamed from: i */
        private int m1403i() throws IOException {
            return this.f33440f.mo644j() & 255;
        }

        /* renamed from: a */
        int m1418a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int i5 = m1403i();
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }

        /* renamed from: d */
        ByteString m1412d() throws IOException {
            int i = m1403i();
            boolean z = (i & 128) == 128;
            int a = m1418a(i, 127);
            if (z) {
                return ByteString.m824of(Huffman.m1260a().m1256a(this.f33440f.mo646h(a)));
            }
            return this.f33440f.mo651d(a);
        }
    }

    /* renamed from: a */
    private static Map<ByteString, Integer> m1422a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f33429a.length);
        int i = 0;
        while (true) {
            Header[] aVarArr = f33429a;
            if (i >= aVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(aVarArr[i].f33426l)) {
                linkedHashMap.put(f33429a[i].f33426l, Integer.valueOf(i));
            }
            i++;
        }
    }

    /* compiled from: Hpack.java */
    /* renamed from: okhttp3.internal.http2.b$b */
    /* loaded from: classes2.dex */
    static final class C6471b {

        /* renamed from: g */
        private static final int f33443g = 4096;

        /* renamed from: h */
        private static final int f33444h = 16384;

        /* renamed from: a */
        int f33445a;

        /* renamed from: b */
        int f33446b;

        /* renamed from: c */
        Header[] f33447c;

        /* renamed from: d */
        int f33448d;

        /* renamed from: e */
        int f33449e;

        /* renamed from: f */
        int f33450f;

        /* renamed from: i */
        private final C6525c f33451i;

        /* renamed from: j */
        private final boolean f33452j;

        /* renamed from: k */
        private int f33453k;

        /* renamed from: l */
        private boolean f33454l;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C6471b(C6525c cVar) {
            this(4096, true, cVar);
        }

        C6471b(int i, boolean z, C6525c cVar) {
            this.f33453k = Integer.MAX_VALUE;
            this.f33447c = new Header[8];
            this.f33448d = this.f33447c.length - 1;
            this.f33449e = 0;
            this.f33450f = 0;
            this.f33445a = i;
            this.f33446b = i;
            this.f33452j = z;
            this.f33451i = cVar;
        }

        /* renamed from: a */
        private void m1402a() {
            Arrays.fill(this.f33447c, (Object) null);
            this.f33448d = this.f33447c.length - 1;
            this.f33449e = 0;
            this.f33450f = 0;
        }

        /* renamed from: b */
        private int m1395b(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f33447c.length;
                while (true) {
                    length--;
                    if (length < this.f33448d || i <= 0) {
                        break;
                    }
                    i -= this.f33447c[length].f33428n;
                    this.f33450f -= this.f33447c[length].f33428n;
                    this.f33449e--;
                    i2++;
                }
                Header[] aVarArr = this.f33447c;
                int i3 = this.f33448d;
                System.arraycopy(aVarArr, i3 + 1, aVarArr, i3 + 1 + i2, this.f33449e);
                Header[] aVarArr2 = this.f33447c;
                int i4 = this.f33448d;
                Arrays.fill(aVarArr2, i4 + 1, i4 + 1 + i2, (Object) null);
                this.f33448d += i2;
            }
            return i2;
        }

        /* renamed from: a */
        private void m1398a(Header aVar) {
            int i = aVar.f33428n;
            int i2 = this.f33446b;
            if (i > i2) {
                m1402a();
                return;
            }
            m1395b((this.f33450f + i) - i2);
            int i3 = this.f33449e + 1;
            Header[] aVarArr = this.f33447c;
            if (i3 > aVarArr.length) {
                Header[] aVarArr2 = new Header[aVarArr.length * 2];
                System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                this.f33448d = this.f33447c.length - 1;
                this.f33447c = aVarArr2;
            }
            int i4 = this.f33448d;
            this.f33448d = i4 - 1;
            this.f33447c[i4] = aVar;
            this.f33449e++;
            this.f33450f += i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m1399a(List<Header> list) throws IOException {
            int i;
            int i2;
            if (this.f33454l) {
                int i3 = this.f33453k;
                if (i3 < this.f33446b) {
                    m1400a(i3, 31, 32);
                }
                this.f33454l = false;
                this.f33453k = Integer.MAX_VALUE;
                m1400a(this.f33446b, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                Header aVar = list.get(i4);
                ByteString asciiLowercase = aVar.f33426l.toAsciiLowercase();
                ByteString byteString = aVar.f33427m;
                Integer num = Hpack.f33430b.get(asciiLowercase);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (i2 > 1 && i2 < 8) {
                        if (C6448c.m1639a(Hpack.f33429a[i2 - 1].f33427m, byteString)) {
                            i = i2;
                        } else if (C6448c.m1639a(Hpack.f33429a[i2].f33427m, byteString)) {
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
                    int i5 = this.f33448d + 1;
                    int length = this.f33447c.length;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (C6448c.m1639a(this.f33447c[i5].f33426l, asciiLowercase)) {
                            if (C6448c.m1639a(this.f33447c[i5].f33427m, byteString)) {
                                i2 = Hpack.f33429a.length + (i5 - this.f33448d);
                                break;
                            } else if (i == -1) {
                                i = (i5 - this.f33448d) + Hpack.f33429a.length;
                            }
                        }
                        i5++;
                    }
                }
                if (i2 != -1) {
                    m1400a(i2, 127, 128);
                } else if (i == -1) {
                    this.f33451i.mo677m(64);
                    m1397a(asciiLowercase);
                    m1397a(byteString);
                    m1398a(aVar);
                } else if (!asciiLowercase.startsWith(Header.f33415a) || Header.f33425k.equals(asciiLowercase)) {
                    m1400a(i, 63, 64);
                    m1397a(byteString);
                    m1398a(aVar);
                } else {
                    m1400a(i, 15, 0);
                    m1397a(byteString);
                }
            }
        }

        /* renamed from: a */
        void m1400a(int i, int i2, int i3) {
            if (i < i2) {
                this.f33451i.mo677m(i | i3);
                return;
            }
            this.f33451i.mo677m(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f33451i.mo677m(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f33451i.mo677m(i4);
        }

        /* renamed from: a */
        void m1397a(ByteString byteString) throws IOException {
            if (!this.f33452j || Huffman.m1260a().m1258a(byteString) >= byteString.size()) {
                m1400a(byteString.size(), 127, 0);
                this.f33451i.mo682g(byteString);
                return;
            }
            C6525c cVar = new C6525c();
            Huffman.m1260a().m1257a(byteString, cVar);
            ByteString s = cVar.mo635s();
            m1400a(s.size(), 127, 128);
            this.f33451i.mo682g(s);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m1401a(int i) {
            this.f33445a = i;
            int min = Math.min(i, 16384);
            int i2 = this.f33446b;
            if (i2 != min) {
                if (min < i2) {
                    this.f33453k = Math.min(this.f33453k, min);
                }
                this.f33454l = true;
                this.f33446b = min;
                m1396b();
            }
        }

        /* renamed from: b */
        private void m1396b() {
            int i = this.f33446b;
            int i2 = this.f33450f;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                m1402a();
            } else {
                m1395b(i2 - i);
            }
        }
    }

    /* renamed from: a */
    static ByteString m1421a(ByteString byteString) throws IOException {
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
