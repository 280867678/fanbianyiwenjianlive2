package com.fanchen.imovie;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.StrictMode;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.multidex.MultiDex;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.hook.FuckHuaweiLoadedApk;
import com.fanchen.imovie.util.AppUtil;
import com.fanchen.imovie.util.LogUtil;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.hex.specific.config.SpecificConfig;
import com.hex.wanshiwu.base.C4194L;
import com.hex.wanshiwu.delegate.MyAppRequestListener;
import com.hex.wanshiwu.delegate.MyComponentDelegate;
import com.hex.wanshiwu.delegate.MyPhoneInfoDelegate;
import com.hex.wanshiwu.delegate.MyTaskDescriptionDelegate;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.cache.InMemoryRepo;
import com.hex.wanshiwu.v2.nidongde.avfan.player.AVFHlsMediaSource;
import com.hex.wanshiwu.v2.nidongde.avfan.player.AVFHttpDataSource;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.player.FGCustomHlsMediaSource;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.player.FGDefaultHttpDataSource;
import com.hex.wanshiwu.v2.nidongde.lsj.player.LSJHlsMediaSource;
import com.hex.wanshiwu.v2.nidongde.lsj.player.LSJHttpDataSource;
import com.hex.wanshiwu.v2.nidongde.lutube.player.LTCustomHlsMediaSource;
import com.hex.wanshiwu.v2.nidongde.madou.player.MDHlsMediaSource;
import com.hex.wanshiwu.v2.nidongde.p358kh.player.KHCustomHlsMediaSource;
import com.hex.wanshiwu.v2.nidongde.p361ks.player.KSHlsMediaSource;
import com.hex.wanshiwu.v2.nidongde.p361ks.player.KSHttpDataSource;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSHeaderUtil;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.SGRoomDatabase;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.dao.SGDao;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.util.RouterUtil;
import com.hjq.toast.ToastUtils;
import com.lody.virtual.VAConfig;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.stub.VASettings;
import com.lody.virtual.sandxposed.SandXposed;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.WebSettings;
import com.trend.lazyinject.lib.LazyInject;
import io.reactivex.functions.Consumer;
import io.reactivex.plugins.RxJavaPlugins;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import jonathanfinerty.once.Once;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;
import xyz.doikki.videoplayer.exo.ExoMediaPlayerFactory;
import xyz.doikki.videoplayer.player.VideoViewConfig;
import xyz.doikki.videoplayer.player.VideoViewManager;

/* loaded from: classes.dex */
public abstract class AbstractMovieApplication extends Application implements QbSdk.PreInitCallback {

    /* renamed from: a */
    public static AbstractMovieApplication f12651a;
    public static FirebaseAnalytics analyticsInstance;
    public static IMovieAppliction app;

    /* renamed from: b */
    public static Context f12652b;

    /* renamed from: c */
    public static DataSource.Factory f12653c;

    /* renamed from: d */
    public static DataSource.Factory f12654d;

    /* renamed from: e */
    public static DataSource.Factory f12655e;

    /* renamed from: f */
    public static DataSource.Factory f12656f;

    /* renamed from: g */
    public static DataSource.Factory f12657g;

    /* renamed from: h */
    public static DataSource.Factory f12658h;

    /* renamed from: i */
    public static DataSource.Factory f12659i;

    /* renamed from: j */
    public static ExoMediaSourceInterceptListener f12660j;

    /* renamed from: k */
    public static ExoMediaSourceInterceptListener f12661k;

    /* renamed from: l */
    public static ExoMediaSourceInterceptListener f12662l;

    /* renamed from: m */
    public static ExoMediaSourceInterceptListener f12663m;

    /* renamed from: n */
    public static ExoMediaSourceInterceptListener f12664n;

    /* renamed from: o */
    public static ExoMediaSourceInterceptListener f12665o;

    /* renamed from: p */
    public static ExoMediaSourceInterceptListener f12666p;

    /* renamed from: q */
    public List<Activity> f12667q = new ArrayList();

