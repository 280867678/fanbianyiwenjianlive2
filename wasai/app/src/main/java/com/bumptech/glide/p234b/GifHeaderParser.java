package com.bumptech.glide.p234b;

import android.util.Log;
import com.tencent.imsdk.TIMImageElem;
import com.zhihu.matisse.filter.Filter;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.bumptech.glide.b.d */
/* loaded from: classes.dex */
public class GifHeaderParser {

    /* renamed from: b */
    private ByteBuffer f13428b;

    /* renamed from: c */
    private GifHeader f13429c;

    /* renamed from: a */
    private final byte[] f13427a = new byte[256];

    /* renamed from: d */
    private int f13430d = 0;

    /* renamed from: a */
    public GifHeaderParser m11518a(ByteBuffer byteBuffer) {
        m11515c();
        this.f13428b = byteBuffer.asReadOnlyBuffer();
        this.f13428b.position(0);
        this.f13428b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* renamed from: a */
    public void m11520a() {
        this.f13428b = null;
        this.f13429c = null;
    }

    /* renamed from: c */
    private void m11515c() {
        this.f13428b = null;
        Arrays.fill(this.f13427a, (byte) 0);
        this.f13429c = new GifHeader();
        this.f13430d = 0;
    }

    /* renamed from: b */
    public GifHeader m11517b() {
        if (this.f13428b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (m11503o()) {
            return this.f13429c;
        } else {
            m11510h();
            if (!m11503o()) {
                m11514d();
                if (this.f13429c.f13416c < 0) {
                    this.f13429c.f13415b = 1;
                }
            }
            return this.f13429c;
        }
    }

    /* renamed from: d */
    private void m11514d() {
        m11519a(Filter.MAX);
    }

    /* renamed from: a */
    private void m11519a(int i) {
        boolean z = false;
        while (!z && !m11503o() && this.f13429c.f13416c <= i) {
            int m = m11505m();
            if (m == 33) {
                int m2 = m11505m();
                if (m2 == 1) {
                    m11507k();
                } else if (m2 != 249) {
                    switch (m2) {
                        case 254:
                            m11507k();
                            continue;
                        case TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN /* 255 */:
                            m11506l();
                            StringBuilder sb = new StringBuilder();
                            for (int i2 = 0; i2 < 11; i2++) {
                                sb.append((char) this.f13427a[i2]);
                            }
                            if (!sb.toString().equals("NETSCAPE2.0")) {
                                m11507k();
                                break;
                            } else {
                                m11511g();
                                continue;
                            }
                        default:
                            m11507k();
                            continue;
                    }
                } else {
                    this.f13429c.f13417d = new GifFrame();
                    m11513e();
                }
            } else if (m == 44) {
                if (this.f13429c.f13417d == null) {
                    this.f13429c.f13417d = new GifFrame();
                }
                m11512f();
            } else if (m != 59) {
                this.f13429c.f13415b = 1;
            } else {
                z = true;
            }
        }
    }

    /* renamed from: e */
    private void m11513e() {
        m11505m();
        int m = m11505m();
        this.f13429c.f13417d.f13409g = (m & 28) >> 2;
        boolean z = true;
        if (this.f13429c.f13417d.f13409g == 0) {
            this.f13429c.f13417d.f13409g = 1;
        }
        GifFrame bVar = this.f13429c.f13417d;
        if ((m & 1) == 0) {
            z = false;
        }
        bVar.f13408f = z;
        int n = m11504n();
        if (n < 2) {
            n = 10;
        }
        this.f13429c.f13417d.f13411i = n * 10;
        this.f13429c.f13417d.f13410h = m11505m();
        m11505m();
    }

    /* renamed from: f */
    private void m11512f() {
        this.f13429c.f13417d.f13403a = m11504n();
        this.f13429c.f13417d.f13404b = m11504n();
        this.f13429c.f13417d.f13405c = m11504n();
        this.f13429c.f13417d.f13406d = m11504n();
        int m = m11505m();
        boolean z = false;
        boolean z2 = (m & 128) != 0;
        int pow = (int) Math.pow(2.0d, (m & 7) + 1);
        GifFrame bVar = this.f13429c.f13417d;
        if ((m & 64) != 0) {
            z = true;
        }
        bVar.f13407e = z;
        if (z2) {
            this.f13429c.f13417d.f13413k = m11516b(pow);
        } else {
            this.f13429c.f13417d.f13413k = null;
        }
        this.f13429c.f13417d.f13412j = this.f13428b.position();
        m11508j();
        if (!m11503o()) {
            this.f13429c.f13416c++;
            this.f13429c.f13418e.add(this.f13429c.f13417d);
        }
    }

    /* renamed from: g */
    private void m11511g() {
        do {
            m11506l();
            byte[] bArr = this.f13427a;
            if (bArr[0] == 1) {
                this.f13429c.f13426m = ((bArr[2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8) | (bArr[1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            }
            if (this.f13430d <= 0) {
                return;
            }
        } while (!m11503o());
    }

    /* renamed from: h */
    private void m11510h() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m11505m());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f13429c.f13415b = 1;
            return;
        }
        m11509i();
        if (this.f13429c.f13421h && !m11503o()) {
            GifHeader cVar = this.f13429c;
            cVar.f13414a = m11516b(cVar.f13422i);
            GifHeader cVar2 = this.f13429c;
            cVar2.f13425l = cVar2.f13414a[this.f13429c.f13423j];
        }
    }

    /* renamed from: i */
    private void m11509i() {
        this.f13429c.f13419f = m11504n();
        this.f13429c.f13420g = m11504n();
        int m = m11505m();
        this.f13429c.f13421h = (m & 128) != 0;
        this.f13429c.f13422i = (int) Math.pow(2.0d, (m & 7) + 1);
        this.f13429c.f13423j = m11505m();
        this.f13429c.f13424k = m11505m();
    }

    /* renamed from: b */
    private int[] m11516b(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f13428b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = i4 + 1;
                i3 = i5 + 1;
                i2++;
                iArr[i2] = ((bArr[i3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | (-16777216) | ((bArr[i4] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8) | (bArr[i5] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f13429c.f13415b = 1;
        }
        return iArr;
    }

    /* renamed from: j */
    private void m11508j() {
        m11505m();
        m11507k();
    }

    /* renamed from: k */
    private void m11507k() {
        int m;
        do {
            m = m11505m();
            this.f13428b.position(Math.min(this.f13428b.position() + m, this.f13428b.limit()));
        } while (m > 0);
    }

    /* renamed from: l */
    private void m11506l() {
        this.f13430d = m11505m();
        if (this.f13430d > 0) {
            int i = 0;
            int i2 = 0;
            while (i < this.f13430d) {
                try {
                    i2 = this.f13430d - i;
                    this.f13428b.get(this.f13427a, i, i2);
                    i += i2;
                } catch (Exception e) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f13430d, e);
                    }
                    this.f13429c.f13415b = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: m */
    private int m11505m() {
        try {
            return this.f13428b.get() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
        } catch (Exception unused) {
            this.f13429c.f13415b = 1;
            return 0;
        }
    }

    /* renamed from: n */
    private int m11504n() {
        return this.f13428b.getShort();
    }

    /* renamed from: o */
    private boolean m11503o() {
        return this.f13429c.f13415b != 0;
    }
}
