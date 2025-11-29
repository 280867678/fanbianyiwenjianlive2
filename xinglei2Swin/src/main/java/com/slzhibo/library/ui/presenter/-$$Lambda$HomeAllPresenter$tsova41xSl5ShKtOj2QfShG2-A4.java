package com.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import io.reactivex.functions.BiFunction;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HomeAllPresenter$tsova41xSl5ShKtOj2QfShG2-A4 implements BiFunction {
    private final /* synthetic */ HomeAllPresenter f$0;

    public /* synthetic */ -$$Lambda$HomeAllPresenter$tsova41xSl5ShKtOj2QfShG2-A4(HomeAllPresenter homeAllPresenter) {
        this.f$0 = homeAllPresenter;
    }

    public final Object apply(Object obj, Object obj2) {
        return this.f$0.lambda$initObservableZip$0$HomeAllPresenter((HttpResultPageModel) obj, (List) obj2);
    }
}
