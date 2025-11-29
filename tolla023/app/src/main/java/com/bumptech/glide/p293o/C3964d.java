package com.bumptech.glide.p293o;

import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p385uc.crashsdk.export.LogType;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: com.bumptech.glide.o.d */
/* loaded from: classes.dex */
public class C3964d {

    /* renamed from: b */
    private ByteBuffer f14979b;

    /* renamed from: c */
    private C3963c f14980c;

    /* renamed from: a */
    private final byte[] f14978a = new byte[LogType.UNEXP];

    /* renamed from: d */
    private int f14981d = 0;

    /* renamed from: b */
    private boolean m14101b() {
        return this.f14980c.f14966b != 0;
    }

    /* renamed from: d */
    private int m14099d() {
        try {
            return this.f14979b.get() & 255;
        } catch (Exception unused) {
            this.f14980c.f14966b = 1;
            return 0;
        }
    }

    /* renamed from: e */
    private void m14098e() {
        this.f14980c.f14968d.f14954a = m14089n();
        this.f14980c.f14968d.f14955b = m14089n();
        this.f14980c.f14968d.f14956c = m14089n();
        this.f14980c.f14968d.f14957d = m14089n();
        int m14099d = m14099d();
        boolean z = false;
        boolean z2 = (m14099d & 128) != 0;
        int pow = (int) Math.pow(2.0d, (m14099d & 7) + 1);
        C3962b c3962b = this.f14980c.f14968d;
        if ((m14099d & 64) != 0) {
            z = true;
        }
        c3962b.f14958e = z;
        if (z2) {
            c3962b.f14964k = m14096g(pow);
        } else {
            c3962b.f14964k = null;
        }
        this.f14980c.f14968d.f14963j = this.f14979b.position();
        m14085r();
        if (m14101b()) {
            return;
        }
        C3963c c3963c = this.f14980c;
        c3963c.f14967c++;
        c3963c.f14969e.add(c3963c.f14968d);
    }

    /* renamed from: f */
    private void m14097f() {
        int m14099d = m14099d();
        this.f14981d = m14099d;
        if (m14099d > 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                try {
                    i2 = this.f14981d;
                    if (i >= i2) {
                        return;
                    }
                    i2 -= i;
                    this.f14979b.get(this.f14978a, i, i2);
                    i += i2;
                } catch (Exception e) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f14981d, e);
                    }
                    this.f14980c.f14966b = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    private int[] m14096g(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f14979b.get(bArr);
            iArr = new int[LogType.UNEXP];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                int i7 = i2 + 1;
                iArr[i2] = ((bArr[i3] & 255) << 16) | (-16777216) | ((bArr[i4] & 255) << 8) | (bArr[i5] & 255);
                i3 = i6;
                i2 = i7;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f14980c.f14966b = 1;
        }
        return iArr;
    }

    /* renamed from: h */
    private void m14095h() {
        m14094i(SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    /* renamed from: i */
    private void m14094i(int i) {
        boolean z = false;
        while (!z && !m14101b() && this.f14980c.f14967c <= i) {
            int m14099d = m14099d();
            if (m14099d == 33) {
                int m14099d2 = m14099d();
                if (m14099d2 != 1) {
                    if (m14099d2 == 249) {
                        this.f14980c.f14968d = new C3962b();
                        m14093j();
                    } else if (m14099d2 != 254 && m14099d2 == 255) {
                        m14097f();
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < 11; i2++) {
                            sb.append((char) this.f14978a[i2]);
                        }
                        if (sb.toString().equals("NETSCAPE2.0")) {
                            m14090m();
                        }
                    }
                }
                m14086q();
            } else if (m14099d == 44) {
                C3963c c3963c = this.f14980c;
                if (c3963c.f14968d == null) {
                    c3963c.f14968d = new C3962b();
                }
                m14098e();
            } else if (m14099d != 59) {
                this.f14980c.f14966b = 1;
            } else {
                z = true;
            }
        }
    }

    /* renamed from: j */
    private void m14093j() {
        m14099d();
        int m14099d = m14099d();
        C3962b c3962b = this.f14980c.f14968d;
        int i = (m14099d & 28) >> 2;
        c3962b.f14960g = i;
        boolean z = true;
        if (i == 0) {
            c3962b.f14960g = 1;
        }
        if ((m14099d & 1) == 0) {
            z = false;
        }
        c3962b.f14959f = z;
        int m14089n = m14089n();
        if (m14089n < 2) {
            m14089n = 10;
        }
        C3962b c3962b2 = this.f14980c.f14968d;
        c3962b2.f14962i = m14089n * 10;
        c3962b2.f14961h = m14099d();
        m14099d();
    }

    /* renamed from: k */
    private void m14092k() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m14099d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f14980c.f14966b = 1;
            return;
        }
        m14091l();
        if (!this.f14980c.f14972h || m14101b()) {
            return;
        }
        C3963c c3963c = this.f14980c;
        c3963c.f14965a = m14096g(c3963c.f14973i);
        C3963c c3963c2 = this.f14980c;
        c3963c2.f14976l = c3963c2.f14965a[c3963c2.f14974j];
    }

    /* renamed from: l */
    private void m14091l() {
        this.f14980c.f14970f = m14089n();
        this.f14980c.f14971g = m14089n();
        int m14099d = m14099d();
        C3963c c3963c = this.f14980c;
        c3963c.f14972h = (m14099d & 128) != 0;
        c3963c.f14973i = (int) Math.pow(2.0d, (m14099d & 7) + 1);
        this.f14980c.f14974j = m14099d();
        this.f14980c.f14975k = m14099d();
    }

    /* renamed from: m */
    private void m14090m() {
        do {
            m14097f();
            byte[] bArr = this.f14978a;
            if (bArr[0] == 1) {
                this.f14980c.f14977m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f14981d <= 0) {
                return;
            }
        } while (!m14101b());
    }

    /* renamed from: n */
    private int m14089n() {
        return this.f14979b.getShort();
    }

    /* renamed from: o */
    private void m14088o() {
        this.f14979b = null;
        Arrays.fill(this.f14978a, (byte) 0);
        this.f14980c = new C3963c();
        this.f14981d = 0;
    }

    /* renamed from: q */
    private void m14086q() {
        int m14099d;
        do {
            m14099d = m14099d();
            this.f14979b.position(Math.min(this.f14979b.position() + m14099d, this.f14979b.limit()));
        } while (m14099d > 0);
    }

    /* renamed from: r */
    private void m14085r() {
        m14099d();
        m14086q();
    }

    /* renamed from: a */
    public void m14102a() {
        this.f14979b = null;
        this.f14980c = null;
    }

    /* renamed from: c */
    public C3963c m14100c() {
        if (this.f14979b != null) {
            if (m14101b()) {
                return this.f14980c;
            }
            m14092k();
            if (!m14101b()) {
                m14095h();
                C3963c c3963c = this.f14980c;
                if (c3963c.f14967c < 0) {
                    c3963c.f14966b = 1;
                }
            }
            return this.f14980c;
        }
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    /* renamed from: p */
    public C3964d m14087p(ByteBuffer byteBuffer) {
        m14088o();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f14979b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f14979b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
