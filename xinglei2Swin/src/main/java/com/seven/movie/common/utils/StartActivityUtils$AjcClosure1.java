package com.seven.movie.common.utils;

import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.internal.AroundClosure;

public class StartActivityUtils$AjcClosure1 extends AroundClosure {
    public StartActivityUtils$AjcClosure1(Object[] objArr) {
        super(objArr);
    }

    public Object run(Object[] objArr) {
        StartActivityUtils.upload_aroundBody0((JoinPoint) this.state[0]);
        return null;
    }
}
