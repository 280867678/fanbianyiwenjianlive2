package p067e.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.functions.Function;

/* compiled from: lambda */
/* renamed from: e.t.a.h.e.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C5190a implements Function {

    /* renamed from: b */
    public static final /* synthetic */ C5190a f18109b = new C5190a();

    private /* synthetic */ C5190a() {
    }

    @Override // p481f.p482a.p483a0.Function
    public final Object apply(Object obj) {
        ObservableSource a;
        a = Observable.m503a(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
        return a;
    }
}
