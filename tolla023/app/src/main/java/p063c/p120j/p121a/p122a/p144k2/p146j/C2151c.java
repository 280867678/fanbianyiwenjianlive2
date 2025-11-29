package p063c.p120j.p121a.p122a.p144k2.p146j;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.k2.j.c */
/* loaded from: classes.dex */
public final class C2151c {

    /* renamed from: a */
    private final ByteArrayOutputStream f9260a;

    /* renamed from: b */
    private final DataOutputStream f9261b;

    public C2151c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        this.f9260a = byteArrayOutputStream;
        this.f9261b = new DataOutputStream(byteArrayOutputStream);
    }

    /* renamed from: b */
    private static void m19625b(DataOutputStream dataOutputStream, String str) {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* renamed from: c */
    private static void m19624c(DataOutputStream dataOutputStream, long j) {
        dataOutputStream.writeByte(((int) (j >>> 24)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 16)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 8)) & 255);
        dataOutputStream.writeByte(((int) j) & 255);
    }

    /* renamed from: a */
    public byte[] m19626a(C2148a c2148a) {
        this.f9260a.reset();
        try {
            m19625b(this.f9261b, c2148a.f9254c);
            String str = c2148a.f9255d;
            if (str == null) {
                str = "";
            }
            m19625b(this.f9261b, str);
            m19624c(this.f9261b, c2148a.f9256e);
            m19624c(this.f9261b, c2148a.f9257f);
            this.f9261b.write(c2148a.f9258g);
            this.f9261b.flush();
            return this.f9260a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
