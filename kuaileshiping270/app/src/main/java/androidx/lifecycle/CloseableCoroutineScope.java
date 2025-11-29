package androidx.lifecycle;

import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.AbstractC2056xz;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.h10;
import java.io.Closeable;

/* loaded from: classes3.dex */
public final class CloseableCoroutineScope implements Closeable, AbstractC2056xz {
    public final AbstractC1582ku coroutineContext;

    public CloseableCoroutineScope(AbstractC1582ku kuVar) {
        C1907tw.OooO0o0(kuVar, "context");
        this.coroutineContext = kuVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        h10.OooO0O0(getCoroutineContext(), null, 1, null);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2056xz
    public AbstractC1582ku getCoroutineContext() {
        return this.coroutineContext;
    }
}
