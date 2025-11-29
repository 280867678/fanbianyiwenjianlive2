package com.bumptech.glide.gifdecoder;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: com.bumptech.glide.gifdecoder.c */
/* loaded from: classes.dex */
public class GifHeaderParser {

    /* renamed from: a */
    static final int f11359a = 2;

    /* renamed from: b */
    static final int f11360b = 10;

    /* renamed from: c */
    private static final String f11361c = "GifHeaderParser";

    /* renamed from: d */
    private static final int f11362d = 255;

    /* renamed from: e */
    private static final int f11363e = 44;

    /* renamed from: f */
    private static final int f11364f = 33;

    /* renamed from: g */
    private static final int f11365g = 59;

    /* renamed from: h */
    private static final int f11366h = 249;

    /* renamed from: i */
    private static final int f11367i = 255;

    /* renamed from: j */
    private static final int f11368j = 254;

    /* renamed from: k */
    private static final int f11369k = 1;

    /* renamed from: l */
    private static final int f11370l = 28;

    /* renamed from: m */
    private static final int f11371m = 2;

    /* renamed from: n */
    private static final int f11372n = 1;

    /* renamed from: o */
    private static final int f11373o = 128;

    /* renamed from: p */
    private static final int f11374p = 64;

    /* renamed from: q */
    private static final int f11375q = 7;

    /* renamed from: r */
    private static final int f11376r = 128;

    /* renamed from: s */
    private static final int f11377s = 7;

    /* renamed from: t */
    private static final int f11378t = 256;

    /* renamed from: v */
    private ByteBuffer f11380v;

    /* renamed from: w */
    private GifHeader f11381w;

    /* renamed from: u */
    private final byte[] f11379u = new byte[256];

    /* renamed from: x */
    private int f11382x = 0;

