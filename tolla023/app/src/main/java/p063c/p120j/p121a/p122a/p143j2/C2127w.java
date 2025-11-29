package p063c.p120j.p121a.p122a.p143j2;

import android.media.MediaFormat;
import com.google.android.exoplayer2.video.C4686k;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: c.j.a.a.j2.w */
/* loaded from: classes.dex */
public final class C2127w {
    /* renamed from: a */
    public static void m19687a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* renamed from: b */
    public static void m19686b(MediaFormat mediaFormat, C4686k c4686k) {
        if (c4686k != null) {
            m19684d(mediaFormat, "color-transfer", c4686k.f17873c);
            m19684d(mediaFormat, "color-standard", c4686k.f17871a);
            m19684d(mediaFormat, "color-range", c4686k.f17872b);
            m19687a(mediaFormat, "hdr-static-info", c4686k.f17874d);
        }
    }

    /* renamed from: c */
    public static void m19685c(MediaFormat mediaFormat, String str, float f) {
        if (f != -1.0f) {
            mediaFormat.setFloat(str, f);
        }
    }

    /* renamed from: d */
    public static void m19684d(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    /* renamed from: e */
    public static void m19683e(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i = 0; i < list.size(); i++) {
            StringBuilder sb = new StringBuilder(15);
            sb.append("csd-");
            sb.append(i);
            mediaFormat.setByteBuffer(sb.toString(), ByteBuffer.wrap(list.get(i)));
        }
    }
}
