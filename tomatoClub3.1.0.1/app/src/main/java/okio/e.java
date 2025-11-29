package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* compiled from: BufferedSource.java */
/* loaded from: classes2.dex */
public interface e extends r, ReadableByteChannel {
    long a(byte b) throws IOException;

    long a(q qVar) throws IOException;

    String a(Charset charset) throws IOException;

    c a();

    void a(c cVar, long j) throws IOException;

    boolean a(long j, ByteString byteString) throws IOException;

    String d(long j) throws IOException;

    ByteString e(long j) throws IOException;

    byte[] e() throws IOException;

    String f(long j) throws IOException;

    boolean f() throws IOException;

    long g() throws IOException;

    byte[] g(long j) throws IOException;

    String h() throws IOException;

    void h(long j) throws IOException;

    int i() throws IOException;

    short j() throws IOException;

    long k() throws IOException;

    long l() throws IOException;

    InputStream m();

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    boolean request(long j) throws IOException;

    void skip(long j) throws IOException;
}
