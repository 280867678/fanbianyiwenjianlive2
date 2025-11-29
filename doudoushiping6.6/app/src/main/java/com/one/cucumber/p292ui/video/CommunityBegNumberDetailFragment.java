package com.one.cucumber.p292ui.video;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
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
import com.flyco.tablayout.SlidingTabLayout;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8614a;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.CommunityLabelsAdapter;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommonCount;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.DownloadMove;
import com.one.cucumber.entity.GIfBean;
import com.one.cucumber.entity.PlayValidateBean;
import com.one.cucumber.entity.SwitchVideoModel;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.entity.WonderfulGifDetailBean;
import com.one.cucumber.entity.download.PayMovieLengthInfo;
import com.one.cucumber.entity.event.ChangeSnoriInputStateEvent;
import com.one.cucumber.entity.event.CloseWonderfulDetailEvent;
import com.one.cucumber.entity.event.GoodColumnEvent;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshAttentionRedPointEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.event.ReleaseShortVideoStateEvent;
import com.one.cucumber.entity.event.ShareEvent;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.loading.Gloading;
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
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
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
import com.one.cucumber.widget.BriefIntroductionDialog;
import com.one.cucumber.widget.C10987aa;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.MarqueeView;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jaygoo.library.m3u8downloader.C18702e;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.C21620x;
import org.xutils.DbManager;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment */
/* loaded from: classes4.dex */
public class CommunityBegNumberDetailFragment extends VideoFragment<StandardGSYVideoPlayer> implements View.OnClickListener, AbstractC10552d {

    /* renamed from: J */
    private static final int f34367J = 99;

    /* renamed from: K */
    private static final int f34368K = 20;

    /* renamed from: k */
    public static final int f34369k = 3;

    /* renamed from: l */
    public static final int f34370l = 4;

    /* renamed from: m */
    public static final int f34371m = 8;

    /* renamed from: n */
    public static final int f34372n = 10;

    /* renamed from: o */
    public static final int f34373o = 14;

    /* renamed from: p */
    public static final int f34374p = 21;

    /* renamed from: w */
    public static final String f34375w = "DOWNLOAD";

    /* renamed from: x */
    public static final String f34376x = "FAVORITE";

    /* renamed from: y */
    public static final String f34377y = "SHARE";

    /* renamed from: A */
    public RecyclerView f34378A;

    /* renamed from: B */
    SlidingTabLayout f34379B;

    /* renamed from: C */
    ViewPager f34380C;

    /* renamed from: D */
    private boolean f34381D;

    /* renamed from: E */
    private TextView f34382E;

    /* renamed from: F */
    private TextView f34383F;

    /* renamed from: G */
    private TextView f34384G;

    /* renamed from: H */
    private ImageView f34385H;

    /* renamed from: I */
    private TextView f34386I;

    /* renamed from: L */
    private String f34387L;

    /* renamed from: M */
    private boolean f34388M;

    /* renamed from: N */
    private boolean f34389N;

    /* renamed from: O */
    private VideoDetail f34390O;

    /* renamed from: P */
    private UserInfoBean f34391P;

    /* renamed from: Q */
    private int f34392Q;

    /* renamed from: R */
    private String f34393R;

    /* renamed from: S */
    private String f34394S;

    /* renamed from: T */
    private String f34395T;

    /* renamed from: U */
    private long f34396U;

    /* renamed from: V */
    private int f34397V;

    /* renamed from: W */
    private int f34398W;

    /* renamed from: X */
    private long f34399X;

    /* renamed from: Y */
    private SeekBar f34400Y;

    /* renamed from: Z */
    private boolean f34401Z;

    /* renamed from: a */
    LinearLayout f34402a;

    /* renamed from: aA */
    private boolean f34403aA;

    /* renamed from: aB */
    private int f34404aB;

    /* renamed from: aC */
    private int f34405aC;

    /* renamed from: aD */
    private long f34406aD;

    /* renamed from: aF */
    private LinearLayout f34408aF;

    /* renamed from: aG */
    private VideoCommentInputDialogFragment f34409aG;

    /* renamed from: aI */
    private RelativeLayout f34411aI;

    /* renamed from: aJ */
    private TextView f34412aJ;

    /* renamed from: aK */
    private int f34413aK;

    /* renamed from: aO */
    private boolean f34417aO;

    /* renamed from: aP */
    private boolean f34418aP;

    /* renamed from: aQ */
    private int f34419aQ;

    /* renamed from: aT */
    private int f34422aT;

    /* renamed from: aU */
    private long f34423aU;

    /* renamed from: aV */
    private CircleImageView f34424aV;

    /* renamed from: aW */
    private TextView f34425aW;

    /* renamed from: aX */
    private TextView f34426aX;

    /* renamed from: aZ */
    private boolean f34428aZ;

    /* renamed from: aa */
    private boolean f34429aa;

    /* renamed from: ah */
    private boolean f34430ah;

    /* renamed from: ai */
    private int f34431ai;

    /* renamed from: aj */
    private DbManager f34432aj;

    /* renamed from: ak */
    private boolean f34433ak;

    /* renamed from: al */
    private boolean f34434al;

    /* renamed from: an */
    private int f34436an;

    /* renamed from: ao */
    private Dialog f34437ao;

    /* renamed from: ap */
    private boolean f34438ap;

    /* renamed from: aq */
    private boolean f34439aq;

    /* renamed from: ar */
    private boolean f34440ar;

    /* renamed from: at */
    private int f34442at;

    /* renamed from: au */
    private int f34443au;

    /* renamed from: av */
    private AbstractC10556h f34444av;

    /* renamed from: ax */
    private boolean f34446ax;

    /* renamed from: ay */
    private Gloading.Holder f34447ay;

    /* renamed from: az */
    private Gloading.Holder f34448az;

    /* renamed from: b */
    VideoPlayer f34449b;

    /* renamed from: bA */
    private MarqueeView f34450bA;

    /* renamed from: bB */
    private RelativeLayout f34451bB;

    /* renamed from: bC */
    private ImageView f34452bC;

    /* renamed from: bD */
    private boolean f34453bD;

    /* renamed from: bE */
    private TextView f34454bE;

    /* renamed from: bF */
    private TextView f34455bF;

    /* renamed from: bG */
    private FansBean f34456bG;

    /* renamed from: bH */
    private C11633a f34457bH;

    /* renamed from: bI */
    private C10818a f34458bI;

    /* renamed from: bJ */
    private boolean f34459bJ;

    /* renamed from: bM */
    private boolean f34462bM;

    /* renamed from: bO */
    private boolean f34464bO;

    /* renamed from: bP */
    private int f34465bP;

    /* renamed from: bQ */
    private boolean f34466bQ;

    /* renamed from: bR */
    private boolean f34467bR;

    /* renamed from: bS */
    private boolean f34468bS;

    /* renamed from: bT */
    private int f34469bT;

    /* renamed from: bU */
    private ArrayList<Fragment> f34470bU;

    /* renamed from: bW */
    private WonderfulShinfanCommentFragment f34472bW;

    /* renamed from: bX */
    private WonderfulNormalCommentFragment f34473bX;

    /* renamed from: bZ */
    private TextView f34475bZ;

    /* renamed from: ba */
    private boolean f34476ba;

    /* renamed from: bc */
    private boolean f34478bc;

    /* renamed from: bd */
    private C3408l f34479bd;

    /* renamed from: bf */
    private HeadVideoPlayer f34481bf;

    /* renamed from: bg */
    private AddressBean f34482bg;

    /* renamed from: bh */
    private boolean f34483bh;

    /* renamed from: bi */
    private WonderfulGifDetailBean f34484bi;

    /* renamed from: bj */
    private ADBean f34485bj;

    /* renamed from: bk */
    private String f34486bk;

    /* renamed from: bl */
    private String f34487bl;

    /* renamed from: bm */
    private String f34488bm;

    /* renamed from: bo */
    private RelativeLayout f34490bo;

    /* renamed from: bp */
    private RelativeLayout f34491bp;

    /* renamed from: bq */
    private ImageView f34492bq;

    /* renamed from: br */
    private RelativeLayout f34493br;

    /* renamed from: bs */
    private TextView f34494bs;

    /* renamed from: bt */
    private AttentionStateButton f34495bt;

    /* renamed from: bu */
    private TextView f34496bu;

    /* renamed from: bv */
    private CommunityBean f34497bv;

    /* renamed from: bw */
    private int f34498bw;

    /* renamed from: bx */
    private int f34499bx;

    /* renamed from: by */
    private ArrayList<String> f34500by;

    /* renamed from: bz */
    private UserBadgeView f34501bz;

    /* renamed from: c */
    LinearLayout f34502c;

    /* renamed from: ca */
    private TextView f34503ca;

    /* renamed from: d */
    ImageView f34504d;

    /* renamed from: e */
    TextView f34505e;

    /* renamed from: f */
    RelativeLayout f34506f;

    /* renamed from: g */
    TextView f34507g;

    /* renamed from: h */
    TextView f34508h;

    /* renamed from: i */
    ImageView f34509i;

    /* renamed from: q */
    public boolean f34511q;

    /* renamed from: r */
    View f34512r;

    /* renamed from: s */
    View f34513s;

    /* renamed from: t */
    View f34514t;

    /* renamed from: u */
    public BriefIntroductionDialog f34515u;

    /* renamed from: v */
    LinearLayout f34516v;

    /* renamed from: z */
    ImageView f34517z;

    /* renamed from: j */
    String f34510j = "";

    /* renamed from: am */
    private C17788a f34435am = new C17788a();

    /* renamed from: as */
    private C17788a f34441as = new C17788a();

    /* renamed from: aw */
    private final int f34445aw = 120;

    /* renamed from: aE */
    private boolean f34407aE = true;

    /* renamed from: aH */
    private String f34410aH = "comment";

    /* renamed from: aL */
    private int f34414aL = 0;

    /* renamed from: aM */
    private int f34415aM = 1;

    /* renamed from: aN */
    private int f34416aN = 1;

    /* renamed from: aR */
    private boolean f34420aR = true;

    /* renamed from: aS */
    private int f34421aS = 10;

    /* renamed from: aY */
    private int f34427aY = -1;

    /* renamed from: bb */
    private boolean f34477bb = false;

    /* renamed from: be */
    private GLSurfaceView f34480be = null;

    /* renamed from: bn */
    private int f34489bn = -1;

    /* renamed from: bK */
    private String f34460bK = "testPlayer";

    /* renamed from: bL */
    private boolean f34461bL = false;

    /* renamed from: bN */
    private boolean f34463bN = false;

    /* renamed from: bV */
    private String[] f34471bV = {""};

    /* renamed from: bY */
    private int f34474bY = 2;

    /* renamed from: a */
    public void m37783a(ADBean aDBean) {
    }

    @Override // com.one.cucumber.video.VideoFragment
    /* renamed from: h */
    public void mo35943h() {
    }

    /* renamed from: B */
    static /* synthetic */ int m37824B(CommunityBegNumberDetailFragment communityBegNumberDetailFragment) {
        int i = communityBegNumberDetailFragment.f34397V;
        communityBegNumberDetailFragment.f34397V = i - 1;
        return i;
    }

