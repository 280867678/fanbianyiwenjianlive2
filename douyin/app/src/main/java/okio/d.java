package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* compiled from: BufferedSink.java */
/* loaded from: classes2.dex */
public interface d extends w, WritableByteChannel {
    long a(x xVar) throws IOException;

    d a(int i) throws IOException;

    d a(long j) throws IOException;

    d a(String str) throws IOException;

    d a(String str, int i, int i2) throws IOException;

    d a(String str, int i, int i2, Charset charset) throws IOException;

    d a(String str, Charset charset) throws IOException;

    d a(ByteString byteString) throws IOException;

    d a(x xVar, long j) throws IOException;

    d b(int i) throws IOException;

    d b(long j) throws IOException;

    c c();

    d c(int i) throws IOException;

    d c(long j) throws IOException;

    d d() throws IOException;

    d e() throws IOException;

    OutputStream f();

    @Override // okio.w, java.io.Flushable
    void flush() throws IOException;

    d write(byte[] bArr) throws IOException;

    d write(byte[] bArr, int i, int i2) throws IOException;

    d writeByte(int i) throws IOException;

    d writeInt(int i) throws IOException;

    d writeLong(long j) throws IOException;

    d writeShort(int i) throws IOException;
}
