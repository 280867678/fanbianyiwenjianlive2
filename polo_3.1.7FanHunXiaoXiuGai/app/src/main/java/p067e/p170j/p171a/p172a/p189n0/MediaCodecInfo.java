package p067e.p170j.p171a.p172a.p189n0;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.support.annotation.Nullable;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

@TargetApi(16)
/* renamed from: e.j.a.a.n0.a */
/* loaded from: classes.dex */
public final class MediaCodecInfo {

    /* renamed from: a */
    public final String f14808a;
    @Nullable

    /* renamed from: b */
    public final String f14809b;
    @Nullable

    /* renamed from: c */
    public final MediaCodecInfo.CodecCapabilities f14810c;

    /* renamed from: d */
    public final boolean f14811d;

    /* renamed from: e */
    public final boolean f14812e;

    /* renamed from: f */
    public final boolean f14813f;

    /* renamed from: g */
    public final boolean f14814g;

    /* renamed from: h */
    public final boolean f14815h;

    public MediaCodecInfo(String str, @Nullable String str2, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        Assertions.m6345a(str);
        this.f14808a = str;
        this.f14809b = str2;
        this.f14810c = codecCapabilities;
        this.f14814g = z;
        boolean z4 = true;
        this.f14811d = !z2 && codecCapabilities != null && m7783a(codecCapabilities);
        this.f14812e = codecCapabilities != null && m7768e(codecCapabilities);
        if (!z3 && (codecCapabilities == null || !m7772c(codecCapabilities))) {
            z4 = false;
        }
        this.f14813f = z4;
        this.f14815h = MimeTypes.m6162l(str2);
    }

