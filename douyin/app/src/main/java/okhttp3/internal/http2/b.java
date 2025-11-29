package okhttp3.internal.http2;

import c.a.b.h.e;
import com.alipay.sdk.widget.d;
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
import okio.ByteString;
import okio.c;
import okio.o;
import okio.x;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Hpack.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final int f10466a = 15;

    /* renamed from: b  reason: collision with root package name */
    private static final int f10467b = 31;

    /* renamed from: c  reason: collision with root package name */
    private static final int f10468c = 63;

    /* renamed from: d  reason: collision with root package name */
    private static final int f10469d = 127;
    static final okhttp3.internal.http2.a[] e = {new okhttp3.internal.http2.a(okhttp3.internal.http2.a.n, ""), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.k, "GET"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.k, "POST"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.l, "/"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.l, "/index.html"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.m, "http"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.m, c.a.b.c.b.f2582a), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.j, "200"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.j, "204"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.j, "206"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.j, "304"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.j, "400"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.j, "404"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.j, "500"), new okhttp3.internal.http2.a("accept-charset", ""), new okhttp3.internal.http2.a("accept-encoding", HttpHeaders.HEAD_VALUE_ACCEPT_ENCODING), new okhttp3.internal.http2.a("accept-language", ""), new okhttp3.internal.http2.a("accept-ranges", ""), new okhttp3.internal.http2.a("accept", ""), new okhttp3.internal.http2.a("access-control-allow-origin", ""), new okhttp3.internal.http2.a("age", ""), new okhttp3.internal.http2.a("allow", ""), new okhttp3.internal.http2.a("authorization", ""), new okhttp3.internal.http2.a("cache-control", ""), new okhttp3.internal.http2.a("content-disposition", ""), new okhttp3.internal.http2.a("content-encoding", ""), new okhttp3.internal.http2.a("content-language", ""), new okhttp3.internal.http2.a("content-length", ""), new okhttp3.internal.http2.a("content-location", ""), new okhttp3.internal.http2.a("content-range", ""), new okhttp3.internal.http2.a(e.f, ""), new okhttp3.internal.http2.a(SerializableCookie.COOKIE, ""), new okhttp3.internal.http2.a(Progress.DATE, ""), new okhttp3.internal.http2.a(FileDownloadModel.L0, ""), new okhttp3.internal.http2.a("expect", ""), new okhttp3.internal.http2.a("expires", ""), new okhttp3.internal.http2.a("from", ""), new okhttp3.internal.http2.a("host", ""), new okhttp3.internal.http2.a("if-match", ""), new okhttp3.internal.http2.a("if-modified-since", ""), new okhttp3.internal.http2.a("if-none-match", ""), new okhttp3.internal.http2.a("if-range", ""), new okhttp3.internal.http2.a("if-unmodified-since", ""), new okhttp3.internal.http2.a("last-modified", ""), new okhttp3.internal.http2.a("link", ""), new okhttp3.internal.http2.a(FirebaseAnalytics.b.p, ""), new okhttp3.internal.http2.a("max-forwards", ""), new okhttp3.internal.http2.a("proxy-authenticate", ""), new okhttp3.internal.http2.a("proxy-authorization", ""), new okhttp3.internal.http2.a("range", ""), new okhttp3.internal.http2.a("referer", ""), new okhttp3.internal.http2.a(d.K0, ""), new okhttp3.internal.http2.a("retry-after", ""), new okhttp3.internal.http2.a("server", ""), new okhttp3.internal.http2.a("set-cookie", ""), new okhttp3.internal.http2.a("strict-transport-security", ""), new okhttp3.internal.http2.a("transfer-encoding", ""), new okhttp3.internal.http2.a("user-agent", ""), new okhttp3.internal.http2.a("vary", ""), new okhttp3.internal.http2.a("via", ""), new okhttp3.internal.http2.a("www-authenticate", "")};
    static final Map<ByteString, Integer> f = a();

    /* compiled from: Hpack.java */
    /* loaded from: classes2.dex */
    static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<okhttp3.internal.http2.a> f10470a;

        /* renamed from: b  reason: collision with root package name */
        private final okio.e f10471b;

        /* renamed from: c  reason: collision with root package name */
        private final int f10472c;

        /* renamed from: d  reason: collision with root package name */
        private int f10473d;
        okhttp3.internal.http2.a[] e;
        int f;
        int g;
        int h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i, x xVar) {
            this(i, i, xVar);
        }

        private ByteString c(int i) throws IOException {
            if (d(i)) {
                return b.e[i].f10463a;
            }
            int a2 = a(i - b.e.length);
            if (a2 >= 0) {
                okhttp3.internal.http2.a[] aVarArr = this.e;
                if (a2 < aVarArr.length) {
                    return aVarArr[a2].f10463a;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void e() {
            int i = this.f10473d;
            int i2 = this.h;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                f();
            } else {
                b(i2 - i);
            }
        }

        private void f() {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        private void g(int i) throws IOException {
            this.f10470a.add(new okhttp3.internal.http2.a(c(i), c()));
        }

        private void h() throws IOException {
            a(-1, new okhttp3.internal.http2.a(b.a(c()), c()));
        }

        private void i() throws IOException {
            this.f10470a.add(new okhttp3.internal.http2.a(b.a(c()), c()));
        }

        public List<okhttp3.internal.http2.a> a() {
            ArrayList arrayList = new ArrayList(this.f10470a);
            this.f10470a.clear();
            return arrayList;
        }

        int b() {
            return this.f10473d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void d() throws IOException {
            while (!this.f10471b.h()) {
                int readByte = this.f10471b.readByte() & 255;
                if (readByte == 128) {
                    throw new IOException("index == 0");
                } else if ((readByte & 128) == 128) {
                    e(a(readByte, 127) - 1);
                } else if (readByte == 64) {
                    h();
                } else if ((readByte & 64) == 64) {
                    f(a(readByte, 63) - 1);
                } else if ((readByte & 32) == 32) {
                    this.f10473d = a(readByte, 31);
                    int i = this.f10473d;
                    if (i < 0 || i > this.f10472c) {
                        throw new IOException("Invalid dynamic table size update " + this.f10473d);
                    }
                    e();
                } else if (readByte == 16 || readByte == 0) {
                    i();
                } else {
                    g(a(readByte, 15) - 1);
                }
            }
        }

        a(int i, int i2, x xVar) {
            this.f10470a = new ArrayList();
            this.e = new okhttp3.internal.http2.a[8];
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            this.f10472c = i;
            this.f10473d = i2;
            this.f10471b = o.a(xVar);
        }

        private int b(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    if (length < this.f || i <= 0) {
                        break;
                    }
                    okhttp3.internal.http2.a[] aVarArr = this.e;
                    i -= aVarArr[length].f10465c;
                    this.h -= aVarArr[length].f10465c;
                    this.g--;
                    i2++;
                }
                okhttp3.internal.http2.a[] aVarArr2 = this.e;
                int i3 = this.f;
                System.arraycopy(aVarArr2, i3 + 1, aVarArr2, i3 + 1 + i2, this.g);
                this.f += i2;
            }
            return i2;
        }

        private int a(int i) {
            return this.f + 1 + i;
        }

        private void a(int i, okhttp3.internal.http2.a aVar) {
            this.f10470a.add(aVar);
            int i2 = aVar.f10465c;
            if (i != -1) {
                i2 -= this.e[a(i)].f10465c;
            }
            int i3 = this.f10473d;
            if (i2 > i3) {
                f();
                return;
            }
            int b2 = b((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                okhttp3.internal.http2.a[] aVarArr = this.e;
                if (i4 > aVarArr.length) {
                    okhttp3.internal.http2.a[] aVarArr2 = new okhttp3.internal.http2.a[aVarArr.length * 2];
                    System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                    this.f = this.e.length - 1;
                    this.e = aVarArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                this.e[i5] = aVar;
                this.g++;
            } else {
                this.e[i + a(i) + b2] = aVar;
            }
            this.h += i2;
        }

        private void e(int i) throws IOException {
            if (d(i)) {
                this.f10470a.add(b.e[i]);
                return;
            }
            int a2 = a(i - b.e.length);
            if (a2 >= 0) {
                okhttp3.internal.http2.a[] aVarArr = this.e;
                if (a2 < aVarArr.length) {
                    this.f10470a.add(aVarArr[a2]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private int g() throws IOException {
            return this.f10471b.readByte() & 255;
        }

        private void f(int i) throws IOException {
            a(-1, new okhttp3.internal.http2.a(c(i), c()));
        }

        ByteString c() throws IOException {
            int g = g();
            boolean z = (g & 128) == 128;
            int a2 = a(g, 127);
            if (z) {
                return ByteString.of(i.b().a(this.f10471b.h(a2)));
            }
            return this.f10471b.e(a2);
        }

        private boolean d(int i) {
            return i >= 0 && i <= b.e.length - 1;
        }

        int a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int g = g();
                if ((g & 128) == 0) {
                    return i2 + (g << i4);
                }
                i2 += (g & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* compiled from: Hpack.java */
    /* renamed from: okhttp3.internal.http2.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static final class C0394b {
        private static final int k = 4096;
        private static final int l = 16384;

        /* renamed from: a  reason: collision with root package name */
        private final c f10474a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f10475b;

        /* renamed from: c  reason: collision with root package name */
        private int f10476c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f10477d;
        int e;
        int f;
        okhttp3.internal.http2.a[] g;
        int h;
        int i;
        int j;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0394b(c cVar) {
            this(4096, true, cVar);
        }

        private void a(okhttp3.internal.http2.a aVar) {
            int i = aVar.f10465c;
            int i2 = this.f;
            if (i > i2) {
                b();
                return;
            }
            b((this.j + i) - i2);
            int i3 = this.i + 1;
            okhttp3.internal.http2.a[] aVarArr = this.g;
            if (i3 > aVarArr.length) {
                okhttp3.internal.http2.a[] aVarArr2 = new okhttp3.internal.http2.a[aVarArr.length * 2];
                System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                this.h = this.g.length - 1;
                this.g = aVarArr2;
            }
            int i4 = this.h;
            this.h = i4 - 1;
            this.g[i4] = aVar;
            this.i++;
            this.j += i;
        }

        private void b() {
            Arrays.fill(this.g, (Object) null);
            this.h = this.g.length - 1;
            this.i = 0;
            this.j = 0;
        }

        C0394b(int i, boolean z, c cVar) {
            this.f10476c = Integer.MAX_VALUE;
            this.g = new okhttp3.internal.http2.a[8];
            this.h = this.g.length - 1;
            this.i = 0;
            this.j = 0;
            this.e = i;
            this.f = i;
            this.f10475b = z;
            this.f10474a = cVar;
        }

        private int b(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.g.length;
                while (true) {
                    length--;
                    if (length < this.h || i <= 0) {
                        break;
                    }
                    okhttp3.internal.http2.a[] aVarArr = this.g;
                    i -= aVarArr[length].f10465c;
                    this.j -= aVarArr[length].f10465c;
                    this.i--;
                    i2++;
                }
                okhttp3.internal.http2.a[] aVarArr2 = this.g;
                int i3 = this.h;
                System.arraycopy(aVarArr2, i3 + 1, aVarArr2, i3 + 1 + i2, this.i);
                okhttp3.internal.http2.a[] aVarArr3 = this.g;
                int i4 = this.h;
                Arrays.fill(aVarArr3, i4 + 1, i4 + 1 + i2, (Object) null);
                this.h += i2;
            }
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(List<okhttp3.internal.http2.a> list) throws IOException {
            int i;
            int i2;
            if (this.f10477d) {
                int i3 = this.f10476c;
                if (i3 < this.f) {
                    a(i3, 31, 32);
                }
                this.f10477d = false;
                this.f10476c = Integer.MAX_VALUE;
                a(this.f, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                okhttp3.internal.http2.a aVar = list.get(i4);
                ByteString asciiLowercase = aVar.f10463a.toAsciiLowercase();
                ByteString byteString = aVar.f10464b;
                Integer num = b.f.get(asciiLowercase);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (i2 > 1 && i2 < 8) {
                        if (okhttp3.i0.c.a(b.e[i2 - 1].f10464b, byteString)) {
                            i = i2;
                        } else if (okhttp3.i0.c.a(b.e[i2].f10464b, byteString)) {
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
                    int i5 = this.h + 1;
                    int length = this.g.length;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (okhttp3.i0.c.a(this.g[i5].f10463a, asciiLowercase)) {
                            if (okhttp3.i0.c.a(this.g[i5].f10464b, byteString)) {
                                i2 = b.e.length + (i5 - this.h);
                                break;
                            } else if (i == -1) {
                                i = (i5 - this.h) + b.e.length;
                            }
                        }
                        i5++;
                    }
                }
                if (i2 != -1) {
                    a(i2, 127, 128);
                } else if (i == -1) {
                    this.f10474a.writeByte(64);
                    a(asciiLowercase);
                    a(byteString);
                    a(aVar);
                } else if (!asciiLowercase.startsWith(okhttp3.internal.http2.a.f10462d) || okhttp3.internal.http2.a.n.equals(asciiLowercase)) {
                    a(i, 63, 64);
                    a(byteString);
                    a(aVar);
                } else {
                    a(i, 15, 0);
                    a(byteString);
                }
            }
        }

        void a(int i, int i2, int i3) {
            if (i < i2) {
                this.f10474a.writeByte(i | i3);
                return;
            }
            this.f10474a.writeByte(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f10474a.writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f10474a.writeByte(i4);
        }

        void a(ByteString byteString) throws IOException {
            if (!this.f10475b || i.b().a(byteString) >= byteString.size()) {
                a(byteString.size(), 127, 0);
                this.f10474a.a(byteString);
                return;
            }
            c cVar = new c();
            i.b().a(byteString, cVar);
            ByteString l2 = cVar.l();
            a(l2.size(), 127, 128);
            this.f10474a.a(l2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(int i) {
            this.e = i;
            int min = Math.min(i, 16384);
            int i2 = this.f;
            if (i2 != min) {
                if (min < i2) {
                    this.f10476c = Math.min(this.f10476c, min);
                }
                this.f10477d = true;
                this.f = min;
                a();
            }
        }

        private void a() {
            int i = this.f;
            int i2 = this.j;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                b();
            } else {
                b(i2 - i);
            }
        }
    }

    private b() {
    }

    private static Map<ByteString, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(e.length);
        int i = 0;
        while (true) {
            okhttp3.internal.http2.a[] aVarArr = e;
            if (i >= aVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(aVarArr[i].f10463a)) {
                linkedHashMap.put(e[i].f10463a, Integer.valueOf(i));
            }
            i++;
        }
    }

    static ByteString a(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i = 0; i < size; i++) {
            byte b2 = byteString.getByte(i);
            if (b2 >= 65 && b2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }
}
