package com;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* compiled from: ۖۢۢۖۢۢۖۖۢۖۢۢۖۖۢۢۢۢۢۢۢۢۢۖۖۖۖۖۖۖ */
/* renamed from: com.cn */
/* loaded from: classes6.dex */
public class C3993cn extends C3992cm {

    /* renamed from: k */
    public final /* synthetic */ C3994co f11681k;

    public C3993cn(C3994co coVar) {
        this.f11681k = coVar;
    }

    @Override // com.C3992cm
    /* renamed from: a */
    public IOException mo52380a(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // com.C3992cm
    /* renamed from: h */
    public void mo52379h() {
        C3994co coVar = this.f11681k;
        EnumC8090mG mGVar = EnumC8090mG.CANCEL;
        if (coVar.m57166b(mGVar)) {
            coVar.f11685d.m33700a(coVar.f11684c, mGVar);
        }
    }

    /* renamed from: j */
    public void m57171j() {
        if (m57173g()) {
            throw mo52380a((IOException) null);
        }
    }
}