    /* renamed from: a */
    public GifHeaderParser m25416a(@NonNull ByteBuffer byteBuffer) {
        m25411d();
        this.f11380v = byteBuffer.asReadOnlyBuffer();
        this.f11380v.position(0);
        this.f11380v.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* renamed from: a */
    public GifHeaderParser m25415a(@Nullable byte[] bArr) {
        if (bArr != null) {
            m25416a(ByteBuffer.wrap(bArr));
        } else {
            this.f11380v = null;
            this.f11381w.f11347d = 2;
        }
        return this;
    }

    /* renamed from: a */
    public void m25418a() {
        this.f11380v = null;
        this.f11381w = null;
    }

    /* renamed from: d */
    private void m25411d() {
        this.f11380v = null;
        Arrays.fill(this.f11379u, (byte) 0);
        this.f11381w = new GifHeader();
        this.f11382x = 0;
    }

    @NonNull
    /* renamed from: b */
    public GifHeader m25414b() {
        if (this.f11380v == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (m25399p()) {
            return this.f11381w;
        } else {
            m25406i();
            if (!m25399p()) {
                m25410e();
                if (this.f11381w.f11348e < 0) {
                    this.f11381w.f11347d = 1;
                }
            }
            return this.f11381w;
        }
    }

    /* renamed from: c */
    public boolean m25412c() {
        m25406i();
        if (!m25399p()) {
            m25417a(2);
        }
        return this.f11381w.f11348e > 1;
    }

    /* renamed from: e */
    private void m25410e() {
        m25417a(Integer.MAX_VALUE);
    }

    /* renamed from: a */
    private void m25417a(int i) {
        boolean z = false;
        while (!z && !m25399p() && this.f11381w.f11348e <= i) {
            int n = m25401n();
            if (n == 33) {
                int n2 = m25401n();
                if (n2 == 1) {
                    m25403l();
                } else if (n2 != f11366h) {
                    switch (n2) {
                        case f11368j /* 254 */:
                            m25403l();
                            continue;
                        case 255:
                            m25402m();
                            StringBuilder sb = new StringBuilder();
                            for (int i2 = 0; i2 < 11; i2++) {
                                sb.append((char) this.f11379u[i2]);
                            }
                            if (!sb.toString().equals("NETSCAPE2.0")) {
                                m25403l();
                                break;
                            } else {
                                m25407h();
                                continue;
                            }
                        default:
                            m25403l();
                            continue;
                    }
                } else {
                    this.f11381w.f11349f = new GifFrame();
                    m25409f();
                }
            } else if (n == 44) {
                if (this.f11381w.f11349f == null) {
                    this.f11381w.f11349f = new GifFrame();
                }
                m25408g();
            } else if (n != 59) {
                this.f11381w.f11347d = 1;
            } else {
                z = true;
            }
        }
    }

    /* renamed from: f */
    private void m25409f() {
        m25401n();
        int n = m25401n();
        this.f11381w.f11349f.f11339k = (n & 28) >> 2;
        boolean z = true;
        if (this.f11381w.f11349f.f11339k == 0) {
            this.f11381w.f11349f.f11339k = 1;
        }
        GifFrame aVar = this.f11381w.f11349f;
        if ((n & 1) == 0) {
            z = false;
        }
        aVar.f11338j = z;
        int o = m25400o();
        if (o < 2) {
            o = 10;
        }
        this.f11381w.f11349f.f11341m = o * 10;
        this.f11381w.f11349f.f11340l = m25401n();
        m25401n();
    }

    /* renamed from: g */
    private void m25408g() {
        this.f11381w.f11349f.f11333e = m25400o();
        this.f11381w.f11349f.f11334f = m25400o();
        this.f11381w.f11349f.f11335g = m25400o();
        this.f11381w.f11349f.f11336h = m25400o();
        int n = m25401n();
        boolean z = false;
        boolean z2 = (n & 128) != 0;
        int pow = (int) Math.pow(2.0d, (n & 7) + 1);
        GifFrame aVar = this.f11381w.f11349f;
        if ((n & 64) != 0) {
            z = true;
        }
        aVar.f11337i = z;
        if (z2) {
            this.f11381w.f11349f.f11343o = m25413b(pow);
        } else {
            this.f11381w.f11349f.f11343o = null;
        }
        this.f11381w.f11349f.f11342n = this.f11380v.position();
        m25404k();
        if (!m25399p()) {
            this.f11381w.f11348e++;
            this.f11381w.f11350g.add(this.f11381w.f11349f);
        }
    }

    /* renamed from: h */
    private void m25407h() {
        do {
            m25402m();
            byte[] bArr = this.f11379u;
            if (bArr[0] == 1) {
                this.f11381w.f11358o = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f11382x <= 0) {
                return;
            }
        } while (!m25399p());
    }

    /* renamed from: i */
    private void m25406i() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m25401n());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f11381w.f11347d = 1;
            return;
        }
        m25405j();
        if (this.f11381w.f11353j && !m25399p()) {
            GifHeader bVar = this.f11381w;
            bVar.f11346c = m25413b(bVar.f11354k);
            GifHeader bVar2 = this.f11381w;
            bVar2.f11357n = bVar2.f11346c[this.f11381w.f11355l];
        }
    }

    /* renamed from: j */
    private void m25405j() {
        this.f11381w.f11351h = m25400o();
        this.f11381w.f11352i = m25400o();
        int n = m25401n();
        this.f11381w.f11353j = (n & 128) != 0;
        this.f11381w.f11354k = (int) Math.pow(2.0d, (n & 7) + 1);
        this.f11381w.f11355l = m25401n();
        this.f11381w.f11356m = m25401n();
    }

    @Nullable
    /* renamed from: b */
    private int[] m25413b(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f11380v.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = bArr[i3] & 255;
                int i6 = i4 + 1;
                i3 = i6 + 1;
                i2++;
                iArr[i2] = (i5 << 16) | ViewCompat.f3799s | ((bArr[i4] & 255) << 8) | (bArr[i6] & 255);
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable(f11361c, 3)) {
                Log.d(f11361c, "Format Error Reading Color Table", e);
            }
            this.f11381w.f11347d = 1;
        }
        return iArr;
    }

    /* renamed from: k */
    private void m25404k() {
        m25401n();
        m25403l();
    }

    /* renamed from: l */
    private void m25403l() {
        int n;
        do {
            n = m25401n();
            this.f11380v.position(Math.min(this.f11380v.position() + n, this.f11380v.limit()));
        } while (n > 0);
    }

    /* renamed from: m */
    private void m25402m() {
        this.f11382x = m25401n();
        if (this.f11382x > 0) {
            int i = 0;
            int i2 = 0;
            while (i < this.f11382x) {
                try {
                    i2 = this.f11382x - i;
                    this.f11380v.get(this.f11379u, i, i2);
                    i += i2;
                } catch (Exception e) {
                    if (Log.isLoggable(f11361c, 3)) {
                        Log.d(f11361c, "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f11382x, e);
                    }
                    this.f11381w.f11347d = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: n */
    private int m25401n() {
        try {
            return this.f11380v.get() & 255;
        } catch (Exception unused) {
            this.f11381w.f11347d = 1;
            return 0;
        }
    }

    /* renamed from: o */
    private int m25400o() {
        return this.f11380v.getShort();
    }

    /* renamed from: p */
    private boolean m25399p() {
        return this.f11381w.f11347d != 0;
    }
}
