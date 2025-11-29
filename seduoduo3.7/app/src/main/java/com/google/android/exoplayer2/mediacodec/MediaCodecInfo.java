package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.lody.virtual.helper.memory.SKWinNTUtils;

/* loaded from: classes.dex */
public final class MediaCodecInfo {

    /* renamed from: a */
    public final String f16094a;

    /* renamed from: b */
    public final String f16095b;

    /* renamed from: c */
    public final String f16096c;
    @Nullable

    /* renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f16097d;

    /* renamed from: e */
    public final boolean f16098e;

    /* renamed from: f */
    public final boolean f16099f;

    /* renamed from: g */
    public final boolean f16100g;

    /* renamed from: h */
    public final boolean f16101h;

    /* renamed from: i */
    public final boolean f16102i;

    /* renamed from: j */
    public final boolean f16103j;

    /* renamed from: k */
    public final boolean f16104k;

    @VisibleForTesting
    public MediaCodecInfo(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Assertions.m25717a(str);
        this.f16094a = str;
        this.f16095b = str2;
        this.f16096c = str3;
        this.f16097d = codecCapabilities;
        this.f16101h = z;
        this.f16102i = z2;
        this.f16103j = z3;
        this.f16098e = z4;
        this.f16099f = z5;
        this.f16100g = z6;
        this.f16104k = MimeTypes.m25564n(str2);
    }

    /* renamed from: a */
    public static MediaCodecInfo m28648a(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new MediaCodecInfo(str, str2, str3, codecCapabilities, z, z2, z3, !z4 && codecCapabilities != null && m28645b(codecCapabilities) && !m28636e(str), codecCapabilities != null && m28635f(codecCapabilities), z5 || (codecCapabilities != null && m28639d(codecCapabilities)));
    }

