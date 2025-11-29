package com.tomatolive.library.ui.presenter;

import com.tomatolive.library.http.HttpResultPageModel;
import com.tomatolive.library.utils.AppUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;

/* compiled from: lambda */
/* renamed from: com.tomatolive.library.ui.presenter.-$$Lambda$HomeAllPresenter$f_Fn4XxGwl8qZzCKDjdjde1mBpM  reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class $$Lambda$HomeAllPresenter$f_Fn4XxGwl8qZzCKDjdjde1mBpM implements Function {
    public static final /* synthetic */ $$Lambda$HomeAllPresenter$f_Fn4XxGwl8qZzCKDjdjde1mBpM INSTANCE = new $$Lambda$HomeAllPresenter$f_Fn4XxGwl8qZzCKDjdjde1mBpM();

    private /* synthetic */ $$Lambda$HomeAllPresenter$f_Fn4XxGwl8qZzCKDjdjde1mBpM() {
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        ObservableSource just;
        just = Observable.just(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
        return just;
    }
}
