package com.jess.arms.mvp;

import android.app.Activity;
import androidx.annotation.NonNull;

public interface IView {
    Activity getHActivity();

    void hiddenLoading();

    void killMyself();

    void showDefaultView();

    void showEmptyView();

    void showEmptyView(String str);

    void showErrorView();

    void showLoadingView();

    void showMessage(@NonNull String str);

    void showNoNetworkView();
}
