package com.one.tomato.utils;

import android.content.Context;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* compiled from: PostUtils.kt */
public final class PostUtils$requestBalance$1<T> implements Consumer<Disposable> {
    final /* synthetic */ Context $mContext;

    PostUtils$requestBalance$1(Context context) {
        this.$mContext = context;
    }

    public final void accept(Disposable disposable) {
        Context context = this.$mContext;
        if (context instanceof BaseActivity) {
            ((BaseActivity) context).showWaitingDialog();
        }
        Context context2 = this.$mContext;
        if (context2 instanceof MvpBaseActivity) {
            ((MvpBaseActivity) context2).showWaitingDialog();
        }
    }
}
