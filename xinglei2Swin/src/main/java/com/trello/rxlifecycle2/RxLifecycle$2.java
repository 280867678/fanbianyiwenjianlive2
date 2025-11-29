package com.trello.rxlifecycle2;

import io.reactivex.functions.BiFunction;

class RxLifecycle$2 implements BiFunction<R, R, Boolean> {
    RxLifecycle$2() {
    }

    public Boolean apply(R r, R r2) throws Exception {
        return Boolean.valueOf(r2.equals(r));
    }
}
