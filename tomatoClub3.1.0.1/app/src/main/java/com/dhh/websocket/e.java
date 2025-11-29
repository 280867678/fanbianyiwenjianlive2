package com.dhh.websocket;

import io.reactivex.disposables.b;
import io.reactivex.u;
import okhttp3.WebSocket;
import okio.ByteString;

/* compiled from: WebSocketSubscriber.java */
/* loaded from: classes.dex */
public abstract class e implements u<d> {
    private boolean a;
    protected b b;

    /* renamed from: a */
    public final void onNext(d dVar) {
        if (dVar.d()) {
            this.a = true;
            a(dVar.c());
        } else if (dVar.b() != null) {
            a(dVar.b());
        } else if (dVar.a() != null) {
            a(dVar.a());
        } else if (dVar.e()) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(String str) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(WebSocket webSocket) {
    }

    protected void a(ByteString byteString) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
    }

    @Override // io.reactivex.u
    public final void onComplete() {
        if (this.a) {
            b();
        }
    }

    @Override // io.reactivex.u
    public void onError(Throwable th) {
        th.printStackTrace();
    }

    @Override // io.reactivex.u
    public final void onSubscribe(b bVar) {
        this.b = bVar;
    }

    public final void a() {
        b bVar = this.b;
        if (bVar != null) {
            bVar.dispose();
        }
    }
}
