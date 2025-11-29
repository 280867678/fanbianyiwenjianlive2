package tencent.p307j4;

import java.io.Closeable;

/* renamed from: tencent.j4.u */
/* loaded from: classes.dex */
public abstract class TransportRuntimeComponent implements Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((DaggerTransportRuntimeComponent) this).f11466g.get().close();
    }
}
