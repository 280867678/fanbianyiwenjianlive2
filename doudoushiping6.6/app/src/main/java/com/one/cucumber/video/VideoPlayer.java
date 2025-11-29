package com.one.cucumber.video;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.SurfaceTexture;
import android.media.ThumbnailUtils;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.support.p019v4.view.GravityCompat;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.NetworkUtils;
import com.bumptech.glide.request.RequestOptions;
import com.danikula.videocache.AbstractC4471m;
import com.danikula.videocache.C4462i;
import com.danikula.videocache.p149b.C4401a;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8614a;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.DownloadMove;
import com.one.cucumber.entity.SwitchVideoModel;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.entity.event.PayMovSuccessRefreshEvent;
import com.one.cucumber.entity.event.ShareEvent;
import com.one.cucumber.entity.event.VideoDownloadEvent;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.p284b.C8942a;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p286f.C8964d;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.C9989d;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.video.AbstractC10554f;
import com.one.cucumber.p292ui.video.AbstractC10555g;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.C10553e;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10612aa;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10678bc;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10709n;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.video.VideoPlayer;
import com.one.cucumber.video.View$OnClickListenerC10813b;
import com.one.cucumber.video.model.PlaySpeed;
import com.one.cucumber.video.model.VideoClarity;
import com.one.cucumber.video.p301a.AbstractC10812b;
import com.one.cucumber.video.p303c.C10820a;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.C11084p;
import com.one.cucumber.widget.LoadingDialog;
import com.one.cucumber.widget.RoundImageView;
import com.one.cucumber.widget.component.VideoPlayerGuideView;
import com.shuyu.gsyvideoplayer.C11634b;
import com.shuyu.gsyvideoplayer.C11665e;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11644a;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11646c;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11647d;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11648e;
import com.shuyu.gsyvideoplayer.p325d.C11664c;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.success.wtsecret.wtsecret.C12050n;
import com.wilbur.clingdemo.C16598b;
import de.greenrobot.event.EventBus;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.xutils.common.util.DensityUtil;

