package com.gen.mh.webapps;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.alipay.sdk.widget.j;
import com.amazonaws.services.s3.internal.Constants;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.database.Table;
import com.gen.mh.webapps.listener.ActivityResultListener;
import com.gen.mh.webapps.listener.AppController;
import com.gen.mh.webapps.listener.BackListener;
import com.gen.mh.webapps.listener.ControllerProvider;
import com.gen.mh.webapps.listener.IErrorInfo;
import com.gen.mh.webapps.listener.IWebBizOperation;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.listener.IWebFragmentController.-CC;
import com.gen.mh.webapps.listener.ImageCallBack;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.listener.OnAppInfoResponse;
import com.gen.mh.webapps.listener.OnBackPressedListener;
import com.gen.mh.webapps.listener.PageLoadFinishListener;
import com.gen.mh.webapps.listener.PhotoSwitchListener;
import com.gen.mh.webapps.listener.WebappLifecycleSubject;
import com.gen.mh.webapps.modules.AppData;
import com.gen.mh.webapps.modules.LoadErrorInfo;
import com.gen.mh.webapps.pugins.ClosePlugin;
import com.gen.mh.webapps.pugins.CommonJSPlugin;
import com.gen.mh.webapps.pugins.CompletePlugin;
import com.gen.mh.webapps.pugins.HrefPlugin;
import com.gen.mh.webapps.pugins.NativeViewPlugin;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.gen.mh.webapps.pugins.RequestPlugin;
import com.gen.mh.webapps.pugins.ResponsePlugin;
import com.gen.mh.webapps.pugins.ServerPlugin;
import com.gen.mh.webapps.pugins.SettingsPlugin;
import com.gen.mh.webapps.pugins.StoragePlugin;
import com.gen.mh.webapps.pugins.SystemInfoPlugin;
import com.gen.mh.webapps.pugins.WorkPlugin;
import com.gen.mh.webapps.server.AndroidDefaultServer;
import com.gen.mh.webapps.server.AndroidWorkServer;
import com.gen.mh.webapps.server.worker.GameWorker;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.UnityPlugin;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.gen.mh.webapps.utils.ResourcesLoader.ResourceType;
import com.gen.mh.webapps.utils.SoftKeyBoardListener;
import com.gen.mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.utils.WACrypto;
import com.gen.mh.webapps.webEngine.WebEngine;
import com.gen.mh.webapps.webEngine.WebEngineManager;
import com.github.amr.mimetypes.MimeType;
import com.github.amr.mimetypes.MimeTypes;
import com.google.android.exoplayer2.offline.DownloadService;
import com.google.gson.Gson;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

class WebViewFragment extends Fragment implements Executor, IWebBizOperation, IWebFragmentController, PageLoadFinishListener {
    public static String currentApkId = "";
    public static String currentDefaultKey;
    private List<ActivityResultListener> activityResultListeners = new ArrayList();
    AndroidDefaultServer androidWebServer;
    AndroidWorkServer androidWorkServer;
    private AppData appData;
    File appFilesDir;
    protected String appID;
    private FrameLayout backgroundNativeLayer;
    private Hashtable<String, String> cacheData = new Hashtable();
    Runnable closeCallback = new WebViewFragment$8(this);
    FrameLayout contentView;
    RelativeLayout coverView;
    String defaultsKey;
    private String defaultsPath;
    protected Handler handler;
    String hostStart;
    protected HashMap<String, Object> initParams = new HashMap();
    boolean isCloseButtonHidden = false;
    public boolean isForeground = false;
    boolean isLoaded = false;
    private boolean isLocalDefaults;
    protected boolean isNeedBoardAppear = false;
    ArrayList<BackListener> listeners = new ArrayList();
    ResourcesLoader loader;
    private Context mContext;
    private WebViewFragment$WebViewRunnable mWebViewRunnable;
    private FrameLayout nativeLayer;
    private NativeViewPlugin nativeViewPlugin;
    OnBackPressedListener onBackPressedListener;
    private Hashtable<String, Plugin> plugins = new Hashtable();
    ResourceType resourceType;
    ResponsePlugin responsePlugin;
    ServerPlugin serverPlugin;
    SoftKeyBoardListener softKeyboardController;
    private boolean startLoaded = false;
    File tempDir;
    private UnityPlugin unityPlugin;
    WACrypto waCrypto;
    LinearLayout webParentContainer;
    private WebEngine webView;
    boolean webViewLoaded = false;
    protected WebappLifecycleSubject webappLifecycleSubject;
    String workHost;
    String workKey;
    private String workPath;
    NativeViewPlugin workerNativeViewPlugin;
    UnityPlugin workerUnityPlugin;

    public void animationEnd() {
    }

    public void checkPermissionAndStart(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
    }

    public void closeButtonHidden(boolean z) {
    }

    public void dismiss(WebViewLaunchFragment webViewLaunchFragment) {
    }

