package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* compiled from: BufferedSink.java */
/* loaded from: classes2.dex */
public interface d extends q, WritableByteChannel {
    long a(r rVar) throws IOException;

    c a();

    d a(int i) throws IOException;

    d a(long j) throws IOException;

    d a(String str) throws IOException;

    d a(ByteString byteString) throws IOException;

    d b() throws IOException;

    d b(long j) throws IOException;

    d c() throws IOException;

    d c(long j) throws IOException;

    OutputStream d();

    @Override // okio.q, java.io.Flushable
    void flush() throws IOException;

    d write(byte[] bArr) throws IOException;

    d write(byte[] bArr, int i, int i2) throws IOException;

    d writeByte(int i) throws IOException;

    d writeInt(int i) throws IOException;

    d writeShort(int i) throws IOException;
}
