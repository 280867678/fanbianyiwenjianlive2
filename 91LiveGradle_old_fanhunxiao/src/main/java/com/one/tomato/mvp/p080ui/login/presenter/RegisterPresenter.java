package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView;
import com.one.tomato.mvp.p080ui.login.impl.IRegisterContact;
import com.one.tomato.utils.RxUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.RegisterPresenter */
/* compiled from: RegisterPresenter.kt */
public final class RegisterPresenter extends LoginPresenter implements IRegisterContact {
    public static final /* synthetic */ ILoginContact$ILoginView access$getMView$p(RegisterPresenter registerPresenter) {
        return (ILoginContact$ILoginView) registerPresenter.getMView();
    }

    public void requestRegisterUpdate(Map<String, Object> map) {
        Intrinsics.checkParameterIsNotNull(map, "paramsMap");
        ApiImplService.Companion.getApiImplService().requestRegisterUpdate(map).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new RegisterPresenter$requestRegisterUpdate$1(this));
    }

    public void verifyPhoneCode(Map<String, Object> map) {
        Intrinsics.checkParameterIsNotNull(map, "paramsMap");
        ApiImplService.Companion.getApiImplService().verifyPhoneCode(map).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new RegisterPresenter$verifyPhoneCode$1(this)).subscribe(new RegisterPresenter$verifyPhoneCode$2(this));
    }

    public final void varifyEmail(Map<String, Object> map) {
        Intrinsics.checkParameterIsNotNull(map, "paramsMap");
        ApiImplService.Companion.getApiImplService().varifyEmail(map).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new RegisterPresenter$varifyEmail$1(this)).subscribe(new RegisterPresenter$varifyEmail$2(this));
    }
}
