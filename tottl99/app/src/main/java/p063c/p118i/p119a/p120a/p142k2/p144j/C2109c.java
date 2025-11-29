package p063c.p118i.p119a.p120a.p142k2.p144j;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.k2.j.c */
/* loaded from: classes.dex */
public final class C2109c {

    /* renamed from: a */
    private final ByteArrayOutputStream f9226a;

    /* renamed from: b */
    private final DataOutputStream f9227b;

    public C2109c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        this.f9226a = byteArrayOutputStream;
        this.f9227b = new DataOutputStream(byteArrayOutputStream);
    }

    /* renamed from: b */
    private static void m10234b(DataOutputStream dataOutputStream, String str) {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* renamed from: c */
    private static void m10235c(DataOutputStream dataOutputStream, long j) {
        dataOutputStream.writeByte(((int) (j >>> 24)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 16)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 8)) & 255);
        dataOutputStream.writeByte(((int) j) & 255);
    }

    /* renamed from: a */
    public byte[] mo8006a(C2106a c2106a) {
        this.f9226a.reset();
        try {
            m10234b(this.f9227b, c2106a.f9220c);
            String str = c2106a.f9221d;
            if (str == null) {
                str = "";
            }
            m10234b(this.f9227b, str);
            m10235c(this.f9227b, c2106a.f9222e);
            m10235c(this.f9227b, c2106a.f9223f);
            this.f9227b.write(c2106a.f9224g);
            this.f9227b.flush();
            return this.f9226a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
