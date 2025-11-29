package d.l.c;

import com.heytap.mcssdk.n.d;
import e.a.a.c.b;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public final class c1 {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f10108a;

    /* renamed from: b  reason: collision with root package name */
    private final int f10109b;

    /* renamed from: c  reason: collision with root package name */
    private int f10110c;

    /* renamed from: d  reason: collision with root package name */
    private final OutputStream f10111d;

    /* loaded from: classes.dex */
    public static class a extends IOException {
        a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private c1(OutputStream outputStream, byte[] bArr) {
        this.f10111d = outputStream;
        this.f10108a = bArr;
        this.f10110c = 0;
        this.f10109b = bArr.length;
    }

    private c1(byte[] bArr, int i2, int i3) {
        this.f10111d = null;
        this.f10108a = bArr;
        this.f10110c = i2;
        this.f10109b = i2 + i3;
    }

    public static int a(int i2) {
        if (i2 >= 0) {
            return d(i2);
        }
        return 10;
    }

    public static int a(int i2, int i3) {
        return c(i2) + a(i3);
    }

    public static int a(int i2, long j2) {
        return c(i2) + a(j2);
    }

    public static int a(int i2, d.l.c.a aVar) {
        return c(i2) + a(aVar);
    }

    public static int a(int i2, e3 e3Var) {
        return c(i2) + a(e3Var);
    }

    public static int a(int i2, String str) {
        return c(i2) + a(str);
    }

    public static int a(int i2, boolean z) {
        return c(i2) + a(z);
    }

    public static int a(long j2) {
        return c(j2);
    }

    public static int a(d.l.c.a aVar) {
        return d(aVar.a()) + aVar.a();
    }

    public static int a(e3 e3Var) {
        int b2 = e3Var.mo5800b();
        return d(b2) + b2;
    }

    public static int a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return d(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    public static int a(boolean z) {
        return 1;
    }

    public static c1 a(OutputStream outputStream) {
        return a(outputStream, (int) d.MESSAGE_BASE);
    }

    public static c1 a(OutputStream outputStream, int i2) {
        return new c1(outputStream, new byte[i2]);
    }

    public static c1 a(byte[] bArr, int i2, int i3) {
        return new c1(bArr, i2, i3);
    }

    public static int b(int i2) {
        return d(i2);
    }

    public static int b(int i2, int i3) {
        return c(i2) + b(i3);
    }

    public static int b(int i2, long j2) {
        return c(i2) + b(j2);
    }

    public static int b(long j2) {
        return c(j2);
    }

    public static int c(int i2) {
        return d(f4.a(i2, 0));
    }

    public static int c(long j2) {
        if (((-128) & j2) == 0) {
            return 1;
        }
        if (((-16384) & j2) == 0) {
            return 2;
        }
        if (((-2097152) & j2) == 0) {
            return 3;
        }
        if (((-268435456) & j2) == 0) {
            return 4;
        }
        if (((-34359738368L) & j2) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j2) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j2) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j2) == 0) {
            return 8;
        }
        return (j2 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    private void c() {
        OutputStream outputStream = this.f10111d;
        if (outputStream != null) {
            outputStream.write(this.f10108a, 0, this.f10110c);
            this.f10110c = 0;
            return;
        }
        throw new a();
    }

    public static int d(int i2) {
        if ((i2 & (-128)) == 0) {
            return 1;
        }
        if ((i2 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i2) == 0) {
            return 3;
        }
        return (i2 & (-268435456)) == 0 ? 4 : 5;
    }

    public int a() {
        if (this.f10111d == null) {
            return this.f10109b - this.f10110c;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5655a() {
        if (this.f10111d != null) {
            c();
        }
    }

    public void a(byte b2) {
        if (this.f10110c == this.f10109b) {
            c();
        }
        byte[] bArr = this.f10108a;
        int i2 = this.f10110c;
        this.f10110c = i2 + 1;
        bArr[i2] = b2;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5656a(int i2) {
        if (i2 >= 0) {
            m5675d(i2);
        } else {
            m5674c(i2);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5657a(int i2, int i3) {
        c(i2, 0);
        m5656a(i3);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5658a(int i2, long j2) {
        c(i2, 0);
        m5663a(j2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5659a(int i2, d.l.c.a aVar) {
        c(i2, 2);
        m5664a(aVar);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5660a(int i2, e3 e3Var) {
        c(i2, 2);
        m5665a(e3Var);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5661a(int i2, String str) {
        c(i2, 2);
        m5666a(str);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5662a(int i2, boolean z) {
        c(i2, 0);
        m5667a(z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5663a(long j2) {
        m5674c(j2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5664a(d.l.c.a aVar) {
        byte[] a2 = aVar.m5608a();
        m5675d(a2.length);
        a(a2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5665a(e3 e3Var) {
        m5675d(e3Var.mo5798a());
        e3Var.a(this);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5666a(String str) {
        byte[] bytes = str.getBytes("UTF-8");
        m5675d(bytes.length);
        a(bytes);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5667a(boolean z) {
        m5673c(z ? 1 : 0);
    }

    public void a(byte[] bArr) {
        m5668a(bArr, 0, bArr.length);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5668a(byte[] bArr, int i2, int i3) {
        int i4 = this.f10109b;
        int i5 = this.f10110c;
        if (i4 - i5 >= i3) {
            System.arraycopy(bArr, i2, this.f10108a, i5, i3);
            this.f10110c += i3;
            return;
        }
        int i6 = i4 - i5;
        System.arraycopy(bArr, i2, this.f10108a, i5, i6);
        int i7 = i2 + i6;
        int i8 = i3 - i6;
        this.f10110c = this.f10109b;
        c();
        if (i8 <= this.f10109b) {
            System.arraycopy(bArr, i7, this.f10108a, 0, i8);
            this.f10110c = i8;
            return;
        }
        this.f10111d.write(bArr, i7, i8);
    }

    public void b() {
        if (a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m5669b(int i2) {
        m5675d(i2);
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m5670b(int i2, int i3) {
        c(i2, 0);
        m5669b(i3);
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m5671b(int i2, long j2) {
        c(i2, 0);
        m5672b(j2);
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m5672b(long j2) {
        m5674c(j2);
    }

    /* renamed from: c  reason: collision with other method in class */
    public void m5673c(int i2) {
        a((byte) i2);
    }

    public void c(int i2, int i3) {
        m5675d(f4.a(i2, i3));
    }

    /* renamed from: c  reason: collision with other method in class */
    public void m5674c(long j2) {
        while (((-128) & j2) != 0) {
            m5673c((((int) j2) & 127) | b.FILTER_TYPE_DUPLICATE_MERGE);
            j2 >>>= 7;
        }
        m5673c((int) j2);
    }

    /* renamed from: d  reason: collision with other method in class */
    public void m5675d(int i2) {
        while ((i2 & (-128)) != 0) {
            m5673c((i2 & 127) | b.FILTER_TYPE_DUPLICATE_MERGE);
            i2 >>>= 7;
        }
        m5673c(i2);
    }
}
