package tencent.p441ne;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.qq.entity.Videosource;
import com.qq.ssw.v2.analytics.AnalyticsHandler;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.api.model.FuckedApp;
import com.qq.ssw.v2.api.model.NiDongDeADResponse;
import com.qq.ssw.v2.api.model.NiDongDeAppListResponse;
import com.qq.ssw.v2.model.p006ad.NiDongDeAppAD;
import com.qq.ssw.v2.recharge.RechargeActivity;
import com.qq.ssw6.R;
import com.youth.banner.Banner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import tencent.p049at.C0969e;
import tencent.p049at.C0971g;
import tencent.p049at.Indent;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.AppConst;
import tencent.p127dc.C1514a0;
import tencent.p127dc.C1515a1;
import tencent.p127dc.C1516b;
import tencent.p127dc.C1517b0;
import tencent.p127dc.C1518b1;
import tencent.p127dc.C1520c0;
import tencent.p127dc.C1521c1;
import tencent.p127dc.C1522d;
import tencent.p127dc.C1523d0;
import tencent.p127dc.C1524d1;
import tencent.p127dc.C1526e0;
import tencent.p127dc.C1527f;
import tencent.p127dc.C1528f0;
import tencent.p127dc.C1530g0;
import tencent.p127dc.C1531h;
import tencent.p127dc.C1532h0;
import tencent.p127dc.C1533i;
import tencent.p127dc.C1534i0;
import tencent.p127dc.C1535j;
import tencent.p127dc.C1537k;
import tencent.p127dc.C1538k0;
import tencent.p127dc.C1539l;
import tencent.p127dc.C1540l0;
import tencent.p127dc.C1542m0;
import tencent.p127dc.C1543n;
import tencent.p127dc.C1544n0;
import tencent.p127dc.C1545o;
import tencent.p127dc.C1546o0;
import tencent.p127dc.C1547p;
import tencent.p127dc.C1548p0;
import tencent.p127dc.C1549q;
import tencent.p127dc.C1550q0;
import tencent.p127dc.C1551r;
import tencent.p127dc.C1552r0;
import tencent.p127dc.C1553s;
import tencent.p127dc.C1555t;
import tencent.p127dc.C1556t0;
import tencent.p127dc.C1557u;
import tencent.p127dc.C1558u0;
import tencent.p127dc.C1559v;
import tencent.p127dc.C1560v0;
import tencent.p127dc.C1561w;
import tencent.p127dc.C1562w0;
import tencent.p127dc.C1564x0;
import tencent.p127dc.C1565y;
import tencent.p127dc.C1566y0;
import tencent.p127dc.C1567z;
import tencent.p127dc.C1568z0;
import tencent.p128dd.ADRefreshEvent;
import tencent.p128dd.LoginSuccessEvent;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p173eq.ADBanner;
import tencent.p173eq.ADBannerAdapter;
import tencent.p191fc.BaseFragment;
import tencent.p331js.RxJavaPlugins;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p468oa.C4098j;
import tencent.p486os.C4211b;
import tencent.p523q3.NiDongDeApp;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.SingleSource;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p614t1.AwesomeOneBtnDialog;
import tencent.p614t1.AwesomeTwoBtnDialog;
import tencent.p614t1.View$OnClickListenerC5388c;
import tencent.p614t1.View$OnClickListenerC5389d;
import tencent.p614t1.View$OnClickListenerC5390e;
import tencent.p640tr.CompositeDisposable;
import tencent.p645u1.Closure;
import tencent.p655ub.RecyclerViewGridDivider;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p735wt.C6308c;
import tencent.p735wt.Subscribe;
import tencent.p762xp.ADRepo;
import tencent.p762xp.AccountRepo;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;
import tencent.p801z2.RequestOptions;
import tencent.p827zs.Sequence;
import tencent.p827zs.Sequences;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.ne.p */
/* loaded from: classes.dex */
public final class NiDongDeDashboardFragment extends BaseFragment implements NiDongDeChannelAdapter.AbstractC3453a {

    /* renamed from: n0 */
    public static final /* synthetic */ int f14823n0 = 0;

    /* renamed from: g0 */
    public NiDongDeChannelAdapter f14825g0;

    /* renamed from: h0 */
    public StaggeredGridLayoutManager f14826h0;

    /* renamed from: j0 */
    public final String f14828j0;

    /* renamed from: l0 */
    public FuckedApp f14830l0;

    /* renamed from: m0 */
    public ADBannerAdapter f14831m0;

    /* renamed from: f0 */
    public Map<Integer, View> f14824f0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final C4098j f14827i0 = new C4098j();

    /* renamed from: k0 */
    public String f14829k0 = "当前平台VIP独享\n请充值后使用";

    /* compiled from: NiDongDeDashboardFragment.kt */
    /* renamed from: tencent.ne.p$a */
    /* loaded from: classes.dex */
    public static final class C3455a implements Closure {
        public C3455a() {
        }

        @Override // tencent.p645u1.Closure
        /* renamed from: a */
        public void mo1747a() {
            NiDongDeDashboardFragment pVar = NiDongDeDashboardFragment.this;
            ActivityC6903p K0 = pVar.m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            pVar.m926W0(RechargeActivity.C0533a.m11362a(K0));
        }
    }

    /* compiled from: NiDongDeDashboardFragment.kt */
    /* renamed from: tencent.ne.p$b */
    /* loaded from: classes.dex */
    public static final class C3456b implements Closure {
        @Override // tencent.p645u1.Closure
        /* renamed from: a */
        public void mo1747a() {
        }
    }

    /* compiled from: NiDongDeDashboardFragment.kt */
    /* renamed from: tencent.ne.p$c */
    /* loaded from: classes.dex */
    public static final class C3457c implements Closure {
        public C3457c() {
        }

        @Override // tencent.p645u1.Closure
        /* renamed from: a */
        public void mo1747a() {
            ActivityC6903p K0 = NiDongDeDashboardFragment.this.m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            NiDongDeDashboardFragment.this.m926W0(RechargeActivity.C0533a.m11362a(K0));
        }
    }

