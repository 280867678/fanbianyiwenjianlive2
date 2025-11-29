package com.bumptech.glide.gifdecoder;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: GifHeaderParser.java */
/* loaded from: classes.dex */
public class c {
    private static final String e = "GifHeaderParser";
    private static final int f = 255;
    private static final int g = 44;
    private static final int h = 33;
    private static final int i = 59;
    private static final int j = 249;
    private static final int k = 255;
    private static final int l = 254;
    private static final int m = 1;
    private static final int n = 28;
    private static final int o = 2;
    private static final int p = 1;
    private static final int q = 128;
    private static final int r = 64;
    private static final int s = 7;
    private static final int t = 128;
    private static final int u = 7;
    static final int v = 2;
    static final int w = 10;
    private static final int x = 256;

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer f3691b;

    /* renamed from: c  reason: collision with root package name */
    private b f3692c;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f3690a = new byte[256];

    /* renamed from: d  reason: collision with root package name */
    private int f3693d = 0;

    private boolean d() {
        return this.f3692c.f3687b != 0;
    }

    private int e() {
        try {
            return this.f3691b.get() & 255;
        } catch (Exception unused) {
            this.f3692c.f3687b = 1;
            return 0;
        }
    }

    private void f() {
        this.f3692c.f3689d.f3682a = m();
        this.f3692c.f3689d.f3683b = m();
        this.f3692c.f3689d.f3684c = m();
        this.f3692c.f3689d.f3685d = m();
        int e2 = e();
        boolean z = false;
        boolean z2 = (e2 & 128) != 0;
        int pow = (int) Math.pow(2.0d, (e2 & 7) + 1);
        a aVar = this.f3692c.f3689d;
        if ((e2 & 64) != 0) {
            z = true;
        }
        aVar.e = z;
        if (z2) {
            this.f3692c.f3689d.k = a(pow);
        } else {
            this.f3692c.f3689d.k = null;
        }
        this.f3692c.f3689d.j = this.f3691b.position();
        p();
        if (!d()) {
            b bVar = this.f3692c;
            bVar.f3688c++;
            bVar.e.add(bVar.f3689d);
        }
    }

    private void g() {
        this.f3693d = e();
        if (this.f3693d > 0) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < this.f3693d) {
                try {
                    i3 = this.f3693d - i2;
                    this.f3691b.get(this.f3690a, i2, i3);
                    i2 += i3;
                } catch (Exception e2) {
                    if (Log.isLoggable(e, 3)) {
                        Log.d(e, "Error Reading Block n: " + i2 + " count: " + i3 + " blockSize: " + this.f3693d, e2);
                    }
                    this.f3692c.f3687b = 1;
                    return;
                }
            }
        }
    }

    private void h() {
        b(Integer.MAX_VALUE);
    }

    private void i() {
        e();
        int e2 = e();
        a aVar = this.f3692c.f3689d;
        aVar.g = (e2 & 28) >> 2;
        boolean z = true;
        if (aVar.g == 0) {
            aVar.g = 1;
        }
        a aVar2 = this.f3692c.f3689d;
        if ((e2 & 1) == 0) {
            z = false;
        }
        aVar2.f = z;
        int m2 = m();
        if (m2 < 2) {
            m2 = 10;
        }
        a aVar3 = this.f3692c.f3689d;
        aVar3.i = m2 * 10;
        aVar3.h = e();
        e();
    }

    private void j() {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 6; i2++) {
            sb.append((char) e());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f3692c.f3687b = 1;
            return;
        }
        k();
        if (this.f3692c.h && !d()) {
            b bVar = this.f3692c;
            bVar.f3686a = a(bVar.i);
            b bVar2 = this.f3692c;
            bVar2.l = bVar2.f3686a[bVar2.j];
        }
    }

    private void k() {
        this.f3692c.f = m();
        this.f3692c.g = m();
        int e2 = e();
        this.f3692c.h = (e2 & 128) != 0;
        this.f3692c.i = (int) Math.pow(2.0d, (e2 & 7) + 1);
        this.f3692c.j = e();
        this.f3692c.k = e();
    }

    private void l() {
        do {
            g();
            byte[] bArr = this.f3690a;
            if (bArr[0] == 1) {
                this.f3692c.m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f3693d <= 0) {
                return;
            }
        } while (!d());
    }

    private int m() {
        return this.f3691b.getShort();
    }

    private void n() {
        this.f3691b = null;
        Arrays.fill(this.f3690a, (byte) 0);
        this.f3692c = new b();
        this.f3693d = 0;
    }

    private void o() {
        int e2;
        do {
            e2 = e();
            this.f3691b.position(Math.min(this.f3691b.position() + e2, this.f3691b.limit()));
        } while (e2 > 0);
    }

    private void p() {
        e();
        o();
    }

    public c a(@NonNull ByteBuffer byteBuffer) {
        n();
        this.f3691b = byteBuffer.asReadOnlyBuffer();
        this.f3691b.position(0);
        this.f3691b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public boolean b() {
        j();
        if (!d()) {
            b(2);
        }
        return this.f3692c.f3688c > 1;
    }

    @NonNull
    public b c() {
        if (this.f3691b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (d()) {
            return this.f3692c;
        } else {
            j();
            if (!d()) {
                h();
                b bVar = this.f3692c;
                if (bVar.f3688c < 0) {
                    bVar.f3687b = 1;
                }
            }
            return this.f3692c;
        }
    }

    private void b(int i2) {
        boolean z = false;
        while (!z && !d() && this.f3692c.f3688c <= i2) {
            int e2 = e();
            if (e2 == 33) {
                int e3 = e();
                if (e3 == 1) {
                    o();
                } else if (e3 == j) {
                    this.f3692c.f3689d = new a();
                    i();
                } else if (e3 == l) {
                    o();
                } else if (e3 != 255) {
                    o();
                } else {
                    g();
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < 11; i3++) {
                        sb.append((char) this.f3690a[i3]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        l();
                    } else {
                        o();
                    }
                }
            } else if (e2 == 44) {
                b bVar = this.f3692c;
                if (bVar.f3689d == null) {
                    bVar.f3689d = new a();
                }
                f();
            } else if (e2 != 59) {
                this.f3692c.f3687b = 1;
            } else {
                z = true;
            }
        }
    }

    public c a(@Nullable byte[] bArr) {
        if (bArr != null) {
            a(ByteBuffer.wrap(bArr));
        } else {
            this.f3691b = null;
            this.f3692c.f3687b = 2;
        }
        return this;
    }

    public void a() {
        this.f3691b = null;
        this.f3692c = null;
    }

    @Nullable
    private int[] a(int i2) {
        byte[] bArr = new byte[i2 * 3];
        int[] iArr = null;
        try {
            this.f3691b.get(bArr);
            iArr = new int[256];
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + 1;
                int i6 = bArr[i4] & 255;
                int i7 = i5 + 1;
                i4 = i7 + 1;
                i3++;
                iArr[i3] = (i6 << 16) | ViewCompat.t | ((bArr[i5] & 255) << 8) | (bArr[i7] & 255);
            }
        } catch (BufferUnderflowException e2) {
            if (Log.isLoggable(e, 3)) {
                Log.d(e, "Format Error Reading Color Table", e2);
            }
            this.f3692c.f3687b = 1;
        }
        return iArr;
    }
}
