package tencent.p579rs;

import tencent.p517ps.Continuation;
import tencent.p517ps.CoroutineContext;

/* compiled from: ContinuationImpl.kt */
/* renamed from: tencent.rs.b */
/* loaded from: classes.dex */
public final class C5240b implements Continuation<Object> {

    /* renamed from: a */
    public static final C5240b f20058a = new C5240b();

    @Override // tencent.p517ps.Continuation
    /* renamed from: a */
    public void mo3703a(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // tencent.p517ps.Continuation
    /* renamed from: c */
    public CoroutineContext mo3702c() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
