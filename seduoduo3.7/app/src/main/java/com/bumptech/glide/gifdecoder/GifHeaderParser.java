package com.bumptech.glide.gifdecoder;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.smtt.sdk.WebView;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public class GifHeaderParser {

    /* renamed from: b */
    public ByteBuffer f11347b;

    /* renamed from: c */
    public GifHeader f11348c;

    /* renamed from: a */
    public final byte[] f11346a = new byte[256];

    /* renamed from: d */
    public int f11349d = 0;

    /* renamed from: a */
    public GifHeaderParser m33071a(@NonNull ByteBuffer byteBuffer) {
        m33058m();
        this.f11347b = byteBuffer.asReadOnlyBuffer();
        this.f11347b.position(0);
        this.f11347b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* renamed from: b */
    public final void m33069b(int i) {
        boolean z = false;
        while (!z && !m33070b() && this.f11348c.f11335c <= i) {
            int d = m33067d();
            if (d == 33) {
                int d2 = m33067d();
                if (d2 == 1) {
                    m33057n();
                } else if (d2 == 249) {
                    this.f11348c.f11336d = new GifFrame();
                    m33063h();
                } else if (d2 == 254) {
                    m33057n();
                } else if (d2 != 255) {
                    m33057n();
                } else {
                    m33065f();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < 11; i2++) {
                        sb.append((char) this.f11346a[i2]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m33060k();
                    } else {
                        m33057n();
                    }
                }
            } else if (d == 44) {
                GifHeader gifHeader = this.f11348c;
                if (gifHeader.f11336d == null) {
                    gifHeader.f11336d = new GifFrame();
                }
                m33066e();
            } else if (d != 59) {
                this.f11348c.f11334b = 1;
            } else {
                z = true;
            }
        }
    }

    @NonNull
    /* renamed from: c */
    public GifHeader m33068c() {
        if (this.f11347b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (m33070b()) {
            return this.f11348c;
        } else {
            m33062i();
            if (!m33070b()) {
                m33064g();
                GifHeader gifHeader = this.f11348c;
                if (gifHeader.f11335c < 0) {
                    gifHeader.f11334b = 1;
                }
            }
            return this.f11348c;
        }
    }

    /* renamed from: d */
    public final int m33067d() {
        try {
            return this.f11347b.get() & 255;
        } catch (Exception unused) {
            this.f11348c.f11334b = 1;
            return 0;
        }
    }

    /* renamed from: e */
    public final void m33066e() {
        this.f11348c.f11336d.f11322a = m33059l();
        this.f11348c.f11336d.f11323b = m33059l();
        this.f11348c.f11336d.f11324c = m33059l();
        this.f11348c.f11336d.f11325d = m33059l();
        int d = m33067d();
        boolean z = false;
        boolean z2 = (d & 128) != 0;
        int pow = (int) Math.pow(2.0d, (d & 7) + 1);
        GifFrame gifFrame = this.f11348c.f11336d;
        if ((d & 64) != 0) {
            z = true;
        }
        gifFrame.f11326e = z;
        if (z2) {
            this.f11348c.f11336d.f11332k = m33072a(pow);
        } else {
            this.f11348c.f11336d.f11332k = null;
        }
        this.f11348c.f11336d.f11331j = this.f11347b.position();
        m33056o();
        if (!m33070b()) {
            GifHeader gifHeader = this.f11348c;
            gifHeader.f11335c++;
            gifHeader.f11337e.add(gifHeader.f11336d);
        }
    }

    /* renamed from: f */
    public final void m33065f() {
        this.f11349d = m33067d();
        if (this.f11349d > 0) {
            int i = 0;
            int i2 = 0;
            while (i < this.f11349d) {
                try {
                    i2 = this.f11349d - i;
                    this.f11347b.get(this.f11346a, i, i2);
                    i += i2;
                } catch (Exception e) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f11349d, e);
                    }
                    this.f11348c.f11334b = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    public final void m33064g() {
        m33069b(Integer.MAX_VALUE);
    }

    /* renamed from: h */
    public final void m33063h() {
        m33067d();
        int d = m33067d();
        GifFrame gifFrame = this.f11348c.f11336d;
        gifFrame.f11328g = (d & 28) >> 2;
        boolean z = true;
        if (gifFrame.f11328g == 0) {
            gifFrame.f11328g = 1;
        }
        GifFrame gifFrame2 = this.f11348c.f11336d;
        if ((d & 1) == 0) {
            z = false;
        }
        gifFrame2.f11327f = z;
        int l = m33059l();
        if (l < 2) {
            l = 10;
        }
        GifFrame gifFrame3 = this.f11348c.f11336d;
        gifFrame3.f11330i = l * 10;
        gifFrame3.f11329h = m33067d();
        m33067d();
    }

    /* renamed from: i */
    public final void m33062i() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m33067d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f11348c.f11334b = 1;
            return;
        }
        m33061j();
        if (this.f11348c.f11340h && !m33070b()) {
            GifHeader gifHeader = this.f11348c;
            gifHeader.f11333a = m33072a(gifHeader.f11341i);
            GifHeader gifHeader2 = this.f11348c;
            gifHeader2.f11344l = gifHeader2.f11333a[gifHeader2.f11342j];
        }
    }

    /* renamed from: j */
    public final void m33061j() {
        this.f11348c.f11338f = m33059l();
        this.f11348c.f11339g = m33059l();
        int d = m33067d();
        this.f11348c.f11340h = (d & 128) != 0;
        this.f11348c.f11341i = (int) Math.pow(2.0d, (d & 7) + 1);
        this.f11348c.f11342j = m33067d();
        this.f11348c.f11343k = m33067d();
    }

    /* renamed from: k */
    public final void m33060k() {
        do {
            m33065f();
            byte[] bArr = this.f11346a;
            if (bArr[0] == 1) {
                this.f11348c.f11345m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f11349d <= 0) {
                return;
            }
        } while (!m33070b());
    }

    /* renamed from: l */
    public final int m33059l() {
        return this.f11347b.getShort();
    }

    /* renamed from: m */
    public final void m33058m() {
        this.f11347b = null;
        Arrays.fill(this.f11346a, (byte) 0);
        this.f11348c = new GifHeader();
        this.f11349d = 0;
    }

    /* renamed from: n */
    public final void m33057n() {
        int d;
        do {
            d = m33067d();
            this.f11347b.position(Math.min(this.f11347b.position() + d, this.f11347b.limit()));
        } while (d > 0);
    }

    /* renamed from: o */
    public final void m33056o() {
        m33067d();
        m33057n();
    }

    /* renamed from: a */
    public void m33073a() {
        this.f11347b = null;
        this.f11348c = null;
    }

    @Nullable
    /* renamed from: a */
    public final int[] m33072a(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f11347b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = bArr[i3] & 255;
                int i6 = i4 + 1;
                i3 = i6 + 1;
                i2++;
                iArr[i2] = (i5 << 16) | WebView.NIGHT_MODE_COLOR | ((bArr[i4] & 255) << 8) | (bArr[i6] & 255);
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f11348c.f11334b = 1;
        }
        return iArr;
    }

    /* renamed from: b */
    public final boolean m33070b() {
        return this.f11348c.f11334b != 0;
    }
}
