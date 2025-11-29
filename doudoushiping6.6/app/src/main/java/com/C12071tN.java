package com;

/* compiled from: ۖۢۖۢۖۢۖۖۢۢۖۖۢۖۖۢۢۖۢۢۢۢۢۖۖۖۖۢۖۢ */
/* renamed from: com.tN */
/* loaded from: classes6.dex */
public class C12071tN extends AbstractRunnableC2415ai {

    /* renamed from: b */
    public final /* synthetic */ int f40988b;

    /* renamed from: c */
    public final /* synthetic */ EnumC8090mG f40989c;

    /* renamed from: d */
    public final /* synthetic */ C11388qU f40990d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12071tN(C11388qU qUVar, String str, Object[] objArr, int i, EnumC8090mG mGVar) {
        super(str, objArr);
        this.f40990d = qUVar;
        this.f40988b = i;
        this.f40989c = mGVar;
    }

    @Override // com.AbstractRunnableC2415ai
    /* renamed from: a */
    public void mo31154a() {
        C11388qU qUVar = this.f40990d;
        if (((C5158fp) qUVar.f38980j) != null) {
            synchronized (qUVar) {
                this.f40990d.f38989s.remove(Integer.valueOf(this.f40988b));
            }
            return;
        }
        throw null;
    }
}
