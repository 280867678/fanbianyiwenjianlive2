package com.one.cucumber.video;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.NetworkUtils;
import com.danikula.videocache.C4462i;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p282e.p284b.C8942a;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p286f.C8964d;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10632am;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.video.p303c.C10820a;
import com.one.cucumber.widget.RoundImageView;
import com.shuyu.gsyvideoplayer.C11665e;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11647d;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.success.wtsecret.wtsecret.C12050n;

/* loaded from: classes4.dex */
public class ShortVideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: A */
    protected ImageView f36438A;

    /* renamed from: B */
    protected View f36439B;

    /* renamed from: C */
    protected ImageView f36440C;

    /* renamed from: D */
    AbstractC10556h f36441D;

    /* renamed from: E */
    protected View f36442E;

    /* renamed from: F */
    protected TextView f36443F;

    /* renamed from: G */
    protected TextView f36444G;

    /* renamed from: H */
    public int f36445H;

    /* renamed from: I */
    public boolean f36446I;

    /* renamed from: K */
    public boolean f36448K;

    /* renamed from: L */
    public long f36449L;

    /* renamed from: M */
    boolean f36450M;

    /* renamed from: N */
    protected boolean f36451N;

    /* renamed from: U */
    boolean f36458U;

    /* renamed from: V */
    private AbstractC10557i f36459V;

    /* renamed from: a */
    String f36461a;

    /* renamed from: aA */
    private RelativeLayout f36462aA;

    /* renamed from: aB */
    private ImageView f36463aB;

    /* renamed from: aC */
    private String f36464aC;

    /* renamed from: aD */
    private ImageView f36465aD;

    /* renamed from: aE */
    private AbstractC10556h f36466aE;

    /* renamed from: aF */
    private AbstractC10556h f36467aF;

    /* renamed from: aG */
    private LinearLayout f36468aG;

    /* renamed from: aH */
    private ImageView f36469aH;

    /* renamed from: aI */
    private boolean f36470aI;

    /* renamed from: aJ */
    private boolean f36471aJ;

    /* renamed from: aK */
    private C4462i f36472aK;

    /* renamed from: aM */
    private AbstractC10556h f36474aM;

    /* renamed from: aN */
    private AbstractC10556h f36475aN;

    /* renamed from: aO */
    private AbstractC10556h f36476aO;

    /* renamed from: aP */
    private boolean f36477aP;

    /* renamed from: aQ */
    private AbstractC10556h f36478aQ;

    /* renamed from: aR */
    private int f36479aR;

    /* renamed from: aS */
    private String f36480aS;

    /* renamed from: aT */
    private boolean f36481aT;

    /* renamed from: ac */
    private int f36484ac;

    /* renamed from: ad */
    private String f36485ad;

    /* renamed from: ae */
    private int f36486ae;

    /* renamed from: af */
    private int f36487af;

    /* renamed from: ai */
    private ShortVideoPlayer f36490ai;

    /* renamed from: aj */
    private RelativeLayout f36491aj;

    /* renamed from: ak */
    private TextView f36492ak;

    /* renamed from: al */
    private RelativeLayout f36493al;

    /* renamed from: am */
    private RelativeLayout f36494am;

    /* renamed from: an */
    private RoundImageView f36495an;

    /* renamed from: ao */
    private ImageView f36496ao;

    /* renamed from: ap */
    private boolean f36497ap;

    /* renamed from: aq */
    private AbstractC10556h f36498aq;

    /* renamed from: ar */
    private AbstractC10556h f36499ar;

    /* renamed from: as */
    private LottieAnimationView f36500as;

    /* renamed from: at */
    private RelativeLayout f36501at;

    /* renamed from: au */
    private RelativeLayout f36502au;

    /* renamed from: av */
    private TextView f36503av;

    /* renamed from: aw */
    private LinearLayout f36504aw;

    /* renamed from: ax */
    private AbstractC10556h f36505ax;

    /* renamed from: ay */
    private AbstractC10556h f36506ay;

    /* renamed from: az */
    private AbstractC10556h f36507az;

    /* renamed from: b */
    int f36508b;

    /* renamed from: c */
    protected ImageView f36509c;

    /* renamed from: d */
    protected ImageView f36510d;

    /* renamed from: e */
    protected ImageView f36511e;

    /* renamed from: f */
    protected ImageView f36512f;

    /* renamed from: g */
    protected ImageView f36513g;

    /* renamed from: h */
    protected RelativeLayout f36514h;

    /* renamed from: i */
    protected RelativeLayout f36515i;

    /* renamed from: j */
    protected RelativeLayout f36516j;

    /* renamed from: k */
    protected TextView f36517k;

    /* renamed from: l */
    protected TextView f36518l;

    /* renamed from: m */
    protected RelativeLayout f36519m;

    /* renamed from: n */
    public long f36520n;

    /* renamed from: o */
    protected TextView f36521o;

    /* renamed from: p */
    protected TextView f36522p;

    /* renamed from: q */
    protected TextView f36523q;

    /* renamed from: r */
    public boolean f36524r;

    /* renamed from: s */
    protected RelativeLayout f36525s;

    /* renamed from: t */
    protected ImageView f36526t;

    /* renamed from: u */
    protected TextView f36527u;

    /* renamed from: v */
    protected TextView f36528v;

    /* renamed from: w */
    protected TextView f36529w;

    /* renamed from: x */
    protected ImageView f36530x;

    /* renamed from: y */
    protected SeekBar f36531y;

    /* renamed from: z */
    protected TextView f36532z;

    /* renamed from: W */
    private boolean f36460W = false;

    /* renamed from: aa */
    private int f36482aa = 0;

    /* renamed from: ab */
    private boolean f36483ab = false;

    /* renamed from: ag */
    private final int f36488ag = 15000;

    /* renamed from: ah */
    private final int f36489ah = 5;

    /* renamed from: J */
    public int f36447J = 0;

    /* renamed from: O */
    public boolean f36452O = false;

    /* renamed from: P */
    public int f36453P = -1;

    /* renamed from: Q */
    public long f36454Q = 0;

    /* renamed from: R */
    public long f36455R = 0;

    /* renamed from: S */
    public long f36456S = 0;

    /* renamed from: T */
    public long f36457T = 0;

    /* renamed from: aL */
    private int f36473aL = 0;

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    protected void clearFullscreenLayout() {
    }

    public void setMovId(int i) {
        this.f36486ae = i;
    }

    public int getMovId() {
        return this.f36486ae;
    }

    public String getMovName() {
        return this.f36485ad;
    }

    public void setMovName(String str) {
        this.f36485ad = str;
    }

    public int getBrowId() {
        return this.f36487af;
    }

    public void setBrowId(int i) {
        this.f36487af = i;
    }

    public ShortVideoPlayer(Context context) {
        super(context);
    }

    public ShortVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        this.f36468aG = (LinearLayout) findViewById(C8607R.C8610id.layout_bottom);
        this.f36465aD = (ImageView) findViewById(C8607R.C8610id.video_water_mark);
        this.f36462aA = (RelativeLayout) findViewById(C8607R.C8610id.rl_screen);
        this.f36463aB = (ImageView) findViewById(C8607R.C8610id.ad_back);
        this.f36469aH = (ImageView) findViewById(C8607R.C8610id.img_video_vr);
        this.f36502au = (RelativeLayout) findViewById(C8607R.C8610id.rl_timeout_page);
        this.f36503av = (TextView) findViewById(C8607R.C8610id.tv_timeout_feedback);
        this.f36504aw = (LinearLayout) findViewById(C8607R.C8610id.ll_timeout_restart);
        this.f36501at = (RelativeLayout) findViewById(C8607R.C8610id.rl_vip_trysee_page);
        this.f36500as = (LottieAnimationView) findViewById(C8607R.C8610id.loading);
        this.f36494am = (RelativeLayout) findViewById(C8607R.C8610id.rl_playing_ad_bg);
        this.f36493al = (RelativeLayout) findViewById(C8607R.C8610id.rl_playing_ad);
        this.f36496ao = (ImageView) findViewById(C8607R.C8610id.img_ad_close);
        this.f36495an = (RoundImageView) findViewById(C8607R.C8610id.img_playing_ad);
        this.f36491aj = (RelativeLayout) findViewById(C8607R.C8610id.rl_mobile_traffic_player);
        this.f36492ak = (TextView) findViewById(C8607R.C8610id.tv_mobile_traffic_player);
        this.f36442E = findViewById(C8607R.C8610id.view_screen);
        this.f36440C = (ImageView) findViewById(C8607R.C8610id.img_loading_bg);
        this.f36439B = findViewById(C8607R.C8610id.view_bottom);
        this.f36438A = (ImageView) findViewById(C8607R.C8610id.start);
        this.f36531y = (SeekBar) findViewById(C8607R.C8610id.progress);
        this.f36532z = (TextView) findViewById(C8607R.C8610id.current);
        this.f36528v = (TextView) findViewById(C8607R.C8610id.total);
        this.f36529w = (TextView) findViewById(C8607R.C8610id.tv_normal_current);
        this.f36527u = (TextView) findViewById(C8607R.C8610id.tv_reStart_player_show);
        this.f36526t = (ImageView) findViewById(C8607R.C8610id.iv_restart_player_show);
        this.f36525s = (RelativeLayout) findViewById(C8607R.C8610id.rl_restart_player);
        this.f36523q = (TextView) findViewById(C8607R.C8610id.tv_normal_current);
        this.f36521o = (TextView) findViewById(C8607R.C8610id.current);
        this.f36522p = (TextView) findViewById(C8607R.C8610id.total);
        this.f36509c = (ImageView) findViewById(C8607R.C8610id.back_second);
        this.f36510d = (ImageView) findViewById(C8607R.C8610id.restart_or_pause);
        this.f36511e = (ImageView) findViewById(C8607R.C8610id.skip_second);
        this.f36512f = (ImageView) findViewById(C8607R.C8610id.iv_volume);
        this.f36513g = (ImageView) findViewById(C8607R.C8610id.iv_hor_volume);
        this.f36514h = (RelativeLayout) findViewById(C8607R.C8610id.ll_middle_horizontal);
        this.f36515i = (RelativeLayout) findViewById(C8607R.C8610id.ll_middle_other);
        this.f36516j = (RelativeLayout) findViewById(C8607R.C8610id.error);
        this.f36443F = (TextView) findViewById(C8607R.C8610id.tv_restart);
        this.f36444G = (TextView) findViewById(C8607R.C8610id.tv_feedback);
        this.f36517k = (TextView) findViewById(C8607R.C8610id.loading_text);
        this.f36518l = (TextView) findViewById(C8607R.C8610id.speed);
        this.f36519m = (RelativeLayout) findViewById(C8607R.C8610id.surface_top);
        this.f36509c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.ShortVideoPlayer.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                long currentPosition = ShortVideoPlayer.this.getGSYVideoManager().getCurrentPosition() - 15000;
                if (currentPosition > 0) {
                    ShortVideoPlayer.this.getGSYVideoManager().seekTo(currentPosition);
                } else {
                    ShortVideoPlayer.this.getGSYVideoManager().seekTo(0L);
                }
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29782i, ShortVideoPlayer.this.f36486ae + C10724x.m35987d(ShortVideoPlayer.this.f36485ad));
            }
        });
        this.f36511e.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.ShortVideoPlayer.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                long currentPosition = ShortVideoPlayer.this.getGSYVideoManager().getCurrentPosition();
                long duration = ShortVideoPlayer.this.getGSYVideoManager().getDuration();
                long j = currentPosition + 15000;
                if (j < duration) {
                    ShortVideoPlayer.this.getGSYVideoManager().seekTo(j);
                } else {
                    ShortVideoPlayer.this.getGSYVideoManager().seekTo(duration);
                }
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29781h, ShortVideoPlayer.this.f36486ae + C10724x.m35987d(ShortVideoPlayer.this.f36485ad));
            }
        });
        this.f36510d.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.ShortVideoPlayer.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29783j, ShortVideoPlayer.this.f36486ae + C10724x.m35987d(ShortVideoPlayer.this.f36485ad));
                ShortVideoPlayer.this.clickStartIcon();
            }
        });
        this.mAudioManager.getStreamVolume(3);
        this.f36483ab = C10633an.m36595a().m36568e(C8911g.f29016Z);
        if (this.f36483ab) {
            this.f36512f.setImageResource(C8607R.C8609drawable.video_voice_icon_close);
            this.f36513g.setImageResource(C8607R.C8609drawable.video_voice_icon_close);
        } else {
            this.f36512f.setImageResource(C8607R.C8609drawable.video_voice_icon_open);
            this.f36513g.setImageResource(C8607R.C8609drawable.video_voice_icon_open);
        }
        C11665e.m33031a().m33068b(this.f36483ab);
        this.f36525s.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.ShortVideoPlayer.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.f36528v.setVisibility(8);
        this.f36532z.setVisibility(8);
        this.f36523q.setVisibility(0);
        this.f36469aH.setVisibility(8);
        this.f36510d.setVisibility(8);
        if (this.mContext != null) {
            this.f36530x = new ImageView(this.mContext);
            this.f36530x.setScaleType(ImageView.ScaleType.CENTER_CROP);
            getTitleTextView().setVisibility(8);
            setGSYVideoProgressListener(new AbstractC11647d() { // from class: com.one.cucumber.video.ShortVideoPlayer.5
                @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11647d
                /* renamed from: a */
                public void mo33104a(int i, int i2, int i3, int i4) {
                    System.currentTimeMillis();
                    if (1 - ShortVideoPlayer.this.f36449L >= 1000) {
                        ShortVideoPlayer.this.f36449L = System.currentTimeMillis();
                        C10624ag.m36660a("PAPATV", "触发重新播放,duration=" + i4 + ",currentPosition=" + i3 + ",progress=" + i);
                        if (ShortVideoPlayer.this.mCurrentState == 2 && ShortVideoPlayer.this.f36470aI && i4 != 0 && (i4 - i3 <= 1500 || i >= 99)) {
                            C10624ag.m36660a("PAPATV", "触发重新播放,duration=" + i4 + ",currentPosition=" + i3);
                            if (ShortVideoPlayer.this.getGSYVideoManager() != null) {
                                ShortVideoPlayer.this.getGSYVideoManager().seekTo(0L);
                                return;
                            }
                        }
                        if (!ShortVideoPlayer.this.getCurrentPlayer().isIfCurrentIsFullscreen() && i3 / 1000 >= 5 && !ShortVideoPlayer.this.f36524r) {
                            if (!ShortVideoPlayer.this.f36477aP || ShortVideoPlayer.this.f36446I) {
                                if (ShortVideoPlayer.this.f36447J != 0) {
                                    if (ShortVideoPlayer.this.f36445H != 1 && ShortVideoPlayer.this.m35960g() && !ShortVideoPlayer.this.f36446I) {
                                        ShortVideoPlayer shortVideoPlayer = ShortVideoPlayer.this;
                                        shortVideoPlayer.f36446I = true;
                                        if (shortVideoPlayer.f36474aM != null) {
                                            ShortVideoPlayer.this.f36474aM.refreshAction(true);
                                        }
                                        ShortVideoPlayer.this.getCurrentPlayer().onVideoPause();
                                        return;
                                    } else if (ShortVideoPlayer.this.f36471aJ && ((ShortVideoPlayer.this.f36445H == 1 || ShortVideoPlayer.this.m35958h()) && !ShortVideoPlayer.this.f36446I)) {
                                        ShortVideoPlayer shortVideoPlayer2 = ShortVideoPlayer.this;
                                        shortVideoPlayer2.f36446I = true;
                                        if (shortVideoPlayer2.f36478aQ != null) {
                                            ShortVideoPlayer.this.f36478aQ.refreshAction(true);
                                        }
                                        ShortVideoPlayer.this.getCurrentPlayer().onVideoPause();
                                        return;
                                    }
                                }
                                C10624ag.m36660a("PAPATV", "mVipState=" + ShortVideoPlayer.this.f36445H + ",getCurrentPlayer().getCurrentState()=" + ShortVideoPlayer.this.getCurrentPlayer().getCurrentState() + ",mVideoVipFlagState=" + ShortVideoPlayer.this.f36447J + ",mIsTryPlayerState=" + ShortVideoPlayer.this.f36446I);
                                if (ShortVideoPlayer.this.f36447J != 0 && ShortVideoPlayer.this.f36445H != 1 && !ShortVideoPlayer.this.f36446I && ShortVideoPlayer.this.getCurrentPlayer().getCurrentState() != 6 && !ShortVideoPlayer.this.m35962f()) {
                                    ShortVideoPlayer.this.f36446I = true;
                                    C10624ag.m36660a("PAPATV", "rl_playing_ad.visiable111");
                                    C8967c.m41225a("试看结束");
                                    C8932e.m41311a("视频播放", "视频播放", "试看结束", ShortVideoPlayer.this.f36486ae + C10724x.m35987d(ShortVideoPlayer.this.f36485ad));
                                    if (ShortVideoPlayer.this.f36474aM != null) {
                                        ShortVideoPlayer.this.f36474aM.refreshAction(true);
                                    }
                                    C8932e.m41311a("视频详情", "试看结束", C9025c.C9044an.C9050f.f29853b, "短视频");
                                    ShortVideoPlayer.this.getCurrentPlayer().onVideoPause();
                                    C8961a.m41243a().m41238c(C8964d.f29592j);
                                    if (ShortVideoPlayer.this.mStartButton instanceof ImageView) {
                                        ((ImageView) ShortVideoPlayer.this.mStartButton).setVisibility(8);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            ShortVideoPlayer shortVideoPlayer3 = ShortVideoPlayer.this;
                            shortVideoPlayer3.f36446I = true;
                            if (shortVideoPlayer3.f36476aO != null) {
                                ShortVideoPlayer.this.f36476aO.refreshAction(true);
                            }
                            ShortVideoPlayer.this.getCurrentPlayer().onVideoPause();
                            C8961a.m41243a().m41238c(C8964d.f29599q);
                        }
                    }
                }
            });
            UserInfoBean l = C10633an.m36595a().m36558l();
            if (l != null) {
                this.f36445H = l.getIsExpired();
            }
            m35973a();
        }
    }

    public void setPreState(boolean z) {
        this.f36450M = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        AbstractC10556h hVar;
        super.setStateAndUi(i);
        if (this.f36470aI) {
            setViewShowState(this.f36500as, 4);
            this.f36440C.setVisibility(4);
            this.f36517k.setVisibility(8);
            if (i == 1 && this.f36450M) {
                m35968c();
            }
            if (i == 5 && !this.f36450M) {
                m35968c();
            }
            if (this.mCurrentState == 1 || this.mCurrentState == 3) {
                AbstractC10556h hVar2 = this.f36475aN;
                if (hVar2 != null) {
                    hVar2.refreshAction(true);
                }
            } else if ((this.f36473aL >= C12050n.m31514b() - 1 || this.mCurrentState != 7) && (hVar = this.f36475aN) != null) {
                hVar.refreshAction(false);
            }
        }
    }

    /* renamed from: a */
    public void m35973a() {
        this.f36525s.setVisibility(8);
        this.f36477aP = false;
        this.f36501at.setVisibility(8);
        this.f36446I = false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C8607R.C8611layout.layout_short_video_standard;
    }

    /* renamed from: a */
    public void m35971a(String str, int i) {
        this.f36461a = str;
        this.f36508b = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer startWindowFullscreen(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer startWindowFullscreen = super.startWindowFullscreen(context, z, z2);
        ShortVideoPlayer shortVideoPlayer = (ShortVideoPlayer) startWindowFullscreen;
        return startWindowFullscreen;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer showSmallVideo(Point point, boolean z, boolean z2) {
        ShortVideoPlayer shortVideoPlayer = (ShortVideoPlayer) super.showSmallVideo(point, z, z2);
        shortVideoPlayer.mStartButton.setVisibility(8);
        shortVideoPlayer.mStartButton = null;
        return shortVideoPlayer;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        ((ShortVideoPlayer) gSYBaseVideoPlayer2).mShowFullAnimation = ((ShortVideoPlayer) gSYBaseVideoPlayer).mShowFullAnimation;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void onClickUiToggle() {
        if (!this.f36470aI) {
            if (!this.mIfCurrentIsFullscreen || !this.mLockCurScreen || !this.mNeedLockFull) {
                this.f36451N = true;
                super.onClickUiToggle();
                return;
            }
            setViewShowState(this.mLockScreen, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToNormal() {
        super.changeUiToNormal();
        this.f36451N = false;
        AbstractC10556h hVar = this.f36475aN;
        if (hVar != null) {
            hVar.refreshAction(false);
        }
        if (this.f36470aI) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
        Debuger.printfLog("Sample changeUiToPreparingShow");
        setViewShowState(this.mBottomContainer, 4);
        setViewShowState(this.mStartButton, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
        Debuger.printfLog("Sample changeUiToPlayingBufferingShow");
        if (!this.f36451N) {
            setViewShowState(this.mBottomContainer, 4);
            setViewShowState(this.mStartButton, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        Debuger.printfLog("Sample changeUiToPlayingShow");
        if (!this.f36451N) {
            m35968c();
            setViewShowState(this.mBottomContainer, 4);
            setViewShowState(this.mStartButton, 4);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void startAfterPrepared() {
        super.startAfterPrepared();
        Debuger.printfLog("Sample startAfterPrepared");
        if (!this.f36470aI) {
            setViewShowState(this.mBottomContainer, 4);
            setViewShowState(this.mStartButton, 4);
            setViewShowState(this.mBottomProgressBar, 0);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        if (!this.f36470aI) {
            this.f36451N = true;
            super.onStartTrackingTouch(seekBar);
        }
    }

    public void setPlayUrl(AddressBean addressBean) {
        C10833i.m35640a("setPlayUrl addressBean " + addressBean);
        if (addressBean != null) {
            String shortVideoPlayUrl = addressBean.getShortVideoPlayUrl();
            int a = C10700h.m36195a().m36189a(shortVideoPlayUrl);
            String str = C10632am.m36596a(C8915i.m41412c(a), C8915i.m41414b(a)) + shortVideoPlayUrl;
            C10833i.m35640a("setPlayUrl playUrl " + str);
            setProxyUrl(str);
            m35970b();
        }
    }

    private void setProxyUrl(String str) {
        C10833i.m35640a("setProxyUrl playOriginUrl " + str);
        if (this.f36472aK == null) {
            this.f36472aK = C10820a.m35685b(getContext().getApplicationContext());
        }
        this.f36472aK.m55682a(C10820a.m35686b(), str);
        C10820a.m35686b().m35687a(this.f36472aK);
        String a = this.f36472aK.m55678a(str);
        C10833i.m35640a("setProxyUrl proxyUrl " + a);
        setUp(a, this.mCache, this.mCachePath, this.f36485ad);
    }

    /* renamed from: b */
    public void m35970b() {
        ShortVideoPlayer shortVideoPlayer;
        if ((!this.f36524r || ((shortVideoPlayer = this.f36490ai) != null && !shortVideoPlayer.f36524r)) && !NetworkUtils.m60040b()) {
            C10650ay.m36468a(this.mContext, this.mContext.getResources().getString(C8607R.string.network_disconnnect), 1);
            return;
        }
        getGSYVideoManager().setCurrentPlayPostion(getPlayPosition());
        if (TextUtils.isEmpty(this.mOriginUrl)) {
            this.f36452O = true;
        } else {
            this.f36452O = false;
        }
        AdPlayer();
        if (!this.mHadPlay) {
            this.f36455R = System.currentTimeMillis();
        }
        this.f36473aL = 0;
        this.f36520n = System.currentTimeMillis();
    }

    /* renamed from: e */
    private void m35964e() {
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            AbstractC10556h hVar = this.f36466aE;
            if (hVar != null) {
                hVar.refreshAction(true);
                return;
            }
            return;
        }
        if (this.f36490ai == null) {
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onError(int i, int i2) {
        super.onError(i, i2);
        if (this.f36448K) {
            m35964e();
            this.f36448K = false;
        } else if (this.f36473aL <= C12050n.m31514b() - 1) {
            m35966d();
            this.f36473aL++;
        } else {
            if (this.mVideoAllCallBack != null) {
                ((AbstractC10819c) this.mVideoAllCallBack).mo35494a(i, i2);
            }
            this.f36473aL = C12050n.m31514b();
            if (this.mCurrentState == 6) {
                this.f36525s.setVisibility(0);
                ((ImageView) this.mStartButton).setVisibility(8);
                return;
            }
            this.f36525s.setVisibility(8);
        }
    }

    /* renamed from: c */
    public void m35968c() {
        if (this.mThumbImageViewLayout != null) {
            this.mThumbImageViewLayout.getVisibility();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void showWifiDialog() {
        super.showWifiDialog();
    }

    /* renamed from: d */
    public void m35966d() {
        this.f36460W = true;
        this.f36500as.setProgress(0.5f);
        onVideoPause();
        long j = this.mCurrentPosition;
        getGSYVideoManager().releaseMediaPlayer();
        cancelProgressTimer();
        hideAllWidget();
    }

    public void setDonyinStyle(boolean z) {
        this.f36470aI = z;
        this.f36446I = false;
        this.f36447J = 1;
        this.f36528v.setVisibility(8);
        this.f36532z.setVisibility(8);
        this.f36523q.setVisibility(8);
        this.f36469aH.setVisibility(8);
        this.f36510d.setVisibility(8);
        this.mTopContainer.setVisibility(8);
        this.mBottomContainer.setVisibility(8);
        this.mStartButton.setVisibility(8);
        if (this.mStartButton instanceof ImageView) {
            ImageView imageView = (ImageView) this.mStartButton;
            imageView.setVisibility(8);
            imageView.setImageResource(C8607R.C8609drawable.video_click_pause_selector_transparent);
        }
        setViewShowState(this.mTopContainer, 8);
        setViewShowState(this.f36500as, 8);
        this.f36440C.setVisibility(8);
        this.mFullscreenButton.setVisibility(8);
        this.f36468aG.setVisibility(8);
        this.f36528v.setVisibility(8);
        this.f36532z.setVisibility(8);
        this.f36529w.setVisibility(8);
        getCurrentPlayer().getFullscreenButton().setVisibility(8);
        this.f36510d.setVisibility(8);
        this.f36514h.setVisibility(8);
        this.f36512f.setVisibility(8);
        this.f36462aA.setVisibility(8);
        getTitleTextView().setVisibility(8);
        getBackButton().setVisibility(8);
        this.f36469aH.setVisibility(8);
        this.f36439B.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMoveFullLogic(float f, float f2) {
        super.touchSurfaceMoveFullLogic(f, f2);
        this.mChangePosition = false;
        this.mChangeVolume = false;
        this.mBrightness = false;
    }

    public void setVideoVipFlagState(int i) {
        this.f36447J = i;
    }

    public void setTryStateListener(AbstractC10556h hVar) {
        this.f36474aM = hVar;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void updateStartImage() {
        if (this.mStartButton instanceof ImageView) {
            ImageView imageView = (ImageView) this.mStartButton;
            if (this.mCurrentState == 2) {
                imageView.setVisibility(0);
                imageView.setImageResource(C8607R.C8609drawable.short_video_click_play_selector);
            } else if (this.mCurrentState != 7 && this.mCurrentState == 5 && !this.f36446I) {
                imageView.setVisibility(0);
                imageView.setImageResource(C8607R.C8609drawable.play);
                this.f36438A.setImageResource(C8607R.C8609drawable.play);
            }
        }
    }

    public void setLoadingListener(AbstractC10556h hVar) {
        this.f36475aN = hVar;
    }

    public void setPayMovTryStateListener(AbstractC10556h hVar) {
        this.f36476aO = hVar;
    }

    public void setPayShowMovFlag(boolean z) {
        this.f36477aP = z;
    }

    public void setBackPlayerState(boolean z) {
        this.f36458U = z;
    }

    public boolean getBackPlayerState() {
        return this.f36458U;
    }

    public void setHotVideoFlag(boolean z) {
        if (isIfCurrentIsFullscreen()) {
            ShortVideoPlayer shortVideoPlayer = this.f36490ai;
            if (shortVideoPlayer != null) {
                shortVideoPlayer.f36471aJ = z;
                return;
            }
            return;
        }
        this.f36471aJ = z;
    }

    public void setHotVideoListener(AbstractC10556h hVar) {
        if (!getCurrentPlayer().isIfCurrentIsFullscreen()) {
            this.f36478aQ = hVar;
            return;
        }
        ShortVideoPlayer shortVideoPlayer = this.f36490ai;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.f36478aQ = hVar;
        }
    }

    public void setIsFree(int i) {
        this.f36479aR = i;
        this.f36481aT = C8942a.m41301a();
    }

    public void setEndTime(String str) {
        this.f36480aS = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m35962f() {
        boolean z = true;
        if (this.f36479aR != 1 || !this.f36481aT) {
            z = false;
        }
        C10624ag.m36658b("isVideoFreeEnabledAndUserHaveShared state " + z);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m35960g() {
        boolean z = true;
        if (this.f36479aR != 1 || this.f36481aT) {
            z = false;
        }
        C10624ag.m36658b("isVideoFreeEnabledAndUserNotShared state " + z);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public boolean m35958h() {
        return this.f36479aR == 0;
    }
}
