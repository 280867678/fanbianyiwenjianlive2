package com;

/* compiled from: ۢۖۢۢۖۖۖۖۢۢۢۢۖۖۖۖۢۖۢۢۢۢۢۖۖۖۢۖۢۢ */
/* renamed from: com.qk */
/* loaded from: classes6.dex */
public class C11404qk extends AbstractC4113cp {

    /* renamed from: b */
    public final /* synthetic */ C11405ql f39044b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11404qk(C11405ql qlVar, AbstractC2608ak akVar) {
        super(akVar);
        this.f39044b = qlVar;
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C11405ql qlVar = this.f39044b;
        qlVar.f39056b.m55978a(false, (AbstractC5197gb) qlVar);
        this.f11980a.close();
    }
}
