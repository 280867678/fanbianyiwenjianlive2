package com.hex.wanshiwu.v2.nidongde.videoplay;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.fanchen.imovie.AbstractMovieApplication;
import com.fanchen.imovie.base.BaseActivity;
import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.face.IVideo;
import com.fanchen.imovie.retrofit.RetrofitManager;
import com.fanchen.imovie.util.SystemUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.hex.entity.Banner;
import com.hex.specific.config.SpecificConfig;
import com.hex.wanshiwu.base.BaseViewPagerAdapter;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.http.RetrofitResultObserver;
import com.hex.wanshiwu.http.api.AppApi;
import com.hex.wanshiwu.http.api.BDHttpApi;
import com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.cache.InMemoryRepo;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFService;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeService;
import com.hex.wanshiwu.v2.nidongde.engine.meimeng.MeiMengService;
import com.hex.wanshiwu.v2.nidongde.engine.xiangjiao.XiangjiaoService;
import com.hex.wanshiwu.v2.nidongde.engine.yumi.YuMiService;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGService;
import com.hex.wanshiwu.v2.nidongde.lsj.api.LSJService;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.madou.api.MDPlatformService;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengService;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGPlatformService;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHPlatformService;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSService;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.MTService;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouService;
import com.hex.wanshiwu.v2.nidongde.search.SearchOption;
import com.hex.wanshiwu.v2.nidongde.search.SearchPresenter;
import com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueService;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTService;
import com.hex.wanshiwu.v2.nidongde.tom.api.TomService;
import com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListAdapterV2;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQService;
import com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouService;
import com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDService;
import com.hex.wanshiwu.v2.p353na.NativeInvoker;
import com.hex.wanshiwu.v2.recharge.RechargeActivity;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.util.GlideUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.hjq.toast.ToastUtils;
import com.jude.rollviewpager.RollPagerView;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.builder.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.listener.GSYSampleCallBack;
import com.shuyu.gsyvideoplayer.listener.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.player.IjkPlayerManager;
import com.shuyu.gsyvideoplayer.player.PlayerFactory;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import java.util.Collection;
import java.util.List;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2 */
/* loaded from: classes2.dex */
public class VideoDetailsActivityV2 extends BaseActivity implements SearchPresenter.CallBack, VideoDetailPresenter.CallBack {
    public static final String IS_FREE = "is_free";
    public static final String TRACKING_MODEL = "video_tracking_model";
    public static final String VIDEO = "video";

    /* renamed from: B */
    public GSYVideoOptionBuilder f31590B;

    /* renamed from: C */
    public OrientationUtils f31591C;

    /* renamed from: D */
    public boolean f31592D;

    /* renamed from: E */
    public boolean f31593E;

    /* renamed from: F */
    public View f31594F;

    /* renamed from: G */
    public VideoListAdapterV2 f31595G;

    /* renamed from: H */
    public RetrofitManager f31596H;

    /* renamed from: K */
    public SearchPresenter f31599K;

    /* renamed from: L */
    public VideoDetailPresenter f31600L;

    /* renamed from: M */
    public RollPagerView f31601M;
    public AppBarLayout appBar;
    public StandardGSYVideoPlayer detailVideoPlayer;
    public View goToChargeVipBtn;
    public RecyclerView mRecyclerView;
    public CollapsingToolbarLayout toolBarLayout;
    public Toolbar toolbar;
    public View vipExpiredUI;

    /* renamed from: y */
    public IVideo f31609y;

    /* renamed from: x */
    public int f31608x = 0;

    /* renamed from: z */
    public Report.VideoTrackingModel f31610z = null;

    /* renamed from: A */
    public InMemoryRepo f31589A = InMemoryRepo.m14647c();

    /* renamed from: I */
    public String f31597I = "";

    /* renamed from: J */
    public String f31598J = "";

    /* renamed from: N */
    public SearchOption f31602N = new SearchOption();

    /* renamed from: O */
    public boolean f31603O = false;

    /* renamed from: P */
    public boolean f31604P = false;

    /* renamed from: Q */
    public boolean f31605Q = false;

    /* renamed from: R */
    public boolean f31606R = false;

