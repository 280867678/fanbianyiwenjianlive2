package com.dhh.websocket;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import okhttp3.AbstractC19983ag;
import okio.ByteString;

/* renamed from: com.dhh.websocket.h */
/* loaded from: classes2.dex */
public abstract class AbstractC4524h implements AbstractC17742ag<C4523g> {

    /* renamed from: a */
    protected AbstractC17789b f13181a;

    /* renamed from: b */
    private boolean f13182b;

    /* renamed from: a */
    protected void m55471a() {
    }

    /* renamed from: a */
    protected void mo55464a(String str) {
    }

    /* renamed from: a */
    protected void m55469a(AbstractC19983ag agVar) {
    }

    /* renamed from: a */
    protected void m55468a(ByteString byteString) {
    }

    /* renamed from: b */
    protected void m55467b() {
    }

    /* renamed from: a */
    public final void onNext(C4523g gVar) {
        if (gVar.m55473e()) {
            this.f13182b = true;
            m55469a(gVar.m55476b());
        } else if (gVar.m55475c() != null) {
            mo55464a(gVar.m55475c());
        } else if (gVar.m55474d() != null) {
            m55468a(gVar.m55474d());
        } else if (gVar.m55472f()) {
            m55471a();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public final void onSubscribe(AbstractC17789b bVar) {
        this.f13181a = bVar;
    }

    /* renamed from: c */
    public final void m55466c() {
        AbstractC17789b bVar = this.f13181a;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public final void onComplete() {
        if (this.f13182b) {
            m55467b();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        th.printStackTrace();
    }
}
