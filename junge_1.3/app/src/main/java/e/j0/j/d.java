package e.j0.j;

import e.j0.c;
import e.j0.j.q;
import f.e;
import f.g;
import f.h;
import f.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final c[] f3193a;

    /* renamed from: b  reason: collision with root package name */
    public static final Map<h, Integer> f3194b;

    /* renamed from: c  reason: collision with root package name */
    public static final d f3195c = new d();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final List<c> f3196a;

        /* renamed from: b  reason: collision with root package name */
        public final g f3197b;

        /* renamed from: c  reason: collision with root package name */
        public c[] f3198c;

        /* renamed from: d  reason: collision with root package name */
        public int f3199d;

        /* renamed from: e  reason: collision with root package name */
        public int f3200e;

        /* renamed from: f  reason: collision with root package name */
        public int f3201f;

        /* renamed from: g  reason: collision with root package name */
        public final int f3202g;
        public int h;

        public a(y yVar, int i, int i2, int i3) {
            i2 = (i3 & 4) != 0 ? i : i2;
            d.j.b.d.d(yVar, "source");
            this.f3202g = i;
            this.h = i2;
            this.f3196a = new ArrayList();
            this.f3197b = b.b.a.a.a.g(yVar);
            this.f3198c = new c[8];
            this.f3199d = 7;
        }

        public final void a() {
            c[] cVarArr = this.f3198c;
            int length = cVarArr.length;
            d.j.b.d.d(cVarArr, "$this$fill");
            Arrays.fill(cVarArr, 0, length, (Object) null);
            this.f3199d = this.f3198c.length - 1;
            this.f3200e = 0;
            this.f3201f = 0;
        }

        public final int b(int i) {
            return this.f3199d + 1 + i;
        }

        public final int c(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f3198c.length;
                while (true) {
                    length--;
                    i2 = this.f3199d;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    c cVar = this.f3198c[length];
                    d.j.b.d.b(cVar);
                    int i4 = cVar.f3190a;
                    i -= i4;
                    this.f3201f -= i4;
                    this.f3200e--;
                    i3++;
                }
                c[] cVarArr = this.f3198c;
                System.arraycopy(cVarArr, i2 + 1, cVarArr, i2 + 1 + i3, this.f3200e);
                this.f3199d += i3;
            }
            return i3;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final f.h d(int r4) {
            /*
                r3 = this;
                if (r4 < 0) goto L_0x000d
                e.j0.j.d r0 = e.j0.j.d.f3195c
                e.j0.j.c[] r0 = e.j0.j.d.f3193a
                int r0 = r0.length
                int r0 = r0 + (-1)
                if (r4 > r0) goto L_0x000d
                r0 = 1
                goto L_0x000e
            L_0x000d:
                r0 = 0
            L_0x000e:
                if (r0 == 0) goto L_0x0017
                e.j0.j.d r0 = e.j0.j.d.f3195c
                e.j0.j.c[] r0 = e.j0.j.d.f3193a
                r4 = r0[r4]
                goto L_0x002e
            L_0x0017:
                e.j0.j.d r0 = e.j0.j.d.f3195c
                e.j0.j.c[] r0 = e.j0.j.d.f3193a
                int r0 = r0.length
                int r0 = r4 - r0
                int r0 = r3.b(r0)
                if (r0 < 0) goto L_0x0031
                e.j0.j.c[] r1 = r3.f3198c
                int r2 = r1.length
                if (r0 >= r2) goto L_0x0031
                r4 = r1[r0]
                d.j.b.d.b(r4)
            L_0x002e:
                f.h r4 = r4.f3191b
                return r4
            L_0x0031:
                java.io.IOException r0 = new java.io.IOException
                java.lang.String r1 = "Header index too large "
                java.lang.StringBuilder r1 = b.a.a.a.a.i(r1)
                int r4 = r4 + 1
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: e.j0.j.d.a.d(int):f.h");
        }

        public final void e(int i, c cVar) {
            this.f3196a.add(cVar);
            int i2 = cVar.f3190a;
            if (i != -1) {
                c cVar2 = this.f3198c[this.f3199d + 1 + i];
                d.j.b.d.b(cVar2);
                i2 -= cVar2.f3190a;
            }
            int i3 = this.h;
            if (i2 > i3) {
                a();
                return;
            }
            int c2 = c((this.f3201f + i2) - i3);
            if (i == -1) {
                int i4 = this.f3200e + 1;
                c[] cVarArr = this.f3198c;
                if (i4 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f3199d = this.f3198c.length - 1;
                    this.f3198c = cVarArr2;
                }
                int i5 = this.f3199d;
                this.f3199d = i5 - 1;
                this.f3198c[i5] = cVar;
                this.f3200e++;
            } else {
                this.f3198c[this.f3199d + 1 + i + c2 + i] = cVar;
            }
            this.f3201f += i2;
        }

        public final h f() {
            byte w = this.f3197b.w();
            byte[] bArr = c.f3038a;
            int i = w & 255;
            int i2 = 0;
            boolean z = (i & 128) == 128;
            long g2 = g(i, 127);
            if (!z) {
                return this.f3197b.h(g2);
            }
            e eVar = new e();
            q qVar = q.f3307d;
            g gVar = this.f3197b;
            q.a aVar = q.f3306c;
            d.j.b.d.d(gVar, "source");
            d.j.b.d.d(eVar, "sink");
            q.a aVar2 = aVar;
            int i3 = 0;
            for (long j = 0; j < g2; j++) {
                byte w2 = gVar.w();
                byte[] bArr2 = c.f3038a;
                i2 = (i2 << 8) | (w2 & 255);
                i3 += 8;
                while (i3 >= 8) {
                    int i4 = i3 - 8;
                    q.a[] aVarArr = aVar2.f3308a;
                    d.j.b.d.b(aVarArr);
                    aVar2 = aVarArr[(i2 >>> i4) & 255];
                    d.j.b.d.b(aVar2);
                    if (aVar2.f3308a == null) {
                        eVar.N(aVar2.f3309b);
                        i3 -= aVar2.f3310c;
                        aVar2 = aVar;
                    } else {
                        i3 = i4;
                    }
                }
            }
            while (i3 > 0) {
                q.a[] aVarArr2 = aVar2.f3308a;
                d.j.b.d.b(aVarArr2);
                q.a aVar3 = aVarArr2[(i2 << (8 - i3)) & 255];
                d.j.b.d.b(aVar3);
                if (aVar3.f3308a != null || aVar3.f3310c > i3) {
                    break;
                }
                eVar.N(aVar3.f3309b);
                i3 -= aVar3.f3310c;
                aVar2 = aVar;
            }
            return eVar.C();
        }

        public final int g(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                byte w = this.f3197b.w();
                byte[] bArr = c.f3038a;
                int i5 = w & 255;
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public int f3203a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f3204b;

        /* renamed from: c  reason: collision with root package name */
        public int f3205c;

        /* renamed from: d  reason: collision with root package name */
        public c[] f3206d;

        /* renamed from: e  reason: collision with root package name */
        public int f3207e;

        /* renamed from: f  reason: collision with root package name */
        public int f3208f;

        /* renamed from: g  reason: collision with root package name */
        public int f3209g;
        public int h;
        public final boolean i;
        public final e j;

        public b(int i, boolean z, e eVar, int i2) {
            i = (i2 & 1) != 0 ? 4096 : i;
            z = (i2 & 2) != 0 ? true : z;
            d.j.b.d.d(eVar, "out");
            this.h = i;
            this.i = z;
            this.j = eVar;
            this.f3203a = Integer.MAX_VALUE;
            this.f3205c = i;
            this.f3206d = new c[8];
            this.f3207e = 7;
        }

        public final void a() {
            c[] cVarArr = this.f3206d;
            int length = cVarArr.length;
            d.j.b.d.d(cVarArr, "$this$fill");
            Arrays.fill(cVarArr, 0, length, (Object) null);
            this.f3207e = this.f3206d.length - 1;
            this.f3208f = 0;
            this.f3209g = 0;
        }

        public final int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f3206d.length;
                while (true) {
                    length--;
                    i2 = this.f3207e;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    c cVar = this.f3206d[length];
                    d.j.b.d.b(cVar);
                    i -= cVar.f3190a;
                    int i4 = this.f3209g;
                    c cVar2 = this.f3206d[length];
                    d.j.b.d.b(cVar2);
                    this.f3209g = i4 - cVar2.f3190a;
                    this.f3208f--;
                    i3++;
                }
                c[] cVarArr = this.f3206d;
                System.arraycopy(cVarArr, i2 + 1, cVarArr, i2 + 1 + i3, this.f3208f);
                c[] cVarArr2 = this.f3206d;
                int i5 = this.f3207e;
                Arrays.fill(cVarArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.f3207e += i3;
            }
            return i3;
        }

        public final void c(c cVar) {
            int i = cVar.f3190a;
            int i2 = this.f3205c;
            if (i > i2) {
                a();
                return;
            }
            b((this.f3209g + i) - i2);
            int i3 = this.f3208f + 1;
            c[] cVarArr = this.f3206d;
            if (i3 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f3207e = this.f3206d.length - 1;
                this.f3206d = cVarArr2;
            }
            int i4 = this.f3207e;
            this.f3207e = i4 - 1;
            this.f3206d[i4] = cVar;
            this.f3208f++;
            this.f3209g += i;
        }

        public final void d(h hVar) {
            int i;
            d.j.b.d.d(hVar, "data");
            int i2 = 0;
            if (this.i) {
                q qVar = q.f3307d;
                d.j.b.d.d(hVar, "bytes");
                int c2 = hVar.c();
                long j = 0;
                for (int i3 = 0; i3 < c2; i3++) {
                    byte f2 = hVar.f(i3);
                    byte[] bArr = c.f3038a;
                    j += q.f3305b[f2 & 255];
                }
                if (((int) ((j + 7) >> 3)) < hVar.c()) {
                    e eVar = new e();
                    q qVar2 = q.f3307d;
                    d.j.b.d.d(hVar, "source");
                    d.j.b.d.d(eVar, "sink");
                    int c3 = hVar.c();
                    long j2 = 0;
                    byte b2 = 0;
                    while (i2 < c3) {
                        byte f3 = hVar.f(i2);
                        byte[] bArr2 = c.f3038a;
                        int i4 = f3 & 255;
                        int i5 = q.f3304a[i4];
                        byte b3 = q.f3305b[i4];
                        j2 = (j2 << b3) | i5;
                        int i6 = b2 + b3;
                        while (i6 >= 8) {
                            i6 = (i6 == 1 ? 1 : 0) - 8;
                            eVar.s((int) (j2 >> i6));
                        }
                        i2++;
                        b2 = i6;
                    }
                    if (b2 > 0) {
                        eVar.s((int) ((255 >>> (b2 == 1 ? 1L : 0L)) | (j2 << (8 - b2))));
                    }
                    hVar = eVar.C();
                    i = hVar.c();
                    i2 = 128;
                    f(i, 127, i2);
                    this.j.J(hVar);
                }
            }
            i = hVar.c();
            f(i, 127, i2);
            this.j.J(hVar);
        }

        public final void e(List<c> list) {
            int i;
            int i2;
            d.j.b.d.d(list, "headerBlock");
            if (this.f3204b) {
                int i3 = this.f3203a;
                if (i3 < this.f3205c) {
                    f(i3, 31, 32);
                }
                this.f3204b = false;
                this.f3203a = Integer.MAX_VALUE;
                f(this.f3205c, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                c cVar = list.get(i4);
                h i5 = cVar.f3191b.i();
                h hVar = cVar.f3192c;
                d dVar = d.f3195c;
                Integer num = d.f3194b.get(i5);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (2 <= i2 && 7 >= i2) {
                        c[] cVarArr = d.f3193a;
                        if (d.j.b.d.a(cVarArr[i2 - 1].f3192c, hVar)) {
                            i = i2;
                        } else if (d.j.b.d.a(cVarArr[i2].f3192c, hVar)) {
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
                    int i6 = this.f3207e + 1;
                    int length = this.f3206d.length;
                    while (true) {
                        if (i6 >= length) {
                            break;
                        }
                        c cVar2 = this.f3206d[i6];
                        d.j.b.d.b(cVar2);
                        if (d.j.b.d.a(cVar2.f3191b, i5)) {
                            c cVar3 = this.f3206d[i6];
                            d.j.b.d.b(cVar3);
                            if (d.j.b.d.a(cVar3.f3192c, hVar)) {
                                int i7 = i6 - this.f3207e;
                                d dVar2 = d.f3195c;
                                i2 = d.f3193a.length + i7;
                                break;
                            } else if (i == -1) {
                                d dVar3 = d.f3195c;
                                i = (i6 - this.f3207e) + d.f3193a.length;
                            }
                        }
                        i6++;
                    }
                }
                if (i2 != -1) {
                    f(i2, 127, 128);
                } else {
                    if (i == -1) {
                        this.j.N(64);
                        d(i5);
                    } else {
                        h hVar2 = c.f3186d;
                        i5.getClass();
                        d.j.b.d.d(hVar2, "prefix");
                        if (!i5.g(0, hVar2, 0, hVar2.c()) || !(!d.j.b.d.a(c.i, i5))) {
                            f(i, 63, 64);
                        } else {
                            f(i, 15, 0);
                            d(hVar);
                        }
                    }
                    d(hVar);
                    c(cVar);
                }
            }
        }

        public final void f(int i, int i2, int i3) {
            int i4;
            e eVar;
            if (i < i2) {
                eVar = this.j;
                i4 = i | i3;
            } else {
                this.j.N(i3 | i2);
                i4 = i - i2;
                while (i4 >= 128) {
                    this.j.N(128 | (i4 & 127));
                    i4 >>>= 7;
                }
                eVar = this.j;
            }
            eVar.N(i4);
        }
    }

    static {
        c cVar = new c(c.i, "");
        h hVar = c.f3188f;
        h hVar2 = c.f3189g;
        h hVar3 = c.h;
        h hVar4 = c.f3187e;
        c[] cVarArr = {cVar, new c(hVar, "GET"), new c(hVar, "POST"), new c(hVar2, "/"), new c(hVar2, "/index.html"), new c(hVar3, "http"), new c(hVar3, "https"), new c(hVar4, "200"), new c(hVar4, "204"), new c(hVar4, "206"), new c(hVar4, "304"), new c(hVar4, "400"), new c(hVar4, "404"), new c(hVar4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f3193a = cVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVarArr.length);
        int length = cVarArr.length;
        for (int i = 0; i < length; i++) {
            c[] cVarArr2 = f3193a;
            if (!linkedHashMap.containsKey(cVarArr2[i].f3191b)) {
                linkedHashMap.put(cVarArr2[i].f3191b, Integer.valueOf(i));
            }
        }
        Map<h, Integer> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        d.j.b.d.c(unmodifiableMap, "Collections.unmodifiableMap(result)");
        f3194b = unmodifiableMap;
    }

    public final h a(h hVar) {
        d.j.b.d.d(hVar, "name");
        int c2 = hVar.c();
        for (int i = 0; i < c2; i++) {
            byte b2 = (byte) 65;
            byte b3 = (byte) 90;
            byte f2 = hVar.f(i);
            if (b2 <= f2 && b3 >= f2) {
                StringBuilder i2 = b.a.a.a.a.i("PROTOCOL_ERROR response malformed: mixed case name: ");
                i2.append(hVar.j());
                throw new IOException(i2.toString());
            }
        }
        return hVar;
    }
}
