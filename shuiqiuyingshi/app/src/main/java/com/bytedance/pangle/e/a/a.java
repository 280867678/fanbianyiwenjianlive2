package com.bytedance.pangle.e.a;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes7.dex */
final class a {

    /* renamed from: a  reason: collision with root package name */
    int f913a;

    /* renamed from: b  reason: collision with root package name */
    b f914b;
    int[] c;
    private boolean i;
    private f k;
    private boolean j = false;
    private final c l = new c();
    int d = 0;
    int e = 1;
    int f = 2;
    int g = 3;
    int h = 4;

    public a() {
        c();
    }

    public final void a() {
        if (this.j) {
            this.j = false;
            b bVar = this.f914b;
            if (bVar.f915a != null) {
                try {
                    bVar.f915a.close();
                } catch (IOException unused) {
                }
                bVar.a((InputStream) null);
            }
            this.k = null;
            this.f914b = null;
            c cVar = this.l;
            cVar.f918b = 0;
            cVar.c = 0;
            c();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0237, code lost:
        throw new java.io.IOException("Invalid chunk type (" + r1 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b() {
        int a2;
        int i;
        int i2;
        try {
            b bVar = this.f914b;
            if (bVar == null) {
                throw new IOException("Parser is not opened.");
            }
            if (this.k == null) {
                bVar.b(524291);
                this.f914b.b();
                b bVar2 = this.f914b;
                bVar2.b(1835009);
                int a3 = bVar2.a();
                int a4 = bVar2.a();
                int a5 = bVar2.a();
                bVar2.a();
                int a6 = bVar2.a();
                int a7 = bVar2.a();
                f fVar = new f();
                fVar.f921a = bVar2.a(a4);
                if (a5 != 0) {
                    bVar2.a(a5);
                }
                int i3 = (a7 == 0 ? a3 : a7) - a6;
                if (i3 % 4 == 0) {
                    fVar.f922b = bVar2.a(i3 / 4);
                    if (a7 != 0) {
                        int i4 = a3 - a7;
                        if (i4 % 4 == 0) {
                            bVar2.a(i4 / 4);
                        } else {
                            throw new IOException();
                        }
                    }
                    this.k = fVar;
                    this.l.a();
                    this.j = true;
                } else {
                    throw new IOException();
                }
            }
            int i5 = this.f913a;
            if (i5 != this.e) {
                c();
                while (true) {
                    int i6 = 0;
                    if (this.i) {
                        this.i = false;
                        c cVar = this.l;
                        if (cVar.f918b != 0) {
                            int i7 = cVar.f918b - 1;
                            int i8 = cVar.f917a[i7] * 2;
                            if ((i7 - 1) - i8 != 0) {
                                cVar.f918b -= i8 + 2;
                                cVar.c--;
                            }
                        }
                    }
                    if (i5 == this.g && this.l.c == 1) {
                        c cVar2 = this.l;
                        if (cVar2.f918b != 0) {
                            i6 = cVar2.f917a[cVar2.f918b - 1];
                        }
                        if (i6 == 0) {
                            this.f913a = this.e;
                            break;
                        }
                    }
                    int a8 = i5 == this.d ? 1048834 : this.f914b.a();
                    if (a8 != 524672) {
                        if (a8 >= 1048832 && a8 <= 1048836) {
                            if (a8 == 1048834 && i5 == -1) {
                                this.f913a = this.d;
                                break;
                            }
                            this.f914b.b();
                            this.f914b.a();
                            this.f914b.b();
                            if (a8 != 1048832 && a8 != 1048833) {
                                if (a8 == 1048834) {
                                    this.f914b.a();
                                    this.f914b.a();
                                    this.f914b.b();
                                    this.f914b.a();
                                    this.c = this.f914b.a((this.f914b.a() & 65535) * 5);
                                    int i9 = 3;
                                    while (true) {
                                        int[] iArr = this.c;
                                        if (i9 >= iArr.length) {
                                            break;
                                        }
                                        iArr[i9] = iArr[i9] >>> 24;
                                        i9 += 5;
                                    }
                                    this.l.a();
                                    this.f913a = this.f;
                                } else if (a8 == 1048835) {
                                    this.f914b.a();
                                    this.f914b.a();
                                    this.f913a = this.g;
                                    this.i = true;
                                    break;
                                } else if (a8 == 1048836) {
                                    this.f914b.a();
                                    this.f914b.b();
                                    this.f914b.b();
                                    this.f913a = this.h;
                                    break;
                                }
                            }
                            if (a8 == 1048832) {
                                int a9 = this.f914b.a();
                                int a10 = this.f914b.a();
                                c cVar3 = this.l;
                                if (cVar3.c == 0) {
                                    cVar3.a();
                                }
                                cVar3.b();
                                int i10 = cVar3.f918b - 1;
                                int i11 = cVar3.f917a[i10];
                                int i12 = i11 + 1;
                                cVar3.f917a[(i10 - 1) - (i11 * 2)] = i12;
                                cVar3.f917a[i10] = a9;
                                cVar3.f917a[i10 + 1] = a10;
                                cVar3.f917a[i10 + 2] = i12;
                                cVar3.f918b += 2;
                            } else {
                                this.f914b.b();
                                this.f914b.b();
                                c cVar4 = this.l;
                                if (cVar4.f918b != 0 && (i2 = cVar4.f917a[(i = cVar4.f918b - 1)]) != 0) {
                                    int i13 = i2 - 1;
                                    int i14 = i - 2;
                                    cVar4.f917a[i14] = i13;
                                    cVar4.f917a[i14 - ((i13 * 2) + 1)] = i13;
                                    cVar4.f918b -= 2;
                                }
                            }
                        } else {
                            break;
                        }
                    } else {
                        a2 = this.f914b.a();
                        if (a2 < 8 || a2 % 4 != 0) {
                            break;
                        }
                        this.f914b.a((a2 / 4) - 2);
                    }
                }
                throw new IOException("Invalid resource ids size (" + a2 + ").");
            }
            return this.f913a;
        } catch (IOException e) {
            a();
            throw e;
        }
    }

    public final String a(int i) {
        int i2 = this.c[e(i) + 1];
        return i2 == -1 ? "" : this.k.a(i2);
    }

    public final int b(int i) {
        return this.c[e(i) + 3];
    }

    public final int c(int i) {
        return this.c[e(i) + 4];
    }

    public final String d(int i) {
        int e = e(i);
        int[] iArr = this.c;
        if (iArr[e + 3] == 3) {
            return this.k.a(iArr[e + 2]);
        }
        return "";
    }

    private int e(int i) {
        if (this.f913a != 2) {
            throw new IndexOutOfBoundsException("Current event is not START_TAG.");
        }
        int i2 = i * 5;
        if (i2 < this.c.length) {
            return i2;
        }
        throw new IndexOutOfBoundsException("Invalid attribute index (" + i + ").");
    }

    private void c() {
        this.c = null;
        this.f913a = -1;
    }
}
