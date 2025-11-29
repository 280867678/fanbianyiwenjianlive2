package e.j.a.a.m0;

import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import io.agora.rtc.audio.AudioManagerAndroid;

/* compiled from: MpegAudioHeader.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f9230h = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f9231i = {AudioManagerAndroid.DEFAULT_SAMPLING_RATE, 48000, 32000};
    public static final int[] j = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] k = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] l = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] m = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] n = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* renamed from: a  reason: collision with root package name */
    public int f9232a;

    /* renamed from: b  reason: collision with root package name */
    public String f9233b;

    /* renamed from: c  reason: collision with root package name */
    public int f9234c;

    /* renamed from: d  reason: collision with root package name */
    public int f9235d;

    /* renamed from: e  reason: collision with root package name */
    public int f9236e;

    /* renamed from: f  reason: collision with root package name */
    public int f9237f;

    /* renamed from: g  reason: collision with root package name */
    public int f9238g;

    public static int a(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = f9231i[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? j[i5 - 1] : k[i5 - 1]) * 12) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? l[i5 - 1] : m[i5 - 1];
        } else {
            i7 = n[i5 - 1];
        }
        int i10 = 144;
        if (i3 == 3) {
            return ((i7 * 144) / i8) + i9;
        }
        if (i4 == 1) {
            i10 = 72;
        }
        return ((i10 * i7) / i8) + i9;
    }

    public static boolean a(int i2, m mVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return false;
        }
        int i8 = f9231i[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        int i10 = 1152;
        if (i4 == 3) {
            i7 = ((((i3 == 3 ? j[i5 - 1] : k[i5 - 1]) * 12) / i8) + i9) * 4;
            i10 = MediaStoreUtil.MINI_THUMB_HEIGHT;
        } else {
            int i11 = 144;
            if (i3 == 3) {
                i7 = (((i4 == 2 ? l[i5 - 1] : m[i5 - 1]) * 144) / i8) + i9;
                i10 = 1152;
            } else {
                int i12 = n[i5 - 1];
                if (i4 == 1) {
                    i10 = 576;
                }
                if (i4 == 1) {
                    i11 = 72;
                }
                i7 = ((i11 * i12) / i8) + i9;
            }
        }
        mVar.a(i3, f9230h[3 - i4], i7, i8, ((i2 >> 6) & 3) == 3 ? 1 : 2, ((i7 * 8) * i8) / i10, i10);
        return true;
    }

    public final void a(int i2, String str, int i3, int i4, int i5, int i6, int i7) {
        this.f9232a = i2;
        this.f9233b = str;
        this.f9234c = i3;
        this.f9235d = i4;
        this.f9236e = i5;
        this.f9237f = i6;
        this.f9238g = i7;
    }
}
