package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.mediacodec.a */
/* loaded from: classes4.dex */
public final class C6262a {

    /* renamed from: a */
    public static final String f19537a = "MediaCodecInfo";

    /* renamed from: b */
    public static final int f19538b = -1;

    /* renamed from: c */
    public final String f19539c;
    @AbstractC0209ag

    /* renamed from: d */
    public final String f19540d;
    @AbstractC0209ag

    /* renamed from: e */
    public final MediaCodecInfo.CodecCapabilities f19541e;

    /* renamed from: f */
    public final boolean f19542f;

    /* renamed from: g */
    public final boolean f19543g;

    /* renamed from: h */
    public final boolean f19544h;

    /* renamed from: i */
    public final boolean f19545i;

    /* renamed from: a */
    public static C6262a m49966a(String str) {
        return new C6262a(str, null, null, true, false, false);
    }

    /* renamed from: a */
    public static C6262a m49964a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return new C6262a(str, str2, codecCapabilities, false, false, false);
    }

    /* renamed from: a */
    public static C6262a m49963a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        return new C6262a(str, str2, codecCapabilities, false, z, z2);
    }

    private C6262a(String str, @AbstractC0209ag String str2, @AbstractC0209ag MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        this.f19539c = (String) C6808a.m47828a(str);
        this.f19540d = str2;
        this.f19541e = codecCapabilities;
        this.f19545i = z;
        boolean z4 = true;
        this.f19542f = !z2 && codecCapabilities != null && m49968a(codecCapabilities);
        this.f19543g = codecCapabilities != null && m49958c(codecCapabilities);
        if (!z3 && (codecCapabilities == null || !m49954e(codecCapabilities))) {
            z4 = false;
        }
        this.f19544h = z4;
    }

    /* renamed from: a */
    public MediaCodecInfo.CodecProfileLevel[] m49972a() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f19541e;
        return (codecCapabilities == null || codecCapabilities.profileLevels == null) ? new MediaCodecInfo.CodecProfileLevel[0] : this.f19541e.profileLevels;
    }

    /* renamed from: b */
    public int m49962b() {
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        if (C6812ad.f22479a < 23 || (codecCapabilities = this.f19541e) == null) {
            return -1;
        }
        return m49952g(codecCapabilities);
    }

    /* renamed from: b */
    public boolean m49959b(String str) {
        String g;
        MediaCodecInfo.CodecProfileLevel[] a;
        if (str == null || this.f19540d == null || (g = C6828n.m47649g(str)) == null) {
            return true;
        }
        if (!this.f19540d.equals(g)) {
            m49957c("codec.mime " + str + ", " + g);
            return false;
        }
        Pair<Integer, Integer> a2 = MediaCodecUtil.m49986a(str);
        if (a2 == null) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m49972a()) {
            if (codecProfileLevel.profile == ((Integer) a2.first).intValue() && codecProfileLevel.level >= ((Integer) a2.second).intValue()) {
                return true;
            }
        }
        m49957c("codec.profileLevel, " + str + ", " + g);
        return false;
    }

    @TargetApi(21)
    /* renamed from: a */
    public boolean m49969a(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f19541e;
        if (codecCapabilities == null) {
            m49957c("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m49957c("sizeAndRate.vCaps");
            return false;
        } else if (m49967a(videoCapabilities, i, i2, d)) {
            return true;
        } else {
            if (i >= i2 || !m49967a(videoCapabilities, i2, i, d)) {
                m49957c("sizeAndRate.support, " + i + "x" + i2 + "x" + d);
                return false;
            }
            m49955d("sizeAndRate.rotated, " + i + "x" + i2 + "x" + d);
            return true;
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    public Point m49970a(int i, int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f19541e;
        if (codecCapabilities == null) {
            m49957c("align.caps");
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m49957c("align.vCaps");
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C6812ad.m47798a(i, widthAlignment) * widthAlignment, C6812ad.m47798a(i2, heightAlignment) * heightAlignment);
    }

    @TargetApi(21)
    /* renamed from: a */
    public boolean m49971a(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f19541e;
        if (codecCapabilities == null) {
            m49957c("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m49957c("sampleRate.aCaps");
            return false;
        } else if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        } else {
            m49957c("sampleRate.support, " + i);
            return false;
        }
    }

    @TargetApi(21)
    /* renamed from: b */
    public boolean m49961b(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f19541e;
        if (codecCapabilities == null) {
            m49957c("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m49957c("channelCount.aCaps");
            return false;
        } else if (m49965a(this.f19539c, this.f19540d, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        } else {
            m49957c("channelCount.support, " + i);
            return false;
        }
    }

    /* renamed from: c */
    private void m49957c(String str) {
        Log.d(f19537a, "NoSupport [" + str + "] [" + this.f19539c + ", " + this.f19540d + "] [" + C6812ad.f22483e + "]");
    }

    /* renamed from: d */
    private void m49955d(String str) {
        Log.d(f19537a, "AssumedSupport [" + str + "] [" + this.f19539c + ", " + this.f19540d + "] [" + C6812ad.f22483e + "]");
    }

    /* renamed from: a */
    private static int m49965a(String str, String str2, int i) {
        int i2;
        if (i > 1 || ((C6812ad.f22479a >= 26 && i > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || C6828n.f22543J.equals(str2) || C6828n.f22589r.equals(str2) || C6828n.f22540G.equals(str2) || C6828n.f22541H.equals(str2) || C6828n.f22594w.equals(str2) || C6828n.f22544K.equals(str2) || C6828n.f22595x.equals(str2) || C6828n.f22596y.equals(str2) || C6828n.f22546M.equals(str2))) {
            return i;
        }
        if (C6828n.f22597z.equals(str2)) {
            i2 = 6;
        } else {
            i2 = C6828n.f22534A.equals(str2) ? 16 : 30;
        }
        Log.w(f19537a, "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
        return i2;
    }

    /* renamed from: a */
    private static boolean m49968a(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C6812ad.f22479a >= 19 && m49960b(codecCapabilities);
    }

    @TargetApi(19)
    /* renamed from: b */
    private static boolean m49960b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: c */
    private static boolean m49958c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C6812ad.f22479a >= 21 && m49956d(codecCapabilities);
    }

    @TargetApi(21)
    /* renamed from: d */
    private static boolean m49956d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: e */
    private static boolean m49954e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C6812ad.f22479a >= 21 && m49953f(codecCapabilities);
    }

    @TargetApi(21)
    /* renamed from: f */
    private static boolean m49953f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    @TargetApi(21)
    /* renamed from: a */
    private static boolean m49967a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        if (d == -1.0d || d <= 0.0d) {
            return videoCapabilities.isSizeSupported(i, i2);
        }
        return videoCapabilities.areSizeAndRateSupported(i, i2, d);
    }

    @TargetApi(23)
    /* renamed from: g */
    private static int m49952g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.getMaxSupportedInstances();
    }
}
