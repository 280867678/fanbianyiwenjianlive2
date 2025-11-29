package com.gen.p172mh.webapp_extensions.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.gen.p172mh.webapp_extensions.C5208a;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapp_extensions.fragments.WebAppFragment;
import com.gen.p172mh.webapp_extensions.listener.AppControlListener;
import com.gen.p172mh.webapp_extensions.listener.CoverOperationListener;
import com.gen.p172mh.webapp_extensions.listener.DOWNLOAD_MODE;
import com.gen.p172mh.webapp_extensions.listener.DownloadListener;
import com.gen.p172mh.webapp_extensions.listener.ErrorEventListener;
import com.gen.p172mh.webapp_extensions.matisse.Matisse;
import com.gen.p172mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p172mh.webapp_extensions.plugins.C5302a;
import com.gen.p172mh.webapp_extensions.plugins.C5305b;
import com.gen.p172mh.webapp_extensions.plugins.C5306c;
import com.gen.p172mh.webapp_extensions.plugins.C5307d;
import com.gen.p172mh.webapp_extensions.plugins.C5309e;
import com.gen.p172mh.webapp_extensions.plugins.C5311f;
import com.gen.p172mh.webapp_extensions.plugins.C5312g;
import com.gen.p172mh.webapp_extensions.plugins.C5313h;
import com.gen.p172mh.webapp_extensions.plugins.C5320i;
import com.gen.p172mh.webapp_extensions.plugins.C5326j;
import com.gen.p172mh.webapp_extensions.plugins.C5327k;
import com.gen.p172mh.webapp_extensions.plugins.C5329l;
import com.gen.p172mh.webapp_extensions.plugins.C5330m;
import com.gen.p172mh.webapp_extensions.plugins.C5331n;
import com.gen.p172mh.webapp_extensions.plugins.C5333o;
import com.gen.p172mh.webapp_extensions.plugins.C5334p;
import com.gen.p172mh.webapp_extensions.plugins.FilePlugin;
import com.gen.p172mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.p172mh.webapp_extensions.unity.AdManager;
import com.gen.p172mh.webapp_extensions.unity.Canvas;
import com.gen.p172mh.webapp_extensions.unity.CssProcesser;
import com.gen.p172mh.webapp_extensions.unity.FileSystem;
import com.gen.p172mh.webapp_extensions.unity.KeyboardManager;
import com.gen.p172mh.webapp_extensions.unity.ModalView;
import com.gen.p172mh.webapp_extensions.unity.ReadableStream;
import com.gen.p172mh.webapp_extensions.unity.Share;
import com.gen.p172mh.webapp_extensions.unity.StyleManager;
import com.gen.p172mh.webapp_extensions.unity.UpdateManager;
import com.gen.p172mh.webapp_extensions.unity.UserManager;
import com.gen.p172mh.webapp_extensions.unity.VideoDownloadManager;
import com.gen.p172mh.webapp_extensions.unity.WritableStream;
import com.gen.p172mh.webapp_extensions.utils.C5460h;
import com.gen.p172mh.webapp_extensions.views.BlockView;
import com.gen.p172mh.webapp_extensions.views.CoverView;
import com.gen.p172mh.webapp_extensions.views.CustomerView;
import com.gen.p172mh.webapp_extensions.views.FloatWebView;
import com.gen.p172mh.webapp_extensions.views.GCanvasView;
import com.gen.p172mh.webapp_extensions.views.PickerView;
import com.gen.p172mh.webapp_extensions.views.WAEFGCanvas;
import com.gen.p172mh.webapp_extensions.views.camera.CameraView;
import com.gen.p172mh.webapp_extensions.views.p178a.DialogC5523d;
import com.gen.p172mh.webapp_extensions.views.player.HPlayer;
import com.gen.p172mh.webapp_extensions.views.player.PlayerView;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.WebViewLaunchFragment;
import com.gen.p172mh.webapps.listener.AppResponse;
import com.gen.p172mh.webapps.listener.IErrorInfo;
import com.gen.p172mh.webapps.listener.ImageCallBack;
import com.gen.p172mh.webapps.listener.OnAppInfoResponse;
import com.gen.p172mh.webapps.listener.PhotoSwitchListener;
import com.gen.p172mh.webapps.modules.C5751a;
import com.gen.p172mh.webapps.pugins.C5768g;
import com.gen.p172mh.webapps.pugins.SystemInfoPlugin;
import com.gen.p172mh.webapps.unity.Function;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Request;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.gson.Gson;
import com.one.cucumber.utils.C10678bc;
import com.one.cucumber.utils.C10723w;
import com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity;
import com.umeng.socialize.p421e.p425d.C16323b;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.File;
import java.io.FileOutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import p477jc.chatinput.menu.Menu;

