package com.ss.android.socialbase.appdownloader.f.a;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: AXmlResourceParser.java */
/* loaded from: classes6.dex */
class a implements i {

    /* renamed from: b  reason: collision with root package name */
    private d f4490b;
    private f d;
    private int[] e;
    private boolean g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int[] l;
    private int m;
    private int n;
    private int o;
    private boolean c = false;
    private C0367a f = new C0367a();

    @Override // com.ss.android.socialbase.appdownloader.f.a.g
    public int f() {
        return -1;
    }

    public a() {
        g();
    }

    public void a(InputStream inputStream) {
        a();
        if (inputStream != null) {
            this.f4490b = new d(inputStream, false);
        }
    }

    public void a() {
        if (this.c) {
            this.c = false;
            this.f4490b.a();
            this.f4490b = null;
            this.d = null;
            this.e = null;
            this.f.a();
            g();
        }
    }

    public int b() throws h, IOException {
        if (this.f4490b == null) {
            throw new h("Parser is not opened.", this, null);
        }
        try {
            h();
            return this.h;
        } catch (IOException e) {
            a();
            throw e;
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.f.a.g
    public int c() {
        return this.i;
    }

    @Override // com.ss.android.socialbase.appdownloader.f.a.g
    public String d() {
        return "XML line #" + c();
    }

    public int e() {
        if (this.h != 2) {
            return -1;
        }
        return this.l.length / 5;
    }

    public String a(int i) {
        int i2 = this.l[e(i) + 1];
        return i2 == -1 ? "" : this.d.a(i2);
    }

    public int b(int i) {
        return this.l[e(i) + 3];
    }

    public int c(int i) {
        return this.l[e(i) + 4];
    }

    public String d(int i) {
        int e = e(i);
        int[] iArr = this.l;
        if (iArr[e + 3] == 3) {
            return this.d.a(iArr[e + 2]);
        }
        int i2 = iArr[e + 4];
        return "";
    }

    private final int e(int i) {
        if (this.h != 2) {
            throw new IndexOutOfBoundsException("Current event is not START_TAG.");
        }
        int i2 = i * 5;
        if (i2 < this.l.length) {
            return i2;
        }
        throw new IndexOutOfBoundsException("Invalid attribute index (" + i + ").");
    }

    private final void g() {
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = null;
        this.m = -1;
        this.n = -1;
        this.o = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x018e, code lost:
        throw new java.io.IOException("Invalid chunk type (" + r5 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void h() throws IOException {
        int b2;
        if (this.d == null) {
            b.a(this.f4490b, 524291);
            this.f4490b.c();
            this.d = f.a(this.f4490b);
            this.f.e();
            this.c = true;
        }
        int i = this.h;
        if (i != 1) {
            g();
            while (true) {
                if (this.g) {
                    this.g = false;
                    this.f.f();
                }
                int i2 = 3;
                if (i == 3 && this.f.d() == 1 && this.f.b() == 0) {
                    this.h = 1;
                    return;
                }
                int b3 = i == 0 ? 1048834 : this.f4490b.b();
                if (b3 == 524672) {
                    b2 = this.f4490b.b();
                    if (b2 < 8 || b2 % 4 != 0) {
                        break;
                    }
                    this.e = this.f4490b.b((b2 / 4) - 2);
                } else if (b3 < 1048832 || b3 > 1048836) {
                    break;
                } else if (b3 == 1048834 && i == -1) {
                    this.h = 0;
                    return;
                } else {
                    this.f4490b.c();
                    int b4 = this.f4490b.b();
                    this.f4490b.c();
                    if (b3 != 1048832 && b3 != 1048833) {
                        this.i = b4;
                        if (b3 == 1048834) {
                            this.k = this.f4490b.b();
                            this.j = this.f4490b.b();
                            this.f4490b.c();
                            int b5 = this.f4490b.b();
                            this.m = (b5 >>> 16) - 1;
                            int b6 = this.f4490b.b();
                            this.n = b6;
                            this.o = (b6 >>> 16) - 1;
                            this.n = (65535 & b6) - 1;
                            this.l = this.f4490b.b((b5 & 65535) * 5);
                            while (true) {
                                int[] iArr = this.l;
                                if (i2 < iArr.length) {
                                    iArr[i2] = iArr[i2] >>> 24;
                                    i2 += 5;
                                } else {
                                    this.f.e();
                                    this.h = 2;
                                    return;
                                }
                            }
                        } else if (b3 == 1048835) {
                            this.k = this.f4490b.b();
                            this.j = this.f4490b.b();
                            this.h = 3;
                            this.g = true;
                            return;
                        } else if (b3 == 1048836) {
                            this.j = this.f4490b.b();
                            this.f4490b.c();
                            this.f4490b.c();
                            this.h = 4;
                            return;
                        }
                    } else if (b3 == 1048832) {
                        this.f.a(this.f4490b.b(), this.f4490b.b());
                    } else {
                        this.f4490b.c();
                        this.f4490b.c();
                        this.f.c();
                    }
                }
            }
            throw new IOException("Invalid resource ids size (" + b2 + ").");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AXmlResourceParser.java */
    /* renamed from: com.ss.android.socialbase.appdownloader.f.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static final class C0367a {

        /* renamed from: a  reason: collision with root package name */
        private int[] f4491a = new int[32];

        /* renamed from: b  reason: collision with root package name */
        private int f4492b;
        private int c;

        public final void a() {
            this.f4492b = 0;
            this.c = 0;
        }

        public final int b() {
            int i = this.f4492b;
            if (i == 0) {
                return 0;
            }
            return this.f4491a[i - 1];
        }

        public final void a(int i, int i2) {
            if (this.c == 0) {
                e();
            }
            a(2);
            int i3 = this.f4492b;
            int i4 = i3 - 1;
            int[] iArr = this.f4491a;
            int i5 = iArr[i4];
            int i6 = i5 + 1;
            iArr[(i4 - 1) - (i5 * 2)] = i6;
            iArr[i4] = i;
            iArr[i4 + 1] = i2;
            iArr[i4 + 2] = i6;
            this.f4492b = i3 + 2;
        }

        public final boolean c() {
            int i;
            int[] iArr;
            int i2;
            int i3 = this.f4492b;
            if (i3 == 0 || (i2 = (iArr = this.f4491a)[i3 - 1]) == 0) {
                return false;
            }
            int i4 = i2 - 1;
            int i5 = i - 2;
            iArr[i5] = i4;
            iArr[i5 - ((i4 * 2) + 1)] = i4;
            this.f4492b = i3 - 2;
            return true;
        }

        public final int d() {
            return this.c;
        }

        public final void e() {
            a(2);
            int i = this.f4492b;
            int[] iArr = this.f4491a;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.f4492b = i + 2;
            this.c++;
        }

        public final void f() {
            int i = this.f4492b;
            if (i != 0) {
                int i2 = i - 1;
                int i3 = this.f4491a[i2] * 2;
                if ((i2 - 1) - i3 == 0) {
                    return;
                }
                this.f4492b = i - (i3 + 2);
                this.c--;
            }
        }

        private void a(int i) {
            int[] iArr = this.f4491a;
            int length = iArr.length;
            int i2 = this.f4492b;
            int i3 = length - i2;
            if (i3 <= i) {
                int[] iArr2 = new int[(iArr.length + i3) * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i2);
                this.f4491a = iArr2;
            }
        }
    }
}
