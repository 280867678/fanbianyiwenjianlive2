package com.gen.mh.webapps.webEngine.impl;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import com.gen.mh.webapps.listener.IWebBizOperation;
import com.gen.mh.webapps.listener.PageInjectListener;
import com.gen.mh.webapps.listener.PageLoadFinishListener;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.views.DefaultWebView;
import com.gen.mh.webapps.webEngine.WebEngine;

public class DefaultWebEngineImpl implements WebEngine {
    DefaultWebView defaultWebView;

    DefaultWebView getWebView() {
        return this.defaultWebView;
    }

    public void setPadding(int i, int i2, int i3, int i4) {
        if (getWebView() != null) {
            getWebView().setPadding(i, i2, i3, i4);
        }
    }

    public View provideView() {
        return getWebView();
    }

    public WebEngine init(Context context) {
        this.defaultWebView = new DefaultWebView(context);
        Logger.i("当前使用默认引擎");
        return this;
    }

    public void destroy() {
        Logger.i("destroy");
        if (getWebView() != null) {
            getWebView().loadUrl("about:blank");
            getWebView().destroy();
            this.defaultWebView = null;
        }
    }

    public void onPause() {
        if (getWebView() != null) {
            getWebView().onPause();
        }
    }

    public void onResume() {
        if (getWebView() != null) {
            getWebView().onResume();
        }
    }

    public LayoutParams getLayoutParams() {
        return getWebView() != null ? getWebView().getLayoutParams() : null;
    }

    public void setLayoutParams(LayoutParams layoutParams) {
        if (getWebView() != null) {
            getWebView().setLayoutParams(layoutParams);
        }
    }

    public String getUserAgentString() {
        return getWebView() != null ? getWebView().getSettings().getUserAgentString() : "";
    }

    public void setUserAgent(String str) {
        if (getWebView() != null) {
            getWebView().getSettings().setUserAgentString(str);
        }
    }

    public void addJavascriptInterface(Object obj, String str) {
        if (getWebView() != null) {
            getWebView().addJavascriptInterface(obj, str);
        }
    }

    public void loadUrl(String str) {
        if (getWebView() != null) {
            getWebView().loadUrl(str);
        }
    }

    public void setBackgroundColor(int i) {
        if (getWebView() != null) {
            getWebView().setBackgroundColor(i);
        }
    }

    public void setWebViewCallback(IWebBizOperation iWebBizOperation) {
        if (getWebView() != null) {
            getWebView().setWebViewCallback(iWebBizOperation);
        }
    }

    public boolean isDirty() {
        if (getWebView() == null) {
            return false;
        }
        return getWebView().isDirty();
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (getWebView() != null) {
            getWebView().loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (getWebView() != null) {
            getWebView().getPaxWebChromeClient().onActivityResult(i, i2, intent);
        }
    }

    public String getOriginalUrl() {
        return getWebView() != null ? getWebView().getOriginalUrl() : "";
    }

    public void setScroll(boolean z) {
        if (getWebView() != null) {
            getWebView().setScroll(z);
        }
    }

    public void setPageLoadFinishCallBack(PageLoadFinishListener pageLoadFinishListener) {
        if (getWebView() != null) {
            getWebView().setPageLoadFinishListener(pageLoadFinishListener);
        }
    }

    public void setPageInjectListener(PageInjectListener pageInjectListener) {
        if (getWebView() != null) {
            getWebView().setPageInjectListener(pageInjectListener);
        }
    }

    public boolean hasHistory() {
        return getWebView() != null ? getWebView().canGoBack() : false;
    }

    public void goBack() {
        if (getWebView() != null) {
            getWebView().goBack();
        }
    }

    public void executeJs(String str) {
        if (getWebView() != null) {
            getWebView().executeJs(str);
        }
    }

    public void setNeedInject(boolean z) {
        if (getWebView() != null) {
            getWebView().setNeedInject(z);
        }
    }

    public void reload() {
        if (getWebView() != null) {
            getWebView().reload();
        }
    }

    public void requestLayout() {
        if (getWebView() != null) {
            getWebView().requestLayout();
        }
    }
}
