package com.one.cucumber.p292ui.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.design.widget.BottomSheetDialog;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.JsonReader;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.danikula.videocache.p155g.C4450b;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.VideoCommentAdapterDouyin;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.Marquee;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoRemainPlayCntBean;
import com.one.cucumber.entity.event.ChangeShortVideoStateEvent;
import com.one.cucumber.entity.event.PayMovSuccessRefreshEvent;
import com.one.cucumber.entity.event.ReleaseShortVideoStateEvent;
import com.one.cucumber.entity.type.CommentChannel;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.loading.LoadingStatusView;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.p284b.C8943b;
import com.one.cucumber.p282e.p284b.C8944c;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p286f.C8964d;
import com.one.cucumber.p292ui.comment.VideoCommentInputDialogDouyinFragment;
import com.one.cucumber.p292ui.video.DoupaAdapter;
import com.one.cucumber.recyclerview.AbstractC9278c;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.recyclerview.ViewPagerLayoutManager;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10709n;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.DouyinLoadingBarView;
import com.one.cucumber.video.AbstractC10819c;
import com.one.cucumber.video.C10833i;
import com.one.cucumber.video.PlayPermissionNotInitException;
import com.one.cucumber.video.ShortVideoPlayer;
import com.one.cucumber.widget.component.NoticeMarqueeBar;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.shuyu.gsyvideoplayer.p322a.C11633a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.youdao.sdk.p449a.C17318i;
import de.greenrobot.event.EventBus;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.video.DouPaFragment */
/* loaded from: classes4.dex */
public class DouPaFragment extends BaseRecyclerViewFragment implements AbstractC10552d, AbstractC10819c {

    /* renamed from: J */
    private static long f34819J = 0;

    /* renamed from: b */
    public static final long f34820b = 1000;

    /* renamed from: d */
    public static final int f34821d = 224;

    /* renamed from: e */
    public static final int f34822e = 222;

    /* renamed from: m */
    private static final String f34823m = "index";

    /* renamed from: r */
    private static String f34824r = "key_lazy";

    /* renamed from: A */
    private TextView f34825A;

    /* renamed from: B */
    private VideoRemainPlayCntBean f34826B;

    /* renamed from: C */
    private ShortVideoBean f34827C;

    /* renamed from: D */
    private boolean f34828D;

    /* renamed from: E */
    private boolean f34829E;

    /* renamed from: F */
    private boolean f34830F;

    /* renamed from: G */
    private NoticeMarqueeBar f34831G;

    /* renamed from: H */
    private boolean f34832H;

    /* renamed from: I */
    private boolean f34833I;

    /* renamed from: K */
    private boolean f34834K;

    /* renamed from: M */
    private boolean f34836M;

    /* renamed from: N */
    private boolean f34837N;

    /* renamed from: O */
    private boolean f34838O;

    /* renamed from: P */
    private boolean f34839P;

    /* renamed from: Q */
    private VideoCommentInputDialogDouyinFragment f34840Q;

    /* renamed from: R */
    private List<CommentListBean> f34841R;

    /* renamed from: S */
    private VideoCommentAdapterDouyin f34842S;

    /* renamed from: T */
    private SmartRefreshLayout f34843T;

    /* renamed from: U */
    private int f34844U;

    /* renamed from: X */
    private TextView f34847X;

    /* renamed from: Y */
    private TextView f34848Y;

    /* renamed from: Z */
    private LinearLayout f34849Z;

    /* renamed from: a */
    ShortVideoPlayer f34850a;

    /* renamed from: aa */
    private boolean f34851aa;

    /* renamed from: ac */
    private int f34853ac;

    /* renamed from: ad */
    private BottomSheetDialog f34854ad;

    /* renamed from: c */
    ViewPagerLayoutManager f34855c;

    /* renamed from: g */
    private int f34857g;

    /* renamed from: h */
    private RecyclerView f34858h;

    /* renamed from: i */
    private SmartRefreshLayout f34859i;

    /* renamed from: k */
    private DoupaAdapter f34861k;

    /* renamed from: l */
    private ClassicsFooter f34862l;

    /* renamed from: p */
    private Gloading.Holder f34865p;

    /* renamed from: s */
    private int f34867s;

    /* renamed from: t */
    private boolean f34868t;

    /* renamed from: u */
    private int f34869u;

    /* renamed from: v */
    private Gloading.Holder f34870v;

    /* renamed from: w */
    private SeekBar f34871w;

    /* renamed from: x */
    private DouyinLoadingBarView f34872x;

    /* renamed from: y */
    private ViewGroup f34873y;

    /* renamed from: z */
    private TextView f34874z;

    /* renamed from: f */
    private String f34856f = "DouPaFragmentZZZZZZZZZZZZ";

    /* renamed from: j */
    private List<ShortVideoBean> f34860j = new ArrayList();

    /* renamed from: n */
    private int f34863n = 1;

    /* renamed from: o */
    private int f34864o = 10;

    /* renamed from: q */
    private boolean f34866q = true;

    /* renamed from: L */
    private boolean f34835L = true;

    /* renamed from: V */
    private int f34845V = 1;

    /* renamed from: W */
    private int f34846W = 1;

