package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.entity.p079db.CountryDB;
import com.one.tomato.utils.DBUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.ObservableEmitter;
import p114io.reactivex.ObservableOnSubscribe;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.CountryCodePresenter$requestListFromDB$1 */
/* compiled from: CountryCodePresenter.kt */
public final class CountryCodePresenter$requestListFromDB$1 implements ObservableOnSubscribe<ArrayList<CountryDB>> {
    CountryCodePresenter$requestListFromDB$1() {
    }

    @Override // p114io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter<ArrayList<CountryDB>> observableEmitter) {
        Intrinsics.checkParameterIsNotNull(observableEmitter, "emitter");
        ArrayList<CountryDB> countryList = DBUtil.getCountryList();
        Intrinsics.checkExpressionValueIsNotNull(countryList, "DBUtil.getCountryList()");
        observableEmitter.onNext(countryList);
        observableEmitter.onComplete();
    }
}
