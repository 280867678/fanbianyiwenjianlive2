package com.one.cucumber.p292ui.video;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.widget.NestedScrollView;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import android.text.Html;
import android.text.TextUtils;
import android.util.JsonReader;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.asha.vrlib.AbstractC3307c;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.p099b.C3287a;
import com.asha.vrlib.p099b.C3298i;
import com.danikula.videocache.C4462i;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8614a;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.CommunityGraphicAdapter;
import com.one.cucumber.adapter.CommunityLabelsAdapter;
import com.one.cucumber.adapter.VideoCommentAdapter;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.CommonCount;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.DownloadMove;
import com.one.cucumber.entity.GIfBean;
import com.one.cucumber.entity.PlayValidateBean;
import com.one.cucumber.entity.SwitchVideoModel;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.entity.download.PayMovieLengthInfo;
import com.one.cucumber.entity.event.ChangeZanStateEvent;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.entity.event.GoodColumnEvent;
import com.one.cucumber.entity.event.PayMovSuccessRefreshEvent;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshAttentionRedPointEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.event.ReleaseShortVideoStateEvent;
import com.one.cucumber.entity.event.ShareEvent;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.entity.type.CommentChannel;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.comment.VideoCommentInputDialogFragment;
import com.one.cucumber.p292ui.mine.C9989d;
import com.one.cucumber.p292ui.mine.FeedbackActivity;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import com.one.cucumber.p292ui.video.p297a.C10533a;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.AbstractC10715s;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10632am;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10676ba;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.utils.C10716t;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.video.HeadVideoPlayer;
import com.one.cucumber.video.VideoFragment;
import com.one.cucumber.video.VideoPlayer;
import com.one.cucumber.video.p302b.C10818a;
import com.one.cucumber.video.p303c.C10820a;
import com.one.cucumber.widget.C10987aa;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.CustomWebView;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
import com.shuyu.gsyvideoplayer.C11665e;
import com.shuyu.gsyvideoplayer.p322a.C11633a;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11650g;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import de.greenrobot.event.EventBus;
import de.hdodenhof.circleimageview.CircleImageView;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jaygoo.library.m3u8downloader.C18702e;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.C21620x;
import org.xutils.DbManager;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.one.cucumber.ui.video.CommunityDetailFragment */
/* loaded from: classes4.dex */
public class CommunityDetailFragment extends VideoFragment<StandardGSYVideoPlayer> implements View.OnClickListener, AbstractC10552d {

    /* renamed from: A */
    public static final String f34575A = "DOWNLOAD";

    /* renamed from: B */
    public static final String f34576B = "FAVORITE";

    /* renamed from: C */
    public static final String f34577C = "SHARE";

    /* renamed from: M */
    private static final int f34578M = 13;

    /* renamed from: O */
    private static final int f34579O = 20;

    /* renamed from: k */
    public static final int f34580k = 3;

    /* renamed from: l */
    public static final int f34581l = 4;

    /* renamed from: m */
    public static final int f34582m = 6;

    /* renamed from: n */
    public static final int f34583n = 8;

    /* renamed from: o */
    public static final int f34584o = 10;

    /* renamed from: p */
    public static final int f34585p = 14;

    /* renamed from: q */
    public static final int f34586q = 222;

    /* renamed from: r */
    public static final int f34587r = 228;

    /* renamed from: s */
    public static final int f34588s = 224;

    /* renamed from: t */
    public static final int f34589t = 226;

    /* renamed from: u */
    public static final int f34590u = 227;

    /* renamed from: v */
    public static final int f34591v = 226;

    /* renamed from: D */
    ImageView f34592D;

    /* renamed from: E */
    public TextView f34593E;

    /* renamed from: F */
    public CustomWebView f34594F;

    /* renamed from: G */
    public TextView f34595G;

    /* renamed from: H */
    public View f34596H;

    /* renamed from: I */
    public RecyclerView f34597I;

    /* renamed from: J */
    private TextView f34598J;

    /* renamed from: K */
    private TextView f34599K;

    /* renamed from: L */
    private TextView f34600L;

    /* renamed from: P */
    private String f34602P;

    /* renamed from: Q */
    private boolean f34603Q;

    /* renamed from: R */
    private boolean f34604R;

    /* renamed from: S */
    private UserInfoBean f34605S;

    /* renamed from: T */
    private int f34606T;

    /* renamed from: U */
    private String f34607U;

    /* renamed from: V */
    private String f34608V;

    /* renamed from: W */
    private long f34609W;

    /* renamed from: X */
    private VideoCommentAdapter f34610X;

    /* renamed from: Y */
    private RecyclerView f34611Y;

    /* renamed from: Z */
    private int f34612Z;

    /* renamed from: a */
    NestedScrollView f34613a;

    /* renamed from: aB */
    private boolean f34615aB;

    /* renamed from: aC */
    private Gloading.Holder f34616aC;

    /* renamed from: aD */
    private Gloading.Holder f34617aD;

    /* renamed from: aE */
    private boolean f34618aE;

    /* renamed from: aF */
    private int f34619aF;

    /* renamed from: aG */
    private int f34620aG;

    /* renamed from: aH */
    private long f34621aH;

    /* renamed from: aJ */
    private LinearLayout f34623aJ;

    /* renamed from: aK */
    private VideoCommentInputDialogFragment f34624aK;

    /* renamed from: aM */
    private TextView f34626aM;

    /* renamed from: aN */
    private RelativeLayout f34627aN;

    /* renamed from: aO */
    private ImageView f34628aO;

    /* renamed from: aP */
    private TextView f34629aP;

    /* renamed from: aQ */
    private TextView f34630aQ;

    /* renamed from: aR */
    private TextView f34631aR;

    /* renamed from: aS */
    private RelativeLayout f34632aS;

    /* renamed from: aT */
    private RelativeLayout f34633aT;

    /* renamed from: aU */
    private RelativeLayout f34634aU;

    /* renamed from: aV */
    private int f34635aV;

    /* renamed from: aW */
    private boolean f34636aW;

    /* renamed from: aa */
    private int f34640aa;

    /* renamed from: ah */
    private long f34641ah;

    /* renamed from: ai */
    private SeekBar f34642ai;

    /* renamed from: aj */
    private boolean f34643aj;

    /* renamed from: ak */
    private boolean f34644ak;

    /* renamed from: al */
    private boolean f34645al;

    /* renamed from: am */
    private int f34646am;

    /* renamed from: an */
    private DbManager f34647an;

    /* renamed from: ao */
    private boolean f34648ao;

    /* renamed from: ap */
    private boolean f34649ap;

    /* renamed from: ar */
    private int f34651ar;

    /* renamed from: as */
    private Dialog f34652as;

    /* renamed from: at */
    private boolean f34653at;

    /* renamed from: au */
    private boolean f34654au;

    /* renamed from: av */
    private boolean f34655av;

    /* renamed from: ax */
    private int f34657ax;

    /* renamed from: ay */
    private int f34658ay;

    /* renamed from: az */
    private AbstractC10556h f34659az;

    /* renamed from: b */
    VideoPlayer f34660b;

    /* renamed from: bA */
    private TextView f34661bA;

    /* renamed from: bB */
    private RelativeLayout f34662bB;

    /* renamed from: bC */
    private ImageView f34663bC;

    /* renamed from: bD */
    private RecyclerView f34664bD;

    /* renamed from: bE */
    private RelativeLayout f34665bE;

    /* renamed from: bF */
    private ImageView f34666bF;

    /* renamed from: bG */
    private RelativeLayout f34667bG;

    /* renamed from: bH */
    private CommunityGraphicAdapter f34668bH;

    /* renamed from: bI */
    private ImageView f34669bI;

    /* renamed from: bJ */
    private RelativeLayout f34670bJ;

    /* renamed from: bK */
    private TextView f34671bK;

    /* renamed from: bL */
    private TextView f34672bL;

    /* renamed from: bM */
    private CommunityBean f34673bM;

    /* renamed from: bN */
    private int f34674bN;

    /* renamed from: bO */
    private int f34675bO;

    /* renamed from: bP */
    private ArrayList<String> f34676bP;

    /* renamed from: bQ */
    private View f34677bQ;

    /* renamed from: bR */
    private UserBadgeView f34678bR;

    /* renamed from: bS */
    private TextView f34679bS;

    /* renamed from: bT */
    private TextView f34680bT;

    /* renamed from: bU */
    private TextView f34681bU;

    /* renamed from: bW */
    private C11633a f34683bW;

    /* renamed from: bX */
    private C10818a f34684bX;

    /* renamed from: bY */
    private boolean f34685bY;

    /* renamed from: bb */
    private boolean f34688bb;

    /* renamed from: bc */
    private boolean f34689bc;

    /* renamed from: bd */
    private int f34690bd;

    /* renamed from: bg */
    private int f34693bg;

    /* renamed from: bh */
    private long f34694bh;

    /* renamed from: bi */
    private RelativeLayout f34695bi;

    /* renamed from: bj */
    private CircleImageView f34696bj;

    /* renamed from: bk */
    private TextView f34697bk;

    /* renamed from: bl */
    private AttentionStateButton f34698bl;

    /* renamed from: bn */
    private boolean f34700bn;

    /* renamed from: bo */
    private boolean f34701bo;

    /* renamed from: bq */
    private boolean f34703bq;

    /* renamed from: br */
    private boolean f34704br;

    /* renamed from: bs */
    private C3408l f34705bs;

    /* renamed from: bu */
    private HeadVideoPlayer f34707bu;

    /* renamed from: bv */
    private AddressBean f34708bv;

    /* renamed from: bw */
    private boolean f34709bw;

    /* renamed from: bx */
    private boolean f34710bx;

    /* renamed from: by */
    private FansBean f34711by;

    /* renamed from: bz */
    private int f34712bz;

    /* renamed from: c */
    LinearLayout f34713c;

    /* renamed from: ca */
    private ADBean f34714ca;

    /* renamed from: cc */
    private boolean f34716cc;

    /* renamed from: ce */
    private boolean f34718ce;

    /* renamed from: cf */
    private int f34719cf;

    /* renamed from: cg */
    private boolean f34720cg;

    /* renamed from: ch */
    private boolean f34721ch;

    /* renamed from: ci */
    private boolean f34722ci;

    /* renamed from: cj */
    private int f34723cj;

    /* renamed from: d */
    ImageView f34724d;

    /* renamed from: e */
    TextView f34725e;

    /* renamed from: f */
    RelativeLayout f34726f;

    /* renamed from: g */
    TextView f34727g;

    /* renamed from: h */
    TextView f34728h;

    /* renamed from: i */
    ImageView f34729i;

    /* renamed from: w */
    public boolean f34731w;

    /* renamed from: x */
    View f34732x;

    /* renamed from: y */
    View f34733y;

    /* renamed from: z */
    LinearLayout f34734z;

    /* renamed from: j */
    String f34730j = "";

    /* renamed from: N */
    private final int f34601N = 3;

    /* renamed from: aq */
    private C17788a f34650aq = new C17788a();

    /* renamed from: aw */
    private C17788a f34656aw = new C17788a();

    /* renamed from: aA */
    private final int f34614aA = 120;

    /* renamed from: aI */
    private boolean f34622aI = true;

    /* renamed from: aL */
    private String f34625aL = "comment";

    /* renamed from: aX */
    private int f34637aX = 0;

    /* renamed from: aY */
    private List<CommentListBean> f34638aY = new ArrayList();

    /* renamed from: aZ */
    private int f34639aZ = 1;

    /* renamed from: ba */
    private int f34687ba = 1;

    /* renamed from: be */
    private boolean f34691be = true;

    /* renamed from: bf */
    private int f34692bf = 10;

    /* renamed from: bm */
    private int f34699bm = -1;

    /* renamed from: bp */
    private boolean f34702bp = false;

    /* renamed from: bt */
    private GLSurfaceView f34706bt = null;

    /* renamed from: bV */
    private int f34682bV = -1;

    /* renamed from: bZ */
    private String f34686bZ = "testPlayer";

    /* renamed from: cb */
    private boolean f34715cb = false;

    /* renamed from: cd */
    private boolean f34717cd = false;

    @Override // com.one.cucumber.video.VideoFragment
    /* renamed from: h */
    public void mo35943h() {
    }

    /* renamed from: R */
    static /* synthetic */ int m37670R(CommunityDetailFragment communityDetailFragment) {
        int i = communityDetailFragment.f34612Z;
        communityDetailFragment.f34612Z = i - 1;
        return i;
    }

