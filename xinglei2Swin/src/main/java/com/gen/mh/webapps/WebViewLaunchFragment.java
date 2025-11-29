package com.gen.mh.webapps;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.container.Container;
import com.gen.mh.webapps.container.ContainerFactory;
import com.gen.mh.webapps.container.impl.AppContainerImpl;
import com.gen.mh.webapps.database.Table;
import com.gen.mh.webapps.listener.ActivityResultListener;
import com.gen.mh.webapps.listener.AppController;
import com.gen.mh.webapps.listener.BackListener;
import com.gen.mh.webapps.listener.ControllerProvider;
import com.gen.mh.webapps.listener.IErrorInfo;
import com.gen.mh.webapps.listener.IWebBaseOperation;
import com.gen.mh.webapps.listener.IWebBizOperation;
import com.gen.mh.webapps.listener.IWebBizOperation.-CC;
import com.gen.mh.webapps.listener.IWebDataOperation;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.listener.ImageCallBack;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.listener.OnAppInfoResponse;
import com.gen.mh.webapps.listener.OnBackPressedListener;
import com.gen.mh.webapps.listener.PhotoSwitchListener;
import com.gen.mh.webapps.listener.WebappLifecycleSubject;
import com.gen.mh.webapps.modules.AppData;
import com.gen.mh.webapps.modules.LoadErrorInfo;
import com.gen.mh.webapps.pugins.NativeViewPlugin;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.gen.mh.webapps.pugins.ServerPlugin;
import com.gen.mh.webapps.server.AndroidDefaultServer;
import com.gen.mh.webapps.server.AndroidWorkServer;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.UnityPlugin;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.MD5Utils;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.gen.mh.webapps.utils.ResourcesLoader.ResourceType;
import com.gen.mh.webapps.utils.SoftKeyBoardListener;
import com.gen.mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.utils.WACrypto;
import com.gen.mh.webapps.webEngine.WebEngine;
import com.google.android.exoplayer2.offline.DownloadService;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class WebViewLaunchFragment extends Fragment implements IWebBaseOperation, IWebBizOperation, IWebDataOperation, IWebFragmentController {
    protected static final int MAX_NUM = 10;
    public static String currentDefaultKey = null;
    static int viewId = 10000001;
    private List<ActivityResultListener> activityResultListeners = new ArrayList();
    boolean aem = false;
    protected AndroidDefaultServer androidWebServer;
    protected AndroidWorkServer androidWorkServer;
    private AppData appData;
    File appFilesDir;
    protected String appID;
    FrameLayout backgroundNativeLayer;
    Container baseContainer;
    Runnable closeCallback = new WebViewLaunchFragment$7(this);
    FrameLayout contentView;
    ControllerProvider controllerProvider = new ControllerProvider() {
        public void ready2Load(String str, String str2, String str3) {
            if (WebViewLaunchFragment.this.isAdded()) {
                FragmentTransaction beginTransaction = WebViewLaunchFragment.this.getChildFragmentManager().beginTransaction();
                ContainerFactory containerFactory = new ContainerFactory();
                WebViewLaunchFragment.this.baseContainer = containerFactory.createContainer(str);
                WebViewLaunchFragment webViewLaunchFragment = WebViewLaunchFragment.this;
                if (webViewLaunchFragment.baseContainer != null) {
                    if (webViewLaunchFragment.isOnline.get()) {
                        WebViewLaunchFragment.this.processConfigs();
                    } else {
                        webViewLaunchFragment = WebViewLaunchFragment.this;
                        webViewLaunchFragment.processConfigs(webViewLaunchFragment.resourceType.configs());
                    }
                    IWebFragmentController iWebFragmentController = WebViewLaunchFragment.this;
                    iWebFragmentController.baseContainer.setWebFragmentController(iWebFragmentController);
                    if (str.equals("app") == null) {
                        WebViewLaunchFragment.this.initializerPlugins();
                        WebViewLaunchFragment.this.initializerUnitObject();
                    }
                    if (WebViewLaunchFragment.this.isOnline.get() != null) {
                        WebViewLaunchFragment.this.loadComplete(0);
                    }
                    Logger.e("satartLoad", str2);
                    WebViewLaunchFragment.this.baseContainer.start(str2, str3);
                    beginTransaction.add(WebViewLaunchFragment.this.webParentContainer.getId(), WebViewLaunchFragment.this.baseContainer.provideFragment()).commitAllowingStateLoss();
                }
            }
        }
    };
    RelativeLayout coverView;
    Map currentConfig = new HashMap();
    String defaultsKey;
    private String defaultsPath;
    protected Handler handler;
    String hostStart;
    protected HashMap<String, Object> initParams = new HashMap();
    boolean isCloseButtonHidden;
    public boolean isForeground = false;
    boolean isLoaded;
    boolean isLocalDefaults;
    protected boolean isNeedBoardAppear;
    protected AtomicBoolean isOnline = new AtomicBoolean(false);
    ArrayList<BackListener> listeners = new ArrayList();
    boolean loadPageError = false;
    ResourcesLoader loader;
    Context mContext;
    FrameLayout nativeLayer;
    OnBackPressedListener onBackPressedListener;
    protected Map onLineCover = new HashMap();
    String onLineUrl;
    int pageOrientation = 1;
    ResourceType resourceType;
    SoftKeyBoardListener softKeyboardController;
    boolean startLoaded;
    File tempDir;
    boolean useApi = true;
    boolean useLifecycle = true;
    WACrypto waCrypto;
    LinearLayout webParentContainer;
    boolean webViewLoaded;
    WebappLifecycleSubject webappLifecycleSubject;
    protected String workHost = "";
    private String workPath;

    public void addCoverView() {
    }

    public /* synthetic */ void animationEnd() {
        -CC.$default$animationEnd(this);
    }

    public /* synthetic */ void checkPermissionAndStart(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
        -CC.$default$checkPermissionAndStart(this, intent, i, photoSwitchListener);
    }

    public void close() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.gen.mh.webapps.WebViewLaunchFragment.close():void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r3.webViewLoaded;
        if (r0 == 0) goto L_0x003f;
        r0 = r3.loadPageError;
        if (r0 != 0) goto L_0x003f;
        r0 = r3.baseContainer;
        r0 = r0 instanceof com.gen.mh.webapps.container.impl.AppContainerImpl;
        r1 = 0;
        if (r0 == 0) goto L_0x001a;
        r3.webViewLoaded = r1;
        r0 = r3.baseContainer;
        r0.close();
        r3.close();
        return;
        r0 = r3.isOnline;
        r0 = r0.get();
        if (r0 == 0) goto L_0x0033;
        r3.webViewLoaded = r1;
        r0 = r3.handler;
        r1 = new com.gen.mh.webapps.-$$Lambda$WebViewLaunchFragment$YllMlcRnMR91TTZp3HijX9GMgQg;
        r1.<init>(r3);
        r0.post(r1);
        goto L_0x0033;
    L_0x002f:
        r0 = move-exception;
        r0.printStackTrace();
        r0 = 0;
        r1 = new com.gen.mh.webapps.WebViewLaunchFragment$5;
        r1.<init>();
        r2 = "exit";
        r3.executeEvent(r2, r0, r1);
        goto L_0x0080;
        r0 = r3.baseContainer;
        if (r0 == 0) goto L_0x006d;
        r0 = r0.getPlugins();
        r0 = r0.keySet();
        r0 = r0.iterator();
        r1 = r0.hasNext();
        if (r1 == 0) goto L_0x006d;
        r1 = r0.next();
        r1 = (java.lang.String) r1;
        r2 = r3.baseContainer;
        r2 = r2.getPlugins();
        r1 = r2.get(r1);
        r1 = (com.gen.mh.webapps.Plugin) r1;
        r1.unload();
        goto L_0x004f;
        goto L_0x004f;
        r0 = r3.tempDir;
        r0.deleteOnExit();
        r0 = r3.onBackPressedListener;
        if (r0 == 0) goto L_0x0080;
        r0 = r3.handler;
        r1 = new com.gen.mh.webapps.-$$Lambda$WebViewLaunchFragment$Q4W_CGPRfTuPNGG8jUmJXN3WD18;
        r1.<init>(r3);
        r0.post(r1);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.WebViewLaunchFragment.close():void");
    }

    public /* synthetic */ void closeButtonHidden(boolean z) {
        IWebFragmentController.-CC.$default$closeButtonHidden(this, z);
    }

    public /* synthetic */ void dismiss(WebViewLaunchFragment webViewLaunchFragment) {
        IWebFragmentController.-CC.$default$dismiss(this, webViewLaunchFragment);
    }

    public /* synthetic */ void display(WebViewLaunchFragment webViewLaunchFragment) {
        IWebFragmentController.-CC.$default$display(this, webViewLaunchFragment);
    }

    public /* synthetic */ void doSwitchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
        -CC.$default$doSwitchPhotoOrAlbum(this, photoSwitchListener);
    }

    public Context getBaseContext() {
        return null;
    }

    public IWebBizOperation getBizOperation() {
        return this;
    }

    public WebViewLaunchFragment getFragment() {
        return this;
    }

    public /* synthetic */ void gotoNewWebApp(Uri uri, int i) {
        IWebFragmentController.-CC.$default$gotoNewWebApp(this, uri, i);
    }

    public /* synthetic */ void gotoNewWebApp(Map<String, Object> map, int i) {
        IWebFragmentController.-CC.$default$gotoNewWebApp(this, map, i);
    }

    public void initWorkNativeView(String str) {
    }

    public /* synthetic */ void loadApp() {
        IWebFragmentController.-CC.$default$loadApp(this);
    }

    public /* synthetic */ void loadEnd() {
        -CC.$default$loadEnd(this);
    }

    protected void loadFail(IErrorInfo iErrorInfo) {
    }

    public void loadImage(String str, ImageCallBack<Drawable> imageCallBack) {
    }

    public void onDestroy() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.gen.mh.webapps.WebViewLaunchFragment.onDestroy():void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        super.onDestroy();
        r0 = r4.baseContainer;
        if (r0 == 0) goto L_0x00a0;
        r0 = r4.webappLifecycleSubject;
        if (r0 == 0) goto L_0x000e;
        r0.onDestroy();
        r0 = r4.isOnline;
        r0 = r0.get();
        r1 = 0;
        if (r0 == 0) goto L_0x001a;
        r4.waCrypto = r1;
        goto L_0x001f;
        r0 = r4.waCrypto;
        r0.release();
        r0 = new java.util.HashMap;
        r0.<init>();
        r2 = "action";
        r3 = "background";
        r0.put(r2, r3);
        r2 = "window.state";
        r4.executeEvent(r2, r0, r1);
        r4.webServerStop();
        r0 = r4.baseContainer;
        r0 = r0.getPlugins();
        r0 = r0.keySet();
        r0 = r0.iterator();
        r1 = r0.hasNext();
        if (r1 == 0) goto L_0x0060;
        r1 = r0.next();
        r1 = (java.lang.String) r1;
        r2 = r4.baseContainer;
        r2 = r2.getPlugins();
        r1 = r2.get(r1);
        r1 = (com.gen.mh.webapps.Plugin) r1;
        r1.unload();
        goto L_0x0042;
        goto L_0x0042;
        r0 = r4.baseContainer;
        r0 = r0.getWebEngine();
        if (r0 == 0) goto L_0x0071;
        r0 = r4.baseContainer;
        r0 = r0.getWebEngine();
        r0.destroy();
        r0 = r4.handler;
        if (r0 == 0) goto L_0x00a0;
        r0 = r4.baseContainer;
        r0 = r0.getRunnable();
        if (r0 == 0) goto L_0x00a0;
        r0 = r4.baseContainer;
        r0 = r0.getRunnable();
        r0 = r0.iterator();
        r1 = r0.hasNext();
        if (r1 == 0) goto L_0x009b;
        r1 = r0.next();
        r1 = (java.lang.Runnable) r1;
        if (r1 == 0) goto L_0x0087;
        r2 = r4.handler;
        r2.removeCallbacks(r1);
        goto L_0x0087;
        r0 = r4.baseContainer;
        r0.releaseRunnableList();
        r4.removeViews();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.WebViewLaunchFragment.onDestroy():void");
    }

    public /* synthetic */ void onRotateLandscape() {
        -CC.$default$onRotateLandscape(this);
    }

    public View provideView() {
        return null;
    }

    public /* synthetic */ void reloadAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
        IWebFragmentController.-CC.$default$reloadAppInfo(this, str, onAppInfoResponse);
    }

    public void removePlugins() {
    }

    public /* synthetic */ void requestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
        IWebFragmentController.-CC.$default$requestAppInfo(this, str, onAppInfoResponse);
    }

    public /* synthetic */ void setMenuIcons(List<Map> list) {
        -CC.$default$setMenuIcons(this, list);
    }

    public /* synthetic */ void setNavigationBarTextStyle() {
        IWebFragmentController.-CC.$default$setNavigationBarTextStyle(this);
    }

    public /* synthetic */ void setScriptMenuIcons(List<Map> list) {
        IWebFragmentController.-CC.$default$setScriptMenuIcons(this, list);
    }

    public void setServerPluginNone() {
    }

    public void setStartLoaded(boolean z) {
    }

    public void webServerStop() {
    }

    @Nullable
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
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
        if (this.waCrypto == null) {
            this.waCrypto = new WACrypto();
        }
        this.webappLifecycleSubject = new WebappLifecycleSubject();
        this.webappLifecycleSubject.onCreate();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void initHost() {
        /*
        r14 = this;
        r0 = "worker_server";
        r1 = "default_server";
        r2 = r14.getContext();
        r2 = com.gen.mh.webapps.utils.NetUtils.checkProxy(r2);
        r3 = 1;
        if (r2 == 0) goto L_0x001e;
    L_0x0010:
        r2 = r14.getContext();
        r4 = "使用代理将导致连接异常！";
        r2 = android.widget.Toast.makeText(r2, r4, r3);
        r2.show();
    L_0x001e:
        r2 = 0;
        r4 = 0;
    L_0x0020:
        r5 = " success";
        r6 = " failed";
        r7 = 10;
        r8 = ":";
        r9 = "%s";
        r10 = "127.0.0.1";
        if (r4 >= r7) goto L_0x009b;
    L_0x002e:
        r11 = r14.androidWebServer;
        if (r11 != 0) goto L_0x0060;
    L_0x0032:
        r11 = new com.gen.mh.webapps.server.AndroidDefaultServer;
        r12 = com.gen.mh.webapps.utils.NetUtils.createPort();
        r11.<init>(r10, r12, r14);
        r14.androidWebServer = r11;
        r11 = new java.lang.Object[r3];
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r12.append(r10);
        r12.append(r8);
        r13 = com.gen.mh.webapps.utils.NetUtils.server_port;
        r12.append(r13);
        r13 = com.gen.mh.webapps.server.AndroidDefaultServer.THE_DEFAULTS_HOST;
        r12.append(r13);
        r12 = r12.toString();
        r11[r2] = r12;
        r11 = java.lang.String.format(r9, r11);
        com.gen.mh.webapps.utils.ResourcesLoader.DEFAULTS_HOST = r11;
    L_0x0060:
        r11 = r14.androidWebServer;	 Catch:{ IOException -> 0x008a }
        r11.start();	 Catch:{ IOException -> 0x008a }
        r11 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x008a }
        r11.<init>();	 Catch:{ IOException -> 0x008a }
        r12 = "default server start ";
        r11.append(r12);	 Catch:{ IOException -> 0x008a }
        r12 = com.gen.mh.webapps.utils.ResourcesLoader.DEFAULTS_HOST;	 Catch:{ IOException -> 0x008a }
        r11.append(r12);	 Catch:{ IOException -> 0x008a }
        r12 = r14.androidWebServer;	 Catch:{ IOException -> 0x008a }
        r12 = r12.wasStarted();	 Catch:{ IOException -> 0x008a }
        if (r12 == 0) goto L_0x007e;
    L_0x007c:
        r12 = r5;
        goto L_0x007f;
    L_0x007e:
        r12 = r6;
    L_0x007f:
        r11.append(r12);	 Catch:{ IOException -> 0x008a }
        r11 = r11.toString();	 Catch:{ IOException -> 0x008a }
        com.gen.mh.webapps.utils.Logger.i(r1, r11);	 Catch:{ IOException -> 0x008a }
        goto L_0x009b;
    L_0x008a:
        r5 = move-exception;
        r6 = 0;
        r14.androidWebServer = r6;
        r6 = r5.getLocalizedMessage();
        com.gen.mh.webapps.utils.Logger.i(r1, r6);
        r5.printStackTrace();
        r4 = r4 + 1;
        goto L_0x0020;
    L_0x009b:
        r1 = 0;
    L_0x009c:
        if (r1 >= r7) goto L_0x011f;
    L_0x009e:
        r4 = new com.gen.mh.webapps.server.AndroidWorkServer;
        r11 = com.gen.mh.webapps.utils.NetUtils.createPort();
        r4.<init>(r10, r11, r14);
        r14.androidWorkServer = r4;
        r4 = new java.lang.Object[r3];
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r11.append(r10);
        r11.append(r8);
        r12 = com.gen.mh.webapps.utils.NetUtils.server_port;
        r11.append(r12);
        r11 = r11.toString();
        r4[r2] = r11;
        r4 = java.lang.String.format(r9, r4);
        com.gen.mh.webapps.utils.ResourcesLoader.WORK_HOST = r4;
        r4 = new java.lang.Object[r3];
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r11.append(r10);
        r11.append(r8);
        r12 = com.gen.mh.webapps.utils.NetUtils.server_port;
        r11.append(r12);
        r11 = r11.toString();
        r4[r2] = r11;
        r4 = java.lang.String.format(r9, r4);
        r14.hostStart = r4;
        r4 = r14.androidWorkServer;	 Catch:{ IOException -> 0x0110 }
        r4.start();	 Catch:{ IOException -> 0x0110 }
        r4 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x0110 }
        r4.<init>();	 Catch:{ IOException -> 0x0110 }
        r11 = "worker server start ";
        r4.append(r11);	 Catch:{ IOException -> 0x0110 }
        r11 = com.gen.mh.webapps.utils.ResourcesLoader.WORK_HOST;	 Catch:{ IOException -> 0x0110 }
        r4.append(r11);	 Catch:{ IOException -> 0x0110 }
        r11 = r14.androidWorkServer;	 Catch:{ IOException -> 0x0110 }
        r11 = r11.wasStarted();	 Catch:{ IOException -> 0x0110 }
        if (r11 == 0) goto L_0x0104;
    L_0x0102:
        r11 = r5;
        goto L_0x0105;
    L_0x0104:
        r11 = r6;
    L_0x0105:
        r4.append(r11);	 Catch:{ IOException -> 0x0110 }
        r4 = r4.toString();	 Catch:{ IOException -> 0x0110 }
        com.gen.mh.webapps.utils.Logger.i(r0, r4);	 Catch:{ IOException -> 0x0110 }
        goto L_0x011f;
    L_0x0110:
        r4 = move-exception;
        r11 = r4.getLocalizedMessage();
        com.gen.mh.webapps.utils.Logger.i(r0, r11);
        r4.printStackTrace();
        r1 = r1 + 1;
        goto L_0x009c;
    L_0x011f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.WebViewLaunchFragment.initHost():void");
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        initDatabase();
        initListener();
        initHandler();
        initLayout();
        this.isLoaded = true;
        if (!(this.defaultsPath == null || this.workPath == null)) {
            check2Load();
        }
        return this.contentView;
    }

    private void initDatabase() {
        Table.setup(getContext());
    }

    private void initListener() {
        this.softKeyboardController = new SoftKeyBoardListener(getActivity());
        this.softKeyboardController.addListener(new OnSoftKeyBoardChangeListener() {
            public void keyBoardShow(int i) {
                WebViewLaunchFragment webViewLaunchFragment = WebViewLaunchFragment.this;
                if (webViewLaunchFragment.isNeedBoardAppear) {
                    MarginLayoutParams marginLayoutParams = (MarginLayoutParams) webViewLaunchFragment.getContentView().getLayoutParams();
                    marginLayoutParams.setMargins(0, 0, 0, i);
                    WebViewLaunchFragment.this.getContentView().setLayoutParams(marginLayoutParams);
                    WebViewLaunchFragment.this.getContentView().requestLayout();
                }
            }

            public void keyBoardHide(int i) {
                i = WebViewLaunchFragment.this;
                if (i.isNeedBoardAppear) {
                    MarginLayoutParams marginLayoutParams = (MarginLayoutParams) i.getContentView().getLayoutParams();
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                    WebViewLaunchFragment.this.getContentView().setLayoutParams(marginLayoutParams);
                    WebViewLaunchFragment.this.getContentView().requestLayout();
                }
            }
        });
    }

    private void initHandler() {
        this.handler = new Handler(Looper.getMainLooper());
    }

    private View initLayout() {
        this.contentView = new FrameLayout(getContext());
        this.contentView.setLayoutParams(new LayoutParams(-1, -1));
        this.webParentContainer = new LinearLayout(getContext());
        if (VERSION.SDK_INT >= 17) {
            this.webParentContainer.setId(View.generateViewId());
        } else {
            LinearLayout linearLayout = this.webParentContainer;
            int i = viewId;
            viewId = i + 1;
            linearLayout.setId(i);
        }
        this.webParentContainer.setLayoutParams(new LayoutParams(-1, -1));
        this.webParentContainer.setOrientation(1);
        this.backgroundNativeLayer = new FrameLayout(getContext());
        this.contentView.addView(this.backgroundNativeLayer);
        this.contentView.addView(this.webParentContainer);
        this.nativeLayer = new FrameLayout(getContext());
        this.contentView.addView(this.nativeLayer);
        this.coverView = new RelativeLayout(getContext());
        this.coverView.setLayoutParams(new LayoutParams(-1, -1));
        this.contentView.addView(this.coverView);
        return this.contentView;
    }

    private void check2Load() {
        if (!this.startLoaded) {
            initHost();
            if (this.isOnline.get()) {
                Logger.e("load online");
                this.controllerProvider.ready2Load("web", this.onLineUrl, null);
                return;
            }
            this.loader = new ResourcesLoader(new File(this.defaultsPath), this.waCrypto);
            this.loader.setControllerProvider(this.controllerProvider);
            this.resourceType = this.loader.typeFor(new File(this.workPath));
            ResourceType resourceType = this.resourceType;
            if (resourceType != null) {
                resourceType.checkLoad();
                this.startLoaded = true;
            } else {
                loadFail(LoadErrorInfo.UNKNOWN_TYPE);
            }
        }
    }

    protected void processConfigs(Map map) {
        this.currentConfig = map;
        this.baseContainer.processConfigs(map);
        if (getActivity() != null) {
            HashMap hashMap = (HashMap) Utils.launchSettings(getActivity(), this.workPath).get("launchOptions");
            ResourceType resourceType = this.resourceType;
            hashMap.put("appType", resourceType == null ? "online" : resourceType.getType());
        }
    }

    public void processConfigs() {
        processConfigs(this.currentConfig);
    }

    public Map getWindowConfig() {
        if (this.currentConfig == null) {
            this.currentConfig = new HashMap();
        }
        return (Map) this.currentConfig.get("window");
    }

    public void setWorkPath(String str) {
        if (this.isOnline.get()) {
            this.onLineUrl = str;
            Logger.e("onlineUrl", this.onLineUrl);
            try {
                URL url = new URL(str);
                if (url.getPath() != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(url.getHost());
                    stringBuilder.append(":");
                    stringBuilder.append(url.getPort() == -1 ? url.getDefaultPort() : url.getPort());
                    String stringBuilder2 = stringBuilder.toString();
                    String encode = MD5Utils.encode(stringBuilder2);
                    Logger.e(stringBuilder2);
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(getContext().getFilesDir().getAbsolutePath());
                    stringBuilder3.append("/webapps/");
                    stringBuilder3.append(encode);
                    str = stringBuilder3.toString();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.workPath = str;
        if (this.defaultsPath != null && this.workPath != null && this.isLoaded != null) {
            this.handler.post(new WebViewLaunchFragment$3(this));
        }
    }

    public void setDefaultsPath(String str) {
        this.defaultsPath = str;
        if (this.defaultsPath != null && this.workPath != null && this.isLoaded != null) {
            this.handler.post(new WebViewLaunchFragment$4(this));
        }
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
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

    public <T extends Unity> void registerUnity(Class<T> cls, String str) {
        Container container = this.baseContainer;
        if (container != null) {
            container.registerUnity(cls, str);
        }
    }

    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
        Container container = this.baseContainer;
        if (container != null) {
            container.executeEvent(str, obj, jSResponseListener);
        }
    }

    public <T extends NativeView> void registerNativeView(Class<T> cls, String str) {
        Container container = this.baseContainer;
        if (container != null) {
            container.registerNativeView(cls, str);
        }
    }

    public void initWorkPlugin(Hashtable<String, Plugin> hashtable, Executor executor, String str) {
        Container container = this.baseContainer;
        if (container != null) {
            container.initWorkPlugin(hashtable, executor, str);
        }
    }

    public void initializerUnitObject() {
        Container container = this.baseContainer;
        if (container != null) {
            container.initializerUnitObject();
        }
    }

    public void initializerPlugins() {
        Container container = this.baseContainer;
        if (container != null) {
            container.initializerPlugins();
        }
    }

    public void initWorkUnity(String str) {
        str = this.baseContainer;
        if (str != null) {
            str.initWorkUnity();
        }
    }

    public void registerWorkerPlugin(Plugin plugin, Hashtable<String, Plugin> hashtable, Executor executor) {
        Container container = this.baseContainer;
        if (container != null) {
            container.registerWorkerPlugin(plugin, hashtable, executor);
        }
    }

    public void registerObject(Unity unity, String str) {
        Container container = this.baseContainer;
        if (container != null) {
            container.registerObject(unity, str);
        }
    }

    public NativeViewPlugin getWorkerNativeViewPlugin() {
        Container container = this.baseContainer;
        if (container != null) {
            container.getWorkerNativeViewPlugin();
        }
        return null;
    }

    public UnityPlugin getWorkerUnityPlugin() {
        Container container = this.baseContainer;
        return container != null ? container.getWorkerUnityPlugin() : null;
    }

    public /* synthetic */ void lambda$close$0$WebViewLaunchFragment() {
        close();
    }

    public /* synthetic */ void lambda$close$1$WebViewLaunchFragment() {
        this.onBackPressedListener.onPressed();
    }

    public void onBackPressed() {
        if (this.webViewLoaded) {
            Iterator it = this.listeners.iterator();
            while (it.hasNext()) {
                if (((BackListener) it.next()).onBackPressed()) {
                    return;
                }
            }
            Container container = this.baseContainer;
            if (container instanceof AppContainerImpl) {
                container.onBackPressed();
            } else {
                executeEvent("backPressed", null, new -$$Lambda$WebViewLaunchFragment$mBkU7SXvPPqj8QQoTg7tkTuETfU());
            }
        } else {
            close();
        }
    }

    public /* synthetic */ void lambda$onBackPressed$4$WebViewLaunchFragment(java.lang.Object r2) {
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
        r0 = new com.gen.mh.webapps.-$$Lambda$WebViewLaunchFragment$5q30DExRAJFo-zYLMzHsliLakNI;	 Catch:{ Exception -> 0x001d }
        r0.<init>(r1);	 Catch:{ Exception -> 0x001d }
        r2.post(r0);	 Catch:{ Exception -> 0x001d }
        goto L_0x0027;
    L_0x001d:
        r2 = r1.handler;
        r0 = new com.gen.mh.webapps.-$$Lambda$WebViewLaunchFragment$qSuB0dZqpafGIioVePfOedHPG6A;
        r0.<init>(r1);
        r2.post(r0);
    L_0x0027:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.WebViewLaunchFragment.lambda$onBackPressed$4$WebViewLaunchFragment(java.lang.Object):void");
    }

    public /* synthetic */ void lambda$null$2$WebViewLaunchFragment() {
        close();
    }

    public /* synthetic */ void lambda$null$3$WebViewLaunchFragment() {
        close();
    }

    public void registerPlugin(Plugin plugin) {
        Container container = this.baseContainer;
        if (container != null) {
            container.registerPlugin(plugin);
        }
    }

    public String getOriginalUrl() {
        Container container = this.baseContainer;
        if (container != null) {
            container.getWebEngine().getOriginalUrl();
        }
        return "";
    }

    public HashMap getInitParams() {
        return this.initParams;
    }

    public NativeViewPlugin getNativeViewPlugin() {
        Container container = this.baseContainer;
        return container != null ? container.getNativeViewPlugin() : null;
    }

    public String getHostStart() {
        return this.hostStart;
    }

    public ServerPlugin getServerPlugin() {
        Container container = this.baseContainer;
        return container != null ? container.getServerPlugin() : null;
    }

    public ResourceType getResourceType() {
        return this.resourceType;
    }

    public RelativeLayout getCoverView() {
        return this.coverView;
    }

    public LinearLayout getWebParentContainer() {
        return this.webParentContainer;
    }

    public FrameLayout getNativeLayer() {
        return this.nativeLayer;
    }

    public FrameLayout getBackgroundNativeLayer() {
        return this.backgroundNativeLayer;
    }

    public void setOnBackPressedListener(OnBackPressedListener onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
    }

    public void setCloseButtonHidden(boolean z) {
        this.isCloseButtonHidden = z;
    }

    public boolean isCloseButtonHidden() {
        return this.isCloseButtonHidden;
    }

    public SoftKeyBoardListener getSoftKeyboardController() {
        return this.softKeyboardController;
    }

    public String getDefaultsPath() {
        return this.defaultsPath;
    }

    public String getWorkHost() {
        return this.workHost;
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
            if (this.resourceType != null) {
                launchSettings.put("localStorage", getAppData().getStorageBlobMap());
                launchSettings.put("configs", this.resourceType.configs());
                ((HashMap) launchSettings.get("launchOptions")).put("appType", this.resourceType.getType());
            }
            Enumeration keys = this.baseContainer.getPlugins().keys();
            while (keys.hasMoreElements()) {
                ((Plugin) this.baseContainer.getPlugins().get(keys.nextElement())).ready();
            }
            if (i == 0) {
                ready2Complete(launchSettings);
            } else if (i == 2) {
                this.webViewLoaded = true;
                this.handler.post(this.closeCallback);
            } else if (i == 1) {
                this.webViewLoaded = true;
                this.handler.post(this.closeCallback);
            }
        }
    }

    private void ready2Complete(HashMap hashMap) {
        executeEvent("ready", hashMap, new JSResponseListener() {
            public void onResponse(Object obj) {
                Logger.i("onLoadPageFinish", "ready2Complete");
            }
        });
    }

    public void onLoadPageFinish(String str) {
        str = new StringBuilder();
        String str2 = "onLoadPageFinish";
        str.append(str2);
        str.append(this.webViewLoaded);
        Logger.i(str2, str.toString());
        if (this.webViewLoaded == null && this.coverView.getParent() != null) {
            this.webViewLoaded = true;
            this.handler.post(this.closeCallback);
        }
    }

    public void onLoadPageError(RuntimeException runtimeException) {
        this.loadPageError = true;
        if (this.coverView.getParent() != null) {
            this.handler.post(this.closeCallback);
        }
        if (VERSION.SDK_INT >= 23) {
            Log.e("WebView", runtimeException.getMessage());
        }
    }

    public WACrypto getWACrypto() {
        return this.waCrypto;
    }

    public AppController getAppController() {
        Container container = this.baseContainer;
        return container != null ? container.getAppController() : null;
    }

    public String getWorkPath() {
        return this.workPath;
    }

    public void setLocalDefaults(boolean z) {
        this.isLocalDefaults = z;
    }

    public boolean isLocalDefaults() {
        return this.isLocalDefaults;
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

    public String getAppID() {
        return this.appID;
    }

    public Handler getHandler() {
        return this.handler;
    }

    public Plugin findPlugin(String str) {
        return this.baseContainer.getPlugins().containsKey(str) ? (Plugin) this.baseContainer.getPlugins().get(str) : null;
    }

    public void setAppID(String str) {
        this.appID = str;
        WebViewFragment.currentApkId = str;
    }

    public void setInitParams(HashMap<String, Object> hashMap) {
        this.initParams = hashMap;
    }

    public void setWorkKey(String str) {
        this.waCrypto.setWorkKey(str);
    }

    public void onScrollerChange(int i, int i2) {
        this.webappLifecycleSubject.onWebScrollerChange(i, i2);
    }

    public WebEngine getController() {
        Container container = this.baseContainer;
        return container != null ? container.getWebEngine() : null;
    }

    public WebappLifecycleSubject getWebappLifecycleSubject() {
        return this.webappLifecycleSubject;
    }

    public void addListener(BackListener backListener) {
        if (backListener != null) {
            this.listeners.add(backListener);
        }
    }

    public FrameLayout getContentView() {
        return this.contentView;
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

    public void addResultListeners(ActivityResultListener activityResultListener) {
        if (activityResultListener != null) {
            this.activityResultListeners.add(activityResultListener);
        }
    }

    public void onDetach() {
        super.onDetach();
        if (this.mContext != null) {
            this.mContext = null;
        }
    }

    public void removeViews() {
        FrameLayout frameLayout = this.nativeLayer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.nativeLayer = null;
        }
        frameLayout = this.backgroundNativeLayer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.backgroundNativeLayer = null;
        }
        frameLayout = this.contentView;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.contentView = null;
        }
        RelativeLayout relativeLayout = this.coverView;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            this.coverView = null;
        }
        LinearLayout linearLayout = this.webParentContainer;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.webParentContainer = null;
        }
        if (this.onBackPressedListener != null) {
            this.onBackPressedListener = null;
        }
        SoftKeyBoardListener softKeyBoardListener = this.softKeyboardController;
        if (softKeyBoardListener != null) {
            softKeyBoardListener.release();
            this.softKeyboardController = null;
        }
        Container container = this.baseContainer;
        if (container != null) {
            container.release();
            this.baseContainer = null;
        }
    }

    public void onResume() {
        super.onResume();
        Container container = this.baseContainer;
        if (container != null) {
            if (container.getWebEngine() != null && this.useLifecycle) {
                this.baseContainer.getWebEngine().onResume();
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
            for (String str2 : this.baseContainer.getPlugins().keySet()) {
                ((Plugin) this.baseContainer.getPlugins().get(str2)).onShow();
            }
            this.webappLifecycleSubject.onResume();
        }
    }

    public void onPause() {
        super.onPause();
        Container container = this.baseContainer;
        if (container != null) {
            if (container.getWebEngine() != null) {
                if (this.useLifecycle) {
                    this.baseContainer.getWebEngine().onPause();
                }
                if (this.isNeedBoardAppear) {
                    MarginLayoutParams marginLayoutParams = (MarginLayoutParams) getContentView().getLayoutParams();
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                    getContentView().setLayoutParams(marginLayoutParams);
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
            executeEvent("window.state", hashMap, null);
            for (String str2 : this.baseContainer.getPlugins().keySet()) {
                ((Plugin) this.baseContainer.getPlugins().get(str2)).onHide();
            }
            this.webappLifecycleSubject.onPause();
        }
    }

    public void setRequestedOrientation(int i) {
        if (getActivity() != null) {
            this.pageOrientation = i;
            getActivity().setRequestedOrientation(i);
        }
    }

    public void setCurrentRequestedOrientation() {
        if (getActivity() != null) {
            getActivity().setRequestedOrientation(this.pageOrientation);
        }
    }

    public void setOnline(boolean z) {
        this.isOnline.set(z);
    }

    public boolean isOnline() {
        return this.isOnline.get();
    }

    public void setAem(boolean z) {
        this.aem = z;
    }

    public void setNem(boolean z) {
        this.aem = z;
    }

    public boolean isAem() {
        return this.aem;
    }

    public void setOnlineConfig(Map map) {
        this.currentConfig = map;
    }

    public void setOnlineCover(Map map) {
        this.onLineCover = map;
    }

    public void setOnLineCrypto(WACrypto wACrypto) {
        this.waCrypto = wACrypto;
    }

    public void setPageOrientation(int i) {
        this.pageOrientation = i;
    }

    public int getPageOrientation() {
        return this.pageOrientation;
    }

    public boolean isUseApi() {
        return this.useApi;
    }

    public void setUseApi(boolean z) {
        this.useApi = z;
    }

    public boolean isUseLifecycle() {
        return this.useLifecycle;
    }

    public void setUseLifecycle(boolean z) {
        this.useLifecycle = z;
    }
}
