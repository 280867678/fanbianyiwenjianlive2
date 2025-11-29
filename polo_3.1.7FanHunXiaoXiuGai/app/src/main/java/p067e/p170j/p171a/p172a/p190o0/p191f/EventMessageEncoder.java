package p067e.p170j.p171a.p172a.p190o0.p191f;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.o0.f.b */
/* loaded from: classes.dex */
public final class EventMessageEncoder {

    /* renamed from: a */
    public final ByteArrayOutputStream f14831a = new ByteArrayOutputStream(512);

    /* renamed from: b */
    public final DataOutputStream f14832b = new DataOutputStream(this.f14831a);

    @Nullable
    /* renamed from: a */
    public byte[] m7754a(EventMessage eventMessage, long j) {
        Assertions.m6343a(j >= 0);
        this.f14831a.reset();
        try {
            m7752a(this.f14832b, eventMessage.f3422b);
            m7752a(this.f14832b, eventMessage.f3423c != null ? eventMessage.f3423c : "");
            m7753a(this.f14832b, j);
            m7753a(this.f14832b, C4643i0.m6232c(eventMessage.f3425e, j, 1000000L));
            m7753a(this.f14832b, C4643i0.m6232c(eventMessage.f3424d, j, 1000L));
            m7753a(this.f14832b, eventMessage.f3426f);
            this.f14832b.write(eventMessage.f3427g);
            this.f14832b.flush();
            return this.f14831a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static void m7752a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* renamed from: a */
    public static void m7753a(DataOutputStream dataOutputStream, long j) throws IOException {
        dataOutputStream.writeByte(((int) (j >>> 24)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 16)) & 255);
        dataOutputStream.writeByte(((int) (j >>> 8)) & 255);
        dataOutputStream.writeByte(((int) j) & 255);
    }
}
