package tencent.p704vt;

import java.nio.channels.WritableByteChannel;

/* renamed from: tencent.vt.g */
/* loaded from: classes.dex */
public interface BufferedSink extends Sink, WritableByteChannel {
    /* renamed from: G */
    BufferedSink mo2090G(ByteString iVar);

    /* renamed from: I */
    BufferedSink mo2089I();

    /* renamed from: b0 */
    BufferedSink mo2088b0(String str);

    /* renamed from: c */
    C5969f mo2075c();

    /* renamed from: c0 */
    BufferedSink mo2087c0(long j);

    @Override // tencent.p704vt.Sink, java.io.Flushable
    void flush();

    /* renamed from: k */
    long mo2086k(AbstractC5977y yVar);

    /* renamed from: l */
    BufferedSink mo2085l(long j);

    BufferedSink write(byte[] bArr);

    BufferedSink write(byte[] bArr, int i, int i2);

    BufferedSink writeByte(int i);

    BufferedSink writeInt(int i);

    BufferedSink writeShort(int i);
}
