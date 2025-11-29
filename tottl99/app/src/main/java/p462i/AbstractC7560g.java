package p462i;

import java.nio.channels.WritableByteChannel;

/* renamed from: i.g */
/* loaded from: classes2.dex */
public interface AbstractC7560g extends AbstractC7583z, WritableByteChannel {
    /* renamed from: e */
    C7557f mo25998e();

    @Override // p462i.AbstractC7583z, java.io.Flushable
    void flush();

    /* renamed from: i */
    AbstractC7560g mo26007i();

    /* renamed from: m */
    AbstractC7560g mo26015m(String str);

    /* renamed from: p */
    long mo26019p(AbstractC7543b0 abstractC7543b0);

    /* renamed from: q */
    AbstractC7560g mo26020q(long j);

    /* renamed from: u */
    AbstractC7560g mo26030u(C7562i c7562i);

    AbstractC7560g write(byte[] bArr);

    AbstractC7560g write(byte[] bArr, int i, int i2);

    AbstractC7560g writeByte(int i);

    AbstractC7560g writeInt(int i);

    AbstractC7560g writeShort(int i);

    /* renamed from: x */
    AbstractC7560g mo26039x(long j);
}
