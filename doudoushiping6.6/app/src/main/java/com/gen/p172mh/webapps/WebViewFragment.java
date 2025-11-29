package com.gen.p172mh.webapps;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.alipay.sdk.util.C2789f;
import com.alipay.sdk.widget.C2812j;
import com.amazonaws.services.p092s3.internal.Constants;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.database.Table;
import com.gen.p172mh.webapps.listener.ActivityResultListener;
import com.gen.p172mh.webapps.listener.AppController;
import com.gen.p172mh.webapps.listener.BackListener;
import com.gen.p172mh.webapps.listener.ControllerProvider;
import com.gen.p172mh.webapps.listener.IErrorInfo;
import com.gen.p172mh.webapps.listener.IWebBizOperation;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.listener.ImageCallBack;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.listener.OnAppInfoResponse;
import com.gen.p172mh.webapps.listener.OnBackPressedListener;
import com.gen.p172mh.webapps.listener.PageLoadFinishListener;
import com.gen.p172mh.webapps.listener.PhotoSwitchListener;
import com.gen.p172mh.webapps.listener.WebappLifecycleSubject;
import com.gen.p172mh.webapps.modules.AppData;
import com.gen.p172mh.webapps.modules.LoadErrorInfo;
import com.gen.p172mh.webapps.pugins.C5761a;
import com.gen.p172mh.webapps.pugins.C5762b;
import com.gen.p172mh.webapps.pugins.C5763c;
import com.gen.p172mh.webapps.pugins.C5764d;
import com.gen.p172mh.webapps.pugins.C5765e;
import com.gen.p172mh.webapps.pugins.C5767f;
import com.gen.p172mh.webapps.pugins.C5768g;
import com.gen.p172mh.webapps.pugins.C5769h;
import com.gen.p172mh.webapps.pugins.C5770i;
import com.gen.p172mh.webapps.pugins.C5772k;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.pugins.SystemInfoPlugin;
import com.gen.p172mh.webapps.server.C5774a;
import com.gen.p172mh.webapps.server.C5789b;
import com.gen.p172mh.webapps.server.worker.GameWorker;
import com.gen.p172mh.webapps.unity.C5815a;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.NetUtils;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.gen.p172mh.webapps.utils.SoftKeyBoardListener;
import com.gen.p172mh.webapps.utils.Utils;
import com.gen.p172mh.webapps.utils.WACrypto;
import com.gen.p172mh.webapps.utils.interpolator.EaseInCubicInterpolator;
import com.gen.p172mh.webapps.webEngine.WebEngine;
import com.gen.p172mh.webapps.webEngine.WebEngineManager;
import com.github.p182a.p183a.C5839a;
import com.github.p182a.p183a.C5840b;
import com.google.android.exoplayer2.offline.DownloadService;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gen.mh.webapps.WebViewFragment */
/* loaded from: classes4.dex */
public class WebViewFragment extends Fragment implements Plugin.AbstractC5680a, IWebBizOperation, IWebFragmentController, PageLoadFinishListener {
    public static String currentApkId = "";
    public static String currentDefaultKey;

    /* renamed from: A */
    private String f16553A;

    /* renamed from: B */
    private WebEngine f16554B;

    /* renamed from: C */
    private FrameLayout f16555C;

    /* renamed from: D */
    private Context f16556D;

    /* renamed from: E */
    private FrameLayout f16557E;

    /* renamed from: F */
    private NativeViewPlugin f16558F;

    /* renamed from: G */
    private C5815a f16559G;

    /* renamed from: H */
    private RunnableC5704b f16560H;

    /* renamed from: I */
    private boolean f16561I;

    /* renamed from: J */
    private AppData f16562J;

    /* renamed from: a */
    RelativeLayout f16567a;
    protected String appID;

    /* renamed from: b */
    C5768g f16568b;

    /* renamed from: c */
    C5767f f16569c;

    /* renamed from: d */
    FrameLayout f16570d;

    /* renamed from: e */
    LinearLayout f16571e;

    /* renamed from: f */
    ResourcesLoader f16572f;

    /* renamed from: g */
    File f16573g;

    /* renamed from: h */
    File f16574h;
    protected Handler handler;

    /* renamed from: i */
    String f16575i;

    /* renamed from: j */
    String f16576j;

    /* renamed from: k */
    String f16577k;

    /* renamed from: l */
    String f16578l;

    /* renamed from: m */
    C5815a f16579m;

    /* renamed from: n */
    NativeViewPlugin f16580n;

    /* renamed from: r */
    OnBackPressedListener f16584r;

    /* renamed from: t */
    C5774a f16586t;

    /* renamed from: u */
    C5789b f16587u;

