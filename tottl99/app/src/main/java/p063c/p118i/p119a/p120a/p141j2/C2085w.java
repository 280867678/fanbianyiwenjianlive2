package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaFormat;
import com.google.android.exoplayer2.video.C4591k;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: c.i.a.a.j2.w */
/* loaded from: classes.dex */
public final class C2085w {
    /* renamed from: a */
    public static void m10154a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* renamed from: b */
    public static void m10155b(MediaFormat mediaFormat, C4591k c4591k) {
        if (c4591k != null) {
            m10157d(mediaFormat, "color-transfer", c4591k.f17687c);
            m10157d(mediaFormat, "color-standard", c4591k.f17685a);
            m10157d(mediaFormat, "color-range", c4591k.f17686b);
            m10154a(mediaFormat, "hdr-static-info", c4591k.f17688d);
        }
    }

    /* renamed from: c */
    public static void m10156c(MediaFormat mediaFormat, String str, float f) {
        if (f != -1.0f) {
            mediaFormat.setFloat(str, f);
        }
    }

    /* renamed from: d */
    public static void m10157d(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    /* renamed from: e */
    public static void m10158e(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i = 0; i < list.size(); i++) {
            StringBuilder sb = new StringBuilder(15);
            sb.append("csd-");
            sb.append(i);
            mediaFormat.setByteBuffer(sb.toString(), ByteBuffer.wrap(list.get(i)));
        }
    }
}
