package e.j.a.a.n0;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.support.annotation.Nullable;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.r;

/* compiled from: MediaCodecInfo.java */
@TargetApi(16)
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f9788a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f9789b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f9790c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f9791d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f9792e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f9793f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f9794g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f9795h;

    public a(String str, @Nullable String str2, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        e.a(str);
        this.f9788a = str;
        this.f9789b = str2;
        this.f9790c = codecCapabilities;
        this.f9794g = z;
        boolean z4 = true;
        this.f9791d = !z2 && codecCapabilities != null && a(codecCapabilities);
        this.f9792e = codecCapabilities != null && e(codecCapabilities);
        if (!z3 && (codecCapabilities == null || !c(codecCapabilities))) {
            z4 = false;
        }
        this.f9793f = z4;
        this.f9795h = r.l(str2);
    }

    public static a a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        return new a(str, str2, codecCapabilities, false, z, z2);
    }

    public static a d(String str) {
        return new a(str, null, null, true, false, false);
    }

    public static boolean e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return i0.f10860a >= 21 && f(codecCapabilities);
    }

    @TargetApi(21)
    public static boolean f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    public boolean b(Format format) {
        if (this.f9795h) {
            return this.f9791d;
        }
        Pair<Integer, Integer> b2 = MediaCodecUtil.b(format.f2376e);
        return b2 != null && ((Integer) b2.first).intValue() == 42;
    }

    public final void c(String str) {
        o.a("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f9788a + ", " + this.f9789b + "] [" + i0.f10864e + "]");
    }

    public String toString() {
        return this.f9788a;
    }

    public static boolean c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return i0.f10860a >= 21 && d(codecCapabilities);
    }

    @TargetApi(21)
    public static boolean d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    public MediaCodecInfo.CodecProfileLevel[] a() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9790c;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean a(Format format) throws MediaCodecUtil.DecoderQueryException {
        int i2;
        boolean z = false;
        if (!a(format.f2376e)) {
            return false;
        }
        if (this.f9795h) {
            int i3 = format.m;
            if (i3 <= 0 || (i2 = format.n) <= 0) {
                return true;
            }
            if (i0.f10860a >= 21) {
                return a(i3, i2, format.o);
            }
            if (i3 * i2 <= MediaCodecUtil.b()) {
                z = true;
            }
            if (!z) {
                c("legacyFrameSize, " + format.m + "x" + format.n);
            }
            return z;
        }
        if (i0.f10860a >= 21) {
            int i4 = format.v;
            if (i4 != -1 && !b(i4)) {
                return false;
            }
            int i5 = format.u;
            if (i5 != -1 && !a(i5)) {
                return false;
            }
        }
        return true;
    }

    @TargetApi(21)
    public boolean b(int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9790c;
        if (codecCapabilities == null) {
            c("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            c("sampleRate.aCaps");
            return false;
        } else if (audioCapabilities.isSampleRateSupported(i2)) {
            return true;
        } else {
            c("sampleRate.support, " + i2);
            return false;
        }
    }

    public final void b(String str) {
        o.a("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f9788a + ", " + this.f9789b + "] [" + i0.f10864e + "]");
    }

    @TargetApi(19)
    public static boolean b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    public boolean a(String str) {
        String d2;
        MediaCodecInfo.CodecProfileLevel[] a2;
        if (str == null || this.f9789b == null || (d2 = r.d(str)) == null) {
            return true;
        }
        if (!this.f9789b.equals(d2)) {
            c("codec.mime " + str + ", " + d2);
            return false;
        }
        Pair<Integer, Integer> b2 = MediaCodecUtil.b(str);
        if (b2 == null) {
            return true;
        }
        int intValue = ((Integer) b2.first).intValue();
        int intValue2 = ((Integer) b2.second).intValue();
        if (!(this.f9795h || intValue == 42)) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : a()) {
            if (codecProfileLevel.profile == intValue && codecProfileLevel.level >= intValue2) {
                return true;
            }
        }
        c("codec.profileLevel, " + str + ", " + d2);
        return false;
    }

    public boolean a(Format format, Format format2, boolean z) {
        if (this.f9795h) {
            return format.f2379h.equals(format2.f2379h) && format.p == format2.p && (this.f9791d || (format.m == format2.m && format.n == format2.n)) && ((!z && format2.t == null) || i0.a(format.t, format2.t));
        }
        if ("audio/mp4a-latm".equals(this.f9789b) && format.f2379h.equals(format2.f2379h) && format.u == format2.u && format.v == format2.v) {
            Pair<Integer, Integer> b2 = MediaCodecUtil.b(format.f2376e);
            Pair<Integer, Integer> b3 = MediaCodecUtil.b(format2.f2376e);
            if (!(b2 == null || b3 == null)) {
                return ((Integer) b2.first).intValue() == 42 && ((Integer) b3.first).intValue() == 42;
            }
        }
        return false;
    }

    @TargetApi(21)
    public boolean a(int i2, int i3, double d2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9790c;
        if (codecCapabilities == null) {
            c("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            c("sizeAndRate.vCaps");
            return false;
        } else if (a(videoCapabilities, i2, i3, d2)) {
            return true;
        } else {
            if (i2 >= i3 || !a(videoCapabilities, i3, i2, d2)) {
                c("sizeAndRate.support, " + i2 + "x" + i3 + "x" + d2);
                return false;
            }
            b("sizeAndRate.rotated, " + i2 + "x" + i3 + "x" + d2);
            return true;
        }
    }

    @TargetApi(21)
    public Point a(int i2, int i3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9790c;
        if (codecCapabilities == null) {
            c("align.caps");
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            c("align.vCaps");
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(i0.a(i2, widthAlignment) * widthAlignment, i0.a(i3, heightAlignment) * heightAlignment);
    }

    @TargetApi(21)
    public boolean a(int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9790c;
        if (codecCapabilities == null) {
            c("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            c("channelCount.aCaps");
            return false;
        } else if (a(this.f9788a, this.f9789b, audioCapabilities.getMaxInputChannelCount()) >= i2) {
            return true;
        } else {
            c("channelCount.support, " + i2);
            return false;
        }
    }

    public static int a(String str, String str2, int i2) {
        int i3;
        if (i2 > 1 || ((i0.f10860a >= 26 && i2 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i2;
        }
        if ("audio/ac3".equals(str2)) {
            i3 = 6;
        } else {
            i3 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        o.d("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i2 + " to " + i3 + "]");
        return i3;
    }

    public static boolean a(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return i0.f10860a >= 19 && b(codecCapabilities);
    }

    @TargetApi(21)
    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d2) {
        if (d2 == -1.0d || d2 <= 0.0d) {
            return videoCapabilities.isSizeSupported(i2, i3);
        }
        return videoCapabilities.areSizeAndRateSupported(i2, i3, d2);
    }
}