    public static ExoMediaSourceInterceptListener fetchAVFExoMSInterceptorListener() {
        if (f12661k == null) {
            f12661k = new ExoMediaSourceInterceptListener() { // from class: com.fanchen.imovie.AbstractMovieApplication.6
                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public DataSource.Factory getHttpDataSourceFactory(String str, @Nullable TransferListener transferListener, int i, int i2, Map<String, String> map, boolean z) {
                    return null;
                }

                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
                    return new AVFHlsMediaSource.Factory(AbstractMovieApplication.m31627g()).m14176a(Uri.parse(str));
                }
            };
        }
        return f12661k;
    }

    public static ExoMediaSourceInterceptListener fetchFGExoMSInterceptorListener() {
        if (f12664n == null) {
            f12664n = new ExoMediaSourceInterceptListener() { // from class: com.fanchen.imovie.AbstractMovieApplication.4
                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public DataSource.Factory getHttpDataSourceFactory(String str, @Nullable TransferListener transferListener, int i, int i2, Map<String, String> map, boolean z) {
                    return null;
                }

                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
                    return new FGCustomHlsMediaSource.Factory(AbstractMovieApplication.m31626h()).m13691a(Uri.parse(str));
                }
            };
        }
        return f12664n;
    }

    public static ExoMediaSourceInterceptListener fetchKHExoMSInterceptorListener() {
        if (f12660j == null) {
            f12660j = new ExoMediaSourceInterceptListener() { // from class: com.fanchen.imovie.AbstractMovieApplication.2
                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public DataSource.Factory getHttpDataSourceFactory(String str, @Nullable TransferListener transferListener, int i, int i2, Map<String, String> map, boolean z) {
                    return null;
                }

                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
                    return new KHCustomHlsMediaSource.Factory(AbstractMovieApplication.m31625i()).m13156a(Uri.parse(str));
                }
            };
        }
        return f12660j;
    }

    public static ExoMediaSourceInterceptListener fetchKSExoMSInterceptorListener() {
        if (f12666p == null) {
            f12666p = new ExoMediaSourceInterceptListener() { // from class: com.fanchen.imovie.AbstractMovieApplication.7
                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public DataSource.Factory getHttpDataSourceFactory(String str, @Nullable TransferListener transferListener, int i, int i2, Map<String, String> map, boolean z) {
                    return null;
                }

                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
                    return AbstractMovieApplication.fetchKSMediaSource(str);
                }
            };
        }
        return f12666p;
    }

    public static MediaSource fetchKSMediaSource(String str) {
        return new KSHlsMediaSource.Factory(m31624j()).m12900a(Uri.parse(str));
    }

    public static ExoMediaSourceInterceptListener fetchLSJExoMSInterceptorListener() {
        if (f12665o == null) {
            f12665o = new ExoMediaSourceInterceptListener() { // from class: com.fanchen.imovie.AbstractMovieApplication.5
                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public DataSource.Factory getHttpDataSourceFactory(String str, @Nullable TransferListener transferListener, int i, int i2, Map<String, String> map, boolean z) {
                    return null;
                }

                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
                    return new LSJHlsMediaSource.Factory(AbstractMovieApplication.m31623k()).m12544a(Uri.parse(str));
                }
            };
        }
        return f12665o;
    }

    public static ExoMediaSourceInterceptListener fetchLutubeExoMSInterceptorListener() {
        if (f12663m == null) {
            f12663m = new ExoMediaSourceInterceptListener() { // from class: com.fanchen.imovie.AbstractMovieApplication.3
                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public DataSource.Factory getHttpDataSourceFactory(String str, @Nullable TransferListener transferListener, int i, int i2, Map<String, String> map, boolean z) {
                    return null;
                }

                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
                    return new LTCustomHlsMediaSource.Factory(AbstractMovieApplication.m31622l()).m12310a(Uri.parse(str));
                }
            };
        }
        return f12663m;
    }

    public static ExoMediaSourceInterceptListener fetchMDExoMSInterceptorListener() {
        if (f12662l == null) {
            f12662l = new ExoMediaSourceInterceptListener() { // from class: com.fanchen.imovie.AbstractMovieApplication.1
                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public DataSource.Factory getHttpDataSourceFactory(String str, @Nullable TransferListener transferListener, int i, int i2, Map<String, String> map, boolean z) {
                    return null;
                }

                @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
                public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
                    return new MDHlsMediaSource.Factory(AbstractMovieApplication.m31621m()).m12156a(Uri.parse(str));
                }
            };
        }
        return f12662l;
    }

    public static SGDao fetchSGDao() {
        return SGRoomDatabase.f31225n.m11341a(f12652b).mo11325n();
    }

    /* renamed from: g */
    public static DataSource.Factory m31627g() {
        if (f12659i == null) {
            f12659i = new DefaultDataSourceFactory(f12652b, (TransferListener) null, new AVFHttpDataSource.Factory().m14136a(AppConst.AVFConfig.m14676a()));
        }
        return f12659i;
    }

    public static AbstractMovieApplication getApp() {
        return f12651a;
    }

    public static Context getAppContext() {
        AbstractMovieApplication abstractMovieApplication = f12651a;
        if (abstractMovieApplication != null) {
            return abstractMovieApplication.getApplicationContext();
        }
        throw new RuntimeException("APP instance is null");
    }

    public static Context getContext() {
        return f12652b;
    }

    /* renamed from: h */
    public static DataSource.Factory m31626h() {
        if (f12656f == null) {
            f12656f = new DefaultDataSourceFactory(f12652b, (TransferListener) null, new FGDefaultHttpDataSource.Factory().m13650a(Util.m25353a(f12652b, "dd")));
        }
        return f12656f;
    }

    /* renamed from: i */
    public static DataSource.Factory m31625i() {
        if (f12653c == null) {
            Context context = f12652b;
            f12653c = new DefaultDataSourceFactory(context, Util.m25353a(context, "3333"));
        }
        return f12653c;
    }

    /* renamed from: j */
    public static DataSource.Factory m31624j() {
        if (f12658h == null) {
            f12658h = new DefaultDataSourceFactory(f12652b, (TransferListener) null, new KSHttpDataSource.Factory().m12859a("dd"));
        }
        return f12658h;
    }

    /* renamed from: k */
    public static DataSource.Factory m31623k() {
        if (f12657g == null) {
            f12657g = new DefaultDataSourceFactory(f12652b, (TransferListener) null, new LSJHttpDataSource.Factory().m12502a(AppConst.LSJConfig.m14668b()));
        }
        return f12657g;
    }

    /* renamed from: l */
    public static DataSource.Factory m31622l() {
        if (f12655e == null) {
            Context context = f12652b;
            f12655e = new DefaultDataSourceFactory(context, Util.m25353a(context, "lt"));
        }
        return f12655e;
    }

    /* renamed from: m */
    public static DataSource.Factory m31621m() {
        if (f12654d == null) {
            Context context = f12652b;
            f12654d = new DefaultDataSourceFactory(context, Util.m25353a(context, "ExoSourceManager/2.1.0 (Linux;Android 8.1.0) ExoPlayerLib/2.11.3"));
        }
        return f12654d;
    }

    public void addActivity(Activity activity) {
        List<Activity> list = this.f12667q;
        if (list != null) {
            list.add(activity);
        }
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        VAConfig.Name = getString(R.string.app_name);
        MultiDex.m37985d(this);
        SandXposed.init();
        m31616r();
        VASettings.ENABLE_IO_REDIRECT = true;
        VASettings.ENABLE_INNER_SHORTCUT = false;
        try {
            VirtualCore.get().startup(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        f12651a = this;
        f12652b = this;
        analyticsInstance = FirebaseAnalytics.getInstance(this);
    }

    /* renamed from: n */
    public final void m31620n() {
        VideoViewManager.setConfig(VideoViewConfig.newBuilder().setPlayerFactory(ExoMediaPlayerFactory.create()).build());
    }

    /* renamed from: o */
    public final void m31619o() {
        SPRepo S = SPRepo.m9034S();
        if (S.m9032U()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(SpecificConfig.f28508a);
            arrayList.add(SpecificConfig.f28509b);
            S.m9014d(new Gson().m15437a(arrayList));
            S.m9028Y();
        }
        if (S.m9031V()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(SpecificConfig.f28510c);
            arrayList2.add(SpecificConfig.f28511d);
            S.m9008g(new Gson().m15437a(arrayList2));
            S.m9027Z();
        }
    }

    @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
    public void onCoreInitFinished() {
        LogUtil.m31514a(getClass().getSimpleName(), "onCoreInitFinished");
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        InMemoryRepo.m14647c().f29017g = WebSettings.getDefaultUserAgent(this);
        InMemoryRepo.m14647c().f29018h = KSHeaderUtil.m12809a(this);
        m31619o();
        ToastUtils.m8725a((Application) this);
        final VirtualCore virtualCore = VirtualCore.get();
        virtualCore.initialize(new VirtualCore.VirtualInitializer() { // from class: com.fanchen.imovie.AbstractMovieApplication.9
            @Override // com.lody.virtual.client.core.VirtualCore.VirtualInitializer
            public void onMainProcess() {
                AbstractMovieApplication.this.m31618p();
                if (Build.VERSION.SDK_INT >= 24) {
                    StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().build());
                }
                Once.m4444a(AbstractMovieApplication.this);
                AbstractMovieApplication.this.m31620n();
            }

            @Override // com.lody.virtual.client.core.VirtualCore.VirtualInitializer
            public void onServerProcess() {
                virtualCore.setAppRequestListener(new MyAppRequestListener(AbstractMovieApplication.this));
            }

            @Override // com.lody.virtual.client.core.VirtualCore.VirtualInitializer
            public void onVirtualProcess() {
                virtualCore.setComponentDelegate(new MyComponentDelegate());
                virtualCore.setPhoneInfoDelegate(new MyPhoneInfoDelegate());
                virtualCore.setTaskDescriptionDelegate(new MyTaskDescriptionDelegate());
            }
        });
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        if (!AppUtil.m31531d(this)) {
        }
    }

    @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
    public void onViewInitFinished(boolean z) {
        LogUtil.m31514a(getClass().getSimpleName(), "onViewInitFinished");
    }

    /* renamed from: p */
    public final void m31618p() {
        RouterUtil.f28737a = mo31614s();
        FuckHuaweiLoadedApk.m31557a(this);
        m31635a(getApplicationContext(), AppUtil.m31531d(this));
        C4194L.m14955a(this);
        RxJavaPlugins.m4591a(new Consumer<Throwable>() { // from class: com.fanchen.imovie.AbstractMovieApplication.8
            /* renamed from: a */
            public void accept(Throwable th) throws Exception {
                Log.e("RXJava error", "RXJava error", th);
            }
        });
    }

    /* renamed from: q */
    public final void m31617q() {
        QbSdk.initX5Environment(getApplicationContext(), new QbSdk.PreInitCallback() { // from class: com.fanchen.imovie.AbstractMovieApplication.10
            @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
            public void onCoreInitFinished() {
            }

            @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
            public void onViewInitFinished(boolean z) {
            }
        });
    }

    /* renamed from: r */
    public final void m31616r() {
        LazyInject.m7439a(this);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void removeActivity(Activity activity) {
        List<Activity> list = this.f12667q;
        if (list != null) {
            list.remove(activity);
        }
    }

    /* renamed from: s */
    public abstract String mo31614s();

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        try {
            super.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ComponentName startService(Intent intent) {
        try {
            return super.startService(intent);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public final void m31635a(Context context, boolean z) {
        try {
            m31617q();
        } catch (Throwable th) {
            Toast.makeText(this, String.format("应用初始化错误 <%s>", th.toString()), 0).show();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter, str, handler);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle bundle) {
        try {
            super.startActivity(intent, bundle);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
