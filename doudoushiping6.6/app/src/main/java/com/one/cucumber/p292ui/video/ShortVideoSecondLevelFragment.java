package com.one.cucumber.p292ui.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.design.widget.BottomSheetDialog;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.JsonReader;
import android.view.LayoutInflater;
import android.view.MotionEvent;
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
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.C8780h;
import com.one.cucumber.adapter.VideoCommentAdapterDouyin;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoRemainPlayCntBean;
import com.one.cucumber.entity.event.PayMovSuccessRefreshEvent;
import com.one.cucumber.entity.event.ReleaseShortVideoStateEvent;
import com.one.cucumber.entity.type.CommentChannel;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.loading.LoadingStatusView;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.p284b.C8943b;
import com.one.cucumber.p282e.p284b.C8944c;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p286f.C8964d;
import com.one.cucumber.p292ui.comment.VideoCommentInputDialogDouyinFragment;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelAdapter;
import com.one.cucumber.recyclerview.AbstractC9278c;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.recyclerview.ViewPagerLayoutManager;
import com.one.cucumber.service.TimerService;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10709n;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.DouyinLoadingBarView;
import com.one.cucumber.video.AbstractC10819c;
import com.one.cucumber.video.C10833i;
import com.one.cucumber.video.PlayPermissionNotInitException;
import com.one.cucumber.video.ShortVideoPlayer;
import com.one.cucumber.widget.component.VideoTagView;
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
import de.greenrobot.event.EventBus;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment */
/* loaded from: classes4.dex */
public class ShortVideoSecondLevelFragment extends BaseRecyclerViewFragment implements AbstractC10819c {

    /* renamed from: b */
    public static final long f35134b = 1000;

    /* renamed from: c */
    public static final int f35135c = 224;

    /* renamed from: d */
    public static final int f35136d = 222;

    /* renamed from: j */
    private static final String f35137j = "index";

    /* renamed from: r */
    private static long f35138r;

    /* renamed from: A */
    private int f35139A;

    /* renamed from: B */
    private DouyinLoadingBarView f35140B;

    /* renamed from: C */
    private SeekBar f35141C;

    /* renamed from: D */
    private ViewGroup f35142D;

    /* renamed from: E */
    private TextView f35143E;

    /* renamed from: F */
    private TextView f35144F;

    /* renamed from: G */
    private VideoRemainPlayCntBean f35145G;

    /* renamed from: H */
    private MyVideoBean f35146H;

    /* renamed from: I */
    private int f35147I;

    /* renamed from: K */
    private boolean f35149K;

    /* renamed from: L */
    private boolean f35150L;

    /* renamed from: M */
    private int f35151M;

    /* renamed from: N */
    private boolean f35152N;

    /* renamed from: O */
    private boolean f35153O;

    /* renamed from: P */
    private boolean f35154P;

    /* renamed from: Q */
    private boolean f35155Q;

    /* renamed from: R */
    private boolean f35156R;

    /* renamed from: S */
    private boolean f35157S;

    /* renamed from: T */
    private boolean f35158T;

    /* renamed from: U */
    private VideoCommentInputDialogDouyinFragment f35159U;

    /* renamed from: V */
    private List<CommentListBean> f35160V;

    /* renamed from: W */
    private VideoCommentAdapterDouyin f35161W;

    /* renamed from: X */
    private SmartRefreshLayout f35162X;

    /* renamed from: Y */
    private int f35163Y;

    /* renamed from: a */
    ShortVideoPlayer f35165a;

    /* renamed from: ab */
    private TextView f35167ab;

    /* renamed from: ac */
    private TextView f35168ac;

    /* renamed from: ad */
    private LinearLayout f35169ad;

    /* renamed from: ae */
    private boolean f35170ae;

    /* renamed from: ag */
    private BottomSheetDialog f35172ag;

    /* renamed from: ah */
    private int f35173ah;

    /* renamed from: e */
    private int f35174e;

    /* renamed from: f */
    private View f35175f;

    /* renamed from: g */
    private RecyclerView f35176g;

    /* renamed from: i */
    private ShortVideoSecondLevelAdapter f35178i;

    /* renamed from: k */
    private int f35179k;

    /* renamed from: n */
    private SmartRefreshLayout f35182n;

    /* renamed from: o */
    private Gloading.Holder f35183o;

    /* renamed from: p */
    private ImageView f35184p;

    /* renamed from: q */
    private ClassicsFooter f35185q;

    /* renamed from: s */
    private int f35186s;

    /* renamed from: t */
    private boolean f35187t;

    /* renamed from: u */
    private Gloading.Holder f35188u;

    /* renamed from: v */
    private String f35189v;

    /* renamed from: w */
    private int f35190w;

    /* renamed from: x */
    private ArrayList<MyVideoBean> f35191x;

    /* renamed from: y */
    private boolean f35192y;

    /* renamed from: z */
    private MyVideoBean f35193z;

    /* renamed from: h */
    private List<MyVideoBean> f35177h = new ArrayList();

    /* renamed from: l */
    private int f35180l = 1;

    /* renamed from: m */
    private int f35181m = 10;

    /* renamed from: J */
    private int f35148J = 9;

    /* renamed from: Z */
    private int f35164Z = 1;

    /* renamed from: aa */
    private int f35166aa = 1;

