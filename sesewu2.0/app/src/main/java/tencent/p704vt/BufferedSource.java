package tencent.p704vt;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* renamed from: tencent.vt.h */
/* loaded from: classes.dex */
public interface BufferedSource extends AbstractC5977y, ReadableByteChannel {
    /* renamed from: A */
    boolean mo2084A();

    /* renamed from: B */
    byte[] mo2083B(long j);

    /* renamed from: H */
    short mo2082H();

    /* renamed from: J */
    long mo2081J();

    /* renamed from: N */
    String mo2080N(long j);

    /* renamed from: P */
    long mo2079P(Sink xVar);

    /* renamed from: Z */
    void mo2078Z(long j);

    /* renamed from: a */
    void mo2077a(long j);

    @Deprecated
    /* renamed from: c */
    C5969f mo2075c();

    /* renamed from: f */
    boolean mo2074f(long j);

    /* renamed from: f0 */
    long mo2073f0(byte b);

    /* renamed from: g0 */
    long mo2072g0();

    /* renamed from: h0 */
    String mo2071h0(Charset charset);

    /* renamed from: i0 */
    InputStream mo2070i0();

    /* renamed from: j0 */
    int mo2069j0(C5975r rVar);

    /* renamed from: m */
    ByteString mo2068m(long j);

    byte readByte();

    int readInt();

    short readShort();

    /* renamed from: u */
    String mo2066u();

    /* renamed from: w */
    byte[] mo2065w();

    /* renamed from: x */
    int mo2064x();

    /* renamed from: z */
    C5969f mo2063z();
}
