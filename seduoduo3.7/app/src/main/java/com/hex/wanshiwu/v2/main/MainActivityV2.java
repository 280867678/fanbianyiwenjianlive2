package com.hex.wanshiwu.v2.main;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeInfoDialog;
import com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeWarningDialog;
import com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure;
import com.fanchen.imovie.util.DeviceUtil;
import com.fanchen.imovie.util.SystemUtil;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.hanbing.wltc.han;
import com.hex.entity.AgentLastver;
import com.hex.entity.HotAD;
import com.hex.entity.Report;
import com.hex.entity.UserLogin;
import com.hex.specific.api.SpecificApi;
import com.hex.specific.config.SpecificConfig;
import com.hex.utils.util.ShareUtil;
import com.hex.wanshiwu.base.C4194L;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.http.RetrofitResultObserver;
import com.hex.wanshiwu.http.api.BDHttpApi;
import com.hex.wanshiwu.v2.core.cache.InMemoryRepo;
import com.hex.wanshiwu.v2.event.LoginSuccessEvent;
import com.hex.wanshiwu.v2.event.RefreshVIPEvent;
import com.hex.wanshiwu.v2.fuck.Fuck;
import com.hex.wanshiwu.v2.main.fragment.HotADDialogFragment;
import com.hex.wanshiwu.v2.main.view.NavTabLayout;
import com.hex.wanshiwu.v2.model.account.Account;
import com.hex.wanshiwu.v2.model.p352ad.ADConfig;
import com.hex.wanshiwu.v2.model.p352ad.ADVAppData;
import com.hex.wanshiwu.v2.model.p352ad.ADVideoCategory;
import com.hex.wanshiwu.v2.p353na.NativeInvoker;
import com.hex.wanshiwu.v2.repository.AccountRepo;
import com.hex.wanshiwu.v2.repository.AppConst;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.splash.model.SplashConfig;
import com.hex.wanshiwu.v2.util.PMUtil;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.util.Sig;
import com.hex.wanshiwu.util.Android_ID_Utils;
import com.hex.wanshiwu.util.CommonUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.hjq.toast.ToastUtils;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.export.external.DexClassLoaderProvider;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import io.reactivex.Completable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p075b.C1085b;
import us.ljj.vip01.C5413R;

