package com.bytedance.pangle.res.a;

import java.io.IOException;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a */
    g f988a;
    private final h g;
    private final byte[] h;
    private int[] j;
    private boolean l;
    private int m;
    private int[] n;
    private int o;
    private boolean i = false;
    private final a k = new a();

    /* renamed from: b */
    int f989b = 0;
    int c = 1;
    int d = 2;
    int e = 3;
    int f = 4;

    public b(byte[] bArr, h hVar) {
        this.g = hVar;
        this.h = bArr;
        c();
    }

    public final void a() {
        if (!this.i) {
            return;
        }
        this.i = false;
        this.f988a = null;
        this.j = null;
        a aVar = this.k;
        aVar.f991b = 0;
        aVar.c = 0;
        c();
    }

    public final int b() {
        if (this.f988a == null) {
            throw new RuntimeException("Parser is not opened.");
        }
        try {
            d();
            return this.m;
        } catch (IOException e) {
            a();
            throw e;
        }
    }

    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a */
        int[] f990a = new int[32];

        /* renamed from: b */
        int f991b;
        int c;

        public final void a() {
            b();
            int i = this.f991b;
            int[] iArr = this.f990a;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.f991b = i + 2;
            this.c++;
        }

        final void b() {
            int[] iArr = this.f990a;
            int length = iArr.length;
            int i = this.f991b;
            int i2 = length - i;
            if (i2 > 2) {
                return;
            }
            int[] iArr2 = new int[(iArr.length + i2) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.f990a = iArr2;
        }
    }

    private void c() {
        this.m = -1;
        this.n = null;
        this.o = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0255, code lost:
        throw new java.io.IOException("Invalid chunk type (" + r6 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void d() {
        int readInt;
        int i;
        int i2;
        int[] iArr;
        int i3 = 3;
        if (!this.i) {
            int readInt2 = this.f988a.readInt();
            if (readInt2 != 524291 && readInt2 != 524289) {
                throw new IOException(String.format("Expected: 0x%08x or 0x%08x, got: 0x%08x", 524291, 524289, Integer.valueOf(readInt2)));
            }
            this.f988a.skipBytes(4);
            l.a(this.f988a);
            this.k.a();
            this.i = true;
        }
        int i4 = this.m;
        if (i4 == this.c) {
            return;
        }
        c();
        while (true) {
            if (this.l) {
                this.l = false;
                a aVar = this.k;
                if (aVar.f991b != 0) {
                    int i5 = aVar.f991b - 1;
                    int i6 = aVar.f990a[i5] * 2;
                    if ((i5 - 1) - i6 != 0) {
                        aVar.f991b -= i6 + 2;
                        aVar.c--;
                    }
                }
            }
            if (i4 == this.e && this.k.c == 1) {
                a aVar2 = this.k;
                if ((aVar2.f991b == 0 ? 0 : aVar2.f990a[aVar2.f991b - 1]) == 0) {
                    this.m = this.c;
                    return;
                }
            }
            int readInt3 = i4 == this.f989b ? 1048834 : this.f988a.readInt();
            if (readInt3 == 524672) {
                readInt = this.f988a.readInt();
                if (readInt < 8 || readInt % 4 != 0) {
                    break;
                }
                int a2 = k.a(this.f988a);
                this.j = this.f988a.a((readInt / 4) - 2);
                int i7 = 0;
                while (true) {
                    int[] iArr2 = this.j;
                    if (i7 < iArr2.length) {
                        k.a(this.h, iArr2[i7], (i7 * 4) + a2, this.g);
                        i7++;
                    }
                }
            } else if (readInt3 < 1048832 || readInt3 > 1048836) {
                break;
            } else if (readInt3 == 1048834 && i4 == -1) {
                this.m = this.f989b;
                return;
            } else {
                this.f988a.skipBytes(4);
                this.f988a.readInt();
                this.f988a.skipBytes(4);
                if (readInt3 == 1048832 || readInt3 == 1048833) {
                    if (readInt3 == 1048832) {
                        int readInt4 = this.f988a.readInt();
                        int readInt5 = this.f988a.readInt();
                        a aVar3 = this.k;
                        if (aVar3.c == 0) {
                            aVar3.a();
                        }
                        aVar3.b();
                        int i8 = aVar3.f991b - 1;
                        int i9 = aVar3.f990a[i8];
                        int i10 = i9 + 1;
                        aVar3.f990a[(i8 - 1) - (i9 * 2)] = i10;
                        aVar3.f990a[i8] = readInt4;
                        aVar3.f990a[i8 + 1] = readInt5;
                        aVar3.f990a[i8 + 2] = i10;
                        aVar3.f991b += 2;
                    } else {
                        this.f988a.skipBytes(4);
                        this.f988a.skipBytes(4);
                        a aVar4 = this.k;
                        if (aVar4.f991b != 0 && (i2 = aVar4.f990a[(i = aVar4.f991b - 1)]) != 0) {
                            int i11 = i2 - 1;
                            int i12 = i - 2;
                            aVar4.f990a[i12] = i11;
                            aVar4.f990a[i12 - ((i11 * 2) + 1)] = i11;
                            aVar4.f991b -= 2;
                        }
                    }
                } else if (readInt3 == 1048834) {
                    this.f988a.readInt();
                    this.f988a.readInt();
                    this.f988a.skipBytes(4);
                    int readInt6 = this.f988a.readInt() & 65535;
                    int readInt7 = this.f988a.readInt();
                    this.o = readInt7;
                    this.o = (65535 & readInt7) - 1;
                    int a3 = k.a(this.f988a);
                    int i13 = readInt6 * 5;
                    this.n = this.f988a.a(i13);
                    while (true) {
                        iArr = this.n;
                        if (i3 >= iArr.length) {
                            break;
                        }
                        iArr[i3] = iArr[i3] >>> 24;
                        i3 += 5;
                    }
                    if (iArr.length != i13) {
                        throw new RuntimeException();
                    }
                    for (int i14 = 0; i14 < readInt6; i14++) {
                        int[] iArr3 = this.n;
                        int i15 = i14 * 5;
                        int i16 = i15 + 3;
                        if (iArr3[i16] == 1 || iArr3[i16] == 2) {
                            int i17 = i15 + 4;
                            k.a(this.h, iArr3[i17], (i17 * 4) + a3, this.g);
                        }
                    }
                    this.k.a();
                    this.m = this.d;
                    return;
                } else if (readInt3 == 1048835) {
                    this.f988a.readInt();
                    this.f988a.readInt();
                    this.m = this.e;
                    this.l = true;
                    return;
                } else if (readInt3 == 1048836) {
                    this.f988a.readInt();
                    this.f988a.skipBytes(4);
                    this.f988a.skipBytes(4);
                    this.m = this.f;
                    return;
                }
            }
        }
        throw new IOException("Invalid resource ids size (" + readInt + ").");
    }
}
