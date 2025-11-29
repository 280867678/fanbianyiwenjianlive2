package com.hex.wanshiwu.v2.nidongde.videolist.fragment;

import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoHome;
import com.fanchen.imovie.entity.face.IVideo;
import com.fanchen.imovie.retrofit.RetrofitManager;
import com.fanchen.imovie.retrofit.callback.RefreshCallback;
import com.fanchen.imovie.retrofit.callback.RetrofitCallback;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.permission.IRoleSupporter;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.cartoon.chapter.CartoonChapterActivity;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.AiQuService;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.request.AiQuHomeRequest;
import com.hex.wanshiwu.v2.nidongde.engine.bale.BaleService;
import com.hex.wanshiwu.v2.nidongde.engine.cangjige.CangJiGeService;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.HongXingService;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request.HongXingHomeRequest;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.LouFengService;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.Loufeng;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMi;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiCartoonService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiNovelService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.request.MaoMiCartoonListRequest;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.home.request.MaoMiHomeRequest;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.novel.MaoMiNovelHomeRequest;
import com.hex.wanshiwu.v2.nidongde.engine.meimeng.MeiMengService;
import com.hex.wanshiwu.v2.nidongde.engine.mumu.MuMu;
import com.hex.wanshiwu.v2.nidongde.engine.mumu.MuMuService;
import com.hex.wanshiwu.v2.nidongde.engine.nangua.NanGuaService;
import com.hex.wanshiwu.v2.nidongde.engine.p355cm.CMService;
import com.hex.wanshiwu.v2.nidongde.engine.qiukui.QiuKuiShiPinService;
import com.hex.wanshiwu.v2.nidongde.engine.sebo.SeBoService;
import com.hex.wanshiwu.v2.nidongde.engine.taiyang.TaiYangService;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.WoWoSheQuService;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.request.WoWoSheQuHomeRequest;
import com.hex.wanshiwu.v2.nidongde.engine.xiangjiao.XiangjiaoService;
import com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.XiaoZhuShiPinService;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XFBHandler;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XingFuBaoService;
import com.hex.wanshiwu.v2.nidongde.engine.yumi.YuMiService;
import com.hex.wanshiwu.v2.nidongde.image.ImageListActivity;
import com.hex.wanshiwu.v2.nidongde.loufeng.LouFengActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videolist.page.ChannelPageKey;
import com.hex.wanshiwu.v2.nidongde.videolist.page.PageManager;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.DeviceUtil;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.util.GlideUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListFragmentV2 */
/* loaded from: classes2.dex */
public class VideoListFragmentV2 extends BaseFragment {

    /* renamed from: da */
    public static VideoListFragmentV2 f31565da;

    /* renamed from: ea */
    public String f31566ea;

    /* renamed from: fa */
    public String f31567fa;

    /* renamed from: ga */
    public String f31568ga;

    /* renamed from: ia */
    public RetrofitManager f31570ia;

    /* renamed from: ja */
    public VideoListAdapterV2 f31571ja;

    /* renamed from: la */
    public ChannelPageKey f31573la;
    public RecyclerView mRecyclerView;
    public SwipeRefreshLayout mSwipeRefreshLayout;

    /* renamed from: ha */
    public int f31569ha = 1;

    /* renamed from: ka */
    public boolean f31572ka = true;

    /* renamed from: ma */
    public int f31574ma = 1;

    /* renamed from: na */
    public boolean f31575na = false;

    /* renamed from: oa */
    public Gson f31576oa = new Gson();

