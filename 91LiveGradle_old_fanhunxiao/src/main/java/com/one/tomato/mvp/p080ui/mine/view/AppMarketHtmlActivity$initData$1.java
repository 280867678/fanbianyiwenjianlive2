package com.one.tomato.mvp.p080ui.mine.view;

import android.text.TextUtils;
import android.webkit.WebView;
import com.one.tomato.R$id;
import com.one.tomato.entity.MainNotifyBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: com.one.tomato.mvp.ui.mine.view.AppMarketHtmlActivity$initData$1 */
/* compiled from: AppMarketHtmlActivity.kt */
public final class AppMarketHtmlActivity$initData$1 extends ApiDisposableObserver<ArrayList<MainNotifyBean>> {
    final /* synthetic */ Ref$ObjectRef $url;
    final /* synthetic */ AppMarketHtmlActivity this$0;

    AppMarketHtmlActivity$initData$1(AppMarketHtmlActivity appMarketHtmlActivity, Ref$ObjectRef ref$ObjectRef) {
        this.this$0 = appMarketHtmlActivity;
        this.$url = ref$ObjectRef;
    }

    public void onResult(ArrayList<MainNotifyBean> arrayList) {
        this.this$0.hideWaitingDialog();
        if (arrayList != null && (!arrayList.isEmpty())) {
            Ref$ObjectRef ref$ObjectRef = this.$url;
            MainNotifyBean mainNotifyBean = arrayList.get(0);
            Intrinsics.checkExpressionValueIsNotNull(mainNotifyBean, "t[0]");
            ref$ObjectRef.element = (T) mainNotifyBean.getLinkUrl();
            if (!TextUtils.isEmpty(this.$url.element)) {
                ((WebView) this.this$0._$_findCachedViewById(R$id.webView)).loadUrl(this.$url.element);
            }
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.hideWaitingDialog();
    }
}
