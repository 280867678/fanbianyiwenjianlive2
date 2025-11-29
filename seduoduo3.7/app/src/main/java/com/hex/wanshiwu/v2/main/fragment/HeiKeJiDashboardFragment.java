package com.hex.wanshiwu.v2.main.fragment;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aiyouni.sdd67.R;
import com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeInfoDialog;
import com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure;
import com.fanchen.imovie.AbstractMovieApplication;
import com.fanchen.imovie.util.SystemUtil;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.hex.entity.Banner;
import com.hex.entity.HeiKeJiV3Data;
import com.hex.entity.UserLogin;
import com.hex.wanshiwu.base.BaseViewPagerAdapter;
import com.hex.wanshiwu.download.version_update.utils.ApkUtils;
import com.hex.wanshiwu.home.models.PackageAppData;
import com.hex.wanshiwu.home.repo.PackageAppDataStorage;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.http.RetrofitResultObserver;
import com.hex.wanshiwu.http.api.AppApi;
import com.hex.wanshiwu.http.api.BDHttpApi;
import com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.fuck.Fuck;
import com.hex.wanshiwu.v2.model.p352ad.ADConfig;
import com.hex.wanshiwu.v2.model.p352ad.ADVAppData;
import com.hex.wanshiwu.v2.p353na.NativeInvoker;
import com.hex.wanshiwu.v2.recharge.RechargeActivity;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.CommonUtils;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.util.Sig;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.v2.vapp.LauncherAdapter;
import com.hex.wanshiwu.v2.vapp.VAppData;
import com.hex.wanshiwu.v2.vapp.VAppLaunchPresenter;
import com.hex.wanshiwu.v2.vapp.VAppLaunchUI;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.util.CommonUtil;
import com.hex.wanshiwu.util.GlideUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.jude.rollviewpager.RollPagerView;
import com.lody.virtual.server.p371pm.VUserManagerService;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment */
/* loaded from: classes2.dex */
public class HeiKeJiDashboardFragment extends BaseFragment implements VAppLaunchUI {
    public RollPagerView adView;

    /* renamed from: da */
    public LauncherAdapter f29229da;
    public View error_view;

    /* renamed from: fa */
    public BaseViewPagerAdapter<Banner> f29231fa;

    /* renamed from: ga */
    public StaggeredGridLayoutManager f29232ga;
    public RecyclerView heikejiContainer;

    /* renamed from: ja */
    public AwesomeInfoDialog f29235ja;
    public SwipeRefreshLayout refreshContainer;
    public TextView tips;

    /* renamed from: ea */
    public VAppLaunchPresenter f29230ea = new VAppLaunchPresenter();

    /* renamed from: ha */
    public Gson f29233ha = new Gson();

