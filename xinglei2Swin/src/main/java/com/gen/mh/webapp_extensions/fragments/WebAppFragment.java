package com.gen.mh.webapp_extensions.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.gen.mh.webapp_extensions.AppControl;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapp_extensions.listener.AppControlListener;
import com.gen.mh.webapp_extensions.listener.CoverOperationListener;
import com.gen.mh.webapp_extensions.listener.DOWNLOAD_MODE;
import com.gen.mh.webapp_extensions.listener.DownloadListener;
import com.gen.mh.webapp_extensions.listener.ErrorEventListener;
import com.gen.mh.webapp_extensions.matisse.Matisse;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapp_extensions.plugins.FilePlugin;
import com.gen.mh.webapp_extensions.plugins.FileSavedPlugin;
import com.gen.mh.webapp_extensions.plugins.GyroscopePlugin;
import com.gen.mh.webapp_extensions.plugins.ImageServerPlugin;
import com.gen.mh.webapp_extensions.plugins.OkWebSocketPlugin;
import com.gen.mh.webapp_extensions.plugins.Open2Plugin;
import com.gen.mh.webapp_extensions.plugins.OpenPlugin;
import com.gen.mh.webapp_extensions.plugins.ParamsPlugin;
import com.gen.mh.webapp_extensions.plugins.PickImagePlugin;
import com.gen.mh.webapp_extensions.plugins.PickerPlugin;
import com.gen.mh.webapp_extensions.plugins.ScreenShotPlugin;
import com.gen.mh.webapp_extensions.plugins.SheetPlugin;
import com.gen.mh.webapp_extensions.plugins.StupidPlugin;
import com.gen.mh.webapp_extensions.plugins.SystemMenuPlugin;
import com.gen.mh.webapp_extensions.plugins.TimerPlugin;
import com.gen.mh.webapp_extensions.plugins.VolumePlugin;
import com.gen.mh.webapp_extensions.plugins.WindowPlugin;
import com.gen.mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.mh.webapp_extensions.unity.Canvas;
import com.gen.mh.webapp_extensions.unity.KeyboardManager;
import com.gen.mh.webapp_extensions.unity.ModalView;
import com.gen.mh.webapp_extensions.unity.ReadableStream;
import com.gen.mh.webapp_extensions.unity.WritableStream;
import com.gen.mh.webapp_extensions.utils.ResourcePool;
import com.gen.mh.webapp_extensions.views.BlockView;
import com.gen.mh.webapp_extensions.views.CoverView;
import com.gen.mh.webapp_extensions.views.CustomerView;
import com.gen.mh.webapp_extensions.views.FloatWebView;
import com.gen.mh.webapp_extensions.views.GCanvasView;
import com.gen.mh.webapp_extensions.views.ICover;
import com.gen.mh.webapp_extensions.views.PickerView;
import com.gen.mh.webapp_extensions.views.SmartCoverView;
import com.gen.mh.webapp_extensions.views.WAEFGCanvas;
import com.gen.mh.webapp_extensions.views.camera.CameraView;
import com.gen.mh.webapp_extensions.views.dialog.SwitchPhotoDialog;
import com.gen.mh.webapp_extensions.views.player.HPlayer;
import com.gen.mh.webapp_extensions.views.player.PlayerView;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.WebViewLaunchFragment;
import com.gen.mh.webapps.listener.AppResponse;
import com.gen.mh.webapps.listener.IErrorInfo;
import com.gen.mh.webapps.listener.IWebBizOperation;
import com.gen.mh.webapps.listener.IWebFragmentController.-CC;
import com.gen.mh.webapps.listener.ImageCallBack;
import com.gen.mh.webapps.listener.OnAppInfoResponse;
import com.gen.mh.webapps.listener.PhotoSwitchListener;
import com.gen.mh.webapps.modules.ErrorInfoImpl;
import com.gen.mh.webapps.pugins.ServerPlugin;
import com.gen.mh.webapps.pugins.SystemInfoPlugin;
import com.gen.mh.webapps.unity.Function;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Request;
import com.gen.mh.webapps.utils.Request.RequestListener;
import com.gen.mh.webapps.utils.Request.Response;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.views.DefaultWebChromeClient;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.jess.arms.utils.DataHelper;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity;
import com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.DebugKt;

