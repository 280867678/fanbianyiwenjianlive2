package com.jess.arms.mvp;

import android.app.Activity;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public interface IView {

    /* renamed from: com.jess.arms.mvp.IView$-CC  reason: invalid class name */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class CC {
        public static void $default$hiddenLoading(IView iView) {
        }

        public static void $default$killMyself(IView iView) {
        }

        public static void $default$showDefaultView(IView iView) {
        }

        public static void $default$showEmptyView(IView iView) {
        }

        public static void $default$showEmptyView(IView iView, String str) {
        }

        public static void $default$showErrorView(IView iView) {
        }

        public static void $default$showLoadingView(IView iView) {
        }

        public static void $default$showMessage(@NonNull IView iView, String str) {
        }

        public static void $default$showNoNetworkView(IView iView) {
        }
    }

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
