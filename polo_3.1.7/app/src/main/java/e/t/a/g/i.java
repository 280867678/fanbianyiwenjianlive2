package e.t.a.g;

import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import f.a.f0.b;
import f.a.m;
import f.a.q;
import f.a.x.c.a;

/* compiled from: HttpRxObservable.java */
/* loaded from: classes2.dex */
public class i {
    public static m a(m mVar) {
        return mVar.c(new ServerResultFunction()).d(new HttpResultFunction()).b(b.b()).a(a.a());
    }

    public static m a(m mVar, LifecycleProvider lifecycleProvider) {
        if (lifecycleProvider != null) {
            return mVar.c(new ServerResultFunction()).a((q) lifecycleProvider.bindToLifecycle()).d(new HttpResultFunction()).b(b.b()).a(a.a());
        }
        return a(mVar);
    }
}
