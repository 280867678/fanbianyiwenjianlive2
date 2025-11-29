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
import com.one.cucumber.entity.AttentionRecommendBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommentListBean;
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
import com.one.cucumber.p282e.C8949d;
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
import com.one.cucumber.widget.component.ShortVideoAttentionEmptyView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.shuyu.gsyvideoplayer.p322a.C11633a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.tomatolive.library.http.RequestParams;
import com.youdao.sdk.p449a.C17318i;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.video.ShortVideoAttentionFragment */
/* loaded from: classes4.dex */
public class ShortVideoAttentionFragment extends BaseRecyclerViewFragment implements AbstractC10552d, AbstractC10819c, ShortVideoAttentionEmptyView.AbstractC11024a {

    /* renamed from: J */
    private static long f34970J = 0;

    /* renamed from: a */
    public static boolean f34971a = false;

    /* renamed from: c */
    public static final long f34972c = 1000;

    /* renamed from: e */
    public static final int f34973e = 224;

    /* renamed from: f */
    public static final int f34974f = 222;

    /* renamed from: o */
    private static final String f34975o = "index";

    /* renamed from: t */
    private static String f34976t = "key_lazy";

    /* renamed from: A */
    private ViewGroup f34977A;

    /* renamed from: B */
    private TextView f34978B;

    /* renamed from: C */
    private TextView f34979C;

    /* renamed from: D */
    private VideoRemainPlayCntBean f34980D;

    /* renamed from: E */
    private ShortVideoBean f34981E;

    /* renamed from: F */
    private boolean f34982F;

    /* renamed from: G */
    private boolean f34983G;

    /* renamed from: H */
    private boolean f34984H;

    /* renamed from: I */
    private boolean f34985I;

    /* renamed from: K */
    private boolean f34986K;

    /* renamed from: M */
    private boolean f34988M;

    /* renamed from: N */
    private boolean f34989N;

    /* renamed from: O */
    private boolean f34990O;

    /* renamed from: P */
    private boolean f34991P;

    /* renamed from: Q */
    private VideoCommentInputDialogDouyinFragment f34992Q;

    /* renamed from: R */
    private List<CommentListBean> f34993R;

    /* renamed from: S */
    private VideoCommentAdapterDouyin f34994S;

    /* renamed from: T */
    private SmartRefreshLayout f34995T;

    /* renamed from: U */
    private int f34996U;

    /* renamed from: X */
    private TextView f34999X;

    /* renamed from: Y */
    private TextView f35000Y;

    /* renamed from: Z */
    private LinearLayout f35001Z;

    /* renamed from: aa */
    private boolean f35002aa;

    /* renamed from: ac */
    private int f35004ac;

    /* renamed from: ad */
    private BottomSheetDialog f35005ad;

    /* renamed from: b */
    ShortVideoPlayer f35008b;

    /* renamed from: d */
    ViewPagerLayoutManager f35009d;

    /* renamed from: h */
    private int f35011h;

    /* renamed from: i */
    private RecyclerView f35012i;

    /* renamed from: j */
    private SmartRefreshLayout f35013j;

    /* renamed from: l */
    private DoupaAdapter f35015l;

    /* renamed from: m */
    private ShortVideoAttentionEmptyView f35016m;

    /* renamed from: n */
    private ClassicsFooter f35017n;

    /* renamed from: r */
    private Gloading.Holder f35020r;

    /* renamed from: u */
    private int f35022u;

    /* renamed from: v */
    private boolean f35023v;

    /* renamed from: w */
    private int f35024w;

    /* renamed from: x */
    private Gloading.Holder f35025x;

    /* renamed from: y */
    private SeekBar f35026y;

    /* renamed from: z */
    private DouyinLoadingBarView f35027z;

    /* renamed from: g */
    private String f35010g = "DouPaFragmentZZZZZZZZZZZZ";

    /* renamed from: k */
    private final List<ShortVideoBean> f35014k = new ArrayList();

    /* renamed from: p */
    private int f35018p = 1;

    /* renamed from: q */
    private int f35019q = 10;

    /* renamed from: s */
    private boolean f35021s = true;

    /* renamed from: L */
    private boolean f34987L = true;

    /* renamed from: V */
    private int f34997V = 1;

    /* renamed from: W */
    private int f34998W = 1;

    /* renamed from: ab */
    private int f35003ab = 0;

    /* renamed from: ae */
    private int f35006ae = 1;

    /* renamed from: af */
    private boolean f35007af = false;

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
    static /* synthetic */ int m37408o(ShortVideoAttentionFragment shortVideoAttentionFragment) {
        int i = shortVideoAttentionFragment.f35018p;
        shortVideoAttentionFragment.f35018p = i + 1;
        return i;
    }

    /* renamed from: a */
    public static ShortVideoAttentionFragment m37456a(boolean z) {
        ShortVideoAttentionFragment shortVideoAttentionFragment = new ShortVideoAttentionFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(f34976t, z);
        shortVideoAttentionFragment.setArguments(bundle);
        return shortVideoAttentionFragment;
    }

