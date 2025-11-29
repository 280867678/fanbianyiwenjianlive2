package com.bumptech.glide.p289o;

import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p381uc.crashsdk.export.LogType;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: com.bumptech.glide.o.d */
/* loaded from: classes.dex */
public class C3873d {

    /* renamed from: b */
    private ByteBuffer f14800b;

    /* renamed from: c */
    private C3872c f14801c;

    /* renamed from: a */
    private final byte[] f14799a = new byte[LogType.UNEXP];

    /* renamed from: d */
    private int f14802d = 0;

    /* renamed from: b */
    private boolean m17121b() {
        return this.f14801c.f14787b != 0;
    }

    /* renamed from: d */
    private int m17122d() {
        try {
            return this.f14800b.get() & 255;
        } catch (Exception unused) {
            this.f14801c.f14787b = 1;
            return 0;
        }
    }

    /* renamed from: e */
    private void m17123e() {
        this.f14801c.f14789d.f14775a = m17132n();
        this.f14801c.f14789d.f14776b = m17132n();
        this.f14801c.f14789d.f14777c = m17132n();
        this.f14801c.f14789d.f14778d = m17132n();
        int m17122d = m17122d();
        boolean z = false;
        boolean z2 = (m17122d & 128) != 0;
        int pow = (int) Math.pow(2.0d, (m17122d & 7) + 1);
        C3871b c3871b = this.f14801c.f14789d;
        if ((m17122d & 64) != 0) {
            z = true;
        }
        c3871b.f14779e = z;
        if (z2) {
            c3871b.f14785k = m17125g(pow);
        } else {
            c3871b.f14785k = null;
        }
        this.f14801c.f14789d.f14784j = this.f14800b.position();
        m17135r();
        if (m17121b()) {
            return;
        }
        C3872c c3872c = this.f14801c;
        c3872c.f14788c++;
        c3872c.f14790e.add(c3872c.f14789d);
    }

    /* renamed from: f */
    private void m17124f() {
        int m17122d = m17122d();
        this.f14802d = m17122d;
        if (m17122d > 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                try {
                    i2 = this.f14802d;
                    if (i >= i2) {
                        return;
                    }
                    i2 -= i;
                    this.f14800b.get(this.f14799a, i, i2);
                    i += i2;
                } catch (Exception e) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f14802d, e);
                    }
                    this.f14801c.f14787b = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    private int[] m17125g(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f14800b.get(bArr);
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
            this.f14801c.f14787b = 1;
        }
        return iArr;
    }

    /* renamed from: h */
    private void m17126h() {
        m17127i(SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    /* renamed from: i */
    private void m17127i(int i) {
        boolean z = false;
        while (!z && !m17121b() && this.f14801c.f14788c <= i) {
            int m17122d = m17122d();
            if (m17122d == 33) {
                int m17122d2 = m17122d();
                if (m17122d2 != 1) {
                    if (m17122d2 == 249) {
                        this.f14801c.f14789d = new C3871b();
                        m17128j();
                    } else if (m17122d2 != 254 && m17122d2 == 255) {
                        m17124f();
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < 11; i2++) {
                            sb.append((char) this.f14799a[i2]);
                        }
                        if (sb.toString().equals("NETSCAPE2.0")) {
                            m17131m();
                        }
                    }
                }
                m17134q();
            } else if (m17122d == 44) {
                C3872c c3872c = this.f14801c;
                if (c3872c.f14789d == null) {
                    c3872c.f14789d = new C3871b();
                }
                m17123e();
            } else if (m17122d != 59) {
                this.f14801c.f14787b = 1;
            } else {
                z = true;
            }
        }
    }

    /* renamed from: j */
    private void m17128j() {
        m17122d();
        int m17122d = m17122d();
        C3871b c3871b = this.f14801c.f14789d;
        int i = (m17122d & 28) >> 2;
        c3871b.f14781g = i;
        boolean z = true;
        if (i == 0) {
            c3871b.f14781g = 1;
        }
        if ((m17122d & 1) == 0) {
            z = false;
        }
        c3871b.f14780f = z;
        int m17132n = m17132n();
        if (m17132n < 2) {
            m17132n = 10;
        }
        C3871b c3871b2 = this.f14801c.f14789d;
        c3871b2.f14783i = m17132n * 10;
        c3871b2.f14782h = m17122d();
        m17122d();
    }

    /* renamed from: k */
    private void m17129k() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m17122d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f14801c.f14787b = 1;
            return;
        }
        m17130l();
        if (!this.f14801c.f14793h || m17121b()) {
            return;
        }
        C3872c c3872c = this.f14801c;
        c3872c.f14786a = m17125g(c3872c.f14794i);
        C3872c c3872c2 = this.f14801c;
        c3872c2.f14797l = c3872c2.f14786a[c3872c2.f14795j];
    }

    /* renamed from: l */
    private void m17130l() {
        this.f14801c.f14791f = m17132n();
        this.f14801c.f14792g = m17132n();
        int m17122d = m17122d();
        C3872c c3872c = this.f14801c;
        c3872c.f14793h = (m17122d & 128) != 0;
        c3872c.f14794i = (int) Math.pow(2.0d, (m17122d & 7) + 1);
        this.f14801c.f14795j = m17122d();
        this.f14801c.f14796k = m17122d();
    }

    /* renamed from: m */
    private void m17131m() {
        do {
            m17124f();
            byte[] bArr = this.f14799a;
            if (bArr[0] == 1) {
                this.f14801c.f14798m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f14802d <= 0) {
                return;
            }
        } while (!m17121b());
    }

    /* renamed from: n */
    private int m17132n() {
        return this.f14800b.getShort();
    }

    /* renamed from: o */
    private void m17133o() {
        this.f14800b = null;
        Arrays.fill(this.f14799a, (byte) 0);
        this.f14801c = new C3872c();
        this.f14802d = 0;
    }

    /* renamed from: q */
    private void m17134q() {
        int m17122d;
        do {
            m17122d = m17122d();
            this.f14800b.position(Math.min(this.f14800b.position() + m17122d, this.f14800b.limit()));
        } while (m17122d > 0);
    }

    /* renamed from: r */
    private void m17135r() {
        m17122d();
        m17134q();
    }

    /* renamed from: a */
    public void mo13573a() {
        this.f14800b = null;
        this.f14801c = null;
    }

    /* renamed from: c */
    public C3872c mo13574c() {
        if (this.f14800b != null) {
            if (m17121b()) {
                return this.f14801c;
            }
            m17129k();
            if (!m17121b()) {
                m17126h();
                C3872c c3872c = this.f14801c;
                if (c3872c.f14788c < 0) {
                    c3872c.f14787b = 1;
                }
            }
            return this.f14801c;
        }
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    /* renamed from: p */
    public C3873d mo13575p(ByteBuffer byteBuffer) {
        m17133o();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f14800b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f14800b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
