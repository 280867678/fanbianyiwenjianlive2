package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.entity.C2388Ad;
import com.one.tomato.entity.p079db.CountryDB;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.Observer;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.LoginPresenter$requestCountryCodeFromDB$2 */
/* compiled from: LoginPresenter.kt */
public final class LoginPresenter$requestCountryCodeFromDB$2 implements Observer<ArrayList<CountryDB>> {
    final /* synthetic */ LoginPresenter this$0;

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
    LoginPresenter$requestCountryCodeFromDB$2(LoginPresenter loginPresenter) {
        this.this$0 = loginPresenter;
    }

    public void onNext(ArrayList<CountryDB> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, C2388Ad.TYPE_LIST);
        if (arrayList.isEmpty()) {
            LoginPresenter.access$requestCountryCodeListFormServer(this.this$0);
        }
    }
}