    /* renamed from: a */
    public static void m37467a(Context context, int i) {
        Intent intent = new Intent(context, ShortVideoAttentionFragment.class);
        intent.putExtra("index", i);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f35021s = arguments.getBoolean(f34976t, true);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!this.f35021s) {
            m37409o();
            m37407p();
        }
    }

    /* renamed from: b */
    public C11633a m37455b() {
        return new C11633a().setCacheWithPlay(false).setIsTouchWiget(true).setRotateViewAuto(false).setRotateWithSystem(false).setLockLand(false).setShowFullAnimation(false).setFullHideStatusBar(false).setNeedLockFull(true);
    }

    /* renamed from: o */
    private void m37409o() {
        this.f35008b = new ShortVideoPlayer(getActivity());
        C10624ag.m36660a("TCTT", "ijkplayer参数配置======================================222222222");
        m37455b().setVideoAllCallBack(this).setStartAfterPrepared(true).setPlayTag("videoplayer1").setPlayPosition(1).setLooping(true).build((StandardGSYVideoPlayer) this.f35008b);
        this.f35008b.setAutoFullWithSize(true);
        this.f34985I = false;
        C10624ag.m36660a("TCTT", "onPrepared1");
        this.f35008b.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ShortVideoAttentionFragment.this.f35008b.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    C10624ag.m36660a("TCTT", "竖直全屏屏幕1");
                    ShortVideoAttentionFragment.this.f35008b.getCurrentPlayer().getFullscreenButton().callOnClick();
                    return;
                }
                C10624ag.m36660a("TCTT", "竖直全屏屏幕2");
                ShortVideoAttentionFragment shortVideoAttentionFragment = ShortVideoAttentionFragment.this;
                if (shortVideoAttentionFragment != null) {
                    shortVideoAttentionFragment.getActivity().finish();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        m37453b(this.f35018p, this.f35019q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f34970J > 1000) {
            f34970J = currentTimeMillis;
            this.f35018p = 1;
            ShortVideoPlayer shortVideoPlayer = this.f35008b;
            if (shortVideoPlayer != null) {
                shortVideoPlayer.release();
            }
            m37453b(this.f35018p, this.f35019q);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        this.f35020r.showLoading();
        this.f34991P = true;
        m37412m();
        m37403r();
        m37453b(this.f35018p, this.f35019q);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_short_video_attention;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34977A = (ViewGroup) findViewById(C8607R.C8610id.rl_time);
        this.f34978B = (TextView) findViewById(C8607R.C8610id.tv_bottom_time_start);
        this.f34979C = (TextView) findViewById(C8607R.C8610id.tv_bottom_time_end);
        this.f35026y = (SeekBar) findViewById(C8607R.C8610id.short_video_progress);
        this.f35017n = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
        this.f35013j = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f35013j.mo33330r(true);
        this.f35013j.mo33358e(0.0f);
        this.f35012i = (RecyclerView) findViewById(C8607R.C8610id.f27769rv);
        this.f35020r = Gloading.inject(this.f35013j, LoadingStatusView.StyleMode.BLACK).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.12
            @Override // java.lang.Runnable
            public void run() {
                ShortVideoAttentionFragment.this.f35020r.showLoading();
                ShortVideoAttentionFragment shortVideoAttentionFragment = ShortVideoAttentionFragment.this;
                shortVideoAttentionFragment.m37453b(1, shortVideoAttentionFragment.f35019q);
            }
        });
        this.f35027z = (DouyinLoadingBarView) findViewById(C8607R.C8610id.load_ball);
        this.f35016m = (ShortVideoAttentionEmptyView) findViewById(C8607R.C8610id.short_video_attention_empty_view);
        this.f35016m.setOnChangeRefreshListener(this);
    }

    /* renamed from: p */
    private void m37407p() {
        this.f35015l = new DoupaAdapter(getActivity(), this.f35014k, new DoupaAdapter.AbstractC10331a() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.14
            @Override // com.one.cucumber.p292ui.video.DoupaAdapter.AbstractC10331a
            /* renamed from: a */
            public void mo37398a(ShortVideoBean shortVideoBean, int i) {
                ShortVideoAttentionFragment.this.f35024w = i;
                ShortVideoAttentionFragment.this.m37454b(shortVideoBean.getId());
            }
        });
        this.f35009d = new ViewPagerLayoutManager(getActivity(), 1);
        this.f35012i.setLayoutManager(this.f35009d);
        this.f35012i.setAdapter(this.f35015l);
        this.f35009d.m40583a(new AbstractC9278c() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.15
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
                C10624ag.m36660a(ShortVideoAttentionFragment.this.f35010g, "触发自动播放第index条onInitComplete=");
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: a */
            public void mo37314a(boolean z, int i) {
                String str = ShortVideoAttentionFragment.this.f35010g;
                C10624ag.m36660a(str, "onPageRelease,position=" + i);
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: a */
            public void mo37315a(int i, boolean z) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "mCurrentPlayerPosition=" + ShortVideoAttentionFragment.this.f35022u);
                String str = ShortVideoAttentionFragment.this.f35010g;
                C10624ag.m36660a(str, "onPageSelected,position=" + i + ",mCurrentPlayerPosition=" + ShortVideoAttentionFragment.this.f35022u);
                if (ShortVideoAttentionFragment.this.f35022u != i) {
                    ShortVideoAttentionFragment.this.m37446c();
                    ShortVideoAttentionFragment.this.m37470a(i);
                }
            }
        });
        this.f35015l.setVideoClickListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.16
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (ShortVideoAttentionFragment.this.f35008b != null) {
                    if (ShortVideoAttentionFragment.this.f35008b.getCurrentPlayer().isPlaying()) {
                        ShortVideoAttentionFragment.this.f35008b.getCurrentPlayer().onVideoPause();
                        ShortVideoAttentionFragment.this.f34986K = true;
                    } else if (ShortVideoAttentionFragment.this.f35008b.getCurrentPlayer().isPause()) {
                        ((ImageView) ShortVideoAttentionFragment.this.f35008b.getCurrentPlayer().getStartButton()).callOnClick();
                        ShortVideoAttentionFragment.this.f34986K = false;
                    }
                }
            }
        });
    }

    /* renamed from: c */
    public void m37446c() {
        C10624ag.m36660a("PAPATTTTT", "提前加载更多,mCurrentPlayerPosition%10=" + (this.f35022u % 10) + ",pageNo*10-mCurrentPlayerPosition=" + (((this.f35018p - 1) * 10) - this.f35022u) + "");
        int i = this.f35022u;
        if (i % 10 >= 6 && ((this.f35018p - 1) * 10) - i < 10 && !this.f35023v) {
            C10624ag.m36660a("PAPATTTTT", "提前加载更多,position=" + this.f35022u);
            this.f35023v = true;
            m37453b(this.f35018p, this.f35019q);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: a */
    public void m37470a(int i) {
        int i2;
        C10624ag.m36660a("PAPATTTTT", "player,position=" + i);
        View childAt = this.f35012i.getChildAt(0);
        if (!(childAt == null || childAt.getTag() == null || this.f35015l.holderMap == null || this.f35015l.holderMap.get(Integer.valueOf(this.f35022u)) == null)) {
            DoupaAdapter.VideoHolder videoHolder = (DoupaAdapter.VideoHolder) this.f35015l.holderMap.get(Integer.valueOf(this.f35022u));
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
            int i3 = this.f35022u;
            while (true) {
                i2 = this.f35022u;
                if (i3 >= i2 + 4) {
                    break;
                }
                DoupaAdapter.VideoHolder videoHolder2 = (DoupaAdapter.VideoHolder) this.f35015l.holderMap.get(Integer.valueOf(i3));
                C10624ag.m36660a("PAPATTTTT", "i====" + i3);
                if (!(videoHolder2 == null || videoHolder2.f34944d == null || videoHolder2.f34944d.getVisibility() != 8)) {
                    videoHolder2.f34944d.setVisibility(0);
                }
                i3++;
            }
            for (int i4 = i2 - 4; i4 < this.f35022u; i4++) {
                DoupaAdapter.VideoHolder videoHolder3 = (DoupaAdapter.VideoHolder) this.f35015l.holderMap.get(Integer.valueOf(i4));
                C10624ag.m36660a("PAPATTTTT", "i-------" + i4);
                if (!(videoHolder3 == null || videoHolder3.f34944d == null || videoHolder3.f34944d.getVisibility() != 8)) {
                    videoHolder3.f34944d.setVisibility(0);
                }
            }
        }
        this.f35008b.release();
        this.f35008b.setHotVideoFlag(false);
        this.f35008b.setVideoVipFlagState(0);
        this.f35008b.setPayShowMovFlag(false);
        m37466a(this.f35008b);
        this.f35008b.setLooping(true);
        this.f35008b.setPreState(true);
        if (this.f35014k.size() <= 0 || this.f35014k.get(i) == null || TextUtils.isEmpty(this.f35014k.get(i).getVideo())) {
            C10624ag.m36660a("PAPATTT", "没有域名或者没有url");
            return;
        }
        this.f34981E = this.f35014k.get(i);
        this.f35008b.setMovId(this.f34981E.getId());
        this.f35008b.setDonyinStyle(true);
        C10624ag.m36660a("PAPATTTT", "mCurrentPlayerPosition=" + this.f35022u);
        this.f35022u = i;
        this.f35015l.setCurrentPlayerPosition(i);
        this.f34982F = false;
        this.f34983G = false;
        this.f35008b.setVideoVipFlagState(1);
        m37468a(this.f34981E.getId(), this.f34981E.getMovName(), this.f34981E.getVideo(), this.f35022u);
        this.f35008b.setTryStateListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.17
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                ShortVideoAttentionFragment.this.f35026y.setVisibility(8);
                if (ShortVideoAttentionFragment.this.f35015l.holderMap == null || ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u)) != null) {
                    DoupaAdapter.VideoHolder videoHolder4 = (DoupaAdapter.VideoHolder) ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u));
                    if (!(videoHolder4 == null || videoHolder4.f34961u == null || videoHolder4.f34944d == null)) {
                        videoHolder4.f34944d.setVisibility(0);
                        m37397a(videoHolder4);
                        ShortVideoAttentionFragment.this.f34982F = true;
                    }
                    if (videoHolder4 != null && videoHolder4.f34945e != null) {
                        videoHolder4.f34945e.setVisibility(0);
                    }
                }
            }

            /* renamed from: a */
            private void m37397a(DoupaAdapter.VideoHolder videoHolder4) {
                if (ShortVideoAttentionFragment.this.f34980D != null) {
                    if (ShortVideoAttentionFragment.this.f34980D.getIsFree() == 1) {
                        videoHolder4.f34962v.setText(ShortVideoAttentionFragment.this.getResources().getString(C8607R.string.vip_end_trial_des_for_free_video_format, ShortVideoAttentionFragment.this.f34980D.getEndTime()));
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
        this.f35008b.setLoadingListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.18
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (ShortVideoAttentionFragment.this.f35027z != null) {
                    if (((Boolean) obj).booleanValue()) {
                        ShortVideoAttentionFragment.this.f35027z.setVisibility(0);
                        ShortVideoAttentionFragment.this.f35027z.m36769a();
                        return;
                    }
                    ShortVideoAttentionFragment.this.f35027z.setVisibility(8);
                    ShortVideoAttentionFragment.this.f35027z.m36766b();
                }
            }
        });
        this.f35026y.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.19
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i5, boolean z) {
                int i6;
                if (ShortVideoAttentionFragment.this.f34978B != null && ShortVideoAttentionFragment.this.f34979C != null) {
                    int progress = seekBar.getProgress();
                    C10624ag.m36660a("PAPATTT", "onStopTrackingTouch,process=" + progress);
                    if (progress >= 96) {
                        i6 = 0;
                    } else {
                        i6 = (progress * ShortVideoAttentionFragment.this.f35008b.getDuration()) / 100;
                        if (i6 < 10) {
                            return;
                        }
                    }
                    ShortVideoAttentionFragment.this.f34978B.setText(CommonUtil.stringForTime(i6));
                    TextView textView = ShortVideoAttentionFragment.this.f34979C;
                    textView.setText(CommonUtil.stringForTime(ShortVideoAttentionFragment.this.f35008b.getDuration()) + "");
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                C10624ag.m36660a("PAPATTT", "onStartTrackingTouch=");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                int i5;
                if (ShortVideoAttentionFragment.this.f35008b != null && ShortVideoAttentionFragment.this.f35008b.getGSYVideoManager() != null && ShortVideoAttentionFragment.this.f35008b.isHadPlay()) {
                    try {
                        int progress = seekBar.getProgress();
                        C10624ag.m36660a("PAPATTT", "onStopTrackingTouch,process=" + progress);
                        if (progress >= 96) {
                            i5 = 0;
                        } else {
                            i5 = (progress * ShortVideoAttentionFragment.this.f35008b.getDuration()) / 100;
                            if (i5 < 10) {
                                ShortVideoAttentionFragment.this.f35008b.getCurrentPlayer().seekTo(10L);
                                ShortVideoAttentionFragment.this.f35008b.getCurrentPlayer().onVideoResume(true);
                                return;
                            }
                        }
                        ShortVideoAttentionFragment.this.f35008b.getCurrentPlayer().seekTo(i5);
                        ShortVideoAttentionFragment.this.f35008b.getCurrentPlayer().onVideoResume(true);
                    } catch (Exception e) {
                        Debuger.printfWarning(e.toString());
                    }
                }
            }
        });
        this.f35026y.setOnTouchListener(new View.OnTouchListener() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.20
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
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.this
                    android.view.ViewGroup r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.m37415k(r4)
                    r4.setVisibility(r5)
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.this
                    android.widget.SeekBar r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.m37431e(r4)
                    int r4 = r4.getProgress()
                    r0 = 90
                    if (r4 >= r0) goto L3e
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.this
                    com.one.cucumber.video.ShortVideoPlayer r4 = r4.f35008b
                    android.widget.SeekBar r4 = r4.getCurrentProgressBar()
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment r0 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.this
                    android.widget.SeekBar r0 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.m37431e(r0)
                    int r0 = r0.getProgress()
                    r4.setProgress(r0)
                L3e:
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.this
                    com.one.cucumber.ui.video.DoupaAdapter r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.m37427f(r4)
                    java.util.Map<java.lang.Integer, android.support.v7.widget.RecyclerView$ViewHolder> r4 = r4.holderMap
                    if (r4 == 0) goto L61
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.this
                    com.one.cucumber.ui.video.DoupaAdapter r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.m37427f(r4)
                    java.util.Map<java.lang.Integer, android.support.v7.widget.RecyclerView$ViewHolder> r4 = r4.holderMap
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment r0 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.this
                    int r0 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.m37437d(r0)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    java.lang.Object r4 = r4.get(r0)
                    if (r4 != 0) goto L61
                    return r5
                L61:
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.this
                    com.one.cucumber.ui.video.DoupaAdapter r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.m37427f(r4)
                    java.util.Map<java.lang.Integer, android.support.v7.widget.RecyclerView$ViewHolder> r4 = r4.holderMap
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment r0 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.this
                    int r0 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.m37437d(r0)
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
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment$20$1 r0 = new com.one.cucumber.ui.video.ShortVideoAttentionFragment$20$1
                    r0.<init>()
                    r1 = 300(0x12c, double:1.48E-321)
                    r4.postDelayed(r0, r1)
                    goto La0
                L97:
                    com.one.cucumber.ui.video.ShortVideoAttentionFragment r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.this
                    android.view.ViewGroup r4 = com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.m37415k(r4)
                    r4.setVisibility(r5)
                La0:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p292ui.video.ShortVideoAttentionFragment.View$OnTouchListenerC1034420.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        this.f35008b.setPayMovTryStateListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.2
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                ShortVideoAttentionFragment.this.f35026y.setVisibility(8);
                if (ShortVideoAttentionFragment.this.f35015l.holderMap == null || ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u)) != null) {
                    DoupaAdapter.VideoHolder videoHolder4 = (DoupaAdapter.VideoHolder) ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u));
                    if (!(videoHolder4 == null || videoHolder4.f34966z == null)) {
                        videoHolder4.f34966z.setVisibility(0);
                        ShortVideoAttentionFragment.this.f34982F = true;
                    }
                    if (!(videoHolder4 == null || videoHolder4.f34945e == null)) {
                        videoHolder4.f34945e.setVisibility(0);
                    }
                    if (!(videoHolder4 == null || videoHolder4.f34944d == null)) {
                        videoHolder4.f34944d.setVisibility(0);
                    }
                    ShortVideoAttentionFragment.this.m37416k();
                }
            }
        });
        this.f35008b.setHotVideoListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.3
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                ShortVideoAttentionFragment.this.f35026y.setVisibility(8);
                if (ShortVideoAttentionFragment.this.f35015l.holderMap == null || ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u)) != null) {
                    DoupaAdapter.VideoHolder videoHolder4 = (DoupaAdapter.VideoHolder) ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u));
                    if (!(videoHolder4 == null || videoHolder4.f34927L == null)) {
                        videoHolder4.f34927L.setVisibility(0);
                        ShortVideoAttentionFragment.this.f34983G = true;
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
    public static void m37466a(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(view);
            }
        }
    }

    /* renamed from: b */
    public void m37453b(int i, int i2) {
        C8940b.m41306a(C8915i.f29316dZ, ShortVideoBean.class).m41253a(new RequestCallback<ShortVideoBean>() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ShortVideoBean> baseModel2, boolean z) {
                if (ShortVideoAttentionFragment.this.f35018p == 1 && baseModel2.dataList.size() <= 0) {
                    ShortVideoAttentionFragment.this.f35014k.clear();
                    ShortVideoAttentionFragment.this.m37433d(true);
                }
                if (baseModel2.dataList.size() > 0) {
                    if (ShortVideoAttentionFragment.this.f35018p == 1) {
                        ShortVideoAttentionFragment.this.f35014k.clear();
                    }
                    ShortVideoAttentionFragment.this.f35014k.addAll(baseModel2.dataList);
                    ShortVideoAttentionFragment.this.f35015l.notifyDataSetChanged();
                    if (ShortVideoAttentionFragment.this.f35018p == 1) {
                        ShortVideoAttentionFragment.this.f35022u = 0;
                        ShortVideoAttentionFragment.this.f35012i.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ShortVideoAttentionFragment.this.m37470a(ShortVideoAttentionFragment.this.f35022u);
                            }
                        }, 1000L);
                    }
                    ShortVideoAttentionFragment.m37408o(ShortVideoAttentionFragment.this);
                    ShortVideoAttentionFragment.this.f35023v = false;
                }
                ShortVideoAttentionFragment.this.f35020r.showLoadSuccess();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (ShortVideoAttentionFragment.this.f35018p != 1) {
                    return;
                }
                if (!C4450b.m55742c(ShortVideoAttentionFragment.this.mContext)) {
                    ShortVideoAttentionFragment.this.f35020r.showNetError();
                } else {
                    ShortVideoAttentionFragment.this.f35020r.showLoadSuccess();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                ShortVideoAttentionFragment.this.m37403r();
                if (ShortVideoAttentionFragment.this.f35018p <= 2) {
                    ShortVideoAttentionFragment.this.f35012i.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ShortVideoAttentionFragment.this.f35013j.mo33366c();
                            ShortVideoAttentionFragment.this.f35013j.mo33363d();
                        }
                    }, C6676a.f21793f);
                    return;
                }
                ShortVideoAttentionFragment.this.f35013j.mo33366c();
                ShortVideoAttentionFragment.this.f35013j.mo33363d();
            }
        });
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ShortVideoPlayer shortVideoPlayer = this.f35008b;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.getCurrentPlayer().onVideoPause();
            this.f35008b.setVideoAllCallBack(null);
            this.f35008b.getCurrentPlayer().onVideoPause();
            this.f35008b.getGSYVideoManager().releaseMediaPlayer();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
        View childAt = this.f35012i.getChildAt(0);
        if (childAt != null && childAt.getTag() != null && this.f35014k.size() > 0) {
            m37466a(this.f35008b);
            ((DoupaAdapter.VideoHolder) childAt.getTag()).f34942b.addView(this.f35008b, 0);
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.5
                @Override // java.lang.Runnable
                public void run() {
                    DoupaAdapter.VideoHolder videoHolder;
                    if ((ShortVideoAttentionFragment.this.f35015l.holderMap == null || ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u)) != null) && (videoHolder = (DoupaAdapter.VideoHolder) ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u))) != null && videoHolder.f34944d != null) {
                        videoHolder.f34944d.setVisibility(8);
                    }
                }
            }, 500L);
            C10624ag.m36660a("PAPATTTTTT", "mVideoPlayer.getDuration()=" + this.f35008b.getDuration());
            if (this.f35008b.getDuration() / 1000 > 60) {
                this.f35026y.setVisibility(0);
                this.f35008b.getCurrentProgressBar().setVisibility(0);
                return;
            }
            this.f35026y.setVisibility(8);
            this.f35008b.getCurrentProgressBar().setVisibility(8);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        m37432e();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        C10624ag.m36660a("PAPATTTT", "触发onResume: ？？？？？");
        m37438d();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C10624ag.m36660a("PAPATTTT", "ShortVideoAttentionFragment setUserVisibleHint");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onVisibleLoad() {
        super.onVisibleLoad();
        m37403r();
    }

    /* renamed from: d */
    public void m37438d() {
        C10624ag.m36660a("DDDDDDDDDDDDD", "onResume,mIsReleaseVideo=" + this.f34990O + ",mCurrentViewPagePosition=" + this.f34989N + ",mIsInvisibleFragment=" + this.f34991P);
        if (this.f34989N && this.f34991P) {
            if (this.f34990O) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "resumeGsyPlayer触发");
                m37420i();
                return;
            }
            C10624ag.m36660a("DDDDDDDDDDDDD", "resumePlayer触发");
            m37428f();
        }
    }

    /* renamed from: e */
    public void m37432e() {
        ShortVideoPlayer shortVideoPlayer;
        if (!this.f34990O && (shortVideoPlayer = this.f35008b) != null && shortVideoPlayer.getCurrentPlayer() != null) {
            C10624ag.m36660a("DDDDDDDDDDDDD", "pausePlayer,mVideoPlayer.getCurrentPlayer().isPlaying()=" + this.f35008b.getCurrentPlayer().isPlaying());
            ShortVideoPlayer shortVideoPlayer2 = this.f35008b;
            if (shortVideoPlayer2 != null && shortVideoPlayer2.getCurrentPlayer().isPlaying()) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "pausePlayer,常规暂停触发");
                this.f35008b.getCurrentPlayer().onVideoPause();
                this.f34986K = true;
            } else if (this.f35008b.getCurrentPlayer().getCurrentState() == 0 || this.f35008b.getCurrentPlayer().getCurrentState() == 1) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "onPause()Ad1,播放器没有缓存好就触发退到后台onPause");
                this.f34988M = true;
                this.f35008b.getCurrentPlayer().setStartAfterPrepared(false);
            } else if (this.f35008b.getCurrentState() == 3) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "onPause()Ad2,跳转进度条后还在缓冲就按home或者跳转登录页面的缓冲成功后不播放的处理");
                this.f34988M = true;
                this.f35008b.getCurrentPlayer().onVideoPause();
            }
        }
    }

    /* renamed from: b */
    public void m37447b(boolean z) {
        this.f34989N = z;
        C10624ag.m36660a("DDDDDDDDDDDDD", "最终改变mCurrentViewPagePosition=" + this.f34989N);
    }

    /* renamed from: f */
    public void m37428f() {
        DoupaAdapter.VideoHolder videoHolder;
        DoupaAdapter.VideoHolder videoHolder2;
        if (this.f35008b != null) {
            if (this.f34988M && this.f34991P && this.f34989N && !this.f34982F) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "播放器没有缓存好就触发退到后台onResume");
                this.f34987L = true;
                this.f34988M = false;
                this.f35008b.getCurrentPlayer().setStartAfterPrepared(this.f34987L);
                this.f35008b.m35970b();
            }
            if (this.f34986K && this.f34989N && !this.f34982F) {
                C10624ag.m36660a("PAPATV", "resumePlayer");
                ((ImageView) this.f35008b.getCurrentPlayer().getStartButton()).callOnClick();
                this.f34986K = false;
            }
            C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理0");
            if (this.f34983G) {
                int size = this.f35014k.size();
                int i = this.f35022u;
                if (size > i && !(C8944c.m41282b(this.f35014k.get(i).getId()) == null && C8943b.m41290b(this.f35014k.get(this.f35022u).getId()) == null)) {
                    C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理");
                    ShortVideoPlayer shortVideoPlayer = this.f35008b;
                    if (!(shortVideoPlayer == null || shortVideoPlayer.getCurrentPlayer() == null || !this.f35008b.getCurrentPlayer().isPause())) {
                        if (!(this.f35015l.holderMap == null || this.f35015l.holderMap.get(Integer.valueOf(this.f35022u)) == null || (videoHolder2 = (DoupaAdapter.VideoHolder) this.f35015l.holderMap.get(Integer.valueOf(this.f35022u))) == null || videoHolder2.f34927L == null || videoHolder2.f34927L.getVisibility() != 0)) {
                            C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理1");
                            videoHolder2.f34927L.setVisibility(8);
                            this.f34983G = false;
                            if (!(videoHolder2 == null || videoHolder2.f34944d == null)) {
                                videoHolder2.f34944d.setVisibility(8);
                            }
                            this.f35008b.onVideoResume();
                        }
                        C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理2");
                    }
                }
            }
            if ((this.f35015l.holderMap == null || this.f35015l.holderMap.get(Integer.valueOf(this.f35022u)) != null) && (videoHolder = (DoupaAdapter.VideoHolder) this.f35015l.holderMap.get(Integer.valueOf(this.f35022u))) != null && videoHolder.f34966z != null && videoHolder.f34966z.getVisibility() == 0) {
                m37416k();
            }
        }
    }

    /* renamed from: g */
    public void m37425g() {
        this.f34990O = true;
    }

    /* renamed from: h */
    public void m37422h() {
        C10624ag.m36660a("PAPATV", "releaseGsyPlayer");
        this.f34990O = true;
        this.f35008b.getCurrentPlayer().onVideoPause();
        this.f35008b.release();
        m37466a(this.f35008b);
        DoupaAdapter.VideoHolder videoHolder = (DoupaAdapter.VideoHolder) this.f35015l.holderMap.get(Integer.valueOf(this.f35022u));
        if (videoHolder != null && videoHolder.f34944d != null && videoHolder.f34944d.getVisibility() == 8) {
            videoHolder.f34944d.setVisibility(0);
        }
    }

    /* renamed from: i */
    public void m37420i() {
        C10624ag.m36660a("DDDDDDDDDDDDD", "恢复pa播放V11111");
        this.f35012i.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.6
            @Override // java.lang.Runnable
            public void run() {
                ShortVideoAttentionFragment shortVideoAttentionFragment = ShortVideoAttentionFragment.this;
                shortVideoAttentionFragment.m37470a(shortVideoAttentionFragment.f35022u);
            }
        }, 300L);
        this.f34990O = false;
    }

    public void onEventMainThread(ChangeShortVideoStateEvent changeShortVideoStateEvent) {
        int i = changeShortVideoStateEvent.mState;
        m37414l();
        if (i == 1) {
            ShortVideoPlayer shortVideoPlayer = this.f35008b;
            if (shortVideoPlayer != null) {
                shortVideoPlayer.setPreState(true);
            }
            this.f34991P = true;
            C10624ag.m36660a("PAPATV", "onEventMainThread1111,mIsInvisibleFragment=" + this.f34991P);
            m37438d();
        } else if (i == 2) {
            ShortVideoPlayer shortVideoPlayer2 = this.f35008b;
            if (shortVideoPlayer2 != null) {
                shortVideoPlayer2.setPreState(false);
            }
            this.f34991P = false;
            C10624ag.m36660a("PAPATV", "onEventMainThread22222,mIsInvisibleFragment=" + this.f34991P);
            m37432e();
        }
    }

    public void onEventMainThread(ReleaseShortVideoStateEvent releaseShortVideoStateEvent) {
        C10624ag.m36660a("DDDDDDDDDDDDD", "触发释放,ReleaseShortVideoStateEvent");
        m37422h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m37454b(final int i) {
        BottomSheetDialog bottomSheetDialog;
        if (i != this.f35004ac || (bottomSheetDialog = this.f35005ad) == null || bottomSheetDialog.isShowing()) {
            this.f35002aa = false;
            this.f35004ac = i;
            final View inflate = LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.pop_layout_coment, (ViewGroup) null);
            inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, (((WindowManager) getActivity().getSystemService("window")).getDefaultDisplay().getHeight() / 3) * 2));
            this.f34995T = (SmartRefreshLayout) inflate.findViewById(C8607R.C8610id.refreshLayout);
            this.f34995T.mo33364c(false);
            this.f34995T.mo33331q(false);
            this.f35005ad = new BottomSheetDialog(this.mContext, C8607R.style.BottomSheetDialog);
            this.f35005ad.setContentView(inflate);
            this.f35005ad.setCanceledOnTouchOutside(true);
            this.f35005ad.getWindow().setDimAmount(0.0f);
            this.f35005ad.getWindow().addFlags(134217728);
            this.f35005ad.show();
            this.f34993R = new ArrayList();
            final RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C8607R.C8610id.recyclerview_comment_index);
            recyclerView.setNestedScrollingEnabled(true);
            this.f34999X = (TextView) inflate.findViewById(C8607R.C8610id.tv_title);
            this.f35001Z = (LinearLayout) inflate.findViewById(C8607R.C8610id.ll_input);
            this.f35000Y = (TextView) inflate.findViewById(C8607R.C8610id.tv_input);
            ((ImageView) inflate.findViewById(C8607R.C8610id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.-$$Lambda$ShortVideoAttentionFragment$c1vTeIilGoWV4x6l6_G-gDbx0bk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShortVideoAttentionFragment.this.m37452b(view);
                }
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
            this.f35025x = Gloading.getDefault().wrap(this.f34995T).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    ShortVideoAttentionFragment.this.m37444c(i, -1);
                }
            });
            this.f35025x.showLoading();
            inflate.post(new Runnable() { // from class: com.one.cucumber.ui.video.-$$Lambda$ShortVideoAttentionFragment$RAYloiHsRqy2WB-zW0q1z_GbB78
                @Override // java.lang.Runnable
                public final void run() {
                    ShortVideoAttentionFragment.this.m37465a(inflate, recyclerView, i);
                }
            });
            this.f35001Z.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C10537c.m36867b(ShortVideoAttentionFragment.this.mContext)) {
                        if (ShortVideoAttentionFragment.this.f34992Q == null) {
                            ShortVideoAttentionFragment.this.f34992Q = VideoCommentInputDialogDouyinFragment.m40046a(i, "", true, 0, 0);
                            ShortVideoAttentionFragment.this.f34992Q.setTargetFragment(ShortVideoAttentionFragment.this, 224);
                        }
                        ShortVideoAttentionFragment.this.f34992Q.m40038a(true);
                        if (ShortVideoAttentionFragment.this.getFragmentManager() != null) {
                            ShortVideoAttentionFragment.this.f34992Q.show(ShortVideoAttentionFragment.this.getFragmentManager(), ShortVideoAttentionFragment.this.f35010g);
                        }
                    }
                }
            });
            return;
        }
        this.f35005ad.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m37452b(View view) {
        this.f35005ad.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m37465a(View view, RecyclerView recyclerView, final int i) {
        this.f34994S = new VideoCommentAdapterDouyin(this.mContext, C8607R.C8611layout.item_video_comment_index, getChildFragmentManager(), (int) (C10714r.m36115a() - view.getHeight()), recyclerView, C10633an.m36595a().m36558l(), null, null, null);
        recyclerView.setAdapter(this.f34994S);
        m37444c(i, -1);
        this.f34995T.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.video.-$$Lambda$ShortVideoAttentionFragment$h0XcpqwGn1Y7rgQ2QnotcalFXb4
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                ShortVideoAttentionFragment.this.m37469a(i, jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m37469a(int i, AbstractC11536j jVar) {
        if (this.f34994S.getData().size() > 0) {
            this.f35002aa = true;
            m37444c(i, this.f34994S.getData().get(this.f34994S.getItemCount() - 1).getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37444c(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29134aC, 3);
        cucumberParams.addParameter("movId", Integer.valueOf(i));
        cucumberParams.addParameter("maxId", Integer.valueOf(i2));
        cucumberParams.addParameter("channel", 3);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 222, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.9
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
                if (!this.f35002aa) {
                    m37448b(baseModel.result);
                    this.f34995T.mo33368b(true);
                }
                this.f34993R.addAll(arrayList);
                this.f34994S.addData((Collection) arrayList);
                this.f35025x.showLoadSuccess();
            } else if (this.f35002aa) {
                this.f34995T.mo33363d();
            } else {
                this.f35025x.showEmpty(C8607R.C8609drawable.icon_comment_empty, C8607R.string.comment_empty);
                this.f34995T.mo33368b(false);
            }
        } else if (i == 224) {
            String str = baseModel.data;
            if (str != null) {
                this.f35025x.showLoadSuccess();
                m37458a(str);
            }
            ShortVideoBean shortVideoBean = this.f35014k.get(this.f35024w);
            shortVideoBean.setCommentCnt(shortVideoBean.getCommentCnt() + 1);
            if ((this.f35015l.holderMap == null || this.f35015l.holderMap.get(Integer.valueOf(this.f35022u)) != null) && (videoHolder = (DoupaAdapter.VideoHolder) this.f35015l.holderMap.get(Integer.valueOf(this.f35022u))) != null && videoHolder.f34959s != null) {
                TextView textView = videoHolder.f34952l;
                textView.setText(C10724x.m35986e(shortVideoBean.getCommentCnt()) + "");
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        C10650ay.m36467a(((BaseModel) message.obj).msg);
        if (message.what == 222) {
            this.f35025x.showNetError();
        }
        return super.handleResponseError(message);
    }

    /* renamed from: a */
    private void m37458a(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m37445c(Integer.valueOf(jsonReader.nextString()).intValue());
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
    private void m37448b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("dataExt");
            this.f34996U = jSONObject.getInt("cnt");
            this.f34997V = jSONObject.getInt("switch_discuz_show");
            this.f34998W = jSONObject.getInt("switch_discuz_talk");
            TextView textView = this.f34999X;
            textView.setText(C10724x.m35986e(this.f34996U) + this.mContext.getString(C8607R.string.comment));
            m37405q();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: q */
    private void m37405q() {
        if (this.f34997V == 0) {
            this.f35001Z.setVisibility(8);
        } else {
            this.f35001Z.setVisibility(0);
            if (this.f34998W == 0) {
                this.f35001Z.setVisibility(8);
            } else {
                this.f35001Z.setVisibility(0);
            }
        }
        this.f34994S.m41670a(this.f34998W);
    }

    /* renamed from: c */
    private void m37445c(int i) {
        C10650ay.m36468a(this.mContext, this.mContext.getString(C8607R.string.comment_input_sucess_message), 1);
        this.f34996U++;
        this.f34999X.setText(C10724x.m35986e(this.f34996U) + this.mContext.getString(C8607R.string.comment));
        CommentListBean commentListBean = this.f34994S.getData().get(0);
        commentListBean.setStrTime(this.mContext.getString(C8607R.string.comment_content_message_state_two));
        commentListBean.setId(i);
        this.f34994S.getData().set(0, commentListBean);
        this.f34994S.refreshNotifyItemChanged(0);
    }

    /* renamed from: c */
    private void m37440c(String str) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null && l.getIsExpired() == 1) {
            this.f34994S.addData(this.f35003ab, (int) m37457a(str, l));
        }
        m37434d(str);
    }

    /* renamed from: d */
    private void m37434d(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29137aF);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", this.f35004ac);
            jSONObject.put("msg", str);
            jSONObject.put("channel", CommentChannel.SHORT_VIDEO.getType());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 224, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.10
        }.getType()));
    }

    /* renamed from: a */
    private CommentListBean m37457a(String str, UserInfoBean userInfoBean) {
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
        ShortVideoBean shortVideoBean = this.f34981E;
        if (shortVideoBean != null && !TextUtils.isEmpty(shortVideoBean.getInviteCode())) {
            commentListBean.setHasAuthor(this.f34981E.getInviteCode().equals(userInfoBean.getMyInviteCode()));
        }
        return commentListBean;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 224 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            m37440c(extras.getString("comment_text"));
        }
    }

    /* renamed from: j */
    public String m37418j() {
        C10624ag.m36660a("PAPATTT", "etCurrentInviteCode(),mCurrentPlayerPosition=" + this.f35022u);
        if (this.f35014k.size() <= 0 || this.f35014k.get(this.f35022u) == null || TextUtils.isEmpty(this.f35014k.get(this.f35022u).getInviteCode())) {
            return "";
        }
        C10624ag.m36660a("PAPATTT", "etCurrentInviteCode(),mVideoList.get(mCurrentPlayerPosition)=" + this.f35014k.get(this.f35022u).getInviteCode());
        return this.f35014k.get(this.f35022u).getInviteCode();
    }

    /* renamed from: a */
    private void m37468a(final int i, final String str, final String str2, final int i2) {
        C8940b.m41306a(C8915i.f29105A, VideoRemainPlayCntBean.class).m41250a("movId", Integer.valueOf(i)).m41250a("version", C17318i.f55063l).m41253a(new RequestCallback<VideoRemainPlayCntBean>() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.11
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<VideoRemainPlayCntBean> baseModel2, boolean z) {
                C10624ag.m36660a("TPLTTT", "mov/browse2,success");
                if (baseModel2.dataList.size() > 0) {
                    ShortVideoAttentionFragment.this.f34980D = baseModel2.dataList.get(0);
                    ShortVideoAttentionFragment.this.f34980D.setMovId(i);
                    ShortVideoAttentionFragment.this.f34980D.setMovName(str);
                    ShortVideoAttentionFragment.this.f34980D.setPlayUrl(str2);
                    UserInfoBean l = C10633an.m36595a().m36558l();
                    if (ShortVideoAttentionFragment.this.f34980D != null && ShortVideoAttentionFragment.this.f35014k.size() > 0 && ShortVideoAttentionFragment.this.f35014k.get(i2) != null) {
                        try {
                            ShortVideoAttentionFragment.this.f35008b.setPlayUrl(ShortVideoAttentionFragment.this.f34980D.getAddress());
                            C10833i.m35643a().m35642a(ShortVideoAttentionFragment.this.f35008b, ShortVideoAttentionFragment.this.f34980D, l);
                        } catch (PlayPermissionNotInitException e) {
                            e.printStackTrace();
                        }
                        if (ShortVideoAttentionFragment.this.f34980D.getRemainPlayCnt() == 0) {
                            C8961a.m41243a().m41238c(C8964d.f29585c);
                        }
                        C10624ag.m36660a("TPLTTT", "videoDetail.getAttenStatus()=" + ShortVideoAttentionFragment.this.f34980D.getAttenStatus());
                        ((ShortVideoBean) ShortVideoAttentionFragment.this.f35014k.get(i2)).setAttentionStatus(ShortVideoAttentionFragment.this.f34980D.getAttenStatus());
                        ShortVideoAttentionFragment.this.f35015l.setPayMovInfo(ShortVideoAttentionFragment.this.f34980D);
                        if (ShortVideoAttentionFragment.this.f35015l.holderMap == null || ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u)) != null) {
                            DoupaAdapter.VideoHolder videoHolder = (DoupaAdapter.VideoHolder) ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u));
                            if (!(videoHolder == null || videoHolder.f34959s == null)) {
                                if (ShortVideoAttentionFragment.this.f34980D.getAttenStatus() >= 1) {
                                    videoHolder.f34959s.setImageResource(C8607R.C8609drawable.folloing_success);
                                    videoHolder.f34959s.setEnabled(false);
                                } else {
                                    videoHolder.f34959s.setImageResource(C8607R.C8609drawable.follow_video);
                                }
                                C10624ag.m36660a("TPLTTT", "videoDetail.getAttenStatus()=" + ShortVideoAttentionFragment.this.f34980D.getAttenStatus() + ",刷新states");
                            }
                            if (videoHolder != null && videoHolder.f34951k != null) {
                                videoHolder.f34951k.m35134a(ShortVideoAttentionFragment.this.f34980D);
                                videoHolder.f34951k.setVisibility(0);
                            }
                        }
                    }
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<VideoRemainPlayCntBean> baseModel2, Throwable th) {
                DoupaAdapter.VideoHolder videoHolder;
                super.onFail(baseModel2, th);
                ShortVideoAttentionFragment.this.f35008b.f36449L = 0L;
                ShortVideoAttentionFragment.this.f34984H = true;
                if ((ShortVideoAttentionFragment.this.f35015l.holderMap == null || ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u)) != null) && (videoHolder = (DoupaAdapter.VideoHolder) ShortVideoAttentionFragment.this.f35015l.holderMap.get(Integer.valueOf(ShortVideoAttentionFragment.this.f35022u))) != null && videoHolder.f34933R != null) {
                    videoHolder.f34933R.setVisibility(0);
                    ShortVideoAttentionFragment.this.f35008b.onVideoPause();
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
            C10624ag.m36660a("PAPATTTTT", "付费成功后的重新播放影片事件，mCurrentPlayerPosition=" + this.f35022u);
            m37470a(this.f35022u);
        }
    }

    /* renamed from: k */
    public void m37416k() {
        DoupaAdapter.VideoHolder videoHolder;
        if ((this.f35015l.holderMap == null || this.f35015l.holderMap.get(Integer.valueOf(this.f35022u)) != null || this.f34980D != null) && (videoHolder = (DoupaAdapter.VideoHolder) this.f35015l.holderMap.get(Integer.valueOf(this.f35022u))) != null && videoHolder.f34966z != null && videoHolder.f34966z.getVisibility() == 0) {
            UserInfoBean l = C10633an.m36595a().m36558l();
            TextView textView = videoHolder.f34916A;
            textView.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35990c(this.f34980D.getVipPrice()) + "", this.mContext.getResources().getString(C8607R.string.vip_discount_price)));
            TextView textView2 = videoHolder.f34917B;
            textView2.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35990c(this.f34980D.getOrignalPrice()) + "", this.mContext.getResources().getString(C8607R.string.original_price)));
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
    public void m37414l() {
        DoupaAdapter.VideoHolder videoHolder;
        DoupaAdapter doupaAdapter = this.f35015l;
        if (doupaAdapter != null && doupaAdapter.holderMap != null && this.f35015l.holderMap.get(Integer.valueOf(this.f35022u)) != null && this.f34980D != null && (videoHolder = (DoupaAdapter.VideoHolder) this.f35015l.holderMap.get(Integer.valueOf(this.f35022u))) != null && videoHolder.f34921F != null) {
            C10624ag.m36660a("PAPATTTTT", "关闭rl_pay_confirm_layoutn=" + this.f35022u);
            videoHolder.f34921F.setVisibility(8);
        }
    }

    /* renamed from: m */
    public void m37412m() {
        C8949d a = C8940b.m41306a(C8915i.f29344ea, AttentionRecommendBean.class);
        int i = this.f35006ae;
        this.f35006ae = i + 1;
        a.m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, (Object) 3).m41253a(new RequestCallback<AttentionRecommendBean>() { // from class: com.one.cucumber.ui.video.ShortVideoAttentionFragment.13
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AttentionRecommendBean> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    ShortVideoAttentionFragment.this.f35016m.setRecommendUsers(baseModel2.dataList);
                } else {
                    ShortVideoAttentionFragment.this.f35006ae = 1;
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                ShortVideoAttentionFragment.this.f35007af = false;
            }
        });
    }

    @Override // com.one.cucumber.widget.component.ShortVideoAttentionEmptyView.AbstractC11024a
    /* renamed from: n */
    public void mo34982n() {
        if (!this.f35007af) {
            m37412m();
            this.f35007af = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m37403r() {
        m37433d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m37433d(boolean z) {
        if (this.f35016m == null) {
            return;
        }
        if (!C10537c.m36891a()) {
            if (z) {
                this.f35016m.m34984a();
            }
            this.f35016m.setVisibility(0);
        } else if (this.f35014k.size() > 0) {
            this.f35016m.setVisibility(8);
        } else {
            if (z) {
                this.f35016m.m34984a();
            }
            this.f35016m.setVisibility(0);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        m37403r();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.LoginOutResponseObserver
    public void onLoginOut() {
        super.onLoginOut();
        this.f35014k.clear();
        m37403r();
    }

    /* renamed from: c */
    public void m37439c(boolean z) {
        DoupaAdapter doupaAdapter = this.f35015l;
        if (doupaAdapter != null) {
            doupaAdapter.setMarqueeBarShow(z);
        }
    }
}
