package com.tomatolive.library.ui.presenter;

import com.tomatolive.library.http.HttpResultPageModel;
import io.reactivex.functions.BiFunction;
import java.util.List;

/* compiled from: lambda */
/* renamed from: com.tomatolive.library.ui.presenter.-$$Lambda$HomeAllPresenter$ArmQqLR41LSQb4pbdjvGPNslaBg  reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class $$Lambda$HomeAllPresenter$ArmQqLR41LSQb4pbdjvGPNslaBg implements BiFunction {
    public static final /* synthetic */ $$Lambda$HomeAllPresenter$ArmQqLR41LSQb4pbdjvGPNslaBg INSTANCE = new $$Lambda$HomeAllPresenter$ArmQqLR41LSQb4pbdjvGPNslaBg();

    private /* synthetic */ $$Lambda$HomeAllPresenter$ArmQqLR41LSQb4pbdjvGPNslaBg() {
    }

    @Override // io.reactivex.functions.BiFunction
    public final Object apply(Object obj, Object obj2) {
        HttpResultPageModel httpResultPageModel = (HttpResultPageModel) obj;
        HomeAllPresenter.lambda$initObservableZip$2(httpResultPageModel, (List) obj2);
        return httpResultPageModel;
    }
}
