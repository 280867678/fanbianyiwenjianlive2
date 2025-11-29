package com.gen.p172mh.webapps;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.alipay.sdk.util.C2789f;
import com.alipay.sdk.widget.C2812j;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.container.AbstractC5726a;
import com.gen.p172mh.webapps.container.C5727b;
import com.gen.p172mh.webapps.container.impl.AppContainerImpl;
import com.gen.p172mh.webapps.database.Table;
import com.gen.p172mh.webapps.listener.ActivityResultListener;
import com.gen.p172mh.webapps.listener.AppController;
import com.gen.p172mh.webapps.listener.BackListener;
import com.gen.p172mh.webapps.listener.ControllerProvider;
import com.gen.p172mh.webapps.listener.IErrorInfo;
import com.gen.p172mh.webapps.listener.IWebBaseOperation;
import com.gen.p172mh.webapps.listener.IWebBizOperation;
import com.gen.p172mh.webapps.listener.IWebDataOperation;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.listener.ImageCallBack;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.listener.OnAppInfoResponse;
import com.gen.p172mh.webapps.listener.OnBackPressedListener;
import com.gen.p172mh.webapps.listener.PhotoSwitchListener;
import com.gen.p172mh.webapps.listener.WebappLifecycleSubject;
import com.gen.p172mh.webapps.modules.AppData;
import com.gen.p172mh.webapps.modules.LoadErrorInfo;
import com.gen.p172mh.webapps.pugins.C5768g;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.server.C5774a;
import com.gen.p172mh.webapps.server.C5789b;
import com.gen.p172mh.webapps.unity.C5815a;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.MD5Utils;
import com.gen.p172mh.webapps.utils.NetUtils;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.gen.p172mh.webapps.utils.SoftKeyBoardListener;
import com.gen.p172mh.webapps.utils.Utils;
import com.gen.p172mh.webapps.utils.WACrypto;
import com.gen.p172mh.webapps.utils.interpolator.EaseInCubicInterpolator;
import com.gen.p172mh.webapps.webEngine.WebEngine;
import com.google.android.exoplayer2.offline.DownloadService;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.File;
import java.io.IOException;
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

/* renamed from: com.gen.mh.webapps.WebViewLaunchFragment */
/* loaded from: classes2.dex */
public class WebViewLaunchFragment extends Fragment implements IWebBaseOperation, IWebBizOperation, IWebDataOperation, IWebFragmentController {

    /* renamed from: N */
    static int f16621N = 10000001;

    /* renamed from: U */
    protected static final int f16622U = 10;
    public static String currentDefaultKey;

    /* renamed from: A */
    FrameLayout f16623A;

    /* renamed from: B */
    LinearLayout f16624B;

    /* renamed from: C */
    FrameLayout f16625C;

    /* renamed from: D */
    FrameLayout f16626D;

    /* renamed from: E */
    RelativeLayout f16627E;

    /* renamed from: F */
    ResourcesLoader f16628F;

    /* renamed from: G */
    boolean f16629G;

    /* renamed from: H */
    boolean f16630H;

    /* renamed from: I */
    String f16631I;

    /* renamed from: J */
    WACrypto f16632J;

    /* renamed from: K */
    protected String f16633K;

    /* renamed from: L */
    boolean f16634L;

    /* renamed from: M */
    ResourcesLoader.ResourceType f16635M;

    /* renamed from: O */
    AbstractC5726a f16636O;

    /* renamed from: P */
    boolean f16637P;

    /* renamed from: Q */
    protected boolean f16638Q;

    /* renamed from: V */
    protected C5774a f16642V;

    /* renamed from: W */
    protected C5789b f16643W;

    /* renamed from: X */
    String f16644X;

    /* renamed from: Y */
    boolean f16645Y;

    /* renamed from: a */
    private String f16647a;

    /* renamed from: ab */
    String f16649ab;

    /* renamed from: b */
    private String f16654b;

    /* renamed from: d */
    private AppData f16656d;

    /* renamed from: t */
    Context f16657t;

    /* renamed from: u */
    protected Handler f16658u;

    /* renamed from: v */
    SoftKeyBoardListener f16659v;

    /* renamed from: w */
    OnBackPressedListener f16660w;

