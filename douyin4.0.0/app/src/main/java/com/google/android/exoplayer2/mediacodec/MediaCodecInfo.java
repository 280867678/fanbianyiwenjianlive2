package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.mediacodec.a */
/* loaded from: classes.dex */
public final class MediaCodecInfo {

    /* renamed from: a */
    public static final String f17410a = "MediaCodecInfo";

    /* renamed from: b */
    public static final int f17411b = -1;

    /* renamed from: c */
    public final String f17412c;
    @Nullable

    /* renamed from: d */
    public final String f17413d;
    @Nullable

    /* renamed from: e */
    public final MediaCodecInfo.CodecCapabilities f17414e;

    /* renamed from: f */
    public final boolean f17415f;

    /* renamed from: g */
    public final boolean f17416g;

    /* renamed from: h */
    public final boolean f17417h;

    /* renamed from: i */
    public final boolean f17418i;

    /* renamed from: a */
    public static MediaCodecInfo m25150a(String str) {
        return new MediaCodecInfo(str, null, null, true, false, false);
    }

    /* renamed from: a */
    public static MediaCodecInfo m25148a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return new MediaCodecInfo(str, str2, codecCapabilities, false, false, false);
    }

    /* renamed from: a */
    public static MediaCodecInfo m25147a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        return new MediaCodecInfo(str, str2, codecCapabilities, false, z, z2);
    }

    private MediaCodecInfo(String str, @Nullable String str2, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        this.f17412c = (String) Assertions.m22991a(str);
        this.f17413d = str2;
        this.f17414e = codecCapabilities;
        this.f17418i = z;
        boolean z4 = true;
        this.f17415f = !z2 && codecCapabilities != null && m25152a(codecCapabilities);
        this.f17416g = codecCapabilities != null && m25142c(codecCapabilities);
        if (!z3 && (codecCapabilities == null || !m25138e(codecCapabilities))) {
            z4 = false;
        }
        this.f17417h = z4;
    }

    /* renamed from: a */
    public MediaCodecInfo.CodecProfileLevel[] m25156a() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17414e;
        return (codecCapabilities == null || codecCapabilities.profileLevels == null) ? new MediaCodecInfo.CodecProfileLevel[0] : this.f17414e.profileLevels;
    }

    /* renamed from: b */
    public int m25146b() {
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        if (C2855ab.f20360a < 23 || (codecCapabilities = this.f17414e) == null) {
            return -1;
        }
        return m25136g(codecCapabilities);
    }

    /* renamed from: b */
    public boolean m25143b(String str) {
        String g;
        MediaCodecInfo.CodecProfileLevel[] a;
        if (str == null || this.f17413d == null || (g = MimeTypes.m22826g(str)) == null) {
            return true;
        }
        if (!this.f17413d.equals(g)) {
            m25141c("codec.mime " + str + ", " + g);
            return false;
        }
        Pair<Integer, Integer> a2 = MediaCodecUtil.m25170a(str);
        if (a2 == null) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m25156a()) {
            if (codecProfileLevel.profile == ((Integer) a2.first).intValue() && codecProfileLevel.level >= ((Integer) a2.second).intValue()) {
                return true;
            }
        }
        m25141c("codec.profileLevel, " + str + ", " + g);
        return false;
    }

    @TargetApi(21)
    /* renamed from: a */
    public boolean m25153a(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17414e;
        if (codecCapabilities == null) {
            m25141c("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m25141c("sizeAndRate.vCaps");
            return false;
        } else if (m25151a(videoCapabilities, i, i2, d)) {
            return true;
        } else {
            if (i >= i2 || !m25151a(videoCapabilities, i2, i, d)) {
                m25141c("sizeAndRate.support, " + i + "x" + i2 + "x" + d);
                return false;
            }
            m25139d("sizeAndRate.rotated, " + i + "x" + i2 + "x" + d);
            return true;
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    public Point m25154a(int i, int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17414e;
        if (codecCapabilities == null) {
            m25141c("align.caps");
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m25141c("align.vCaps");
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C2855ab.m22975a(i, widthAlignment) * widthAlignment, C2855ab.m22975a(i2, heightAlignment) * heightAlignment);
    }

    @TargetApi(21)
    /* renamed from: a */
    public boolean m25155a(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17414e;
        if (codecCapabilities == null) {
            m25141c("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m25141c("sampleRate.aCaps");
            return false;
        } else if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        } else {
            m25141c("sampleRate.support, " + i);
            return false;
        }
    }

    @TargetApi(21)
    /* renamed from: b */
    public boolean m25145b(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17414e;
        if (codecCapabilities == null) {
            m25141c("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m25141c("channelCount.aCaps");
            return false;
        } else if (m25149a(this.f17412c, this.f17413d, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        } else {
            m25141c("channelCount.support, " + i);
            return false;
        }
    }

    /* renamed from: c */
    private void m25141c(String str) {
        Log.d(f17410a, "NoSupport [" + str + "] [" + this.f17412c + ", " + this.f17413d + "] [" + C2855ab.f20364e + "]");
    }

    /* renamed from: d */
    private void m25139d(String str) {
        Log.d(f17410a, "AssumedSupport [" + str + "] [" + this.f17412c + ", " + this.f17413d + "] [" + C2855ab.f20364e + "]");
    }

    /* renamed from: a */
    private static int m25149a(String str, String str2, int i) {
        int i2;
        if (i > 1 || ((C2855ab.f20360a >= 26 && i > 0) || MimeTypes.f20472t.equals(str2) || MimeTypes.f20423I.equals(str2) || MimeTypes.f20424J.equals(str2) || MimeTypes.f20470r.equals(str2) || MimeTypes.f20421G.equals(str2) || MimeTypes.f20422H.equals(str2) || MimeTypes.f20475w.equals(str2) || MimeTypes.f20425K.equals(str2) || MimeTypes.f20476x.equals(str2) || MimeTypes.f20477y.equals(str2) || MimeTypes.f20427M.equals(str2))) {
            return i;
        }
        if (MimeTypes.f20478z.equals(str2)) {
            i2 = 6;
        } else {
            i2 = MimeTypes.f20415A.equals(str2) ? 16 : 30;
        }
        Log.w(f17410a, "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
        return i2;
    }

    /* renamed from: a */
    private static boolean m25152a(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2855ab.f20360a >= 19 && m25144b(codecCapabilities);
    }

    @TargetApi(19)
    /* renamed from: b */
    private static boolean m25144b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: c */
    private static boolean m25142c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2855ab.f20360a >= 21 && m25140d(codecCapabilities);
    }

    @TargetApi(21)
    /* renamed from: d */
    private static boolean m25140d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: e */
    private static boolean m25138e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2855ab.f20360a >= 21 && m25137f(codecCapabilities);
    }

    @TargetApi(21)
    /* renamed from: f */
    private static boolean m25137f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    @TargetApi(21)
    /* renamed from: a */
    private static boolean m25151a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        if (d == -1.0d || d <= 0.0d) {
            return videoCapabilities.isSizeSupported(i, i2);
        }
        return videoCapabilities.areSizeAndRateSupported(i, i2, d);
    }

    @TargetApi(23)
    /* renamed from: g */
    private static int m25136g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.getMaxSupportedInstances();
    }
}