    /* renamed from: v */
    WACrypto f16588v;

    /* renamed from: w */
    SoftKeyBoardListener f16589w;
    protected WebappLifecycleSubject webappLifecycleSubject;

    /* renamed from: x */
    ResourcesLoader.ResourceType f16590x;

    /* renamed from: z */
    private String f16592z;

    /* renamed from: o */
    boolean f16581o = false;

    /* renamed from: p */
    boolean f16582p = false;
    protected boolean isNeedBoardAppear = false;

    /* renamed from: q */
    boolean f16583q = false;

    /* renamed from: K */
    private boolean f16563K = false;

    /* renamed from: L */
    private Hashtable<String, Plugin> f16564L = new Hashtable<>();

    /* renamed from: M */
    private Hashtable<String, String> f16565M = new Hashtable<>();
    protected HashMap<String, Object> initParams = new HashMap<>();

    /* renamed from: s */
    ArrayList<BackListener> f16585s = new ArrayList<>();
    public boolean isForeground = false;

    /* renamed from: N */
    private List<ActivityResultListener> f16566N = new ArrayList();

    /* renamed from: y */
    Runnable f16591y = new Runnable() { // from class: com.gen.mh.webapps.WebViewFragment.8
        @Override // java.lang.Runnable
        public void run() {
            Logger.m51441i("close call back");
            if (WebViewFragment.this.f16581o) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(WebViewFragment.this.f16567a, "alpha", 1.0f, 0.0f);
                ofFloat.setInterpolator(new EaseInCubicInterpolator());
                ofFloat.setDuration(300L);
                ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.gen.mh.webapps.WebViewFragment.8.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        WebViewFragment.this.getContentView().removeView(WebViewFragment.this.f16567a);
                        WebViewFragment.this.animationEnd();
                    }
                });
                WebViewFragment.this.loadEnd();
                ofFloat.start();
            }
        }
    };

    @Override // com.gen.p172mh.webapps.listener.IWebBizOperation
    public void animationEnd() {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBizOperation
    public void checkPermissionAndStart(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void closeButtonHidden(boolean z) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void dismiss(WebViewLaunchFragment webViewLaunchFragment) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public /* synthetic */ void display(WebViewLaunchFragment webViewLaunchFragment) {
        IWebFragmentController.CC.$default$display(this, webViewLaunchFragment);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBizOperation
    public void doSwitchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public AppController getAppController() {
        return null;
    }

    public Context getBaseContext() {
        return null;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public IWebBizOperation getBizOperation() {
        return this;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public /* synthetic */ WebViewLaunchFragment getFragment() {
        return IWebFragmentController.CC.$default$getFragment(this);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public Handler getHandler() {
        return null;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public Map getWindowConfig() {
        return null;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void gotoNewWebApp(Uri uri, int i) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public /* synthetic */ void gotoNewWebApp(Map<String, Object> map, int i) {
        IWebFragmentController.CC.$default$gotoNewWebApp(this, map, i);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initWorkNativeView(String str) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initWorkUnity(String str) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initializerUnitObject() {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public boolean isOnline() {
        return false;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void loadApp() {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBizOperation
    public void loadEnd() {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void loadImage(String str, ImageCallBack<Drawable> imageCallBack) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController, com.gen.p172mh.webapps.listener.PageLoadFinishListener
    public void onLoadPageError(RuntimeException runtimeException) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBizOperation
    public void onRotateLandscape() {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void processConfigs() {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void reloadAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void requestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBizOperation
    public void setMenuIcons(List<Map> list) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setNavigationBarTextStyle() {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setRequestedOrientation(int i) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setScriptMenuIcons(List<Map> list) {
    }

    WebViewFragment() {
    }

    @Override // android.support.p019v4.app.Fragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    @AbstractC0209ag
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getWorkHost() {
        return this.f16575i;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getHostStart() {
        return this.f16576j;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public View provideView() {
        return getWebView().provideView();
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public RelativeLayout getCoverView() {
        return this.f16567a;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void addResultListeners(ActivityResultListener activityResultListener) {
        if (activityResultListener != null) {
            this.f16566N.add(activityResultListener);
        }
    }

    public void removeResultListener(ActivityResultListener activityResultListener) {
        if (activityResultListener != null) {
            this.f16566N.remove(activityResultListener);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public WebappLifecycleSubject getWebappLifecycleSubject() {
        return this.webappLifecycleSubject;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public HashMap<String, Object> getInitParams() {
        return this.initParams;
    }

    public void setInitParams(HashMap<String, Object> hashMap) {
        this.initParams = hashMap;
    }

    public void setCloseButtonHidden(boolean z) {
        this.f16583q = z;
    }

    public boolean isCloseButtonHidden() {
        return this.f16583q;
    }

    public WebEngine getWebView() {
        return this.f16554B;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public FrameLayout getNativeLayer() {
        return this.f16555C;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public FrameLayout getBackgroundNativeLayer() {
        return this.f16557E;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getDefaultsPath() {
        return this.f16592z;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getWorkPath() {
        return this.f16553A;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: com.gen.mh.webapps.WebViewFragment$a */
    /* loaded from: classes4.dex */
    public class C5698a {
        public C5698a() {
            Logger.m51443e("start construct javascriptObject");
        }

        @JavascriptInterface
        public void _call(String str, String str2, final String str3) {
            if (WebViewFragment.this.f16564L.containsKey(str)) {
                try {
                    ((Plugin) WebViewFragment.this.f16564L.get(str)).process(str2, new Plugin.AbstractC5681b() { // from class: com.gen.mh.webapps.WebViewFragment.a.1
                        @Override // com.gen.p172mh.webapps.Plugin.AbstractC5681b
                        public void response(Object obj) {
                            final String json = new Gson().toJson(obj);
                            WebViewFragment.this.handler.post(new Runnable() { // from class: com.gen.mh.webapps.WebViewFragment.a.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    WebViewFragment.this.f16565M.put(str3, Base64.encodeToString(json.getBytes(), 0));
                                    WebEngine webEngine = WebViewFragment.this.f16554B;
                                    webEngine.loadUrl("javascript:window.api._callback('" + str3 + "')");
                                }
                            });
                        }
                    });
                } catch (Exception e) {
                    Log.i("ProcessError", "Error when process " + str);
                    e.printStackTrace();
                    WebViewFragment.this.handler.post(new Runnable() { // from class: com.gen.mh.webapps.WebViewFragment.a.2
                        @Override // java.lang.Runnable
                        public void run() {
                            WebViewFragment.this.f16565M.put(str3, Base64.encodeToString("{\"Error\": \"Execute failed !\"}".getBytes(), 0));
                            WebEngine webEngine = WebViewFragment.this.f16554B;
                            webEngine.loadUrl("javascript:window.api._callback('" + str3 + "')");
                        }
                    });
                }
            } else {
                WebViewFragment.this.handler.post(new Runnable() { // from class: com.gen.mh.webapps.WebViewFragment.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        WebViewFragment.this.f16565M.put(str3, Base64.encodeToString("{\"Error\": \"Plugin not found!\"}".getBytes(), 0));
                        WebEngine webEngine = WebViewFragment.this.f16554B;
                        webEngine.loadUrl("javascript:window.api._callback('" + str3 + "')");
                    }
                });
            }
        }

        @JavascriptInterface
        public String _callSync(String str, String str2) {
            if (!WebViewFragment.this.f16564L.containsKey(str)) {
                return Base64.encodeToString("{\"Error\": \"Plugin not found!\"}".getBytes(), 0);
            }
            Plugin plugin = (Plugin) WebViewFragment.this.f16564L.get(str);
            try {
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                final StringBuilder sb = new StringBuilder();
                plugin.process(str2, new Plugin.AbstractC5681b() { // from class: com.gen.mh.webapps.WebViewFragment.a.4

                    /* renamed from: a */
                    boolean f16613a = false;

                    @Override // com.gen.p172mh.webapps.Plugin.AbstractC5681b
                    public void response(Object obj) {
                        this.f16613a = true;
                        sb.append(Base64.encodeToString(new Gson().toJson(obj).getBytes(), 0));
                        synchronized (atomicBoolean) {
                            atomicBoolean.set(true);
                            atomicBoolean.notify();
                        }
                    }

                    protected void finalize() throws Throwable {
                        if (!this.f16613a) {
                            response(null);
                        }
                        super.finalize();
                    }
                });
                synchronized (atomicBoolean) {
                    if (atomicBoolean.get()) {
                        return sb.toString();
                    }
                    atomicBoolean.wait();
                    return sb.toString();
                }
            } catch (Exception e) {
                Log.i("ProcessError", "Error when process " + str);
                e.printStackTrace();
                return Base64.encodeToString("{\"Error\": \"Execute failed !\"}".getBytes(), 0);
            }
        }

        @JavascriptInterface
        public String _getData(String str) {
            String str2 = (String) WebViewFragment.this.f16565M.get(str);
            WebViewFragment.this.f16565M.remove(str);
            return str2;
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public FrameLayout getContentView() {
        return this.f16570d;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public LinearLayout getWebParentContainer() {
        return this.f16571e;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public NativeViewPlugin getNativeViewPlugin() {
        if (this.f16558F == null) {
            this.f16558F = new NativeViewPlugin();
        }
        return this.f16558F;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public File getTempDir() {
        return this.f16573g;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public File getAppFilesDir() {
        if (this.f16574h == null) {
            if (this.f16553A == null || !isAdded()) {
                return null;
            }
            String[] split = this.f16553A.split("/");
            if (split.length > 0) {
                String str = split[split.length - 1];
                this.f16574h = new File(getContext().getFilesDir().toString() + "/webapps.datas/" + str);
                if (!this.f16574h.exists()) {
                    this.f16574h.mkdirs();
                }
            }
        }
        return this.f16574h;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String realPath(String str) {
        URI create;
        try {
            create = URI.create(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if ("tmp".equals(create.getScheme())) {
            return (getTempDir().toString() + "/" + create.getPath()).replace("//", "/");
        }
        if (C17720u.f56329b.equals(create.getScheme())) {
            return (getAppFilesDir().toString() + "/" + create.getPath()).replace("//", "/");
        }
        return str;
    }

    public void setWorkKey(String str) {
        this.f16577k = str;
        this.f16588v.setWorkKey(str);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setDefaultsKey(String str) {
        this.f16578l = str;
        if (str != null) {
            currentDefaultKey = str;
        }
        if (this.f16578l == null) {
            this.f16578l = currentDefaultKey;
        }
        this.f16588v.setDefaultKey(str);
    }

    public void setAppID(String str) {
        this.appID = str;
        currentApkId = str;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f16573g = new File(getContext().getFilesDir().getAbsoluteFile() + "/.temp" + Math.random());
        if (!this.f16573g.exists()) {
            this.f16573g.mkdirs();
        }
        this.f16588v = new WACrypto();
        this.webappLifecycleSubject = new WebappLifecycleSubject();
        this.webappLifecycleSubject.onCreate();
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    /* renamed from: close */
    public void m51630f() {
        if (this.f16581o) {
            executeEvent(C2812j.f5821o, null, new JSResponseListener() { // from class: com.gen.mh.webapps.WebViewFragment.1
                @Override // com.gen.p172mh.webapps.listener.JSResponseListener
                public void onResponse(Object obj) {
                    WebViewFragment webViewFragment = WebViewFragment.this;
                    webViewFragment.f16581o = false;
                    webViewFragment.handler.post(new Runnable() { // from class: com.gen.mh.webapps.WebViewFragment.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            WebViewFragment.this.m51630f();
                        }
                    });
                }
            });
            return;
        }
        for (String str : this.f16564L.keySet()) {
            this.f16564L.get(str).unload();
        }
        this.f16573g.deleteOnExit();
        OnBackPressedListener onBackPressedListener = this.f16584r;
        if (onBackPressedListener != null) {
            onBackPressedListener.onPressed();
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void removePlugins() {
        new Handler().post(new Runnable() { // from class: com.gen.mh.webapps.WebViewFragment.2
            @Override // java.lang.Runnable
            public void run() {
                for (String str : WebViewFragment.this.f16564L.keySet()) {
                    ((Plugin) WebViewFragment.this.f16564L.get(str)).unload();
                }
                WebViewFragment.this.f16564L.clear();
                WebViewFragment.this.f16573g.deleteOnExit();
                Logger.m51441i("remove plugins");
            }
        });
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        RunnableC5704b bVar;
        super.onDestroy();
        WebappLifecycleSubject webappLifecycleSubject = this.webappLifecycleSubject;
        if (webappLifecycleSubject != null) {
            webappLifecycleSubject.onDestroy();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("action", "background");
        executeEvent("window.state", hashMap, null);
        webServerStop();
        for (String str : this.f16564L.keySet()) {
            this.f16564L.get(str).unload();
        }
        WebEngine webEngine = this.f16554B;
        if (webEngine != null) {
            webEngine.destroy();
        }
        Handler handler = this.handler;
        if (!(handler == null || (bVar = this.f16560H) == null)) {
            handler.removeCallbacks(bVar);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void webServerStop() {
        if (this.f16586t != null && this.f16587u != null) {
            Logger.m51441i("stop sever");
            this.f16586t.m18176i();
            this.f16587u.m18176i();
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void addCoverView() {
        getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapps.-$$Lambda$WebViewFragment$afvr9Xp1oZTde2L7Y3zeDmgfAtM
            @Override // java.lang.Runnable
            public final void run() {
                WebViewFragment.this.m51629g();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m51629g() {
        this.f16567a.setAlpha(1.0f);
        this.f16567a.setBackgroundColor(-1);
        this.f16570d.addView(this.f16567a);
        Logger.m51441i("addCoverView");
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setStartLoaded(boolean z) {
        this.f16563K = z;
        Logger.m51441i("setStartLoaded");
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        WebEngine webEngine = this.f16554B;
        if (webEngine != null) {
            webEngine.onPause();
            if (this.isNeedBoardAppear) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f16554B.getLayoutParams();
                layoutParams.setMargins(0, 0, 0, 0);
                this.f16554B.setLayoutParams(layoutParams);
            }
        }
        HashMap hashMap = new HashMap();
        if (!Utils.isAppOnForeground(getContext())) {
            this.isForeground = false;
            hashMap.put("action", "disappear");
        } else {
            hashMap.put("action", "background");
        }
        executeEvent("window.state", hashMap, null);
        executeEvent("window.state", hashMap, null);
        for (String str : this.f16564L.keySet()) {
            this.f16564L.get(str).onHide();
        }
        this.webappLifecycleSubject.onPause();
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        WebEngine webEngine = this.f16554B;
        if (webEngine != null) {
            webEngine.onResume();
        }
        HashMap hashMap = new HashMap();
        if (!this.isForeground) {
            this.isForeground = true;
            hashMap.put("action", "appear");
        } else {
            hashMap.put("action", DownloadService.f19679d);
        }
        executeEvent("window.state", hashMap, null);
        for (String str : this.f16564L.keySet()) {
            this.f16564L.get(str).onShow();
        }
        this.webappLifecycleSubject.onResume();
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public SoftKeyBoardListener getSoftKeyboardController() {
        return this.f16589w;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f16556D = context;
    }

    @Override // android.support.p019v4.app.Fragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    @AbstractC0209ag
    public Context getContext() {
        if (super.getContext() != null) {
            return super.getContext();
        }
        Context context = this.f16556D;
        return context != null ? context : getBaseContext();
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        Table.setup(getContext());
        this.f16589w = new SoftKeyBoardListener(getActivity());
        this.f16589w.addListener(new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() { // from class: com.gen.mh.webapps.WebViewFragment.3
            @Override // com.gen.p172mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardShow(int i) {
                if (WebViewFragment.this.isNeedBoardAppear) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) WebViewFragment.this.f16554B.getLayoutParams();
                    layoutParams.setMargins(0, 0, 0, i);
                    WebViewFragment.this.f16554B.setLayoutParams(layoutParams);
                    WebViewFragment.this.f16554B.requestLayout();
                }
            }

            @Override // com.gen.p172mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardHide(int i) {
                if (WebViewFragment.this.isNeedBoardAppear) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) WebViewFragment.this.f16554B.getLayoutParams();
                    layoutParams.setMargins(0, 0, 0, 0);
                    WebViewFragment.this.f16554B.setLayoutParams(layoutParams);
                    WebViewFragment.this.f16554B.requestLayout();
                }
            }
        });
        this.handler = new Handler();
        this.f16570d = new FrameLayout(getContext());
        this.f16570d.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f16571e = new LinearLayout(getContext());
        this.f16571e.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f16571e.setOrientation(1);
        this.f16557E = new FrameLayout(getContext());
        this.f16570d.addView(this.f16557E);
        m51640a();
        this.f16582p = true;
        if (!(this.f16592z == null || this.f16553A == null)) {
            m51637b();
        }
        return this.f16570d;
    }

    /* renamed from: a */
    private void m51640a() {
        this.f16570d.addView(this.f16571e);
        this.f16554B = WebEngineManager.getInstance().initWebEngine().init(getContext());
        this.f16554B.setPadding(0, 0, 0, 0);
        this.f16554B.setUserAgent(this.f16554B.getUserAgentString() + " WebApp/Android/" + ((Map) Utils.launchSettings(getActivity(), this.f16553A).get("systemInfo")).get("SDKVersion"));
        this.f16554B.addJavascriptInterface(new C5698a(), "_api");
        this.f16554B.setWebViewCallback(this);
        this.f16554B.setPageLoadFinishCallBack(this);
        this.f16554B.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        this.f16571e.addView(this.f16554B.provideView());
        this.f16554B.setBackgroundColor(Color.parseColor("#00000000"));
        this.f16555C = new FrameLayout(getContext());
        this.f16570d.addView(this.f16555C);
        this.f16567a = new RelativeLayout(getContext());
        this.f16567a.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f16570d.addView(this.f16567a);
        C5840b.m51427b().m51430a(new C5839a("text/css", "wxss"));
        C5840b.m51427b().m51430a(new C5839a("text/xml", "wxml"));
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        List<ActivityResultListener> list = this.f16566N;
        if (list != null) {
            Iterator<ActivityResultListener> it2 = list.iterator();
            while (it2.hasNext() && !it2.next().onSdkActivityResult(i, i2, intent)) {
            }
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBizOperation
    public void onScrollerChange(int i, int i2) {
        getWebappLifecycleSubject().onWebScrollerChange(i, i2);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBizOperation
    public WebEngine getController() {
        return this.f16554B;
    }

    public <T extends NativeViewPlugin.NativeView> void registerNativeView(Class<T> cls, String str) {
        getNativeViewPlugin().m51501a(cls, str);
    }

    public <T extends Unity> void registerUnity(Class<T> cls, String str) {
        getUnityPlugin().m51454a(cls, str);
    }

    public C5815a getUnityPlugin() {
        if (this.f16559G == null) {
            this.f16559G = new C5815a();
        }
        return this.f16559G;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public C5768g getServerPlugin() {
        if (this.f16568b == null) {
            this.f16568b = new C5768g();
        }
        return this.f16568b;
    }

    public void setServerPlugin(C5768g gVar) {
        this.f16568b = gVar;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setServerPluginNone() {
        this.f16568b = null;
        Logger.m51441i("setServerPlugin");
    }

    public void setDefaultsPath(String str) {
        this.f16592z = str;
        if (this.f16592z != null && this.f16553A != null && this.f16582p) {
            this.handler.post(new Runnable() { // from class: com.gen.mh.webapps.WebViewFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    WebViewFragment.this.m51637b();
                }
            });
        }
    }

    public void setLocalDefaults(boolean z) {
        this.f16561I = z;
    }

    public boolean isLocalDefaults() {
        return this.f16561I;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setWorkPath(String str) {
        Logger.m51440i("setWorkPath", "setWorkPath" + str);
        this.f16553A = str;
        if (this.f16592z != null && this.f16553A != null && this.f16582p) {
            this.handler.post(new Runnable() { // from class: com.gen.mh.webapps.WebViewFragment.5
                @Override // java.lang.Runnable
                public void run() {
                    WebViewFragment.this.m51637b();
                }
            });
        }
    }

    protected void loadFail(IErrorInfo iErrorInfo) {
        this.f16563K = false;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public ResourcesLoader.ResourceType getResourceType() {
        return this.f16590x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m51637b() {
        Logger.m51440i("loadWebView", this.appID + " ___ " + this.f16553A);
        if (!this.f16563K) {
            Logger.m51440i("loadWebView", this.appID + " ___ " + this.f16553A);
            m51635c();
            initializerPlugins();
            initializerUnitObject();
            this.f16572f = new ResourcesLoader(new File(this.f16592z), this.f16588v);
            this.f16572f.setControllerProvider(new ControllerProvider() { // from class: com.gen.mh.webapps.WebViewFragment.6

                /* renamed from: a */
                GameWorker f16599a;

                @Override // com.gen.p172mh.webapps.listener.ControllerProvider
                public void ready2Load(String str, String str2, String str3) {
                    char c;
                    int hashCode = str.hashCode();
                    if (hashCode != 117588) {
                        if (hashCode == 3165170 && str.equals("game")) {
                            c = 1;
                        }
                        c = 65535;
                    } else {
                        if (str.equals("web")) {
                            c = 0;
                        }
                        c = 65535;
                    }
                    if (c == 0) {
                        WebViewFragment.this.f16554B.loadUrl(str2);
                    } else if (c != 1) {
                        WebViewFragment.this.f16554B.loadDataWithBaseURL(str2, str3, "text/html", "utf8", str2);
                    } else {
                        if (this.f16599a == null) {
                            this.f16599a = new GameWorker(WebViewFragment.this);
                        }
                        this.f16599a.start(str2);
                    }
                }
            });
            this.f16590x = this.f16572f.typeFor(new File(this.f16553A));
            ResourcesLoader.ResourceType resourceType = this.f16590x;
            if (resourceType != null) {
                processConfigs(resourceType.configs());
                this.f16590x.checkLoad();
                this.f16563K = true;
                return;
            }
            loadFail(LoadErrorInfo.UNKNOWN_TYPE);
        }
    }

    /* renamed from: c */
    private void m51635c() {
        String[] split = getWorkPath().substring(getWorkPath().indexOf("files")).replaceAll("[.]", "/").split("/");
        StringBuffer stringBuffer = new StringBuffer();
        for (int length = split.length - 1; length >= 0; length--) {
            stringBuffer.append(split[length]);
            if (length != 0) {
                stringBuffer.append("/");
            }
        }
        this.f16575i = "";
        Logger.m51440i("host", this.f16575i);
        for (int i = 0; i < 3; i++) {
            this.f16586t = new C5774a("127.0.0.1", NetUtils.createPort(), this);
            ResourcesLoader.DEFAULTS_HOST = String.format("%s", "127.0.0.1:" + NetUtils.server_port + C5774a.f16803b);
            try {
                this.f16586t.m18177h();
                StringBuilder sb = new StringBuilder();
                sb.append("default server start ");
                sb.append(this.f16586t.m18175j() ? C16398a.f51290X : C2789f.f5748a);
                Logger.m51440i("default_server", sb.toString());
                break;
            } catch (IOException e) {
                this.f16586t = null;
                Logger.m51440i("default_server ", e.getLocalizedMessage());
                e.printStackTrace();
            }
        }
        for (int i2 = 0; i2 < 3; i2++) {
            this.f16587u = new C5789b(NetUtils.createPort(), this);
            ResourcesLoader.WORK_HOST = String.format("%s", "127.0.0.1:" + NetUtils.server_port);
            this.f16576j = String.format("%s", "127.0.0.1:" + NetUtils.server_port);
            try {
                this.f16587u.m18177h();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("worker server start ");
                sb2.append(this.f16587u.m18175j() ? C16398a.f51290X : C2789f.f5748a);
                Logger.m51440i("worker_server", sb2.toString());
                return;
            } catch (IOException e2) {
                Logger.m51440i("worker_server", e2.getLocalizedMessage());
                e2.printStackTrace();
            }
        }
    }

    protected void processConfigs(Map map) {
        try {
            Map map2 = (Map) map.get("window");
            if (map2 != null) {
                String str = (String) map2.get(C6639b.f21525u);
                if (str != null) {
                    this.f16567a.setBackgroundColor(Utils.colorFromCSS(str));
                }
                String str2 = (String) map2.get("pageOrientation");
                if (str2 == null) {
                    return;
                }
                if (str2.equals("portrait")) {
                    getActivity().setRequestedOrientation(1);
                } else if (str2.equals("landscape")) {
                    onRotateLandscape();
                    getActivity().setRequestedOrientation(0);
                } else if (str2.equals("auto")) {
                    getActivity().setRequestedOrientation(4);
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void registerPlugin(Plugin plugin) {
        plugin.webViewFragment = this;
        plugin.executor = this;
        this.f16564L.put(plugin.getName(), plugin);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getOriginalUrl() {
        return getWebView().getOriginalUrl();
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public Plugin findPlugin(String str) {
        if (this.f16564L.containsKey(str)) {
            return this.f16564L.get(str);
        }
        return null;
    }

    @Override // com.gen.p172mh.webapps.Plugin.AbstractC5680a
    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
        String str2;
        if (this.f16554B == null) {
            Log.e(getClass().getSimpleName(), "WebView not init!");
            return;
        }
        String str3 = "" + new Date().getTime() + Math.random();
        if (jSResponseListener != null) {
            this.f16569c.m51482a().put(str3, jSResponseListener);
        }
        if (obj == null) {
            str2 = Base64.encodeToString(Constants.f8361n.getBytes(), 0);
        } else {
            str2 = Base64.encodeToString(new Gson().toJson(obj).getBytes(), 0);
        }
        this.f16560H = new RunnableC5704b(str3, str2, str);
        this.handler.post(this.f16560H);
    }

    /* renamed from: com.gen.mh.webapps.WebViewFragment$b */
    /* loaded from: classes4.dex */
    public class RunnableC5704b implements Runnable {

        /* renamed from: b */
        private String f16618b;

        /* renamed from: c */
        private String f16619c;

        /* renamed from: d */
        private String f16620d;

        public RunnableC5704b(String str, String str2, String str3) {
            this.f16618b = str;
            this.f16619c = str2;
            this.f16620d = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebViewFragment.this.f16565M.put(this.f16618b, this.f16619c);
                WebEngine webEngine = WebViewFragment.this.f16554B;
                webEngine.loadUrl("javascript:window.native.notify2('" + this.f16620d + "', '" + this.f16618b + "')");
            } catch (Exception e) {
                Logger.m51440i("dirty", Boolean.valueOf(WebViewFragment.this.f16554B.isDirty()));
                e.printStackTrace();
            }
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initializerPlugins() {
        C5767f fVar = new C5767f();
        this.f16569c = fVar;
        registerPlugin(fVar);
        registerPlugin(new C5763c());
        registerPlugin(new C5762b());
        registerPlugin(new C5770i());
        registerPlugin(new C5769h());
        registerPlugin(new C5765e());
        registerPlugin(new C5764d());
        registerPlugin(new SystemInfoPlugin());
        registerPlugin(new C5761a());
        registerPlugin(getNativeViewPlugin());
        registerPlugin(getUnityPlugin());
        registerPlugin(new C5772k());
        registerPlugin(getServerPlugin());
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initWorkPlugin(Hashtable<String, Plugin> hashtable, Plugin.AbstractC5680a aVar, String str) {
        registerWorkerPlugin(new C5765e(), hashtable, aVar);
        registerWorkerPlugin(new C5764d(), hashtable, aVar);
        registerWorkerPlugin(getWorkerNativeViewPlugin(), hashtable, aVar);
        if (((str.hashCode() == -1563874768 && str.equals("GameWorker")) ? (char) 0 : (char) 65535) == 0) {
            registerWorkerPlugin(getWorkerUnityPlugin(), hashtable, aVar);
        }
    }

    public C5815a getWorkerUnityPlugin() {
        if (this.f16579m == null) {
            this.f16579m = new C5815a();
        }
        return this.f16579m;
    }

    public NativeViewPlugin getWorkerNativeViewPlugin() {
        if (this.f16580n == null) {
            this.f16580n = new NativeViewPlugin();
        }
        return this.f16580n;
    }

    public void registerWorkerPlugin(Plugin plugin, Hashtable<String, Plugin> hashtable, Plugin.AbstractC5680a aVar) {
        plugin.webViewFragment = this;
        plugin.executor = aVar;
        hashtable.put(plugin.getName(), plugin);
    }

    public void registerObject(Unity unity, String str) {
        getUnityPlugin().m51456a(unity, str);
    }

    /* renamed from: d */
    private AppData m51633d() {
        if (this.f16562J == null) {
            this.f16562J = AppData.fromAppID(new File(this.f16553A).getName());
        }
        return this.f16562J;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void loadComplete(int i) {
        if (getActivity() != null) {
            HashMap launchSettings = Utils.launchSettings(getActivity(), this.f16553A);
            launchSettings.put("localStorage", m51633d().getStorageBlobMap());
            launchSettings.put("configs", this.f16590x.configs());
            ((HashMap) launchSettings.get("launchOptions")).put("appType", this.f16590x.getType());
            Enumeration<String> keys = this.f16564L.keys();
            while (keys.hasMoreElements()) {
                this.f16564L.get(keys.nextElement()).ready();
            }
            if (i == 0) {
                ready2Complete(launchSettings);
            } else if (i == 2) {
                this.f16581o = true;
                this.handler.post(this.f16591y);
            }
        }
    }

    public void ready2Complete(HashMap hashMap) {
        executeEvent("ready", hashMap, new JSResponseListener() { // from class: com.gen.mh.webapps.WebViewFragment.7
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                WebViewFragment webViewFragment = WebViewFragment.this;
                webViewFragment.f16581o = true;
                webViewFragment.handler.post(WebViewFragment.this.f16591y);
            }
        });
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController, com.gen.p172mh.webapps.listener.PageLoadFinishListener
    public void onLoadPageFinish(String str) {
        Logger.m51441i("close call onLoadPageFinish");
        if (!this.f16581o && this.f16567a.getParent() != null) {
            Logger.m51441i("close do onLoadPageFinish");
            this.f16581o = true;
            this.handler.post(this.f16591y);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public WACrypto getWACrypto() {
        return this.f16588v;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setOnBackPressedListener(OnBackPressedListener onBackPressedListener) {
        this.f16584r = onBackPressedListener;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void addListener(BackListener backListener) {
        if (backListener != null) {
            this.f16585s.add(backListener);
        }
    }

    public void addBackListener(BackListener backListener) {
        if (backListener != null) {
            this.f16585s.remove(backListener);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void onBackPressed() {
        if (this.f16581o) {
            Iterator<BackListener> it2 = this.f16585s.iterator();
            while (it2.hasNext()) {
                if (it2.next().onBackPressed()) {
                    return;
                }
            }
            executeEvent("backPressed", null, new JSResponseListener() { // from class: com.gen.mh.webapps.-$$Lambda$WebViewFragment$FahZam7Y-OdMSZKykaipTy-28GU
                @Override // com.gen.p172mh.webapps.listener.JSResponseListener
                public final void onResponse(Object obj) {
                    WebViewFragment.this.m51638a(obj);
                }
            });
            return;
        }
        m51630f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m51638a(Object obj) {
        try {
            if (C2812j.f5821o.equals((String) ((Map) obj).get("action"))) {
                this.handler.post(new Runnable() { // from class: com.gen.mh.webapps.-$$Lambda$WebViewFragment$5iAww0dk1Ku8Z7sRzFm4X7IYalU
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebViewFragment.this.m51630f();
                    }
                });
            }
        } catch (Exception unused) {
            this.handler.post(new Runnable() { // from class: com.gen.mh.webapps.-$$Lambda$WebViewFragment$wYHAMy3ZqySDwMskojpHK-7nChU
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewFragment.this.m51631e();
                }
            });
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getAppID() {
        return this.appID;
    }
}