    /* renamed from: x */
    File f16661x;

    /* renamed from: y */
    File f16662y;

    /* renamed from: z */
    WebappLifecycleSubject f16663z;

    /* renamed from: R */
    ArrayList<BackListener> f16639R = new ArrayList<>();

    /* renamed from: c */
    private List<ActivityResultListener> f16655c = new ArrayList();

    /* renamed from: S */
    protected HashMap<String, Object> f16640S = new HashMap<>();

    /* renamed from: T */
    protected String f16641T = "";

    /* renamed from: Z */
    protected AtomicBoolean f16646Z = new AtomicBoolean(false);

    /* renamed from: aa */
    Map f16648aa = new HashMap();

    /* renamed from: ac */
    int f16650ac = 1;

    /* renamed from: ad */
    ControllerProvider f16651ad = new ControllerProvider() { // from class: com.gen.mh.webapps.WebViewLaunchFragment.2
        @Override // com.gen.p172mh.webapps.listener.ControllerProvider
        public void ready2Load(String str, String str2, String str3) {
            if (WebViewLaunchFragment.this.isAdded()) {
                FragmentTransaction beginTransaction = WebViewLaunchFragment.this.getChildFragmentManager().beginTransaction();
                C5727b bVar = new C5727b();
                WebViewLaunchFragment.this.f16636O = bVar.m51565a(str);
                if (WebViewLaunchFragment.this.f16636O != null) {
                    if (WebViewLaunchFragment.this.f16646Z.get()) {
                        WebViewLaunchFragment.this.processConfigs();
                    } else {
                        WebViewLaunchFragment webViewLaunchFragment = WebViewLaunchFragment.this;
                        webViewLaunchFragment.mo51624a(webViewLaunchFragment.f16635M.configs());
                    }
                    WebViewLaunchFragment.this.f16636O.mo51575a(WebViewLaunchFragment.this);
                    if (!str.equals(C17720u.f56329b)) {
                        WebViewLaunchFragment.this.initializerPlugins();
                        WebViewLaunchFragment.this.initializerUnitObject();
                    }
                    Logger.m51442e("satartLoad", str2);
                    WebViewLaunchFragment.this.f16636O.mo51527a(str2, str3);
                    beginTransaction.replace(WebViewLaunchFragment.this.f16624B.getId(), WebViewLaunchFragment.this.f16636O.mo51566n()).commitAllowingStateLoss();
                }
            }
        }
    };

