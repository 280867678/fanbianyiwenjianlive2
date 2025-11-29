package com.one.tomato.mvp.base.view;

import com.trello.rxlifecycle2.LifecycleProvider;

/* compiled from: IBaseView.kt */
/* loaded from: classes3.dex */
public interface IBaseView {
    void dismissDialog();

    LifecycleProvider<?> getLifecycleProvider();

    void onError(String str);

    void showDialog();
}
