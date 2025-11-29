package com.bumptech.glide.p288o;

import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p380uc.crashsdk.export.LogType;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: com.bumptech.glide.o.d */
/* loaded from: classes.dex */
public class C3891d {

    /* renamed from: b */
    private ByteBuffer f14806b;

    /* renamed from: c */
    private C3890c f14807c;

    /* renamed from: a */
    private final byte[] f14805a = new byte[LogType.UNEXP];

    /* renamed from: d */
    private int f14808d = 0;

    /* renamed from: b */
    private boolean m13190b() {
        return this.f14807c.f14793b != 0;
    }

    /* renamed from: d */
    private int m13188d() {
        try {
            return this.f14806b.get() & 255;
        } catch (Exception unused) {
            this.f14807c.f14793b = 1;
            return 0;
        }
    }

    /* renamed from: e */
    private void m13187e() {
        this.f14807c.f14795d.f14781a = m13178n();
        this.f14807c.f14795d.f14782b = m13178n();
        this.f14807c.f14795d.f14783c = m13178n();
        this.f14807c.f14795d.f14784d = m13178n();
        int m13188d = m13188d();
        boolean z = false;
        boolean z2 = (m13188d & 128) != 0;
        int pow = (int) Math.pow(2.0d, (m13188d & 7) + 1);
        C3889b c3889b = this.f14807c.f14795d;
        if ((m13188d & 64) != 0) {
            z = true;
        }
        c3889b.f14785e = z;
        if (z2) {
            c3889b.f14791k = m13185g(pow);
        } else {
            c3889b.f14791k = null;
        }
        this.f14807c.f14795d.f14790j = this.f14806b.position();
        m13174r();
        if (m13190b()) {
            return;
        }
        C3890c c3890c = this.f14807c;
        c3890c.f14794c++;
        c3890c.f14796e.add(c3890c.f14795d);
    }

    /* renamed from: f */
    private void m13186f() {
        int m13188d = m13188d();
        this.f14808d = m13188d;
        if (m13188d > 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                try {
                    i2 = this.f14808d;
                    if (i >= i2) {
                        return;
                    }
                    i2 -= i;
                    this.f14806b.get(this.f14805a, i, i2);
                    i += i2;
                } catch (Exception e) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f14808d, e);
                    }
                    this.f14807c.f14793b = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    private int[] m13185g(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f14806b.get(bArr);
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
            this.f14807c.f14793b = 1;
        }
        return iArr;
    }

    /* renamed from: h */
    private void m13184h() {
        m13183i(SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    /* renamed from: i */
    private void m13183i(int i) {
        boolean z = false;
        while (!z && !m13190b() && this.f14807c.f14794c <= i) {
            int m13188d = m13188d();
            if (m13188d == 33) {
                int m13188d2 = m13188d();
                if (m13188d2 != 1) {
                    if (m13188d2 == 249) {
                        this.f14807c.f14795d = new C3889b();
                        m13182j();
                    } else if (m13188d2 != 254 && m13188d2 == 255) {
                        m13186f();
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < 11; i2++) {
                            sb.append((char) this.f14805a[i2]);
                        }
                        if (sb.toString().equals("NETSCAPE2.0")) {
                            m13179m();
                        }
                    }
                }
                m13175q();
            } else if (m13188d == 44) {
                C3890c c3890c = this.f14807c;
                if (c3890c.f14795d == null) {
                    c3890c.f14795d = new C3889b();
                }
                m13187e();
            } else if (m13188d != 59) {
                this.f14807c.f14793b = 1;
            } else {
                z = true;
            }
        }
    }

    /* renamed from: j */
    private void m13182j() {
        m13188d();
        int m13188d = m13188d();
        C3889b c3889b = this.f14807c.f14795d;
        int i = (m13188d & 28) >> 2;
        c3889b.f14787g = i;
        boolean z = true;
        if (i == 0) {
            c3889b.f14787g = 1;
        }
        if ((m13188d & 1) == 0) {
            z = false;
        }
        c3889b.f14786f = z;
        int m13178n = m13178n();
        if (m13178n < 2) {
            m13178n = 10;
        }
        C3889b c3889b2 = this.f14807c.f14795d;
        c3889b2.f14789i = m13178n * 10;
        c3889b2.f14788h = m13188d();
        m13188d();
    }

    /* renamed from: k */
    private void m13181k() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m13188d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f14807c.f14793b = 1;
            return;
        }
        m13180l();
        if (!this.f14807c.f14799h || m13190b()) {
            return;
        }
        C3890c c3890c = this.f14807c;
        c3890c.f14792a = m13185g(c3890c.f14800i);
        C3890c c3890c2 = this.f14807c;
        c3890c2.f14803l = c3890c2.f14792a[c3890c2.f14801j];
    }

    /* renamed from: l */
    private void m13180l() {
        this.f14807c.f14797f = m13178n();
        this.f14807c.f14798g = m13178n();
        int m13188d = m13188d();
        C3890c c3890c = this.f14807c;
        c3890c.f14799h = (m13188d & 128) != 0;
        c3890c.f14800i = (int) Math.pow(2.0d, (m13188d & 7) + 1);
        this.f14807c.f14801j = m13188d();
        this.f14807c.f14802k = m13188d();
    }

    /* renamed from: m */
    private void m13179m() {
        do {
            m13186f();
            byte[] bArr = this.f14805a;
            if (bArr[0] == 1) {
                this.f14807c.f14804m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f14808d <= 0) {
                return;
            }
        } while (!m13190b());
    }

    /* renamed from: n */
    private int m13178n() {
        return this.f14806b.getShort();
    }

    /* renamed from: o */
    private void m13177o() {
        this.f14806b = null;
        Arrays.fill(this.f14805a, (byte) 0);
        this.f14807c = new C3890c();
        this.f14808d = 0;
    }

    /* renamed from: q */
    private void m13175q() {
        int m13188d;
        do {
            m13188d = m13188d();
            this.f14806b.position(Math.min(this.f14806b.position() + m13188d, this.f14806b.limit()));
        } while (m13188d > 0);
    }

    /* renamed from: r */
    private void m13174r() {
        m13188d();
        m13175q();
    }

    /* renamed from: a */
    public void m13191a() {
        this.f14806b = null;
        this.f14807c = null;
    }

    /* renamed from: c */
    public C3890c m13189c() {
        if (this.f14806b != null) {
            if (m13190b()) {
                return this.f14807c;
            }
            m13181k();
            if (!m13190b()) {
                m13184h();
                C3890c c3890c = this.f14807c;
                if (c3890c.f14794c < 0) {
                    c3890c.f14793b = 1;
                }
            }
            return this.f14807c;
        }
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    /* renamed from: p */
    public C3891d m13176p(ByteBuffer byteBuffer) {
        m13177o();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f14806b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f14806b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
