package okio;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes3.dex */
public interface BufferedSink extends Sink, WritableByteChannel {
    /* renamed from: a */
    long mo2484a(Source source) throws IOException;

    /* renamed from: a */
    BufferedSink mo2485a(ByteString byteString) throws IOException;

    /* renamed from: b */
    BufferedSink mo2483b(int i) throws IOException;

    /* renamed from: b */
    BufferedSink mo2482b(String str) throws IOException;

    /* renamed from: d */
    BufferedSink mo2481d(long j) throws IOException;

    /* renamed from: e */
    BufferedSink mo2480e(long j) throws IOException;

    @Override // okio.Sink, java.io.Flushable
    void flush() throws IOException;

    /* renamed from: k */
    Buffer mo2466k();

    /* renamed from: n */
    BufferedSink mo2479n() throws IOException;

    /* renamed from: o */
    BufferedSink mo2478o() throws IOException;

    BufferedSink write(byte[] bArr) throws IOException;

    BufferedSink write(byte[] bArr, int i, int i2) throws IOException;

    BufferedSink writeByte(int i) throws IOException;

    BufferedSink writeInt(int i) throws IOException;

    BufferedSink writeShort(int i) throws IOException;
}
