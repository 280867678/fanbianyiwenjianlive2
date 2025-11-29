package p466i;

import java.nio.channels.WritableByteChannel;

/* renamed from: i.g */
/* loaded from: classes2.dex */
public interface AbstractC7953g extends AbstractC7932a0, WritableByteChannel {
    /* renamed from: e */
    C7949f mo553e();

    @Override // p466i.AbstractC7932a0, java.io.Flushable
    void flush();

    /* renamed from: g */
    AbstractC7953g mo569g();

    /* renamed from: k */
    AbstractC7953g mo568k();

    /* renamed from: o */
    AbstractC7953g mo567o(String str);

    /* renamed from: r */
    long mo565r(AbstractC7936c0 abstractC7936c0);

    /* renamed from: s */
    AbstractC7953g mo564s(long j);

    /* renamed from: w */
    AbstractC7953g mo563w(C7955i c7955i);

    AbstractC7953g write(byte[] bArr);

    AbstractC7953g write(byte[] bArr, int i, int i2);

    AbstractC7953g writeByte(int i);

    AbstractC7953g writeInt(int i);

    AbstractC7953g writeShort(int i);

    /* renamed from: z */
    AbstractC7953g mo562z(long j);
}
