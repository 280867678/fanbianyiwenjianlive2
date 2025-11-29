package tencent.p149e2;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* renamed from: tencent.e2.d */
/* loaded from: classes.dex */
public class GifHeaderParser {

    /* renamed from: b */
    public ByteBuffer f8177b;

    /* renamed from: c */
    public GifHeader f8178c;

    /* renamed from: a */
    public final byte[] f8176a = new byte[256];

    /* renamed from: d */
    public int f8179d = 0;

    /* renamed from: a */
    public final boolean m8969a() {
        return this.f8178c.f8166b != 0;
    }

    /* renamed from: b */
    public GifHeader m8968b() {
        if (this.f8177b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (m8969a()) {
            return this.f8178c;
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append((char) m8967c());
            }
            if (!sb.toString().startsWith("GIF")) {
                this.f8178c.f8166b = 1;
            } else {
                this.f8178c.f8170f = m8964f();
                this.f8178c.f8171g = m8964f();
                int c = m8967c();
                GifHeader cVar = this.f8178c;
                cVar.f8172h = (c & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0;
                cVar.f8173i = (int) Math.pow(2.0d, (c & 7) + 1);
                this.f8178c.f8174j = m8967c();
                GifHeader cVar2 = this.f8178c;
                m8967c();
                Objects.requireNonNull(cVar2);
                if (this.f8178c.f8172h && !m8969a()) {
                    GifHeader cVar3 = this.f8178c;
                    cVar3.f8165a = m8965e(cVar3.f8173i);
                    GifHeader cVar4 = this.f8178c;
                    cVar4.f8175k = cVar4.f8165a[cVar4.f8174j];
                }
            }
            if (!m8969a()) {
                boolean z = false;
                while (!z && !m8969a() && this.f8178c.f8167c <= Integer.MAX_VALUE) {
                    int c2 = m8967c();
                    if (c2 == 33) {
                        int c3 = m8967c();
                        if (c3 == 1) {
                            m8963g();
                        } else if (c3 == 249) {
                            this.f8178c.f8168d = new GifFrame();
                            m8967c();
                            int c4 = m8967c();
                            GifFrame bVar = this.f8178c.f8168d;
                            int i2 = (c4 & 28) >> 2;
                            bVar.f8160g = i2;
                            if (i2 == 0) {
                                bVar.f8160g = 1;
                            }
                            bVar.f8159f = (c4 & 1) != 0;
                            int f = m8964f();
                            if (f < 2) {
                                f = 10;
                            }
                            GifFrame bVar2 = this.f8178c.f8168d;
                            bVar2.f8162i = f * 10;
                            bVar2.f8161h = m8967c();
                            m8967c();
                        } else if (c3 == 254) {
                            m8963g();
                        } else if (c3 != 255) {
                            m8963g();
                        } else {
                            m8966d();
                            StringBuilder sb2 = new StringBuilder();
                            for (int i3 = 0; i3 < 11; i3++) {
                                sb2.append((char) this.f8176a[i3]);
                            }
                            if (sb2.toString().equals("NETSCAPE2.0")) {
                                do {
                                    m8966d();
                                    byte[] bArr = this.f8176a;
                                    if (bArr[0] == 1) {
                                        byte b = bArr[1];
                                        byte b2 = bArr[2];
                                        Objects.requireNonNull(this.f8178c);
                                    }
                                    if (this.f8179d > 0) {
                                    }
                                } while (!m8969a());
                            } else {
                                m8963g();
                            }
                        }
                    } else if (c2 == 44) {
                        GifHeader cVar5 = this.f8178c;
                        if (cVar5.f8168d == null) {
                            cVar5.f8168d = new GifFrame();
                        }
                        cVar5.f8168d.f8154a = m8964f();
                        this.f8178c.f8168d.f8155b = m8964f();
                        this.f8178c.f8168d.f8156c = m8964f();
                        this.f8178c.f8168d.f8157d = m8964f();
                        int c5 = m8967c();
                        boolean z2 = (c5 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0;
                        int pow = (int) Math.pow(2.0d, (c5 & 7) + 1);
                        GifFrame bVar3 = this.f8178c.f8168d;
                        bVar3.f8158e = (c5 & 64) != 0;
                        if (z2) {
                            bVar3.f8164k = m8965e(pow);
                        } else {
                            bVar3.f8164k = null;
                        }
                        this.f8178c.f8168d.f8163j = this.f8177b.position();
                        m8967c();
                        m8963g();
                        if (!m8969a()) {
                            GifHeader cVar6 = this.f8178c;
                            cVar6.f8167c++;
                            cVar6.f8169e.add(cVar6.f8168d);
                        }
                    } else if (c2 != 59) {
                        this.f8178c.f8166b = 1;
                    } else {
                        z = true;
                    }
                }
                GifHeader cVar7 = this.f8178c;
                if (cVar7.f8167c < 0) {
                    cVar7.f8166b = 1;
                }
            }
            return this.f8178c;
        }
    }

    /* renamed from: c */
    public final int m8967c() {
        try {
            return this.f8177b.get() & 255;
        } catch (Exception unused) {
            this.f8178c.f8166b = 1;
            return 0;
        }
    }

    /* renamed from: d */
    public final void m8966d() {
        int c = m8967c();
        this.f8179d = c;
        if (c > 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                try {
                    i2 = this.f8179d;
                    if (i < i2) {
                        i2 -= i;
                        this.f8177b.get(this.f8176a, i, i2);
                        i += i2;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f8179d, e);
                    }
                    this.f8178c.f8166b = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    public final int[] m8965e(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f8177b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = bArr[i3] & 255;
                int i6 = i4 + 1;
                i3 = i6 + 1;
                i2++;
                iArr[i2] = (i5 << 16) | (-16777216) | ((bArr[i4] & 255) << 8) | (bArr[i6] & 255);
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f8178c.f8166b = 1;
        }
        return iArr;
    }

    /* renamed from: f */
    public final int m8964f() {
        return this.f8177b.getShort();
    }

    /* renamed from: g */
    public final void m8963g() {
        int c;
        do {
            c = m8967c();
            this.f8177b.position(Math.min(this.f8177b.position() + c, this.f8177b.limit()));
        } while (c > 0);
    }
}
