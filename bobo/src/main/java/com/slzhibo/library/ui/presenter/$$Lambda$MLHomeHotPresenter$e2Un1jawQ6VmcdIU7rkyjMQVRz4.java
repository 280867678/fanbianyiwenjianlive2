package com.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

/* renamed from: com.slzhibo.library.ui.presenter.-$$Lambda$MLHomeHotPresenter$e2Un1jawQ6VmcdIU7rkyjMQVRz4  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$MLHomeHotPresenter$e2Un1jawQ6VmcdIU7rkyjMQVRz4 implements Function {
    public static final /* synthetic */ $$Lambda$MLHomeHotPresenter$e2Un1jawQ6VmcdIU7rkyjMQVRz4 INSTANCE = new $$Lambda$MLHomeHotPresenter$e2Un1jawQ6VmcdIU7rkyjMQVRz4();

    private /* synthetic */ $$Lambda$MLHomeHotPresenter$e2Un1jawQ6VmcdIU7rkyjMQVRz4() {
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        return Observable.just(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
    }
}
