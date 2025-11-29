package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.Intent;
import android.net.Uri;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.MakePhoneCallParamsBean;
import com.tencent.smtt.sdk.WebView;

class MakePhoneCallImpl$1 implements Runnable {
    final /* synthetic */ MakePhoneCallImpl this$0;
    final /* synthetic */ MakePhoneCallParamsBean val$paramsBean;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    MakePhoneCallImpl$1(MakePhoneCallImpl makePhoneCallImpl, MakePhoneCallParamsBean makePhoneCallParamsBean, IWebFragmentController iWebFragmentController) {
        this.this$0 = makePhoneCallImpl;
        this.val$paramsBean = makePhoneCallParamsBean;
        this.val$webViewFragment = iWebFragmentController;
    }

    public void run() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.CALL");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(WebView.SCHEME_TEL);
            stringBuilder.append(this.val$paramsBean.getPhoneNumber());
            intent.setData(Uri.parse(stringBuilder.toString()));
            this.val$webViewFragment.getActivity().startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
