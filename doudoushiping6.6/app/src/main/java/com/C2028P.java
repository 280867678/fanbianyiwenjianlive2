package com;

import android.support.p019v4.view.InputDeviceCompat;
import android.util.Log;
import arm.ac;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* compiled from: ۖۢۢۢۖۖۖۖۢۖۖۖۖۖۢۢۢۢۖۢۢۖۖۖۢۖۖۢۢۢ */
/* renamed from: com.P */
/* loaded from: classes6.dex */
public final class C2028P implements AbstractC2027O {

    /* renamed from: a */
    public static final byte[] f4017a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    public static final int[] f4018b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    @Override // com.AbstractC2027O
    /* renamed from: a */
    public int mo55348a(InputStream inputStream, AbstractC7969js jsVar) {
        int i;
        C11458rl.m33503a(inputStream, "Argument must not be null");
        C2026N n = new C2026N(inputStream);
        C11458rl.m33503a(jsVar, "Argument must not be null");
        try {
            int b = n.mo68445b();
            if ((b & 65496) == 65496 || b == 19789 || b == 18761) {
                while (n.mo68447a() == 255) {
                    short a = n.mo68447a();
                    if (a != 218) {
                        if (a != 217) {
                            i = n.mo68445b() - 2;
                            if (a == 225) {
                                break;
                            }
                            long j = i;
                            if (n.skip(j) != j) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                Log.isLoggable("DfltImageHeaderParser", 3);
                i = -1;
                if (i != -1) {
                    byte[] bArr = (byte[]) jsVar.mo42131a(i, byte[].class);
                    int a2 = m68443a(n, bArr, i);
                    jsVar.mo42128a((AbstractC7969js) bArr);
                    return a2;
                }
            }
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        } catch (ac.c.a unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public final EnumC12073tP m68444a(AbstractC2022J j) {
        try {
            int b = j.mo68445b();
            if (b == 65496) {
                return EnumC12073tP.JPEG;
            }
            int a = (b << 8) | j.mo68447a();
            if (a == 4671814) {
                return EnumC12073tP.GIF;
            }
            int a2 = (a << 8) | j.mo68447a();
            if (a2 == -1991225785) {
                j.skip(21L);
                try {
                    return j.mo68447a() >= 3 ? EnumC12073tP.PNG_A : EnumC12073tP.PNG;
                } catch (ac.c.a unused) {
                    return EnumC12073tP.PNG;
                }
            } else if (a2 != 1380533830) {
                return EnumC12073tP.UNKNOWN;
            } else {
                j.skip(4L);
                if (((j.mo68445b() << 16) | j.mo68445b()) != 1464156752) {
                    return EnumC12073tP.UNKNOWN;
                }
                int b2 = (j.mo68445b() << 16) | j.mo68445b();
                if ((b2 & InputDeviceCompat.SOURCE_ANY) != 1448097792) {
                    return EnumC12073tP.UNKNOWN;
                }
                int i = b2 & 255;
                if (i == 88) {
                    j.skip(4L);
                    return (j.mo68447a() & 16) != 0 ? EnumC12073tP.WEBP_A : EnumC12073tP.WEBP;
                } else if (i != 76) {
                    return EnumC12073tP.WEBP;
                } else {
                    j.skip(4L);
                    return (j.mo68447a() & 8) != 0 ? EnumC12073tP.WEBP_A : EnumC12073tP.WEBP;
                }
            }
        } catch (ac.c.a unused2) {
            return EnumC12073tP.UNKNOWN;
        }
    }

    @Override // com.AbstractC2027O
    /* renamed from: a */
    public EnumC12073tP mo55349a(InputStream inputStream) {
        C11458rl.m33503a(inputStream, "Argument must not be null");
        return m68444a(new C2026N(inputStream));
    }

    @Override // com.AbstractC2027O
    /* renamed from: a */
    public EnumC12073tP mo55347a(ByteBuffer byteBuffer) {
        C11458rl.m33503a(byteBuffer, "Argument must not be null");
        return m68444a(new C2023K(byteBuffer));
    }

    /* renamed from: a */
    public final int m68443a(AbstractC2022J j, byte[] bArr, int i) {
        ByteOrder byteOrder;
        int b;
        int i2;
        if (j.mo68446a(bArr, i) != i) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        boolean z = bArr != null && i > f4017a.length;
        if (z) {
            int i3 = 0;
            while (true) {
                byte[] bArr2 = f4017a;
                if (i3 >= bArr2.length) {
                    break;
                } else if (bArr[i3] != bArr2[i3]) {
                    z = false;
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (z) {
            C2024L l = new C2024L(bArr, i);
            short a = l.m68449a(6);
            if (a != 18761) {
                if (a != 19789) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            l.f4015a.order(byteOrder);
            int b2 = l.m68448b(10) + 6;
            short a2 = l.m68449a(b2);
            for (int i4 = 0; i4 < a2; i4++) {
                int i5 = (i4 * 12) + b2 + 2;
                if (l.m68449a(i5) == 274) {
                    short a3 = l.m68449a(i5 + 2);
                    if (a3 >= 1 && a3 <= 12 && (b = l.m68448b(i5 + 4)) >= 0) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        int i6 = b + f4018b[a3];
                        if (i6 <= 4 && (i2 = i5 + 8) >= 0 && i2 <= l.f4015a.remaining() && i6 >= 0 && i6 + i2 <= l.f4015a.remaining()) {
                            return l.m68449a(i2);
                        }
                    }
                    Log.isLoggable("DfltImageHeaderParser", 3);
                }
            }
            return -1;
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }
}