    /* renamed from: pa */
    public RetrofitCallback<VideoHome> f31577pa = new RefreshCallback<VideoHome>() { // from class: com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListFragmentV2.6
        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10689a(int i) {
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: b */
        public void mo10685b(int i) {
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10686a(int i, String str) {
            if (VideoListFragmentV2.this.m38790V() && !VideoListFragmentV2.this.m38789W()) {
                VideoListFragmentV2.this.m10757c(str);
            }
        }

        /* renamed from: a */
        public void mo10687a(int i, VideoHome videoHome) {
            if (VideoListFragmentV2.this.m38790V() && !VideoListFragmentV2.this.m38789W()) {
                FirebaseCrashlytics a = FirebaseCrashlytics.m16552a();
                a.m16549a("videolistv2 fragment load data with " + VideoListFragmentV2.this.f31568ga + " path " + VideoListFragmentV2.this.f31566ea + " end ");
                if (videoHome == null || !videoHome.m31560k()) {
                    VideoListFragmentV2.this.m10757c("请求网络数据出错");
                    return;
                }
                List<Video> a2 = videoHome.m31564a();
                VideoListFragmentV2.this.mSwipeRefreshLayout.setRefreshing(false);
                VideoListFragmentV2.this.f31571ja.m31943r().m31815c(true);
                if (a2 == null || a2.size() == 0) {
                    VideoListFragmentV2.this.m10728x(1);
                    VideoListFragmentV2.this.f31571ja.m31983b(VideoListFragmentV2.this.m10773La());
                    VideoListFragmentV2.this.m10754d("没有更多了");
                    VideoListFragmentV2.this.f31571ja.m31943r().m31809i();
                    return;
                }
                if (VideoListFragmentV2.this.f31569ha == 1) {
                    VideoListFragmentV2.this.f31571ja.m31976b(a2);
                } else {
                    VideoListFragmentV2.this.f31571ja.m31986a((Collection) a2);
                }
                VideoListFragmentV2.this.f31571ja.m31943r().m31810h();
                VideoListFragmentV2.m10755d(VideoListFragmentV2.this);
            }
        }
    };

    /* renamed from: d */
    public static /* synthetic */ int m10755d(VideoListFragmentV2 videoListFragmentV2) {
        int i = videoListFragmentV2.f31569ha;
        videoListFragmentV2.f31569ha = i + 1;
        return i;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_video_list_v2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(m38810Ea(), PadUtil.m8918a(m38810Ea()) ? 4 : 2));
        this.mRecyclerView.m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), (int) SizeUtil.m14511a(8.0f)));
        m10771Na();
        m10768Qa();
        m10769Pa();
    }

    /* renamed from: La */
    public final View m10773La() {
        View inflate = m38688w().inflate(R.layout.empty_view, (ViewGroup) this.mRecyclerView, false);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListFragmentV2.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoListFragmentV2.this.mSwipeRefreshLayout.setRefreshing(true);
                VideoListFragmentV2.this.m10766Sa();
            }
        });
        return inflate;
    }

    /* renamed from: Ma */
    public final RetrofitManager m10772Ma() {
        return this.f31570ia;
    }

    /* renamed from: Na */
    public final void m10771Na() {
        this.f31571ja = new VideoListAdapterV2(new ImageLoaderHelper() { // from class: com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListFragmentV2.3
            @Override // com.hex.wanshiwu.p345v2.util.ImageLoaderHelper
            /* renamed from: a */
            public void mo8925a(ImageView imageView, String str) {
                GlideUtil.m14697c(VideoListFragmentV2.this, imageView, str);
            }
        });
        this.f31571ja.m31975b(true);
        this.mRecyclerView.setAdapter(this.f31571ja);
        this.f31571ja.m31992a(new OnItemClickListener() { // from class: com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListFragmentV2.4
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public void mo10632a(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
                boolean z = (VideoListFragmentV2.this.m38814Ca() instanceof IRoleSupporter) && ((IRoleSupporter) VideoListFragmentV2.this.m38814Ca()).isFree();
                IVideo iVideo = (IVideo) baseQuickAdapter.m31952j().get(i);
                if (VideoListFragmentV2.this.f31568ga.equals(LouFengService.class.getName())) {
                    VideoListFragmentV2.this.m38757b(LouFengActivity.newIntent(VideoListFragmentV2.this.m38814Ca(), iVideo.getTitle(), iVideo.getId()));
                } else if (VideoListFragmentV2.this.f31568ga.equals(MaoMiNovelService.class.getName())) {
                    RouterUtil.m14688a(VideoListFragmentV2.this.m38814Ca(), Uri.parse(iVideo.getUrl()), iVideo.getTitle());
                } else if (VideoListFragmentV2.this.f31568ga.equals(MaoMiCartoonService.class.getName())) {
                    VideoListFragmentV2.this.m38757b(CartoonChapterActivity.newIntent(VideoListFragmentV2.this.m38814Ca(), iVideo.getTitle(), iVideo.getId()));
                } else if (VideoListFragmentV2.this.f31568ga.equals(MuMuService.class.getName())) {
                    VideoListFragmentV2.this.m38757b(ImageListActivity.newIntent(VideoListFragmentV2.this.m38814Ca(), iVideo.getTitle(), iVideo.getId(), iVideo.getExtras()));
                } else {
                    VideoDetailsActivityV2.startActivity(VideoListFragmentV2.this.m38810Ea(), iVideo, Boolean.valueOf(z), new Report.VideoTrackingModel(Platform.m10777a(iVideo.mo31559i()).f31561ua, iVideo.getTitle(), iVideo.mo31558j(), iVideo.getId(), iVideo.getUrl(), VideoListFragmentV2.this.f31567fa));
                }
            }
        });
    }

    /* renamed from: Oa */
    public void m10770Oa() {
        this.f31566ea = m38714j().getString("path");
        this.f31567fa = m38714j().getString("category");
        this.f31568ga = m38714j().getString("className");
        this.f31573la = new ChannelPageKey(this.f31568ga, this.f31566ea);
        this.f31574ma = PageManager.m10722a(this.f31573la);
        this.f31569ha = this.f31574ma;
        f31565da = this;
    }

    /* renamed from: Pa */
    public final void m10769Pa() {
        this.f31571ja.m31943r().m31828a(new OnLoadMoreListener() { // from class: com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListFragmentV2.5
            @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
            /* renamed from: a */
            public void mo10726a() {
                VideoListFragmentV2.this.m10767Ra();
            }
        });
        this.f31571ja.m31943r().m31817b(true);
    }

    /* renamed from: Qa */
    public final void m10768Qa() {
        this.mSwipeRefreshLayout.setColorSchemeColors(Color.rgb(47, (int) TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 189));
        this.mSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListFragmentV2.2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            /* renamed from: a */
            public void mo10727a() {
                VideoListFragmentV2.this.m10766Sa();
            }
        });
    }

    /* renamed from: Ra */
    public final void m10767Ra() {
        m10729w(this.f31569ha);
    }

    /* renamed from: Sa */
    public final void m10766Sa() {
        this.f31571ja.m31943r().m31815c(false);
        this.f31569ha = this.f31574ma;
        m10729w(this.f31569ha);
    }

    /* renamed from: j */
    public final boolean m10743j(int i) {
        if (!MaoMiCartoonService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        MaoMiCartoonListRequest maoMiCartoonListRequest = new MaoMiCartoonListRequest(i);
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", AppConst.MaoMiConfig.m14667a() + "/api/comic/" + this.f31566ea + "?params=" + MaoMi.m13759b(this.f31576oa.m15437a(maoMiCartoonListRequest)));
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: ja */
    public void mo10742ja() {
        super.mo10742ja();
        m10728x(this.f31569ha);
        FirebaseCrashlytics a = FirebaseCrashlytics.m16552a();
        a.m16549a("videolistv2 fragment " + this.f31568ga + " path " + this.f31566ea + " destroy  current page" + this.f31569ha);
    }

    /* renamed from: k */
    public final boolean m10741k(int i) {
        if (!MaoMiNovelService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        MaoMiNovelHomeRequest maoMiNovelHomeRequest = new MaoMiNovelHomeRequest(Integer.parseInt(this.f31566ea), i);
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", AppConst.MaoMiConfig.m14667a() + "/api/v2/novels/index?params=" + MaoMi.m13759b(this.f31576oa.m15437a(maoMiNovelHomeRequest)));
        return true;
    }

    /* renamed from: l */
    public final boolean m10740l(int i) {
        if (!MeiMengService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        RetrofitManager Ma = m10772Ma();
        String str = this.f31568ga;
        RetrofitCallback<VideoHome> retrofitCallback = this.f31577pa;
        Ma.m31543a(str, retrofitCallback, "home", AppConst.MeiMengConfig.m14665a() + "/apix/movie/index", AppConst.MeiMengConfig.f28865a, AppConst.MeiMengConfig.f28866b, AppConst.MeiMengConfig.f28867c, "2", this.f31566ea, String.valueOf(i));
        return true;
    }

    /* renamed from: m */
    public final boolean m10739m(int i) {
        if (!MuMuService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        String a = MuMu.m13754a(this.f31566ea, String.valueOf(i));
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", "1.1.2", "868152038015467", "MuMu", "6.0.1", "23", a, MuMu.m13749f("_app_version=1.1.2&_device_id=868152038015467&_device_type=MuMu&_device_version=6.0.1&_sdk_version=23&data=" + a + "maomi_pass_xyz"));
        return true;
    }

    /* renamed from: n */
    public final boolean m10738n(int i) {
        if (!NanGuaService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", new AiQuHomeRequest(this.f31566ea, i));
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: na */
    public void mo361na() {
        super.mo361na();
        FirebaseCrashlytics a = FirebaseCrashlytics.m16552a();
        a.m16549a("videolist fragment " + this.f31568ga + " path " + this.f31566ea + " pause  current page" + this.f31569ha);
    }

    /* renamed from: o */
    public final boolean m10737o(int i) {
        if (!QiuKuiShiPinService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", this.f31566ea, "new", Integer.valueOf(i), DeviceUtil.m8926a(), "0");
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
        if (this.f31572ka) {
            this.f31572ka = false;
            this.mSwipeRefreshLayout.setRefreshing(true);
            m10766Sa();
        }
        FirebaseCrashlytics a = FirebaseCrashlytics.m16552a();
        a.m16549a("videolist fragment " + this.f31568ga + " path " + this.f31566ea + " resume  current page" + this.f31569ha);
    }

    /* renamed from: p */
    public final boolean m10736p(int i) {
        if (!SeBoService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", "20", "3", this.f31566ea, Integer.valueOf(i));
        return true;
    }

    /* renamed from: q */
    public final boolean m10735q(int i) {
        if (!TaiYangService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", this.f31566ea, "new", AppConst.TaiYangConfig.f28921a, 0, Integer.valueOf(i));
        return true;
    }

    /* renamed from: r */
    public final boolean m10734r(int i) {
        if (!WoWoSheQuService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", "eyJhbGciOiJIUzI1NiJ9.eyJleHQiOjE1OTg1MjU1OTYwMzIsInVpZCI6MTQ4NDk1LCJpYXQiOjE1OTc1ODY0OTc5MjB9.RTid5mewe0Ffz8Cidmzyu5Yui7H71YUItaReLUkAeVM", new WoWoSheQuHomeRequest(String.valueOf(i), this.f31566ea));
        return true;
    }

    /* renamed from: s */
    public final boolean m10733s(int i) {
        if (!XiangjiaoService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", this.f31566ea + "-0-0-0-0-0-0-0-0-" + i);
        return true;
    }

    /* renamed from: t */
    public final boolean m10732t(int i) {
        if (!XiaoZhuShiPinService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", this.f31566ea, Integer.valueOf((i - 1) * 10), Integer.valueOf((i * 10) - 1), "valid", "latest");
        return true;
    }

    /* renamed from: u */
    public final boolean m10731u(int i) {
        if (!XingFuBaoService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", XFBHandler.m13745a(this.f31566ea, i));
        return true;
    }

    /* renamed from: v */
    public final boolean m10730v(int i) {
        if (!YuMiService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", this.f31566ea, Integer.valueOf(i));
        return true;
    }

    /* renamed from: w */
    public void m10729w(int i) {
        FirebaseCrashlytics a = FirebaseCrashlytics.m16552a();
        a.m16549a("videolistv2 fragment load data with " + this.f31568ga + " path " + this.f31566ea + " page " + i + " start");
        RetrofitManager Ma = m10772Ma();
        if (CMService.class.getName().equals(this.f31568ga)) {
            String str = this.f31568ga;
            RetrofitCallback<VideoHome> retrofitCallback = this.f31577pa;
            Ma.m31543a(str, retrofitCallback, "home", this.f31566ea, "new", i + "", com.fanchen.imovie.util.DeviceUtil.m31520e(m38707l()), "0");
        } else if (!m10736p(i) && !m10734r(i) && !m10730v(i) && !m10732t(i) && !m10756d(i) && !m10738n(i) && !m10753e(i) && !m10737o(i) && !m10740l(i) && !m10751f(i) && !m10731u(i) && !m10735q(i) && !m10733s(i) && !m10745i(i) && !m10741k(i) && !m10743j(i) && !m10747h(i) && !m10749g(i) && !m10739m(i) && BaleService.class.getName().equals(this.f31568ga)) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.m15404a("sortId", this.f31566ea);
            jsonObject.m15404a("tagId", "");
            String str2 = this.f31568ga;
            RetrofitCallback<VideoHome> retrofitCallback2 = this.f31577pa;
            Ma.m31543a(str2, retrofitCallback2, "home", jsonObject, i + "");
        }
    }

    /* renamed from: x */
    public final void m10728x(int i) {
        if (!this.f31575na) {
            this.f31575na = true;
            PageManager.m10721a(this.f31573la, i);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        this.f31570ia = RetrofitManager.m31547a(m38810Ea());
        m10770Oa();
    }

    /* renamed from: d */
    public final boolean m10756d(int i) {
        if (!AiQuService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", new AiQuHomeRequest(this.f31566ea, i));
        return true;
    }

    /* renamed from: e */
    public final boolean m10753e(int i) {
        if (!CangJiGeService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", this.f31566ea, String.valueOf(i));
        return true;
    }

    /* renamed from: f */
    public final boolean m10751f(int i) {
        if (!HongXingService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        RetrofitManager Ma = m10772Ma();
        String str = this.f31568ga;
        RetrofitCallback<VideoHome> retrofitCallback = this.f31577pa;
        String str2 = this.f31566ea;
        Ma.m31543a(str, retrofitCallback, "home", new HongXingHomeRequest(str2, i + ""));
        return true;
    }

    /* renamed from: g */
    public final boolean m10749g(int i) {
        if (!LouFengService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        String[] split = this.f31566ea.split("-");
        String a = Loufeng.m13793a(i, Integer.parseInt(split[1]), Integer.parseInt(split[0]));
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", AppConst.LouFengConfig.f28831a + "/apiv286.php?" + System.currentTimeMillis(), a);
        return true;
    }

    /* renamed from: h */
    public final boolean m10747h(int i) {
        if (!LutubeService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", LutubeHandler.f29618a.m13778b(this.f31566ea, i), "okhttp/4.2.2");
        return true;
    }

    /* renamed from: i */
    public final boolean m10745i(int i) {
        if (!MaoMiService.class.getName().equals(this.f31568ga)) {
            return false;
        }
        MaoMiHomeRequest maoMiHomeRequest = new MaoMiHomeRequest(this.f31566ea, i);
        m10772Ma().m31543a(this.f31568ga, this.f31577pa, "home", AppConst.MaoMiConfig.m14667a() + "/api/special/video?params=" + MaoMi.m13759b(this.f31576oa.m15437a(maoMiHomeRequest)));
        return true;
    }

    /* renamed from: a */
    public static Fragment m10762a(String str, String str2, String str3, int i, int i2, boolean z, boolean z2, boolean z3, String str4, boolean z4) {
        VideoListFragmentV2 videoListFragmentV2 = new VideoListFragmentV2();
        Bundle bundle = new Bundle();
        bundle.putString("category", str);
        bundle.putString("path", str2);
        bundle.putInt("multiple", i);
        bundle.putInt("page_start", i2);
        bundle.putBoolean("load", z);
        bundle.putBoolean("isZero", z3);
        bundle.putString("className", str3);
        bundle.putBoolean("isLive", z2);
        bundle.putBoolean("bangumiroot", z4);
        videoListFragmentV2.m38703m(bundle);
        return videoListFragmentV2;
    }

    /* renamed from: d */
    public final void m10754d(String str) {
        if (m38795Q()) {
            ToastUtil.m8893a(str);
        }
    }

    /* renamed from: c */
    public final void m10757c(String str) {
        m10754d(str);
        this.f31571ja.m31983b(m10773La());
        this.mSwipeRefreshLayout.setRefreshing(false);
        this.f31571ja.m31943r().m31815c(true);
        this.f31571ja.m31943r().m31808j();
    }

    /* renamed from: a */
    public static Fragment m10761a(String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3, String str4, boolean z4) {
        return m10762a(str, str2, str3, i, 1, z, z2, z3, str4, z4);
    }
}