    /* renamed from: d */
    public static boolean m28639d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f19577a >= 21 && m28637e(codecCapabilities);
    }

    /* renamed from: e */
    public static boolean m28637e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* renamed from: f */
    public static boolean m28635f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f19577a >= 21 && m28633g(codecCapabilities);
    }

    /* renamed from: g */
    public static boolean m28633g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: b */
    public boolean m28644b(Format format) throws MediaCodecUtil.DecoderQueryException {
        int i;
        boolean z = false;
        if (!m28652a(format)) {
            return false;
        }
        if (this.f16104k) {
            int i2 = format.f13937q;
            if (i2 <= 0 || (i = format.f13938r) <= 0) {
                return true;
            }
            if (Util.f19577a >= 21) {
                return m28656a(i2, i, format.f13939s);
            }
            if (i2 * i <= MediaCodecUtil.m28548b()) {
                z = true;
            }
            if (!z) {
                int i3 = format.f13937q;
                int i4 = format.f13938r;
                StringBuilder sb = new StringBuilder(40);
                sb.append("legacyFrameSize, ");
                sb.append(i3);
                sb.append("x");
                sb.append(i4);
                m28643b(sb.toString());
            }
            return z;
        }
        if (Util.f19577a >= 21) {
            int i5 = format.f13946z;
            if (i5 != -1 && !m28646b(i5)) {
                return false;
            }
            int i6 = format.f13945y;
            if (i6 != -1 && !m28658a(i6)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public boolean m28641c(Format format) {
        if (this.f16104k) {
            return this.f16098e;
        }
        Pair<Integer, Integer> a = MediaCodecUtil.m28560a(format);
        return a != null && ((Integer) a.first).intValue() == 42;
    }

    public String toString() {
        return this.f16094a;
    }

    /* renamed from: d */
    public static boolean m28638d(String str) {
        return Util.f19580d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* renamed from: e */
    public static boolean m28636e(String str) {
        return Util.f19577a <= 22 && ("ODROID-XU3".equals(Util.f19580d) || "Nexus 10".equals(Util.f19580d)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str));
    }

    /* renamed from: f */
    public static final boolean m28634f(String str) {
        return !"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Util.f19578b);
    }

    /* renamed from: c */
    public static boolean m28642c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: c */
    public static boolean m28640c(String str) {
        return "audio/opus".equals(str);
    }

    /* renamed from: a */
    public MediaCodecInfo.CodecProfileLevel[] m28659a() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f16097d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* renamed from: a */
    public boolean m28652a(Format format) {
        String c;
        String str = format.f13929i;
        if (str == null || this.f16095b == null || (c = MimeTypes.m25577c(str)) == null) {
            return true;
        }
        if (!this.f16095b.equals(c)) {
            String str2 = format.f13929i;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 13 + String.valueOf(c).length());
            sb.append("codec.mime ");
            sb.append(str2);
            sb.append(", ");
            sb.append(c);
            m28643b(sb.toString());
            return false;
        }
        Pair<Integer, Integer> a = MediaCodecUtil.m28560a(format);
        if (a == null) {
            return true;
        }
        int intValue = ((Integer) a.first).intValue();
        int intValue2 = ((Integer) a.second).intValue();
        if (!(this.f16104k || intValue == 42)) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] a2 = m28659a();
        if (Util.f19577a <= 23 && "video/x-vnd.on2.vp9".equals(this.f16095b) && a2.length == 0) {
            a2 = m28655a(this.f16097d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : a2) {
            if (codecProfileLevel.profile == intValue && codecProfileLevel.level >= intValue2) {
                return true;
            }
        }
        String str3 = format.f13929i;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 22 + String.valueOf(c).length());
        sb2.append("codec.profileLevel, ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(c);
        m28643b(sb2.toString());
        return false;
    }

    /* renamed from: b */
    public boolean m28647b() {
        if (Util.f19577a >= 29 && "video/x-vnd.on2.vp9".equals(this.f16095b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m28659a()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m28646b(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f16097d;
        if (codecCapabilities == null) {
            m28643b("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m28643b("sampleRate.aCaps");
            return false;
        } else if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        } else {
            StringBuilder sb = new StringBuilder(31);
            sb.append("sampleRate.support, ");
            sb.append(i);
            m28643b(sb.toString());
            return false;
        }
    }

    /* renamed from: b */
    public final void m28643b(String str) {
        String str2 = this.f16094a;
        String str3 = this.f16095b;
        String str4 = Util.f19581e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append("NoSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append("] [");
        sb.append(str4);
        sb.append("]");
        Log.m25600a("MediaCodecInfo", sb.toString());
    }

    /* renamed from: b */
    public static boolean m28645b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f19577a >= 19 && m28642c(codecCapabilities);
    }

    /* renamed from: a */
    public DecoderReuseEvaluation m28651a(Format format, Format format2) {
        int i = !Util.m25334a((Object) format.f13932l, (Object) format2.f13932l) ? 8 : 0;
        if (this.f16104k) {
            if (format.f13940t != format2.f13940t) {
                i |= 1024;
            }
            if (!this.f16098e && !(format.f13937q == format2.f13937q && format.f13938r == format2.f13938r)) {
                i |= 512;
            }
            if (!Util.m25334a(format.f13944x, format2.f13944x)) {
                i |= 2048;
            }
            if (m28638d(this.f16094a) && !format.m30540a(format2)) {
                i |= 2;
            }
            if (i == 0) {
                return new DecoderReuseEvaluation(this.f16094a, format, format2, format.m30540a(format2) ? 3 : 2, 0);
            }
        } else {
            if (format.f13945y != format2.f13945y) {
                i |= 4096;
            }
            if (format.f13946z != format2.f13946z) {
                i |= 8192;
            }
            if (format.f13915A != format2.f13915A) {
                i |= SKWinNTUtils.MEM_DECOMMIT;
            }
            if (i == 0 && "audio/mp4a-latm".equals(this.f16095b)) {
                Pair<Integer, Integer> a = MediaCodecUtil.m28560a(format);
                Pair<Integer, Integer> a2 = MediaCodecUtil.m28560a(format2);
                if (!(a == null || a2 == null)) {
                    int intValue = ((Integer) a.first).intValue();
                    int intValue2 = ((Integer) a2.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new DecoderReuseEvaluation(this.f16094a, format, format2, 3, 0);
                    }
                }
            }
            if (!format.m30540a(format2)) {
                i |= 32;
            }
            if (m28640c(this.f16095b)) {
                i |= 2;
            }
            if (i == 0) {
                return new DecoderReuseEvaluation(this.f16094a, format, format2, 1, 0);
            }
        }
        return new DecoderReuseEvaluation(this.f16094a, format, format2, 0, i);
    }

    /* renamed from: a */
    public boolean m28656a(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f16097d;
        if (codecCapabilities == null) {
            m28643b("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m28643b("sizeAndRate.vCaps");
            return false;
        } else if (m28653a(videoCapabilities, i, i2, d)) {
            return true;
        } else {
            if (i >= i2 || !m28634f(this.f16094a) || !m28653a(videoCapabilities, i2, i, d)) {
                StringBuilder sb = new StringBuilder(69);
                sb.append("sizeAndRate.support, ");
                sb.append(i);
                sb.append("x");
                sb.append(i2);
                sb.append("x");
                sb.append(d);
                m28643b(sb.toString());
                return false;
            }
            StringBuilder sb2 = new StringBuilder(69);
            sb2.append("sizeAndRate.rotated, ");
            sb2.append(i);
            sb2.append("x");
            sb2.append(i2);
            sb2.append("x");
            sb2.append(d);
            m28650a(sb2.toString());
            return true;
        }
    }

    @Nullable
    /* renamed from: a */
    public Point m28657a(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f16097d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m28654a(videoCapabilities, i, i2);
    }

    /* renamed from: a */
    public boolean m28658a(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f16097d;
        if (codecCapabilities == null) {
            m28643b("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m28643b("channelCount.aCaps");
            return false;
        } else if (m28649a(this.f16094a, this.f16095b, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        } else {
            StringBuilder sb = new StringBuilder(33);
            sb.append("channelCount.support, ");
            sb.append(i);
            m28643b(sb.toString());
            return false;
        }
    }

    /* renamed from: a */
    public final void m28650a(String str) {
        String str2 = this.f16094a;
        String str3 = this.f16095b;
        String str4 = Util.f19581e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append("AssumedSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append("] [");
        sb.append(str4);
        sb.append("]");
        Log.m25600a("MediaCodecInfo", sb.toString());
    }

    /* renamed from: a */
    public static int m28649a(String str, String str2, int i) {
        int i2;
        if (i > 1 || ((Util.f19577a >= 26 && i > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i;
        }
        if ("audio/ac3".equals(str2)) {
            i2 = 6;
        } else {
            i2 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
        sb.append("AssumedMaxChannelAdjustment: ");
        sb.append(str);
        sb.append(", [");
        sb.append(i);
        sb.append(" to ");
        sb.append(i2);
        sb.append("]");
        Log.m25592d("MediaCodecInfo", sb.toString());
        return i2;
    }

    /* renamed from: a */
    public static boolean m28653a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point a = m28654a(videoCapabilities, i, i2);
        int i3 = a.x;
        int i4 = a.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        return videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* renamed from: a */
    public static Point m28654a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(Util.m25362a(i, widthAlignment) * widthAlignment, Util.m25362a(i2, heightAlignment) * heightAlignment);
    }

    /* renamed from: a */
    public static MediaCodecInfo.CodecProfileLevel[] m28655a(@Nullable MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int intValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
        int i = intValue >= 180000000 ? 1024 : intValue >= 120000000 ? 512 : intValue >= 60000000 ? 256 : intValue >= 30000000 ? 128 : intValue >= 18000000 ? 64 : intValue >= 12000000 ? 32 : intValue >= 7200000 ? 16 : intValue >= 3600000 ? 8 : intValue >= 1800000 ? 4 : intValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }
}
