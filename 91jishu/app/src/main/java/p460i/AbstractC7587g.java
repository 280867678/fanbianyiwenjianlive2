package p460i;

import java.nio.channels.WritableByteChannel;

/* renamed from: i.g */
/* loaded from: classes2.dex */
public interface AbstractC7587g extends AbstractC7610z, WritableByteChannel {
    /* renamed from: e */
    C7584f mo523e();

    @Override // p460i.AbstractC7610z, java.io.Flushable
    void flush();

    /* renamed from: i */
    AbstractC7587g mo535i();

    /* renamed from: m */
    AbstractC7587g mo534m(String str);

    /* renamed from: p */
    long mo533p(AbstractC7570b0 abstractC7570b0);

    /* renamed from: q */
    AbstractC7587g mo532q(long j);

    /* renamed from: u */
    AbstractC7587g mo531u(C7589i c7589i);

    AbstractC7587g write(byte[] bArr);

    AbstractC7587g write(byte[] bArr, int i, int i2);

    AbstractC7587g writeByte(int i);

    AbstractC7587g writeInt(int i);

    AbstractC7587g writeShort(int i);

    /* renamed from: x */
    AbstractC7587g mo530x(long j);
}
