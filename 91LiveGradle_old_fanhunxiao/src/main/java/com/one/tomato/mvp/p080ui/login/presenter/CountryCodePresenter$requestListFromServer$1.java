package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.entity.p079db.CountryDB;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.login.impl.ICountryCodeContact$ICountryCodeView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.CountryCodePresenter$requestListFromServer$1 */
/* compiled from: CountryCodePresenter.kt */
public final class CountryCodePresenter$requestListFromServer$1 extends ApiDisposableObserver<ArrayList<CountryDB>> {
    final /* synthetic */ CountryCodePresenter this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CountryCodePresenter$requestListFromServer$1(CountryCodePresenter countryCodePresenter) {
        this.this$0 = countryCodePresenter;
    }

    public void onResult(ArrayList<CountryDB> arrayList) {
        ICountryCodeContact$ICountryCodeView access$getMView$p = CountryCodePresenter.access$getMView$p(this.this$0);
        if (access$getMView$p == null) {
            return;
        }
        if (arrayList != null) {
            access$getMView$p.handleCountryListFromServer(arrayList);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        ICountryCodeContact$ICountryCodeView access$getMView$p = CountryCodePresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.onError(responseThrowable != null ? responseThrowable.getThrowableMessage() : null);
        }
    }
}