    public NiDongDeDashboardFragment() {
        String simpleName = NiDongDeDashboardFragment.class.getSimpleName();
        C5964j.m2154d(simpleName, "NiDongDeDashboardFragment::class.java.simpleName");
        this.f14828j0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        C6308c.m1725b().m1717j(this);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_ni_dong_de_dashboard;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ConstraintLayout) m6780c1(R.id.loading_container)).setOnClickListener(View$OnClickListenerC3446h.f14809a);
        ((LinearLayout) m6780c1(R.id.error_view)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ne.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NiDongDeDashboardFragment pVar = NiDongDeDashboardFragment.this;
                int i = NiDongDeDashboardFragment.f14823n0;
                C5964j.m2153e(pVar, "this$0");
                pVar.m6779d1();
            }
        });
        this.f14825g0 = new NiDongDeChannelAdapter(m950K0(), this, this);
        RecyclerView recyclerView = (RecyclerView) m6780c1(R.id.niDongDeContainer);
        NiDongDeChannelAdapter oVar = this.f14825g0;
        if (oVar != null) {
            recyclerView.setAdapter(oVar);
            ((RecyclerView) m6780c1(R.id.niDongDeContainer)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(15.0f), false, 0, 0, 14));
            this.f14826h0 = new StaggeredGridLayoutManager(3, 1);
            RecyclerView recyclerView2 = (RecyclerView) m6780c1(R.id.niDongDeContainer);
            StaggeredGridLayoutManager staggeredGridLayoutManager = this.f14826h0;
            if (staggeredGridLayoutManager != null) {
                recyclerView2.setLayoutManager(staggeredGridLayoutManager);
                ((RecyclerView) m6780c1(R.id.niDongDeContainer)).addItemDecoration(new RecyclerViewGridDivider(m968B()));
                ((SwipeRefreshLayout) m6780c1(R.id.refreshContainer)).setColorSchemeResources(R.color.colorPrimary);
                ((SwipeRefreshLayout) m6780c1(R.id.refreshContainer)).setOnRefreshListener(new SwipeRefreshLayout.AbstractC0215h() { // from class: tencent.ne.d
                    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.AbstractC0215h
                    /* renamed from: a */
                    public final void mo6782a() {
                        NiDongDeDashboardFragment pVar = NiDongDeDashboardFragment.this;
                        int i = NiDongDeDashboardFragment.f14823n0;
                        C5964j.m2153e(pVar, "this$0");
                        pVar.m6779d1();
                    }
                });
                this.f14831m0 = new ADBannerAdapter(this, null, 2);
                Banner banner = (Banner) m6780c1(R.id.adContainer);
                if (!(banner instanceof Banner)) {
                    banner = null;
                }
                if (banner != null) {
                    ADBannerAdapter dVar = this.f14831m0;
                    if (dVar != null) {
                        banner.setAdapter(dVar);
                        banner.addBannerLifecycleObserver(this);
                    } else {
                        C5964j.m2147k("bannerAdapter");
                        throw null;
                    }
                }
                m6776g1();
                m6779d1();
                long e1 = m6778e1();
                if (e1 > 0) {
                    ((RecyclerView) m6780c1(R.id.niDongDeContainer)).postDelayed(new Runnable() { // from class: tencent.ne.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            NiDongDeDashboardFragment pVar = NiDongDeDashboardFragment.this;
                            int i = NiDongDeDashboardFragment.f14823n0;
                            C5964j.m2153e(pVar, "this$0");
                            pVar.m6779d1();
                        }
                    }, e1);
                    return;
                }
                return;
            }
            C5964j.m2147k("layoutManager");
            throw null;
        }
        C5964j.m2147k("contentAdapter");
        throw null;
    }

    /* renamed from: c1 */
    public View m6780c1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14824f0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d1 */
    public final void m6779d1() {
        if (m8582b1()) {
            Log.d(this.f14828j0, "fetchData");
            boolean z = true;
            ((SwipeRefreshLayout) m6780c1(R.id.refreshContainer)).setRefreshing(true);
            ((LinearLayout) m6780c1(R.id.error_view)).setVisibility(8);
            CompositeDisposable aVar = this.f9200e0;
            AppApiService.C1054a aVar2 = AppApiService.f6004a;
            Objects.requireNonNull(aVar2);
            AppApiService dVar = AppApiService.C1054a.f6006b;
            C5964j.m2155c(dVar);
            AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
            JSONObject d = cVar.m9698d();
            d.put("filename", "categoryhot.json");
            SingleSource c = dVar.m9678r(cVar.m9697e(d)).m3712c(C3452n.f14816a);
            C5964j.m2154d(c, "AppApiService.api!!.fetc…    it.data\n            }");
            aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.ne.m
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NiDongDeDashboardFragment pVar = NiDongDeDashboardFragment.this;
                    Videosource videosource = (Videosource) obj;
                    int i = NiDongDeDashboardFragment.f14823n0;
                    C5964j.m2153e(pVar, "this$0");
                    if (!C5964j.m2157a(videosource.xiangjiao_api, "")) {
                        C1552r0.f7703b = videosource.xiangjiao_api;
                    }
                    if (!C5964j.m2157a(videosource.xiangjiao_host, "")) {
                        C1552r0.f7704c = videosource.xiangjiao_host;
                    }
                    if (!C5964j.m2157a(videosource.xiangjiao_ua, "")) {
                        C1552r0.f7705d = videosource.xiangjiao_ua;
                    }
                    if (!C5964j.m2157a(videosource.xfb_api_v2, "")) {
                        C1548p0.f7683a = videosource.xfb_api_v2;
                    }
                    C5964j.m2157a(videosource.meimeng, "");
                    C5964j.m2157a(videosource.meimeng_video, "");
                    if (!C5964j.m2157a(videosource.xiaozhu_video, "")) {
                        C1558u0.f7741c = videosource.xiaozhu_video;
                    }
                    if (!C5964j.m2157a(videosource.xiaozhu_pic, "")) {
                        C1558u0.f7742d = videosource.xiaozhu_pic;
                    }
                    if (!C5964j.m2157a(videosource.xiaozhu_pv, "")) {
                        C1558u0.f7743e = videosource.xiaozhu_pv;
                    }
                    if (!C5964j.m2157a(videosource.xiaozhu_base_url, "")) {
                        C1558u0.f7740b = videosource.xiaozhu_base_url;
                    }
                    if (!C5964j.m2157a(videosource.maomi_base_url, "")) {
                        C1559v.f7747d = videosource.maomi_base_url;
                    }
                    if (!C5964j.m2157a(videosource.lutu_host_url, "")) {
                        C1551r.f7692a = videosource.lutu_host_url;
                    }
                    if (!C5964j.m2157a(videosource.lutu_version, "")) {
                        C1551r.f7696e = videosource.lutu_version;
                    }
                    if (!C5964j.m2157a(videosource.nana_version, "")) {
                        C1565y.f7784b = videosource.nana_version;
                    }
                    if (!C5964j.m2157a(videosource.nana_host_url, "")) {
                        C1565y.f7785c = videosource.nana_host_url;
                    }
                    if (!C5964j.m2157a(videosource.fulao_host_url, "")) {
                        C1535j.f7610a = videosource.fulao_host_url;
                    }
                    if (!C5964j.m2157a(videosource.fulao_token, "")) {
                        C1535j.f7614e = videosource.fulao_token;
                    }
                    if (!C5964j.m2157a(videosource.ya_bo_api, "")) {
                        C1566y0.f7790a = videosource.ya_bo_api;
                    }
                    if (!C5964j.m2157a(videosource.ya_bo_original, "")) {
                        C1566y0.f7791b = videosource.ya_bo_original;
                    }
                    if (!C5964j.m2157a(videosource.ya_bo_refer, "")) {
                        C1566y0.f7794e = videosource.ya_bo_refer;
                    }
                    if (!C5964j.m2157a(videosource.ya_bo_jwt_token, "")) {
                        C1566y0.f7796g = videosource.ya_bo_jwt_token;
                    }
                    if (!C5964j.m2157a(videosource.ya_bo_bundle_id, "")) {
                        C1566y0.f7792c = videosource.ya_bo_bundle_id;
                    }
                    if (!C5964j.m2157a(videosource.ya_bo_ua, "")) {
                        C1566y0.f7793d = videosource.ya_bo_ua;
                    }
                    if (!C5964j.m2157a(videosource.ya_bo_version, "")) {
                        C1566y0.f7795f = videosource.ya_bo_version;
                    }
                    if (!C5964j.m2157a(videosource.ai_qu_api, "")) {
                        C1516b.f7526b = videosource.ai_qu_api;
                    }
                    if (!C5964j.m2157a(videosource.wowo_api, "")) {
                        C1546o0.f7672b = videosource.wowo_api;
                    }
                    if (!C5964j.m2157a(videosource.wowo_token, "")) {
                        C1546o0.f7673c = videosource.wowo_token;
                    }
                    if (!C5964j.m2157a(videosource.hx_api, "")) {
                        C1539l.f7637b = videosource.hx_api;
                    }
                    if (!C5964j.m2157a(videosource.hx_img_api, "")) {
                        C1539l.f7638c = videosource.hx_img_api;
                    }
                    if (!C5964j.m2157a(videosource.qiukui_api, "")) {
                        RequestOptions fVar = C1523d0.f7555a;
                    }
                    int i2 = videosource.video_try_play_time;
                    if (i2 != -1) {
                        C1542m0.f7650a = i2;
                    }
                    int i3 = videosource.dsp_try_play_time;
                    if (i3 != -1) {
                        C1542m0.f7650a = i3;
                    }
                    if (!C5964j.m2157a(videosource.hg_api, "")) {
                        C1537k.f7617b = videosource.hg_api;
                    }
                    if (!C5964j.m2157a(videosource.hg_token, "")) {
                        C1537k.f7620e = videosource.hg_token;
                    }
                    if (!C5964j.m2157a(videosource.hg_img_api, "")) {
                        C1537k.f7622g = videosource.hg_img_api;
                    }
                    if (!C5964j.m2157a(videosource.hg_video_api, "")) {
                        C1537k.f7624i = videosource.hg_video_api;
                    }
                    if (!C5964j.m2157a(videosource.hg_app_version, "")) {
                        C1537k.f7625j = videosource.hg_app_version;
                    }
                    if (!C5964j.m2157a(videosource.cm_api, "")) {
                        C1527f.f7568a = videosource.cm_api;
                    }
                    C5964j.m2157a(videosource.cm_img_api, "");
                    if (!C5964j.m2157a(videosource.zb_first_url, "")) {
                        RequestOptions fVar2 = C1524d1.f7556a;
                    }
                    if (!C5964j.m2157a(videosource.zb_second_url, "")) {
                        RequestOptions fVar3 = C1524d1.f7556a;
                    }
                    if (!C5964j.m2157a(videosource.yumi_api, "")) {
                        int i4 = C1518b1.f7530a;
                    }
                    if (!C5964j.m2157a(videosource.fg_app_status, "")) {
                        C1533i.f7598g = videosource.fg_app_status;
                    }
                    if (!C5964j.m2157a(videosource.fg_app_hash, "")) {
                        C1533i.f7599h = videosource.fg_app_hash;
                    }
                    if (!C5964j.m2157a(videosource.fg_bundle_id, "")) {
                        C1533i.f7597f = videosource.fg_bundle_id;
                    }
                    if (!C5964j.m2157a(videosource.fg_version, "")) {
                        C1533i.f7601j = videosource.fg_version;
                    }
                    if (!C5964j.m2157a(videosource.fg_key_1, "")) {
                        RequestOptions fVar4 = C1533i.f7592a;
                    }
                    if (!C5964j.m2157a(videosource.xrk_api, "")) {
                        C1550q0.f7690a = videosource.xrk_api;
                    }
                    if (!C5964j.m2157a(videosource.xrk_img_api, "")) {
                        C1550q0.f7691b = videosource.xrk_img_api;
                    }
                    if (!C5964j.m2157a(videosource.sg_v2_api, "")) {
                        C1530g0.f7579a = videosource.sg_v2_api;
                    }
                    if (!C5964j.m2157a(videosource.sg_v2_img_api, "")) {
                        C1530g0.f7580b = videosource.sg_v2_img_api;
                    }
                    if (!C5964j.m2157a(videosource.qk_v2_api, "")) {
                        C1517b0.f7527a = videosource.qk_v2_api;
                    }
                    if (!C5964j.m2157a(videosource.qk_v2_img_api, "")) {
                        C1517b0.f7528b = videosource.qk_v2_img_api;
                    }
                    if (!C5964j.m2157a(videosource.qk_v2_video_api, "")) {
                        C1517b0.f7529c = videosource.qk_v2_video_api;
                    }
                    if (!C5964j.m2157a(videosource.ytb_api, "")) {
                        C1562w0.f7771a = videosource.ytb_api;
                    }
                    if (!C5964j.m2157a(videosource.ytb_img_api, "")) {
                        C1562w0.f7772b = videosource.ytb_img_api;
                    }
                    if (!C5964j.m2157a(videosource.ytb_video_api, "")) {
                        C1562w0.f7773c = videosource.ytb_video_api;
                    }
                    if (!C5964j.m2157a(videosource.mt_v2_api, "")) {
                        C1555t.f7718a = videosource.mt_v2_api;
                    }
                    if (!C5964j.m2157a(videosource.hg_search_img_api, "")) {
                        C1537k.f7623h = videosource.hg_search_img_api;
                    }
                    if (!C5964j.m2157a(videosource.zyd_api, "")) {
                        C1521c1.f7545c = videosource.zyd_api;
                    }
                    if (!C5964j.m2157a(videosource.zyd_fetch_ip_url, "")) {
                        C1521c1.f7543a = videosource.zyd_fetch_ip_url;
                    }
                    if (!C5964j.m2157a(videosource.tom_api, "")) {
                        C1540l0.f7639a = videosource.tom_api;
                    }
                    if (!C5964j.m2157a(videosource.yj_api, "")) {
                        C1568z0.f7802a = videosource.yj_api;
                    }
                    if (!C5964j.m2157a(videosource.yj_version, "")) {
                        C1568z0.f7803b = videosource.yj_version;
                    }
                    if (videosource.lsj_key_of_randomVars != null) {
                        C1547p.f7680g.clear();
                        List<String> list = C1547p.f7680g;
                        List<String> list2 = videosource.lsj_key_of_randomVars;
                        C5964j.m2154d(list2, "data.lsj_key_of_randomVars");
                        list.addAll(list2);
                    }
                    if (videosource.lsj_request_dev_random_times != null) {
                        C1547p.f7678e.clear();
                        List<Integer> list3 = C1547p.f7678e;
                        List<Integer> list4 = videosource.lsj_request_dev_random_times;
                        C5964j.m2154d(list4, "data.lsj_request_dev_random_times");
                        list3.addAll(list4);
                    }
                    if (!C5964j.m2157a(videosource.lsj_img_api, "")) {
                        C1547p.f7679f = videosource.lsj_img_api;
                    }
                    if (!C5964j.m2157a(videosource.lsj_version, "")) {
                        C1547p.f7677d = videosource.lsj_version;
                    }
                    if (!C5964j.m2157a(videosource.md_version, "")) {
                        C1553s.f7711f = videosource.md_version;
                    }
                    if (!C5964j.m2157a(videosource.md_fetch_config_url_v2, "")) {
                        C1553s.f7706a = videosource.md_fetch_config_url_v2;
                    }
                    if (!C5964j.m2157a(videosource.ks_x_auth, "")) {
                        C1543n.f7651a = videosource.ks_x_auth;
                    }
                    if (!C5964j.m2157a(videosource.ks_version, "")) {
                        C1543n.f7653c = videosource.ks_version;
                    }
                    if (!C5964j.m2157a(videosource.ks_referer, "")) {
                        C1543n.f7654d = videosource.ks_referer;
                    }
                    if (!C5964j.m2157a(videosource.ks_new_player_type, "")) {
                        C1543n.f7656f = videosource.ks_new_player_type;
                    }
                    if (!C5964j.m2157a(videosource.yt_api, "")) {
                        C1564x0.f7776a = videosource.yt_api;
                    }
                    if (!C5964j.m2157a(videosource.yt_img_api, "")) {
                        C1564x0.f7780e = videosource.yt_img_api;
                    }
                    if (!C5964j.m2157a(videosource.yt_key, "")) {
                        C1564x0.f7778c = videosource.yt_key;
                    }
                    if (!C5964j.m2157a(videosource.yt_secrect, "")) {
                        C1564x0.f7779d = videosource.yt_secrect;
                    }
                    if (!C5964j.m2157a(videosource.yt_video_api, "")) {
                        C1564x0.f7781f = videosource.yt_video_api;
                    }
                    if (!C5964j.m2157a(videosource.smt_api, "")) {
                        C1532h0.f7585b = videosource.smt_api;
                    }
                    if (!C5964j.m2157a(videosource.smt_version, "")) {
                        C1532h0.f7586c = videosource.smt_version;
                    }
                    if (!C5964j.m2157a(videosource.smt_bundle_id, "")) {
                        C1532h0.f7590g = videosource.smt_bundle_id;
                    }
                    if (!C5964j.m2157a(videosource.smt_new_player_type, "")) {
                        C1532h0.f7589f = videosource.smt_new_player_type;
                    }
                    if (!C5964j.m2157a(videosource.ks_bundle_id, "")) {
                        C1543n.f7655e = videosource.ks_bundle_id;
                    }
                    if (videosource.ks_common_request_param != null) {
                        C1543n.f7659i.clear();
                        List<String> list5 = C1543n.f7659i;
                        List<String> list6 = videosource.ks_common_request_param;
                        C5964j.m2154d(list6, "data.ks_common_request_param");
                        list5.addAll(list6);
                    }
                    if (!C5964j.m2157a(videosource.wqsq_api, "")) {
                        C1544n0.f7661a = videosource.wqsq_api;
                    }
                    if (!C5964j.m2157a(videosource.dxj_api, "")) {
                        C1531h.f7581a = videosource.dxj_api;
                    }
                    if (!C5964j.m2157a(videosource.dxj_chang_video_api, "")) {
                        C1531h.f7582b = videosource.dxj_chang_video_api;
                    }
                    if (!C5964j.m2157a(videosource.dxj_duan_video_api, "")) {
                        C1531h.f7583c = videosource.dxj_duan_video_api;
                    }
                    if (!C5964j.m2157a(videosource.nmsp_api, "")) {
                        C1567z.f7798b = videosource.nmsp_api;
                    }
                    if (!C5964j.m2157a(videosource.nmsp_version, "")) {
                        RequestOptions fVar5 = C1567z.f7797a;
                    }
                    if (!C5964j.m2157a(videosource.nmsp_app_type, "")) {
                        C1567z.f7800d = videosource.nmsp_app_type;
                    }
                    if (videosource.avf_key_of_randomVars != null) {
                        AppConst.f7508h.clear();
                        List<String> list7 = AppConst.f7508h;
                        List<String> list8 = videosource.avf_key_of_randomVars;
                        C5964j.m2154d(list8, "data.avf_key_of_randomVars");
                        list7.addAll(list8);
                    }
                    if (videosource.avf_request_dev_random_times != null) {
                        AppConst.f7507g.clear();
                        List<Integer> list9 = AppConst.f7507g;
                        List<Integer> list10 = videosource.avf_request_dev_random_times;
                        C5964j.m2154d(list10, "data.avf_request_dev_random_times");
                        list9.addAll(list10);
                    }
                    if (!C5964j.m2157a(videosource.avf_img_api, "")) {
                        AppConst.f7506f = videosource.avf_img_api;
                    }
                    if (!C5964j.m2157a(videosource.avf_version, "")) {
                        AppConst.f7505e = videosource.avf_version;
                    }
                    if (!C5964j.m2157a(videosource.shan_que_api, "")) {
                        C1534i0.f7608a = videosource.shan_que_api;
                    }
                    if (!C5964j.m2157a(videosource.shan_que_ua, "")) {
                        C1534i0.f7609b = videosource.shan_que_ua;
                    }
                    if (!C5964j.m2157a(videosource.qi_you_api, "")) {
                        C1520c0.f7535b = videosource.qi_you_api;
                    }
                    if (!C5964j.m2157a(videosource.qi_you_version, "")) {
                        C1520c0.f7536c = videosource.qi_you_version;
                    }
                    if (!C5964j.m2157a(videosource.qi_you_bundle_id, "")) {
                        C1520c0.f7540g = videosource.qi_you_bundle_id;
                    }
                    if (!C5964j.m2157a(videosource.you_shou_api, "")) {
                        C1515a1.f7518a = videosource.you_shou_api;
                    }
                    if (!C5964j.m2157a(videosource.you_shou_img_api, "")) {
                        C1515a1.f7519b = videosource.you_shou_img_api;
                    }
                    if (!C5964j.m2157a(videosource.you_shou_img_decrypt_iv, "")) {
                        C1515a1.f7522e = videosource.you_shou_img_decrypt_iv;
                    }
                    if (!C5964j.m2157a(videosource.you_shou_img_decrypt_key, "")) {
                        C1515a1.f7521d = videosource.you_shou_img_decrypt_key;
                    }
                    if (!C5964j.m2157a(videosource.ri_ye_img_url, "")) {
                        C1528f0.f7569a = videosource.ri_ye_img_url;
                    }
                    if (!C5964j.m2157a(videosource.ri_ye_video_url, "")) {
                        C1528f0.f7570b = videosource.ri_ye_video_url;
                    }
                    if (!C5964j.m2157a(videosource.qi_you_img_url, "")) {
                        C1520c0.f7538e = videosource.qi_you_img_url;
                    }
                    if (!C5964j.m2157a(videosource.qi_you_video_url, "")) {
                        RequestOptions fVar6 = C1520c0.f7534a;
                    }
                    if (!C5964j.m2157a(videosource.xiong_mao_fetch_config_url, "")) {
                        RequestOptions fVar7 = C1560v0.f7749a;
                    }
                    if (!C5964j.m2157a(videosource.xiong_mao_api, "")) {
                        C1560v0.f7751c = videosource.xiong_mao_api;
                    }
                    if (!C5964j.m2157a(videosource.xiong_mao_version_name, "")) {
                        C1560v0.f7752d = videosource.xiong_mao_version_name;
                    }
                    if (!C5964j.m2157a(videosource.xiong_mao_version_code, "")) {
                        C1560v0.f7753e = videosource.xiong_mao_version_code;
                    }
                    if (!C5964j.m2157a(videosource.xiong_mao_down_from, "")) {
                        C1560v0.f7759k = videosource.xiong_mao_down_from;
                    }
                    if (!C5964j.m2157a(videosource.xiong_mao_pkg_name, "")) {
                        C1560v0.f7760l = videosource.xiong_mao_pkg_name;
                    }
                    if (!C5964j.m2157a(videosource.xiong_mao_sig, "")) {
                        C1560v0.f7761m = videosource.xiong_mao_sig;
                    }
                    if (!C5964j.m2157a(videosource.xiong_mao_app_name, "")) {
                        C1560v0.f7762n = videosource.xiong_mao_app_name;
                    }
                    if (!C5964j.m2157a(videosource.xiong_mao_video_play_refer, "")) {
                        RequestOptions fVar8 = C1560v0.f7749a;
                    }
                    if (!C5964j.m2157a(videosource.lai_liao_api, "")) {
                        C1549q.f7684a = videosource.lai_liao_api;
                    }
                    if (!C5964j.m2157a(videosource.tian_mei_fake_ua, "")) {
                        C1538k0.f7629d = videosource.tian_mei_fake_ua;
                    }
                    if (!C5964j.m2157a(videosource.tian_mei_fake_refer, "")) {
                        C1538k0.f7630e = videosource.tian_mei_fake_refer;
                    }
                    if (!C5964j.m2157a(videosource.tian_mei_fake_version, "")) {
                        C1538k0.f7631f = videosource.tian_mei_fake_version;
                    }
                    if (!C5964j.m2157a(videosource.tian_mei_fake_invite_channel, "")) {
                        C1538k0.f7632g = videosource.tian_mei_fake_invite_channel;
                    }
                    if (!C5964j.m2157a(videosource.man_man_lu_fetch_host_url, "")) {
                        C1557u.f7727b = videosource.man_man_lu_fetch_host_url;
                    }
                    if (!C5964j.m2157a(videosource.man_man_lu_ua, "")) {
                        C1557u.f7734i = videosource.man_man_lu_ua;
                    }
                    if (!C5964j.m2157a(videosource.man_man_lu_version, "")) {
                        C1557u.f7731f = videosource.man_man_lu_version;
                    }
                    if (!C5964j.m2157a(videosource.man_man_lu_version_code, "")) {
                        String str = videosource.man_man_lu_version_code;
                        C5964j.m2154d(str, "data.man_man_lu_version_code");
                        C1557u.f7732g = Integer.parseInt(str);
                    }
                    if (!C5964j.m2157a(videosource.man_man_lu_signature, "")) {
                        C1557u.f7736k = videosource.man_man_lu_signature;
                    }
                    if (!C5964j.m2157a(videosource.xiao_huang_shu_version, "")) {
                        C1556t0.f7721c = videosource.xiao_huang_shu_version;
                    }
                    if (videosource.ri_ye_available_domains != null) {
                        C1528f0.f7575g.clear();
                        List<String> list11 = C1528f0.f7575g;
                        List<String> list12 = videosource.ri_ye_available_domains;
                        C5964j.m2154d(list12, "data.ri_ye_available_domains");
                        list11.addAll(list12);
                    }
                    if (!C5964j.m2157a(videosource.tian_mei_fake_device_id, "")) {
                        C1538k0.f7628c = videosource.tian_mei_fake_device_id;
                    }
                    if (!C5964j.m2157a(videosource.re_gou_api, "")) {
                        C1526e0.f7558a = videosource.re_gou_api;
                    }
                    if (!C5964j.m2157a(videosource.re_gou_version, "")) {
                        C1526e0.f7559b = videosource.re_gou_version;
                    }
                    if (!C5964j.m2157a(videosource.re_gou_api_ua, "")) {
                        C1526e0.f7563f = videosource.re_gou_api_ua;
                    }
                    if (!C5964j.m2157a(videosource.re_gou_video_ua, "")) {
                        C1526e0.f7564g = videosource.re_gou_video_ua;
                    }
                    if (!C5964j.m2157a(videosource.re_gou_pkg, "")) {
                        C1526e0.f7565h = videosource.re_gou_pkg;
                    }
                    if (!C5964j.m2157a(videosource.kuaigou_liebiao, "")) {
                        C1545o.f7667f = videosource.kuaigou_liebiao;
                    }
                    if (!C5964j.m2157a(videosource.kuai_gou_ua, "")) {
                        C1545o.f7666e = videosource.kuai_gou_ua;
                    }
                    if (!C5964j.m2157a(videosource.kuai_gou_search_api, "")) {
                        C1545o.f7665d = videosource.kuai_gou_search_api;
                    }
                    if (!C5964j.m2157a(videosource.kuai_gou_refer, "")) {
                        C1545o.f7662a = videosource.kuai_gou_refer;
                    }
                    if (!C5964j.m2157a(videosource.kuai_gou_x_key, "")) {
                        C1545o.f7663b = videosource.kuai_gou_x_key;
                    }
                    if (!C5964j.m2157a(videosource.kuai_gou_x_auth, "")) {
                        C1545o.f7664c = videosource.kuai_gou_x_auth;
                    }
                    C5964j.m2157a(videosource.bangbangtang_proto_url, "");
                    if (!C5964j.m2157a(videosource.bangbangtang_pkg_name, "")) {
                        C1522d.f7551c = videosource.bangbangtang_pkg_name;
                    }
                    if (!C5964j.m2157a(videosource.bangbangtang_version, "")) {
                        C1522d.f7549a = videosource.bangbangtang_version;
                    }
                    if (!C5964j.m2157a(videosource.bangbangtang_name, "")) {
                        C1522d.f7550b = videosource.bangbangtang_name;
                    }
                    if (!C5964j.m2157a(videosource.bangbangtang_api, "")) {
                        C1522d.f7552d = videosource.bangbangtang_api;
                    }
                    if (!C5964j.m2157a(videosource.bangbangtang_video, "")) {
                        C1522d.f7554f = videosource.bangbangtang_video;
                    }
                    if (!C5964j.m2157a(videosource.bangbangtang_img, "")) {
                        C1522d.f7553e = videosource.bangbangtang_img;
                    }
                    if (!C5964j.m2157a(videosource.mi_gu_api, "")) {
                        C1561w.f7764a = videosource.mi_gu_api;
                    }
                    if (!C5964j.m2157a(videosource.mi_gu_version, "")) {
                        C1561w.f7765b = videosource.mi_gu_version;
                    }
                    if (!C5964j.m2157a(videosource.mi_gu_aes_key, "")) {
                        C1561w.f7769f = videosource.mi_gu_aes_key;
                    }
                    if (!C5964j.m2157a(videosource.mi_gu_aes_iv, "")) {
                        C1561w.f7770g = videosource.mi_gu_aes_iv;
                    }
                    if (!C5964j.m2157a(videosource.vip_tips, "")) {
                        String str2 = videosource.vip_tips;
                        C5964j.m2154d(str2, "data.vip_tips");
                        pVar.f14829k0 = str2;
                    }
                    if (!C5964j.m2157a(videosource.papa51_version, "")) {
                        C1514a0.f7516f = videosource.papa51_version;
                    }
                }
            }, C3450l.f14814a));
            String d2 = SPRepo.m1193e().m1194d();
            C5964j.m2154d(d2, "content");
            if (d2.length() != 0) {
                z = false;
            }
            if (!z) {
                try {
                    NiDongDeAppListResponse niDongDeAppListResponse = (NiDongDeAppListResponse) this.f14827i0.m5369b(d2, NiDongDeAppListResponse.class);
                    C5964j.m2154d(niDongDeAppListResponse, "result");
                    m6777f1(niDongDeAppListResponse);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            CompositeDisposable aVar3 = this.f9200e0;
            AppApiService.C1054a aVar4 = AppApiService.f6004a;
            Objects.requireNonNull(aVar4);
            AppApiService dVar2 = AppApiService.C1054a.f6006b;
            C5964j.m2155c(dVar2);
            aVar3.mo1729c(aVar4.m9673a(dVar2.m9693c(AppApiRequestBuilder.f6002a.m9701a())).m3709f(new AbstractC5960c() { // from class: tencent.ne.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NiDongDeDashboardFragment pVar = NiDongDeDashboardFragment.this;
                    AppApiResponse appApiResponse = (AppApiResponse) obj;
                    int i = NiDongDeDashboardFragment.f14823n0;
                    C5964j.m2153e(pVar, "this$0");
                    ((SwipeRefreshLayout) pVar.m6780c1(R.id.refreshContainer)).setRefreshing(false);
                    try {
                        if (appApiResponse.getCode() == 200) {
                            SPRepo e2 = SPRepo.m1193e();
                            String c2 = GsonUtil.m2229c(appApiResponse.getData());
                            Objects.requireNonNull(e2);
                            SharedPreferencesUtil dVar3 = SPRepo.f25592c;
                            dVar3.f6190b.putString("sp_key_ni_dong_de_content", c2);
                            dVar3.f6190b.apply();
                            pVar.m6777f1((NiDongDeAppListResponse) appApiResponse.getData());
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        String d3 = SPRepo.m1193e().m1194d();
                        C5964j.m2154d(d3, "getInstance().fetchNiDongDeContent()");
                        if (d3.length() == 0) {
                            ((LinearLayout) pVar.m6780c1(R.id.error_view)).setVisibility(0);
                        }
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.ne.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NiDongDeDashboardFragment pVar = NiDongDeDashboardFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = NiDongDeDashboardFragment.f14823n0;
                    C5964j.m2153e(pVar, "this$0");
                    ((SwipeRefreshLayout) pVar.m6780c1(R.id.refreshContainer)).setRefreshing(false);
                    String d3 = SPRepo.m1193e().m1194d();
                    C5964j.m2154d(d3, "getInstance().fetchNiDongDeContent()");
                    if (d3.length() == 0) {
                        ((LinearLayout) pVar.m6780c1(R.id.error_view)).setVisibility(0);
                    }
                }
            }));
        }
    }

    /* renamed from: e1 */
    public final long m6778e1() {
        Objects.requireNonNull(SPRepo.m1193e());
        int i = SPRepo.f25592c.f6189a.getInt("sp_not_show_ad_time_duration", 0);
        if (i == 0) {
            return 0L;
        }
        Long b = SPRepo.m1193e().m1196b();
        long currentTimeMillis = System.currentTimeMillis();
        C5964j.m2154d(b, "firstEnterTime");
        long longValue = ((i * 60) * IjkMediaCodecInfo.RANK_MAX) - (currentTimeMillis - b.longValue());
        if (longValue <= 0) {
            return 0L;
        }
        return longValue;
    }

    /* renamed from: f1 */
    public final void m6777f1(NiDongDeAppListResponse niDongDeAppListResponse) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (!niDongDeAppListResponse.getApps().isEmpty()) {
            int size = niDongDeAppListResponse.getApps().size();
            int i = 0;
            while (i < size) {
                i++;
                NiDongDeApp aVar = new NiDongDeApp();
                aVar.isHot = niDongDeAppListResponse.getApps().get(i).getHot() == 1;
                aVar.title = niDongDeAppListResponse.getApps().get(i).getTitle();
                aVar.type = niDongDeAppListResponse.getApps().get(i).getType();
                aVar.url = niDongDeAppListResponse.getApps().get(i).getUrl();
                aVar.isFree = niDongDeAppListResponse.getApps().get(i).isFree() == 1;
                aVar.isSuccess = true;
                aVar.icon = niDongDeAppListResponse.getApps().get(i).getIcon();
                aVar.playRight = niDongDeAppListResponse.getApps().get(i).getPlayRight();
                if (aVar.isFree) {
                    arrayList3.add(aVar);
                } else if (aVar.isHot) {
                    arrayList2.add(aVar);
                } else {
                    arrayList4.add(aVar);
                }
            }
            List<NiDongDeADResponse> adverts = niDongDeAppListResponse.getAdverts();
            ArrayList arrayList5 = new ArrayList(RxJavaPlugins.m7689b(adverts, 10));
            for (NiDongDeADResponse niDongDeADResponse : adverts) {
                arrayList5.add(new NiDongDeAppAD(niDongDeADResponse.getTitle(), niDongDeADResponse.getHref(), niDongDeADResponse.getIcon(), niDongDeADResponse.getPkgName()));
            }
            long e1 = m6778e1();
            int i2 = 4;
            if (!AccountRepo.m1210d().m1205i()) {
                arrayList.addAll(arrayList5);
                arrayList.addAll(arrayList2);
                arrayList.addAll(arrayList4);
            } else if (!AccountRepo.m1210d().m1207g()) {
                arrayList.addAll(arrayList5);
                arrayList.addAll(arrayList2);
                arrayList.addAll(arrayList4);
            } else if (e1 > 0) {
                arrayList.addAll(arrayList2);
                arrayList.addAll(arrayList4);
                arrayList.addAll(arrayList5);
            } else {
                arrayList.addAll(arrayList2.subList(0, 4));
                arrayList.addAll(arrayList5);
                arrayList.addAll(arrayList2.subList(4, arrayList2.size()));
                arrayList.addAll(arrayList4);
            }
            StaggeredGridLayoutManager staggeredGridLayoutManager = this.f14826h0;
            if (staggeredGridLayoutManager != null) {
                if (XJUtil.m3482D(m946M0())) {
                    i2 = 6;
                }
                staggeredGridLayoutManager.m12180v(i2);
                NiDongDeChannelAdapter oVar = this.f14825g0;
                if (oVar != null) {
                    oVar.m7374a(arrayList);
                    ((LinearLayout) m6780c1(R.id.error_view)).setVisibility(8);
                    return;
                }
                C5964j.m2147k("contentAdapter");
                throw null;
            }
            C5964j.m2147k("layoutManager");
            throw null;
        }
    }

    /* renamed from: g1 */
    public final void m6776g1() {
        ADRepo aVar = ADRepo.f25573a;
        List<ADModel> a = ADRepo.m1216a();
        if (a != null) {
            ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(a, 10));
            for (ADModel aDModel : a) {
                arrayList.add(new ADBanner(aDModel.getIcon(), aDModel.getHref()));
            }
            ADBannerAdapter dVar = this.f14831m0;
            if (dVar != null) {
                dVar.setDatas(arrayList);
            } else {
                C5964j.m2147k("bannerAdapter");
                throw null;
            }
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        C6308c.m1725b().m1715l(this);
        super.mo39l0();
        this.f14824f0.clear();
    }

    @Override // tencent.p441ne.NiDongDeChannelAdapter.AbstractC3453a
    /* renamed from: m */
    public void mo6775m() {
        ActivityC6903p K0 = m950K0();
        C5964j.m2154d(K0, "requireActivity()");
        AwesomeTwoBtnDialog jVar = new AwesomeTwoBtnDialog(K0);
        jVar.m3415i("去充值");
        jVar.m3416h("知道了");
        jVar.m3422d(false);
        AwesomeTwoBtnDialog jVar2 = jVar;
        C3455a aVar = new C3455a();
        TextView textView = jVar2.f20449f;
        C5964j.m2155c(textView);
        textView.setOnClickListener(new View$OnClickListenerC5389d(aVar, jVar2));
        C3456b bVar = new C3456b();
        TextView textView2 = jVar2.f20450g;
        C5964j.m2155c(textView2);
        textView2.setOnClickListener(new View$OnClickListenerC5390e(bVar, jVar2));
        jVar2.m3420f("温馨提示");
        jVar2.m3421e(this.f14829k0);
        jVar.m3419g();
    }

    @Override // tencent.p441ne.NiDongDeChannelAdapter.AbstractC3453a
    /* renamed from: o */
    public void mo6774o(NiDongDeApp aVar) {
        C5964j.m2153e(aVar, "category");
        FuckedApp fuckedApp = this.f14830l0;
        if (fuckedApp != null) {
            int i = aVar.type;
            C5964j.m2155c(fuckedApp);
            if (i == fuckedApp.getLinkId()) {
                NiDongDeChannelAdapter oVar = this.f14825g0;
                if (oVar != null) {
                    FuckedApp fuckedApp2 = this.f14830l0;
                    C5964j.m2155c(fuckedApp2);
                    oVar.m6781b(fuckedApp2.buildPlatform());
                    return;
                }
                C5964j.m2147k("contentAdapter");
                throw null;
            }
        }
        ((ConstraintLayout) m6780c1(R.id.loading_container)).setVisibility(0);
        final int i2 = aVar.type;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(aVar2);
        AppApiService dVar = AppApiService.C1054a.f6006b;
        if (dVar != null) {
            CompositeDisposable aVar3 = this.f9200e0;
            AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
            JSONObject d = cVar.m9698d();
            d.put("key", i2);
            SingleSource c = dVar.m9682n(cVar.m9697e(d)).m3712c(C3441c.f14803a);
            C5964j.m2154d(c, "fetchRealPlatform(\n     …it.data\n                }");
            aVar3.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.ne.k
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NiDongDeDashboardFragment pVar = NiDongDeDashboardFragment.this;
                    int i3 = i2;
                    FuckedApp fuckedApp3 = (FuckedApp) obj;
                    int i4 = NiDongDeDashboardFragment.f14823n0;
                    C5964j.m2153e(pVar, "this$0");
                    ((ConstraintLayout) pVar.m6780c1(R.id.loading_container)).setVisibility(8);
                    if (fuckedApp3.getType() < 10000) {
                        pVar.f14830l0 = fuckedApp3;
                    }
                    NiDongDeChannelAdapter oVar2 = pVar.f14825g0;
                    if (oVar2 != null) {
                        oVar2.m6781b(fuckedApp3.buildPlatform());
                        AnalyticsHandler.INSTANCE.logOpenNiDongDeSuccess(i3, fuckedApp3.getTitle());
                        return;
                    }
                    C5964j.m2147k("contentAdapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.ne.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    int i3 = i2;
                    NiDongDeDashboardFragment pVar = this;
                    Throwable th = (Throwable) obj;
                    int i4 = NiDongDeDashboardFragment.f14823n0;
                    C5964j.m2153e(pVar, "this$0");
                    AnalyticsHandler.INSTANCE.logOpenNiDongDeFailed(i3);
                    ((ConstraintLayout) pVar.m6780c1(R.id.loading_container)).setVisibility(8);
                    AnimatorSetCompat.m2317s0("获取失败,请稍候重试");
                }
            }));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRefreshADEvent(ADRefreshEvent aVar) {
        C5964j.m2153e(aVar, "event");
        m6776g1();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRefreshSelfInfoEvent(LoginSuccessEvent bVar) {
        C5964j.m2153e(bVar, "event");
        m6779d1();
    }

    @Override // tencent.p441ne.NiDongDeChannelAdapter.AbstractC3453a
    /* renamed from: t */
    public void mo6773t() {
        Comparable comparable;
        String str;
        if (!m950K0().isFinishing()) {
            Context M0 = m946M0();
            C5964j.m2154d(M0, "requireContext()");
            AwesomeOneBtnDialog hVar = new AwesomeOneBtnDialog(M0);
            int i = 0;
            String str2 = AbstractApplicationC3661k.f15443b[0];
            C5964j.m2154d(str2, "IMovieAppliction.tips[0]");
            hVar.m3420f(str2);
            AwesomeOneBtnDialog hVar2 = hVar;
            StringBuilder T = outline.m3646T("\n        ");
            T.append((Object) AbstractApplicationC3661k.f15443b[1]);
            T.append("\n        ");
            T.append((Object) AbstractApplicationC3661k.f15443b[2]);
            T.append("\n        ");
            String sb = T.toString();
            C5964j.m2153e(sb, "<this>");
            C5964j.m2153e(sb, "<this>");
            C5964j.m2153e("", "newIndent");
            C5964j.m2153e(sb, "<this>");
            C5964j.m2153e(sb, "<this>");
            String[] strArr = {"\r\n", "\n", "\r"};
            C5964j.m2153e(sb, "<this>");
            C5964j.m2153e(strArr, "delimiters");
            Sequence k = C0969e.m9841k(sb, strArr, 0, false, 0, 2);
            C0971g gVar = new C0971g(sb);
            C5964j.m2153e(k, "<this>");
            C5964j.m2153e(gVar, "transform");
            Sequences cVar = new Sequences(k, gVar);
            C5964j.m2153e(cVar, "<this>");
            C5964j.m2153e(cVar, "<this>");
            ArrayList arrayList = new ArrayList();
            C5964j.m2153e(cVar, "<this>");
            C5964j.m2153e(arrayList, "destination");
            Iterator it = cVar.iterator();
            while (true) {
                Sequences.C7292a aVar = (Sequences.C7292a) it;
                if (!aVar.hasNext()) {
                    break;
                }
                arrayList.add(aVar.next());
            }
            List i2 = C4211b.m5262i(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : i2) {
                if (!C0969e.m9843i((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(RxJavaPlugins.m7689b(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str3 = (String) it2.next();
                int length = str3.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    }
                    i3++;
                    if (!RxJavaPlugins.m7683h(str3.charAt(i3))) {
                        break;
                    }
                }
                if (i3 == -1) {
                    i3 = str3.length();
                }
                arrayList3.add(Integer.valueOf(i3));
            }
            C5964j.m2153e(arrayList3, "<this>");
            Iterator it3 = arrayList3.iterator();
            if (!it3.hasNext()) {
                comparable = null;
            } else {
                comparable = (Comparable) it3.next();
                while (it3.hasNext()) {
                    Comparable comparable2 = (Comparable) it3.next();
                    if (comparable.compareTo(comparable2) > 0) {
                        comparable = comparable2;
                    }
                }
            }
            Integer num = (Integer) comparable;
            int intValue = num == null ? 0 : num.intValue();
            int size = (i2.size() * 0) + sb.length();
            Indent dVar = Indent.f5658a;
            int c = C4211b.m5268c(i2);
            ArrayList arrayList4 = new ArrayList();
            int i4 = 0;
            for (Object obj2 : i2) {
                i4++;
                if (i4 >= 0) {
                    String str4 = (String) obj2;
                    if ((i4 == 0 || i4 == c) && C0969e.m9843i(str4)) {
                        str = null;
                    } else {
                        C5964j.m2153e(str4, "<this>");
                        if (intValue >= 0) {
                            int length2 = str4.length();
                            if (intValue <= length2) {
                                length2 = intValue;
                            }
                            String substring = str4.substring(length2);
                            C5964j.m2154d(substring, "this as java.lang.String).substring(startIndex)");
                            str = (String) dVar.mo49a(substring);
                        } else {
                            throw new IllegalArgumentException(outline.m3591y("Requested character count ", intValue, " is less than zero.").toString());
                        }
                    }
                    if (str != null) {
                        arrayList4.add(str);
                    }
                } else {
                    C4211b.m5260k();
                    throw null;
                }
            }
            StringBuilder sb2 = new StringBuilder(size);
            C5964j.m2153e(arrayList4, "<this>");
            C5964j.m2153e(sb2, "buffer");
            C5964j.m2153e("\n", "separator");
            C5964j.m2153e("", "prefix");
            C5964j.m2153e("", "postfix");
            C5964j.m2153e("...", "truncated");
            sb2.append((CharSequence) "");
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                Object next = it4.next();
                i++;
                if (i > 1) {
                    sb2.append((CharSequence) "\n");
                }
                C5964j.m2153e(sb2, "<this>");
                if (next == null ? true : next instanceof CharSequence) {
                    sb2.append((CharSequence) next);
                } else if (next instanceof Character) {
                    sb2.append(((Character) next).charValue());
                } else {
                    sb2.append((CharSequence) String.valueOf(next));
                }
            }
            sb2.append((CharSequence) "");
            String sb3 = sb2.toString();
            C5964j.m2154d(sb3, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
            hVar2.m3421e(sb3);
            AwesomeOneBtnDialog hVar3 = hVar2;
            String str5 = AbstractApplicationC3661k.f15443b[3];
            C5964j.m2154d(str5, "IMovieAppliction.tips[3]");
            hVar3.m3418h(str5);
            hVar3.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new C3457c(), hVar3));
            hVar3.m3419g();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        AnalyticsHandler.INSTANCE.logScreen("nidongde_dashboard");
    }
}
