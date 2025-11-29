package p013c.p059c.p060a.p062b;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* compiled from: lambda */
/* renamed from: c.c.a.b.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1042a implements ObservableTransformer {

    /* renamed from: a */
    public static final /* synthetic */ C1042a f6997a = new C1042a();

    private /* synthetic */ C1042a() {
    }

    @Override // io.reactivex.ObservableTransformer
    /* renamed from: a */
    public final ObservableSource mo5672a(Observable observable) {
        ObservableSource a;
        a = observable.m5688b(Schedulers.m4529b()).m5684c(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a());
        return a;
    }
}