    /* renamed from: S */
    public BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f31607S = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2.7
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
                    SystemUtil.m31506a((Context) VideoDetailsActivityV2.this, banner.href);
                } else {
                    RouterUtil.m14687a(VideoDetailsActivityV2.this, banner.href);
                }
            }
        }
    };

    public static void startActivity(Context context, IVideo iVideo, Boolean bool, Report.VideoTrackingModel videoTrackingModel) {
        try {
            Intent intent = new Intent(context, VideoDetailsActivityV2.class);
            intent.putExtra("video", iVideo);
            intent.putExtra("is_free", bool);
            intent.putExtra(TRACKING_MODEL, videoTrackingModel);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: A */
    public final void m10684A() {
        Bundle bundle = new Bundle();
        bundle.putString("qcl_user_id", NativeInvoker.m14379a());
        bundle.putBoolean("qcl_is_vip", RouterUtil.m14682c());
        bundle.putBoolean("qcl_video_is_free_channel", this.f31604P);
        bundle.putString("qcl_video_service", this.f31609y.mo31559i());
        bundle.putString("qcl_video_title", this.f31609y.getTitle());
        AbstractMovieApplication.analyticsInstance.m16660a("qcl_on_play_video", bundle);
    }

    /* renamed from: B */
    public final void m10683B() {
        Bundle bundle = new Bundle();
        bundle.putString("qcl_user_id", NativeInvoker.m14379a());
        bundle.putBoolean("qcl_is_vip", RouterUtil.m14682c());
        bundle.putBoolean("qcl_video_is_free_channel", this.f31604P);
        bundle.putString("qcl_video_service", this.f31609y.mo31559i());
        bundle.putString("qcl_video_title", this.f31609y.getTitle());
        AbstractMovieApplication.analyticsInstance.m16660a("qcl_on_play_video_error", bundle);
    }

    /* renamed from: C */
    public final boolean m10682C() {
        return true;
    }

    /* renamed from: D */
    public final void m10681D() {
        this.f31593E = true;
    }

    /* renamed from: E */
    public final void m10680E() {
        this.vipExpiredUI.setVisibility(0);
    }

    @Override // com.fanchen.imovie.base.BaseActivity
    /* renamed from: g */
    public int mo10656g() {
        return R.layout.activity_video_detail_v2;
    }

    /* renamed from: n */
    public final GSYVideoPlayer m10645n() {
        if (this.detailVideoPlayer.getFullWindowPlayer() != null) {
            return this.detailVideoPlayer.getFullWindowPlayer();
        }
        return this.detailVideoPlayer;
    }

    /* renamed from: o */
    public final void m10644o() {
        this.f31593E = false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f31591C;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (!GSYVideoManager.m8436b(this)) {
            super.onBackPressed();
        }
    }

    @Override // com.fanchen.imovie.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        VideoDetailPresenter videoDetailPresenter = this.f31600L;
        if (videoDetailPresenter != null) {
            videoDetailPresenter.m10720a();
        }
        SearchPresenter searchPresenter = this.f31599K;
        if (searchPresenter != null) {
            searchPresenter.m11381a();
        }
        super.onDestroy();
        m10645n().release();
        OrientationUtils orientationUtils = this.f31591C;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.videoplay.VideoDetailPresenter.CallBack
    public void onFetchVideoDetailFail() {
        ToastUtils.m8718a((CharSequence) "获取视频信息失败,请稍后重试");
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.videoplay.VideoDetailPresenter.CallBack
    public void onFetchVideoDetailSuccess(Video video) {
        if (video.getTitle() == null) {
            onFetchVideoDetailFail();
            return;
        }
        if (video.getTitle().isEmpty()) {
            video.m31571e(this.f31609y.getTitle());
        }
        m10663c(video.mo31559i());
        m10666b(video.mo31559i());
        m10671a(video.mo31559i());
        m10677a(video);
        m10669b(video);
        if (!this.f31603O) {
            m10633z();
            this.f31603O = true;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.search.SearchPresenter.CallBack
    public void onLoadSearchFail(String str) {
        this.f31595G.m31983b(this.f31594F);
        this.f31595G.m31943r().m31815c(true);
        this.f31595G.m31943r().m31808j();
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.search.SearchPresenter.CallBack
    public void onLoadSearchSuccess(int i, List<Video> list) {
        this.f31595G.m31943r().m31815c(true);
        if (list == null || list.size() == 0) {
            this.f31595G.m31983b(this.f31594F);
            this.f31595G.m31943r().m31809i();
            return;
        }
        if (i == 1) {
            this.f31595G.m31976b(list);
        } else {
            this.f31595G.m31986a((Collection) list);
        }
        this.f31595G.m31943r().m31810h();
        m10642q();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        m10645n().onVideoPause();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        m10645n().onVideoResume();
        super.onResume();
    }

    /* renamed from: p */
    public final void m10643p() {
        this.vipExpiredUI.setVisibility(4);
    }

    /* renamed from: q */
    public final void m10642q() {
        if (this.f31609y.mo31559i().equals(HGPlatformService.class.getName())) {
            this.f31595G.m31943r().m31809i();
        }
    }

    /* renamed from: r */
    public final View m10641r() {
        this.f31594F = getLayoutInflater().inflate(R.layout.empty_view, (ViewGroup) this.mRecyclerView, false);
        this.f31594F.setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoDetailsActivityV2.this.f31599K.m11373b(VideoDetailsActivityV2.this.f31602N);
            }
        });
        return this.f31594F;
    }

    /* renamed from: s */
    public final void m10640s() {
        this.f31596H = RetrofitManager.m31547a(this);
        this.f31600L = new VideoDetailPresenter(this.f31596H, this, this);
        this.f31599K = new SearchPresenter(this, this.f31596H, this);
    }

    /* renamed from: t */
    public final void m10639t() {
        this.f31595G = new VideoListAdapterV2(new ImageLoaderHelper() { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2.1
            @Override // com.hex.wanshiwu.p345v2.util.ImageLoaderHelper
            /* renamed from: a */
            public void mo8925a(ImageView imageView, String str) {
                GlideUtil.m14698c(VideoDetailsActivityV2.this, imageView, str);
            }
        });
        this.f31595G.m31975b(true);
        this.mRecyclerView.setAdapter(this.f31595G);
        this.f31595G.m31950k(R.layout.loading_view);
        this.f31595G.m31992a(new OnItemClickListener() { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2.2
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public void mo10632a(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
                if (!VideoDetailsActivityV2.this.f31609y.getTitle().equals(((IVideo) baseQuickAdapter.m31952j().get(i)).getTitle()) && !VideoDetailsActivityV2.this.f31593E) {
                    VideoDetailsActivityV2.this.f31609y = (IVideo) baseQuickAdapter.m31952j().get(i);
                    VideoDetailsActivityV2.this.m10647m();
                    VideoDetailsActivityV2.this.appBar.setExpanded(true);
                }
            }
        });
        if (!this.f31609y.mo31559i().equals(ZYDService.class.getName()) && !this.f31609y.mo31559i().equals(TomService.class.getName()) && !this.f31609y.mo31559i().equals(LSJService.class.getName()) && !this.f31609y.mo31559i().equals(AVFService.class.getName()) && !this.f31609y.mo31559i().equals(WQSQService.class.getName()) && !this.f31609y.mo31559i().equals(QiYouService.class.getName()) && !this.f31609y.mo31559i().equals(YouShouService.class.getName())) {
            this.f31595G.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.G.a
                @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                /* renamed from: a */
                public final void mo10726a() {
                    VideoDetailsActivityV2.this.m10636w();
                }
            });
            this.f31595G.m31943r().m31817b(true);
        }
    }

    /* renamed from: u */
    public final void m10638u() {
        if (this.f31609y.mo31559i().equals(MeiMengService.class.getName()) || this.f31609y.mo31559i().equals(KHPlatformService.class.getName()) || this.f31609y.mo31559i().equals(LutubeService.class.getName()) || this.f31609y.mo31559i().equals(FGService.class.getName()) || this.f31609y.mo31559i().equals(TomService.class.getName()) || this.f31609y.mo31559i().equals(LSJService.class.getName()) || this.f31609y.mo31559i().equals(MDPlatformService.class.getName()) || this.f31609y.mo31559i().equals(KSService.class.getName()) || this.f31609y.mo31559i().equals(SMTService.class.getName()) || this.f31609y.mo31559i().equals(QiYouService.class.getName()) || this.f31609y.mo31559i().equals(NingMengService.class.getName()) || this.f31609y.mo31559i().equals(AVFService.class.getName()) || this.f31609y.mo31559i().equals(ShanQueService.class.getName()) || this.f31609y.mo31559i().equals(YouShouService.class.getName()) || this.f31609y.mo31559i().equals(MTService.class.getName())) {
            PlayerFactory.m8403a(Exo2PlayerManager.class);
        } else {
            PlayerFactory.m8403a(IjkPlayerManager.class);
        }
        if (this.f31609y.mo31559i().equals(KHPlatformService.class.getName())) {
            ExoSourceManager.setExoMediaSourceInterceptListener(AbstractMovieApplication.fetchKHExoMSInterceptorListener());
        } else if (this.f31609y.mo31559i().equals(AVFService.class.getName())) {
            ExoSourceManager.setExoMediaSourceInterceptListener(AbstractMovieApplication.fetchAVFExoMSInterceptorListener());
        } else if (this.f31609y.mo31559i().equals(MDPlatformService.class.getName())) {
            ExoSourceManager.setExoMediaSourceInterceptListener(AbstractMovieApplication.fetchMDExoMSInterceptorListener());
        } else if (this.f31609y.mo31559i().equals(LutubeService.class.getName()) && LTPlatformUtil.m12242a(LutubeHandler.f29618a.m13764m())) {
            ExoSourceManager.setExoMediaSourceInterceptListener(AbstractMovieApplication.fetchLutubeExoMSInterceptorListener());
        } else if (this.f31609y.mo31559i().equals(FGService.class.getName())) {
            ExoSourceManager.setExoMediaSourceInterceptListener(AbstractMovieApplication.fetchFGExoMSInterceptorListener());
        } else if (this.f31609y.mo31559i().equals(LSJService.class.getName())) {
            ExoSourceManager.setExoMediaSourceInterceptListener(AbstractMovieApplication.fetchLSJExoMSInterceptorListener());
        } else if (this.f31609y.mo31559i().equals(KSService.class.getName()) || this.f31609y.mo31559i().equals(SMTService.class.getName()) || this.f31609y.mo31559i().equals(QiYouService.class.getName())) {
            ExoSourceManager.setExoMediaSourceInterceptListener(AbstractMovieApplication.fetchKSExoMSInterceptorListener());
        } else {
            ExoSourceManager.resetExoMediaSourceInterceptListener();
        }
        this.detailVideoPlayer.getTitleTextView().setVisibility(8);
        this.detailVideoPlayer.getBackButton().setVisibility(8);
        this.f31591C = new OrientationUtils(this, this.detailVideoPlayer);
        this.f31591C.setEnable(false);
        this.f31590B = new GSYVideoOptionBuilder().setIsTouchWiget(true).setRotateViewAuto(false).setLockLand(false).setShowFullAnimation(false).setNeedLockFull(true).setSeekRatio(10.0f).setCacheWithPlay(false).setAutoFullWithSize(true).setVideoAllCallBack(new GSYSampleCallBack() { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2.4
            @Override // com.shuyu.gsyvideoplayer.listener.GSYSampleCallBack, com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public void onPlayError(String str, Object... objArr) {
                super.onPlayError(str, objArr);
                VideoDetailsActivityV2.this.m10661d("播放失败,请更换其他影片");
                VideoDetailsActivityV2.this.m10644o();
                VideoDetailsActivityV2.this.m10683B();
            }

            @Override // com.shuyu.gsyvideoplayer.listener.GSYSampleCallBack, com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public void onPrepared(String str, Object... objArr) {
                super.onPrepared(str, objArr);
                VideoDetailsActivityV2.this.m10659e(str);
                VideoDetailsActivityV2.this.f31591C.setEnable(true);
                VideoDetailsActivityV2.this.f31592D = true;
                VideoDetailsActivityV2.this.m10644o();
                VideoDetailsActivityV2.this.m10684A();
            }

            @Override // com.shuyu.gsyvideoplayer.listener.GSYSampleCallBack, com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public void onQuitFullscreen(String str, Object... objArr) {
                super.onQuitFullscreen(str, objArr);
                if (VideoDetailsActivityV2.this.f31591C != null) {
                    VideoDetailsActivityV2.this.f31591C.backToProtVideo();
                }
            }
        });
        this.f31590B.build(this.detailVideoPlayer);
        this.detailVideoPlayer.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoDetailsActivityV2.this.f31591C.resolveByClick();
                VideoDetailsActivityV2 videoDetailsActivityV2 = VideoDetailsActivityV2.this;
                videoDetailsActivityV2.detailVideoPlayer.startWindowFullscreen(videoDetailsActivityV2, true, true);
            }
        });
        this.detailVideoPlayer.setGSYVideoProgressListener(new GSYVideoProgressListener() { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2.6
            @Override // com.shuyu.gsyvideoplayer.listener.GSYVideoProgressListener
            /* renamed from: a */
            public void mo8422a(int i, int i2, int i3, int i4) {
                if (VideoDetailsActivityV2.this.m10651k() && i3 > (VideoDetailsActivityV2.this.f31608x + AppConst.VideoPlayConfig.f28930a + AppConst.VideoPlayConfig.f28931b) * 1000) {
                    VideoDetailsActivityV2.this.detailVideoPlayer.getCurrentPlayer().onVideoPause();
                    VideoDetailsActivityV2 videoDetailsActivityV2 = VideoDetailsActivityV2.this;
                    videoDetailsActivityV2.m10661d(videoDetailsActivityV2.getString(R.string.video_vip_tips));
                    VideoDetailsActivityV2.this.m10680E();
                }
            }
        });
    }

    /* renamed from: v */
    public final void m10637v() {
        setSupportActionBar(this.toolbar);
        this.toolBarLayout.setTitleEnabled(true);
        m10657f(this.f31609y.getTitle());
        getSupportActionBar().mo42506d(true);
        this.mRecyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        this.mRecyclerView.m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), (int) SizeUtil.m14511a(8.0f)));
        this.f31601M = (RollPagerView) getLayoutInflater().inflate(R.layout.item_video_detail_ad, (ViewGroup) this.mRecyclerView, false);
        this.goToChargeVipBtn.setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoDetailsActivityV2.this.startActivity(RechargeActivity.newIntent(VideoDetailsActivityV2.this));
                VideoDetailsActivityV2.this.finish();
            }
        });
    }

    /* renamed from: w */
    public /* synthetic */ void m10636w() {
        this.f31599K.m11377a(this.f31602N);
    }

    /* renamed from: x */
    public final void m10635x() {
        List<Banner> a = this.f31589A.m14651a();
        if (a.size() != 0) {
            m10670a(a);
        } else {
            BDHttpApi.m14816a(new RetrofitResultObserver<List<Banner>>() { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2.9
                @Override // com.hex.wanshiwu.http.RetrofitResultObserver
                /* renamed from: a */
                public void mo9090a(int i, Result<List<Banner>> result) {
                    List<Banner> list;
                    super.mo9090a(i, result);
                    if (i == 200 && (list = result.f28655c) != null && list.size() != 0) {
                        VideoDetailsActivityV2.this.f31589A.m14649a(list);
                        VideoDetailsActivityV2.this.m10670a(list);
                    }
                }
            }, SpecificConfig.f28518k);
        }
    }

    /* renamed from: y */
    public final void m10634y() {
        this.f31600L.m10719a(this.f31609y);
    }

    /* renamed from: z */
    public final void m10633z() {
        this.f31595G.m31943r().m31815c(false);
        this.f31599K.m11373b(this.f31602N);
    }

    /* renamed from: c */
    public final void m10665c(Video video) {
        if (this.f31610z != null && !this.f31606R) {
            if (video.getId() != null && !video.getId().isEmpty()) {
                this.f31610z.f28750d = video.getId();
            }
            this.f31610z.f28751e = video.getUrl();
            this.f31606R = true;
        }
    }

    /* renamed from: d */
    public final void m10661d(String str) {
        ToastUtil.m8893a(str);
    }

    /* renamed from: e */
    public final void m10659e(String str) {
        Report.VideoTrackingModel videoTrackingModel = this.f31610z;
        if (videoTrackingModel != null && !this.f31605Q && str.equals(videoTrackingModel.f28751e)) {
            try {
                Report.m14677a(this.f31610z);
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f31605Q = true;
                throw th;
            }
            this.f31605Q = true;
        }
    }

    /* renamed from: f */
    public final void m10657f(String str) {
        this.toolBarLayout.setTitle(str);
    }

    /* renamed from: k */
    public final boolean m10651k() {
        return !RouterUtil.m14682c();
    }

    /* renamed from: l */
    public final void m10649l() {
        m10635x();
        m10647m();
    }

    /* renamed from: m */
    public final void m10647m() {
        m10681D();
        m10634y();
    }

    /* renamed from: b */
    public final void m10669b(Video video) {
        this.f31597I = video.getExtras();
        if (this.f31597I.isEmpty() && !this.f31598J.isEmpty()) {
            this.f31597I = this.f31598J;
        }
        SearchOption searchOption = this.f31602N;
        searchOption.f31211a = this.f31597I;
        searchOption.f31212b = video.mo31559i();
    }

    @Override // com.fanchen.imovie.base.BaseActivity
    /* renamed from: a */
    public void mo10678a(Bundle bundle, LayoutInflater layoutInflater) {
        super.mo10678a(bundle, layoutInflater);
        m10679a(getIntent());
        m10637v();
        m10641r();
        m10638u();
        m10640s();
        if (this.f31604P || m10682C()) {
            m10639t();
            m10649l();
        }
    }

    public static void startActivity(Context context, IVideo iVideo, Boolean bool) {
        startActivity(context, iVideo, bool, null);
    }

    /* renamed from: b */
    public final void m10666b(String str) {
        if (str.equals(XiangjiaoService.class.getName())) {
            this.f31608x = 30;
        }
    }

    /* renamed from: c */
    public final void m10663c(String str) {
        if (str.equals(YuMiService.class.getName())) {
            this.f31608x = 30;
        }
    }

    /* renamed from: a */
    public final void m10679a(Intent intent) {
        IVideo iVideo = (IVideo) intent.getParcelableExtra("video");
        this.f31609y = iVideo;
        this.f31598J = iVideo.getExtras();
        if (this.f31598J == null) {
            this.f31598J = "";
        }
        this.f31604P = intent.getBooleanExtra("is_free", false);
        this.f31610z = (Report.VideoTrackingModel) intent.getParcelableExtra(TRACKING_MODEL);
    }

    /* renamed from: a */
    public final void m10677a(Video video) {
        m10665c(video);
        m10657f(video.getTitle());
        this.detailVideoPlayer.release();
        this.f31590B.setUrl(video.getUrl()).setVideoTitle(video.getTitle());
        if (video.m31577a().size() != 0) {
            this.f31590B.setMapHeadData(video.m31577a());
        }
        this.f31590B.build(this.detailVideoPlayer);
        m10643p();
        int i = this.f31608x;
        if (m10651k()) {
            i = this.f31608x + AppConst.VideoPlayConfig.f28930a;
        }
        this.detailVideoPlayer.setSeekOnStart(i * 1000);
        this.detailVideoPlayer.startPlayLogic();
    }

    /* renamed from: a */
    public final void m10670a(List<Banner> list) {
        new ImageLoopViewPagerAdapter(this, list, this.f31607S) { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2.8
            @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
            /* renamed from: a */
            public void mo9085a(ImageView imageView, int i, Banner banner) {
                if (banner.icon.contains("http")) {
                    GlideUtil.m14703a(VideoDetailsActivityV2.this, imageView, banner.icon);
                    return;
                }
                VideoDetailsActivityV2 videoDetailsActivityV2 = VideoDetailsActivityV2.this;
                GlideUtil.m14703a(videoDetailsActivityV2, imageView, AppApi.f28663b + banner.icon);
            }
        }.m14968a(this.f31601M);
        this.f31595G.m31974c(this.f31601M);
    }

    /* renamed from: a */
    public final void m10671a(String str) {
        if (str.equals(TomService.class.getName())) {
            this.f31608x = 30;
        }
    }
}
