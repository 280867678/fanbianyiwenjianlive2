package p067e.slzhibo.library.http;

import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import io1.reactivex.Observable;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: e.t.a.g.i */
/* loaded from: classes2.dex */
public class HttpRxObservable {
    /* renamed from: a */
    public static Observable m4323a(Observable mVar) {
        return mVar.m484c(new ServerResultFunction()).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a());
    }

    /* renamed from: a */
    public static Observable m4322a(Observable mVar, LifecycleProvider lifecycleProvider) {
        if (lifecycleProvider != null) {
            return mVar.m484c(new ServerResultFunction()).m508a((ObservableTransformer) lifecycleProvider.bindToLifecycle()).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a());
        }
        return m4323a(mVar);
    }
}
