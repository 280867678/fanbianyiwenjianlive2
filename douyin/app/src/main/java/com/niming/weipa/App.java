package com.niming.weipa;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import c.f.a.h.a;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.g1;
import com.liulishuo.filedownloader.v;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.interceptor.HttpLoggingInterceptor;
import com.lzy.okgo.model.HttpHeaders;
import com.niming.framework.base_app.BaseApplication;
import com.niming.weipa.app.a.b;
import com.niming.weipa.app.a.c;
import com.niming.weipa.app.a.d;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.utils.e;
import com.niming.weipa.utils.m;
import com.niming.weipa.utils.u;
import com.niming.weipa.utils.w;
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
import okhttp3.z;
import ren.yale.android.cachewebviewlib.CacheType;
import ren.yale.android.cachewebviewlib.f;
import ren.yale.android.cachewebviewlib.g;

/* loaded from: classes2.dex */
public class App extends BaseApplication {
    public static App u0;
    public HashMap<String, Integer> q0 = new HashMap<>();
    public ArrayList<VideoInfo> r0 = new ArrayList<>();
    public boolean s0 = false;
    private z.b t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends ProxySelector {
        a() {
        }

        @Override // java.net.ProxySelector
        public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        }

        @Override // java.net.ProxySelector
        public List<Proxy> select(URI uri) {
            return Collections.singletonList(Proxy.NO_PROXY);
        }
    }

    private void c() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put(HttpHeaders.HEAD_KEY_USER_AGENT, "Mozilla/5.0 (Linux; U; Android 2.1; en-us; Nexus One Build/ERD62) AppleDart/530.17 (KHTML, like Gecko) Version/4.0 Mobile Safari/530.17");
        try {
            this.t0 = new z.b();
            this.t0.d(30000L, TimeUnit.MILLISECONDS);
            this.t0.e(30000L, TimeUnit.MILLISECONDS);
            this.t0.b(30000L, TimeUnit.MILLISECONDS);
            a.c a2 = c.f.a.h.a.a();
            this.t0.a(a2.f2824a, a2.f2825b);
            this.t0.a(new c());
            this.t0.a(new com.niming.weipa.app.a.a());
            this.t0.a(new b());
            this.t0.a(new d());
            if (TextUtils.equals("release", "staging")) {
                HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor("xporn");
                httpLoggingInterceptor.a(HttpLoggingInterceptor.Level.BODY);
                httpLoggingInterceptor.a(Level.WARNING);
                this.t0.a(httpLoggingInterceptor);
            }
            this.t0.a(new a());
            c.f.a.b.k().a((Application) this).a(this.t0.a()).a(CacheMode.NO_CACHE).a(-1L).a(0).a(httpHeaders);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void d() {
        f.b bVar = new f.b(this);
        File file = new File(getCacheDir(), "cache_path_name");
        u.a("cache_path_name", "cache_path_name = " + file);
        bVar.a(file).a(104857600L).b(20L).c(20L).a(CacheType.NORMAL);
        g.d().a(bVar);
    }

    public boolean a(Context context) {
        try {
            String a2 = a(context.getApplicationContext(), Process.myPid());
            if (TextUtils.isEmpty(a2)) {
                return true;
            }
            return context.getPackageName().equalsIgnoreCase(a2);
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public void b() {
        LogUtils.b(LogUtils.e().e(TextUtils.equals("release", "staging")).b(TextUtils.equals("release", "staging")).d((String) null).d(true).c(false).a("").c("").a(true).f(true).a(2).b(2).d(1).e(0).toString());
    }

    @Override // com.niming.framework.base_app.BaseApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        u0 = this;
        if (a(this)) {
            g1.a(this);
            b();
            c();
            com.shuyu.gsyvideoplayer.i.c.a(com.niming.weipa.d.c.class);
            com.shuyu.gsyvideoplayer.f.a.a(com.niming.weipa.d.d.class);
            if (TextUtils.equals("release", "staging") || TextUtils.equals("release", "debug")) {
                com.shuyu.gsyvideoplayer.k.c.b();
            }
            registerActivityLifecycleCallbacks(new com.niming.weipa.ui.lock.a());
            v.a((Application) this).a(new w.c(new w.b().a(15000).b(15000))).a();
            Thread.setDefaultUncaughtExceptionHandler(new m());
            com.lahm.library.d.e();
            com.bilibili.boxing.d.c().a(new e());
            com.bilibili.boxing.c.c().a(new com.niming.weipa.utils.d());
            d();
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        LogUtils.b("onLowMemory");
        com.niming.framework.image.a.a(this).onLowMemory();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        LogUtils.b("onTrimMemory level = " + i);
        if (i == 20) {
            com.niming.framework.image.a.a(this).b();
        }
        com.niming.framework.image.a.a(this).onTrimMemory(i);
    }

    public String a(Context context, int i) {
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == i) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    public void a(int i) {
        this.t0.b(i, TimeUnit.MILLISECONDS);
        c.f.a.b.k().a(BaseApplication.a()).a(this.t0.a());
        int g = c.f.a.b.k().i().g();
        LogUtils.b("ttttttttt", "connectTimeoutMillis = " + g);
    }
}
