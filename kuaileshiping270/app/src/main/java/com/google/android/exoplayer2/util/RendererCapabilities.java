package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;

/* renamed from: com.google.android.exoplayer2.util.li */
/* loaded from: classes6.dex */
public final /* synthetic */ class RendererCapabilities {
    public static int OooO00o(int i) {
        return OooO0O0(i, 0, 0);
    }

    @SuppressLint({"WrongConstant"})
    public static int OooO0O0(int i, int i2, int i3) {
        return i | i2 | i3;
    }

    @SuppressLint({"WrongConstant"})
    public static int OooO0OO(int i) {
        return i & 24;
    }

    @SuppressLint({"WrongConstant"})
    public static int OooO0Oo(int i) {
        return i & 7;
    }

    @SuppressLint({"WrongConstant"})
    public static int OooO0o(int i) {
        return i & 32;
    }

    public static String OooO0o0(int i) {
        if (i == 0) {
            return HlsPlaylistParser.BOOLEAN_FALSE;
        }
        if (i == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i == 4) {
            return HlsPlaylistParser.BOOLEAN_TRUE;
        }
        throw new IllegalStateException();
    }
}