    /* renamed from: ia */
    public Type f29234ia = new TypeToken<Result<HeiKeJiV3Data>>() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.1
    }.getType();

    /* renamed from: ka */
    public BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f29236ka = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.5
        @Override // com.jude.rollviewpager.OnItemClickListener
        /* renamed from: a */
        public void mo8697a(int i) {
        }

        @Override // com.hex.wanshiwu.base.BaseViewPagerAdapter.OnAutoViewPagerItemClickListener
        /* renamed from: a */
        public void mo9086a(int i, Object obj) {
            Banner banner = (Banner) obj;
            if (!banner.href.trim().equals("")) {
                if (banner.linktype == 2) {
                    SystemUtil.m31506a(HeiKeJiDashboardFragment.this.m38810Ea(), banner.href);
                } else {
                    RouterUtil.m14687a(HeiKeJiDashboardFragment.this.m38810Ea(), banner.href);
                }
            }
        }
    };

    /* renamed from: la */
    public final LauncherAdapter.ViewHolder.OnClickListener f29237la = new LauncherAdapter.ViewHolder.OnClickListener() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.11
        @Override // com.hex.wanshiwu.p345v2.vapp.LauncherAdapter.ViewHolder.OnClickListener
        /* renamed from: a */
        public void mo8882a(VAppData vAppData) {
            if (!vAppData.shareUrl.isEmpty()) {
                HeiKeJiDashboardFragment.this.m14420g(vAppData);
            }
        }

        @Override // com.hex.wanshiwu.p345v2.vapp.LauncherAdapter.ViewHolder.OnClickListener
        /* renamed from: b */
        public void mo8881b(VAppData vAppData) {
            if (vAppData.shareUrl.isEmpty() || SPRepo.m9034S().m9033T()) {
                HeiKeJiDashboardFragment.this.m14422f(vAppData);
                if (!HeiKeJiDashboardFragment.this.m14424e(vAppData)) {
                    if (vAppData.isFree || HeiKeJiDashboardFragment.this.m14459La()) {
                        HeiKeJiDashboardFragment.this.f29230ea.m8856f(vAppData);
                        return;
                    }
                    return;
                }
                return;
            }
            HeiKeJiDashboardFragment.this.m14447Xa();
        }
    };

    /* renamed from: Ta */
    public static Fragment m14451Ta() {
        return new HeiKeJiDashboardFragment();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_ni_dong_de_dashboard;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m14454Qa();
        m14453Ra();
        m14452Sa();
    }

    /* renamed from: La */
    public final boolean m14459La() {
        if (RouterUtil.m14682c()) {
            return true;
        }
        UserLogin userLogin = RouterUtil.f28741e;
        if (userLogin == null || !userLogin.discount || userLogin.buy_count <= 0 || userLogin.reduce_money <= 0) {
            if (m38814Ca().isFinishing()) {
                return false;
            }
            new AlertDialog.Builder(m38814Ca(), R.style.AlertDialogCustom).setTitle("过期提醒").mo20869a("您VIP已经过期，请充值后使用\n全网最牛逼的盒子，您值得拥有！").setPositiveButton(17039379, new DialogInterface.OnClickListener() { // from class: c.c.a.g.b.a.g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    HeiKeJiDashboardFragment.this.m14435b(dialogInterface, i);
                }
            }).setNegativeButton(17039369, null).m42684a();
        } else if (m38814Ca().isFinishing()) {
            return false;
        } else {
            AlertDialog.Builder title = new AlertDialog.Builder(m38814Ca(), R.style.AlertDialogCustom).setTitle("VIP升级提醒");
            title.mo20869a("您VIP已经过期，请充值后使用" + RouterUtil.f28741e.reduce_money + "元\n全网最牛逼的盒子，您值得拥有！").setPositiveButton(17039379, new DialogInterface.OnClickListener() { // from class: c.c.a.g.b.a.h
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    HeiKeJiDashboardFragment.this.m14444a(dialogInterface, i);
                }
            }).setNegativeButton(17039369, null).m42684a();
        }
        return false;
    }

    /* renamed from: Ma */
    public final void m14458Ma() {
        m14450Ua();
        m14446Ya();
    }

    /* renamed from: Na */
    public final void m14457Na() {
        this.refreshContainer.setRefreshing(true);
        m14455Pa();
        m14458Ma();
        m14456Oa();
    }

    /* renamed from: Oa */
    public final void m14456Oa() {
        m14449Va();
        m14445Za();
    }

    /* renamed from: Pa */
    public final void m14455Pa() {
        this.error_view.setVisibility(8);
    }

    /* renamed from: Qa */
    public final void m14454Qa() {
        this.error_view.setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HeiKeJiDashboardFragment.this.m14457Na();
            }
        });
    }

    /* renamed from: Ra */
    public final void m14453Ra() {
        this.heikejiContainer.setHasFixedSize(true);
        int a = (int) SizeUtil.m14511a(15.0f);
        this.heikejiContainer.m37547a(new GridSpacingItemDecoration(a, true, a, a));
        this.f29232ga = new StaggeredGridLayoutManager(3, 1);
        this.heikejiContainer.setLayoutManager(this.f29232ga);
        this.heikejiContainer.setItemAnimator(null);
        this.f29229da = new LauncherAdapter(new ImageLoaderHelper() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.13
            @Override // com.hex.wanshiwu.p345v2.util.ImageLoaderHelper
            /* renamed from: a */
            public void mo8925a(ImageView imageView, String str) {
                GlideUtil.m14699b(HeiKeJiDashboardFragment.this, imageView, str);
            }
        }, this.f29237la);
        this.heikejiContainer.setAdapter(this.f29229da);
    }

    /* renamed from: Sa */
    public final void m14452Sa() {
        this.refreshContainer.setColorSchemeResources(R.color.colorPrimary, R.color.colorPrimary, R.color.colorPrimary, R.color.colorPrimary, R.color.colorPrimary);
        this.refreshContainer.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.10
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            /* renamed from: a */
            public void mo10727a() {
                HeiKeJiDashboardFragment.this.m14457Na();
            }
        });
    }

    /* renamed from: Ua */
    public final void m14450Ua() {
        String l = SPRepo.m9034S().m8999l();
        if (!l.isEmpty()) {
            List list = (List) this.f29233ha.m15431a(l, new TypeToken<List<Banner>>() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.2
            }.getType());
            if (!list.isEmpty()) {
                this.f29231fa = new ImageLoopViewPagerAdapter(m38810Ea(), list, this.f29236ka) { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.3
                    @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                    /* renamed from: a */
                    public void mo9085a(ImageView imageView, int i, Banner banner) {
                        if (banner.icon.contains("http")) {
                            GlideUtil.m14702a(HeiKeJiDashboardFragment.this, imageView, banner.icon);
                            return;
                        }
                        HeiKeJiDashboardFragment heiKeJiDashboardFragment = HeiKeJiDashboardFragment.this;
                        GlideUtil.m14702a(heiKeJiDashboardFragment, imageView, AppApi.f28663b + banner.icon);
                    }
                };
                this.f29231fa.m14968a(this.adView);
            }
        }
    }

    /* renamed from: Va */
    public final void m14449Va() {
        String m = SPRepo.m9034S().m8997m();
        if (!m.isEmpty()) {
            try {
                m14443a((HeiKeJiV3Data) ((Result) this.f29233ha.m15431a(m, this.f29234ia)).f28655c);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: Wa */
    public final void m14448Wa() {
        this.error_view.setVisibility(0);
    }

    /* renamed from: Xa */
    public final void m14447Xa() {
        String str = "黑科技重磅升级,带有可分享角标的破解软件,长按支持分享,快分享给你的好朋友吧\n\n破解软件永久免费更新\n\n破解软件永久免费更新\n\n破解软件永久免费更新";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int indexOf = str.indexOf("可分享角标");
        int indexOf2 = str.indexOf("长按");
        int indexOf3 = str.indexOf("破解软件永久免费更新");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-65536);
        spannableStringBuilder.setSpan(foregroundColorSpan, indexOf, indexOf + 10, 33);
        spannableStringBuilder.setSpan(foregroundColorSpan, indexOf2, indexOf2 + 2, 33);
        spannableStringBuilder.setSpan(foregroundColorSpan, indexOf3, str.length(), 33);
        this.f29235ja = new AwesomeInfoDialog(m38810Ea()).m33233b("我知道了").m33247a(false).m33232c(new Closure() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.12
            @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
            /* renamed from: a */
            public void mo9084a() {
                SPRepo.m9034S().m9020aa();
                HeiKeJiDashboardFragment.this.f29235ja.m33244c();
            }
        }).m33245b((CharSequence) "重要提示").m33243c(R.drawable.ic_launcher).m33248a(spannableStringBuilder);
        this.f29235ja.m33242d();
    }

    /* renamed from: Ya */
    public final void m14446Ya() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15405a("index", (Number) 3);
        BDHttpApi.m14813b(new RetrofitResultObserver<List<Banner>>() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.4
            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9090a(int i, Result<List<Banner>> result) {
                super.mo9090a(i, result);
                if (i == 200) {
                    List<Banner> list = result.f28655c;
                    SPRepo.m9034S().m9004i(HeiKeJiDashboardFragment.this.f29233ha.m15437a(list));
                    if (HeiKeJiDashboardFragment.this.m38790V()) {
                        HeiKeJiDashboardFragment heiKeJiDashboardFragment = HeiKeJiDashboardFragment.this;
                        heiKeJiDashboardFragment.f29231fa = new ImageLoopViewPagerAdapter(heiKeJiDashboardFragment.m38810Ea(), list, HeiKeJiDashboardFragment.this.f29236ka) { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.4.1
                            @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                            /* renamed from: a */
                            public void mo9085a(ImageView imageView, int i2, Banner banner) {
                                if (banner.icon.contains("http")) {
                                    GlideUtil.m14702a(HeiKeJiDashboardFragment.this, imageView, banner.icon);
                                    return;
                                }
                                HeiKeJiDashboardFragment heiKeJiDashboardFragment2 = HeiKeJiDashboardFragment.this;
                                GlideUtil.m14702a(heiKeJiDashboardFragment2, imageView, AppApi.f28663b + banner.icon);
                            }
                        };
                        HeiKeJiDashboardFragment.this.f29231fa.m14968a(HeiKeJiDashboardFragment.this.adView);
                    }
                }
            }

            /* renamed from: a */
            public void mo9087b(List<Banner> list) {
            }

            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9088a(RetrofitResultObserver.RetrofitResultException retrofitResultException) {
                super.mo9088a(retrofitResultException);
            }
        }, jsonObject);
    }

    /* renamed from: Za */
    public final void m14445Za() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15405a("isinvited", (Number) 0);
        jsonObject.m15405a("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
        jsonObject.m15404a("checkcode", "15f4b04222b8c6d4");
        jsonObject.m15404a(VUserManagerService.ATTR_USER_VERSION, CommonUtil.m14714a(m38810Ea()));
        jsonObject.m15404a("sig", Sig.m8896a(m38810Ea()));
        RetrofitClient.m14846a().m14830c(NativeInvoker.m14375b(), RequestBody.m3142a(MediaType.m3229b("application/octet-stream"), NativeInvoker.m14378a(jsonObject.toString()))).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).mo4970a(new Observer<ResponseBody>() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.6
            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NonNull Disposable disposable) {
                HeiKeJiDashboardFragment.this.f29027ca.mo5602b(disposable);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo118a(@NonNull ResponseBody responseBody) {
                HeiKeJiDashboardFragment.this.refreshContainer.setRefreshing(false);
                try {
                    String a = Fuck.m14508a(responseBody.m3104a());
                    Result result = (Result) HeiKeJiDashboardFragment.this.f29233ha.m15431a(a, HeiKeJiDashboardFragment.this.f29234ia);
                    if (CommonUtil.m14711b(result.f28653a) == 200) {
                        SPRepo.m9034S().m9002j(a);
                        HeiKeJiDashboardFragment.this.m14443a((HeiKeJiV3Data) result.f28655c);
                        HeiKeJiDashboardFragment.this.m14455Pa();
                    } else {
                        HeiKeJiDashboardFragment.this.refreshContainer.setRefreshing(false);
                        if (SPRepo.m9034S().m8997m().isEmpty()) {
                            HeiKeJiDashboardFragment.this.m14448Wa();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (SPRepo.m9034S().m8997m().isEmpty()) {
                        HeiKeJiDashboardFragment.this.m14448Wa();
                    }
                    HeiKeJiDashboardFragment.this.refreshContainer.setRefreshing(false);
                }
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(@NonNull Throwable th) {
                HeiKeJiDashboardFragment.this.refreshContainer.setRefreshing(false);
                if (SPRepo.m9034S().m8997m().isEmpty()) {
                    HeiKeJiDashboardFragment.this.m14448Wa();
                }
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: la */
    public void mo9833la() {
        this.f29230ea.m8853h();
        super.mo9833la();
    }

    @Override // com.hex.wanshiwu.p345v2.vapp.VAppLaunchUI
    /* renamed from: d */
    public void mo8843d(VAppData vAppData) {
        this.refreshContainer.setEnabled(false);
    }

    /* renamed from: e */
    public final boolean m14424e(VAppData vAppData) {
        if (!(vAppData instanceof ADVAppData)) {
            return false;
        }
        ADVAppData aDVAppData = (ADVAppData) vAppData;
        if (CommonUtils.m8927a(aDVAppData.appPkg)) {
            return true;
        }
        SystemUtil.m31506a(m38810Ea(), aDVAppData.actionHref);
        return true;
    }

    /* renamed from: f */
    public final void m14422f(VAppData vAppData) {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("qcl_user_id", NativeInvoker.m14379a());
        bundle.putBoolean("qcl_is_vip", RouterUtil.m14682c());
        bundle.putString("qcl_channel_name", vAppData.appTitle);
        if (vAppData instanceof ADVAppData) {
            i = 1;
        } else {
            i = vAppData.isFree ? 2 : 0;
        }
        bundle.putInt("qcl_click_item_type", i);
        AbstractMovieApplication.analyticsInstance.m16660a("qcl_on_click_hei_ke_ji", bundle);
    }

    /* renamed from: g */
    public final void m14420g(VAppData vAppData) {
        HeiKeJiAppShareDialogFragment.f29223ra.m14460a(vAppData.appTitle, vAppData.shareUrl).m38827a(m38819A(), "hei_ke_ji_app_share_dialog");
    }

    @Override // com.hex.wanshiwu.p345v2.vapp.VAppLaunchUI
    /* renamed from: c */
    public void mo8845c(final VAppData vAppData) {
        new AlertDialog.Builder(m38810Ea(), R.style.AlertDialogCustom).setTitle("下载提醒").setMessage("当前网络不是wifi环境，会产生流量，确定要下载吗？ ").setPositiveButton(17039379, new DialogInterface.OnClickListener() { // from class: c.c.a.g.b.a.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HeiKeJiDashboardFragment.this.m14437a(vAppData, dialogInterface, i);
            }
        }).setNegativeButton(17039369, (DialogInterface.OnClickListener) null).show();
    }

    /* renamed from: b */
    public final List<VAppData> m14434b(HeiKeJiV3Data heiKeJiV3Data) {
        String str;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < heiKeJiV3Data.apks.size(); i++) {
            if (Build.VERSION.SDK_INT < 29 || heiKeJiV3Data.apks.get(i).android10 != 1) {
                VAppData parse = VAppData.parse(heiKeJiV3Data.apks.get(i));
                PackageAppData a = PackageAppDataStorage.m14852a().m14850a(parse.appPkg);
                if (a != null && !TextUtils.isEmpty(parse.appVersion) && (str = a.f28645c) != null && !str.equals(parse.appVersion)) {
                    parse.isNeedUpdate = true;
                }
                if (heiKeJiV3Data.apks.get(i).isfree != 0) {
                    arrayList.add(parse);
                } else {
                    arrayList2.add(parse);
                }
            }
        }
        for (int i2 = 0; i2 < 8 && i2 < arrayList2.size(); i2++) {
            ((VAppData) arrayList2.get(i2)).isHot = true;
        }
        List<VAppData> b = m14430b(heiKeJiV3Data.ads);
        ArrayList arrayList3 = new ArrayList();
        if (!RouterUtil.m14682c()) {
            arrayList3.addAll(b);
            Collections.shuffle(arrayList);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
        } else if (RouterUtil.m14684b()) {
            arrayList3.addAll(arrayList2.subList(0, 4));
            arrayList3.addAll(b);
            Collections.shuffle(arrayList);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2.subList(4, arrayList2.size()));
        } else {
            arrayList3.addAll(b);
            Collections.shuffle(arrayList);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
        }
        return arrayList3;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@androidx.annotation.NonNull View view, @Nullable Bundle bundle) {
        super.mo9235a(view, bundle);
        TextView textView = this.tips;
        textView.setText("  " + m38759b(R.string.hei_ke_ji_tips));
        this.f29230ea.m8874a(this);
        m14457Na();
    }

    /* renamed from: c */
    public final void m14427c(String str) {
        Intent a = ApkUtils.m14904a(m38814Ca(), str);
        if (a == null) {
            ToastUtil.m8893a("外部安装失败");
        } else {
            m38757b(a);
        }
    }

    /* renamed from: a */
    public final void m14443a(final HeiKeJiV3Data heiKeJiV3Data) {
        this.f29027ca.mo5602b(Single.m5658b(new Callable<List<VAppData>>() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.8
            @Override // java.util.concurrent.Callable
            public List<VAppData> call() throws Exception {
                return HeiKeJiDashboardFragment.this.m14434b(heiKeJiV3Data);
            }
        }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5667a(new Consumer<List<VAppData>>() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.7
            /* renamed from: a */
            public void accept(List<VAppData> list) throws Exception {
                HeiKeJiDashboardFragment.this.m14436a(list);
                HeiKeJiDashboardFragment.this.refreshContainer.setRefreshing(false);
            }
        }));
    }

    @Override // com.hex.wanshiwu.p345v2.vapp.VAppLaunchUI
    /* renamed from: c */
    public void mo8844c(String str, final String str2) {
        String str3 = "系统已安装" + str;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
        int indexOf = str3.indexOf(str);
        int length = str.length() + indexOf;
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(14, true), indexOf, length, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), indexOf, length, 33);
        final AwesomeInfoDialog awesomeInfoDialog = new AwesomeInfoDialog(m38810Ea());
        awesomeInfoDialog.m33233b("系统打开(推荐)").m33237a("立即使用").m33230d(new Closure() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.19
            @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
            /* renamed from: a */
            public void mo9084a() {
                awesomeInfoDialog.m33244c();
                HeiKeJiDashboardFragment.this.f29230ea.m8861d(str2);
            }
        }).m33236b(new Closure() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.18
            @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
            /* renamed from: a */
            public void mo9084a() {
                awesomeInfoDialog.m33244c();
                HeiKeJiDashboardFragment.this.f29230ea.m8858e(str2);
            }
        }).m33245b((CharSequence) "打开提醒").m33248a(spannableStringBuilder);
        awesomeInfoDialog.m33242d();
    }

    /* renamed from: a */
    public final void m14436a(List<VAppData> list) {
        this.f29232ga.m37049w(PadUtil.m8918a(m38810Ea()) ? 6 : 4);
        this.f29229da.m8889a(list);
    }

    /* renamed from: a */
    public /* synthetic */ void m14444a(DialogInterface dialogInterface, int i) {
        m38757b(RechargeActivity.newIntent(m38814Ca()));
    }

    @Override // com.hex.wanshiwu.p345v2.vapp.VAppLaunchUI
    /* renamed from: a */
    public void mo8852a() {
        new AlertDialog.Builder(m38810Ea(), R.style.AlertDialogCustom).setTitle("黑科技引擎提醒").setMessage("黑科技引擎准备中，稍后再试！ ").setNegativeButton(17039379, (DialogInterface.OnClickListener) null).show();
    }

    /* renamed from: a */
    public /* synthetic */ void m14437a(VAppData vAppData, DialogInterface dialogInterface, int i) {
        this.f29230ea.m8865c(vAppData);
    }

    @Override // com.hex.wanshiwu.p345v2.vapp.VAppLaunchUI
    /* renamed from: a */
    public void mo8850a(VAppData vAppData) {
        this.f29229da.m8890a(vAppData);
    }

    @Override // com.hex.wanshiwu.p345v2.vapp.VAppLaunchUI
    /* renamed from: a */
    public void mo8848a(String str, final String str2) {
        String str3 = str + "为破解版，无需二次付费\n安装到系统，享受极速体验\n备注：安装后，请回这里打开即可使用";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
        int indexOf = str3.indexOf(str);
        int length = str.length() + indexOf;
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(14, true), indexOf, length, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), indexOf, length, 33);
        final AwesomeInfoDialog awesomeInfoDialog = new AwesomeInfoDialog(m38810Ea());
        awesomeInfoDialog.m33233b("系统安装(推荐)").m33237a("立即使用").m33230d(new Closure() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.15
            @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
            /* renamed from: a */
            public void mo9084a() {
                awesomeInfoDialog.m33244c();
                HeiKeJiDashboardFragment.this.f29230ea.m8864c(str2);
            }
        }).m33236b(new Closure() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.14
            @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
            /* renamed from: a */
            public void mo9084a() {
                awesomeInfoDialog.m33244c();
                HeiKeJiDashboardFragment.this.f29230ea.m8858e(str2);
            }
        }).m33245b((CharSequence) "安装提醒").m33248a(spannableStringBuilder);
        awesomeInfoDialog.m33242d();
    }

    /* renamed from: b */
    public final List<VAppData> m14430b(List<ADConfig> list) {
        ArrayList arrayList = new ArrayList();
        for (ADConfig aDConfig : list) {
            arrayList.add(new ADVAppData(aDConfig.getTitle(), aDConfig.getHref(), aDConfig.getAttach(), aDConfig.pkgname));
        }
        return arrayList;
    }

    /* renamed from: b */
    public /* synthetic */ void m14435b(DialogInterface dialogInterface, int i) {
        m38757b(RechargeActivity.newIntent(m38814Ca()));
    }

    @Override // com.hex.wanshiwu.p345v2.vapp.VAppLaunchUI
    /* renamed from: b */
    public void mo8847b(VAppData vAppData) {
        this.refreshContainer.setEnabled(true);
        m14457Na();
    }

    @Override // com.hex.wanshiwu.p345v2.vapp.VAppLaunchUI
    /* renamed from: b */
    public void mo8846b(String str, final String str2) {
        String str3 = str + "已更新，请立刻更新.\n";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
        int indexOf = str3.indexOf(str);
        int length = str.length() + indexOf;
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(14, true), indexOf, length, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), indexOf, length, 33);
        final AwesomeInfoDialog awesomeInfoDialog = new AwesomeInfoDialog(m38810Ea());
        awesomeInfoDialog.m33233b("去更新(推荐)").m33237a("立即使用").m33247a(false).m33230d(new Closure() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.17
            @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
            /* renamed from: a */
            public void mo9084a() {
                awesomeInfoDialog.m33244c();
                HeiKeJiDashboardFragment.this.f29230ea.m8864c(str2);
            }
        }).m33236b(new Closure() { // from class: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment.16
            @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure
            /* renamed from: a */
            public void mo9084a() {
                awesomeInfoDialog.m33244c();
                HeiKeJiDashboardFragment.this.f29230ea.m8858e(str2);
            }
        }).m33245b((CharSequence) "更新提醒").m33248a(spannableStringBuilder);
        awesomeInfoDialog.m33242d();
    }

    @Override // com.hex.wanshiwu.p345v2.vapp.VAppLaunchUI
    /* renamed from: a */
    public void mo8851a(Intent intent) {
        m38814Ca().startActivity(intent);
    }

    @Override // com.hex.wanshiwu.p345v2.vapp.VAppLaunchUI
    /* renamed from: a */
    public void mo8849a(String str) {
        m14427c(str);
    }
}
