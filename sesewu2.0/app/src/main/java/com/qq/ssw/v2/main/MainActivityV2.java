package com.qq.ssw.v2.main;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.analytics.AnalyticsHandler;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.api.model.ADResponse;
import com.qq.ssw.v2.api.model.AccountV2Response;
import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.api.model.AppUpdateInfo;
import com.qq.ssw.v2.api.model.Domain;
import com.qq.ssw.v2.api.model.DomainResponse;
import com.qq.ssw.v2.api.model.ReportResponse;
import com.qq.ssw.v2.api.model.SplashAD;
import com.qq.ssw.v2.main.view.NavTabLayout;
import com.qq.ssw.v2.model.account.Account;
import com.qq.ssw6.R;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.UMLHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;
import tencent.p046aq.UpdateDialogFragment;
import tencent.p048as.CompletableFromRunnable;
import tencent.p049at.C0969e;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p081bu.Retrofit;
import tencent.p128dd.ADRefreshEvent;
import tencent.p128dd.RefreshVIPEvent;
import tencent.p159ec.InMemoryRepo;
import tencent.p285id.C2391a;
import tencent.p285id.C2395e;
import tencent.p285id.C2400j;
import tencent.p285id.C2402l;
import tencent.p285id.C2403m;
import tencent.p285id.C2405o;
import tencent.p285id.C2406p;
import tencent.p285id.C2407q;
import tencent.p285id.C2409t;
import tencent.p285id.NavTabFragmentPagerAdapter;
import tencent.p302j.ActivityC2501f;
import tencent.p316jd.HotADDialogFragment;
import tencent.p331js.RxJavaPlugins;
import tencent.p362ks.Schedulers;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p468oa.C4098j;
import tencent.p486os.C4211b;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.SingleSource;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p614t1.AwesomeTwoBtnDialog;
import tencent.p614t1.View$OnClickListenerC5389d;
import tencent.p614t1.View$OnClickListenerC5390e;
import tencent.p640tr.CompositeDisposable;
import tencent.p678v3.DeviceUtil;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p735wt.C6308c;
import tencent.p735wt.Subscribe;
import tencent.p762xp.ADRepo;
import tencent.p762xp.AbstractC6839c;
import tencent.p762xp.AccountRepo;
import tencent.p762xp.SPRepo;
import tencent.p826zr.EmptyCompletableObserver;

/* compiled from: MainActivityV2.kt */
/* renamed from: com.qq.ssw.v2.main.MainActivityV2 */
/* loaded from: classes.dex */
public final class MainActivityV2 extends ActivityC2501f {

    /* renamed from: x */
    public static final /* synthetic */ int f2680x = 0;

    /* renamed from: o */
    public FragmentStateAdapter f2682o;

    /* renamed from: s */
    public int f2686s;

    /* renamed from: n */
    public Map<Integer, View> f2681n = new LinkedHashMap();

    /* renamed from: p */
    public final C4098j f2683p = new C4098j();

    /* renamed from: q */
    public final SPRepo f2684q = SPRepo.m1193e();

    /* renamed from: r */
    public long f2685r = System.currentTimeMillis();

    /* renamed from: t */
    public final String f2687t = "MainActivityV2_TAG";

    /* renamed from: u */
    public final CompositeDisposable f2688u = new CompositeDisposable();

    /* renamed from: v */
    public final InMemoryRepo f2689v = InMemoryRepo.m8890a();

    /* renamed from: w */
    public final AccountRepo f2690w = AccountRepo.m1210d();