/* compiled from: MainActivityV2.kt */
/* renamed from: com.hex.wanshiwu.v2.main.MainActivityV2 */
/* loaded from: classes2.dex */
public final class MainActivityV2 extends AppCompatActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: s */
    public FragmentStateAdapter f29201s;
    @Nullable

    /* renamed from: v */
    public AwesomeInfoDialog f29204v;

    /* renamed from: x */
    public int f29206x;
    @NotNull

    /* renamed from: y */
    public final String f29207y;
    @NotNull

    /* renamed from: t */
    public final Gson f29202t = new Gson();

    /* renamed from: u */
    public final SPRepo f29203u = SPRepo.m9034S();

    /* renamed from: w */
    public long f29205w = System.currentTimeMillis();

    /* compiled from: MainActivityV2.kt */
    /* renamed from: com.hex.wanshiwu.v2.main.MainActivityV2$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final Intent m14482a(@NotNull Context context) {
            Intrinsics.m3923c(context, "context");
            return new Intent(context, MainActivityV2.class);
        }
    }

    /* compiled from: MainActivityV2.kt */
    /* renamed from: com.hex.wanshiwu.v2.main.MainActivityV2$ResultHotADType */
    /* loaded from: classes2.dex */
    public static final class ResultHotADType extends TypeToken<Result<List<? extends HotAD>>> {
    }

    /* compiled from: MainActivityV2.kt */
    /* renamed from: com.hex.wanshiwu.v2.main.MainActivityV2$ResultReportType */
    /* loaded from: classes2.dex */
    public static final class ResultReportType extends TypeToken<Result<Report>> {
    }

    /* compiled from: MainActivityV2.kt */
    /* renamed from: com.hex.wanshiwu.v2.main.MainActivityV2$ResultUserLoginType */
    /* loaded from: classes2.dex */
    public static final class ResultUserLoginType extends TypeToken<Result<UserLogin>> {
    }

    public MainActivityV2() {
        String simpleName = MainActivityV2.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "MainActivityV2::class.java.simpleName");
        this.f29207y = simpleName;
    }

    /* renamed from: a */
    public static final void m14506a(MainActivityV2 this$0) {
        File[] listFiles;
        Intrinsics.m3923c(this$0, "this$0");
        File file = new File(AppConst.f32268b);
        if (file.exists() && (listFiles = file.listFiles(C1085b.f7057a)) != null) {
            for (File file2 : listFiles) {
                Log.d(this$0.f29207y, "file " + ((Object) file2.getName()) + " need del");
                file2.delete();
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context) {
        return Companion.m14482a(context);
    }

    public void _$_clearFindViewByIdCache() {
    }

    /* renamed from: g */
    public final void m14498g() {
        new OkHttpClient.Builder().m3182b(15L, TimeUnit.SECONDS).m3181c(15L, TimeUnit.SECONDS).m3180d(15L, TimeUnit.SECONDS).m3183a(true).m3188a().mo3211a(new Request.Builder().m3147b(this.f29203u.m9013e()).m3155a()).mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$checkDomainIsBlock$1
            @Override // okhttp3.Callback
            /* renamed from: a */
            public void mo228a(@NotNull Call call, @NotNull IOException e) {
                SPRepo sPRepo;
                SPRepo sPRepo2;
                Intrinsics.m3923c(call, "call");
                Intrinsics.m3923c(e, "e");
                sPRepo = MainActivityV2.this.f29203u;
                C4194L.m14954a(Intrinsics.m3930a("test domain failed ", (Object) sPRepo.m9013e()));
                C4194L.m14952b(e.getMessage());
                MainActivityV2 mainActivityV2 = MainActivityV2.this;
                sPRepo2 = mainActivityV2.f29203u;
                String e2 = sPRepo2.m9013e();
                Intrinsics.m3926b(e2, "spRepo.fetchAvailableDomain()");
                mainActivityV2.m14502a(e2);
            }

            @Override // okhttp3.Callback
            /* renamed from: a */
            public void mo227a(@NotNull Call call, @NotNull Response response) {
                SPRepo sPRepo;
                Intrinsics.m3923c(call, "call");
                Intrinsics.m3923c(response, "response");
                sPRepo = MainActivityV2.this.f29203u;
                C4194L.m14954a(Intrinsics.m3930a("test domain success ", (Object) sPRepo.m9013e()));
                response.close();
            }
        });
    }

    /* renamed from: h */
    public final void m14497h() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a("agentid", RouterUtil.f28737a);
        BDHttpApi.m14818a(new RetrofitResultObserver<AgentLastver>() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$checkUpdate$1
            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9090a(int i, @NotNull Result<AgentLastver> result) {
                Intrinsics.m3923c(result, "result");
                super.mo9090a(i, result);
                if (i == 200) {
                    RouterUtil.f28740d = result.f28655c;
                    if (!Intrinsics.m3933a((Object) RouterUtil.f28740d.lastver, (Object) CommonUtil.m14714a(MainActivityV2.this))) {
                        MainActivityV2 mainActivityV2 = MainActivityV2.this;
                        AgentLastver mAgentLastver = RouterUtil.f28740d;
                        Intrinsics.m3926b(mAgentLastver, "mAgentLastver");
                        mainActivityV2.m14507a(mAgentLastver);
                    }
                }
            }
        }, jsonObject);
    }

    /* renamed from: i */
    public final void m14496i() {
        Account c = AccountRepo.m9074b().m9072c();
        if (c != null && !Intrinsics.m3933a((Object) c.userName, (Object) "") && !Intrinsics.m3933a((Object) c.password, (Object) "")) {
            String str = c.userName;
            Intrinsics.m3926b(str, "savedAccount.userName");
            String str2 = c.password;
            Intrinsics.m3926b(str2, "savedAccount.password");
            m14499a(str, str2, NativeInvoker.m14379a(), DeviceUtil.m31520e(this));
        }
    }

    /* renamed from: j */
    public final List<String> m14495j() {
        String k = this.f29203u.m9001k();
        Intrinsics.m3926b(k, "spRepo.fetchGuanWangDomainList()");
        Object a = this.f29202t.m15432a(k, (Class<Object>) new ArrayList().getClass());
        Intrinsics.m3926b(a, "gson.fromJson(domainsJson, ArrayList<String>().javaClass)");
        return (List) a;
    }

    /* renamed from: k */
    public final void m14494k() {
        final List<String> a = PMUtil.m8923a();
        if (a.size() != 1) {
            AwesomeInfoDialog awesomeInfoDialog = new AwesomeInfoDialog(this);
            awesomeInfoDialog.m33233b("卸载").m33237a("不用管").m33247a(false).m33232c(new Closure() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$handleOldVersionApk$1
                @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
                /* renamed from: a */
                public void mo9084a() {
                    MainActivityV2.this.startActivity(PMUtil.m8920c(a.get(0)));
                }
            }).m33240a(new Closure() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$handleOldVersionApk$2
                @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
                /* renamed from: a */
                public void mo9084a() {
                }
            }).m33245b((CharSequence) "温馨提示").m33243c(R.drawable.ic_launcher).m33248a((CharSequence) "尊敬的狼友，检测到您系统还装有老版本，\n为了您体验更好，推荐您卸载老版本");
            awesomeInfoDialog.m33242d();
        }
    }

    /* renamed from: l */
    public final void m14493l() {
        Completable.m5756a(new Runnable() { // from class: c.c.a.g.b.c
            @Override // java.lang.Runnable
            public final void run() {
                MainActivityV2.m14506a(MainActivityV2.this);
            }
        }).m5754b(Schedulers.m4529b()).m5757a(Schedulers.m4529b()).m5758a();
    }

    /* renamed from: m */
    public final void m14492m() {
        AwesomeInfoDialog awesomeInfoDialog = this.f29204v;
        if (awesomeInfoDialog != null) {
            awesomeInfoDialog.m33244c();
        }
    }

    /* renamed from: n */
    public final void m14491n() {
        File file = new File(ShareUtil.f28524a + '/' + ((Object) SpecificConfig.f28512e));
        C4194L.m14952b(Intrinsics.m3930a("CrackHelperInit  sdcardpath: ", (Object) ShareUtil.f28524a));
        if (file.exists()) {
            String str = ShareUtil.f28524a;
            File externalFilesDir = getExternalFilesDir(null);
            Intrinsics.m3934a(externalFilesDir);
            NativeInvoker.m14377a(str, externalFilesDir.getPath());
            ShareUtil.m14978b(this, "bootloadpath", file.getPath());
            C4194L.m14952b(Intrinsics.m3930a("CrackHelperInit  sdcardpath1: ", (Object) ShareUtil.f28524a));
            return;
        }
        File file2 = new File(ShareUtil.f28525b + '/' + ((Object) SpecificConfig.f28512e));
        if (file2.exists()) {
            String str2 = ShareUtil.f28525b;
            File externalFilesDir2 = getExternalFilesDir(null);
            Intrinsics.m3934a(externalFilesDir2);
            NativeInvoker.m14377a(str2, externalFilesDir2.getPath());
            ShareUtil.m14978b(this, "bootloadpath", file2.getPath());
            C4194L.m14952b(Intrinsics.m3930a("CrackHelperInit  sdcardpath2: ", (Object) ShareUtil.f28524a));
            return;
        }
        List<String> a = PMUtil.m8923a();
        int size = a.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                StringCompanionObject stringCompanionObject = StringCompanionObject.f40586a;
                String QCL_BOOTLOAD_FILE_PATH = AppConst.f32267a;
                Intrinsics.m3926b(QCL_BOOTLOAD_FILE_PATH, "QCL_BOOTLOAD_FILE_PATH");
                Object[] objArr = {a.get(size)};
                String format = String.format(QCL_BOOTLOAD_FILE_PATH, Arrays.copyOf(objArr, objArr.length));
                Intrinsics.m3926b(format, "java.lang.String.format(format, *args)");
                File file3 = new File(format);
                if (file3.exists()) {
                    String parent = file3.getParent();
                    File externalFilesDir3 = getExternalFilesDir(null);
                    Intrinsics.m3934a(externalFilesDir3);
                    NativeInvoker.m14377a(parent, externalFilesDir3.getPath());
                    return;
                } else if (i >= 0) {
                    size = i;
                }
            }
        }
        try {
            file.createNewFile();
            String str3 = ShareUtil.f28524a;
            File externalFilesDir4 = getExternalFilesDir(null);
            Intrinsics.m3934a(externalFilesDir4);
            NativeInvoker.m14377a(str3, externalFilesDir4.getPath());
            ShareUtil.m14978b(this, "bootloadpath", file.getPath());
            C4194L.m14952b(Intrinsics.m3930a("CrackHelperInit  sdcardpath3: ", (Object) ShareUtil.f28524a));
        } catch (Exception unused) {
        }
        try {
            file2.createNewFile();
            String str4 = ShareUtil.f28525b;
            File externalFilesDir5 = getExternalFilesDir(null);
            Intrinsics.m3934a(externalFilesDir5);
            NativeInvoker.m14377a(str4, externalFilesDir5.getPath());
            ShareUtil.m14978b(this, "bootloadpath", file2.getPath());
            C4194L.m14952b(Intrinsics.m3930a("CrackHelperInit  sdcardpath4: ", (Object) ShareUtil.f28524a));
        } catch (Exception unused2) {
        }
        try {
            StringBuilder sb = new StringBuilder();
            File externalFilesDir6 = getExternalFilesDir(null);
            Intrinsics.m3934a(externalFilesDir6);
            sb.append(externalFilesDir6.getPath());
            sb.append('/');
            sb.append((Object) SpecificConfig.f28512e);
            File file4 = new File(sb.toString());
            if (file4.exists()) {
                File externalFilesDir7 = getExternalFilesDir(null);
                Intrinsics.m3934a(externalFilesDir7);
                NativeInvoker.m14377a(externalFilesDir7.getPath(), ShareUtil.f28524a);
                ShareUtil.m14978b(this, "bootloadpath", file4.getPath());
                C4194L.m14952b(Intrinsics.m3930a("CrackHelperInit  sdcardpath5: ", (Object) ShareUtil.f28524a));
                return;
            }
            file4.createNewFile();
            File externalFilesDir8 = getExternalFilesDir(null);
            Intrinsics.m3934a(externalFilesDir8);
            NativeInvoker.m14377a(externalFilesDir8.getPath(), ShareUtil.f28524a);
            ShareUtil.m14978b(this, "bootloadpath", file4.getPath());
            C4194L.m14952b(Intrinsics.m3930a("CrackHelperInit  sdcardpath6: ", (Object) ShareUtil.f28524a));
        } catch (Exception unused3) {
        }
    }

    /* renamed from: o */
    public final void m14490o() {
        this.f29201s = new NavTabFragmentPagerAdapter(this);
        ViewPager2 viewPager2 = (ViewPager2) findViewById(C5413R.C5417id.mainContainer);
        FragmentStateAdapter fragmentStateAdapter = this.f29201s;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f29201s;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.mo8888b());
                viewPager2.setUserInputEnabled(false);
                ((NavTabLayout) findViewById(C5413R.C5417id.bottomNavigation)).setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: c.c.a.g.b.a
                    @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
                    /* renamed from: a */
                    public final boolean mo14643a(MenuItem menuItem) {
                        return MainActivityV2.m14505a(MainActivityV2.this, menuItem);
                    }
                });
                return;
            }
            Intrinsics.m3918f("pageAdapter");
            throw null;
        }
        Intrinsics.m3918f("pageAdapter");
        throw null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f29205w < DexClassLoaderProvider.LOAD_DEX_DELAY) {
            super.onBackPressed();
            return;
        }
        this.f29205w = currentTimeMillis;
        ToastUtils.m8718a((CharSequence) "在按一次退出程序");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        han.diaoyon(this);
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
        setContentView(R.layout.activity_main_v2);
        m14490o();
        EventBus.m420a().m407b(this);
        m14494k();
        m14498g();
        m14487r();
        m14497h();
        m14486s();
        m14491n();
        m14489p();
        m14496i();
        m14488q();
        m14493l();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.m420a().m404c(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        MobclickAgent.m7385a(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRefreshVIPEvent(@NotNull RefreshVIPEvent event) {
        Intrinsics.m3923c(event, "event");
        Account c = AccountRepo.m9074b().m9072c();
        if (c != null && !Intrinsics.m3933a((Object) c.userName, (Object) "") && !Intrinsics.m3933a((Object) c.password, (Object) "")) {
            String str = c.userName;
            Intrinsics.m3926b(str, "savedAccount.userName");
            String str2 = c.password;
            Intrinsics.m3926b(str2, "savedAccount.password");
            m14499a(str, str2, NativeInvoker.m14379a(), DeviceUtil.m31520e(this));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        MobclickAgent.m7384b(this);
        Report report = RouterUtil.f28739c;
        if (report != null) {
            int i = report.switch_times;
            if (i > 0 && this.f29206x == i) {
                String a = NativeInvoker.m14379a();
                Intrinsics.m3926b(a, "getDevId()");
                String e = DeviceUtil.m31520e(this);
                Intrinsics.m3926b(e, "getOnlyId(this)");
                String Channel = RouterUtil.f28737a;
                Intrinsics.m3926b(Channel, "Channel");
                m14500a(a, e, Channel);
            }
        } else if (this.f29206x == 8) {
            String a2 = NativeInvoker.m14379a();
            Intrinsics.m3926b(a2, "getDevId()");
            String e2 = DeviceUtil.m31520e(this);
            Intrinsics.m3926b(e2, "getOnlyId(this)");
            String Channel2 = RouterUtil.f28737a;
            Intrinsics.m3926b(Channel2, "Channel");
            m14500a(a2, e2, Channel2);
        }
        this.f29206x++;
    }

    /* renamed from: p */
    public final void m14489p() {
        if (Android_ID_Utils.m14717b() || Android_ID_Utils.m14718a()) {
            ToastUtils.m8718a((CharSequence) Intrinsics.m3930a(ResUtil.m8908c(R.string.app_name), (Object) "暂不支持该设备，部分功能将会受到限制"));
            return;
        }
        UMConfigure.m7136a(this, SpecificConfig.f28515h, RouterUtil.f28737a, 1, null);
        String a = NativeInvoker.m14379a();
        Intrinsics.m3926b(a, "getDevId()");
        String e = DeviceUtil.m31520e(this);
        Intrinsics.m3926b(e, "getOnlyId(this)");
        String Channel = RouterUtil.f28737a;
        Intrinsics.m3926b(Channel, "Channel");
        m14500a(a, e, Channel);
    }

    /* renamed from: q */
    public final void m14488q() {
        JsonObject jsonObject = new JsonObject();
        long currentTimeMillis = System.currentTimeMillis();
        jsonObject.m15404a("devno", DeviceUtil.m31520e(this));
        jsonObject.m15404a("agentid", RouterUtil.f28737a);
        jsonObject.m15405a("timestamp", Long.valueOf(currentTimeMillis));
        jsonObject.m15404a("nonce", String.valueOf(currentTimeMillis));
        jsonObject.m15404a("check", String.valueOf(currentTimeMillis));
        RetrofitClient.m14846a().m14825e(NativeInvoker.m14375b(), RequestBody.m3142a(MediaType.m3229b("application/octet-stream"), NativeInvoker.m14378a(jsonObject.toString()))).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).mo4970a(new Observer<ResponseBody>() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$loadHotAD$1
            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NotNull Disposable d) {
                Intrinsics.m3923c(d, "d");
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(@NotNull Throwable e) {
                Intrinsics.m3923c(e, "e");
            }

            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo118a(@NotNull ResponseBody responseBody) {
                Gson gson;
                Intrinsics.m3923c(responseBody, "responseBody");
                try {
                    String a = Fuck.m14508a(responseBody.m3104a());
                    gson = MainActivityV2.this.f29202t;
                    Result result = (Result) gson.m15431a(a, new MainActivityV2.ResultHotADType().getType());
                    if (CommonUtil.m14711b(result.f28653a) == 200) {
                        M m = result.f28655c;
                        Intrinsics.m3926b(m, "result.value");
                        if ((!((Collection) m).isEmpty()) && ((HotAD) ((List) result.f28655c).get(0)).getDisabled() == 0) {
                            MainActivityV2.this.m14501a(((HotAD) ((List) result.f28655c).get(0)).getIcon(), ((HotAD) ((List) result.f28655c).get(0)).getHref());
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: r */
    public final void m14487r() {
        if (Build.VERSION.SDK_INT >= 26) {
            BDHttpApi.m14808d(new RetrofitResultObserver<SplashConfig>() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$loadSystemConfig$1
                @Override // com.hex.wanshiwu.http.RetrofitResultObserver
                /* renamed from: a */
                public void mo9090a(int i, @NotNull Result<SplashConfig> result) {
                    Intrinsics.m3923c(result, "result");
                    super.mo9090a(i, result);
                    if (i == 200) {
                        SplashConfig splashConfig = result.f28655c;
                        MainActivityV2 mainActivityV2 = MainActivityV2.this;
                        Intrinsics.m3926b(splashConfig, "splashConfig");
                        mainActivityV2.m14504a(splashConfig);
                    }
                }
            });
            BDHttpApi.m14814b(new RetrofitResultObserver<List<? extends String>>() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$loadSystemConfig$2
                @Override // com.hex.wanshiwu.http.RetrofitResultObserver
                /* renamed from: a */
                public void mo9090a(int i, @NotNull Result<List<? extends String>> result) {
                    SPRepo sPRepo;
                    Gson gson;
                    Intrinsics.m3923c(result, "result");
                    super.mo9090a(i, result);
                    if (i == 200) {
                        List<? extends String> list = result.f28655c;
                        Intrinsics.m3926b(list, "result.value");
                        List<? extends String> list2 = list;
                        if (!list2.isEmpty()) {
                            sPRepo = MainActivityV2.this.f29203u;
                            gson = MainActivityV2.this.f29202t;
                            sPRepo.m9014d(gson.m15437a(list2));
                        }
                    }
                }
            });
            BDHttpApi.m14811c(new RetrofitResultObserver<List<? extends String>>() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$loadSystemConfig$3
                @Override // com.hex.wanshiwu.http.RetrofitResultObserver
                /* renamed from: a */
                public void mo9090a(int i, @NotNull Result<List<? extends String>> result) {
                    SPRepo sPRepo;
                    Intrinsics.m3923c(result, "result");
                    super.mo9090a(i, result);
                    if (i == 200) {
                        List<? extends String> list = result.f28655c;
                        Intrinsics.m3926b(list, "result.value");
                        List<? extends String> list2 = list;
                        if (!list2.isEmpty()) {
                            Gson gson = new Gson();
                            sPRepo = MainActivityV2.this.f29203u;
                            sPRepo.m9008g(gson.m15437a(list2));
                        }
                    }
                }
            });
            BDHttpApi.m14819a(new RetrofitResultObserver<List<? extends ADConfig>>() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$loadSystemConfig$4
                @Override // com.hex.wanshiwu.http.RetrofitResultObserver
                /* renamed from: a */
                public void mo9090a(int i, @NotNull Result<List<? extends ADConfig>> result) {
                    Gson gson;
                    Gson gson2;
                    Intrinsics.m3923c(result, "result");
                    super.mo9090a(i, result);
                    if (i == 200) {
                        List<? extends ADConfig> list = result.f28655c;
                        Intrinsics.m3926b(list, "result.value");
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (ADConfig aDConfig : list) {
                            if (aDConfig.getPage() == 1 && aDConfig.getStatus() == 0) {
                                arrayList.add(new ADVideoCategory(aDConfig.getTitle(), aDConfig.getHref(), aDConfig.getAttach(), aDConfig.pkgname));
                            } else if (aDConfig.getPage() == 2 && aDConfig.getStatus() == 0) {
                                arrayList2.add(new ADVAppData(aDConfig.getTitle(), aDConfig.getHref(), aDConfig.getAttach(), aDConfig.pkgname));
                            }
                        }
                        SPRepo S = SPRepo.m9034S();
                        gson = MainActivityV2.this.f29202t;
                        S.m8976w(gson.m15437a(arrayList));
                        SPRepo S2 = SPRepo.m9034S();
                        gson2 = MainActivityV2.this.f29202t;
                        S2.m9006h(gson2.m15437a(arrayList2));
                    }
                }
            });
        }
    }

    /* renamed from: s */
    public final void m14486s() {
        List<String> j = m14495j();
        final String url1 = j.isEmpty() ^ true ? j.get(0) : SpecificConfig.f28510c;
        final String url2 = j.size() > 1 ? j.get(1) : SpecificConfig.f28511d;
        String str = "\n官方网站一: " + ((Object) url1) + "\n\n官方网站二: " + ((Object) url2) + "\n\n部分手机厂商误报病毒!本软件无毒,请放心使用!";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        Intrinsics.m3926b(url1, "url1");
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, url1, 0, false, 6, (Object) null);
        Intrinsics.m3926b(url2, "url2");
        int a2 = StringsKt__StringsKt.m3694a((CharSequence) str, url2, 0, false, 6, (Object) null);
        int a3 = StringsKt__StringsKt.m3694a((CharSequence) str, "部分手机厂商误报病毒!本软件无毒,请放心使用!", 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$showTips$1
            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View widget) {
                Intrinsics.m3923c(widget, "widget");
                SystemUtil.m31506a(MainActivityV2.this, url1);
                MainActivityV2.this.m14492m();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NotNull TextPaint ds) {
                Intrinsics.m3923c(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(-16776961);
                ds.setUnderlineText(true);
            }
        }, a, url1.length() + a, 33);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$showTips$2
            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View widget) {
                Intrinsics.m3923c(widget, "widget");
                SystemUtil.m31506a(MainActivityV2.this, url2);
                MainActivityV2.this.m14492m();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NotNull TextPaint ds) {
                Intrinsics.m3923c(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(-16776961);
                ds.setUnderlineText(true);
            }
        }, a2, url2.length() + a2, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), a3, a3 + 23, 33);
        this.f29204v = new AwesomeInfoDialog(this).m33233b("我知道了").m33247a(false).m33232c(new Closure() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$showTips$3
            @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
            /* renamed from: a */
            public void mo9084a() {
                MainActivityV2.this.m14492m();
            }
        }).m33245b((CharSequence) "老司机防迷路，永久备用网址").m33243c(R.drawable.ic_launcher).m33248a(spannableStringBuilder);
        AwesomeInfoDialog awesomeInfoDialog = this.f29204v;
        if (awesomeInfoDialog != null) {
            awesomeInfoDialog.m33242d();
        }
    }

    /* renamed from: a */
    public static final boolean m14503a(File file) {
        return System.currentTimeMillis() - file.lastModified() > TimeUnit.DAYS.toMillis(30L);
    }

    /* renamed from: a */
    public static final boolean m14505a(MainActivityV2 this$0, MenuItem menuItem) {
        int i;
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(menuItem, "menuItem");
        switch (menuItem.getItemId()) {
            case R.drawable.tab_hei_ke_ji_selector /* 2131231262 */:
                i = 1;
                break;
            case R.drawable.tab_mine_selector /* 2131231263 */:
                i = 3;
                break;
            case R.drawable.tab_ni_dong_de_selector /* 2131231264 */:
            default:
                i = 0;
                break;
            case R.drawable.tab_tui_jian_selector /* 2131231265 */:
                i = 2;
                break;
        }
        ((ViewPager2) this$0.findViewById(C5413R.C5417id.mainContainer)).m36162a(i, false);
        return true;
    }

    /* renamed from: a */
    public final void m14507a(final AgentLastver agentLastver) {
        if (agentLastver.forced) {
            String str = agentLastver.content;
            Intrinsics.m3926b(str, "last.content");
            new AwesomeWarningDialog(this).m33223a("去下载").m33247a(false).m33225a(new Closure() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$alertUpdate$1
                @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
                /* renamed from: a */
                public void mo9084a() {
                    SystemUtil.m31506a(MainActivityV2.this, agentLastver.updateOutUrl);
                }
            }).m33245b("更新提醒").m33243c(R.drawable.ic_launcher).m33248a((CharSequence) str).m33242d();
            return;
        }
        final AwesomeInfoDialog awesomeInfoDialog = new AwesomeInfoDialog(this);
        String str2 = agentLastver.content;
        Intrinsics.m3926b(str2, "last.content");
        awesomeInfoDialog.m33233b("去下载").m33237a("取消").m33247a(false).m33230d(new Closure() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$alertUpdate$2
            @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
            /* renamed from: a */
            public void mo9084a() {
                SystemUtil.m31506a(MainActivityV2.this, agentLastver.updateOutUrl);
            }
        }).m33236b(new Closure() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$alertUpdate$3
            @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
            /* renamed from: a */
            public void mo9084a() {
                AwesomeInfoDialog.this.m33244c();
            }
        }).m33245b((CharSequence) "更新提醒").m33243c(R.drawable.ic_launcher).m33248a((CharSequence) str2);
        awesomeInfoDialog.m33242d();
    }

    /* renamed from: a */
    public final void m14500a(String str, String str2, String str3) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a("imei", str);
        jsonObject.m15404a("devno", str2);
        jsonObject.m15404a("agentid", str3);
        jsonObject.m15405a("fuckcrack", Long.valueOf(System.currentTimeMillis()));
        jsonObject.m15404a(VUserManagerService.ATTR_USER_VERSION, CommonUtil.m14714a(this));
        jsonObject.m15404a("sig", Sig.m8896a(this));
        RetrofitClient.m14846a().m14833b(NativeInvoker.m14375b(), RequestBody.m3142a(MediaType.m3229b("application/octet-stream"), NativeInvoker.m14378a(jsonObject.toString()))).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).mo4970a(new Observer<ResponseBody>() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$reportUser$1
            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NotNull Disposable d) {
                Intrinsics.m3923c(d, "d");
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(@NotNull Throwable e) {
                Intrinsics.m3923c(e, "e");
            }

            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo118a(@NotNull ResponseBody responseBody) {
                Gson gson;
                Intrinsics.m3923c(responseBody, "responseBody");
                try {
                    String a = Fuck.m14508a(responseBody.m3104a());
                    gson = MainActivityV2.this.f29202t;
                    Result result = (Result) gson.m15431a(a, new MainActivityV2.ResultReportType().getType());
                    if (CommonUtil.m14711b(result.f28653a) == 200) {
                        M m = result.f28655c;
                        if (m != 0) {
                            RouterUtil.f28739c = (Report) m;
                            if (RouterUtil.f28739c != null) {
                                InMemoryRepo.m14647c().m14650a(RouterUtil.f28739c.ifNeedReport, RouterUtil.f28739c.videoReportUrl);
                                SPRepo.m9034S().m9056F(RouterUtil.f28739c.tui_jian_ad);
                                SPRepo.m9034S().m9012e(RouterUtil.f28739c.expired);
                                SPRepo.m9034S().m9025a(RouterUtil.f28739c.regaward);
                                return;
                            }
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.hex.entity.Report");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public final void m14499a(String str, String str2, String str3, String str4) {
        if (!Intrinsics.m3933a((Object) str, (Object) "") && !Intrinsics.m3933a((Object) str2, (Object) "")) {
            RetrofitClient.m14846a().m14827d(NativeInvoker.m14375b(), RequestBody.m3142a(MediaType.m3229b("application/octet-stream"), NativeInvoker.m14378a(SpecificApi.m14987a(str, str2, str3, str4).toString()))).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).mo4970a(new Observer<ResponseBody>() { // from class: com.hex.wanshiwu.v2.main.MainActivityV2$doLogin$1
                @Override // io.reactivex.Observer
                /* renamed from: a */
                public void mo119a(@NotNull Disposable d) {
                    Intrinsics.m3923c(d, "d");
                }

                @Override // io.reactivex.Observer
                /* renamed from: a */
                public void mo117a(@NotNull Throwable e) {
                    Intrinsics.m3923c(e, "e");
                }

                @Override // io.reactivex.Observer
                /* renamed from: c */
                public void mo115c() {
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo118a(@NotNull ResponseBody responseBody) {
                    Gson gson;
                    Intrinsics.m3923c(responseBody, "responseBody");
                    try {
                        String a = Fuck.m14508a(responseBody.m3104a());
                        gson = MainActivityV2.this.f29202t;
                        Result result = (Result) gson.m15431a(a, new MainActivityV2.ResultUserLoginType().getType());
                        if (CommonUtil.m14711b(result.f28653a) == 200) {
                            Log.d("com.hex.wanshiwu", "auto login success");
                            Account c = AccountRepo.m9074b().m9072c();
                            M m = result.f28655c;
                            if (m != 0) {
                                RouterUtil.f28741e = (UserLogin) m;
                                RouterUtil.f28741e.username = AccountRepo.m9071c(c) ? c.accountName : "";
                                SPRepo.m9034S().m9012e(RouterUtil.f28741e.expired);
                                EventBus.m420a().m418a(new LoginSuccessEvent());
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.hex.entity.UserLogin");
                        }
                        CommonUtil.m14713a(result.f28654b);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public final void m14502a(String str) {
        Object a = new Gson().m15432a(this.f29203u.m9007h(), (Class<Object>) new ArrayList().getClass());
        Intrinsics.m3926b(a, "gson.fromJson(domainsJson, ArrayList<String>().javaClass)");
        List list = (List) a;
        if (!list.isEmpty()) {
            String str2 = null;
            boolean z = false;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str3 = (String) it.next();
                C4194L.m14954a(Intrinsics.m3930a("loop domain", (Object) str3));
                if (z) {
                    str2 = str3;
                    break;
                } else if (Intrinsics.m3933a((Object) str3, (Object) str)) {
                    z = true;
                }
            }
            if (str2 != null) {
                this.f29203u.m9016c(str2);
                return;
            }
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                this.f29203u.m9016c((String) it2.next());
            }
        }
    }

    /* renamed from: a */
    public final void m14501a(String str, String str2) {
        HotADDialogFragment.f29252ra.m14410a(str, str2).m38827a(getSupportFragmentManager(), "hot_ad_dialog");
    }

    /* renamed from: a */
    public final void m14504a(SplashConfig splashConfig) {
        this.f29203u.m9024a(splashConfig.m8932b());
        this.f29203u.m9064B(splashConfig.m8931c());
        this.f29203u.m9062C(splashConfig.m8933a());
        this.f29203u.m9021a(splashConfig.m8930d() == 0);
    }
}
