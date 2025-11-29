package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* renamed from: okio.d */
/* loaded from: classes2.dex */
public interface BufferedSink extends WritableByteChannel, Sink {
    /* renamed from: I */
    BufferedSink mo693I() throws IOException;

    /* renamed from: a */
    long mo692a(AbstractC7607x xVar) throws IOException;

    /* renamed from: a */
    BufferedSink mo691a(AbstractC7607x xVar, long j) throws IOException;

    /* renamed from: b */
    BufferedSink mo690b(String str) throws IOException;

    /* renamed from: b */
    BufferedSink mo689b(String str, int i, int i2) throws IOException;

    /* renamed from: b */
    BufferedSink mo688b(String str, int i, int i2, Charset charset) throws IOException;

    /* renamed from: b */
    BufferedSink mo687b(String str, Charset charset) throws IOException;

    /* renamed from: c */
    C7593c mo653c();

    /* renamed from: c */
    BufferedSink mo686c(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: d */
    OutputStream mo685d();

    /* renamed from: d */
    BufferedSink mo684d(byte[] bArr) throws IOException;

    /* renamed from: f */
    BufferedSink mo683f() throws IOException;

    void flush() throws IOException;

    /* renamed from: g */
    BufferedSink mo682g(ByteString byteString) throws IOException;

    /* renamed from: i */
    BufferedSink mo681i(int i) throws IOException;

    /* renamed from: j */
    BufferedSink mo680j(int i) throws IOException;

    /* renamed from: k */
    BufferedSink mo679k(int i) throws IOException;

    /* renamed from: l */
    BufferedSink mo678l(int i) throws IOException;

    /* renamed from: m */
    BufferedSink mo677m(int i) throws IOException;

    /* renamed from: n */
    BufferedSink mo676n(int i) throws IOException;

    /* renamed from: n */
    BufferedSink mo675n(long j) throws IOException;

    /* renamed from: o */
    BufferedSink mo674o(long j) throws IOException;

    /* renamed from: p */
    BufferedSink mo673p(long j) throws IOException;

    /* renamed from: q */
    BufferedSink mo672q(long j) throws IOException;
}
