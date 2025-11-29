package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaFormat;
import com.google.android.exoplayer2.video.C4613k;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: c.i.a.a.j2.w */
/* loaded from: classes.dex */
public final class C2103w {
    /* renamed from: a */
    public static void m18680a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* renamed from: b */
    public static void m18679b(MediaFormat mediaFormat, C4613k c4613k) {
        if (c4613k != null) {
            m18677d(mediaFormat, "color-transfer", c4613k.f17700c);
            m18677d(mediaFormat, "color-standard", c4613k.f17698a);
            m18677d(mediaFormat, "color-range", c4613k.f17699b);
            m18680a(mediaFormat, "hdr-static-info", c4613k.f17701d);
        }
    }

    /* renamed from: c */
    public static void m18678c(MediaFormat mediaFormat, String str, float f) {
        if (f != -1.0f) {
            mediaFormat.setFloat(str, f);
        }
    }

    /* renamed from: d */
    public static void m18677d(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    /* renamed from: e */
    public static void m18676e(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i = 0; i < list.size(); i++) {
            StringBuilder sb = new StringBuilder(15);
            sb.append("csd-");
            sb.append(i);
            mediaFormat.setByteBuffer(sb.toString(), ByteBuffer.wrap(list.get(i)));
        }
    }
}
