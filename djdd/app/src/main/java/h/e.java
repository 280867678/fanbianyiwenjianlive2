package h;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* compiled from: BufferedSource.java */
/* loaded from: classes.dex */
public interface e extends y, ReadableByteChannel {
    int a(q qVar) throws IOException;

    long a(byte b2) throws IOException;

    long a(byte b2, long j2) throws IOException;

    long a(byte b2, long j2, long j3) throws IOException;

    long a(f fVar, long j2) throws IOException;

    long a(x xVar) throws IOException;

    c a();

    String a(long j2, Charset charset) throws IOException;

    String a(Charset charset) throws IOException;

    void a(c cVar, long j2) throws IOException;

    boolean a(long j2, f fVar) throws IOException;

    boolean a(long j2, f fVar, int i2, int i3) throws IOException;

    long b(f fVar) throws IOException;

    long b(f fVar, long j2) throws IOException;

    long c(f fVar) throws IOException;

    String d(long j2) throws IOException;

    f e(long j2) throws IOException;

    byte[] e() throws IOException;

    String f(long j2) throws IOException;

    boolean f() throws IOException;

    @Nullable
    String g() throws IOException;

    boolean g(long j2) throws IOException;

    long h() throws IOException;

    byte[] h(long j2) throws IOException;

    int i() throws IOException;

    void i(long j2) throws IOException;

    f j() throws IOException;

    String k() throws IOException;

    int l() throws IOException;

    String m() throws IOException;

    short n() throws IOException;

    long o() throws IOException;

    long p() throws IOException;

    InputStream q();

    int read(byte[] bArr) throws IOException;

    int read(byte[] bArr, int i2, int i3) throws IOException;

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    void skip(long j2) throws IOException;
}
