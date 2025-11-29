package com.qq.ssw.v2.nidongde.videoplay;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.youth.banner.Banner;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p112ct.SwipeBackActivity;
import tencent.p141dq.VideoRecommendListItemDecoration;
import tencent.p159ec.InMemoryRepo;
import tencent.p173eq.ADBannerAdapter;
import tencent.p180f1.DefaultItemAnimator;
import tencent.p180f1.SimpleItemAnimator;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p200fl.SearchOption;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p275i3.EnumC2355b;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p554r3.IVideo;
import tencent.p562rb.OkHttpUtils;
import tencent.p573rm.VideoListAdapterV2;
import tencent.p585s3.RetrofitManager;
import tencent.p604sm.C5346d;
import tencent.p604sm.C5347e;
import tencent.p604sm.C5348f;
import tencent.p604sm.C5351i;
import tencent.p604sm.C5353k;
import tencent.p604sm.C5354l;
import tencent.p604sm.RunnableC5349g;
import tencent.p604sm.VideoDetailPresenterV2;
import tencent.p604sm.View$OnClickListenerC5350h;
import tencent.p604sm.View$OnClickListenerC5352j;
import tencent.p640tr.CompositeDisposable;
import tencent.p670uq.GSYVideoManager;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p701vq.GSYVideoOptionBuilder;
import tencent.p703vs.C5964j;
import tencent.p762xp.ADRepo;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;

/* renamed from: com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2 */
/* loaded from: classes.dex */
public class VideoDetailsActivityV2 extends SwipeBackActivity implements VideoDetailPresenterV2.AbstractC5345c {

    /* renamed from: Y */
    public static final /* synthetic */ int f2985Y = 0;

    /* renamed from: A */
    public OrientationUtils f2986A;

    /* renamed from: B */
    public boolean f2987B;

    /* renamed from: C */
    public View f2988C;

    /* renamed from: D */
    public VideoListAdapterV2 f2989D;

    /* renamed from: O */
    public RetrofitManager f2990O;

    /* renamed from: R */
    public VideoDetailPresenterV2 f2993R;

    /* renamed from: X */
    public ADBannerAdapter f2999X;

    /* renamed from: p */
    public StandardGSYVideoPlayer f3001p;

    /* renamed from: q */
    public AppBarLayout f3002q;

    /* renamed from: r */
    public CollapsingToolbarLayout f3003r;

    /* renamed from: s */
    public RecyclerView f3004s;

    /* renamed from: t */
    public Toolbar f3005t;

    /* renamed from: u */
    public View f3006u;

    /* renamed from: v */
    public Button f3007v;

    /* renamed from: w */
    public Banner f3008w;

    /* renamed from: x */
    public IVideo f3009x;

    /* renamed from: z */
    public GSYVideoOptionBuilder f3011z;

    /* renamed from: o */
    public final CompositeDisposable f3000o = new CompositeDisposable();

    /* renamed from: y */
    public Report.VideoTrackingModel f3010y = null;

    /* renamed from: P */
    public String f2991P = "";

    /* renamed from: Q */
    public String f2992Q = "";

    /* renamed from: S */
    public SearchOption f2994S = new SearchOption();

    /* renamed from: T */
    public boolean f2995T = false;

    /* renamed from: U */
    public boolean f2996U = false;

    /* renamed from: V */
    public boolean f2997V = false;

    /* renamed from: W */
    public boolean f2998W = false;

    public VideoDetailsActivityV2() {
        InMemoryRepo.m8890a();
    }

