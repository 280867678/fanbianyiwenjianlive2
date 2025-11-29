package p462i;

import java.io.OutputStream;
import p423f.p437x.p439c.C7234l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: i.t */
/* loaded from: classes2.dex */
public final class C7575t implements AbstractC7583z {

    /* renamed from: a */
    private final OutputStream f27426a;

    /* renamed from: b */
    private final C7545c0 f27427b;

    public C7575t(OutputStream outputStream, C7545c0 c7545c0) {
        C7234l.m30617e(outputStream, "out");
        C7234l.m30617e(c7545c0, "timeout");
        this.f27426a = outputStream;
        this.f27427b = c7545c0;
    }

    @Override // p462i.AbstractC7583z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27426a.close();
    }

    @Override // p462i.AbstractC7583z
    /* renamed from: f */
    public C7545c0 mo25551f() {
        return this.f27427b;
    }

    @Override // p462i.AbstractC7583z, java.io.Flushable
    public void flush() {
        this.f27426a.flush();
    }

    @Override // p462i.AbstractC7583z
    /* renamed from: o */
    public void mo25384o(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "source");
        C7544c.m31996b(c7557f.mo25987X(), 0L, j);
        while (j > 0) {
            this.f27427b.mo25955f();
            C7579w c7579w = c7557f.f27399a;
            C7234l.m30615c(c7579w);
            int min = (int) Math.min(j, c7579w.f27438d - c7579w.f27437c);
            this.f27426a.write(c7579w.f27436b, c7579w.f27437c, min);
            c7579w.f27437c += min;
            long j2 = min;
            j -= j2;
            c7557f.mo25986R(c7557f.mo25987X() - j2);
            if (c7579w.f27437c == c7579w.f27438d) {
                c7557f.f27399a = c7579w.mo26117b();
                C7581x.m32267b(c7579w);
            }
        }
    }

    public String toString() {
        return "sink(" + this.f27426a + ')';
    }
}
