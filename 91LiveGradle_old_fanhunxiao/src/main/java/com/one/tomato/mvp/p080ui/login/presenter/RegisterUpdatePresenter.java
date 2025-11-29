package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.login.impl.IRegisterUpdateContact;
import com.one.tomato.mvp.p080ui.login.impl.IRegisterUpdateContact$IRegisterUpdateView;
import com.one.tomato.utils.RxUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.RegisterUpdatePresenter */
public final class RegisterUpdatePresenter extends MvpBasePresenter<IRegisterUpdateContact$IRegisterUpdateView> implements IRegisterUpdateContact {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public static final /* synthetic */ IRegisterUpdateContact$IRegisterUpdateView access$getMView$p(RegisterUpdatePresenter registerUpdatePresenter) {
        return (IRegisterUpdateContact$IRegisterUpdateView) registerUpdatePresenter.getMView();
    }

    public void requestUpdateUserInfo(Map<String, Object> map) {
        Intrinsics.checkParameterIsNotNull(map, "map");
        ApiImplService.Companion.getApiImplService().requestUpdateUserInfo(map).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new RegisterUpdatePresenter$requestUpdateUserInfo$1(this));
    }
}