    /* renamed from: D */
    public static void m11432D(Context context, IVideo aVar, Boolean bool, Report.VideoTrackingModel videoTrackingModel) {
        try {
            Intent intent = new Intent(context, VideoDetailsActivityV2.class);
            intent.putExtra("video", aVar);
            intent.putExtra("is_free", bool);
            intent.putExtra("video_tracking_model", videoTrackingModel);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: A */
    public final GSYVideoPlayer m11435A() {
        if (this.f3001p.getFullWindowPlayer() != null) {
            return this.f3001p.getFullWindowPlayer();
        }
        return this.f3001p;
    }

    /* renamed from: B */
    public final void m11434B() {
        if (RetrofitManager.f20108a == null) {
            synchronized (RetrofitManager.class) {
                if (RetrofitManager.f20108a == null) {
                    RetrofitManager.f20108a = new RetrofitManager(this);
                }
            }
        }
        RetrofitManager bVar = RetrofitManager.f20108a;
        this.f2990O = bVar;
        this.f2993R = new VideoDetailPresenterV2(bVar, this, this, this.f3009x.mo4439u(), this.f3000o);
    }

    /* renamed from: C */
    public void m11433C(String str) {
        this.f2989D.m8737p(this.f2988C);
        this.f2989D.m8741i().m9960i(true);
        LoadMoreModule i = this.f2989D.m8741i();
        if (i.m9965d()) {
            i.f5112c = EnumC2355b.Fail;
            i.f5119j.notifyItemChanged(i.m9966c());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f2986A;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (!GSYVideoManager.m3005b(this)) {
            this.f45f.m12547a();
        }
    }

    @Override // tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_video_detail_v2);
        Intent intent = getIntent();
        IVideo aVar = (IVideo) intent.getParcelableExtra("video");
        this.f3009x = aVar;
        String q = aVar.mo4440q();
        this.f2992Q = q;
        if (q == null) {
            this.f2992Q = "";
        }
        this.f2996U = intent.getBooleanExtra("is_free", false);
        this.f3010y = (Report.VideoTrackingModel) intent.getParcelableExtra("video_tracking_model");
        this.f3001p = (StandardGSYVideoPlayer) findViewById(R.id.detail_video_player);
        this.f3002q = (AppBarLayout) findViewById(R.id.app_bar);
        this.f3003r = (CollapsingToolbarLayout) findViewById(R.id.toolbar_layout);
        this.f3004s = (RecyclerView) findViewById(R.id.recycle);
        this.f3005t = (Toolbar) findViewById(R.id.toolbar);
        this.f3006u = findViewById(R.id.vip_expired_ui);
        ((TextView) findViewById(R.id.video_open_vip_tips)).setText(AbstractApplicationC3661k.f15443b[4]);
        Button button = (Button) findViewById(R.id.go_to_charge_vip_btn);
        this.f3007v = button;
        button.setText(AbstractApplicationC3661k.f15443b[5]);
        m8057u().mo8006x(this.f3005t);
        this.f3003r.setTitleEnabled(true);
        this.f3003r.setTitle(this.f3009x.getTitle());
        m8056v().mo7966n(true);
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        staggeredGridLayoutManager.assertNotInLayoutOrScroll(null);
        if (staggeredGridLayoutManager.f1080n != 0) {
            staggeredGridLayoutManager.f1080n = 0;
            staggeredGridLayoutManager.requestLayout();
        }
        ((DefaultItemAnimator) this.f3004s.getItemAnimator()).f8726g = false;
        ((SimpleItemAnimator) this.f3004s.getItemAnimator()).f8726g = false;
        this.f3004s.getItemAnimator().f1035f = 0L;
        this.f3004s.addOnScrollListener(new C5348f(this, staggeredGridLayoutManager));
        this.f3004s.setLayoutManager(staggeredGridLayoutManager);
        this.f3004s.addItemDecoration(new VideoRecommendListItemDecoration((int) OkHttpUtils.m3777r(16.0f), (int) OkHttpUtils.m3777r(12.0f), (int) OkHttpUtils.m3777r(8.0f), (int) OkHttpUtils.m3777r(8.0f)));
        this.f3008w = (Banner) getLayoutInflater().inflate(R.layout.item_video_detail_ad, (ViewGroup) this.f3004s, false);
        this.f3004s.postDelayed(new RunnableC5349g(this), 500L);
        this.f3007v.setOnClickListener(new View$OnClickListenerC5350h(this));
        this.f2999X = new ADBannerAdapter(null, this);
        View inflate = getLayoutInflater().inflate(R.layout.empty_view, (ViewGroup) this.f3004s, false);
        this.f2988C = inflate;
        inflate.setOnClickListener(new tencent.p604sm.VideoDetailsActivityV2(this));
        try {
            m11434B();
            ExoMediaSourceInterceptListener fetchVideoSourceInterceptorListener = this.f2993R.f20357g.fetchVideoSourceInterceptorListener();
            if (fetchVideoSourceInterceptorListener != null) {
                ExoSourceManager.setExoMediaSourceInterceptListener(fetchVideoSourceInterceptorListener);
            } else {
                ExoSourceManager.resetExoMediaSourceInterceptListener();
            }
            this.f3001p.getTitleTextView().setVisibility(8);
            this.f3001p.getBackButton().setVisibility(8);
            OrientationUtils orientationUtils = new OrientationUtils(this, this.f3001p);
            this.f2986A = orientationUtils;
            orientationUtils.setEnable(false);
            GSYVideoOptionBuilder videoAllCallBack = new GSYVideoOptionBuilder().setIsTouchWiget(true).setRotateViewAuto(false).setLockLand(false).setShowFullAnimation(false).setNeedLockFull(true).setSeekRatio(10.0f).setCacheWithPlay(true).setAutoFullWithSize(true).setVideoAllCallBack(new C5351i(this));
            this.f3011z = videoAllCallBack;
            videoAllCallBack.build(this.f3001p);
            this.f3001p.getFullscreenButton().setOnClickListener(new View$OnClickListenerC5352j(this));
            this.f3001p.setGSYVideoProgressListener(new C5353k(this));
            VideoListAdapterV2 aVar2 = new VideoListAdapterV2(new C5346d(this));
            this.f2989D = aVar2;
            aVar2.f8754c = true;
            this.f3004s.setAdapter(aVar2);
            VideoListAdapterV2 aVar3 = this.f2989D;
            RecyclerView recyclerView = aVar3.f8764m;
            if (recyclerView != null) {
                View inflate2 = LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.loading_view, (ViewGroup) recyclerView, false);
                C5964j.m2156b(inflate2, "view");
                aVar3.m8737p(inflate2);
            }
            this.f2989D.f8760i = new C5347e(this);
            if (this.f2993R.f20357g.supportLoadMoreRecommendVideos()) {
                LoadMoreModule i = this.f2989D.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.sm.a
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        VideoDetailsActivityV2 videoDetailsActivityV2 = VideoDetailsActivityV2.this;
                        VideoDetailPresenterV2 bVar = videoDetailsActivityV2.f2993R;
                        bVar.f20357g.search(bVar.f20355e, videoDetailsActivityV2.f2994S.f9342a);
                    }
                };
                i.m9960i(true);
                this.f2989D.m8741i().f5115f = true;
            }
            ADRepo aVar4 = ADRepo.f25573a;
            List<ADModel> a = ADRepo.m1216a();
            if (a != null) {
                ArrayList arrayList = new ArrayList(a.size());
                a.forEach(new C5354l(this, arrayList));
                this.f2999X.setDatas(arrayList);
                this.f3008w.addBannerLifecycleObserver(this);
                this.f3008w.setAdapter(this.f2999X);
                VideoListAdapterV2 aVar5 = this.f2989D;
                Banner banner = this.f3008w;
                Objects.requireNonNull(aVar5);
                BaseQuickAdapter.m8736q(aVar5, banner, 0, 0, 6, null);
            }
            m11431z();
        } catch (Exception unused) {
            finish();
            AnimatorSetCompat.m2317s0("访问出错");
        }
    }

    @Override // tencent.p302j.ActivityC2501f, tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onDestroy() {
        this.f3000o.mo21f();
        VideoDetailPresenterV2 bVar = this.f2993R;
        if (bVar != null) {
            bVar.f20351a.mo21f();
            bVar.f20353c = null;
        }
        super.onDestroy();
        m11435A().release();
        OrientationUtils orientationUtils = this.f2986A;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onPause() {
        m11435A().onVideoPause();
        super.onPause();
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onResume() {
        m11435A().onVideoResume();
        super.onResume();
    }

    /* renamed from: z */
    public final void m11431z() {
        this.f2987B = true;
        VideoDetailPresenterV2 bVar = this.f2993R;
        IVideo aVar = this.f3009x;
        Objects.requireNonNull(bVar);
        try {
            bVar.f20357g.loadVideo(aVar);
        } catch (Exception unused) {
            bVar.f20354d.mo3413r(0, "视频获取失败");
        }
    }
}