    /* renamed from: T */
    static /* synthetic */ int m37666T(CommunityDetailFragment communityDetailFragment) {
        int i = communityDetailFragment.f34719cf;
        communityDetailFragment.f34719cf = i - 1;
        return i;
    }

    /* renamed from: U */
    static /* synthetic */ int m37664U(CommunityDetailFragment communityDetailFragment) {
        int i = communityDetailFragment.f34658ay;
        communityDetailFragment.f34658ay = i + 1;
        return i;
    }

    /* renamed from: W */
    static /* synthetic */ int m37660W(CommunityDetailFragment communityDetailFragment) {
        int i = communityDetailFragment.f34657ax;
        communityDetailFragment.f34657ax = i + 1;
        return i;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f34675bO = arguments.getInt(CommunityDetailActivity.f34564c);
        this.f34674bN = arguments.getInt("community_type");
        int i = this.f34674bN;
        if (i == 2 || i == 3 || i == 6) {
            this.f34676bP = arguments.getStringArrayList(CommunityDetailActivity.f34566e);
        } else if (i == 7) {
            this.f34708bv = (AddressBean) arguments.getParcelable(CommunityDetailActivity.f34567f);
        }
        this.f34622aI = true;
        parentInitSpeed(null);
        this.f34609W = System.currentTimeMillis();
        this.f34694bh = System.currentTimeMillis();
        if (C10606a.m36724b(8) != null) {
            m37635aa();
        }
        EventBus.getDefault().post(new ReleaseShortVideoStateEvent(1));
        AbstractC10532a.m36899a(getActivity());
    }