public class WebAppFragment extends WebViewLaunchFragment implements DownloadListener {
    public static File appRootDir = null;
    public static DOWNLOAD_MODE download_mode = DOWNLOAD_MODE.VERSION;
    public static final String fileLoadBg = "web_sdk_longingBg.png";
    public static final String fileLoadImg = "web_sdk_longing.png";
    private static String serverURL = "http://192.126.125.210:3007/apps/";
    protected AppControl appControl;
    Bitmap bitmap;
    private String configKey;
    Context context;
    CoverOperationListener coverOperationListener = new WebAppFragment$1(this);
    private AppControl defaultsControl;
    String defaultsID = Utils.getIoDefaultName();
    private boolean destroyed = false;
    protected List<ErrorEventListener> errorEventListeners;
    FilePlugin filePlugin = new FilePlugin();
    private String iconUrl;
    ImageServerPlugin imageServerPlugin;
    boolean isKeepScreen = false;
    ICover launchCoverView;
    private String navigationBarTextStyle = "white";
    PickImagePlugin pickImagePlugin = new PickImagePlugin();
    ResourcePool pool;

    public static void setServerURL(String str) {
        serverURL = str;
    }

    public static void setAppRootDir(File file) {
        appRootDir = file;
    }

    public static File getAppRootDir() {
        return appRootDir;
    }

    public void setDefaultsID(String str) {
        this.defaultsID = str;
    }

    protected void setErrorEventListeners(List<ErrorEventListener> list) {
        if (list != null) {
            this.errorEventListeners = list;
        }
    }

    public void addEventListener(ErrorEventListener errorEventListener) {
        if (this.errorEventListeners == null) {
            this.errorEventListeners = new ArrayList();
        }
        if (errorEventListener != null) {
            this.errorEventListeners.add(errorEventListener);
        }
    }

    public void removeEventListener(ErrorEventListener errorEventListener) {
        List list = this.errorEventListeners;
        if (list != null && errorEventListener != null) {
            list.remove(errorEventListener);
        }
    }

