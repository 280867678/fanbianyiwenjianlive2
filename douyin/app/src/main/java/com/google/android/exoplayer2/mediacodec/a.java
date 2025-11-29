package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;

/* compiled from: MediaCodecInfo.java */
@TargetApi(16)
/* loaded from: classes.dex */
public final class a {
    public static final String h = "MediaCodecInfo";
    public static final int i = -1;

    /* renamed from: a  reason: collision with root package name */
    public final String f4956a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f4957b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f4958c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f4959d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    private a(String str, @Nullable String str2, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        this.f4956a = (String) com.google.android.exoplayer2.util.a.a(str);
        this.f4957b = str2;
        this.f4958c = codecCapabilities;
        this.g = z;
        boolean z4 = true;
        this.f4959d = !z2 && codecCapabilities != null && b(codecCapabilities);
        this.e = codecCapabilities != null && f(codecCapabilities);
        if (!z3 && (codecCapabilities == null || !d(codecCapabilities))) {
            z4 = false;
        }
        this.f = z4;
    }

    public static a a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return new a(str, str2, codecCapabilities, false, false, false);
    }

    private void c(String str) {
        Log.d(h, "NoSupport [" + str + "] [" + this.f4956a + ", " + this.f4957b + "] [" + b0.e + "]");
    }

    public static a d(String str) {
        return new a(str, null, null, true, false, false);
    }

    @TargetApi(21)
    private static boolean e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return b0.f5637a >= 21 && g(codecCapabilities);
    }

    @TargetApi(21)
    private static boolean g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    public MediaCodecInfo.CodecProfileLevel[] b() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4958c;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public static a a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        return new a(str, str2, codecCapabilities, false, z, z2);
    }

    @TargetApi(19)
    private static boolean c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private static boolean d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return b0.f5637a >= 21 && e(codecCapabilities);
    }

    @TargetApi(21)
    public boolean b(int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4958c;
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

    public int a() {
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        if (b0.f5637a < 23 || (codecCapabilities = this.f4958c) == null) {
            return -1;
        }
        return a(codecCapabilities);
    }

    public boolean a(String str) {
        String d2;
        MediaCodecInfo.CodecProfileLevel[] b2;
        if (str == null || this.f4957b == null || (d2 = n.d(str)) == null) {
            return true;
        }
        if (!this.f4957b.equals(d2)) {
            c("codec.mime " + str + ", " + d2);
            return false;
        }
        Pair<Integer, Integer> b3 = MediaCodecUtil.b(str);
        if (b3 == null) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : b()) {
            if (codecProfileLevel.profile == ((Integer) b3.first).intValue() && codecProfileLevel.level >= ((Integer) b3.second).intValue()) {
                return true;
            }
        }
        c("codec.profileLevel, " + str + ", " + d2);
        return false;
    }

    private void b(String str) {
        Log.d(h, "AssumedSupport [" + str + "] [" + this.f4956a + ", " + this.f4957b + "] [" + b0.e + "]");
    }

    private static boolean b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return b0.f5637a >= 19 && c(codecCapabilities);
    }

    @TargetApi(21)
    public boolean a(int i2, int i3, double d2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4958c;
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
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4958c;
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
        return new Point(b0.a(i2, widthAlignment) * widthAlignment, b0.a(i3, heightAlignment) * heightAlignment);
    }

    @TargetApi(21)
    public boolean a(int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4958c;
        if (codecCapabilities == null) {
            c("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            c("channelCount.aCaps");
            return false;
        } else if (a(this.f4956a, this.f4957b, audioCapabilities.getMaxInputChannelCount()) >= i2) {
            return true;
        } else {
            c("channelCount.support, " + i2);
            return false;
        }
    }

    private static int a(String str, String str2, int i2) {
        int i3;
        if (i2 > 1 || ((b0.f5637a >= 26 && i2 > 0) || n.t.equals(str2) || n.I.equals(str2) || n.J.equals(str2) || n.r.equals(str2) || n.G.equals(str2) || n.H.equals(str2) || n.w.equals(str2) || n.K.equals(str2) || n.x.equals(str2) || n.y.equals(str2) || n.M.equals(str2))) {
            return i2;
        }
        if (n.z.equals(str2)) {
            i3 = 6;
        } else {
            i3 = n.A.equals(str2) ? 16 : 30;
        }
        Log.w(h, "AssumedMaxChannelAdjustment: " + str + ", [" + i2 + " to " + i3 + "]");
        return i3;
    }

    @TargetApi(21)
    private static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d2) {
        if (d2 == -1.0d || d2 <= 0.0d) {
            return videoCapabilities.isSizeSupported(i2, i3);
        }
        return videoCapabilities.areSizeAndRateSupported(i2, i3, d2);
    }

    @TargetApi(23)
    private static int a(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.getMaxSupportedInstances();
    }
}
