package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* renamed from: okio.d */
/* loaded from: classes3.dex */
public interface AbstractC20177d extends WritableByteChannel, AbstractC20203v {
    /* renamed from: H */
    AbstractC20177d mo7387H() throws IOException;

    /* renamed from: a */
    long mo7386a(AbstractC20204w wVar) throws IOException;

    /* renamed from: a */
    AbstractC20177d mo7385a(AbstractC20204w wVar, long j) throws IOException;

    /* renamed from: b */
    C20173c mo7351b();

    /* renamed from: b */
    AbstractC20177d mo7384b(String str) throws IOException;

    /* renamed from: b */
    AbstractC20177d mo7383b(String str, int i, int i2) throws IOException;

    /* renamed from: b */
    AbstractC20177d mo7382b(String str, int i, int i2, Charset charset) throws IOException;

    /* renamed from: b */
    AbstractC20177d mo7381b(String str, Charset charset) throws IOException;

    /* renamed from: c */
    OutputStream mo7380c();

    /* renamed from: c */
    AbstractC20177d mo7379c(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: d */
    AbstractC20177d mo7378d(byte[] bArr) throws IOException;

    /* renamed from: e */
    AbstractC20177d mo7377e() throws IOException;

    void flush() throws IOException;

    /* renamed from: g */
    AbstractC20177d mo7376g(ByteString byteString) throws IOException;

    /* renamed from: i */
    AbstractC20177d mo7375i(int i) throws IOException;

    /* renamed from: j */
    AbstractC20177d mo7374j(int i) throws IOException;

    /* renamed from: k */
    AbstractC20177d mo7373k(int i) throws IOException;

    /* renamed from: l */
    AbstractC20177d mo7372l(int i) throws IOException;

    /* renamed from: m */
    AbstractC20177d mo7371m(int i) throws IOException;

    /* renamed from: n */
    AbstractC20177d mo7370n(int i) throws IOException;

    /* renamed from: n */
    AbstractC20177d mo7369n(long j) throws IOException;

    /* renamed from: o */
    AbstractC20177d mo7368o(long j) throws IOException;

    /* renamed from: p */
    AbstractC20177d mo7367p(long j) throws IOException;

    /* renamed from: q */
    AbstractC20177d mo7366q(long j) throws IOException;
}
