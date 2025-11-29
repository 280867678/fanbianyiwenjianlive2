package tencent.p555r4;

import tencent.p214g4.Encoding;
import tencent.p555r4.SQLiteEventStore;
import tencent.p586s4.SynchronizationException;

/* compiled from: lambda */
/* renamed from: tencent.r4.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C4727a implements SQLiteEventStore.AbstractC4739b {

    /* renamed from: a */
    public static final /* synthetic */ C4727a f18486a = new C4727a();

    @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
    public final Object apply(Object obj) {
        Encoding aVar = SQLiteEventStore.f18501f;
        throw new SynchronizationException("Timed out while trying to open db.", (Throwable) obj);
    }
}
