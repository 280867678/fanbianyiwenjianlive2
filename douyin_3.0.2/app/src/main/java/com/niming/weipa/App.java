package com.niming.weipa;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.bilibili.boxing.BoxingCrop;
import com.bilibili.boxing.BoxingMediaLoader;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.Utils;
import com.lahm.library.EasyProtectorLib;
import com.liulishuo.filedownloader.FileDownloader;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.interceptor.HttpLoggingInterceptor;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.p261e.HttpsUtils;
import com.niming.framework.base_app.BaseApplication;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.app.p269a.EncryptInterceptor;
import com.niming.weipa.app.p269a.FinalInterceptor;
import com.niming.weipa.app.p269a.HeaderInterceptor;
import com.niming.weipa.app.p269a.TokenInterceptor;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p271c.MyExo2PlayerManager;
import com.niming.weipa.p271c.MyExoPlayerCacheManager;
import com.niming.weipa.p274ui.lock.GesturePasswordActivityLifecycle;
import com.niming.weipa.utils.BiliIBoxingCrop;
import com.niming.weipa.utils.BiliIBoxingLoader;
import com.niming.weipa.utils.CustomizedExceptionHandler;
import com.niming.weipa.utils.L;
import com.niming.weipa.utils.MyFileDownloadUrlConnection;
import com.shuyu.gsyvideoplayer.p292b.CacheFactory;
import com.shuyu.gsyvideoplayer.p295e.PlayerFactory;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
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
    public static App f26814a;

    /* renamed from: b */
    public HashMap<String, Integer> f26815b = new HashMap<>();

    /* renamed from: c */
    public ArrayList<VideoInfo> f26816c = new ArrayList<>();

    /* renamed from: d */
    public boolean f26817d = false;

    /* renamed from: e */
    private OkHttpClient.C6519a f26818e;

    /* renamed from: a */
    public boolean m9183a(Context context) {
        try {
            String a = m9182a(context.getApplicationContext(), Process.myPid());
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
    public String m9182a(Context context, int i) {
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
        f26814a = this;
        if (m9183a(this)) {
            Utils.m27423a((Application) this);
            m9181b();
            m9179d();
            PlayerFactory.m5623a(MyExo2PlayerManager.class);
            CacheFactory.m5725a(MyExoPlayerCacheManager.class);
            if (TextUtils.equals("release", "staging") || TextUtils.equals("release", "debug")) {
                Debuger.m5580a();
            }
            registerActivityLifecycleCallbacks(new GesturePasswordActivityLifecycle());
            FileDownloader.m10976a((Application) this).m11071a(new MyFileDownloadUrlConnection.C5521b(new MyFileDownloadUrlConnection.C5520a().m6372b(15000).m6375a(15000))).m11074a();
            Thread.setDefaultUncaughtExceptionHandler(new CustomizedExceptionHandler());
            EasyProtectorLib.m12173c();
            BoxingMediaLoader.m28029a().m28026a(new BiliIBoxingLoader());
            BoxingCrop.m28035a().m28032a(new BiliIBoxingCrop());
            m9180c();
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        LogUtils.m27671b("onTrimMemory level = " + i);
        if (i == 20) {
            GlideApp.m9645b(this).m25497g();
        }
        GlideApp.m9645b(this).onTrimMemory(i);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        LogUtils.m27671b("onLowMemory");
        GlideApp.m9645b(this).onLowMemory();
    }

    /* renamed from: c */
    private void m9180c() {
        WebViewCacheInterceptor.C6558a aVar = new WebViewCacheInterceptor.C6558a(this);
        File file = new File(getCacheDir(), "cache_path_name");
        L.m6387a("cache_path_name", "cache_path_name = " + file);
        aVar.m532a(file).m533a(104857600L).m519c(20L).m522b(20L).m528a(CacheType.FORCE);
        WebViewCacheInterceptorInst.m504d().m505a(aVar);
    }

    /* renamed from: b */
    public void m9181b() {
        LogUtils.m27671b(LogUtils.m27701a().m27638a(TextUtils.equals("release", "staging")).m27633b(TextUtils.equals("release", "staging")).m27639a((String) null).m27628c(true).m27625d(false).m27634b("").m27629c("").m27622e(true).m27620f(true).m27643a(2).m27636b(2).m27631c(1).m27626d(0).toString());
    }

    /* renamed from: a */
    public void m9184a(int i) {
        this.f26818e.m843b(i, TimeUnit.MILLISECONDS);
        OkGo.m10376a().m10373a(m9711a()).m10367a(this.f26818e.m837c());
        int b = OkGo.m10376a().m10360d().m906b();
        LogUtils.m27672b("ttttttttt", "connectTimeoutMillis = " + b);
    }

    /* renamed from: d */
    private void m9179d() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put(HttpHeaders.HEAD_KEY_USER_AGENT, "Mozilla/5.0 (Linux; U; Android 2.1; en-us; Nexus One Build/ERD62) AppleDart/530.17 (KHTML, like Gecko) Version/4.0 Mobile Safari/530.17");
        try {
            this.f26818e = new OkHttpClient.C6519a();
            this.f26818e.m836c(30000L, TimeUnit.MILLISECONDS);
            this.f26818e.m833d(30000L, TimeUnit.MILLISECONDS);
            this.f26818e.m843b(30000L, TimeUnit.MILLISECONDS);
            HttpsUtils.C4632a a = HttpsUtils.m10221a();
            this.f26818e.m857a(a.f26167a, a.f26168b);
            this.f26818e.m846a(new HeaderInterceptor());
            this.f26818e.m846a(new EncryptInterceptor());
            this.f26818e.m846a(new FinalInterceptor());
            this.f26818e.m846a(new TokenInterceptor());
            if (TextUtils.equals("release", "staging")) {
                HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor("xporn");
                httpLoggingInterceptor.m10125a(HttpLoggingInterceptor.Level.BODY);
                httpLoggingInterceptor.m10123a(Level.WARNING);
                this.f26818e.m846a(httpLoggingInterceptor);
            }
            if (!"release".equals("staging")) {
                this.f26818e.m863a(new ProxySelector() { // from class: com.niming.weipa.App.1
                    @Override // java.net.ProxySelector
                    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
                    }

                    @Override // java.net.ProxySelector
                    public List<Proxy> select(URI uri) {
                        return Collections.singletonList(Proxy.NO_PROXY);
                    }
                });
            }
            OkGo.m10376a().m10373a((Application) this).m10367a(this.f26818e.m837c()).m10372a(CacheMode.NO_CACHE).m10374a(-1L).m10375a(0).m10371a(httpHeaders);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
