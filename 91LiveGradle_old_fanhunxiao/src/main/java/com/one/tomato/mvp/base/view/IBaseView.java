package com.one.tomato.mvp.base.view;

import com.trello.rxlifecycle2.LifecycleProvider;

/* compiled from: IBaseView.kt */
public interface IBaseView {
    void dismissDialog();

    LifecycleProvider<?> getLifecycleProvider();

    void onError(String str);

    void showDialog();
}
