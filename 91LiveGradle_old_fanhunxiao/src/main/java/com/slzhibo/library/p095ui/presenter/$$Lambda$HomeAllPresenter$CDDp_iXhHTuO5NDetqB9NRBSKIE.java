package com.slzhibo.library.p095ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import p114io.reactivex.Observable;
import p114io.reactivex.functions.Function;

/* renamed from: com.slzhibo.library.ui.presenter.-$$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE implements Function {
    public static final /* synthetic */ $$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE INSTANCE = new $$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE();

    private /* synthetic */ $$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE() {
    }

    @Override // p114io.reactivex.functions.Function
    public final Object apply(Object obj) {
        return Observable.just(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
    }
}