    /* renamed from: D */
    static /* synthetic */ int m37822D(CommunityBegNumberDetailFragment communityBegNumberDetailFragment) {
        int i = communityBegNumberDetailFragment.f34465bP;
        communityBegNumberDetailFragment.f34465bP = i - 1;
        return i;
    }

    /* renamed from: E */
    static /* synthetic */ int m37820E(CommunityBegNumberDetailFragment communityBegNumberDetailFragment) {
        int i = communityBegNumberDetailFragment.f34443au;
        communityBegNumberDetailFragment.f34443au = i + 1;
        return i;
    }

    /* renamed from: H */
    static /* synthetic */ int m37814H(CommunityBegNumberDetailFragment communityBegNumberDetailFragment) {
        int i = communityBegNumberDetailFragment.f34442at;
        communityBegNumberDetailFragment.f34442at = i + 1;
        return i;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f34499bx = arguments.getInt(CommunityDetailActivity.f34564c);
        this.f34498bw = arguments.getInt("community_type");
        if (this.f34498bw == 5) {
            this.f34482bg = (AddressBean) arguments.getParcelable(CommunityDetailActivity.f34567f);
        } else {
            this.f34500by = arguments.getStringArrayList(CommunityDetailActivity.f34566e);
        }
        this.f34407aE = true;
        parentInitSpeed(null);
        this.f34396U = System.currentTimeMillis();
        this.f34423aU = System.currentTimeMillis();
        C10624ag.m36660a("TCT", "onclickMov2");
        if (C10606a.m36724b(8) != null) {
            m37795R();
        }
        C10624ag.m36660a("TCT", "onclickMov3");
        AbstractC10532a.m36899a(getActivity());
        if (this.f34498bw == 5) {
            EventBus.getDefault().post(new ReleaseShortVideoStateEvent(1));
        }
    }