    /* renamed from: af */
    private int f35171af = 0;

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35494a(int i, int i2) {
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35474a(String str, Object... objArr) {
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

    /* renamed from: r */
    static /* synthetic */ int m37327r(ShortVideoSecondLevelFragment shortVideoSecondLevelFragment) {
        int i = shortVideoSecondLevelFragment.f35180l;
        shortVideoSecondLevelFragment.f35180l = i + 1;
        return i;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m37380a(getActivity());
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        Bundle arguments = getArguments();
        this.f35190w = arguments.getInt(ShortVideoSecondLevelActivity.f35059c);
        this.f35189v = arguments.getString("inviteCode");
        this.f35192y = arguments.getBoolean(ShortVideoSecondLevelActivity.f35060d);
        this.f35180l = arguments.getInt(ShortVideoSecondLevelActivity.f35061e);
        this.f35193z = (MyVideoBean) arguments.getSerializable(ShortVideoSecondLevelActivity.f35062f);
        this.f35191x = new ArrayList<>();
        this.f35191x.addAll((Collection) arguments.getSerializable(ShortVideoSecondLevelActivity.f35058b));
        this.f35177h.addAll(this.f35191x);
        this.f35147I = arguments.getInt(ShortVideoSecondLevelActivity.f35063g);
        this.f35151M = this.f35147I;
        this.f35149K = arguments.getBoolean(ShortVideoSecondLevelActivity.f35064h);
        this.f35152N = this.f35149K;
        if (this.f35147I != 0) {
            this.f35148J = 10;
        } else {
            this.f35148J = 9;
        }
        EventBus.getDefault().post(new ReleaseShortVideoStateEvent(1));
        m37343f();
        m37340g();
        if (this.f35192y) {
            this.f35183o.showLoading();
            int i = this.f35180l;
            if (i > 1) {
                m37364b(i, this.f35181m);
            }
            if (this.f35191x.size() < this.f35148J || this.f35149K) {
                this.f35185q.setVisibility(0);
                this.f35182n.mo33358e(50.0f);
                this.f35182n.mo33355f();
            } else {
                this.f35182n.mo33330r(true);
                this.f35182n.mo33358e(0.0f);
            }
        } else {
            this.f35182n.mo33358e(0.0f);
            this.f35182n.mo33364c(false);
            this.f35182n.mo33368b(false);
            this.f35182n.mo33360d(false);
            this.f35182n.mo33335m(false);
            this.f35182n.mo33344i(false);
            this.f35182n.mo33355f();
        }
        this.f35178i.notifyDataSetChanged();
        this.f35176g.scrollToPosition(this.f35190w);
    }

    /* renamed from: a */
    public C11633a m37384a() {
        return new C11633a().setCacheWithPlay(false).setIsTouchWiget(true).setRotateViewAuto(false).setRotateWithSystem(false).setLockLand(false).setShowFullAnimation(false).setFullHideStatusBar(false).setNeedLockFull(true);
    }

    /* renamed from: f */
    private void m37343f() {
        this.f35165a = new ShortVideoPlayer(getActivity());
        m37384a().setVideoAllCallBack(this).setStartAfterPrepared(true).setPlayTag("videoplayer1").setPlayPosition(1).setLooping(true).build((StandardGSYVideoPlayer) this.f35165a);
        this.f35154P = false;
        this.f35165a.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ShortVideoSecondLevelFragment.this.f35165a.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    ShortVideoSecondLevelFragment.this.f35165a.getCurrentPlayer().getFullscreenButton().callOnClick();
                    return;
                }
                ShortVideoSecondLevelFragment shortVideoSecondLevelFragment = ShortVideoSecondLevelFragment.this;
                if (shortVideoSecondLevelFragment != null) {
                    shortVideoSecondLevelFragment.getActivity().finish();
                }
            }
        });
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.img_back) {
            getActivity().finish();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_shor_video_second_level;
    }

    /* renamed from: a */
    private void m37380a(Context context) {
        if (context != null) {
            int statusBarHeight = CommonUtil.getStatusBarHeight(context);
            C10624ag.m36658b("setFakeStatusBarHeight statusBarHeight = " + statusBarHeight);
            ViewGroup.LayoutParams layoutParams = this.f35175f.getLayoutParams();
            layoutParams.height = statusBarHeight;
            this.f35175f.setLayoutParams(layoutParams);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35175f = findViewById(C8607R.C8610id.fake_status_bar);
        this.f35140B = (DouyinLoadingBarView) findViewById(C8607R.C8610id.load_ball);
        this.f35142D = (ViewGroup) findViewById(C8607R.C8610id.rl_time);
        this.f35143E = (TextView) findViewById(C8607R.C8610id.tv_bottom_time_start);
        this.f35144F = (TextView) findViewById(C8607R.C8610id.tv_bottom_time_end);
        this.f35141C = (SeekBar) findViewById(C8607R.C8610id.short_video_progress);
        this.f35185q = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
        this.f35182n = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f35176g = (RecyclerView) findViewById(C8607R.C8610id.f27769rv);
        this.f35184p = (ImageView) findViewById(C8607R.C8610id.img_back);
        this.f35184p.setVisibility(0);
        addClickListener(C8607R.C8610id.img_back);
        this.f35183o = Gloading.inject(this.f35182n, LoadingStatusView.StyleMode.BLACK).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.12
            @Override // java.lang.Runnable
            public void run() {
                ShortVideoSecondLevelFragment shortVideoSecondLevelFragment = ShortVideoSecondLevelFragment.this;
                shortVideoSecondLevelFragment.m37364b(1, shortVideoSecondLevelFragment.f35181m);
            }
        });
    }

    /* renamed from: g */
    private void m37340g() {
        this.f35178i = new ShortVideoSecondLevelAdapter(getActivity(), this.f35177h, new ShortVideoSecondLevelAdapter.AbstractC10363a() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.13
            @Override // com.one.cucumber.p292ui.video.ShortVideoSecondLevelAdapter.AbstractC10363a
            /* renamed from: a */
            public void mo37318a(MyVideoBean myVideoBean, int i) {
                ShortVideoSecondLevelFragment.this.f35139A = i;
                ShortVideoSecondLevelFragment.this.m37365b(myVideoBean.getMovId());
            }
        }, this.f35193z, this.f35192y, this.f35147I);
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(getActivity(), 1);
        this.f35176g.setLayoutManager(viewPagerLayoutManager);
        this.f35176g.setAdapter(this.f35178i);
        viewPagerLayoutManager.m40583a(new AbstractC9278c() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.14
            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: a */
            public void mo37316a(int i) {
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: a */
            public void mo37314a(boolean z, int i) {
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: b */
            public void mo37313b(int i) {
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: a */
            public void mo37317a() {
                if (ShortVideoSecondLevelFragment.this.f35191x.size() > 0 && !ShortVideoSecondLevelFragment.this.f35155Q) {
                    ShortVideoSecondLevelFragment.this.f35155Q = true;
                    ShortVideoSecondLevelFragment.this.f35176g.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.14.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ShortVideoSecondLevelFragment.this.f35183o.showLoadSuccess();
                            ShortVideoSecondLevelFragment.this.f35186s = ShortVideoSecondLevelFragment.this.f35190w;
                            if (ShortVideoSecondLevelFragment.this.f35186s < ShortVideoSecondLevelFragment.this.f35177h.size() && ShortVideoSecondLevelFragment.this.f35177h.get(ShortVideoSecondLevelFragment.this.f35186s) != null) {
                                ShortVideoSecondLevelFragment.this.f35193z = (MyVideoBean) ShortVideoSecondLevelFragment.this.f35177h.get(ShortVideoSecondLevelFragment.this.f35186s);
                            }
                            ShortVideoSecondLevelFragment.this.m37383a(ShortVideoSecondLevelFragment.this.f35190w);
                        }
                    }, 1000L);
                }
            }

            @Override // com.one.cucumber.recyclerview.AbstractC9278c
            /* renamed from: a */
            public void mo37315a(int i, boolean z) {
                if (ShortVideoSecondLevelFragment.this.f35186s != i) {
                    ShortVideoSecondLevelFragment.this.m37351d();
                    if (ShortVideoSecondLevelFragment.this.f35192y) {
                        if (i == 0) {
                            C10650ay.m36464b("滑动视频到顶，请向上滑动视频", 1);
                        } else if (ShortVideoSecondLevelFragment.this.f35149K && ShortVideoSecondLevelFragment.this.f35177h.size() - 1 == i) {
                            C10650ay.m36464b("滑动视频到底，请向下滑动视频", 1);
                        }
                    }
                    C10624ag.m36660a("ZZZZZZZZZZZZ ", "当前position=" + i + ",mVideoList.size()=" + ShortVideoSecondLevelFragment.this.f35177h.size());
                    ShortVideoSecondLevelFragment.this.m37383a(i);
                }
            }
        });
        this.f35178i.setVideoClickListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.15
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (ShortVideoSecondLevelFragment.this.f35165a != null) {
                    if (ShortVideoSecondLevelFragment.this.f35165a.getCurrentPlayer().isPlaying()) {
                        ShortVideoSecondLevelFragment.this.f35165a.getCurrentPlayer().onVideoPause();
                        ShortVideoSecondLevelFragment.this.f35156R = true;
                    } else if (ShortVideoSecondLevelFragment.this.f35165a.getCurrentPlayer().isPause()) {
                        ((ImageView) ShortVideoSecondLevelFragment.this.f35165a.getCurrentPlayer().getStartButton()).callOnClick();
                        ShortVideoSecondLevelFragment.this.f35156R = false;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: a */
    public void m37383a(int i) {
        int i2;
        C10624ag.m36660a("ZZZZZZZZ", "player,position=" + i);
        View childAt = this.f35176g.getChildAt(0);
        if (!(childAt == null || childAt.getTag() == null || this.f35178i.holderMap == null || this.f35178i.holderMap.get(Integer.valueOf(this.f35186s)) == null)) {
            ShortVideoSecondLevelAdapter.VideoHolder videoHolder = (ShortVideoSecondLevelAdapter.VideoHolder) this.f35178i.holderMap.get(Integer.valueOf(this.f35186s));
            if (!(videoHolder == null || videoHolder.f35125u == null || videoHolder.f35125u.getVisibility() != 0)) {
                videoHolder.f35125u.setVisibility(8);
            }
            if (!(videoHolder == null || videoHolder.f35130z == null || videoHolder.f35130z.getVisibility() != 0)) {
                videoHolder.f35130z.setVisibility(8);
            }
            if (!(videoHolder == null || videoHolder.f35086F == null || videoHolder.f35086F.getVisibility() != 0)) {
                videoHolder.f35086F.setVisibility(8);
            }
            if (!(videoHolder == null || videoHolder.f35092L == null || videoHolder.f35092L.getVisibility() != 0)) {
                videoHolder.f35092L.setVisibility(8);
            }
            int i3 = this.f35186s;
            while (true) {
                i2 = this.f35186s;
                if (i3 >= i2 + 4) {
                    break;
                }
                ShortVideoSecondLevelAdapter.VideoHolder videoHolder2 = (ShortVideoSecondLevelAdapter.VideoHolder) this.f35178i.holderMap.get(Integer.valueOf(i3));
                if (!(videoHolder2 == null || videoHolder2.f35108d == null || videoHolder2.f35108d.getVisibility() != 8)) {
                    videoHolder2.f35108d.setVisibility(0);
                    if (!(this.f35147I == 0 || videoHolder2.f35114j == null)) {
                        videoHolder2.f35114j.setText("");
                        videoHolder2.f35119o.setVisibility(8);
                        videoHolder2.f35120p.setVisibility(8);
                    }
                    if (!(this.f35147I == 0 || videoHolder2.f35118n == null)) {
                        C8930b.m41347a(videoHolder2.f35118n, C8607R.C8609drawable.icon_pay_head);
                    }
                }
                i3++;
            }
            for (int i4 = i2 - 4; i4 < this.f35186s; i4++) {
                ShortVideoSecondLevelAdapter.VideoHolder videoHolder3 = (ShortVideoSecondLevelAdapter.VideoHolder) this.f35178i.holderMap.get(Integer.valueOf(i4));
                if (!(videoHolder3 == null || videoHolder3.f35108d == null || videoHolder3.f35108d.getVisibility() != 8)) {
                    videoHolder3.f35108d.setVisibility(0);
                    if (!(this.f35147I == 0 || videoHolder3.f35114j == null)) {
                        videoHolder3.f35114j.setText("");
                        videoHolder3.f35119o.setVisibility(8);
                        videoHolder3.f35120p.setVisibility(8);
                    }
                    if (!(this.f35147I == 0 || videoHolder3.f35118n == null)) {
                        C8930b.m41347a(videoHolder3.f35118n, C8607R.C8609drawable.icon_pay_head);
                    }
                }
            }
        }
        this.f35165a.release();
        this.f35165a.setHotVideoFlag(false);
        this.f35165a.setVideoVipFlagState(0);
        this.f35165a.setPayShowMovFlag(false);
        m37379a(this.f35165a);
        this.f35165a.setLooping(true);
        this.f35165a.setPreState(true);
        if (this.f35177h.size() <= 0 || this.f35177h.get(i) == null || this.f35177h.get(i).getAddress() == null) {
            C10624ag.m36660a("PAPATTT", "没有域名或者没有url");
            return;
        }
        this.f35146H = this.f35177h.get(i);
        if (getActivity() != null) {
            this.f35165a.setMovId(this.f35146H.getMovId());
            this.f35165a.setDonyinStyle(true);
            C10624ag.m36660a("PAPATTTT", "mCurrentPlayerPosition=" + this.f35186s);
            this.f35186s = i;
            this.f35178i.setCurrentPlayerPosition(i);
            this.f35150L = false;
            this.f35165a.setVideoVipFlagState(1);
            m37381a(this.f35146H.getMovId(), this.f35146H.getMovName(), this.f35146H.getAddress().getShareUrl(), this.f35186s);
            this.f35165a.setTryStateListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.16
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    ShortVideoSecondLevelFragment.this.f35141C.setVisibility(8);
                    if (ShortVideoSecondLevelFragment.this.f35178i.holderMap == null || ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s)) != null) {
                        ShortVideoSecondLevelAdapter.VideoHolder videoHolder4 = (ShortVideoSecondLevelAdapter.VideoHolder) ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s));
                        if (!(videoHolder4 == null || videoHolder4.f35125u == null)) {
                            m37312a(videoHolder4);
                        }
                        if (videoHolder4 != null && videoHolder4.f35109e != null) {
                            videoHolder4.f35109e.setVisibility(0);
                        }
                    }
                }

                /* renamed from: a */
                private void m37312a(ShortVideoSecondLevelAdapter.VideoHolder videoHolder4) {
                    if (ShortVideoSecondLevelFragment.this.f35145G != null) {
                        if (ShortVideoSecondLevelFragment.this.f35145G.getIsFree() == 1) {
                            videoHolder4.f35126v.setText(ShortVideoSecondLevelFragment.this.getResources().getString(C8607R.string.vip_end_trial_des_for_free_video_format, ShortVideoSecondLevelFragment.this.f35145G.getEndTime()));
                            videoHolder4.f35127w.setVisibility(0);
                            videoHolder4.f35129y.setVisibility(8);
                            videoHolder4.f35128x.setVisibility(8);
                        } else {
                            videoHolder4.f35126v.setText(C8607R.string.none_vip_try_end_show_tip);
                            videoHolder4.f35127w.setVisibility(8);
                            videoHolder4.f35129y.setVisibility(0);
                            videoHolder4.f35128x.setVisibility(0);
                        }
                        videoHolder4.f35125u.setVisibility(0);
                    }
                }
            });
            this.f35165a.setLoadingListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.17
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    if (ShortVideoSecondLevelFragment.this.f35140B != null) {
                        if (((Boolean) obj).booleanValue()) {
                            ShortVideoSecondLevelFragment.this.f35140B.setVisibility(0);
                            ShortVideoSecondLevelFragment.this.f35140B.m36769a();
                            return;
                        }
                        ShortVideoSecondLevelFragment.this.f35140B.setVisibility(8);
                        ShortVideoSecondLevelFragment.this.f35140B.m36766b();
                    }
                }
            });
            this.f35141C.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.18
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int i5, boolean z) {
                    int i6;
                    if (ShortVideoSecondLevelFragment.this.f35143E != null && ShortVideoSecondLevelFragment.this.f35144F != null) {
                        int progress = seekBar.getProgress();
                        if (progress >= 96) {
                            i6 = 0;
                        } else {
                            i6 = (progress * ShortVideoSecondLevelFragment.this.f35165a.getDuration()) / 100;
                            if (i6 < 10) {
                                return;
                            }
                        }
                        ShortVideoSecondLevelFragment.this.f35143E.setText(CommonUtil.stringForTime(i6));
                        TextView textView = ShortVideoSecondLevelFragment.this.f35144F;
                        textView.setText(CommonUtil.stringForTime(ShortVideoSecondLevelFragment.this.f35165a.getDuration()) + "");
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                    C10624ag.m36660a("PAPATTT", "onStartTrackingTouch=");
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                    int i5;
                    if (ShortVideoSecondLevelFragment.this.f35165a != null && ShortVideoSecondLevelFragment.this.f35165a.getGSYVideoManager() != null && ShortVideoSecondLevelFragment.this.f35165a.isHadPlay()) {
                        try {
                            int progress = seekBar.getProgress();
                            C10624ag.m36660a("PAPATTT", "onStopTrackingTouch,process=" + progress);
                            if (progress >= 96) {
                                i5 = 0;
                            } else {
                                i5 = (progress * ShortVideoSecondLevelFragment.this.f35165a.getDuration()) / 100;
                                if (i5 < 10) {
                                    ShortVideoSecondLevelFragment.this.f35165a.getCurrentPlayer().seekTo(10L);
                                    ShortVideoSecondLevelFragment.this.f35165a.getCurrentPlayer().onVideoResume(true);
                                    return;
                                }
                            }
                            ShortVideoSecondLevelFragment.this.f35165a.getCurrentPlayer().seekTo(i5);
                            ShortVideoSecondLevelFragment.this.f35165a.getCurrentPlayer().onVideoResume(true);
                        } catch (Exception e) {
                            Debuger.printfWarning(e.toString());
                        }
                    }
                }
            });
            this.f35141C.setOnTouchListener(new View.OnTouchListener() { // from class: com.one.cucumber.ui.video.-$$Lambda$ShortVideoSecondLevelFragment$u9li0z3fi7QCrxIaADXhLWbHQmM
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    boolean a;
                    a = ShortVideoSecondLevelFragment.this.m37377a(view, motionEvent);
                    return a;
                }
            });
            this.f35165a.setPayMovTryStateListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.2
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    ShortVideoSecondLevelFragment.this.f35141C.setVisibility(8);
                    if (ShortVideoSecondLevelFragment.this.f35178i.holderMap == null || ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s)) != null) {
                        ShortVideoSecondLevelAdapter.VideoHolder videoHolder4 = (ShortVideoSecondLevelAdapter.VideoHolder) ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s));
                        if (!(videoHolder4 == null || videoHolder4.f35130z == null)) {
                            videoHolder4.f35130z.setVisibility(0);
                        }
                        if (!(videoHolder4 == null || videoHolder4.f35109e == null)) {
                            videoHolder4.f35109e.setVisibility(0);
                        }
                        if (!(videoHolder4 == null || videoHolder4.f35125u == null)) {
                            videoHolder4.f35108d.setVisibility(0);
                        }
                        ShortVideoSecondLevelFragment.this.m37346e();
                    }
                }
            });
            this.f35165a.setHotVideoListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.3
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    ShortVideoSecondLevelFragment.this.f35141C.setVisibility(8);
                    if (ShortVideoSecondLevelFragment.this.f35178i.holderMap == null || ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s)) != null) {
                        ShortVideoSecondLevelAdapter.VideoHolder videoHolder4 = (ShortVideoSecondLevelAdapter.VideoHolder) ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s));
                        if (!(videoHolder4 == null || videoHolder4.f35092L == null)) {
                            videoHolder4.f35092L.setVisibility(0);
                            ShortVideoSecondLevelFragment.this.f35150L = true;
                        }
                        if (!(videoHolder4 == null || videoHolder4.f35109e == null)) {
                            videoHolder4.f35109e.setVisibility(0);
                        }
                        if (videoHolder4 != null && videoHolder4.f35108d != null) {
                            videoHolder4.f35108d.setVisibility(0);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
        if (r4 != 3) goto L25;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ boolean m37377a(android.view.View r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            int r4 = r5.getAction()
            r5 = 0
            if (r4 == 0) goto L74
            r0 = 1
            if (r4 == r0) goto L64
            r0 = 2
            if (r4 == r0) goto L11
            r0 = 3
            if (r4 == r0) goto L64
            goto L79
        L11:
            android.view.ViewGroup r4 = r3.f35142D
            r4.setVisibility(r5)
            android.widget.SeekBar r4 = r3.f35141C
            int r4 = r4.getProgress()
            r0 = 90
            if (r4 >= r0) goto L2f
            com.one.cucumber.video.ShortVideoPlayer r4 = r3.f35165a
            android.widget.SeekBar r4 = r4.getCurrentProgressBar()
            android.widget.SeekBar r0 = r3.f35141C
            int r0 = r0.getProgress()
            r4.setProgress(r0)
        L2f:
            com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter r4 = r3.f35178i
            java.util.Map<java.lang.Integer, android.support.v7.widget.RecyclerView$ViewHolder> r4 = r4.holderMap
            if (r4 == 0) goto L46
            com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter r4 = r3.f35178i
            java.util.Map<java.lang.Integer, android.support.v7.widget.RecyclerView$ViewHolder> r4 = r4.holderMap
            int r0 = r3.f35186s
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r4 = r4.get(r0)
            if (r4 != 0) goto L46
            return r5
        L46:
            com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter r4 = r3.f35178i
            java.util.Map<java.lang.Integer, android.support.v7.widget.RecyclerView$ViewHolder> r4 = r4.holderMap
            int r0 = r3.f35186s
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r4 = r4.get(r0)
            com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter$VideoHolder r4 = (com.one.cucumber.p292ui.video.ShortVideoSecondLevelAdapter.VideoHolder) r4
            if (r4 == 0) goto L79
            com.one.cucumber.ui.video.TikTokGestureView r0 = r4.f35109e
            if (r0 == 0) goto L79
            com.one.cucumber.ui.video.TikTokGestureView r4 = r4.f35109e
            r0 = 8
            r4.setVisibility(r0)
            goto L79
        L64:
            android.os.Handler r4 = new android.os.Handler
            r4.<init>()
            com.one.cucumber.ui.video.ShortVideoSecondLevelFragment$19 r0 = new com.one.cucumber.ui.video.ShortVideoSecondLevelFragment$19
            r0.<init>()
            r1 = 300(0x12c, double:1.48E-321)
            r4.postDelayed(r0, r1)
            goto L79
        L74:
            android.view.ViewGroup r4 = r3.f35142D
            r4.setVisibility(r5)
        L79:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p292ui.video.ShortVideoSecondLevelFragment.m37377a(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    public String m37376a(AddressBean addressBean) {
        if (addressBean == null) {
            return "";
        }
        String _$240p = addressBean.get_$240P();
        String _$360p = addressBean.get_$360P();
        String _$480p = addressBean.get_$480P();
        String _$720p = addressBean.get_$720P();
        String _$1080p = addressBean.get_$1080P();
        return !TextUtils.isEmpty(_$360p) ? _$360p : !TextUtils.isEmpty(_$480p) ? _$480p : !TextUtils.isEmpty(_$720p) ? _$720p : !TextUtils.isEmpty(_$240p) ? _$240p : !TextUtils.isEmpty(_$1080p) ? _$1080p : "";
    }

    /* renamed from: a */
    public static void m37379a(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        m37364b(this.f35180l, this.f35181m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35138r > 1000) {
            f35138r = currentTimeMillis;
            this.f35180l = 1;
            this.f35149K = this.f35152N;
            this.f35147I = this.f35151M;
            ShortVideoPlayer shortVideoPlayer = this.f35165a;
            if (shortVideoPlayer != null) {
                shortVideoPlayer.release();
            }
            m37364b(this.f35180l, this.f35181m);
        }
    }

    /* renamed from: b */
    public void m37364b(int i, int i2) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        int i3 = this.f35147I;
        if (i3 != 0) {
            C8940b.m41306a(i3 == 1 ? C8915i.f29295dE : C8915i.f29294dD, ShortVideoBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41253a(new RequestCallback<ShortVideoBean>() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.4
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<ShortVideoBean> baseModel2, boolean z) {
                    if (ShortVideoSecondLevelFragment.this.f35180l == 1 && baseModel2.dataList.size() <= 0) {
                        ShortVideoSecondLevelFragment.this.f35183o.showEmpty(C8607R.C8609drawable.no_get, C8607R.string.txt_empty_mov, C8607R.string.txt_restart_player);
                    }
                    ShortVideoSecondLevelFragment.this.f35183o.showLoadSuccess();
                    if (baseModel2.dataList.size() > 0) {
                        if (ShortVideoSecondLevelFragment.this.f35180l == 1) {
                            ShortVideoSecondLevelFragment.this.f35177h.clear();
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i4 = 0; i4 < baseModel2.dataList.size(); i4++) {
                            MyVideoBean myVideoBean = new MyVideoBean();
                            AddressBean addressBean = new AddressBean();
                            addressBean.set_$480P(baseModel2.dataList.get(i4).getVideo());
                            myVideoBean.setAddress(addressBean);
                            myVideoBean.setCover(baseModel2.dataList.get(i4).getCover());
                            myVideoBean.setMovDesc(baseModel2.dataList.get(i4).getMovDesc());
                            myVideoBean.setMovName(baseModel2.dataList.get(i4).getMovName());
                            myVideoBean.setMovId(baseModel2.dataList.get(i4).getId());
                            myVideoBean.setFavorCnt(baseModel2.dataList.get(i4).getFavorCnt());
                            myVideoBean.setCommentCnt(baseModel2.dataList.get(i4).getCommentCnt());
                            arrayList.add(myVideoBean);
                        }
                        ShortVideoSecondLevelFragment.this.f35177h.addAll(arrayList);
                        ShortVideoSecondLevelFragment.this.f35178i.notifyDataSetChanged();
                        if (ShortVideoSecondLevelFragment.this.f35180l == 1) {
                            ShortVideoSecondLevelFragment.this.f35186s = 0;
                            ShortVideoSecondLevelFragment.this.f35176g.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ShortVideoSecondLevelFragment.this.f35183o.showLoadSuccess();
                                    ShortVideoSecondLevelFragment.this.m37383a(ShortVideoSecondLevelFragment.this.f35186s);
                                }
                            }, 1000L);
                        }
                        ShortVideoSecondLevelFragment.m37327r(ShortVideoSecondLevelFragment.this);
                        ShortVideoSecondLevelFragment.this.f35187t = false;
                    }
                    if (baseModel2.dataList.size() < ShortVideoSecondLevelFragment.this.f35148J) {
                        ShortVideoSecondLevelFragment.this.f35149K = true;
                        C10624ag.m36660a("PAPATTTT", "触发没有更多");
                        ShortVideoSecondLevelFragment.this.f35185q.setVisibility(0);
                        ShortVideoSecondLevelFragment.this.f35182n.mo33334n(true);
                        ShortVideoSecondLevelFragment.this.f35182n.mo33358e(50.0f);
                        ShortVideoSecondLevelFragment.this.f35182n.mo33355f();
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(Throwable th) {
                    super.onFail(th);
                    if (ShortVideoSecondLevelFragment.this.f35180l != 1) {
                        return;
                    }
                    if (!C4450b.m55742c(ShortVideoSecondLevelFragment.this.mContext)) {
                        ShortVideoSecondLevelFragment.this.f35183o.showNetError();
                    } else {
                        ShortVideoSecondLevelFragment.this.f35183o.showEmpty(C8607R.C8609drawable.no_get, C8607R.string.txt_empty_mov, C8607R.string.txt_restart_player);
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    ShortVideoSecondLevelFragment.this.f35182n.mo33366c();
                    ShortVideoSecondLevelFragment.this.f35182n.mo33363d();
                }
            });
        } else if (l != null && !TextUtils.isEmpty(l.getMyInviteCode())) {
            C8940b.m41306a(TextUtils.equals(l.getMyInviteCode(), this.f35189v) ? C8915i.f29317da : C8915i.f29263cZ, MyVideoBean.class).m41250a("inviteCode", this.f35189v).m41250a("type", (Object) 3).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, (Object) 9).m41253a(new RequestCallback<MyVideoBean>() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.5
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<MyVideoBean> baseModel2, boolean z) {
                    if (ShortVideoSecondLevelFragment.this.f35180l == 1 && baseModel2.dataList.size() <= 0) {
                        ShortVideoSecondLevelFragment.this.f35183o.showEmpty(C8607R.C8609drawable.no_get, C8607R.string.txt_empty_mov, C8607R.string.txt_restart_player);
                    }
                    ShortVideoSecondLevelFragment.this.f35183o.showLoadSuccess();
                    if (baseModel2.dataList.size() > 0) {
                        ShortVideoSecondLevelFragment.this.f35177h.addAll(baseModel2.dataList);
                        ShortVideoSecondLevelFragment.this.f35178i.notifyDataSetChanged();
                        if (ShortVideoSecondLevelFragment.this.f35180l == 1) {
                            ShortVideoSecondLevelFragment.this.f35186s = 0;
                            ShortVideoSecondLevelFragment.this.f35176g.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ShortVideoSecondLevelFragment.this.m37383a(ShortVideoSecondLevelFragment.this.f35186s);
                                }
                            }, 500L);
                        }
                        ShortVideoSecondLevelFragment.m37327r(ShortVideoSecondLevelFragment.this);
                        ShortVideoSecondLevelFragment.this.f35187t = false;
                    }
                    if (baseModel2.dataList.size() < ShortVideoSecondLevelFragment.this.f35148J) {
                        ShortVideoSecondLevelFragment.this.f35149K = true;
                        ShortVideoSecondLevelFragment.this.f35185q.setVisibility(0);
                        ShortVideoSecondLevelFragment.this.f35182n.mo33334n(true);
                        ShortVideoSecondLevelFragment.this.f35182n.mo33358e(50.0f);
                        ShortVideoSecondLevelFragment.this.f35182n.mo33355f();
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<MyVideoBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    if (ShortVideoSecondLevelFragment.this.f35180l != 1) {
                        return;
                    }
                    if (!C4450b.m55742c(ShortVideoSecondLevelFragment.this.mContext)) {
                        ShortVideoSecondLevelFragment.this.f35183o.showNetError();
                    } else {
                        ShortVideoSecondLevelFragment.this.f35183o.showEmpty(C8607R.C8609drawable.no_get, C8607R.string.txt_empty_mov, C8607R.string.txt_restart_player);
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    ShortVideoSecondLevelFragment.this.f35182n.mo33366c();
                    ShortVideoSecondLevelFragment.this.f35182n.mo33363d();
                }
            });
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        TimerService.m40384a(TimerService.C9333a.f30989c);
        TimerService.m40384a(TimerService.C9333a.f30990d);
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
        View childAt = this.f35176g.getChildAt(0);
        if (childAt != null && childAt.getTag() != null && this.f35177h.size() > 0) {
            m37379a(this.f35165a);
            ((ShortVideoSecondLevelAdapter.VideoHolder) childAt.getTag()).f35106b.addView(this.f35165a, 0);
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.6
                @Override // java.lang.Runnable
                public void run() {
                    if (ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s)) != null) {
                        ShortVideoSecondLevelAdapter.VideoHolder videoHolder = (ShortVideoSecondLevelAdapter.VideoHolder) ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s));
                        if (videoHolder.f35108d != null) {
                            videoHolder.f35108d.setVisibility(8);
                        }
                    }
                }
            }, 500L);
            if (this.f35165a.getDuration() / 1000 > 60) {
                this.f35141C.setVisibility(0);
                this.f35165a.getCurrentProgressBar().setVisibility(0);
                return;
            }
            this.f35141C.setVisibility(8);
            this.f35165a.getCurrentProgressBar().setVisibility(8);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        m37366b();
    }

    /* renamed from: b */
    public void m37366b() {
        ShortVideoPlayer shortVideoPlayer = this.f35165a;
        if (shortVideoPlayer != null && shortVideoPlayer.getCurrentPlayer() != null) {
            C10624ag.m36660a("DDDDDDDDDDDDD1", "pausePlayer,mVideoPlayer.getCurrentPlayer().isPlaying()=" + this.f35165a.getCurrentPlayer().isPlaying());
            ShortVideoPlayer shortVideoPlayer2 = this.f35165a;
            if (shortVideoPlayer2 != null && shortVideoPlayer2.getCurrentPlayer().isPlaying()) {
                C10624ag.m36660a("DDDDDDDDDDDDD1", "pausePlayer,常规暂停触发");
                this.f35165a.getCurrentPlayer().onVideoPause();
                this.f35156R = true;
            } else if (this.f35165a.getCurrentPlayer().getCurrentState() == 0 || this.f35165a.getCurrentPlayer().getCurrentState() == 1) {
                C10624ag.m36660a("DDDDDDDDDDDDD1", "onPause()Ad1,播放器没有缓存好就触发退到后台onPause");
                this.f35157S = true;
                this.f35165a.getCurrentPlayer().setStartAfterPrepared(false);
            } else if (this.f35165a.getCurrentState() == 3) {
                C10624ag.m36660a("DDDDDDDDDDDDD1", "onPause()Ad2,跳转进度条后还在缓冲就按home或者跳转登录页面的缓冲成功后不播放的处理");
                this.f35157S = true;
                this.f35165a.getCurrentPlayer().onVideoPause();
            }
        }
    }

    /* renamed from: c */
    public void m37358c() {
        ShortVideoSecondLevelAdapter.VideoHolder videoHolder;
        ShortVideoSecondLevelAdapter.VideoHolder videoHolder2;
        if (this.f35165a != null) {
            if (this.f35157S && !this.f35158T) {
                C10624ag.m36660a("DDDDDDDDDDDDD1", "播放器没有缓存好就触发退到后台onResume");
                this.f35157S = false;
                this.f35165a.getCurrentPlayer().setStartAfterPrepared(true);
                this.f35165a.m35970b();
            }
            if (this.f35156R && !this.f35158T) {
                C10624ag.m36660a("DDDDDDDDDDDDD1", "resumePlayer");
                ((ImageView) this.f35165a.getCurrentPlayer().getStartButton()).callOnClick();
                this.f35156R = false;
            }
            if (this.f35150L) {
                int size = this.f35177h.size();
                int i = this.f35186s;
                if (size > i && !(C8944c.m41282b(this.f35177h.get(i).getId()) == null && C8943b.m41290b(this.f35177h.get(this.f35186s).getId()) == null)) {
                    C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理");
                    ShortVideoPlayer shortVideoPlayer = this.f35165a;
                    if (shortVideoPlayer != null && shortVideoPlayer.isPause()) {
                        if (!(this.f35178i.holderMap == null || this.f35178i.holderMap.get(Integer.valueOf(this.f35186s)) == null || (videoHolder2 = (ShortVideoSecondLevelAdapter.VideoHolder) this.f35178i.holderMap.get(Integer.valueOf(this.f35186s))) == null || videoHolder2.f35092L == null || videoHolder2.f35092L.getVisibility() != 0)) {
                            C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理1");
                            videoHolder2.f35092L.setVisibility(8);
                            this.f35150L = false;
                            if (!(videoHolder2 == null || videoHolder2.f35108d == null)) {
                                videoHolder2.f35108d.setVisibility(8);
                            }
                        }
                        C10624ag.m36660a("ZZZZZZZZ", "短视频触发了热点视频的观看处理2");
                        this.f35165a.onVideoResume();
                    }
                }
            }
            if ((this.f35178i.holderMap == null || this.f35178i.holderMap.get(Integer.valueOf(this.f35186s)) != null) && (videoHolder = (ShortVideoSecondLevelAdapter.VideoHolder) this.f35178i.holderMap.get(Integer.valueOf(this.f35186s))) != null && videoHolder.f35130z != null && videoHolder.f35130z.getVisibility() == 0) {
                m37346e();
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        m37358c();
    }

    /* renamed from: a */
    private void m37381a(final int i, final String str, final String str2, final int i2) {
        C8940b.m41306a(C8915i.f29105A, VideoRemainPlayCntBean.class).m41250a("movId", Integer.valueOf(i)).m41250a("version", C17318i.f55063l).m41253a(new RequestCallback<VideoRemainPlayCntBean>() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            @SuppressLint({"SetTextI18n"})
            public void onSuccess(BaseModel2<VideoRemainPlayCntBean> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    ShortVideoSecondLevelFragment.this.f35145G = baseModel2.dataList.get(0);
                    ShortVideoSecondLevelFragment.this.f35145G.setMovId(i);
                    ShortVideoSecondLevelFragment.this.f35145G.setMovName(str);
                    ShortVideoSecondLevelFragment.this.f35145G.setPlayUrl(str2);
                    if (ShortVideoSecondLevelFragment.this.f35178i != null) {
                        ShortVideoSecondLevelFragment.this.f35178i.setCurrentVideoBean(ShortVideoSecondLevelFragment.this.f35145G);
                    }
                    UserInfoBean l = C10633an.m36595a().m36558l();
                    if (ShortVideoSecondLevelFragment.this.f35177h.size() > 0 && ShortVideoSecondLevelFragment.this.f35177h.get(i2) != null) {
                        try {
                            ShortVideoSecondLevelFragment.this.f35165a.setPlayUrl(ShortVideoSecondLevelFragment.this.f35145G.getAddress());
                            C10833i.m35643a().m35642a(ShortVideoSecondLevelFragment.this.f35165a, ShortVideoSecondLevelFragment.this.f35145G, l);
                        } catch (PlayPermissionNotInitException e) {
                            e.printStackTrace();
                        }
                        if (ShortVideoSecondLevelFragment.this.f35145G.getRemainPlayCnt() == 0) {
                            C8961a.m41243a().m41238c(C8964d.f29585c);
                        }
                        ((MyVideoBean) ShortVideoSecondLevelFragment.this.f35177h.get(i2)).setAttentionStatus(ShortVideoSecondLevelFragment.this.f35145G.getAttenStatus());
                        if (ShortVideoSecondLevelFragment.this.f35178i != null) {
                            ShortVideoSecondLevelFragment.this.f35178i.setPayMovInfo(ShortVideoSecondLevelFragment.this.f35145G);
                        }
                        if (ShortVideoSecondLevelFragment.this.f35145G.getAttenStatus() >= 1) {
                            if (ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s)) != null) {
                                ShortVideoSecondLevelAdapter.VideoHolder videoHolder = (ShortVideoSecondLevelAdapter.VideoHolder) ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s));
                                if (!(videoHolder == null || videoHolder.f35123s == null)) {
                                    if (ShortVideoSecondLevelFragment.this.f35145G.getAttenStatus() >= 1) {
                                        videoHolder.f35123s.setImageResource(C8607R.C8609drawable.folloing_success);
                                        videoHolder.f35123s.setEnabled(false);
                                    } else {
                                        videoHolder.f35123s.setImageResource(C8607R.C8609drawable.follow_video);
                                    }
                                }
                            } else {
                                return;
                            }
                        }
                        if (ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s)) != null) {
                            ShortVideoSecondLevelAdapter.VideoHolder videoHolder2 = (ShortVideoSecondLevelAdapter.VideoHolder) ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s));
                            if (!(videoHolder2 == null || videoHolder2.f35118n == null || videoHolder2.f35114j == null)) {
                                if (!TextUtils.isEmpty(ShortVideoSecondLevelFragment.this.f35145G.getUploadUserIcon())) {
                                    C8930b.m41342a(videoHolder2.f35118n, ShortVideoSecondLevelFragment.this.f35145G.getUploadUserIcon());
                                }
                                if (!TextUtils.isEmpty(ShortVideoSecondLevelFragment.this.f35145G.getUploadUserName())) {
                                    C10624ag.m36660a("ZZZQQD", "mov/browse2,mCurrentVideoBean.getUploadUserName() =" + ShortVideoSecondLevelFragment.this.f35145G.getUploadUserName());
                                    TextView textView = videoHolder2.f35114j;
                                    textView.setText("@" + ShortVideoSecondLevelFragment.this.f35145G.getUploadUserName());
                                }
                            }
                            if (!(videoHolder2 == null || videoHolder2.f35112h == null || videoHolder2.f35113i == null || ShortVideoSecondLevelFragment.this.f35145G == null)) {
                                if (ShortVideoSecondLevelFragment.this.f35145G.getIsOriginal() == 1) {
                                    TextView textView2 = videoHolder2.f35112h;
                                    textView2.setText(VideoTagView.f37751a + ShortVideoSecondLevelFragment.this.f35145G.getMovName());
                                    videoHolder2.f35113i.setVisibility(0);
                                } else {
                                    videoHolder2.f35112h.setText(ShortVideoSecondLevelFragment.this.f35145G.getMovName());
                                    videoHolder2.f35113i.setVisibility(8);
                                }
                            }
                            if (!(videoHolder2 == null || videoHolder2.f35100T == null || ShortVideoSecondLevelFragment.this.f35145G == null)) {
                                videoHolder2.f35100T.setAdapter(new C8780h(ShortVideoSecondLevelFragment.this.getContext(), ShortVideoSecondLevelFragment.this.f35145G.getTags()));
                                if (ShortVideoSecondLevelFragment.this.f35145G.getTags() == null || ShortVideoSecondLevelFragment.this.f35145G.getTags().size() <= 0) {
                                    videoHolder2.f35100T.setVisibility(8);
                                } else {
                                    videoHolder2.f35100T.setVisibility(0);
                                }
                            }
                            if (!(videoHolder2 == null || videoHolder2.f35115k == null)) {
                                videoHolder2.f35115k.m35134a(ShortVideoSecondLevelFragment.this.f35145G);
                                videoHolder2.f35115k.setVisibility(0);
                            }
                            if (ShortVideoSecondLevelFragment.this.f35147I != 0 && videoHolder2 != null && videoHolder2.f35121q != null) {
                                if (ShortVideoSecondLevelFragment.this.f35145G.isHasFavor()) {
                                    videoHolder2.f35121q.setImageResource(C8607R.C8609drawable.like_video_selected);
                                } else {
                                    videoHolder2.f35121q.setImageResource(C8607R.C8609drawable.like_video);
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<VideoRemainPlayCntBean> baseModel2, Throwable th) {
                ShortVideoSecondLevelAdapter.VideoHolder videoHolder;
                super.onFail(baseModel2, th);
                ShortVideoSecondLevelFragment.this.f35165a.f36449L = 0L;
                ShortVideoSecondLevelFragment.this.f35153O = true;
                if ((ShortVideoSecondLevelFragment.this.f35178i.holderMap == null || ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s)) != null) && (videoHolder = (ShortVideoSecondLevelAdapter.VideoHolder) ShortVideoSecondLevelFragment.this.f35178i.holderMap.get(Integer.valueOf(ShortVideoSecondLevelFragment.this.f35186s))) != null && videoHolder.f35098R != null) {
                    ShortVideoSecondLevelFragment.this.f35165a.onVideoPause();
                    videoHolder.f35098R.setVisibility(0);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: d */
    public void m37351d() {
        C10624ag.m36660a("PAPATTTTT", "提前加载更多,mCurrentPlayerPosition%10=" + (this.f35186s % 10) + ",pageNo*10-mCurrentPlayerPosition=" + (((this.f35180l - 1) * 10) - this.f35186s) + "");
        int i = this.f35186s;
        if (i % 10 >= 6) {
            int i2 = this.f35180l;
            if (((i2 - 1) * 10) - i < 10 && !this.f35187t) {
                this.f35187t = true;
                m37364b(i2, this.f35181m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m37365b(final int i) {
        BottomSheetDialog bottomSheetDialog;
        if (i != this.f35173ah || (bottomSheetDialog = this.f35172ag) == null || bottomSheetDialog.isShowing()) {
            this.f35170ae = false;
            this.f35173ah = i;
            final View inflate = LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.pop_layout_coment, (ViewGroup) null);
            inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, (((WindowManager) getActivity().getSystemService("window")).getDefaultDisplay().getHeight() / 3) * 2));
            this.f35162X = (SmartRefreshLayout) inflate.findViewById(C8607R.C8610id.refreshLayout);
            this.f35162X.mo33364c(false);
            this.f35162X.mo33331q(false);
            this.f35172ag = new BottomSheetDialog(this.mContext, C8607R.style.BottomSheetDialog);
            this.f35172ag.setContentView(inflate);
            this.f35172ag.setCanceledOnTouchOutside(true);
            this.f35172ag.getWindow().setDimAmount(0.0f);
            this.f35172ag.show();
            this.f35160V = new ArrayList();
            final RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C8607R.C8610id.recyclerview_comment_index);
            recyclerView.setNestedScrollingEnabled(true);
            this.f35167ab = (TextView) inflate.findViewById(C8607R.C8610id.tv_title);
            this.f35169ad = (LinearLayout) inflate.findViewById(C8607R.C8610id.ll_input);
            this.f35168ac = (TextView) inflate.findViewById(C8607R.C8610id.tv_input);
            ((ImageView) inflate.findViewById(C8607R.C8610id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.-$$Lambda$ShortVideoSecondLevelFragment$YCOE6WxEUnY1VC9_CHvVUhPJvUs
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShortVideoSecondLevelFragment.this.m37363b(view);
                }
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
            this.f35188u = Gloading.getDefault().wrap(this.f35162X).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.8
                @Override // java.lang.Runnable
                public void run() {
                    ShortVideoSecondLevelFragment.this.m37356c(i, -1);
                }
            });
            this.f35188u.showLoading();
            inflate.post(new Runnable() { // from class: com.one.cucumber.ui.video.-$$Lambda$ShortVideoSecondLevelFragment$RJteYx0Mqhz_oRzZBYm694ZGLUA
                @Override // java.lang.Runnable
                public final void run() {
                    ShortVideoSecondLevelFragment.this.m37378a(inflate, recyclerView, i);
                }
            });
            this.f35169ad.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C10537c.m36867b(ShortVideoSecondLevelFragment.this.mContext)) {
                        if (ShortVideoSecondLevelFragment.this.f35159U == null) {
                            ShortVideoSecondLevelFragment.this.f35159U = VideoCommentInputDialogDouyinFragment.m40046a(i, "", true, 0, 0);
                            ShortVideoSecondLevelFragment.this.f35159U.setTargetFragment(ShortVideoSecondLevelFragment.this, 224);
                        }
                        ShortVideoSecondLevelFragment.this.f35159U.m40038a(true);
                        if (ShortVideoSecondLevelFragment.this.getFragmentManager() != null) {
                            ShortVideoSecondLevelFragment.this.f35159U.show(ShortVideoSecondLevelFragment.this.getFragmentManager(), ShortVideoSecondLevelFragment.this.TAG);
                        }
                    }
                }
            });
            return;
        }
        this.f35172ag.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m37363b(View view) {
        this.f35172ag.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m37378a(View view, RecyclerView recyclerView, final int i) {
        this.f35161W = new VideoCommentAdapterDouyin(this.mContext, C8607R.C8611layout.item_video_comment_index, getChildFragmentManager(), (int) (C10714r.m36115a() - view.getHeight()), recyclerView, C10633an.m36595a().m36558l(), null, null, null);
        recyclerView.setAdapter(this.f35161W);
        m37356c(i, -1);
        this.f35162X.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.video.-$$Lambda$ShortVideoSecondLevelFragment$PlMNKTwvUzVEktLqP_Eoup4Byig
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                ShortVideoSecondLevelFragment.this.m37382a(i, jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m37382a(int i, AbstractC11536j jVar) {
        if (this.f35161W.getData().size() > 0) {
            this.f35170ae = true;
            m37356c(i, this.f35161W.getData().get(this.f35161W.getItemCount() - 1).getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37356c(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29134aC, 3);
        cucumberParams.addParameter("movId", Integer.valueOf(i));
        cucumberParams.addParameter("maxId", Integer.valueOf(i2));
        cucumberParams.addParameter("channel", 3);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 222, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.10
        }.getType()));
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        ShortVideoSecondLevelAdapter.VideoHolder videoHolder;
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 222) {
            ArrayList arrayList = (ArrayList) baseModel.obj;
            if (arrayList != null && arrayList.size() != 0) {
                if (!this.f35170ae) {
                    m37359b(baseModel.result);
                    this.f35162X.mo33368b(true);
                }
                this.f35160V.addAll(arrayList);
                this.f35161W.addData((Collection) arrayList);
                this.f35188u.showLoadSuccess();
            } else if (this.f35170ae) {
                this.f35162X.mo33363d();
            } else {
                this.f35188u.showEmpty(C8607R.C8609drawable.icon_comment_empty, C8607R.string.comment_empty);
                this.f35162X.mo33368b(false);
            }
        } else if (i == 224) {
            String str = baseModel.data;
            if (str != null) {
                this.f35188u.showLoadSuccess();
                m37368a(str);
            }
            ShortVideoSecondLevelAdapter shortVideoSecondLevelAdapter = this.f35178i;
            if ((shortVideoSecondLevelAdapter == null || shortVideoSecondLevelAdapter.holderMap == null || this.f35178i.holderMap.get(Integer.valueOf(this.f35186s)) != null) && (videoHolder = (ShortVideoSecondLevelAdapter.VideoHolder) this.f35178i.holderMap.get(Integer.valueOf(this.f35186s))) != null && videoHolder.f35123s != null) {
                TextView textView = videoHolder.f35116l;
                textView.setText(C10724x.m35986e(this.f35178i.mCurrentMyVideoBean.getCommentCnt() + 1) + "");
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        C10650ay.m36467a(((BaseModel) message.obj).msg);
        if (message.what == 222) {
            this.f35188u.showNetError();
        }
        return super.handleResponseError(message);
    }

    /* renamed from: a */
    private void m37368a(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m37357c(Integer.valueOf(jsonReader.nextString()).intValue());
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
    private void m37359b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("dataExt");
            this.f35163Y = jSONObject.getInt("cnt");
            this.f35164Z = jSONObject.getInt("switch_discuz_show");
            this.f35166aa = jSONObject.getInt("switch_discuz_talk");
            TextView textView = this.f35167ab;
            textView.setText(C10724x.m35986e(this.f35163Y) + this.mContext.getString(C8607R.string.comment));
            m37338h();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: h */
    private void m37338h() {
        if (this.f35164Z == 0) {
            this.f35169ad.setVisibility(8);
        } else {
            this.f35169ad.setVisibility(0);
            if (this.f35166aa == 0) {
                this.f35169ad.setVisibility(8);
            } else {
                this.f35169ad.setVisibility(0);
            }
        }
        this.f35161W.m41670a(this.f35166aa);
    }

    /* renamed from: c */
    private void m37357c(int i) {
        C10650ay.m36468a(this.mContext, this.mContext.getString(C8607R.string.comment_input_sucess_message), 1);
        this.f35163Y++;
        this.f35167ab.setText(C10724x.m35986e(this.f35163Y) + this.mContext.getString(C8607R.string.comment));
        CommentListBean commentListBean = this.f35161W.getData().get(0);
        commentListBean.setStrTime(this.mContext.getString(C8607R.string.comment_content_message_state_two));
        commentListBean.setId(i);
        this.f35161W.getData().set(0, commentListBean);
        this.f35161W.refreshNotifyItemChanged(0);
    }

    /* renamed from: c */
    private void m37352c(String str) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null && l.getIsExpired() == 1) {
            this.f35161W.addData(this.f35171af, (int) m37367a(str, l));
        }
        m37347d(str);
    }

    /* renamed from: d */
    private void m37347d(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29137aF);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", this.f35173ah);
            jSONObject.put("msg", str);
            jSONObject.put("channel", CommentChannel.SHORT_VIDEO.getType());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 224, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelFragment.11
        }.getType()));
    }

    /* renamed from: a */
    private CommentListBean m37367a(String str, UserInfoBean userInfoBean) {
        CommentListBean commentListBean = new CommentListBean();
        if (userInfoBean.getAliasName() != null) {
            commentListBean.setNickName(userInfoBean.getAliasName());
        } else if (userInfoBean.getName() != null) {
            commentListBean.setNickName(userInfoBean.getName());
        } else {
            commentListBean.setNickName(C10680c.m36297e(userInfoBean.getPhone()));
        }
        commentListBean.setSex(userInfoBean.getGender());
        commentListBean.setMsg(str);
        commentListBean.setStrUpCnt("0");
        commentListBean.setUpCnt(0);
        commentListBean.setStrTime(getString(C8607R.string.comment_content_message_state_one));
        commentListBean.setSecondId(0);
        commentListBean.setIcon(userInfoBean.getIcon());
        commentListBean.setVipLogo(userInfoBean.getVipLogo());
        commentListBean.setIsExpired(userInfoBean.getIsExpired());
        MyVideoBean myVideoBean = this.f35146H;
        if (myVideoBean != null && !TextUtils.isEmpty(myVideoBean.getUploadInviteCode())) {
            commentListBean.setHasAuthor(this.f35146H.getUploadInviteCode().equals(userInfoBean.getMyInviteCode()));
        }
        return commentListBean;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 224 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            m37352c(extras.getString("comment_text"));
        }
    }

    public void onEventMainThread(PayMovSuccessRefreshEvent payMovSuccessRefreshEvent) {
        if (payMovSuccessRefreshEvent.mState == 3) {
            m37383a(this.f35186s);
        }
    }

    /* renamed from: e */
    public void m37346e() {
        if (this.f35178i.holderMap == null || this.f35178i.holderMap.get(Integer.valueOf(this.f35186s)) != null || this.f35145G != null) {
            ShortVideoSecondLevelAdapter.VideoHolder videoHolder = (ShortVideoSecondLevelAdapter.VideoHolder) this.f35178i.holderMap.get(Integer.valueOf(this.f35186s));
            if (!(videoHolder == null || videoHolder.f35130z == null)) {
                videoHolder.f35130z.setVisibility(0);
            }
            UserInfoBean l = C10633an.m36595a().m36558l();
            TextView textView = videoHolder.f35081A;
            textView.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35990c(this.f35145G.getVipPrice()) + "", this.mContext.getResources().getString(C8607R.string.vip_discount_price)));
            TextView textView2 = videoHolder.f35082B;
            textView2.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35990c(this.f35145G.getOrignalPrice()) + "", this.mContext.getResources().getString(C8607R.string.original_price)));
            if (l == null || l.getIsExpired() != 1) {
                videoHolder.f35084D.setVisibility(0);
                videoHolder.f35085E.setVisibility(0);
                videoHolder.f35083C.setBackground(getResources().getDrawable(C8607R.C8609drawable.shape_30_transparent_theme));
                videoHolder.f35083C.setTextColor(getResources().getColor(C8607R.color.theme));
                return;
            }
            videoHolder.f35082B.getPaint().setFlags(16);
            videoHolder.f35084D.setVisibility(8);
            videoHolder.f35085E.setVisibility(8);
            videoHolder.f35083C.setBackground(getResources().getDrawable(C8607R.C8609drawable.shape_30_theme));
            videoHolder.f35083C.setTextColor(getResources().getColor(C8607R.color.title));
        }
    }
}
