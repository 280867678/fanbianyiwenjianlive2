package com.slzhibo.library.p095ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import p114io.reactivex.Observable;
import p114io.reactivex.functions.Function;

/* renamed from: com.slzhibo.library.ui.presenter.-$$Lambda$HomeHotPresenter$4GXTA1VxKXwgTQlqQXgOHhVefNg  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$HomeHotPresenter$4GXTA1VxKXwgTQlqQXgOHhVefNg implements Function {
    public static final /* synthetic */ $$Lambda$HomeHotPresenter$4GXTA1VxKXwgTQlqQXgOHhVefNg INSTANCE = new $$Lambda$HomeHotPresenter$4GXTA1VxKXwgTQlqQXgOHhVefNg();

    private /* synthetic */ $$Lambda$HomeHotPresenter$4GXTA1VxKXwgTQlqQXgOHhVefNg() {
    }

    @Override // p114io.reactivex.functions.Function
    public final Object apply(Object obj) {
        return Observable.just(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
    }
}
