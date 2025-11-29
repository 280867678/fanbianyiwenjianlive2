package com.wasai.apk.base;

import android.app.Activity;
import android.app.Application;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.http.HttpResponseCache;
import android.os.Build;
import android.os.Bundle;
import android.support.multidex.MultiDex;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import cn.tillusory.sdk.TiSDK;
import com.p265d.p266a.p268b.PackerNg;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMSdkConfig;
import com.tencent.qcloud.tim.uikit.TUIKit;
import com.wasai.agora.p425a.PreprocessorFaceUnity;
import com.wasai.apk.R;
import com.wasai.apk.activity.PhoneLoginActivity;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.bean.UserCenterBean;
import com.wasai.apk.bean.VipInfoBean;
import com.wasai.apk.log.C6080Ls;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ActivityRegister;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.NasiBugly;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p435im.ConfigHelper;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.FloatingManagerOne;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.socket.ConnectHelper;
import com.wasai.apk.socket.ConnectService;
import com.wasai.apk.socket.WakeupService;
import com.wasai.openlive.p441a.AgoraEventHandler;
import com.wasai.openlive.p441a.EngineConfig;
import com.wasai.openlive.p441a.EventHandler;
import com.wasai.openlive.p442b.StatsManager;
import com.wasai.openlive.p443c.C6167b;
import com.wasai.openlive.p443c.PrefManager;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p459c.C6807a;
import io.agora.capture.video.camera.CameraVideoManager;
import io.agora.rtc.RtcEngine;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p054c.Call;
import p054c.OkHttpClient;

/* loaded from: classes2.dex */
public class AppManager extends Application {

    /* renamed from: c */
    public static boolean f22022c = false;

    /* renamed from: e */
    private static AppManager f22023e;

    /* renamed from: b */
    public long f22025b;

    /* renamed from: d */
    private ChatUserInfo f22026d;

    /* renamed from: i */
    private ActivityObserve f22030i;

    /* renamed from: j */
    private String f22031j;

    /* renamed from: k */
    private RtcEngine f22032k;

    /* renamed from: o */
    private CameraVideoManager f22036o;

    /* renamed from: f */
    private boolean f22027f = false;

    /* renamed from: g */
    private boolean f22028g = false;

    /* renamed from: h */
    private boolean f22029h = false;

    /* renamed from: a */
    public String f22024a = "";

    /* renamed from: l */
    private EngineConfig f22033l = new EngineConfig();

    /* renamed from: m */
    private AgoraEventHandler f22034m = new AgoraEventHandler();

