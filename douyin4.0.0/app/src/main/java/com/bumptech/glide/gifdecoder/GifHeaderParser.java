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
    static final int f13103a = 2;

    /* renamed from: b */
    static final int f13104b = 10;

    /* renamed from: c */
    private static final String f13105c = "GifHeaderParser";

    /* renamed from: d */
    private static final int f13106d = 255;

    /* renamed from: e */
    private static final int f13107e = 44;

    /* renamed from: f */
    private static final int f13108f = 33;

    /* renamed from: g */
    private static final int f13109g = 59;

    /* renamed from: h */
    private static final int f13110h = 249;

    /* renamed from: i */
    private static final int f13111i = 255;

    /* renamed from: j */
    private static final int f13112j = 254;

    /* renamed from: k */
    private static final int f13113k = 1;

    /* renamed from: l */
    private static final int f13114l = 28;

    /* renamed from: m */
    private static final int f13115m = 2;

    /* renamed from: n */
    private static final int f13116n = 1;

    /* renamed from: o */
    private static final int f13117o = 128;

    /* renamed from: p */
    private static final int f13118p = 64;

    /* renamed from: q */
    private static final int f13119q = 7;

    /* renamed from: r */
    private static final int f13120r = 128;

    /* renamed from: s */
    private static final int f13121s = 7;

    /* renamed from: t */
    private static final int f13122t = 256;

    /* renamed from: v */
    private ByteBuffer f13124v;

    /* renamed from: w */
    private GifHeader f13125w;

    /* renamed from: u */
    private final byte[] f13123u = new byte[256];

    /* renamed from: x */
    private int f13126x = 0;

    /* renamed from: a */
    public GifHeaderParser m28549a(@NonNull ByteBuffer byteBuffer) {
        m28544d();
        this.f13124v = byteBuffer.asReadOnlyBuffer();
        this.f13124v.position(0);
        this.f13124v.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* renamed from: a */
    public GifHeaderParser m28548a(@Nullable byte[] bArr) {
        if (bArr != null) {
            m28549a(ByteBuffer.wrap(bArr));
        } else {
            this.f13124v = null;
            this.f13125w.f13091d = 2;
        }
        return this;
    }

    /* renamed from: a */
    public void m28551a() {
        this.f13124v = null;
        this.f13125w = null;
    }

    /* renamed from: d */
    private void m28544d() {
        this.f13124v = null;
        Arrays.fill(this.f13123u, (byte) 0);
        this.f13125w = new GifHeader();
        this.f13126x = 0;
    }

    @NonNull
    /* renamed from: b */
    public GifHeader m28547b() {
        if (this.f13124v == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (m28532p()) {
            return this.f13125w;
        } else {
            m28539i();
            if (!m28532p()) {
                m28543e();
                if (this.f13125w.f13092e < 0) {
                    this.f13125w.f13091d = 1;
                }
            }
            return this.f13125w;
        }
    }

    /* renamed from: c */
    public boolean m28545c() {
        m28539i();
        if (!m28532p()) {
            m28550a(2);
        }
        return this.f13125w.f13092e > 1;
    }

    /* renamed from: e */
    private void m28543e() {
        m28550a(Integer.MAX_VALUE);
    }

    /* renamed from: a */
    private void m28550a(int i) {
        boolean z = false;
        while (!z && !m28532p() && this.f13125w.f13092e <= i) {
            int n = m28534n();
            if (n == 33) {
                int n2 = m28534n();
                if (n2 == 1) {
                    m28536l();
                } else if (n2 != f13110h) {
                    switch (n2) {
                        case f13112j /* 254 */:
                            m28536l();
                            continue;
                        case 255:
                            m28535m();
                            StringBuilder sb = new StringBuilder();
                            for (int i2 = 0; i2 < 11; i2++) {
                                sb.append((char) this.f13123u[i2]);
                            }
                            if (!sb.toString().equals("NETSCAPE2.0")) {
                                m28536l();
                                break;
                            } else {
                                m28540h();
                                continue;
                            }
                        default:
                            m28536l();
                            continue;
                    }
                } else {
                    this.f13125w.f13093f = new GifFrame();
                    m28542f();
                }
            } else if (n == 44) {
                if (this.f13125w.f13093f == null) {
                    this.f13125w.f13093f = new GifFrame();
                }
                m28541g();
            } else if (n != 59) {
                this.f13125w.f13091d = 1;
            } else {
                z = true;
            }
        }
    }

    /* renamed from: f */
    private void m28542f() {
        m28534n();
        int n = m28534n();
        this.f13125w.f13093f.f13083k = (n & 28) >> 2;
        boolean z = true;
        if (this.f13125w.f13093f.f13083k == 0) {
            this.f13125w.f13093f.f13083k = 1;
        }
        GifFrame aVar = this.f13125w.f13093f;
        if ((n & 1) == 0) {
            z = false;
        }
        aVar.f13082j = z;
        int o = m28533o();
        if (o < 2) {
            o = 10;
        }
        this.f13125w.f13093f.f13085m = o * 10;
        this.f13125w.f13093f.f13084l = m28534n();
        m28534n();
    }

    /* renamed from: g */
    private void m28541g() {
        this.f13125w.f13093f.f13077e = m28533o();
        this.f13125w.f13093f.f13078f = m28533o();
        this.f13125w.f13093f.f13079g = m28533o();
        this.f13125w.f13093f.f13080h = m28533o();
        int n = m28534n();
        boolean z = false;
        boolean z2 = (n & 128) != 0;
        int pow = (int) Math.pow(2.0d, (n & 7) + 1);
        GifFrame aVar = this.f13125w.f13093f;
        if ((n & 64) != 0) {
            z = true;
        }
        aVar.f13081i = z;
        if (z2) {
            this.f13125w.f13093f.f13087o = m28546b(pow);
        } else {
            this.f13125w.f13093f.f13087o = null;
        }
        this.f13125w.f13093f.f13086n = this.f13124v.position();
        m28537k();
        if (!m28532p()) {
            this.f13125w.f13092e++;
            this.f13125w.f13094g.add(this.f13125w.f13093f);
        }
    }

    /* renamed from: h */
    private void m28540h() {
        do {
            m28535m();
            byte[] bArr = this.f13123u;
            if (bArr[0] == 1) {
                this.f13125w.f13102o = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f13126x <= 0) {
                return;
            }
        } while (!m28532p());
    }

    /* renamed from: i */
    private void m28539i() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m28534n());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f13125w.f13091d = 1;
            return;
        }
        m28538j();
        if (this.f13125w.f13097j && !m28532p()) {
            GifHeader bVar = this.f13125w;
            bVar.f13090c = m28546b(bVar.f13098k);
            GifHeader bVar2 = this.f13125w;
            bVar2.f13101n = bVar2.f13090c[this.f13125w.f13099l];
        }
    }

    /* renamed from: j */
    private void m28538j() {
        this.f13125w.f13095h = m28533o();
        this.f13125w.f13096i = m28533o();
        int n = m28534n();
        this.f13125w.f13097j = (n & 128) != 0;
        this.f13125w.f13098k = (int) Math.pow(2.0d, (n & 7) + 1);
        this.f13125w.f13099l = m28534n();
        this.f13125w.f13100m = m28534n();
    }

    @Nullable
    /* renamed from: b */
    private int[] m28546b(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f13124v.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = bArr[i3] & 255;
                int i6 = i4 + 1;
                i3 = i6 + 1;
                i2++;
                iArr[i2] = (i5 << 16) | ViewCompat.f5179s | ((bArr[i4] & 255) << 8) | (bArr[i6] & 255);
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable(f13105c, 3)) {
                Log.d(f13105c, "Format Error Reading Color Table", e);
            }
            this.f13125w.f13091d = 1;
        }
        return iArr;
    }

    /* renamed from: k */
    private void m28537k() {
        m28534n();
        m28536l();
    }

    /* renamed from: l */
    private void m28536l() {
        int n;
        do {
            n = m28534n();
            this.f13124v.position(Math.min(this.f13124v.position() + n, this.f13124v.limit()));
        } while (n > 0);
    }

    /* renamed from: m */
    private void m28535m() {
        this.f13126x = m28534n();
        if (this.f13126x > 0) {
            int i = 0;
            int i2 = 0;
            while (i < this.f13126x) {
                try {
                    i2 = this.f13126x - i;
                    this.f13124v.get(this.f13123u, i, i2);
                    i += i2;
                } catch (Exception e) {
                    if (Log.isLoggable(f13105c, 3)) {
                        Log.d(f13105c, "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f13126x, e);
                    }
                    this.f13125w.f13091d = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: n */
    private int m28534n() {
        try {
            return this.f13124v.get() & 255;
        } catch (Exception unused) {
            this.f13125w.f13091d = 1;
            return 0;
        }
    }

    /* renamed from: o */
    private int m28533o() {
        return this.f13124v.getShort();
    }

    /* renamed from: p */
    private boolean m28532p() {
        return this.f13125w.f13091d != 0;
    }
}
