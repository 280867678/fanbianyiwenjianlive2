package com;

import java.io.IOException;

/* compiled from: ۖۢۖۢۖۖۖۢۖۖۢۖۢۖۖۢۖۢۢۢۖۖۢۢۖۖۢۢۖۢ */
/* renamed from: com.qR */
/* loaded from: classes6.dex */
public class C11385qR extends AbstractRunnableC2415ai {

    /* renamed from: b */
    public final /* synthetic */ C3994co f38965b;

    /* renamed from: c */
    public final /* synthetic */ C11387qT f38966c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11385qR(C11387qT qTVar, String str, Object[] objArr, C3994co coVar) {
        super(str, objArr);
        this.f38966c = qTVar;
        this.f38965b = coVar;
    }

    @Override // com.AbstractRunnableC2415ai
    /* renamed from: a */
    public void mo31154a() {
        try {
            this.f38966c.f38969c.f38972b.mo33707a(this.f38965b);
        } catch (IOException e) {
            C7631hx hxVar = C7631hx.f25459a;
            StringBuilder a = C7565hQ.m44562a("Http2Connection.Listener failure for ");
            a.append(this.f38966c.f38969c.f38974d);
            hxVar.mo44268a(4, a.toString(), e);
            try {
                this.f38965b.m57169a(EnumC8090mG.PROTOCOL_ERROR);
            } catch (IOException unused) {
            }
        }
    }
}