    public void setupCoverView(ICover iCover) {
        if (iCover != null) {
            this.launchCoverView = iCover;
            if (getCoverView() != null) {
                getCoverView().removeAllViews();
                getCoverView().addView(iCover.provideView());
            }
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.context = super.getContext().getApplicationContext();
    }

    protected void registerNativeViewClass() {
        registerNativeView(CameraView.class, "camera");
        registerNativeView(PlayerView.class, "player");
        registerNativeView(BlockView.class, "view");
        registerNativeView(FloatWebView.class, "web.view");
        registerNativeView(PickerView.class, "picker.view");
        registerNativeView(GCanvasView.class, "gcanvas");
        registerNativeView(HPlayer.class, "hv-player");
        registerNativeView(CustomerView.class, "customer");
        registerNativeView(WAEFGCanvas.class, "fgcanvas");
    }

    protected void registerUnityClass() {
        registerUnity(Function.class, "Function");
        registerUnity(WritableStream.class, "WritableStream");
        registerUnity(ReadableStream.class, "ReadableStream");
        registerUnity(ModalView.class, "ModalView");
    }

    public void onStop() {
        super.onStop();
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        layoutInflater = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.pool = new ResourcePool();
        if (appRootDir == null) {
            bundle = new StringBuilder();
            bundle.append(getContext().getFilesDir().getAbsolutePath());
            bundle.append("/webapps");
            appRootDir = new File(bundle.toString());
        }
        if (appRootDir.exists() == null) {
            appRootDir.mkdirs();
        }
        if (this.launchCoverView == null) {
            if (this.onLineCover.values().size() != null) {
                this.launchCoverView = configCover();
            } else {
                this.launchCoverView = new CoverView(getContext(), this.coverOperationListener);
            }
        }
        if (this.launchCoverView.provideView().getParent() == null) {
            getCoverView().addView(this.launchCoverView.provideView());
        }
        closeButtonHidden(isCloseButtonHidden() ^ 1);
        loadApp();
        return layoutInflater;
    }

    public void closeButtonHidden(boolean z) {
        -CC.$default$closeButtonHidden(this, z);
        ICover iCover = this.launchCoverView;
        if (iCover != null) {
            iCover.setCloseBtnShow(z);
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public void setNavigationBarTextStyle() {
        View decorView = getActivity().getWindow().getDecorView();
        String str = this.navigationBarTextStyle;
        if (str != null) {
            if (!"white".equals(str)) {
                if ("black".equals(this.navigationBarTextStyle) && VERSION.SDK_INT >= 11) {
                    decorView.setSystemUiVisibility(9216);
                    return;
                }
                return;
            }
        }
        if (VERSION.SDK_INT >= 11) {
            decorView.setSystemUiVisibility(1280);
        }
    }

    protected void processConfigs(Map map) {
        String str = "secure";
        String str2 = TtmlNode.ATTR_TTS_BACKGROUND_COLOR;
        String str3 = "pageOrientation";
        String str4 = "fitSafeArea";
        String str5 = "window";
        super.processConfigs(map);
        if (map != null) {
            try {
                if (map.get(str5) != null) {
                    Map map2 = (Map) map.get(str5);
                    if (map2 != null) {
                        this.navigationBarTextStyle = (String) map2.get("navigationBarTextStyle");
                        setNavigationBarTextStyle();
                        Object obj = map2.get("statusBarHidden");
                        if (obj instanceof String) {
                            if (!(obj.equals("true") || obj.equals("yes"))) {
                                if (!obj.equals("hidden")) {
                                    getActivity().getWindow().clearFlags(1024);
                                }
                            }
                            getActivity().getWindow().addFlags(1024);
                        } else if (!(obj instanceof Boolean)) {
                            getActivity().getWindow().clearFlags(1024);
                        } else if (((Boolean) obj).booleanValue()) {
                            getActivity().getWindow().addFlags(1024);
                        } else {
                            getActivity().getWindow().clearFlags(1024);
                        }
                        if (map2.get(str4) == null || !((Boolean) map2.get(str4)).booleanValue()) {
                            getWebParentContainer().setPadding(0, 0, 0, 0);
                            getNativeLayer().setPadding(0, 0, 0, 0);
                            getBackgroundNativeLayer().setPadding(0, 0, 0, 0);
                        } else {
                            getWebParentContainer().setPadding(0, Utils.getStatusBarHeight(this.context), 0, 0);
                            getNativeLayer().setPadding(0, Utils.getStatusBarHeight(this.context), 0, 0);
                            getBackgroundNativeLayer().setPadding(0, Utils.getStatusBarHeight(this.context), 0, 0);
                        }
                        if (map2.get(str3) != null) {
                            str3 = (String) map2.get(str3);
                            int i = -1;
                            int hashCode = str3.hashCode();
                            if (hashCode != 3005871) {
                                if (hashCode != 729267099) {
                                    if (hashCode == 1430647483) {
                                        if (str3.equals("landscape")) {
                                            i = 0;
                                        }
                                    }
                                } else if (str3.equals("portrait")) {
                                    i = 1;
                                }
                            } else if (str3.equals(DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
                                i = 2;
                            }
                            if (i == 0) {
                                setRequestedOrientation(0);
                            } else if (i == 1) {
                                setRequestedOrientation(1);
                            } else if (i == 2) {
                                setRequestedOrientation(4);
                            }
                        } else {
                            setRequestedOrientation(1);
                        }
                        if (map2.get(str2) != null) {
                            getWebParentContainer().setBackgroundColor(Utils.colorFromCSS((String) map2.get(str2)));
                        }
                        this.isNeedBoardAppear = "resize".equals((String) map2.get("keyboardAppear"));
                        if (map.get(str) != null) {
                            ((Boolean) map.get(str)).booleanValue();
                            Logger.i(getDefaultsPath());
                            Logger.i(getWorkPath());
                        }
                    }
                }
            } catch (Map map3) {
                map3.printStackTrace();
            }
        }
    }

    private ICover configCover() {
        Logger.i(DataHelper.SP_NAME, this.onLineCover.toString());
        if (this.onLineCover.values().size() <= 0) {
            return null;
        }
        String str = "background";
        if (!(!this.onLineCover.containsKey(str) || this.onLineCover.get(str) == null || getCoverView() == null)) {
            String str2 = (String) this.onLineCover.get(str);
            SelectionSpec.getInstance().imageEngine.loadImage(getContext(), str2, new CommonCallBack<Drawable>() {
                public void onFailure(Exception exception) {
                }

                public void onResult(Drawable drawable) {
                    if (WebAppFragment.this.getCoverView() != null) {
                        WebAppFragment.this.getCoverView().setBackground(drawable);
                    }
                }
            }, str2.endsWith(Utils.DECODE_END));
        }
        return SmartCoverView.create(getActivity(), this.onLineCover, this.coverOperationListener);
    }

    public void loadApp() {
        if (!this.destroyed) {
            if (this.isOnline.get()) {
                startLoading(this.appID);
            }
            String str = this.defaultsID;
            if (str != null) {
                this.defaultsControl = new AppControl(str);
                this.defaultsControl.setHandler(this.handler);
                this.defaultsControl.setDownloadListener(this);
            }
            str = this.appID;
            if (str != null) {
                this.appControl = new AppControl(str);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.appControl.getAppInfo().getAppID());
                stringBuilder.append("_config");
                this.configKey = stringBuilder.toString();
                Logger.i("configKey", this.configKey);
                initLoadingBg();
                this.appControl.setHandler(this.handler);
                this.appControl.setDownloadListener(this);
                if (this.appControl.iconFile().exists()) {
                    this.launchCoverView.setIconFile(this.appControl.iconFile());
                }
                if (this.appControl.getAppInfo().getTitle() != null) {
                    this.launchCoverView.setTitle(this.appControl.getAppInfo().getTitle());
                }
                checkApp();
            } else {
                checkDefaultApp();
            }
        }
    }

    public void checkDefaultApp() {
        if (!isLocalDefaults()) {
            this.defaultsControl.setListener(new AppControlListener() {
                public void onStart() {
                    WebAppFragment webAppFragment = WebAppFragment.this;
                    webAppFragment.startLoading(webAppFragment.appID);
                }

                public void onReceiveInfo(AppResponse appResponse) {
                    if (TextUtils.isEmpty(WebAppFragment.this.iconUrl) == null) {
                        appResponse = WebAppFragment.this;
                        appResponse.launchCoverView.setIconUrl(appResponse.iconUrl);
                    }
                }

                public void onProgress(long j, long j2) {
                    WebAppFragment.this.setProcess(j, j2);
                }

                public void onReady() {
                    WebAppFragment.this.handler.post(new -$$Lambda$WebAppFragment$3$U7s1uR05a5cyf3nK10JpCMvjfPc(this));
                }

                public /* synthetic */ void lambda$onReady$0$WebAppFragment$3() {
                    ICover iCover = WebAppFragment.this.launchCoverView;
                    if (iCover != null) {
                        iCover.onReady();
                    }
                    WebViewLaunchFragment webViewLaunchFragment = WebAppFragment.this;
                    webViewLaunchFragment.setDefaultsPath(webViewLaunchFragment.defaultsControl.getAppDir().getAbsolutePath());
                }

                public void onFail(IErrorInfo iErrorInfo) {
                    WebAppFragment.this.failed(iErrorInfo);
                }

                public void onUpdate() {
                    WebAppFragment.this.handler.post(new -$$Lambda$WebAppFragment$3$ZCHNE5ImL43LpgRpu6wwYKqHyE4(this));
                }

                public /* synthetic */ void lambda$onUpdate$1$WebAppFragment$3() {
                    ICover iCover = WebAppFragment.this.launchCoverView;
                    if (iCover != null) {
                        iCover.onUpdate();
                    }
                }
            });
            if (!this.defaultsControl.weakUpdate()) {
                this.handler.post(new -$$Lambda$WebAppFragment$GAbE44_i1WGapKTyn1F6FGGOQJ0(this));
            }
        }
    }

    public /* synthetic */ void lambda$checkDefaultApp$0$WebAppFragment() {
        setDefaultsPath(this.defaultsControl.getAppDir().getAbsolutePath());
    }

    private void initLoadingBg() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getContext().getFilesDir().toString());
        stringBuilder.append("/webapps/");
        stringBuilder.append(this.appControl.getAppInfo().getAppID());
        stringBuilder.append("/");
        stringBuilder.append(fileLoadBg);
        File file = new File(stringBuilder.toString());
        if (file.exists()) {
            this.bitmap = BitmapFactory.decodeFile(file.getAbsolutePath(), null);
            getActivity().runOnUiThread(new -$$Lambda$WebAppFragment$Hq-89n5ShwsXJLZdOA6lFOr39LA(this));
        }
    }

    public /* synthetic */ void lambda$initLoadingBg$1$WebAppFragment() {
        getCoverView().setBackground(new BitmapDrawable(this.bitmap));
    }

    public Context getBaseContext() {
        return WebApplication.getInstance().getApplication();
    }

    void startLoading(String str) {
        this.handler.post(new WebAppFragment$4(this));
    }

    String sizeString(long j) {
        String str;
        j = ((float) j) / 1149239296;
        if (j > 1149239296) {
            j /= 1149239296;
            str = "MB";
        } else {
            str = "KB";
        }
        return String.format("%.2f%s", new Object[]{Float.valueOf(j), str});
    }

    void setProcess(long j, long j2) {
        this.handler.post(new WebAppFragment$5(this, j, j2));
    }

    private void keepScreen(boolean z) {
        if (getActivity() == null) {
            return;
        }
        if (getActivity().getWindow() != null) {
            if (!this.isKeepScreen) {
                this.isKeepScreen = true;
                if (z) {
                    getActivity().getWindow().addFlags(128);
                } else {
                    getActivity().getWindow().clearFlags(128);
                }
            }
        }
    }

    void failed(IErrorInfo iErrorInfo) {
        if (iErrorInfo != null) {
            loadFail(iErrorInfo);
        }
    }

    protected void loadFail(IErrorInfo iErrorInfo) {
        if (iErrorInfo != null) {
            iErrorInfo.setAppInfo(getAppID());
        }
        Logger.i(iErrorInfo.toString());
        ICover iCover = this.launchCoverView;
        if (iCover != null) {
            iCover.provideView().post(new -$$Lambda$WebAppFragment$fNR44mxxLppqSBxOlcIbV5i7SI0(this, iErrorInfo));
        }
        List<ErrorEventListener> list = this.errorEventListeners;
        if (list != null) {
            for (ErrorEventListener onErrorEvent : list) {
                onErrorEvent.onErrorEvent(iErrorInfo);
            }
        }
    }

    public /* synthetic */ void lambda$loadFail$2$WebAppFragment(IErrorInfo iErrorInfo) {
        this.launchCoverView.loadFail(iErrorInfo.getMessage());
        keepScreen(null);
    }

    public void initializerPlugins() {
        super.initializerPlugins();
        registerNativeViewClass();
        registerUnityClass();
        registerPlugin(new GyroscopePlugin());
        registerPlugin(this.filePlugin);
        registerPlugin(new ParamsPlugin());
        registerPlugin(new SheetPlugin());
        registerPlugin(new PickerPlugin());
        registerPlugin(new OpenPlugin());
        registerPlugin(this.pickImagePlugin);
        registerPlugin(new WindowPlugin());
        registerPlugin(new StupidPlugin());
        registerPlugin(new OkWebSocketPlugin());
        registerPlugin(new TimerPlugin());
        registerPlugin(new VolumePlugin());
        registerPlugin(new SystemMenuPlugin());
        registerPlugin(new Open2Plugin());
        registerPlugin(new ScreenShotPlugin());
        registerPlugin(getServerPlugin());
        registerPlugin(new FileSavedPlugin());
    }

    public void initWorkPlugin(Hashtable<String, Plugin> hashtable, Executor executor, String str) {
        super.initWorkPlugin(hashtable, executor, str);
        registerWorkerPlugin(new TimerPlugin(), hashtable, executor);
        registerWorkerPlugin(new SystemInfoPlugin(), hashtable, executor);
        registerWorkerPlugin(new OkWebSocketPlugin(), hashtable, executor);
        registerWorkerPlugin(new FilePlugin(), hashtable, executor);
    }

    public void initWorkUnity(String str) {
        super.initWorkUnity(str);
        if (str.hashCode() == -1563874768) {
            if (str.equals("GameWorker") != null) {
                str = null;
                if (str != null) {
                    getWorkerUnityPlugin().registerObject(new KeyboardManager(), "@KeyboardManager");
                    getWorkerUnityPlugin().registerUnity(Canvas.class, "Canvas");
                    getWorkerUnityPlugin().registerUnity(InnerAudioContextUnity.class, "DMAudioContext");
                    getWorkerUnityPlugin().registerObject(BackgroundAudioManagerUnity.getInstance(), "DMAudioManager");
                    getWorkerUnityPlugin().registerUnity(Function.class, "Function");
                }
            }
        }
        str = -1;
        if (str != null) {
            getWorkerUnityPlugin().registerObject(new KeyboardManager(), "@KeyboardManager");
            getWorkerUnityPlugin().registerUnity(Canvas.class, "Canvas");
            getWorkerUnityPlugin().registerUnity(InnerAudioContextUnity.class, "DMAudioContext");
            getWorkerUnityPlugin().registerObject(BackgroundAudioManagerUnity.getInstance(), "DMAudioManager");
            getWorkerUnityPlugin().registerUnity(Function.class, "Function");
        }
    }

    public ServerPlugin getServerPlugin() {
        if (this.imageServerPlugin == null) {
            this.imageServerPlugin = new ImageServerPlugin();
        }
        return this.imageServerPlugin;
    }

    public void initializerUnitObject() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        super.initializerUnitObject();
        r0 = new com.gen.mh.webapp_extensions.unity.StyleManager;
        r0.<init>();
        r1 = "@StyleManager";
        r2.registerObject(r0, r1);
        r0 = new com.gen.mh.webapp_extensions.unity.KeyboardManager;
        r0.<init>();
        r1 = "@KeyboardManager";
        r2.registerObject(r0, r1);
        r0 = new com.gen.mh.webapp_extensions.unity.FileSystem;
        r0.<init>();
        r1 = "@FileSystem";
        r2.registerObject(r0, r1);
        r0 = new com.gen.mh.webapp_extensions.unity.UpdateManager;
        r0.<init>();
        r1 = "@UpdateManager";
        r2.registerObject(r0, r1);
        r0 = new com.gen.mh.webapp_extensions.unity.AdManager;
        r0.<init>();
        r1 = "@AdManager";
        r2.registerObject(r0, r1);
        r0 = new com.gen.mh.webapp_extensions.unity.UserManager;
        r0.<init>();
        r1 = "@UserManager";
        r2.registerObject(r0, r1);
        r0 = new com.gen.mh.webapp_extensions.unity.CssProcesser;
        r0.<init>();
        r1 = "@CssProcesser";
        r2.registerObject(r0, r1);
        r0 = com.gen.mh.webapp_extensions.unity.VideoDownloadManager.getInstance();	 Catch:{ NoClassDefFoundError -> 0x0053 }
        r1 = "@VideoDownloadManager";	 Catch:{ NoClassDefFoundError -> 0x0053 }
        r2.registerObject(r0, r1);	 Catch:{ NoClassDefFoundError -> 0x0053 }
        goto L_0x0059;
    L_0x0053:
        r0 = "视频下载模块初始化失败";
        com.gen.mh.webapps.utils.Logger.i(r0);
    L_0x0059:
        r0 = new com.gen.mh.webapp_extensions.unity.Share;
        r0.<init>();
        r1 = "@share";
        r2.registerObject(r0, r1);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.fragments.WebAppFragment.initializerUnitObject():void");
    }

