package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.lody.virtual.remote.InstalledAppInfo;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class AacUtil {

    /* renamed from: a */
    public static final int[] f14518a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: b */
    public static final int[] f14519b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AacAudioObjectType {
    }

    /* loaded from: classes.dex */
    public static final class Config {

        /* renamed from: a */
        public final int f14520a;

        /* renamed from: b */
        public final int f14521b;

        /* renamed from: c */
        public final String f14522c;

        public Config(int i, int i2, String str) {
            this.f14520a = i;
            this.f14521b = i2;
            this.f14522c = str;
        }
    }

    /* renamed from: a */
    public static int m29912a(int i) {
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i != 42) {
            return i != 22 ? i != 23 ? 0 : 15 : InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
        }
        return 16;
    }

    /* renamed from: a */
    public static Config m29906a(byte[] bArr) throws ParserException {
        return m29907a(new ParsableBitArray(bArr), false);
    }

    /* renamed from: b */
    public static int m29905b(ParsableBitArray parsableBitArray) throws ParserException {
        int a = parsableBitArray.m25538a(4);
        if (a == 15) {
            return parsableBitArray.m25538a(24);
        }
        if (a < 13) {
            return f14518a[a];
        }
        throw new ParserException();
    }

    /* renamed from: a */
    public static Config m29907a(ParsableBitArray parsableBitArray, boolean z) throws ParserException {
        int a = m29909a(parsableBitArray);
        int b = m29905b(parsableBitArray);
        int a2 = parsableBitArray.m25538a(4);
        StringBuilder sb = new StringBuilder(19);
        sb.append("mp4a.40.");
        sb.append(a);
        String sb2 = sb.toString();
        if (a == 5 || a == 29) {
            b = m29905b(parsableBitArray);
            a = m29909a(parsableBitArray);
            if (a == 22) {
                a2 = parsableBitArray.m25538a(4);
            }
        }
        if (z) {
            if (!(a == 1 || a == 2 || a == 3 || a == 4 || a == 6 || a == 7 || a == 17)) {
                switch (a) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb3 = new StringBuilder(42);
                        sb3.append("Unsupported audio object type: ");
                        sb3.append(a);
                        throw new ParserException(sb3.toString());
                }
            }
            m29908a(parsableBitArray, a, a2);
            switch (a) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int a3 = parsableBitArray.m25538a(2);
                    if (a3 == 2 || a3 == 3) {
                        StringBuilder sb4 = new StringBuilder(33);
                        sb4.append("Unsupported epConfig: ");
                        sb4.append(a3);
                        throw new ParserException(sb4.toString());
                    }
            }
        }
        int i = f14519b[a2];
        if (i != -1) {
            return new Config(b, i, sb2);
        }
        throw new ParserException();
    }

    /* renamed from: a */
    public static byte[] m29911a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = f14518a;
            if (i4 >= iArr.length) {
                break;
            }
            if (i == iArr[i4]) {
                i5 = i4;
            }
            i4++;
        }
        int i6 = -1;
        while (true) {
            int[] iArr2 = f14519b;
            if (i3 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i3]) {
                i6 = i3;
            }
            i3++;
        }
        if (i != -1 && i6 != -1) {
            return m29910a(2, i5, i6);
        }
        StringBuilder sb = new StringBuilder(67);
        sb.append("Invalid sample rate or number of channels: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: a */
    public static byte[] m29910a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    /* renamed from: a */
    public static int m29909a(ParsableBitArray parsableBitArray) {
        int a = parsableBitArray.m25538a(5);
        return a == 31 ? parsableBitArray.m25538a(6) + 32 : a;
    }

    /* renamed from: a */
    public static void m29908a(ParsableBitArray parsableBitArray, int i, int i2) {
        if (parsableBitArray.m25522f()) {
            Log.m25592d("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (parsableBitArray.m25522f()) {
            parsableBitArray.m25525d(14);
        }
        boolean f = parsableBitArray.m25522f();
        if (i2 != 0) {
            if (i == 6 || i == 20) {
                parsableBitArray.m25525d(3);
            }
            if (f) {
                if (i == 22) {
                    parsableBitArray.m25525d(16);
                }
                if (i == 17 || i == 19 || i == 20 || i == 23) {
                    parsableBitArray.m25525d(3);
                }
                parsableBitArray.m25525d(1);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException();
    }
}
