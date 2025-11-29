package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.mediacodec.a */
/* loaded from: classes.dex */
public final class MediaCodecInfo {

    /* renamed from: a */
    public static final String f15384a = "MediaCodecInfo";

    /* renamed from: b */
    public static final int f15385b = -1;

    /* renamed from: c */
    public final String f15386c;
    @Nullable

    /* renamed from: d */
    public final String f15387d;
    @Nullable

    /* renamed from: e */
    public final MediaCodecInfo.CodecCapabilities f15388e;

    /* renamed from: f */
    public final boolean f15389f;

    /* renamed from: g */
    public final boolean f15390g;

    /* renamed from: h */
    public final boolean f15391h;

    /* renamed from: i */
    public final boolean f15392i;

    /* renamed from: a */
    public static MediaCodecInfo m22565a(String str) {
        return new MediaCodecInfo(str, null, null, true, false, false);
    }

    /* renamed from: a */
    public static MediaCodecInfo m22563a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return new MediaCodecInfo(str, str2, codecCapabilities, false, false, false);
    }

    /* renamed from: a */
    public static MediaCodecInfo m22562a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        return new MediaCodecInfo(str, str2, codecCapabilities, false, z, z2);
    }

    private MediaCodecInfo(String str, @Nullable String str2, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        this.f15386c = (String) Assertions.m20406a(str);
        this.f15387d = str2;
        this.f15388e = codecCapabilities;
        this.f15392i = z;
        boolean z4 = true;
        this.f15389f = !z2 && codecCapabilities != null && m22567a(codecCapabilities);
        this.f15390g = codecCapabilities != null && m22557c(codecCapabilities);
        if (!z3 && (codecCapabilities == null || !m22553e(codecCapabilities))) {
            z4 = false;
        }
        this.f15391h = z4;
    }

    /* renamed from: a */
    public MediaCodecInfo.CodecProfileLevel[] m22571a() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f15388e;
        return (codecCapabilities == null || codecCapabilities.profileLevels == null) ? new MediaCodecInfo.CodecProfileLevel[0] : this.f15388e.profileLevels;
    }

    /* renamed from: b */
    public int m22561b() {
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        if (C2493ab.f18334a < 23 || (codecCapabilities = this.f15388e) == null) {
            return -1;
        }
        return m22551g(codecCapabilities);
    }

    /* renamed from: b */
    public boolean m22558b(String str) {
        String g;
        MediaCodecInfo.CodecProfileLevel[] a;
        if (str == null || this.f15387d == null || (g = MimeTypes.m20241g(str)) == null) {
            return true;
        }
        if (!this.f15387d.equals(g)) {
            m22556c("codec.mime " + str + ", " + g);
            return false;
        }
        Pair<Integer, Integer> a2 = MediaCodecUtil.m22585a(str);
        if (a2 == null) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m22571a()) {
            if (codecProfileLevel.profile == ((Integer) a2.first).intValue() && codecProfileLevel.level >= ((Integer) a2.second).intValue()) {
                return true;
            }
        }
        m22556c("codec.profileLevel, " + str + ", " + g);
        return false;
    }

    @TargetApi(21)
    /* renamed from: a */
    public boolean m22568a(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f15388e;
        if (codecCapabilities == null) {
            m22556c("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m22556c("sizeAndRate.vCaps");
            return false;
        } else if (m22566a(videoCapabilities, i, i2, d)) {
            return true;
        } else {
            if (i >= i2 || !m22566a(videoCapabilities, i2, i, d)) {
                m22556c("sizeAndRate.support, " + i + "x" + i2 + "x" + d);
                return false;
            }
            m22554d("sizeAndRate.rotated, " + i + "x" + i2 + "x" + d);
            return true;
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    public Point m22569a(int i, int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f15388e;
        if (codecCapabilities == null) {
            m22556c("align.caps");
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m22556c("align.vCaps");
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C2493ab.m20390a(i, widthAlignment) * widthAlignment, C2493ab.m20390a(i2, heightAlignment) * heightAlignment);
    }

    @TargetApi(21)
    /* renamed from: a */
    public boolean m22570a(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f15388e;
        if (codecCapabilities == null) {
            m22556c("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m22556c("sampleRate.aCaps");
            return false;
        } else if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        } else {
            m22556c("sampleRate.support, " + i);
            return false;
        }
    }

    @TargetApi(21)
    /* renamed from: b */
    public boolean m22560b(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f15388e;
        if (codecCapabilities == null) {
            m22556c("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m22556c("channelCount.aCaps");
            return false;
        } else if (m22564a(this.f15386c, this.f15387d, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        } else {
            m22556c("channelCount.support, " + i);
            return false;
        }
    }

    /* renamed from: c */
    private void m22556c(String str) {
        Log.d(f15384a, "NoSupport [" + str + "] [" + this.f15386c + ", " + this.f15387d + "] [" + C2493ab.f18338e + "]");
    }

    /* renamed from: d */
    private void m22554d(String str) {
        Log.d(f15384a, "AssumedSupport [" + str + "] [" + this.f15386c + ", " + this.f15387d + "] [" + C2493ab.f18338e + "]");
    }

    /* renamed from: a */
    private static int m22564a(String str, String str2, int i) {
        int i2;
        if (i > 1 || ((C2493ab.f18334a >= 26 && i > 0) || MimeTypes.f18446t.equals(str2) || MimeTypes.f18397I.equals(str2) || MimeTypes.f18398J.equals(str2) || MimeTypes.f18444r.equals(str2) || MimeTypes.f18395G.equals(str2) || MimeTypes.f18396H.equals(str2) || MimeTypes.f18449w.equals(str2) || MimeTypes.f18399K.equals(str2) || MimeTypes.f18450x.equals(str2) || MimeTypes.f18451y.equals(str2) || MimeTypes.f18401M.equals(str2))) {
            return i;
        }
        if (MimeTypes.f18452z.equals(str2)) {
            i2 = 6;
        } else {
            i2 = MimeTypes.f18389A.equals(str2) ? 16 : 30;
        }
        Log.w(f15384a, "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
        return i2;
    }

    /* renamed from: a */
    private static boolean m22567a(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2493ab.f18334a >= 19 && m22559b(codecCapabilities);
    }

    @TargetApi(19)
    /* renamed from: b */
    private static boolean m22559b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: c */
    private static boolean m22557c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2493ab.f18334a >= 21 && m22555d(codecCapabilities);
    }

    @TargetApi(21)
    /* renamed from: d */
    private static boolean m22555d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: e */
    private static boolean m22553e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2493ab.f18334a >= 21 && m22552f(codecCapabilities);
    }

    @TargetApi(21)
    /* renamed from: f */
    private static boolean m22552f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    @TargetApi(21)
    /* renamed from: a */
    private static boolean m22566a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        if (d == -1.0d || d <= 0.0d) {
            return videoCapabilities.isSizeSupported(i, i2);
        }
        return videoCapabilities.areSizeAndRateSupported(i, i2, d);
    }

    @TargetApi(23)
    /* renamed from: g */
    private static int m22551g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.getMaxSupportedInstances();
    }
}
