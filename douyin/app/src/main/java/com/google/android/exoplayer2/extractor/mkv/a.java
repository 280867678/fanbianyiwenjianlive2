package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.f;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: DefaultEbmlReader.java */
/* loaded from: classes.dex */
final class a implements com.google.android.exoplayer2.extractor.mkv.b {
    private static final int h = 0;
    private static final int i = 1;
    private static final int j = 2;
    private static final int k = 4;
    private static final int l = 8;
    private static final int m = 8;
    private static final int n = 4;
    private static final int o = 8;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f4728a = new byte[8];

    /* renamed from: b  reason: collision with root package name */
    private final ArrayDeque<b> f4729b = new ArrayDeque<>();

    /* renamed from: c  reason: collision with root package name */
    private final d f4730c = new d();

    /* renamed from: d  reason: collision with root package name */
    private EbmlReaderOutput f4731d;
    private int e;
    private int f;
    private long g;

    /* compiled from: DefaultEbmlReader.java */
    /* loaded from: classes.dex */
    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f4732a;

        /* renamed from: b  reason: collision with root package name */
        private final long f4733b;

        private b(int i, long j) {
            this.f4732a = i;
            this.f4733b = j;
        }
    }

    private long b(f fVar) throws IOException, InterruptedException {
        fVar.c();
        while (true) {
            fVar.a(this.f4728a, 0, 4);
            int a2 = d.a(this.f4728a[0]);
            if (a2 != -1 && a2 <= 4) {
                int a3 = (int) d.a(this.f4728a, a2, false);
                if (this.f4731d.c(a3)) {
                    fVar.c(a2);
                    return a3;
                }
            }
            fVar.c(1);
        }
    }

    private String c(f fVar, int i2) throws IOException, InterruptedException {
        if (i2 == 0) {
            return "";
        }
        byte[] bArr = new byte[i2];
        fVar.readFully(bArr, 0, i2);
        while (i2 > 0 && bArr[i2 - 1] == 0) {
            i2--;
        }
        return new String(bArr, 0, i2);
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.b
    public void a(EbmlReaderOutput ebmlReaderOutput) {
        this.f4731d = ebmlReaderOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.b
    public void a() {
        this.e = 0;
        this.f4729b.clear();
        this.f4730c.b();
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.b
    public boolean a(f fVar) throws IOException, InterruptedException {
        com.google.android.exoplayer2.util.a.b(this.f4731d != null);
        while (true) {
            if (this.f4729b.isEmpty() || fVar.getPosition() < this.f4729b.peek().f4733b) {
                if (this.e == 0) {
                    long a2 = this.f4730c.a(fVar, true, false, 4);
                    if (a2 == -2) {
                        a2 = b(fVar);
                    }
                    if (a2 == -1) {
                        return false;
                    }
                    this.f = (int) a2;
                    this.e = 1;
                }
                if (this.e == 1) {
                    this.g = this.f4730c.a(fVar, false, true, 8);
                    this.e = 2;
                }
                int b2 = this.f4731d.b(this.f);
                if (b2 == 0) {
                    fVar.c((int) this.g);
                    this.e = 0;
                } else if (b2 == 1) {
                    long position = fVar.getPosition();
                    this.f4729b.push(new b(this.f, this.g + position));
                    this.f4731d.a(this.f, position, this.g);
                    this.e = 0;
                    return true;
                } else if (b2 == 2) {
                    long j2 = this.g;
                    if (j2 <= 8) {
                        this.f4731d.a(this.f, b(fVar, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    throw new ParserException("Invalid integer size: " + this.g);
                } else if (b2 == 3) {
                    long j3 = this.g;
                    if (j3 <= 2147483647L) {
                        this.f4731d.a(this.f, c(fVar, (int) j3));
                        this.e = 0;
                        return true;
                    }
                    throw new ParserException("String element size: " + this.g);
                } else if (b2 == 4) {
                    this.f4731d.a(this.f, (int) this.g, fVar);
                    this.e = 0;
                    return true;
                } else if (b2 == 5) {
                    long j4 = this.g;
                    if (j4 == 4 || j4 == 8) {
                        this.f4731d.a(this.f, a(fVar, (int) this.g));
                        this.e = 0;
                        return true;
                    }
                    throw new ParserException("Invalid float size: " + this.g);
                } else {
                    throw new ParserException("Invalid element type " + b2);
                }
            } else {
                this.f4731d.a(this.f4729b.pop().f4732a);
                return true;
            }
        }
    }

    private long b(f fVar, int i2) throws IOException, InterruptedException {
        fVar.readFully(this.f4728a, 0, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = (j2 << 8) | (this.f4728a[i3] & 255);
        }
        return j2;
    }

    private double a(f fVar, int i2) throws IOException, InterruptedException {
        long b2 = b(fVar, i2);
        if (i2 == 4) {
            return Float.intBitsToFloat((int) b2);
        }
        return Double.longBitsToDouble(b2);
    }
}
