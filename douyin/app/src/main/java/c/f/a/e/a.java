package c.f.a.e;

import c.f.a.i.d;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.b;
import com.lzy.okgo.request.base.Request;

/* compiled from: AbsCallback.java */
/* loaded from: classes2.dex */
public abstract class a<T> implements c<T> {
    @Override // c.f.a.e.c
    public void downloadProgress(Progress progress) {
    }

    @Override // c.f.a.e.c
    public void onCacheSuccess(b<T> bVar) {
    }

    @Override // c.f.a.e.c
    public void onError(b<T> bVar) {
        d.a(bVar.c());
    }

    @Override // c.f.a.e.c
    public void onFinish() {
    }

    @Override // c.f.a.e.c
    public void onStart(Request<T, ? extends Request> request) {
    }

    @Override // c.f.a.e.c
    public void uploadProgress(Progress progress) {
    }
}
