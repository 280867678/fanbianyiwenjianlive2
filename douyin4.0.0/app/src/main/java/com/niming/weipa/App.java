package com.niming.weipa;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.bilibili.boxing.BoxingCrop;
import com.bilibili.boxing.BoxingMediaLoader;
import com.blankj.utilcode.util.C1973bg;
import com.blankj.utilcode.util.LogUtils;
import com.lahm.library.EasyProtectorLib;
import com.liulishuo.filedownloader.FileDownloader;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.interceptor.HttpLoggingInterceptor;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.p285e.HttpsUtils;
import com.niming.framework.base_app.BaseApplication;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.app.p293a.EncryptInterceptor;
import com.niming.weipa.app.p293a.FinalInterceptor;
import com.niming.weipa.app.p293a.HeaderInterceptor;
import com.niming.weipa.app.p293a.TokenInterceptor;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p295c.MyExo2PlayerManager;
import com.niming.weipa.p295c.MyExoPlayerCacheManager;
import com.niming.weipa.p298ui.lock.GesturePasswordActivityLifecycle;
import com.niming.weipa.utils.BiliIBoxingCrop;
import com.niming.weipa.utils.BiliIBoxingLoader;
import com.niming.weipa.utils.CustomizedExceptionHandler;
import com.niming.weipa.utils.L;
import com.niming.weipa.utils.MyFileDownloadUrlConnection;
import com.shuyu.gsyvideoplayer.p321b.CacheFactory;
import com.shuyu.gsyvideoplayer.p324e.PlayerFactory;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import java.io.File;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import okhttp3.OkHttpClient;
import ren.yale.android.cachewebviewlib.CacheType;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptor;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

/* loaded from: classes2.dex */
public class App extends BaseApplication {

    /* renamed from: a */
    public static App f29049a;

    /* renamed from: b */
    public HashMap<String, Integer> f29050b = new HashMap<>();

    /* renamed from: c */
    public ArrayList<VideoInfo> f29051c = new ArrayList<>();

    /* renamed from: d */
    public boolean f29052d = false;

    /* renamed from: e */
    private OkHttpClient.C7587a f29053e;

    /* renamed from: a */
    public boolean m11539a(Context context) {
        try {
            String a = m11538a(context.getApplicationContext(), Process.myPid());
            if (TextUtils.isEmpty(a)) {
                return true;
            }
            return context.getPackageName().equalsIgnoreCase(a);
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* renamed from: a */
    public String m11538a(Context context, int i) {
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == i) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    @Override // com.niming.framework.base_app.BaseApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        f29049a = this;
        if (m11539a(this)) {
            C1973bg.m29991a(this);
            m11537b();
            m11535d();
            PlayerFactory.m5544a(MyExo2PlayerManager.class);
            CacheFactory.m5646a(MyExoPlayerCacheManager.class);
            if (TextUtils.equals("release", "staging") || TextUtils.equals("release", "debug")) {
                Debuger.m5501a();
            }
            registerActivityLifecycleCallbacks(new GesturePasswordActivityLifecycle());
            FileDownloader.m13378a((Application) this).m13473a(new MyFileDownloadUrlConnection.C6565b(new MyFileDownloadUrlConnection.C6564a().m6409b(15000).m6412a(15000))).m13476a();
            Thread.setDefaultUncaughtExceptionHandler(new CustomizedExceptionHandler());
            EasyProtectorLib.m14549c();
            BoxingMediaLoader.m31879a().m31876a(new BiliIBoxingLoader());
            BoxingCrop.m31885a().m31882a(new BiliIBoxingCrop());
            m11536c();
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        LogUtils.m31413b("onTrimMemory level = " + i);
        if (i == 20) {
            GlideApp.m12025b(this).m28630g();
        }
        GlideApp.m12025b(this).onTrimMemory(i);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        LogUtils.m31413b("onLowMemory");
        GlideApp.m12025b(this).onLowMemory();
    }

    /* renamed from: c */
    private void m11536c() {
        WebViewCacheInterceptor.C7626a aVar = new WebViewCacheInterceptor.C7626a(this);
        File file = new File(getCacheDir(), "cache_path_name");
        L.m6439a("cache_path_name", "cache_path_name = " + file);
        aVar.m532a(file).m533a(104857600L).m519c(20L).m522b(20L).m528a(CacheType.NORMAL);
        WebViewCacheInterceptorInst.m504d().m505a(aVar);
    }

    /* renamed from: b */
    public void m11537b() {
        LogUtils.m31413b(LogUtils.m31442a().m31378a(TextUtils.equals("release", "staging")).m31373b(TextUtils.equals("release", "staging")).m31379a((String) null).m31368c(true).m31363d(false).m31374b("").m31369c("").m31360e(true).m31358f(true).m31384a(2).m31376b(2).m31371c(1).m31366d(0).toString());
    }

    /* renamed from: a */
    public void m11540a(int i) {
        this.f29053e.m843b(i, TimeUnit.MILLISECONDS);
        OkGo.m12789a().m12786a(m12094a()).m12780a(this.f29053e.m837c());
        int b = OkGo.m12789a().m12773d().m906b();
        LogUtils.m31414b("ttttttttt", "connectTimeoutMillis = " + b);
    }

    /* renamed from: d */
    private void m11535d() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put(HttpHeaders.HEAD_KEY_USER_AGENT, "Mozilla/5.0 (Linux; U; Android 2.1; en-us; Nexus One Build/ERD62) AppleDart/530.17 (KHTML, like Gecko) Version/4.0 Mobile Safari/530.17");
        try {
            this.f29053e = new OkHttpClient.C7587a();
            this.f29053e.m836c(30000L, TimeUnit.MILLISECONDS);
            this.f29053e.m833d(30000L, TimeUnit.MILLISECONDS);
            this.f29053e.m843b(30000L, TimeUnit.MILLISECONDS);
            HttpsUtils.C5021a a = HttpsUtils.m12634a();
            this.f29053e.m857a(a.f28351a, a.f28352b);
            this.f29053e.m846a(new HeaderInterceptor());
            this.f29053e.m846a(new EncryptInterceptor());
            this.f29053e.m846a(new FinalInterceptor());
            this.f29053e.m846a(new TokenInterceptor());
            if (TextUtils.equals("release", "staging")) {
                HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor("xporn");
                httpLoggingInterceptor.m12537a(HttpLoggingInterceptor.Level.BODY);
                httpLoggingInterceptor.m12535a(Level.WARNING);
                this.f29053e.m846a(httpLoggingInterceptor);
            }
            if (!"release".equals("staging")) {
                this.f29053e.m863a(new ProxySelector() { // from class: com.niming.weipa.App.1
                    @Override // java.net.ProxySelector
                    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
                    }

                    @Override // java.net.ProxySelector
                    public List<Proxy> select(URI uri) {
                        return Collections.singletonList(Proxy.NO_PROXY);
                    }
                });
            }
            OkGo.m12789a().m12786a((Application) this).m12780a(this.f29053e.m837c()).m12785a(CacheMode.NO_CACHE).m12787a(-1L).m12788a(0).m12784a(httpHeaders);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
