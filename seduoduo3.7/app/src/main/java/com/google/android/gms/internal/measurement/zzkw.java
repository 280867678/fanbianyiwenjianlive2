package com.google.android.gms.internal.measurement;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkw {

    /* renamed from: a */
    public static final zzkx f20815a;

    static {
        zzkx zzkxVar;
        if (!(zzkt.m23225a() && zzkt.m23212b()) || zzgj.m23791a()) {
            zzkxVar = new zzla();
        } else {
            zzkxVar = new zzlc();
        }
        f20815a = zzkxVar;
    }

    /* renamed from: a */
    public static boolean m23167a(byte[] bArr) {
        return f20815a.m23159a(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public static int m23165b(int i) {
        if (i > -12) {
            return -1;
        }
        return i;
    }

    /* renamed from: b */
    public static int m23164b(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    /* renamed from: b */
    public static int m23163b(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    /* renamed from: b */
    public static String m23162b(byte[] bArr, int i, int i2) throws zzig {
        return f20815a.mo23140b(bArr, i, i2);
    }

    /* renamed from: d */
    public static int m23160d(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            return m23165b(b);
        }
        if (i3 == 1) {
            return m23164b(b, bArr[i]);
        }
        if (i3 == 2) {
            return m23163b(b, bArr[i], bArr[i + 1]);
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static boolean m23166a(byte[] bArr, int i, int i2) {
        return f20815a.m23159a(bArr, i, i2);
    }

    /* renamed from: a */
    public static int m23169a(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char charAt2 = charSequence.charAt(i2);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) >= 65536) {
                                i2++;
                            } else {
                                throw new zzkz(i2, length2);
                            }
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        long j = i3 + IjkMediaMeta.AV_CH_WIDE_RIGHT;
        StringBuilder sb = new StringBuilder(54);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(j);
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: a */
    public static int m23168a(CharSequence charSequence, byte[] bArr, int i, int i2) {
        return f20815a.mo23142a(charSequence, bArr, i, i2);
    }
}