    /* renamed from: n */
    private StatsManager f22035n = new StatsManager();

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.m24930a(context);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f22023e = this;
        C6080Ls.init(this);
        NasiBugly.m4380a(this);
        m4481p();
        C6807a.C6810b a = C6807a.m370a(null, null, null);
        OkHttpUtils.m394a(new OkHttpClient().m20929y().m20912a(a.f26166a, a.f26167b).m20916a(10L, TimeUnit.SECONDS).m20910b(10L, TimeUnit.SECONDS).m20908c(10L, TimeUnit.SECONDS).m20917a());
        ActivityRegister.m4468a();
        ActivityObserve aVar = new ActivityObserve();
        this.f22030i = aVar;
        registerActivityLifecycleCallbacks(aVar);
        JPushInterface.setDebugMode(false);
        JPushInterface.init(this);
        m4479r();
        m4478s();
        this.f22031j = SharedPreferenceHelper.m4356a();
        try {
            this.f22032k = RtcEngine.create(getApplicationContext(), getString(R.string.private_app_id), this.f22034m);
            this.f22032k.setLogFile(C6167b.m3268a(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
        m4480q();
        m4482o();
        registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.wasai.apk.base.AppManager.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                C6080Ls.log(activity.toString());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                C6080Ls.log(activity.toString());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                C6080Ls.log(activity.toString());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                C6080Ls.log(activity.toString());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                C6080Ls.log(activity.toString());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                C6080Ls.log(activity.toString());
            }
        });
    }

    /* renamed from: o */
    private void m4482o() {
        if (SharedPreferenceHelper.m4333e()) {
            try {
                m4501a(null, false);
                SharedPreferenceHelper.m4330e((Context) this, false);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: p */
    private void m4481p() {
        Context applicationContext = getApplicationContext();
        TiSDK.initSDK("6d73725e13db4711b62e76c97215320e", this);
        TiSDK.setLog(false);
        this.f22036o = new CameraVideoManager(applicationContext, new PreprocessorFaceUnity(applicationContext));
    }

    /* renamed from: q */
    private void m4480q() {
        SharedPreferences a = PrefManager.m3267a(getApplicationContext());
        this.f22033l.m3329a(a.getInt("pref_profile_index", 2));
        boolean z = a.getBoolean("pref_enable_stats", false);
        this.f22033l.m3328a(z);
        this.f22035n.m3276a(z);
        this.f22033l.m3326b(a.getInt("pref_mirror_local", 0));
        this.f22033l.m3324c(a.getInt("pref_mirror_remote", 0));
        this.f22033l.m3322d(a.getInt("pref_mirror_encode", 0));
    }

    /* renamed from: a */
    public EngineConfig m4506a() {
        return this.f22033l;
    }

    /* renamed from: b */
    public RtcEngine m4499b() {
        return this.f22032k;
    }

    /* renamed from: c */
    public StatsManager m4495c() {
        return this.f22035n;
    }

    /* renamed from: a */
    public void m4503a(EventHandler cVar) {
        this.f22034m.m3332a(cVar);
    }

    /* renamed from: b */
    public void m4497b(EventHandler cVar) {
        this.f22034m.m3331b(cVar);
    }

    /* renamed from: d */
    public CameraVideoManager m4493d() {
        return this.f22036o;
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        RtcEngine.destroy();
    }

    /* renamed from: e */
    public final String m4492e() {
        String a = PackerNg.m10256a(this);
        return TextUtils.isEmpty(a) ? "" : a;
    }

    /* renamed from: r */
    private void m4479r() {
        TUIKit.init(this, 1400618732, new ConfigHelper().m3948a());
        TIMSdkConfig tIMSdkConfig = new TIMSdkConfig(1400618732);
        tIMSdkConfig.enableLogPrint(true);
        TIMManager.getInstance().init(getApplicationContext(), tIMSdkConfig);
    }

    /* renamed from: s */
    private void m4478s() {
        try {
            HttpResponseCache.install(new File(getCacheDir(), "http"), 134217728L);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    public ChatUserInfo m4491f() {
        ChatUserInfo chatUserInfo = this.f22026d;
        return chatUserInfo != null ? chatUserInfo : SharedPreferenceHelper.m4355a(getApplicationContext());
    }

    /* renamed from: g */
    public final String m4490g() {
        return this.f22031j;
    }

    /* renamed from: a */
    public final void m4502a(String str) {
        this.f22031j = str;
    }

    /* renamed from: a */
    public void m4505a(ChatUserInfo chatUserInfo) {
        if (chatUserInfo != null) {
            NasiBugly.m4379a("userId", chatUserInfo.t_id + "");
        }
        this.f22026d = chatUserInfo;
    }

    /* renamed from: h */
    public static AppManager m4489h() {
        return f22023e;
    }

    /* renamed from: a */
    public void m4500a(boolean z) {
        this.f22027f = z;
    }

    /* renamed from: i */
    public boolean m4488i() {
        return this.f22027f;
    }

    /* renamed from: b */
    public void m4496b(boolean z) {
        this.f22028g = z;
    }

    /* renamed from: j */
    public boolean m4487j() {
        return this.f22028g;
    }

    /* renamed from: k */
    public boolean m4486k() {
        return this.f22029h;
    }

    /* renamed from: c */
    public void m4494c(boolean z) {
        this.f22029h = z;
    }

    /* renamed from: a */
    public final synchronized void m4501a(String str, boolean z) {
        Intent intent;
        if (m4489h().m4491f().t_id != 0) {
            try {
                this.f22030i.m4470a();
                ConnectHelper.get().onDestroy();
                FloatingManagerOne.m3858a();
                HashMap hashMap = new HashMap();
                hashMap.put("userId", Integer.valueOf(m4491f().t_id));
                OkHttpUtils.m387e().m380a(ChatApi.f21820ap).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.base.AppManager.2
                    /* renamed from: a */
                    public void onResponse(BaseResponse baseResponse, int i) {
                        if (baseResponse != null && baseResponse.m_istatus == 1) {
                            C6047k.m3851a("登出服务器成功");
                        }
                    }
                });
                m4489h().m4505a((ChatUserInfo) null);
                ChatUserInfo chatUserInfo = new ChatUserInfo();
                chatUserInfo.t_sex = 2;
                chatUserInfo.t_id = 0;
                SharedPreferenceHelper.m4352a(getApplicationContext(), chatUserInfo);
                TIMManager.getInstance().logout(new TIMCallBack() { // from class: com.wasai.apk.base.AppManager.3
                    @Override // com.tencent.imsdk.TIMCallBack
                    public void onError(int i, String str2) {
                        C6047k.m3851a("TIM logout failed. code: " + i + " errmsg: " + str2);
                    }

                    @Override // com.tencent.imsdk.TIMCallBack
                    public void onSuccess() {
                        C6047k.m3851a("TIM 登出成功");
                    }
                });
                JPushInterface.stopPush(this);
                intent = new Intent(getApplicationContext(), PhoneLoginActivity.class);
                intent.setFlags(268468224);
                intent.putExtra("been_close", z);
                if (!TextUtils.isEmpty(str)) {
                    intent.putExtra("been_close_des", str);
                }
            } catch (Exception e) {
                e.printStackTrace();
                intent = new Intent(getApplicationContext(), PhoneLoginActivity.class);
                intent.setFlags(268468224);
                intent.putExtra("been_close", z);
                if (!TextUtils.isEmpty(str)) {
                    intent.putExtra("been_close_des", str);
                }
            }
            startActivity(intent);
        }
    }

    /* renamed from: l */
    public final void m4485l() {
        m4498b(new OnCommonListener<UserCenterBean>() { // from class: com.wasai.apk.base.AppManager.4
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo3663a(UserCenterBean userCenterBean) {
                if (userCenterBean != null) {
                    IMHelper.m4417a(userCenterBean.nickName, userCenterBean.handImg);
                }
            }
        });
    }

    /* renamed from: a */
    public final void m4504a(final OnCommonListener<VipInfoBean> aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21901cQ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<VipInfoBean>>() { // from class: com.wasai.apk.base.AppManager.5
            /* renamed from: a */
            public void onResponse(BaseResponse<VipInfoBean> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1 && baseResponse.m_object != null) {
                    SharedPreferenceHelper.m4353a(AppManager.m4489h(), baseResponse.m_object.t_is_vip, baseResponse.m_object.t_is_svip);
                    aVar.mo3663a(baseResponse.m_object);
                }
            }
        });
    }

    /* renamed from: b */
    public final void m4498b(final OnCommonListener<UserCenterBean> aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21943h).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UserCenterBean>>() { // from class: com.wasai.apk.base.AppManager.6
            /* renamed from: a */
            public void onResponse(BaseResponse<UserCenterBean> baseResponse, int i) {
                UserCenterBean userCenterBean;
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    userCenterBean = null;
                } else {
                    userCenterBean = baseResponse.m_object;
                    SharedPreferenceHelper.m4353a(AppManager.m4489h(), userCenterBean.t_is_vip, userCenterBean.t_is_svip);
                }
                m4473a(userCenterBean);
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                m4473a(null);
            }

            /* renamed from: a */
            private void m4473a(UserCenterBean userCenterBean) {
                OnCommonListener aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo3663a(userCenterBean);
                }
            }
        });
    }

    /* renamed from: m */
    public final void m4484m() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21827aw).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.base.AppManager.7
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    C6047k.m3851a("更新登录时间成功");
                }
            }
        });
    }

    /* renamed from: n */
    public final void m4483n() {
        startService(new Intent(getApplicationContext(), ConnectService.class));
        if (Build.VERSION.SDK_INT >= 21) {
            JobScheduler jobScheduler = (JobScheduler) getSystemService("jobscheduler");
            JobInfo build = new JobInfo.Builder(1, new ComponentName(getPackageName(), WakeupService.class.getName())).setPeriodic(300000L).setRequiredNetworkType(1).build();
            if (jobScheduler != null) {
                jobScheduler.schedule(build);
            }
        }
    }
}
