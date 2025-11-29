package p466i;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* renamed from: i.h */
/* loaded from: classes2.dex */
public interface AbstractC7954h extends AbstractC7936c0, ReadableByteChannel {
    /* renamed from: A */
    long mo561A();

    /* renamed from: B */
    InputStream mo560B();

    /* renamed from: C */
    int mo559C(C7967t c7967t);

    /* renamed from: a */
    C7955i mo556a(long j);

    /* renamed from: e */
    C7949f mo553e();

    /* renamed from: h */
    byte[] mo551h();

    /* renamed from: i */
    boolean mo550i();

    /* renamed from: j */
    void mo549j(C7949f c7949f, long j);

    /* renamed from: l */
    long mo548l();

    /* renamed from: m */
    String mo547m(long j);

    /* renamed from: p */
    String mo545p(Charset charset);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j);

    /* renamed from: t */
    C7955i mo544t();

    /* renamed from: u */
    String mo543u();

    /* renamed from: v */
    byte[] mo542v(long j);

    /* renamed from: x */
    long mo541x(AbstractC7932a0 abstractC7932a0);

    /* renamed from: y */
    void mo540y(long j);
}