    /* renamed from: A */
    public final void m11619A() {
        Account j = AccountRepo.m1210d().m1204j();
        if (j != null && !C5964j.m2157a(j.userName, "") && !C5964j.m2157a(j.password, "")) {
            CompositeDisposable aVar = this.f2688u;
            AppApiService.C1054a aVar2 = AppApiService.f6004a;
            Objects.requireNonNull(aVar2);
            AppApiService dVar = AppApiService.C1054a.f6006b;
            C5964j.m2155c(dVar);
            AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
            String str = j.userName;
            C5964j.m2154d(str, "savedAccount.userName");
            String str2 = j.password;
            C5964j.m2154d(str2, "savedAccount.password");
            aVar.mo1729c(aVar2.m9673a(dVar.m9695a(cVar.m9700b(str, str2, true))).m3709f(new AbstractC5960c() { // from class: tencent.id.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MainActivityV2 mainActivityV2 = MainActivityV2.this;
                    AppApiResponse appApiResponse = (AppApiResponse) obj;
                    int i = MainActivityV2.f2680x;
                    C5964j.m2153e(mainActivityV2, "this$0");
                    if (appApiResponse.getCode() != 200) {
                        Log.d(mainActivityV2.f2687t, "auto login failed ");
                    } else {
                        AccountRepo.m1210d().m1199o((AccountV2Response) appApiResponse.getData());
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.id.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MainActivityV2 mainActivityV2 = MainActivityV2.this;
                    Throwable th = (Throwable) obj;
                    int i = MainActivityV2.f2680x;
                    C5964j.m2153e(mainActivityV2, "this$0");
                    Log.d(mainActivityV2.f2687t, "auto login failed");
                }
            }));
        }
    }

