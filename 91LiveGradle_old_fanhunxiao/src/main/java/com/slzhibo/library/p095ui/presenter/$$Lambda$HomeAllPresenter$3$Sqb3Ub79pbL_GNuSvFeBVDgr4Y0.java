package com.slzhibo.library.p095ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import p114io.reactivex.Observable;
import p114io.reactivex.functions.Function;

/* renamed from: com.slzhibo.library.ui.presenter.-$$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0 implements Function {
    public static final /* synthetic */ $$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0 INSTANCE = new $$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0();

    private /* synthetic */ $$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0() {
    }

    @Override // p114io.reactivex.functions.Function
    public final Object apply(Object obj) {
        return Observable.just(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
    }
}
