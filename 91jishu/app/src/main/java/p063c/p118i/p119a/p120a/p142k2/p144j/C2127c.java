package p063c.p118i.p119a.p120a.p142k2.p144j;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.k2.j.c */
/* loaded from: classes.dex */
public final class C2127c {

    /* renamed from: a */
    private final ByteArrayOutputStream f9232a;

    /* renamed from: b */
    private final DataOutputStream f9233b;

    public C2127c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        this.f9232a = byteArrayOutputStream;
        this.f9233b = new DataOutputStream(byteArrayOutputStream);
    }

    /* renamed from: b */
    private static void m18618b(DataOutputStream dataOutputStream, String str) {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* renamed from: c */
    private static void m18617c(DataOutputStream dataOutputStream, long j) {
        dataOutputStream.writeByte(((int) (j >>> 24)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 16)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 8)) & 255);
        dataOutputStream.writeByte(((int) j) & 255);
    }

    /* renamed from: a */
    public byte[] m18619a(C2124a c2124a) {
        this.f9232a.reset();
        try {
            m18618b(this.f9233b, c2124a.f9226c);
            String str = c2124a.f9227d;
            if (str == null) {
                str = "";
            }
            m18618b(this.f9233b, str);
            m18617c(this.f9233b, c2124a.f9228e);
            m18617c(this.f9233b, c2124a.f9229f);
            this.f9233b.write(c2124a.f9230g);
            this.f9233b.flush();
            return this.f9232a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
