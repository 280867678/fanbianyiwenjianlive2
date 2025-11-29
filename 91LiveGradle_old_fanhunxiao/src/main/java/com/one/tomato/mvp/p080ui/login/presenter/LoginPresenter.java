package com.one.tomato.mvp.p080ui.login.presenter;

import android.support.p002v4.app.NotificationCompat;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.login.impl.ILoginContact;
import com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView;
import com.one.tomato.utils.RxUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.Observable;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.LoginPresenter */
/* compiled from: LoginPresenter.kt */
public class LoginPresenter extends MvpBasePresenter<ILoginContact$ILoginView> implements ILoginContact {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public static final /* synthetic */ ILoginContact$ILoginView access$getMView$p(LoginPresenter loginPresenter) {
        return (ILoginContact$ILoginView) loginPresenter.getMView();
    }

    public void requestPhoneCode(String str, String str2, String str3, int i) {
        Intrinsics.checkParameterIsNotNull(str, "url");
        Intrinsics.checkParameterIsNotNull(str2, "countryCode");
        Intrinsics.checkParameterIsNotNull(str3, "phone");
        ApiImplService.Companion.getApiImplService().requestPhoneCode(str, str2, str3, i).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new LoginPresenter$requestPhoneCode$1(this)).subscribe(new LoginPresenter$requestPhoneCode$2(this));
    }

    public void requestLogin(String str, Map<String, Object> map, boolean z) {
        Intrinsics.checkParameterIsNotNull(str, "url");
        Intrinsics.checkParameterIsNotNull(map, "paramsMap");
        ApiImplService.Companion.getApiImplService().requestLogin(str, map).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new LoginPresenter$requestLogin$1(this, z));
    }

    public void requestCountryCodeFromDB() {
        Observable.create(new LoginPresenter$requestCountryCodeFromDB$1()).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).subscribe(new LoginPresenter$requestCountryCodeFromDB$2(this));
    }

    /* access modifiers changed from: private */
    public final void requestCountryCodeListFormServer() {
        ApiImplService.Companion.getApiImplService().getCountryList().subscribeOn(Schedulers.m3306io()).observeOn(Schedulers.m3306io()).subscribe(new LoginPresenter$requestCountryCodeListFormServer$1());
    }

    public final void senMail(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, NotificationCompat.CATEGORY_EMAIL);
        ApiImplService.Companion.getApiImplService().senMail(str, i).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new LoginPresenter$senMail$1(this)).subscribe(new LoginPresenter$senMail$2(this));
    }

    public final void forgetPsBySendEmail(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, NotificationCompat.CATEGORY_EMAIL);
        ApiImplService.Companion.getApiImplService().senMail(str, i).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new LoginPresenter$forgetPsBySendEmail$1(this)).subscribe(new LoginPresenter$forgetPsBySendEmail$2(this));
    }

    public final void forgetPsBySendPhone(String str, String str2, int i) {
        Intrinsics.checkParameterIsNotNull(str, "countryCode");
        Intrinsics.checkParameterIsNotNull(str2, "phone");
        ApiImplService.Companion.getApiImplService().forgetPsBySendPhone(str, str2, i).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new LoginPresenter$forgetPsBySendPhone$1(this)).subscribe(new LoginPresenter$forgetPsBySendPhone$2(this));
    }
}