    public /* synthetic */ void display(WebViewLaunchFragment webViewLaunchFragment) {
        -CC.$default$display(this, webViewLaunchFragment);
    }

    public void doSwitchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
    }

    public AppController getAppController() {
        return null;
    }

    public Context getBaseContext() {
        return null;
    }

    public IWebBizOperation getBizOperation() {
        return this;
    }

    public /* synthetic */ WebViewLaunchFragment getFragment() {
        return -CC.$default$getFragment(this);
    }

    public Handler getHandler() {
        return null;
    }

    public Map getWindowConfig() {
        return null;
    }

    public void gotoNewWebApp(Uri uri, int i) {
    }

    public /* synthetic */ void gotoNewWebApp(Map<String, Object> map, int i) {
        -CC.$default$gotoNewWebApp(this, map, i);
    }

    public void initWorkNativeView(String str) {
    }

    public void initWorkUnity(String str) {
    }

    public void initializerUnitObject() {
    }

    public boolean isAem() {
        return false;
    }

    public boolean isOnline() {
        return false;
    }

    public boolean isUseApi() {
        return false;
    }

    public void loadApp() {
    }

    public void loadEnd() {
    }

    public void loadImage(String str, ImageCallBack<Drawable> imageCallBack) {
    }

    public void onLoadPageError(RuntimeException runtimeException) {
    }

    public void onRotateLandscape() {
    }

    public void processConfigs() {
    }

    public void reloadAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
    }

    public void requestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
    }

    public void setMenuIcons(List<Map> list) {
    }

    public void setNavigationBarTextStyle() {
    }

    public void setRequestedOrientation(int i) {
    }

    public void setScriptMenuIcons(List<Map> list) {
    }

    WebViewFragment() {
    }

    @Nullable
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    public String getWorkHost() {
        return this.workHost;
    }

    public String getHostStart() {
        return this.hostStart;
    }

    public View provideView() {
        return getWebView().provideView();
    }

    public RelativeLayout getCoverView() {
        return this.coverView;
    }

    public void addResultListeners(ActivityResultListener activityResultListener) {
        if (activityResultListener != null) {
            this.activityResultListeners.add(activityResultListener);
        }
    }

    public void removeResultListener(ActivityResultListener activityResultListener) {
        if (activityResultListener != null) {
            this.activityResultListeners.remove(activityResultListener);
        }
    }

    public WebappLifecycleSubject getWebappLifecycleSubject() {
        return this.webappLifecycleSubject;
    }

    public HashMap<String, Object> getInitParams() {
        return this.initParams;
    }

    public void setInitParams(HashMap<String, Object> hashMap) {
        this.initParams = hashMap;
    }

    public void setCloseButtonHidden(boolean z) {
        this.isCloseButtonHidden = z;
    }

    public boolean isCloseButtonHidden() {
        return this.isCloseButtonHidden;
    }

    public WebEngine getWebView() {
        return this.webView;
    }

    public FrameLayout getNativeLayer() {
        return this.nativeLayer;
    }

    public FrameLayout getBackgroundNativeLayer() {
        return this.backgroundNativeLayer;
    }

    public String getDefaultsPath() {
        return this.defaultsPath;
    }

    public String getWorkPath() {
        return this.workPath;
    }

    public FrameLayout getContentView() {
        return this.contentView;
    }

    public LinearLayout getWebParentContainer() {
        return this.webParentContainer;
    }

    public NativeViewPlugin getNativeViewPlugin() {
        if (this.nativeViewPlugin == null) {
            this.nativeViewPlugin = new NativeViewPlugin();
        }
        return this.nativeViewPlugin;
    }

    public File getTempDir() {
        return this.tempDir;
    }

    public File getAppFilesDir() {
        if (this.appFilesDir == null) {
            if (this.workPath == null || !isAdded()) {
                return null;
            }
            String[] split = this.workPath.split("/");
            if (split.length > 0) {
                String str = split[split.length - 1];
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(getContext().getFilesDir().toString());
                stringBuilder.append("/webapps.datas/");
                stringBuilder.append(str);
                this.appFilesDir = new File(stringBuilder.toString());
                if (!this.appFilesDir.exists()) {
                    this.appFilesDir.mkdirs();
                }
            }
        }
        return this.appFilesDir;
    }

    public String realPath(String str) {
        try {
            URI create = URI.create(str);
            CharSequence charSequence = "//";
            CharSequence charSequence2 = "/";
            StringBuilder stringBuilder;
            if ("tmp".equals(create.getScheme())) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(getTempDir().toString());
                stringBuilder.append(charSequence2);
                stringBuilder.append(create.getPath());
                return stringBuilder.toString().replace(charSequence, charSequence2);
            }
            if ("app".equals(create.getScheme())) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(getAppFilesDir().toString());
                stringBuilder.append(charSequence2);
                stringBuilder.append(create.getPath());
                return stringBuilder.toString().replace(charSequence, charSequence2);
            }
            return str;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setWorkKey(String str) {
        this.workKey = str;
        this.waCrypto.setWorkKey(str);
    }

    public void setDefaultsKey(String str) {
        this.defaultsKey = str;
        if (str != null) {
            currentDefaultKey = str;
        }
        if (this.defaultsKey == null) {
            this.defaultsKey = currentDefaultKey;
        }
        this.waCrypto.setDefaultKey(str);
    }

    public void setAppID(String str) {
        this.appID = str;
        currentApkId = str;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getContext().getFilesDir().getAbsoluteFile());
        stringBuilder.append("/.temp");
        stringBuilder.append(Math.random());
        this.tempDir = new File(stringBuilder.toString());
        if (this.tempDir.exists() == null) {
            this.tempDir.mkdirs();
        }
        this.waCrypto = new WACrypto();
        this.webappLifecycleSubject = new WebappLifecycleSubject();
        this.webappLifecycleSubject.onCreate();
    }

    public void close() {
        if (this.webViewLoaded) {
            executeEvent(j.o, null, new JSResponseListener() {
                public void onResponse(Object obj) {
                    obj = WebViewFragment.this;
                    obj.webViewLoaded = false;
                    obj.handler.post(new WebViewFragment$1$1(this));
                }
            });
            return;
        }
        for (String str : this.plugins.keySet()) {
            ((Plugin) this.plugins.get(str)).unload();
        }
        this.tempDir.deleteOnExit();
        OnBackPressedListener onBackPressedListener = this.onBackPressedListener;
        if (onBackPressedListener != null) {
            onBackPressedListener.onPressed();
        }
    }

    public void removePlugins() {
        new Handler().post(new WebViewFragment$2(this));
    }

    public void onDestroy() {
        super.onDestroy();
        WebappLifecycleSubject webappLifecycleSubject = this.webappLifecycleSubject;
        if (webappLifecycleSubject != null) {
            webappLifecycleSubject.onDestroy();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("action", "background");
        executeEvent("window.state", hashMap, null);
        webServerStop();
        for (String str : this.plugins.keySet()) {
            ((Plugin) this.plugins.get(str)).unload();
        }
        WebEngine webEngine = this.webView;
        if (webEngine != null) {
            webEngine.destroy();
        }
        Handler handler = this.handler;
        if (handler != null) {
            Runnable runnable = this.mWebViewRunnable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
        }
    }

    public void webServerStop() {
        if (this.androidWebServer != null && this.androidWorkServer != null) {
            Logger.i("stop sever");
            this.androidWebServer.stop();
            this.androidWorkServer.stop();
        }
    }

    public void addCoverView() {
        getActivity().runOnUiThread(new -$$Lambda$WebViewFragment$YbZGlQOMyHd5hJHJDDkBVVGdCFA(this));
    }

    public /* synthetic */ void lambda$addCoverView$0$WebViewFragment() {
        this.coverView.setAlpha(1.0f);
        this.coverView.setBackgroundColor(-1);
        this.contentView.addView(this.coverView);
        Logger.i("addCoverView");
    }

    public void setStartLoaded(boolean z) {
        this.startLoaded = z;
        Logger.i("setStartLoaded");
    }

    public void onPause() {
        super.onPause();
        WebEngine webEngine = this.webView;
        if (webEngine != null) {
            webEngine.onPause();
            if (this.isNeedBoardAppear) {
                LayoutParams layoutParams = (LayoutParams) this.webView.getLayoutParams();
                layoutParams.setMargins(0, 0, 0, 0);
                this.webView.setLayoutParams(layoutParams);
            }
        }
        HashMap hashMap = new HashMap();
        String str = "action";
        if (Utils.isAppOnForeground(getContext())) {
            hashMap.put(str, "background");
        } else {
            this.isForeground = false;
            hashMap.put(str, "disappear");
        }
        String str2 = "window.state";
        executeEvent(str2, hashMap, null);
        executeEvent(str2, hashMap, null);
        for (String str3 : this.plugins.keySet()) {
            ((Plugin) this.plugins.get(str3)).onHide();
        }
        this.webappLifecycleSubject.onPause();
    }

    public void onResume() {
        super.onResume();
        WebEngine webEngine = this.webView;
        if (webEngine != null) {
            webEngine.onResume();
        }
        HashMap hashMap = new HashMap();
        String str = "action";
        if (this.isForeground) {
            hashMap.put(str, DownloadService.KEY_FOREGROUND);
        } else {
            this.isForeground = true;
            hashMap.put(str, "appear");
        }
        executeEvent("window.state", hashMap, null);
        for (String str2 : this.plugins.keySet()) {
            ((Plugin) this.plugins.get(str2)).onShow();
        }
        this.webappLifecycleSubject.onResume();
    }

    public SoftKeyBoardListener getSoftKeyboardController() {
        return this.softKeyboardController;
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    @Nullable
    public Context getContext() {
        if (super.getContext() != null) {
            return super.getContext();
        }
        Context context = this.mContext;
        if (context != null) {
            return context;
        }
        return getBaseContext();
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Table.setup(getContext());
        this.softKeyboardController = new SoftKeyBoardListener(getActivity());
        this.softKeyboardController.addListener(new OnSoftKeyBoardChangeListener() {
            public void keyBoardShow(int i) {
                WebViewFragment webViewFragment = WebViewFragment.this;
                if (webViewFragment.isNeedBoardAppear) {
                    LayoutParams layoutParams = (LayoutParams) webViewFragment.webView.getLayoutParams();
                    layoutParams.setMargins(0, 0, 0, i);
                    WebViewFragment.this.webView.setLayoutParams(layoutParams);
                    WebViewFragment.this.webView.requestLayout();
                }
            }

            public void keyBoardHide(int i) {
                i = WebViewFragment.this;
                if (i.isNeedBoardAppear) {
                    LayoutParams layoutParams = (LayoutParams) i.webView.getLayoutParams();
                    layoutParams.setMargins(0, 0, 0, 0);
                    WebViewFragment.this.webView.setLayoutParams(layoutParams);
                    WebViewFragment.this.webView.requestLayout();
                }
            }
        });
        this.handler = new Handler();
        this.contentView = new FrameLayout(getContext());
        this.contentView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.webParentContainer = new LinearLayout(getContext());
        this.webParentContainer.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.webParentContainer.setOrientation(1);
        this.backgroundNativeLayer = new FrameLayout(getContext());
        this.contentView.addView(this.backgroundNativeLayer);
        initWebView();
        this.isLoaded = true;
        if (!(this.defaultsPath == null || this.workPath == null)) {
            loadWebView();
        }
        return this.contentView;
    }

    private void initWebView() {
        this.contentView.addView(this.webParentContainer);
        this.webView = WebEngineManager.getInstance().initWebEngine().init(getContext());
        this.webView.setPadding(0, 0, 0, 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.webView.getUserAgentString());
        stringBuilder.append(" WebApp/Android/");
        stringBuilder.append(((Map) Utils.launchSettings(getActivity(), this.workPath).get("systemInfo")).get("SDKVersion"));
        this.webView.setUserAgent(stringBuilder.toString());
        this.webView.addJavascriptInterface(new WebViewFragment$JavascriptObject(this), "_api");
        this.webView.setWebViewCallback(this);
        this.webView.setPageLoadFinishCallBack(this);
        this.webView.setLayoutParams(new LayoutParams(-1, -1, 1.0f));
        this.webParentContainer.addView(this.webView.provideView());
        this.webView.setBackgroundColor(Color.parseColor("#00000000"));
        this.nativeLayer = new FrameLayout(getContext());
        this.contentView.addView(this.nativeLayer);
        this.coverView = new RelativeLayout(getContext());
        this.coverView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.contentView.addView(this.coverView);
        MimeTypes.getInstance().register(new MimeType("text/css", new String[]{"wxss"}));
        MimeTypes.getInstance().register(new MimeType(org.eclipse.jetty.http.MimeTypes.TEXT_XML, new String[]{"wxml"}));
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        List<ActivityResultListener> list = this.activityResultListeners;
        if (list != null) {
            for (ActivityResultListener onSdkActivityResult : list) {
                if (onSdkActivityResult.onSdkActivityResult(i, i2, intent)) {
                    return;
                }
            }
        }
    }

    public void onScrollerChange(int i, int i2) {
        getWebappLifecycleSubject().onWebScrollerChange(i, i2);
    }

    public WebEngine getController() {
        return this.webView;
    }

    public <T extends NativeView> void registerNativeView(Class<T> cls, String str) {
        getNativeViewPlugin().registerNativeView(cls, str);
    }

    public <T extends Unity> void registerUnity(Class<T> cls, String str) {
        getUnityPlugin().registerUnity(cls, str);
    }

    public UnityPlugin getUnityPlugin() {
        if (this.unityPlugin == null) {
            this.unityPlugin = new UnityPlugin();
        }
        return this.unityPlugin;
    }

    public ServerPlugin getServerPlugin() {
        if (this.serverPlugin == null) {
            this.serverPlugin = new ServerPlugin();
        }
        return this.serverPlugin;
    }

    public void setServerPlugin(ServerPlugin serverPlugin) {
        this.serverPlugin = serverPlugin;
    }

    public void setServerPluginNone() {
        this.serverPlugin = null;
        Logger.i("setServerPlugin");
    }

    public void setDefaultsPath(String str) {
        this.defaultsPath = str;
        if (this.defaultsPath != null && this.workPath != null && this.isLoaded != null) {
            this.handler.post(new WebViewFragment$4(this));
        }
    }

    public void setLocalDefaults(boolean z) {
        this.isLocalDefaults = z;
    }

    public boolean isLocalDefaults() {
        return this.isLocalDefaults;
    }

    public void setWorkPath(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        String str2 = "setWorkPath";
        stringBuilder.append(str2);
        stringBuilder.append(str);
        Logger.i(str2, stringBuilder.toString());
        this.workPath = str;
        if (this.defaultsPath != null && this.workPath != null && this.isLoaded != null) {
            this.handler.post(new WebViewFragment$5(this));
        }
    }

    protected void loadFail(IErrorInfo iErrorInfo) {
        this.startLoaded = null;
    }

    public ResourceType getResourceType() {
        return this.resourceType;
    }

    private void loadWebView() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.appID);
        String str = " ___ ";
        stringBuilder.append(str);
        stringBuilder.append(this.workPath);
        String str2 = "loadWebView";
        Logger.i(str2, stringBuilder.toString());
        if (!this.startLoaded) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.appID);
            stringBuilder.append(str);
            stringBuilder.append(this.workPath);
            Logger.i(str2, stringBuilder.toString());
            initHost();
            initializerPlugins();
            initializerUnitObject();
            this.loader = new ResourcesLoader(new File(this.defaultsPath), this.waCrypto);
            this.loader.setControllerProvider(new ControllerProvider() {
                GameWorker gameWorker;

                public void ready2Load(String str, String str2, String str3) {
                    int hashCode = str.hashCode();
                    if (hashCode != 117588) {
                        if (hashCode == 3165170) {
                            if (str.equals(OpenInstallDataUtils.GAME) != null) {
                                str = true;
                                if (str != null) {
                                    WebViewFragment.this.webView.loadUrl(str2);
                                } else if (str != 1) {
                                    WebViewFragment.this.webView.loadDataWithBaseURL(str2, str3, "text/html", "utf8", str2);
                                } else {
                                    if (this.gameWorker == null) {
                                        this.gameWorker = new GameWorker(WebViewFragment.this);
                                    }
                                    this.gameWorker.start(str2);
                                }
                            }
                        }
                    } else if (str.equals("web") != null) {
                        str = null;
                        if (str != null) {
                            WebViewFragment.this.webView.loadUrl(str2);
                        } else if (str != 1) {
                            if (this.gameWorker == null) {
                                this.gameWorker = new GameWorker(WebViewFragment.this);
                            }
                            this.gameWorker.start(str2);
                        } else {
                            WebViewFragment.this.webView.loadDataWithBaseURL(str2, str3, "text/html", "utf8", str2);
                        }
                    }
                    str = -1;
                    if (str != null) {
                        WebViewFragment.this.webView.loadUrl(str2);
                    } else if (str != 1) {
                        WebViewFragment.this.webView.loadDataWithBaseURL(str2, str3, "text/html", "utf8", str2);
                    } else {
                        if (this.gameWorker == null) {
                            this.gameWorker = new GameWorker(WebViewFragment.this);
                        }
                        this.gameWorker.start(str2);
                    }
                }
            });
            this.resourceType = this.loader.typeFor(new File(this.workPath));
            ResourceType resourceType = this.resourceType;
            if (resourceType != null) {
                processConfigs(resourceType.configs());
                this.resourceType.checkLoad();
                this.startLoaded = true;
            } else {
                loadFail(LoadErrorInfo.UNKNOWN_TYPE);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void initHost() {
        /*
        r12 = this;
        r0 = "worker_server";
        r1 = r12.getWorkPath();
        r2 = r12.getWorkPath();
        r3 = "files";
        r2 = r2.indexOf(r3);
        r1 = r1.substring(r2);
        r2 = "/";
        r3 = "[.]";
        r1 = r1.replaceAll(r3, r2);
        r1 = r1.split(r2);
        r3 = new java.lang.StringBuffer;
        r3.<init>();
        r4 = r1.length;
        r5 = 1;
        r4 = r4 - r5;
    L_0x0029:
        if (r4 < 0) goto L_0x0038;
    L_0x002b:
        r6 = r1[r4];
        r3.append(r6);
        if (r4 == 0) goto L_0x0035;
    L_0x0032:
        r3.append(r2);
    L_0x0035:
        r4 = r4 + -1;
        goto L_0x0029;
    L_0x0038:
        r1 = "";
        r12.workHost = r1;
        r1 = r12.workHost;
        r2 = "host";
        com.gen.mh.webapps.utils.Logger.i(r2, r1);
        r1 = 0;
        r2 = 0;
    L_0x0045:
        r3 = "success";
        r4 = "failed";
        r6 = 3;
        r7 = "127.0.0.1:";
        r8 = "%s";
        if (r2 >= r6) goto L_0x00b7;
    L_0x0050:
        r9 = new com.gen.mh.webapps.server.AndroidDefaultServer;
        r10 = com.gen.mh.webapps.utils.NetUtils.createPort();
        r11 = "127.0.0.1";
        r9.<init>(r11, r10, r12);
        r12.androidWebServer = r9;
        r9 = new java.lang.Object[r5];
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r10.append(r7);
        r11 = com.gen.mh.webapps.utils.NetUtils.server_port;
        r10.append(r11);
        r11 = com.gen.mh.webapps.server.AndroidDefaultServer.THE_DEFAULTS_HOST;
        r10.append(r11);
        r10 = r10.toString();
        r9[r1] = r10;
        r9 = java.lang.String.format(r8, r9);
        com.gen.mh.webapps.utils.ResourcesLoader.DEFAULTS_HOST = r9;
        r9 = r12.androidWebServer;	 Catch:{ IOException -> 0x00a4 }
        r9.start();	 Catch:{ IOException -> 0x00a4 }
        r9 = "default_server";
        r10 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x00a4 }
        r10.<init>();	 Catch:{ IOException -> 0x00a4 }
        r11 = "default server start ";
        r10.append(r11);	 Catch:{ IOException -> 0x00a4 }
        r11 = r12.androidWebServer;	 Catch:{ IOException -> 0x00a4 }
        r11 = r11.wasStarted();	 Catch:{ IOException -> 0x00a4 }
        if (r11 == 0) goto L_0x0098;
    L_0x0096:
        r11 = r3;
        goto L_0x0099;
    L_0x0098:
        r11 = r4;
    L_0x0099:
        r10.append(r11);	 Catch:{ IOException -> 0x00a4 }
        r10 = r10.toString();	 Catch:{ IOException -> 0x00a4 }
        com.gen.mh.webapps.utils.Logger.i(r9, r10);	 Catch:{ IOException -> 0x00a4 }
        goto L_0x00b7;
    L_0x00a4:
        r3 = move-exception;
        r4 = 0;
        r12.androidWebServer = r4;
        r4 = r3.getLocalizedMessage();
        r6 = "default_server ";
        com.gen.mh.webapps.utils.Logger.i(r6, r4);
        r3.printStackTrace();
        r2 = r2 + 1;
        goto L_0x0045;
    L_0x00b7:
        r2 = 0;
    L_0x00b8:
        if (r2 >= r6) goto L_0x012f;
    L_0x00ba:
        r9 = new com.gen.mh.webapps.server.AndroidWorkServer;
        r10 = com.gen.mh.webapps.utils.NetUtils.createPort();
        r9.<init>(r10, r12);
        r12.androidWorkServer = r9;
        r9 = new java.lang.Object[r5];
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r10.append(r7);
        r11 = com.gen.mh.webapps.utils.NetUtils.server_port;
        r10.append(r11);
        r10 = r10.toString();
        r9[r1] = r10;
        r9 = java.lang.String.format(r8, r9);
        com.gen.mh.webapps.utils.ResourcesLoader.WORK_HOST = r9;
        r9 = new java.lang.Object[r5];
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r10.append(r7);
        r11 = com.gen.mh.webapps.utils.NetUtils.server_port;
        r10.append(r11);
        r10 = r10.toString();
        r9[r1] = r10;
        r9 = java.lang.String.format(r8, r9);
        r12.hostStart = r9;
        r9 = r12.androidWorkServer;	 Catch:{ IOException -> 0x0121 }
        r9.start();	 Catch:{ IOException -> 0x0121 }
        r9 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x0121 }
        r9.<init>();	 Catch:{ IOException -> 0x0121 }
        r10 = "worker server start ";
        r9.append(r10);	 Catch:{ IOException -> 0x0121 }
        r10 = r12.androidWorkServer;	 Catch:{ IOException -> 0x0121 }
        r10 = r10.wasStarted();	 Catch:{ IOException -> 0x0121 }
        if (r10 == 0) goto L_0x0115;
    L_0x0113:
        r10 = r3;
        goto L_0x0116;
    L_0x0115:
        r10 = r4;
    L_0x0116:
        r9.append(r10);	 Catch:{ IOException -> 0x0121 }
        r9 = r9.toString();	 Catch:{ IOException -> 0x0121 }
        com.gen.mh.webapps.utils.Logger.i(r0, r9);	 Catch:{ IOException -> 0x0121 }
        goto L_0x012f;
    L_0x0121:
        r9 = move-exception;
        r10 = r9.getLocalizedMessage();
        com.gen.mh.webapps.utils.Logger.i(r0, r10);
        r9.printStackTrace();
        r2 = r2 + 1;
        goto L_0x00b8;
    L_0x012f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.WebViewFragment.initHost():void");
    }

    protected void processConfigs(java.util.Map r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = "window";	 Catch:{ Exception -> 0x005d }
        r3 = r3.get(r0);	 Catch:{ Exception -> 0x005d }
        r3 = (java.util.Map) r3;	 Catch:{ Exception -> 0x005d }
        if (r3 == 0) goto L_0x005d;	 Catch:{ Exception -> 0x005d }
    L_0x000b:
        r0 = "backgroundColor";	 Catch:{ Exception -> 0x005d }
        r0 = r3.get(r0);	 Catch:{ Exception -> 0x005d }
        r0 = (java.lang.String) r0;	 Catch:{ Exception -> 0x005d }
        if (r0 == 0) goto L_0x001e;	 Catch:{ Exception -> 0x005d }
    L_0x0015:
        r1 = r2.coverView;	 Catch:{ Exception -> 0x005d }
        r0 = com.gen.mh.webapps.utils.Utils.colorFromCSS(r0);	 Catch:{ Exception -> 0x005d }
        r1.setBackgroundColor(r0);	 Catch:{ Exception -> 0x005d }
    L_0x001e:
        r0 = "pageOrientation";	 Catch:{ Exception -> 0x005d }
        r3 = r3.get(r0);	 Catch:{ Exception -> 0x005d }
        r3 = (java.lang.String) r3;	 Catch:{ Exception -> 0x005d }
        if (r3 == 0) goto L_0x005d;	 Catch:{ Exception -> 0x005d }
    L_0x0028:
        r0 = "portrait";	 Catch:{ Exception -> 0x005d }
        r0 = r3.equals(r0);	 Catch:{ Exception -> 0x005d }
        if (r0 == 0) goto L_0x0039;	 Catch:{ Exception -> 0x005d }
    L_0x0030:
        r3 = r2.getActivity();	 Catch:{ Exception -> 0x005d }
        r0 = 1;	 Catch:{ Exception -> 0x005d }
        r3.setRequestedOrientation(r0);	 Catch:{ Exception -> 0x005d }
        goto L_0x005d;	 Catch:{ Exception -> 0x005d }
    L_0x0039:
        r0 = "landscape";	 Catch:{ Exception -> 0x005d }
        r0 = r3.equals(r0);	 Catch:{ Exception -> 0x005d }
        if (r0 == 0) goto L_0x004d;	 Catch:{ Exception -> 0x005d }
    L_0x0041:
        r2.onRotateLandscape();	 Catch:{ Exception -> 0x005d }
        r3 = r2.getActivity();	 Catch:{ Exception -> 0x005d }
        r0 = 0;	 Catch:{ Exception -> 0x005d }
        r3.setRequestedOrientation(r0);	 Catch:{ Exception -> 0x005d }
        goto L_0x005d;	 Catch:{ Exception -> 0x005d }
    L_0x004d:
        r0 = "auto";	 Catch:{ Exception -> 0x005d }
        r3 = r3.equals(r0);	 Catch:{ Exception -> 0x005d }
        if (r3 == 0) goto L_0x005d;	 Catch:{ Exception -> 0x005d }
    L_0x0055:
        r3 = r2.getActivity();	 Catch:{ Exception -> 0x005d }
        r0 = 4;	 Catch:{ Exception -> 0x005d }
        r3.setRequestedOrientation(r0);	 Catch:{ Exception -> 0x005d }
    L_0x005d:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.WebViewFragment.processConfigs(java.util.Map):void");
    }

    public void registerPlugin(Plugin plugin) {
        plugin.webViewFragment = this;
        plugin.executor = this;
        this.plugins.put(plugin.getName(), plugin);
    }

    public String getOriginalUrl() {
        return getWebView().getOriginalUrl();
    }

    public Plugin findPlugin(String str) {
        return this.plugins.containsKey(str) ? (Plugin) this.plugins.get(str) : null;
    }

    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
        if (this.webView == null) {
            Log.e(WebViewFragment.class.getSimpleName(), "WebView not init!");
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
        this.mWebViewRunnable = new WebViewFragment$WebViewRunnable(this, stringBuilder2, obj, str);
        this.handler.post(this.mWebViewRunnable);
    }

    public void initializerPlugins() {
        Plugin responsePlugin = new ResponsePlugin();
        this.responsePlugin = responsePlugin;
        registerPlugin(responsePlugin);
        registerPlugin(new CompletePlugin());
        registerPlugin(new CommonJSPlugin());
        registerPlugin(new StoragePlugin());
        registerPlugin(new SettingsPlugin());
        registerPlugin(new RequestPlugin());
        registerPlugin(new HrefPlugin());
        registerPlugin(new SystemInfoPlugin());
        registerPlugin(new ClosePlugin());
        registerPlugin(getNativeViewPlugin());
        registerPlugin(getUnityPlugin());
        registerPlugin(new WorkPlugin());
        registerPlugin(getServerPlugin());
    }

    public void initWorkPlugin(Hashtable<String, Plugin> hashtable, Executor executor, String str) {
        registerWorkerPlugin(new RequestPlugin(), hashtable, executor);
        registerWorkerPlugin(new HrefPlugin(), hashtable, executor);
        registerWorkerPlugin(getWorkerNativeViewPlugin(), hashtable, executor);
        if (str.hashCode() == -1563874768) {
            if (str.equals("GameWorker") != null) {
                str = null;
                if (str != null) {
                    registerWorkerPlugin(getWorkerUnityPlugin(), hashtable, executor);
                }
            }
        }
        str = -1;
        if (str != null) {
            registerWorkerPlugin(getWorkerUnityPlugin(), hashtable, executor);
        }
    }

    public UnityPlugin getWorkerUnityPlugin() {
        if (this.workerUnityPlugin == null) {
            this.workerUnityPlugin = new UnityPlugin();
        }
        return this.workerUnityPlugin;
    }

    public NativeViewPlugin getWorkerNativeViewPlugin() {
        if (this.workerNativeViewPlugin == null) {
            this.workerNativeViewPlugin = new NativeViewPlugin();
        }
        return this.workerNativeViewPlugin;
    }

    public void registerWorkerPlugin(Plugin plugin, Hashtable<String, Plugin> hashtable, Executor executor) {
        plugin.webViewFragment = this;
        plugin.executor = executor;
        hashtable.put(plugin.getName(), plugin);
    }

    public void registerObject(Unity unity, String str) {
        getUnityPlugin().registerObject(unity, str);
    }

    private AppData getAppData() {
        if (this.appData == null) {
            this.appData = AppData.fromAppID(new File(this.workPath).getName());
        }
        return this.appData;
    }

    public void loadComplete(int i) {
        if (getActivity() != null) {
            HashMap launchSettings = Utils.launchSettings(getActivity(), this.workPath);
            launchSettings.put("localStorage", getAppData().getStorageBlobMap());
            launchSettings.put("configs", this.resourceType.configs());
            ((HashMap) launchSettings.get("launchOptions")).put("appType", this.resourceType.getType());
            Enumeration keys = this.plugins.keys();
            while (keys.hasMoreElements()) {
                ((Plugin) this.plugins.get(keys.nextElement())).ready();
            }
            if (i == 0) {
                ready2Complete(launchSettings);
            } else if (i == 2) {
                this.webViewLoaded = true;
                this.handler.post(this.closeCallback);
            }
        }
    }

    public void ready2Complete(HashMap hashMap) {
        executeEvent("ready", hashMap, new JSResponseListener() {
            public void onResponse(Object obj) {
                obj = WebViewFragment.this;
                obj.webViewLoaded = true;
                obj.handler.post(obj.closeCallback);
            }
        });
    }

    public void onLoadPageFinish(String str) {
        Logger.i("close call onLoadPageFinish");
        if (this.webViewLoaded == null && this.coverView.getParent() != null) {
            Logger.i("close do onLoadPageFinish");
            this.webViewLoaded = true;
            this.handler.post(this.closeCallback);
        }
    }

    public WACrypto getWACrypto() {
        return this.waCrypto;
    }

    public void setOnBackPressedListener(OnBackPressedListener onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
    }

    public void addListener(BackListener backListener) {
        if (backListener != null) {
            this.listeners.add(backListener);
        }
    }

    public void addBackListener(BackListener backListener) {
        if (backListener != null) {
            this.listeners.remove(backListener);
        }
    }

    public void onBackPressed() {
        if (this.webViewLoaded) {
            Iterator it = this.listeners.iterator();
            while (it.hasNext()) {
                if (((BackListener) it.next()).onBackPressed()) {
                    return;
                }
            }
            executeEvent("backPressed", null, new -$$Lambda$WebViewFragment$GskVCrX6tbIHWYzimWs-ioJC8FQ());
        } else {
            close();
        }
    }

    public /* synthetic */ void lambda$onBackPressed$3$WebViewFragment(java.lang.Object r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r2 = (java.util.Map) r2;	 Catch:{ Exception -> 0x001d }
        r0 = "action";	 Catch:{ Exception -> 0x001d }
        r2 = r2.get(r0);	 Catch:{ Exception -> 0x001d }
        r2 = (java.lang.String) r2;	 Catch:{ Exception -> 0x001d }
        r0 = "exit";	 Catch:{ Exception -> 0x001d }
        r2 = r0.equals(r2);	 Catch:{ Exception -> 0x001d }
        if (r2 == 0) goto L_0x0027;	 Catch:{ Exception -> 0x001d }
    L_0x0012:
        r2 = r1.handler;	 Catch:{ Exception -> 0x001d }
        r0 = new com.gen.mh.webapps.-$$Lambda$WebViewFragment$OrzABhvMbuC5sRm2oDLFupg0S_I;	 Catch:{ Exception -> 0x001d }
        r0.<init>(r1);	 Catch:{ Exception -> 0x001d }
        r2.post(r0);	 Catch:{ Exception -> 0x001d }
        goto L_0x0027;
    L_0x001d:
        r2 = r1.handler;
        r0 = new com.gen.mh.webapps.-$$Lambda$WebViewFragment$v1_Y1XTx2ZNglxT3DgLsbE-wiYE;
        r0.<init>(r1);
        r2.post(r0);
    L_0x0027:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.WebViewFragment.lambda$onBackPressed$3$WebViewFragment(java.lang.Object):void");
    }

    public /* synthetic */ void lambda$null$1$WebViewFragment() {
        close();
    }

    public /* synthetic */ void lambda$null$2$WebViewFragment() {
        close();
    }

    public String getAppID() {
        return this.appID;
    }
}
