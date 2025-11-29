package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* compiled from: BufferedSource.java */
/* loaded from: classes2.dex */
public interface e extends x, ReadableByteChannel {
    int a(p pVar) throws IOException;

    long a(byte b2) throws IOException;

    long a(byte b2, long j) throws IOException;

    long a(byte b2, long j, long j2) throws IOException;

    long a(ByteString byteString, long j) throws IOException;

    long a(w wVar) throws IOException;

    String a(long j, Charset charset) throws IOException;

    String a(Charset charset) throws IOException;

    void a(c cVar, long j) throws IOException;

    boolean a(long j, ByteString byteString) throws IOException;

    boolean a(long j, ByteString byteString, int i, int i2) throws IOException;

    long b(ByteString byteString) throws IOException;

    long b(ByteString byteString, long j) throws IOException;

    long c(ByteString byteString) throws IOException;

    c c();

    String d(long j) throws IOException;

    ByteString e(long j) throws IOException;

    String f(long j) throws IOException;

    boolean g(long j) throws IOException;

    byte[] g() throws IOException;

    boolean h() throws IOException;

    byte[] h(long j) throws IOException;

    @Nullable
    String i() throws IOException;

    void i(long j) throws IOException;

    long j() throws IOException;

    int k() throws IOException;

    ByteString l() throws IOException;

    String m() throws IOException;

    int n() throws IOException;

    String o() throws IOException;

    short p() throws IOException;

    long q() throws IOException;

    long r() throws IOException;

    int read(byte[] bArr) throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    InputStream s();

    void skip(long j) throws IOException;
}
