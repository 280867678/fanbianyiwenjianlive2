package p462i;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* renamed from: i.h */
/* loaded from: classes2.dex */
public interface AbstractC7561h extends AbstractC7543b0, ReadableByteChannel {
    /* renamed from: A */
    int mo25969A(C7573s c7573s);

    /* renamed from: a */
    C7562i mo25990a(long j);

    /* renamed from: e */
    C7557f mo25998e();

    /* renamed from: g */
    byte[] mo26002g();

    /* renamed from: h */
    boolean mo26004h();

    /* renamed from: j */
    long mo26010j();

    /* renamed from: k */
    String mo26012k(long j);

    /* renamed from: n */
    String mo26017n(Charset charset);

    /* renamed from: r */
    C7562i mo26021r();

    byte readByte();

    int readInt();

    short readShort();

    /* renamed from: s */
    String mo26026s();

    void skip(long j);

    /* renamed from: t */
    byte[] mo26028t(long j);

    /* renamed from: v */
    long mo26031v(AbstractC7583z abstractC7583z);

    /* renamed from: w */
    void mo26032w(long j);

    /* renamed from: y */
    long mo26040y();

    /* renamed from: z */
    InputStream mo26041z();
}
