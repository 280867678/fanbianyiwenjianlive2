package p067e.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.functions.Function;

/* compiled from: lambda */
/* renamed from: e.t.a.h.e.c */
/* loaded from: classes2.dex */
public final /* synthetic */ class C5209c implements Function {

    /* renamed from: b */
    public static final /* synthetic */ C5209c f18127b = new C5209c();

    private /* synthetic */ C5209c() {
    }

    @Override // p481f.p482a.p483a0.Function
    public final Object apply(Object obj) {
        ObservableSource a;
        a = Observable.m503a(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
        return a;
    }
}
