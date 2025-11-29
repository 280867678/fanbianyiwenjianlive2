package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class RtpUtils {
    /* renamed from: a */
    public static DataSpec m27282a(int i) {
        return new DataSpec(Uri.parse(Util.m25329a("%s:%d", "rtp://0.0.0.0", Integer.valueOf(i))));
    }
}