    /* renamed from: ae */
    Runnable f16652ae = new Runnable() { // from class: com.gen.mh.webapps.WebViewLaunchFragment.7
        @Override // java.lang.Runnable
        public void run() {
            Logger.m51441i("close call back  webLod " + WebViewLaunchFragment.this.f16645Y + " loadPage" + WebViewLaunchFragment.this.f16653af);
            if (WebViewLaunchFragment.this.f16645Y || WebViewLaunchFragment.this.f16653af) {
                Logger.m51441i("close call back");
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(WebViewLaunchFragment.this.f16627E, "alpha", 1.0f, 0.0f);
                ofFloat.setInterpolator(new EaseInCubicInterpolator());
                ofFloat.setDuration(300L);
                ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.gen.mh.webapps.WebViewLaunchFragment.7.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (WebViewLaunchFragment.this.getContentView() != null) {
                            WebViewLaunchFragment.this.getContentView().removeView(WebViewLaunchFragment.this.f16627E);
                            WebViewLaunchFragment.this.animationEnd();
                        }
                    }
                });
                WebViewLaunchFragment.this.loadEnd();
                ofFloat.start();
            }
        }
    };

    /* renamed from: af */
    boolean f16653af = false;
    public boolean isForeground = false;

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void addCoverView() {
    }

    public /* synthetic */ void animationEnd() {
        IWebBizOperation.CC.$default$animationEnd(this);
    }

    /* renamed from: b */
    protected void mo51622b(IErrorInfo iErrorInfo) {
    }

    public /* synthetic */ void checkPermissionAndStart(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
        IWebBizOperation.CC.$default$checkPermissionAndStart(this, intent, i, photoSwitchListener);
    }

    public /* synthetic */ void closeButtonHidden(boolean z) {
        IWebFragmentController.CC.$default$closeButtonHidden(this, z);
    }

    public /* synthetic */ void dismiss(WebViewLaunchFragment webViewLaunchFragment) {
        IWebFragmentController.CC.$default$dismiss(this, webViewLaunchFragment);
    }

    public /* synthetic */ void display(WebViewLaunchFragment webViewLaunchFragment) {
        IWebFragmentController.CC.$default$display(this, webViewLaunchFragment);
    }

    public /* synthetic */ void doSwitchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
        IWebBizOperation.CC.$default$doSwitchPhotoOrAlbum(this, photoSwitchListener);
    }

    public Context getBaseContext() {
        return null;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public IWebBizOperation getBizOperation() {
        return this;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public WebViewLaunchFragment getFragment() {
        return this;
    }

    public /* synthetic */ void gotoNewWebApp(Uri uri, int i) {
        IWebFragmentController.CC.$default$gotoNewWebApp(this, uri, i);
    }

    public /* synthetic */ void gotoNewWebApp(Map<String, Object> map, int i) {
        IWebFragmentController.CC.$default$gotoNewWebApp(this, map, i);
    }

    public void initWorkNativeView(String str) {
    }

    public /* synthetic */ void loadApp() {
        IWebFragmentController.CC.$default$loadApp(this);
    }

    public /* synthetic */ void loadEnd() {
        IWebBizOperation.CC.$default$loadEnd(this);
    }

    public void loadImage(String str, ImageCallBack<Drawable> imageCallBack) {
    }

    public /* synthetic */ void onRotateLandscape() {
        IWebBizOperation.CC.$default$onRotateLandscape(this);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public View provideView() {
        return null;
    }

    public /* synthetic */ void reloadAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
        IWebFragmentController.CC.$default$reloadAppInfo(this, str, onAppInfoResponse);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void removePlugins() {
    }

    public /* synthetic */ void requestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
        IWebFragmentController.CC.$default$requestAppInfo(this, str, onAppInfoResponse);
    }

    public /* synthetic */ void setMenuIcons(List<Map> list) {
        IWebBizOperation.CC.$default$setMenuIcons(this, list);
    }

    public /* synthetic */ void setNavigationBarTextStyle() {
        IWebFragmentController.CC.$default$setNavigationBarTextStyle(this);
    }

    public /* synthetic */ void setScriptMenuIcons(List<Map> list) {
        IWebFragmentController.CC.$default$setScriptMenuIcons(this, list);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setServerPluginNone() {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setStartLoaded(boolean z) {
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void webServerStop() {
    }

    @Override // android.support.p019v4.app.Fragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    @AbstractC0209ag
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f16661x = new File(getContext().getFilesDir().getAbsoluteFile() + "/.temp" + Math.random());
        if (!this.f16661x.exists()) {
            this.f16661x.mkdirs();
        }
        if (this.f16632J == null) {
            this.f16632J = new WACrypto();
        }
        this.f16663z = new WebappLifecycleSubject();
        this.f16663z.onCreate();
    }

    /* renamed from: d */
    protected void m51620d() {
        if (NetUtils.checkProxy(getContext()) != null) {
            Toast.makeText(getContext(), "使用代理将导致连接异常！", 1).show();
        }
        for (int i = 0; i < 10; i++) {
            if (this.f16642V == null) {
                this.f16642V = new C5774a("127.0.0.1", NetUtils.createPort(), this);
                ResourcesLoader.DEFAULTS_HOST = String.format("%s", "127.0.0.1" + C16737c.f52579I + NetUtils.server_port + C5774a.f16803b);
            }
            try {
                this.f16642V.m18177h();
                StringBuilder sb = new StringBuilder();
                sb.append("default server start ");
                sb.append(this.f16642V.m18175j() ? C16398a.f51290X : C2789f.f5748a);
                Logger.m51440i("default_server", sb.toString());
                break;
            } catch (IOException e) {
                this.f16642V = null;
                Logger.m51440i("default_server", e.getLocalizedMessage());
                e.printStackTrace();
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            this.f16643W = new C5789b("127.0.0.1", NetUtils.createPort(), this);
            ResourcesLoader.WORK_HOST = String.format("%s", "127.0.0.1" + C16737c.f52579I + NetUtils.server_port);
            this.f16644X = String.format("%s", "127.0.0.1" + C16737c.f52579I + NetUtils.server_port);
            try {
                this.f16643W.m18177h();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("worker server start ");
                sb2.append(this.f16643W.m18175j() ? C16398a.f51290X : C2789f.f5748a);
                Logger.m51440i("worker_server", sb2.toString());
                return;
            } catch (IOException e2) {
                Logger.m51440i("worker_server", e2.getLocalizedMessage());
                e2.printStackTrace();
            }
        }
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        m51628a();
        m51623b();
        m51621c();
        m51619e();
        this.f16629G = true;
        if (!(this.f16647a == null || this.f16654b == null)) {
            m51618f();
        }
        return this.f16623A;
    }

    /* renamed from: a */
    private void m51628a() {
        Table.setup(getContext());
    }

    /* renamed from: b */
    private void m51623b() {
        this.f16659v = new SoftKeyBoardListener(getActivity());
        this.f16659v.addListener(new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() { // from class: com.gen.mh.webapps.WebViewLaunchFragment.1
            @Override // com.gen.p172mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardShow(int i) {
                if (WebViewLaunchFragment.this.f16638Q) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) WebViewLaunchFragment.this.getContentView().getLayoutParams();
                    marginLayoutParams.setMargins(0, 0, 0, i);
                    WebViewLaunchFragment.this.getContentView().setLayoutParams(marginLayoutParams);
                    WebViewLaunchFragment.this.getContentView().requestLayout();
                }
            }

            @Override // com.gen.p172mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardHide(int i) {
                if (WebViewLaunchFragment.this.f16638Q) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) WebViewLaunchFragment.this.getContentView().getLayoutParams();
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                    WebViewLaunchFragment.this.getContentView().setLayoutParams(marginLayoutParams);
                    WebViewLaunchFragment.this.getContentView().requestLayout();
                }
            }
        });
    }

    /* renamed from: c */
    private void m51621c() {
        this.f16658u = new Handler(Looper.getMainLooper());
    }

    /* renamed from: e */
    private View m51619e() {
        this.f16623A = new FrameLayout(getContext());
        this.f16623A.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f16624B = new LinearLayout(getContext());
        if (Build.VERSION.SDK_INT >= 17) {
            this.f16624B.setId(View.generateViewId());
        } else {
            LinearLayout linearLayout = this.f16624B;
            int i = f16621N;
            f16621N = i + 1;
            linearLayout.setId(i);
        }
        this.f16624B.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f16624B.setOrientation(1);
        this.f16625C = new FrameLayout(getContext());
        this.f16623A.addView(this.f16625C);
        this.f16623A.addView(this.f16624B);
        this.f16626D = new FrameLayout(getContext());
        this.f16623A.addView(this.f16626D);
        this.f16627E = new RelativeLayout(getContext());
        this.f16627E.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f16623A.addView(this.f16627E);
        return this.f16623A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m51618f() {
        if (!this.f16630H) {
            m51620d();
            if (this.f16646Z.get()) {
                Logger.m51443e("load online");
                this.f16651ad.ready2Load("web", this.f16649ab, null);
                return;
            }
            this.f16628F = new ResourcesLoader(new File(this.f16647a), this.f16632J);
            this.f16628F.setControllerProvider(this.f16651ad);
            this.f16635M = this.f16628F.typeFor(new File(this.f16654b));
            ResourcesLoader.ResourceType resourceType = this.f16635M;
            if (resourceType != null) {
                resourceType.checkLoad();
                this.f16630H = true;
                return;
            }
            mo51622b(LoadErrorInfo.UNKNOWN_TYPE);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo51624a(Map map) {
        this.f16648aa = map;
        this.f16636O.mo51558a(map);
        if (getActivity() != null) {
            HashMap hashMap = (HashMap) Utils.launchSettings(getActivity(), this.f16654b).get("launchOptions");
            ResourcesLoader.ResourceType resourceType = this.f16635M;
            hashMap.put("appType", resourceType == null ? "online" : resourceType.getType());
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void processConfigs() {
        mo51624a(this.f16648aa);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public Map getWindowConfig() {
        if (this.f16648aa == null) {
            this.f16648aa = new HashMap();
        }
        return (Map) this.f16648aa.get("window");
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setWorkPath(String str) {
        if (this.f16646Z.get()) {
            this.f16649ab = str;
            Logger.m51442e("onlineUrl", this.f16649ab);
            try {
                URL url = new URL(str);
                if (url.getPath() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(url.getHost());
                    sb.append(C16737c.f52579I);
                    sb.append(url.getPort() == -1 ? url.getDefaultPort() : url.getPort());
                    String sb2 = sb.toString();
                    String encode = MD5Utils.encode(sb2);
                    Logger.m51443e(sb2);
                    str = getContext().getFilesDir().getAbsolutePath() + "/webapps/" + encode;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f16654b = str;
        if (this.f16647a != null && this.f16654b != null && this.f16629G) {
            this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapps.WebViewLaunchFragment.3
                @Override // java.lang.Runnable
                public void run() {
                    WebViewLaunchFragment.this.m51618f();
                }
            });
        }
    }

    public void setDefaultsPath(String str) {
        this.f16647a = str;
        if (this.f16647a != null && this.f16654b != null && this.f16629G) {
            this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapps.WebViewLaunchFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    WebViewLaunchFragment.this.m51618f();
                }
            });
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f16657t = context;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        List<ActivityResultListener> list = this.f16655c;
        if (list != null) {
            Iterator<ActivityResultListener> it2 = list.iterator();
            while (it2.hasNext() && !it2.next().onSdkActivityResult(i, i2, intent)) {
            }
        }
    }

    @Override // android.support.p019v4.app.Fragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    @AbstractC0209ag
    public Context getContext() {
        if (super.getContext() != null) {
            return super.getContext();
        }
        Context context = this.f16657t;
        return context != null ? context : getBaseContext();
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBaseOperation
    public <T extends Unity> void registerUnity(Class<T> cls, String str) {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            aVar.mo51572b(cls, str);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            aVar.executeEvent(str, obj, jSResponseListener);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBaseOperation
    public <T extends NativeViewPlugin.NativeView> void registerNativeView(Class<T> cls, String str) {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            aVar.mo51573a(cls, str);
        }
    }

    public void initWorkPlugin(Hashtable<String, Plugin> hashtable, Plugin.AbstractC5680a aVar, String str) {
        AbstractC5726a aVar2 = this.f16636O;
        if (aVar2 != null) {
            aVar2.mo51526a(hashtable, aVar, str);
        }
    }

    public void initializerUnitObject() {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            aVar.mo51568i();
        }
    }

    public void initializerPlugins() {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            aVar.mo51544j();
        }
    }

    public void initWorkUnity(String str) {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            aVar.mo51540o();
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBaseOperation
    public void registerWorkerPlugin(Plugin plugin, Hashtable<String, Plugin> hashtable, Plugin.AbstractC5680a aVar) {
        AbstractC5726a aVar2 = this.f16636O;
        if (aVar2 != null) {
            aVar2.mo51576a(plugin, hashtable, aVar);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBaseOperation
    public void registerObject(Unity unity, String str) {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            aVar.mo51574a(unity, str);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBaseOperation
    public NativeViewPlugin getWorkerNativeViewPlugin() {
        AbstractC5726a aVar = this.f16636O;
        if (aVar == null) {
            return null;
        }
        aVar.mo51571c();
        return null;
    }

    public C5815a getWorkerUnityPlugin() {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            return aVar.mo51570d();
        }
        return null;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    /* renamed from: close */
    public void m51613k() {
        if (!this.f16645Y || this.f16653af) {
            AbstractC5726a aVar = this.f16636O;
            if (aVar != null) {
                for (String str : aVar.mo51549f().keySet()) {
                    try {
                        this.f16636O.mo51549f().get(str).unload();
                    } catch (Exception unused) {
                    }
                }
            }
            this.f16661x.deleteOnExit();
            if (this.f16660w != null) {
                this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapps.-$$Lambda$WebViewLaunchFragment$N6UG5usotdg2jt-T8TCpRJ5EnW4
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebViewLaunchFragment.this.m51614j();
                    }
                });
                return;
            }
            return;
        }
        AbstractC5726a aVar2 = this.f16636O;
        if (aVar2 instanceof AppContainerImpl) {
            this.f16645Y = false;
            aVar2.mo51567m();
            m51613k();
            return;
        }
        if (this.f16646Z.get()) {
            this.f16645Y = false;
            this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapps.-$$Lambda$WebViewLaunchFragment$eOFl_ZQ2GDY-0nrVUl0zzq0s_e8
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewLaunchFragment.this.m51613k();
                }
            });
        }
        executeEvent(C2812j.f5821o, null, new JSResponseListener() { // from class: com.gen.mh.webapps.WebViewLaunchFragment.5
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                WebViewLaunchFragment webViewLaunchFragment = WebViewLaunchFragment.this;
                webViewLaunchFragment.f16645Y = false;
                webViewLaunchFragment.f16658u.post(new Runnable() { // from class: com.gen.mh.webapps.WebViewLaunchFragment.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        WebViewLaunchFragment.this.m51613k();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void m51614j() {
        this.f16660w.onPressed();
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void onBackPressed() {
        if (this.f16645Y) {
            Iterator<BackListener> it2 = this.f16639R.iterator();
            while (it2.hasNext()) {
                if (it2.next().onBackPressed()) {
                    return;
                }
            }
            AbstractC5726a aVar = this.f16636O;
            if (aVar instanceof AppContainerImpl) {
                aVar.mo51542k();
            } else {
                executeEvent("backPressed", null, new JSResponseListener() { // from class: com.gen.mh.webapps.-$$Lambda$WebViewLaunchFragment$wcdoMeUND6g1yzptMV4scdKesmk
                    @Override // com.gen.p172mh.webapps.listener.JSResponseListener
                    public final void onResponse(Object obj) {
                        WebViewLaunchFragment.this.m51626a(obj);
                    }
                });
            }
        } else {
            m51613k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m51626a(Object obj) {
        try {
            if (C2812j.f5821o.equals((String) ((Map) obj).get("action"))) {
                this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapps.-$$Lambda$WebViewLaunchFragment$XaPEHh8t6yQpUyr-Vu3Dn1XtX44
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebViewLaunchFragment.this.m51615i();
                    }
                });
            }
        } catch (Exception unused) {
            this.f16658u.post(new Runnable() { // from class: com.gen.mh.webapps.-$$Lambda$WebViewLaunchFragment$IA6k_ItDNEjchIW0M5hn-HuwhAw
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewLaunchFragment.this.m51616h();
                }
            });
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void registerPlugin(Plugin plugin) {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            aVar.mo51564a(plugin);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getOriginalUrl() {
        AbstractC5726a aVar = this.f16636O;
        if (aVar == null) {
            return "";
        }
        aVar.mo51521l().getOriginalUrl();
        return "";
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public HashMap getInitParams() {
        return this.f16640S;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public NativeViewPlugin getNativeViewPlugin() {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            return aVar.mo51577a();
        }
        return null;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getHostStart() {
        return this.f16644X;
    }

    public C5768g getServerPlugin() {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            return aVar.mo51569e();
        }
        return null;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public ResourcesLoader.ResourceType getResourceType() {
        return this.f16635M;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public RelativeLayout getCoverView() {
        return this.f16627E;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public LinearLayout getWebParentContainer() {
        return this.f16624B;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public FrameLayout getNativeLayer() {
        return this.f16626D;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public FrameLayout getBackgroundNativeLayer() {
        return this.f16625C;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setOnBackPressedListener(OnBackPressedListener onBackPressedListener) {
        this.f16660w = onBackPressedListener;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebDataOperation
    public void setCloseButtonHidden(boolean z) {
        this.f16637P = z;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebDataOperation
    public boolean isCloseButtonHidden() {
        return this.f16637P;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public SoftKeyBoardListener getSoftKeyboardController() {
        return this.f16659v;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getDefaultsPath() {
        return this.f16647a;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getWorkHost() {
        return this.f16641T;
    }

    /* renamed from: g */
    private AppData m51617g() {
        if (this.f16656d == null) {
            this.f16656d = AppData.fromAppID(new File(this.f16654b).getName());
        }
        return this.f16656d;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void loadComplete(int i) {
        if (getActivity() != null) {
            HashMap launchSettings = Utils.launchSettings(getActivity(), this.f16654b);
            launchSettings.put("localStorage", m51617g().getStorageBlobMap());
            launchSettings.put("configs", this.f16635M.configs());
            ((HashMap) launchSettings.get("launchOptions")).put("appType", this.f16635M.getType());
            Enumeration<String> keys = this.f16636O.mo51549f().keys();
            while (keys.hasMoreElements()) {
                this.f16636O.mo51549f().get(keys.nextElement()).ready();
            }
            if (i == 0) {
                m51625a(launchSettings);
            } else if (i == 2) {
                this.f16645Y = true;
                this.f16658u.post(this.f16652ae);
            } else if (i == 1) {
                this.f16645Y = true;
                this.f16658u.post(this.f16652ae);
            }
        }
    }

    /* renamed from: a */
    private void m51625a(HashMap hashMap) {
        executeEvent("ready", hashMap, new JSResponseListener() { // from class: com.gen.mh.webapps.WebViewLaunchFragment.6
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                Logger.m51442e("onLoadPageFinish", "ready2Complete");
            }
        });
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController, com.gen.p172mh.webapps.listener.PageLoadFinishListener
    public void onLoadPageFinish(String str) {
        Logger.m51442e("onLoadPageFinish", "onLoadPageFinish" + this.f16645Y);
        if (!this.f16645Y && this.f16627E.getParent() != null) {
            this.f16645Y = true;
            this.f16658u.post(this.f16652ae);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController, com.gen.p172mh.webapps.listener.PageLoadFinishListener
    public void onLoadPageError(RuntimeException runtimeException) {
        this.f16653af = true;
        if (this.f16627E.getParent() != null) {
            this.f16658u.post(this.f16652ae);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            Log.e("WebView", runtimeException.getMessage());
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public WACrypto getWACrypto() {
        return this.f16632J;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public AppController getAppController() {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            return aVar.mo51539q();
        }
        return null;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getWorkPath() {
        return this.f16654b;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebDataOperation
    public void setLocalDefaults(boolean z) {
        this.f16634L = z;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebDataOperation
    public boolean isLocalDefaults() {
        return this.f16634L;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public File getTempDir() {
        return this.f16661x;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public File getAppFilesDir() {
        if (this.f16662y == null) {
            if (this.f16654b == null || !isAdded()) {
                return null;
            }
            String[] split = this.f16654b.split("/");
            if (split.length > 0) {
                String str = split[split.length - 1];
                this.f16662y = new File(getContext().getFilesDir().toString() + "/webapps.datas/" + str);
                if (!this.f16662y.exists()) {
                    this.f16662y.mkdirs();
                }
            }
        }
        return this.f16662y;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setDefaultsKey(String str) {
        this.f16631I = str;
        if (str != null) {
            currentDefaultKey = str;
        }
        if (this.f16631I == null) {
            this.f16631I = currentDefaultKey;
        }
        this.f16632J.setDefaultKey(str);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public String getAppID() {
        return this.f16633K;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public Handler getHandler() {
        return this.f16658u;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public Plugin findPlugin(String str) {
        if (this.f16636O.mo51549f().containsKey(str)) {
            return this.f16636O.mo51549f().get(str);
        }
        return null;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebDataOperation
    public void setAppID(String str) {
        this.f16633K = str;
        WebViewFragment.currentApkId = str;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebDataOperation
    public void setInitParams(HashMap<String, Object> hashMap) {
        this.f16640S = hashMap;
    }

    public void setWorkKey(String str) {
        this.f16632J.setWorkKey(str);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBizOperation
    public void onScrollerChange(int i, int i2) {
        this.f16663z.onWebScrollerChange(i, i2);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebBizOperation
    public WebEngine getController() {
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            return aVar.mo51521l();
        }
        return null;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public WebappLifecycleSubject getWebappLifecycleSubject() {
        return this.f16663z;
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void addListener(BackListener backListener) {
        if (backListener != null) {
            this.f16639R.add(backListener);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public FrameLayout getContentView() {
        return this.f16623A;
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

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void addResultListeners(ActivityResultListener activityResultListener) {
        if (activityResultListener != null) {
            this.f16655c.add(activityResultListener);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (this.f16657t != null) {
            this.f16657t = null;
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f16636O != null) {
            WebappLifecycleSubject webappLifecycleSubject = this.f16663z;
            if (webappLifecycleSubject != null) {
                webappLifecycleSubject.onDestroy();
            }
            if (this.f16646Z.get()) {
                this.f16632J = null;
            } else {
                this.f16632J.release();
            }
            HashMap hashMap = new HashMap();
            hashMap.put("action", "background");
            executeEvent("window.state", hashMap, null);
            webServerStop();
            for (String str : this.f16636O.mo51549f().keySet()) {
                try {
                    this.f16636O.mo51549f().get(str).unload();
                } catch (Exception unused) {
                }
            }
            if (this.f16636O.mo51521l() != null) {
                this.f16636O.mo51521l().destroy();
            }
            if (!(this.f16658u == null || this.f16636O.mo51523g() == null)) {
                for (Runnable runnable : this.f16636O.mo51523g()) {
                    if (runnable != null) {
                        this.f16658u.removeCallbacks(runnable);
                    }
                }
                this.f16636O.mo51522h();
            }
        }
        removeViews();
    }

    public void removeViews() {
        FrameLayout frameLayout = this.f16626D;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.f16626D = null;
        }
        FrameLayout frameLayout2 = this.f16625C;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
            this.f16625C = null;
        }
        FrameLayout frameLayout3 = this.f16623A;
        if (frameLayout3 != null) {
            frameLayout3.removeAllViews();
            this.f16623A = null;
        }
        RelativeLayout relativeLayout = this.f16627E;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            this.f16627E = null;
        }
        LinearLayout linearLayout = this.f16624B;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.f16624B = null;
        }
        if (this.f16660w != null) {
            this.f16660w = null;
        }
        SoftKeyBoardListener softKeyBoardListener = this.f16659v;
        if (softKeyBoardListener != null) {
            softKeyBoardListener.release();
            this.f16659v = null;
        }
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            aVar.mo51520p();
            this.f16636O = null;
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            if (aVar.mo51521l() != null) {
                this.f16636O.mo51521l().onResume();
            }
            HashMap hashMap = new HashMap();
            if (!this.isForeground) {
                this.isForeground = true;
                hashMap.put("action", "appear");
            } else {
                hashMap.put("action", DownloadService.f19679d);
            }
            executeEvent("window.state", hashMap, null);
            for (String str : this.f16636O.mo51549f().keySet()) {
                this.f16636O.mo51549f().get(str).onShow();
            }
            this.f16663z.onResume();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        AbstractC5726a aVar = this.f16636O;
        if (aVar != null) {
            if (aVar.mo51521l() != null) {
                this.f16636O.mo51521l().onPause();
                if (this.f16638Q) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getContentView().getLayoutParams();
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                    getContentView().setLayoutParams(marginLayoutParams);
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
            for (String str : this.f16636O.mo51549f().keySet()) {
                this.f16636O.mo51549f().get(str).onHide();
            }
            this.f16663z.onPause();
        }
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setRequestedOrientation(int i) {
        if (getActivity() != null) {
            this.f16650ac = i;
            getActivity().setRequestedOrientation(i);
        }
    }

    public void setCurrentRequestedOrientation() {
        if (getActivity() != null) {
            getActivity().setRequestedOrientation(this.f16650ac);
        }
    }

    public void setOnline(boolean z) {
        this.f16646Z.set(z);
    }

    @Override // com.gen.p172mh.webapps.listener.IWebFragmentController
    public boolean isOnline() {
        return this.f16646Z.get();
    }

    public void setOnlineConfig(Map map) {
        this.f16648aa = map;
    }

    public void setOnLineCrypto(WACrypto wACrypto) {
        this.f16632J = wACrypto;
    }

    public void setPageOrientation(int i) {
        this.f16650ac = i;
    }

    public int getPageOrientation() {
        return this.f16650ac;
    }
}
