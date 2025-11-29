package e.j.a.a.m0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.q;
import e.j.a.a.w0.v;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: DummyTrackOutput.java */
/* loaded from: classes.dex */
public final class f implements q {
    @Override // e.j.a.a.m0.q
    public int a(h hVar, int i2, boolean z) throws IOException, InterruptedException {
        int b2 = hVar.b(i2);
        if (b2 != -1) {
            return b2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // e.j.a.a.m0.q
    public void a(long j, int i2, int i3, int i4, @Nullable q.a aVar) {
    }

    @Override // e.j.a.a.m0.q
    public void a(Format format) {
    }

    @Override // e.j.a.a.m0.q
    public void a(v vVar, int i2) {
        vVar.f(i2);
    }
}