/* renamed from: com.gen.mh.webapp_extensions.fragments.WebAppFragment */
/* loaded from: classes3.dex */
public class WebAppFragment extends WebViewLaunchFragment implements DownloadListener {

    /* renamed from: a */
    private static String f15607a = "http://192.126.125.210:3007/apps/";
    public static File appRootDir = null;
    public static DOWNLOAD_MODE download_mode = DOWNLOAD_MODE.VERSION;
    public static final String fileLoadBg = "web_sdk_longingBg.png";
    public static final String fileLoadImg = "web_sdk_longing.png";

    /* renamed from: c */
    private String f15609c;

    /* renamed from: d */
    private C5208a f15610d;

    /* renamed from: e */
    private String f15611e;

    /* renamed from: h */
    C5460h f15613h;

    /* renamed from: i */
    Context f15614i;

    /* renamed from: n */
    Bitmap f15619n;

    /* renamed from: o */
    CoverView f15620o;

    /* renamed from: p */
    C5306c f15621p;

    /* renamed from: q */
    protected List<ErrorEventListener> f15622q;

    /* renamed from: r */
    protected C5208a f15623r;

    /* renamed from: j */
    FilePlugin f15615j = new FilePlugin();

    /* renamed from: k */
    C5313h f15616k = new C5313h();

    /* renamed from: b */
    private String f15608b = "white";

    /* renamed from: l */
    boolean f15617l = false;

    /* renamed from: m */
    String f15618m = Utils.getIoDefaultName();