    /* renamed from: ab */
    private int f34852ab = 0;

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35494a(int i, int i2) {
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35474a(String str, Object... objArr) {
    }

    @Override // com.one.cucumber.p292ui.video.AbstractC10552d
    /* renamed from: a */
    public boolean mo36858a() {
        return false;
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: b */
    public void mo35469b(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: c */
    public void mo33102c(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: e */
    public void mo33100e(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: f */
    public void mo33099f(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: g */
    public void mo33098g(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: h */
    public void mo33097h(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: i */
    public void mo33096i(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: j */
    public void mo33095j(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: k */
    public void mo33094k(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: l */
    public void mo33093l(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: m */
    public void mo33092m(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: n */
    public void mo33091n(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: o */
    public void mo33090o(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: p */
    public void mo33089p(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: q */
    public void mo33088q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: r */
    public void mo33087r(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: s */
    public void mo33086s(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: t */
    public void mo33085t(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: u */
    public void mo33084u(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: v */
    public void mo33083v(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: w */
    public void mo33082w(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: x */
    public void mo33081x(String str, Object... objArr) {
    }

    /* renamed from: o */
    static /* synthetic */ int m37485o(DouPaFragment douPaFragment) {
        int i = douPaFragment.f34863n;
        douPaFragment.f34863n = i + 1;
        return i;
    }

    /* renamed from: a */
    public static DouPaFragment m37531a(boolean z) {
        DouPaFragment douPaFragment = new DouPaFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(f34824r, z);
        douPaFragment.setArguments(bundle);
        return douPaFragment;
    }

    /* renamed from: a */
    public static void m37544a(Context context, int i) {
        Intent intent = new Intent(context, DouPaFragment.class);
        intent.putExtra("index", i);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f34866q = arguments.getBoolean(f34824r, true);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!this.f34866q) {
            m37490m();
            m37488n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        this.f34865p.showLoading();
        this.f34839P = true;
        m37484p();
        m37528b(this.f34863n, this.f34864o);
    }

    /* renamed from: b */
    public C11633a m37530b() {
        return new C11633a().setCacheWithPlay(false).setIsTouchWiget(true).setRotateViewAuto(false).setRotateWithSystem(false).setLockLand(false).setShowFullAnimation(false).setFullHideStatusBar(false).setNeedLockFull(true);
    }

    /* renamed from: m */
    private void m37490m() {
        this.f34850a = new ShortVideoPlayer(getActivity());
        C10624ag.m36660a("TCTT", "ijkplayer参数配置======================================222222222");
        m37530b().setVideoAllCallBack(this).setStartAfterPrepared(true).setPlayTag("videoplayer1").setPlayPosition(1).setLooping(true).build((StandardGSYVideoPlayer) this.f34850a);
        this.f34850a.setAutoFullWithSize(true);
        this.f34833I = false;
        C10624ag.m36660a("TCTT", "onPrepared1");
        this.f34850a.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.DouPaFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DouPaFragment.this.f34850a.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    C10624ag.m36660a("TCTT", "竖直全屏屏幕1");
                    DouPaFragment.this.f34850a.getCurrentPlayer().getFullscreenButton().callOnClick();
                    return;
                }
                C10624ag.m36660a("TCTT", "竖直全屏屏幕2");
                DouPaFragment douPaFragment = DouPaFragment.this;
                if (douPaFragment != null) {
                    douPaFragment.getActivity().finish();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        m37528b(this.f34863n, this.f34864o);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f34819J > 1000) {
            f34819J = currentTimeMillis;
            this.f34863n = 1;
            ShortVideoPlayer shortVideoPlayer = this.f34850a;
            if (shortVideoPlayer != null) {
                shortVideoPlayer.release();
            }
            m37528b(this.f34863n, this.f34864o);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_doupa_video;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34831G = (NoticeMarqueeBar) findViewById(C8607R.C8610id.notice_marquee_bar);
        this.f34873y = (ViewGroup) findViewById(C8607R.C8610id.rl_time);
        this.f34874z = (TextView) findViewById(C8607R.C8610id.tv_bottom_time_start);
        this.f34825A = (TextView) findViewById(C8607R.C8610id.tv_bottom_time_end);
        this.f34871w = (SeekBar) findViewById(C8607R.C8610id.short_video_progress);
        this.f34862l = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
        this.f34859i = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f34859i.mo33330r(true);
        this.f34859i.mo33358e(0.0f);
        this.f34858h = (RecyclerView) findViewById(C8607R.C8610id.f27769rv);
        this.f34865p = Gloading.inject(this.f34859i, LoadingStatusView.StyleMode.BLACK).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.DouPaFragment.12
            @Override // java.lang.Runnable
            public void run() {
                DouPaFragment.this.f34865p.showLoading();
                DouPaFragment douPaFragment = DouPaFragment.this;
                douPaFragment.m37528b(1, douPaFragment.f34864o);
            }
        });
        this.f34872x = (DouyinLoadingBarView) findViewById(C8607R.C8610id.load_ball);
    }

    /* renamed from: n */
    private void m37488n() {
        this.f34831G.setOnMarqueeBarListener(new NoticeMarqueeBar.AbstractC11023a() { // from class: com.one.cucumber.ui.video.DouPaFragment.15
            @Override // com.one.cucumber.widget.component.NoticeMarqueeBar.AbstractC11023a
            /* renamed from: a */
            public void mo34985a() {
                DouPaFragment.this.f34832H = true;
                DouPaFragment.this.m37514c(false);
            }
        });
        this.f34861k = new DoupaAdapter(getActivity(), this.f34860j, new DoupaAdapter.AbstractC10331a() { // from class: com.one.cucumber.ui.video.DouPaFragment.16
            @Override // com.one.cucumber.p292ui.video.DoupaAdapter.AbstractC10331a
            /* renamed from: a */
            public void mo37398a(ShortVideoBean shortVideoBean, int i) {
                DouPaFragment.this.f34869u = i;
                DouPaFragment.this.m37529b(shortVideoBean.getId());
            }
        });
        this.f34855c = new ViewPagerLayoutManager(getActivity(), 1);
        this.f34858h.setLayoutManager(this.f34855c);
        this.f34858h.setAdapter(this.f34861k);
        this.f34855c.m40583a(new AbstractC9278c() { // from class: com.one.cucumber.ui.video.DouPaFragment.17
            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: a */
            public void mo37316a(int i) {
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: b */
            public void mo37313b(int i) {
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: a */
            public void mo37317a() {
                C10624ag.m36660a(DouPaFragment.this.f34856f, "触发自动播放第index条onInitComplete=");
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: a */
            public void mo37314a(boolean z, int i) {
                String str = DouPaFragment.this.f34856f;
                C10624ag.m36660a(str, "onPageRelease,position=" + i);
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: a */
            public void mo37315a(int i, boolean z) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "mCurrentPlayerPosition=" + DouPaFragment.this.f34867s);
                String str = DouPaFragment.this.f34856f;
                C10624ag.m36660a(str, "onPageSelected,position=" + i + ",mCurrentPlayerPosition=" + DouPaFragment.this.f34867s);
                if (DouPaFragment.this.f34867s != i) {
                    DouPaFragment.this.m37521c();
                    DouPaFragment.this.m37547a(i);
                }
            }
        });
        this.f34861k.setVideoClickListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.DouPaFragment.18
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (DouPaFragment.this.f34850a != null) {
                    if (DouPaFragment.this.f34850a.getCurrentPlayer().isPlaying()) {
                        DouPaFragment.this.f34850a.getCurrentPlayer().onVideoPause();
                        DouPaFragment.this.f34834K = true;
                    } else if (DouPaFragment.this.f34850a.getCurrentPlayer().isPause()) {
                        ((ImageView) DouPaFragment.this.f34850a.getCurrentPlayer().getStartButton()).callOnClick();
                        DouPaFragment.this.f34834K = false;
                    }
                }
            }
        });
    }

    /* renamed from: c */
    public void m37521c() {
        C10624ag.m36660a("PAPATTTTT", "提前加载更多,mCurrentPlayerPosition%10=" + (this.f34867s % 10) + ",pageNo*10-mCurrentPlayerPosition=" + (((this.f34863n - 1) * 10) - this.f34867s) + "");
        int i = this.f34867s;
        if (i % 10 >= 6 && ((this.f34863n - 1) * 10) - i < 10 && !this.f34868t) {
            C10624ag.m36660a("PAPATTTTT", "提前加载更多,position=" + this.f34867s);
            this.f34868t = true;
            m37528b(this.f34863n, this.f34864o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: a */
    public void m37547a(int i) {
        int i2;
        C10624ag.m36660a("PAPATTTTT", "player,position=" + i);
        View childAt = this.f34858h.getChildAt(0);
        if (!(childAt == null || childAt.getTag() == null || this.f34861k.holderMap == null || this.f34861k.holderMap.get(Integer.valueOf(this.f34867s)) == null)) {
            DoupaAdapter.VideoHolder videoHolder = (DoupaAdapter.VideoHolder) this.f34861k.holderMap.get(Integer.valueOf(this.f34867s));
            if (!(videoHolder == null || videoHolder.f34955o == null || videoHolder.f34956p == null)) {
                videoHolder.f34955o.setVisibility(8);
                videoHolder.f34956p.setVisibility(8);
            }
            if (!(videoHolder == null || videoHolder.f34961u == null || videoHolder.f34961u.getVisibility() != 0)) {
                videoHolder.f34961u.setVisibility(8);
            }
            if (!(videoHolder == null || videoHolder.f34933R == null || videoHolder.f34933R.getVisibility() != 0)) {
                videoHolder.f34933R.setVisibility(8);
            }
            if (!(videoHolder == null || videoHolder.f34966z == null || videoHolder.f34966z.getVisibility() != 0)) {
                videoHolder.f34966z.setVisibility(8);
            }
            if (!(videoHolder == null || videoHolder.f34921F == null || videoHolder.f34921F.getVisibility() != 0)) {
                videoHolder.f34921F.setVisibility(8);
            }
            if (!(videoHolder == null || videoHolder.f34927L == null || videoHolder.f34927L.getVisibility() != 0)) {
                videoHolder.f34927L.setVisibility(8);
            }
            int i3 = this.f34867s;
            while (true) {
                i2 = this.f34867s;
                if (i3 >= i2 + 4) {
                    break;
                }
                DoupaAdapter.VideoHolder videoHolder2 = (DoupaAdapter.VideoHolder) this.f34861k.holderMap.get(Integer.valueOf(i3));
                C10624ag.m36660a("PAPATTTTT", "i====" + i3);
                if (!(videoHolder2 == null || videoHolder2.f34944d == null || videoHolder2.f34944d.getVisibility() != 8)) {
                    videoHolder2.f34944d.setVisibility(0);
                    videoHolder2.f34955o.setVisibility(8);
                    videoHolder2.f34956p.setVisibility(8);
                }
                i3++;
            }
            for (int i4 = i2 - 4; i4 < this.f34867s; i4++) {
                DoupaAdapter.VideoHolder videoHolder3 = (DoupaAdapter.VideoHolder) this.f34861k.holderMap.get(Integer.valueOf(i4));
                C10624ag.m36660a("PAPATTTTT", "i-------" + i4);
                if (!(videoHolder3 == null || videoHolder3.f34944d == null || videoHolder3.f34944d.getVisibility() != 8)) {
                    videoHolder3.f34944d.setVisibility(0);
                    videoHolder3.f34955o.setVisibility(8);
                    videoHolder3.f34956p.setVisibility(8);
                }
            }
        }
        this.f34850a.release();
        this.f34850a.setHotVideoFlag(false);
        this.f34850a.setVideoVipFlagState(0);
        this.f34850a.setPayShowMovFlag(false);
        m37543a(this.f34850a);
        this.f34850a.setLooping(true);
        this.f34850a.setPreState(true);
        if (this.f34860j.size() <= 0 || this.f34860j.get(i) == null || TextUtils.isEmpty(this.f34860j.get(i).getVideo())) {
            C10624ag.m36660a("PAPATTT", "没有域名或者没有url");
            return;
        }
        this.f34827C = this.f34860j.get(i);
        this.f34850a.setMovId(this.f34827C.getId());
        this.f34850a.setDonyinStyle(true);
        C10624ag.m36660a("PAPATTTT", "mCurrentPlayerPosition=" + this.f34867s);
        this.f34867s = i;
        this.f34861k.setCurrentPlayerPosition(i);
        this.f34828D = false;
        this.f34829E = false;
        this.f34850a.setVideoVipFlagState(1);
        m37545a(this.f34827C.getId(), this.f34827C.getMovName(), this.f34827C.getVideo(), this.f34867s);
        this.f34850a.setTryStateListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.DouPaFragment.19
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                DouPaFragment.this.f34871w.setVisibility(8);
                if (DouPaFragment.this.f34861k.holderMap == null || DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s)) != null) {
                    DoupaAdapter.VideoHolder videoHolder4 = (DoupaAdapter.VideoHolder) DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s));
                    if (!(videoHolder4 == null || videoHolder4.f34961u == null || videoHolder4.f34944d == null)) {
                        videoHolder4.f34944d.setVisibility(0);
                        m37478a(videoHolder4);
                        DouPaFragment.this.f34828D = true;
                    }
                    if (videoHolder4 != null && videoHolder4.f34945e != null) {
                        videoHolder4.f34945e.setVisibility(0);
                    }
                }
            }

            /* renamed from: a */
            private void m37478a(DoupaAdapter.VideoHolder videoHolder4) {
                if (DouPaFragment.this.f34826B != null) {
                    if (DouPaFragment.this.f34826B.getIsFree() == 1) {
                        videoHolder4.f34962v.setText(DouPaFragment.this.getResources().getString(C8607R.string.vip_end_trial_des_for_free_video_format, DouPaFragment.this.f34826B.getEndTime()));
                        videoHolder4.f34963w.setVisibility(0);
                        videoHolder4.f34965y.setVisibility(8);
                        videoHolder4.f34964x.setVisibility(8);
                    } else {
                        videoHolder4.f34962v.setText(C8607R.string.none_vip_try_end_show_tip);
                        videoHolder4.f34963w.setVisibility(8);
                        videoHolder4.f34965y.setVisibility(0);
                        videoHolder4.f34964x.setVisibility(0);
                    }
                    videoHolder4.f34961u.setVisibility(0);
                }
            }
        });
        this.f34850a.setLoadingListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.DouPaFragment.20
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (DouPaFragment.this.f34872x != null) {
                    if (((Boolean) obj).booleanValue()) {
                        DouPaFragment.this.f34872x.setVisibility(0);
                        DouPaFragment.this.f34872x.m36769a();
                        return;
                    }
                    DouPaFragment.this.f34872x.setVisibility(8);
                    DouPaFragment.this.f34872x.m36766b();
                }
            }
        });
        this.f34871w.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.one.cucumber.ui.video.DouPaFragment.21
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i5, boolean z) {
                int i6;
                if (DouPaFragment.this.f34874z != null && DouPaFragment.this.f34825A != null) {
                    int progress = seekBar.getProgress();
                    C10624ag.m36660a("PAPATTT", "onStopTrackingTouch,process=" + progress);
                    if (progress >= 96) {
                        i6 = 0;
                    } else {
                        i6 = (progress * DouPaFragment.this.f34850a.getDuration()) / 100;
                        if (i6 < 10) {
                            return;
                        }
                    }
                    DouPaFragment.this.f34874z.setText(CommonUtil.stringForTime(i6));
                    TextView textView = DouPaFragment.this.f34825A;
                    textView.setText(CommonUtil.stringForTime(DouPaFragment.this.f34850a.getDuration()) + "");
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                C10624ag.m36660a("PAPATTT", "onStartTrackingTouch=");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                int i5;
                if (DouPaFragment.this.f34850a != null && DouPaFragment.this.f34850a.getGSYVideoManager() != null && DouPaFragment.this.f34850a.isHadPlay()) {
                    try {
                        int progress = seekBar.getProgress();
                        C10624ag.m36660a("PAPATTT", "onStopTrackingTouch,process=" + progress);
                        if (progress >= 96) {
                            i5 = 0;
                        } else {
                            i5 = (progress * DouPaFragment.this.f34850a.getDuration()) / 100;
                            if (i5 < 10) {
                                DouPaFragment.this.f34850a.getCurrentPlayer().seekTo(10L);
                                DouPaFragment.this.f34850a.getCurrentPlayer().onVideoResume(true);
                                return;
                            }
                        }
                        DouPaFragment.this.f34850a.getCurrentPlayer().seekTo(i5);
                        DouPaFragment.this.f34850a.getCurrentPlayer().onVideoResume(true);
                    } catch (Exception e) {
                        Debuger.printfWarning(e.toString());
                    }
                }
            }
        });
        this.f34871w.setOnTouchListener(new View.OnTouchListener() { // from class: com.one.cucumber.ui.video.DouPaFragment.2
            /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
                if (r4 != 3) goto L25;
             */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean onTouch(android.view.View r4, android.view.MotionEvent r5) {
                /*
                    r3 = this;
                    int r4 = r5.getAction()
                    r5 = 0
                    if (r4 == 0) goto L97
                    r0 = 1
                    if (r4 == r0) goto L87
                    r0 = 2
                    if (r4 == r0) goto L12
                    r0 = 3
                    if (r4 == r0) goto L87
                    goto La0
                L12:
                    com.one.cucumber.ui.video.DouPaFragment r4 = com.one.cucumber.p292ui.video.DouPaFragment.this
                    android.view.ViewGroup r4 = com.one.cucumber.p292ui.video.DouPaFragment.m37493k(r4)
                    r4.setVisibility(r5)
                    com.one.cucumber.ui.video.DouPaFragment r4 = com.one.cucumber.p292ui.video.DouPaFragment.this
                    android.widget.SeekBar r4 = com.one.cucumber.p292ui.video.DouPaFragment.m37507e(r4)
                    int r4 = r4.getProgress()
                    r0 = 90
                    if (r4 >= r0) goto L3e
                    com.one.cucumber.ui.video.DouPaFragment r4 = com.one.cucumber.p292ui.video.DouPaFragment.this
                    com.one.cucumber.video.ShortVideoPlayer r4 = r4.f34850a
                    android.widget.SeekBar r4 = r4.getCurrentProgressBar()
                    com.one.cucumber.ui.video.DouPaFragment r0 = com.one.cucumber.p292ui.video.DouPaFragment.this
                    android.widget.SeekBar r0 = com.one.cucumber.p292ui.video.DouPaFragment.m37507e(r0)
                    int r0 = r0.getProgress()
                    r4.setProgress(r0)
                L3e:
                    com.one.cucumber.ui.video.DouPaFragment r4 = com.one.cucumber.p292ui.video.DouPaFragment.this
                    com.one.cucumber.ui.video.DoupaAdapter r4 = com.one.cucumber.p292ui.video.DouPaFragment.m37504f(r4)
                    java.util.Map<java.lang.Integer, android.support.v7.widget.RecyclerView$ViewHolder> r4 = r4.holderMap
                    if (r4 == 0) goto L61
                    com.one.cucumber.ui.video.DouPaFragment r4 = com.one.cucumber.p292ui.video.DouPaFragment.this
                    com.one.cucumber.ui.video.DoupaAdapter r4 = com.one.cucumber.p292ui.video.DouPaFragment.m37504f(r4)
                    java.util.Map<java.lang.Integer, android.support.v7.widget.RecyclerView$ViewHolder> r4 = r4.holderMap
                    com.one.cucumber.ui.video.DouPaFragment r0 = com.one.cucumber.p292ui.video.DouPaFragment.this
                    int r0 = com.one.cucumber.p292ui.video.DouPaFragment.m37512d(r0)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    java.lang.Object r4 = r4.get(r0)
                    if (r4 != 0) goto L61
                    return r5
                L61:
                    com.one.cucumber.ui.video.DouPaFragment r4 = com.one.cucumber.p292ui.video.DouPaFragment.this
                    com.one.cucumber.ui.video.DoupaAdapter r4 = com.one.cucumber.p292ui.video.DouPaFragment.m37504f(r4)
                    java.util.Map<java.lang.Integer, android.support.v7.widget.RecyclerView$ViewHolder> r4 = r4.holderMap
                    com.one.cucumber.ui.video.DouPaFragment r0 = com.one.cucumber.p292ui.video.DouPaFragment.this
                    int r0 = com.one.cucumber.p292ui.video.DouPaFragment.m37512d(r0)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    java.lang.Object r4 = r4.get(r0)
                    com.one.cucumber.ui.video.DoupaAdapter$VideoHolder r4 = (com.one.cucumber.p292ui.video.DoupaAdapter.VideoHolder) r4
                    if (r4 == 0) goto La0
                    com.one.cucumber.ui.video.TikTokGestureView r0 = r4.f34945e
                    if (r0 == 0) goto La0
                    com.one.cucumber.ui.video.TikTokGestureView r4 = r4.f34945e
                    r0 = 8
                    r4.setVisibility(r0)
                    goto La0
                L87:
                    android.os.Handler r4 = new android.os.Handler
                    r4.<init>()
                    com.one.cucumber.ui.video.DouPaFragment$2$1 r0 = new com.one.cucumber.ui.video.DouPaFragment$2$1
                    r0.<init>()
                    r1 = 300(0x12c, double:1.48E-321)
                    r4.postDelayed(r0, r1)
                    goto La0
                L97:
                    com.one.cucumber.ui.video.DouPaFragment r4 = com.one.cucumber.p292ui.video.DouPaFragment.this
                    android.view.ViewGroup r4 = com.one.cucumber.p292ui.video.DouPaFragment.m37493k(r4)
                    r4.setVisibility(r5)
                La0:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p292ui.video.DouPaFragment.View$OnTouchListenerC103112.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        this.f34850a.setPayMovTryStateListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.DouPaFragment.3
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                DouPaFragment.this.f34871w.setVisibility(8);
                if (DouPaFragment.this.f34861k.holderMap == null || DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s)) != null) {
                    DoupaAdapter.VideoHolder videoHolder4 = (DoupaAdapter.VideoHolder) DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s));
                    if (!(videoHolder4 == null || videoHolder4.f34966z == null)) {
                        videoHolder4.f34966z.setVisibility(0);
                        DouPaFragment.this.f34828D = true;
                    }
                    if (!(videoHolder4 == null || videoHolder4.f34945e == null)) {
                        videoHolder4.f34945e.setVisibility(0);
                    }
                    if (!(videoHolder4 == null || videoHolder4.f34944d == null)) {
                        videoHolder4.f34944d.setVisibility(0);
                    }
                    DouPaFragment.this.m37494k();
                }
            }
        });
        this.f34850a.setHotVideoListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.DouPaFragment.4
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                DouPaFragment.this.f34871w.setVisibility(8);
                if (DouPaFragment.this.f34861k.holderMap == null || DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s)) != null) {
                    DoupaAdapter.VideoHolder videoHolder4 = (DoupaAdapter.VideoHolder) DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s));
                    if (!(videoHolder4 == null || videoHolder4.f34927L == null)) {
                        videoHolder4.f34927L.setVisibility(0);
                        DouPaFragment.this.f34829E = true;
                    }
                    if (!(videoHolder4 == null || videoHolder4.f34945e == null)) {
                        videoHolder4.f34945e.setVisibility(0);
                    }
                    if (videoHolder4 != null && videoHolder4.f34944d != null) {
                        videoHolder4.f34944d.setVisibility(0);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public static void m37543a(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(view);
            }
        }
    }

    /* renamed from: b */
    public void m37528b(int i, int i2) {
        C8940b.m41306a(C8915i.f29261cX, ShortVideoBean.class).m41253a(new RequestCallback<ShortVideoBean>() { // from class: com.one.cucumber.ui.video.DouPaFragment.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ShortVideoBean> baseModel2, boolean z) {
                if (DouPaFragment.this.f34863n == 1 && baseModel2.dataList.size() <= 0) {
                    DouPaFragment.this.f34865p.showEmpty(C8607R.C8609drawable.no_get, C8607R.string.txt_empty_mov, C8607R.string.txt_restart_player);
                }
                if (baseModel2.dataList.size() > 0) {
                    if (DouPaFragment.this.f34863n == 1) {
                        DouPaFragment.this.f34860j.clear();
                    }
                    DouPaFragment.this.f34860j.addAll(baseModel2.dataList);
                    DouPaFragment.this.f34861k.notifyDataSetChanged();
                    if (DouPaFragment.this.f34863n == 1) {
                        DouPaFragment.this.f34867s = 0;
                        DouPaFragment.this.f34858h.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.DouPaFragment.5.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DouPaFragment.this.f34865p.showLoadSuccess();
                                DouPaFragment.this.m37547a(DouPaFragment.this.f34867s);
                            }
                        }, 1000L);
                    }
                    DouPaFragment.m37485o(DouPaFragment.this);
                    DouPaFragment.this.f34868t = false;
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (DouPaFragment.this.f34863n != 1) {
                    return;
                }
                if (!C4450b.m55742c(DouPaFragment.this.mContext)) {
                    DouPaFragment.this.f34865p.showNetError();
                } else {
                    DouPaFragment.this.f34865p.showEmpty(C8607R.C8609drawable.no_get, C8607R.string.txt_empty_mov, C8607R.string.txt_restart_player);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                if (DouPaFragment.this.f34863n <= 2) {
                    DouPaFragment.this.f34858h.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.DouPaFragment.5.2
                        @Override // java.lang.Runnable
                        public void run() {
                            DouPaFragment.this.f34859i.mo33366c();
                            DouPaFragment.this.f34859i.mo33363d();
                        }
                    }, C6676a.f21793f);
                    return;
                }
                DouPaFragment.this.f34859i.mo33366c();
                DouPaFragment.this.f34859i.mo33363d();
            }
        });
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        ShortVideoPlayer shortVideoPlayer = this.f34850a;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.getCurrentPlayer().onVideoPause();
            this.f34850a.setVideoAllCallBack(null);
            this.f34850a.getCurrentPlayer().onVideoPause();
            this.f34850a.getGSYVideoManager().releaseMediaPlayer();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
        View childAt = this.f34858h.getChildAt(0);
        if (childAt != null && childAt.getTag() != null && this.f34860j.size() > 0) {
            m37543a(this.f34850a);
            ((DoupaAdapter.VideoHolder) childAt.getTag()).f34942b.addView(this.f34850a, 0);
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.DouPaFragment.6
                @Override // java.lang.Runnable
                public void run() {
                    DoupaAdapter.VideoHolder videoHolder;
                    if ((DouPaFragment.this.f34861k.holderMap == null || DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s)) != null) && (videoHolder = (DoupaAdapter.VideoHolder) DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s))) != null && videoHolder.f34944d != null) {
                        videoHolder.f34944d.setVisibility(8);
                    }
                }
            }, 500L);
            C10624ag.m36660a("PAPATTTTTT", "mVideoPlayer.getDuration()=" + this.f34850a.getDuration());
            if (this.f34850a.getDuration() / 1000 > 60) {
                this.f34871w.setVisibility(0);
                this.f34850a.getCurrentProgressBar().setVisibility(0);
                return;
            }
            this.f34871w.setVisibility(8);
            this.f34850a.getCurrentProgressBar().setVisibility(8);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        m37508e();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        C10624ag.m36660a("PAPATTTT", "触发onResume: ？？？？？");
        m37513d();
    }

    /* renamed from: d */
    public void m37513d() {
        C10624ag.m36660a("DDDDDDDDDDDDD", "onResume,mIsReleaseVideo=" + this.f34838O + ",mCurrentViewPagePosition=" + this.f34837N + ",mIsInvisibleFragment=" + this.f34839P);
        if (this.f34837N && this.f34839P) {
            if (this.f34838O) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "resumeGsyPlayer触发");
                m37498i();
                return;
            }
            C10624ag.m36660a("DDDDDDDDDDDDD", "resumePlayer触发");
            m37505f();
        }
    }

    /* renamed from: e */
    public void m37508e() {
        ShortVideoPlayer shortVideoPlayer;
        if (!this.f34838O && (shortVideoPlayer = this.f34850a) != null && shortVideoPlayer.getCurrentPlayer() != null) {
            C10624ag.m36660a("DDDDDDDDDDDDD", "pausePlayer,mVideoPlayer.getCurrentPlayer().isPlaying()=" + this.f34850a.getCurrentPlayer().isPlaying());
            ShortVideoPlayer shortVideoPlayer2 = this.f34850a;
            if (shortVideoPlayer2 != null && shortVideoPlayer2.getCurrentPlayer().isPlaying()) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "pausePlayer,常规暂停触发");
                this.f34850a.getCurrentPlayer().onVideoPause();
                this.f34834K = true;
            } else if (this.f34850a.getCurrentPlayer().getCurrentState() == 0 || this.f34850a.getCurrentPlayer().getCurrentState() == 1) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "onPause()Ad1,播放器没有缓存好就触发退到后台onPause");
                this.f34836M = true;
                this.f34850a.getCurrentPlayer().setStartAfterPrepared(false);
            } else if (this.f34850a.getCurrentState() == 3) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "onPause()Ad2,跳转进度条后还在缓冲就按home或者跳转登录页面的缓冲成功后不播放的处理");
                this.f34836M = true;
                this.f34850a.getCurrentPlayer().onVideoPause();
            }
        }
    }

    /* renamed from: b */
    public void m37522b(boolean z) {
        this.f34837N = z;
        C10624ag.m36660a("DDDDDDDDDDDDD", "最终改变mCurrentViewPagePosition=" + this.f34837N);
    }

    /* renamed from: f */
    public void m37505f() {
        DoupaAdapter.VideoHolder videoHolder;
        DoupaAdapter.VideoHolder videoHolder2;
        if (this.f34850a != null) {
            if (this.f34836M && this.f34839P && this.f34837N && !this.f34828D) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "播放器没有缓存好就触发退到后台onResume");
                this.f34835L = true;
                this.f34836M = false;
                this.f34850a.getCurrentPlayer().setStartAfterPrepared(this.f34835L);
                this.f34850a.m35970b();
            }
            if (this.f34834K && this.f34837N && !this.f34828D) {
                C10624ag.m36660a("PAPATV", "resumePlayer");
                ((ImageView) this.f34850a.getCurrentPlayer().getStartButton()).callOnClick();
                this.f34834K = false;
            }
            C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理0");
            if (this.f34829E) {
                int size = this.f34860j.size();
                int i = this.f34867s;
                if (size > i && !(C8944c.m41282b(this.f34860j.get(i).getId()) == null && C8943b.m41290b(this.f34860j.get(this.f34867s).getId()) == null)) {
                    C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理");
                    ShortVideoPlayer shortVideoPlayer = this.f34850a;
                    if (!(shortVideoPlayer == null || shortVideoPlayer.getCurrentPlayer() == null || !this.f34850a.getCurrentPlayer().isPause())) {
                        if (!(this.f34861k.holderMap == null || this.f34861k.holderMap.get(Integer.valueOf(this.f34867s)) == null || (videoHolder2 = (DoupaAdapter.VideoHolder) this.f34861k.holderMap.get(Integer.valueOf(this.f34867s))) == null || videoHolder2.f34927L == null || videoHolder2.f34927L.getVisibility() != 0)) {
                            C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理1");
                            videoHolder2.f34927L.setVisibility(8);
                            this.f34829E = false;
                            if (!(videoHolder2 == null || videoHolder2.f34944d == null)) {
                                videoHolder2.f34944d.setVisibility(8);
                            }
                            this.f34850a.onVideoResume();
                        }
                        C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理2");
                    }
                }
            }
            if ((this.f34861k.holderMap == null || this.f34861k.holderMap.get(Integer.valueOf(this.f34867s)) != null) && (videoHolder = (DoupaAdapter.VideoHolder) this.f34861k.holderMap.get(Integer.valueOf(this.f34867s))) != null && videoHolder.f34966z != null && videoHolder.f34966z.getVisibility() == 0) {
                m37494k();
            }
        }
    }

    /* renamed from: g */
    public void m37502g() {
        this.f34838O = true;
    }

    /* renamed from: h */
    public void m37500h() {
        C10624ag.m36660a("PAPATV", "releaseGsyPlayer");
        this.f34838O = true;
        this.f34850a.getCurrentPlayer().onVideoPause();
        this.f34850a.release();
        m37543a(this.f34850a);
        DoupaAdapter.VideoHolder videoHolder = (DoupaAdapter.VideoHolder) this.f34861k.holderMap.get(Integer.valueOf(this.f34867s));
        if (videoHolder != null && videoHolder.f34944d != null && videoHolder.f34944d.getVisibility() == 8) {
            videoHolder.f34944d.setVisibility(0);
        }
    }

    /* renamed from: i */
    public void m37498i() {
        C10624ag.m36660a("DDDDDDDDDDDDD", "恢复pa播放V11111");
        this.f34858h.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.DouPaFragment.7
            @Override // java.lang.Runnable
            public void run() {
                DouPaFragment douPaFragment = DouPaFragment.this;
                douPaFragment.m37547a(douPaFragment.f34867s);
            }
        }, 300L);
        this.f34838O = false;
    }

    public void onEventMainThread(ChangeShortVideoStateEvent changeShortVideoStateEvent) {
        int i = changeShortVideoStateEvent.mState;
        m37492l();
        if (i == 1) {
            ShortVideoPlayer shortVideoPlayer = this.f34850a;
            if (shortVideoPlayer != null) {
                shortVideoPlayer.setPreState(true);
            }
            this.f34839P = true;
            C10624ag.m36660a("PAPATV", "onEventMainThread1111,mIsInvisibleFragment=" + this.f34839P);
            m37513d();
        } else if (i == 2) {
            ShortVideoPlayer shortVideoPlayer2 = this.f34850a;
            if (shortVideoPlayer2 != null) {
                shortVideoPlayer2.setPreState(false);
            }
            this.f34839P = false;
            C10624ag.m36660a("PAPATV", "onEventMainThread22222,mIsInvisibleFragment=" + this.f34839P);
            m37508e();
        }
    }

    public void onEventMainThread(ReleaseShortVideoStateEvent releaseShortVideoStateEvent) {
        C10624ag.m36660a("DDDDDDDDDDDDD", "触发释放,ReleaseShortVideoStateEvent");
        m37500h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m37529b(final int i) {
        BottomSheetDialog bottomSheetDialog;
        if (i != this.f34853ac || (bottomSheetDialog = this.f34854ad) == null || bottomSheetDialog.isShowing()) {
            this.f34851aa = false;
            this.f34853ac = i;
            final View inflate = LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.pop_layout_coment, (ViewGroup) null);
            inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, (((WindowManager) getActivity().getSystemService("window")).getDefaultDisplay().getHeight() / 3) * 2));
            this.f34843T = (SmartRefreshLayout) inflate.findViewById(C8607R.C8610id.refreshLayout);
            this.f34843T.mo33364c(false);
            this.f34843T.mo33331q(false);
            this.f34854ad = new BottomSheetDialog(this.mContext, C8607R.style.BottomSheetDialog);
            this.f34854ad.setContentView(inflate);
            this.f34854ad.setCanceledOnTouchOutside(true);
            this.f34854ad.getWindow().setDimAmount(0.0f);
            this.f34854ad.getWindow().addFlags(134217728);
            this.f34854ad.show();
            this.f34841R = new ArrayList();
            final RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C8607R.C8610id.recyclerview_comment_index);
            recyclerView.setNestedScrollingEnabled(true);
            this.f34847X = (TextView) inflate.findViewById(C8607R.C8610id.tv_title);
            this.f34849Z = (LinearLayout) inflate.findViewById(C8607R.C8610id.ll_input);
            this.f34848Y = (TextView) inflate.findViewById(C8607R.C8610id.tv_input);
            ((ImageView) inflate.findViewById(C8607R.C8610id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.-$$Lambda$DouPaFragment$wUBLVe3XocMcv9UWJwwJGzOqMTc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DouPaFragment.this.m37527b(view);
                }
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
            this.f34870v = Gloading.getDefault().wrap(this.f34843T).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.DouPaFragment.8
                @Override // java.lang.Runnable
                public void run() {
                    DouPaFragment.this.m37519c(i, -1);
                }
            });
            this.f34870v.showLoading();
            inflate.post(new Runnable() { // from class: com.one.cucumber.ui.video.-$$Lambda$DouPaFragment$1-adUAigN7g-e6dg0E3RlwXMTY8
                @Override // java.lang.Runnable
                public final void run() {
                    DouPaFragment.this.m37542a(inflate, recyclerView, i);
                }
            });
            this.f34849Z.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.DouPaFragment.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C10537c.m36867b(DouPaFragment.this.mContext)) {
                        if (DouPaFragment.this.f34840Q == null) {
                            DouPaFragment.this.f34840Q = VideoCommentInputDialogDouyinFragment.m40046a(i, "", true, 0, 0);
                            DouPaFragment.this.f34840Q.setTargetFragment(DouPaFragment.this, 224);
                        }
                        DouPaFragment.this.f34840Q.m40038a(true);
                        if (DouPaFragment.this.getFragmentManager() != null) {
                            DouPaFragment.this.f34840Q.show(DouPaFragment.this.getFragmentManager(), DouPaFragment.this.f34856f);
                        }
                    }
                }
            });
            return;
        }
        this.f34854ad.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m37527b(View view) {
        this.f34854ad.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m37542a(View view, RecyclerView recyclerView, final int i) {
        this.f34842S = new VideoCommentAdapterDouyin(this.mContext, C8607R.C8611layout.item_video_comment_index, getChildFragmentManager(), (int) (C10714r.m36115a() - view.getHeight()), recyclerView, C10633an.m36595a().m36558l(), null, null, null);
        recyclerView.setAdapter(this.f34842S);
        m37519c(i, -1);
        this.f34843T.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.video.-$$Lambda$DouPaFragment$vxZn_ltIwhlrgkyfXAtDwuuqZ7Q
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                DouPaFragment.this.m37546a(i, jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m37546a(int i, AbstractC11536j jVar) {
        if (this.f34842S.getData().size() > 0) {
            this.f34851aa = true;
            m37519c(i, this.f34842S.getData().get(this.f34842S.getItemCount() - 1).getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37519c(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29134aC, 3);
        cucumberParams.addParameter("movId", Integer.valueOf(i));
        cucumberParams.addParameter("maxId", Integer.valueOf(i2));
        cucumberParams.addParameter("channel", 3);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 222, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.DouPaFragment.10
        }.getType()));
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        DoupaAdapter.VideoHolder videoHolder;
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 222) {
            ArrayList arrayList = (ArrayList) baseModel.obj;
            if (arrayList != null && arrayList.size() != 0) {
                if (!this.f34851aa) {
                    m37523b(baseModel.result);
                    this.f34843T.mo33368b(true);
                }
                this.f34841R.addAll(arrayList);
                this.f34842S.addData((Collection) arrayList);
                this.f34870v.showLoadSuccess();
            } else if (this.f34851aa) {
                this.f34843T.mo33363d();
            } else {
                this.f34870v.showEmpty(C8607R.C8609drawable.icon_comment_empty, C8607R.string.comment_empty);
                this.f34843T.mo33368b(false);
            }
        } else if (i == 224) {
            String str = baseModel.data;
            if (str != null) {
                this.f34870v.showLoadSuccess();
                m37534a(str);
            }
            ShortVideoBean shortVideoBean = this.f34860j.get(this.f34869u);
            shortVideoBean.setCommentCnt(shortVideoBean.getCommentCnt() + 1);
            if ((this.f34861k.holderMap == null || this.f34861k.holderMap.get(Integer.valueOf(this.f34867s)) != null) && (videoHolder = (DoupaAdapter.VideoHolder) this.f34861k.holderMap.get(Integer.valueOf(this.f34867s))) != null && videoHolder.f34959s != null) {
                TextView textView = videoHolder.f34952l;
                textView.setText(C10724x.m35986e(shortVideoBean.getCommentCnt()) + "");
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        C10650ay.m36467a(((BaseModel) message.obj).msg);
        if (message.what == 222) {
            this.f34870v.showNetError();
        }
        return super.handleResponseError(message);
    }

    /* renamed from: a */
    private void m37534a(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m37520c(Integer.valueOf(jsonReader.nextString()).intValue());
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m37523b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("dataExt");
            this.f34844U = jSONObject.getInt("cnt");
            this.f34845V = jSONObject.getInt("switch_discuz_show");
            this.f34846W = jSONObject.getInt("switch_discuz_talk");
            TextView textView = this.f34847X;
            textView.setText(C10724x.m35986e(this.f34844U) + this.mContext.getString(C8607R.string.comment));
            m37486o();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: o */
    private void m37486o() {
        if (this.f34845V == 0) {
            this.f34849Z.setVisibility(8);
        } else {
            this.f34849Z.setVisibility(0);
            if (this.f34846W == 0) {
                this.f34849Z.setVisibility(8);
            } else {
                this.f34849Z.setVisibility(0);
            }
        }
        this.f34842S.m41670a(this.f34846W);
    }

    /* renamed from: c */
    private void m37520c(int i) {
        C10650ay.m36468a(this.mContext, this.mContext.getString(C8607R.string.comment_input_sucess_message), 1);
        this.f34844U++;
        this.f34847X.setText(C10724x.m35986e(this.f34844U) + this.mContext.getString(C8607R.string.comment));
        CommentListBean commentListBean = this.f34842S.getData().get(0);
        commentListBean.setStrTime(this.mContext.getString(C8607R.string.comment_content_message_state_two));
        commentListBean.setId(i);
        this.f34842S.getData().set(0, commentListBean);
        this.f34842S.refreshNotifyItemChanged(0);
    }

    /* renamed from: c */
    private void m37515c(String str) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null && l.getIsExpired() == 1) {
            this.f34842S.addData(this.f34852ab, (int) m37533a(str, l));
        }
        m37509d(str);
    }

    /* renamed from: d */
    private void m37509d(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29137aF);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", this.f34853ac);
            jSONObject.put("msg", str);
            jSONObject.put("channel", CommentChannel.SHORT_VIDEO.getType());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 224, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.DouPaFragment.11
        }.getType()));
    }

    /* renamed from: a */
    private CommentListBean m37533a(String str, UserInfoBean userInfoBean) {
        String str2;
        CommentListBean commentListBean = new CommentListBean();
        String str3 = "";
        if (!TextUtils.isEmpty(userInfoBean.getAliasName())) {
            if (userInfoBean.getAliasName().length() > 5) {
                str3 = userInfoBean.getAliasName().substring(5);
            }
            if (userInfoBean.getAliasName().length() == 1) {
                str2 = userInfoBean.getAliasName().substring(0, 1);
            } else {
                str2 = userInfoBean.getAliasName().substring(0, 2) + "***" + str3;
            }
            str3 = str2;
        } else if (!TextUtils.isEmpty(userInfoBean.getPhone())) {
            str3 = userInfoBean.getPhone().substring(0, 3) + "****";
            if (userInfoBean.getPhone().length() > 7) {
                str3 = str3 + userInfoBean.getPhone().substring(7);
            }
        } else if (!TextUtils.isEmpty(userInfoBean.getName())) {
            if (userInfoBean.getName().length() > 3) {
                str3 = userInfoBean.getName().substring(0, 3) + "***";
            } else {
                str3 = userInfoBean.getName();
            }
        }
        commentListBean.setNickName(str3);
        commentListBean.setSex(userInfoBean.getGender());
        commentListBean.setMsg(str);
        commentListBean.setStrUpCnt("0");
        commentListBean.setUpCnt(0);
        commentListBean.setStrTime(getString(C8607R.string.comment_content_message_state_one));
        commentListBean.setSecondId(0);
        commentListBean.setIcon(userInfoBean.getIcon());
        commentListBean.setIsExpired(userInfoBean.getIsExpired());
        commentListBean.setVipLogo(userInfoBean.getVipLogo());
        ShortVideoBean shortVideoBean = this.f34827C;
        if (shortVideoBean != null && !TextUtils.isEmpty(shortVideoBean.getInviteCode())) {
            commentListBean.setHasAuthor(this.f34827C.getInviteCode().equals(userInfoBean.getMyInviteCode()));
        }
        return commentListBean;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 224 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            m37515c(extras.getString("comment_text"));
        }
    }

    /* renamed from: j */
    public String m37496j() {
        C10624ag.m36660a("PAPATTT", "etCurrentInviteCode(),mCurrentPlayerPosition=" + this.f34867s);
        if (this.f34860j.size() <= 0 || this.f34860j.get(this.f34867s) == null || TextUtils.isEmpty(this.f34860j.get(this.f34867s).getInviteCode())) {
            return "";
        }
        C10624ag.m36660a("PAPATTT", "etCurrentInviteCode(),mVideoList.get(mCurrentPlayerPosition)=" + this.f34860j.get(this.f34867s).getInviteCode());
        return this.f34860j.get(this.f34867s).getInviteCode();
    }

    /* renamed from: a */
    private void m37545a(final int i, final String str, final String str2, final int i2) {
        C8940b.m41306a(C8915i.f29105A, VideoRemainPlayCntBean.class).m41250a("movId", Integer.valueOf(i)).m41250a("version", C17318i.f55063l).m41253a(new RequestCallback<VideoRemainPlayCntBean>() { // from class: com.one.cucumber.ui.video.DouPaFragment.13
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<VideoRemainPlayCntBean> baseModel2, boolean z) {
                C10624ag.m36660a("TPLTTT", "mov/browse2,success");
                if (baseModel2.dataList.size() > 0) {
                    DouPaFragment.this.f34826B = baseModel2.dataList.get(0);
                    DouPaFragment.this.f34826B.setMovId(i);
                    DouPaFragment.this.f34826B.setMovName(str);
                    DouPaFragment.this.f34826B.setPlayUrl(str2);
                    UserInfoBean l = C10633an.m36595a().m36558l();
                    if (DouPaFragment.this.f34826B != null && DouPaFragment.this.f34860j.size() > 0 && DouPaFragment.this.f34860j.get(i2) != null) {
                        try {
                            DouPaFragment.this.f34850a.setPlayUrl(DouPaFragment.this.f34826B.getAddress());
                            C10833i.m35643a().m35642a(DouPaFragment.this.f34850a, DouPaFragment.this.f34826B, l);
                        } catch (PlayPermissionNotInitException e) {
                            e.printStackTrace();
                        }
                        if (DouPaFragment.this.f34826B.getRemainPlayCnt() == 0) {
                            C8961a.m41243a().m41238c(C8964d.f29585c);
                        }
                        C10624ag.m36660a("TPLTTT", "videoDetail.getAttenStatus()=" + DouPaFragment.this.f34826B.getAttenStatus());
                        ((ShortVideoBean) DouPaFragment.this.f34860j.get(i2)).setAttentionStatus(DouPaFragment.this.f34826B.getAttenStatus());
                        DouPaFragment.this.f34861k.setPayMovInfo(DouPaFragment.this.f34826B);
                        if (DouPaFragment.this.f34861k.holderMap == null || DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s)) != null) {
                            DoupaAdapter.VideoHolder videoHolder = (DoupaAdapter.VideoHolder) DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s));
                            if (!(videoHolder == null || videoHolder.f34959s == null)) {
                                if (DouPaFragment.this.f34826B.getAttenStatus() >= 1) {
                                    videoHolder.f34959s.setImageResource(C8607R.C8609drawable.folloing_success);
                                    videoHolder.f34959s.setEnabled(false);
                                } else {
                                    videoHolder.f34959s.setImageResource(C8607R.C8609drawable.follow_video);
                                }
                                C10624ag.m36660a("TPLTTT", "videoDetail.getAttenStatus()=" + DouPaFragment.this.f34826B.getAttenStatus() + ",刷新states");
                            }
                            if (!(videoHolder == null || videoHolder.f34951k == null)) {
                                videoHolder.f34951k.m35134a(DouPaFragment.this.f34826B);
                                videoHolder.f34951k.setVisibility(0);
                            }
                            DouPaFragment.this.f34861k.checkShowTopZoneAD(videoHolder);
                        }
                    }
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<VideoRemainPlayCntBean> baseModel2, Throwable th) {
                DoupaAdapter.VideoHolder videoHolder;
                super.onFail(baseModel2, th);
                DouPaFragment.this.f34850a.f36449L = 0L;
                DouPaFragment.this.f34830F = true;
                if ((DouPaFragment.this.f34861k.holderMap == null || DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s)) != null) && (videoHolder = (DoupaAdapter.VideoHolder) DouPaFragment.this.f34861k.holderMap.get(Integer.valueOf(DouPaFragment.this.f34867s))) != null && videoHolder.f34933R != null) {
                    videoHolder.f34933R.setVisibility(0);
                    DouPaFragment.this.f34850a.onVideoPause();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    public void onEventMainThread(PayMovSuccessRefreshEvent payMovSuccessRefreshEvent) {
        if (payMovSuccessRefreshEvent.mState == 2) {
            C10624ag.m36660a("PAPATTTTT", "付费成功后的重新播放影片事件，mCurrentPlayerPosition=" + this.f34867s);
            m37547a(this.f34867s);
        }
    }

    /* renamed from: k */
    public void m37494k() {
        DoupaAdapter.VideoHolder videoHolder;
        if ((this.f34861k.holderMap == null || this.f34861k.holderMap.get(Integer.valueOf(this.f34867s)) != null || this.f34826B != null) && (videoHolder = (DoupaAdapter.VideoHolder) this.f34861k.holderMap.get(Integer.valueOf(this.f34867s))) != null && videoHolder.f34966z != null && videoHolder.f34966z.getVisibility() == 0) {
            UserInfoBean l = C10633an.m36595a().m36558l();
            TextView textView = videoHolder.f34916A;
            textView.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35990c(this.f34826B.getVipPrice()) + "", this.mContext.getResources().getString(C8607R.string.vip_discount_price)));
            TextView textView2 = videoHolder.f34917B;
            textView2.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35990c(this.f34826B.getOrignalPrice()) + "", this.mContext.getResources().getString(C8607R.string.original_price)));
            if (l == null || l.getIsExpired() != 1) {
                videoHolder.f34919D.setVisibility(0);
                videoHolder.f34920E.setVisibility(0);
                videoHolder.f34918C.setBackground(getResources().getDrawable(C8607R.C8609drawable.shape_30_transparent_theme));
                videoHolder.f34918C.setTextColor(getResources().getColor(C8607R.color.theme));
                return;
            }
            videoHolder.f34917B.getPaint().setFlags(16);
            videoHolder.f34919D.setVisibility(8);
            videoHolder.f34920E.setVisibility(8);
            videoHolder.f34918C.setBackground(getResources().getDrawable(C8607R.C8609drawable.shape_30_theme));
            videoHolder.f34918C.setTextColor(getResources().getColor(C8607R.color.title));
        }
    }

    /* renamed from: l */
    public void m37492l() {
        DoupaAdapter.VideoHolder videoHolder;
        DoupaAdapter doupaAdapter = this.f34861k;
        if (doupaAdapter != null && doupaAdapter.holderMap != null && this.f34861k.holderMap.get(Integer.valueOf(this.f34867s)) != null && this.f34826B != null && (videoHolder = (DoupaAdapter.VideoHolder) this.f34861k.holderMap.get(Integer.valueOf(this.f34867s))) != null && videoHolder.f34921F != null) {
            C10624ag.m36660a("PAPATTTTT", "关闭rl_pay_confirm_layoutn=" + this.f34867s);
            videoHolder.f34921F.setVisibility(8);
        }
    }

    /* renamed from: c */
    public void m37514c(boolean z) {
        DoupaAdapter doupaAdapter = this.f34861k;
        if (doupaAdapter != null) {
            doupaAdapter.setMarqueeBarShow(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m37532a(ArrayList<Marquee> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            this.f34831G.m34989a();
            return;
        }
        this.f34831G.setMarqueeItems(arrayList);
        this.f34831G.m34987b();
        m37514c(true);
    }

    /* renamed from: p */
    private void m37484p() {
        C8940b.m41306a(C8915i.f29346ec, Marquee.class).m41253a(new RequestCallback<Marquee>() { // from class: com.one.cucumber.ui.video.DouPaFragment.14
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<Marquee> baseModel2, boolean z) {
                if (!DouPaFragment.this.f34832H) {
                    DouPaFragment.this.m37532a(baseModel2.dataList);
                }
            }
        });
    }
}
