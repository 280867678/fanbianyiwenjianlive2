package h;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* compiled from: BufferedSink.java */
/* loaded from: classes.dex */
public interface d extends x, WritableByteChannel {
    long a(y yVar) throws IOException;

    c a();

    d a(int i2) throws IOException;

    d a(long j2) throws IOException;

    d a(f fVar) throws IOException;

    d a(y yVar, long j2) throws IOException;

    d a(String str) throws IOException;

    d a(String str, int i2, int i3) throws IOException;

    d a(String str, int i2, int i3, Charset charset) throws IOException;

    d a(String str, Charset charset) throws IOException;

    d b() throws IOException;

    d b(int i2) throws IOException;

    d b(long j2) throws IOException;

    d c() throws IOException;

    d c(int i2) throws IOException;

    d c(long j2) throws IOException;

    OutputStream d();

    @Override // h.x, java.io.Flushable
    void flush() throws IOException;

    d write(byte[] bArr) throws IOException;

    d write(byte[] bArr, int i2, int i3) throws IOException;

    d writeByte(int i2) throws IOException;

    d writeInt(int i2) throws IOException;

    d writeLong(long j2) throws IOException;

    d writeShort(int i2) throws IOException;
}
