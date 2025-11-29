package com;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* compiled from: ۢۖۖۖۖۖۖۖۢۖۖۖۢۢۖۖۢۖۢۢۢۢۖۢۢۢۢۖۢۢ */
/* renamed from: com.bu */
/* loaded from: classes6.dex */
public class C3727bu {

    /* renamed from: b */
    public ByteBuffer f11132b;

    /* renamed from: c */
    public C3452av f11133c;

    /* renamed from: a */
    public final byte[] f11131a = new byte[256];

    /* renamed from: d */
    public int f11134d = 0;

    /* renamed from: a */
    public final boolean m57882a() {
        return this.f11133c.f10309b != 0;
    }

    /* renamed from: a */
    public final int[] m57881a(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f11132b.get(bArr);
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
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.f11133c.f10309b = 1;
        }
        return iArr;
    }

    /* renamed from: b */
    public C3452av m57880b() {
        int c;
        if (this.f11132b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (m57882a()) {
            return this.f11133c;
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append((char) m57879c());
            }
            if (!sb.toString().startsWith("GIF")) {
                this.f11133c.f10309b = 1;
            } else {
                this.f11133c.f10313f = m57877e();
                this.f11133c.f10314g = m57877e();
                this.f11133c.f10315h = (m57879c() & 128) != 0;
                this.f11133c.f10316i = (int) Math.pow(2.0d, (c & 7) + 1);
                this.f11133c.f10317j = m57879c();
                this.f11133c.f10318k = m57879c();
                if (this.f11133c.f10315h && !m57882a()) {
                    C3452av avVar = this.f11133c;
                    avVar.f10308a = m57881a(avVar.f10316i);
                    C3452av avVar2 = this.f11133c;
                    avVar2.f10319l = avVar2.f10308a[avVar2.f10317j];
                }
            }
            if (!m57882a()) {
                boolean z = false;
                while (!z && !m57882a() && this.f11133c.f10310c <= Integer.MAX_VALUE) {
                    int c2 = m57879c();
                    if (c2 == 33) {
                        int c3 = m57879c();
                        if (c3 != 1) {
                            if (c3 == 249) {
                                this.f11133c.f10311d = new C15957u();
                                m57879c();
                                int c4 = m57879c();
                                C15957u uVar = this.f11133c.f10311d;
                                int i2 = (c4 & 28) >> 2;
                                uVar.f49496g = i2;
                                if (i2 == 0) {
                                    uVar.f49496g = 1;
                                }
                                this.f11133c.f10311d.f49495f = (c4 & 1) != 0;
                                int e = m57877e();
                                if (e < 2) {
                                    e = 10;
                                }
                                C15957u uVar2 = this.f11133c.f10311d;
                                uVar2.f49498i = e * 10;
                                uVar2.f49497h = m57879c();
                                m57879c();
                            } else if (c3 != 254 && c3 == 255) {
                                m57878d();
                                StringBuilder sb2 = new StringBuilder();
                                for (int i3 = 0; i3 < 11; i3++) {
                                    sb2.append((char) this.f11131a[i3]);
                                }
                                if (sb2.toString().equals("NETSCAPE2.0")) {
                                    do {
                                        m57878d();
                                        byte[] bArr = this.f11131a;
                                        if (bArr[0] == 1) {
                                            this.f11133c.f10320m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
                                        }
                                        if (this.f11134d > 0) {
                                        }
                                    } while (!m57882a());
                                }
                            }
                        }
                        m57876f();
                    } else if (c2 == 44) {
                        C3452av avVar3 = this.f11133c;
                        if (avVar3.f10311d == null) {
                            avVar3.f10311d = new C15957u();
                        }
                        this.f11133c.f10311d.f49490a = m57877e();
                        this.f11133c.f10311d.f49491b = m57877e();
                        this.f11133c.f10311d.f49492c = m57877e();
                        this.f11133c.f10311d.f49493d = m57877e();
                        int c5 = m57879c();
                        boolean z2 = (c5 & 128) != 0;
                        int pow = (int) Math.pow(2.0d, (c5 & 7) + 1);
                        this.f11133c.f10311d.f49494e = (c5 & 64) != 0;
                        C15957u uVar3 = this.f11133c.f10311d;
                        if (z2) {
                            uVar3.f49500k = m57881a(pow);
                        } else {
                            uVar3.f49500k = null;
                        }
                        this.f11133c.f10311d.f49499j = this.f11132b.position();
                        m57879c();
                        m57876f();
                        if (!m57882a()) {
                            C3452av avVar4 = this.f11133c;
                            avVar4.f10310c++;
                            avVar4.f10312e.add(avVar4.f10311d);
                        }
                    } else if (c2 != 59) {
                        this.f11133c.f10309b = 1;
                    } else {
                        z = true;
                    }
                }
                C3452av avVar5 = this.f11133c;
                if (avVar5.f10310c < 0) {
                    avVar5.f10309b = 1;
                }
            }
            return this.f11133c;
        }
    }

    /* renamed from: c */
    public final int m57879c() {
        try {
            return this.f11132b.get() & 255;
        } catch (Exception unused) {
            this.f11133c.f10309b = 1;
            return 0;
        }
    }

    /* renamed from: d */
    public final void m57878d() {
        int c = m57879c();
        this.f11134d = c;
        if (c > 0) {
            int i = 0;
            while (i < this.f11134d) {
                try {
                    int i2 = this.f11134d - i;
                    this.f11132b.get(this.f11131a, i, i2);
                    i += i2;
                } catch (Exception unused) {
                    Log.isLoggable("GifHeaderParser", 3);
                    this.f11133c.f10309b = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    public final int m57877e() {
        return this.f11132b.getShort();
    }

    /* renamed from: f */
    public final void m57876f() {
        int c;
        do {
            c = m57879c();
            this.f11132b.position(Math.min(this.f11132b.position() + c, this.f11132b.limit()));
        } while (c > 0);
    }
}
