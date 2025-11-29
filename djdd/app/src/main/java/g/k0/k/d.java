package g.k0.k;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.github.mjdev.libaums.e.e;
import f.d.h.a;
import h.c;
import h.f;
import h.p;
import h.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Hpack.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final int f12073a = 15;

    /* renamed from: b  reason: collision with root package name */
    private static final int f12074b = 31;

    /* renamed from: c  reason: collision with root package name */
    private static final int f12075c = 63;

    /* renamed from: d  reason: collision with root package name */
    private static final int f12076d = 127;

    /* renamed from: e  reason: collision with root package name */
    static final c[] f12077e = {new c(c.TARGET_AUTHORITY, ""), new c(c.TARGET_METHOD, "GET"), new c(c.TARGET_METHOD, a.b.POST), new c(c.TARGET_PATH, e.separator), new c(c.TARGET_PATH, "/index.html"), new c(c.TARGET_SCHEME, e.a.a.d.c.b.SCHEME_HTTP_TAG), new c(c.TARGET_SCHEME, e.a.a.d.c.b.SCHEME_HTTPS_TAG), new c(c.RESPONSE_STATUS, "200"), new c(c.RESPONSE_STATUS, "204"), new c(c.RESPONSE_STATUS, "206"), new c(c.RESPONSE_STATUS, "304"), new c(c.RESPONSE_STATUS, "400"), new c(c.RESPONSE_STATUS, "404"), new c(c.RESPONSE_STATUS, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};

    /* renamed from: f  reason: collision with root package name */
    static final Map<f, Integer> f12078f = a();

    /* compiled from: Hpack.java */
    /* loaded from: classes.dex */
    static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<c> f12079a;

        /* renamed from: b  reason: collision with root package name */
        private final h.e f12080b;

        /* renamed from: c  reason: collision with root package name */
        private final int f12081c;

        /* renamed from: d  reason: collision with root package name */
        private int f12082d;

        /* renamed from: e  reason: collision with root package name */
        c[] f12083e;

        /* renamed from: f  reason: collision with root package name */
        int f12084f;

        /* renamed from: g  reason: collision with root package name */
        int f12085g;

        /* renamed from: h  reason: collision with root package name */
        int f12086h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i2, y yVar) {
            this(i2, i2, yVar);
        }

        private f c(int i2) throws IOException {
            if (d(i2)) {
                return d.f12077e[i2].f12070a;
            }
            int a2 = a(i2 - d.f12077e.length);
            if (a2 >= 0) {
                c[] cVarArr = this.f12083e;
                if (a2 < cVarArr.length) {
                    return cVarArr[a2].f12070a;
                }
            }
            throw new IOException("Header index too large " + (i2 + 1));
        }

        private void e() {
            int i2 = this.f12082d;
            int i3 = this.f12086h;
            if (i2 >= i3) {
                return;
            }
            if (i2 == 0) {
                f();
            } else {
                b(i3 - i2);
            }
        }

        private void f() {
            Arrays.fill(this.f12083e, (Object) null);
            this.f12084f = this.f12083e.length - 1;
            this.f12085g = 0;
            this.f12086h = 0;
        }

        private void g(int i2) throws IOException {
            this.f12079a.add(new c(c(i2), c()));
        }

        private void h() throws IOException {
            a(-1, new c(d.a(c()), c()));
        }

        private void i() throws IOException {
            this.f12079a.add(new c(d.a(c()), c()));
        }

        public List<c> a() {
            ArrayList arrayList = new ArrayList(this.f12079a);
            this.f12079a.clear();
            return arrayList;
        }

        int b() {
            return this.f12082d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void d() throws IOException {
            while (!this.f12080b.f()) {
                int readByte = this.f12080b.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                if (readByte == 128) {
                    throw new IOException("index == 0");
                } else if ((readByte & e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE) == 128) {
                    e(a(readByte, d.f12076d) - 1);
                } else if (readByte == 64) {
                    h();
                } else if ((readByte & 64) == 64) {
                    f(a(readByte, 63) - 1);
                } else if ((readByte & 32) == 32) {
                    this.f12082d = a(readByte, 31);
                    int i2 = this.f12082d;
                    if (i2 < 0 || i2 > this.f12081c) {
                        throw new IOException("Invalid dynamic table size update " + this.f12082d);
                    }
                    e();
                } else if (readByte == 16 || readByte == 0) {
                    i();
                } else {
                    g(a(readByte, 15) - 1);
                }
            }
        }

        a(int i2, int i3, y yVar) {
            this.f12079a = new ArrayList();
            this.f12083e = new c[8];
            this.f12084f = this.f12083e.length - 1;
            this.f12085g = 0;
            this.f12086h = 0;
            this.f12081c = i2;
            this.f12082d = i3;
            this.f12080b = p.a(yVar);
        }

        private int b(int i2) {
            int i3 = 0;
            if (i2 > 0) {
                int length = this.f12083e.length;
                while (true) {
                    length--;
                    if (length < this.f12084f || i2 <= 0) {
                        break;
                    }
                    c[] cVarArr = this.f12083e;
                    i2 -= cVarArr[length].f12072c;
                    this.f12086h -= cVarArr[length].f12072c;
                    this.f12085g--;
                    i3++;
                }
                c[] cVarArr2 = this.f12083e;
                int i4 = this.f12084f;
                System.arraycopy(cVarArr2, i4 + 1, cVarArr2, i4 + 1 + i3, this.f12085g);
                this.f12084f += i3;
            }
            return i3;
        }

        private int a(int i2) {
            return this.f12084f + 1 + i2;
        }

        private void a(int i2, c cVar) {
            this.f12079a.add(cVar);
            int i3 = cVar.f12072c;
            if (i2 != -1) {
                i3 -= this.f12083e[a(i2)].f12072c;
            }
            int i4 = this.f12082d;
            if (i3 > i4) {
                f();
                return;
            }
            int b2 = b((this.f12086h + i3) - i4);
            if (i2 == -1) {
                int i5 = this.f12085g + 1;
                c[] cVarArr = this.f12083e;
                if (i5 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f12084f = this.f12083e.length - 1;
                    this.f12083e = cVarArr2;
                }
                int i6 = this.f12084f;
                this.f12084f = i6 - 1;
                this.f12083e[i6] = cVar;
                this.f12085g++;
            } else {
                this.f12083e[i2 + a(i2) + b2] = cVar;
            }
            this.f12086h += i3;
        }

        private void e(int i2) throws IOException {
            if (d(i2)) {
                this.f12079a.add(d.f12077e[i2]);
                return;
            }
            int a2 = a(i2 - d.f12077e.length);
            if (a2 >= 0) {
                c[] cVarArr = this.f12083e;
                if (a2 < cVarArr.length) {
                    this.f12079a.add(cVarArr[a2]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i2 + 1));
        }

        private int g() throws IOException {
            return this.f12080b.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
        }

        private void f(int i2) throws IOException {
            a(-1, new c(c(i2), c()));
        }

        f c() throws IOException {
            int g2 = g();
            boolean z = (g2 & e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE) == 128;
            int a2 = a(g2, d.f12076d);
            if (z) {
                return f.e(k.b().a(this.f12080b.h(a2)));
            }
            return this.f12080b.e(a2);
        }

        private boolean d(int i2) {
            return i2 >= 0 && i2 <= d.f12077e.length - 1;
        }

        int a(int i2, int i3) throws IOException {
            int i4 = i2 & i3;
            if (i4 < i3) {
                return i4;
            }
            int i5 = 0;
            while (true) {
                int g2 = g();
                if ((g2 & e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE) == 0) {
                    return i3 + (g2 << i5);
                }
                i3 += (g2 & d.f12076d) << i5;
                i5 += 7;
            }
        }
    }

    /* compiled from: Hpack.java */
    /* loaded from: classes.dex */
    static final class b {

        /* renamed from: k  reason: collision with root package name */
        private static final int f12087k = 4096;
        private static final int l = 16384;

        /* renamed from: a  reason: collision with root package name */
        private final c f12088a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f12089b;

        /* renamed from: c  reason: collision with root package name */
        private int f12090c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f12091d;

        /* renamed from: e  reason: collision with root package name */
        int f12092e;

        /* renamed from: f  reason: collision with root package name */
        int f12093f;

        /* renamed from: g  reason: collision with root package name */
        c[] f12094g;

        /* renamed from: h  reason: collision with root package name */
        int f12095h;

        /* renamed from: i  reason: collision with root package name */
        int f12096i;

        /* renamed from: j  reason: collision with root package name */
        int f12097j;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(c cVar) {
            this(4096, true, cVar);
        }

        private void a(c cVar) {
            int i2 = cVar.f12072c;
            int i3 = this.f12093f;
            if (i2 > i3) {
                b();
                return;
            }
            b((this.f12097j + i2) - i3);
            int i4 = this.f12096i + 1;
            c[] cVarArr = this.f12094g;
            if (i4 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f12095h = this.f12094g.length - 1;
                this.f12094g = cVarArr2;
            }
            int i5 = this.f12095h;
            this.f12095h = i5 - 1;
            this.f12094g[i5] = cVar;
            this.f12096i++;
            this.f12097j += i2;
        }

        private void b() {
            Arrays.fill(this.f12094g, (Object) null);
            this.f12095h = this.f12094g.length - 1;
            this.f12096i = 0;
            this.f12097j = 0;
        }

        b(int i2, boolean z, c cVar) {
            this.f12090c = Integer.MAX_VALUE;
            this.f12094g = new c[8];
            this.f12095h = this.f12094g.length - 1;
            this.f12096i = 0;
            this.f12097j = 0;
            this.f12092e = i2;
            this.f12093f = i2;
            this.f12089b = z;
            this.f12088a = cVar;
        }

        private int b(int i2) {
            int i3 = 0;
            if (i2 > 0) {
                int length = this.f12094g.length;
                while (true) {
                    length--;
                    if (length < this.f12095h || i2 <= 0) {
                        break;
                    }
                    c[] cVarArr = this.f12094g;
                    i2 -= cVarArr[length].f12072c;
                    this.f12097j -= cVarArr[length].f12072c;
                    this.f12096i--;
                    i3++;
                }
                c[] cVarArr2 = this.f12094g;
                int i4 = this.f12095h;
                System.arraycopy(cVarArr2, i4 + 1, cVarArr2, i4 + 1 + i3, this.f12096i);
                c[] cVarArr3 = this.f12094g;
                int i5 = this.f12095h;
                Arrays.fill(cVarArr3, i5 + 1, i5 + 1 + i3, (Object) null);
                this.f12095h += i3;
            }
            return i3;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(List<c> list) throws IOException {
            int i2;
            int i3;
            if (this.f12091d) {
                int i4 = this.f12090c;
                if (i4 < this.f12093f) {
                    a(i4, 31, 32);
                }
                this.f12091d = false;
                this.f12090c = Integer.MAX_VALUE;
                a(this.f12093f, 31, 32);
            }
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                c cVar = list.get(i5);
                f k2 = cVar.f12070a.k();
                f fVar = cVar.f12071b;
                Integer num = d.f12078f.get(k2);
                if (num != null) {
                    i3 = num.intValue() + 1;
                    if (i3 > 1 && i3 < 8) {
                        if (g.k0.c.a(d.f12077e[i3 - 1].f12071b, fVar)) {
                            i2 = i3;
                        } else if (g.k0.c.a(d.f12077e[i3].f12071b, fVar)) {
                            i3++;
                            i2 = i3;
                        }
                    }
                    i2 = i3;
                    i3 = -1;
                } else {
                    i3 = -1;
                    i2 = -1;
                }
                if (i3 == -1) {
                    int i6 = this.f12095h + 1;
                    int length = this.f12094g.length;
                    while (true) {
                        if (i6 >= length) {
                            break;
                        }
                        if (g.k0.c.a(this.f12094g[i6].f12070a, k2)) {
                            if (g.k0.c.a(this.f12094g[i6].f12071b, fVar)) {
                                i3 = d.f12077e.length + (i6 - this.f12095h);
                                break;
                            } else if (i2 == -1) {
                                i2 = (i6 - this.f12095h) + d.f12077e.length;
                            }
                        }
                        i6++;
                    }
                }
                if (i3 != -1) {
                    a(i3, d.f12076d, e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
                } else if (i2 == -1) {
                    this.f12088a.writeByte(64);
                    a(k2);
                    a(fVar);
                    a(cVar);
                } else if (!k2.h(c.PSEUDO_PREFIX) || c.TARGET_AUTHORITY.equals(k2)) {
                    a(i2, 63, 64);
                    a(fVar);
                    a(cVar);
                } else {
                    a(i2, 15, 0);
                    a(fVar);
                }
            }
        }

        void a(int i2, int i3, int i4) {
            if (i2 < i3) {
                this.f12088a.writeByte(i2 | i4);
                return;
            }
            this.f12088a.writeByte(i4 | i3);
            int i5 = i2 - i3;
            while (i5 >= 128) {
                this.f12088a.writeByte(128 | (i5 & d.f12076d));
                i5 >>>= 7;
            }
            this.f12088a.writeByte(i5);
        }

        void a(f fVar) throws IOException {
            if (!this.f12089b || k.b().a(fVar) >= fVar.j()) {
                a(fVar.j(), d.f12076d, 0);
                this.f12088a.a(fVar);
                return;
            }
            c cVar = new c();
            k.b().a(fVar, cVar);
            f j2 = cVar.j();
            a(j2.j(), d.f12076d, e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
            this.f12088a.a(j2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(int i2) {
            this.f12092e = i2;
            int min = Math.min(i2, (int) l);
            int i3 = this.f12093f;
            if (i3 != min) {
                if (min < i3) {
                    this.f12090c = Math.min(this.f12090c, min);
                }
                this.f12091d = true;
                this.f12093f = min;
                a();
            }
        }

        private void a() {
            int i2 = this.f12093f;
            int i3 = this.f12097j;
            if (i2 >= i3) {
                return;
            }
            if (i2 == 0) {
                b();
            } else {
                b(i3 - i2);
            }
        }
    }

    private d() {
    }

    private static Map<f, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f12077e.length);
        int i2 = 0;
        while (true) {
            c[] cVarArr = f12077e;
            if (i2 >= cVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(cVarArr[i2].f12070a)) {
                linkedHashMap.put(f12077e[i2].f12070a, Integer.valueOf(i2));
            }
            i2++;
        }
    }

    static f a(f fVar) throws IOException {
        int j2 = fVar.j();
        for (int i2 = 0; i2 < j2; i2++) {
            byte a2 = fVar.a(i2);
            if (a2 >= 65 && a2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.n());
            }
        }
        return fVar;
    }
}
