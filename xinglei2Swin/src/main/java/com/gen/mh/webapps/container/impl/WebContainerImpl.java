package com.gen.mh.webapps.container.impl;

import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazonaws.services.s3.internal.Constants;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.container.BaseContainerFragment;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.listener.JavascriptObject;
import com.gen.mh.webapps.listener.PageInjectListener;
import com.gen.mh.webapps.listener.PageLoadFinishListener;
import com.gen.mh.webapps.pugins.HrefPlugin;
import com.gen.mh.webapps.pugins.RequestPlugin;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader.ResourceType;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.webEngine.WebEngine;
import com.gen.mh.webapps.webEngine.WebEngineManager;
import com.github.amr.mimetypes.MimeType;
import com.github.amr.mimetypes.MimeTypes;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;

public class WebContainerImpl extends BaseContainerFragment implements PageLoadFinishListener {
    private Hashtable<String, String> cacheData = new Hashtable();
    boolean isFirst = true;
    boolean isLoaded = false;
    List<Runnable> runnableList = new ArrayList();
    String url;
    WebEngine webView;

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        initWebView();
        return this.webView.provideView();
    }

    private void initWebView() {
        this.webView = WebEngineManager.getInstance().initWebEngine().init(getContext());
        this.webView.setPadding(0, 0, 0, 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.webView.getUserAgentString());
        stringBuilder.append(" WebApp/Android/");
        stringBuilder.append(Utils.SDK_VERSION);
        this.webView.setUserAgent(stringBuilder.toString());
        this.webView.addJavascriptInterface(new JavascriptObject(this.cacheData, this.plugins, this.webView, this.webFragmentController), "_api");
        this.webView.setWebViewCallback(this.webFragmentController.getBizOperation());
        this.webView.setPageLoadFinishCallBack(this);
        this.webView.setNeedInject(this.webFragmentController.isUseApi());
        if (this.webFragmentController.isOnline()) {
            this.webView.setPageInjectListener(new PageInjectListener() {
                public String provideDefaultPath() {
                    return WebContainerImpl.this.webFragmentController.getDefaultsPath();
                }

                public ResourceType provideResourceType() {
                    return WebContainerImpl.this.webFragmentController.getResourceType();
                }

                public boolean aem() {
                    return WebContainerImpl.this.webFragmentController.isAem();
                }
            });
        }
        this.webView.setLayoutParams(new LayoutParams(-1, -1, 1.0f));
        this.webView.setBackgroundColor(0);
        MimeTypes.getInstance().register(new MimeType("text/css", new String[]{"wxss"}));
        MimeTypes.getInstance().register(new MimeType(org.eclipse.jetty.http.MimeTypes.TEXT_XML, new String[]{"wxml"}));
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.url != null && this.isLoaded == null) {
            Logger.e("onViewCreated load");
            this.webView.loadUrl(this.url);
        }
    }

    public void start(String str, String str2) {
        this.url = str;
        if (this.webView != null && this.isLoaded == null) {
            this.isLoaded = true;
            Logger.e("onStart load");
            this.webView.loadUrl(str);
        }
    }

    public void onLoadPageFinish(String str) {
        this.webFragmentController.onLoadPageFinish(str);
    }

    public void onLoadPageError(RuntimeException runtimeException) {
        if (this.isFirst) {
            this.webFragmentController.onLoadPageError(runtimeException);
            this.isFirst = null;
            return;
        }
        Logger.e("WebView", runtimeException.getMessage());
    }

    public WebEngine getWebEngine() {
        return this.webView;
    }

    public void initWorkPlugin(Hashtable<String, Plugin> hashtable, Executor executor, String str) {
        super.initWorkPlugin(hashtable, executor, str);
        registerWorkerPlugin(new RequestPlugin(), hashtable, executor);
        registerWorkerPlugin(new HrefPlugin(), hashtable, executor);
        registerWorkerPlugin(getWorkerNativeViewPlugin(), hashtable, executor);
    }

    public void close() {
        super.close();
        WebEngine webEngine = this.webView;
        if (webEngine != null) {
            webEngine.destroy();
        }
    }

    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
        if (this.webView == null) {
            Log.e(WebContainerImpl.class.getSimpleName(), "WebView not init!");
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(new Date().getTime());
        stringBuilder.append(Math.random());
        String stringBuilder2 = stringBuilder.toString();
        if (jSResponseListener != null) {
            this.responsePlugin.getResponseListeners().put(stringBuilder2, jSResponseListener);
        }
        if (obj == null) {
            obj = Base64.encodeToString(Constants.NULL_VERSION_ID.getBytes(), 0);
        } else {
            obj = Base64.encodeToString(new Gson().toJson(obj).getBytes(), 0);
        }
        jSResponseListener = new WebContainerImpl$WebViewRunnable(this, stringBuilder2, obj, str);
        this.runnableList.add(jSResponseListener);
        this.webFragmentController.getHandler().post(jSResponseListener);
    }

    public List<Runnable> getRunnable() {
        return this.runnableList;
    }

    public void releaseRunnableList() {
        super.releaseRunnableList();
        List list = this.runnableList;
        if (list != null) {
            list.clear();
        }
        this.runnableList = null;
    }

    public void release() {
        WebEngine webEngine = this.webView;
        if (webEngine != null) {
            webEngine.destroy();
            this.webView = null;
        }
    }
}
