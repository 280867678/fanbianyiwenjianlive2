package p067e.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import java.util.List;
import io1.reactivex.functions.BiFunction;

/* compiled from: lambda */
/* renamed from: e.t.a.h.e.d */
/* loaded from: classes2.dex */
public final /* synthetic */ class C5337d implements BiFunction {

    /* renamed from: a */
    public static final /* synthetic */ C5337d f18245a = new C5337d();

    private /* synthetic */ C5337d() {
    }

    @Override // p481f.p482a.p483a0.BiFunction
    public final Object apply(Object obj, Object obj2) {
        HttpResultPageModel httpResultPageModel = (HttpResultPageModel) obj;
        HomeAllPresenter.m4219a(httpResultPageModel, (List) obj2);
        return httpResultPageModel;
    }
}
