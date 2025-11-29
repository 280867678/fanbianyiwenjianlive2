package com.one.cucumber.p292ui.video;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.animation.LinearOutSlowInInterpolator;
import android.support.p019v4.widget.NestedScrollView;
import android.support.p022v7.widget.CardView;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.JsonReader;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.asha.vrlib.AbstractC3307c;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.p099b.C3287a;
import com.asha.vrlib.p099b.C3298i;
import com.blankj.utilcode.util.C3607a;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.danikula.videocache.C4462i;
import com.google.android.exoplayer2.C6240h;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.VideoCommentAdapter;
import com.one.cucumber.adapter.VideoGuessLikeAdapte;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.CommonCount;
import com.one.cucumber.entity.DownloadMove;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.GirlBean;
import com.one.cucumber.entity.Guess;
import com.one.cucumber.entity.PlayValidateBean;
import com.one.cucumber.entity.SwitchVideoModel;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.entity.download.PayMovieLengthInfo;
import com.one.cucumber.entity.event.ChangeZanStateEvent;
import com.one.cucumber.entity.event.GameMoneyDialogDismissEvent;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.entity.event.PayMovSuccessRefreshEvent;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshAttentionRedPointEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.event.ReleaseShortVideoStateEvent;
import com.one.cucumber.entity.event.ShareEvent;
import com.one.cucumber.entity.event.VideoDownloadEvent;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.entity.type.CommentChannel;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.p284b.C8942a;
import com.one.cucumber.p282e.p284b.C8943b;
import com.one.cucumber.p282e.p284b.C8944c;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8985a;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.comment.VideoCommentInputDialogFragment;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.p292ui.mine.C9989d;
import com.one.cucumber.p292ui.mine.FeedbackActivity;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.video.p297a.C10533a;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10632am;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10676ba;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10709n;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.WaveView;
import com.one.cucumber.video.C10833i;
import com.one.cucumber.video.HeadVideoPlayer;
import com.one.cucumber.video.PlayPermissionNotInitException;
import com.one.cucumber.video.VideoFragment;
import com.one.cucumber.video.VideoPlayer;
import com.one.cucumber.video.p302b.C10818a;
import com.one.cucumber.video.p303c.C10820a;
import com.one.cucumber.widget.BriefIntroductionDialog;
import com.one.cucumber.widget.C10987aa;
import com.one.cucumber.widget.C11019c;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.C11084p;
import com.one.cucumber.widget.GameDialog;
import com.one.cucumber.widget.GridItemDecoration;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
import com.shuyu.gsyvideoplayer.C11665e;
import com.shuyu.gsyvideoplayer.p322a.C11633a;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11649f;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11650g;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.wilbur.clingdemo.C16598b;
import com.wilbur.clingdemo.p437b.C16609c;
import com.youdao.sdk.p449a.C17318i;
import de.greenrobot.event.EventBus;
import de.hdodenhof.circleimageview.CircleImageView;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jaygoo.library.m3u8downloader.C18702e;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.common.util.DensityUtil;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.one.cucumber.ui.video.VideoPlayFragment */
/* loaded from: classes4.dex */
public class VideoPlayFragment extends VideoFragment<StandardGSYVideoPlayer> implements View.OnClickListener, AbstractC10552d {

    /* renamed from: A */
    public static final int f35426A = 224;

    /* renamed from: B */
    public static final int f35427B = 226;

    /* renamed from: C */
    public static final int f35428C = 227;

    /* renamed from: D */
    public static final int f35429D = 226;

    /* renamed from: X */
    public static final String f35430X = "DOWNLOAD";

    /* renamed from: Y */
    public static final String f35431Y = "FAVORITE";

    /* renamed from: Z */
    public static final String f35432Z = "SHARE";

    /* renamed from: ar */
    private static final int f35433ar = 99;

    /* renamed from: as */
    private static final int f35434as = 2;

    /* renamed from: at */
    private static final int f35435at = 13;

    /* renamed from: av */
    private static final int f35436av = 20;

    /* renamed from: cB */
    private static final String f35437cB = "          ";

    /* renamed from: ct */
    private static final String f35438ct = "  ·  ";

    /* renamed from: q */
    public static final int f35439q = 3;

    /* renamed from: r */
    public static final int f35440r = 4;

    /* renamed from: s */
    public static final int f35441s = 6;

    /* renamed from: t */
    public static final int f35442t = 7;

    /* renamed from: u */
    public static final int f35443u = 8;

    /* renamed from: v */
    public static final int f35444v = 9;

    /* renamed from: w */
    public static final int f35445w = 10;

    /* renamed from: x */
    public static final int f35446x = 14;

    /* renamed from: y */
    public static final int f35447y = 222;

    /* renamed from: z */
    public static final int f35448z = 228;

    /* renamed from: E */
    public boolean f35449E;

    /* renamed from: F */
    View f35450F;

    /* renamed from: G */
    RelativeLayout f35451G;

    /* renamed from: H */
    RelativeLayout f35452H;

    /* renamed from: I */
    RelativeLayout f35453I;

    /* renamed from: J */
    View f35454J;

    /* renamed from: K */
    View f35455K;

    /* renamed from: L */
    ImageView f35456L;

    /* renamed from: M */
    ImageView f35457M;

    /* renamed from: N */
    TextView f35458N;

    /* renamed from: O */
    TextView f35459O;

    /* renamed from: P */
    View f35460P;

    /* renamed from: Q */
    View f35461Q;

    /* renamed from: R */
    public BriefIntroductionDialog f35462R;

    /* renamed from: S */
    WaveView f35463S;

    /* renamed from: T */
    RelativeLayout f35464T;

    /* renamed from: U */
    TextView f35465U;

    /* renamed from: V */
    TextView f35466V;

    /* renamed from: W */
    LinearLayout f35467W;

    /* renamed from: a */
    NestedScrollView f35468a;

    /* renamed from: aA */
    private VideoDetail f35469aA;

    /* renamed from: aB */
    private UserInfoBean f35470aB;

    /* renamed from: aC */
    private int f35471aC;

    /* renamed from: aD */
    private String f35472aD;

    /* renamed from: aE */
    private String f35473aE;

    /* renamed from: aF */
    private long f35474aF;

    /* renamed from: aG */
    private VideoCommentAdapter f35475aG;

    /* renamed from: aH */
    private RecyclerView f35476aH;

    /* renamed from: aI */
    private int f35477aI;

    /* renamed from: aJ */
    private int f35478aJ;

    /* renamed from: aK */
    private long f35479aK;

    /* renamed from: aL */
    private SeekBar f35480aL;

    /* renamed from: aM */
    private boolean f35481aM;

    /* renamed from: aN */
    private boolean f35482aN;

    /* renamed from: aO */
    private boolean f35483aO;

    /* renamed from: aP */
    private int f35484aP;

    /* renamed from: aQ */
    private boolean f35485aQ;

    /* renamed from: aR */
    private boolean f35486aR;

    /* renamed from: aT */
    private int f35488aT;

    /* renamed from: aU */
    private Dialog f35489aU;

    /* renamed from: aV */
    private boolean f35490aV;

    /* renamed from: aW */
    private boolean f35491aW;

    /* renamed from: aX */
    private boolean f35492aX;

    /* renamed from: aZ */
    private int f35494aZ;

    /* renamed from: aa */
    ImageView f35495aa;

    /* renamed from: ah */
    private TextView f35496ah;

    /* renamed from: ai */
    private TextView f35497ai;

    /* renamed from: aj */
    private ViewGroup f35498aj;

    /* renamed from: ak */
    private ImageView f35499ak;

    /* renamed from: al */
    private ImageView f35500al;

    /* renamed from: am */
    private LinearLayout f35501am;

    /* renamed from: an */
    private TextView f35502an;

    /* renamed from: ao */
    private TextView f35503ao;

    /* renamed from: ap */
    private VideoGuessLikeAdapte<Guess> f35504ap;

    /* renamed from: aw */
    private int f35507aw;

    /* renamed from: ax */
    private String f35508ax;

    /* renamed from: ay */
    private boolean f35509ay;

    /* renamed from: az */
    private boolean f35510az;

    /* renamed from: b */
    VideoPlayer f35511b;

    /* renamed from: bC */
    private boolean f35514bC;

    /* renamed from: bD */
    private boolean f35515bD;

    /* renamed from: bE */
    private int f35516bE;

    /* renamed from: bH */
    private int f35519bH;

    /* renamed from: bI */
    private long f35520bI;

    /* renamed from: bJ */
    private RelativeLayout f35521bJ;

    /* renamed from: bK */
    private CircleImageView f35522bK;

    /* renamed from: bL */
    private TextView f35523bL;

    /* renamed from: bM */
    private UserBadgeView f35524bM;

    /* renamed from: bN */
    private TextView f35525bN;

    /* renamed from: bO */
    private AttentionStateButton f35526bO;

    /* renamed from: bQ */
    private boolean f35528bQ;

    /* renamed from: bR */
    private boolean f35529bR;

    /* renamed from: bT */
    private boolean f35531bT;

    /* renamed from: bU */
    private boolean f35532bU;

    /* renamed from: bV */
    private C3408l f35533bV;

    /* renamed from: bX */
    private HeadVideoPlayer f35535bX;

    /* renamed from: bZ */
    private boolean f35537bZ;

    /* renamed from: ba */
    private int f35538ba;

    /* renamed from: bb */
    private AbstractC10556h f35539bb;

    /* renamed from: bd */
    private boolean f35541bd;

    /* renamed from: be */
    private Gloading.Holder f35542be;

    /* renamed from: bf */
    private boolean f35543bf;

    /* renamed from: bg */
    private int f35544bg;

    /* renamed from: bh */
    private int f35545bh;

    /* renamed from: bi */
    private long f35546bi;

    /* renamed from: bk */
    private LinearLayout f35548bk;

    /* renamed from: bl */
    private VideoCommentInputDialogFragment f35549bl;

    /* renamed from: bn */
    private TextView f35551bn;

    /* renamed from: bo */
    private RelativeLayout f35552bo;

    /* renamed from: bp */
    private ImageView f35553bp;

    /* renamed from: bq */
    private TextView f35554bq;

    /* renamed from: br */
    private TextView f35555br;

    /* renamed from: bs */
    private TextView f35556bs;

    /* renamed from: bt */
    private RelativeLayout f35557bt;

    /* renamed from: bu */
    private RelativeLayout f35558bu;

    /* renamed from: bv */
    private RelativeLayout f35559bv;

    /* renamed from: bw */
    private int f35560bw;

    /* renamed from: bx */
    private boolean f35561bx;

    /* renamed from: c */
    RecyclerView f35564c;

    /* renamed from: cA */
    private boolean f35565cA;

    /* renamed from: cC */
    private int f35566cC;

    /* renamed from: cD */
    private boolean f35567cD;

    /* renamed from: cE */
    private boolean f35568cE;

    /* renamed from: cF */
    private boolean f35569cF;

    /* renamed from: cG */
    private int f35570cG;

    /* renamed from: ca */
    private boolean f35572ca;

    /* renamed from: cb */
    private FansBean f35573cb;

    /* renamed from: cc */
    private int f35574cc;

    /* renamed from: cd */
    private TextView f35575cd;

    /* renamed from: ce */
    private VideoDetail f35576ce;

    /* renamed from: cf */
    private long f35577cf;

    /* renamed from: cg */
    private String f35578cg;

    /* renamed from: ch */
    private RecyclerView f35579ch;

    /* renamed from: ci */
    private BaseQuickAdapter<GameBean, BaseViewHolder> f35580ci;

    /* renamed from: cj */
    private boolean f35581cj;

    /* renamed from: ck */
    private boolean f35582ck;

    /* renamed from: cl */
    private boolean f35583cl;

    /* renamed from: cm */
    private ViewGroup f35584cm;

    /* renamed from: cn */
    private TextView f35585cn;

    /* renamed from: co */
    private ViewGroup f35586co;

    /* renamed from: cp */
    private C11633a f35587cp;

    /* renamed from: cq */
    private C10818a f35588cq;

    /* renamed from: cr */
    private boolean f35589cr;

    /* renamed from: cu */
    private boolean f35591cu;

    /* renamed from: cw */
    private ADBean f35593cw;

    /* renamed from: cy */
    private boolean f35595cy;

    /* renamed from: d */
    ImageView f35597d;

    /* renamed from: e */
    LinearLayout f35598e;

    /* renamed from: f */
    RelativeLayout f35599f;

    /* renamed from: g */
    RelativeLayout f35600g;

    /* renamed from: h */
    ImageView f35601h;

    /* renamed from: i */
    ImageView f35602i;

    /* renamed from: j */
    TextView f35603j;

    /* renamed from: k */
    RelativeLayout f35604k;

    /* renamed from: l */
    TextView f35605l;

    /* renamed from: m */
    TextView f35606m;

    /* renamed from: n */
    ImageView f35607n;

    /* renamed from: o */
    CardView f35608o;

    /* renamed from: p */
    String f35609p = "";

    /* renamed from: aq */
    private final int f35505aq = 4;

    /* renamed from: au */
    private final int f35506au = 3;

    /* renamed from: aS */
    private C17788a f35487aS = new C17788a();

    /* renamed from: aY */
    private C17788a f35493aY = new C17788a();

    /* renamed from: bc */
    private final int f35540bc = 120;

    /* renamed from: bj */
    private boolean f35547bj = true;

    /* renamed from: bm */
    private String f35550bm = "comment";

    /* renamed from: by */
    private int f35562by = 0;

    /* renamed from: bz */
    private List<CommentListBean> f35563bz = new ArrayList();

    /* renamed from: bA */
    private int f35512bA = 1;

    /* renamed from: bB */
    private int f35513bB = 1;

    /* renamed from: bF */
    private boolean f35517bF = true;

    /* renamed from: bG */
    private int f35518bG = 10;

    /* renamed from: bP */
    private int f35527bP = -1;

    /* renamed from: bS */
    private boolean f35530bS = false;

    /* renamed from: bW */
    private GLSurfaceView f35534bW = null;

    /* renamed from: bY */
    private final AddressBean f35536bY = null;

    /* renamed from: cs */
    private String f35590cs = "testPlayer";

    /* renamed from: cv */
    private ArrayList<Guess> f35592cv = new ArrayList<>();

    /* renamed from: cx */
    private boolean f35594cx = false;

    /* renamed from: cz */
    private boolean f35596cz = false;

    /* renamed from: cH */
    private boolean f35571cH = false;

    /* renamed from: a */
    public void m37126a(ADBean aDBean) {
    }

    @Override // com.one.cucumber.video.VideoFragment
    /* renamed from: h */
    public void mo35943h() {
    }

    /* renamed from: aA */
    static /* synthetic */ int m37109aA(VideoPlayFragment videoPlayFragment) {
        int i = videoPlayFragment.f35494aZ;
        videoPlayFragment.f35494aZ = i + 1;
        return i;
    }

    /* renamed from: av */
    static /* synthetic */ int m37059av(VideoPlayFragment videoPlayFragment) {
        int i = videoPlayFragment.f35477aI;
        videoPlayFragment.f35477aI = i - 1;
        return i;
    }

    /* renamed from: ax */
    static /* synthetic */ int m37057ax(VideoPlayFragment videoPlayFragment) {
        int i = videoPlayFragment.f35566cC;
        videoPlayFragment.f35566cC = i - 1;
        return i;
    }

    /* renamed from: ay */
    static /* synthetic */ int m37056ay(VideoPlayFragment videoPlayFragment) {
        int i = videoPlayFragment.f35538ba;
        videoPlayFragment.f35538ba = i + 1;
        return i;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f35571cH = true;
        this.f35547bj = true;
        parentInitSpeed(null);
        this.f35474aF = System.currentTimeMillis();
        this.f35520bI = System.currentTimeMillis();
        if (C10606a.m36724b(8) != null) {
            m37076an();
        }
        EventBus.getDefault().post(new ReleaseShortVideoStateEvent(1));
        AbstractC10532a.m36899a(getActivity());
        C16598b.m22283a().m22281a(BaseApplication.application(), new Handler());
    }

