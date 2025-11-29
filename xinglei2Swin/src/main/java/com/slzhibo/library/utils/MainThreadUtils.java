package com.slzhibo.library.utils;

import android.annotation.SuppressLint;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;

public class MainThreadUtils {

    public interface Action {
        void action();
    }

    private static class SingletonHolder {
        private static final MainThreadUtils INSTANCE = new MainThreadUtils();

        private SingletonHolder() {
        }
    }

    public static MainThreadUtils getInstance() {
        return SingletonHolder.INSTANCE;
    }

    @SuppressLint({"CheckResult"})
    public void executeOnMainThread(Action action) {
        Observable.just(Boolean.valueOf(true)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new -$$Lambda$MainThreadUtils$Y9CWo0-dVt5-bQstu2J-IidbUCw(action));
    }

    static /* synthetic */ void lambda$executeOnMainThread$0(Action action, Boolean bool) throws Exception {
        if (action != null) {
            action.action();
        }
    }
}