    /* renamed from: s */
    CoverOperationListener f15624s = new CoverOperationListener() { // from class: com.gen.mh.webapp_extensions.fragments.WebAppFragment.1
        @Override // com.gen.p172mh.webapp_extensions.listener.CoverOperationListener
        public File provideIconFile() {
            return WebAppFragment.this.f15623r.m52338c();
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.CoverOperationListener
        public void onClose() {
            WebAppFragment.this.m51613k();
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.CoverOperationListener
        public void onRefresh() {
            WebAppFragment.this.loadApp();
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.CoverOperationListener
        public File provideAnimFile() {
            return new File(WebAppFragment.this.getContext().getFilesDir().toString() + "/webapps/" + WebAppFragment.this.f15623r.m52343b().getAppID() + "/" + WebAppFragment.fileLoadImg);
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.CoverOperationListener
        public String provideConfigData() {
            return WebAppFragment.this.getConfig().getString(WebAppFragment.this.f15611e, null);
        }
    };

    /* renamed from: f */
    private boolean f15612f = false;

    public static void setServerURL(String str) {
        f15607a = str;
    }

    public static void setAppRootDir(File file) {
        appRootDir = file;
    }

    public static File getAppRootDir() {
        return appRootDir;
    }

    public void setDefaultsID(String str) {
        this.f15618m = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m52248a(List<ErrorEventListener> list) {
        if (list != null) {
            this.f15622q = list;
        }
    }

    public void addEventListener(ErrorEventListener errorEventListener) {
        if (this.f15622q == null) {
            this.f15622q = new ArrayList();
        }
        if (errorEventListener != null) {
            this.f15622q.add(errorEventListener);
        }
    }

    public void removeEventListener(ErrorEventListener errorEventListener) {
        List<ErrorEventListener> list = this.f15622q;
        if (list != null && errorEventListener != null) {
            list.remove(errorEventListener);
        }
    }

    public void setupCoverView(CoverView coverView) {
        if (coverView != null) {
            this.f15620o = coverView;
        }
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f15614i = super.getContext().getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo52246b() {
        registerNativeView(CameraView.class, Menu.TAG_CAMERA);
        registerNativeView(PlayerView.class, "player");
        registerNativeView(BlockView.class, "view");
        registerNativeView(FloatWebView.class, "web.view");
        registerNativeView(PickerView.class, "picker.view");
        registerNativeView(GCanvasView.class, "gcanvas");
        registerNativeView(HPlayer.class, "hv-player");
        registerNativeView(CustomerView.class, "customer");
        registerNativeView(WAEFGCanvas.class, "fgcanvas");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo52256a() {
        registerUnity(Function.class, "Function");
        registerUnity(WritableStream.class, "WritableStream");
        registerUnity(ReadableStream.class, "ReadableStream");
        registerUnity(ModalView.class, "ModalView");
    }

    @Override // android.support.p019v4.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f15613h = new C5460h();
        if (appRootDir == null) {
            appRootDir = new File(getContext().getFilesDir().getAbsolutePath() + "/webapps");
        }
        if (!appRootDir.exists()) {
            appRootDir.mkdirs();
        }
        if (this.f15620o == null) {
            this.f15620o = new CoverView(getContext(), this.f15624s);
        }
        getCoverView().addView(this.f15620o);
        closeButtonHidden(!isCloseButtonHidden());
        loadApp();
        return onCreateView;
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void closeButtonHidden(boolean z) {
        super.closeButtonHidden(z);
        CoverView coverView = this.f15620o;
        if (coverView != null) {
            coverView.setCloseBtnShow(z);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onViewCreated(@AbstractC0208af View view, @AbstractC0209ag Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setNavigationBarTextStyle() {
        View decorView = getActivity().getWindow().getDecorView();
        String str = this.f15608b;
        if (str == null || "white".equals(str)) {
            if (Build.VERSION.SDK_INT >= 11) {
                decorView.setSystemUiVisibility(C10678bc.f36266a);
            }
        } else if ("black".equals(this.f15608b) && Build.VERSION.SDK_INT >= 11) {
            decorView.setSystemUiVisibility(9216);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x012b, code lost:
        if (r3 == 1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012d, code lost:
        if (r3 == 2) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0130, code lost:
        setRequestedOrientation(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0135, code lost:
        setRequestedOrientation(1);
     */
    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void mo51624a(java.util.Map r11) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.p172mh.webapp_extensions.fragments.WebAppFragment.mo51624a(java.util.Map):void");
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void loadApp() {
        if (!this.f15612f) {
            if (this.f16646Z.get()) {
                m52249a(this.f16633K);
            }
            String str = this.f15618m;
            if (str != null) {
                this.f15610d = new C5208a(str);
                this.f15610d.m52351a(this.f16658u);
                this.f15610d.m52347a(this);
            }
            if (this.f16633K != null) {
                this.f15623r = new C5208a(this.f16633K);
                this.f15611e = this.f15623r.m52343b().getAppID() + "_config";
                Logger.m51440i("configKey", this.f15611e);
                m52244c();
                this.f15623r.m52351a(this.f16658u);
                this.f15623r.m52347a(this);
                if (this.f15623r.m52338c().exists()) {
                    this.f15620o.setIconFile(this.f15623r.m52338c());
                }
                if (this.f15623r.m52343b().getTitle() != null) {
                    this.f15620o.setTitle(this.f15623r.m52343b().getTitle());
                }
                m52240e();
                return;
            }
            checkDefaultApp();
        }
    }

    public void checkDefaultApp() {
        if (!isLocalDefaults()) {
            this.f15610d.m52348a(new C52512());
            if (!this.f15610d.m52331e()) {
                this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.-$$Lambda$WebAppFragment$yJkEgGxJxpbVz6_yggkmxrtxlMU
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebAppFragment.this.m52236g();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.fragments.WebAppFragment$2 */
    /* loaded from: classes4.dex */
    public class C52512 implements AppControlListener {
        C52512() {
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onStart() {
            WebAppFragment webAppFragment = WebAppFragment.this;
            webAppFragment.m52249a(webAppFragment.f16633K);
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onReceiveInfo(AppResponse appResponse) {
            if (!TextUtils.isEmpty(WebAppFragment.this.f15609c)) {
                WebAppFragment.this.f15620o.setIconUrl(WebAppFragment.this.f15609c);
            }
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onProgress(long j, long j2) {
            WebAppFragment.this.m52254a(j, j2);
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onReady() {
            WebAppFragment.this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.-$$Lambda$WebAppFragment$2$SWnni8bN7uuxQayZBtn8jkhutbE
                @Override // java.lang.Runnable
                public final void run() {
                    WebAppFragment.C52512.this.m52230b();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m52230b() {
            if (WebAppFragment.this.f15620o != null) {
                WebAppFragment.this.f15620o.m52058a();
            }
            WebAppFragment webAppFragment = WebAppFragment.this;
            webAppFragment.setDefaultsPath(webAppFragment.f15610d.m52352a().getAbsolutePath());
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onFail(IErrorInfo iErrorInfo) {
            WebAppFragment.this.m52250a(iErrorInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m52231a() {
            WebAppFragment.this.f15620o.m52055b();
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onUpdate() {
            WebAppFragment.this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.-$$Lambda$WebAppFragment$2$zsdEs1fj666kpCVmprxi2B5zTwg
                @Override // java.lang.Runnable
                public final void run() {
                    WebAppFragment.C52512.this.m52231a();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m52236g() {
        setDefaultsPath(this.f15610d.m52352a().getAbsolutePath());
    }

    /* renamed from: c */
    private void m52244c() {
        File file = new File(getContext().getFilesDir().toString() + "/webapps/" + this.f15623r.m52343b().getAppID() + "/" + fileLoadBg);
        if (file.exists()) {
            this.f15619n = BitmapFactory.decodeFile(file.getAbsolutePath(), null);
            getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.-$$Lambda$WebAppFragment$UD3fiGHKbnpQ5gKhwy0chs04fDY
                @Override // java.lang.Runnable
                public final void run() {
                    WebAppFragment.this.m52238f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m52238f() {
        getCoverView().setBackground(new BitmapDrawable(this.f15619n));
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment
    public Context getBaseContext() {
        return WebApplication.getInstance().getApplication();
    }

    /* renamed from: a */
    void m52249a(String str) {
        this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.WebAppFragment.3
            @Override // java.lang.Runnable
            public void run() {
                WebAppFragment.this.m52247a(false);
                if (WebAppFragment.this.f15620o != null) {
                    WebAppFragment.this.f15620o.m52054c();
                }
            }
        });
    }

    /* renamed from: a */
    String m52255a(long j) {
        String str;
        float f = ((float) j) / 1024.0f;
        if (f > 1024.0f) {
            f /= 1024.0f;
            str = "MB";
        } else {
            str = "KB";
        }
        return String.format("%.2f%s", Float.valueOf(f), str);
    }

    /* renamed from: a */
    void m52254a(final long j, final long j2) {
        this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.WebAppFragment.4
            @Override // java.lang.Runnable
            public void run() {
                Logger.m51440i(C10723w.f36409h, "loaded progress = " + j + "  total = " + j2);
                StringBuilder sb = new StringBuilder();
                sb.append(WebAppFragment.this.m52255a(j));
                sb.append("/");
                sb.append(WebAppFragment.this.m52255a(j2));
                String sb2 = sb.toString();
                SpannableString spannableString = new SpannableString(sb2);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#7cd120")), 0, sb2.indexOf("/"), 34);
                WebAppFragment.this.m52247a(true);
                if (WebAppFragment.this.f15620o != null) {
                    WebAppFragment.this.f15620o.m52057a(spannableString);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m52247a(boolean z) {
        if (getActivity() != null && getActivity().getWindow() != null && !this.f15617l) {
            this.f15617l = true;
            if (z) {
                getActivity().getWindow().addFlags(128);
            } else {
                getActivity().getWindow().clearFlags(128);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m52250a(IErrorInfo iErrorInfo) {
        if (iErrorInfo != null) {
            mo51622b(iErrorInfo);
        }
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment
    /* renamed from: b */
    protected void mo51622b(final IErrorInfo iErrorInfo) {
        if (iErrorInfo != null) {
            iErrorInfo.setAppInfo(getAppID());
        }
        Logger.m51441i(iErrorInfo.toString());
        CoverView coverView = this.f15620o;
        if (coverView != null) {
            coverView.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.-$$Lambda$WebAppFragment$CkrqPPjYOOlmGrUmcQt5v0jJCI8
                @Override // java.lang.Runnable
                public final void run() {
                    WebAppFragment.this.m52242c(iErrorInfo);
                }
            });
        }
        List<ErrorEventListener> list = this.f15622q;
        if (list != null) {
            for (ErrorEventListener errorEventListener : list) {
                errorEventListener.onErrorEvent(iErrorInfo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m52242c(IErrorInfo iErrorInfo) {
        this.f15620o.m52056a(iErrorInfo.getMessage());
        m52247a(false);
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initializerPlugins() {
        super.initializerPlugins();
        mo52246b();
        mo52256a();
        registerPlugin(new C5305b());
        registerPlugin(this.f15615j);
        registerPlugin(new C5312g());
        registerPlugin(new C5327k());
        registerPlugin(new C5320i());
        registerPlugin(new C5311f());
        registerPlugin(this.f15616k);
        registerPlugin(new C5334p());
        registerPlugin(new C5329l());
        registerPlugin(new C5307d());
        registerPlugin(new C5331n());
        registerPlugin(new C5333o());
        registerPlugin(new C5330m());
        registerPlugin(new C5309e());
        registerPlugin(new C5326j());
        registerPlugin(getServerPlugin());
        registerPlugin(new C5302a());
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initWorkPlugin(Hashtable<String, Plugin> hashtable, Plugin.AbstractC5680a aVar, String str) {
        super.initWorkPlugin(hashtable, aVar, str);
        registerWorkerPlugin(new C5331n(), hashtable, aVar);
        registerWorkerPlugin(new SystemInfoPlugin(), hashtable, aVar);
        registerWorkerPlugin(new C5307d(), hashtable, aVar);
        registerWorkerPlugin(new FilePlugin(), hashtable, aVar);
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initWorkUnity(String str) {
        super.initWorkUnity(str);
        if (((str.hashCode() == -1563874768 && str.equals("GameWorker")) ? (char) 0 : (char) 65535) == 0) {
            getWorkerUnityPlugin().m51456a(new KeyboardManager(), "@KeyboardManager");
            getWorkerUnityPlugin().m51454a(Canvas.class, "Canvas");
            getWorkerUnityPlugin().m51454a(InnerAudioContextUnity.class, "DMAudioContext");
            getWorkerUnityPlugin().m51456a(BackgroundAudioManagerUnity.getInstance(), "DMAudioManager");
            getWorkerUnityPlugin().m51454a(Function.class, "Function");
        }
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public C5768g getServerPlugin() {
        if (this.f15621p == null) {
            this.f15621p = new C5306c();
        }
        return this.f15621p;
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initializerUnitObject() {
        super.initializerUnitObject();
        registerObject(new StyleManager(), "@StyleManager");
        registerObject(new KeyboardManager(), "@KeyboardManager");
        registerObject(new FileSystem(), "@FileSystem");
        registerObject(new UpdateManager(), "@UpdateManager");
        registerObject(new AdManager(), "@AdManager");
        registerObject(new UserManager(), "@UserManager");
        registerObject(new CssProcesser(), "@CssProcesser");
        try {
            registerObject(VideoDownloadManager.getInstance(), "@VideoDownloadManager");
        } catch (NoClassDefFoundError unused) {
            Logger.m51441i("视频下载模块初始化失败");
        }
        registerObject(new Share(), "@share");
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initWorkNativeView(String str) {
        super.initWorkNativeView(str);
        if (getWorkerNativeViewPlugin() != null) {
            getWorkerNativeViewPlugin().m51501a(WAEFGCanvas.class, "fgcanvas");
        }
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 13158 && i2 == -1) {
            this.f15616k.m52167a(Matisse.obtainPathResult(intent));
        } else if (i == 36865 || i == 36866) {
            getController().onActivityResult(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    public SharedPreferences getConfig() {
        return getContext().getSharedPreferences("app_config", 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.fragments.WebAppFragment$5 */
    /* loaded from: classes4.dex */
    public class C52545 implements AppControlListener {
        C52545() {
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onStart() {
            WebAppFragment webAppFragment = WebAppFragment.this;
            webAppFragment.m52249a(webAppFragment.f16633K);
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onReceiveInfo(final AppResponse appResponse) {
            WebAppFragment.this.f15609c = appResponse.imageUrl;
            WebAppFragment.this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.WebAppFragment.5.1
                @Override // java.lang.Runnable
                public void run() {
                    if (appResponse.loadingBgImg != null) {
                        try {
                            SelectionSpec.getInstance().imageEngine.load(WebAppFragment.this.getContext(), null, appResponse.loadingBgImg, new CommonCallBack<Drawable>() { // from class: com.gen.mh.webapp_extensions.fragments.WebAppFragment.5.1.1
                                /* renamed from: a */
                                public void onResult(Drawable drawable) {
                                    String string;
                                    File file = new File(WebAppFragment.this.getContext().getFilesDir().toString() + "/webapps/" + WebAppFragment.this.f15623r.m52343b().getAppID() + "/" + WebAppFragment.fileLoadBg);
                                    SharedPreferences config = WebAppFragment.this.getConfig();
                                    if (config.getString("loadingBg", null) == null || (string = config.getString("loadingBg", null)) == null || !string.equals(appResponse.loadingBgImg) || !file.exists()) {
                                        try {
                                            WebAppFragment.this.getCoverView().setBackground(drawable);
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            ((BitmapDrawable) drawable).getBitmap().compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                            fileOutputStream.close();
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                        config.edit().putString("loadingBg", appResponse.loadingBgImg).apply();
                                    }
                                }

                                @Override // com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack
                                public void onFailure(Exception exc) {
                                    exc.printStackTrace();
                                }
                            });
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    if (WebAppFragment.this.f15620o != null) {
                        WebAppFragment.this.f15620o.setIconUrl(appResponse.imageUrl);
                        WebAppFragment.this.f15620o.setTitle(WebAppFragment.this.f15623r.m52343b().getTitle());
                        WebAppFragment.this.f15620o.setWAppIconShow(false);
                    }
                    if (appResponse.loadingImg != null) {
                        try {
                            SelectionSpec.getInstance().imageEngine.load(WebAppFragment.this.getContext(), null, appResponse.loadingImg.imgPath, new CommonCallBack<Drawable>() { // from class: com.gen.mh.webapp_extensions.fragments.WebAppFragment.5.1.2
                                /* renamed from: a */
                                public void onResult(Drawable drawable) {
                                    AppResponse.LoadingImgBean loadingImgBean;
                                    File file = new File(WebAppFragment.this.getContext().getFilesDir().toString() + "/webapps/" + WebAppFragment.this.f15623r.m52343b().getAppID() + "/" + WebAppFragment.fileLoadImg);
                                    SharedPreferences config = WebAppFragment.this.getConfig();
                                    if (config.getString(WebAppFragment.this.f15611e, null) == null || (loadingImgBean = (AppResponse.LoadingImgBean) new Gson().fromJson(config.getString(WebAppFragment.this.f15611e, null), (Class<Object>) AppResponse.LoadingImgBean.class)) == null || !loadingImgBean.imgPath.equals(appResponse.loadingImg.imgPath) || !file.exists()) {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            ((BitmapDrawable) drawable).getBitmap().compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                            fileOutputStream.close();
                                        } catch (Exception e2) {
                                            e2.printStackTrace();
                                        }
                                        config.edit().putString(WebAppFragment.this.f15611e, new Gson().toJson(appResponse.loadingImg)).apply();
                                    }
                                }

                                @Override // com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack
                                public void onFailure(Exception exc) {
                                    exc.printStackTrace();
                                }
                            });
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onProgress(long j, long j2) {
            WebAppFragment.this.m52254a(j, j2);
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onReady() {
            WebAppFragment.this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.WebAppFragment.5.2
                @Override // java.lang.Runnable
                public void run() {
                    if (WebAppFragment.this.f15620o != null) {
                        WebAppFragment.this.f15620o.m52058a();
                    }
                    WebAppFragment.this.setWorkPath(WebAppFragment.this.f15623r.m52352a().getAbsolutePath());
                    WebAppFragment.this.checkDefaultApp();
                }
            });
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onFail(IErrorInfo iErrorInfo) {
            WebAppFragment.this.m52250a(iErrorInfo);
        }

        @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
        public void onUpdate() {
            if (WebAppFragment.this.f15620o != null) {
                WebAppFragment.this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.-$$Lambda$WebAppFragment$5$MIgGLe1YEqbG4b2KUMWUOfWbnl8
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebAppFragment.C52545.this.m52229a();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m52229a() {
            WebAppFragment.this.f15620o.m52055b();
        }
    }

    /* renamed from: e */
    private void m52240e() {
        C5208a aVar = this.f15623r;
        if (aVar != null) {
            aVar.m52348a(new C52545());
            if (!this.f15623r.m52331e()) {
                setWorkPath(this.f15623r.m52352a().getAbsolutePath());
                checkDefaultApp();
            }
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroyView() {
        this.f15613h.m52080b();
        C5208a aVar = this.f15610d;
        if (aVar != null) {
            aVar.m52325i();
        }
        C5208a aVar2 = this.f15623r;
        if (aVar2 != null) {
            aVar2.m52325i();
        }
        this.f15612f = true;
        this.f15620o.m52053d();
        Bitmap bitmap = this.f15619n;
        if (bitmap != null) {
            bitmap.recycle();
        }
        List<ErrorEventListener> list = this.f15622q;
        if (list != null) {
            list.clear();
        }
        super.onDestroyView();
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebBizOperation
    public void animationEnd() {
        super.animationEnd();
        this.f15620o.m52052e();
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebBizOperation
    public void onRotateLandscape() {
        if (Build.VERSION.SDK_INT >= 11) {
            this.f15620o.m52051f();
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.listener.DownloadListener
    public void onDownloadFail(IErrorInfo iErrorInfo) {
        mo51622b(iErrorInfo);
    }

    @Override // com.gen.p172mh.webapp_extensions.listener.DownloadListener
    public void onRequestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
        requestAppInfo(str, onAppInfoResponse);
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void requestAppInfo(String str, final OnAppInfoResponse onAppInfoResponse) {
        try {
            Request request = new Request();
            request.setUrl(new URL(f15607a + str));
            request.setRequestListener(new Request.RequestListener() { // from class: com.gen.mh.webapp_extensions.fragments.WebAppFragment.6
                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onProgress(long j, long j2) {
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public boolean onReceiveResponse(Request.Response response) {
                    return false;
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onFail(int i, String str2) {
                    onAppInfoResponse.onFail(C5751a.m51518a(i, str2));
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onComplete(int i, byte[] bArr) {
                    String str2;
                    Map map = (Map) new Gson().fromJson(new String(bArr), (Class<Object>) Map.class);
                    if (((Number) map.get(C16323b.f50960t)).intValue() == 0) {
                        Map map2 = (Map) map.get("result");
                        AppResponse appResponse = new AppResponse();
                        appResponse.title = (String) map2.get("title");
                        appResponse.imageUrl = (String) map2.get("image_url");
                        List list = (List) map2.get("versions");
                        Map map3 = (Map) list.get(list.size() - 1);
                        appResponse.url = "http://192.126.125.210:3007" + map3.get("url");
                        appResponse.version = (String) map3.get("version");
                        onAppInfoResponse.onComplete(appResponse);
                        return;
                    }
                    try {
                        str2 = (String) map.get("msg");
                    } catch (Exception unused) {
                        str2 = "failed!";
                    }
                    onAppInfoResponse.onFail(C5751a.m51518a(i, str2));
                }
            });
            request.start();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebBizOperation
    public void checkPermissionAndStart(final Intent intent, final int i, final PhotoSwitchListener photoSwitchListener) {
        new RxPermissions(getActivity()).request(C5313h.f15696b).subscribe(new AbstractC17742ag<Boolean>() { // from class: com.gen.mh.webapp_extensions.fragments.WebAppFragment.7
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
            }

            /* renamed from: a */
            public void onNext(Boolean bool) {
                if (bool.booleanValue()) {
                    WebAppFragment.this.startActivityForResult(intent, i);
                    return;
                }
                PhotoSwitchListener photoSwitchListener2 = photoSwitchListener;
                if (photoSwitchListener2 != null) {
                    photoSwitchListener2.cancel();
                }
            }
        });
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void loadImage(String str, final ImageCallBack<Drawable> imageCallBack) {
        super.loadImage(str, imageCallBack);
        SelectionSpec.getInstance().imageEngine.loadImage(getContext(), str, new CommonCallBack<Drawable>() { // from class: com.gen.mh.webapp_extensions.fragments.WebAppFragment.8
            /* renamed from: a */
            public void onResult(Drawable drawable) {
                imageCallBack.onResult(drawable);
            }

            @Override // com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack
            public void onFailure(Exception exc) {
                imageCallBack.onFailure(exc);
            }
        });
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebBizOperation
    public void doSwitchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
        Logger.m51442e("doSwitchPhotoOrAlbum", "show");
        new DialogC5523d(getContext(), photoSwitchListener).show();
    }
}
