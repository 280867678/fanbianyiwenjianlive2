package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* renamed from: okio.e */
/* loaded from: classes3.dex */
public interface AbstractC20178e extends ReadableByteChannel, AbstractC20204w {
    /* renamed from: a */
    int mo7355a(C20193p pVar) throws IOException;

    /* renamed from: a */
    int mo7353a(byte[] bArr) throws IOException;

    /* renamed from: a */
    int mo7352a(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: a */
    long mo7365a(byte b) throws IOException;

    /* renamed from: a */
    long mo7364a(byte b, long j) throws IOException;

    /* renamed from: a */
    long mo7363a(byte b, long j, long j2) throws IOException;

    /* renamed from: a */
    long mo7357a(ByteString byteString, long j) throws IOException;

    /* renamed from: a */
    long mo7354a(AbstractC20203v vVar) throws IOException;

    /* renamed from: a */
    String mo7361a(long j, Charset charset) throws IOException;

    /* renamed from: a */
    String mo7358a(Charset charset) throws IOException;

    /* renamed from: a */
    void mo7362a(long j) throws IOException;

    /* renamed from: a */
    void mo7356a(C20173c cVar, long j) throws IOException;

    /* renamed from: a */
    boolean mo7360a(long j, ByteString byteString) throws IOException;

    /* renamed from: a */
    boolean mo7359a(long j, ByteString byteString, int i, int i2) throws IOException;

    /* renamed from: b */
    long mo7349b(ByteString byteString) throws IOException;

    /* renamed from: b */
    long mo7348b(ByteString byteString, long j) throws IOException;

    /* renamed from: b */
    C20173c mo7351b();

    /* renamed from: b */
    void mo7347b(byte[] bArr) throws IOException;

    /* renamed from: b */
    boolean mo7350b(long j) throws IOException;

    /* renamed from: c */
    long mo7346c(ByteString byteString) throws IOException;

    /* renamed from: d */
    ByteString mo7345d(long j) throws IOException;

    /* renamed from: e */
    String mo7344e(long j) throws IOException;

    /* renamed from: f */
    String mo7342f(long j) throws IOException;

    /* renamed from: f */
    boolean mo7343f() throws IOException;

    /* renamed from: g */
    InputStream mo7341g();

    /* renamed from: h */
    byte[] mo7340h(long j) throws IOException;

    /* renamed from: i */
    byte mo7339i() throws IOException;

    /* renamed from: i */
    void mo7338i(long j) throws IOException;

    /* renamed from: j */
    short mo7337j() throws IOException;

    /* renamed from: k */
    int mo7336k() throws IOException;

    /* renamed from: l */
    long mo7335l() throws IOException;

    /* renamed from: m */
    short mo7334m() throws IOException;

    /* renamed from: n */
    int mo7333n() throws IOException;

    /* renamed from: o */
    long mo7332o() throws IOException;

    /* renamed from: p */
    long mo7331p() throws IOException;

    /* renamed from: q */
    long mo7330q() throws IOException;

    /* renamed from: r */
    ByteString mo7329r() throws IOException;

    /* renamed from: s */
    String mo7328s() throws IOException;

    @Nullable
    /* renamed from: t */
    String mo7327t() throws IOException;

    /* renamed from: u */
    String mo7326u() throws IOException;

    /* renamed from: v */
    int mo7325v() throws IOException;

    /* renamed from: w */
    byte[] mo7324w() throws IOException;
}
