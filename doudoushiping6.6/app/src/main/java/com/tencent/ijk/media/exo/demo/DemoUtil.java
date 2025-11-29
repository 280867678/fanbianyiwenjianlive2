package com.tencent.ijk.media.exo.demo;

import android.text.TextUtils;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.C6828n;
import java.util.Locale;

/* loaded from: classes5.dex */
final class DemoUtil {
    public static String buildTrackName(Format format) {
        String str;
        if (C6828n.m47654b(format.f17199h)) {
            str = joinWithSeparator(joinWithSeparator(joinWithSeparator(buildResolutionString(format), buildBitrateString(format)), buildTrackIdString(format)), buildSampleMimeTypeString(format));
        } else if (C6828n.m47656a(format.f17199h)) {
            str = joinWithSeparator(joinWithSeparator(joinWithSeparator(joinWithSeparator(buildLanguageString(format), buildAudioPropertyString(format)), buildBitrateString(format)), buildTrackIdString(format)), buildSampleMimeTypeString(format));
        } else {
            str = joinWithSeparator(joinWithSeparator(joinWithSeparator(buildLanguageString(format), buildBitrateString(format)), buildTrackIdString(format)), buildSampleMimeTypeString(format));
        }
        return str.length() == 0 ? "unknown" : str;
    }

    private static String buildResolutionString(Format format) {
        if (format.f17204m == -1 || format.f17205n == -1) {
            return "";
        }
        return format.f17204m + "x" + format.f17205n;
    }

    private static String buildAudioPropertyString(Format format) {
        if (format.f17212u == -1 || format.f17213v == -1) {
            return "";
        }
        return format.f17212u + "ch, " + format.f17213v + "Hz";
    }

    private static String buildLanguageString(Format format) {
        return (TextUtils.isEmpty(format.f17191A) || C6011c.f17734ar.equals(format.f17191A)) ? "" : format.f17191A;
    }

    private static String buildBitrateString(Format format) {
        return format.f17195d == -1 ? "" : String.format(Locale.US, "%.2fMbit", Float.valueOf(format.f17195d / 1000000.0f));
    }

    private static String joinWithSeparator(String str, String str2) {
        if (str.length() == 0) {
            return str2;
        }
        if (str2.length() == 0) {
            return str;
        }
        return str + ", " + str2;
    }

    private static String buildTrackIdString(Format format) {
        if (format.f17194c == null) {
            return "";
        }
        return "id:" + format.f17194c;
    }

    private static String buildSampleMimeTypeString(Format format) {
        return format.f17199h == null ? "" : format.f17199h;
    }

    private DemoUtil() {
    }
}
