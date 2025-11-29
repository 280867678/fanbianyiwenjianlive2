package d.b.a.p;

import a.b.a.g0;
import a.b.a.h0;
import android.util.Log;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import e.a.a.c.b;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: GifHeaderParser.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: e  reason: collision with root package name */
    private static final String f6382e = "GifHeaderParser";

    /* renamed from: f  reason: collision with root package name */
    private static final int f6383f = 255;

    /* renamed from: g  reason: collision with root package name */
    private static final int f6384g = 44;

    /* renamed from: h  reason: collision with root package name */
    private static final int f6385h = 33;

    /* renamed from: i  reason: collision with root package name */
    private static final int f6386i = 59;

    /* renamed from: j  reason: collision with root package name */
    private static final int f6387j = 249;

    /* renamed from: k  reason: collision with root package name */
    private static final int f6388k = 255;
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
    private ByteBuffer f6390b;

    /* renamed from: c  reason: collision with root package name */
    private c f6391c;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f6389a = new byte[256];

    /* renamed from: d  reason: collision with root package name */
    private int f6392d = 0;

    private boolean d() {
        return this.f6391c.f6372b != 0;
    }

    private int e() {
        try {
            return this.f6390b.get() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
        } catch (Exception unused) {
            this.f6391c.f6372b = 1;
            return 0;
        }
    }

    private void f() {
        this.f6391c.f6374d.f6360a = m();
        this.f6391c.f6374d.f6361b = m();
        this.f6391c.f6374d.f6362c = m();
        this.f6391c.f6374d.f6363d = m();
        int e2 = e();
        boolean z = false;
        boolean z2 = (e2 & b.FILTER_TYPE_DUPLICATE_MERGE) != 0;
        int pow = (int) Math.pow(2.0d, (e2 & 7) + 1);
        b bVar = this.f6391c.f6374d;
        if ((e2 & 64) != 0) {
            z = true;
        }
        bVar.f6364e = z;
        if (z2) {
            this.f6391c.f6374d.f6370k = a(pow);
        } else {
            this.f6391c.f6374d.f6370k = null;
        }
        this.f6391c.f6374d.f6369j = this.f6390b.position();
        p();
        if (!d()) {
            c cVar = this.f6391c;
            cVar.f6373c++;
            cVar.f6375e.add(cVar.f6374d);
        }
    }

    private void g() {
        this.f6392d = e();
        if (this.f6392d > 0) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < this.f6392d) {
                try {
                    i3 = this.f6392d - i2;
                    this.f6390b.get(this.f6389a, i2, i3);
                    i2 += i3;
                } catch (Exception e2) {
                    if (Log.isLoggable(f6382e, 3)) {
                        Log.d(f6382e, "Error Reading Block n: " + i2 + " count: " + i3 + " blockSize: " + this.f6392d, e2);
                    }
                    this.f6391c.f6372b = 1;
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
        b bVar = this.f6391c.f6374d;
        bVar.f6366g = (e2 & 28) >> 2;
        boolean z = true;
        if (bVar.f6366g == 0) {
            bVar.f6366g = 1;
        }
        b bVar2 = this.f6391c.f6374d;
        if ((e2 & 1) == 0) {
            z = false;
        }
        bVar2.f6365f = z;
        int m2 = m();
        if (m2 < 2) {
            m2 = 10;
        }
        b bVar3 = this.f6391c.f6374d;
        bVar3.f6368i = m2 * 10;
        bVar3.f6367h = e();
        e();
    }

    private void j() {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 6; i2++) {
            sb.append((char) e());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f6391c.f6372b = 1;
            return;
        }
        k();
        if (this.f6391c.f6378h && !d()) {
            c cVar = this.f6391c;
            cVar.f6371a = a(cVar.f6379i);
            c cVar2 = this.f6391c;
            cVar2.l = cVar2.f6371a[cVar2.f6380j];
        }
    }

    private void k() {
        this.f6391c.f6376f = m();
        this.f6391c.f6377g = m();
        int e2 = e();
        this.f6391c.f6378h = (e2 & b.FILTER_TYPE_DUPLICATE_MERGE) != 0;
        this.f6391c.f6379i = (int) Math.pow(2.0d, (e2 & 7) + 1);
        this.f6391c.f6380j = e();
        this.f6391c.f6381k = e();
    }

    private void l() {
        do {
            g();
            byte[] bArr = this.f6389a;
            if (bArr[0] == 1) {
                this.f6391c.m = ((bArr[2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8) | (bArr[1] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            }
            if (this.f6392d <= 0) {
                return;
            }
        } while (!d());
    }

    private int m() {
        return this.f6390b.getShort();
    }

    private void n() {
        this.f6390b = null;
        Arrays.fill(this.f6389a, (byte) 0);
        this.f6391c = new c();
        this.f6392d = 0;
    }

    private void o() {
        int e2;
        do {
            e2 = e();
            this.f6390b.position(Math.min(this.f6390b.position() + e2, this.f6390b.limit()));
        } while (e2 > 0);
    }

    private void p() {
        e();
        o();
    }

    public d a(@g0 ByteBuffer byteBuffer) {
        n();
        this.f6390b = byteBuffer.asReadOnlyBuffer();
        this.f6390b.position(0);
        this.f6390b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public boolean b() {
        j();
        if (!d()) {
            b(2);
        }
        return this.f6391c.f6373c > 1;
    }

    @g0
    public c c() {
        if (this.f6390b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (d()) {
            return this.f6391c;
        } else {
            j();
            if (!d()) {
                h();
                c cVar = this.f6391c;
                if (cVar.f6373c < 0) {
                    cVar.f6372b = 1;
                }
            }
            return this.f6391c;
        }
    }

    private void b(int i2) {
        boolean z = false;
        while (!z && !d() && this.f6391c.f6373c <= i2) {
            int e2 = e();
            if (e2 == 33) {
                int e3 = e();
                if (e3 == 1) {
                    o();
                } else if (e3 == f6387j) {
                    this.f6391c.f6374d = new b();
                    i();
                } else if (e3 == l) {
                    o();
                } else if (e3 != 255) {
                    o();
                } else {
                    g();
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < 11; i3++) {
                        sb.append((char) this.f6389a[i3]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        l();
                    } else {
                        o();
                    }
                }
            } else if (e2 == 44) {
                c cVar = this.f6391c;
                if (cVar.f6374d == null) {
                    cVar.f6374d = new b();
                }
                f();
            } else if (e2 != 59) {
                this.f6391c.f6372b = 1;
            } else {
                z = true;
            }
        }
    }

    public d a(@h0 byte[] bArr) {
        if (bArr != null) {
            a(ByteBuffer.wrap(bArr));
        } else {
            this.f6390b = null;
            this.f6391c.f6372b = 2;
        }
        return this;
    }

    public void a() {
        this.f6390b = null;
        this.f6391c = null;
    }

    @h0
    private int[] a(int i2) {
        byte[] bArr = new byte[i2 * 3];
        int[] iArr = null;
        try {
            this.f6390b.get(bArr);
            iArr = new int[256];
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                i4 = i6 + 1;
                i3++;
                iArr[i3] = ((bArr[i4] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 16) | (-16777216) | ((bArr[i5] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8) | (bArr[i6] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            }
        } catch (BufferUnderflowException e2) {
            if (Log.isLoggable(f6382e, 3)) {
                Log.d(f6382e, "Format Error Reading Color Table", e2);
            }
            this.f6391c.f6372b = 1;
        }
        return iArr;
    }
}
