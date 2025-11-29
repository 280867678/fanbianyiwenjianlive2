package okhttp3.internal.publicsuffix;

import d.g.h;
import d.j.b.c;
import d.j.b.d;
import d.m.e;
import f.g;
import f.l;
import f.n;
import f.o;
import f.z;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f3549a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    public final CountDownLatch f3550b = new CountDownLatch(1);

    /* renamed from: c  reason: collision with root package name */
    public byte[] f3551c;

    /* renamed from: d  reason: collision with root package name */
    public byte[] f3552d;
    public static final a h = new a(null);

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f3546e = {(byte) 42};

    /* renamed from: f  reason: collision with root package name */
    public static final List<String> f3547f = b.b.a.a.a.G("*");

    /* renamed from: g  reason: collision with root package name */
    public static final PublicSuffixDatabase f3548g = new PublicSuffixDatabase();

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }

        public static final String a(a aVar, byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            int i3;
            int i4;
            int length = bArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = (i5 + length) / 2;
                while (i6 > -1 && bArr[i6] != ((byte) 10)) {
                    i6--;
                }
                int i7 = i6 + 1;
                int i8 = 1;
                while (true) {
                    i2 = i7 + i8;
                    if (bArr[i2] == ((byte) 10)) {
                        break;
                    }
                    i8++;
                }
                int i9 = i2 - i7;
                int i10 = i;
                boolean z = false;
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (z) {
                        i3 = 46;
                        z = false;
                    } else {
                        byte b2 = bArr2[i10][i11];
                        byte[] bArr3 = e.j0.c.f3038a;
                        i3 = b2 & 255;
                        z = z;
                    }
                    byte b3 = bArr[i7 + i12];
                    byte[] bArr4 = e.j0.c.f3038a;
                    i4 = i3 - (b3 & 255);
                    if (i4 != 0) {
                        break;
                    }
                    i12++;
                    i11++;
                    if (i12 == i9) {
                        break;
                    } else if (bArr2[i10].length == i11) {
                        if (i10 == bArr2.length - 1) {
                            break;
                        }
                        i10++;
                        z = true;
                        i11 = -1;
                    }
                }
                if (i4 >= 0) {
                    if (i4 <= 0) {
                        int i13 = i9 - i12;
                        int length2 = bArr2[i10].length - i11;
                        int length3 = bArr2.length;
                        for (int i14 = i10 + 1; i14 < length3; i14++) {
                            length2 += bArr2[i14].length;
                        }
                        if (length2 >= i13) {
                            if (length2 <= i13) {
                                Charset charset = StandardCharsets.UTF_8;
                                d.c(charset, "UTF_8");
                                return new String(bArr, i7, i9, charset);
                            }
                        }
                    }
                    i5 = i2 + 1;
                }
                length = i7 - 1;
            }
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
        if (r3 == false) goto L_0x0062;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
        if (r3 != false) goto L_0x003e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.a(java.lang.String):java.lang.String");
    }

    public final void b() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream != null) {
            Logger logger = o.f3456a;
            d.d(resourceAsStream, "$this$source");
            g g2 = b.b.a.a.a.g(new l(new n(resourceAsStream, new z())));
            th = null;
            try {
                byte[] t = g2.t(g2.m());
                byte[] t2 = g2.t(g2.m());
                synchronized (this) {
                    d.b(t);
                    this.f3551c = t;
                    d.b(t2);
                    this.f3552d = t2;
                }
                this.f3550b.countDown();
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    public final List<String> c(String str) {
        int i = 0;
        List<String> r = e.r(str, new char[]{'.'}, false, 0, 6);
        d.d(r, "$this$last");
        if (!r.isEmpty()) {
            d.d(r, "$this$lastIndex");
            if (!d.a(r.get(r.size() - 1), "")) {
                return r;
            }
            d.d(r, "$this$dropLast");
            int size = r.size() - 1;
            if (size < 0) {
                size = 0;
            }
            d.d(r, "$this$take");
            if (!(size >= 0)) {
                throw new IllegalArgumentException(("Requested element count " + size + " is less than zero.").toString());
            } else if (size == 0) {
                return h.f2897b;
            } else {
                if (size >= r.size()) {
                    return d.g.e.k(r);
                }
                if (size == 1) {
                    d.d(r, "$this$first");
                    return b.b.a.a.a.G(d.g.e.e(r));
                }
                ArrayList arrayList = new ArrayList(size);
                for (Object obj : r) {
                    arrayList.add(obj);
                    i++;
                    if (i == size) {
                        break;
                    }
                }
                return d.g.e.h(arrayList);
            }
        } else {
            throw new NoSuchElementException("List is empty.");
        }
    }
}
