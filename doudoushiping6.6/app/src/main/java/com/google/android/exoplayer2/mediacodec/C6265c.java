package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.video.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.mediacodec.c */
/* loaded from: classes4.dex */
public final class C6265c {
    private C6265c() {
    }

    /* renamed from: a */
    public static void m49946a(MediaFormat mediaFormat, String str, String str2) {
        mediaFormat.setString(str, str2);
    }

    /* renamed from: a */
    public static void m49944a(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer("csd-" + i, ByteBuffer.wrap(list.get(i)));
        }
    }

    /* renamed from: a */
    public static void m49947a(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    /* renamed from: a */
    public static void m49948a(MediaFormat mediaFormat, String str, float f) {
        if (f != -1.0f) {
            mediaFormat.setFloat(str, f);
        }
    }

    /* renamed from: a */
    public static void m49945a(MediaFormat mediaFormat, String str, @AbstractC0209ag byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* renamed from: a */
    public static void m49949a(MediaFormat mediaFormat, @AbstractC0209ag ColorInfo colorInfo) {
        if (colorInfo != null) {
            m49947a(mediaFormat, "color-transfer", colorInfo.f22673c);
            m49947a(mediaFormat, "color-standard", colorInfo.f22671a);
            m49947a(mediaFormat, "color-range", colorInfo.f22672b);
            m49945a(mediaFormat, "hdr-static-info", colorInfo.f22674d);
        }
    }
}
