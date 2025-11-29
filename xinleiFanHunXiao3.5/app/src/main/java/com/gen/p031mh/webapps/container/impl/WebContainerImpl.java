package com.gen.p031mh.webapps.container.impl;

import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazonaws.services.p025s3.internal.Constants;
import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.container.BaseContainerFragment;
import com.gen.p031mh.webapps.listener.JSResponseListener;
import com.gen.p031mh.webapps.listener.JavascriptObject;
import com.gen.p031mh.webapps.listener.PageInjectListener;
import com.gen.p031mh.webapps.listener.PageLoadFinishListener;
import com.gen.p031mh.webapps.pugins.HrefPlugin;
import com.gen.p031mh.webapps.pugins.RequestPlugin;
import com.gen.p031mh.webapps.utils.Logger;
import com.gen.p031mh.webapps.utils.ResourcesLoader;
import com.gen.p031mh.webapps.utils.Utils;
import com.gen.p031mh.webapps.webEngine.WebEngine;
import com.gen.p031mh.webapps.webEngine.WebEngineManager;
import com.github.amr.mimetypes.MimeType;
import com.github.amr.mimetypes.MimeTypes;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;

/* renamed from: com.gen.mh.webapps.container.impl.WebContainerImpl */
/* loaded from: classes7.dex */
public class WebContainerImpl extends BaseContainerFragment implements PageLoadFinishListener {
    String url;
    WebEngine webView;
    private Hashtable<String, String> cacheData = new Hashtable<>();
    List<Runnable> runnableList = new ArrayList();
    boolean isLoaded = false;
    boolean isFirst = true;