    /* renamed from: a */
    public static MediaCodecInfo m7777a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        return new MediaCodecInfo(str, str2, codecCapabilities, false, z, z2);
    }

    /* renamed from: d */
    public static MediaCodecInfo m7769d(String str) {
        return new MediaCodecInfo(str, null, null, true, false, false);
    }

    /* renamed from: e */
    public static boolean m7768e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C4643i0.f16423a >= 21 && m7767f(codecCapabilities);
    }

    @TargetApi(21)
    /* renamed from: f */
    public static boolean m7767f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: b */
    public boolean m7774b(Format format) {
        if (this.f14815h) {
            return this.f14811d;
        }
        Pair<Integer, Integer> b = MediaCodecUtil.m19133b(format.f3247e);
        return b != null && ((Integer) b.first).intValue() == 42;
    }

    /* renamed from: c */
    public final void m7771c(String str) {
        C4646o.m6188a("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f14808a + ", " + this.f14809b + "] [" + C4643i0.f16427e + "]");
    }

    public String toString() {
        return this.f14808a;
    }

    /* renamed from: c */
    public static boolean m7772c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C4643i0.f16423a >= 21 && m7770d(codecCapabilities);
    }

    @TargetApi(21)
    /* renamed from: d */
    public static boolean m7770d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* renamed from: a */
    public MediaCodecInfo.CodecProfileLevel[] m7787a() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14810c;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* renamed from: a */
    public boolean m7781a(Format format) throws MediaCodecUtil.DecoderQueryException {
        int i;
        boolean z = false;
        if (!m7779a(format.f3247e)) {
            return false;
        }
        if (this.f14815h) {
            int i2 = format.f3255m;
            if (i2 <= 0 || (i = format.f3256n) <= 0) {
                return true;
            }
            if (C4643i0.f16423a >= 21) {
                return m7784a(i2, i, format.f3257o);
            }
            if (i2 * i <= MediaCodecUtil.m19134b()) {
                z = true;
            }
            if (!z) {
                m7771c("legacyFrameSize, " + format.f3255m + "x" + format.f3256n);
            }
            return z;
        }
        if (C4643i0.f16423a >= 21) {
            int i3 = format.f3264v;
            if (i3 != -1 && !m7776b(i3)) {
                return false;
            }
            int i4 = format.f3263u;
            if (i4 != -1 && !m7786a(i4)) {
                return false;
            }
        }
        return true;
    }

    @TargetApi(21)
    /* renamed from: b */
    public boolean m7776b(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14810c;
        if (codecCapabilities == null) {
            m7771c("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m7771c("sampleRate.aCaps");
            return false;
        } else if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        } else {
            m7771c("sampleRate.support, " + i);
            return false;
        }
    }

    /* renamed from: b */
    public final void m7773b(String str) {
        C4646o.m6188a("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f14808a + ", " + this.f14809b + "] [" + C4643i0.f16427e + "]");
    }

    @TargetApi(19)
    /* renamed from: b */
    public static boolean m7775b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: a */
    public boolean m7779a(String str) {
        String d;
        MediaCodecInfo.CodecProfileLevel[] a;
        if (str == null || this.f14809b == null || (d = MimeTypes.m6170d(str)) == null) {
            return true;
        }
        if (!this.f14809b.equals(d)) {
            m7771c("codec.mime " + str + ", " + d);
            return false;
        }
        Pair<Integer, Integer> b = MediaCodecUtil.m19133b(str);
        if (b == null) {
            return true;
        }
        int intValue = ((Integer) b.first).intValue();
        int intValue2 = ((Integer) b.second).intValue();
        if (!(this.f14815h || intValue == 42)) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m7787a()) {
            if (codecProfileLevel.profile == intValue && codecProfileLevel.level >= intValue2) {
                return true;
            }
        }
        m7771c("codec.profileLevel, " + str + ", " + d);
        return false;
    }

    /* renamed from: a */
    public boolean m7780a(Format format, Format format2, boolean z) {
        if (this.f14815h) {
            return format.f3250h.equals(format2.f3250h) && format.f3258p == format2.f3258p && (this.f14811d || (format.f3255m == format2.f3255m && format.f3256n == format2.f3256n)) && ((!z && format2.f3262t == null) || C4643i0.m6264a(format.f3262t, format2.f3262t));
        }
        if ("audio/mp4a-latm".equals(this.f14809b) && format.f3250h.equals(format2.f3250h) && format.f3263u == format2.f3263u && format.f3264v == format2.f3264v) {
            Pair<Integer, Integer> b = MediaCodecUtil.m19133b(format.f3247e);
            Pair<Integer, Integer> b2 = MediaCodecUtil.m19133b(format2.f3247e);
            if (!(b == null || b2 == null)) {
                return ((Integer) b.first).intValue() == 42 && ((Integer) b2.first).intValue() == 42;
            }
        }
        return false;
    }

    @TargetApi(21)
    /* renamed from: a */
    public boolean m7784a(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14810c;
        if (codecCapabilities == null) {
            m7771c("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m7771c("sizeAndRate.vCaps");
            return false;
        } else if (m7782a(videoCapabilities, i, i2, d)) {
            return true;
        } else {
            if (i >= i2 || !m7782a(videoCapabilities, i2, i, d)) {
                m7771c("sizeAndRate.support, " + i + "x" + i2 + "x" + d);
                return false;
            }
            m7773b("sizeAndRate.rotated, " + i + "x" + i2 + "x" + d);
            return true;
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    public Point m7785a(int i, int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14810c;
        if (codecCapabilities == null) {
            m7771c("align.caps");
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m7771c("align.vCaps");
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C4643i0.m6284a(i, widthAlignment) * widthAlignment, C4643i0.m6284a(i2, heightAlignment) * heightAlignment);
    }

    @TargetApi(21)
    /* renamed from: a */
    public boolean m7786a(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14810c;
        if (codecCapabilities == null) {
            m7771c("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m7771c("channelCount.aCaps");
            return false;
        } else if (m7778a(this.f14808a, this.f14809b, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        } else {
            m7771c("channelCount.support, " + i);
            return false;
        }
    }

    /* renamed from: a */
    public static int m7778a(String str, String str2, int i) {
        int i2;
        if (i > 1 || ((C4643i0.f16423a >= 26 && i > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i;
        }
        if ("audio/ac3".equals(str2)) {
            i2 = 6;
        } else {
            i2 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        C4646o.m6182d("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
        return i2;
    }

    /* renamed from: a */
    public static boolean m7783a(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C4643i0.f16423a >= 19 && m7775b(codecCapabilities);
    }

    @TargetApi(21)
    /* renamed from: a */
    public static boolean m7782a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        if (d == -1.0d || d <= 0.0d) {
            return videoCapabilities.isSizeSupported(i, i2);
        }
        return videoCapabilities.areSizeAndRateSupported(i, i2, d);
    }
}
