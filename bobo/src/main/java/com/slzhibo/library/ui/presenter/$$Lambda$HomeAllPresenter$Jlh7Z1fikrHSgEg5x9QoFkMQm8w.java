package com.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

/* renamed from: com.slzhibo.library.ui.presenter.-$$Lambda$HomeAllPresenter$Jlh7Z1fikrHSgEg5x9QoFkMQm8w  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$HomeAllPresenter$Jlh7Z1fikrHSgEg5x9QoFkMQm8w implements Function {
    public static final /* synthetic */ $$Lambda$HomeAllPresenter$Jlh7Z1fikrHSgEg5x9QoFkMQm8w INSTANCE = new $$Lambda$HomeAllPresenter$Jlh7Z1fikrHSgEg5x9QoFkMQm8w();

    private /* synthetic */ $$Lambda$HomeAllPresenter$Jlh7Z1fikrHSgEg5x9QoFkMQm8w() {
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        return Observable.just(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
    }
}
