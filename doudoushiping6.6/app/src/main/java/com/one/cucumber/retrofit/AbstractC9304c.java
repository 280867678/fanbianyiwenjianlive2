package com.one.cucumber.retrofit;

import com.blankj.utilcode.util.NetworkUtils;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.utils.C10650ay;
import com.success.wtsecret.wtsecret.C12050n;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;

/* renamed from: com.one.cucumber.retrofit.c */
/* loaded from: classes4.dex */
public abstract class AbstractC9304c<T> implements AbstractC17742ag<T> {

    /* renamed from: a */
    private AbstractC17789b f30937a;

    /* renamed from: a */
    public abstract void mo40411a(T t);

    /* renamed from: a */
    public abstract void mo40410a(Throwable th);

    @Override // io.reactivex.AbstractC17742ag
    public final void onSubscribe(AbstractC17789b bVar) {
        this.f30937a = bVar;
        if (!NetworkUtils.m60040b()) {
            C10650ay.m36472a(C8607R.string.network_disconnnect);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public final void onNext(T t) {
        HttpResult httpResult = (HttpResult) t;
        if (httpResult.code == 0) {
            mo40411a((AbstractC9304c<T>) t);
            return;
        }
        C9325n.m40404a(new ServerException(httpResult.code, httpResult.msg));
        onError(new ServerException(httpResult.code, httpResult.msg));
    }

    @Override // io.reactivex.AbstractC17742ag
    public final void onError(Throwable th) {
        C12050n.m31511d(1001);
        this.f30937a.dispose();
        mo40410a((Throwable) C9325n.m40404a(th));
    }

    @Override // io.reactivex.AbstractC17742ag
    public final void onComplete() {
        this.f30937a.dispose();
    }
}
