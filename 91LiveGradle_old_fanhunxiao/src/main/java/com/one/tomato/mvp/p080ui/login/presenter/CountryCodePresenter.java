package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.login.impl.ICountryCodeContact;
import com.one.tomato.mvp.p080ui.login.impl.ICountryCodeContact$ICountryCodeView;
import com.one.tomato.utils.RxUtils;
import p114io.reactivex.Observable;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.CountryCodePresenter */
/* compiled from: CountryCodePresenter.kt */
public final class CountryCodePresenter extends MvpBasePresenter<ICountryCodeContact$ICountryCodeView> implements ICountryCodeContact {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public static final /* synthetic */ ICountryCodeContact$ICountryCodeView access$getMView$p(CountryCodePresenter countryCodePresenter) {
        return (ICountryCodeContact$ICountryCodeView) countryCodePresenter.getMView();
    }

    public void requestListFromDB() {
        Observable.create(new CountryCodePresenter$requestListFromDB$1()).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).subscribe(new CountryCodePresenter$requestListFromDB$2(this));
    }

    public void requestListFromServer() {
        ApiImplService.Companion.getApiImplService().getCountryList().compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).subscribe(new CountryCodePresenter$requestListFromServer$1(this));
    }
}
