package tencent.p704vt;

import java.io.Closeable;
import java.io.Flushable;

/* renamed from: tencent.vt.x */
/* loaded from: classes.dex */
public interface Sink extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    /* renamed from: d */
    Timeout mo2043d();

    void flush();

    /* renamed from: i */
    void mo2042i(C5969f fVar, long j);
}