/* loaded from: classes4.dex */
public class VideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: P */
    public static boolean f36563P = false;

    /* renamed from: cg */
    private static final int f36564cg = 3;

    /* renamed from: ch */
    private static final int f36565ch = 10008;

    /* renamed from: ci */
    private static final int f36566ci = 10009;

    /* renamed from: A */
    protected TextView f36567A;

    /* renamed from: B */
    protected TextView f36568B;

    /* renamed from: C */
    protected TextView f36569C;

    /* renamed from: D */
    protected ImageView f36570D;

    /* renamed from: E */
    protected SeekBar f36571E;

    /* renamed from: F */
    protected TextView f36572F;

    /* renamed from: G */
    protected ImageView f36573G;

    /* renamed from: H */
    protected View f36574H;

    /* renamed from: I */
    AbstractC10556h f36575I;

    /* renamed from: J */
    protected ImageView f36576J;

    /* renamed from: K */
    AbstractC10556h f36577K;

    /* renamed from: L */
    protected View f36578L;

    /* renamed from: M */
    protected TextView f36579M;

    /* renamed from: N */
    protected TextView f36580N;

    /* renamed from: O */
    public boolean f36581O;

    /* renamed from: V */
    boolean f36587V;

    /* renamed from: W */
    boolean f36588W;

    /* renamed from: a */
    private AbstractC10557i f36589a;

    /* renamed from: aA */
    private TextView f36590aA;

    /* renamed from: aB */
    private RelativeLayout f36591aB;

    /* renamed from: aC */
    private RelativeLayout f36592aC;

    /* renamed from: aD */
    private RoundImageView f36593aD;

    /* renamed from: aE */
    private ImageView f36594aE;

    /* renamed from: aF */
    private boolean f36595aF;

    /* renamed from: aG */
    private AbstractC10556h f36596aG;

    /* renamed from: aH */
    private AbstractC10556h f36597aH;

    /* renamed from: aI */
    private LottieAnimationView f36598aI;

    /* renamed from: aJ */
    private int f36599aJ;

    /* renamed from: aK */
    private boolean f36600aK;

    /* renamed from: aM */
    private RelativeLayout f36602aM;

    /* renamed from: aN */
    private TextView f36603aN;

    /* renamed from: aO */
    private TextView f36604aO;

    /* renamed from: aP */
    private TextView f36605aP;

    /* renamed from: aQ */
    private TextView f36606aQ;

    /* renamed from: aR */
    private RelativeLayout f36607aR;

    /* renamed from: aS */
    private TextView f36608aS;

    /* renamed from: aT */
    private LinearLayout f36609aT;

    /* renamed from: aU */
    private AbstractC10556h f36610aU;

    /* renamed from: aV */
    private AbstractC10556h f36611aV;

    /* renamed from: aW */
    private AbstractC10556h f36612aW;

    /* renamed from: aX */
    private RelativeLayout f36613aX;

    /* renamed from: aY */
    private ImageView f36614aY;

    /* renamed from: aZ */
    private String f36615aZ;

    /* renamed from: ag */
    boolean f36622ag;

    /* renamed from: ah */
    public AbstractC10807a f36623ah;

    /* renamed from: ak */
    private boolean f36626ak;

    /* renamed from: al */
    private LoadingDialog f36627al;

    /* renamed from: an */
    private int f36629an;

    /* renamed from: ao */
    private LinearLayout f36630ao;

    /* renamed from: ap */
    private String f36631ap;

    /* renamed from: aq */
    private int f36632aq;

    /* renamed from: ar */
    private String f36633ar;

    /* renamed from: as */
    private boolean f36634as;

    /* renamed from: av */
    private boolean f36637av;

    /* renamed from: aw */
    private VideoPlayer f36638aw;

    /* renamed from: ax */
    private boolean f36639ax;

    /* renamed from: ay */
    private String f36640ay;

    /* renamed from: az */
    private RelativeLayout f36641az;

    /* renamed from: bA */
    private RelativeLayout f36643bA;

    /* renamed from: bB */
    private LinearLayout f36644bB;

    /* renamed from: bC */
    private LinearLayout f36645bC;

    /* renamed from: bD */
    private LinearLayout f36646bD;

    /* renamed from: bE */
    private AbstractC10808b f36647bE;

    /* renamed from: bF */
    private boolean f36648bF;

    /* renamed from: bG */
    private RelativeLayout f36649bG;

    /* renamed from: bH */
    private TextView f36650bH;

    /* renamed from: bI */
    private LinearLayout f36651bI;

    /* renamed from: bJ */
    private RelativeLayout f36652bJ;

    /* renamed from: bK */
    private TextView f36653bK;

    /* renamed from: bL */
    private ImageView f36654bL;

    /* renamed from: bM */
    private int f36655bM;

    /* renamed from: bN */
    private int f36656bN;

    /* renamed from: bQ */
    private boolean f36659bQ;

    /* renamed from: bR */
    private TextView f36660bR;

    /* renamed from: bS */
    private TextView f36661bS;

    /* renamed from: bT */
    private RelativeLayout f36662bT;

    /* renamed from: bU */
    private TextView f36663bU;

    /* renamed from: bV */
    private ImageView f36664bV;

    /* renamed from: bX */
    private ArrayList<SwitchVideoModel> f36666bX;

    /* renamed from: bY */
    private int f36667bY;

    /* renamed from: bZ */
    private View$OnClickListenerC10809a f36668bZ;

    /* renamed from: ba */
    private ImageView f36669ba;

    /* renamed from: bb */
    private AbstractC10556h f36670bb;

    /* renamed from: bc */
    private AbstractC10556h f36671bc;

    /* renamed from: bd */
    private LinearLayout f36672bd;

    /* renamed from: be */
    private C11665e f36673be;

    /* renamed from: bf */
    private long f36674bf;

    /* renamed from: bg */
    private ImageView f36675bg;

    /* renamed from: bh */
    private ImageView f36676bh;

    /* renamed from: bi */
    private ViewGroup f36677bi;

    /* renamed from: bj */
    private ViewGroup f36678bj;

    /* renamed from: bk */
    private boolean f36679bk;

    /* renamed from: bl */
    private TextView f36680bl;

    /* renamed from: bs */
    private long f36687bs;

    /* renamed from: bt */
    private boolean f36688bt;

    /* renamed from: bu */
    private RelativeLayout f36689bu;

    /* renamed from: bv */
    private TextView f36690bv;

    /* renamed from: bw */
    private TextView f36691bw;

    /* renamed from: bx */
    private TextView f36692bx;

    /* renamed from: by */
    private TextView f36693by;

    /* renamed from: bz */
    private ImageView f36694bz;

    /* renamed from: c */
    protected ImageView f36695c;

    /* renamed from: cA */
    private C10612aa f36696cA;

    /* renamed from: cB */
    private RelativeLayout f36697cB;

    /* renamed from: cC */
    private RelativeLayout f36698cC;

    /* renamed from: cD */
    private TextView f36699cD;

    /* renamed from: cE */
    private GSYTextureView f36700cE;

    /* renamed from: cH */
    private TextView f36703cH;

    /* renamed from: cI */
    private boolean f36704cI;

    /* renamed from: cK */
    private VideoPlayerGuideView f36706cK;

    /* renamed from: ca */
    private boolean f36707ca;

    /* renamed from: cb */
    private View$OnClickListenerC10825f f36708cb;

    /* renamed from: cc */
    private View$OnClickListenerC10830h f36709cc;

    /* renamed from: cd */
    private View$OnClickListenerC10827g f36710cd;

    /* renamed from: ce */
    private View$OnClickListenerC10813b f36711ce;

    /* renamed from: cf */
    private ArrayList<SwitchVideoModel> f36712cf;

    /* renamed from: ck */
    private AbstractC10556h f36714ck;

    /* renamed from: cl */
    private ADBean f36715cl;

    /* renamed from: cm */
    private AbstractC10556h f36716cm;

    /* renamed from: cn */
    private AbstractC10556h f36717cn;

    /* renamed from: co */
    private AbstractC10554f f36718co;

    /* renamed from: cp */
    private AbstractC10555g f36719cp;

    /* renamed from: cq */
    private AbstractC10556h f36720cq;

    /* renamed from: cr */
    private int f36721cr;

    /* renamed from: cs */
    private String f36722cs;

    /* renamed from: ct */
    private boolean f36723ct;

    /* renamed from: cu */
    private AbstractC10556h f36724cu;

    /* renamed from: cv */
    private AbstractC10556h f36725cv;

    /* renamed from: cw */
    private AbstractC10556h f36726cw;

    /* renamed from: cx */
    private VideoDetail f36727cx;

    /* renamed from: cy */
    private AbstractC10556h f36728cy;

    /* renamed from: cz */
    private boolean f36729cz;

    /* renamed from: d */
    protected ImageView f36730d;

    /* renamed from: e */
    protected ImageView f36731e;

    /* renamed from: f */
    protected ImageView f36732f;

    /* renamed from: g */
    protected ImageView f36733g;

    /* renamed from: h */
    protected ImageView f36734h;

    /* renamed from: i */
    protected ImageView f36735i;

    /* renamed from: j */
    protected ImageView f36736j;

    /* renamed from: k */
    protected ImageView f36737k;

    /* renamed from: l */
    protected TextView f36738l;

    /* renamed from: m */
    protected TextView f36739m;

    /* renamed from: n */
    protected RelativeLayout f36740n;

    /* renamed from: o */
    protected RelativeLayout f36741o;

    /* renamed from: p */
    protected RelativeLayout f36742p;

    /* renamed from: q */
    protected TextView f36743q;

    /* renamed from: r */
    protected TextView f36744r;

    /* renamed from: s */
    protected RelativeLayout f36745s;

    /* renamed from: t */
    public long f36746t;

    /* renamed from: u */
    protected TextView f36747u;

    /* renamed from: v */
    protected TextView f36748v;

    /* renamed from: w */
    protected TextView f36749w;

    /* renamed from: x */
    public boolean f36750x;

    /* renamed from: y */
    protected RelativeLayout f36751y;

    /* renamed from: z */
    protected ImageView f36752z;

    /* renamed from: b */
    private boolean f36642b = false;

    /* renamed from: ai */
    private int f36624ai = 0;

    /* renamed from: aj */
    private int f36625aj = 0;

    /* renamed from: am */
    private boolean f36628am = false;

    /* renamed from: at */
    private final int f36635at = 15000;

    /* renamed from: au */
    private int f36636au = 60;

    /* renamed from: aL */
    private int f36601aL = 0;

    /* renamed from: bm */
    private int f36681bm = 212;

    /* renamed from: bn */
    private int f36682bn = 120;

    /* renamed from: bo */
    private int f36683bo = 142;

    /* renamed from: bp */
    private int f36684bp = 80;

    /* renamed from: bq */
    private int f36685bq = 36;

    /* renamed from: br */
    private int f36686br = 16;

    /* renamed from: bO */
    private boolean f36657bO = false;

    /* renamed from: bP */
    private boolean f36658bP = false;

    /* renamed from: bW */
    private AbstractC11644a f36665bW = new AbstractC11644a() { // from class: com.one.cucumber.video.VideoPlayer.36
        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onAutoCompletion() {
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onBackFullscreen() {
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onBufferingUpdate(int i) {
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onCompletion() {
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onInfo(int i, int i2) {
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onVideoPause() {
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onVideoResume() {
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onVideoResume(boolean z) {
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onVideoSizeChanged() {
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onPrepared() {
            if (VideoPlayer.this.f36673be != null) {
                VideoPlayer.this.f36673be.start();
                VideoPlayer.this.f36673be.seekTo(VideoPlayer.this.getCurrentPositionWhenPlaying());
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onSeekComplete() {
            if (VideoPlayer.this.f36673be != null) {
                C11665e a = C11665e.m33031a();
                C11665e.m33027a(VideoPlayer.this.f36673be);
                VideoPlayer.this.f36673be.setLastListener(a.lastListener());
                VideoPlayer.this.f36673be.setListener(a.listener());
                a.setDisplay(null);
                VideoPlayer videoPlayer = VideoPlayer.this;
                videoPlayer.f36674bf = videoPlayer.getCurrentPositionWhenPlaying();
                Debuger.printfError("**** showDisplay onSeekComplete ***** " + VideoPlayer.this.mSurface);
                Debuger.printfError("**** showDisplay onSeekComplete isValid***** " + VideoPlayer.this.mSurface.isValid());
                VideoPlayer.this.f36673be.setDisplay(VideoPlayer.this.mSurface);
                VideoPlayer.this.changeUiToPlayingClear();
                VideoPlayer.this.m35909J();
                a.releaseMediaPlayer();
                VideoPlayer videoPlayer2 = VideoPlayer.this;
                videoPlayer2.setViewShowState(videoPlayer2.f36598aI, 0);
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
        public void onError(int i, int i2) {
            m35741a();
        }

        /* renamed from: a */
        private void m35741a() {
            VideoPlayer videoPlayer = VideoPlayer.this;
            videoPlayer.f36624ai = videoPlayer.f36625aj;
            VideoPlayer videoPlayer2 = VideoPlayer.this;
            videoPlayer2.f36667bY = videoPlayer2.f36625aj;
            try {
                SwitchVideoModel switchVideoModel = (SwitchVideoModel) VideoPlayer.this.f36712cf.get(VideoPlayer.this.f36624ai);
                C10633an.m36595a().m36584a(C8911g.f29020aC, VideoPlayer.this.f36624ai);
                if (VideoPlayer.this.f36624ai >= VideoPlayer.this.f36666bX.size()) {
                    VideoPlayer.this.f36624ai = 0;
                }
                String str = switchVideoModel.getUrlHost() + switchVideoModel.getUrlPath();
                C4462i b = C10820a.m35685b(VideoPlayer.this.getContext().getApplicationContext());
                b.m55682a(C10820a.m35686b(), str);
                C10820a.m35686b().m35687a(b);
                VideoPlayer.this.f36582Q = b.m55670a(false, str);
                VideoPlayer.this.m35844a(VideoPlayer.this.mCache, VideoPlayer.this.mCachePath, VideoPlayer.this.f36582Q);
                VideoPlayer.this.setMultipleCkaritiy(b);
                Toast.makeText(VideoPlayer.this.mContext, "切换清晰度失败", 1).show();
                ((VideoPlayer) VideoPlayer.this.getCurrentPlayer()).f36739m.setText(switchVideoModel.getName());
                if (VideoPlayer.this.f36703cH != null) {
                    VideoPlayer.this.f36703cH.setVisibility(8);
                }
                VideoPlayer.this.setViewShowState(VideoPlayer.this.f36598aI, 4);
                if (VideoPlayer.this.f36668bZ != null) {
                    VideoPlayer.this.f36668bZ.m35735a(VideoPlayer.this.f36624ai);
                }
                if (VideoPlayer.this.f36709cc != null) {
                    VideoPlayer.this.f36709cc.m35657a(VideoPlayer.this.f36624ai);
                }
                if (VideoPlayer.this.f36673be != null) {
                    VideoPlayer.this.f36673be.releaseMediaPlayer();
                }
            } catch (Exception unused) {
            }
        }
    };

    /* renamed from: Q */
    public String f36582Q = "";

    /* renamed from: R */
    public int f36583R = -1;

    /* renamed from: S */
    public int f36584S = -1;

    /* renamed from: T */
    public boolean f36585T = false;

    /* renamed from: cj */
    private int f36713cj = 0;

    /* renamed from: U */
    String f36586U = "";

    /* renamed from: aa */
    public int f36616aa = 0;

    /* renamed from: ab */
    public int f36617ab = -1;

    /* renamed from: ac */
    public long f36618ac = 0;

    /* renamed from: ad */
    public long f36619ad = 0;

    /* renamed from: ae */
    public long f36620ae = 0;

    /* renamed from: af */
    public long f36621af = 0;

    /* renamed from: cF */
    private boolean f36701cF = false;

    /* renamed from: cG */
    private int f36702cG = -2;

    /* renamed from: cJ */
    private boolean f36705cJ = false;

    /* renamed from: com.one.cucumber.video.VideoPlayer$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10807a {
        /* renamed from: a */
        void mo35737a();
    }

    /* renamed from: com.one.cucumber.video.VideoPlayer$b */
    /* loaded from: classes4.dex */
    public interface AbstractC10808b {
        /* renamed from: a */
        void mo35461a();
    }

    /* renamed from: b */
    private boolean m35810b(int i) {
        return 3 == i || 10008 == i || 10009 == i;
    }

    /* renamed from: l */
    public void m35771l() {
    }

    public void setMovId(int i) {
        this.f36632aq = i;
    }

    public int getMovId() {
        return this.f36632aq;
    }

    public String getMovName() {
        return this.f36631ap;
    }

    public void setMovName(String str) {
        this.f36631ap = str;
    }

    /* renamed from: a */
    public boolean m35875a() {
        return this.f36634as;
    }

    public void setHasFavor(boolean z) {
        this.f36634as = z;
    }

    public String getBrowId() {
        return this.f36633ar;
    }

    public void setBrowId(String str) {
        this.f36633ar = str;
    }

    public int getIsHot() {
        return this.f36655bM;
    }

    public void setIsHot(int i) {
        this.f36655bM = i;
    }

    public int getIsLimit() {
        return this.f36656bN;
    }

    public void setIsLimit(int i) {
        this.f36656bN = i;
    }

    /* renamed from: b */
    public boolean m35811b() {
        return this.f36658bP;
    }

    public void setSquareVideo(boolean z) {
        this.f36658bP = z;
    }

    public void setSquareVideoHideDownload(boolean z) {
        this.f36657bO = z;
    }

    /* renamed from: c */
    public boolean m35800c() {
        if (this.f36655bM == 1 || this.f36656bN == 1) {
            return true;
        }
        return this.f36658bP && this.f36657bO;
    }

    public VideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public VideoPlayer(Context context) {
        super(context);
    }

    public VideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onPrepared() {
        super.onPrepared();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        this.f36697cB = (RelativeLayout) findViewById(C8607R.C8610id.preview_layout);
        this.f36703cH = (TextView) findViewById(C8607R.C8610id.tv_switch_clarity_tip);
        this.f36698cC = (RelativeLayout) findViewById(C8607R.C8610id.preview_inner_layout);
        this.f36699cD = (TextView) findViewById(C8607R.C8610id.tv_preview_duration);
        this.f36653bK = (TextView) findViewById(C8607R.C8610id.tv_sign_error);
        this.f36652bJ = (RelativeLayout) findViewById(C8607R.C8610id.rl_sign_error);
        this.f36651bI = (LinearLayout) findViewById(C8607R.C8610id.ll_sign_error);
        this.f36649bG = (RelativeLayout) findViewById(C8607R.C8610id.rl_hot_video_page);
        this.f36650bH = (TextView) findViewById(C8607R.C8610id.tv_hot_video_share);
        this.f36694bz = (ImageView) findViewById(C8607R.C8610id.img_middle_back);
        this.f36689bu = (RelativeLayout) findViewById(C8607R.C8610id.rl_show_pay_mov_page);
        this.f36690bv = (TextView) findViewById(C8607R.C8610id.tv_original_price);
        this.f36693by = (TextView) findViewById(C8607R.C8610id.tv_vip_price);
        this.f36691bw = (TextView) findViewById(C8607R.C8610id.tv_pay_mov_page_left);
        this.f36692bx = (TextView) findViewById(C8607R.C8610id.tv_pay_mov_page_right);
        if (this.mThumbImageViewLayout != null && (this.mCurrentState == -1 || this.mCurrentState == 0 || this.mCurrentState == 7)) {
            this.mThumbImageViewLayout.setVisibility(0);
        }
        this.f36680bl = (TextView) findViewById(C8607R.C8610id.title);
        this.f36672bd = (LinearLayout) findViewById(C8607R.C8610id.layout_bottom);
        this.f36669ba = (ImageView) findViewById(C8607R.C8610id.video_water_mark);
        this.f36613aX = (RelativeLayout) findViewById(C8607R.C8610id.rl_screen);
        this.f36614aY = (ImageView) findViewById(C8607R.C8610id.ad_back);
        this.f36675bg = (ImageView) findViewById(C8607R.C8610id.img_video_vr);
        this.f36676bh = (ImageView) findViewById(C8607R.C8610id.img_share_to_tv);
        this.f36677bi = (ViewGroup) findViewById(C8607R.C8610id.ll_top_btn_zone);
        this.f36678bj = (ViewGroup) findViewById(C8607R.C8610id.ll_top_btn_zone_fullscreen);
        this.f36607aR = (RelativeLayout) findViewById(C8607R.C8610id.rl_timeout_page);
        this.f36608aS = (TextView) findViewById(C8607R.C8610id.tv_timeout_feedback);
        this.f36609aT = (LinearLayout) findViewById(C8607R.C8610id.ll_timeout_restart);
        this.f36602aM = (RelativeLayout) findViewById(C8607R.C8610id.rl_vip_trysee_page);
        this.f36603aN = (TextView) findViewById(C8607R.C8610id.tv_try_page_show);
        this.f36604aO = (TextView) findViewById(C8607R.C8610id.tv_vip_share_to_see_free_video);
        this.f36605aP = (TextView) findViewById(C8607R.C8610id.tv_vip_trysee_page_restart);
        this.f36606aQ = (TextView) findViewById(C8607R.C8610id.tv_vip_trysee_page_recharge_vip);
        this.f36598aI = (LottieAnimationView) findViewById(C8607R.C8610id.loading);
        this.f36592aC = (RelativeLayout) findViewById(C8607R.C8610id.rl_playing_ad_bg);
        this.f36591aB = (RelativeLayout) findViewById(C8607R.C8610id.rl_playing_ad);
        this.f36594aE = (ImageView) findViewById(C8607R.C8610id.img_ad_close);
        this.f36593aD = (RoundImageView) findViewById(C8607R.C8610id.img_playing_ad);
        this.f36641az = (RelativeLayout) findViewById(C8607R.C8610id.rl_mobile_traffic_player);
        this.f36590aA = (TextView) findViewById(C8607R.C8610id.tv_mobile_traffic_player);
        this.f36578L = findViewById(C8607R.C8610id.view_screen);
        this.f36576J = (ImageView) findViewById(C8607R.C8610id.img_loading_bg);
        this.f36574H = findViewById(C8607R.C8610id.view_bottom);
        this.f36573G = (ImageView) findViewById(C8607R.C8610id.start);
        this.f36571E = (SeekBar) findViewById(C8607R.C8610id.progress);
        this.f36572F = (TextView) findViewById(C8607R.C8610id.current);
        this.f36568B = (TextView) findViewById(C8607R.C8610id.total);
        this.f36569C = (TextView) findViewById(C8607R.C8610id.tv_normal_current);
        this.f36567A = (TextView) findViewById(C8607R.C8610id.tv_reStart_player_show);
        this.f36752z = (ImageView) findViewById(C8607R.C8610id.iv_restart_player_show);
        this.f36751y = (RelativeLayout) findViewById(C8607R.C8610id.rl_restart_player);
        this.f36749w = (TextView) findViewById(C8607R.C8610id.tv_normal_current);
        this.f36747u = (TextView) findViewById(C8607R.C8610id.current);
        this.f36748v = (TextView) findViewById(C8607R.C8610id.total);
        this.f36695c = (ImageView) findViewById(C8607R.C8610id.back_second);
        this.f36730d = (ImageView) findViewById(C8607R.C8610id.restart_or_pause);
        this.f36731e = (ImageView) findViewById(C8607R.C8610id.skip_second);
        this.f36732f = (ImageView) findViewById(C8607R.C8610id.iv_volume);
        this.f36733g = (ImageView) findViewById(C8607R.C8610id.iv_hor_volume);
        this.f36734h = (ImageView) findViewById(C8607R.C8610id.iv_hor_share);
        this.f36735i = (ImageView) findViewById(C8607R.C8610id.iv_more_screen);
        this.f36736j = (ImageView) findViewById(C8607R.C8610id.iv_hor_capture);
        this.f36737k = (ImageView) findViewById(C8607R.C8610id.iv_hor_gif);
        this.f36738l = (TextView) findViewById(C8607R.C8610id.tv_play_speed);
        this.f36739m = (TextView) findViewById(C8607R.C8610id.clarity);
        this.f36740n = (RelativeLayout) findViewById(C8607R.C8610id.ll_middle_horizontal);
        this.f36741o = (RelativeLayout) findViewById(C8607R.C8610id.ll_middle_other);
        this.f36742p = (RelativeLayout) findViewById(C8607R.C8610id.error);
        this.f36579M = (TextView) findViewById(C8607R.C8610id.tv_restart);
        this.f36580N = (TextView) findViewById(C8607R.C8610id.tv_feedback);
        this.f36743q = (TextView) findViewById(C8607R.C8610id.loading_text);
        this.f36744r = (TextView) findViewById(C8607R.C8610id.speed);
        this.f36745s = (RelativeLayout) findViewById(C8607R.C8610id.surface_top);
        this.f36666bX = new ArrayList<>();
        this.f36643bA = (RelativeLayout) findViewById(C8607R.C8610id.rl_show_tv);
        this.f36644bB = (LinearLayout) findViewById(C8607R.C8610id.ll_ctr_tv2);
        this.f36645bC = (LinearLayout) findViewById(C8607R.C8610id.ll_close_tv_play);
        this.f36646bD = (LinearLayout) findViewById(C8607R.C8610id.ll_change_device);
        this.f36660bR = (TextView) findViewById(C8607R.C8610id.tv_shareing);
        this.f36661bS = (TextView) findViewById(C8607R.C8610id.tv_share_device);
        this.f36662bT = (RelativeLayout) findViewById(C8607R.C8610id.rl_show_tv);
        this.f36663bU = (TextView) findViewById(C8607R.C8610id.tv_change_device);
        this.f36664bV = (ImageView) findViewById(C8607R.C8610id.iv_tv);
        this.f36630ao = (LinearLayout) findViewById(C8607R.C8610id.ll_ctr_tv);
        this.f36706cK = (VideoPlayerGuideView) findViewById(C8607R.C8610id.video_player_guide_view);
        VideoPlayerGuideView videoPlayerGuideView = this.f36706cK;
        if (videoPlayerGuideView != null) {
            videoPlayerGuideView.setVisibility(8);
        }
        this.f36644bB.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C16598b.m22283a().m22267d();
                if (!VideoPlayer.this.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    VideoPlayer.this.onVideoResume();
                    VideoPlayer.this.f36643bA.setVisibility(8);
                    VideoPlayer.this.f36659bQ = false;
                    C10833i.m35640a("mFullScreenPlayer3");
                    return;
                }
                if (VideoPlayer.this.f36643bA != null) {
                    VideoPlayer.this.f36643bA.setVisibility(8);
                    VideoPlayer.this.getCurrentPlayer().onVideoResume(true);
                }
                C10833i.m35640a("mFullScreenPlayer0");
                VideoPlayer.this.f36659bQ = false;
                if (VideoPlayer.this.f36638aw != null) {
                    C10833i.m35640a("mFullScreenPlayer1");
                    VideoPlayer.this.f36638aw.f36659bQ = false;
                }
            }
        });
        this.f36645bC.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C16598b.m22283a().m22267d();
                if (!VideoPlayer.this.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    VideoPlayer.this.onVideoResume();
                    VideoPlayer.this.f36643bA.setVisibility(8);
                    C10833i.m35640a("ll_close_tv_play2");
                    VideoPlayer.this.f36659bQ = false;
                    return;
                }
                if (VideoPlayer.this.f36643bA != null) {
                    VideoPlayer.this.f36643bA.setVisibility(8);
                    VideoPlayer.this.getCurrentPlayer().onVideoResume(true);
                }
                C10833i.m35640a("ll_close_tv_play0");
                VideoPlayer.this.f36659bQ = false;
                if (VideoPlayer.this.f36638aw != null) {
                    C10833i.m35640a("ll_close_tv_play1");
                    VideoPlayer.this.f36638aw.f36659bQ = false;
                }
            }
        });
        this.f36646bD.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.23
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoPlayer.this.f36647bE != null) {
                    VideoPlayer.this.f36647bE.mo35461a();
                }
            }
        });
        this.f36695c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.34
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                long currentPosition = VideoPlayer.this.getGSYVideoManager().getCurrentPosition() - 15000;
                if (currentPosition > 0) {
                    VideoPlayer.this.getGSYVideoManager().seekTo(currentPosition);
                } else {
                    VideoPlayer.this.getGSYVideoManager().seekTo(0L);
                }
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29782i, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
            }
        });
        this.f36731e.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.45
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                long currentPosition = VideoPlayer.this.getGSYVideoManager().getCurrentPosition();
                long duration = VideoPlayer.this.getGSYVideoManager().getDuration();
                long j = currentPosition + 15000;
                if (j < duration) {
                    VideoPlayer.this.getGSYVideoManager().seekTo(j);
                } else {
                    VideoPlayer.this.getGSYVideoManager().seekTo(duration);
                }
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29781h, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
            }
        });
        this.f36738l.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.56
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoPlayer.this.hideAllWidget();
                VideoPlayer.this.m35869a(view);
            }
        });
        this.f36739m.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.61
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoPlayer.this.f36668bZ != null && VideoPlayer.this.f36668bZ.m35736a() > 1) {
                    VideoPlayer.this.hideAllWidget();
                    VideoPlayer.this.f36668bZ.showAtLocation(VideoPlayer.this.f36739m, GravityCompat.END, 0, 0);
                }
            }
        });
        this.f36730d.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.62
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29783j, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                C8967c.m41225a(C8987b.C9023i.C9024a.f29733a);
                VideoPlayer.this.clickStartIcon();
            }
        });
        this.f36734h.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.63
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoPlayer.this.m35885V();
            }
        });
        this.f36735i.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoPlayer.this.hideAllWidget();
                VideoPlayer.this.m35893R();
                VideoPlayer.this.m35809b(view);
            }
        });
        this.f36736j.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.3
            @Override // android.view.View.OnClickListener
            public void onClick(final View view) {
                VideoPlayer.this.onVideoPause();
                VideoPlayer.this.taskShotPic(new AbstractC11648e() { // from class: com.one.cucumber.video.VideoPlayer.3.1
                    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11648e
                    /* renamed from: a */
                    public void mo32911a(Bitmap bitmap) {
                        double height = bitmap.getHeight();
                        Double.isNaN(height);
                        double width = bitmap.getWidth();
                        Double.isNaN(width);
                        Bitmap d = C10678bc.m36358d("https://ding666.app", ThumbnailUtils.extractThumbnail(bitmap, (int) 1280.0d, (int) ((height * 1280.0d) / width)), BitmapFactory.decodeResource(VideoPlayer.this.getResources(), C8607R.C8609drawable.video_def_watermark), 15, 15);
                        VideoPlayer.this.hideAllWidget();
                        VideoPlayer.this.m35867a(view, d);
                        C10678bc.m36365a(d);
                    }
                });
            }
        });
        this.f36737k.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoPlayer.this.onVideoPause();
                VideoPlayer.this.hideAllWidget();
                VideoPlayer.this.m35799c(view);
            }
        });
        this.mAudioManager.getStreamVolume(3);
        this.f36628am = C10633an.m36595a().m36568e(C8911g.f29016Z);
        if (this.f36628am) {
            this.f36732f.setImageResource(C8607R.C8609drawable.video_voice_icon_close);
            this.f36733g.setImageResource(C8607R.C8609drawable.video_voice_icon_close);
        } else {
            this.f36732f.setImageResource(C8607R.C8609drawable.video_voice_icon_open);
            this.f36733g.setImageResource(C8607R.C8609drawable.video_voice_icon_open);
        }
        C11665e.m33031a().m33068b(this.f36628am);
        this.f36732f.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoPlayer.this.m35788e();
            }
        });
        this.f36733g.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoPlayer.this.m35788e();
            }
        });
        this.f36579M.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C10833i.m35640a("无法播放的重试事件,111");
                if (VideoPlayer.this.f36671bc != null) {
                    VideoPlayer.this.f36671bc.refreshAction(Integer.valueOf(VideoPlayer.this.f36632aq));
                }
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29785l, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                VideoPlayer.this.getCurrentPlayer().onVideoReset();
                VideoPlayer.this.f36600aK = false;
                VideoPlayer.this.f36742p.setVisibility(8);
            }
        });
        this.f36580N.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoPlayer.this.f36589a != null) {
                    VideoPlayer.this.f36589a.mo35459a(Integer.valueOf(VideoPlayer.this.f36632aq), VideoPlayer.this.f36633ar);
                    C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29777d, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                }
            }
        });
        this.f36751y.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.f36752z.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29785l, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                if (!VideoPlayer.this.f36750x || VideoPlayer.this.f36612aW == null) {
                    VideoPlayer.this.m35921D();
                } else {
                    VideoPlayer.this.f36612aW.refreshAction(true);
                }
            }
        });
        this.f36568B.setVisibility(8);
        this.f36572F.setVisibility(8);
        this.f36749w.setVisibility(0);
        this.f36675bg.setVisibility(8);
        if (this.mContext != null) {
            this.f36570D = new ImageView(this.mContext);
            this.f36570D.setScaleType(ImageView.ScaleType.CENTER_CROP);
            getTitleTextView().setVisibility(8);
            this.f36590aA.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    VideoPlayer.this.f36641az.setVisibility(8);
                    if (VideoPlayer.this.f36714ck != null) {
                        VideoPlayer.this.f36714ck.refreshAction(true);
                    }
                }
            });
            this.f36594aE.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.13
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    VideoPlayer.this.m35761q();
                }
            });
            this.f36593aD.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.14
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (VideoPlayer.this.f36715cl != null) {
                        C8932e.m41311a(C9025c.C9026a.f29735a, C9025c.C9026a.f29740f, VideoPlayer.this.f36715cl.getAdName());
                    }
                    if (VideoPlayer.this.f36597aH != null) {
                        if (!VideoPlayer.this.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                            VideoPlayer.this.f36597aH.refreshAction(VideoPlayer.this.f36715cl);
                        } else if (!(VideoPlayer.this.f36638aw == null || VideoPlayer.this.f36638aw.f36715cl == null)) {
                            VideoPlayer.this.f36597aH.refreshAction(VideoPlayer.this.f36638aw.f36715cl);
                        }
                    }
                    VideoPlayer.this.m35761q();
                }
            });
            this.f36602aM.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.15
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            this.f36604aO.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.16
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (VideoPlayer.this.f36725cv != null) {
                        VideoPlayer.this.f36725cv.refreshAction(true);
                    }
                }
            });
            this.f36605aP.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.17
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29786m, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                    C8932e.m41311a("视频详情", "试看结束", C9025c.C9044an.C9050f.f29854c, "长视频");
                    C8967c.m41225a(C8987b.C9021h.C9022a.f29726b);
                    VipRechargeActivity.m38389a(VideoPlayer.this.mContext);
                    C8961a.m41243a().m41238c(C8964d.f29593k);
                }
            });
            this.f36606aQ.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.18
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                    C8932e.m41311a("视频详情", "试看结束", C9025c.C9044an.C9050f.f29855d, "长视频");
                    C8967c.m41225a(C8987b.C9021h.C9022a.f29727c);
                    PromoteActivity.m38495a(VideoPlayer.this.mContext);
                    C8961a.m41243a().m41238c(C8964d.f29586d);
                }
            });
            this.f36607aR.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.19
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            this.f36608aS.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.20
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C10833i.m35640a("3没有反馈？");
                    if (VideoPlayer.this.f36589a != null) {
                        C10833i.m35640a("4没有反馈？");
                        C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29788o, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                        VideoPlayer.this.f36589a.mo35459a(Integer.valueOf(VideoPlayer.this.f36632aq), VideoPlayer.this.f36633ar);
                    }
                }
            });
            this.f36609aT.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.21
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!VideoPlayer.this.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                        if (VideoPlayer.this.f36610aU != null) {
                            C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29787n, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                            VideoPlayer.this.f36610aU.refreshAction(true);
                        }
                        VideoPlayer.this.f36607aR.setVisibility(8);
                    } else if (VideoPlayer.this.f36638aw.f36610aU != null) {
                        C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29787n, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                        VideoPlayer.this.f36638aw.f36610aU.refreshAction(true);
                        VideoPlayer.this.f36638aw.f36607aR.setVisibility(8);
                    }
                }
            });
            this.f36689bu.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.22
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            this.f36691bw.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.24
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UserInfoBean l = C10633an.m36595a().m36558l();
                    if (l != null && l.getIsExpired() == 1) {
                        EventBus.getDefault().post(new PayMovSuccessRefreshEvent(1));
                        if (VideoPlayer.this.f36639ax) {
                            C10833i.m35640a("触发1长视频付费成功刷新,列表播放,mIsLike2");
                            VideoPlayer.this.m35921D();
                        }
                    } else if (VideoPlayer.this.f36720cq != null) {
                        VideoPlayer.this.f36720cq.refreshAction(true);
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29846b, "长视频", VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                        C8961a.m41243a().m41238c(C8964d.f29600r);
                    }
                }
            });
            this.f36692bx.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.25
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UserInfoBean l = C10633an.m36595a().m36558l();
                    if (l == null || l.getIsExpired() != 1) {
                        C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29786m, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                        C8967c.m41225a(C8987b.C9021h.C9022a.f29729e);
                        VipRechargeActivity.m38389a(VideoPlayer.this.mContext);
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29847c, "长视频", VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                        C8961a.m41243a().m41238c(C8964d.f29589g);
                    } else if (VideoPlayer.this.f36720cq != null) {
                        VideoPlayer.this.f36720cq.refreshAction(true);
                        C8967c.m41225a("购买影片");
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29846b, "长视频", VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                        C8961a.m41243a().m41238c(C8964d.f29600r);
                    }
                }
            });
            setGSYVideoProgressListener(new AbstractC11647d() { // from class: com.one.cucumber.video.VideoPlayer.26
                /* JADX WARN: Code restructure failed: missing block: B:102:0x033f, code lost:
                    if (r1.m35841aC(r1.f36638aw) != false) goto L103;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:39:0x0101, code lost:
                    if (r1.m35841aC(r1) != false) goto L40;
                 */
                @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11647d
                /* renamed from: a */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void mo33104a(int r17, int r18, int r19, int r20) {
                    /*
                        Method dump skipped, instructions count: 1154
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.video.VideoPlayer.C1075726.mo33104a(int, int, int, int):void");
                }
            });
            UserInfoBean l = C10633an.m36595a().m36558l();
            if (l != null) {
                this.f36599aJ = l.getIsExpired();
            }
            m35751v();
            this.f36613aX.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.27
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            this.f36614aY.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.28
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    VideoPlayer.this.getBackButton().callOnClick();
                }
            });
            this.f36675bg.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.29
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (VideoPlayer.this.f36716cm != null) {
                        VideoPlayer.this.f36716cm.refreshAction(true);
                    }
                }
            });
            this.f36676bh.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.30
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (VideoPlayer.this.f36726cw != null) {
                        VideoPlayer.this.f36726cw.refreshAction(true);
                    }
                }
            });
            this.f36694bz.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.31
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    VideoPlayer.this.getBackButton().callOnClick();
                }
            });
            this.f36649bG.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.32
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            this.f36650bH.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.33
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C10833i.m35640a("mHotVideoListener0");
                    if (VideoPlayer.this.f36724cu != null) {
                        C10833i.m35640a("mHotVideoListener1");
                        VideoPlayer.this.f36724cu.refreshAction(true);
                    }
                }
            });
            this.f36651bI.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoPlayer.35
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C10833i.m35640a("无法播放的重试事件,111");
                    if (VideoPlayer.this.f36671bc != null) {
                        VideoPlayer.this.f36671bc.refreshAction(Integer.valueOf(VideoPlayer.this.f36632aq));
                    }
                    C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29785l, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                    VideoPlayer.this.getCurrentPlayer().onVideoReset();
                    VideoPlayer.this.f36600aK = false;
                    VideoPlayer.this.f36652bJ.setVisibility(8);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35866a(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else if (this.f36639ax) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    public void setShareUI(AbstractC10808b bVar) {
        AbstractC10556h hVar = this.f36728cy;
        if (hVar != null) {
            hVar.refreshAction(false);
        }
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36662bT.setBackgroundColor(-16777216);
            this.f36664bV.setImageResource(C8607R.C8609drawable.screen_bg);
            this.f36660bR.setTextSize(2, 14.0f);
            this.f36661bS.setTextSize(2, 12.0f);
            this.f36663bU.setTextSize(2, 12.0f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f36630ao.getLayoutParams();
            layoutParams.setMargins(layoutParams.leftMargin, DensityUtil.dip2px(44.0f), layoutParams.rightMargin, layoutParams.bottomMargin);
            this.f36630ao.setLayoutParams(layoutParams);
            onVideoPause();
            this.f36643bA.setVisibility(0);
            this.f36647bE = bVar;
            this.f36659bQ = true;
            return;
        }
        this.f36638aw.f36662bT.setBackground(getContext().getResources().getDrawable(C8607R.C8609drawable.video_bg));
        this.f36638aw.f36660bR.setTextSize(2, 18.0f);
        this.f36638aw.f36661bS.setTextSize(2, 16.0f);
        this.f36638aw.f36663bU.setTextSize(2, 16.0f);
        this.f36638aw.f36664bV.setImageResource(C8607R.C8609drawable.bigscree_bg);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f36630ao.getLayoutParams();
        layoutParams2.setMargins(layoutParams2.leftMargin, DensityUtil.dip2px(84.0f), layoutParams2.rightMargin, layoutParams2.bottomMargin);
        this.f36638aw.f36630ao.setLayoutParams(layoutParams2);
        this.f36659bQ = true;
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null) {
            videoPlayer.f36659bQ = true;
            videoPlayer.onVideoPause();
            this.f36638aw.f36643bA.setVisibility(0);
            this.f36638aw.f36647bE = bVar;
        }
    }

    /* renamed from: d */
    public void m35793d() {
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36643bA.setVisibility(8);
        } else {
            this.f36638aw.f36643bA.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m35909J() {
        this.f36626ak = false;
        this.f36673be = null;
        m35844a(this.mCache, this.mCachePath, this.f36582Q);
    }

    /* renamed from: K */
    private void m35907K() {
        C11665e eVar = this.f36673be;
        if (eVar != null) {
            eVar.releaseMediaPlayer();
            this.f36673be = null;
        }
    }

    /* renamed from: L */
    private void m35905L() {
        m35901N();
        this.f36627al = new LoadingDialog(this.mContext);
        this.f36627al.show();
    }

    /* renamed from: a */
    private void m35863a(SwitchVideoModel switchVideoModel) {
        TextView textView;
        if (getContext() != null && (textView = this.f36703cH) != null) {
            textView.setVisibility(0);
            String string = getContext().getString(C8607R.string.switch_clarity_loading_tip);
            String string2 = getContext().getString(C8607R.string.switch_clarity_loading_tip_loading);
            String name = switchVideoModel.getName();
            SpannableString spannableString = new SpannableString(string + name + string2);
            int length = string.length();
            spannableString.setSpan(new ForegroundColorSpan(getContext().getResources().getColor(C8607R.color.theme)), length, name.length() + length, 33);
            this.f36703cH.setText(spannableString);
        }
    }

    /* renamed from: M */
    private void m35903M() {
        TextView textView = this.f36703cH;
        if (textView != null && textView.getVisibility() == 0) {
            this.f36703cH.setText(C8607R.string.switch_clarity_success);
            this.f36703cH.postDelayed(new Runnable() { // from class: com.one.cucumber.video.VideoPlayer.37
                @Override // java.lang.Runnable
                public void run() {
                    if (VideoPlayer.this.f36703cH != null) {
                        VideoPlayer.this.f36703cH.setVisibility(8);
                    }
                }
            }, 1500L);
        }
    }

    /* renamed from: N */
    private void m35901N() {
        LoadingDialog loadingDialog = this.f36627al;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
            this.f36627al = null;
        }
    }

    /* renamed from: e */
    public void m35788e() {
        this.f36628am = !this.f36628am;
        C10633an.m36595a().m36580a(C8911g.f29016Z, this.f36628am);
        C11665e.m33031a().m33068b(this.f36628am);
        this.f36732f.setImageResource(this.f36628am ? C8607R.C8609drawable.video_voice_icon_close : C8607R.C8609drawable.video_voice_icon_open);
        this.f36733g.setImageResource(this.f36628am ? C8607R.C8609drawable.video_voice_icon_close : C8607R.C8609drawable.video_voice_icon_open);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceUp() {
        super.touchSurfaceUp();
        if (this.mChangePosition && getGSYVideoManager() != null) {
            if (this.mCurrentState == 2 || this.mCurrentState == 5) {
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29780g, this.f36632aq + C10724x.m35987d(this.f36631ap));
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer startWindowFullscreen(Context context, boolean z, boolean z2) {
        VideoPlayer videoPlayer = (VideoPlayer) super.startWindowFullscreen(context, z, z2);
        videoPlayer.f36701cF = this.f36701cF;
        videoPlayer.f36624ai = this.f36624ai;
        videoPlayer.f36666bX = this.f36666bX;
        videoPlayer.f36739m.setText(this.f36739m.getText());
        videoPlayer.f36628am = this.f36628am;
        videoPlayer.f36667bY = this.f36667bY;
        videoPlayer.mStatusBar = false;
        videoPlayer.setClarity(this.f36666bX, this.f36624ai);
        videoPlayer.f36632aq = this.f36632aq;
        videoPlayer.f36705cJ = this.f36705cJ;
        videoPlayer.f36631ap = this.f36631ap;
        videoPlayer.f36634as = this.f36634as;
        videoPlayer.f36655bM = this.f36655bM;
        videoPlayer.f36656bN = this.f36656bN;
        videoPlayer.f36658bP = this.f36658bP;
        videoPlayer.f36657bO = this.f36657bO;
        videoPlayer.f36623ah = this.f36623ah;
        videoPlayer.f36585T = this.f36585T;
        videoPlayer.f36629an = this.f36629an;
        videoPlayer.f36617ab = this.f36617ab;
        videoPlayer.f36618ac = this.f36618ac;
        videoPlayer.f36619ad = this.f36619ad;
        videoPlayer.f36620ae = this.f36620ae;
        videoPlayer.f36621af = this.f36621af;
        videoPlayer.f36616aa = this.f36616aa;
        videoPlayer.f36688bt = this.f36688bt;
        videoPlayer.f36601aL = this.f36601aL;
        videoPlayer.f36599aJ = this.f36599aJ;
        videoPlayer.f36749w = this.f36749w;
        videoPlayer.f36648bF = this.f36648bF;
        videoPlayer.f36724cu = this.f36724cu;
        videoPlayer.f36721cr = this.f36721cr;
        videoPlayer.f36722cs = this.f36722cs;
        videoPlayer.f36723ct = this.f36723ct;
        videoPlayer.f36725cv = this.f36725cv;
        videoPlayer.m35782g();
        videoPlayer.m35785f();
        videoPlayer.setStateAndUi(getCurrentState());
        videoPlayer.f36637av = this.f36637av;
        videoPlayer.f36637av = true;
        videoPlayer.f36750x = this.f36750x;
        f36563P = f36563P;
        videoPlayer.f36716cm = this.f36716cm;
        videoPlayer.f36615aZ = this.f36615aZ;
        videoPlayer.f36611aV = this.f36611aV;
        videoPlayer.f36600aK = this.f36600aK;
        videoPlayer.f36636au = this.f36636au;
        videoPlayer.f36610aU = this.f36610aU;
        videoPlayer.f36639ax = this.f36639ax;
        videoPlayer.f36679bk = this.f36679bk;
        if (this.mCurrentState == 6) {
            ((ImageView) videoPlayer.mStartButton).setImageResource(C8607R.C8609drawable.video_click_pause_selector);
            m35870a(60, videoPlayer.f36752z);
            videoPlayer.f36567A.setTextSize(18.0f);
            videoPlayer.mThumbImageView = this.mThumbImageView;
            videoPlayer.f36640ay = this.f36640ay;
        }
        if (videoPlayer.mCurrentState == 6) {
            videoPlayer.f36751y.setVisibility(0);
        }
        videoPlayer.f36640ay = this.f36640ay;
        videoPlayer.mThumbImageViewLayout.removeAllViews();
        videoPlayer.f36596aG = this.f36596aG;
        videoPlayer.f36597aH = this.f36597aH;
        videoPlayer.f36671bc = this.f36671bc;
        videoPlayer.f36589a = this.f36589a;
        videoPlayer.f36720cq = this.f36720cq;
        videoPlayer.f36726cw = this.f36726cw;
        videoPlayer.f36728cy = this.f36728cy;
        videoPlayer.f36647bE = this.f36647bE;
        videoPlayer.f36727cx = this.f36727cx;
        this.f36638aw = videoPlayer;
        this.f36638aw.getTitleTextView().setText(this.f36638aw.f36631ap);
        VideoPlayer videoPlayer2 = this.f36638aw;
        if (!(videoPlayer2 == null || videoPlayer2.f36669ba == null || TextUtils.isEmpty(videoPlayer2.f36615aZ) || this.mContext == null)) {
            this.f36638aw.f36669ba.setVisibility(0);
            VideoPlayer videoPlayer3 = this.f36638aw;
            C8930b.m41335b(videoPlayer3.f36669ba, videoPlayer3.f36615aZ, (RequestOptions) null);
            m35873a(100, 40, 88, 20, this.f36638aw.f36669ba);
        }
        VideoPlayer videoPlayer4 = this.f36638aw;
        videoPlayer4.f36570D = this.f36570D;
        ViewGroup viewGroup = (ViewGroup) videoPlayer4.f36570D.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.f36638aw.f36570D.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f36638aw.mThumbImageViewLayout.addView(this.f36638aw.f36570D);
        if (this.f36638aw.mCurrentState == 6) {
            this.f36638aw.mThumbImageViewLayout.setVisibility(0);
        }
        this.f36638aw.f36568B.setVisibility(0);
        this.f36638aw.f36572F.setVisibility(0);
        this.f36638aw.f36569C.setVisibility(8);
        VideoPlayer videoPlayer5 = this.f36638aw;
        if (!videoPlayer5.f36639ax && videoPlayer5.f36679bk && !getCurrentPlayer().isAutoFullWithSize()) {
            this.f36638aw.f36675bg.setVisibility(0);
        }
        this.f36638aw.getTitleTextView().setVisibility(0);
        this.f36638aw.f36574H.setVisibility(8);
        this.f36638aw.dismissTouchSeekProgressDialog();
        dismissTouchSeekProgressDialog();
        VideoPlayer videoPlayer6 = this.f36638aw;
        videoPlayer6.f36715cl = this.f36715cl;
        videoPlayer6.f36595aF = this.f36595aF;
        if (videoPlayer6.f36595aF) {
            m35868a(videoPlayer6.f36593aD, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
            m35868a(this.f36638aw.f36594aE, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
            m35868a(this.f36638aw.f36592aC, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
            this.f36638aw.f36591aB.setVisibility(0);
            VideoPlayer videoPlayer7 = this.f36638aw;
            C8930b.m41340a(videoPlayer7.f36593aD, videoPlayer7.f36715cl.getThumbnail(), new RequestOptions().centerCrop().placeholder(C8607R.C8609drawable.video_bg).error(C8607R.C8609drawable.video_bg));
            m35871a(this.f36681bm, this.f36682bn, this.f36685bq, this.f36638aw.f36591aB, true);
            m35871a(this.f36681bm, this.f36682bn, 24, this.f36638aw.f36592aC, false);
            m35872a(this.f36681bm, this.f36682bn, this.f36685bq - 2, this.f36638aw.f36593aD);
            this.f36638aw.f36592aC.setBackgroundDrawable(context.getResources().getDrawable(C8607R.C8609drawable.shape_stroke_white_corners10_solid_white));
        } else {
            videoPlayer6.f36591aB.setVisibility(8);
        }
        m35749w();
        if (getCurrentPlayer().isAutoFullWithSize()) {
            this.f36638aw.f36695c.setVisibility(8);
            this.f36638aw.f36731e.setVisibility(8);
            this.f36638aw.f36578L.setVisibility(8);
        }
        return this.f36638aw;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void resolveNormalVideoShow(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        super.resolveNormalVideoShow(view, viewGroup, gSYVideoPlayer);
        if (gSYVideoPlayer != null) {
            VideoPlayer videoPlayer = (VideoPlayer) gSYVideoPlayer;
            this.f36701cF = videoPlayer.f36701cF;
            this.f36624ai = videoPlayer.f36624ai;
            this.f36666bX = videoPlayer.f36666bX;
            this.f36739m.setText(videoPlayer.f36739m.getText());
            this.f36628am = videoPlayer.f36628am;
            this.f36632aq = videoPlayer.f36632aq;
            this.f36705cJ = videoPlayer.f36705cJ;
            this.f36631ap = videoPlayer.f36631ap;
            this.f36634as = videoPlayer.f36634as;
            this.f36655bM = videoPlayer.f36655bM;
            this.f36656bN = videoPlayer.f36656bN;
            this.f36658bP = videoPlayer.f36658bP;
            this.f36657bO = videoPlayer.f36657bO;
            this.f36623ah = videoPlayer.f36623ah;
            this.f36629an = videoPlayer.f36629an;
            this.f36617ab = videoPlayer.f36617ab;
            this.f36618ac = videoPlayer.f36618ac;
            this.f36619ad = videoPlayer.f36619ad;
            this.f36620ae = videoPlayer.f36620ae;
            this.f36621af = videoPlayer.f36621af;
            this.f36616aa = videoPlayer.f36616aa;
            this.f36585T = videoPlayer.f36585T;
            this.f36748v = videoPlayer.f36748v;
            f36563P = f36563P;
            this.f36749w = videoPlayer.f36749w;
            this.f36637av = videoPlayer.f36637av;
            this.f36637av = false;
            this.f36750x = videoPlayer.f36750x;
            this.f36688bt = videoPlayer.f36688bt;
            this.f36615aZ = videoPlayer.f36615aZ;
            C8930b.m41335b(this.f36669ba, this.f36615aZ, (RequestOptions) null);
            m35873a(100, 20, 16, 0, this.f36669ba);
            this.f36716cm = videoPlayer.f36716cm;
            this.f36600aK = videoPlayer.f36600aK;
            this.f36636au = videoPlayer.f36636au;
            this.f36601aL = videoPlayer.f36601aL;
            this.f36599aJ = videoPlayer.f36599aJ;
            this.f36648bF = videoPlayer.f36648bF;
            this.f36724cu = videoPlayer.f36724cu;
            this.f36721cr = videoPlayer.f36721cr;
            this.f36722cs = videoPlayer.f36722cs;
            this.f36723ct = videoPlayer.f36723ct;
            this.f36725cv = videoPlayer.f36725cv;
            this.f36610aU = videoPlayer.f36610aU;
            this.f36611aV = videoPlayer.f36611aV;
            m35782g();
            m35785f();
            setStateAndUi(getCurrentState());
            m35865a(videoPlayer.f36668bZ);
            m35865a(videoPlayer.f36708cb);
            m35865a(videoPlayer.f36709cc);
            m35865a(videoPlayer.f36710cd);
            m35865a(videoPlayer.f36711ce);
            this.f36639ax = videoPlayer.f36639ax;
            this.f36679bk = videoPlayer.f36679bk;
            this.f36570D = videoPlayer.f36570D;
            this.f36570D.setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (this.mCurrentState == 6) {
                ImageView imageView = (ImageView) this.mStartButton;
                imageView.setImageResource(C8607R.C8609drawable.video_click_pause_selector);
                imageView.setVisibility(8);
            }
            m35870a(46, this.f36752z);
            this.f36567A.setTextSize(12.0f);
            if (this.mCurrentState == 6) {
                this.f36751y.setVisibility(0);
                ((ImageView) this.mStartButton).setVisibility(8);
            }
            this.f36748v.setVisibility(8);
            this.f36572F.setVisibility(8);
            this.f36749w.setVisibility(0);
            getTitleTextView().setVisibility(8);
            this.f36574H.setVisibility(0);
            videoPlayer.dismissTouchSeekProgressDialog();
            dismissTouchSeekProgressDialog();
            this.f36596aG = videoPlayer.f36596aG;
            this.f36720cq = videoPlayer.f36720cq;
            this.f36726cw = videoPlayer.f36726cw;
            this.f36728cy = videoPlayer.f36728cy;
            this.f36727cx = videoPlayer.f36727cx;
            this.f36647bE = videoPlayer.f36647bE;
            this.f36597aH = videoPlayer.f36597aH;
            this.f36595aF = videoPlayer.f36595aF;
            this.f36715cl = videoPlayer.f36715cl;
            if (this.f36595aF) {
                m35871a(this.f36683bo, this.f36684bp, this.f36686br, this.f36591aB, true);
                m35871a(this.f36683bo, this.f36684bp, 8, this.f36592aC, false);
                m35872a(this.f36683bo, this.f36684bp, this.f36686br - 2, this.f36593aD);
                this.f36592aC.setBackgroundDrawable(getResources().getDrawable(C8607R.C8609drawable.shape_stroke_white_corners10_solid_white));
                m35868a(this.f36593aD, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
                m35868a(this.f36594aE, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
                m35868a(this.f36592aC, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
                this.f36591aB.setVisibility(0);
                C8930b.m41340a(this.f36593aD, this.f36715cl.getThumbnail(), new RequestOptions().centerCrop().placeholder(C8607R.C8609drawable.video_bg).error(C8607R.C8609drawable.video_bg));
            } else {
                this.f36591aB.setVisibility(8);
            }
            this.f36671bc = videoPlayer.f36671bc;
            this.f36589a = videoPlayer.f36589a;
            m35749w();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToCompleteShow() {
        VideoPlayer videoPlayer;
        super.changeUiToCompleteShow();
        if (this.f36570D != null && (videoPlayer = this.f36638aw) != null) {
            videoPlayer.getThumbImageViewLayout().setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null && videoPlayer.getThumbImageViewLayout().getVisibility() == 0) {
            this.f36638aw.getThumbImageViewLayout().setVisibility(8);
        }
        updateStartImage();
    }

    /* renamed from: f */
    public void m35785f() {
        if (this.f36628am) {
            this.f36732f.setImageResource(C8607R.C8609drawable.video_voice_icon_close);
            this.f36733g.setImageResource(C8607R.C8609drawable.video_voice_icon_close);
            return;
        }
        this.f36732f.setImageResource(C8607R.C8609drawable.video_voice_icon_open);
        this.f36733g.setImageResource(C8607R.C8609drawable.video_voice_icon_open);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void onConfigurationChanged(Activity activity, Configuration configuration, OrientationUtils orientationUtils, boolean z, boolean z2) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation != 2) {
            if (isIfCurrentIsFullscreen()) {
                backFromFull(activity);
            }
            if (orientationUtils != null) {
                orientationUtils.setEnable(true);
            }
        } else if (!isIfCurrentIsFullscreen()) {
            startWindowFullscreen(activity, z, z2);
        }
        m35789d(true);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void updateStartImage() {
        if (this.mStartButton instanceof ImageView) {
            ImageView imageView = (ImageView) this.mStartButton;
            if (this.mCurrentState == 2) {
                imageView.setVisibility(0);
                imageView.setImageResource(C8607R.C8609drawable.video_click_pause_selector);
                this.f36730d.setImageResource(C8607R.C8609drawable.video_stop_icon);
            } else if (this.mCurrentState == 7) {
                if (!this.f36600aK) {
                    imageView.setVisibility(0);
                    if (this.f36639ax) {
                        this.f36573G.setImageResource(C8607R.C8609drawable.video_play_pressed);
                        imageView.setImageResource(C8607R.C8609drawable.video_play_pressed);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.video_play_normal);
                        this.f36573G.setImageResource(C8607R.C8609drawable.video_play_normal);
                    }
                }
                this.f36730d.setImageResource(C8607R.C8609drawable.video_play_icon);
            } else {
                if (!this.f36600aK) {
                    imageView.setVisibility(0);
                    if (this.f36639ax) {
                        imageView.setImageResource(C8607R.C8609drawable.video_play_pressed);
                        this.f36573G.setImageResource(C8607R.C8609drawable.video_play_pressed);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.video_play_normal);
                        this.f36573G.setImageResource(C8607R.C8609drawable.video_play_normal);
                    }
                }
                this.f36730d.setImageResource(C8607R.C8609drawable.video_play_icon);
            }
        }
    }

    /* renamed from: g */
    public void m35782g() {
        if (isIfCurrentIsFullscreen()) {
            this.f36695c.setVisibility(8);
            this.f36731e.setVisibility(8);
            this.f36741o.setVisibility(8);
            this.f36678bj.setVisibility(0);
            this.f36676bh.setVisibility(8);
            this.f36578L.setVisibility(0);
            m35783f(true);
            this.f36738l.setVisibility(0);
            this.f36739m.setVisibility(0);
            this.mLockScreen.setVisibility(0);
            return;
        }
        this.f36695c.setVisibility(8);
        this.f36731e.setVisibility(8);
        this.f36578L.setVisibility(8);
        this.f36741o.setVisibility(0);
        this.f36678bj.setVisibility(8);
        this.f36676bh.setVisibility(this.f36705cJ ? 8 : 0);
        m35783f(false);
        this.f36738l.setVisibility(8);
        this.f36739m.setVisibility(8);
        this.mLockScreen.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void onClickUiToggle() {
        super.onClickUiToggle();
        if (!isIfCurrentIsFullscreen()) {
            if (this.mBottomContainer.getVisibility() == 0) {
                this.f36741o.setVisibility(0);
                this.f36677bi.setVisibility(0);
                return;
            }
            this.f36741o.setVisibility(8);
            this.f36677bi.setVisibility(8);
        } else if (this.mBottomContainer == null) {
        } else {
            if (this.mBottomContainer.getVisibility() == 0) {
                m35783f(true);
                this.f36677bi.setVisibility(0);
                return;
            }
            m35783f(false);
            this.f36677bi.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void hideAllWidget() {
        super.hideAllWidget();
        setViewShowState(this.mLockScreen, 8);
        this.f36741o.setVisibility(8);
        m35783f(false);
        this.f36677bi.setVisibility(8);
        m35899O();
    }

    /* renamed from: d */
    private void m35789d(boolean z) {
        if (z) {
            m35865a(this.f36668bZ);
            m35865a(this.f36708cb);
            m35865a(this.f36709cc);
            m35865a(this.f36710cd);
            m35865a(this.f36711ce);
        }
    }

    /* renamed from: a */
    private void m35865a(PopupWindow popupWindow) {
        if (popupWindow != null && popupWindow.isShowing()) {
            popupWindow.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m35899O() {
        m35789d(false);
    }

    public void setEncryKey(int i) {
        this.f36629an = i;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C11664c(1, "httpreadbytemask", this.f36629an));
        C11665e.m33031a().m33073a(arrayList);
    }

    public void setClarity(final ArrayList<SwitchVideoModel> arrayList, int i) {
        this.f36712cf = arrayList;
        C10833i.m35640a("0defaultClarityIndex=" + i + ",claritiesList=" + arrayList.size());
        if (arrayList != null && arrayList.size() >= 1) {
            if (i >= arrayList.size()) {
                i = 0;
            }
            this.f36666bX = arrayList;
            this.f36667bY = i;
            ArrayList arrayList2 = new ArrayList();
            if (this.f36666bX.size() >= 1) {
                C10833i.m35640a("1defaultClarityIndex=" + i);
                if (!this.f36666bX.get(0).isAuto()) {
                    C10833i.m35640a("2defaultClarityIndex=" + i + ",clarities.get(0).getName()=" + this.f36666bX.get(0).getName());
                    SwitchVideoModel switchVideoModel = this.f36666bX.get(i);
                    this.f36666bX.add(0, new SwitchVideoModel(true, switchVideoModel.getVideoClarity(), switchVideoModel.getUrlHost(), switchVideoModel.getUrlPath()));
                }
            }
            arrayList2.addAll(this.f36666bX);
            this.f36739m.setText(this.f36666bX.get(i).getName());
            this.f36707ca = arrayList.get(i).isAuto();
            if (this.f36668bZ == null) {
                this.f36668bZ = new View$OnClickListenerC10809a(this.mContext);
                this.f36668bZ.setOnClarityCheckedListener(new AbstractC10823d() { // from class: com.one.cucumber.video.VideoPlayer.38
                    @Override // com.one.cucumber.video.AbstractC10823d
                    /* renamed from: a */
                    public void mo35682a(SwitchVideoModel switchVideoModel2) {
                        VideoPlayer.this.m35846a(arrayList, switchVideoModel2);
                    }

                    @Override // com.one.cucumber.video.AbstractC10823d
                    /* renamed from: a */
                    public void mo35683a() {
                        VideoPlayer.this.m35899O();
                    }
                });
            }
            this.f36668bZ.m35730a(arrayList2, i);
            m35893R();
            View$OnClickListenerC10830h hVar = this.f36709cc;
            if (hVar != null) {
                hVar.m35650a(arrayList2, i);
            }
            if (!isIfCurrentIsFullscreen()) {
                String str = this.f36666bX.get(i).getUrlHost() + this.f36666bX.get(i).getUrlPath();
                C10833i.m35640a("defaultClarityIndex==============" + i);
                C10833i.m35640a("真实播放地址=" + str);
                m35847a(str, i);
            }
        }
    }

    /* renamed from: a */
    private void m35847a(String str, int i) {
        C10833i.m35640a("setProxyUrl playOriginUrl " + str);
        C4462i b = C10820a.m35685b(getContext().getApplicationContext());
        b.m55682a(C10820a.m35686b(), str);
        C10820a.m35686b().m35687a(b);
        this.f36582Q = b.m55678a(str);
        C10833i.m35640a("setProxyUrl proxyUrl " + this.f36582Q);
        setUp(this.f36582Q, this.mCache, this.mCachePath, this.f36631ap);
        ((VideoPlayer) getCurrentPlayer()).f36739m.setText(this.f36666bX.get(i).getName());
        this.f36624ai = i;
        setMultipleCkaritiy(b);
    }

    public void setMultipleCkaritiy(final C4462i iVar) {
        if (this.f36707ca && C8614a.f27782b) {
            int i = this.f36667bY;
            postDelayed(new Runnable() { // from class: com.one.cucumber.video.-$$Lambda$VideoPlayer$tjBYCr6pzZSip5Y_vmc4lDEImyY
                @Override // java.lang.Runnable
                public final void run() {
                    VideoPlayer.this.m35864a(iVar);
                }
            }, 6000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m35864a(C4462i iVar) {
        if (this.f36666bX.size() > 1) {
            UserInfoBean l = C10633an.m36595a().m36558l();
            int i = 0;
            if (l != null) {
                i = l.getIsExpired();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<SwitchVideoModel> it2 = this.f36666bX.iterator();
            while (it2.hasNext()) {
                SwitchVideoModel next = it2.next();
                if (VideoClarity.TYPE_1080P.getType() != next.getType() || i == 1) {
                    C4401a aVar = new C4401a();
                    aVar.m55940c(next.getUrlHost() + next.getUrlPath());
                    aVar.m55942b(next.getName());
                    aVar.m55946a(next.getType());
                    arrayList.add(aVar);
                }
            }
            iVar.m55672a(arrayList, this.f36667bY, new C1077239());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.video.VideoPlayer$39 */
    /* loaded from: classes4.dex */
    public class C1077239 implements AbstractC4471m {
        C1077239() {
        }

        @Override // com.danikula.videocache.AbstractC4471m
        /* renamed from: a */
        public void mo35740a(final String str) {
            VideoPlayer.this.post(new Runnable() { // from class: com.one.cucumber.video.-$$Lambda$VideoPlayer$39$M7-cXCgLxTv264F_AuEsOrCagE8
                @Override // java.lang.Runnable
                public final void run() {
                    VideoPlayer.C1077239.this.m35739b(str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m35739b(String str) {
            C10650ay.m36470a((Activity) VideoPlayer.this.getContext(), "切换清晰度为:" + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35844a(boolean z, File file, String str) {
        if (this.f36673be != null) {
            this.mCache = z;
            this.mCachePath = file;
            this.mOriginUrl = str;
            this.mUrl = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void clickStartIcon() {
        C8967c.m41225a(C8987b.C9023i.C9024a.f29733a);
        getGSYVideoManager().setCurrentPlayPostion(getPlayPosition());
        this.f36585T = TextUtils.isEmpty(this.mOriginUrl);
        super.clickStartIcon();
        if (!this.mHadPlay) {
            this.f36619ad = System.currentTimeMillis();
        }
        this.f36713cj = 0;
        this.f36746t = System.currentTimeMillis();
    }

    /* renamed from: h */
    public void m35779h() {
        this.f36750x = true;
        this.f36738l.setVisibility(0);
        this.f36739m.setVisibility(8);
        this.f36734h.setVisibility(8);
        this.mFullscreenButton.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        AbstractC10556h hVar;
        super.setStateAndUi(i);
        m35874a(i);
        if (this.mCurrentState == 7 && this.f36713cj >= C12050n.m31514b() - 1) {
            this.mStartButton.setVisibility(8);
            this.mTopContainer.setVisibility(0);
            if (!this.f36750x) {
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29776c, this.f36632aq + C10724x.m35987d(this.f36631ap));
                AbstractC10556h hVar2 = this.f36717cn;
                if (hVar2 != null) {
                    hVar2.refreshAction(true);
                }
                this.f36742p.setVisibility(0);
                if (this.f36718co != null) {
                    this.f36718co.mo36847a(new C10553e(this.f36632aq, this.f36633ar, this.f36582Q, this.f36583R, this.f36584S));
                }
            }
        }
        if (this.mCurrentState == 1 || this.mCurrentState == 3) {
            if (this.f36585T) {
                this.f36743q.setText(C8607R.string.buffer_wait_data);
                AbstractC10556h hVar3 = this.f36575I;
                if (hVar3 != null) {
                    hVar3.refreshAction(false);
                }
            } else {
                if (!this.f36587V) {
                    this.f36743q.setText(C8607R.string.buffer_wait);
                }
                this.f36744r.setVisibility(0);
            }
            this.f36588W = false;
            if (this.mCurrentState == 1) {
                setViewShowState(this.mTopContainer, 0);
                setViewShowState(this.f36598aI, 0);
                this.f36576J.setVisibility(0);
            }
            this.f36743q.setVisibility(0);
        } else if (this.f36713cj >= C12050n.m31514b() - 1 || this.mCurrentState != 7) {
            this.f36588W = true;
            if (!this.f36587V) {
                setViewShowState(this.f36598aI, 4);
                this.f36576J.setVisibility(4);
                this.f36743q.setVisibility(8);
            }
            this.f36744r.setVisibility(8);
        } else {
            return;
        }
        if (this.mCurrentState == 3) {
            this.f36745s.setVisibility(0);
        } else {
            this.f36745s.setVisibility(8);
        }
        if (this.mCurrentState == 5 && this.f36639ax && (hVar = this.f36577K) != null) {
            hVar.refreshAction(true);
        }
        if (this.mCurrentState != 6) {
            this.f36751y.setVisibility(8);
            VideoPlayer videoPlayer = this.f36638aw;
            if (videoPlayer != null) {
                videoPlayer.mThumbImageViewLayout.setVisibility(8);
            }
        } else if (this.f36581O) {
            m35897P();
            this.f36581O = false;
        } else {
            this.f36751y.setVisibility(0);
            ((ImageView) this.mStartButton).setVisibility(8);
            VideoPlayer videoPlayer2 = this.f36638aw;
            if (videoPlayer2 != null) {
                videoPlayer2.mThumbImageViewLayout.setVisibility(0);
                this.mThumbImageViewLayout.setVisibility(0);
            }
        }
    }

    /* renamed from: i */
    public void m35777i() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("正在缓冲...加载过慢？提交反馈");
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.one.cucumber.video.VideoPlayer.40
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                if (VideoPlayer.this.f36589a != null) {
                    C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29779f, VideoPlayer.this.f36632aq + C10724x.m35987d(VideoPlayer.this.f36631ap));
                    VideoPlayer.this.f36589a.mo35459a(Integer.valueOf(VideoPlayer.this.f36632aq), VideoPlayer.this.f36633ar);
                }
            }
        }, 12, 16, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ffffff")), 12, 16, 33);
        spannableStringBuilder.setSpan(new UnderlineSpan(), 12, 16, 33);
        this.f36743q.setText(spannableStringBuilder);
        this.f36743q.setMovementMethod(LinkMovementMethod.getInstance());
        this.f36743q.setVisibility(0);
        C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29778e, this.f36632aq + C10724x.m35987d(this.f36631ap));
    }

    /* renamed from: j */
    public void m35775j() {
        if (!this.f36587V) {
            this.f36743q.setText(C8607R.string.buffer_wait);
        }
    }

    public TextView getSpeedView() {
        return this.f36744r;
    }

    public void setFeedbackListener(AbstractC10557i iVar) {
        this.f36589a = iVar;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onError(int i, int i2) {
        super.onError(i, i2);
        C10833i.m35640a("VideoPlayer,onError,retryStaus=" + this.f36713cj + ",mIsAdVideo=" + this.f36581O);
        this.f36583R = i;
        this.f36584S = i2;
        if (this.f36581O) {
            m35897P();
            this.f36581O = false;
            return;
        }
        C10833i.m35640a("VideoPlayer,onError1,retryStaus=" + this.f36713cj);
        if (this.f36717cn != null) {
            C10833i.m35640a("VideoPlayer,onError,mErrorStateHideAdPlayer,retryStaus=" + this.f36713cj);
            this.f36717cn.refreshAction(true);
        }
        C10833i.m35640a("VideoPlayer,onError1,mErrorStateHideAdPlayer,retryStaus=" + this.f36713cj + ",WTSecretPublic.getVideoPlayerListSize()=" + C12050n.m31514b());
        if (this.f36713cj <= C12050n.m31514b() - 1) {
            m35773k();
            this.f36713cj++;
            return;
        }
        if (this.mVideoAllCallBack != null) {
            C10833i.m35640a("VideoPlayer,onError3,retryStaus=" + this.f36713cj);
            ((AbstractC10819c) this.mVideoAllCallBack).mo35494a(i, i2);
        }
        this.f36713cj = C12050n.m31514b();
        if (this.mCurrentState == 6) {
            C10833i.m35640a("VideoPlayer,CURRENT_STATE_AUTO_COMPLETE,,error");
            C10833i.m35640a("VideoPlayer,onError2,retryStaus=" + this.f36713cj);
            this.f36751y.setVisibility(0);
            ((ImageView) this.mStartButton).setVisibility(8);
            VideoPlayer videoPlayer = this.f36638aw;
            if (videoPlayer != null) {
                videoPlayer.mThumbImageViewLayout.setVisibility(0);
                this.mThumbImageViewLayout.setVisibility(0);
                return;
            }
            return;
        }
        this.f36751y.setVisibility(8);
        VideoPlayer videoPlayer2 = this.f36638aw;
        if (videoPlayer2 != null) {
            videoPlayer2.mThumbImageViewLayout.setVisibility(8);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onAutoCompletion() {
        C10833i.m35640a("onAutoCompletion,观看至" + getCurrentPlayer().getCurrentPositionWhenPlaying() + "%");
        super.onAutoCompletion();
        m35907K();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onInfo(int i, int i2) {
        super.onInfo(i, i2);
        if (m35810b(i)) {
            m35903M();
            setViewShowState(this.f36598aI, 4);
        }
        if (this.mVideoAllCallBack != null) {
            ((AbstractC10819c) this.mVideoAllCallBack).mo35474a(this.mOriginUrl, Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onCompletion() {
        super.onCompletion();
        if (this.mVideoAllCallBack != null) {
            ((AbstractC10819c) this.mVideoAllCallBack).mo35469b(this.mOriginUrl, new Object[0]);
        }
        m35907K();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void showWifiDialog() {
        super.showWifiDialog();
    }

    /* renamed from: k */
    public void m35773k() {
        String urlPath;
        C10833i.m35640a("retryStaus=" + this.f36713cj + ",getRetryMax=" + C12050n.m31514b());
        this.f36642b = true;
        int i = this.f36713cj % 2;
        if (i == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            for (int i2 = 0; i2 < this.f36666bX.size(); i2++) {
                SwitchVideoModel switchVideoModel = this.f36666bX.get(i2);
                switchVideoModel.setUrlPath(switchVideoModel.getUrlPath() + "?time=" + currentTimeMillis);
                this.f36666bX.set(i2, switchVideoModel);
            }
        } else if (i == 1) {
            ArrayList<SwitchVideoModel> arrayList = this.f36666bX;
            int a = C10700h.m36195a().m36194a((arrayList == null || arrayList.size() <= 0 || (urlPath = this.f36666bX.get(0).getUrlPath()) == null) ? 1 : C10700h.m36195a().m36189a(urlPath));
            C12050n.m31511d(a);
            for (int i3 = 0; i3 < this.f36666bX.size(); i3++) {
                SwitchVideoModel switchVideoModel2 = this.f36666bX.get(i3);
                String urlPath2 = switchVideoModel2.getUrlPath();
                if (urlPath2.contains("?")) {
                    switchVideoModel2.setUrlPath(urlPath2.substring(0, urlPath2.indexOf("?")));
                }
                switchVideoModel2.setUrlHost(C8915i.m41417a(a));
                this.f36666bX.set(i3, switchVideoModel2);
            }
        }
        this.f36598aI.setProgress(0.5f);
        onVideoPause();
        final long j = this.mCurrentPosition;
        getGSYVideoManager().releaseMediaPlayer();
        cancelProgressTimer();
        hideAllWidget();
        ArrayList<SwitchVideoModel> arrayList2 = this.f36666bX;
        if (arrayList2 != null && arrayList2.size() > 0 && this.f36624ai <= this.f36666bX.size() - 1) {
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.video.VideoPlayer.41
                @Override // java.lang.Runnable
                public void run() {
                    String str = ((SwitchVideoModel) VideoPlayer.this.f36666bX.get(0)).getUrlHost() + ((SwitchVideoModel) VideoPlayer.this.f36666bX.get(0)).getUrlPath();
                    C4462i b = C10820a.m35685b(VideoPlayer.this.getContext().getApplicationContext());
                    b.m55682a(C10820a.m35686b(), str);
                    C10820a.m35686b().m35687a(b);
                    String a2 = b.m55678a(str);
                    VideoPlayer videoPlayer = VideoPlayer.this;
                    videoPlayer.setUp(a2, videoPlayer.mCache, VideoPlayer.this.mCachePath, VideoPlayer.this.mTitle);
                    if (VideoPlayer.this.getPlayPosition() == VideoPlayer.this.getGSYVideoManager().getCurrentPlayPostion()) {
                        VideoPlayer.this.setSeekOnStart(j);
                        VideoPlayer.this.startPlayLogic();
                        VideoPlayer videoPlayer2 = VideoPlayer.this;
                        videoPlayer2.setEncryKey(videoPlayer2.f36629an);
                        VideoPlayer.this.cancelProgressTimer();
                        VideoPlayer.this.hideAllWidget();
                    }
                }
            }, 500L);
            ArrayList<SwitchVideoModel> arrayList3 = this.f36666bX;
            if (arrayList3 != null && arrayList3.size() > 0) {
                this.f36739m.setText(this.f36666bX.get(this.f36624ai).getName());
            }
        }
    }

    public void setNetData(String str) {
        this.f36586U = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        int i;
        this.f36616aa++;
        if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
            if (isIfCurrentIsFullscreen()) {
                Debuger.printfLog("onClickSeekbarFullscreen");
                this.mVideoAllCallBack.mo33093l(this.mOriginUrl, this.mTitle, this);
            } else {
                Debuger.printfLog("onClickSeekbar");
                this.mVideoAllCallBack.mo33094k(this.mOriginUrl, this.mTitle, this);
            }
        }
        C10833i.m35640a("1onStopTrackingTouch");
        if (getGSYVideoManager() != null && this.mHadPlay) {
            try {
                int progress = seekBar.getProgress();
                C10833i.m35640a("2onStopTrackingTouch,process=" + progress);
                if (progress == 100) {
                    i = (progress * (getDuration() - 1)) / 100;
                } else {
                    i = (progress * getDuration()) / 100;
                    if (i < 10) {
                        getCurrentPlayer().seekTo(10L);
                        getCurrentPlayer().onVideoResume(true);
                        return;
                    }
                }
                getCurrentPlayer().seekTo(i);
                getCurrentPlayer().onVideoResume(true);
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29780g, this.f36632aq + C10724x.m35987d(this.f36631ap));
            } catch (Exception e) {
                Debuger.printfWarning(e.toString());
            }
        }
        if (this.f36701cF) {
            int i2 = this.f36702cG;
            if (i2 >= 0) {
                seekBar.setProgress(i2);
            }
            super.onStopTrackingTouch(seekBar);
            this.f36704cI = false;
            this.f36697cB.setVisibility(8);
            return;
        }
        super.onStopTrackingTouch(seekBar);
    }

    /* renamed from: a */
    public void m35874a(int i) {
        if (i == 2) {
            int i2 = this.f36617ab;
            if (i2 == 0 || i2 == 1 || i2 == 7) {
                this.f36620ae = System.currentTimeMillis() - this.f36619ad;
            } else if (i2 == 3 || i2 == 5) {
                this.f36621af = (this.f36621af + System.currentTimeMillis()) - this.f36618ac;
            }
        }
        this.f36618ac = System.currentTimeMillis();
        this.f36617ab = i;
    }

    /* renamed from: m */
    public void m35769m() {
        this.f36617ab = -1;
        this.f36618ac = 0L;
        this.f36619ad = 0L;
        this.f36620ae = 0L;
        this.f36621af = 0L;
        this.f36616aa = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToNormal() {
        int i = 0;
        setViewShowState(this.mTopContainer, 0);
        setViewShowState(this.mBottomContainer, 4);
        this.f36677bi.setVisibility(0);
        setViewShowState(this.mStartButton, 0);
        setViewShowState(this.f36598aI, 4);
        if (this.mCurrentState == 1) {
            this.f36576J.setVisibility(4);
        }
        if (!this.f36585T) {
            setViewShowState(this.mThumbImageViewLayout, 0);
        }
        setViewShowState(this.mBottomProgressBar, 4);
        ImageView imageView = this.mLockScreen;
        if (!this.mIfCurrentIsFullscreen || !this.mNeedLockFull) {
            i = 8;
        }
        setViewShowState(imageView, i);
        updateStartImage();
    }

    /* renamed from: n */
    public void m35767n() {
        this.f36585T = false;
        ArrayList<SwitchVideoModel> arrayList = this.f36666bX;
        if (arrayList != null && arrayList.size() != 0) {
            String str = this.f36666bX.get(0).getUrlHost() + this.f36666bX.get(0).getUrlPath();
            m35786e(true);
            C4462i b = C10820a.m35685b(getContext().getApplicationContext());
            b.m55682a(C10820a.m35686b(), str);
            C10820a.m35686b().m35687a(b);
            setUp(b.m55678a(str), false, this.mCachePath, this.mTitle);
            if (getPlayPosition() == getGSYVideoManager().getCurrentPlayPostion()) {
                setSeekOnStart(0L);
                startPlayLogic();
                cancelProgressTimer();
                hideAllWidget();
            }
        }
    }

    /* renamed from: o */
    public void m35765o() {
        clickStartIcon();
    }

    /* renamed from: p */
    public void m35763p() {
        if (this.mCurrentState == 5) {
            startAfterPrepared();
        }
    }

    public void setBackPlayerState(boolean z) {
        this.f36622ag = z;
    }

    public boolean getBackPlayerState() {
        return this.f36622ag;
    }

    /* renamed from: a */
    private void m35870a(int i, ImageView imageView) {
        float f = i;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C10714r.m36114a(f), (int) C10714r.m36114a(f));
        layoutParams.addRule(13);
        imageView.setLayoutParams(layoutParams);
    }

    public void setCoverImg(String str) {
        this.f36640ay = str;
        C8930b.m41335b(this.f36570D, str, (RequestOptions) null);
    }

    public void setIsLikePage() {
        this.f36639ax = true;
    }

    public void setPlayerHideViewListener(AbstractC10556h hVar) {
        this.f36575I = hVar;
        this.f36575I.refreshAction(true);
    }

    public void setHotPauseListener(AbstractC10556h hVar) {
        this.f36577K = hVar;
    }

    /* renamed from: a */
    public void m35862a(AbstractC10556h hVar) {
        if (TextUtils.isEmpty(this.f36586U)) {
            this.f36590aA.setText("流量播放");
        } else {
            String str = this.f36586U;
            String substring = str.substring(str.length() - 1);
            String str2 = this.f36586U;
            this.f36586U = str2.substring(0, str2.length() - 1);
            Float valueOf = Float.valueOf(Float.parseFloat(this.f36586U));
            TextView textView = this.f36590aA;
            textView.setText(Math.round(valueOf.floatValue()) + substring + "流量");
        }
        this.f36641az.setVisibility(0);
        this.f36714ck = hVar;
    }

    /* renamed from: a */
    private void m35872a(int i, int i2, int i3, ImageView imageView) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C10714r.m36114a(i), (int) C10714r.m36114a(i2));
        layoutParams.bottomMargin = i3;
        layoutParams.addRule(12);
        imageView.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    private void m35871a(int i, int i2, int i3, RelativeLayout relativeLayout, boolean z) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C10714r.m36114a(i), (int) C10714r.m36114a(i2));
        if (z) {
            layoutParams.bottomMargin = (int) C10714r.m36114a(i3);
            layoutParams.leftMargin = -((int) C10714r.m36114a(6.0f));
        } else {
            layoutParams.bottomMargin = (int) C10714r.m36114a(i3 / 2);
        }
        layoutParams.addRule(12);
        relativeLayout.setLayoutParams(layoutParams);
    }

    public void setShowAd(boolean z) {
        this.f36595aF = z;
        this.f36715cl = C10606a.m36737a(8);
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null) {
            videoPlayer.f36595aF = true;
            videoPlayer.f36715cl = this.f36715cl;
        }
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m35871a(this.f36683bo, this.f36684bp, this.f36686br, this.f36591aB, true);
            m35871a(this.f36683bo, this.f36684bp, 9, this.f36592aC, false);
            m35872a(this.f36683bo, this.f36684bp, this.f36686br - 2, this.f36593aD);
            this.f36592aC.setBackgroundDrawable(getResources().getDrawable(C8607R.C8609drawable.shape_stroke_white_corners10_solid_white));
            m35868a(this.f36593aD, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
            m35868a(this.f36594aE, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
            m35868a(this.f36592aC, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
            this.f36591aB.setVisibility(0);
            C8930b.m41340a(this.f36593aD, this.f36715cl.getThumbnail(), new RequestOptions().centerCrop().placeholder(C8607R.C8609drawable.video_bg).error(C8607R.C8609drawable.video_bg));
            return;
        }
        m35871a(this.f36681bm, this.f36682bn, this.f36685bq, this.f36638aw.f36591aB, true);
        m35871a(this.f36681bm, this.f36682bn, 24, this.f36638aw.f36592aC, false);
        m35872a(this.f36681bm, this.f36682bn, this.f36685bq - 2, this.f36638aw.f36593aD);
        this.f36638aw.f36592aC.setBackgroundDrawable(getResources().getDrawable(C8607R.C8609drawable.shape_stroke_white_corners10_solid_white));
        VideoPlayer videoPlayer2 = this.f36638aw;
        C8930b.m41340a(videoPlayer2.f36593aD, videoPlayer2.f36715cl.getThumbnail(), new RequestOptions().centerCrop().placeholder(C8607R.C8609drawable.video_bg).error(C8607R.C8609drawable.video_bg));
        m35868a(this.f36638aw.f36593aD, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
        m35868a(this.f36638aw.f36594aE, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
        m35868a(this.f36638aw.f36592aC, -((int) C10714r.m36109b()), 0.0f, 0.0f, 0.0f);
        this.f36638aw.f36591aB.setVisibility(0);
    }

    /* renamed from: q */
    public void m35761q() {
        this.f36595aF = false;
        this.f36591aB.setVisibility(8);
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null) {
            videoPlayer.f36591aB.setVisibility(8);
            this.f36638aw.f36595aF = false;
        }
    }

    /* renamed from: a */
    public void m35861a(AbstractC10556h hVar, AbstractC10556h hVar2) {
        this.f36596aG = hVar;
        this.f36597aH = hVar2;
    }

    public void setLikePageInit() {
        RelativeLayout relativeLayout;
        if (this.f36639ax) {
            this.f36742p.setVisibility(8);
            setViewShowState(this.f36598aI, 4);
            this.f36576J.setVisibility(4);
            this.f36743q.setVisibility(8);
            RelativeLayout relativeLayout2 = this.f36602aM;
            if (relativeLayout2 != null && relativeLayout2.getVisibility() == 0) {
                this.f36602aM.setVisibility(8);
            }
            VideoPlayer videoPlayer = this.f36638aw;
            if (!(videoPlayer == null || (relativeLayout = videoPlayer.f36602aM) == null || relativeLayout.getVisibility() != 0)) {
                this.f36638aw.f36602aM.setVisibility(8);
            }
            m35751v();
        }
    }

    /* renamed from: r */
    public void m35759r() {
        RelativeLayout relativeLayout = this.f36741o;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    public boolean getIsFullScreen() {
        return this.f36637av;
    }

    /* renamed from: a */
    public static void m35868a(View view, float f, float f2, float f3, float f4) {
        TranslateAnimation translateAnimation = new TranslateAnimation(f, f2, f3, f4);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        view.startAnimation(translateAnimation);
    }

    public String getCurrentUrl() {
        ArrayList<SwitchVideoModel> arrayList = this.f36666bX;
        return (arrayList == null || arrayList.size() <= 0) ? "" : this.f36666bX.get(this.f36624ai).getName();
    }

    public void setVideoVipFlagState(int i) {
        if (isIfCurrentIsFullscreen()) {
            VideoPlayer videoPlayer = this.f36638aw;
            if (videoPlayer != null) {
                videoPlayer.f36601aL = i;
                return;
            }
            return;
        }
        this.f36601aL = i;
    }

    /* renamed from: s */
    public void m35757s() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null) {
            this.f36599aJ = l.getIsExpired();
        }
    }

    /* renamed from: t */
    public void m35755t() {
        if (this.f36602aM.getVisibility() == 0) {
            this.f36602aM.setVisibility(8);
            this.f36600aK = false;
        }
    }

    /* renamed from: u */
    public void m35753u() {
        RelativeLayout relativeLayout;
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36607aR.setVisibility(0);
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null && (relativeLayout = videoPlayer.f36607aR) != null) {
            relativeLayout.setVisibility(0);
        }
    }

    /* renamed from: v */
    public void m35751v() {
        C10833i.m35640a("resetPlayer");
        RelativeLayout relativeLayout = this.f36613aX;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        this.f36751y.setVisibility(8);
        this.f36602aM.setVisibility(8);
        this.f36689bu.setVisibility(8);
        this.f36641az.setVisibility(8);
        this.f36643bA.setVisibility(8);
        this.f36649bG.setVisibility(8);
        this.f36652bJ.setVisibility(8);
        this.f36607aR.setVisibility(8);
        this.f36742p.setVisibility(8);
        this.f36600aK = false;
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null) {
            videoPlayer.f36600aK = false;
            RelativeLayout relativeLayout2 = videoPlayer.f36643bA;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
            RelativeLayout relativeLayout3 = this.f36638aw.f36751y;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(8);
            }
            RelativeLayout relativeLayout4 = this.f36638aw.f36602aM;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(8);
            }
            RelativeLayout relativeLayout5 = this.f36638aw.f36641az;
            if (relativeLayout5 != null) {
                relativeLayout5.setVisibility(8);
            }
            RelativeLayout relativeLayout6 = this.f36638aw.f36689bu;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(8);
            }
            RelativeLayout relativeLayout7 = this.f36638aw.f36607aR;
            if (relativeLayout7 != null) {
                relativeLayout7.setVisibility(8);
            }
            RelativeLayout relativeLayout8 = this.f36638aw.f36742p;
            if (relativeLayout8 != null) {
                relativeLayout8.setVisibility(8);
            }
            RelativeLayout relativeLayout9 = this.f36638aw.f36649bG;
            if (relativeLayout9 != null) {
                relativeLayout9.setVisibility(8);
            }
            RelativeLayout relativeLayout10 = this.f36638aw.f36652bJ;
            if (relativeLayout10 != null) {
                relativeLayout10.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01a7  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m35749w() {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.video.VideoPlayer.m35749w():void");
    }

    public void setmTimeoutListener(AbstractC10556h hVar) {
        this.f36610aU = hVar;
    }

    public void setUpdateUserInfoListener(AbstractC10556h hVar) {
        this.f36611aV = hVar;
    }

    public void setLocalRestartListener(AbstractC10556h hVar) {
        this.f36612aW = hVar;
    }

    /* renamed from: x */
    public void m35747x() {
        this.f36742p.setVisibility(8);
        long j = this.mCurrentPosition;
        getGSYVideoManager().releaseMediaPlayer();
        onVideoPause();
        cancelProgressTimer();
        hideAllWidget();
        m35751v();
    }

    public void setWaterMarkUrl(String str) {
        this.f36615aZ = str;
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            C8930b.m41335b(this.f36669ba, this.f36615aZ, (RequestOptions) null);
            return;
        }
        C8930b.m41335b(this.f36669ba, this.f36615aZ, (RequestOptions) null);
        m35873a(100, 40, 88, 20, this.f36669ba);
    }

    public void setRequestMovBorwse(AbstractC10556h hVar) {
        this.f36671bc = hVar;
    }

    /* renamed from: a */
    private void m35873a(int i, int i2, int i3, int i4, ImageView imageView) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C10714r.m36114a(i), (int) C10714r.m36114a(i2));
        layoutParams.topMargin = i3;
        layoutParams.rightMargin = i4;
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        imageView.setLayoutParams(layoutParams);
    }

    public void setADEndPlayerVideo(AbstractC10556h hVar) {
        this.f36670bb = hVar;
        this.f36581O = false;
    }

    /* renamed from: a */
    public void m35845a(boolean z) {
        this.f36581O = z;
        if (this.f36581O) {
            this.f36672bd.setVisibility(8);
            this.f36568B.setVisibility(8);
            this.f36572F.setVisibility(8);
            this.f36569C.setVisibility(8);
            this.f36571E.setVisibility(8);
            getCurrentPlayer().getFullscreenButton().setVisibility(8);
            this.f36730d.setVisibility(8);
            setViewShowState(this.mStartButton, 8);
            m35783f(false);
            this.f36732f.setVisibility(8);
            this.f36613aX.setVisibility(0);
            if (this.f36639ax) {
                this.f36614aY.setVisibility(8);
            }
            getTitleTextView().setVisibility(8);
            getBackButton().setVisibility(8);
            this.f36675bg.setVisibility(8);
            this.f36677bi.setVisibility(8);
            return;
        }
        this.f36672bd.setVisibility(0);
        this.f36569C.setVisibility(0);
        this.f36571E.setVisibility(0);
        getCurrentPlayer().getFullscreenButton().setVisibility(0);
        this.f36730d.setVisibility(8);
        setViewShowState(this.mStartButton, 0);
        if (getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m35783f(true);
        }
        this.f36613aX.setVisibility(8);
        if (!this.f36639ax) {
            this.f36732f.setVisibility(0);
            getTitleTextView().setVisibility(0);
            getBackButton().setVisibility(0);
        }
        if (!this.f36639ax && this.f36679bk && getCurrentPlayer().isIfCurrentIsFullscreen() && !getCurrentPlayer().isAutoFullWithSize()) {
            this.f36675bg.setVisibility(0);
        }
        this.f36677bi.setVisibility(0);
    }

    /* renamed from: y */
    public void m35745y() {
        VideoPlayer videoPlayer;
        if ((!this.f36750x || ((videoPlayer = this.f36638aw) != null && !videoPlayer.f36750x)) && !NetworkUtils.m60040b()) {
            C10650ay.m36468a(this.mContext, this.mContext.getResources().getString(C8607R.string.network_disconnnect), 1);
            return;
        }
        C10833i.m35640a("重试列表失败时需要判断的播放位置");
        getGSYVideoManager().setCurrentPlayPostion(getPlayPosition());
        if (TextUtils.isEmpty(this.mOriginUrl)) {
            this.f36585T = true;
        } else {
            this.f36585T = false;
        }
        C10833i.m35640a("smallPlayer,重试列表失败时需要判断的播放位置，waitData=" + this.f36585T + ",mOriginUrl=" + this.mOriginUrl);
        AdPlayer();
        if (!this.mHadPlay) {
            this.f36619ad = System.currentTimeMillis();
        }
        this.f36713cj = 0;
        this.f36746t = System.currentTimeMillis();
    }

    public void setIsReseatPlayerState(boolean z) {
        f36563P = z;
    }

    public boolean getIsReseatPlayerState() {
        return f36563P;
    }

    /* renamed from: e */
    private void m35786e(boolean z) {
        if (z) {
            setViewShowState(this.f36598aI, 0);
            this.f36576J.setVisibility(0);
            this.f36743q.setVisibility(0);
            return;
        }
        setViewShowState(this.mTopContainer, 8);
        setViewShowState(this.f36598aI, 8);
        this.f36576J.setVisibility(8);
    }

    /* renamed from: P */
    private void m35897P() {
        AbstractC10556h hVar;
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            AbstractC10556h hVar2 = this.f36670bb;
            if (hVar2 != null) {
                hVar2.refreshAction(true);
                return;
            }
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null && (hVar = videoPlayer.f36670bb) != null) {
            hVar.refreshAction(true);
        }
    }

    /* renamed from: z */
    public void m35743z() {
        RelativeLayout relativeLayout = this.f36613aX;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    public void setStartVRListener(AbstractC10556h hVar) {
        this.f36716cm = hVar;
    }

    public VideoPlayer getLandPlayer() {
        return this.f36638aw;
    }

    public void setIsVR(boolean z) {
        this.f36679bk = z;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public boolean setUpLazy(String str, boolean z, File file, Map<String, String> map, String str2) {
        return super.setUpLazy(str, z, file, map, str2);
    }

    public void setErrorStateListener(AbstractC10556h hVar) {
        this.f36717cn = hVar;
    }

    public void setVideoPlayErrorListener(AbstractC10554f fVar) {
        this.f36718co = fVar;
    }

    public void setVideoPlaySeekListener(AbstractC10555g gVar) {
        this.f36719cp = gVar;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public long getSeekOnStart() {
        return super.getSeekOnStart();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setSeekOnStart(long j) {
        super.setSeekOnStart(j);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onSeekComplete() {
        super.onSeekComplete();
        AbstractC10555g gVar = this.f36719cp;
        if (gVar != null) {
            gVar.mo36846a();
        }
    }

    public void setPayShowMovFlag(boolean z) {
        if (isIfCurrentIsFullscreen()) {
            VideoPlayer videoPlayer = this.f36638aw;
            if (videoPlayer != null) {
                videoPlayer.f36688bt = z;
                return;
            }
            return;
        }
        this.f36688bt = z;
    }

    public void setPayShowMovListener(AbstractC10556h hVar) {
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36720cq = hVar;
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null) {
            videoPlayer.f36720cq = hVar;
        }
    }

    public void setHotVideoFlag(boolean z) {
        if (isIfCurrentIsFullscreen()) {
            VideoPlayer videoPlayer = this.f36638aw;
            if (videoPlayer != null) {
                videoPlayer.f36648bF = z;
                return;
            }
            return;
        }
        this.f36648bF = z;
    }

    public void setIsFree(int i) {
        this.f36721cr = i;
        this.f36723ct = C8942a.m41301a();
    }

    public void setEndTime(String str) {
        this.f36722cs = str;
    }

    public void setHotVideoListener(AbstractC10556h hVar) {
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36724cu = hVar;
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null) {
            videoPlayer.f36724cu = hVar;
        }
    }

    public void setFreeVideoSharedListener(AbstractC10556h hVar) {
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36725cv = hVar;
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null) {
            videoPlayer.f36725cv = hVar;
        }
    }

    /* renamed from: A */
    public void m35927A() {
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            RelativeLayout relativeLayout = this.f36649bG;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
                C10833i.m35640a("隐藏1");
                this.f36648bF = false;
                this.f36600aK = false;
                setVideoVipFlagState(0);
                setPayShowMovFlag(false);
                return;
            }
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null && videoPlayer.f36649bG != null) {
            C10833i.m35640a("隐藏2");
            this.f36638aw.f36649bG.setVisibility(8);
            VideoPlayer videoPlayer2 = this.f36638aw;
            videoPlayer2.f36648bF = false;
            videoPlayer2.f36600aK = false;
            setVideoVipFlagState(0);
            setPayShowMovFlag(false);
        }
    }

    /* renamed from: B */
    public boolean m35925B() {
        return this.f36648bF;
    }

    /* renamed from: Q */
    private boolean m35895Q() {
        C10833i.m35640a("isCanWatchWholeVideo isNotBuyState() " + m35889T());
        C10833i.m35640a("isCanWatchWholeVideo isNotVipState() " + m35891S());
        C10833i.m35640a("isCanWatchWholeVideo isHotVideo() " + m35925B());
        C10833i.m35640a("isCanWatchWholeVideo isFreeVideoShared() " + m35887U());
        return !m35889T() && this.f36601aL == 0;
    }

    public void setVideoTvListener(AbstractC10556h hVar) {
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36726cw = hVar;
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null) {
            videoPlayer.f36726cw = hVar;
        } else if (this.f36750x) {
            this.f36726cw = hVar;
        }
    }

    /* renamed from: C */
    public void m35923C() {
        C10833i.m35640a("触发付费影片的刷新状态");
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null && l.getIsExpired() == 1) {
            C10833i.m35640a("触发付费影片的刷新状态");
            if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
                this.f36690bv.getPaint().setFlags(16);
                this.f36691bw.setText(getResources().getString(C8607R.string.txt_try_restart_show));
                this.f36692bx.setText(getResources().getString(C8607R.string.buy_movie));
            } else {
                this.f36638aw.f36690bv.getPaint().setFlags(16);
                this.f36638aw.f36691bw.setText(getResources().getString(C8607R.string.txt_try_restart_show));
                this.f36638aw.f36692bx.setText(getResources().getString(C8607R.string.buy_movie));
            }
        } else if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36690bv.getPaint().setFlags(0);
            this.f36691bw.setText(getResources().getString(C8607R.string.buy_movie));
            this.f36692bx.setText(getResources().getString(C8607R.string.txt_purchase_vip));
        } else {
            this.f36638aw.f36690bv.getPaint().setFlags(0);
            this.f36638aw.f36691bw.setText(getResources().getString(C8607R.string.buy_movie));
            this.f36638aw.f36692bx.setText(getResources().getString(C8607R.string.txt_purchase_vip));
        }
        setPayMovPrice();
    }

    public void setVideoDetail(VideoDetail videoDetail) {
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36727cx = videoDetail;
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null) {
            videoPlayer.f36727cx = videoDetail;
        }
    }

    public void setPayMovPrice() {
        TextView textView;
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            TextView textView2 = this.f36690bv;
            textView2.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35990c(this.f36727cx.getOrignalPrice()) + "", this.mContext.getResources().getString(C8607R.string.original_price)));
            TextView textView3 = this.f36693by;
            textView3.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35990c(this.f36727cx.getVipPrice()) + "", this.mContext.getResources().getString(C8607R.string.vip_discount_price)));
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null && (textView = videoPlayer.f36690bv) != null && videoPlayer.f36693by != null) {
            textView.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35990c(this.f36638aw.f36727cx.getOrignalPrice()) + "", this.mContext.getResources().getString(C8607R.string.original_price)));
            TextView textView4 = this.f36638aw.f36693by;
            textView4.setText(C10709n.m36136a(C10709n.f36361c, C10724x.m35990c(this.f36638aw.f36727cx.getVipPrice()) + "", this.mContext.getResources().getString(C8607R.string.vip_discount_price)));
        }
    }

    /* renamed from: D */
    public void m35921D() {
        ImageView imageView;
        this.f36689bu.setVisibility(8);
        ImageView imageView2 = this.f36694bz;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
            VideoPlayer videoPlayer = this.f36638aw;
            if (!(videoPlayer == null || (imageView = videoPlayer.f36694bz) == null)) {
                imageView.setVisibility(8);
            }
        }
        this.f36600aK = false;
        m35747x();
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.video.VideoPlayer.42
            @Override // java.lang.Runnable
            public void run() {
                VideoPlayer.this.m35761q();
                VideoPlayer.this.getCurrentPlayer().onVideoReset();
                if (VideoPlayer.this.f36596aG != null) {
                    VideoPlayer.this.f36596aG.refreshAction(0);
                }
                VideoPlayer.this.getCurrentPlayer().getStartButton().callOnClick();
            }
        }, 200L);
    }

    /* renamed from: E */
    public void m35919E() {
        if (!isIfCurrentIsFullscreen()) {
            C10833i.m35640a("只有切换影片时才触发重置是否付费影片状态----");
            this.f36688bt = false;
        } else if (this.f36638aw != null) {
            C10833i.m35640a("只有切换影片时才触发重置是否付费影片状态----");
            this.f36638aw.f36688bt = false;
        }
    }

    public void setConfigurationChanged(AbstractC10556h hVar) {
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36728cy = hVar;
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null) {
            videoPlayer.f36728cy = hVar;
        }
    }

    /* renamed from: F */
    public void m35917F() {
        C10833i.m35640a("hideTrySeePage11111");
        if (this.f36602aM != null) {
            C10833i.m35640a("hideTrySeePage2222");
            this.f36602aM.setVisibility(8);
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null && videoPlayer.f36602aM != null) {
            C10833i.m35640a("hideTrySeePage3333");
            this.f36638aw.f36602aM.setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m35801b(boolean z) {
        TextView textView;
        this.f36687bs = 0L;
        if (!z && (textView = this.f36653bK) != null) {
            textView.setText("网络异常,播放失败,请重新加载！");
        }
        C10833i.m35640a("showSignError,mIsSign11111=" + z);
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            RelativeLayout relativeLayout = this.f36652bJ;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
                C10833i.m35640a("showSignError,mIsSign222222=" + z);
                getCurrentPlayer().release();
                return;
            }
            return;
        }
        VideoPlayer videoPlayer = this.f36638aw;
        if (videoPlayer != null && videoPlayer.f36652bJ != null) {
            getCurrentPlayer().release();
            this.f36638aw.f36652bJ.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35869a(View view) {
        if (this.f36708cb == null) {
            this.f36708cb = new View$OnClickListenerC10825f(this.mContext);
            this.f36708cb.setOnPlaySpeedChangedListener(new AbstractC10824e() { // from class: com.one.cucumber.video.VideoPlayer.43
                @Override // com.one.cucumber.video.AbstractC10824e
                /* renamed from: a */
                public void mo35681a() {
                }

                @Override // com.one.cucumber.video.AbstractC10824e
                /* renamed from: a */
                public void mo35680a(PlaySpeed playSpeed) {
                    VideoPlayer.this.setSpeedAndNotify(playSpeed);
                }
            });
        }
        if (!this.f36708cb.isShowing()) {
            this.f36708cb.m35674a(PlaySpeed.from(getSpeed()));
            this.f36708cb.showAtLocation(view, GravityCompat.END, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpeedAndNotify(PlaySpeed playSpeed) {
        if (playSpeed != null) {
            setSpeed(playSpeed.getSpeed());
            if (this.f36738l != null) {
                if (PlaySpeed.NORMAL == playSpeed) {
                    this.f36738l.setText("倍速");
                } else {
                    this.f36738l.setText(playSpeed.getDisplaySpeed());
                }
                C10650ay.m36467a("正在以" + playSpeed.getDisplaySpeed() + "速度播放");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m35893R() {
        if (this.f36709cc == null) {
            this.f36709cc = new View$OnClickListenerC10830h(this.mContext, this.f36750x);
            this.f36709cc.setOnPlayerConfigChangedListener(new AbstractC10812b() { // from class: com.one.cucumber.video.VideoPlayer.44
                @Override // com.one.cucumber.video.p301a.AbstractC10812b, com.one.cucumber.video.p301a.AbstractC10811a
                /* renamed from: a */
                public void mo35723a(PlaySpeed playSpeed) {
                    VideoPlayer.this.setSpeedAndNotify(playSpeed);
                }

                @Override // com.one.cucumber.video.p301a.AbstractC10812b, com.one.cucumber.video.p301a.AbstractC10811a
                /* renamed from: a */
                public void mo35724a(SwitchVideoModel switchVideoModel) {
                    if (VideoPlayer.this.f36712cf != null && VideoPlayer.this.f36712cf.size() > 0) {
                        VideoPlayer videoPlayer = VideoPlayer.this;
                        videoPlayer.m35846a(videoPlayer.f36712cf, switchVideoModel);
                    }
                }

                @Override // com.one.cucumber.video.p301a.AbstractC10812b, com.one.cucumber.video.p301a.AbstractC10811a
                /* renamed from: a */
                public void mo35726a() {
                    if (VideoPlayer.this.f36726cw != null) {
                        VideoPlayer.this.f36726cw.refreshAction(true);
                    }
                }

                @Override // com.one.cucumber.video.p301a.AbstractC10812b, com.one.cucumber.video.p301a.AbstractC10811a
                /* renamed from: b */
                public void mo35722b() {
                    C16598b.m22283a().m22267d();
                    if (!VideoPlayer.this.f36658bP) {
                        VideoPlayer.this.m35879Y();
                    } else if (VideoPlayer.this.f36623ah != null) {
                        VideoPlayer.this.f36623ah.mo35737a();
                    }
                }

                @Override // com.one.cucumber.video.p301a.AbstractC10812b, com.one.cucumber.video.p301a.AbstractC10811a
                /* renamed from: c */
                public void mo35721c() {
                    if (!VideoPlayer.this.m35875a()) {
                        VideoPlayer.this.m35883W();
                    }
                }

                @Override // com.one.cucumber.video.p301a.AbstractC10812b, com.one.cucumber.video.p301a.AbstractC10811a
                /* renamed from: a */
                public void mo35725a(float f) {
                    VideoPlayer.this.setScreenBrightness(f);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m35809b(View view) {
        View$OnClickListenerC10830h hVar = this.f36709cc;
        if (hVar != null && !hVar.isShowing()) {
            this.f36709cc.m35654a(this);
            this.f36729cz = this.f36709cc.m35659a();
            this.f36709cc.showAtLocation(view, GravityCompat.END, 0, 0);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onVideoPause() {
        m35794c(true);
    }

    /* renamed from: c */
    public void m35794c(boolean z) {
        super.onVideoPause();
        if (z) {
            m35789d(true);
        }
    }

    /* renamed from: S */
    private boolean m35891S() {
        return (this.f36601aL == 0 || this.f36599aJ == 1) ? false : true;
    }

    /* renamed from: T */
    private boolean m35889T() {
        return this.f36688bt;
    }

    /* renamed from: U */
    private boolean m35887U() {
        return m35843aA(this);
    }

    /* renamed from: f */
    private void m35783f(boolean z) {
        if (z) {
            this.f36740n.setVisibility(0);
            if (m35895Q()) {
                this.f36736j.setVisibility(0);
                this.f36737k.setVisibility(0);
                return;
            }
            this.f36736j.setVisibility(8);
            this.f36737k.setVisibility(8);
            return;
        }
        this.f36740n.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35867a(View view, Bitmap bitmap) {
        if (this.f36710cd == null) {
            this.f36710cd = new View$OnClickListenerC10827g(this.mContext, new AbstractC10812b() { // from class: com.one.cucumber.video.VideoPlayer.46
                @Override // com.one.cucumber.video.p301a.AbstractC10812b, com.one.cucumber.video.p301a.AbstractC10811a
                /* renamed from: d */
                public void mo35720d() {
                    VideoPlayer.this.m35885V();
                }
            });
            this.f36710cd.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.one.cucumber.video.VideoPlayer.47
                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    VideoPlayer.this.onVideoResume();
                }
            });
        }
        if (!this.f36710cd.isShowing()) {
            this.f36710cd.m35667a(bitmap);
            this.f36710cd.m35666a(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public void m35885V() {
        EventBus.getDefault().post(new ShareEvent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public void m35883W() {
        C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29838d, this.f36632aq + C10724x.m35987d(this.f36631ap));
        m35881X();
    }

    /* renamed from: X */
    private void m35881X() {
        if (C10537c.m36867b(this.mContext) && !m35875a()) {
            m35780g(true);
            C10537c.m36889a(this.f36632aq, new ResponseObserver() { // from class: com.one.cucumber.video.VideoPlayer.48
                @Override // com.one.cucumber.net.ResponseObserver
                public void handleResponse(Message message) {
                }

                @Override // com.one.cucumber.net.ResponseObserver
                public boolean handleResponseError(Message message) {
                    VideoPlayer.this.m35780g(false);
                    return false;
                }

                @Override // com.one.cucumber.net.ResponseObserver
                public boolean handleTokenTimeOut(Message message) {
                    VideoPlayer.this.m35780g(false);
                    return false;
                }

                @Override // com.one.cucumber.net.ResponseObserver
                public boolean handleRequestCancel(Message message) {
                    VideoPlayer.this.m35780g(false);
                    return false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m35780g(boolean z) {
        setHasFavor(z);
        View$OnClickListenerC10830h hVar = this.f36709cc;
        if (hVar != null) {
            hVar.m35649a(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m35879Y() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getIsExpired() != 1) {
            C11042g.m34867a((Activity) getContext(), new AbstractC10556h() { // from class: com.one.cucumber.video.VideoPlayer.49
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                    PromoteActivity.m38495a(VideoPlayer.this.getContext());
                }
            }, new AbstractC10556h() { // from class: com.one.cucumber.video.VideoPlayer.50
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b);
                    C8967c.m41225a(C8987b.C9023i.C9024a.f29734b);
                    VipRechargeActivity.m38389a(VideoPlayer.this.getContext());
                }
            }, null, this.mContext.getString(C8607R.string.null_remaining_download_times), this.mContext.getString(C8607R.string.null_remaining_download_times_des), "推广获得VIP", getContext().getString(C8607R.string.txt_purchase_vip), true);
            return;
        }
        C8932e.m41311a("视频详情", C9025c.C9044an.C9047c.f29835a, C9025c.C9044an.C9047c.f29840f, this.f36632aq + C10724x.m35987d(this.f36631ap));
        m35877Z();
    }

    /* renamed from: Z */
    private void m35877Z() {
        if (this.f36729cz) {
            return;
        }
        if (this.f36688bt) {
            m35915G();
        } else {
            C10537c.m36888a(this.f36632aq, new ResponseObserver() { // from class: com.one.cucumber.video.VideoPlayer.51
                @Override // com.one.cucumber.net.ResponseObserver
                public boolean handleRequestCancel(Message message) {
                    return false;
                }

                @Override // com.one.cucumber.net.ResponseObserver
                public boolean handleTokenTimeOut(Message message) {
                    return false;
                }

                @Override // com.one.cucumber.net.ResponseObserver
                public void handleResponse(Message message) {
                    BaseModel baseModel = (BaseModel) message.obj;
                    if (baseModel.code != 0 || VideoPlayer.this.f36727cx == null) {
                        C10650ay.m36468a(VideoPlayer.this.getContext(), baseModel.msg, 1);
                        return;
                    }
                    ArrayList arrayList = (ArrayList) baseModel.obj;
                    C9989d.m38529a().m38525a(VideoPlayer.this.f36631ap, VideoPlayer.this.f36632aq, ((DownloadMove) arrayList.get(0)).getDownId(), VideoPlayer.this.f36727cx.getCover(), ((DownloadMove) arrayList.get(0)).getMovSize(), ((DownloadMove) arrayList.get(0)).getMovAddress(), ((DownloadMove) arrayList.get(0)).getEncryKey(), VideoPlayer.this.f36727cx.getVipFlag(), VideoPlayer.this.f36727cx.getMovPackageId(), VideoPlayer.this.f36727cx.getMins());
                    VideoPlayer.this.f36729cz = true;
                    VideoPlayer.this.f36709cc.m35646b(true);
                    EventBus.getDefault().post(new VideoDownloadEvent(true));
                }

                @Override // com.one.cucumber.net.ResponseObserver
                public boolean handleResponseError(Message message) {
                    BaseModel baseModel = (BaseModel) message.obj;
                    if (TextUtils.isEmpty(baseModel.msg)) {
                        return false;
                    }
                    C10650ay.m36468a(VideoPlayer.this.getContext(), baseModel.msg, 1);
                    return false;
                }
            }, 4);
        }
    }

    /* renamed from: G */
    public void m35915G() {
        m35840aa();
        C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.video.VideoPlayer.52
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0 && VideoPlayer.this.f36727cx != null && VideoPlayer.this.getContext() != null && (VideoPlayer.this.getContext() instanceof BaseActivity)) {
                    C11084p.m34772a((BaseActivity) VideoPlayer.this.getContext(), baseModel2.dataList.get(0), VideoPlayer.this.f36727cx.getId(), VideoPlayer.this.f36727cx.getMovName(), 1, VideoPlayer.this.f36727cx.getVipPrice(), VideoPlayer.this.f36727cx.getOrignalPrice(), new AbstractC10556h() { // from class: com.one.cucumber.video.VideoPlayer.52.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                            VideoPlayer.this.m35913H();
                        }
                    }, new AbstractC10556h() { // from class: com.one.cucumber.video.VideoPlayer.52.2
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                        }
                    }, true);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                VideoPlayer.this.m35838ab();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                VideoPlayer.this.m35838ab();
            }
        });
    }

    /* renamed from: H */
    public void m35913H() {
        m35840aa();
        C8940b.m41306a(C8915i.f29326dj, String.class).m41250a("movId", Integer.valueOf(this.f36632aq)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.video.VideoPlayer.53
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                VideoPlayer.this.m35838ab();
                EventBus.getDefault().post(new PayMovSuccessRefreshEvent(1));
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                VideoPlayer.this.m35838ab();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                VideoPlayer.this.m35838ab();
            }
        });
    }

    /* renamed from: aa */
    private void m35840aa() {
        if (getContext() != null && (getContext() instanceof BaseActivity)) {
            ((BaseActivity) getContext()).showWaitingDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public void m35838ab() {
        if (getContext() != null && (getContext() instanceof BaseActivity)) {
            ((BaseActivity) getContext()).hideWaitingDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35846a(ArrayList<SwitchVideoModel> arrayList, SwitchVideoModel switchVideoModel) {
        C8614a.f27782b = switchVideoModel.isAuto();
        this.f36707ca = arrayList.get(switchVideoModel.getClarityIndex()).isAuto();
        if (this.f36624ai != switchVideoModel.getClarityIndex() && switchVideoModel != null) {
            if (this.mCurrentState == 2 || this.mCurrentState == 5 || this.mCurrentState == 3 || this.mCurrentState == 1) {
                m35863a(switchVideoModel);
                cancelProgressTimer();
                hideAllWidget();
                if (!TextUtils.isEmpty(this.mTitle) && getTitleTextView() != null) {
                    getTitleTextView().setText(this.mTitle);
                }
                this.f36625aj = this.f36624ai;
                this.f36624ai = switchVideoModel.getClarityIndex();
                C10833i.m35640a("用户主动切换分辨率===============" + this.f36624ai);
                C10633an.m36595a().m36584a(C8911g.f29020aC, this.f36624ai);
                if (this.f36624ai >= arrayList.size()) {
                    this.f36624ai = 0;
                }
                String str = this.f36666bX.get(this.f36624ai).getUrlHost() + this.f36666bX.get(this.f36624ai).getUrlPath();
                this.f36626ak = true;
                if (!TextUtils.isEmpty(this.mTitle) && getTitleTextView() != null) {
                    getTitleTextView().setText(this.mTitle);
                }
                ((VideoPlayer) getCurrentPlayer()).f36739m.setText(switchVideoModel.getName());
                this.f36673be = C11665e.m33028a(this.f36665bW);
                this.f36673be.m33067c(getContext().getApplicationContext());
                C4462i b = C10820a.m35685b(getContext().getApplicationContext());
                b.m55682a(C10820a.m35686b(), str);
                C10820a.m35686b().m35687a(b);
                this.f36582Q = b.m55678a(str);
                m35844a(this.mCache, this.mCachePath, this.f36582Q);
                this.f36673be.prepare(this.mUrl, this.mMapHeadData, this.mLooping, this.mSpeed, this.mCache, this.mCachePath);
                changeUiToPlayingBufferingShow();
                ((VideoPlayer) getCurrentPlayer()).f36739m.setText(switchVideoModel.getName());
                setMultipleCkaritiy(b);
                View$OnClickListenerC10809a aVar = this.f36668bZ;
                if (aVar != null) {
                    aVar.m35735a(this.f36624ai);
                }
                View$OnClickListenerC10830h hVar = this.f36709cc;
                if (hVar != null) {
                    hVar.m35657a(this.f36624ai);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: az */
    public void m35812az(VideoPlayer videoPlayer) {
        if (videoPlayer.f36721cr == 1) {
            videoPlayer.f36603aN.setText(getResources().getString(C8607R.string.none_vip_try_end_show_tip_for_share_free_video_format, videoPlayer.f36722cs));
            videoPlayer.f36604aO.setVisibility(0);
            videoPlayer.f36605aP.setVisibility(8);
            videoPlayer.f36606aQ.setVisibility(8);
        } else {
            videoPlayer.f36603aN.setText(C8607R.string.none_vip_try_end_show_tip);
            videoPlayer.f36604aO.setVisibility(8);
            videoPlayer.f36605aP.setVisibility(0);
            videoPlayer.f36606aQ.setVisibility(0);
        }
        videoPlayer.f36602aM.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aA */
    public boolean m35843aA(VideoPlayer videoPlayer) {
        boolean z = true;
        if (videoPlayer.f36721cr != 1 || !videoPlayer.f36723ct) {
            z = false;
        }
        C10833i.m35640a("isVideoFreeEnabledAndUserHaveShared state " + z);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aB */
    public boolean m35842aB(VideoPlayer videoPlayer) {
        boolean z = true;
        if (videoPlayer.f36721cr != 1 || videoPlayer.f36723ct) {
            z = false;
        }
        C10833i.m35640a("isVideoFreeEnabledAndUserNotShared state " + z);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aC */
    public boolean m35841aC(VideoPlayer videoPlayer) {
        return videoPlayer.f36721cr == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m35799c(View view) {
        if (this.f36711ce == null) {
            this.f36711ce = new View$OnClickListenerC10813b(this.mContext);
            this.f36711ce.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.one.cucumber.video.VideoPlayer.54
                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    VideoPlayer.this.onVideoResume();
                    VideoPlayer.this.m35788e();
                }
            });
            this.f36711ce.setOnGifRecordListener(new View$OnClickListenerC10813b.AbstractC10817b() { // from class: com.one.cucumber.video.VideoPlayer.55
                @Override // com.one.cucumber.video.View$OnClickListenerC10813b.AbstractC10817b
                /* renamed from: a */
                public void mo35693a() {
                    VideoPlayer.this.onVideoResume();
                    VideoPlayer.this.m35788e();
                    VideoPlayer.this.onClickUiToggle();
                    VideoPlayer.this.m35836ac();
                }

                @Override // com.one.cucumber.video.View$OnClickListenerC10813b.AbstractC10817b
                /* renamed from: a */
                public void mo35692a(int i) {
                    VideoPlayer.this.onClickUiToggle();
                    VideoPlayer.this.cancelDismissControlViewTimer();
                    VideoPlayer.this.m35794c(false);
                    VideoPlayer.this.f36696cA.m36706a();
                    VideoPlayer.this.taskShotPic(new AbstractC11648e() { // from class: com.one.cucumber.video.VideoPlayer.55.1
                        @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11648e
                        /* renamed from: a */
                        public void mo32911a(Bitmap bitmap) {
                            if (VideoPlayer.this.f36711ce != null) {
                                VideoPlayer.this.f36711ce.m35717a(bitmap);
                            }
                        }
                    });
                }

                @Override // com.one.cucumber.video.View$OnClickListenerC10813b.AbstractC10817b
                /* renamed from: b */
                public void mo35691b() {
                    VideoPlayer.this.m35885V();
                }
            });
        }
        if (!this.f36711ce.isShowing()) {
            this.f36711ce.m35719a();
            this.f36711ce.showAtLocation(view, GravityCompat.END, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.one.cucumber.video.VideoPlayer$58] */
    @SuppressLint({"StaticFieldLeak"})
    /* renamed from: ac */
    public void m35836ac() {
        if (this.f36696cA == null) {
            this.f36696cA = new C10612aa(this, new AbstractC11646c() { // from class: com.one.cucumber.video.VideoPlayer.57
                @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11646c
                /* renamed from: a */
                public void mo33106a(int i, int i2) {
                }

                @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11646c
                /* renamed from: a */
                public void mo33105a(final boolean z, final File file) {
                    if (VideoPlayer.this.getContext() instanceof Activity) {
                        ((Activity) VideoPlayer.this.getContext()).runOnUiThread(new Runnable() { // from class: com.one.cucumber.video.VideoPlayer.57.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (VideoPlayer.this.f36711ce != null) {
                                    VideoPlayer.this.f36711ce.m35711b();
                                }
                                if (!z) {
                                    if (VideoPlayer.this.f36711ce != null) {
                                        VideoPlayer.this.f36711ce.dismiss();
                                    }
                                    C10650ay.m36467a("录制GIF失败");
                                } else if (VideoPlayer.this.f36711ce != null) {
                                    VideoPlayer.this.f36711ce.m35712a(file);
                                    C10680c.m36328a(file);
                                }
                            }
                        });
                    }
                }
            });
        }
        new AsyncTask<Void, Void, Boolean>() { // from class: com.one.cucumber.video.VideoPlayer.58
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public Boolean doInBackground(Void... voidArr) {
                VideoPlayer.this.f36696cA.m36703a(C10723w.m36011j());
                return null;
            }
        }.execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    public void addTextureView() {
        super.addTextureView();
        if (this.f36701cF) {
            if (this.f36698cC.getChildCount() > 0) {
                this.f36698cC.removeAllViews();
            }
            this.f36700cE = null;
            this.f36700cE = new GSYTextureView(getActivityContext());
            this.f36700cE.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.one.cucumber.video.VideoPlayer.59
                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                    C11634b.m33143a().m33141a(new Surface(surfaceTexture));
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                    C11634b.m33143a().m33141a((Surface) null);
                    return true;
                }
            });
            this.f36697cB.setRotation(this.mRotate);
            this.f36698cC.setRotation(this.mRotate);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this.f36698cC.addView(this.f36700cE, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void prepareVideo() {
        if (this.f36701cF) {
            C11634b.m33143a().m33138a(this.mUrl, this.mMapHeadData, this.mLooping, this.mSpeed);
        }
        super.prepareVideo();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        if (z && this.f36701cF) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f36697cB.getLayoutParams();
            layoutParams.leftMargin = (((int) (seekBar.getWidth() - (getResources().getDimension(C8607R.dimen.seek_bar_image) / 2.0f))) / 100) * i;
            this.f36697cB.setLayoutParams(layoutParams);
            if (C11634b.m33143a().m33133c() != null && this.mHadPlay && this.f36701cF && C11634b.m33143a().m33131d()) {
                C11634b.m33143a().m33137a(false);
                int duration = (getDuration() * i) / 100;
                C11634b.m33143a().m33133c().seekTo(duration);
                this.f36699cD.setText(CommonUtil.stringForTime(duration));
                this.f36702cG = i;
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        if (this.f36701cF) {
            this.f36704cI = true;
            this.f36697cB.setVisibility(0);
            this.f36702cG = -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setTextAndProgress(int i) {
        super.setTextAndProgress(i);
    }

    public void setNoneVipViewingTimeForShortVideo(boolean z) {
        int i = z ? 5 : 60;
        if (isIfCurrentIsFullscreen()) {
            VideoPlayer videoPlayer = this.f36638aw;
            if (videoPlayer != null) {
                videoPlayer.f36636au = i;
                return;
            }
            return;
        }
        this.f36636au = i;
    }

    public void setHideShareToTv(boolean z) {
        this.f36705cJ = z;
        ImageView imageView = this.f36676bh;
        if (imageView != null) {
            imageView.setVisibility(z ? 8 : 0);
        }
    }

    /* renamed from: I */
    public void m35911I() {
        VideoPlayerGuideView videoPlayerGuideView;
        if (!C10633an.m36595a().m36568e(C8911g.f29031aN) && (videoPlayerGuideView = this.f36706cK) != null) {
            videoPlayerGuideView.setOnGuideGestureListener(new VideoPlayerGuideView.AbstractC11029b() { // from class: com.one.cucumber.video.VideoPlayer.60
                @Override // com.one.cucumber.widget.component.VideoPlayerGuideView.AbstractC11029b
                /* renamed from: a */
                public void mo34971a(VideoPlayerGuideView.ClickArea clickArea) {
                    if (VideoPlayerGuideView.ClickArea.RIGHT == clickArea) {
                        VideoPlayer.this.startSeekNextAnim();
                    } else {
                        VideoPlayer.this.startSeekPreAnim();
                    }
                }
            });
            this.f36706cK.m34981a();
            C10633an.m36595a().m36580a(C8911g.f29031aN, true);
        }
    }

    public void setOnSquareVideoEventListener(AbstractC10807a aVar) {
        this.f36623ah = aVar;
    }
}