    /* renamed from: b */
    public void m37054b() {
        int b = (int) C10714r.m36109b();
        int i = (b * 9) / 16;
        new LinearLayout.LayoutParams(b, i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(b, i);
        this.f35511b.setLayoutParams(layoutParams);
        this.f35604k.setLayoutParams(layoutParams);
        this.f35460P.setLayoutParams(layoutParams);
        this.f35535bX.setLayoutParams(layoutParams);
        this.f35560bw = i;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        LinearLayout linearLayout = this.f35501am;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        m37054b();
        m37001l();
        this.f35564c.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.f35564c.setAdapter(this.f35504ap);
        this.f35564c.setNestedScrollingEnabled(false);
        this.f35539bb = new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.1
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                VideoPlayFragment.this.f35494aZ = 0;
                VideoPlayFragment.this.f35492aX = false;
                VideoPlayFragment.this.f35511b.m35761q();
                if (C10606a.m36724b(8) != null) {
                    VideoPlayFragment.this.m37076an();
                }
            }
        };
        m37036d();
        this.f35511b.setLockClickListener(new AbstractC11650g() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.12
            @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11650g
            /* renamed from: a */
            public void mo33103a(View view, boolean z) {
                if (VideoPlayFragment.this.f36541ad != null) {
                    VideoPlayFragment.this.f36541ad.setEnable(!z);
                    VideoPlayFragment.this.f35511b.getCurrentPlayer().setRotateViewAuto(!z);
                }
            }
        });
        this.f35480aL = (SeekBar) this.f35511b.findViewById(C8607R.C8610id.progress);
        m37133Y();
        initRefreshLayout();
        m37102aa();
        m37173E();
        this.f35511b.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.23
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoPlayFragment.this.getActivity() != null) {
                    VideoPlayFragment.this.getActivity().onBackPressed();
                }
            }
        });
        this.f35511b.setmTimeoutListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.34
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                VideoPlayFragment.this.m37044c();
                VideoPlayFragment.this.f35561bx = true;
                VideoPlayFragment.this.f35492aX = false;
            }
        });
        this.f35502an.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.45
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str = C9025c.C9044an.f29822b;
                C8932e.m41311a("视频详情", str, C9025c.C9044an.f29822b, VideoPlayFragment.this.f35507aw + C10724x.m35987d(VideoPlayFragment.this.f35508ax));
                VideoPlayFragment.this.m36982u();
            }
        });
        this.f35600g.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.56
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29842h, C9025c.C9044an.C9047c.f29842h);
                VideoPlayFragment.this.f35591cu = false;
                VideoPlayFragment.this.f35600g.setVisibility(8);
                if (VideoPlayFragment.this.f35592cv != null) {
                    VideoPlayFragment.this.f35504ap.replaceData(VideoPlayFragment.this.f35592cv);
                }
            }
        });
        this.f35453I.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.67
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29830c, VideoPlayFragment.this.f35507aw + C10724x.m35987d(VideoPlayFragment.this.f35508ax));
                VideoPlayFragment.this.f35468a.scrollTo(0, VideoPlayFragment.this.f35548bk.getTop() - ((int) C10714r.m36114a(50.0f)));
                VideoPlayFragment.this.m37021f(1);
            }
        });
        this.f35452H.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.69
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29844j, VideoPlayFragment.this.f35507aw + C10724x.m35987d(VideoPlayFragment.this.f35508ax));
                VideoPlayFragment.this.f35468a.scrollTo(0, 0);
            }
        });
        this.f35599f.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.70
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoPlayFragment.this.f35512bA != 0) {
                    C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29829b, VideoPlayFragment.this.f35507aw + C10724x.m35987d(VideoPlayFragment.this.f35508ax));
                    VideoPlayFragment.this.f35468a.scrollTo(0, VideoPlayFragment.this.f35548bk.getTop() - ((int) C10714r.m36114a(50.0f)));
                    VideoPlayFragment.this.m37021f(1);
                }
            }
        });
        this.f35463S.setDuration(C6240h.f19327a);
        this.f35463S.setInitialRadius(30.0f);
        this.f35463S.setStyle(Paint.Style.FILL);
        this.f35463S.setColor(getResources().getColor(C8607R.color.theme));
        this.f35463S.setInterpolator(new LinearOutSlowInInterpolator());
        this.f35463S.m36753a();
        this.f35542be = Gloading.getDefault().wrap(this.f35468a).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.2
            @Override // java.lang.Runnable
            public void run() {
                VideoPlayFragment.this.m36988r();
                VideoPlayFragment.this.f35571cH = true;
                VideoPlayFragment.this.m37044c();
                VideoPlayFragment.this.f35561bx = true;
                VideoPlayFragment.this.f35492aX = false;
            }
        });
        return onCreateView;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityCreated(@AbstractC0209ag Bundle bundle) {
        super.onActivityCreated(bundle);
        m37044c();
    }

    /* renamed from: E */
    private void m37173E() {
        this.f35580ci = new BaseQuickAdapter<GameBean, BaseViewHolder>(C8607R.C8611layout.item_game) { // from class: com.one.cucumber.ui.video.VideoPlayFragment.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, GameBean gameBean) {
                ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_cover);
                if (gameBean.isMore()) {
                    imageView.setImageResource(C8607R.C8609drawable.more_game);
                } else {
                    C8930b.m41336b(imageView, gameBean.getPicUrl());
                }
            }
        };
        this.f35579ch.addItemDecoration(new GridItemDecoration.C10933a(getContext()).m35329c(C8607R.dimen.dp_13).m35333a(C8607R.color.layer_background).m35335a());
        this.f35579ch.setLayoutManager(new GridLayoutManager(getContext(), 4));
        this.f35579ch.setAdapter(this.f35580ci);
        this.f35580ci.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.video.-$$Lambda$VideoPlayFragment$Tmt5SgHQRnHc4nStt3EP-d_iZ6w
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                VideoPlayFragment.this.m37127a(baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m37127a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C8967c.m41225a(C8987b.C8988a.C8989a.f29656b);
        GameBean gameBean = (GameBean) baseQuickAdapter.getData().get(i);
        if (gameBean.isMore()) {
            GameDialog.m35369a((Activity) getActivity(), findViewById(C8607R.C8610id.root), false);
        } else {
            GameDialog.m35370a(getActivity(), findViewById(C8607R.C8610id.root), gameBean);
        }
    }

    /* renamed from: c */
    public void m37044c() {
        this.f35537bZ = false;
        m37139V();
    }

    /* renamed from: F */
    private void m37171F() {
        GSYVideoType.setShowType(0);
        this.f35511b.setEncryKey(0);
        this.f35511b.m35751v();
        mo35944g().setVideoAllCallBack(this).setStartAfterPrepared(false).setPlayTag("videoplayer1").setPlayPosition(1).build((StandardGSYVideoPlayer) this.f35511b);
        if (!m37125a(this.f35536bY)) {
            C10833i.m35640a("mAddressBean不为空");
            m37155N();
            this.f35565cA = true;
            m37169G();
        } else {
            C10833i.m35640a("mAddressBean为NULL");
            this.f35535bX.setVisibility(8);
            this.f35511b.setVisibility(0);
            m37029e();
        }
        if (this.f35594cx) {
            m37062au();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m37125a(AddressBean addressBean) {
        if (addressBean == null) {
            return true;
        }
        return TextUtils.isEmpty(addressBean.get_$360P()) && TextUtils.isEmpty(addressBean.get_$720P()) && TextUtils.isEmpty(addressBean.get_$480P()) && TextUtils.isEmpty(addressBean.get_$240P()) && TextUtils.isEmpty(addressBean.get_$1080P());
    }

    /* renamed from: d */
    public void m37036d() {
        this.f35500al.setOnClickListener(this);
        this.f35463S.setOnClickListener(this);
        this.f35465U.setOnClickListener(this);
        this.f35526bO.setOnClickListener(this);
        this.f35522bK.setOnClickListener(this);
    }

    /* renamed from: a */
    public void m37123a(VideoDetail videoDetail) {
        VideoPlayer videoPlayer = this.f35511b;
        if (videoPlayer != null) {
            videoPlayer.setHasFavor(videoDetail.isHasFavor());
        }
        if (videoDetail.isHasFavor()) {
            Drawable drawable = getResources().getDrawable(C8607R.C8609drawable.common_icon_collect_selected);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f35575cd.setCompoundDrawables(drawable, null, null, null);
            this.f35509ay = true;
        } else {
            this.f35509ay = false;
            Drawable drawable2 = getResources().getDrawable(C8607R.C8609drawable.common_icon_collect_normal);
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            this.f35575cd.setCompoundDrawables(drawable2, null, null, null);
        }
        if (C10712p.m36126a(videoDetail.getId())) {
            this.f35499ak.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            this.f35510az = true;
            return;
        }
        this.f35510az = false;
        this.f35499ak.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
    }

    /* renamed from: G */
    private void m37169G() {
        if (this.f35571cH) {
            this.f35542be.showLoading();
            this.f35571cH = false;
        } else {
            m37163J();
        }
        m37165I();
        m37004k();
        m37007j();
    }

    /* renamed from: H */
    private void m37167H() {
        C10833i.m35640a("**********requestBrowseMovData movId " + this.f35507aw);
        this.f35547bj = false;
        this.f35546bi = System.currentTimeMillis();
        C8940b.m41306a(C8915i.f29105A, VideoDetail.class).m41250a("movId", Integer.valueOf(this.f35507aw)).m41250a("version", C17318i.f55063l).m41253a(new RequestCallback<VideoDetail>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<VideoDetail> baseModel2, boolean z) {
                C10633an.m36595a().m36584a(C8911g.f29060au, 0);
                VideoPlayFragment.this.m37110a(baseModel2.dataList);
                VideoPlayFragment.this.m37068ar();
                VideoPlayFragment.this.m37064at();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<VideoDetail> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                VideoPlayFragment.this.f35583cl = true;
                if (VideoPlayFragment.this.f36541ad != null) {
                    VideoPlayFragment.this.f36541ad.setEnable(false);
                }
                VideoPlayFragment.this.f35511b.setAutoFullWithSize(true);
                VideoPlayFragment.this.m35945a(false);
                int i = C8607R.string.network_not_work;
                if (baseModel2.code == 666) {
                    if (VideoPlayFragment.this.f35511b != null) {
                        VideoPlayFragment.this.f35511b.m35801b(true);
                    }
                    int i2 = C8607R.string.network_video_sign_error;
                } else {
                    if (VideoPlayFragment.this.f35511b != null) {
                        VideoPlayFragment.this.f35511b.m35801b(false);
                    }
                    int i3 = C8607R.string.network_video_network_error;
                }
                VideoPlayFragment.this.f35547bj = true;
                C8932e.m41311a(C9025c.C9076j.f29974a, C9025c.C9076j.f29974a, C9025c.C9076j.f29976c, VideoPlayFragment.this.f35507aw + C10724x.m35987d(VideoPlayFragment.this.f35508ax) + C10724x.m35993b(System.currentTimeMillis() - VideoPlayFragment.this.f35546bi));
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                VideoPlayFragment.this.hideWaitingDialog();
            }
        });
    }

    /* renamed from: e */
    public void m37029e() {
        m37169G();
        m37167H();
    }

    /* renamed from: I */
    private void m37165I() {
        C8940b.m41306a(C8915i.f29115K, GirlBean.class).m41250a("movieId", Integer.valueOf(this.f35507aw)).m41253a(new RequestCallback<GirlBean>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GirlBean> baseModel2, boolean z) {
                if (baseModel2.code == 0) {
                    ArrayList<GirlBean> arrayList = baseModel2.dataList;
                    if (arrayList == null || arrayList.size() <= 0) {
                        VideoPlayFragment.this.f35586co.setVisibility(8);
                        return;
                    }
                    VideoPlayGirlFragment videoPlayGirlFragment = new VideoPlayGirlFragment();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("BEAN", arrayList);
                    videoPlayGirlFragment.setArguments(bundle);
                    VideoPlayFragment.this.getChildFragmentManager().beginTransaction().replace(C8607R.C8610id.girl_data_contrain, videoPlayGirlFragment).commit();
                    VideoPlayFragment.this.f35586co.setVisibility(0);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                VideoPlayFragment.this.m37161K();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m37163J() {
        showWaitingDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m37161K() {
        hideWaitingDialog();
    }

    /* renamed from: a */
    public void m37110a(ArrayList<VideoDetail> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f35547bj = true;
            C8932e.m41311a(C9025c.C9076j.f29974a, C9025c.C9076j.f29974a, C9025c.C9076j.f29975b, this.f35507aw + C10724x.m35987d(this.f35508ax) + C10724x.m35993b(System.currentTimeMillis() - this.f35546bi));
            this.f35598e.setVisibility(0);
            this.f35501am.setVisibility(0);
            this.f35576ce = arrayList.get(0);
            this.f35609p = this.f35576ce.getBrowId();
            this.f35507aw = this.f35576ce.getId();
            this.f35508ax = this.f35576ce.getMovName();
            VideoDetail videoDetail = this.f35576ce;
            this.f35469aA = videoDetail;
            this.f35511b.setVideoDetail(videoDetail);
            this.f35511b.setBrowId(this.f35576ce.getBrowId());
            TextView textView = this.f35575cd;
            textView.setText(C10724x.m35986e(this.f35576ce.getLoveCnt()) + "喜欢");
            if (this.f35576ce.getIsLimit() == 1 || this.f35576ce.getIsHot() == 1) {
                this.f35499ak.setVisibility(8);
            } else {
                this.f35499ak.setVisibility(0);
            }
            this.f35511b.setPayShowMovListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.6
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    if (C10537c.m36872a((Context) VideoPlayFragment.this.getActivity(), false)) {
                        VideoPlayFragment.this.m36978w();
                        return;
                    }
                    VideoPlayFragment.this.f35572ca = true;
                    C3607a.m59693a(LoginActivity.class);
                }
            });
            try {
                C10833i.m35643a().m35641a(this.f35511b, this.f35576ce, this.f35470aB);
            } catch (PlayPermissionNotInitException e) {
                e.printStackTrace();
            }
            VideoCommentAdapter videoCommentAdapter = this.f35475aG;
            if (videoCommentAdapter != null) {
                videoCommentAdapter.m41674a(this.f35469aA);
            }
            this.f35576ce.getAddress();
            m37034d(this.f35576ce);
            m37123a(this.f35576ce);
            if (m37125a(this.f35536bY)) {
                C10833i.m35640a("responseInitData，没有地址mIsNoAdress");
                m37051b(this.f35576ce);
            } else {
                C10833i.m35640a("responseInitData，有地址mIsNoAdress");
                m37042c(this.f35576ce);
            }
            m37027e(this.f35576ce);
            this.f35584cm.setVisibility(0);
        }
    }

    /* renamed from: e */
    private void m37027e(VideoDetail videoDetail) {
        this.f35573cb = null;
        if (!TextUtils.isEmpty(videoDetail.getUploaderInviteCode())) {
            UserInfoBean userInfoBean = this.f35470aB;
            if (userInfoBean != null && userInfoBean.getMyInviteCode().equals(videoDetail.getUploaderInviteCode())) {
                this.f35526bO.setVisibility(8);
            }
            this.f35573cb = new FansBean();
            this.f35573cb.setMyInviteCode(this.f35469aA.getUploaderInviteCode());
            this.f35573cb.setIcon(this.f35469aA.getUploadUserIcon());
            this.f35573cb.setName(this.f35469aA.getUploadUserName());
            this.f35574cc = videoDetail.getAttenStatus();
            this.f35521bJ.setVisibility(0);
            C8930b.m41342a(this.f35522bK, videoDetail.getUploadUserIcon());
            m37053b(videoDetail.getAttenStatus());
            TextView textView = this.f35525bN;
            textView.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35986e(videoDetail.getUploadUserFans()) + "", getResources().getString(C8607R.string.fans_number)));
            this.f35523bL.setText(videoDetail.getUploadUserName());
            this.f35524bM.m35135a(videoDetail);
            this.f35524bM.setVisibility(0);
            this.f35527bP = videoDetail.getAttenStatus();
            return;
        }
        this.f35524bM.setVisibility(8);
        this.f35521bJ.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m37053b(int i) {
        if (i == 0 || i == 1) {
            this.f35526bO.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
        } else if (i == 2 || i == 3) {
            this.f35526bO.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
        }
    }

    /* renamed from: L */
    private void m37159L() {
        if (this.f36541ad != null) {
            this.f36541ad.setEnable(false);
        }
        C10833i.m35640a("showTimesDialogOnFinish,释放播放器");
        this.f35535bX.getCurrentPlayer().setStartAfterPrepared(false);
        this.f35535bX.getCurrentPlayer().release();
        this.f35511b.getCurrentPlayer().setStartAfterPrepared(false);
        this.f35511b.getCurrentPlayer().release();
        this.f35449E = false;
        this.f35511b.setAutoFullWithSize(true);
        C8932e.m41311a("视频详情", C9025c.C9044an.f29824d, C9025c.C9044an.f29824d);
        C11042g.m34867a(getActivity(), new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.7
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b, C9025c.C9102z.C9119q.f30222b);
                VipRechargeActivity.m38389a(VideoPlayFragment.this.mContext);
            }
        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.8
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                PromoteActivity.m38495a(VideoPlayFragment.this.mContext);
            }
        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.9
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (VideoPlayFragment.this.getActivity() != null) {
                    VideoPlayFragment.this.getActivity().finish();
                }
            }
        }, getResources().getString(C8607R.string.null_remaining_playback_times), getResources().getString(C8607R.string.null_remaining_playback_times_des), getResources().getString(C8607R.string.txt_purchase_vip), getResources().getString(C8607R.string.free_access_number), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m37157M() {
        final ADBean a = C10606a.m36737a(6);
        if (a != null) {
            if (getActivity() != null) {
                C8930b.m41340a(this.f35601h, a.getThumbnail(), (RequestOptions) null);
                C10633an.m36595a().m36584a(C8911g.f29054ao, C10633an.m36595a().m36576b(C8911g.f29054ao, 0) + 1);
                this.f35608o.setVisibility(0);
                this.f35601h.setVisibility(0);
                this.f35601h.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.10
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        VideoPlayFragment.this.touchAd(a);
                    }
                });
            } else {
                return;
            }
        }
        this.f35579ch.setVisibility(8);
        this.f35464T.setVisibility(8);
    }

    /* renamed from: b */
    public void m37051b(final VideoDetail videoDetail) {
        String b = C10633an.m36595a().m36575b(C8911g.f29064ay, "");
        this.f35511b.setAutoFullWithSize(true);
        if (TextUtils.isEmpty(b) || this.f35530bS || C10633an.m36595a().m36568e(C8911g.f29018aA)) {
            C10833i.m35640a("initVideoAll，适配器直接播放正片");
            m37020f(videoDetail);
            return;
        }
        C4462i[] iVarArr = {C10820a.m35685b(getActivity())};
        this.f35511b.setADEndPlayerVideo(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.11
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C10833i.m35640a("initVideoAll，setADEndPlayerVideo,mIsSkipAd=" + VideoPlayFragment.this.f35594cx);
                VideoPlayFragment.this.m37020f(videoDetail);
            }
        });
        this.f35529bR = true;
        this.f35511b.setStartAfterPrepared(this.f35594cx);
        C10833i.m35640a("initVideoAll，片头缓存mIsHeaderPlayer=" + this.f35529bR + "，mIsSkipAd=" + this.f35594cx);
        int a = C10700h.m36195a().m36194a(C10700h.m36195a().m36189a(b));
        StringBuilder sb = new StringBuilder();
        sb.append(C8915i.m41417a(a));
        sb.append(b);
        String sb2 = sb.toString();
        C10833i.m35640a("initVideoAll，适配器直接播放片头,testProxyUrl=" + sb2);
        iVarArr[0].m55682a(C10820a.m35686b(), sb2);
        C10820a.m35686b().m35687a(iVarArr[0]);
        this.f35578cg = iVarArr[0].m55678a(sb2);
        this.f35511b.setUp(this.f35578cg, false, "");
        this.f35511b.m35845a(true);
        this.f35511b.m35745y();
    }

    /* renamed from: c */
    public void m37042c(VideoDetail videoDetail) {
        if (videoDetail != null) {
            C10833i.m35640a("ad播放完结的监听22222");
            boolean z = false;
            this.f35529bR = false;
            this.f35511b.setCoverImg(videoDetail.getCover());
            this.f35511b.m35757s();
            C10833i.m35640a("detailBean.getVipFlag()=" + videoDetail.getVipFlag() + ",detailBean.getMovName()=" + videoDetail.getMovName());
            this.f35511b.setMovId(videoDetail.getId());
            this.f35511b.setMovName(videoDetail.getMovName());
            this.f35472aD = videoDetail.getCover();
            this.f35473aE = videoDetail.getMovName();
            VideoPlayer videoPlayer = this.f35511b;
            if (videoDetail.getIsVr() == 1) {
                z = true;
            }
            videoPlayer.setIsVR(z);
            ImageView imageView = new ImageView(this.mContext);
            C8930b.m41333c(imageView, this.f35472aD);
            this.f35511b.setThumbImageView(imageView);
            this.f35511b.setCoverImg(this.f35472aD);
        }
    }

    /* renamed from: N */
    private void m37155N() {
        mo35944g().setVideoAllCallBack(this).setStartAfterPrepared(false).setPlayTag("videoplayer2").setPlayPosition(2).build((StandardGSYVideoPlayer) this.f35535bX);
        m35940y();
        this.f35535bX.setADEndPlayerVideo(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.13
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                VideoPlayFragment.this.m37090ag();
                VideoPlayFragment.this.m37153O();
            }
        });
        m37149Q();
        final String[] strArr = {C10633an.m36595a().m36575b(C8911g.f29064ay, "")};
        strArr[0] = C10676ba.m36375a(strArr[0]);
        this.f35537bZ = !TextUtils.isEmpty(strArr[0]);
        this.f35577cf = C10633an.m36595a().m36572c(C8911g.f29034aQ);
        if (System.currentTimeMillis() - this.f35577cf > 10000) {
            C10833i.m35640a("满足间隔时间，BaseApplication.isLocalPortUsing=" + C10833i.m35643a().m35639a("127.0.0.1", Integer.parseInt(C8915i.f29237c.replace("dd", "")) + 7800) + "，videoHeaderTime=" + this.f35577cf + ",mIsHavePlayHeader=" + this.f35537bZ);
        }
        if (System.currentTimeMillis() - this.f35577cf <= 10000 || !this.f35537bZ || !C10833i.m35643a().m35639a("127.0.0.1", Integer.parseInt(C8915i.f29237c.replace("dd", "")) + 7800)) {
            C10833i.m35640a("不能开启本地代理=");
            this.f35537bZ = false;
        } else {
            C10833i.m35640a("可以开启本地代理=");
            this.f35537bZ = true;
        }
        C10633an.m36595a().m36583a(C8911g.f29034aQ, System.currentTimeMillis());
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.14
            @Override // java.lang.Runnable
            public void run() {
                if (!VideoPlayFragment.this.f35537bZ || VideoPlayFragment.this.f35530bS || C10633an.m36595a().m36568e(C8911g.f29018aA)) {
                    C10833i.m35640a("没有片头的直接播放url,mIsSkipAd=" + VideoPlayFragment.this.f35594cx);
                    VideoPlayFragment.this.f35535bX.setVisibility(8);
                    VideoPlayFragment.this.f35511b.setVisibility(0);
                    if (VideoPlayFragment.this.f35594cx) {
                        VideoPlayFragment.this.m37090ag();
                    }
                    VideoPlayFragment.this.m37151P();
                    C10833i.m35640a("videoPlayer.getCurrentPlayer().getCurrentState()=" + VideoPlayFragment.this.f35511b.getCurrentPlayer().getCurrentState());
                    if (VideoPlayFragment.this.f35594cx) {
                        VideoPlayFragment.this.f35511b.getCurrentPlayer().setStartAfterPrepared(true);
                        VideoPlayFragment.this.f35511b.m35763p();
                    }
                    VideoPlayFragment.this.f35529bR = false;
                    return;
                }
                String[] strArr2 = strArr;
                strArr2[0] = "file://" + strArr[0];
                C10833i.m35640a("有片头的直接播放url");
                VideoPlayFragment.this.f35529bR = true;
                VideoPlayFragment.this.f35535bX.setVisibility(0);
                VideoPlayFragment.this.f35535bX.getCurrentPlayer().setStartAfterPrepared(VideoPlayFragment.this.f35594cx);
                C10833i.m35640a("111LocalM3u8=");
                String a = VideoPlayFragment.this.m37113a(strArr[0]);
                C10833i.m35640a("222LocalM3u8=" + a);
                VideoPlayFragment.this.f35535bX.setUp(a, false, "");
                VideoPlayFragment.this.f35535bX.m35845a(true);
                C10833i.m35640a("跳过片头，直接缓冲片头触发=" + a);
                VideoPlayFragment.this.f35535bX.m35745y();
            }
        }, 700L);
    }

    /* renamed from: a */
    public String m37113a(String str) {
        m37022f();
        if (this.f35588cq == null) {
            this.f35588cq = new C10818a();
        }
        String a = this.f35588cq.m35695a(str);
        this.f35588cq.m35696a();
        return a;
    }

    /* renamed from: f */
    public void m37022f() {
        C10818a aVar = this.f35588cq;
        if (aVar != null) {
            aVar.m1618n();
            this.f35588cq.m35694b();
            this.f35588cq = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m37153O() {
        C18702e.m14791a().m14782b();
        this.f35529bR = false;
        this.f35535bX.setVisibility(8);
        this.f35511b.setVisibility(0);
        m37151P();
        this.f35511b.getCurrentPlayer().setStartAfterPrepared(true);
        this.f35511b.m35845a(false);
        this.f35604k.setVisibility(8);
        C10833i.m35640a("有片头的直接播放url，startPlayer的videoPlayer.getCurrentPlayer()=" + this.f35511b.getCurrentPlayer().getCurrentState());
        if (this.f35511b.getCurrentPlayer().getCurrentState() == 5) {
            m37062au();
            this.f35511b.m35763p();
        } else {
            this.f35589cr = true;
        }
        if (getActivity() != null && !getActivity().isFinishing() && !TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29065az))) {
            this.f35511b.setWaterMarkUrl(C10633an.m36595a().m36566f(C8911g.f29065az));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m37151P() {
        if (this.f35511b.getCurrentVideoHeight() > this.f35511b.getCurrentVideoWidth()) {
            this.f35511b.setAutoFullWithSize(true);
            this.f35449E = false;
            C10833i.m35640a("onPrepared1");
            this.f35511b.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.15
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (VideoPlayFragment.this.f35511b.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                        C10833i.m35640a("竖直全屏屏幕1");
                        VideoPlayFragment.this.f35511b.getCurrentPlayer().getFullscreenButton().callOnClick();
                        return;
                    }
                    C10833i.m35640a("竖直全屏屏幕2");
                    if (VideoPlayFragment.this.getActivity() != null) {
                        VideoPlayFragment.this.getActivity().finish();
                    }
                }
            });
        }
        if (getActivity() != null && getActivity().getWindow() != null) {
            getActivity().getWindow().addFlags(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m37020f(VideoDetail videoDetail) {
        String str;
        if (videoDetail != null && getActivity() != null && !getActivity().isFinishing()) {
            C10833i.m35640a("ad播放完结的监听111111");
            boolean z = false;
            this.f35529bR = false;
            C10833i.m35640a("ad播放完结的监听");
            this.f35511b.setCoverImg(videoDetail.getCover());
            this.f35511b.m35845a(false);
            this.f35511b.m35757s();
            this.f35511b.setMovId(videoDetail.getId());
            this.f35511b.setMovName(videoDetail.getMovName());
            this.f35472aD = videoDetail.getCover();
            this.f35473aE = videoDetail.getMovName();
            ImageView imageView = new ImageView(this.mContext);
            C8930b.m41333c(imageView, this.f35472aD);
            this.f35511b.setThumbImageView(imageView);
            this.f35511b.setCoverImg(this.f35472aD);
            int a = C10700h.m36195a().m36192a(videoDetail.getAddress());
            String a2 = C10632am.m36596a(C8915i.m41412c(a), C8915i.m41414b(a));
            C10833i.m35640a("VideoPlayer根据域名获取的domain===========" + a2);
            ArrayList<SwitchVideoModel> a3 = m37124a(videoDetail.getAddress(), a2);
            if (videoDetail.getMovSize() != null) {
                if (!TextUtils.isEmpty(videoDetail.getMovSize().get_$360P())) {
                    str = videoDetail.getMovSize().get_$360P();
                } else if (!TextUtils.isEmpty(videoDetail.getMovSize().get_$480P())) {
                    str = videoDetail.getMovSize().get_$480P();
                } else if (!TextUtils.isEmpty(videoDetail.getMovSize().get_$720P())) {
                    str = videoDetail.getMovSize().get_$720P();
                } else {
                    str = !TextUtils.isEmpty(videoDetail.getMovSize().get_$240P()) ? videoDetail.getMovSize().get_$240P() : "";
                }
                this.f35511b.setNetData(str);
            }
            if (a3 != null && a3.size() != 0) {
                if (!this.f35528bQ) {
                    this.f35528bQ = true;
                    m35939z();
                }
                if (this.f35604k.getVisibility() == 8) {
                    this.f35511b.getCurrentPlayer().setStartAfterPrepared(true);
                }
                this.f35511b.setClarity(a3, C10676ba.m36374a(a3, videoDetail.getAddress(), C10633an.m36595a().m36560j()));
                this.f35511b.m35765o();
                if (!TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29065az))) {
                    this.f35511b.setWaterMarkUrl(C10633an.m36595a().m36566f(C8911g.f29065az));
                }
                m37151P();
                VideoPlayer videoPlayer = this.f35511b;
                if (videoDetail.getIsVr() == 1) {
                    z = true;
                }
                videoPlayer.setIsVR(z);
                m37149Q();
            }
        }
    }

    /* renamed from: Q */
    private void m37149Q() {
        this.f35511b.setConfigurationChanged(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.16
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C10833i.m35640a("触发横竖屏切换setConfigurationChanged2,rotateAuto=" + VideoPlayFragment.this.f35449E + ",mIsHeaderPlayer=" + VideoPlayFragment.this.f35529bR);
                if (!VideoPlayFragment.this.f35583cl && !VideoPlayFragment.this.f35449E && VideoPlayFragment.this.f36541ad != null && VideoPlayFragment.this.f35511b.getCurrentVideoHeight() <= VideoPlayFragment.this.f35511b.getCurrentVideoWidth() && VideoPlayFragment.this.f35604k.getVisibility() == 8 && !VideoPlayFragment.this.f35529bR) {
                    C10833i.m35640a("触发允许横竖屏切换------------------");
                    VideoPlayFragment.this.f36541ad.setEnable(true);
                    VideoPlayFragment.this.f35511b.setAutoFullWithSize(false);
                    VideoPlayFragment videoPlayFragment = VideoPlayFragment.this;
                    videoPlayFragment.f35449E = true;
                    videoPlayFragment.m35945a(true);
                } else if (!booleanValue && VideoPlayFragment.this.f36541ad != null) {
                    VideoPlayFragment.this.f36541ad.setEnable(false);
                    VideoPlayFragment.this.f35511b.setAutoFullWithSize(true);
                    VideoPlayFragment.this.m35945a(false);
                }
            }
        });
        this.f35511b.setUpdateUserInfoListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.17
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                PromoteActivity.m38495a(VideoPlayFragment.this.getActivity());
            }
        });
        this.f35511b.m35861a(this.f35539bb, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.18
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                ADBean aDBean = (ADBean) obj;
                if (aDBean != null) {
                    VideoPlayFragment.this.touchAd(aDBean);
                }
            }
        });
        this.f35511b.setErrorStateListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.19
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (VideoPlayFragment.this.f35535bX != null) {
                    VideoPlayFragment.this.f35535bX.setVisibility(8);
                }
            }
        });
        this.f35511b.setRequestMovBorwse(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.20
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                VideoPlayFragment.this.m37060av();
            }
        });
        this.f35511b.setVideoPlayErrorListener(new AbstractC10554f() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.21
            @Override // com.one.cucumber.p292ui.video.AbstractC10554f
            /* renamed from: a */
            public void mo36847a(C10553e eVar) {
                C10624ag.m36660a("videoPlayer onPlayError", eVar.toString());
                try {
                    String decode = URLDecoder.decode(VideoPlayFragment.this.f35511b.f36582Q, "utf-8");
                    if (eVar != null) {
                        C8985a.m41178b(decode, eVar.m36849d() + "");
                    } else {
                        C8985a.m41178b(decode, "");
                    }
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        });
        this.f35511b.setVideoPlaySeekListener(new AbstractC10555g() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.22
            @Override // com.one.cucumber.p292ui.video.AbstractC10555g
            /* renamed from: a */
            public void mo36846a() {
                VideoPlayFragment.this.f35538ba = 0;
            }
        });
        this.f35511b.setFeedbackListener(new AbstractC10557i() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.24
            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35460a(Object obj) {
            }

            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35459a(Object obj, Object obj2) {
                C10833i.m35640a("0没有反馈？");
                if (obj == null || obj2 == null) {
                    C10833i.m35640a("1没有反馈？");
                    return;
                }
                C10833i.m35640a("2没有反馈？");
                final int intValue = ((Integer) obj).intValue();
                final String str = (String) obj2;
                C10987aa.m35112a((Activity) VideoPlayFragment.this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.24.1
                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                    public void refreshAction(Object obj3) {
                        if (obj3 != null) {
                            try {
                                String decode = URLDecoder.decode(VideoPlayFragment.this.f35511b.f36582Q, "utf-8");
                                C10624ag.m36658b("tv_feedback decodeUrl " + decode);
                                VideoPlayFragment.this.requestUserFeedBack(decode + " playerInfo code " + VideoPlayFragment.this.f35511b.f36583R + " extra " + VideoPlayFragment.this.f35511b.f36584S, str + "", intValue);
                            } catch (Exception e) {
                                e.printStackTrace();
                                VideoPlayFragment.this.requestUserFeedBack(VideoPlayFragment.this.getString(C8607R.string.unable_to_player), str + "", intValue);
                            }
                        }
                    }
                });
            }
        });
        this.f35511b.setStartVRListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.25
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                VideoPlayFragment.this.m37145S();
            }
        });
        this.f35511b.setVideoTvListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.26
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                VideoPlayFragment.this.m36995n();
            }
        });
        this.f35511b.setHotVideoListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.27
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                VideoPlayFragment.this.f35581cj = true;
                C10833i.m35640a("mHotVideoListener6");
                if (VideoPlayFragment.this.f35576ce == null) {
                    return;
                }
                if (VideoPlayFragment.this.f35576ce.getIsLimit() == 1) {
                    C10537c.m36865b(VideoPlayFragment.this.mContext, VideoPlayFragment.this.f35576ce);
                } else if (VideoPlayFragment.this.f35576ce.getIsHot() == 1) {
                    C10537c.m36876a(VideoPlayFragment.this.mContext, VideoPlayFragment.this.f35576ce);
                }
            }
        });
        this.f35511b.setFreeVideoSharedListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.28
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                VideoPlayFragment.this.f35582ck = true;
                if (VideoPlayFragment.this.f35576ce != null && VideoPlayFragment.this.f35576ce.getIsFree() == 1) {
                    C10537c.m36860c(VideoPlayFragment.this.mContext, VideoPlayFragment.this.f35576ce);
                }
            }
        });
    }

    /* renamed from: R */
    private void m37147R() {
        File file = new File(C10723w.m36014h(), "video_screenshot_" + System.currentTimeMillis() + C10723w.f36402a);
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    this.f35511b.saveFrame(file, new AbstractC11649f() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.29
                        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11649f
                        public void result(boolean z, File file2) {
                            C10650ay.m36467a(z ? "截图成功" : "截图失败");
                        }
                    });
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m37145S() {
        VideoPlayer videoPlayer = this.f35511b;
        if (videoPlayer != null && videoPlayer.getFullWindowPlayer() != null) {
            this.f35532bU = true;
            View inflate = LayoutInflater.from(getActivity()).inflate(C8607R.C8611layout.layout_vr, (ViewGroup) null);
            this.f35495aa = (ImageView) inflate.findViewById(C8607R.C8610id.img_close_vr);
            this.f35534bW = (GLSurfaceView) inflate.findViewById(C8607R.C8610id.surface_view);
            this.f35511b.getFullWindowPlayer().addView(inflate);
            this.f35495aa.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.30
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    VideoPlayFragment.this.m37141U();
                }
            });
            m37143T();
        }
    }

    /* renamed from: T */
    private void m37143T() {
        this.f35533bV = C3408l.m60549f(getActivity()).m60536a(102).m60515b(3).m60511c(214).m60509c(true).m60519a(new C3408l.AbstractC3425m() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.33
            @Override // com.asha.vrlib.C3408l.AbstractC3425m
            /* renamed from: a */
            public void mo36969a(Surface surface) {
                VideoPlayFragment.this.f35511b.getLandPlayer().setSurface(surface);
            }
        }).m60520a(new C3408l.AbstractC3424l() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.32
            @Override // com.asha.vrlib.C3408l.AbstractC3424l
            /* renamed from: a */
            public void mo36970a(int i) {
                String str;
                if (i == 1) {
                    str = "onNotSupport:MOTION";
                } else {
                    str = "onNotSupport:" + i;
                }
                Toast.makeText(VideoPlayFragment.this.getActivity(), str, 0).show();
            }
        }).m60530a(new C3298i().m60977b(0.7f).m60973d(0.8f).m60975c(1.0f)).m60516a(true).m60529a(new AbstractC3307c() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.31
            @Override // com.asha.vrlib.AbstractC3307c
            /* renamed from: a */
            public C3285b mo36971a(int i) {
                return C3285b.m61089m().m61061h(0.0f).m61080a();
            }
        }).m60528a(new C10533a()).m60532a(new C3287a().m61075a(false).m61077a(0.7f)).m60534a(this.f35534bW);
        this.f35533bV.m60573a(true);
        C3408l lVar = this.f35533bV;
        if (lVar != null) {
            lVar.m60540o();
            this.f35533bV.m60557d(getActivity());
        }
        this.f35511b.getLandPlayer().getGSYVideoManager().getPlayer().mo33014a().setOnVideoSizeChangedListener(new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.35
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
                VideoPlayFragment.this.f35533bV.m60589a(i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m37141U() {
        VideoPlayer videoPlayer;
        if (!(this.f35533bV == null || (videoPlayer = this.f35511b) == null || videoPlayer.getFullWindowPlayer() == null)) {
            this.f35533bV.m60544k();
            this.f35533bV = null;
        }
        GLSurfaceView gLSurfaceView = this.f35534bW;
        if (gLSurfaceView != null) {
            gLSurfaceView.setVisibility(8);
            this.f35534bW = null;
            this.f35511b.getCurrentPlayer().getStartButton().callOnClick();
            this.f35511b.getCurrentPlayer().getStartButton().callOnClick();
            this.f35532bU = false;
            ImageView imageView = this.f35495aa;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    /* renamed from: d */
    public void m37034d(VideoDetail videoDetail) {
        m37128a(videoDetail.getIsOriginal(), videoDetail.getMovName());
        StringBuilder sb = new StringBuilder();
        String movScore = videoDetail.getMovScore();
        if (!TextUtils.isEmpty(movScore)) {
            m37111a(sb, movScore + "分");
        }
        m37111a(sb, videoDetail.getStrPlayCnt());
        m37111a(sb, videoDetail.getGmtCreate());
        String movSnOri = videoDetail.getMovSnOri();
        if (!TextUtils.isEmpty(movSnOri)) {
            m37111a(sb, C10709n.m36136a(C10709n.f36359a, movSnOri, getResources().getString(C8607R.string.av_designation)));
        }
        this.f35585cn.setText(sb.toString());
        this.f35585cn.setVisibility(0);
    }

    /* renamed from: a */
    private void m37111a(StringBuilder sb, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (sb.length() > 0) {
                sb.append(f35438ct);
            }
            sb.append(str);
        }
    }

    /* renamed from: j */
    public void m37007j() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), "discuz/count");
        cucumberParams.addParameter("movId", Integer.valueOf(this.f35507aw));
        cucumberParams.addParameter("channel", 1);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 8, new TypeToken<ArrayList<CommonCount>>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.36
        }.getType()));
    }

    /* renamed from: k */
    public void m37004k() {
        C8940b.m41306a(C8915i.f29106B, Guess.class).m41250a("movId", Integer.valueOf(this.f35507aw)).m41253a(new RequestCallback<Guess>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.37
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<Guess> baseModel2, boolean z) {
                VideoPlayFragment.this.m37046b(baseModel2.dataList);
                VideoPlayFragment.this.f35542be.showLoadSuccess();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                C10624ag.m36658b("VideoPlayFragment requestGuessData onFinish");
                VideoPlayFragment.this.m37161K();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<Guess> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                VideoPlayFragment.this.f35542be.showLoadFailed();
            }
        });
    }

    /* renamed from: b */
    public void m37046b(ArrayList<Guess> arrayList) {
        this.f35592cv.clear();
        if (arrayList == null || arrayList.size() <= 0) {
            this.f35498aj.setVisibility(8);
            this.f35564c.setVisibility(8);
        } else {
            if (arrayList.size() > 3) {
                this.f35591cu = true;
                this.f35600g.setVisibility(0);
                this.f35592cv.addAll(arrayList);
                while (arrayList.size() > 3) {
                    arrayList.remove(3);
                }
            }
            this.f35504ap.replaceData(arrayList);
            this.f35504ap.notifyDataSetChanged();
            this.f35564c.setVisibility(0);
            this.f35498aj.setVisibility(0);
        }
        this.f35468a.scrollTo(0, 0);
        VideoGuessLikeAdapte<Guess> videoGuessLikeAdapte = this.f35504ap;
        if (videoGuessLikeAdapte != null) {
            videoGuessLikeAdapte.m41663a(0);
        }
    }

    /* renamed from: l */
    public void m37001l() {
        this.f35504ap = new VideoGuessLikeAdapte<>(this.mContext, C8607R.C8611layout.item_video_guess_like);
        this.f35504ap.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.38
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                int id = view.getId();
                if (id != C8607R.C8610id.guess_pic && id != C8607R.C8610id.mov_name) {
                    return;
                }
                if (System.currentTimeMillis() - VideoPlayFragment.this.f35520bI < 1000) {
                    VideoPlayFragment.this.f35520bI = System.currentTimeMillis();
                    return;
                }
                VideoPlayFragment.this.f35520bI = System.currentTimeMillis();
                VideoPlayFragment.this.m36988r();
                ArrayList arrayList = (ArrayList) VideoPlayFragment.this.f35504ap.getData();
                VideoPlayFragment.this.f35507aw = ((Guess) arrayList.get(i)).getId();
                VideoPlayFragment.this.f35473aE = ((Guess) arrayList.get(i)).getMovName();
                VideoPlayFragment videoPlayFragment = VideoPlayFragment.this;
                videoPlayFragment.m37128a(0, videoPlayFragment.f35473aE);
                VideoPlayFragment.this.f35511b.setMovId(VideoPlayFragment.this.f35507aw);
                VideoPlayFragment.this.f35511b.setMovName(VideoPlayFragment.this.f35473aE);
                VideoPlayFragment.this.f35511b.setStartAfterPrepared(false);
                VideoPlayFragment.this.f35511b.setMovName("");
                VideoPlayFragment.this.f35511b.getCurrentPlayer().onVideoPause();
                if (VideoPlayFragment.this.f35535bX != null) {
                    VideoPlayFragment.this.f35535bX.setStartAfterPrepared(false);
                    VideoPlayFragment.this.f35535bX.getCurrentPlayer().onVideoPause();
                }
                String str = C9025c.C9044an.f29823c;
                C8932e.m41311a("视频详情", str, C9025c.C9044an.f29823c, VideoPlayFragment.this.f35507aw + ((Guess) arrayList.get(i)).getMovName());
                C8932e.m41311a("视频详情", C9025c.C9044an.C9049e.f29850a, C9025c.C9044an.C9049e.f29851b);
                if (VideoPlayFragment.this.f36541ad != null) {
                    VideoPlayFragment.this.f36541ad.setEnable(false);
                }
                VideoPlayFragment videoPlayFragment2 = VideoPlayFragment.this;
                videoPlayFragment2.f35449E = false;
                videoPlayFragment2.f35511b.getCurrentPlayer().setAutoFullWithSize(false);
                VideoPlayFragment.this.f35511b.m35919E();
                VideoPlayFragment.this.m37163J();
                VideoPlayFragment.this.m37044c();
                VideoPlayFragment.this.f35561bx = true;
                VideoPlayFragment.this.f35492aX = false;
                VideoPlayFragment.this.f35527bP = -1;
                VideoPlayFragment.this.f35494aZ = 0;
                VideoPlayFragment.this.f35538ba = 0;
            }
        });
    }

    /* renamed from: a */
    public ArrayList<SwitchVideoModel> m37124a(AddressBean addressBean, String str) {
        return SwitchVideoModel.getSwitchVideoModelList(addressBean, str);
    }

    /* renamed from: V */
    private void m37139V() {
        UserInfoBean userInfoBean;
        this.f35594cx = false;
        this.f35449E = false;
        this.f35581cj = false;
        this.f35582ck = false;
        m35945a(false);
        if (this.f36541ad != null) {
            this.f36541ad.setEnable(false);
        }
        this.f35511b.setAutoFullWithSize(true);
        this.f35449E = false;
        this.f35604k.setVisibility(0);
        this.f35511b.getCurrentPlayer().setStartAfterPrepared(false);
        this.f35470aB = C10633an.m36595a().m36558l();
        this.f35593cw = C10606a.m36737a(5);
        if (this.f35593cw == null || (userInfoBean = this.f35470aB) == null || userInfoBean.getIsExpired() == 1) {
            C10833i.m35640a("initMovAd没有广告");
            this.f35604k.setVisibility(8);
            this.f35594cx = true;
            m37171F();
            return;
        }
        C10833i.m35640a("initMovAd有广告");
        this.f36542ae = false;
        ImageView imageView = this.f35602i;
        C8930b.m41339a(imageView, C8915i.m41417a(1002) + this.f35593cw.getThumbnail(), (RequestOptions) null, new RequestListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.39
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target target, boolean z) {
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
                C10633an.m36595a().m36584a(C8911g.f29053an, C10633an.m36595a().m36576b(C8911g.f29053an, 0) + 1);
                VideoPlayFragment.this.f35596cz = true;
                return false;
            }
        });
        m37126a(this.f35593cw);
        int adShowTime = this.f35593cw.getAdShowTime();
        this.f35566cC = this.f35593cw.getAdSkipTime();
        if (this.f35593cw.getAdSkipTime() == 0) {
            C10833i.m35640a("触发跳过广告，mCurrentAdBean.getAdSkipTime()=" + this.f35593cw.getAdSkipTime());
            this.f35606m.setVisibility(8);
        }
        C10833i.m35640a("触发没有跳过广告，mCurrentAdBean.getAdSkipTime()=" + this.f35593cw.getAdSkipTime());
        m37129a(adShowTime);
        m37171F();
    }

    /* renamed from: b */
    private void m37052b(ADBean aDBean) {
        if (aDBean != null) {
            this.f35595cy = true;
            m37090ag();
            if (this.f35477aI < 1) {
                this.f35477aI = 2;
            }
            this.f35604k.setVisibility(0);
            touchAd(aDBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void startGameFail() {
        if (this.f35595cy) {
            TextView textView = this.f35603j;
            textView.setText(this.f35477aI + " S");
            this.f35595cy = false;
            m37094ae();
        }
        super.startGameFail();
    }

    /* renamed from: a */
    public void m37129a(int i) {
        this.f35484aP = i;
        this.f35477aI = this.f35484aP;
        TextView textView = this.f35603j;
        textView.setText(this.f35477aI + " S");
        m37094ae();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        ArrayList arrayList;
        ArrayList arrayList2;
        super.handleResponse(message);
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 2) {
            m37046b((ArrayList) baseModel.obj);
        } else if (i == 3) {
            Drawable drawable = getResources().getDrawable(C8607R.C8609drawable.common_icon_collect_selected);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f35575cd.setCompoundDrawables(drawable, null, null, null);
            if (this.f35576ce != null) {
                TextView textView = this.f35575cd;
                textView.setText(C10724x.m35986e(this.f35576ce.getLoveCnt() + 1) + "喜欢");
            }
            if (this.f35475aG.m41679a() != null) {
                this.f35475aG.m41679a().m40069a("FAVORITE");
            }
        } else if (i != 4) {
            if (i == 14) {
                ArrayList arrayList3 = (ArrayList) baseModel.obj;
                if (arrayList3 != null && arrayList3.get(0) != null && ((PlayValidateBean) arrayList3.get(0)).getFlag() == 3) {
                    UserInfoBean l = C10633an.m36595a().m36558l();
                    if (!(l == null || l.getIsExpired() == 1)) {
                        l.setIsExpired(1);
                        C10633an.m36595a().m36587a(l);
                    }
                    this.f35511b.m35757s();
                }
            } else if (i != 20) {
                if (i == 99) {
                    m37161K();
                    C10624ag.m36658b("VideoPlayFragment VIDEO_INIT onFinish");
                    C10633an.m36595a().m36584a(C8911g.f29060au, 0);
                    m37110a((ArrayList) baseModel.obj);
                } else if (i == 222) {
                    hideWaitingDialog();
                    this.f35563bz = (ArrayList) baseModel.obj;
                    if (this.f35561bx) {
                        this.f35531bT = true;
                        m37023e(baseModel.result);
                        m37137W();
                    }
                    this.f35558bu.setVisibility(8);
                    m37045b(true);
                    List<CommentListBean> list = this.f35563bz;
                    if (list != null && list.size() > 0) {
                        this.f35557bt.setVisibility(8);
                        this.f35559bv.setVisibility(8);
                        this.f35476aH.setVisibility(0);
                    }
                } else if (i == 224) {
                    String str = baseModel.data;
                    if (str != null) {
                        if (this.f35557bt.getVisibility() == 0) {
                            this.f35557bt.setVisibility(8);
                            this.f35476aH.setVisibility(0);
                        }
                        m37030d(str);
                    }
                } else if (i != 228) {
                    switch (i) {
                        case 8:
                            if (baseModel.code == 0 && (arrayList = (ArrayList) baseModel.obj) != null) {
                                TextView textView2 = this.f35503ao;
                                textView2.setText(((CommonCount) arrayList.get(0)).getStrCnt() + getResources().getString(C8607R.string.comment));
                                return;
                            }
                            return;
                        case 9:
                            if (baseModel.code == 0 && (arrayList2 = (ArrayList) baseModel.obj) != null && arrayList2.size() != 0) {
                                VideoPlayGirlFragment videoPlayGirlFragment = new VideoPlayGirlFragment();
                                Bundle bundle = new Bundle();
                                bundle.putSerializable("BEAN", arrayList2);
                                videoPlayGirlFragment.setArguments(bundle);
                                getChildFragmentManager().beginTransaction().replace(C8607R.C8610id.girl_data_contrain, videoPlayGirlFragment).commit();
                                return;
                            }
                            return;
                        case 10:
                        default:
                            return;
                    }
                } else {
                    hideWaitingDialog();
                    this.f35563bz = (ArrayList) baseModel.obj;
                    m37045b(false);
                    if (this.f35561bx) {
                        m37137W();
                    }
                    List<CommentListBean> list2 = this.f35563bz;
                    if (list2 != null && list2.size() > 0) {
                        this.f35557bt.setVisibility(8);
                        this.f35476aH.setVisibility(0);
                    }
                }
            } else if (!TextUtils.isEmpty(baseModel.msg)) {
                C10650ay.m36468a(getActivity(), baseModel.msg, 1);
            }
        } else if (baseModel.code == 0) {
            this.f35499ak.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            if (this.f35475aG.m41679a() != null) {
                this.f35475aG.m41679a().m40069a("DOWNLOAD");
            }
            ArrayList arrayList4 = (ArrayList) baseModel.obj;
            this.f35510az = true;
            C9989d.m38529a().m38525a(this.f35469aA.getMovName(), this.f35469aA.getId(), ((DownloadMove) arrayList4.get(0)).getDownId(), this.f35469aA.getCover(), ((DownloadMove) arrayList4.get(0)).getMovSize(), ((DownloadMove) arrayList4.get(0)).getMovAddress(), ((DownloadMove) arrayList4.get(0)).getEncryKey(), this.f35469aA.getVipFlag(), this.f35469aA.getMovPackageId(), this.f35469aA.getMins());
        } else {
            C10650ay.m36468a(getActivity(), baseModel.msg, 1);
        }
    }

    /* renamed from: W */
    private void m37137W() {
        List<CommentListBean> list = this.f35563bz;
        if (list != null && list.size() > 0) {
            this.f35557bt.setVisibility(8);
            this.f35476aH.setVisibility(0);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i != 4) {
            if (i != 10) {
                if (i == 99) {
                    this.f35547bj = true;
                    C8932e.m41311a(C9025c.C9076j.f29974a, C9025c.C9076j.f29974a, C9025c.C9076j.f29976c, this.f35507aw + C10724x.m35987d(this.f35508ax) + C10724x.m35993b(System.currentTimeMillis() - this.f35546bi));
                } else if (i == 222) {
                    if (this.f35561bx) {
                        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.41
                            @Override // java.lang.Runnable
                            public void run() {
                                VideoPlayFragment.this.f35558bu.setVisibility(8);
                                VideoPlayFragment.this.f35559bv.setVisibility(0);
                            }
                        }, 700L);
                        this.f35557bt.setVisibility(0);
                        this.f35476aH.setVisibility(8);
                    }
                    this.refreshLayout.mo33363d();
                } else if (i == 224) {
                    this.f35475aG.remove(this.f35562by);
                    if (!TextUtils.isEmpty(baseModel.msg)) {
                        C10650ay.m36468a(getActivity(), baseModel.msg, 1);
                    }
                } else if (i == 228) {
                    if (this.f35561bx) {
                        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.40
                            @Override // java.lang.Runnable
                            public void run() {
                                VideoPlayFragment.this.f35558bu.setVisibility(8);
                                VideoPlayFragment.this.f35559bv.setVisibility(0);
                            }
                        }, 700L);
                        this.f35557bt.setVisibility(0);
                        this.f35476aH.setVisibility(8);
                    }
                    this.refreshLayout.mo33363d();
                }
            } else if (!TextUtils.isEmpty(baseModel.msg)) {
                C10650ay.m36468a(getActivity(), baseModel.msg, 1);
            }
        } else if (!TextUtils.isEmpty(baseModel.msg)) {
            C10650ay.m36468a(getActivity(), baseModel.msg, 1);
        }
        return false;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleTokenTimeOut(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what != 99) {
            return false;
        }
        this.f35511b.m35753u();
        return false;
    }

    /* renamed from: m */
    public StandardGSYVideoPlayer mo35941p() {
        return this.f35511b;
    }

    @Override // com.one.cucumber.video.VideoFragment
    /* renamed from: g */
    public C11633a mo35944g() {
        return new C11633a().setCacheWithPlay(true).setIsTouchWiget(true).setRotateViewAuto(false).setRotateWithSystem(false).setLockLand(false).setShowFullAnimation(false).setFullHideStatusBar(true).setNeedLockFull(true).setVideoAllCallBack(this).setStartAfterPrepared(false).setPlayTag("videoplayer1").setPlayPosition(1);
    }

    @Override // com.one.cucumber.video.VideoFragment
    /* renamed from: i */
    public boolean mo35942i() {
        return this.f35449E;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_video_play;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        addClickListener(C8607R.C8610id.download_image, C8607R.C8610id.ad_image, C8607R.C8610id.know_detail, C8607R.C8610id.img_ad_back, C8607R.C8610id.tv_jump_ad, C8607R.C8610id.tv_favor_num);
    }

    /* renamed from: n */
    public void m36995n() {
        final C11019c cVar;
        if (this.f36541ad != null) {
            this.f36541ad.setEnable(false);
            this.f35511b.setAutoFullWithSize(true);
            m35945a(false);
        }
        if (this.f35511b.isIfCurrentIsFullscreen()) {
            cVar = new C11019c(getActivity(), DensityUtil.dip2px(274.0f));
            cVar.m35009a(C8607R.C8611layout.view_show_share_device_full_screen);
        } else {
            cVar = new C11019c(getActivity());
            cVar.m35009a(C8607R.C8611layout.view_show_share_device);
        }
        cVar.m35002b(C8607R.C8610id.iv_cancle).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.-$$Lambda$VideoPlayFragment$3qHV0tOQVJ4hoxEKKKvwKuMSNxo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11019c.this.dismiss();
            }
        });
        ListView listView = (ListView) cVar.m35002b(C8607R.C8610id.list_view);
        final List<C16609c> e = C16598b.m22283a().m22265e();
        listView.setAdapter((ListAdapter) new BaseAdapter() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.42
            @Override // android.widget.Adapter
            public Object getItem(int i) {
                return null;
            }

            @Override // android.widget.Adapter
            public long getItemId(int i) {
                return 0L;
            }

            @Override // android.widget.Adapter
            public int getCount() {
                return e.size();
            }

            @Override // android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                if (view == null) {
                    view = LayoutInflater.from(VideoPlayFragment.this.getContext()).inflate(C8607R.C8611layout.item_share_tv_info, viewGroup, false);
                }
                ImageView imageView = (ImageView) view.findViewById(C8607R.C8610id.iv_icon);
                TextView textView = (TextView) view.findViewById(C8607R.C8610id.tv_name);
                if (VideoPlayFragment.this.f35511b.isIfCurrentIsFullscreen()) {
                    imageView.setImageResource(C8607R.C8609drawable.tv_white);
                    textView.setTextColor(-1);
                } else {
                    imageView.setImageResource(C8607R.C8609drawable.f27760tv);
                }
                textView.setText(((C16609c) e.get(i)).m22230a());
                return view;
            }
        });
        listView.setOnItemClickListener(new C1047643(e, cVar));
        if (this.f35511b.isIfCurrentIsFullscreen()) {
            cVar.showAtLocation(findViewById(C8607R.C8610id.root), 5, 0, 0);
        } else {
            cVar.m35004a(findViewById(C8607R.C8610id.root));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.video.VideoPlayFragment$43 */
    /* loaded from: classes4.dex */
    public class C1047643 implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        final /* synthetic */ List f35654a;

        /* renamed from: b */
        final /* synthetic */ C11019c f35655b;

        C1047643(List list, C11019c cVar) {
            this.f35654a = list;
            this.f35655b = cVar;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C16609c cVar = (C16609c) this.f35654a.get(i);
            C16598b.m22283a().m22279a(((C16609c) this.f35654a.get(i)).m22225c());
            C16598b.m22283a().m22277a(VideoPlayFragment.this.f35511b.f36582Q, VideoPlayFragment.this.f35511b.getCurrentPositionWhenPlaying(), new C104771());
        }

        /* renamed from: com.one.cucumber.ui.video.VideoPlayFragment$43$1 */
        /* loaded from: classes4.dex */
        class C104771 implements C16598b.AbstractC16606b {
            C104771() {
            }

            @Override // com.wilbur.clingdemo.C16598b.AbstractC16606b
            /* renamed from: a */
            public void mo22244a() {
                VideoPlayFragment.this.f35511b.post(new Runnable() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.43.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C1047643.this.f35655b.dismiss();
                        VideoPlayFragment.this.f35511b.setShareUI(new VideoPlayer.AbstractC10808b() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.43.1.1.1
                            @Override // com.one.cucumber.video.VideoPlayer.AbstractC10808b
                            /* renamed from: a */
                            public void mo35461a() {
                                VideoPlayFragment.this.m36995n();
                            }
                        });
                    }
                });
            }

            @Override // com.wilbur.clingdemo.C16598b.AbstractC16606b
            /* renamed from: b */
            public void mo22238b() {
                if (VideoPlayFragment.this.getActivity() != null) {
                    VideoPlayFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.43.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            VideoPlayFragment.this.f35511b.m35793d();
                        }
                    });
                }
            }

            @Override // com.wilbur.clingdemo.C16598b.AbstractC16606b
            /* renamed from: c */
            public void mo22235c() {
                if (VideoPlayFragment.this.getActivity() != null) {
                    VideoPlayFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.43.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            VideoPlayFragment.this.f35511b.m35793d();
                        }
                    });
                }
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initExtras() {
        super.initExtras();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f35507aw = arguments.getInt("movid");
            this.f35473aE = arguments.getString("movieName");
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35575cd = (TextView) findViewById(C8607R.C8610id.tv_favor_num);
        this.f35606m = (TextView) findViewById(C8607R.C8610id.tv_jump_ad);
        this.f35535bX = (HeadVideoPlayer) findViewById(C8607R.C8610id.head_video_player);
        this.f35521bJ = (RelativeLayout) findViewById(C8607R.C8610id.rl_user_info);
        this.f35522bK = (CircleImageView) findViewById(C8607R.C8610id.img_upload_avatar);
        this.f35526bO = (AttentionStateButton) findViewById(C8607R.C8610id.tv_focus_button);
        this.f35525bN = (TextView) findViewById(C8607R.C8610id.tv_focus_fans_num);
        this.f35523bL = (TextView) findViewById(C8607R.C8610id.tv_upload_name);
        this.f35524bM = (UserBadgeView) findViewById(C8607R.C8610id.badge_view);
        this.f35524bM.setVisibility(8);
        this.f35468a = (NestedScrollView) findViewById(C8607R.C8610id.easy_common);
        this.f35496ah = (TextView) findViewById(C8607R.C8610id.tv_original_flag);
        this.f35497ai = (TextView) findViewById(C8607R.C8610id.tv_video_title);
        m37128a(0, this.f35473aE);
        this.f35511b = (VideoPlayer) findViewById(C8607R.C8610id.video_player);
        this.f35511b.setMovId(this.f35507aw);
        this.f35498aj = (ViewGroup) findViewById(C8607R.C8610id.guess_like_zone);
        this.f35564c = (RecyclerView) findViewById(C8607R.C8610id.guess_like_recyclerView);
        this.f35499ak = (ImageView) findViewById(C8607R.C8610id.download_image);
        this.f35500al = (ImageView) findViewById(C8607R.C8610id.share_image);
        this.f35501am = (LinearLayout) findViewById(C8607R.C8610id.ll_fun);
        this.f35502an = (TextView) findViewById(C8607R.C8610id.detail_click);
        this.f35503ao = (TextView) findViewById(C8607R.C8610id.common_text);
        this.f35597d = (ImageView) findViewById(C8607R.C8610id.iv_nav);
        this.f35598e = (LinearLayout) findViewById(C8607R.C8610id.full_detail);
        this.f35599f = (RelativeLayout) findViewById(C8607R.C8610id.common_times);
        this.f35600g = (RelativeLayout) findViewById(C8607R.C8610id.guess_more);
        this.f35601h = (ImageView) findViewById(C8607R.C8610id.mov_down_img);
        this.f35602i = (ImageView) findViewById(C8607R.C8610id.ad_image);
        this.f35603j = (TextView) findViewById(C8607R.C8610id.ad_count_down);
        this.f35604k = (RelativeLayout) findViewById(C8607R.C8610id.video_ad);
        this.f35605l = (TextView) findViewById(C8607R.C8610id.know_detail);
        this.f35586co = (ViewGroup) findViewById(C8607R.C8610id.girl_data_contrain);
        this.f35586co.setVisibility(8);
        this.f35607n = (ImageView) findViewById(C8607R.C8610id.img_ad_back);
        this.f35608o = (CardView) findViewById(C8607R.C8610id.cardview_video_down_ad);
        this.f35476aH = (RecyclerView) findViewById(C8607R.C8610id.recyclerview_comment_index);
        this.f35450F = findViewById(C8607R.C8610id.view_bottom_line);
        this.f35451G = (RelativeLayout) findViewById(C8607R.C8610id.rl_suspension);
        this.f35452H = (RelativeLayout) findViewById(C8607R.C8610id.rl_detail_title);
        this.f35453I = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_title);
        this.f35454J = findViewById(C8607R.C8610id.view_detail_bottom);
        this.f35455K = findViewById(C8607R.C8610id.view_comment_bottom);
        this.f35456L = (ImageView) findViewById(C8607R.C8610id.img_comment_title);
        this.f35457M = (ImageView) findViewById(C8607R.C8610id.img_detail_tile);
        this.f35458N = (TextView) findViewById(C8607R.C8610id.tv_detail_tile);
        this.f35459O = (TextView) findViewById(C8607R.C8610id.tv_comment_title);
        this.f35460P = findViewById(C8607R.C8610id.view_top);
        this.f35461Q = findViewById(C8607R.C8610id.view_comment);
        this.f35585cn = (TextView) findViewById(C8607R.C8610id.tv_combine_info);
        this.f35585cn.setVisibility(8);
        this.f35584cm = (ViewGroup) findViewById(C8607R.C8610id.comment_feedback_like_zone);
        this.f35584cm.setVisibility(8);
        this.f35463S = (WaveView) findViewById(C8607R.C8610id.wave_view);
        this.f35464T = (RelativeLayout) findViewById(C8607R.C8610id.rl_ad_layout);
        this.f35465U = (TextView) findViewById(C8607R.C8610id.tv_video_feedback);
        this.f35466V = (TextView) findViewById(C8607R.C8610id.tv_playback_times);
        this.f35467W = (LinearLayout) findViewById(C8607R.C8610id.ll_bottom);
        this.f35548bk = (LinearLayout) findViewById(C8607R.C8610id.layout_comment_switch);
        this.f35551bn = (TextView) findViewById(C8607R.C8610id.text_comment_comnum);
        this.f35552bo = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_layout);
        this.f35553bp = (ImageView) findViewById(C8607R.C8610id.img_user_header);
        this.f35554bq = (TextView) findViewById(C8607R.C8610id.tv_comment_input_hint);
        this.f35555br = (TextView) findViewById(C8607R.C8610id.text_comment_redtitle);
        this.f35556bs = (TextView) findViewById(C8607R.C8610id.text_comment_newtitle);
        this.f35557bt = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_empty_layout);
        this.f35558bu = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_loading_show);
        this.f35559bv = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_empty_show);
        this.f35579ch = (RecyclerView) findViewById(C8607R.C8610id.game_recycler_view);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (this.f35469aA != null) {
            if (id == C8607R.C8610id.tv_favor_num) {
                if (this.f35469aA != null) {
                    C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29838d, this.f35469aA.getId() + C10724x.m35987d(this.f35469aA.getMovName()));
                    m37078am();
                }
            } else if (id == C8607R.C8610id.ad_image) {
                m37052b(this.f35593cw);
            } else if (id == C8607R.C8610id.know_detail) {
                m37052b(this.f35593cw);
            } else if (id == C8607R.C8610id.img_ad_back) {
                if (getActivity() != null) {
                    getActivity().finish();
                }
            } else if (id == C8607R.C8610id.tv_jump_ad) {
                C8932e.m41311a(C9025c.C9026a.f29735a, C9025c.C9026a.f29736b, C9025c.C9026a.f29743i);
                if (this.f35566cC > 0) {
                    return;
                }
                if (!m37125a(this.f35536bY)) {
                    m37090ag();
                    m37092af();
                } else if (!this.f35486aR) {
                    m37090ag();
                    m36986s();
                }
            } else if (id == C8607R.C8610id.download_image) {
                C16598b.m22283a().m22267d();
                if (this.f35469aA != null) {
                    UserInfoBean userInfoBean = this.f35470aB;
                    if (userInfoBean == null || userInfoBean.getIsExpired() != 1) {
                        C11042g.m34867a(getActivity(), new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.44
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                                C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                                PromoteActivity.m38495a(VideoPlayFragment.this.getActivity());
                            }
                        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.46
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                                C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b);
                                VipRechargeActivity.m38389a(VideoPlayFragment.this.getActivity());
                            }
                        }, null, this.mContext.getString(C8607R.string.null_remaining_download_times), this.mContext.getString(C8607R.string.null_remaining_download_times_des), "推广获得VIP", getActivity().getString(C8607R.string.txt_purchase_vip), true);
                        return;
                    }
                    C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29840f, this.f35469aA.getId() + C10724x.m35987d(this.f35469aA.getMovName()));
                    m37080al();
                }
            } else if (id == C8607R.C8610id.share_image) {
                if (this.f35469aA != null) {
                    C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29839e, this.f35469aA.getId() + C10724x.m35987d(this.f35469aA.getMovName()));
                    m37082ak();
                }
            } else if (id == C8607R.C8610id.wave_view) {
                PromoteActivity.m38495a(this.mContext);
            } else if (id == C8607R.C8610id.tv_video_feedback) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29843i, this.f35469aA.getId() + C10724x.m35987d(this.f35469aA.getMovName()));
                FeedbackActivity.m38932a(getActivity(), 1);
            } else if (id == C8607R.C8610id.tv_focus_button) {
                if (C10537c.m36867b(getContext()) && this.f35573cb != null) {
                    this.f35470aB = C10633an.m36595a().m36558l();
                    if (this.f35469aA != null) {
                        UserInfoBean userInfoBean2 = this.f35470aB;
                        if (userInfoBean2 == null || !userInfoBean2.getMyInviteCode().equals(this.f35469aA.getUploaderInviteCode())) {
                            C10833i.m35640a("moveData.getAttenStatus()" + this.f35469aA.getAttenStatus() + "，detailBean.getAttenStatus()=" + this.f35576ce.getAttenStatus());
                            int attenStatus = this.f35469aA.getAttenStatus();
                            if (attenStatus == 0) {
                                this.f35573cb.setType(2);
                                this.f35527bP = 2;
                                this.f35469aA.setAttenStatus(2);
                                m37053b(2);
                                if (this.f35574cc == 0) {
                                    TextView textView = this.f35525bN;
                                    textView.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35986e(this.f35469aA.getUploadUserFans() + 1) + "", getResources().getString(C8607R.string.fans_number)));
                                } else {
                                    TextView textView2 = this.f35525bN;
                                    textView2.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35986e(this.f35469aA.getUploadUserFans()) + "", getResources().getString(C8607R.string.fans_number)));
                                }
                                EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                                EventBus.getDefault().post(new RefreshUploadVideosEvent(this.f35573cb, -1));
                                EventBus.getDefault().post(new RefreshAttentionEvent(this.f35573cb.getMyInviteCode(), 1));
                            } else if (attenStatus == 1 || attenStatus == 2 || attenStatus == 3) {
                                C11042g.m34867a(getActivity(), new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.47
                                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                                    public void refreshAction(Object obj) {
                                        VideoPlayFragment.this.f35573cb.setType(0);
                                        VideoPlayFragment.this.f35527bP = 0;
                                        VideoPlayFragment.this.f35469aA.setAttenStatus(0);
                                        VideoPlayFragment.this.m37053b(0);
                                        if (VideoPlayFragment.this.f35574cc == 0) {
                                            TextView textView3 = VideoPlayFragment.this.f35525bN;
                                            textView3.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35986e(VideoPlayFragment.this.f35469aA.getUploadUserFans()) + "", VideoPlayFragment.this.getResources().getString(C8607R.string.fans_number)));
                                        } else {
                                            TextView textView4 = VideoPlayFragment.this.f35525bN;
                                            textView4.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35986e(VideoPlayFragment.this.f35469aA.getUploadUserFans() - 1) + "", VideoPlayFragment.this.getResources().getString(C8607R.string.fans_number)));
                                        }
                                        EventBus.getDefault().post(new RefreshUploadVideosEvent(VideoPlayFragment.this.f35573cb, -1));
                                        EventBus.getDefault().post(new RefreshAttentionEvent(VideoPlayFragment.this.f35573cb.getMyInviteCode(), 0));
                                    }
                                }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.48
                                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                                    public void refreshAction(Object obj) {
                                    }
                                }, null, getResources().getString(C8607R.string.cancel_attention), "", getActivity().getResources().getString(C8607R.string.pay_txt_confirm), getActivity().getResources().getString(C8607R.string.cancel), false);
                            }
                        } else {
                            C10650ay.m36469a(getActivity(), C8607R.string.no_attention_myself, 1);
                        }
                    }
                }
            } else if (id == C8607R.C8610id.img_upload_avatar && this.f35469aA != null) {
                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30001i, this.f35469aA.getUploaderInviteCode() + C10724x.m35987d(this.f35469aA.getMovName()));
                UserSpaceActivity.m38661a(getActivity(), this.f35469aA.getUploaderInviteCode(), "视频详情");
            }
        }
    }

    /* renamed from: com.one.cucumber.ui.video.VideoPlayFragment$a */
    /* loaded from: classes4.dex */
    class DialogInterface$OnClickListenerC10518a implements DialogInterface.OnClickListener {
        DialogInterface$OnClickListenerC10518a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            PromoteActivity.m38495a(VideoPlayFragment.this.mContext);
        }
    }

    /* renamed from: o */
    public VideoPlayer m36993o() {
        return (VideoPlayer) this.f35511b.getCurrentPlayer();
    }

    /* renamed from: q */
    public OrientationUtils m36990q() {
        return this.f36541ad;
    }

    @Override // com.one.cucumber.video.VideoFragment, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
        super.mo33101d(str, objArr);
        C10833i.m35640a("1onPrepared" + this.f35511b.getCurrentVideoHeight() + ",videoPlayer.getCurrentVideoWidth()=" + this.f35511b.getCurrentVideoWidth());
        if (!this.f35529bR) {
            C10833i.m35640a("2onPrepared" + this.f35511b.getCurrentVideoHeight() + ",videoPlayer.getCurrentVideoWidth()=" + this.f35511b.getCurrentVideoWidth());
            C10633an.m36595a().m36584a(C8911g.f29060au, 1);
            C10633an a = C10633an.m36595a();
            a.m36582a(C8911g.f29059at, this.f35507aw + "");
            C10537c.m36880a(this.mContext, this.f35507aw, this.f35508ax, true, 0, 0);
        }
        C10833i.m35640a("videoPlayer.getCurrentVideoHeight()=" + this.f35511b.getCurrentVideoHeight() + ",videoPlayer.getCurrentVideoWidth()=" + this.f35511b.getCurrentVideoWidth());
        if (this.f35565cA) {
            C10833i.m35640a("触发的mIsAddress============" + this.f35565cA);
            C10833i.m35640a("触发的mIsAddress============" + this.f35565cA);
            this.f35565cA = false;
            m37167H();
        }
        if (this.f35589cr) {
            C10833i.m35640a("触发了播完片头广告还没缓冲成功，startPlayer的videoPlayer.getCurrentPlayer()=" + this.f35511b.getCurrentPlayer().getCurrentState());
            m37062au();
            this.f35511b.m35745y();
            this.f35589cr = false;
        }
        if (getActivity() != null && getActivity().getWindow() != null) {
            getActivity().getWindow().addFlags(128);
        }
    }

    @Override // com.one.cucumber.video.VideoFragment, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: u */
    public void mo33084u(String str, Object... objArr) {
        super.mo33084u(str, objArr);
        C10833i.m35640a("VideoFragment,onPlayError");
        if (!this.f35529bR) {
            C10633an.m36595a().m36584a(C8911g.f29060au, -1);
        }
        C10833i.m35640a("VideoFragment,onPlayError1");
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35494a(int i, int i2) {
        C10833i.m35640a("VideoFragment,onPlayErrorLog");
        this.f36543af.removeCallbacks(this.f36544ag);
        C10537c.m36880a(this.mContext, this.f35507aw, this.f35508ax, false, i, i2);
        C10833i.m35640a("VideoFragment,onPlayErrorLog1");
    }

    /* renamed from: r */
    public void m36988r() {
        C10833i.m35640a("VideoFragment,uploadDuration");
        int currentTimeMillis = (int) ((System.currentTimeMillis() - m36993o().f36619ad) / 1000);
        int i = m36993o().f36616aa;
        int i2 = (int) (m36993o().f36620ae / 1000);
        int i3 = (int) (m36993o().f36621af / 1000);
        C10833i.m35640a("VideoFragment,uploadDuration1");
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29110F);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userBrowId", this.f35609p);
            jSONObject.put("durationSec", currentTimeMillis);
            jSONObject.put("dragCount", i);
            jSONObject.put("loadDuration", i2);
            jSONObject.put("waitDuration", i3);
            C10833i.m35640a("VideoFragment,uploadDuration2");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C10833i.m35640a("VideoFragment,uploadDuration3");
        cucumberParams.setAsJsonContent(true);
        cucumberParams.setBodyContent(jSONObject.toString());
        if (m36993o().f36619ad > 0) {
            C10833i.m35640a("VideoFragment,uploadDuration4");
        }
        C10833i.m35640a("VideoFragment,uploadDuration5");
    }

    /* renamed from: X */
    private int m37135X() {
        int b = (int) C10714r.m36109b();
        int i = (b * 9) / 16;
        this.f35544bg = i;
        this.f35545bh = b;
        this.f35560bw = i;
        return this.f35560bw;
    }

    /* renamed from: Y */
    private void m37133Y() {
        if (this.f35549bl == null) {
            this.f35549bl = VideoCommentInputDialogFragment.m40025a(this.f35507aw, "", true, 0, 0);
            this.f35549bl.setTargetFragment(this, 224);
            this.f35549bl.m40026a(1);
        }
        this.f35554bq.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.49
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29832e, VideoPlayFragment.this.f35507aw + C10724x.m35987d(VideoPlayFragment.this.f35508ax));
                if (C10537c.m36867b(VideoPlayFragment.this.getContext())) {
                    VideoPlayFragment.this.f35549bl.m40017a(true);
                    VideoPlayFragment.this.f35549bl.m40026a(1);
                    if (VideoPlayFragment.this.getFragmentManager() != null) {
                        VideoPlayFragment.this.f35549bl.show(VideoPlayFragment.this.getFragmentManager(), VideoPlayFragment.this.f35550bm);
                    }
                }
            }
        });
        m37131Z();
    }

    /* renamed from: Z */
    private void m37131Z() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getUserCls() == 1) {
            this.f35514bC = false;
            return;
        }
        C8930b.m41342a(this.f35553bp, l.getIcon());
        this.f35514bC = true;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void initRefreshLayout() {
        super.initRefreshLayout();
        this.refreshLayout.mo33364c(false);
        this.refreshLayout.mo33368b(true);
        this.refreshLayout.mo33360d(false);
        this.refreshLayout.mo33335m(false);
        this.refreshLayout.mo33344i(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        m37037c(this.f35517bF);
    }

    /* renamed from: aa */
    private void m37102aa() {
        if (this.f35475aG == null) {
            this.f35561bx = true;
            this.f35476aH.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
            this.f35475aG = new VideoCommentAdapter(this.mContext, CommentChannel.VIDEO_DETAIL, C8607R.C8611layout.item_video_comment_index, getFragmentManager(), m37135X(), this.f35476aH, this.f35470aB, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.50
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    VideoPlayFragment.this.m37078am();
                }
            }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.51
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    if (VideoPlayFragment.this.f35470aB == null || VideoPlayFragment.this.f35470aB.getIsExpired() == 1) {
                        C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29840f, VideoPlayFragment.this.f35469aA.getId() + C10724x.m35987d(VideoPlayFragment.this.f35469aA.getMovName()));
                        VideoPlayFragment.this.m37080al();
                        return;
                    }
                    C11042g.m34867a(VideoPlayFragment.this.getActivity(), new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.51.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj2) {
                            C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                            PromoteActivity.m38495a(VideoPlayFragment.this.getActivity());
                        }
                    }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.51.2
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj2) {
                            C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b);
                            VipRechargeActivity.m38389a(VideoPlayFragment.this.getActivity());
                        }
                    }, null, VideoPlayFragment.this.mContext.getString(C8607R.string.null_remaining_download_times), VideoPlayFragment.this.mContext.getString(C8607R.string.null_remaining_download_times_des), "推广获得VIP", VideoPlayFragment.this.getActivity().getString(C8607R.string.txt_purchase_vip), true);
                }
            }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.52
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    VideoPlayFragment.this.m37082ak();
                }
            });
            this.f35476aH.setAdapter(this.f35475aG);
        }
        m37100ab();
        this.f35468a.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.53
            @Override // android.support.p019v4.widget.NestedScrollView.OnScrollChangeListener
            public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                if (i2 == nestedScrollView.getChildAt(0).getMeasuredHeight() - nestedScrollView.getMeasuredHeight()) {
                    VideoPlayFragment.this.f35476aH.setNestedScrollingEnabled(true);
                } else {
                    VideoPlayFragment.this.f35476aH.setNestedScrollingEnabled(false);
                }
                float top2 = VideoPlayFragment.this.f35461Q.getTop() - ((int) C10714r.m36114a(50.0f));
                float f = i2;
                if (f > VideoPlayFragment.this.f35450F.getTop()) {
                    if (VideoPlayFragment.this.f35451G.getVisibility() == 8) {
                        C10680c.m36330a(VideoPlayFragment.this.f35451G, 0.0f, 0.0f, -1.0f, 0.0f);
                        VideoPlayFragment.this.f35451G.setVisibility(0);
                        VideoPlayFragment.this.f35453I.setClickable(true);
                        VideoPlayFragment.this.f35452H.setClickable(true);
                        if (VideoPlayFragment.this.f35512bA == 1 && !VideoPlayFragment.this.f35531bT) {
                            VideoPlayFragment.this.f35531bT = true;
                            VideoPlayFragment.this.f35558bu.setVisibility(0);
                            VideoPlayFragment.this.f35559bv.setVisibility(8);
                            VideoPlayFragment.this.f35557bt.setVisibility(0);
                            VideoPlayFragment.this.m37043c(-1);
                        }
                    }
                    if (f >= top2) {
                        VideoPlayFragment.this.m37021f(1);
                    } else {
                        VideoPlayFragment.this.m37021f(0);
                    }
                } else if (VideoPlayFragment.this.f35451G.getVisibility() == 0) {
                    C10680c.m36330a(VideoPlayFragment.this.f35451G, 0.0f, 0.0f, 0.0f, -1.0f);
                    VideoPlayFragment.this.f35451G.setVisibility(8);
                    VideoPlayFragment.this.f35453I.setClickable(false);
                    VideoPlayFragment.this.f35452H.setClickable(false);
                }
            }
        });
        this.f35556bs.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.54
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoPlayFragment.this.f35556bs.setBackgroundResource(C8607R.C8609drawable.shape_15_theme);
                VideoPlayFragment.this.f35556bs.setTextColor(VideoPlayFragment.this.getResources().getColor(C8607R.color.dd_title));
                VideoPlayFragment.this.f35555br.setBackground(null);
                VideoPlayFragment.this.f35555br.setTextColor(VideoPlayFragment.this.getResources().getColor(C8607R.color.desc));
                VideoPlayFragment.this.refreshLayout.mo33368b(true);
                VideoPlayFragment.this.showWaitingDialog();
                VideoPlayFragment.this.f35561bx = true;
                VideoPlayFragment.this.f35517bF = true;
                if (VideoPlayFragment.this.f35475aG != null) {
                    VideoPlayFragment.this.f35475aG.setNewData(null);
                }
                VideoPlayFragment.this.m37043c(-1);
            }
        });
        this.f35555br.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.55
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoPlayFragment.this.f35555br.setBackgroundResource(C8607R.C8609drawable.shape_15_theme);
                VideoPlayFragment.this.f35555br.setTextColor(VideoPlayFragment.this.getResources().getColor(C8607R.color.dd_title));
                VideoPlayFragment.this.f35556bs.setBackground(null);
                VideoPlayFragment.this.f35556bs.setTextColor(VideoPlayFragment.this.getResources().getColor(C8607R.color.desc));
                VideoPlayFragment.this.refreshLayout.mo33368b(true);
                VideoPlayFragment.this.showWaitingDialog();
                VideoPlayFragment.this.f35561bx = true;
                VideoPlayFragment.this.f35517bF = false;
                VideoPlayFragment.this.f35519bH = 1;
                if (VideoPlayFragment.this.f35475aG != null) {
                    VideoPlayFragment.this.f35475aG.setNewData(null);
                }
                VideoPlayFragment videoPlayFragment = VideoPlayFragment.this;
                videoPlayFragment.m37035d(videoPlayFragment.f35519bH);
            }
        });
    }

    /* renamed from: ab */
    private int m37100ab() {
        this.f35548bk.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return this.f35548bk.getMeasuredHeight();
    }

    /* renamed from: b */
    private void m37045b(boolean z) {
        if (z) {
            if (this.f35561bx) {
                List<CommentListBean> list = this.f35563bz;
                if (list != null && list.size() > 0) {
                    this.f35475aG.addData((Collection) this.f35563bz);
                }
                this.f35561bx = false;
                if (this.f35563bz == null) {
                    this.f35557bt.setVisibility(0);
                    this.f35559bv.setVisibility(0);
                    this.f35476aH.setVisibility(8);
                    this.refreshLayout.mo33368b(false);
                    return;
                }
                return;
            }
            this.refreshLayout.mo33363d();
            List<CommentListBean> list2 = this.f35563bz;
            if (list2 == null || list2.size() <= 0) {
                this.refreshLayout.mo33368b(false);
            } else {
                this.f35475aG.addData((Collection) this.f35563bz);
            }
        } else if (this.f35561bx) {
            List<CommentListBean> list3 = this.f35563bz;
            if (list3 != null && list3.size() > 0) {
                this.f35475aG.addData((Collection) this.f35563bz);
            }
            this.f35561bx = false;
            if (this.f35563bz == null) {
                this.f35557bt.setVisibility(0);
                this.f35559bv.setVisibility(0);
                this.f35476aH.setVisibility(8);
                this.refreshLayout.mo33368b(false);
            }
        } else {
            this.refreshLayout.mo33363d();
            List<CommentListBean> list4 = this.f35563bz;
            if (list4 == null || list4.size() <= 0) {
                this.refreshLayout.mo33368b(false);
            } else {
                this.f35475aG.addData((Collection) this.f35563bz);
            }
        }
    }

    /* renamed from: c */
    private void m37037c(boolean z) {
        if (z) {
            List<CommentListBean> list = this.f35563bz;
            int size = list == null ? 0 : list.size();
            if (size != 0) {
                m37043c(this.f35563bz.get(size - 1).getId());
                return;
            }
            return;
        }
        this.f35519bH++;
        m37035d(this.f35519bH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37043c(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29134aC, 3);
        cucumberParams.addParameter("movId", Integer.valueOf(this.f35507aw));
        cucumberParams.addParameter("maxId", Integer.valueOf(i));
        cucumberParams.addParameter("channel", 1);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 222, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.57
        }.getType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m37035d(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29135aD, 3);
        cucumberParams.addParameter("movId", Integer.valueOf(this.f35507aw));
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter("channel", 1);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 228, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.58
        }.getType()));
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 224 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            m37047b(extras.getString("comment_text"));
        }
    }

    /* renamed from: b */
    private void m37047b(String str) {
        this.f35475aG.addData(this.f35562by, (int) m37112a(str, C10633an.m36595a().m36558l()));
        m37038c(str);
    }

    /* renamed from: c */
    private void m37038c(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29137aF);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", this.f35507aw);
            jSONObject.put("msg", str);
            jSONObject.put("channel", CommentChannel.VIDEO_DETAIL.getType());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 224, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.59
        }.getType()));
    }

    /* renamed from: e */
    private void m37028e(int i) {
        C10650ay.m36468a(getActivity(), getString(C8607R.string.comment_input_sucess_message), 1);
        if (this.f35515bD) {
            this.f35516bE++;
            this.f35551bn.setText(C10724x.m35986e(this.f35516bE) + getString(C8607R.string.comment));
            this.f35503ao.setText(C10724x.m35986e(this.f35516bE) + getResources().getString(C8607R.string.comment));
        }
        CommentListBean commentListBean = this.f35475aG.getData().get(this.f35562by);
        commentListBean.setStrTime(getString(C8607R.string.comment_content_message_state_two));
        commentListBean.setId(i);
        this.f35475aG.getData().set(this.f35562by, commentListBean);
        this.f35475aG.refreshNotifyItemChanged(this.f35562by);
    }

    /* renamed from: a */
    private CommentListBean m37112a(String str, UserInfoBean userInfoBean) {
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
        VideoDetail videoDetail = this.f35576ce;
        if (videoDetail != null && !TextUtils.isEmpty(videoDetail.getUploaderInviteCode())) {
            commentListBean.setHasAuthor(this.f35576ce.getUploaderInviteCode().equals(userInfoBean.getMyInviteCode()));
        }
        return commentListBean;
    }

    /* renamed from: d */
    private void m37030d(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m37028e(Integer.valueOf(jsonReader.nextString()).intValue());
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

    /* renamed from: e */
    private void m37023e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("dataExt");
            this.f35516bE = jSONObject.getInt("cnt");
            jSONObject.getString("strCnt");
            this.f35512bA = jSONObject.getInt("switch_discuz_show");
            this.f35513bB = jSONObject.getInt("switch_discuz_talk");
            if (this.f35516bE < 1000) {
                this.f35515bD = true;
                TextView textView = this.f35551bn;
                textView.setText(C10724x.m35986e(this.f35516bE) + getString(C8607R.string.comment));
            } else {
                this.f35515bD = false;
                TextView textView2 = this.f35551bn;
                textView2.setText(C10724x.m35986e(this.f35516bE) + getString(C8607R.string.comment));
            }
            m37098ac();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: ac */
    private void m37098ac() {
        if (this.f35512bA == 0) {
            this.f35554bq.setVisibility(8);
            this.f35553bp.setVisibility(8);
            this.f35548bk.setVisibility(8);
            this.f35599f.setVisibility(8);
        } else {
            this.f35548bk.setVisibility(0);
            this.f35599f.setVisibility(0);
            if (this.f35513bB == 0) {
                this.f35554bq.setVisibility(8);
                this.f35553bp.setVisibility(8);
            } else {
                this.f35548bk.setVisibility(0);
                this.f35599f.setVisibility(0);
            }
        }
        this.f35475aG.m41678a(this.f35513bB);
    }

    public void onEventMainThread(ChangeZanStateEvent changeZanStateEvent) {
        int i = changeZanStateEvent.changeZanStatePosition;
        CommentListBean commentListBean = this.f35475aG.getData().get(i);
        int upCnt = commentListBean.getUpCnt() + 1;
        if (upCnt < 1000) {
            commentListBean.setUpCnt(upCnt);
        }
        commentListBean.setIAmUped(1);
        this.f35475aG.getData().set(i, commentListBean);
        this.f35475aG.refreshNotifyItemChanged(i);
    }

    public void onEventMainThread(ShareEvent shareEvent) {
        C10833i.m35640a("长视频的分享");
        C10537c.m36882a(getActivity(), this.f35507aw, m37096ad(), this.f35469aA.getAddress().getShareUrl(), 1);
    }

    /* renamed from: ad */
    private String m37096ad() {
        TextView textView = this.f35497ai;
        return textView != null ? textView.getText().toString().trim() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public void m37128a(int i, String str) {
        TextView textView = this.f35497ai;
        if (textView == null) {
            return;
        }
        if (i != 1) {
            TextView textView2 = this.f35496ah;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            this.f35497ai.setText(str);
        } else if (this.f35496ah != null) {
            textView.setText("          " + str);
            this.f35496ah.setVisibility(0);
        } else {
            textView.setText(str);
        }
    }

    public void onEventMainThread(GirlMovChangeEvent girlMovChangeEvent) {
        if (System.currentTimeMillis() - this.f35520bI < 1000) {
            this.f35520bI = System.currentTimeMillis();
            return;
        }
        this.f35520bI = System.currentTimeMillis();
        m36988r();
        this.f35507aw = girlMovChangeEvent.getMovId();
        this.f35511b.setStartAfterPrepared(false);
        this.f35511b.setMovName("");
        this.f35511b.getCurrentPlayer().onVideoPause();
        HeadVideoPlayer headVideoPlayer = this.f35535bX;
        if (headVideoPlayer != null) {
            headVideoPlayer.setStartAfterPrepared(false);
            this.f35535bX.getCurrentPlayer().onVideoPause();
        }
        if (!TextUtils.isEmpty(girlMovChangeEvent.getMovName())) {
            this.f35473aE = girlMovChangeEvent.getMovName();
            m37128a(0, this.f35473aE);
        }
        if (this.f36541ad != null) {
            this.f36541ad.setEnable(false);
        }
        this.f35511b.m35919E();
        m37044c();
        this.f35561bx = true;
        this.f35492aX = false;
        this.f35527bP = -1;
    }

    /* renamed from: ae */
    private void m37094ae() {
        this.f35487aS.m17132a();
        this.f35487aS.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.60
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                TextView textView = VideoPlayFragment.this.f35603j;
                textView.setText(VideoPlayFragment.this.f35477aI + " S");
                if (VideoPlayFragment.this.f35477aI <= 0) {
                    VideoPlayFragment videoPlayFragment = VideoPlayFragment.this;
                    if (!videoPlayFragment.m37125a(videoPlayFragment.f35536bY)) {
                        VideoPlayFragment.this.m37090ag();
                        VideoPlayFragment.this.m37092af();
                    } else {
                        VideoPlayFragment.this.m37090ag();
                        VideoPlayFragment.this.m36986s();
                    }
                }
                if (VideoPlayFragment.this.f35477aI > 0) {
                    VideoPlayFragment.m37059av(VideoPlayFragment.this);
                }
                if (VideoPlayFragment.this.f35566cC <= 0) {
                    VideoPlayFragment.this.f35606m.setText(VideoPlayFragment.this.getResources().getString(C8607R.string.skip_ad));
                } else {
                    TextView textView2 = VideoPlayFragment.this.f35606m;
                    textView2.setText(VideoPlayFragment.this.getResources().getString(C8607R.string.skip_ad) + " (" + VideoPlayFragment.this.f35566cC + ")");
                }
                if (VideoPlayFragment.this.f35566cC > 0) {
                    VideoPlayFragment.m37057ax(VideoPlayFragment.this);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: af */
    public void m37092af() {
        if (m37125a(this.f35536bY)) {
            this.f35535bX.setVisibility(8);
            m36986s();
            return;
        }
        this.f35511b.m35761q();
        if (C10606a.m36724b(8) != null) {
            m37076an();
        }
        if (!this.f35537bZ || this.f35530bS || C10633an.m36595a().m36568e(C8911g.f29018aA)) {
            this.f35604k.setVisibility(8);
            this.f35535bX.setVisibility(8);
            this.f35511b.setVisibility(0);
            m37153O();
            this.f35596cz = false;
            return;
        }
        this.f35596cz = false;
        this.f35604k.setVisibility(8);
        this.f35511b.setVisibility(0);
        this.f35535bX.setVisibility(0);
        this.f35535bX.getCurrentPlayer().setStartAfterPrepared(true);
        this.f35535bX.m35745y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ag */
    public void m37090ag() {
        C17788a aVar = this.f35487aS;
        if (aVar != null) {
            aVar.m17132a();
            this.f35477aI = -5;
        }
    }

    /* renamed from: s */
    public void m36986s() {
        if (!this.f35541bd || !this.f35486aR) {
            this.f35596cz = false;
            this.f35604k.setVisibility(8);
            this.f35511b.setVisibility(0);
            m37088ah();
        }
    }

    /* renamed from: ah */
    private void m37088ah() {
        m37062au();
        this.f35511b.m35763p();
        this.f35511b.getCurrentPlayer().setStartAfterPrepared(true);
        this.f36542ae = true;
        m36993o().f36619ad = System.currentTimeMillis();
        m36993o().f36620ae = System.currentTimeMillis();
        m36993o().f36621af = System.currentTimeMillis();
        this.f35494aZ = 0;
        this.f35511b.m35761q();
        if (C10606a.m36724b(8) != null) {
            m37076an();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        m37086ai();
    }

    /* renamed from: ai */
    private void m37086ai() {
        VideoPlayer videoPlayer;
        this.f35490aV = false;
        if (!this.f35514bC) {
            m37131Z();
        }
        VideoPlayer videoPlayer2 = this.f35511b;
        if (videoPlayer2 != null) {
            if (this.f35572ca) {
                videoPlayer2.m35923C();
                this.f35572ca = false;
            }
            this.f35511b.setBackPlayerState(false);
        }
        if (this.f35595cy || (this.f35604k.getVisibility() == 0 && this.f35477aI >= 1 && this.f35483aO)) {
            TextView textView = this.f35603j;
            textView.setText(this.f35477aI + " S");
            this.f35595cy = false;
            m37094ae();
        }
        this.f35470aB = C10633an.m36595a().m36558l();
        UserInfoBean userInfoBean = this.f35470aB;
        if (userInfoBean != null) {
            this.f35471aC = userInfoBean.getIsExpired();
            this.f35511b.m35757s();
            VideoDetail videoDetail = this.f35469aA;
            if (videoDetail != null && !TextUtils.isEmpty(videoDetail.getUploaderInviteCode()) && this.f35470aB.getMyInviteCode().equals(this.f35469aA.getUploaderInviteCode())) {
                this.f35526bO.setVisibility(8);
            }
        }
        this.f35478aJ = C10633an.m36595a().m36577b(C10633an.f36129a);
        if (this.f35481aM) {
            this.f35511b.getCurrentPlayer().getStartButton().callOnClick();
            this.f35481aM = false;
        }
        if (this.f35486aR) {
            this.f35486aR = false;
            this.f35511b.m35763p();
            this.f35511b.getCurrentPlayer().setStartAfterPrepared(true);
        }
        if (this.f35491aW && !this.f35511b.getBackPlayerState()) {
            this.f35491aW = false;
            this.f35511b.setBackPlayerState(false);
            this.f35511b.getCurrentPlayer().getStartButton().callOnClick();
        }
        if (this.f35567cD) {
            this.f35535bX.getCurrentPlayer().getStartButton().callOnClick();
            this.f35567cD = false;
        }
        if (this.f35569cF) {
            this.f35569cF = false;
            this.f35535bX.m35763p();
            this.f35535bX.getCurrentPlayer().setStartAfterPrepared(true);
        }
        if (this.f35568cE && !this.f35535bX.getBackPlayerState()) {
            this.f35568cE = false;
            this.f35535bX.setBackPlayerState(false);
            this.f35535bX.getCurrentPlayer().getStartButton().callOnClick();
        }
        if (this.f35581cj && !(C8944c.m41282b(this.f35507aw) == null && C8943b.m41290b(this.f35507aw) == null)) {
            C10833i.m35640a("触发了热点视频的观看处理,videoPlayer.isPause()=" + this.f35511b.isPause() + ",触发了热点视频的观看处理,videoPlayer.getCurrentPlayer().isPause()=" + this.f35511b.getCurrentPlayer().isPause());
            VideoPlayer videoPlayer3 = this.f35511b;
            if (!(videoPlayer3 == null || videoPlayer3.getCurrentPlayer() == null || !this.f35511b.getCurrentPlayer().isPause())) {
                C10833i.m35640a("触发了热点视频的观看处理1");
                this.f35511b.m35927A();
                this.f35511b.m35917F();
                if (!this.f35511b.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    this.f35511b.getCurrentPlayer().getStartButton().callOnClick();
                } else {
                    this.f35511b.getCurrentPlayer().onVideoResume();
                }
                this.f35581cj = false;
            }
        }
        if (this.f35582ck && C8942a.m41301a() && (videoPlayer = this.f35511b) != null && videoPlayer.getCurrentPlayer() != null && this.f35511b.getCurrentPlayer().isPause()) {
            this.f35511b.m35917F();
            if (!this.f35511b.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                this.f35511b.getCurrentPlayer().getStartButton().callOnClick();
            } else {
                this.f35511b.getCurrentPlayer().onVideoResume();
            }
            this.f35582ck = false;
        }
        VideoCommentInputDialogFragment videoCommentInputDialogFragment = this.f35549bl;
        if (videoCommentInputDialogFragment != null && videoCommentInputDialogFragment.f31583c != null) {
            VideoCommentInputDialogFragment videoCommentInputDialogFragment2 = this.f35549bl;
            videoCommentInputDialogFragment2.m40014b(videoCommentInputDialogFragment2.f31583c);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        m37084aj();
    }

    /* renamed from: aj */
    private void m37084aj() {
        if (this.f35511b != null) {
            if (this.f35595cy || (this.f35604k.getVisibility() == 0 && this.f35477aI >= 0)) {
                this.f35570cG = this.f35477aI;
                m37090ag();
                if (this.f35477aI < 1) {
                    this.f35477aI = this.f35570cG;
                }
                this.f35483aO = true;
            }
            if (this.f35511b.getCurrentPlayer().isPlaying()) {
                this.f35511b.getCurrentPlayer().getStartButton().callOnClick();
                this.f35481aM = true;
            } else if (this.f35511b.getCurrentPlayer().getCurrentState() == 3 && this.f35604k.getVisibility() == 8) {
                this.f35491aW = true;
                this.f35511b.setBackPlayerState(true);
            } else if (this.f35511b.getCurrentState() == 1 && this.f35604k.getVisibility() == 8) {
                this.f35486aR = true;
                this.f35511b.getCurrentPlayer().setStartAfterPrepared(false);
            }
            if (this.f35535bX.getCurrentPlayer().isPlaying()) {
                this.f35535bX.getCurrentPlayer().getStartButton().callOnClick();
                this.f35567cD = true;
            } else if (this.f35535bX.getCurrentPlayer().getCurrentState() == 3 && this.f35604k.getVisibility() == 8) {
                this.f35568cE = true;
                this.f35535bX.setBackPlayerState(true);
            } else if (this.f35535bX.getCurrentState() == 1 && this.f35604k.getVisibility() == 8) {
                this.f35569cF = true;
                this.f35535bX.getCurrentPlayer().setStartAfterPrepared(false);
            }
            this.f35490aV = true;
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, android.support.p019v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.f35511b != null && this.f35469aA != null && this.f35480aL != null) {
            C10633an.m36595a().m36584a(C10633an.f36129a, this.f35469aA.getId());
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m37161K();
        C3408l lVar = this.f35533bV;
        if (lVar != null) {
            lVar.m60544k();
            this.f35533bV = null;
        }
        if (!this.f35547bj) {
            C8932e.m41311a(C9025c.C9076j.f29974a, C9025c.C9076j.f29974a, C9025c.C9076j.f29977d, this.f35507aw + C10724x.m35987d(this.f35508ax) + C10724x.m35993b(System.currentTimeMillis() - this.f35546bi));
        }
        this.f35511b.getCurrentPlayer().onVideoPause();
        m37090ag();
        this.f35477aI = 10;
        this.f35481aM = false;
        WaveView waveView = this.f35463S;
        if (waveView != null) {
            waveView.m36749c();
        }
        EventBus.getDefault().unregister(this);
        m37074ao();
        AbstractC10532a.m36900a();
    }

    /* renamed from: t */
    public static void m36984t() {
        if (C11665e.m33031a().listener() != null) {
            C11665e.m33031a().listener().onCompletion();
        }
        C11665e.m33031a().releaseMediaPlayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m37021f(int i) {
        if (i == 0) {
            this.f35454J.setVisibility(0);
            this.f35455K.setVisibility(8);
            C8930b.m41347a(this.f35457M, C8607R.C8609drawable.video_detail_icon_selected);
            C8930b.m41347a(this.f35456L, C8607R.C8609drawable.video_comment_icon_normal);
            this.f35458N.setTextAppearance(getActivity(), C8607R.style.title1);
            this.f35459O.setTextAppearance(getActivity(), C8607R.style.subtitle3);
            return;
        }
        this.f35454J.setVisibility(8);
        this.f35455K.setVisibility(0);
        C8930b.m41347a(this.f35457M, C8607R.C8609drawable.video_detail_icon_normal);
        C8930b.m41347a(this.f35456L, C8607R.C8609drawable.video_comment_icon_selected);
        this.f35458N.setTextAppearance(getActivity(), C8607R.style.subtitle3);
        this.f35459O.setTextAppearance(getActivity(), C8607R.style.title1);
    }

    /* renamed from: u */
    public void m36982u() {
        if (this.f35462R == null) {
            this.f35462R = new BriefIntroductionDialog();
        } else {
            this.f35462R = null;
            this.f35462R = new BriefIntroductionDialog();
        }
        if (this.f35469aA != null) {
            BriefIntroductionDialog.m35601a(getActivity(), this.f35469aA, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.61
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ak */
    public void m37082ak() {
        C10537c.m36882a(getActivity(), this.f35507aw, m37096ad(), this.f35469aA.getAddress().getShareUrl(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: al */
    public void m37080al() {
        if (this.f35510az) {
            return;
        }
        if (this.f35469aA.getMovPackageId() != 1 || this.f35469aA.isHasBuy()) {
            C10537c.m36887a(this.f35469aA.getId(), this.f35469aA.getCover(), this, 4);
        } else {
            m36978w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: am */
    public void m37078am() {
        if (!C10537c.m36867b(this.mContext)) {
            this.f35509ay = false;
        } else if (!this.f35509ay) {
            C10537c.m36889a(this.f35507aw, this);
            this.f35509ay = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: an */
    public void m37076an() {
        this.f35493aY.m17132a();
        this.f35494aZ = 0;
        this.f35538ba = 0;
        this.f35492aX = false;
        this.f35493aY.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17730a.m17310a()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.62
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                if (VideoPlayFragment.this.f35511b.getCurrentPlayer().isLoading()) {
                    VideoPlayFragment.m37056ay(VideoPlayFragment.this);
                    if (VideoPlayFragment.this.f35538ba > 15) {
                        VideoPlayFragment.this.f35538ba = 0;
                        C8932e.m41311a(C9025c.C9051ao.f29856a, C9025c.C9051ao.f29856a, C9025c.C9051ao.f29857b, VideoPlayFragment.this.f35507aw + C10724x.m35987d(VideoPlayFragment.this.f35508ax));
                        try {
                            C8985a.m41179b(URLDecoder.decode(VideoPlayFragment.this.f35511b.f36582Q, "utf-8"));
                        } catch (UnsupportedEncodingException e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    VideoPlayFragment.this.f35538ba = 0;
                }
                if (VideoPlayFragment.this.f35511b.getCurrentPlayer().isPlaying()) {
                    VideoPlayFragment.m37109aA(VideoPlayFragment.this);
                }
                if (!VideoPlayFragment.this.f35492aX && VideoPlayFragment.this.f35494aZ >= 120 && C10606a.m36724b(8) != null && VideoPlayFragment.this.f35470aB != null && VideoPlayFragment.this.f35470aB.getIsExpired() != 1) {
                    C10633an.m36595a().m36584a(C8911g.f29056aq, C10633an.m36595a().m36576b(C8911g.f29056aq, 0) + 1);
                    VideoPlayFragment.this.f35511b.setShowAd(true);
                    VideoPlayFragment.this.f35492aX = true;
                    VideoPlayFragment.this.m37074ao();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ao */
    public void m37074ao() {
        C17788a aVar = this.f35493aY;
        if (aVar != null) {
            aVar.m17132a();
        }
    }

    /* renamed from: ap */
    private void m37072ap() {
        PayMovieLengthInfo payMovieLengthInfo = new PayMovieLengthInfo();
        UserInfoBean userInfoBean = this.f35470aB;
        if (userInfoBean != null) {
            payMovieLengthInfo.setUserId(userInfoBean.getUserId());
        }
        int i = this.f35507aw;
        if (i > 0) {
            payMovieLengthInfo.setMovieId(i);
        }
        payMovieLengthInfo.setLocal(false);
        VideoPlayer videoPlayer = this.f35511b;
        if (!(videoPlayer == null || videoPlayer.getCurrentPlayer().getCurrentProgressBar() == null)) {
            int progress = this.f35511b.getCurrentPlayer().getCurrentProgressBar().getProgress();
            if (this.f35511b.getCurrentPlayer().getCurrentProgressBar().getProgress() != 100) {
                payMovieLengthInfo.setPercent("观看至" + progress + "%");
            } else {
                payMovieLengthInfo.setPercent("已看完");
            }
        }
        C10712p.m36122a(payMovieLengthInfo);
    }

    /* renamed from: v */
    public int m36980v() {
        return this.f35507aw;
    }

    /* renamed from: aq */
    private void m37070aq() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29200bP);
        cucumberParams.addParameter("movId", Integer.valueOf(this.f35507aw));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 14, new TypeToken<ArrayList<PlayValidateBean>>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.63
        }.getType()));
    }

    @Override // com.one.cucumber.p292ui.video.AbstractC10552d
    /* renamed from: a */
    public boolean mo36858a() {
        if (!this.f35511b.getCurrentPlayer().isAutoFullWithSize() || !this.f35511b.getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m37022f();
            HeadVideoPlayer headVideoPlayer = this.f35535bX;
            if (headVideoPlayer == null || headVideoPlayer.getVisibility() != 0) {
                return false;
            }
            this.f35535bX.setVideoAllCallBack(null);
            this.f35535bX.getCurrentPlayer().onVideoPause();
            this.f35535bX.getGSYVideoManager().releaseMediaPlayer();
            return false;
        }
        this.f35511b.getCurrentPlayer().getFullscreenButton().callOnClick();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ar */
    public void m37068ar() {
        if (this.f36541ad != null) {
            this.f36541ad.setEnable(false);
        }
        this.f35531bT = false;
        this.f35530bS = false;
        this.f35543bf = false;
        this.f35529bR = false;
    }

    /* renamed from: as */
    private void m37066as() {
        C8940b.m41304b(C8915i.f29296dF, GameBean.class).m41253a(new RequestCallback<GameBean>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.64
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameBean> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    GameDialog.m35370a(VideoPlayFragment.this.getActivity(), VideoPlayFragment.this.findViewById(C8607R.C8610id.root), baseModel2.dataList.get(0));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: at */
    public void m37064at() {
        C8940b.m41304b(C8915i.f29297dG, GameBean.class).m41253a(new RequestCallback<GameBean>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.65
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameBean> baseModel2, boolean z) {
                ArrayList<GameBean> arrayList = baseModel2.dataList;
                if (arrayList.size() > 0) {
                    VideoPlayFragment.this.f35601h.setVisibility(8);
                    VideoPlayFragment.this.f35464T.setVisibility(8);
                    VideoPlayFragment.this.f35579ch.setVisibility(0);
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList.size() > 4) {
                        for (int i = 0; i < 3; i++) {
                            arrayList2.add(arrayList.get(i));
                        }
                        GameBean gameBean = new GameBean();
                        gameBean.setMore(true);
                        arrayList2.add(gameBean);
                    } else {
                        arrayList2.addAll(arrayList);
                    }
                    VideoPlayFragment.this.f35580ci.setNewData(arrayList2);
                } else if (VideoPlayFragment.this.f35469aA == null || VideoPlayFragment.this.f35469aA.getRemainPlayCnt() > 3 || VideoPlayFragment.this.f35470aB == null || VideoPlayFragment.this.f35470aB.getIsExpired() == 1) {
                    VideoPlayFragment.this.m37157M();
                } else {
                    VideoPlayFragment.this.f35608o.setVisibility(8);
                    VideoPlayFragment.this.f35601h.setVisibility(8);
                    VideoPlayFragment.this.f35464T.setVisibility(0);
                    VideoPlayFragment.this.f35579ch.setVisibility(8);
                    TextView textView = VideoPlayFragment.this.f35466V;
                    textView.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35986e(VideoPlayFragment.this.f35469aA.getRemainPlayCnt()) + "", VideoPlayFragment.this.getResources().getString(C8607R.string.remaining_playback_times_3_times)));
                }
            }
        });
    }

    @Override // com.one.cucumber.video.VideoFragment, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: g */
    public void mo33098g(String str, Object... objArr) {
        super.mo33098g(str, objArr);
        if (getActivity() != null && getActivity().getWindow() != null) {
            AbstractC10532a.m36900a();
            getActivity().getWindow().clearFlags(128);
        }
    }

    @Override // com.one.cucumber.video.VideoFragment, com.one.cucumber.video.AbstractC10819c
    /* renamed from: b */
    public void mo35469b(String str, Object... objArr) {
        super.mo35469b(str, objArr);
        if (getActivity() != null && getActivity().getWindow() != null) {
            AbstractC10532a.m36900a();
            getActivity().getWindow().clearFlags(128);
        }
    }

    @Override // com.one.cucumber.video.VideoFragment, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: i */
    public void mo33096i(String str, Object... objArr) {
        super.mo33096i(str, objArr);
        if (getActivity() != null && getActivity().getWindow() != null) {
            AbstractC10532a.m36898b(getActivity());
            getActivity().getWindow().addFlags(128);
        }
    }

    /* renamed from: au */
    private void m37062au() {
        VideoPlayer videoPlayer = this.f35511b;
        if (videoPlayer != null) {
            videoPlayer.m35911I();
        }
    }

    /* renamed from: w */
    public void m36978w() {
        showWaitingDialog();
        C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.66
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0 && VideoPlayFragment.this.f35469aA != null) {
                    C11084p.m34772a(VideoPlayFragment.this.getActivity(), baseModel2.dataList.get(0), VideoPlayFragment.this.f35469aA.getId(), VideoPlayFragment.this.f35469aA.getMovName(), 1, VideoPlayFragment.this.f35469aA.getVipPrice(), VideoPlayFragment.this.f35469aA.getOrignalPrice(), new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.66.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                            VideoPlayFragment.this.m36976x();
                        }
                    }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.66.2
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                        }
                    }, true);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                VideoPlayFragment.this.hideWaitingDialog();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                VideoPlayFragment.this.hideWaitingDialog();
            }
        });
    }

    /* renamed from: x */
    public void m36976x() {
        showWaitingDialog();
        C8940b.m41306a(C8915i.f29326dj, String.class).m41250a("movId", Integer.valueOf(this.f35507aw)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.video.VideoPlayFragment.68
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                VideoPlayFragment.this.hideWaitingDialog();
                EventBus.getDefault().post(new PayMovSuccessRefreshEvent(1));
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                VideoPlayFragment.this.hideWaitingDialog();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                VideoPlayFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: av */
    public void m37060av() {
        m37072ap();
        this.f35511b.getCurrentPlayer().setStartAfterPrepared(false);
        m37068ar();
        this.f35530bS = true;
        this.f35565cA = false;
        this.f35583cl = false;
        m37029e();
    }

    public void onEventMainThread(PayMovSuccessRefreshEvent payMovSuccessRefreshEvent) {
        if (payMovSuccessRefreshEvent.mState == 1) {
            C10833i.m35640a("触发1长视频付费成功刷新");
            this.f35511b.m35747x();
            this.f35511b.m35921D();
            m37029e();
        }
    }

    public void onEventMainThread(VideoDownloadEvent videoDownloadEvent) {
        if (videoDownloadEvent != null && videoDownloadEvent.isStarted()) {
            this.f35510az = true;
            ImageView imageView = this.f35499ak;
            if (imageView != null) {
                imageView.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            }
            VideoCommentAdapter videoCommentAdapter = this.f35475aG;
            if (videoCommentAdapter != null && videoCommentAdapter.m41679a() != null) {
                this.f35475aG.m41679a().m40069a("DOWNLOAD");
            }
        }
    }

    public void onEventMainThread(GameMoneyDialogDismissEvent gameMoneyDialogDismissEvent) {
        try {
            m37086ai();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
