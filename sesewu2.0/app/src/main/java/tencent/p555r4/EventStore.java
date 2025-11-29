package tencent.p555r4;

import java.io.Closeable;
import tencent.p307j4.EventInternal;
import tencent.p307j4.TransportContext;

/* renamed from: tencent.r4.a0 */
/* loaded from: classes.dex */
public interface EventStore extends Closeable {
    /* renamed from: E */
    PersistedEvent mo4438E(TransportContext pVar, EventInternal lVar);

    /* renamed from: F */
    Iterable<TransportContext> mo4437F();

    /* renamed from: K */
    long mo4436K(TransportContext pVar);

    /* renamed from: U */
    boolean mo4433U(TransportContext pVar);

    /* renamed from: Y */
    void mo4431Y(Iterable<PersistedEvent> iterable);

    /* renamed from: h */
    int mo4428h();

    /* renamed from: j */
    void mo4427j(Iterable<PersistedEvent> iterable);

    /* renamed from: p */
    Iterable<PersistedEvent> mo4425p(TransportContext pVar);

    /* renamed from: y */
    void mo4424y(TransportContext pVar, long j);
}
