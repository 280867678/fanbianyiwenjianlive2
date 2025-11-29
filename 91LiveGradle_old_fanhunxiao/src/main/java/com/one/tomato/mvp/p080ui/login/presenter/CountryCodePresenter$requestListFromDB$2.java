package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.entity.p079db.CountryDB;
import com.one.tomato.mvp.p080ui.login.impl.ICountryCodeContact$ICountryCodeView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.Observer;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.CountryCodePresenter$requestListFromDB$2 */
/* compiled from: CountryCodePresenter.kt */
public final class CountryCodePresenter$requestListFromDB$2 implements Observer<ArrayList<CountryDB>> {
    final /* synthetic */ CountryCodePresenter this$0;

    @Override // p114io.reactivex.Observer
    public void onComplete() {
    }

    @Override // p114io.reactivex.Observer
    public void onError(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "e");
    }

    @Override // p114io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        Intrinsics.checkParameterIsNotNull(disposable, "d");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CountryCodePresenter$requestListFromDB$2(CountryCodePresenter countryCodePresenter) {
        this.this$0 = countryCodePresenter;
    }

    public void onNext(ArrayList<CountryDB> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "t");
        ICountryCodeContact$ICountryCodeView access$getMView$p = CountryCodePresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handleCountryListFromDB(arrayList);
        }
    }
}