    /* renamed from: b */
    public void m37626b() {
        int b = (int) C10714r.m36109b();
        int i = (b * 9) / 16;
        new LinearLayout.LayoutParams(b, i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(b, i);
        this.f34660b.setLayoutParams(layoutParams);
        this.f34726f.setLayoutParams(layoutParams);
        int i2 = this.f34674bN;
        if (!(i2 == 3 || i2 == 6 || i2 == 10)) {
            this.f34732x.setLayoutParams(layoutParams);
        }
        this.f34707bu.setLayoutParams(layoutParams);
        this.f34635aV = i;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m37626b();
        this.f34659az = new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.1
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CommunityDetailFragment.this.f34657ax = 0;
                CommunityDetailFragment.this.f34655av = false;
                CommunityDetailFragment.this.f34660b.m35761q();
                if (C10606a.m36724b(8) != null) {
                    CommunityDetailFragment.this.m37635aa();
                }
            }
        };
        m37609d();
        this.f34660b.setLockClickListener(new AbstractC11650g() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.12
            @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11650g
            /* renamed from: a */
            public void mo33103a(View view, boolean z) {
                if (CommunityDetailFragment.this.f36541ad != null) {
                    CommunityDetailFragment.this.f36541ad.setEnable(!z);
                    CommunityDetailFragment.this.f34660b.getCurrentPlayer().setRotateViewAuto(!z);
                }
            }
        });
        this.f34642ai = (SeekBar) this.f34660b.findViewById(C8607R.C8610id.progress);
        m37679N();
        initRefreshLayout();
        m37675P();
        this.f34660b.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.23
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CommunityDetailFragment.this.getActivity() != null) {
                    CommunityDetailFragment.this.getActivity().onBackPressed();
                }
            }
        });
        this.f34660b.setmTimeoutListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.34
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CommunityDetailFragment.this.m37617c();
                CommunityDetailFragment.this.f34636aW = true;
                CommunityDetailFragment.this.f34655av = false;
            }
        });
        this.f34617aD = Gloading.getDefault().wrap(this.f34613a).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.43
            @Override // java.lang.Runnable
            public void run() {
                CommunityDetailFragment.this.f34703bq = false;
                CommunityDetailFragment.this.f34636aW = true;
                CommunityDetailFragment.this.f34655av = false;
                CommunityDetailFragment.this.m37581m();
                CommunityDetailFragment.this.m37617c();
            }
        });
        this.f34616aC = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.44
            @Override // java.lang.Runnable
            public void run() {
                CommunityDetailFragment.this.m37581m();
                CommunityDetailFragment.this.m37617c();
                CommunityDetailFragment.this.f34636aW = true;
                CommunityDetailFragment.this.f34655av = false;
            }
        });
        this.f34617aD.showLoading();
        m37617c();
        return this.f34616aC.getWrapper();
    }

    /* renamed from: a */
    private void m37637a(ArrayList<String> arrayList) {
        this.f34668bH = new CommunityGraphicAdapter(getActivity());
        this.f34664bD.setAdapter(this.f34668bH);
        final boolean[] zArr = {false};
        if (arrayList.size() == 1) {
            this.f34664bD.setLayoutManager(new StaggeredGridLayoutManager(1, 1));
        } else {
            this.f34664bD.setLayoutManager(new GridLayoutManager(getActivity(), 3) { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.45
                @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
                public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
                    super.onMeasure(recycler, state, i, i2);
                    if (!zArr[0]) {
                        int measuredWidth = CommunityDetailFragment.this.f34664bD.getMeasuredWidth();
                        int measuredWidth2 = CommunityDetailFragment.this.f34664bD.getMeasuredWidth();
                        CommunityDetailFragment.this.f34668bH.m41991a(measuredWidth / 3);
                        CommunityDetailFragment.this.f34668bH.notifyDataSetChanged();
                        setMeasuredDimension(measuredWidth, measuredWidth2);
                        zArr[0] = true;
                    }
                }
            });
        }
        this.f34668bH.m41985a(arrayList);
        this.f34668bH.notifyDataSetChanged();
    }

    /* renamed from: c */
    public void m37617c() {
        this.f34709bw = false;
        m37691H();
    }

    /* renamed from: t */
    private void m37568t() {
        GSYVideoType.setShowType(0);
        this.f34660b.setEncryKey(0);
        this.f34660b.m35751v();
        mo35944g().setVideoAllCallBack(this).setStartAfterPrepared(false).setPlayTag("videoplayer1").setPlayPosition(1).build((StandardGSYVideoPlayer) this.f34660b);
        if (!m37650a(this.f34708bv)) {
            m37566u();
            this.f34718ce = true;
            return;
        }
        this.f34707bu.setVisibility(8);
        this.f34660b.setVisibility(0);
        m37570s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m37650a(AddressBean addressBean) {
        if (addressBean == null) {
            return true;
        }
        return TextUtils.isEmpty(addressBean.get_$360P()) && TextUtils.isEmpty(addressBean.get_$720P()) && TextUtils.isEmpty(addressBean.get_$480P()) && TextUtils.isEmpty(addressBean.get_$240P()) && TextUtils.isEmpty(addressBean.get_$1080P());
    }

    /* renamed from: d */
    public void m37609d() {
        this.f34698bl.setOnClickListener(this);
        this.f34696bj.setOnClickListener(this);
    }

    /* renamed from: a */
    public void m37653a(int i) {
        if (C10537c.m36867b(this.mContext)) {
            CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29112H);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("movId", this.f34675bO);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            cucumberParams.setBodyContent(jSONObject.toString());
            cucumberParams.setAsJsonContent(true);
            cucumberParams.post(new CucumberCallback(this, 10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m37618b(boolean z) {
        if (z) {
            this.f34698bl.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
        } else {
            this.f34698bl.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
        }
    }

    /* renamed from: a */
    public void m37648a(final CommunityBean communityBean) {
        String b = C10633an.m36595a().m36575b(C8911g.f29064ay, "");
        this.f34660b.setAutoFullWithSize(true);
        if (TextUtils.isEmpty(b) || this.f34702bp || C10633an.m36595a().m36568e(C8911g.f29018aA)) {
            C10624ag.m36660a("TCTT", "initVideoAll，适配器直接播放正片");
            m37615c(communityBean);
            return;
        }
        C4462i[] iVarArr = {C10820a.m35685b(getActivity())};
        this.f34660b.setADEndPlayerVideo(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.46
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C10624ag.m36660a("TCTT", "initVideoAll，setADEndPlayerVideo,mIsSkipAd=" + CommunityDetailFragment.this.f34715cb);
                CommunityDetailFragment.this.m37615c(communityBean);
            }
        });
        this.f34701bo = true;
        this.f34660b.setStartAfterPrepared(this.f34715cb);
        C10624ag.m36660a("TCTT", "initVideoAll，片头缓存mIsHeaderPlayer=" + this.f34701bo + "，mIsSkipAd=" + this.f34715cb);
        int a = C10700h.m36195a().m36194a(C10700h.m36195a().m36189a(b));
        StringBuilder sb = new StringBuilder();
        sb.append(C8915i.m41417a(a));
        sb.append(b);
        String sb2 = sb.toString();
        C10624ag.m36660a("TCTT", "initVideoAll，适配器直接播放片头,testProxyUrl=" + sb2);
        iVarArr[0].m55682a(C10820a.m35686b(), sb2);
        C10820a.m35686b().m35687a(iVarArr[0]);
        this.f34660b.setUp(iVarArr[0].m55678a(sb2), false, "");
        this.f34660b.m35845a(true);
        this.f34660b.m35745y();
    }

    /* renamed from: a */
    public void m37647a(VideoDetail videoDetail) {
        if (videoDetail != null) {
            C10624ag.m36660a("TCTT", "ad播放完结的监听22222");
            boolean z = false;
            this.f34701bo = false;
            this.f34660b.setCoverImg(videoDetail.getCover());
            this.f34660b.m35757s();
            C10624ag.m36660a("TCTT", "detailBean.getVipFlag()=" + videoDetail.getVipFlag() + ",detailBean.getMovName()=" + videoDetail.getMovName());
            this.f34660b.setMovId(videoDetail.getId());
            this.f34660b.setMovName(videoDetail.getMovName());
            this.f34607U = videoDetail.getCover();
            this.f34608V = videoDetail.getMovName();
            VideoPlayer videoPlayer = this.f34660b;
            if (videoDetail.getIsVr() == 1) {
                z = true;
            }
            videoPlayer.setIsVR(z);
            ImageView imageView = new ImageView(this.mContext);
            C8930b.m41333c(imageView, this.f34607U);
            this.f34660b.setThumbImageView(imageView);
            this.f34660b.setCoverImg(this.f34607U);
        }
    }

    /* renamed from: u */
    private void m37566u() {
        mo35944g().setVideoAllCallBack(this).setStartAfterPrepared(false).setPlayTag("videoplayer2").setPlayPosition(2).build((StandardGSYVideoPlayer) this.f34707bu);
        m35940y();
        this.f34707bu.setADEndPlayerVideo(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.47
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CommunityDetailFragment.this.m37665U();
                CommunityDetailFragment.this.m37564v();
            }
        });
        m37560x();
        int a = C10700h.m36195a().m36192a(this.f34708bv);
        ArrayList<SwitchVideoModel> a2 = m37649a(this.f34708bv, C10632am.m36596a(C8915i.m41412c(a), C8915i.m41414b(a)));
        this.f34660b.setClarity(a2, C10676ba.m36374a(a2, this.f34708bv, C10633an.m36595a().m36560j()));
        this.f34660b.m35745y();
        final String[] strArr = {C10633an.m36595a().m36575b(C8911g.f29064ay, "")};
        strArr[0] = C10676ba.m36375a(strArr[0]);
        this.f34709bw = true ^ TextUtils.isEmpty(strArr[0]);
        this.f34709bw = false;
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.2
            @Override // java.lang.Runnable
            public void run() {
                if (!CommunityDetailFragment.this.f34709bw || CommunityDetailFragment.this.f34702bp || C10633an.m36595a().m36568e(C8911g.f29018aA)) {
                    C10624ag.m36660a("TCTT", "没有片头的直接播放url,mIsSkipAd=" + CommunityDetailFragment.this.f34715cb);
                    CommunityDetailFragment.this.f34707bu.setVisibility(8);
                    CommunityDetailFragment.this.f34660b.setVisibility(0);
                    if (CommunityDetailFragment.this.f34715cb) {
                        CommunityDetailFragment.this.m37665U();
                    }
                    C10624ag.m36660a("TCTT", "videoPlayer.getCurrentPlayer().getCurrentState()=" + CommunityDetailFragment.this.f34660b.getCurrentPlayer().getCurrentState());
                    if (CommunityDetailFragment.this.f34715cb) {
                        CommunityDetailFragment.this.f34660b.getCurrentPlayer().setStartAfterPrepared(true);
                        CommunityDetailFragment.this.f34660b.m35763p();
                    }
                    CommunityDetailFragment.this.f34701bo = false;
                    return;
                }
                String[] strArr2 = strArr;
                strArr2[0] = "file://" + strArr[0];
                C10624ag.m36660a("TCTT", "有片头的直接播放url");
                CommunityDetailFragment.this.f34701bo = true;
                CommunityDetailFragment.this.f34707bu.setVisibility(0);
                CommunityDetailFragment.this.f34707bu.getCurrentPlayer().setStartAfterPrepared(CommunityDetailFragment.this.f34715cb);
                C10624ag.m36660a("TCTT", "111LocalM3u8=");
                String a3 = CommunityDetailFragment.this.m37640a(strArr[0]);
                C10624ag.m36660a("TCTT", "222LocalM3u8=" + a3);
                CommunityDetailFragment.this.f34707bu.setUp(a3, false, "");
                CommunityDetailFragment.this.f34707bu.m35845a(true);
                C10624ag.m36660a("TCTT", "跳过片头，直接缓冲片头触发=" + a3);
                CommunityDetailFragment.this.f34707bu.m35745y();
            }
        }, 700L);
    }

    /* renamed from: a */
    public String m37640a(String str) {
        m37602e();
        if (this.f34684bX == null) {
            this.f34684bX = new C10818a();
        }
        String a = this.f34684bX.m35695a(str);
        this.f34684bX.m35696a();
        return a;
    }

    /* renamed from: e */
    public void m37602e() {
        C10818a aVar = this.f34684bX;
        if (aVar != null) {
            aVar.m1618n();
            this.f34684bX.m35694b();
            this.f34684bX = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m37564v() {
        C18702e.m14791a().m14782b();
        this.f34701bo = false;
        this.f34707bu.setVisibility(8);
        this.f34660b.setVisibility(0);
        m37562w();
        this.f34660b.getCurrentPlayer().setStartAfterPrepared(true);
        this.f34660b.m35845a(false);
        this.f34726f.setVisibility(8);
        C10624ag.m36660a("TCTT", "有片头的直接播放url，startPlayer的videoPlayer.getCurrentPlayer()=" + this.f34660b.getCurrentPlayer().getCurrentState());
        if (this.f34660b.getCurrentPlayer().getCurrentState() == 5) {
            m37628af();
            this.f34660b.m35763p();
        } else {
            this.f34685bY = true;
        }
        if (getActivity() != null && !getActivity().isFinishing() && !TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29065az))) {
            this.f34660b.setWaterMarkUrl(C10633an.m36595a().m36566f(C8911g.f29065az));
        }
    }

    /* renamed from: w */
    private void m37562w() {
        if (this.f34660b.getCurrentVideoHeight() > this.f34660b.getCurrentVideoWidth()) {
            this.f34660b.setAutoFullWithSize(true);
            this.f34731w = false;
            C10624ag.m36660a("TCTT", "onPrepared1");
            this.f34660b.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (CommunityDetailFragment.this.f34660b.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                        C10624ag.m36660a("TCTT", "竖直全屏屏幕1");
                        CommunityDetailFragment.this.f34660b.getCurrentPlayer().getFullscreenButton().callOnClick();
                        return;
                    }
                    C10624ag.m36660a("TCTT", "竖直全屏屏幕2");
                    if (CommunityDetailFragment.this.getActivity() != null) {
                        CommunityDetailFragment.this.getActivity().finish();
                    }
                }
            });
        } else if (this.f36541ad != null && this.f34660b.getCurrentVideoHeight() <= this.f34660b.getCurrentVideoWidth() && this.f34726f.getVisibility() == 8 && !this.f34701bo) {
            C10624ag.m36660a("TCTT", "ad_video_player.VISIBLE1111111");
            this.f36541ad.setEnable(true);
            this.f34660b.setAutoFullWithSize(false);
            this.f34731w = true;
        }
        if (getActivity() != null && getActivity().getWindow() != null) {
            getActivity().getWindow().addFlags(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37615c(CommunityBean communityBean) {
        String str;
        if (communityBean != null && getActivity() != null && !getActivity().isFinishing()) {
            C10624ag.m36660a("TCTT", "ad播放完结的监听111111");
            this.f34701bo = false;
            C10624ag.m36660a("jinmu", "ad播放完结的监听");
            this.f34660b.setCoverImg(communityBean.getCover().get(0).toString());
            this.f34660b.m35845a(false);
            this.f34660b.m35757s();
            this.f34660b.setMovId(communityBean.getId());
            this.f34607U = communityBean.getCover().get(0).toString();
            ImageView imageView = new ImageView(this.mContext);
            C8930b.m41333c(imageView, this.f34607U);
            this.f34660b.setThumbImageView(imageView);
            this.f34660b.setCoverImg(this.f34607U);
            int a = C10700h.m36195a().m36192a(communityBean.getAddress());
            String a2 = C10632am.m36596a(C8915i.m41412c(a), C8915i.m41414b(a));
            C10624ag.m36660a("TCTT", "VideoPlayer根据域名获取的domain===========" + a2);
            ArrayList<SwitchVideoModel> a3 = m37649a(communityBean.getAddress(), a2);
            if (communityBean.getMovSize() != null) {
                if (!TextUtils.isEmpty(communityBean.getMovSize().get_$360P())) {
                    str = communityBean.getMovSize().get_$360P();
                } else if (!TextUtils.isEmpty(communityBean.getMovSize().get_$480P())) {
                    str = communityBean.getMovSize().get_$480P();
                } else if (!TextUtils.isEmpty(communityBean.getMovSize().get_$720P())) {
                    str = communityBean.getMovSize().get_$720P();
                } else {
                    str = !TextUtils.isEmpty(communityBean.getMovSize().get_$240P()) ? communityBean.getMovSize().get_$240P() : "";
                }
                this.f34660b.setNetData(str);
            }
            if (a3 != null && a3.size() != 0) {
                if (!this.f34700bn) {
                    this.f34700bn = true;
                    m35939z();
                }
                if (this.f34726f.getVisibility() == 8) {
                    this.f34660b.getCurrentPlayer().setStartAfterPrepared(true);
                }
                this.f34660b.setClarity(a3, C10676ba.m36374a(a3, communityBean.getAddress(), C10633an.m36595a().m36560j()));
                this.f34660b.m35765o();
                if (!TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29065az))) {
                    this.f34660b.setWaterMarkUrl(C10633an.m36595a().m36566f(C8911g.f29065az));
                }
                m37562w();
                m37560x();
            }
        }
    }

    /* renamed from: x */
    private void m37560x() {
        this.f34660b.setUpdateUserInfoListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.4
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                PromoteActivity.m38495a(CommunityDetailFragment.this.getActivity());
            }
        });
        this.f34660b.setErrorStateListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.5
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (CommunityDetailFragment.this.f34707bu != null) {
                    CommunityDetailFragment.this.f34707bu.setVisibility(8);
                }
            }
        });
        this.f34660b.setRequestMovBorwse(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.6
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CommunityDetailFragment.this.m37627ag();
            }
        });
        this.f34660b.setFeedbackListener(new AbstractC10557i() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.7
            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35460a(Object obj) {
            }

            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35459a(Object obj, Object obj2) {
                if (obj != null && obj2 != null) {
                    final int intValue = ((Integer) obj).intValue();
                    final String str = (String) obj2;
                    C10987aa.m35112a((Activity) CommunityDetailFragment.this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.7.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj3) {
                            if (obj3 != null) {
                                CommunityDetailFragment communityDetailFragment = CommunityDetailFragment.this;
                                String string = CommunityDetailFragment.this.getString(C8607R.string.unable_to_player);
                                communityDetailFragment.requestUserFeedBack(string, str + "", intValue);
                            }
                        }
                    });
                }
            }
        });
        this.f34660b.setStartVRListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.8
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CommunityDetailFragment.this.m37697E();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void m37697E() {
        VideoPlayer videoPlayer = this.f34660b;
        if (videoPlayer != null && videoPlayer.getFullWindowPlayer() != null) {
            this.f34704br = true;
            View inflate = LayoutInflater.from(getActivity()).inflate(C8607R.C8611layout.layout_vr, (ViewGroup) null);
            this.f34592D = (ImageView) inflate.findViewById(C8607R.C8610id.img_close_vr);
            this.f34706bt = (GLSurfaceView) inflate.findViewById(C8607R.C8610id.surface_view);
            this.f34660b.getFullWindowPlayer().addView(inflate);
            this.f34592D.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CommunityDetailFragment.this.m37693G();
                }
            });
            m37695F();
        }
    }

    /* renamed from: F */
    private void m37695F() {
        this.f34705bs = C3408l.m60549f(getActivity()).m60536a(102).m60515b(3).m60511c(214).m60509c(true).m60519a(new C3408l.AbstractC3425m() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.13
            @Override // com.asha.vrlib.C3408l.AbstractC3425m
            /* renamed from: a */
            public void mo36969a(Surface surface) {
                CommunityDetailFragment.this.f34660b.getLandPlayer().setSurface(surface);
            }
        }).m60520a(new C3408l.AbstractC3424l() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.11
            @Override // com.asha.vrlib.C3408l.AbstractC3424l
            /* renamed from: a */
            public void mo36970a(int i) {
                String str;
                if (i == 1) {
                    str = "onNotSupport:MOTION";
                } else {
                    str = "onNotSupport:" + i;
                }
                Toast.makeText(CommunityDetailFragment.this.getActivity(), str, 0).show();
            }
        }).m60530a(new C3298i().m60977b(0.7f).m60973d(0.8f).m60975c(1.0f)).m60516a(true).m60529a(new AbstractC3307c() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.10
            @Override // com.asha.vrlib.AbstractC3307c
            /* renamed from: a */
            public C3285b mo36971a(int i) {
                return C3285b.m61089m().m61061h(0.0f).m61080a();
            }
        }).m60528a(new C10533a()).m60532a(new C3287a().m61075a(false).m61077a(0.7f)).m60534a(this.f34706bt);
        this.f34705bs.m60573a(true);
        C3408l lVar = this.f34705bs;
        if (lVar != null) {
            lVar.m60540o();
            this.f34705bs.m60557d(getActivity());
        }
        this.f34660b.getLandPlayer().getGSYVideoManager().getPlayer().mo33014a().setOnVideoSizeChangedListener(new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.14
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
                CommunityDetailFragment.this.f34705bs.m60589a(i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public void m37693G() {
        VideoPlayer videoPlayer;
        if (!(this.f34705bs == null || (videoPlayer = this.f34660b) == null || videoPlayer.getFullWindowPlayer() == null)) {
            this.f34705bs.m60544k();
            this.f34705bs = null;
        }
        GLSurfaceView gLSurfaceView = this.f34706bt;
        if (gLSurfaceView != null) {
            gLSurfaceView.setVisibility(8);
            this.f34706bt = null;
            this.f34660b.getCurrentPlayer().getStartButton().callOnClick();
            this.f34660b.getCurrentPlayer().getStartButton().callOnClick();
            this.f34704br = false;
            ImageView imageView = this.f34592D;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    /* renamed from: b */
    public void m37623b(VideoDetail videoDetail) {
        this.f34598J.setText(videoDetail.getMovName());
        this.f34599K.setText(videoDetail.getStrPlayCnt());
        this.f34600L.setText(videoDetail.getGmtCreate());
    }

    /* renamed from: f */
    public void m37596f() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), "discuz/count");
        cucumberParams.addParameter("movId", Integer.valueOf(this.f34675bO));
        cucumberParams.addParameter("channel", 1);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 8, new TypeToken<ArrayList<CommonCount>>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.15
        }.getType()));
    }

    /* renamed from: a */
    public ArrayList<SwitchVideoModel> m37649a(AddressBean addressBean, String str) {
        return SwitchVideoModel.getSwitchVideoModelList(addressBean, str);
    }

    /* renamed from: H */
    private void m37691H() {
        int i = this.f34674bN;
        if (i == 2) {
            this.f34669bI.setImageResource(C8607R.C8609drawable.icon_save_normal);
        } else if (i == 7) {
            this.f34669bI.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
        }
        this.f34679bS.setText("评论区");
        int i2 = this.f34674bN;
        if (i2 == 3 || i2 == 6) {
            this.f34596H.setVisibility(0);
            this.f34598J.setVisibility(0);
            this.f34667bG.setVisibility(0);
            this.f34665bE.setVisibility(8);
            this.f34726f.setVisibility(8);
            this.f34664bD.setVisibility(0);
            m37637a(this.f34676bP);
            this.f34617aD.showLoadSuccess();
            m37570s();
            m37689I();
        } else if (i2 == 10) {
            this.f34596H.setVisibility(0);
            this.f34598J.setVisibility(8);
            this.f34593E.setVisibility(0);
            this.f34594F.setVisibility(0);
            this.f34595G.setText("短文");
            this.f34667bG.setVisibility(0);
            this.f34665bE.setVisibility(8);
            this.f34726f.setVisibility(8);
            this.f34617aD.showLoading();
            m37570s();
            m37689I();
        } else if (i2 == 2) {
            this.f34677bQ.setVisibility(0);
            this.f34598J.setVisibility(0);
            this.f34726f.setVisibility(0);
            this.f34728h.setVisibility(8);
            this.f34727g.setVisibility(8);
            this.f34725e.setVisibility(8);
            this.f34724d.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.f34617aD.showLoadSuccess();
            m37570s();
            m37689I();
            C8930b.m41335b(this.f34724d, this.f34676bP.get(0), C8930b.m41352a(10));
            this.f34707bu.setVisibility(8);
            this.f34665bE.setVisibility(8);
            this.f34670bJ.setVisibility(0);
        } else {
            this.f34598J.setVisibility(0);
            this.f34677bQ.setVisibility(0);
            this.f34670bJ.setVisibility(0);
            m37689I();
            this.f34724d.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.f34715cb = false;
            this.f34731w = false;
            this.f34660b.getCurrentPlayer().setStartAfterPrepared(false);
            this.f34605S = C10633an.m36595a().m36558l();
            this.f34714ca = C10606a.m36737a(5);
            C10624ag.m36660a("TCTT", "initMovAd没有广告");
            this.f34726f.setVisibility(8);
            this.f34715cb = true;
            m37568t();
        }
    }

    /* renamed from: I */
    private void m37689I() {
        if (this.f34639aZ == 1 && !this.f34703bq) {
            this.f34703bq = true;
            this.f34632aS.setVisibility(0);
            m37616c(-1);
        }
    }

    /* renamed from: a */
    private void m37651a(ADBean aDBean) {
        if (aDBean != null) {
            this.f34716cc = true;
            m37665U();
            if (this.f34612Z < 1) {
                this.f34612Z = 2;
            }
            this.f34726f.setVisibility(0);
            touchAd(aDBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void startGameFail() {
        if (this.f34716cc) {
            TextView textView = this.f34725e;
            textView.setText(this.f34612Z + " S");
            this.f34716cc = false;
            m37669S();
        }
        super.startGameFail();
    }

    /* renamed from: b */
    public void m37625b(int i) {
        this.f34646am = i;
        this.f34612Z = this.f34646am;
        TextView textView = this.f34725e;
        textView.setText(this.f34612Z + " S");
        m37669S();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        ArrayList arrayList;
        super.handleResponse(message);
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 3) {
            this.f34663bC.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            if (this.f34610X.m41679a() != null) {
                this.f34610X.m41679a().m40069a("FAVORITE");
            }
        } else if (i != 4) {
            if (i != 8) {
                if (i == 10) {
                    return;
                }
                if (i == 14) {
                    ArrayList arrayList2 = (ArrayList) baseModel.obj;
                    if (arrayList2 != null && arrayList2.get(0) != null && ((PlayValidateBean) arrayList2.get(0)).getFlag() == 3) {
                        UserInfoBean l = C10633an.m36595a().m36558l();
                        if (!(l == null || l.getIsExpired() == 1)) {
                            l.setIsExpired(1);
                            C10633an.m36595a().m36587a(l);
                        }
                        this.f34660b.m35757s();
                    }
                } else if (i != 20) {
                    if (i == 222) {
                        hideWaitingDialog();
                        this.f34638aY = (ArrayList) baseModel.obj;
                        if (this.f34636aW) {
                            this.f34703bq = true;
                            m37597e(baseModel.result);
                            m37687J();
                        }
                        m37610c(true);
                        List<CommentListBean> list = this.f34638aY;
                        if (list != null && list.size() > 0) {
                            this.f34632aS.setVisibility(8);
                            this.f34634aU.setVisibility(8);
                            this.f34611Y.setVisibility(0);
                        }
                    } else if (i == 224) {
                        String str = baseModel.data;
                        if (str != null) {
                            if (this.f34632aS.getVisibility() == 0) {
                                this.f34632aS.setVisibility(8);
                                this.f34611Y.setVisibility(0);
                            }
                            m37604d(str);
                        }
                    } else if (i == 228) {
                        hideWaitingDialog();
                        this.f34638aY = (ArrayList) baseModel.obj;
                        m37610c(false);
                        if (this.f34636aW) {
                            m37687J();
                        }
                        List<CommentListBean> list2 = this.f34638aY;
                        if (list2 != null && list2.size() > 0) {
                            this.f34632aS.setVisibility(8);
                            this.f34611Y.setVisibility(0);
                        }
                    }
                } else if (!TextUtils.isEmpty(baseModel.msg)) {
                    C10650ay.m36468a(getActivity(), baseModel.msg, 1);
                }
            } else if (baseModel.code == 0 && (arrayList = (ArrayList) baseModel.obj) != null) {
                TextView textView = this.f34672bL;
                textView.setText(((CommonCount) arrayList.get(0)).getStrCnt() + getResources().getString(C8607R.string.comment));
            }
        } else if (baseModel.code == 0) {
            this.f34669bI.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            if (this.f34610X.m41679a() != null) {
                this.f34610X.m41679a().m40069a("DOWNLOAD");
            }
            ArrayList arrayList3 = (ArrayList) baseModel.obj;
            this.f34604R = true;
            C9989d.m38529a().m38523a(((DownloadMove) arrayList3.get(0)).getMovName(), this.f34673bM.getId(), ((DownloadMove) arrayList3.get(0)).getDownId(), this.f34673bM.getCover().get(0).toString(), ((DownloadMove) arrayList3.get(0)).getMovSize(), ((DownloadMove) arrayList3.get(0)).getMovAddress(), ((DownloadMove) arrayList3.get(0)).getEncryKey(), this.f34673bM.getVipFlag(), this.f34673bM.getMins());
        } else {
            C10650ay.m36468a(getActivity(), baseModel.msg, 1);
        }
    }

    /* renamed from: J */
    private void m37687J() {
        List<CommentListBean> list = this.f34638aY;
        if (list != null && list.size() > 0) {
            this.f34632aS.setVisibility(8);
            this.f34611Y.setVisibility(0);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i != 4) {
            if (i != 10) {
                if (i == 222) {
                    if (this.f34636aW) {
                        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.17
                            @Override // java.lang.Runnable
                            public void run() {
                                CommunityDetailFragment.this.f34633aT.setVisibility(8);
                                CommunityDetailFragment.this.f34634aU.setVisibility(0);
                            }
                        }, 700L);
                        this.f34632aS.setVisibility(0);
                        this.f34611Y.setVisibility(8);
                    }
                    this.refreshLayout.mo33363d();
                } else if (i == 224) {
                    this.f34610X.remove(this.f34637aX);
                    if (!TextUtils.isEmpty(baseModel.msg)) {
                        C10650ay.m36468a(getActivity(), baseModel.msg, 1);
                    }
                } else if (i == 228) {
                    if (this.f34636aW) {
                        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.16
                            @Override // java.lang.Runnable
                            public void run() {
                                CommunityDetailFragment.this.f34633aT.setVisibility(8);
                                CommunityDetailFragment.this.f34634aU.setVisibility(0);
                            }
                        }, 700L);
                        this.f34632aS.setVisibility(0);
                        this.f34611Y.setVisibility(8);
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

    /* renamed from: j */
    public StandardGSYVideoPlayer mo35941p() {
        return this.f34660b;
    }

    @Override // com.one.cucumber.video.VideoFragment
    /* renamed from: g */
    public C11633a mo35944g() {
        return new C11633a().setCacheWithPlay(true).setIsTouchWiget(true).setRotateViewAuto(false).setRotateWithSystem(false).setLockLand(false).setShowFullAnimation(false).setFullHideStatusBar(true).setNeedLockFull(true).setVideoAllCallBack(this).setStartAfterPrepared(false).setPlayTag("videoplayer1").setPlayPosition(1);
    }

    @Override // com.one.cucumber.video.VideoFragment
    /* renamed from: i */
    public boolean mo35942i() {
        return this.f34731w;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_detail_community;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        addClickListener(C8607R.C8610id.rl_download, C8607R.C8610id.praise, C8607R.C8610id.unpraise, C8607R.C8610id.ad_image, C8607R.C8610id.know_detail, C8607R.C8610id.img_ad_back, C8607R.C8610id.tv_jump_ad, C8607R.C8610id.rl_favorite, C8607R.C8610id.img_graphic_back, C8607R.C8610id.img_graphic, C8607R.C8610id.focus_button, C8607R.C8610id.tv_topics_name, C8607R.C8610id.tv_related_original_video);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34681bU = (TextView) findViewById(C8607R.C8610id.tv_related_original_video);
        this.f34680bT = (TextView) findViewById(C8607R.C8610id.tv_topics_name);
        this.f34597I = (RecyclerView) findViewById(C8607R.C8610id.labels_recycler);
        this.f34596H = findViewById(C8607R.C8610id.view_tag);
        this.f34595G = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f34593E = (TextView) findViewById(C8607R.C8610id.tv_short_essay_title);
        this.f34594F = (CustomWebView) findViewById(C8607R.C8610id.tv_short_essay_content);
        this.f34679bS = (TextView) findViewById(C8607R.C8610id.tv_community_comment_title);
        this.f34678bR = (UserBadgeView) findViewById(C8607R.C8610id.view_badge);
        this.f34667bG = (RelativeLayout) findViewById(C8607R.C8610id.rl_graphic_title);
        this.f34666bF = (ImageView) findViewById(C8607R.C8610id.img_graphic_back);
        this.f34665bE = (RelativeLayout) findViewById(C8607R.C8610id.rl_mov_layout);
        this.f34664bD = (RecyclerView) findViewById(C8607R.C8610id.rv_graphic_list);
        this.f34663bC = (ImageView) findViewById(C8607R.C8610id.img_favorite);
        this.f34662bB = (RelativeLayout) findViewById(C8607R.C8610id.rl_favorite);
        this.f34661bA = (TextView) findViewById(C8607R.C8610id.tv_favor_num);
        this.f34728h = (TextView) findViewById(C8607R.C8610id.tv_jump_ad);
        this.f34707bu = (HeadVideoPlayer) findViewById(C8607R.C8610id.head_video_player);
        this.f34695bi = (RelativeLayout) findViewById(C8607R.C8610id.rl_user_info);
        this.f34696bj = (CircleImageView) findViewById(C8607R.C8610id.img_upload_avatar);
        this.f34698bl = (AttentionStateButton) findViewById(C8607R.C8610id.focus_button);
        this.f34697bk = (TextView) findViewById(C8607R.C8610id.tv_upload_name);
        this.f34613a = (NestedScrollView) findViewById(C8607R.C8610id.easy_common);
        this.f34598J = (TextView) findViewById(C8607R.C8610id.tv_video_title);
        this.f34599K = (TextView) findViewById(C8607R.C8610id.tv_video_play_times);
        this.f34600L = (TextView) findViewById(C8607R.C8610id.tv_video_upload_time);
        this.f34660b = (VideoPlayer) findViewById(C8607R.C8610id.video_player);
        this.f34669bI = (ImageView) findViewById(C8607R.C8610id.img_download);
        this.f34670bJ = (RelativeLayout) findViewById(C8607R.C8610id.rl_download);
        this.f34671bK = (TextView) findViewById(C8607R.C8610id.tv_download_num);
        this.f34672bL = (TextView) findViewById(C8607R.C8610id.common_text);
        this.f34713c = (LinearLayout) findViewById(C8607R.C8610id.full_detail);
        this.f34724d = (ImageView) findViewById(C8607R.C8610id.ad_image);
        this.f34725e = (TextView) findViewById(C8607R.C8610id.ad_count_down);
        this.f34726f = (RelativeLayout) findViewById(C8607R.C8610id.video_ad);
        this.f34727g = (TextView) findViewById(C8607R.C8610id.know_detail);
        this.f34729i = (ImageView) findViewById(C8607R.C8610id.img_ad_back);
        this.f34611Y = (RecyclerView) findViewById(C8607R.C8610id.recyclerview_comment_index);
        this.f34732x = findViewById(C8607R.C8610id.view_top);
        this.f34733y = findViewById(C8607R.C8610id.view_comment);
        this.f34734z = (LinearLayout) findViewById(C8607R.C8610id.ll_bottom);
        this.f34623aJ = (LinearLayout) findViewById(C8607R.C8610id.layout_comment_switch);
        this.f34626aM = (TextView) findViewById(C8607R.C8610id.text_comment_comnum);
        this.f34627aN = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_layout);
        this.f34628aO = (ImageView) findViewById(C8607R.C8610id.img_user_header);
        this.f34629aP = (TextView) findViewById(C8607R.C8610id.tv_comment_input_hint);
        this.f34630aQ = (TextView) findViewById(C8607R.C8610id.text_comment_redtitle);
        this.f34631aR = (TextView) findViewById(C8607R.C8610id.text_comment_newtitle);
        this.f34632aS = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_empty_layout);
        this.f34633aT = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_loading_show);
        this.f34634aU = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_empty_show);
        this.f34677bQ = findViewById(C8607R.C8610id.view_comment_line);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.rl_favorite) {
            if (this.f34673bM != null) {
                C8967c.m41225a(C8987b.C9017f.C9018a.f29722h);
                C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29838d, 0 + C10724x.m35987d(""));
                m37685K();
            }
        } else if (id == C8607R.C8610id.praise) {
            C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29836b, 0 + C10724x.m35987d(""));
            m37653a(0);
        } else if (id == C8607R.C8610id.unpraise) {
            C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29837c, 0 + C10724x.m35987d(""));
            m37653a(1);
        } else if (id == C8607R.C8610id.ad_image) {
            m37651a(this.f34714ca);
        } else if (id == C8607R.C8610id.know_detail) {
            m37651a(this.f34714ca);
        } else if (id == C8607R.C8610id.img_ad_back || id == C8607R.C8610id.img_graphic_back) {
            C10624ag.m36660a("DFFFFFFF", "onClick: 点击想要back");
            if (getActivity() != null) {
                getActivity().finish();
            }
        } else if (id == C8607R.C8610id.tv_jump_ad) {
            C8932e.m41311a(C9025c.C9026a.f29735a, C9025c.C9026a.f29736b, C9025c.C9026a.f29743i);
            if (this.f34719cf > 0) {
                return;
            }
            if (!m37650a(this.f34708bv)) {
                m37665U();
                m37667T();
            } else if (!this.f34649ap) {
                m37665U();
                m37579n();
            }
        } else if (id == C8607R.C8610id.rl_download) {
            CommunityBean communityBean = this.f34673bM;
            if (communityBean == null) {
                return;
            }
            if (communityBean.getType() != 7) {
                m37652a(this.f34673bM.getId(), this.f34673bM.getTitle(), this.f34673bM.getSize());
            } else if (!this.f34604R) {
                C8932e.m41311a("发现", C9025c.C9066f.C9071e.f29943a, "保存GIF到相册");
                m37652a(this.f34673bM.getId(), this.f34673bM.getTitle(), this.f34673bM.getSize());
            }
        } else if (id == C8607R.C8610id.tv_video_feedback) {
            C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29843i, 0 + C10724x.m35987d(""));
            FeedbackActivity.m38932a(getActivity(), 1);
        } else if (id == C8607R.C8610id.focus_button) {
            C8967c.m41225a(C8987b.C9017f.C9018a.f29718d);
            if (C10537c.m36867b(getContext()) && this.f34711by != null) {
                this.f34605S = C10633an.m36595a().m36558l();
                if (this.f34673bM != null) {
                    UserInfoBean userInfoBean = this.f34605S;
                    if (userInfoBean != null && userInfoBean.getMyInviteCode().equals(this.f34673bM.getMyInviteCode())) {
                        C10650ay.m36469a(getActivity(), C8607R.string.no_attention_myself, 1);
                    } else if (this.f34673bM.isHasAtten()) {
                        C11042g.m34867a(getActivity(), new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.18
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                                CommunityDetailFragment.this.f34711by.setType(0);
                                CommunityDetailFragment.this.f34699bm = 0;
                                CommunityDetailFragment.this.f34673bM.setHasAtten(false);
                                CommunityDetailFragment.this.m37618b(false);
                                EventBus.getDefault().post(new RefreshUploadVideosEvent(CommunityDetailFragment.this.f34711by, -1));
                                EventBus.getDefault().post(new RefreshAttentionEvent(CommunityDetailFragment.this.f34711by.getMyInviteCode(), 0));
                            }
                        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.19
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                            }
                        }, null, getResources().getString(C8607R.string.cancel_attention), "", getActivity().getResources().getString(C8607R.string.pay_txt_confirm), getActivity().getResources().getString(C8607R.string.cancel), false);
                    } else {
                        this.f34711by.setType(2);
                        this.f34699bm = 2;
                        this.f34673bM.setHasAtten(true);
                        m37618b(true);
                        EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                        EventBus.getDefault().post(new RefreshUploadVideosEvent(this.f34711by, -1));
                        EventBus.getDefault().post(new RefreshAttentionEvent(this.f34711by.getMyInviteCode(), 1));
                    }
                }
            }
        } else if (id == C8607R.C8610id.img_upload_avatar) {
            C8967c.m41225a(C8987b.C9017f.C9018a.f29717c);
            if (this.f34673bM != null) {
                UserSpaceActivity.m38661a(getActivity(), this.f34673bM.getMyInviteCode(), "视频详情");
            }
        } else if (id == C8607R.C8610id.tv_topics_name) {
            C8967c.m41225a(C8987b.C9017f.C9018a.f29716b);
            TopicDetailsActivity.m37940a(getActivity(), this.f34673bM.getTopicId());
        } else if (id == C8607R.C8610id.tv_related_original_video && this.f34682bV > 0) {
            VideoPlayActivity.m37182a(getActivity(), this.f34682bV);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m37685K() {
        if (!C10537c.m36867b(this.mContext)) {
            this.f34603Q = false;
        } else if (!this.f34603Q) {
            this.f34663bC.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            if (this.f34673bM != null) {
                TextView textView = this.f34661bA;
                textView.setText(C10724x.m35986e(this.f34673bM.getFavoCnt() + 1) + "");
            }
            m37683L();
            this.f34603Q = true;
        }
    }

    /* renamed from: L */
    private void m37683L() {
        C8940b.m41306a(C8915i.f29252cO, String.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(this.f34675bO)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.20
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                GoodColumnEvent goodColumnEvent = new GoodColumnEvent();
                goodColumnEvent.type = 1;
                EventBus.getDefault().post(goodColumnEvent);
                C10650ay.m36464b(CommunityDetailFragment.this.getActivity().getResources().getString(C8607R.string.favorite_success), 1);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                CommunityDetailFragment.this.f34663bC.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
                C10650ay.m36464b(CommunityDetailFragment.this.getActivity().getResources().getString(C8607R.string.favorite_fail), 1);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunityDetailFragment.this.hideWaitingDialog();
            }
        });
    }

    /* renamed from: com.one.cucumber.ui.video.CommunityDetailFragment$a */
    /* loaded from: classes4.dex */
    class DialogInterface$OnClickListenerC10295a implements DialogInterface.OnClickListener {
        DialogInterface$OnClickListenerC10295a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            PromoteActivity.m38495a(CommunityDetailFragment.this.mContext);
        }
    }

    /* renamed from: k */
    public VideoPlayer m37585k() {
        return (VideoPlayer) this.f34660b.getCurrentPlayer();
    }

    /* renamed from: l */
    public OrientationUtils m37583l() {
        return this.f36541ad;
    }

    /* renamed from: a */
    private void m37652a(int i, final String str, final long j) {
        HashMap hashMap = new HashMap();
        hashMap.put(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i));
        C9314l.m40421a(this.mContext, C8915i.f29246cI, new TypeToken<HttpResult<ArrayList<GIfBean>>>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.22
        }.getType(), true, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<GIfBean>>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.21
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<GIfBean>> httpResult) {
                CommunityDetailFragment.this.m37636a(httpResult.data, str, j, false);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                if (CommunityDetailFragment.this.f34673bM == null) {
                    return;
                }
                if (CommunityDetailFragment.this.f34673bM.getType() == 2 || CommunityDetailFragment.this.f34673bM.getType() == 6) {
                    int i2 = responseThrowable.code;
                }
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<GIfBean>> httpResult) {
                if (CommunityDetailFragment.this.f34673bM == null) {
                    return;
                }
                if (CommunityDetailFragment.this.f34673bM.getType() == 2 || CommunityDetailFragment.this.f34673bM.getType() == 6) {
                    CommunityDetailFragment.this.m37636a(httpResult.data, str, j, true);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m37636a(ArrayList<GIfBean> arrayList, String str, long j, boolean z) {
        CommunityBean communityBean;
        if (arrayList != null && arrayList.size() != 0 && (communityBean = this.f34673bM) != null) {
            if (communityBean.getType() == 7) {
                this.f34669bI.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                TextView textView = this.f34671bK;
                textView.setText(C10724x.m35986e(this.f34673bM.getDownCnt() + 1) + "");
                if (this.f34610X.m41679a() != null) {
                    this.f34610X.m41679a().m40069a("DOWNLOAD");
                }
                this.f34604R = true;
                C9989d.m38529a().m38523a(this.f34673bM.getTitle(), this.f34673bM.getId(), 0, this.f34673bM.getCover().get(0).toString(), arrayList.get(0).getSize(), arrayList.get(0).getDownAddr(), "0", this.f34673bM.getVipFlag(), this.f34673bM.getMins());
                return;
            }
            m37638a(arrayList.get(0).getDownAddr(), str, j, z);
        }
    }

    /* renamed from: a */
    private void m37638a(String str, String str2, long j, final boolean z) {
        new C10716t().m36087a(this.mContext, str, str2, j, new AbstractC10715s() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.24
            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: a */
            public void mo36076a() {
            }

            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: a */
            public void mo36075a(int i) {
            }

            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: a */
            public void mo36069a(String str3) {
                if (!z) {
                    TextView textView = CommunityDetailFragment.this.f34671bK;
                    textView.setText(C10724x.m35986e(CommunityDetailFragment.this.f34673bM.getDownCnt() + 1) + "");
                    CommunityDetailFragment.this.f34604R = true;
                }
                C10650ay.m36467a(CommunityDetailFragment.this.getString(C8607R.string.txt_pic_downloaded));
                GoodColumnEvent goodColumnEvent = new GoodColumnEvent();
                goodColumnEvent.type = 2;
                EventBus.getDefault().post(goodColumnEvent);
            }

            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: b */
            public void mo36068b() {
                C10650ay.m36467a(C9025c.C9102z.C9105c.f30094k);
            }
        });
    }

    @Override // com.one.cucumber.video.VideoFragment, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
        super.mo33101d(str, objArr);
        C10624ag.m36660a("TPLTTT", "1onPrepared" + this.f34660b.getCurrentVideoHeight() + ",videoPlayer.getCurrentVideoWidth()=" + this.f34660b.getCurrentVideoWidth());
        if (!this.f34701bo) {
            C10624ag.m36660a("TPLTTT", "2onPrepared" + this.f34660b.getCurrentVideoHeight() + ",videoPlayer.getCurrentVideoWidth()=" + this.f34660b.getCurrentVideoWidth());
            C10633an.m36595a().m36584a(C8911g.f29060au, 1);
            C10633an a = C10633an.m36595a();
            a.m36582a(C8911g.f29059at, this.f34675bO + "");
            C10537c.m36880a(this.mContext, this.f34675bO, this.f34602P, true, 0, 0);
        }
        C10624ag.m36660a("TPLTTT", "videoPlayer.getCurrentVideoHeight()=" + this.f34660b.getCurrentVideoHeight() + ",videoPlayer.getCurrentVideoWidth()=" + this.f34660b.getCurrentVideoWidth());
        if (this.f34718ce) {
            C10624ag.m36660a("TCTT", "触发的mIsAddress============" + this.f34718ce);
            C10624ag.m36660a("TPLTTT", "触发的mIsAddress============" + this.f34718ce);
            this.f34718ce = false;
            m37570s();
        }
        if (this.f34685bY) {
            C10624ag.m36660a("TCTT", "触发了播完片头广告还没缓冲成功，startPlayer的videoPlayer.getCurrentPlayer()=" + this.f34660b.getCurrentPlayer().getCurrentState());
            m37628af();
            this.f34660b.m35745y();
            this.f34685bY = false;
        }
        if (getActivity() != null && getActivity().getWindow() != null) {
            getActivity().getWindow().addFlags(128);
        }
    }

    @Override // com.one.cucumber.video.VideoFragment, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: u */
    public void mo33084u(String str, Object... objArr) {
        super.mo33084u(str, objArr);
        C10624ag.m36660a("jinmu", "VideoFragment,onPlayError");
        if (!this.f34701bo) {
            C10633an.m36595a().m36584a(C8911g.f29060au, -1);
        }
        C10624ag.m36660a("jinmu", "VideoFragment,onPlayError1");
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35494a(int i, int i2) {
        C10624ag.m36660a("jinmu", "VideoFragment,onPlayErrorLog");
        this.f36543af.removeCallbacks(this.f36544ag);
        C10537c.m36880a(this.mContext, this.f34675bO, this.f34602P, false, i, i2);
        C10624ag.m36660a("jinmu", "VideoFragment,onPlayErrorLog1");
    }

    /* renamed from: m */
    public void m37581m() {
        C10624ag.m36660a("jinmu", "VideoFragment,uploadDuration");
        int currentTimeMillis = (int) ((System.currentTimeMillis() - m37585k().f36619ad) / 1000);
        int i = m37585k().f36616aa;
        int i2 = (int) (m37585k().f36620ae / 1000);
        int i3 = (int) (m37585k().f36621af / 1000);
        C10624ag.m36660a("jinmu", "VideoFragment,uploadDuration1");
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29110F);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userBrowId", this.f34730j);
            jSONObject.put("durationSec", currentTimeMillis);
            jSONObject.put("dragCount", i);
            jSONObject.put("loadDuration", i2);
            jSONObject.put("waitDuration", i3);
            C10624ag.m36660a("jinmu", "VideoFragment,uploadDuration2");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C10624ag.m36660a("jinmu", "VideoFragment,uploadDuration3");
        cucumberParams.setAsJsonContent(true);
        cucumberParams.setBodyContent(jSONObject.toString());
        if (m37585k().f36619ad > 0) {
            C10624ag.m36660a("jinmu", "VideoFragment,uploadDuration4");
        }
        C10624ag.m36660a("jinmu", "VideoFragment,uploadDuration5");
    }

    /* renamed from: M */
    private int m37681M() {
        int b = (int) C10714r.m36109b();
        int i = (b * 9) / 16;
        this.f34619aF = i;
        this.f34620aG = b;
        this.f34635aV = i;
        return this.f34635aV;
    }

    /* renamed from: N */
    private void m37679N() {
        if (this.f34624aK == null) {
            this.f34624aK = VideoCommentInputDialogFragment.m40025a(this.f34675bO, "", true, 0, 0);
            this.f34624aK.m40026a(1);
            this.f34624aK.setTargetFragment(this, 224);
        }
        this.f34629aP.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.25
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29832e, CommunityDetailFragment.this.f34675bO + C10724x.m35987d(CommunityDetailFragment.this.f34602P));
                if (C10537c.m36867b(CommunityDetailFragment.this.getContext())) {
                    CommunityDetailFragment.this.f34624aK.m40017a(true);
                    CommunityDetailFragment.this.f34624aK.m40026a(1);
                    if (CommunityDetailFragment.this.getFragmentManager() != null) {
                        CommunityDetailFragment.this.f34624aK.show(CommunityDetailFragment.this.getFragmentManager(), CommunityDetailFragment.this.f34625aL);
                    }
                }
            }
        });
        m37677O();
    }

    /* renamed from: O */
    private void m37677O() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getUserCls() == 1) {
            this.f34688bb = false;
            return;
        }
        C8930b.m41342a(this.f34628aO, l.getIcon());
        this.f34688bb = true;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void initRefreshLayout() {
        super.initRefreshLayout();
        if (this.refreshLayout != null) {
            this.refreshLayout.mo33364c(false);
            this.refreshLayout.mo33368b(true);
            this.refreshLayout.mo33360d(false);
            this.refreshLayout.mo33335m(false);
            this.refreshLayout.mo33344i(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        m37603d(this.f34691be);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.loadMore();
        m37603d(this.f34691be);
    }

    /* renamed from: P */
    private void m37675P() {
        if (this.f34610X == null) {
            this.f34636aW = true;
            this.f34611Y.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
            this.f34610X = new VideoCommentAdapter(this.mContext, CommentChannel.COMMUNITY, C8607R.C8611layout.item_video_comment_index, getFragmentManager(), m37681M(), this.f34611Y, this.f34605S, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.26
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    if (CommunityDetailFragment.this.f34673bM != null) {
                        C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29838d, CommunityDetailFragment.this.f34673bM.getId() + C10724x.m35987d(CommunityDetailFragment.this.f34673bM.getTitle()));
                        CommunityDetailFragment.this.m37685K();
                    }
                }
            }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.27
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    if (CommunityDetailFragment.this.f34605S == null || CommunityDetailFragment.this.f34605S.getIsExpired() == 1) {
                        C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29840f, CommunityDetailFragment.this.f34673bM.getId() + C10724x.m35987d(CommunityDetailFragment.this.f34673bM.getTitle()));
                        CommunityDetailFragment.this.m37655Z();
                        return;
                    }
                    C11042g.m34867a(CommunityDetailFragment.this.getActivity(), new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.27.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj2) {
                            C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                            PromoteActivity.m38495a(CommunityDetailFragment.this.getActivity());
                        }
                    }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.27.2
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj2) {
                            C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b);
                            VipRechargeActivity.m38389a(CommunityDetailFragment.this.getActivity());
                        }
                    }, null, CommunityDetailFragment.this.mContext.getString(C8607R.string.null_remaining_download_times), CommunityDetailFragment.this.mContext.getString(C8607R.string.null_remaining_download_times_des), "推广获得VIP", CommunityDetailFragment.this.getActivity().getString(C8607R.string.txt_purchase_vip), true);
                }
            }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.28
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    CommunityDetailFragment.this.m37657Y();
                }
            });
            this.f34611Y.setAdapter(this.f34610X);
        }
        m37673Q();
        this.f34613a.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.29
            @Override // android.support.p019v4.widget.NestedScrollView.OnScrollChangeListener
            public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                if (i2 == nestedScrollView.getChildAt(0).getMeasuredHeight() - nestedScrollView.getMeasuredHeight()) {
                    CommunityDetailFragment.this.f34611Y.setNestedScrollingEnabled(true);
                } else {
                    CommunityDetailFragment.this.f34611Y.setNestedScrollingEnabled(false);
                }
            }
        });
        this.f34631aR.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.30
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CommunityDetailFragment.this.f34631aR.setBackgroundResource(C8607R.C8609drawable.shape_15_theme);
                CommunityDetailFragment.this.f34631aR.setTextColor(CommunityDetailFragment.this.getResources().getColor(C8607R.color.button_text));
                CommunityDetailFragment.this.f34630aQ.setBackground(null);
                CommunityDetailFragment.this.f34630aQ.setTextColor(CommunityDetailFragment.this.getResources().getColor(C8607R.color.desc));
                CommunityDetailFragment.this.refreshLayout.mo33368b(true);
                CommunityDetailFragment.this.showWaitingDialog();
                CommunityDetailFragment.this.f34636aW = true;
                CommunityDetailFragment.this.f34691be = true;
                if (CommunityDetailFragment.this.f34610X != null) {
                    CommunityDetailFragment.this.f34610X.setNewData(null);
                }
                CommunityDetailFragment.this.m37616c(-1);
            }
        });
        this.f34630aQ.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.31
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CommunityDetailFragment.this.f34630aQ.setBackgroundResource(C8607R.C8609drawable.shape_15_theme);
                CommunityDetailFragment.this.f34630aQ.setTextColor(CommunityDetailFragment.this.getResources().getColor(C8607R.color.button_text));
                CommunityDetailFragment.this.f34631aR.setBackground(null);
                CommunityDetailFragment.this.f34631aR.setTextColor(CommunityDetailFragment.this.getResources().getColor(C8607R.color.desc));
                CommunityDetailFragment.this.refreshLayout.mo33368b(true);
                CommunityDetailFragment.this.showWaitingDialog();
                CommunityDetailFragment.this.f34636aW = true;
                CommunityDetailFragment.this.f34691be = false;
                CommunityDetailFragment.this.f34693bg = 1;
                if (CommunityDetailFragment.this.f34610X != null) {
                    CommunityDetailFragment.this.f34610X.setNewData(null);
                }
                CommunityDetailFragment communityDetailFragment = CommunityDetailFragment.this;
                communityDetailFragment.m37608d(communityDetailFragment.f34693bg);
            }
        });
    }

    /* renamed from: Q */
    private int m37673Q() {
        this.f34623aJ.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return this.f34623aJ.getMeasuredHeight();
    }

    /* renamed from: c */
    private void m37610c(boolean z) {
        if (z) {
            if (this.f34636aW) {
                new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.32
                    @Override // java.lang.Runnable
                    public void run() {
                        CommunityDetailFragment.this.f34633aT.setVisibility(8);
                        CommunityDetailFragment.this.f34634aU.setVisibility(0);
                    }
                }, 700L);
                List<CommentListBean> list = this.f34638aY;
                if (list != null && list.size() > 0) {
                    this.f34610X.addData((Collection) this.f34638aY);
                }
                this.f34636aW = false;
                if (this.f34638aY == null) {
                    this.refreshLayout.mo33368b(false);
                    return;
                }
                return;
            }
            this.refreshLayout.mo33363d();
            List<CommentListBean> list2 = this.f34638aY;
            if (list2 != null) {
                this.f34610X.addData((Collection) list2);
            } else {
                this.refreshLayout.mo33368b(false);
            }
        } else if (this.f34636aW) {
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.33
                @Override // java.lang.Runnable
                public void run() {
                    CommunityDetailFragment.this.f34633aT.setVisibility(8);
                    CommunityDetailFragment.this.f34634aU.setVisibility(0);
                }
            }, 700L);
            List<CommentListBean> list3 = this.f34638aY;
            if (list3 != null && list3.size() > 0) {
                this.f34610X.addData((Collection) this.f34638aY);
            }
            this.f34636aW = false;
            if (this.f34638aY == null) {
                this.refreshLayout.mo33368b(false);
            }
        } else {
            this.refreshLayout.mo33363d();
            List<CommentListBean> list4 = this.f34638aY;
            if (list4 != null) {
                this.f34610X.addData((Collection) list4);
            } else {
                this.refreshLayout.mo33368b(false);
            }
        }
    }

    /* renamed from: d */
    private void m37603d(boolean z) {
        if (z) {
            List<CommentListBean> list = this.f34638aY;
            int size = list == null ? 0 : list.size();
            if (size != 0) {
                m37616c(this.f34638aY.get(size - 1).getId());
                return;
            }
            return;
        }
        this.f34693bg++;
        m37608d(this.f34693bg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37616c(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29134aC, 3);
        cucumberParams.addParameter("movId", Integer.valueOf(this.f34675bO));
        cucumberParams.addParameter("maxId", Integer.valueOf(i));
        cucumberParams.addParameter("channel", 2);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 222, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.35
        }.getType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m37608d(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29135aD, 3);
        cucumberParams.addParameter("movId", Integer.valueOf(this.f34675bO));
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter("channel", 2);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 228, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.36
        }.getType()));
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 224 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            m37619b(extras.getString("comment_text"));
        }
    }

    /* renamed from: b */
    private void m37619b(String str) {
        this.f34610X.addData(this.f34637aX, (int) m37639a(str, C10633an.m36595a().m36558l()));
        m37611c(str);
    }

    /* renamed from: c */
    private void m37611c(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29137aF);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", this.f34675bO);
            jSONObject.put("msg", str);
            jSONObject.put("channel", CommentChannel.COMMUNITY.getType());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 224, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.37
        }.getType()));
    }

    /* renamed from: e */
    private void m37601e(int i) {
        C10650ay.m36468a(getActivity(), getString(C8607R.string.comment_input_sucess_message), 1);
        if (this.f34689bc) {
            this.f34690bd++;
            this.f34626aM.setText(C10724x.m35986e(this.f34690bd) + getString(C8607R.string.comment));
            this.f34672bL.setText(C10724x.m35986e(this.f34690bd) + getResources().getString(C8607R.string.comment));
        }
        CommentListBean commentListBean = this.f34610X.getData().get(this.f34637aX);
        commentListBean.setStrTime(getString(C8607R.string.comment_content_message_state_two));
        commentListBean.setId(i);
        this.f34610X.getData().set(this.f34637aX, commentListBean);
        this.f34610X.refreshNotifyItemChanged(this.f34637aX);
    }

    /* renamed from: a */
    private CommentListBean m37639a(String str, UserInfoBean userInfoBean) {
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
        CommunityBean communityBean = this.f34673bM;
        if (communityBean != null && !TextUtils.isEmpty(communityBean.getMyInviteCode())) {
            commentListBean.setHasAuthor(this.f34673bM.getMyInviteCode().equals(userInfoBean.getMyInviteCode()));
        }
        return commentListBean;
    }

    /* renamed from: d */
    private void m37604d(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m37601e(Integer.valueOf(jsonReader.nextString()).intValue());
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
    private void m37597e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("dataExt");
            this.f34690bd = jSONObject.getInt("cnt");
            jSONObject.getString("strCnt");
            this.f34639aZ = jSONObject.getInt("switch_discuz_show");
            this.f34687ba = jSONObject.getInt("switch_discuz_talk");
            if (this.f34690bd < 1000) {
                this.f34689bc = true;
                TextView textView = this.f34626aM;
                textView.setText(C10724x.m35986e(this.f34690bd) + getString(C8607R.string.comment));
            } else {
                this.f34689bc = false;
                TextView textView2 = this.f34626aM;
                textView2.setText(C10724x.m35986e(this.f34690bd) + getString(C8607R.string.comment));
            }
            m37671R();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: R */
    private void m37671R() {
        if (this.f34639aZ == 0) {
            this.f34629aP.setVisibility(8);
            this.f34628aO.setVisibility(8);
            this.f34623aJ.setVisibility(8);
        } else {
            this.f34623aJ.setVisibility(0);
            if (this.f34687ba == 0) {
                this.f34629aP.setVisibility(8);
                this.f34628aO.setVisibility(8);
            } else {
                this.f34623aJ.setVisibility(0);
            }
        }
        this.f34610X.m41678a(this.f34687ba);
    }

    public void onEventMainThread(ChangeZanStateEvent changeZanStateEvent) {
        int i = changeZanStateEvent.changeZanStatePosition;
        CommentListBean commentListBean = this.f34610X.getData().get(i);
        int upCnt = commentListBean.getUpCnt() + 1;
        if (upCnt < 1000) {
            commentListBean.setUpCnt(upCnt);
        }
        commentListBean.setIAmUped(1);
        this.f34610X.getData().set(i, commentListBean);
        this.f34610X.refreshNotifyItemChanged(i);
    }

    public void onEventMainThread(ShareEvent shareEvent) {
        C10537c.m36882a(getActivity(), this.f34673bM.getId(), this.f34598J.getText().toString(), this.f34673bM.getAddress().getShareUrl(), 1);
    }

    public void onEventMainThread(GirlMovChangeEvent girlMovChangeEvent) {
        if (System.currentTimeMillis() - this.f34694bh < 1000) {
            this.f34694bh = System.currentTimeMillis();
            return;
        }
        this.f34694bh = System.currentTimeMillis();
        m37581m();
        this.f34675bO = girlMovChangeEvent.getMovId();
        this.f34660b.setStartAfterPrepared(false);
        this.f34660b.setMovName("");
        this.f34660b.getCurrentPlayer().onVideoPause();
        HeadVideoPlayer headVideoPlayer = this.f34707bu;
        if (headVideoPlayer != null) {
            headVideoPlayer.setStartAfterPrepared(false);
            this.f34707bu.getCurrentPlayer().onVideoPause();
        }
        this.f34708bv = girlMovChangeEvent.getAddress();
        if (C10680c.m36258z()) {
            this.f34708bv = null;
        }
        if (this.f34708bv == null) {
            C10624ag.m36660a("TCTT", "猜你喜欢列表没有地址=================");
        } else {
            C10624ag.m36660a("TCTT", "猜你喜欢列表有地址=================");
        }
        this.f34617aD.showLoading();
        if (this.f36541ad != null) {
            this.f36541ad.setEnable(false);
        }
        this.f34731w = false;
        this.f34660b.getCurrentPlayer().setAutoFullWithSize(false);
        this.f34660b.m35919E();
        m37617c();
        this.f34636aW = true;
        this.f34655av = false;
        this.f34699bm = -1;
    }

    /* renamed from: S */
    private void m37669S() {
        this.f34650aq.m17132a();
        this.f34650aq.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.38
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                TextView textView = CommunityDetailFragment.this.f34725e;
                textView.setText(CommunityDetailFragment.this.f34612Z + " S");
                if (CommunityDetailFragment.this.f34612Z <= 0) {
                    CommunityDetailFragment communityDetailFragment = CommunityDetailFragment.this;
                    if (!communityDetailFragment.m37650a(communityDetailFragment.f34708bv)) {
                        CommunityDetailFragment.this.m37665U();
                        CommunityDetailFragment.this.m37667T();
                    } else {
                        CommunityDetailFragment.this.m37665U();
                        CommunityDetailFragment.this.m37579n();
                    }
                }
                if (CommunityDetailFragment.this.f34612Z > 0) {
                    CommunityDetailFragment.m37670R(CommunityDetailFragment.this);
                }
                if (CommunityDetailFragment.this.f34719cf <= 0) {
                    CommunityDetailFragment.this.f34728h.setText(CommunityDetailFragment.this.getResources().getString(C8607R.string.skip_ad));
                } else {
                    TextView textView2 = CommunityDetailFragment.this.f34728h;
                    textView2.setText(CommunityDetailFragment.this.getResources().getString(C8607R.string.skip_ad) + "（" + CommunityDetailFragment.this.f34719cf + "）");
                }
                if (CommunityDetailFragment.this.f34719cf > 0) {
                    CommunityDetailFragment.m37666T(CommunityDetailFragment.this);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m37667T() {
        if (m37650a(this.f34708bv)) {
            this.f34707bu.setVisibility(8);
            m37579n();
            return;
        }
        this.f34660b.m35761q();
        if (C10606a.m36724b(8) != null) {
            m37635aa();
        }
        if (!this.f34709bw || this.f34702bp || C10633an.m36595a().m36568e(C8911g.f29018aA)) {
            this.f34726f.setVisibility(8);
            this.f34707bu.setVisibility(8);
            this.f34660b.setVisibility(0);
            m37564v();
            this.f34717cd = false;
            this.f34731w = true;
            return;
        }
        this.f34717cd = false;
        this.f34731w = true;
        this.f34726f.setVisibility(8);
        this.f34660b.setVisibility(0);
        this.f34707bu.setVisibility(0);
        this.f34707bu.getCurrentPlayer().setStartAfterPrepared(true);
        this.f34707bu.m35745y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m37665U() {
        C17788a aVar = this.f34650aq;
        if (aVar != null) {
            aVar.m17132a();
            this.f34612Z = -5;
        }
    }

    /* renamed from: n */
    public void m37579n() {
        if (!this.f34615aB || !this.f34649ap) {
            this.f34717cd = false;
            this.f34731w = true;
            this.f34726f.setVisibility(8);
            this.f34660b.setVisibility(0);
            m37663V();
        }
    }

    /* renamed from: V */
    private void m37663V() {
        m37628af();
        this.f34660b.m35763p();
        this.f34660b.getCurrentPlayer().setStartAfterPrepared(true);
        this.f36542ae = true;
        if (this.f36541ad != null && this.f34660b.getCurrentVideoHeight() <= this.f34660b.getCurrentVideoWidth() && this.f34726f.getVisibility() == 8 && !this.f34701bo) {
            this.f36541ad.setEnable(true);
            this.f34660b.setAutoFullWithSize(false);
            this.f34731w = true;
        }
        m37585k().f36619ad = System.currentTimeMillis();
        m37585k().f36620ae = System.currentTimeMillis();
        m37585k().f36621af = System.currentTimeMillis();
        this.f34657ax = 0;
        this.f34660b.m35761q();
        if (C10606a.m36724b(8) != null) {
            m37635aa();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        m37661W();
    }

    /* renamed from: W */
    private void m37661W() {
        this.f34653at = false;
        if (!this.f34688bb) {
            m37677O();
        }
        VideoPlayer videoPlayer = this.f34660b;
        if (videoPlayer != null) {
            if (this.f34710bx) {
                videoPlayer.m35923C();
                this.f34710bx = false;
            }
            this.f34660b.setBackPlayerState(false);
        }
        if (this.f34716cc || (this.f34726f.getVisibility() == 0 && this.f34612Z >= 1 && this.f34645al)) {
            TextView textView = this.f34725e;
            textView.setText(this.f34612Z + " S");
            this.f34716cc = false;
            m37669S();
        }
        this.f34605S = C10633an.m36595a().m36558l();
        UserInfoBean userInfoBean = this.f34605S;
        if (userInfoBean != null) {
            this.f34606T = userInfoBean.getIsExpired();
            this.f34660b.m35757s();
            CommunityBean communityBean = this.f34673bM;
            if (communityBean != null && !TextUtils.isEmpty(communityBean.getMyInviteCode()) && this.f34605S.getMyInviteCode().equals(this.f34673bM.getMyInviteCode())) {
                this.f34698bl.setVisibility(8);
            }
        }
        this.f34640aa = C10633an.m36595a().m36577b(C10633an.f36129a);
        if (this.f34643aj) {
            this.f34660b.getCurrentPlayer().getStartButton().callOnClick();
            this.f34643aj = false;
        }
        if (this.f34649ap) {
            this.f34649ap = false;
            this.f34660b.m35763p();
            this.f34660b.getCurrentPlayer().setStartAfterPrepared(true);
        }
        if (this.f34654au && !this.f34660b.getBackPlayerState()) {
            this.f34654au = false;
            this.f34660b.setBackPlayerState(false);
            this.f34660b.getCurrentPlayer().getStartButton().callOnClick();
        }
        if (this.f34720cg) {
            this.f34707bu.getCurrentPlayer().getStartButton().callOnClick();
            this.f34720cg = false;
        }
        if (this.f34722ci) {
            this.f34722ci = false;
            this.f34707bu.m35763p();
            this.f34707bu.getCurrentPlayer().setStartAfterPrepared(true);
        }
        if (this.f34721ch && !this.f34707bu.getBackPlayerState()) {
            this.f34721ch = false;
            this.f34707bu.setBackPlayerState(false);
            this.f34707bu.getCurrentPlayer().getStartButton().callOnClick();
        }
        VideoCommentInputDialogFragment videoCommentInputDialogFragment = this.f34624aK;
        if (videoCommentInputDialogFragment != null && videoCommentInputDialogFragment.f31583c != null) {
            VideoCommentInputDialogFragment videoCommentInputDialogFragment2 = this.f34624aK;
            videoCommentInputDialogFragment2.m40014b(videoCommentInputDialogFragment2.f31583c);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        m37659X();
    }

    /* renamed from: X */
    private void m37659X() {
        if (this.f34660b != null) {
            if (this.f34716cc || (this.f34726f.getVisibility() == 0 && this.f34612Z >= 0)) {
                this.f34723cj = this.f34612Z;
                m37665U();
                if (this.f34612Z < 1) {
                    this.f34612Z = this.f34723cj;
                }
                this.f34645al = true;
            }
            if (this.f34660b.getCurrentPlayer().isPlaying()) {
                this.f34660b.getCurrentPlayer().getStartButton().callOnClick();
                this.f34643aj = true;
            } else if (this.f34660b.getCurrentPlayer().getCurrentState() == 3 && this.f34726f.getVisibility() == 8) {
                this.f34654au = true;
                this.f34660b.setBackPlayerState(true);
            } else if (this.f34660b.getCurrentState() == 1 && this.f34726f.getVisibility() == 8) {
                this.f34649ap = true;
                this.f34660b.getCurrentPlayer().setStartAfterPrepared(false);
            }
            if (this.f34707bu.getCurrentPlayer().isPlaying()) {
                this.f34707bu.getCurrentPlayer().getStartButton().callOnClick();
                this.f34720cg = true;
            } else if (this.f34707bu.getCurrentPlayer().getCurrentState() == 3 && this.f34726f.getVisibility() == 8) {
                this.f34721ch = true;
                this.f34707bu.setBackPlayerState(true);
            } else if (this.f34707bu.getCurrentState() == 1 && this.f34726f.getVisibility() == 8) {
                this.f34722ci = true;
                this.f34707bu.getCurrentPlayer().setStartAfterPrepared(false);
            }
            this.f34653at = true;
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, android.support.p019v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.f34660b != null && this.f34673bM != null && this.f34642ai != null) {
            C10633an.m36595a().m36584a(C10633an.f36129a, this.f34673bM.getId());
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C3408l lVar = this.f34705bs;
        if (lVar != null) {
            lVar.m60544k();
            this.f34705bs = null;
        }
        if (!this.f34622aI) {
            C8932e.m41311a(C9025c.C9076j.f29974a, C9025c.C9076j.f29974a, C9025c.C9076j.f29977d, this.f34675bO + C10724x.m35987d(this.f34602P) + C10724x.m35993b(System.currentTimeMillis() - this.f34621aH));
        }
        this.f34660b.getCurrentPlayer().onVideoPause();
        m37665U();
        this.f34612Z = 10;
        this.f34643aj = false;
        EventBus.getDefault().unregister(this);
        m37633ab();
        AbstractC10532a.m36900a();
    }

    /* renamed from: o */
    public static void m37577o() {
        if (C11665e.m33031a().listener() != null) {
            C11665e.m33031a().listener().onCompletion();
        }
        C11665e.m33031a().releaseMediaPlayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m37657Y() {
        C10537c.m36884a(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public void m37655Z() {
        if (!this.f34604R) {
            C10537c.m36887a(this.f34673bM.getId(), this.f34673bM.getCover().get(0).toString(), this, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m37635aa() {
        this.f34656aw.m17132a();
        this.f34657ax = 0;
        this.f34658ay = 0;
        this.f34655av = false;
        this.f34656aw.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17730a.m17310a()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.39
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                if (CommunityDetailFragment.this.f34660b.getCurrentPlayer().isLoading()) {
                    CommunityDetailFragment.m37664U(CommunityDetailFragment.this);
                    if (CommunityDetailFragment.this.f34658ay > 15) {
                        CommunityDetailFragment.this.f34658ay = 0;
                        C8932e.m41311a(C9025c.C9051ao.f29856a, C9025c.C9051ao.f29856a, C9025c.C9051ao.f29857b, CommunityDetailFragment.this.f34675bO + C10724x.m35987d(CommunityDetailFragment.this.f34602P));
                    }
                } else {
                    CommunityDetailFragment.this.f34658ay = 0;
                }
                if (CommunityDetailFragment.this.f34660b.getCurrentPlayer().isPlaying()) {
                    CommunityDetailFragment.m37660W(CommunityDetailFragment.this);
                }
                if (!CommunityDetailFragment.this.f34655av && CommunityDetailFragment.this.f34657ax >= 120 && C10606a.m36724b(8) != null && CommunityDetailFragment.this.f34605S != null && CommunityDetailFragment.this.f34605S.getIsExpired() != 1) {
                    C10633an.m36595a().m36584a(C8911g.f29056aq, C10633an.m36595a().m36576b(C8911g.f29056aq, 0) + 1);
                    CommunityDetailFragment.this.f34660b.setShowAd(true);
                    CommunityDetailFragment.this.f34655av = true;
                    CommunityDetailFragment.this.m37633ab();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public void m37633ab() {
        C17788a aVar = this.f34656aw;
        if (aVar != null) {
            aVar.m17132a();
        }
    }

    /* renamed from: ac */
    private void m37631ac() {
        if (this.f34647an == null) {
            this.f34647an = C21620x.getDb(C8614a.f27783c);
        }
        PayMovieLengthInfo payMovieLengthInfo = new PayMovieLengthInfo();
        UserInfoBean userInfoBean = this.f34605S;
        if (userInfoBean != null) {
            payMovieLengthInfo.setUserId(userInfoBean.getUserId());
        }
        int i = this.f34675bO;
        if (i > 0) {
            payMovieLengthInfo.setMovieId(i);
        }
        payMovieLengthInfo.setLocal(false);
        VideoPlayer videoPlayer = this.f34660b;
        if (!(videoPlayer == null || videoPlayer.getCurrentPlayer().getCurrentProgressBar() == null)) {
            int progress = this.f34660b.getCurrentPlayer().getCurrentProgressBar().getProgress();
            if (this.f34660b.getCurrentPlayer().getCurrentProgressBar().getProgress() != 100) {
                payMovieLengthInfo.setPercent("观看至" + progress + "%");
            } else {
                payMovieLengthInfo.setPercent("已看完");
            }
        }
        C10712p.m36122a(payMovieLengthInfo);
    }

    /* renamed from: q */
    public int m37574q() {
        return this.f34675bO;
    }

    /* renamed from: ad */
    private void m37630ad() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29200bP);
        cucumberParams.addParameter("movId", Integer.valueOf(this.f34675bO));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 14, new TypeToken<ArrayList<PlayValidateBean>>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.40
        }.getType()));
    }

    @Override // com.one.cucumber.p292ui.video.AbstractC10552d
    /* renamed from: a */
    public boolean mo36858a() {
        if (!this.f34660b.getCurrentPlayer().isAutoFullWithSize() || !this.f34660b.getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m37602e();
            HeadVideoPlayer headVideoPlayer = this.f34707bu;
            if (headVideoPlayer == null || headVideoPlayer.getVisibility() != 0) {
                return false;
            }
            this.f34707bu.setVideoAllCallBack(null);
            this.f34707bu.getCurrentPlayer().onVideoPause();
            this.f34707bu.getGSYVideoManager().releaseMediaPlayer();
            return false;
        }
        this.f34660b.getCurrentPlayer().getFullscreenButton().callOnClick();
        return true;
    }

    /* renamed from: ae */
    private void m37629ae() {
        if (this.f36541ad != null) {
            this.f36541ad.setEnable(false);
        }
        this.f34703bq = false;
        this.f34613a.scrollTo(0, 0);
        this.f34611Y.setVisibility(0);
        VideoCommentAdapter videoCommentAdapter = this.f34610X;
        if (videoCommentAdapter != null) {
            videoCommentAdapter.setNewData(null);
        }
        this.f34702bp = false;
        this.f34618aE = false;
        this.f34701bo = true;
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

    /* renamed from: af */
    private void m37628af() {
        VideoPlayer videoPlayer = this.f34660b;
        if (videoPlayer != null) {
            videoPlayer.m35911I();
        }
    }

    /* renamed from: r */
    public void m37572r() {
        showWaitingDialog();
        C8940b.m41306a(C8915i.f29326dj, String.class).m41250a("movId", Integer.valueOf(this.f34675bO)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.41
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                CommunityDetailFragment.this.hideWaitingDialog();
                EventBus.getDefault().post(new PayMovSuccessRefreshEvent(1));
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                CommunityDetailFragment.this.hideWaitingDialog();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunityDetailFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ag */
    public void m37627ag() {
        m37631ac();
        this.f34660b.getCurrentPlayer().setStartAfterPrepared(false);
        m37629ae();
        this.f34617aD.showLoading();
        this.f34708bv = null;
        this.f34702bp = true;
        this.f34718ce = false;
        m37570s();
    }

    public void onEventMainThread(PayMovSuccessRefreshEvent payMovSuccessRefreshEvent) {
        if (payMovSuccessRefreshEvent.mState == 1) {
            C10624ag.m36660a("PAPATTTT", "触发1长视频付费成功刷新");
            this.f34660b.m35747x();
            this.f34660b.m35921D();
            m37570s();
        }
    }

    /* renamed from: s */
    public void m37570s() {
        C8940b.m41306a(C8915i.f29342dz, CommunityBean.class).m41250a("id", Integer.valueOf(this.f34675bO)).m41253a(new RequestCallback<CommunityBean>() { // from class: com.one.cucumber.ui.video.CommunityDetailFragment.42
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommunityBean> baseModel2, boolean z) {
                CommunityDetailFragment.this.hideWaitingDialog();
                CommunityDetailFragment.this.f34616aC.showLoadSuccess();
                CommunityDetailFragment.this.f34617aD.showLoadSuccess();
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                    CommunityDetailFragment.this.m37624b(baseModel2.dataList.get(0));
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                CommunityDetailFragment.this.f34622aI = true;
                CommunityDetailFragment.this.f34616aC.showLoadSuccess();
                CommunityDetailFragment.this.f34617aD.showLoadFailed();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunityDetailFragment.this.hideWaitingDialog();
            }
        });
    }

    /* renamed from: b */
    public void m37624b(CommunityBean communityBean) {
        CommunityGraphicAdapter communityGraphicAdapter;
        if (communityBean != null) {
            this.f34673bM = communityBean;
            if (communityBean.getjCover() != null && communityBean.getjCover().size() > 0) {
                ArrayList<String> arrayList = new ArrayList<>();
                for (int i = 0; i < communityBean.getjCover().size(); i++) {
                    arrayList.add(communityBean.getjCover().get(i));
                }
                if (arrayList.size() > 0 && (communityGraphicAdapter = this.f34668bH) != null) {
                    communityGraphicAdapter.m41981b(arrayList);
                }
            }
            if (this.f34708bv == null) {
                this.f34708bv = communityBean.getAddress();
                m37648a(communityBean);
            }
            this.f34622aI = true;
            C8932e.m41311a(C9025c.C9076j.f29974a, C9025c.C9076j.f29974a, C9025c.C9076j.f29975b, communityBean.getId() + C10724x.m35987d(this.f34602P) + C10724x.m35993b(System.currentTimeMillis() - this.f34621aH));
            if (this.f34613a.getVisibility() == 8) {
                this.f34613a.setVisibility(0);
            }
            this.f34713c.setVisibility(0);
            if (communityBean.getType() == 10) {
                this.f34617aD.showLoadSuccess();
                this.f34593E.setText(Html.fromHtml(communityBean.getTitle()));
                this.f34594F.m35621a(communityBean.getContent());
            }
            this.f34598J.setText(Html.fromHtml(communityBean.getTitle()));
            int i2 = this.f34674bN;
            if (i2 == 7 || i2 == 2) {
                TextView textView = this.f34599K;
                textView.setText(C10724x.m35986e(communityBean.getPlayCnt()) + "播放次数");
                this.f34599K.setVisibility(0);
            }
            TextView textView2 = this.f34600L;
            textView2.setText("发表于" + communityBean.getPublishTime());
            if (communityBean.isHasFavo()) {
                this.f34663bC.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                this.f34603Q = true;
            } else {
                this.f34603Q = false;
                this.f34663bC.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
            }
            C8930b.m41342a(this.f34696bj, communityBean.getIcon());
            this.f34697bk.setText(Html.fromHtml(communityBean.getAliasName()));
            UserInfoBean userInfoBean = this.f34605S;
            if (userInfoBean == null || !userInfoBean.getMyInviteCode().equals(communityBean.getMyInviteCode())) {
                this.f34698bl.setVisibility(0);
            } else {
                this.f34698bl.setVisibility(8);
            }
            m37618b(communityBean.isHasAtten());
            this.f34711by = new FansBean();
            this.f34711by.setMyInviteCode(communityBean.getMyInviteCode());
            this.f34711by.setIcon(communityBean.getIcon());
            this.f34711by.setName(communityBean.getAliasName());
            TextView textView3 = this.f34671bK;
            textView3.setText(C10724x.m35986e(communityBean.getDownCnt()) + "");
            TextView textView4 = this.f34661bA;
            textView4.setText(C10724x.m35986e(communityBean.getFavoCnt()) + "");
            this.f34678bR.m35126c(communityBean);
            if (communityBean.getTagName() == null || communityBean.getTagName().size() <= 0) {
                this.f34597I.setVisibility(8);
            } else {
                CommunityLabelsAdapter communityLabelsAdapter = new CommunityLabelsAdapter(getActivity());
                this.f34597I.setAdapter(communityLabelsAdapter);
                this.f34597I.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
                communityLabelsAdapter.m41900a(communityBean.getTagName());
                communityLabelsAdapter.notifyDataSetChanged();
                this.f34597I.setVisibility(0);
            }
            if (!TextUtils.isEmpty(communityBean.getTopicName())) {
                TextView textView5 = this.f34680bT;
                textView5.setText("#" + communityBean.getTopicName());
                this.f34680bT.setVisibility(0);
            } else {
                this.f34680bT.setVisibility(8);
            }
            this.f34682bV = communityBean.getOriginalMovid();
            if (this.f34682bV > 0) {
                this.f34681bU.setVisibility(0);
            } else {
                this.f34681bU.setVisibility(8);
            }
            if (communityBean.getType() == 2) {
                this.f34604R = false;
                this.f34669bI.setImageResource(C8607R.C8609drawable.icon_save_normal);
            } else if (communityBean.getType() == 7) {
                if (C10712p.m36126a(communityBean.getId())) {
                    this.f34669bI.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                    this.f34604R = true;
                    return;
                }
                this.f34604R = false;
                this.f34669bI.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
            }
        }
    }
}
