package p460i;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* renamed from: i.h */
/* loaded from: classes2.dex */
public interface AbstractC7588h extends AbstractC7570b0, ReadableByteChannel {
    /* renamed from: A */
    int mo529A(C7600s c7600s);

    /* renamed from: a */
    C7589i mo526a(long j);

    /* renamed from: e */
    C7584f mo523e();

    /* renamed from: g */
    byte[] mo521g();

    /* renamed from: h */
    boolean mo520h();

    /* renamed from: j */
    long mo519j();

    /* renamed from: k */
    String mo518k(long j);

    /* renamed from: n */
    String mo516n(Charset charset);

    /* renamed from: r */
    C7589i mo515r();

    byte readByte();

    int readInt();

    short readShort();

    /* renamed from: s */
    String mo514s();

    void skip(long j);

    /* renamed from: t */
    byte[] mo513t(long j);

    /* renamed from: v */
    long mo512v(AbstractC7610z abstractC7610z);

    /* renamed from: w */
    void mo511w(long j);

    /* renamed from: y */
    long mo510y();

    /* renamed from: z */
    InputStream mo509z();
}
