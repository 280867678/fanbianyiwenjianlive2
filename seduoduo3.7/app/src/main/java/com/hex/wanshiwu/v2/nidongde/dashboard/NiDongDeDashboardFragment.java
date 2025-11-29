package com.hex.wanshiwu.v2.nidongde.dashboard;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.entity.VideoCategory;
import com.fanchen.imovie.util.SystemUtil;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.hex.entity.AppItems;
import com.hex.entity.Banner;
import com.hex.entity.NiDongDeV3Data;
import com.hex.entity.Videosource;
import com.hex.specific.config.SpecificConfig;
import com.hex.wanshiwu.base.BaseViewPagerAdapter;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.http.RetrofitResultObserver;
import com.hex.wanshiwu.http.api.AppApi;
import com.hex.wanshiwu.http.api.BDHttpApi;
import com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter;
import com.hex.wanshiwu.ui.RecyclerViewGridDivider;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.fuck.Fuck;
import com.hex.wanshiwu.v2.model.p352ad.ADConfig;
import com.hex.wanshiwu.v2.model.p352ad.ADVideoCategory;
import com.hex.wanshiwu.v2.nidongde.engine.xiangjiao.XiagnjiaoImpl;
import com.hex.wanshiwu.v2.p353na.NativeInvoker;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.util.Sig;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.util.CommonUtil;
import com.hex.wanshiwu.util.GlideUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.jude.rollviewpager.RollPagerView;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MutableCollectionsJVM;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: NiDongDeDashboardFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment */
/* loaded from: classes2.dex */
public final class NiDongDeDashboardFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f29558da = new Companion(null);

    /* renamed from: ea */
    public BaseViewPagerAdapter<Banner> f29559ea;

    /* renamed from: fa */
    public NiDongDeChannelAdapter f29560fa;

    /* renamed from: ga */
    public StaggeredGridLayoutManager f29561ga;
    @NotNull

    /* renamed from: ia */
    public final String f29563ia;
    @NotNull

    /* renamed from: ha */
    public final Gson f29562ha = new Gson();
    @NotNull

    /* renamed from: ja */
    public final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f29564ja = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment$listener$1
        @Override // com.jude.rollviewpager.OnItemClickListener
        /* renamed from: a */
        public void mo8697a(int i) {
        }

        @Override // com.hex.wanshiwu.base.BaseViewPagerAdapter.OnAutoViewPagerItemClickListener
        /* renamed from: a */
        public void mo9086a(int i, @NotNull Object o) {
            Intrinsics.m3923c(o, "o");
            Banner banner = (Banner) o;
            String url = banner.href;
            Intrinsics.m3926b(url, "url");
            int length = url.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = Intrinsics.m3936a(url.charAt(!z ? i2 : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i2++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (!Intrinsics.m3933a((Object) url.subSequence(i2, length + 1).toString(), (Object) "")) {
                if (banner.linktype == 2) {
                    SystemUtil.m31506a(NiDongDeDashboardFragment.this.m38733e(), banner.href);
                } else {
                    RouterUtil.m14687a(NiDongDeDashboardFragment.this.m38733e(), banner.href);
                }
            }
        }
    };

    /* compiled from: NiDongDeDashboardFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment$Companion */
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
        public final Fragment m13827a() {
            return new NiDongDeDashboardFragment();
        }
    }

    /* compiled from: NiDongDeDashboardFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment$ResultNiDongDeType */
    /* loaded from: classes2.dex */
    public static final class ResultNiDongDeType extends TypeToken<Result<NiDongDeV3Data>> {
    }

    public NiDongDeDashboardFragment() {
        String simpleName = NiDongDeDashboardFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "NiDongDeDashboardFragment::class.java.simpleName");
        this.f29563ia = simpleName;
    }

    @JvmStatic
    @NotNull
    /* renamed from: Ta */
    public static final Fragment m13845Ta() {
        return f29558da.m13827a();
    }

    /* renamed from: f */
    public static final void m13829f(NiDongDeDashboardFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13851Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_ni_dong_de_dashboard;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        View R = m38794R();
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.tips))).setText(Intrinsics.m3930a("  ", (Object) m38759b(R.string.ni_dong_de_tips)));
        m13848Qa();
        m13847Ra();
        m13846Sa();
        m13851Na();
    }

    /* renamed from: La */
    public final void m13853La() {
        m13844Ua();
        m13841Xa();
    }

    /* renamed from: Ma */
    public final void m13852Ma() {
        m13843Va();
        m13840Ya();
    }

    /* renamed from: Na */
    public final void m13851Na() {
        View R = m38794R();
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshContainer))).setRefreshing(true);
        m13849Pa();
        m13850Oa();
        m13852Ma();
        m13853La();
    }

    /* renamed from: Oa */
    public final void m13850Oa() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME, "categoryhot.json");
        BDHttpApi.m14810c(new RetrofitResultObserver<Videosource>() { // from class: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment$fetchVideoChannelExtraConfig$1
            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9090a(int i, @NotNull Result<Videosource> result) {
                Videosource videosource;
                Intrinsics.m3923c(result, "result");
                super.mo9090a(i, result);
                if (i == 200 && (videosource = result.f28655c) != null) {
                    if (!Intrinsics.m3933a((Object) videosource.xiangjiaov2, (Object) "")) {
                        XiagnjiaoImpl.f29678a = videosource.xiangjiaov2;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiangjiao_api, (Object) "")) {
                        AppConst.XiangJiaoConfig.f28940a = videosource.xiangjiao_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xfb_api_v2, (Object) "")) {
                        AppConst.XFBConfig.f28937a = videosource.xfb_api_v2;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.meimeng, (Object) "")) {
                        AppConst.MeiMengConfig.m14664a(videosource.meimeng);
                    }
                    if (!Intrinsics.m3933a((Object) videosource.meimeng_video, (Object) "")) {
                        AppConst.MeiMengConfig.f28869e = videosource.meimeng_video;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiaozhu_video, (Object) "")) {
                        AppConst.XiaoZhuConfig.f28948b = videosource.xiaozhu_video;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiaozhu_pic, (Object) "")) {
                        AppConst.XiaoZhuConfig.f28949c = videosource.xiaozhu_pic;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiaozhu_pv, (Object) "")) {
                        AppConst.XiaoZhuConfig.f28950d = videosource.xiaozhu_pv;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiaozhu_base_url, (Object) "")) {
                        AppConst.XiaoZhuConfig.f28947a = videosource.xiaozhu_base_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.maomi_base_url, (Object) "")) {
                        AppConst.MaoMiConfig.m14666a(videosource.maomi_base_url);
                    }
                    if (!Intrinsics.m3933a((Object) videosource.lutu_host_url, (Object) "")) {
                        AppConst.LutubeConfig.f28832a = videosource.lutu_host_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.lutu_version, (Object) "")) {
                        AppConst.LutubeConfig.f28836e = videosource.lutu_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.nana_host_url, (Object) "")) {
                        AppConst.NaNaConfig.f28870a = videosource.nana_host_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ya_bo_api, (Object) "")) {
                        AppConst.YaBoYuLeConfig.f28981a = videosource.ya_bo_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ya_bo_original, (Object) "")) {
                        AppConst.YaBoYuLeConfig.f28982b = videosource.ya_bo_original;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ya_bo_refer, (Object) "")) {
                        AppConst.YaBoYuLeConfig.f28985e = videosource.ya_bo_refer;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ya_bo_jwt_token, (Object) "")) {
                        AppConst.YaBoYuLeConfig.f28987g = videosource.ya_bo_jwt_token;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ya_bo_bundle_id, (Object) "")) {
                        AppConst.YaBoYuLeConfig.f28983c = videosource.ya_bo_bundle_id;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ya_bo_ua, (Object) "")) {
                        AppConst.YaBoYuLeConfig.f28984d = videosource.ya_bo_ua;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ya_bo_version, (Object) "")) {
                        AppConst.YaBoYuLeConfig.f28986f = videosource.ya_bo_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ai_qu_api, (Object) "")) {
                        AppConst.AiQuConfig.f28762a = videosource.ai_qu_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ba_le_api, (Object) "")) {
                        AppConst.BaLeConfig.f28764a = videosource.ba_le_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.wowo_api, (Object) "")) {
                        AppConst.WoWoConfig.f28934a = videosource.wowo_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.wowo_token, (Object) "")) {
                        AppConst.WoWoConfig.f28935b = videosource.wowo_token;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.hx_api, (Object) "")) {
                        AppConst.HXConfig.f28796a = videosource.hx_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.hx_img_api, (Object) "")) {
                        AppConst.HXConfig.f28797b = videosource.hx_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.qiukui_api, (Object) "")) {
                        AppConst.QiuKuiConfig.f28897a = videosource.qiukui_api;
                    }
                    int i2 = videosource.video_try_play_time;
                    if (i2 != -1) {
                        AppConst.VideoPlayConfig.f28931b = i2;
                    }
                    int i3 = videosource.dsp_try_play_time;
                    if (i3 != -1) {
                        AppConst.VideoPlayConfig.f28931b = i3;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.hg_api, (Object) "")) {
                        AppConst.HGConfig.f28786a = videosource.hg_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.hg_token, (Object) "")) {
                        AppConst.HGConfig.f28789d = videosource.hg_token;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.hg_img_api, (Object) "")) {
                        AppConst.HGConfig.f28791f = videosource.hg_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.hg_video_api, (Object) "")) {
                        AppConst.HGConfig.f28793h = videosource.hg_video_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.hg_app_version, (Object) "")) {
                        AppConst.HGConfig.f28794i = videosource.hg_app_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.cm_api, (Object) "")) {
                        AppConst.CMConfig.f28767a = videosource.cm_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.cm_img_api, (Object) "")) {
                        AppConst.CMConfig.f28768b = videosource.cm_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.zb_first_url, (Object) "")) {
                        AppConst.ZhiBoConfig.f29005a = videosource.zb_first_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.zb_second_url, (Object) "")) {
                        AppConst.ZhiBoConfig.f29006b = videosource.zb_second_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.yumi_api, (Object) "")) {
                        AppConst.YuMiConfig.f28997a = videosource.yumi_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.fg_app_status, (Object) "")) {
                        AppConst.FGConfig.f28776c = videosource.fg_app_status;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.fg_version, (Object) "")) {
                        AppConst.FGConfig.f28778e = videosource.fg_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.fg_key_1, (Object) "")) {
                        AppConst.FGConfig.f28779f = videosource.fg_key_1;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xrk_api, (Object) "")) {
                        AppConst.XRKConfig.f28938a = videosource.xrk_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xrk_img_api, (Object) "")) {
                        AppConst.XRKConfig.f28939b = videosource.xrk_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.sg_v2_api, (Object) "")) {
                        AppConst.SGConfig.f28907a = videosource.sg_v2_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.sg_v2_img_api, (Object) "")) {
                        AppConst.SGConfig.f28908b = videosource.sg_v2_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.qk_v2_api, (Object) "")) {
                        AppConst.QKConfig.f28884a = videosource.qk_v2_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.qk_v2_img_api, (Object) "")) {
                        AppConst.QKConfig.f28885b = videosource.qk_v2_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.qk_v2_video_api, (Object) "")) {
                        AppConst.QKConfig.f28886c = videosource.qk_v2_video_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ytb_api, (Object) "")) {
                        AppConst.YTBConfig.f28969a = videosource.ytb_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ytb_img_api, (Object) "")) {
                        AppConst.YTBConfig.f28970b = videosource.ytb_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ytb_video_api, (Object) "")) {
                        AppConst.YTBConfig.f28971c = videosource.ytb_video_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.mt_v2_api, (Object) "")) {
                        AppConst.MTConfig.f28850a = videosource.mt_v2_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.hg_search_img_api, (Object) "")) {
                        AppConst.HGConfig.f28792g = videosource.hg_search_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.zyd_api, (Object) "")) {
                        AppConst.ZYDConfig.f29001c = videosource.zyd_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.zyd_fetch_ip_url, (Object) "")) {
                        AppConst.ZYDConfig.f28999a = videosource.zyd_fetch_ip_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.tom_api, (Object) "")) {
                        AppConst.TomConfig.f28928a = videosource.tom_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.yj_api, (Object) "")) {
                        AppConst.YaoJingConfig.f28988a = videosource.yj_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.yj_version, (Object) "")) {
                        AppConst.YaoJingConfig.f28989b = videosource.yj_version;
                    }
                    if (videosource.lsj_key_of_randomVars != null) {
                        AppConst.LSJConfig.f28821f.clear();
                        List<String> list = AppConst.LSJConfig.f28821f;
                        List<String> list2 = videosource.lsj_key_of_randomVars;
                        Intrinsics.m3926b(list2, "data.lsj_key_of_randomVars");
                        list.addAll(list2);
                    }
                    if (videosource.lsj_request_dev_random_times != null) {
                        AppConst.LSJConfig.f28819d.clear();
                        List<Integer> list3 = AppConst.LSJConfig.f28819d;
                        List<Integer> list4 = videosource.lsj_request_dev_random_times;
                        Intrinsics.m3926b(list4, "data.lsj_request_dev_random_times");
                        list3.addAll(list4);
                    }
                    if (!Intrinsics.m3933a((Object) videosource.lsj_img_api, (Object) "")) {
                        AppConst.LSJConfig.f28820e = videosource.lsj_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.lsj_version, (Object) "")) {
                        AppConst.LSJConfig.f28818c = videosource.lsj_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.md_version, (Object) "")) {
                        AppConst.MDConfig.f28845f = videosource.md_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.md_fetch_config_url_v2, (Object) "")) {
                        AppConst.MDConfig.f28840a = videosource.md_fetch_config_url_v2;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ks_x_auth, (Object) "")) {
                        AppConst.KSConfig.f28809a = videosource.ks_x_auth;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ks_version, (Object) "")) {
                        AppConst.KSConfig.f28811c = videosource.ks_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ks_referer, (Object) "")) {
                        AppConst.KSConfig.f28812d = videosource.ks_referer;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.yt_api, (Object) "")) {
                        AppConst.YTConfig.f28972a = videosource.yt_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.yt_img_api, (Object) "")) {
                        AppConst.YTConfig.f28976e = videosource.yt_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.yt_key, (Object) "")) {
                        AppConst.YTConfig.f28974c = videosource.yt_key;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.yt_secrect, (Object) "")) {
                        AppConst.YTConfig.f28975d = videosource.yt_secrect;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.yt_video_api, (Object) "")) {
                        AppConst.YTConfig.f28977f = videosource.yt_video_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.smt_api, (Object) "")) {
                        AppConst.SMTConfig.f28909a = videosource.smt_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.smt_version, (Object) "")) {
                        AppConst.SMTConfig.f28910b = videosource.smt_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.wqsq_api, (Object) "")) {
                        AppConst.WQSQConfig.f28933a = videosource.wqsq_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.dxj_api, (Object) "")) {
                        AppConst.DXJConfig.f28771a = videosource.dxj_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.dxj_chang_video_api, (Object) "")) {
                        AppConst.DXJConfig.f28772b = videosource.dxj_chang_video_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.dxj_duan_video_api, (Object) "")) {
                        AppConst.DXJConfig.f28773c = videosource.dxj_duan_video_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.nmsp_api, (Object) "")) {
                        AppConst.NingMengConfig.f28878a = videosource.nmsp_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.nmsp_version, (Object) "")) {
                        AppConst.NingMengConfig.f28880c = videosource.nmsp_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.nmsp_app_type, (Object) "")) {
                        AppConst.NingMengConfig.f28881d = videosource.nmsp_app_type;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.avf_api, (Object) "")) {
                        AppConst.AVFConfig.f28753a = videosource.avf_api;
                    }
                    if (videosource.avf_key_of_randomVars != null) {
                        AppConst.AVFConfig.f28760h.clear();
                        List<String> list5 = AppConst.AVFConfig.f28760h;
                        List<String> list6 = videosource.avf_key_of_randomVars;
                        Intrinsics.m3926b(list6, "data.avf_key_of_randomVars");
                        list5.addAll(list6);
                    }
                    if (videosource.avf_request_dev_random_times != null) {
                        AppConst.AVFConfig.f28759g.clear();
                        List<Integer> list7 = AppConst.AVFConfig.f28759g;
                        List<Integer> list8 = videosource.avf_request_dev_random_times;
                        Intrinsics.m3926b(list8, "data.avf_request_dev_random_times");
                        list7.addAll(list8);
                    }
                    if (!Intrinsics.m3933a((Object) videosource.avf_img_api, (Object) "")) {
                        AppConst.AVFConfig.f28758f = videosource.avf_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.avf_version, (Object) "")) {
                        AppConst.AVFConfig.f28757e = videosource.avf_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.shan_que_api, (Object) "")) {
                        AppConst.ShanQueConfig.f28914a = videosource.shan_que_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.qi_you_api, (Object) "")) {
                        AppConst.QiYouConfig.f28887a = videosource.qi_you_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.qi_you_version, (Object) "")) {
                        AppConst.QiYouConfig.f28888b = videosource.qi_you_version;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.qi_you_bundle_id, (Object) "")) {
                        AppConst.QiYouConfig.f28894h = videosource.qi_you_bundle_id;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.you_shou_api, (Object) "")) {
                        AppConst.YouShouConfig.f28990a = videosource.you_shou_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.you_shou_img_api, (Object) "")) {
                        AppConst.YouShouConfig.f28991b = videosource.you_shou_img_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.you_shou_img_decrypt_iv, (Object) "")) {
                        AppConst.YouShouConfig.f28994e = videosource.you_shou_img_decrypt_iv;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.you_shou_img_decrypt_key, (Object) "")) {
                        AppConst.YouShouConfig.f28993d = videosource.you_shou_img_decrypt_key;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ri_ye_img_url, (Object) "")) {
                        AppConst.RiYeConfig.f28899a = videosource.ri_ye_img_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.ri_ye_video_url, (Object) "")) {
                        AppConst.RiYeConfig.f28900b = videosource.ri_ye_video_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.qi_you_img_url, (Object) "")) {
                        AppConst.QiYouConfig.f28891e = videosource.qi_you_img_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.qi_you_video_url, (Object) "")) {
                        AppConst.QiYouConfig.f28890d = videosource.qi_you_video_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiong_mao_fetch_config_url, (Object) "")) {
                        AppConst.XiongMaoConfig.f28952a = videosource.xiong_mao_fetch_config_url;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiong_mao_api, (Object) "")) {
                        AppConst.XiongMaoConfig.f28953b = videosource.xiong_mao_api;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiong_mao_version_name, (Object) "")) {
                        AppConst.XiongMaoConfig.f28954c = videosource.xiong_mao_version_name;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiong_mao_version_code, (Object) "")) {
                        AppConst.XiongMaoConfig.f28955d = videosource.xiong_mao_version_code;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiong_mao_down_from, (Object) "")) {
                        AppConst.XiongMaoConfig.f28961j = videosource.xiong_mao_down_from;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiong_mao_pkg_name, (Object) "")) {
                        AppConst.XiongMaoConfig.f28962k = videosource.xiong_mao_pkg_name;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiong_mao_sig, (Object) "")) {
                        AppConst.XiongMaoConfig.f28963l = videosource.xiong_mao_sig;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiong_mao_app_name, (Object) "")) {
                        AppConst.XiongMaoConfig.f28964m = videosource.xiong_mao_app_name;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.xiong_mao_video_play_refer, (Object) "")) {
                        AppConst.XiongMaoConfig.f28966o = videosource.xiong_mao_video_play_refer;
                    }
                    if (!Intrinsics.m3933a((Object) videosource.lai_liao_api, (Object) "")) {
                        AppConst.LaiLiaoConfig.f28825a = videosource.lai_liao_api;
                    }
                }
            }
        }, jsonObject);
    }

    /* renamed from: Pa */
    public final void m13849Pa() {
        View R = m38794R();
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.error_view))).setVisibility(8);
    }

    /* renamed from: Qa */
    public final void m13848Qa() {
        View R = m38794R();
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.error_view))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.f.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NiDongDeDashboardFragment.m13837a(NiDongDeDashboardFragment.this, view);
            }
        });
    }

    /* renamed from: Ra */
    public final void m13847Ra() {
        this.f29560fa = new NiDongDeChannelAdapter(m38814Ca(), this);
        View R = m38794R();
        View view = null;
        RecyclerView recyclerView = (RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.niDongDeContainer));
        NiDongDeChannelAdapter niDongDeChannelAdapter = this.f29560fa;
        if (niDongDeChannelAdapter != null) {
            recyclerView.setAdapter(niDongDeChannelAdapter);
            View R2 = m38794R();
            ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.niDongDeContainer))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(15.0f), false, 0, 0, 14, null));
            this.f29561ga = new StaggeredGridLayoutManager(3, 1);
            View R3 = m38794R();
            RecyclerView recyclerView2 = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.niDongDeContainer));
            StaggeredGridLayoutManager staggeredGridLayoutManager = this.f29561ga;
            if (staggeredGridLayoutManager != null) {
                recyclerView2.setLayoutManager(staggeredGridLayoutManager);
                View R4 = m38794R();
                if (R4 != null) {
                    view = R4.findViewById(C5413R.C5417id.niDongDeContainer);
                }
                ((RecyclerView) view).m37547a(new RecyclerViewGridDivider(m38707l()));
                return;
            }
            Intrinsics.m3918f("layoutManager");
            throw null;
        }
        Intrinsics.m3918f("contentAdapter");
        throw null;
    }

    /* renamed from: Sa */
    public final void m13846Sa() {
        View R = m38794R();
        View view = null;
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshContainer))).setColorSchemeResources(R.color.colorPrimary);
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.refreshContainer);
        }
        ((SwipeRefreshLayout) view).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: c.c.a.g.c.f.d
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            /* renamed from: a */
            public final void mo10727a() {
                NiDongDeDashboardFragment.m13829f(NiDongDeDashboardFragment.this);
            }
        });
    }

    /* renamed from: Ua */
    public final void m13844Ua() {
        String content = SPRepo.m9034S().m8971z();
        Intrinsics.m3926b(content, "content");
        if (!(content.length() == 0)) {
            final List list = (List) this.f29562ha.m15431a(content, new TypeToken<List<? extends Banner>>() { // from class: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment$readCacheBannerData$type$1
            }.getType());
            if (!list.isEmpty()) {
                final FragmentActivity e = m38733e();
                final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> onAutoViewPagerItemClickListener = this.f29564ja;
                this.f29559ea = new ImageLoopViewPagerAdapter(list, e, onAutoViewPagerItemClickListener) { // from class: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment$readCacheBannerData$1

                    /* renamed from: g */
                    public final /* synthetic */ List<Banner> f29565g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(e, list, onAutoViewPagerItemClickListener);
                        this.f29565g = list;
                    }

                    @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                    /* renamed from: a */
                    public void mo9085a(@NotNull ImageView view, int i, @NotNull Banner o) {
                        Intrinsics.m3923c(view, "view");
                        Intrinsics.m3923c(o, "o");
                        String str = o.icon;
                        Intrinsics.m3926b(str, "o.icon");
                        if (StringsKt__StringsKt.m3696a((CharSequence) str, (CharSequence) "http", false, 2, (Object) null)) {
                            FragmentActivity e2 = NiDongDeDashboardFragment.this.m38733e();
                            Intrinsics.m3934a(e2);
                            GlideUtil.m14703a(e2, view, o.icon);
                            return;
                        }
                        FragmentActivity e3 = NiDongDeDashboardFragment.this.m38733e();
                        Intrinsics.m3934a(e3);
                        GlideUtil.m14703a(e3, view, Intrinsics.m3930a(AppApi.f28663b, (Object) o.icon));
                    }
                };
                BaseViewPagerAdapter<Banner> baseViewPagerAdapter = this.f29559ea;
                View view = null;
                if (baseViewPagerAdapter != null) {
                    View R = m38794R();
                    if (R != null) {
                        view = R.findViewById(C5413R.C5417id.adContainer);
                    }
                    baseViewPagerAdapter.m14968a((RollPagerView) view);
                    return;
                }
                Intrinsics.m3918f("adAdapter");
                throw null;
            }
        }
    }

    /* renamed from: Va */
    public final void m13843Va() {
        String content = SPRepo.m9034S().m9067A();
        Intrinsics.m3926b(content, "content");
        if (!(content.length() == 0)) {
            try {
                M m = ((Result) this.f29562ha.m15431a(content, new ResultNiDongDeType().getType())).f28655c;
                Intrinsics.m3926b(m, "result.value");
                m13839a((NiDongDeV3Data) m);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: Wa */
    public final void m13842Wa() {
        View R = m38794R();
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.error_view))).setVisibility(0);
    }

    /* renamed from: Xa */
    public final void m13841Xa() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15405a("index", (Number) 2);
        BDHttpApi.m14813b(new RetrofitResultObserver<List<? extends Banner>>() { // from class: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment$updateBannerData$1
            @Override // com.hex.wanshiwu.http.RetrofitResultObserver, io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NotNull Disposable d) {
                CompositeDisposable compositeDisposable;
                Intrinsics.m3923c(d, "d");
                super.mo119a(d);
                compositeDisposable = NiDongDeDashboardFragment.this.f29027ca;
                compositeDisposable.mo5602b(d);
            }

            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9090a(int i, @NotNull Result<List<? extends Banner>> result) {
                Gson gson;
                final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener onAutoViewPagerItemClickListener;
                BaseViewPagerAdapter baseViewPagerAdapter;
                Intrinsics.m3923c(result, "result");
                super.mo9090a(i, result);
                if (i == 200) {
                    final List<? extends Banner> list = result.f28655c;
                    SPRepo S = SPRepo.m9034S();
                    gson = NiDongDeDashboardFragment.this.f29562ha;
                    S.m8974x(gson.m15437a(list));
                    NiDongDeDashboardFragment niDongDeDashboardFragment = NiDongDeDashboardFragment.this;
                    final FragmentActivity e = niDongDeDashboardFragment.m38733e();
                    onAutoViewPagerItemClickListener = NiDongDeDashboardFragment.this.f29564ja;
                    final NiDongDeDashboardFragment niDongDeDashboardFragment2 = NiDongDeDashboardFragment.this;
                    niDongDeDashboardFragment.f29559ea = new ImageLoopViewPagerAdapter(list, e, onAutoViewPagerItemClickListener) { // from class: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment$updateBannerData$1$onResultCode$1

                        /* renamed from: g */
                        public final /* synthetic */ List<Banner> f29566g;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(e, list, onAutoViewPagerItemClickListener);
                            this.f29566g = list;
                        }

                        @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                        /* renamed from: a */
                        public void mo9085a(@NotNull ImageView view, int i2, @NotNull Banner o) {
                            Intrinsics.m3923c(view, "view");
                            Intrinsics.m3923c(o, "o");
                            String str = o.icon;
                            Intrinsics.m3926b(str, "o as Banner).icon");
                            if (StringsKt__StringsKt.m3696a((CharSequence) str, (CharSequence) "http", false, 2, (Object) null)) {
                                FragmentActivity e2 = NiDongDeDashboardFragment.this.m38733e();
                                Intrinsics.m3934a(e2);
                                GlideUtil.m14703a(e2, view, o.icon);
                                return;
                            }
                            FragmentActivity e3 = NiDongDeDashboardFragment.this.m38733e();
                            Intrinsics.m3934a(e3);
                            GlideUtil.m14703a(e3, view, Intrinsics.m3930a(AppApi.f28663b, (Object) o.icon));
                        }
                    };
                    baseViewPagerAdapter = NiDongDeDashboardFragment.this.f29559ea;
                    View view = null;
                    if (baseViewPagerAdapter != null) {
                        View R = NiDongDeDashboardFragment.this.m38794R();
                        if (R != null) {
                            view = R.findViewById(C5413R.C5417id.adContainer);
                        }
                        baseViewPagerAdapter.m14968a((RollPagerView) view);
                        return;
                    }
                    Intrinsics.m3918f("adAdapter");
                    throw null;
                }
            }
        }, jsonObject);
    }

    /* renamed from: Ya */
    public final void m13840Ya() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15405a("fuckcrack", Long.valueOf(System.currentTimeMillis()));
        jsonObject.m15404a(VUserManagerService.ATTR_USER_VERSION, CommonUtil.m14714a(m38810Ea()));
        jsonObject.m15404a("sig", Sig.m8896a(m38810Ea()));
        RetrofitClient.m14846a().m14821g(NativeInvoker.m14375b(), RequestBody.m3142a(MediaType.m3229b("application/octet-stream"), NativeInvoker.m14378a(jsonObject.toString()))).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).mo4970a(new Observer<ResponseBody>() { // from class: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment$updateChannelData$1
            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NotNull Disposable d) {
                CompositeDisposable compositeDisposable;
                Intrinsics.m3923c(d, "d");
                compositeDisposable = NiDongDeDashboardFragment.this.f29027ca;
                compositeDisposable.mo5602b(d);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo118a(@NotNull ResponseBody responseBody) {
                Gson gson;
                Intrinsics.m3923c(responseBody, "responseBody");
                View R = NiDongDeDashboardFragment.this.m38794R();
                boolean z = false;
                ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshContainer))).setRefreshing(false);
                try {
                    String a = Fuck.m14508a(responseBody.m3104a());
                    gson = NiDongDeDashboardFragment.this.f29562ha;
                    Result result = (Result) gson.m15431a(a, new NiDongDeDashboardFragment.ResultNiDongDeType().getType());
                    if (CommonUtil.m14711b(result.f28653a) == (SpecificConfig.f28516i ? 200 : 0)) {
                        SPRepo.m9034S().m8972y(a);
                        NiDongDeDashboardFragment niDongDeDashboardFragment = NiDongDeDashboardFragment.this;
                        M m = result.f28655c;
                        Intrinsics.m3926b(m, "result.value");
                        niDongDeDashboardFragment.m13839a((NiDongDeV3Data) m);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    String A = SPRepo.m9034S().m9067A();
                    Intrinsics.m3926b(A, "getInstance().fetchNiDongDeContent()");
                    if (A.length() == 0) {
                        z = true;
                    }
                    if (z) {
                        NiDongDeDashboardFragment.this.m13842Wa();
                    }
                }
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(@NotNull Throwable e) {
                Intrinsics.m3923c(e, "e");
                View R = NiDongDeDashboardFragment.this.m38794R();
                boolean z = false;
                ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshContainer))).setRefreshing(false);
                String A = SPRepo.m9034S().m9067A();
                Intrinsics.m3926b(A, "getInstance().fetchNiDongDeContent()");
                if (A.length() == 0) {
                    z = true;
                }
                if (z) {
                    NiDongDeDashboardFragment.this.m13842Wa();
                }
            }
        });
    }

    /* renamed from: a */
    public static final void m13837a(NiDongDeDashboardFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13851Na();
    }

    /* renamed from: a */
    public final void m13839a(NiDongDeV3Data niDongDeV3Data) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<VideoCategory> arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (!niDongDeV3Data.apps.isEmpty()) {
            List<AppItems> list = niDongDeV3Data.apps;
            Intrinsics.m3926b(list, "responseData.apps");
            MutableCollectionsJVM.m4200c(list);
            int size = niDongDeV3Data.apps.size() - 1;
            if (size >= 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (niDongDeV3Data.apps.get(i).enabled) {
                        VideoCategory videoCategory = new VideoCategory();
                        videoCategory.setPosition(niDongDeV3Data.apps.get(i).position);
                        videoCategory.setHot(niDongDeV3Data.apps.get(i).hot);
                        videoCategory.setTitle(niDongDeV3Data.apps.get(i).title);
                        videoCategory.setType(niDongDeV3Data.apps.get(i).type);
                        videoCategory.setUrl(niDongDeV3Data.apps.get(i).url);
                        videoCategory.isFree = niDongDeV3Data.apps.get(i).isfree;
                        videoCategory.setSuccess(true);
                        videoCategory.icon = niDongDeV3Data.apps.get(i).icon;
                        videoCategory.channels = niDongDeV3Data.apps.get(i).channel;
                        if (videoCategory.isFree) {
                            arrayList3.add(videoCategory);
                        } else if (videoCategory.isHot()) {
                            arrayList2.add(videoCategory);
                        } else {
                            arrayList4.add(videoCategory);
                        }
                    }
                    if (i2 > size) {
                        break;
                    }
                    i = i2;
                }
            }
            List<ADConfig> list2 = niDongDeV3Data.ads;
            Intrinsics.m3926b(list2, "responseData.ads");
            List<ADVideoCategory> a = m13834a(list2);
            int i3 = 4;
            if (!RouterUtil.m14682c()) {
                arrayList.addAll(a);
                arrayList.addAll(arrayList3);
                arrayList.addAll(arrayList2);
                arrayList.addAll(arrayList4);
            } else if (RouterUtil.m14684b()) {
                arrayList.addAll(arrayList2.subList(0, 4));
                arrayList.addAll(a);
                arrayList.addAll(arrayList2.subList(4, arrayList2.size()));
                arrayList.addAll(arrayList4);
                for (VideoCategory videoCategory2 : arrayList3) {
                    videoCategory2.isFree = false;
                    videoCategory2.setHot(false);
                }
                arrayList.addAll(arrayList3);
            } else {
                arrayList.addAll(a);
                arrayList.addAll(arrayList2);
                arrayList.addAll(arrayList4);
                for (VideoCategory videoCategory3 : arrayList3) {
                    videoCategory3.isFree = false;
                    videoCategory3.setHot(false);
                }
                arrayList.addAll(arrayList3);
            }
            StaggeredGridLayoutManager staggeredGridLayoutManager = this.f29561ga;
            if (staggeredGridLayoutManager != null) {
                if (PadUtil.m8918a(m38810Ea())) {
                    i3 = 6;
                }
                staggeredGridLayoutManager.m37049w(i3);
                NiDongDeChannelAdapter niDongDeChannelAdapter = this.f29560fa;
                if (niDongDeChannelAdapter != null) {
                    niDongDeChannelAdapter.m14973b(arrayList);
                    m13849Pa();
                    return;
                }
                Intrinsics.m3918f("contentAdapter");
                throw null;
            }
            Intrinsics.m3918f("layoutManager");
            throw null;
        }
    }

    /* renamed from: a */
    public final List<ADVideoCategory> m13834a(List<? extends ADConfig> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
        for (ADConfig aDConfig : list) {
            arrayList.add(new ADVideoCategory(aDConfig.getTitle(), aDConfig.getHref(), aDConfig.getAttach(), aDConfig.pkgname));
        }
        return arrayList;
    }
}
