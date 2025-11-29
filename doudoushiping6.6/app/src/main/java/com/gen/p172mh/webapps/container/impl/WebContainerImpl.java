package com.gen.p172mh.webapps.container.impl;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.amazonaws.services.p092s3.internal.Constants;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.container.BaseContainerFragment;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.listener.JavascriptObject;
import com.gen.p172mh.webapps.listener.PageInjectListener;
import com.gen.p172mh.webapps.listener.PageLoadFinishListener;
import com.gen.p172mh.webapps.pugins.C5764d;
import com.gen.p172mh.webapps.pugins.C5765e;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.gen.p172mh.webapps.utils.Utils;
import com.gen.p172mh.webapps.webEngine.WebEngine;
import com.gen.p172mh.webapps.webEngine.WebEngineManager;
import com.github.p182a.p183a.C5839a;
import com.github.p182a.p183a.C5840b;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.container.impl.WebContainerImpl */
/* loaded from: classes4.dex */
public class WebContainerImpl extends BaseContainerFragment implements PageLoadFinishListener {

    /* renamed from: i */
    WebEngine f16752i;

    /* renamed from: k */
    String f16754k;

    /* renamed from: n */
    private Hashtable<String, String> f16757n = new Hashtable<>();

    /* renamed from: j */
    List<Runnable> f16753j = new ArrayList();

    /* renamed from: l */
    boolean f16755l = false;

    /* renamed from: m */
    boolean f16756m = true;

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        m51519r();
        return this.f16752i.provideView();
    }

    /* renamed from: r */
    private void m51519r() {
        this.f16752i = WebEngineManager.getInstance().initWebEngine().init(getContext());
        this.f16752i.setPadding(0, 0, 0, 0);
        this.f16752i.setUserAgent(this.f16752i.getUserAgentString() + " WebApp/Android/" + ((Map) Utils.launchSettings(getActivity(), this.f16718e.getWorkPath()).get("systemInfo")).get("SDKVersion"));
        this.f16752i.addJavascriptInterface(new JavascriptObject(this.f16757n, this.f16719f, this.f16752i, this.f16718e), "_api");
        this.f16752i.setWebViewCallback(this.f16718e.getBizOperation());
        this.f16752i.setPageLoadFinishCallBack(this);
        if (this.f16718e.isOnline()) {
            this.f16752i.setPageInjectListener(new PageInjectListener() { // from class: com.gen.mh.webapps.container.impl.WebContainerImpl.1
                @Override // com.gen.p172mh.webapps.listener.PageInjectListener
                public String provideDefaultPath() {
                    return WebContainerImpl.this.f16718e.getDefaultsPath();
                }

                @Override // com.gen.p172mh.webapps.listener.PageInjectListener
                public ResourcesLoader.ResourceType provideResourceType() {
                    return WebContainerImpl.this.f16718e.getResourceType();
                }
            });
        }
        this.f16752i.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        this.f16752i.setBackgroundColor(0);
        C5840b.m51427b().m51430a(new C5839a("text/css", "wxss"));
        C5840b.m51427b().m51430a(new C5839a("text/xml", "wxml"));
    }

    @Override // android.support.p019v4.app.Fragment
    public void onViewCreated(@AbstractC0208af View view, @AbstractC0209ag Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f16754k != null && !this.f16755l) {
            Logger.m51443e("onViewCreated load");
            this.f16752i.loadUrl(this.f16754k);
        }
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51527a(String str, String str2) {
        this.f16754k = str;
        if (this.f16752i != null && !this.f16755l) {
            this.f16755l = true;
            Logger.m51443e("onStart load");
            this.f16752i.loadUrl(str);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.PageLoadFinishListener
    public void onLoadPageFinish(String str) {
        this.f16718e.onLoadPageFinish(str);
    }

    @Override // com.gen.p172mh.webapps.listener.PageLoadFinishListener
    public void onLoadPageError(RuntimeException runtimeException) {
        if (this.f16756m) {
            this.f16718e.onLoadPageError(runtimeException);
            this.f16756m = false;
            return;
        }
        Logger.m51442e("WebView", runtimeException.getMessage());
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: l */
    public WebEngine mo51521l() {
        return this.f16752i;
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51526a(Hashtable<String, Plugin> hashtable, Plugin.AbstractC5680a aVar, String str) {
        super.mo51526a(hashtable, aVar, str);
        mo51576a(new C5765e(), hashtable, aVar);
        mo51576a(new C5764d(), hashtable, aVar);
        mo51576a(mo51571c(), hashtable, aVar);
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.Plugin.AbstractC5680a
    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
        String str2;
        if (this.f16752i == null) {
            Log.e(getClass().getSimpleName(), "WebView not init!");
            return;
        }
        String str3 = "" + new Date().getTime() + Math.random();
        if (jSResponseListener != null) {
            this.f16721h.m51482a().put(str3, jSResponseListener);
        }
        if (obj == null) {
            str2 = Base64.encodeToString(Constants.f8361n.getBytes(), 0);
        } else {
            str2 = Base64.encodeToString(new Gson().toJson(obj).getBytes(), 0);
        }
        RunnableC5739a aVar = new RunnableC5739a(str3, str2, str);
        List<Runnable> list = this.f16753j;
        if (list != null) {
            list.add(aVar);
        }
        this.f16718e.getHandler().post(aVar);
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: g */
    public List<Runnable> mo51523g() {
        return this.f16753j;
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: h */
    public void mo51522h() {
        super.mo51522h();
        List<Runnable> list = this.f16753j;
        if (list != null) {
            list.clear();
        }
        this.f16753j = null;
    }

    /* renamed from: com.gen.mh.webapps.container.impl.WebContainerImpl$a */
    /* loaded from: classes4.dex */
    public class RunnableC5739a implements Runnable {

        /* renamed from: b */
        private String f16760b;

        /* renamed from: c */
        private String f16761c;

        /* renamed from: d */
        private String f16762d;

        public RunnableC5739a(String str, String str2, String str3) {
            this.f16760b = str;
            this.f16761c = str2;
            this.f16762d = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebContainerImpl.this.f16757n.put(this.f16760b, this.f16761c);
                if (WebContainerImpl.this.f16752i != null) {
                    WebEngine webEngine = WebContainerImpl.this.f16752i;
                    webEngine.executeJs("javascript:window.native.notify2('" + this.f16762d + "', '" + this.f16760b + "')");
                }
            } catch (Exception e) {
                if (WebContainerImpl.this.f16752i != null) {
                    Logger.m51440i("dirty", Boolean.valueOf(WebContainerImpl.this.f16752i.isDirty()));
                }
                e.printStackTrace();
            }
            if (WebContainerImpl.this.f16753j != null) {
                WebContainerImpl.this.f16753j.remove(this);
            }
        }
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: p */
    public void mo51520p() {
        WebEngine webEngine = this.f16752i;
        if (webEngine != null) {
            webEngine.destroy();
            this.f16752i = null;
        }
    }
}
