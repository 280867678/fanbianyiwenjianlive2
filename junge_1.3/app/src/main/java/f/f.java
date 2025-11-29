package f;

import java.nio.channels.WritableByteChannel;

/* loaded from: classes.dex */
public interface f extends w, WritableByteChannel {
    e a();

    f c(byte[] bArr);

    f e(h hVar);

    f f(long j);

    @Override // f.w, java.io.Flushable
    void flush();

    f l(int i);

    f n(int i);

    f q(String str);

    f s(int i);
}
