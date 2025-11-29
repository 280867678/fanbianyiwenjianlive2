package com.google.android.exoplayer2.extractor.p198b;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.util.ArrayDeque;

/* renamed from: com.google.android.exoplayer2.extractor.b.a */
/* loaded from: classes4.dex */
final class C6092a implements AbstractC6095b {

    /* renamed from: a */
    private static final int f17998a = 0;

    /* renamed from: b */
    private static final int f17999b = 1;

    /* renamed from: c */
    private static final int f18000c = 2;

    /* renamed from: d */
    private static final int f18001d = 4;

    /* renamed from: e */
    private static final int f18002e = 8;

    /* renamed from: f */
    private static final int f18003f = 8;

    /* renamed from: g */
    private static final int f18004g = 4;

    /* renamed from: h */
    private static final int f18005h = 8;

    /* renamed from: i */
    private final byte[] f18006i = new byte[8];

    /* renamed from: j */
    private final ArrayDeque<C6094a> f18007j = new ArrayDeque<>();

    /* renamed from: k */
    private final C6105f f18008k = new C6105f();

    /* renamed from: l */
    private AbstractC6096c f18009l;

    /* renamed from: m */
    private int f18010m;

    /* renamed from: n */
    private int f18011n;

    /* renamed from: o */
    private long f18012o;

    @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6095b
    /* renamed from: a */
    public void mo50587a(AbstractC6096c cVar) {
        this.f18009l = cVar;
    }

    @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6095b
    /* renamed from: a */
    public void mo50588a() {
        this.f18010m = 0;
        this.f18007j.clear();
        this.f18008k.m50541a();
    }

    @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6095b
    /* renamed from: a */
    public boolean mo50586a(AbstractC6140f fVar) throws IOException, InterruptedException {
        C6808a.m47822b(this.f18009l != null);
        while (true) {
            if (this.f18007j.isEmpty() || fVar.mo50436c() < this.f18007j.peek().f18014b) {
                if (this.f18010m == 0) {
                    long a = this.f18008k.m50539a(fVar, true, false, 4);
                    if (a == -2) {
                        a = m50593b(fVar);
                    }
                    if (a == -1) {
                        return false;
                    }
                    this.f18011n = (int) a;
                    this.f18010m = 1;
                }
                if (this.f18010m == 1) {
                    this.f18012o = this.f18008k.m50539a(fVar, false, true, 8);
                    this.f18010m = 2;
                }
                int a2 = this.f18009l.mo50563a(this.f18011n);
                if (a2 == 0) {
                    fVar.mo50440b((int) this.f18012o);
                    this.f18010m = 0;
                } else if (a2 == 1) {
                    long c = fVar.mo50436c();
                    this.f18007j.push(new C6094a(this.f18011n, this.f18012o + c));
                    this.f18009l.mo50559a(this.f18011n, c, this.f18012o);
                    this.f18010m = 0;
                    return true;
                } else if (a2 == 2) {
                    long j = this.f18012o;
                    if (j <= 8) {
                        this.f18009l.mo50560a(this.f18011n, m50594a(fVar, (int) j));
                        this.f18010m = 0;
                        return true;
                    }
                    throw new ParserException("Invalid integer size: " + this.f18012o);
                } else if (a2 == 3) {
                    long j2 = this.f18012o;
                    if (j2 <= 2147483647L) {
                        this.f18009l.mo50558a(this.f18011n, m50591c(fVar, (int) j2));
                        this.f18010m = 0;
                        return true;
                    }
                    throw new ParserException("String element size: " + this.f18012o);
                } else if (a2 == 4) {
                    this.f18009l.mo50561a(this.f18011n, (int) this.f18012o, fVar);
                    this.f18010m = 0;
                    return true;
                } else if (a2 == 5) {
                    long j3 = this.f18012o;
                    if (j3 == 4 || j3 == 8) {
                        this.f18009l.mo50562a(this.f18011n, m50592b(fVar, (int) this.f18012o));
                        this.f18010m = 0;
                        return true;
                    }
                    throw new ParserException("Invalid float size: " + this.f18012o);
                } else {
                    throw new ParserException("Invalid element type " + a2);
                }
            } else {
                this.f18009l.mo50556c(this.f18007j.pop().f18013a);
                return true;
            }
        }
    }

    /* renamed from: b */
    private long m50593b(AbstractC6140f fVar) throws IOException, InterruptedException {
        fVar.mo50447a();
        while (true) {
            fVar.mo50434c(this.f18006i, 0, 4);
            int a = C6105f.m50540a(this.f18006i[0]);
            if (a != -1 && a <= 4) {
                int a2 = (int) C6105f.m50538a(this.f18006i, a, false);
                if (this.f18009l.mo50557b(a2)) {
                    fVar.mo50440b(a);
                    return a2;
                }
            }
            fVar.mo50440b(1);
        }
    }

    /* renamed from: a */
    private long m50594a(AbstractC6140f fVar, int i) throws IOException, InterruptedException {
        fVar.mo50438b(this.f18006i, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f18006i[i2] & 255);
        }
        return j;
    }

    /* renamed from: b */
    private double m50592b(AbstractC6140f fVar, int i) throws IOException, InterruptedException {
        long a = m50594a(fVar, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) a);
        }
        return Double.longBitsToDouble(a);
    }

    /* renamed from: c */
    private String m50591c(AbstractC6140f fVar, int i) throws IOException, InterruptedException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        fVar.mo50438b(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    /* renamed from: com.google.android.exoplayer2.extractor.b.a$a */
    /* loaded from: classes4.dex */
    private static final class C6094a {

        /* renamed from: a */
        private final int f18013a;

        /* renamed from: b */
        private final long f18014b;

        private C6094a(int i, long j) {
            this.f18013a = i;
            this.f18014b = j;
        }
    }
}