    public void initWorkNativeView(String str) {
        super.initWorkNativeView(str);
        if (getWorkerNativeViewPlugin() != null) {
            getWorkerNativeViewPlugin().registerNativeView(WAEFGCanvas.class, "fgcanvas");
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 13158 && i2 == -1) {
            this.pickImagePlugin.finishPick(Matisse.obtainPathResult(intent));
        } else if (i == DefaultWebChromeClient.CHOOSE_REQUEST_CODE || i == DefaultWebChromeClient.CAMERA_REQUEST_CODE) {
            getController().onActivityResult(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    public SharedPreferences getConfig() {
        return getContext().getSharedPreferences("app_config", 0);
    }

    private void checkApp() {
        AppControl appControl = this.appControl;
        if (appControl != null) {
            appControl.setListener(new AppControlListener() {
                public void onStart() {
                    WebAppFragment webAppFragment = WebAppFragment.this;
                    webAppFragment.startLoading(webAppFragment.appID);
                }

                public void onReceiveInfo(AppResponse appResponse) {
                    WebAppFragment.this.iconUrl = appResponse.imageUrl;
                    WebAppFragment.this.handler.post(new WebAppFragment$6$1(this, appResponse));
                }

                public void onProgress(long j, long j2) {
                    WebAppFragment.this.setProcess(j, j2);
                }

                public void onReady() {
                    WebAppFragment.this.handler.post(new WebAppFragment$6$2(this));
                }

                public void onFail(IErrorInfo iErrorInfo) {
                    WebAppFragment.this.failed(iErrorInfo);
                }

                public void onUpdate() {
                    WebAppFragment webAppFragment = WebAppFragment.this;
                    if (webAppFragment.launchCoverView != null) {
                        webAppFragment.handler.post(new -$$Lambda$WebAppFragment$6$mos5pae7vQ4VBGGpD-g6Crz57KA(this));
                    }
                }

                public /* synthetic */ void lambda$onUpdate$0$WebAppFragment$6() {
                    ICover iCover = WebAppFragment.this.launchCoverView;
                    if (iCover != null) {
                        iCover.onUpdate();
                    }
                }
            });
            if (!this.appControl.weakUpdate()) {
                setWorkPath(this.appControl.getAppDir().getAbsolutePath());
                checkDefaultApp();
            }
        }
    }

    public void onDestroyView() {
        this.pool.release();
        AppControl appControl = this.defaultsControl;
        if (appControl != null) {
            appControl.cancel();
        }
        appControl = this.appControl;
        if (appControl != null) {
            appControl.cancel();
        }
        this.destroyed = true;
        this.launchCoverView.loadingRelease();
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        List list = this.errorEventListeners;
        if (list != null) {
            list.clear();
        }
        super.onDestroyView();
    }

    public void animationEnd() {
        IWebBizOperation.-CC.$default$animationEnd(this);
        this.launchCoverView.loadingStop();
    }

    public void onRotateLandscape() {
        if (VERSION.SDK_INT >= 11) {
            this.launchCoverView.onRotateLandscape();
        }
    }

    public void onDownloadFail(IErrorInfo iErrorInfo) {
        loadFail(iErrorInfo);
    }

    public void onRequestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
        requestAppInfo(str, onAppInfoResponse);
    }

    public void requestAppInfo(String str, final OnAppInfoResponse onAppInfoResponse) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(serverURL);
            stringBuilder.append(str);
            str = stringBuilder.toString();
            Request request = new Request();
            request.setUrl(new URL(str));
            request.setRequestListener(new RequestListener() {
                public void onProgress(long j, long j2) {
                }

                public boolean onReceiveResponse(Response response) {
                    return false;
                }

                public void onFail(int i, String str) {
                    onAppInfoResponse.onFail(ErrorInfoImpl.newInstance(i, str));
                }

                public void onComplete(int r3, byte[] r4) {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r2 = this;
                    r0 = new java.lang.String;
                    r0.<init>(r4);
                    r4 = new com.google.gson.Gson;
                    r4.<init>();
                    r1 = java.util.Map.class;
                    r4 = r4.fromJson(r0, r1);
                    r4 = (java.util.Map) r4;
                    r0 = "code";
                    r0 = r4.get(r0);
                    r0 = (java.lang.Number) r0;
                    r0 = r0.intValue();
                    if (r0 != 0) goto L_0x007e;
                L_0x0020:
                    r3 = "result";
                    r3 = r4.get(r3);
                    r3 = (java.util.Map) r3;
                    r4 = "title";
                    r4 = r3.get(r4);
                    r4 = (java.lang.String) r4;
                    r0 = new com.gen.mh.webapps.listener.AppResponse;
                    r0.<init>();
                    r0.title = r4;
                    r4 = "image_url";
                    r4 = r3.get(r4);
                    r4 = (java.lang.String) r4;
                    r0.imageUrl = r4;
                    r4 = "versions";
                    r3 = r3.get(r4);
                    r3 = (java.util.List) r3;
                    r4 = r3.size();
                    r4 = r4 + -1;
                    r3 = r3.get(r4);
                    r3 = (java.util.Map) r3;
                    r4 = new java.lang.StringBuilder;
                    r4.<init>();
                    r1 = "http://192.126.125.210:3007";
                    r4.append(r1);
                    r1 = "url";
                    r1 = r3.get(r1);
                    r4.append(r1);
                    r4 = r4.toString();
                    r0.url = r4;
                    r4 = "version";
                    r3 = r3.get(r4);
                    r3 = (java.lang.String) r3;
                    r0.version = r3;
                    r3 = r4;
                    r3.onComplete(r0);
                    goto L_0x0092;
                L_0x007e:
                    r0 = "msg";	 Catch:{ Exception -> 0x0087 }
                    r4 = r4.get(r0);	 Catch:{ Exception -> 0x0087 }
                    r4 = (java.lang.String) r4;	 Catch:{ Exception -> 0x0087 }
                    goto L_0x0089;
                L_0x0087:
                    r4 = "failed!";
                L_0x0089:
                    r0 = r4;
                    r3 = com.gen.mh.webapps.modules.ErrorInfoImpl.newInstance(r3, r4);
                    r0.onFail(r3);
                L_0x0092:
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.fragments.WebAppFragment.7.onComplete(int, byte[]):void");
                }
            });
            request.start();
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public void checkPermissionAndStart(final Intent intent, final int i, final PhotoSwitchListener photoSwitchListener) {
        new RxPermissions(getActivity()).request(PickImagePlugin.CAMERA).subscribe(new Observer<Boolean>() {
            public void onComplete() {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(Boolean bool) {
                if (bool.booleanValue() != null) {
                    WebAppFragment.this.startActivityForResult(intent, i);
                    return;
                }
                bool = photoSwitchListener;
                if (bool != null) {
                    bool.cancel();
                }
            }
        });
    }

    public void loadImage(String str, final ImageCallBack<Drawable> imageCallBack) {
        super.loadImage(str, imageCallBack);
        SelectionSpec.getInstance().imageEngine.loadImage(getContext(), str, new CommonCallBack<Drawable>() {
            public void onResult(Drawable drawable) {
                imageCallBack.onResult(drawable);
            }

            public void onFailure(Exception exception) {
                imageCallBack.onFailure(exception);
            }
        });
    }

    public void doSwitchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
        Logger.e("doSwitchPhotoOrAlbum", "show");
        new SwitchPhotoDialog(getContext(), photoSwitchListener).show();
    }
}
