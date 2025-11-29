package okhttp3.internal.http2;

import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;

/* loaded from: classes3.dex */
public final class Hpack {

    /* renamed from: a */
    public static final Header[] f41924a = {new Header(Header.f41920f, ""), new Header(Header.f41917c, "GET"), new Header(Header.f41917c, "POST"), new Header(Header.f41918d, "/"), new Header(Header.f41918d, "/index.html"), new Header(Header.f41919e, "http"), new Header(Header.f41919e, "https"), new Header(Header.f41916b, "200"), new Header(Header.f41916b, "204"), new Header(Header.f41916b, "206"), new Header(Header.f41916b, "304"), new Header(Header.f41916b, "400"), new Header(Header.f41916b, "404"), new Header(Header.f41916b, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};

    /* renamed from: b */
    public static final Map<ByteString, Integer> f41925b = m2823a();

    /* loaded from: classes3.dex */
    static final class Reader {

        /* renamed from: a */
        public final List<Header> f41926a;

        /* renamed from: b */
        public final BufferedSource f41927b;

        /* renamed from: c */
        public final int f41928c;

        /* renamed from: d */
        public int f41929d;

        /* renamed from: e */
        public Header[] f41930e;

        /* renamed from: f */
        public int f41931f;

        /* renamed from: g */
        public int f41932g;

        /* renamed from: h */
        public int f41933h;

        public Reader(int i, Source source) {
            this(i, i, source);
        }

        /* renamed from: a */
        public final void m2821a() {
            int i = this.f41929d;
            int i2 = this.f41933h;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                m2817b();
            } else {
                m2816b(i2 - i);
            }
        }

        /* renamed from: b */
        public final void m2817b() {
            Arrays.fill(this.f41930e, (Object) null);
            this.f41931f = this.f41930e.length - 1;
            this.f41932g = 0;
            this.f41933h = 0;
        }

        /* renamed from: c */
        public List<Header> m2815c() {
            ArrayList arrayList = new ArrayList(this.f41926a);
            this.f41926a.clear();
            return arrayList;
        }

        /* renamed from: d */
        public final boolean m2812d(int i) {
            return i >= 0 && i <= Hpack.f41924a.length - 1;
        }

        /* renamed from: e */
        public final void m2810e(int i) throws IOException {
            if (m2812d(i)) {
                this.f41926a.add(Hpack.f41924a[i]);
                return;
            }
            int a = m2820a(i - Hpack.f41924a.length);
            if (a >= 0) {
                Header[] headerArr = this.f41930e;
                if (a < headerArr.length) {
                    this.f41926a.add(headerArr[a]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: f */
        public void m2809f() throws IOException {
            while (!this.f41927b.mo2461s()) {
                int readByte = this.f41927b.readByte() & 255;
                if (readByte == 128) {
                    throw new IOException("index == 0");
                } else if ((readByte & 128) == 128) {
                    m2810e(m2819a(readByte, 127) - 1);
                } else if (readByte == 64) {
                    m2807g();
                } else if ((readByte & 64) == 64) {
                    m2808f(m2819a(readByte, 63) - 1);
                } else if ((readByte & 32) == 32) {
                    this.f41929d = m2819a(readByte, 31);
                    int i = this.f41929d;
                    if (i < 0 || i > this.f41928c) {
                        throw new IOException("Invalid dynamic table size update " + this.f41929d);
                    }
                    m2821a();
                } else if (readByte == 16 || readByte == 0) {
                    m2805h();
                } else {
                    m2806g(m2819a(readByte, 15) - 1);
                }
            }
        }

        /* renamed from: g */
        public final void m2806g(int i) throws IOException {
            this.f41926a.add(new Header(m2814c(i), m2811e()));
        }

        /* renamed from: h */
        public final void m2805h() throws IOException {
            ByteString e = m2811e();
            Hpack.m2822a(e);
            this.f41926a.add(new Header(e, m2811e()));
        }

        public Reader(int i, int i2, Source source) {
            this.f41926a = new ArrayList();
            this.f41930e = new Header[8];
            this.f41931f = this.f41930e.length - 1;
            this.f41932g = 0;
            this.f41933h = 0;
            this.f41928c = i;
            this.f41929d = i2;
            this.f41927b = Okio.m2498a(source);
        }

        /* renamed from: d */
        public final int m2813d() throws IOException {
            return this.f41927b.readByte() & 255;
        }

        /* renamed from: c */
        public final ByteString m2814c(int i) throws IOException {
            if (m2812d(i)) {
                return Hpack.f41924a[i].f41921g;
            }
            int a = m2820a(i - Hpack.f41924a.length);
            if (a >= 0) {
                Header[] headerArr = this.f41930e;
                if (a < headerArr.length) {
                    return headerArr[a].f41921g;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: a */
        public final int m2820a(int i) {
            return this.f41931f + 1 + i;
        }

        /* renamed from: g */
        public final void m2807g() throws IOException {
            ByteString e = m2811e();
            Hpack.m2822a(e);
            m2818a(-1, new Header(e, m2811e()));
        }

        /* renamed from: a */
        public final void m2818a(int i, Header header) {
            this.f41926a.add(header);
            int i2 = header.f41923i;
            if (i != -1) {
                i2 -= this.f41930e[m2820a(i)].f41923i;
            }
            int i3 = this.f41929d;
            if (i2 > i3) {
                m2817b();
                return;
            }
            int b = m2816b((this.f41933h + i2) - i3);
            if (i == -1) {
                int i4 = this.f41932g + 1;
                Header[] headerArr = this.f41930e;
                if (i4 > headerArr.length) {
                    Header[] headerArr2 = new Header[headerArr.length * 2];
                    System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                    this.f41931f = this.f41930e.length - 1;
                    this.f41930e = headerArr2;
                }
                int i5 = this.f41931f;
                this.f41931f = i5 - 1;
                this.f41930e[i5] = header;
                this.f41932g++;
            } else {
                this.f41930e[i + m2820a(i) + b] = header;
            }
            this.f41933h += i2;
        }

        /* renamed from: b */
        public final int m2816b(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f41930e.length;
                while (true) {
                    length--;
                    if (length < this.f41931f || i <= 0) {
                        break;
                    }
                    Header[] headerArr = this.f41930e;
                    i -= headerArr[length].f41923i;
                    this.f41933h -= headerArr[length].f41923i;
                    this.f41932g--;
                    i2++;
                }
                Header[] headerArr2 = this.f41930e;
                int i3 = this.f41931f;
                System.arraycopy(headerArr2, i3 + 1, headerArr2, i3 + 1 + i2, this.f41932g);
                this.f41931f += i2;
            }
            return i2;
        }

        /* renamed from: e */
        public ByteString m2811e() throws IOException {
            int d = m2813d();
            boolean z = (d & 128) == 128;
            int a = m2819a(d, 127);
            if (z) {
                return ByteString.m2525a(Huffman.m2669b().m2670a(this.f41927b.mo2469g(a)));
            }
            return this.f41927b.mo2467i(a);
        }

        /* renamed from: f */
        public final void m2808f(int i) throws IOException {
            m2818a(-1, new Header(m2814c(i), m2811e()));
        }

        /* renamed from: a */
        public int m2819a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int d = m2813d();
                if ((d & 128) == 0) {
                    return i2 + (d << i4);
                }
                i2 += (d & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class Writer {

        /* renamed from: a */
        public final Buffer f41934a;

        /* renamed from: b */
        public final boolean f41935b;

        /* renamed from: c */
        public int f41936c;

        /* renamed from: d */
        public boolean f41937d;

        /* renamed from: e */
        public int f41938e;

        /* renamed from: f */
        public int f41939f;

        /* renamed from: g */
        public Header[] f41940g;

        /* renamed from: h */
        public int f41941h;

        /* renamed from: i */
        public int f41942i;

        /* renamed from: j */
        public int f41943j;

        public Writer(Buffer buffer) {
            this(4096, true, buffer);
        }

        /* renamed from: a */
        public final int m2803a(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.f41940g.length;
                while (true) {
                    length--;
                    if (length < this.f41941h || i <= 0) {
                        break;
                    }
                    Header[] headerArr = this.f41940g;
                    i -= headerArr[length].f41923i;
                    this.f41943j -= headerArr[length].f41923i;
                    this.f41942i--;
                    i2++;
                }
                Header[] headerArr2 = this.f41940g;
                int i3 = this.f41941h;
                System.arraycopy(headerArr2, i3 + 1, headerArr2, i3 + 1 + i2, this.f41942i);
                Header[] headerArr3 = this.f41940g;
                int i4 = this.f41941h;
                Arrays.fill(headerArr3, i4 + 1, i4 + 1 + i2, (Object) null);
                this.f41941h += i2;
            }
            return i2;
        }

        /* renamed from: b */
        public final void m2798b() {
            Arrays.fill(this.f41940g, (Object) null);
            this.f41941h = this.f41940g.length - 1;
            this.f41942i = 0;
            this.f41943j = 0;
        }

        public Writer(int i, boolean z, Buffer buffer) {
            this.f41936c = Integer.MAX_VALUE;
            this.f41940g = new Header[8];
            this.f41941h = this.f41940g.length - 1;
            this.f41942i = 0;
            this.f41943j = 0;
            this.f41938e = i;
            this.f41939f = i;
            this.f41935b = z;
            this.f41934a = buffer;
        }

        /* renamed from: b */
        public void m2797b(int i) {
            this.f41938e = i;
            int min = Math.min(i, (int) SKWinNTUtils.MEM_DECOMMIT);
            int i2 = this.f41939f;
            if (i2 != min) {
                if (min < i2) {
                    this.f41936c = Math.min(this.f41936c, min);
                }
                this.f41937d = true;
                this.f41939f = min;
                m2804a();
            }
        }

        /* renamed from: a */
        public final void m2800a(Header header) {
            int i = header.f41923i;
            int i2 = this.f41939f;
            if (i > i2) {
                m2798b();
                return;
            }
            m2803a((this.f41943j + i) - i2);
            int i3 = this.f41942i + 1;
            Header[] headerArr = this.f41940g;
            if (i3 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.f41941h = this.f41940g.length - 1;
                this.f41940g = headerArr2;
            }
            int i4 = this.f41941h;
            this.f41941h = i4 - 1;
            this.f41940g[i4] = header;
            this.f41942i++;
            this.f41943j += i;
        }

        /* renamed from: a */
        public void m2801a(List<Header> list) throws IOException {
            int i;
            int i2;
            if (this.f41937d) {
                int i3 = this.f41936c;
                if (i3 < this.f41939f) {
                    m2802a(i3, 31, 32);
                }
                this.f41937d = false;
                this.f41936c = Integer.MAX_VALUE;
                m2802a(this.f41939f, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                Header header = list.get(i4);
                ByteString i5 = header.f41921g.mo2434i();
                ByteString byteString = header.f41922h;
                Integer num = Hpack.f41925b.get(i5);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (i2 > 1 && i2 < 8) {
                        if (Objects.equals(Hpack.f41924a[i2 - 1].f41922h, byteString)) {
                            i = i2;
                        } else if (Objects.equals(Hpack.f41924a[i2].f41922h, byteString)) {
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
                    int i6 = this.f41941h + 1;
                    int length = this.f41940g.length;
                    while (true) {
                        if (i6 >= length) {
                            break;
                        }
                        if (Objects.equals(this.f41940g[i6].f41921g, i5)) {
                            if (Objects.equals(this.f41940g[i6].f41922h, byteString)) {
                                i2 = Hpack.f41924a.length + (i6 - this.f41941h);
                                break;
                            } else if (i == -1) {
                                i = (i6 - this.f41941h) + Hpack.f41924a.length;
                            }
                        }
                        i6++;
                    }
                }
                if (i2 != -1) {
                    m2802a(i2, 127, 128);
                } else if (i == -1) {
                    this.f41934a.writeByte(64);
                    m2799a(i5);
                    m2799a(byteString);
                    m2800a(header);
                } else if (!i5.m2523b(Header.f41915a) || Header.f41920f.equals(i5)) {
                    m2802a(i, 63, 64);
                    m2799a(byteString);
                    m2800a(header);
                } else {
                    m2802a(i, 15, 0);
                    m2799a(byteString);
                }
            }
        }

        /* renamed from: a */
        public void m2802a(int i, int i2, int i3) {
            if (i < i2) {
                this.f41934a.writeByte(i | i3);
                return;
            }
            this.f41934a.writeByte(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f41934a.writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f41934a.writeByte(i4);
        }

        /* renamed from: a */
        public void m2799a(ByteString byteString) throws IOException {
            if (!this.f41935b || Huffman.m2669b().m2672a(byteString) >= byteString.mo2435h()) {
                m2802a(byteString.mo2435h(), 127, 0);
                this.f41934a.mo2485a(byteString);
                return;
            }
            Buffer buffer = new Buffer();
            Huffman.m2669b().m2671a(byteString, buffer);
            ByteString e = buffer.m2536e();
            m2802a(e.mo2435h(), 127, 128);
            this.f41934a.mo2485a(e);
        }

        /* renamed from: a */
        public final void m2804a() {
            int i = this.f41939f;
            int i2 = this.f41943j;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                m2798b();
            } else {
                m2803a(i2 - i);
            }
        }
    }

    /* renamed from: a */
    public static Map<ByteString, Integer> m2823a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f41924a.length);
        int i = 0;
        while (true) {
            Header[] headerArr = f41924a;
            if (i >= headerArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(headerArr[i].f41921g)) {
                linkedHashMap.put(f41924a[i].f41921g, Integer.valueOf(i));
            }
            i++;
        }
    }

    /* renamed from: a */
    public static ByteString m2822a(ByteString byteString) throws IOException {
        int h = byteString.mo2435h();
        for (int i = 0; i < h; i++) {
            byte a = byteString.mo2446a(i);
            if (a >= 65 && a <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.mo2432p());
            }
        }
        return byteString;
    }
}
