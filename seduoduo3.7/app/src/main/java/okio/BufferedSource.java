package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public interface BufferedSource extends Source, ReadableByteChannel {
    /* renamed from: a */
    int mo2473a(Options options) throws IOException;

    /* renamed from: a */
    long mo2477a(byte b) throws IOException;

    /* renamed from: a */
    long mo2472a(Sink sink) throws IOException;

    /* renamed from: a */
    String mo2475a(Charset charset) throws IOException;

    /* renamed from: a */
    void mo2474a(Buffer buffer, long j) throws IOException;

    /* renamed from: c */
    boolean mo2471c(long j) throws IOException;

    /* renamed from: f */
    String mo2470f(long j) throws IOException;

    /* renamed from: g */
    byte[] mo2469g(long j) throws IOException;

    /* renamed from: h */
    void mo2468h(long j) throws IOException;

    /* renamed from: i */
    ByteString mo2467i(long j) throws IOException;

    @Deprecated
    /* renamed from: k */
    Buffer mo2466k();

    /* renamed from: m */
    Buffer mo2465m();

    /* renamed from: p */
    String mo2464p() throws IOException;

    /* renamed from: q */
    short mo2463q() throws IOException;

    /* renamed from: r */
    byte[] mo2462r() throws IOException;

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    /* renamed from: s */
    boolean mo2461s() throws IOException;

    void skip(long j) throws IOException;

    /* renamed from: t */
    long mo2460t() throws IOException;

    /* renamed from: u */
    int mo2459u() throws IOException;

    /* renamed from: v */
    String mo2458v() throws IOException;

    /* renamed from: w */
    long mo2457w() throws IOException;

    /* renamed from: x */
    InputStream mo2456x();
}
