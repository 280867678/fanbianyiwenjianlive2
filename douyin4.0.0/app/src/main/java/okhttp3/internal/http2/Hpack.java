package okhttp3.internal.http2;

import com.alipay.sdk.p113a.C1635b;
import com.alipay.sdk.p119f.AbstractC1684e;
import com.alipay.sdk.widget.C1721d;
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
import okhttp3.internal.C7516c;
import okio.AbstractC7607x;
import okio.BufferedSource;
import okio.ByteString;
import okio.C7593c;
import okio.Okio;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.http2.b */
/* loaded from: classes2.dex */
public final class Hpack {

    /* renamed from: a */
    static final Header[] f36947a = {new Header(Header.f36943k, ""), new Header(Header.f36940h, "GET"), new Header(Header.f36940h, "POST"), new Header(Header.f36941i, "/"), new Header(Header.f36941i, "/index.html"), new Header(Header.f36942j, "http"), new Header(Header.f36942j, C1635b.f11118a), new Header(Header.f36939g, "200"), new Header(Header.f36939g, "204"), new Header(Header.f36939g, "206"), new Header(Header.f36939g, "304"), new Header(Header.f36939g, "400"), new Header(Header.f36939g, "404"), new Header(Header.f36939g, "500"), new Header("accept-charset", ""), new Header("accept-encoding", HttpHeaders.HEAD_VALUE_ACCEPT_ENCODING), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header(AbstractC1684e.f11421d, ""), new Header(SerializableCookie.COOKIE, ""), new Header(Progress.DATE, ""), new Header(FileDownloadModel.f27550l, ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header(FirebaseAnalytics.C4375b.f24953p, ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header(C1721d.f11590n, ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};

    /* renamed from: b */
    static final Map<ByteString, Integer> f36948b = m1422a();

    /* renamed from: c */
    private static final int f36949c = 15;

    /* renamed from: d */
    private static final int f36950d = 31;

    /* renamed from: e */
    private static final int f36951e = 63;

    /* renamed from: f */
    private static final int f36952f = 127;

    private Hpack() {
    }

    /* compiled from: Hpack.java */
    /* renamed from: okhttp3.internal.http2.b$a */
    /* loaded from: classes2.dex */
    static final class C7538a {

        /* renamed from: a */
        Header[] f36953a;

        /* renamed from: b */
        int f36954b;

        /* renamed from: c */
        int f36955c;

        /* renamed from: d */
        int f36956d;

        /* renamed from: e */
        private final List<Header> f36957e;

        /* renamed from: f */
        private final BufferedSource f36958f;

        /* renamed from: g */
        private final int f36959g;

        /* renamed from: h */
        private int f36960h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7538a(int i, AbstractC7607x xVar) {
            this(i, i, xVar);
        }

        C7538a(int i, int i2, AbstractC7607x xVar) {
            this.f36957e = new ArrayList();
            this.f36953a = new Header[8];
            this.f36954b = this.f36953a.length - 1;
            this.f36955c = 0;
            this.f36956d = 0;
            this.f36959g = i;
            this.f36960h = i2;
            this.f36958f = Okio.m707a(xVar);
        }

        /* renamed from: a */
        int m1420a() {
            return this.f36960h;
        }

        /* renamed from: e */
        private void m1410e() {
            int i = this.f36960h;
            int i2 = this.f36956d;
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
            Arrays.fill(this.f36953a, (Object) null);
            this.f36954b = this.f36953a.length - 1;
            this.f36955c = 0;
            this.f36956d = 0;
        }

        /* renamed from: a */
        private int m1419a(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f36953a.length;
                while (true) {
                    length--;
                    if (length < this.f36954b || i <= 0) {
                        break;
                    }
                    i -= this.f36953a[length].f36946n;
                    this.f36956d -= this.f36953a[length].f36946n;
                    this.f36955c--;
                    i2++;
                }
                Header[] aVarArr = this.f36953a;
                int i3 = this.f36954b;
                System.arraycopy(aVarArr, i3 + 1, aVarArr, i3 + 1 + i2, this.f36955c);
                this.f36954b += i2;
            }
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void m1416b() throws IOException {
            while (!this.f36958f.mo648g()) {
                int j = this.f36958f.mo644j() & 255;
                if (j == 128) {
                    throw new IOException("index == 0");
                } else if ((j & 128) == 128) {
                    m1415b(m1418a(j, 127) - 1);
                } else if (j == 64) {
                    m1404h();
                } else if ((j & 64) == 64) {
                    m1409e(m1418a(j, 63) - 1);
                } else if ((j & 32) == 32) {
                    this.f36960h = m1418a(j, 31);
                    int i = this.f36960h;
                    if (i < 0 || i > this.f36959g) {
                        throw new IOException("Invalid dynamic table size update " + this.f36960h);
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
            ArrayList arrayList = new ArrayList(this.f36957e);
            this.f36957e.clear();
            return arrayList;
        }

        /* renamed from: b */
        private void m1415b(int i) throws IOException {
            if (m1405g(i)) {
                this.f36957e.add(Hpack.f36947a[i]);
                return;
            }
            int c = m1413c(i - Hpack.f36947a.length);
            if (c >= 0) {
                Header[] aVarArr = this.f36953a;
                if (c < aVarArr.length) {
                    this.f36957e.add(aVarArr[c]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: c */
        private int m1413c(int i) {
            return this.f36954b + 1 + i;
        }

        /* renamed from: d */
        private void m1411d(int i) throws IOException {
            this.f36957e.add(new Header(m1407f(i), m1412d()));
        }

        /* renamed from: g */
        private void m1406g() throws IOException {
            this.f36957e.add(new Header(Hpack.m1421a(m1412d()), m1412d()));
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
                return Hpack.f36947a[i].f36944l;
            }
            int c = m1413c(i - Hpack.f36947a.length);
            if (c >= 0) {
                Header[] aVarArr = this.f36953a;
                if (c < aVarArr.length) {
                    return aVarArr[c].f36944l;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: g */
        private boolean m1405g(int i) {
            return i >= 0 && i <= Hpack.f36947a.length - 1;
        }

        /* renamed from: a */
        private void m1417a(int i, Header aVar) {
            this.f36957e.add(aVar);
            int i2 = aVar.f36946n;
            if (i != -1) {
                i2 -= this.f36953a[m1413c(i)].f36946n;
            }
            int i3 = this.f36960h;
            if (i2 > i3) {
                m1408f();
                return;
            }
            int a = m1419a((this.f36956d + i2) - i3);
            if (i == -1) {
                int i4 = this.f36955c + 1;
                Header[] aVarArr = this.f36953a;
                if (i4 > aVarArr.length) {
                    Header[] aVarArr2 = new Header[aVarArr.length * 2];
                    System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                    this.f36954b = this.f36953a.length - 1;
                    this.f36953a = aVarArr2;
                }
                int i5 = this.f36954b;
                this.f36954b = i5 - 1;
                this.f36953a[i5] = aVar;
                this.f36955c++;
            } else {
                this.f36953a[i + m1413c(i) + a] = aVar;
            }
            this.f36956d += i2;
        }

        /* renamed from: i */
        private int m1403i() throws IOException {
            return this.f36958f.mo644j() & 255;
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
                return ByteString.m824of(Huffman.m1260a().m1256a(this.f36958f.mo646h(a)));
            }
            return this.f36958f.mo651d(a);
        }
    }

    /* renamed from: a */
    private static Map<ByteString, Integer> m1422a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f36947a.length);
        int i = 0;
        while (true) {
            Header[] aVarArr = f36947a;
            if (i >= aVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(aVarArr[i].f36944l)) {
                linkedHashMap.put(f36947a[i].f36944l, Integer.valueOf(i));
            }
            i++;
        }
    }

    /* compiled from: Hpack.java */
    /* renamed from: okhttp3.internal.http2.b$b */
    /* loaded from: classes2.dex */
    static final class C7539b {

        /* renamed from: g */
        private static final int f36961g = 4096;

        /* renamed from: h */
        private static final int f36962h = 16384;

        /* renamed from: a */
        int f36963a;

        /* renamed from: b */
        int f36964b;

        /* renamed from: c */
        Header[] f36965c;

        /* renamed from: d */
        int f36966d;

        /* renamed from: e */
        int f36967e;

        /* renamed from: f */
        int f36968f;

        /* renamed from: i */
        private final C7593c f36969i;

        /* renamed from: j */
        private final boolean f36970j;

        /* renamed from: k */
        private int f36971k;

        /* renamed from: l */
        private boolean f36972l;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C7539b(C7593c cVar) {
            this(4096, true, cVar);
        }

        C7539b(int i, boolean z, C7593c cVar) {
            this.f36971k = Integer.MAX_VALUE;
            this.f36965c = new Header[8];
            this.f36966d = this.f36965c.length - 1;
            this.f36967e = 0;
            this.f36968f = 0;
            this.f36963a = i;
            this.f36964b = i;
            this.f36970j = z;
            this.f36969i = cVar;
        }

        /* renamed from: a */
        private void m1402a() {
            Arrays.fill(this.f36965c, (Object) null);
            this.f36966d = this.f36965c.length - 1;
            this.f36967e = 0;
            this.f36968f = 0;
        }

        /* renamed from: b */
        private int m1395b(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f36965c.length;
                while (true) {
                    length--;
                    if (length < this.f36966d || i <= 0) {
                        break;
                    }
                    i -= this.f36965c[length].f36946n;
                    this.f36968f -= this.f36965c[length].f36946n;
                    this.f36967e--;
                    i2++;
                }
                Header[] aVarArr = this.f36965c;
                int i3 = this.f36966d;
                System.arraycopy(aVarArr, i3 + 1, aVarArr, i3 + 1 + i2, this.f36967e);
                Header[] aVarArr2 = this.f36965c;
                int i4 = this.f36966d;
                Arrays.fill(aVarArr2, i4 + 1, i4 + 1 + i2, (Object) null);
                this.f36966d += i2;
            }
            return i2;
        }

        /* renamed from: a */
        private void m1398a(Header aVar) {
            int i = aVar.f36946n;
            int i2 = this.f36964b;
            if (i > i2) {
                m1402a();
                return;
            }
            m1395b((this.f36968f + i) - i2);
            int i3 = this.f36967e + 1;
            Header[] aVarArr = this.f36965c;
            if (i3 > aVarArr.length) {
                Header[] aVarArr2 = new Header[aVarArr.length * 2];
                System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                this.f36966d = this.f36965c.length - 1;
                this.f36965c = aVarArr2;
            }
            int i4 = this.f36966d;
            this.f36966d = i4 - 1;
            this.f36965c[i4] = aVar;
            this.f36967e++;
            this.f36968f += i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m1399a(List<Header> list) throws IOException {
            int i;
            int i2;
            if (this.f36972l) {
                int i3 = this.f36971k;
                if (i3 < this.f36964b) {
                    m1400a(i3, 31, 32);
                }
                this.f36972l = false;
                this.f36971k = Integer.MAX_VALUE;
                m1400a(this.f36964b, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                Header aVar = list.get(i4);
                ByteString asciiLowercase = aVar.f36944l.toAsciiLowercase();
                ByteString byteString = aVar.f36945m;
                Integer num = Hpack.f36948b.get(asciiLowercase);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (i2 > 1 && i2 < 8) {
                        if (C7516c.m1639a(Hpack.f36947a[i2 - 1].f36945m, byteString)) {
                            i = i2;
                        } else if (C7516c.m1639a(Hpack.f36947a[i2].f36945m, byteString)) {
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
                    int i5 = this.f36966d + 1;
                    int length = this.f36965c.length;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (C7516c.m1639a(this.f36965c[i5].f36944l, asciiLowercase)) {
                            if (C7516c.m1639a(this.f36965c[i5].f36945m, byteString)) {
                                i2 = Hpack.f36947a.length + (i5 - this.f36966d);
                                break;
                            } else if (i == -1) {
                                i = (i5 - this.f36966d) + Hpack.f36947a.length;
                            }
                        }
                        i5++;
                    }
                }
                if (i2 != -1) {
                    m1400a(i2, 127, 128);
                } else if (i == -1) {
                    this.f36969i.mo677m(64);
                    m1397a(asciiLowercase);
                    m1397a(byteString);
                    m1398a(aVar);
                } else if (!asciiLowercase.startsWith(Header.f36933a) || Header.f36943k.equals(asciiLowercase)) {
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
                this.f36969i.mo677m(i | i3);
                return;
            }
            this.f36969i.mo677m(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f36969i.mo677m(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f36969i.mo677m(i4);
        }

        /* renamed from: a */
        void m1397a(ByteString byteString) throws IOException {
            if (!this.f36970j || Huffman.m1260a().m1258a(byteString) >= byteString.size()) {
                m1400a(byteString.size(), 127, 0);
                this.f36969i.mo682g(byteString);
                return;
            }
            C7593c cVar = new C7593c();
            Huffman.m1260a().m1257a(byteString, cVar);
            ByteString s = cVar.mo635s();
            m1400a(s.size(), 127, 128);
            this.f36969i.mo682g(s);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m1401a(int i) {
            this.f36963a = i;
            int min = Math.min(i, 16384);
            int i2 = this.f36964b;
            if (i2 != min) {
                if (min < i2) {
                    this.f36971k = Math.min(this.f36971k, min);
                }
                this.f36972l = true;
                this.f36964b = min;
                m1396b();
            }
        }

        /* renamed from: b */
        private void m1396b() {
            int i = this.f36964b;
            int i2 = this.f36968f;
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
