package p067e.p170j.p171a.p172a.p189n0;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.video.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

@TargetApi(16)
/* renamed from: e.j.a.a.n0.c */
/* loaded from: classes.dex */
public final class MediaFormatUtil {
    /* renamed from: a */
    public static void m7760a(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer("csd-" + i, ByteBuffer.wrap(list.get(i)));
        }
    }

    /* renamed from: a */
    public static void m7762a(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    /* renamed from: a */
    public static void m7763a(MediaFormat mediaFormat, String str, float f) {
        if (f != -1.0f) {
            mediaFormat.setFloat(str, f);
        }
    }

    /* renamed from: a */
    public static void m7761a(MediaFormat mediaFormat, String str, @Nullable byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* renamed from: a */
    public static void m7764a(MediaFormat mediaFormat, @Nullable ColorInfo colorInfo) {
        if (colorInfo != null) {
            m7762a(mediaFormat, "color-transfer", colorInfo.f3816d);
            m7762a(mediaFormat, "color-standard", colorInfo.f3814b);
            m7762a(mediaFormat, "color-range", colorInfo.f3815c);
            m7761a(mediaFormat, "hdr-static-info", colorInfo.f3817e);
        }
    }
}
