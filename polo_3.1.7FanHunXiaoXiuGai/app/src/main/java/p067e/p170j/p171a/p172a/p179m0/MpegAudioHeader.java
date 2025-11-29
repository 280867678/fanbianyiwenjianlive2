package p067e.p170j.p171a.p172a.p179m0;

import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import io.agora.rtc.audio.AudioManagerAndroid;

/* renamed from: e.j.a.a.m0.m */
/* loaded from: classes.dex */
public final class MpegAudioHeader {

    /* renamed from: h */
    public static final String[] f13859h = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: i */
    public static final int[] f13860i = {AudioManagerAndroid.DEFAULT_SAMPLING_RATE, 48000, 32000};

    /* renamed from: j */
    public static final int[] f13861j = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: k */
    public static final int[] f13862k = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: l */
    public static final int[] f13863l = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: m */
    public static final int[] f13864m = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: n */
    public static final int[] f13865n = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* renamed from: a */
    public int f13866a;

    /* renamed from: b */
    public String f13867b;

    /* renamed from: c */
    public int f13868c;

    /* renamed from: d */
    public int f13869d;

    /* renamed from: e */
    public int f13870e;

    /* renamed from: f */
    public int f13871f;

    /* renamed from: g */
    public int f13872g;

    /* renamed from: a */
    public static int m8283a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = f13860i[i5];
        if (i2 == 2) {
            i7 /= 2;
        } else if (i2 == 0) {
            i7 /= 4;
        }
        int i8 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? f13861j[i4 - 1] : f13862k[i4 - 1]) * 12) / i7) + i8) * 4;
        }
        if (i2 == 3) {
            i6 = i3 == 2 ? f13863l[i4 - 1] : f13864m[i4 - 1];
        } else {
            i6 = f13865n[i4 - 1];
        }
        int i9 = 144;
        if (i2 == 3) {
            return ((i6 * 144) / i7) + i8;
        }
        if (i3 == 1) {
            i9 = 72;
        }
        return ((i9 * i6) / i7) + i8;
    }

    /* renamed from: a */
    public static boolean m8282a(int i, MpegAudioHeader mVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        int i7 = f13860i[i5];
        if (i2 == 2) {
            i7 /= 2;
        } else if (i2 == 0) {
            i7 /= 4;
        }
        int i8 = (i >>> 9) & 1;
        int i9 = 1152;
        if (i3 == 3) {
            i6 = ((((i2 == 3 ? f13861j[i4 - 1] : f13862k[i4 - 1]) * 12) / i7) + i8) * 4;
            i9 = MediaStoreUtil.MINI_THUMB_HEIGHT;
        } else {
            int i10 = 144;
            if (i2 == 3) {
                i6 = (((i3 == 2 ? f13863l[i4 - 1] : f13864m[i4 - 1]) * 144) / i7) + i8;
                i9 = 1152;
            } else {
                int i11 = f13865n[i4 - 1];
                if (i3 == 1) {
                    i9 = 576;
                }
                if (i3 == 1) {
                    i10 = 72;
                }
                i6 = ((i10 * i11) / i7) + i8;
            }
        }
        mVar.m8281a(i2, f13859h[3 - i3], i6, i7, ((i >> 6) & 3) == 3 ? 1 : 2, ((i6 * 8) * i7) / i9, i9);
        return true;
    }

    /* renamed from: a */
    public final void m8281a(int i, String str, int i2, int i3, int i4, int i5, int i6) {
        this.f13866a = i;
        this.f13867b = str;
        this.f13868c = i2;
        this.f13869d = i3;
        this.f13870e = i4;
        this.f13871f = i5;
        this.f13872g = i6;
    }
}
