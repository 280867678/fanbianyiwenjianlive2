package com.seven.movie.home.mvp.presenter;

import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.internal.AroundClosure;

public class NewerHomePresenter$AjcClosure1 extends AroundClosure {
    public NewerHomePresenter$AjcClosure1(Object[] objArr) {
        super(objArr);
    }

    public Object run(Object[] objArr) {
        objArr = this.state;
        NewerHomePresenter.onCashClick_aroundBody0((NewerHomePresenter) objArr[0], (JoinPoint) objArr[1]);
        return null;
    }
}