    @Override // com.gen.p031mh.webapps.container.BaseContainerFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        initWebView();
        return this.webView.provideView();
    }

    private void initWebView() {
        this.webView = WebEngineManager.getInstance().initWebEngine().init(getContext());
        this.webView.setPadding(0, 0, 0, 0);
        this.webView.setUserAgent(this.webView.getUserAgentString() + " WebApp/Android/" + Utils.SDK_VERSION);
        this.webView.addJavascriptInterface(new JavascriptObject(this.cacheData, this.plugins, this.webView, this.webFragmentController), "_api");
        this.webView.setWebViewCallback(this.webFragmentController.getBizOperation());
        this.webView.setPageLoadFinishCallBack(this);
        this.webView.setNeedInject(this.webFragmentController.isUseApi());
        if (this.webFragmentController.isOnline()) {
            this.webView.setPageInjectListener(new PageInjectListener() { // from class: com.gen.mh.webapps.container.impl.WebContainerImpl.1
                @Override // com.gen.p031mh.webapps.listener.PageInjectListener
                public String provideDefaultPath() {
                    return ((BaseContainerFragment) WebContainerImpl.this).webFragmentController.getDefaultsPath();
                }

                @Override // com.gen.p031mh.webapps.listener.PageInjectListener
                public ResourcesLoader.ResourceType provideResourceType() {
                    return ((BaseContainerFragment) WebContainerImpl.this).webFragmentController.getResourceType();
                }

                @Override // com.gen.p031mh.webapps.listener.PageInjectListener
                public boolean aem() {
                    return ((BaseContainerFragment) WebContainerImpl.this).webFragmentController.isAem();
                }
            });
        }
        this.webView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        this.webView.setBackgroundColor(0);
        MimeTypes.getInstance().register(new MimeType("text/css", "wxss"));
        MimeTypes.getInstance().register(new MimeType(org.eclipse.jetty.http.MimeTypes.TEXT_XML, "wxml"));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.url != null && !this.isLoaded) {
            Logger.m1536e("onViewCreated load");
            this.webView.loadUrl(this.url);
        }
    }

    @Override // com.gen.p031mh.webapps.container.BaseContainerFragment, com.gen.p031mh.webapps.container.Container
    public void start(String str, String str2) {
        this.url = str;
        if (this.webView != null && !this.isLoaded) {
            this.isLoaded = true;
            Logger.m1536e("onStart load");
            this.webView.loadUrl(str);
        }
    }

    @Override // com.gen.p031mh.webapps.listener.PageLoadFinishListener
    public void onLoadPageFinish(String str) {
        this.webFragmentController.onLoadPageFinish(str);
    }

    @Override // com.gen.p031mh.webapps.listener.PageLoadFinishListener
    public void onLoadPageError(RuntimeException runtimeException) {
        if (this.isFirst) {
            this.webFragmentController.onLoadPageError(runtimeException);
            this.isFirst = false;
            return;
        }
        Logger.m1535e("WebView", runtimeException.getMessage());
    }

    @Override // com.gen.p031mh.webapps.container.BaseContainerFragment, com.gen.p031mh.webapps.container.Container
    public WebEngine getWebEngine() {
        return this.webView;
    }

    @Override // com.gen.p031mh.webapps.container.BaseContainerFragment, com.gen.p031mh.webapps.container.Container
    public void initWorkPlugin(Hashtable<String, Plugin> hashtable, Plugin.Executor executor, String str) {
        super.initWorkPlugin(hashtable, executor, str);
        registerWorkerPlugin(new RequestPlugin(), hashtable, executor);
        registerWorkerPlugin(new HrefPlugin(), hashtable, executor);
        registerWorkerPlugin(getWorkerNativeViewPlugin(), hashtable, executor);
    }

    @Override // com.gen.p031mh.webapps.container.BaseContainerFragment, com.gen.p031mh.webapps.container.Container
    public void close() {
        super.close();
        WebEngine webEngine = this.webView;
        if (webEngine != null) {
            webEngine.destroy();
        }
    }

    @Override // com.gen.p031mh.webapps.container.BaseContainerFragment, com.gen.p031mh.webapps.Plugin.Executor
    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
        String str2;
        if (this.webView == null) {
            Log.e(WebContainerImpl.class.getSimpleName(), "WebView not init!");
            return;
        }
        String str3 = "" + new Date().getTime() + Math.random();
        if (jSResponseListener != null) {
            this.responsePlugin.getResponseListeners().put(str3, jSResponseListener);
        }
        if (obj == null) {
            str2 = Base64.encodeToString(Constants.NULL_VERSION_ID.getBytes(), 0);
        } else {
            str2 = Base64.encodeToString(new Gson().toJson(obj).getBytes(), 0);
        }
        WebViewRunnable webViewRunnable = new WebViewRunnable(str3, str2, str);
        this.runnableList.add(webViewRunnable);
        this.webFragmentController.getHandler().post(webViewRunnable);
    }

    @Override // com.gen.p031mh.webapps.container.BaseContainerFragment, com.gen.p031mh.webapps.container.Container
    public List<Runnable> getRunnable() {
        return this.runnableList;
    }

    @Override // com.gen.p031mh.webapps.container.BaseContainerFragment, com.gen.p031mh.webapps.container.Container
    public void releaseRunnableList() {
        super.releaseRunnableList();
        List<Runnable> list = this.runnableList;
        if (list != null) {
            list.clear();
        }
        this.runnableList = null;
    }

    /* renamed from: com.gen.mh.webapps.container.impl.WebContainerImpl$WebViewRunnable */
    /* loaded from: classes7.dex */
    public class WebViewRunnable implements Runnable {
        private String base64;

        /* renamed from: id */
        private String f1111id;
        private String name;

        public WebViewRunnable(String str, String str2, String str3) {
            this.f1111id = str;
            this.base64 = str2;
            this.name = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebContainerImpl.this.cacheData.put(this.f1111id, this.base64);
                if (WebContainerImpl.this.webView != null) {
                    WebEngine webEngine = WebContainerImpl.this.webView;
                    webEngine.executeJs("javascript:window.native.notify2('" + this.name + "', '" + this.f1111id + "')");
                }
            } catch (Exception e) {
                WebEngine webEngine2 = WebContainerImpl.this.webView;
                if (webEngine2 != null) {
                    Logger.m1533i("dirty", Boolean.valueOf(webEngine2.isDirty()));
                }
                e.printStackTrace();
            }
            List<Runnable> list = WebContainerImpl.this.runnableList;
            if (list != null) {
                list.remove(this);
            }
        }
    }

    @Override // com.gen.p031mh.webapps.container.Container
    public void release() {
        WebEngine webEngine = this.webView;
        if (webEngine != null) {
            webEngine.destroy();
            this.webView = null;
        }
    }
}