    /* renamed from: b */
    public void m37767b() {
        int b = (int) C10714r.m36109b();
        int i = (b * 9) / 16;
        new LinearLayout.LayoutParams(b, i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(b, i);
        this.f34449b.setLayoutParams(layoutParams);
        this.f34506f.setLayoutParams(layoutParams);
        this.f34513s.setLayoutParams(layoutParams);
        this.f34481bf.setLayoutParams(layoutParams);
        this.f34413aK = i;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        C10624ag.m36660a("TCT", "onclickMov4");
        m37767b();
        this.f34444av = new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.1
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CommunityBegNumberDetailFragment.this.f34442at = 0;
                CommunityBegNumberDetailFragment.this.f34440ar = false;
                CommunityBegNumberDetailFragment.this.f34449b.m35761q();
                if (C10606a.m36724b(8) != null) {
                    CommunityBegNumberDetailFragment.this.m37795R();
                }
            }
        };
        this.f34449b.setLockClickListener(new AbstractC11650g() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.12
            @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11650g
            /* renamed from: a */
            public void mo33103a(View view, boolean z) {
                if (CommunityBegNumberDetailFragment.this.f36541ad != null) {
                    CommunityBegNumberDetailFragment.this.f36541ad.setEnable(!z);
                    CommunityBegNumberDetailFragment.this.f34449b.getCurrentPlayer().setRotateViewAuto(!z);
                }
            }
        });
        this.f34400Y = (SeekBar) this.f34449b.findViewById(C8607R.C8610id.progress);
        m37772a(this.f34450bA);
        m37817G();
        initRefreshLayout();
        m37791V();
        C10624ag.m36660a("TCT", "onclickMov5");
        this.f34449b.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.23
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CommunityBegNumberDetailFragment.this.getActivity() != null) {
                    CommunityBegNumberDetailFragment.this.getActivity().onBackPressed();
                }
            }
        });
        this.f34449b.setmTimeoutListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.28
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CommunityBegNumberDetailFragment.this.m37758c();
                CommunityBegNumberDetailFragment.this.f34440ar = false;
            }
        });
        this.f34448az = Gloading.getDefault().wrap(this.f34402a).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.29
            @Override // java.lang.Runnable
            public void run() {
                CommunityBegNumberDetailFragment.this.m37734l();
                CommunityBegNumberDetailFragment.this.m37758c();
                CommunityBegNumberDetailFragment.this.f34440ar = false;
            }
        });
        this.f34447ay = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.30
            @Override // java.lang.Runnable
            public void run() {
                CommunityBegNumberDetailFragment.this.m37734l();
                CommunityBegNumberDetailFragment.this.m37758c();
                CommunityBegNumberDetailFragment.this.f34440ar = false;
            }
        });
        this.f34448az.showLoading();
        m37758c();
        C10624ag.m36660a("TCT", "onclickMov6");
        return this.f34447ay.getWrapper();
    }

    /* renamed from: a */
    private void m37772a(MarqueeView marqueeView) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("按照字母加数字发布番号，第一个获得瓜友们10个真番信息会自动置顶");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        marqueeView.setLayoutManager(linearLayoutManager);
        MarqueeView.InnerAdapter innerAdapter = new MarqueeView.InnerAdapter(arrayList, this.mContext);
        innerAdapter.m35264a(12, true);
        marqueeView.setAdapter(innerAdapter);
    }

    /* renamed from: c */
    public void m37758c() {
        this.f34483bh = false;
        m37819F();
    }

    /* renamed from: q */
    private void m37725q() {
        GSYVideoType.setShowType(0);
        mo35944g().setVideoAllCallBack(this).setStartAfterPrepared(false).setPlayTag("videoplayer1").setPlayPosition(1).build((StandardGSYVideoPlayer) this.f34449b);
        if (!m37782a(this.f34482bg)) {
            C10624ag.m36660a("TCTT", "initUrlPlayer=====================有地址");
            m37721s();
            this.f34464bO = true;
            return;
        }
        C10624ag.m36660a("TCTT", "initUrlPlayer=====================没有地址");
        this.f34481bf.setVisibility(8);
        this.f34449b.setVisibility(0);
        m37752d();
        m37792U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m37782a(AddressBean addressBean) {
        if (addressBean == null) {
            C10624ag.m36660a("TCTT", "mIsEmptyAddressBean=null");
            return true;
        } else if (!TextUtils.isEmpty(addressBean.get_$360P()) || !TextUtils.isEmpty(addressBean.get_$720P()) || !TextUtils.isEmpty(addressBean.get_$480P()) || !TextUtils.isEmpty(addressBean.get_$240P()) || !TextUtils.isEmpty(addressBean.get_$1080P())) {
            C10624ag.m36660a("TCTT", "mIsEmptyAddressBean正常");
            return false;
        } else {
            C10624ag.m36660a("TCTT", "mIsEmptyAddressBean没有分辨率");
            return true;
        }
    }

    /* renamed from: a */
    public void m37779a(VideoDetail videoDetail) {
        if (videoDetail.isHasFavor()) {
            this.f34492bq.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            this.f34388M = true;
            return;
        }
        this.f34388M = false;
        this.f34492bq.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
    }

    /* renamed from: d */
    public void m37752d() {
        m37728o();
    }

    /* renamed from: r */
    private void m37723r() {
        if (this.f36541ad != null) {
            this.f36541ad.setEnable(false);
        }
        C10624ag.m36660a("TCTT", "showTimesDialogOnFinish,释放播放器");
        this.f34481bf.getCurrentPlayer().setStartAfterPrepared(false);
        this.f34481bf.getCurrentPlayer().release();
        this.f34449b.getCurrentPlayer().setStartAfterPrepared(false);
        this.f34449b.getCurrentPlayer().release();
        this.f34511q = false;
        this.f34449b.setAutoFullWithSize(true);
        C8932e.m41311a("视频详情", C9025c.C9044an.f29824d, C9025c.C9044an.f29824d);
        C11042g.m34867a(getActivity(), new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.31
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                PromoteActivity.m38495a(CommunityBegNumberDetailFragment.this.mContext);
            }
        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.32
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (CommunityBegNumberDetailFragment.this.getActivity() != null) {
                    CommunityBegNumberDetailFragment.this.getActivity().finish();
                }
            }
        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.33
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (CommunityBegNumberDetailFragment.this.getActivity() != null) {
                    CommunityBegNumberDetailFragment.this.getActivity().finish();
                }
            }
        }, getResources().getString(C8607R.string.null_remaining_playback_times), getResources().getString(C8607R.string.null_remaining_playback_times_des), getResources().getString(C8607R.string.free_access_number), getResources().getString(C8607R.string.cancel), false);
    }

    /* renamed from: a */
    public void m37780a(final CommunityBean communityBean) {
        String b = C10633an.m36595a().m36575b(C8911g.f29064ay, "");
        this.f34449b.setAutoFullWithSize(true);
        if (TextUtils.isEmpty(b) || this.f34477bb || C10633an.m36595a().m36568e(C8911g.f29018aA)) {
            C10624ag.m36660a("TCTT", "initVideoAll，适配器直接播放正片");
            m37757c(communityBean);
            return;
        }
        C4462i[] iVarArr = {C10820a.m35685b(getActivity())};
        this.f34449b.setADEndPlayerVideo(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.2
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C10624ag.m36660a("TCTT", "initVideoAll，setADEndPlayerVideo,mIsSkipAd=" + CommunityBegNumberDetailFragment.this.f34461bL);
                CommunityBegNumberDetailFragment.this.m37757c(communityBean);
            }
        });
        this.f34476ba = true;
        this.f34449b.setStartAfterPrepared(this.f34461bL);
        C10624ag.m36660a("TCTT", "initVideoAll，片头缓存mIsHeaderPlayer=" + this.f34476ba + "，mIsSkipAd=" + this.f34461bL);
        int a = C10700h.m36195a().m36194a(C10700h.m36195a().m36189a(b));
        StringBuilder sb = new StringBuilder();
        sb.append(C8915i.m41417a(a));
        sb.append(b);
        String sb2 = sb.toString();
        C10624ag.m36660a("TCTT", "initVideoAll，适配器直接播放片头,testProxyUrl=" + sb2);
        iVarArr[0].m55682a(C10820a.m35686b(), sb2);
        C10820a.m35686b().m35687a(iVarArr[0]);
        this.f34449b.setUp(iVarArr[0].m55678a(sb2), false, "");
        this.f34449b.m35845a(true);
        this.f34449b.m35745y();
    }

    /* renamed from: b */
    public void m37764b(VideoDetail videoDetail) {
        if (videoDetail != null) {
            C10624ag.m36660a("TCTT", "ad播放完结的监听22222");
            boolean z = false;
            this.f34476ba = false;
            this.f34449b.setCoverImg(videoDetail.getCover());
            this.f34449b.m35757s();
            this.f34449b.setVideoVipFlagState(0);
            C10624ag.m36660a("TCTT", "detailBean.getVipFlag()=" + videoDetail.getVipFlag() + ",detailBean.getMovName()=" + videoDetail.getMovName());
            this.f34449b.setMovId(videoDetail.getId());
            this.f34449b.setMovName(videoDetail.getMovName());
            this.f34393R = videoDetail.getCover();
            this.f34395T = videoDetail.getMovName();
            VideoPlayer videoPlayer = this.f34449b;
            if (videoDetail.getIsVr() == 1) {
                z = true;
            }
            videoPlayer.setIsVR(z);
            ImageView imageView = new ImageView(this.mContext);
            C8930b.m41333c(imageView, this.f34393R);
            this.f34449b.setThumbImageView(imageView);
            this.f34449b.setCoverImg(this.f34393R);
        }
    }

    /* renamed from: s */
    private void m37721s() {
        mo35944g().setVideoAllCallBack(this).setStartAfterPrepared(false).setPlayTag("videoplayer2").setPlayPosition(2).build((StandardGSYVideoPlayer) this.f34481bf);
        m35940y();
        this.f34481bf.setADEndPlayerVideo(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.3
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C10624ag.m36660a("TCTT", "initUrlPlayer=片头播放完全" + CommunityBegNumberDetailFragment.this.f34481bf);
                CommunityBegNumberDetailFragment.this.m37809K();
                CommunityBegNumberDetailFragment.this.m37719t();
            }
        });
        m37715v();
        int a = C10700h.m36195a().m36192a(this.f34482bg);
        String a2 = C10632am.m36596a(C8915i.m41412c(a), C8915i.m41414b(a));
        C10624ag.m36660a("TCTT", "VideoPlayer根据域名获取的domain===========" + a2);
        ArrayList<SwitchVideoModel> a3 = m37781a(this.f34482bg, a2);
        this.f34449b.setClarity(a3, C10676ba.m36374a(a3, this.f34482bg, C10633an.m36595a().m36560j()));
        this.f34449b.m35745y();
        final String[] strArr = {C10633an.m36595a().m36575b(C8911g.f29064ay, "")};
        C10624ag.m36660a("TCTT", "1movHeader=" + strArr[0]);
        strArr[0] = C10676ba.m36375a(strArr[0]);
        this.f34483bh = TextUtils.isEmpty(strArr[0]) ^ true;
        StringBuilder sb = new StringBuilder();
        sb.append("2movHeader=");
        sb.append(strArr[0]);
        sb.append(",mIsHavePlayHeader=");
        sb.append(this.f34483bh);
        sb.append(",!mIsReseatPlayer=");
        sb.append(!this.f34477bb);
        sb.append(",!PreferencesUtil.getInstance().getBoolean(PreferencesConstant.ALLOW_VIDEO_HEADER)=");
        sb.append(true ^ C10633an.m36595a().m36568e(C8911g.f29018aA));
        C10624ag.m36660a("TCTT", sb.toString());
        C10624ag.m36660a("TCTT", "PreferencesUtil.getInstance().getCurrentSpeed()=" + C10633an.m36595a().m36560j());
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.4
            @Override // java.lang.Runnable
            public void run() {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("2movHeader=");
                sb2.append(strArr[0]);
                sb2.append("，最终判断片头=");
                sb2.append(CommunityBegNumberDetailFragment.this.f34483bh && !CommunityBegNumberDetailFragment.this.f34477bb && !C10633an.m36595a().m36568e(C8911g.f29018aA));
                C10624ag.m36660a("TCTT", sb2.toString());
                if (!CommunityBegNumberDetailFragment.this.f34483bh || CommunityBegNumberDetailFragment.this.f34477bb || C10633an.m36595a().m36568e(C8911g.f29018aA)) {
                    C10624ag.m36660a("TCTT", "没有片头的直接播放url,mIsSkipAd=" + CommunityBegNumberDetailFragment.this.f34461bL);
                    CommunityBegNumberDetailFragment.this.f34481bf.setVisibility(8);
                    CommunityBegNumberDetailFragment.this.f34449b.setVisibility(0);
                    if (CommunityBegNumberDetailFragment.this.f34461bL) {
                        CommunityBegNumberDetailFragment.this.m37809K();
                    }
                    C10624ag.m36660a("TCTT", "videoPlayer.getCurrentPlayer().getCurrentState()=" + CommunityBegNumberDetailFragment.this.f34449b.getCurrentPlayer().getCurrentState());
                    if (CommunityBegNumberDetailFragment.this.f34461bL) {
                        CommunityBegNumberDetailFragment.this.f34449b.getCurrentPlayer().setStartAfterPrepared(true);
                        CommunityBegNumberDetailFragment.this.f34449b.m35763p();
                    }
                    CommunityBegNumberDetailFragment.this.f34476ba = false;
                    return;
                }
                String[] strArr2 = strArr;
                strArr2[0] = "file://" + strArr[0];
                C10624ag.m36660a("TCTT", "有片头的直接播放url");
                CommunityBegNumberDetailFragment.this.f34476ba = true;
                CommunityBegNumberDetailFragment.this.f34481bf.setVisibility(0);
                CommunityBegNumberDetailFragment.this.f34481bf.getCurrentPlayer().setStartAfterPrepared(CommunityBegNumberDetailFragment.this.f34461bL);
                C10624ag.m36660a("TCTT", "111LocalM3u8=");
                String a4 = CommunityBegNumberDetailFragment.this.m37771a(strArr[0]);
                C10624ag.m36660a("TCTT", "222LocalM3u8=" + a4);
                CommunityBegNumberDetailFragment.this.f34481bf.setUp(a4, false, "");
                CommunityBegNumberDetailFragment.this.f34481bf.m35845a(true);
                C10624ag.m36660a("TCTT", "跳过片头，直接缓冲片头触发=" + a4);
                CommunityBegNumberDetailFragment.this.f34481bf.m35745y();
            }
        }, 700L);
    }

    /* renamed from: a */
    public String m37771a(String str) {
        m37748e();
        if (this.f34458bI == null) {
            this.f34458bI = new C10818a();
        }
        String a = this.f34458bI.m35695a(str);
        this.f34458bI.m35696a();
        return a;
    }

    /* renamed from: e */
    public void m37748e() {
        C10818a aVar = this.f34458bI;
        if (aVar != null) {
            aVar.m1618n();
            this.f34458bI.m35694b();
            this.f34458bI = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m37719t() {
        C18702e.m14791a().m14782b();
        this.f34476ba = false;
        this.f34481bf.setVisibility(8);
        this.f34449b.setVisibility(0);
        m37717u();
        this.f34449b.getCurrentPlayer().setStartAfterPrepared(true);
        this.f34449b.m35845a(false);
        this.f34506f.setVisibility(8);
        C10624ag.m36660a("TCTT", "有片头的直接播放url，startPlayer的videoPlayer.getCurrentPlayer()=" + this.f34449b.getCurrentPlayer().getCurrentState());
        if (this.f34449b.getCurrentPlayer().getCurrentState() == 5) {
            m37787Z();
            this.f34449b.m35763p();
        } else {
            this.f34459bJ = true;
        }
        if (getActivity() != null && !getActivity().isFinishing() && !TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29065az))) {
            this.f34449b.setWaterMarkUrl(C10633an.m36595a().m36566f(C8911g.f29065az));
        }
    }

    /* renamed from: u */
    private void m37717u() {
        UserInfoBean userInfoBean;
        if (this.f34449b.getCurrentVideoHeight() > this.f34449b.getCurrentVideoWidth()) {
            this.f34449b.setAutoFullWithSize(true);
            this.f34511q = false;
            C10624ag.m36660a("TCTT", "onPrepared1");
            this.f34449b.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (CommunityBegNumberDetailFragment.this.f34449b.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                        C10624ag.m36660a("TCTT", "竖直全屏屏幕1");
                        CommunityBegNumberDetailFragment.this.f34449b.getCurrentPlayer().getFullscreenButton().callOnClick();
                        return;
                    }
                    C10624ag.m36660a("TCTT", "竖直全屏屏幕2");
                    if (CommunityBegNumberDetailFragment.this.getActivity() != null) {
                        CommunityBegNumberDetailFragment.this.getActivity().finish();
                    }
                }
            });
        } else if (this.f36541ad != null && this.f34449b.getCurrentVideoHeight() <= this.f34449b.getCurrentVideoWidth() && this.f34506f.getVisibility() == 8 && !this.f34476ba && (userInfoBean = this.f34391P) != null && userInfoBean.getIsExpired() != 1) {
            C10624ag.m36660a("TCTT", "ad_video_player.VISIBLE1111111");
            this.f36541ad.setEnable(true);
            this.f34449b.setAutoFullWithSize(false);
            this.f34511q = true;
        }
        if (getActivity() != null && getActivity().getWindow() != null) {
            getActivity().getWindow().addFlags(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37757c(CommunityBean communityBean) {
        String str;
        if (communityBean != null && getActivity() != null && !getActivity().isFinishing()) {
            C10624ag.m36660a("TCTT", "ad播放完结的监听111111");
            this.f34476ba = false;
            C10624ag.m36660a("jinmu", "ad播放完结的监听");
            this.f34449b.setCoverImg(communityBean.getCover().get(0).toString());
            this.f34449b.m35845a(false);
            this.f34449b.m35757s();
            this.f34449b.setVideoVipFlagState(0);
            this.f34449b.setMovId(communityBean.getId());
            this.f34393R = communityBean.getCover().get(0).toString();
            ImageView imageView = new ImageView(this.mContext);
            C8930b.m41333c(imageView, this.f34393R);
            this.f34449b.setThumbImageView(imageView);
            this.f34449b.setCoverImg(this.f34393R);
            int a = C10700h.m36195a().m36192a(communityBean.getAddress());
            String a2 = C10632am.m36596a(C8915i.m41412c(a), C8915i.m41414b(a));
            C10624ag.m36660a("TCTT", "VideoPlayer根据域名获取的domain===========" + a2);
            ArrayList<SwitchVideoModel> a3 = m37781a(communityBean.getAddress(), a2);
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
                this.f34449b.setNetData(str);
            }
            if (a3 != null && a3.size() != 0) {
                if (!this.f34428aZ) {
                    this.f34428aZ = true;
                    m35939z();
                }
                if (this.f34506f.getVisibility() == 8) {
                    C10624ag.m36660a("TCTT", "initAd2,setStartAfterPrepared(true)");
                    this.f34449b.getCurrentPlayer().setStartAfterPrepared(true);
                }
                this.f34449b.setClarity(a3, C10676ba.m36374a(a3, communityBean.getAddress(), C10633an.m36595a().m36560j()));
                this.f34449b.m35765o();
                C10624ag.m36660a("TCTT", "ad_video_player.VISIBLE8");
                if (!TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29065az))) {
                    this.f34449b.setWaterMarkUrl(C10633an.m36595a().m36566f(C8911g.f29065az));
                }
                m37717u();
                m37715v();
            }
        }
    }

    /* renamed from: v */
    private void m37715v() {
        this.f34449b.setErrorStateListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.6
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (CommunityBegNumberDetailFragment.this.f34481bf != null) {
                    C10624ag.m36660a("TCTT", "隐藏片头播放器");
                    CommunityBegNumberDetailFragment.this.f34481bf.setVisibility(8);
                }
            }
        });
        this.f34449b.setRequestMovBorwse(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.7
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CommunityBegNumberDetailFragment.this.m37793T();
                CommunityBegNumberDetailFragment.this.f34449b.getCurrentPlayer().setStartAfterPrepared(false);
                C10624ag.m36660a("TCTT", "setRequestMovBorwse===============重新播放+movId=" + CommunityBegNumberDetailFragment.this.f34499bx);
                CommunityBegNumberDetailFragment.this.m37792U();
                CommunityBegNumberDetailFragment.this.f34448az.showLoading();
                CommunityBegNumberDetailFragment.this.f34482bg = null;
                CommunityBegNumberDetailFragment.this.f34477bb = true;
                CommunityBegNumberDetailFragment.this.f34464bO = false;
                CommunityBegNumberDetailFragment.this.m37758c();
            }
        });
        this.f34449b.setFeedbackListener(new AbstractC10557i() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.8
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
                    C10987aa.m35112a((Activity) CommunityBegNumberDetailFragment.this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.8.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj3) {
                            if (obj3 != null) {
                                CommunityBegNumberDetailFragment communityBegNumberDetailFragment = CommunityBegNumberDetailFragment.this;
                                String string = CommunityBegNumberDetailFragment.this.getString(C8607R.string.unable_to_player);
                                communityBegNumberDetailFragment.requestUserFeedBack(string, str + "", intValue);
                            }
                        }
                    });
                }
            }
        });
        this.f34449b.setStartVRListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.9
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C10624ag.m36660a("VRPlayer", "startVRPlayer");
                CommunityBegNumberDetailFragment.this.m37713w();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m37713w() {
        VideoPlayer videoPlayer = this.f34449b;
        if (videoPlayer != null && videoPlayer.getFullWindowPlayer() != null) {
            this.f34478bc = true;
            View inflate = LayoutInflater.from(getActivity()).inflate(C8607R.C8611layout.layout_vr, (ViewGroup) null);
            this.f34517z = (ImageView) inflate.findViewById(C8607R.C8610id.img_close_vr);
            this.f34480be = (GLSurfaceView) inflate.findViewById(C8607R.C8610id.surface_view);
            this.f34449b.getFullWindowPlayer().addView(inflate);
            this.f34517z.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.10
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CommunityBegNumberDetailFragment.this.m37821E();
                }
            });
            m37711x();
        }
    }

    /* renamed from: x */
    private void m37711x() {
        this.f34479bd = C3408l.m60549f(getActivity()).m60536a(102).m60515b(3).m60511c(214).m60509c(true).m60519a(new C3408l.AbstractC3425m() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.14
            @Override // com.asha.vrlib.C3408l.AbstractC3425m
            /* renamed from: a */
            public void mo36969a(Surface surface) {
                CommunityBegNumberDetailFragment.this.f34449b.getLandPlayer().setSurface(surface);
            }
        }).m60520a(new C3408l.AbstractC3424l() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.13
            @Override // com.asha.vrlib.C3408l.AbstractC3424l
            /* renamed from: a */
            public void mo36970a(int i) {
                String str;
                if (i == 1) {
                    str = "onNotSupport:MOTION";
                } else {
                    str = "onNotSupport:" + i;
                }
                Toast.makeText(CommunityBegNumberDetailFragment.this.getActivity(), str, 0).show();
            }
        }).m60530a(new C3298i().m60977b(0.7f).m60973d(0.8f).m60975c(1.0f)).m60516a(true).m60529a(new AbstractC3307c() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.11
            @Override // com.asha.vrlib.AbstractC3307c
            /* renamed from: a */
            public C3285b mo36971a(int i) {
                return C3285b.m61089m().m61061h(0.0f).m61080a();
            }
        }).m60528a(new C10533a()).m60532a(new C3287a().m61075a(false).m61077a(0.7f)).m60534a(this.f34480be);
        this.f34479bd.m60573a(true);
        C3408l lVar = this.f34479bd;
        if (lVar != null) {
            lVar.m60540o();
            this.f34479bd.m60557d(getActivity());
        }
        this.f34449b.getLandPlayer().getGSYVideoManager().getPlayer().mo33014a().setOnVideoSizeChangedListener(new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.15
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
                CommunityBegNumberDetailFragment.this.f34479bd.m60589a(i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void m37821E() {
        VideoPlayer videoPlayer;
        if (!(this.f34479bd == null || (videoPlayer = this.f34449b) == null || videoPlayer.getFullWindowPlayer() == null)) {
            this.f34479bd.m60544k();
            this.f34479bd = null;
        }
        GLSurfaceView gLSurfaceView = this.f34480be;
        if (gLSurfaceView != null) {
            gLSurfaceView.setVisibility(8);
            this.f34480be = null;
            this.f34449b.getCurrentPlayer().getStartButton().callOnClick();
            this.f34449b.getCurrentPlayer().getStartButton().callOnClick();
            this.f34478bc = false;
            ImageView imageView = this.f34517z;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    /* renamed from: c */
    public void m37756c(VideoDetail videoDetail) {
        this.f34382E.setText(videoDetail.getMovName());
        this.f34383F.setText(videoDetail.getStrPlayCnt());
        TextView textView = this.f34384G;
        textView.setText(getResources().getString(C8607R.string.up_time_count) + videoDetail.getGmtCreate());
    }

    /* renamed from: a */
    public ArrayList<SwitchVideoModel> m37781a(AddressBean addressBean, String str) {
        return SwitchVideoModel.getSwitchVideoModelList(addressBean, str);
    }

    /* renamed from: F */
    private void m37819F() {
        this.f34461bL = false;
        this.f34511q = false;
        this.f34506f.setVisibility(0);
        this.f34449b.getCurrentPlayer().setStartAfterPrepared(false);
        this.f34391P = C10633an.m36595a().m36558l();
        this.f34412aJ.setHint("提供番号功德无量~");
        if (this.f34498bw == 4) {
            this.f34385H.setImageResource(C8607R.C8609drawable.icon_save_normal);
            this.f34491bp.setVisibility(0);
            this.f34506f.setVisibility(0);
            this.f34508h.setVisibility(8);
            this.f34507g.setVisibility(8);
            this.f34505e.setVisibility(8);
            this.f34504d.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.f34394S = this.f34500by.get(0);
            C8930b.m41333c(this.f34504d, this.f34500by.get(0));
            m37728o();
            this.f34481bf.setVisibility(8);
            this.f34449b.setVisibility(8);
            m37752d();
            hideWaitingDialog();
            this.f34447ay.showLoadSuccess();
            this.f34448az.showLoadSuccess();
            return;
        }
        this.f34491bp.setVisibility(8);
        this.f34504d.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f34485bj = C10606a.m36737a(5);
        C10624ag.m36660a("TCTT", "initMovAd没有广告");
        this.f34506f.setVisibility(8);
        this.f34461bL = true;
        m37725q();
    }

    /* renamed from: b */
    private void m37766b(ADBean aDBean) {
        if (aDBean != null) {
            this.f34462bM = true;
            m37809K();
            if (this.f34397V < 1) {
                this.f34397V = 2;
            }
            this.f34506f.setVisibility(0);
            C10624ag.m36660a("ADDDD", "clickAd，StopAd");
            touchAd(aDBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void startGameFail() {
        C10624ag.m36660a("ADDDD", "startGameFail,点击广告进入游戏失败");
        if (this.f34462bM) {
            TextView textView = this.f34505e;
            textView.setText(this.f34397V + " S");
            this.f34462bM = false;
            m37813I();
        }
        super.startGameFail();
    }

    /* renamed from: a */
    public void m37785a(int i) {
        this.f34431ai = i;
        this.f34397V = this.f34431ai;
        TextView textView = this.f34505e;
        textView.setText(this.f34397V + " S");
        m37813I();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        ArrayList arrayList;
        super.handleResponse(message);
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 3) {
            this.f34492bq.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            GoodColumnEvent goodColumnEvent = new GoodColumnEvent();
            goodColumnEvent.type = 1;
            EventBus.getDefault().post(goodColumnEvent);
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
                        this.f34449b.m35757s();
                    }
                } else if (i == 20 && !TextUtils.isEmpty(baseModel.msg)) {
                    C10650ay.m36468a(getActivity(), baseModel.msg, 1);
                }
            } else if (baseModel.code == 0 && (arrayList = (ArrayList) baseModel.obj) != null) {
                CommonCount commonCount = (CommonCount) arrayList.get(0);
            }
        } else if (baseModel.code == 0) {
            this.f34385H.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            ArrayList arrayList3 = (ArrayList) baseModel.obj;
            C9989d.m38529a().m38523a(((DownloadMove) arrayList3.get(0)).getMovName(), this.f34497bv.getId(), ((DownloadMove) arrayList3.get(0)).getDownId(), ((DownloadMove) arrayList3.get(0)).getCover(), ((DownloadMove) arrayList3.get(0)).getMovSize(), ((DownloadMove) arrayList3.get(0)).getMovAddress(), ((DownloadMove) arrayList3.get(0)).getEncryKey(), ((DownloadMove) arrayList3.get(0)).getVipFlag(), this.f34497bv.getMins());
        } else {
            C10650ay.m36468a(getActivity(), baseModel.msg, 1);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 3) {
            this.f34492bq.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
        } else if (i != 4) {
            if (i != 10) {
                if (i != 21) {
                    if (i == 99) {
                        this.f34407aE = true;
                        C8932e.m41311a(C9025c.C9076j.f29974a, C9025c.C9076j.f29974a, C9025c.C9076j.f29976c, this.f34499bx + C10724x.m35987d(this.f34387L) + C10724x.m35993b(System.currentTimeMillis() - this.f34406aD));
                        this.f34447ay.showLoadSuccess();
                        this.f34448az.showLoadFailed();
                    }
                } else if (!TextUtils.isEmpty(baseModel.msg)) {
                    C10650ay.m36468a(getActivity(), baseModel.msg, 1);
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
        C10624ag.m36660a("TCTT", "handleTokenTimeOut，触发超时");
        this.f34449b.m35753u();
        this.f34447ay.showLoadFailed();
        return false;
    }

    /* renamed from: f */
    public StandardGSYVideoPlayer mo35941p() {
        return this.f34449b;
    }

    @Override // com.one.cucumber.video.VideoFragment
    /* renamed from: g */
    public C11633a mo35944g() {
        return new C11633a().setCacheWithPlay(true).setIsTouchWiget(true).setRotateViewAuto(false).setRotateWithSystem(false).setLockLand(false).setShowFullAnimation(false).setFullHideStatusBar(true).setNeedLockFull(true).setVideoAllCallBack(this).setStartAfterPrepared(false).setPlayTag("videoplayer1").setPlayPosition(1);
    }

    @Override // com.one.cucumber.video.VideoFragment
    /* renamed from: i */
    public boolean mo35942i() {
        return this.f34511q;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_wonderful_detail_play;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34455bF = (TextView) findViewById(C8607R.C8610id.tv_topics_name);
        this.f34378A = (RecyclerView) findViewById(C8607R.C8610id.labels_recycler);
        this.f34452bC = (ImageView) findViewById(C8607R.C8610id.img_close_marquee);
        this.f34454bE = (TextView) findViewById(C8607R.C8610id.tv_number_title);
        this.f34450bA = (MarqueeView) findViewById(C8607R.C8610id.marqueeView);
        this.f34451bB = (RelativeLayout) findViewById(C8607R.C8610id.rl_bottom_marquee);
        this.f34501bz = (UserBadgeView) findViewById(C8607R.C8610id.view_badge);
        this.f34496bu = (TextView) findViewById(C8607R.C8610id.tv_favor_num);
        this.f34495bt = (AttentionStateButton) findViewById(C8607R.C8610id.focus_button);
        this.f34494bs = (TextView) findViewById(C8607R.C8610id.tv_original_number);
        this.f34493br = (RelativeLayout) findViewById(C8607R.C8610id.rl_serial_number);
        this.f34492bq = (ImageView) findViewById(C8607R.C8610id.img_favorite);
        this.f34491bp = (RelativeLayout) findViewById(C8607R.C8610id.rl_download);
        this.f34490bo = (RelativeLayout) findViewById(C8607R.C8610id.rl_favorite);
        this.f34475bZ = (TextView) findViewById(C8607R.C8610id.tv_comment_count);
        this.f34503ca = (TextView) findViewById(C8607R.C8610id.tv_shinfan_count);
        this.f34508h = (TextView) findViewById(C8607R.C8610id.tv_jump_ad);
        this.f34481bf = (HeadVideoPlayer) findViewById(C8607R.C8610id.head_video_player);
        this.f34424aV = (CircleImageView) findViewById(C8607R.C8610id.img_upload_avatar);
        this.f34426aX = (TextView) findViewById(C8607R.C8610id.tv_original_mov);
        this.f34425aW = (TextView) findViewById(C8607R.C8610id.tv_upload_name);
        this.f34402a = (LinearLayout) findViewById(C8607R.C8610id.easy_common);
        this.f34382E = (TextView) findViewById(C8607R.C8610id.tv_video_title);
        this.f34383F = (TextView) findViewById(C8607R.C8610id.tv_video_play_times);
        this.f34384G = (TextView) findViewById(C8607R.C8610id.tv_video_upload_time);
        this.f34449b = (VideoPlayer) findViewById(C8607R.C8610id.video_player);
        this.f34385H = (ImageView) findViewById(C8607R.C8610id.img_download);
        this.f34386I = (TextView) findViewById(C8607R.C8610id.tv_download_num);
        this.f34502c = (LinearLayout) findViewById(C8607R.C8610id.full_detail);
        this.f34504d = (ImageView) findViewById(C8607R.C8610id.ad_image);
        this.f34505e = (TextView) findViewById(C8607R.C8610id.ad_count_down);
        this.f34506f = (RelativeLayout) findViewById(C8607R.C8610id.video_ad);
        this.f34507g = (TextView) findViewById(C8607R.C8610id.know_detail);
        this.f34509i = (ImageView) findViewById(C8607R.C8610id.img_ad_back);
        this.f34512r = findViewById(C8607R.C8610id.view_bottom_line);
        this.f34513s = findViewById(C8607R.C8610id.view_top);
        this.f34514t = findViewById(C8607R.C8610id.view_comment);
        this.f34516v = (LinearLayout) findViewById(C8607R.C8610id.ll_bottom);
        this.f34408aF = (LinearLayout) findViewById(C8607R.C8610id.layout_comment_switch);
        this.f34411aI = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_layout);
        this.f34412aJ = (TextView) findViewById(C8607R.C8610id.tv_comment_input_hint);
        this.f34379B = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
        this.f34380C = (ViewPager) findViewById(C8607R.C8610id.view_pager);
        this.f34382E.setVisibility(0);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        addClickListener(C8607R.C8610id.tv_original_mov, C8607R.C8610id.img_upload_avatar, C8607R.C8610id.tv_comment_input_hint, C8607R.C8610id.ad_image, C8607R.C8610id.know_detail, C8607R.C8610id.img_ad_back, C8607R.C8610id.tv_jump_ad, C8607R.C8610id.rl_favorite, C8607R.C8610id.rl_download, C8607R.C8610id.focus_button, C8607R.C8610id.img_close_marquee, C8607R.C8610id.tv_topics_name);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        UserInfoBean userInfoBean;
        int id = view.getId();
        if (id == C8607R.C8610id.img_close_marquee) {
            this.f34450bA.m35266b();
            this.f34451bB.setVisibility(8);
        } else if (id == C8607R.C8610id.rl_favorite) {
            if (this.f34497bv != null) {
                C8967c.m41225a(C8987b.C9017f.C9018a.f29722h);
                int i = this.f34498bw;
                if (i == 5) {
                    C8932e.m41311a("发现", C9025c.C9066f.C9071e.f29943a, C9025c.C9066f.C9071e.f29946d);
                } else if (i == 4) {
                    C8932e.m41311a("发现", C9025c.C9066f.C9071e.f29943a, C9025c.C9066f.C9071e.f29947e);
                }
                m37790W();
            }
        } else if (id == C8607R.C8610id.rl_download) {
            if (this.f34498bw == 4) {
                C8932e.m41311a("发现", C9025c.C9066f.C9071e.f29943a, "保存GIF到相册");
                m37784a(this.f34497bv.getId(), this.f34497bv.getTitle(), this.f34497bv.getSize());
            }
        } else if (id == C8607R.C8610id.tv_original_mov) {
            if (this.f34489bn > 0) {
                VideoPlayActivity.m37182a(getActivity(), this.f34489bn);
            }
        } else if (id == C8607R.C8610id.img_upload_avatar) {
            C8967c.m41225a(C8987b.C9017f.C9018a.f29717c);
            if (!TextUtils.isEmpty(this.f34488bm)) {
                UserSpaceActivity.m38661a(getActivity(), this.f34488bm, "");
            }
        } else if (id == C8607R.C8610id.tv_comment_input_hint) {
            C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29832e, this.f34499bx + C10724x.m35987d(this.f34387L));
            if (C10537c.m36867b(getContext())) {
                this.f34409aG.m40017a(true);
                this.f34409aG.m40026a(this.f34474bY);
                if (getFragmentManager() != null) {
                    C10624ag.m36660a("WONDERFUL1", "输入框");
                    this.f34409aG.show(getFragmentManager(), this.f34410aH);
                    this.f34409aG.m40015b(this.f34474bY);
                }
            }
        } else if (id == C8607R.C8610id.ad_image) {
            C10624ag.m36660a("WONDERFUL1", "ad_image");
            m37766b(this.f34485bj);
        } else if (id == C8607R.C8610id.know_detail) {
            m37766b(this.f34485bj);
        } else if (id == C8607R.C8610id.img_ad_back) {
            C10624ag.m36660a("WONDERFUL1", "img_ad_back");
            mo36858a();
        } else if (id == C8607R.C8610id.tv_jump_ad) {
            C8932e.m41311a(C9025c.C9026a.f29735a, C9025c.C9026a.f29736b, C9025c.C9026a.f29743i);
            if (this.f34465bP > 0) {
                return;
            }
            if (!m37782a(this.f34482bg)) {
                C10624ag.m36660a("TAAAAP", "stopLoopTime,触发广告结束111111111");
                m37809K();
                m37811J();
                return;
            }
            C10624ag.m36660a("TAAAAP", "stopLoopTime,触发广告倒计时结束还没有请求成功mov/browse");
            if ((this.f34498bw == 5 && !this.f34434al) || ((userInfoBean = this.f34391P) != null && userInfoBean.getIsExpired() == 1)) {
                m37809K();
                m37732m();
            }
        } else if (id == C8607R.C8610id.focus_button) {
            C8967c.m41225a(C8987b.C9017f.C9018a.f29718d);
            if (C10537c.m36867b(getContext()) && this.f34456bG != null) {
                this.f34391P = C10633an.m36595a().m36558l();
                if (this.f34497bv != null) {
                    UserInfoBean userInfoBean2 = this.f34391P;
                    if (userInfoBean2 != null && userInfoBean2.getMyInviteCode().equals(this.f34497bv.getMyInviteCode())) {
                        C10650ay.m36469a(getActivity(), C8607R.string.no_attention_myself, 1);
                    } else if (this.f34497bv.isHasAtten()) {
                        C11042g.m34867a(getActivity(), new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.16
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                                CommunityBegNumberDetailFragment.this.f34456bG.setType(0);
                                CommunityBegNumberDetailFragment.this.f34427aY = 0;
                                CommunityBegNumberDetailFragment.this.f34497bv.setHasAtten(false);
                                CommunityBegNumberDetailFragment.this.m37759b(false);
                                EventBus.getDefault().post(new RefreshUploadVideosEvent(CommunityBegNumberDetailFragment.this.f34456bG, -1));
                                EventBus.getDefault().post(new RefreshAttentionEvent(CommunityBegNumberDetailFragment.this.f34456bG.getMyInviteCode(), 0));
                            }
                        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.17
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                            }
                        }, null, getResources().getString(C8607R.string.cancel_attention), "", getActivity().getResources().getString(C8607R.string.pay_txt_confirm), getActivity().getResources().getString(C8607R.string.cancel), false);
                    } else {
                        this.f34456bG.setType(2);
                        this.f34427aY = 2;
                        this.f34497bv.setHasAtten(true);
                        m37759b(true);
                        EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                        EventBus.getDefault().post(new RefreshUploadVideosEvent(this.f34456bG, -1));
                        EventBus.getDefault().post(new RefreshAttentionEvent(this.f34456bG.getMyInviteCode(), 1));
                    }
                }
            }
        } else if (view == this.f34455bF) {
            C8967c.m41225a(C8987b.C9017f.C9018a.f29716b);
            if (this.f34497bv != null) {
                TopicDetailsActivity.m37940a(getActivity(), this.f34497bv.getTopicId());
            }
        }
    }

    /* renamed from: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment$b */
    /* loaded from: classes4.dex */
    class DialogInterface$OnClickListenerC10243b implements DialogInterface.OnClickListener {
        DialogInterface$OnClickListenerC10243b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            PromoteActivity.m38495a(CommunityBegNumberDetailFragment.this.mContext);
        }
    }

    /* renamed from: j */
    public VideoPlayer m37738j() {
        return (VideoPlayer) this.f34449b.getCurrentPlayer();
    }

    /* renamed from: k */
    public OrientationUtils m37736k() {
        return this.f36541ad;
    }

    @Override // com.one.cucumber.video.VideoFragment, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
        super.mo33101d(str, objArr);
        C10624ag.m36660a("TPLTTT", "1onPrepared" + this.f34449b.getCurrentVideoHeight() + ",videoPlayer.getCurrentVideoWidth()=" + this.f34449b.getCurrentVideoWidth());
        if (!this.f34476ba) {
            C10624ag.m36660a("TPLTTT", "2onPrepared" + this.f34449b.getCurrentVideoHeight() + ",videoPlayer.getCurrentVideoWidth()=" + this.f34449b.getCurrentVideoWidth());
            C10633an.m36595a().m36584a(C8911g.f29060au, 1);
            C10633an a = C10633an.m36595a();
            a.m36582a(C8911g.f29059at, this.f34499bx + "");
            C10537c.m36880a(this.mContext, this.f34499bx, this.f34387L, true, 0, 0);
        }
        C10624ag.m36660a("TPLTTT", "videoPlayer.getCurrentVideoHeight()=" + this.f34449b.getCurrentVideoHeight() + ",videoPlayer.getCurrentVideoWidth()=" + this.f34449b.getCurrentVideoWidth());
        if (this.f34464bO) {
            C10624ag.m36660a("TCTT", "触发的mIsAddress============" + this.f34464bO);
            C10624ag.m36660a("TPLTTT", "触发的mIsAddress============" + this.f34464bO);
            this.f34464bO = false;
            m37752d();
            m37792U();
        }
        if (this.f34459bJ) {
            C10624ag.m36660a("TCTT", "触发了播完片头广告还没缓冲成功，startPlayer的videoPlayer.getCurrentPlayer()=" + this.f34449b.getCurrentPlayer().getCurrentState());
            m37787Z();
            this.f34449b.m35745y();
            this.f34459bJ = false;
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
        if (!this.f34476ba) {
            C10633an.m36595a().m36584a(C8911g.f29060au, -1);
        }
        C10624ag.m36660a("jinmu", "VideoFragment,onPlayError1");
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35494a(int i, int i2) {
        C10624ag.m36660a("jinmu", "VideoFragment,onPlayErrorLog");
        this.f36543af.removeCallbacks(this.f36544ag);
        C10537c.m36880a(this.mContext, this.f34499bx, this.f34387L, false, i, i2);
        C10624ag.m36660a("jinmu", "VideoFragment,onPlayErrorLog1");
    }

    /* renamed from: l */
    public void m37734l() {
        C10624ag.m36660a("jinmu", "VideoFragment,uploadDuration");
        int currentTimeMillis = (int) ((System.currentTimeMillis() - m37738j().f36619ad) / 1000);
        int i = m37738j().f36616aa;
        int i2 = (int) (m37738j().f36620ae / 1000);
        int i3 = (int) (m37738j().f36621af / 1000);
        C10624ag.m36660a("jinmu", "VideoFragment,uploadDuration1");
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29110F);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userBrowId", this.f34510j);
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
        if (m37738j().f36619ad > 0) {
            C10624ag.m36660a("jinmu", "VideoFragment,uploadDuration4");
        }
        C10624ag.m36660a("jinmu", "VideoFragment,uploadDuration5");
    }

    /* renamed from: G */
    private void m37817G() {
        if (this.f34409aG == null) {
            this.f34409aG = VideoCommentInputDialogFragment.m40025a(this.f34499bx, "", true, 0, 0);
            this.f34409aG.m40026a(2);
            this.f34409aG.setTargetFragment(this, 21);
        }
        m37815H();
    }

    /* renamed from: H */
    private void m37815H() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getUserCls() == 1) {
            this.f34417aO = false;
        } else {
            this.f34417aO = true;
        }
    }

    public void onEventMainThread(ShareEvent shareEvent) {
        C10537c.m36884a(this.mContext);
    }

    /* renamed from: I */
    private void m37813I() {
        this.f34435am.m17132a();
        this.f34435am.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.18
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                TextView textView = CommunityBegNumberDetailFragment.this.f34505e;
                textView.setText(CommunityBegNumberDetailFragment.this.f34397V + " S");
                C10624ag.m36660a("ADDDD", "mIsAdTime=" + CommunityBegNumberDetailFragment.this.f34397V);
                if (CommunityBegNumberDetailFragment.this.f34397V <= 0) {
                    C10624ag.m36660a("TAAAAP", "stopLoopTime");
                    CommunityBegNumberDetailFragment communityBegNumberDetailFragment = CommunityBegNumberDetailFragment.this;
                    if (!communityBegNumberDetailFragment.m37782a(communityBegNumberDetailFragment.f34482bg)) {
                        C10624ag.m36660a("TAAAAP", "stopLoopTime,触发广告结束111111111");
                        CommunityBegNumberDetailFragment.this.m37809K();
                        CommunityBegNumberDetailFragment.this.m37811J();
                    } else {
                        C10624ag.m36660a("TAAAAP", "stopLoopTime,触发广告倒计时结束还没有请求成功mov/browse");
                        if ((CommunityBegNumberDetailFragment.this.f34498bw == 5 && !CommunityBegNumberDetailFragment.this.f34434al) || (CommunityBegNumberDetailFragment.this.f34391P != null && CommunityBegNumberDetailFragment.this.f34391P.getIsExpired() == 1)) {
                            CommunityBegNumberDetailFragment.this.m37809K();
                            CommunityBegNumberDetailFragment.this.m37732m();
                        }
                    }
                }
                if (CommunityBegNumberDetailFragment.this.f34397V > 0) {
                    CommunityBegNumberDetailFragment.m37824B(CommunityBegNumberDetailFragment.this);
                }
                if (CommunityBegNumberDetailFragment.this.f34465bP <= 0) {
                    CommunityBegNumberDetailFragment.this.f34508h.setText(CommunityBegNumberDetailFragment.this.getResources().getString(C8607R.string.skip_ad));
                } else {
                    TextView textView2 = CommunityBegNumberDetailFragment.this.f34508h;
                    textView2.setText(CommunityBegNumberDetailFragment.this.getResources().getString(C8607R.string.skip_ad) + "（" + CommunityBegNumberDetailFragment.this.f34465bP + "）");
                }
                if (CommunityBegNumberDetailFragment.this.f34465bP > 0) {
                    CommunityBegNumberDetailFragment.m37822D(CommunityBegNumberDetailFragment.this);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m37811J() {
        if (m37782a(this.f34482bg)) {
            this.f34481bf.setVisibility(8);
            C10624ag.m36660a("TCTT", "没有直接获取到播放地址，走原来的流程");
            m37732m();
            return;
        }
        this.f34449b.m35761q();
        if (C10606a.m36724b(6) != null) {
            m37795R();
        }
        if (!this.f34483bh || this.f34477bb || C10633an.m36595a().m36568e(C8911g.f29018aA)) {
            C10624ag.m36660a("TCTT", "EndAd,TestAd33333,mIsHavePlayHeader=" + this.f34483bh);
            this.f34506f.setVisibility(8);
            this.f34481bf.setVisibility(8);
            this.f34449b.setVisibility(0);
            m37719t();
            this.f34463bN = false;
            this.f34511q = true;
            return;
        }
        C10624ag.m36660a("TCTT", "EndAd,TestAd22222,mIsHavePlayHeader=" + this.f34483bh);
        this.f34463bN = false;
        this.f34511q = true;
        this.f34506f.setVisibility(8);
        this.f34449b.setVisibility(0);
        this.f34481bf.setVisibility(0);
        this.f34481bf.getCurrentPlayer().setStartAfterPrepared(true);
        this.f34481bf.m35745y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m37809K() {
        C17788a aVar = this.f34435am;
        if (aVar != null) {
            aVar.m17132a();
            this.f34397V = -5;
        }
    }

    /* renamed from: m */
    public void m37732m() {
        UserInfoBean userInfoBean;
        if (!this.f34446ax || ((this.f34498bw == 5 && !this.f34434al) || ((userInfoBean = this.f34391P) != null && userInfoBean.getIsExpired() == 1))) {
            C10624ag.m36660a("TCTT", "skipAD11111");
            C10624ag.m36660a(CommunityBegNumberDetailFragment.class.getName(), "skipAD2");
            this.f34463bN = false;
            this.f34511q = true;
            this.f34506f.setVisibility(8);
            this.f34449b.setVisibility(0);
            m37807L();
        }
    }

    /* renamed from: L */
    private void m37807L() {
        C10624ag.m36660a("TCTT", "allowPlayer");
        m37787Z();
        this.f34449b.m35763p();
        this.f34449b.getCurrentPlayer().setStartAfterPrepared(true);
        this.f36542ae = true;
        if (this.f36541ad != null && this.f34449b.getCurrentVideoHeight() <= this.f34449b.getCurrentVideoWidth() && this.f34506f.getVisibility() == 8 && !this.f34476ba) {
            C10624ag.m36660a("TCTT", "ad_video_player.VISIBLE2");
            this.f36541ad.setEnable(true);
            this.f34449b.setAutoFullWithSize(false);
            this.f34511q = true;
        }
        m37738j().f36619ad = System.currentTimeMillis();
        m37738j().f36620ae = System.currentTimeMillis();
        m37738j().f36621af = System.currentTimeMillis();
        this.f34442at = 0;
        this.f34449b.m35761q();
        if (C10606a.m36724b(8) != null) {
            m37795R();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        m37805M();
    }

    /* renamed from: M */
    private void m37805M() {
        this.f34438ap = false;
        if (!this.f34417aO) {
            m37815H();
        }
        VideoPlayer videoPlayer = this.f34449b;
        if (videoPlayer != null) {
            videoPlayer.setBackPlayerState(false);
        }
        if (this.f34462bM || (this.f34506f.getVisibility() == 0 && this.f34397V >= 1 && this.f34430ah)) {
            C10624ag.m36660a("ADDDD", "onResume，StartAd");
            TextView textView = this.f34505e;
            textView.setText(this.f34397V + " S");
            this.f34462bM = false;
            m37813I();
        }
        this.f34391P = C10633an.m36595a().m36558l();
        UserInfoBean userInfoBean = this.f34391P;
        if (userInfoBean != null) {
            this.f34392Q = userInfoBean.getIsExpired();
            this.f34449b.m35757s();
        }
        this.f34398W = C10633an.m36595a().m36577b(C10633an.f36129a);
        if (this.f34401Z) {
            this.f34449b.getCurrentPlayer().getStartButton().callOnClick();
            this.f34401Z = false;
        }
        if (this.f34434al) {
            C10624ag.m36660a("jinmu", "播放器没有缓存好就触发退到后台onResume");
            this.f34434al = false;
            this.f34449b.m35763p();
            this.f34449b.getCurrentPlayer().setStartAfterPrepared(true);
        }
        if (this.f34439aq && !this.f34449b.getBackPlayerState()) {
            C10624ag.m36660a("jinmu", "未完成缓冲就触发的onResume");
            this.f34439aq = false;
            this.f34449b.setBackPlayerState(false);
            this.f34449b.getCurrentPlayer().getStartButton().callOnClick();
        }
        if (this.f34466bQ) {
            this.f34481bf.getCurrentPlayer().getStartButton().callOnClick();
        }
        if (this.f34468bS) {
            C10624ag.m36660a("jinmu", "播放器没有缓存好就触发退到后台onResume");
            this.f34468bS = false;
            this.f34481bf.m35763p();
            this.f34481bf.getCurrentPlayer().setStartAfterPrepared(true);
        }
        if (this.f34467bR && !this.f34481bf.getBackPlayerState()) {
            C10624ag.m36660a("jinmu", "未完成缓冲就触发的onResume");
            this.f34467bR = false;
            this.f34481bf.setBackPlayerState(false);
            this.f34481bf.getCurrentPlayer().getStartButton().callOnClick();
        }
        VideoCommentInputDialogFragment videoCommentInputDialogFragment = this.f34409aG;
        if (videoCommentInputDialogFragment != null && videoCommentInputDialogFragment.f31583c != null) {
            VideoCommentInputDialogFragment videoCommentInputDialogFragment2 = this.f34409aG;
            videoCommentInputDialogFragment2.m40014b(videoCommentInputDialogFragment2.f31583c);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        m37803N();
    }

    /* renamed from: N */
    private void m37803N() {
        C10624ag.m36660a("ADDDD", "VideoFragment,onPause");
        if (this.f34449b != null) {
            if (this.f34462bM || (this.f34506f.getVisibility() == 0 && this.f34397V >= 0)) {
                C10624ag.m36660a("ADDDD", "onStop，StopAd");
                this.f34469bT = this.f34397V;
                m37809K();
                if (this.f34397V < 1) {
                    this.f34397V = this.f34469bT;
                }
                this.f34430ah = true;
            }
            if (this.f34449b.getCurrentPlayer().isPlaying()) {
                this.f34449b.getCurrentPlayer().getStartButton().callOnClick();
                C10624ag.m36660a("ADDDD", "onPause1111");
                this.f34401Z = true;
            } else if (this.f34449b.getCurrentPlayer().getCurrentState() == 3 && this.f34506f.getVisibility() == 8) {
                this.f34439aq = true;
                this.f34449b.setBackPlayerState(true);
                C10624ag.m36660a("ADDDD", "onPause(),未完成缓冲就触发的onPause");
            } else if (this.f34449b.getCurrentState() == 1 && this.f34506f.getVisibility() == 8) {
                C10624ag.m36660a("ADDDD", "onPause(),播放器没有缓存好就触发退到后台onPause");
                this.f34434al = true;
                this.f34449b.getCurrentPlayer().setStartAfterPrepared(false);
            }
            if (this.f34481bf.getCurrentPlayer().isPlaying()) {
                this.f34481bf.getCurrentPlayer().getStartButton().callOnClick();
                C10624ag.m36660a("ADDDD", "onPause,ad111");
                this.f34466bQ = true;
            } else if (this.f34481bf.getCurrentPlayer().getCurrentState() == 3 && this.f34506f.getVisibility() == 8) {
                this.f34467bR = true;
                this.f34481bf.setBackPlayerState(true);
                C10624ag.m36660a("ADDDD", "onPause()Ad,未完成缓冲就触发的onPause");
            } else if (this.f34481bf.getCurrentState() == 1 && this.f34506f.getVisibility() == 8) {
                C10624ag.m36660a("ADDDD", "onPause()Ad,播放器没有缓存好就触发退到后台onPause");
                this.f34468bS = true;
                this.f34481bf.getCurrentPlayer().setStartAfterPrepared(false);
            }
            this.f34438ap = true;
            C10624ag.m36660a("ADDDD", "VideoFragment,onPause1");
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, android.support.p019v4.app.Fragment
    public void onStop() {
        super.onStop();
        C10624ag.m36660a("ADDDD", "VideoFragment,onStop");
        if (this.f34449b != null) {
            if (!(this.f34497bv == null || this.f34400Y == null)) {
                C10633an.m36595a().m36584a(C10633an.f36129a, this.f34497bv.getId());
            }
            C10624ag.m36660a("ADDDD", "VideoFragment,onStop1");
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C3408l lVar = this.f34479bd;
        if (lVar != null) {
            lVar.m60544k();
            this.f34479bd = null;
        }
        m37748e();
        if (!this.f34407aE) {
            C10624ag.m36660a("TCT", "GET_ADRESS_LEAVE=" + C10724x.m35993b(System.currentTimeMillis() - this.f34406aD));
            C8932e.m41311a(C9025c.C9076j.f29974a, C9025c.C9076j.f29974a, C9025c.C9076j.f29977d, this.f34499bx + C10724x.m35987d(this.f34387L) + C10724x.m35993b(System.currentTimeMillis() - this.f34406aD));
        }
        this.f34449b.getCurrentPlayer().onVideoPause();
        m37809K();
        this.f34397V = 10;
        this.f34401Z = false;
        EventBus.getDefault().unregister(this);
        m37794S();
        if (this.f34481bf != null) {
            C10624ag.m36660a("TCTT", "ad_player=onDestroy");
            this.f34481bf.setVideoAllCallBack(null);
            this.f34481bf.getCurrentPlayer().onVideoPause();
            this.f34481bf.getGSYVideoManager().releaseMediaPlayer();
        }
        AbstractC10532a.m36900a();
    }

    /* renamed from: O */
    private void m37801O() {
        C10537c.m36882a(this.mContext, this.f34497bv.getId(), this.f34497bv.getMovName(), this.f34497bv.getAddress().getShareUrl(), 2);
        C10537c.m36884a(this.mContext);
    }

    /* renamed from: P */
    private void m37799P() {
        if (!this.f34389N) {
            C10537c.m36887a(this.f34497bv.getId(), this.f34497bv.getCover().get(0).toString(), this, 4);
        }
    }

    /* renamed from: Q */
    private void m37797Q() {
        if (!C10537c.m36867b(this.mContext)) {
            this.f34388M = false;
        } else if (!this.f34388M) {
            C10537c.m36889a(this.f34499bx, this);
            this.f34388M = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m37795R() {
        this.f34441as.m17132a();
        this.f34442at = 0;
        this.f34443au = 0;
        this.f34440ar = false;
        this.f34441as.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17730a.m17310a()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.19
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                if (CommunityBegNumberDetailFragment.this.f34449b.getCurrentPlayer().isLoading()) {
                    CommunityBegNumberDetailFragment.m37820E(CommunityBegNumberDetailFragment.this);
                    if (CommunityBegNumberDetailFragment.this.f34443au > 15) {
                        CommunityBegNumberDetailFragment.this.f34443au = 0;
                        C8932e.m41311a(C9025c.C9051ao.f29856a, C9025c.C9051ao.f29856a, C9025c.C9051ao.f29857b, CommunityBegNumberDetailFragment.this.f34499bx + C10724x.m35987d(CommunityBegNumberDetailFragment.this.f34387L));
                    }
                } else {
                    CommunityBegNumberDetailFragment.this.f34443au = 0;
                }
                if (CommunityBegNumberDetailFragment.this.f34449b.getCurrentPlayer().isPlaying()) {
                    CommunityBegNumberDetailFragment.m37814H(CommunityBegNumberDetailFragment.this);
                }
                if (!CommunityBegNumberDetailFragment.this.f34440ar && CommunityBegNumberDetailFragment.this.f34442at >= 120 && C10606a.m36724b(8) != null && CommunityBegNumberDetailFragment.this.f34391P != null && CommunityBegNumberDetailFragment.this.f34391P.getIsExpired() != 1) {
                    C10633an.m36595a().m36584a(C8911g.f29056aq, C10633an.m36595a().m36576b(C8911g.f29056aq, 0) + 1);
                    CommunityBegNumberDetailFragment.this.f34449b.setShowAd(true);
                    CommunityBegNumberDetailFragment.this.f34440ar = true;
                    CommunityBegNumberDetailFragment.this.m37794S();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m37794S() {
        C17788a aVar = this.f34441as;
        if (aVar != null) {
            aVar.m17132a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m37793T() {
        if (this.f34432aj == null) {
            this.f34432aj = C21620x.getDb(C8614a.f27783c);
        }
        PayMovieLengthInfo payMovieLengthInfo = new PayMovieLengthInfo();
        UserInfoBean userInfoBean = this.f34391P;
        if (userInfoBean != null) {
            payMovieLengthInfo.setUserId(userInfoBean.getUserId());
        }
        int i = this.f34499bx;
        if (i > 0) {
            payMovieLengthInfo.setMovieId(i);
        }
        payMovieLengthInfo.setLocal(false);
        VideoPlayer videoPlayer = this.f34449b;
        if (!(videoPlayer == null || videoPlayer.getCurrentPlayer().getCurrentProgressBar() == null)) {
            int progress = this.f34449b.getCurrentPlayer().getCurrentProgressBar().getProgress();
            if (this.f34449b.getCurrentPlayer().getCurrentProgressBar().getProgress() != 100) {
                payMovieLengthInfo.setPercent("观看至" + progress + "%");
            } else {
                payMovieLengthInfo.setPercent("已看完");
            }
        }
        C10712p.m36122a(payMovieLengthInfo);
    }

    /* renamed from: n */
    public int m37730n() {
        return this.f34499bx;
    }

    @Override // com.one.cucumber.p292ui.video.AbstractC10552d
    /* renamed from: a */
    public boolean mo36858a() {
        if (this.f34449b.getCurrentPlayer().isAutoFullWithSize() && this.f34449b.getCurrentPlayer().isIfCurrentIsFullscreen()) {
            C10624ag.m36660a("WONDERFUL1", "竖直全屏屏幕11");
            this.f34449b.getCurrentPlayer().getFullscreenButton().callOnClick();
            return true;
        } else if (getActivity() != null) {
            C10624ag.m36660a("WONDERFUL1", "woderfulType=2");
            getActivity().finish();
            return true;
        } else {
            C10624ag.m36660a("WONDERFUL1", "onBackPressed");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m37792U() {
        if (this.f36541ad != null) {
            this.f36541ad.setEnable(false);
        }
        this.f34402a.scrollTo(0, 0);
        this.f34477bb = false;
        this.f34403aA = false;
        this.f34476ba = true;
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

    public void onEventMainThread(CloseWonderfulDetailEvent closeWonderfulDetailEvent) {
        C10624ag.m36660a("TCTT", "触发close精彩专区详情页");
        getActivity().finish();
    }

    /* renamed from: V */
    private void m37791V() {
        this.f34471bV[0] = getResources().getString(C8607R.string.number_information);
        this.f34470bU = new ArrayList<>();
        if (this.f34472bW == null) {
            this.f34472bW = WonderfulShinfanCommentFragment.m36931a(this.f34499bx, 2, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.20
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    int intValue = ((Integer) obj).intValue();
                    C10624ag.m36660a("WONDERFUL1", "刷新评论Shinfan=" + intValue);
                    TextView textView = CommunityBegNumberDetailFragment.this.f34503ca;
                    textView.setText(C10724x.m35986e(intValue) + "");
                }
            });
            this.f34470bU.add(this.f34472bW);
        }
        this.f34380C.setAdapter(new C10242a(getActivity().getSupportFragmentManager()));
        this.f34379B.setViewPager(this.f34380C);
        final TextView a = this.f34379B.m52445a(0);
        a.setTypeface(Typeface.defaultFromStyle(1));
        this.f34380C.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.21
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                a.setTypeface(Typeface.defaultFromStyle(0));
                CommunityBegNumberDetailFragment.this.f34474bY = 2;
                C8932e.m41311a("发现", C9025c.C9066f.C9071e.f29943a, C9025c.C9066f.C9071e.f29953k);
            }
        });
        this.f34380C.setOffscreenPageLimit(this.f34470bU.size());
        this.f34380C.setCurrentItem(0);
        this.f34379B.setIndicatorCornerRadius(4.0f);
    }

    /* renamed from: a */
    public int m37786a(float f) {
        return (int) ((f * getActivity().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment$a */
    /* loaded from: classes4.dex */
    public class C10242a extends FragmentPagerAdapter {
        public C10242a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return CommunityBegNumberDetailFragment.this.f34470bU.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return CommunityBegNumberDetailFragment.this.f34471bV[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) CommunityBegNumberDetailFragment.this.f34470bU.get(i);
        }
    }

    /* renamed from: a */
    public void m37769a(ArrayList<WonderfulGifDetailBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f34407aE = true;
            C8932e.m41311a(C9025c.C9076j.f29974a, C9025c.C9076j.f29974a, C9025c.C9076j.f29975b, this.f34499bx + C10724x.m35987d(this.f34387L) + C10724x.m35993b(System.currentTimeMillis() - this.f34406aD));
            if (this.f34402a.getVisibility() == 8) {
                this.f34402a.setVisibility(0);
            }
            this.f34502c.setVisibility(0);
            this.f34484bi = arrayList.get(0);
            this.f34382E.setText(this.f34484bi.getName());
            this.f34383F.setText(C10680c.m36345a(C8607R.string.play_times, this.f34484bi.getBrowCntStr()));
            TextView textView = this.f34384G;
            textView.setText(getResources().getString(C8607R.string.up_time_count) + this.f34484bi.getGmtCreate());
            if (this.f34484bi.isHasFavor()) {
                this.f34492bq.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                this.f34388M = true;
            } else {
                this.f34388M = false;
                this.f34492bq.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
            }
            if (this.f34484bi.getOriginalMovid() != -1) {
                this.f34426aX.setVisibility(0);
            } else {
                this.f34426aX.setVisibility(8);
            }
            this.f34426aX.setText(getResources().getString(C8607R.string.txt_watch_ori));
            this.f34489bn = this.f34484bi.getOriginalMovid();
            C8930b.m41342a(this.f34424aV, this.f34487bl);
            this.f34425aW.setText(this.f34486bk);
            if (C10716t.m36078b(this.f34484bi.getName())) {
                this.f34385H.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                this.f34389N = true;
                return;
            }
            this.f34389N = false;
            this.f34385H.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
        }
    }

    /* renamed from: a */
    private void m37784a(int i, final String str, final long j) {
        HashMap hashMap = new HashMap();
        hashMap.put(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i));
        C9314l.m40421a(this.mContext, C8915i.f29246cI, new TypeToken<HttpResult<ArrayList<GIfBean>>>() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.24
        }.getType(), true, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<GIfBean>>() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.22
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<GIfBean>> httpResult) {
                CommunityBegNumberDetailFragment.this.m37768a(httpResult.data, str, j, false);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                if (CommunityBegNumberDetailFragment.this.f34497bv == null) {
                    return;
                }
                if (CommunityBegNumberDetailFragment.this.f34497bv.getType() == 2 || CommunityBegNumberDetailFragment.this.f34497bv.getType() == 6) {
                    int i2 = responseThrowable.code;
                }
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<GIfBean>> httpResult) {
                CommunityBegNumberDetailFragment.this.m37768a(httpResult.data, str, j, true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m37768a(ArrayList<GIfBean> arrayList, String str, long j, boolean z) {
        if (arrayList != null && arrayList.size() != 0) {
            m37770a(arrayList.get(0).getDownAddr(), str, j, z);
        }
    }

    /* renamed from: a */
    private void m37770a(String str, String str2, long j, final boolean z) {
        new C10716t().m36087a(this.mContext, str, str2, j, new AbstractC10715s() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.25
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
                    TextView textView = CommunityBegNumberDetailFragment.this.f34386I;
                    textView.setText(C10724x.m35986e(CommunityBegNumberDetailFragment.this.f34497bv.getDownCnt() + 1) + "");
                    CommunityBegNumberDetailFragment.this.f34389N = true;
                }
                C10650ay.m36467a(CommunityBegNumberDetailFragment.this.getString(C8607R.string.txt_pic_downloaded));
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

    /* renamed from: W */
    private void m37790W() {
        if (!C10537c.m36867b(this.mContext)) {
            this.f34388M = false;
        } else if (!this.f34388M) {
            this.f34492bq.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            if (this.f34497bv != null) {
                TextView textView = this.f34496bu;
                textView.setText(C10724x.m35986e(this.f34497bv.getFavoCnt() + 1) + "");
            }
            m37789X();
            this.f34388M = true;
        }
    }

    /* renamed from: X */
    private void m37789X() {
        C8940b.m41306a(C8915i.f29252cO, String.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(this.f34499bx)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.26
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                GoodColumnEvent goodColumnEvent = new GoodColumnEvent();
                goodColumnEvent.type = 1;
                EventBus.getDefault().post(goodColumnEvent);
                C10650ay.m36464b(CommunityBegNumberDetailFragment.this.getActivity().getResources().getString(C8607R.string.favorite_success), 1);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                CommunityBegNumberDetailFragment.this.f34492bq.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
                C10650ay.m36464b(CommunityBegNumberDetailFragment.this.getActivity().getResources().getString(C8607R.string.favorite_fail), 1);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunityBegNumberDetailFragment.this.hideWaitingDialog();
            }
        });
    }

    public void onEventMainThread(ChangeSnoriInputStateEvent changeSnoriInputStateEvent) {
        C10624ag.m36660a("WONDERFUL1", "触发切换发现页广告");
        SlidingTabLayout slidingTabLayout = this.f34379B;
        if (slidingTabLayout != null && this.f34412aJ != null) {
            slidingTabLayout.setCurrentTab(0);
        }
    }

    /* renamed from: Y */
    private void m37788Y() {
        SlidingTabLayout slidingTabLayout = this.f34379B;
        if (slidingTabLayout != null && this.f34412aJ != null) {
            slidingTabLayout.setCurrentTab(0);
            this.f34412aJ.setText(getResources().getString(C8607R.string.please_enter_the_snori));
            if (C10537c.m36867b(getContext())) {
                this.f34409aG.m40017a(true);
                this.f34409aG.m40026a(this.f34474bY);
                if (getFragmentManager() != null) {
                    this.f34409aG.show(getFragmentManager(), this.f34410aH);
                }
            }
        }
    }

    /* renamed from: Z */
    private void m37787Z() {
        VideoPlayer videoPlayer = this.f34449b;
        if (videoPlayer != null) {
            videoPlayer.m35911I();
        }
    }

    /* renamed from: b */
    public void m37765b(CommunityBean communityBean) {
        if (!this.f34453bD) {
            this.f34451bB.setVisibility(0);
            this.f34450bA.m35267a();
            this.f34453bD = true;
        }
        this.f34407aE = true;
        this.f34497bv = communityBean;
        if (this.f34482bg == null) {
            this.f34482bg = communityBean.getAddress();
            m37780a(communityBean);
        }
        this.f34498bw = communityBean.getType();
        if (this.f34498bw == 4) {
            this.f34385H.setImageResource(C8607R.C8609drawable.icon_save_normal);
            this.f34491bp.setVisibility(0);
        } else {
            this.f34491bp.setVisibility(8);
        }
        C8932e.m41311a(C9025c.C9076j.f29974a, C9025c.C9076j.f29974a, C9025c.C9076j.f29975b, this.f34499bx + C10724x.m35987d(this.f34387L) + C10724x.m35993b(System.currentTimeMillis() - this.f34406aD));
        if (this.f34402a.getVisibility() == 8) {
            this.f34402a.setVisibility(0);
        }
        this.f34502c.setVisibility(0);
        this.f34382E.setText(communityBean.getTitle());
        TextView textView = this.f34384G;
        textView.setText("发表于" + communityBean.getPublishTime());
        if (communityBean.getType() == 5 || communityBean.getType() == 4) {
            TextView textView2 = this.f34383F;
            textView2.setText(C10724x.m35986e(communityBean.getPlayCnt()) + "播放次数");
            this.f34383F.setVisibility(0);
        }
        if (!TextUtils.isEmpty(communityBean.getMovSnOri()) || this.f34497bv.getOriginalMovid() > 0) {
            this.f34493br.setVisibility(0);
            if (!TextUtils.isEmpty(communityBean.getMovSnOri())) {
                this.f34454bE.setVisibility(0);
                TextView textView3 = this.f34494bs;
                textView3.setText("#" + communityBean.getMovSnOri() + "#");
            }
            if (this.f34497bv.getOriginalMovid() > 0) {
                this.f34426aX.setText(getResources().getString(C8607R.string.txt_watch_ori));
                this.f34426aX.setVisibility(0);
            }
        }
        if (communityBean.isHasFavo()) {
            this.f34492bq.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            this.f34388M = true;
        } else {
            this.f34388M = false;
            this.f34492bq.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
        }
        this.f34501bz.m35126c(communityBean);
        UserInfoBean userInfoBean = this.f34391P;
        if (userInfoBean == null || !userInfoBean.getMyInviteCode().equals(communityBean.getMyInviteCode())) {
            this.f34495bt.setVisibility(0);
        } else {
            this.f34495bt.setVisibility(8);
        }
        m37759b(communityBean.isHasAtten());
        if (!TextUtils.isEmpty(this.f34497bv.getTopicName())) {
            TextView textView4 = this.f34455bF;
            textView4.setText("#" + this.f34497bv.getTopicName());
            this.f34455bF.setVisibility(0);
        } else {
            this.f34455bF.setVisibility(8);
        }
        if (this.f34497bv.getTagName() != null && this.f34497bv.getTagName().size() > 0) {
            CommunityLabelsAdapter communityLabelsAdapter = new CommunityLabelsAdapter(getActivity());
            this.f34378A.setAdapter(communityLabelsAdapter);
            this.f34378A.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
            communityLabelsAdapter.m41900a(this.f34497bv.getTagName());
            communityLabelsAdapter.notifyDataSetChanged();
            this.f34378A.setVisibility(0);
        }
        this.f34456bG = new FansBean();
        this.f34456bG.setMyInviteCode(communityBean.getMyInviteCode());
        this.f34456bG.setIcon(communityBean.getIcon());
        this.f34456bG.setName(communityBean.getAliasName());
        this.f34489bn = communityBean.getOriginalMovid();
        if (this.f34489bn > 0) {
            this.f34426aX.setVisibility(0);
        } else {
            this.f34426aX.setVisibility(8);
        }
        this.f34426aX.setText(getResources().getString(C8607R.string.txt_watch_ori));
        TextView textView5 = this.f34496bu;
        textView5.setText(C10724x.m35986e(communityBean.getFavoCnt()) + "");
        C8930b.m41342a(this.f34424aV, communityBean.getIcon());
        this.f34425aW.setText(Html.fromHtml(communityBean.getAliasName()));
        if (communityBean.getType() == 4) {
            TextView textView6 = this.f34386I;
            textView6.setText(C10724x.m35986e(communityBean.getDownCnt()) + "");
            this.f34389N = false;
            this.f34385H.setImageResource(C8607R.C8609drawable.icon_save_normal);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m37759b(boolean z) {
        if (z) {
            this.f34495bt.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
        } else {
            this.f34495bt.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
        }
    }

    /* renamed from: o */
    public void m37728o() {
        C8940b.m41306a(C8915i.f29342dz, CommunityBean.class).m41250a("id", Integer.valueOf(this.f34499bx)).m41253a(new RequestCallback<CommunityBean>() { // from class: com.one.cucumber.ui.video.CommunityBegNumberDetailFragment.27
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommunityBean> baseModel2, boolean z) {
                CommunityBegNumberDetailFragment.this.hideWaitingDialog();
                CommunityBegNumberDetailFragment.this.f34447ay.showLoadSuccess();
                CommunityBegNumberDetailFragment.this.f34448az.showLoadSuccess();
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                    CommunityBegNumberDetailFragment.this.m37765b(baseModel2.dataList.get(0));
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                CommunityBegNumberDetailFragment.this.f34407aE = true;
                CommunityBegNumberDetailFragment.this.f34447ay.showLoadSuccess();
                CommunityBegNumberDetailFragment.this.f34448az.showLoadFailed();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunityBegNumberDetailFragment.this.hideWaitingDialog();
            }
        });
    }
}