    /* renamed from: B */
    public final void m11618B() {
        CompositeDisposable aVar = this.f2688u;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(aVar2);
        AppApiService dVar = AppApiService.C1054a.f6006b;
        C5964j.m2155c(dVar);
        SingleSource c = dVar.m9679q(AppApiRequestBuilder.f6002a.m9701a()).m3712c(C2391a.f10817a);
        C5964j.m2154d(c, "AppApiService.api!!.repo…    it.data\n            }");
        aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.id.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                MainActivityV2 mainActivityV2 = MainActivityV2.this;
                ReportResponse reportResponse = (ReportResponse) obj;
                int i = MainActivityV2.f2680x;
                C5964j.m2153e(mainActivityV2, "this$0");
                mainActivityV2.f2689v.f8451c = reportResponse.getSwitchTimes();
                mainActivityV2.f2689v.f8454f = reportResponse.getInviteBanner();
                mainActivityV2.f2689v.f8452d = reportResponse.getInviteUrl();
                InMemoryRepo aVar3 = mainActivityV2.f2689v;
                int ifNeedReportVideo = reportResponse.getIfNeedReportVideo();
                aVar3.f8456h = reportResponse.getVideoReportUrl();
                aVar3.f8457i = ifNeedReportVideo;
                AccountRepo bVar = mainActivityV2.f2690w;
                int expired = reportResponse.getExpired();
                bVar.f25580c = expired;
                if (bVar.f25581d == -1) {
                    SPRepo e = SPRepo.m1193e();
                    Integer valueOf = Integer.valueOf(expired);
                    Objects.requireNonNull(e);
                    SharedPreferencesUtil dVar2 = SPRepo.f25592c;
                    dVar2.f6190b.putInt("sp_key_expired_time_v2", valueOf.intValue());
                    dVar2.f6190b.commit();
                }
                SPRepo e2 = SPRepo.m1193e();
                int regAward = reportResponse.getRegAward();
                Objects.requireNonNull(e2);
                SharedPreferencesUtil dVar3 = SPRepo.f25592c;
                dVar3.f6190b.putInt("sp_key_reward_time", regAward);
                dVar3.f6190b.apply();
            }
        }, C2405o.f10831a));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f2685r < 3000) {
            this.f45f.m12547a();
            return;
        }
        this.f2685r = currentTimeMillis;
        AnimatorSetCompat.m2317s0("在按一次退出程序");
    }

    @Override // tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Long b = this.f2684q.m1196b();
        if (b != null && b.longValue() == 0) {
            SPRepo fVar = this.f2684q;
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            Objects.requireNonNull(fVar);
            SharedPreferencesUtil dVar = SPRepo.f25592c;
            dVar.f6190b.putLong("sp_first_enter_main_activity_time", valueOf.longValue());
            dVar.f6190b.apply();
        }
        setContentView(R.layout.activity_main_v2);
        this.f2682o = new NavTabFragmentPagerAdapter(this);
        ViewPager2 viewPager2 = (ViewPager2) m11617z(R.id.mainContainer);
        FragmentStateAdapter fragmentStateAdapter = this.f2682o;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f2682o;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                viewPager2.setUserInputEnabled(false);
                ((NavTabLayout) m11617z(R.id.bottomNavigation)).setOnNavigationItemSelectedListener(new BottomNavigationView.AbstractC0358b() { // from class: tencent.id.r
                    @Override // com.google.android.material.navigation.NavigationBarView.AbstractC0408c
                    /* renamed from: a */
                    public final boolean mo8120a(MenuItem menuItem) {
                        int i;
                        MainActivityV2 mainActivityV2 = MainActivityV2.this;
                        int i2 = MainActivityV2.f2680x;
                        C5964j.m2153e(mainActivityV2, "this$0");
                        C5964j.m2153e(menuItem, "menuItem");
                        switch (menuItem.getItemId()) {
                            case R.drawable.tab_hei_ke_ji_selector /* 2131231262 */:
                                i = 1;
                                break;
                            case R.drawable.tab_mine_selector /* 2131231263 */:
                                i = 2;
                                break;
                            default:
                                i = 0;
                                break;
                        }
                        ((ViewPager2) mainActivityV2.m11617z(R.id.mainContainer)).setCurrentItem(i, false);
                        return true;
                    }
                });
                File externalFilesDir = getExternalFilesDir(null);
                C5964j.m2155c(externalFilesDir);
                InMemoryRepo.m8890a().f8455g = UMLHelper.init(new String[]{externalFilesDir.getPath(), AbstractC6839c.f25583a, AbstractC6839c.f25584b}, AbstractApplicationC3661k.f15444c.getApplicationInfo().publicSourceDir, 510, DeviceUtil.m2851b());
                AppApiService.C1054a aVar = AppApiService.f6004a;
                String a = SPRepo.m1193e().m1197a();
                C5964j.m2154d(a, "getInstance().fetchAvailableDomain()");
                Objects.requireNonNull(aVar);
                C5964j.m2153e(a, "baseUrl");
                Retrofit.C1167b value = AppApiService.C1054a.f6007c.getValue();
                C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
                Retrofit.C1167b bVar = value;
                bVar.m9605a(a);
                AppApiService.C1054a.f6006b = (AppApiService) bVar.m9604b().m9610b(AppApiService.class);
                C6308c.m1725b().m1717j(this);
                List<String> q = XJUtil.m3461q();
                if (((ArrayList) q).size() != 1) {
                    AwesomeTwoBtnDialog jVar = new AwesomeTwoBtnDialog(this);
                    jVar.m3415i("卸载");
                    jVar.m3416h("不用管");
                    jVar.m3422d(false);
                    tencent.p285id.MainActivityV2 sVar = new tencent.p285id.MainActivityV2(this, q);
                    TextView textView = jVar.f20449f;
                    C5964j.m2155c(textView);
                    textView.setOnClickListener(new View$OnClickListenerC5389d(sVar, jVar));
                    C2409t tVar = new C2409t();
                    TextView textView2 = jVar.f20450g;
                    C5964j.m2155c(textView2);
                    textView2.setOnClickListener(new View$OnClickListenerC5390e(tVar, jVar));
                    jVar.m3420f("温馨提示");
                    jVar.m3421e("尊敬的狼友，检测到您系统还装有老版本，\n为了您体验更好，推荐您卸载老版本");
                    jVar.m3419g();
                }
                CompositeDisposable aVar2 = this.f2688u;
                Objects.requireNonNull(aVar);
                AppApiService dVar2 = AppApiService.C1054a.f6006b;
                C5964j.m2155c(dVar2);
                AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
                JSONObject d = cVar.m9698d();
                d.put("page", 3);
                d.put("type", new JSONArray((Collection) C4211b.m5266e("Banner", "Splash", "PopAdvert", "AgentAdvert")));
                SingleSource c = dVar2.m9677s(cVar.m9697e(d)).m3712c(C2406p.f10832a);
                C5964j.m2154d(c, "AppApiService.api!!.fetc…    it.data\n            }");
                aVar2.mo1729c(aVar.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.id.n
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        MainActivityV2 mainActivityV2 = MainActivityV2.this;
                        ADResponse aDResponse = (ADResponse) obj;
                        int i = MainActivityV2.f2680x;
                        C5964j.m2153e(mainActivityV2, "this$0");
                        List<SplashAD> splash = aDResponse.getSplash();
                        boolean z = splash == null || splash.isEmpty();
                        Objects.requireNonNull(mainActivityV2.f2684q);
                        SharedPreferencesUtil dVar3 = SPRepo.f25592c;
                        dVar3.f6190b.putBoolean("sp_key_is_show_splash_ad", Boolean.valueOf(!z).booleanValue());
                        dVar3.f6190b.apply();
                        if (!z) {
                            SPRepo fVar2 = mainActivityV2.f2684q;
                            C5964j.m2155c(splash);
                            Integer valueOf2 = Integer.valueOf(splash.get(0).getDuring());
                            Objects.requireNonNull(fVar2);
                            SharedPreferencesUtil dVar4 = SPRepo.f25592c;
                            dVar4.f6190b.putInt("sp_key_count_down_time", valueOf2.intValue());
                            dVar4.f6190b.apply();
                            SPRepo fVar3 = mainActivityV2.f2684q;
                            String href = splash.get(0).getHref();
                            Objects.requireNonNull(fVar3);
                            SharedPreferencesUtil dVar5 = SPRepo.f25592c;
                            dVar5.f6190b.putString("sp_key_splash_href", href);
                            dVar5.f6190b.apply();
                            SPRepo fVar4 = mainActivityV2.f2684q;
                            String icon = splash.get(0).getIcon();
                            Objects.requireNonNull(fVar4);
                            SharedPreferencesUtil dVar6 = SPRepo.f25592c;
                            dVar6.f6190b.putString("sp_key_splash_img", icon);
                            dVar6.f6190b.apply();
                        }
                        List<ADModel> pop = aDResponse.getPop();
                        if (pop == null || pop.isEmpty()) {
                            ADRepo aVar3 = ADRepo.f25573a;
                            ADRepo.m1214c(null);
                        } else {
                            ADRepo aVar4 = ADRepo.f25573a;
                            ADRepo.m1214c(pop.get(0));
                        }
                        List<ADModel> banner = aDResponse.getBanner();
                        if (banner == null || banner.isEmpty()) {
                            ADRepo aVar5 = ADRepo.f25573a;
                            ADRepo.m1215b(null);
                        } else {
                            ADRepo aVar6 = ADRepo.f25573a;
                            ADRepo.m1215b(banner);
                        }
                        C6308c.m1725b().m1721f(new ADRefreshEvent());
                    }
                }, C2402l.f10828a));
                CompositeDisposable aVar3 = this.f2688u;
                AppApiService dVar3 = AppApiService.C1054a.f6006b;
                C5964j.m2155c(dVar3);
                JSONObject d2 = cVar.m9698d();
                d2.put("all", 1);
                d2.put("kinds", new JSONArray((Collection) C4211b.m5266e(4, 1, 3)));
                SingleSource c2 = dVar3.m9687i(cVar.m9697e(d2)).m3712c(C2400j.f10826a);
                C5964j.m2154d(c2, "AppApiService.api!!.fetc…    it.data\n            }");
                aVar3.mo1729c(aVar.m9673a(c2).m3709f(new AbstractC5960c() { // from class: tencent.id.d
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        MainActivityV2 mainActivityV2 = MainActivityV2.this;
                        DomainResponse domainResponse = (DomainResponse) obj;
                        int i = MainActivityV2.f2680x;
                        C5964j.m2153e(mainActivityV2, "this$0");
                        SPRepo fVar2 = mainActivityV2.f2684q;
                        C4098j jVar2 = mainActivityV2.f2683p;
                        List<Domain> api = domainResponse.getApi();
                        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(api, 10));
                        for (Domain domain : api) {
                            arrayList.add(domain.getDomain());
                        }
                        String h = jVar2.m5363h(arrayList);
                        Objects.requireNonNull(fVar2);
                        SharedPreferencesUtil dVar4 = SPRepo.f25592c;
                        dVar4.f6190b.putString("sp_key_domain_list", h);
                        dVar4.f6190b.commit();
                        SPRepo fVar3 = mainActivityV2.f2684q;
                        C4098j jVar3 = mainActivityV2.f2683p;
                        List<Domain> navigate = domainResponse.getNavigate();
                        ArrayList arrayList2 = new ArrayList(RxJavaPlugins.m7689b(navigate, 10));
                        for (Domain domain2 : navigate) {
                            arrayList2.add(domain2.getDomain());
                        }
                        String h2 = jVar3.m5363h(arrayList2);
                        Objects.requireNonNull(fVar3);
                        SharedPreferencesUtil dVar5 = SPRepo.f25592c;
                        dVar5.f6190b.putString("sp_key_guan_wang_domain_list", h2);
                        dVar5.f6190b.commit();
                        List<Domain> imgSvc = domainResponse.getImgSvc();
                        if (imgSvc != null) {
                            InMemoryRepo.m8890a().f8453e = (C4211b.m5268c(imgSvc) >= 0 ? imgSvc.get(0) : new Domain("")).getDomain();
                        }
                    }
                }, C2403m.f10829a));
                UMConfigure.init(this, "628b134c05844627b58cbc39", OkHttpUtils.f19855c, 1, null);
                m11618B();
                ((NavTabLayout) m11617z(R.id.bottomNavigation)).postDelayed(new Runnable() { // from class: tencent.id.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        MainActivityV2 mainActivityV2 = MainActivityV2.this;
                        int i = MainActivityV2.f2680x;
                        C5964j.m2153e(mainActivityV2, "this$0");
                        mainActivityV2.m11619A();
                    }
                }, 1000L);
                if (bundle == null) {
                    CompositeDisposable aVar4 = this.f2688u;
                    Objects.requireNonNull(aVar);
                    AppApiService dVar4 = AppApiService.C1054a.f6006b;
                    C5964j.m2155c(dVar4);
                    SingleSource c3 = dVar4.m9683m(cVar.m9701a()).m3712c(C2407q.f10833a);
                    C5964j.m2154d(c3, "AppApiService.api!!.chec…    it.data\n            }");
                    aVar4.mo1729c(aVar.m9673a(c3).m3709f(new AbstractC5960c() { // from class: tencent.id.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            String str;
                            MainActivityV2 mainActivityV2 = MainActivityV2.this;
                            AppUpdateInfo appUpdateInfo = (AppUpdateInfo) obj;
                            int i = MainActivityV2.f2680x;
                            C5964j.m2153e(mainActivityV2, "this$0");
                            List p = C0969e.m9836p(appUpdateInfo.getLastVer(), new String[]{"."}, false, 0, 6);
                            try {
                                AbstractApplicationC3661k kVar = AbstractApplicationC3661k.f15444c;
                                str = kVar.getPackageManager().getPackageInfo(kVar.getPackageName(), 0).versionName;
                            } catch (Exception e) {
                                e.printStackTrace();
                                str = "0.0";
                            }
                            C5964j.m2154d(str, "getVersion()");
                            List p2 = C0969e.m9836p(str, new String[]{"."}, false, 0, 6);
                            if (!C5964j.m2157a(p.get(0), p2.get(0)) || !C5964j.m2157a(p.get(1), p2.get(1))) {
                                C5964j.m2154d(appUpdateInfo, "it");
                                C5964j.m2153e(appUpdateInfo, "appUpdateInfo");
                                UpdateDialogFragment eVar = new UpdateDialogFragment();
                                Bundle bundle2 = new Bundle();
                                bundle2.putParcelable("key_activity_param_1", appUpdateInfo);
                                eVar.m936R0(bundle2);
                                eVar.m971d1(mainActivityV2.m892p(), "update_dialog");
                            }
                        }
                    }, C2395e.f10821a));
                    ADRepo aVar5 = ADRepo.f25573a;
                    Objects.requireNonNull(ADRepo.f25575c);
                    ADModel aDModel = (ADModel) GsonUtil.m2231a(SPRepo.f25592c.f6189a.getString("sp_pop_ad", ""), ADModel.class);
                    if (aDModel != null) {
                        String icon = aDModel.getIcon();
                        String href = aDModel.getHref();
                        C5964j.m2153e(icon, "imgUrl");
                        C5964j.m2153e(href, "actionUrl");
                        HotADDialogFragment r0Var = new HotADDialogFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("key_activity_param_1", icon);
                        bundle2.putString("key_activity_param_2", href);
                        r0Var.m936R0(bundle2);
                        r0Var.m971d1(m892p(), "hot_ad_dialog");
                    }
                }
                CompletableFromRunnable bVar2 = new CompletableFromRunnable(new Runnable() { // from class: tencent.id.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        File[] listFiles;
                        MainActivityV2 mainActivityV2 = MainActivityV2.this;
                        int i = MainActivityV2.f2680x;
                        C5964j.m2153e(mainActivityV2, "this$0");
                        File externalCacheDir = AbstractApplicationC3661k.f15444c.getExternalCacheDir();
                        if (externalCacheDir != null && externalCacheDir.exists() && (listFiles = externalCacheDir.listFiles(C2398h.f10824a)) != null) {
                            int i2 = 0;
                            int length = listFiles.length;
                            while (i2 < length) {
                                File file = listFiles[i2];
                                i2++;
                                String str = mainActivityV2.f2687t;
                                StringBuilder T = outline.m3646T("file ");
                                T.append((Object) file.getName());
                                T.append(" need del");
                                Log.d(str, T.toString());
                                file.delete();
                            }
                        }
                    }
                });
                AbstractC5237j jVar2 = Schedulers.f12965b;
                bVar2.m3729d(jVar2).m3732a(jVar2).m3731b(new EmptyCompletableObserver());
                AnalyticsHandler.INSTANCE.logScreen("main");
                return;
            }
            C5964j.m2147k("pageAdapter");
            throw null;
        }
        C5964j.m2147k("pageAdapter");
        throw null;
    }

    @Override // tencent.p302j.ActivityC2501f, tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onDestroy() {
        this.f2688u.mo21f();
        C6308c.m1725b().m1715l(this);
        super.onDestroy();
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRefreshVIPEvent(RefreshVIPEvent cVar) {
        C5964j.m2153e(cVar, "event");
        m11619A();
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onResume() {
        super.onResume();
        MobclickAgent.onResume(this);
        if (this.f2686s == this.f2689v.f8451c) {
            m11618B();
        }
        this.f2686s++;
    }

    /* renamed from: z */
    public View m11617z(int i) {
        Map<Integer, View> map = this.f2681n;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View e = m8057u().mo8024e(i);
        if (e == null) {
            return null;
        }
        map.put(Integer.valueOf(i), e);
        return e;
    }
}
