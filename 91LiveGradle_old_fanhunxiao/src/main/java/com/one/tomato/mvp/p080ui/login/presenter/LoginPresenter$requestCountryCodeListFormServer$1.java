package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.entity.p079db.CountryDB;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.DBUtil;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.LoginPresenter$requestCountryCodeListFormServer$1 */
/* compiled from: LoginPresenter.kt */
public final class LoginPresenter$requestCountryCodeListFormServer$1 extends ApiDisposableObserver<ArrayList<CountryDB>> {
    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
    }

    LoginPresenter$requestCountryCodeListFormServer$1() {
    }

    public void onResult(ArrayList<CountryDB> arrayList) {
        if (arrayList != null && (!arrayList.isEmpty())) {
            DBUtil.saveCountryList(arrayList);
        }
    }
}
