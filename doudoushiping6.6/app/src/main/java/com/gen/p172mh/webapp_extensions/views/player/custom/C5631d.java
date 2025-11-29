package com.gen.p172mh.webapp_extensions.views.player.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.NetworkUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p172mh.webapp_extensions.utils.C5448a;
import com.gen.p172mh.webapp_extensions.utils.C5450c;
import com.gen.p172mh.webapp_extensions.views.C5510a;
import com.gen.p172mh.webapp_extensions.views.RoundCornerImageView;
import com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b;
import com.gen.p172mh.webapp_extensions.views.player.AbstractC5616c;
import com.gen.p172mh.webapp_extensions.views.player.AbstractC5667d;
import com.gen.p172mh.webapp_extensions.views.player.PlayerLoadingView;
import com.gen.p172mh.webapp_extensions.views.player.custom.C5622a;
import com.gen.p172mh.webapp_extensions.views.player.custom.C5625b;
import com.gen.p172mh.webapp_extensions.views.player.custom.C5628c;
import com.gen.p172mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11648e;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.HVideoPlayer;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p026c.p027a.C1002b;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.d */
/* loaded from: classes4.dex */
public class C5631d extends HVideoPlayer implements AbstractC5615b {

    /* renamed from: a */
    public static int f16333a = 720000;

    /* renamed from: C */
    private RelativeLayout f16336C;

    /* renamed from: D */
    private LinearLayout f16337D;

    /* renamed from: E */
    private TextView f16338E;

    /* renamed from: F */
    private LinearLayout f16339F;

    /* renamed from: G */
    private ImageView f16340G;

    /* renamed from: J */
    private RelativeLayout f16343J;

    /* renamed from: K */
    private ImageView f16344K;

    /* renamed from: L */
    private ImageView f16345L;

    /* renamed from: M */
    private TextView f16346M;

    /* renamed from: N */
    private RelativeLayout f16347N;

    /* renamed from: O */
    private ImageView f16348O;

    /* renamed from: P */
    private ImageView f16349P;

    /* renamed from: Q */
    private TextView f16350Q;

    /* renamed from: R */
    private C5510a f16351R;

    /* renamed from: S */
    private LinearLayout f16352S;

    /* renamed from: T */
    private LinearLayout f16353T;

    /* renamed from: U */
    private TextView f16354U;

    /* renamed from: V */
    private CustomPlayerDialogFrameLayout f16355V;

    /* renamed from: X */
    private RelativeLayout f16357X;

    /* renamed from: Y */
    private RelativeLayout f16358Y;

    /* renamed from: Z */
    private LinearLayout f16359Z;

    /* renamed from: aa */
    private RelativeLayout f16360aa;

    /* renamed from: ab */
    private RelativeLayout f16361ab;

    /* renamed from: ac */
    private LinearLayout f16362ac;

    /* renamed from: ad */
    private ImageView f16363ad;

    /* renamed from: ae */
    private ImageView f16364ae;

    /* renamed from: af */
    private ImageView f16365af;

    /* renamed from: ag */
    private LinearLayout f16366ag;

    /* renamed from: b */
    protected AbstractC5658g f16370b;

    /* renamed from: c */
    List<C5665k> f16371c;

    /* renamed from: m */
    RelativeLayout f16381m;

    /* renamed from: n */
    boolean f16382n;

    /* renamed from: t */
    private ImageView f16388t;

    /* renamed from: v */
    private ImageView f16390v;

    /* renamed from: w */
    private ImageView f16391w;

    /* renamed from: x */
    private ImageView f16392x;

    /* renamed from: y */
    private TextView f16393y;

    /* renamed from: z */
    private String f16394z;

    /* renamed from: u */
    private boolean f16389u = false;

    /* renamed from: A */
    private int f16334A = 1;

    /* renamed from: B */
    private boolean f16335B = false;

    /* renamed from: H */
    private boolean f16341H = false;

    /* renamed from: I */
    private boolean f16342I = false;

    /* renamed from: d */
    boolean f16372d = false;

    /* renamed from: e */
    boolean f16373e = false;

    /* renamed from: f */
    int f16374f = 0;

    /* renamed from: g */
    boolean f16375g = false;

    /* renamed from: h */
    boolean f16376h = false;

    /* renamed from: W */
    private boolean f16356W = false;

    /* renamed from: i */
    long f16377i = 0;

    /* renamed from: j */
    long f16378j = 0;

    /* renamed from: k */
    long f16379k = -1;

    /* renamed from: l */
    C5666l f16380l = new C5666l();

    /* renamed from: ah */
    private boolean f16367ah = false;

    /* renamed from: o */
    boolean f16383o = true;

    /* renamed from: p */
    int f16384p = 0;

    /* renamed from: q */
    int f16385q = 0;

    /* renamed from: r */
    int f16386r = -1;

    /* renamed from: ai */
    private String f16368ai = "";

    /* renamed from: aj */
    private String f16369aj = "";

    /* renamed from: s */
    boolean f16387s = false;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: b */
    public StandardGSYVideoPlayer mo51765b() {
        return this;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void changeTextureViewShowType() {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public float getVolume() {
        return 0.0f;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public boolean isPlaying() {
        return false;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setControl(boolean z) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setCover(String str) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setLogo(String str) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setLoopPlay(boolean z) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setPlayerControllerCallBack(AbstractC5616c cVar) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setResolution(String str) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public /* bridge */ /* synthetic */ View getFullscreenButton() {
        return C5631d.super.getFullscreenButton();
    }

    /* renamed from: a */
    public void m51766a(boolean z) {
        this.f16372d = z;
    }

    /* renamed from: b */
    public void m51760b(boolean z) {
        this.f16373e = z;
    }

    /* renamed from: c */
    public void m51756c(boolean z) {
        this.f16376h = z;
    }

    public C5631d(Context context) {
        super(context);
    }

    /* renamed from: f */
    public int m51747f() {
        return C5201R.C5205layout.custom_view_video_player;
    }

    /* renamed from: a */
    protected void m51777a(Context context) {
        C5631d.super.init(context);
        m51728q();
        m51727r();
    }

    /* renamed from: g */
    public void m51744g() {
        C5631d.super.onPrepared();
        C1002b.m70391a("HVideoView").mo70352c("onPrepared", new Object[0]);
        setSeekMaxTime(f16333a);
        this.f16383o = getCurrentVideoHeight() > getCurrentVideoWidth();
        if (this.hasHeaderAdPlay) {
            this.f16352S.setVisibility(0);
            LinearLayout linearLayout = this.f16352S;
            C5448a.m52117a(linearLayout, "translationX", -linearLayout.getWidth(), 0.0f, 500);
            return;
        }
        m51739h(false);
        boolean z = this.f16376h;
        if (this.f16356W) {
            this.f16356W = false;
            mo51782a(1.0f, 0.0f, "倍速");
            C5628c.f16322f = 2;
        }
        AbstractC5658g gVar = this.f16370b;
        if (gVar != null) {
            gVar.onPrepared(getDuration());
            this.f16370b.sendVideoScreen(this.f16383o);
        }
        m51745f(isIfCurrentIsFullscreen());
    }

    /* renamed from: h */
    public int m51741h() {
        return this.f16386r;
    }

    /* renamed from: i */
    public void m51738i() {
        if (this.hasHeaderAdPlay) {
            if (this.f16352S.getVisibility() == 0) {
                LinearLayout linearLayout = this.f16352S;
                C5448a.m52117a(linearLayout, "translationX", 0.0f, -linearLayout.getWidth(), 500);
            }
            C5631d.super.onAutoCompletion();
            return;
        }
        C5631d.super.onAutoCompletion();
        release();
        if (!this.f16389u) {
            m51764b(6);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public boolean getVerticalScreen() {
        return this.f16383o;
    }

    /* renamed from: j */
    protected void m51736j() {
        C5631d.super.changeUiToPreparingShow();
        if (this.mLoadingProgressBar != null && (this.mLoadingProgressBar instanceof PlayerLoadingView)) {
            ((PlayerLoadingView) this.mLoadingProgressBar).setVisibility(0);
        }
    }

    /* renamed from: a */
    protected void m51783a(float f, float f2) {
        C5631d.super.touchSurfaceMoveFullLogic(f, f2);
        if (!this.mIfCurrentIsFullscreen || this.mLockCurScreen) {
            this.mChangeVolume = false;
            this.mBrightness = false;
            if (this.f16382n || this.mLockCurScreen) {
                this.mChangePosition = false;
            }
        }
    }

    /* renamed from: d */
    public void m51752d(boolean z) {
        this.f16361ab.setVisibility(z ? 0 : 8);
    }

    /* renamed from: a */
    protected void m51780a(float f, String str, int i, String str2, int i2) {
        if (this.f16381m.getVisibility() != 0 && i2 != 0) {
            m51752d(true);
            this.f16359Z.setVisibility(0);
            int i3 = (i * 100) / i2;
            this.f16359Z.findViewById(C5201R.C5204id.img_pre).setVisibility(8);
            TextView textView = (TextView) this.f16359Z.findViewById(C5201R.C5204id.tv_video_fast_time);
            textView.setVisibility(0);
            ((SeekBar) this.f16359Z.findViewById(C5201R.C5204id.fast_progress)).setProgress(i3);
            textView.setText(str);
            this.mProgressBar.setProgress(i3);
            this.mCurrentTimeTextView.setText(str);
        }
    }

    /* renamed from: k */
    protected void m51734k() {
        this.f16359Z.setVisibility(8);
        m51752d(false);
    }

    /* renamed from: a */
    protected void m51781a(float f, int i) {
        m51752d(true);
        this.f16359Z.setVisibility(0);
        ImageView imageView = (ImageView) this.f16359Z.findViewById(C5201R.C5204id.img_pre);
        imageView.setImageResource(C5201R.mipmap.playpage_ic_volume_big);
        imageView.setVisibility(0);
        this.f16359Z.findViewById(C5201R.C5204id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.f16359Z.findViewById(C5201R.C5204id.fast_progress)).setProgress(i);
    }

    /* renamed from: l */
    protected void m51733l() {
        this.f16359Z.setVisibility(8);
        m51752d(false);
    }

    /* renamed from: a */
    protected void m51784a(float f) {
        m51752d(true);
        this.f16359Z.setVisibility(0);
        ImageView imageView = (ImageView) this.f16359Z.findViewById(C5201R.C5204id.img_pre);
        imageView.setImageResource(C5201R.mipmap.playpage_ic_luminance_big);
        imageView.setVisibility(0);
        this.f16359Z.findViewById(C5201R.C5204id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.f16359Z.findViewById(C5201R.C5204id.fast_progress)).setProgress((int) (f * 100.0f));
    }

    /* renamed from: m */
    protected void m51732m() {
        this.f16359Z.setVisibility(8);
        m51752d(false);
    }

    /* renamed from: n */
    public boolean m51731n() {
        return this.mChangePosition;
    }

    /* renamed from: o */
    protected void m51730o() {
        if (this.f16370b != null && !this.mLockCurScreen) {
            if (this.f16343J.getVisibility() == 0) {
                this.mStartButton.setSelected(false);
                m51775a(this.f16343J, 8);
            }
            if (this.f16370b.isCanPlay()) {
                C5631d.super.touchDoubleUp();
            }
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void onVideoResume() {
        C5631d.super.onVideoResume();
        C1002b.m70391a("HVideoView").mo70352c("onVideoResume", new Object[0]);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void onVideoReset() {
        C5631d.super.onVideoReset();
        C1002b.m70391a("HVideoView").mo70352c("onVideoReset", new Object[0]);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void onVideoPause() {
        C5631d.super.onVideoPause();
        isLockLand();
        if (this.mThumbImageViewLayout != null && !this.f16376h && this.mTextureView != null && this.mThumbImageViewLayout.getVisibility() == 4) {
            setThumbImageView(new ImageView(getContext()));
            this.mThumbImageView.setClickable(false);
            this.mThumbImageViewLayout.setVisibility(0);
            this.mTextureView.m32982a(new AbstractC11648e() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.1
                @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11648e
                /* renamed from: a */
                public void mo32911a(Bitmap bitmap) {
                    if (bitmap != null) {
                        ((ImageView) C5631d.this.mThumbImageView).setImageBitmap(bitmap);
                    }
                }
            }, false);
        }
        C1002b.m70391a("HVideoView").mo70352c("onVideoPause", new Object[0]);
    }

    /* renamed from: p */
    public void m51729p() {
        C5631d.super.onVideoSizeChanged();
        C1002b.m70391a("HVideoView").mo70352c("onVideoSizeChanged", new Object[0]);
    }

    /* renamed from: q */
    public void m51728q() {
        this.f16388t = (ImageView) findViewById(C5201R.C5204id.tv_player_volume);
        this.f16390v = (ImageView) findViewById(C5201R.C5204id.iv_player_seek_to);
        this.f16391w = (ImageView) findViewById(C5201R.C5204id.iv_player_seek_back);
        this.f16392x = (ImageView) findViewById(C5201R.C5204id.iv_play_logo);
        this.f16393y = (TextView) findViewById(C5201R.C5204id.tv_player_resolution);
        this.f16336C = (RelativeLayout) findViewById(C5201R.C5204id.rl_error);
        this.f16337D = (LinearLayout) findViewById(C5201R.C5204id.ll_no_vip);
        this.f16338E = (TextView) findViewById(C5201R.C5204id.tv_player_no_vip);
        this.f16350Q = (TextView) findViewById(C5201R.C5204id.tv_login_desc);
        this.f16339F = (LinearLayout) findViewById(C5201R.C5204id.ll_no_network);
        this.f16340G = (ImageView) findViewById(C5201R.C5204id.iv_back);
        this.f16343J = (RelativeLayout) findViewById(C5201R.C5204id.rl_ads);
        this.f16344K = (ImageView) findViewById(C5201R.C5204id.iv_ads);
        this.f16345L = (ImageView) findViewById(C5201R.C5204id.iv_ads_close);
        this.f16346M = (TextView) findViewById(C5201R.C5204id.tv_player_no_network);
        this.f16354U = (TextView) findViewById(C5201R.C5204id.tv_player_speed);
        this.f16355V = (CustomPlayerDialogFrameLayout) findViewById(C5201R.C5204id.player_dialog_container);
        this.f16347N = (RelativeLayout) findViewById(C5201R.C5204id.rl_other_ads);
        this.f16348O = (ImageView) findViewById(C5201R.C5204id.iv_other_ads);
        this.f16349P = (ImageView) findViewById(C5201R.C5204id.iv_ads_other_close);
        this.f16357X = (RelativeLayout) findViewById(C5201R.C5204id.rl_left_container);
        this.f16358Y = (RelativeLayout) findViewById(C5201R.C5204id.rl_right_container);
        this.f16359Z = (LinearLayout) findViewById(C5201R.C5204id.ll_video_fast);
        this.f16352S = (LinearLayout) findViewById(C5201R.C5204id.layout_skip);
        this.f16353T = (LinearLayout) findViewById(C5201R.C5204id.layout_progress);
        this.f16361ab = (RelativeLayout) findViewById(C5201R.C5204id.black_mask);
        this.f16360aa = (RelativeLayout) findViewById(C5201R.C5204id.top_layout);
        this.f16362ac = (LinearLayout) findViewById(C5201R.C5204id.title_layout);
        this.f16363ad = (ImageView) findViewById(C5201R.C5204id.img_share);
        this.f16364ae = (ImageView) findViewById(C5201R.C5204id.img_error);
        this.f16365af = (ImageView) findViewById(C5201R.C5204id.img_setting);
        this.f16366ag = (LinearLayout) findViewById(C5201R.C5204id.ll_player_video_phone_info);
        this.f16381m = (RelativeLayout) findViewById(C5201R.C5204id.preview_layout);
        this.f16351R = new C5510a((TextView) this.f16366ag.findViewById(C5201R.C5204id.tv_player_video_time), this.mContext);
        this.f16351R.m52002a();
    }

    /* renamed from: r */
    public void m51727r() {
        this.mThumbImageViewLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.12
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return C5631d.this.findViewById(C5201R.C5204id.surface_container).dispatchTouchEvent(motionEvent);
            }
        });
        setDismissControlTime(5000);
        getBackButton().setImageResource(C5201R.C5203drawable.video_back);
        setNeedLockFull(true);
        getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.17
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C5631d.this.f16370b != null) {
                    C5631d.this.f16370b.onBackClick(C5631d.this.isIfCurrentIsFullscreen(), C5631d.this.isLockLand());
                }
            }
        });
        this.f16391w.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.18
            /* renamed from: a */
            public void m51714a(View view) {
                C5631d.this.m51722w();
            }
        });
        this.f16390v.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.19
            /* renamed from: a */
            public void m51713a(View view) {
                C5631d.this.m51723v();
            }
        });
        this.f16338E.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.20
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C5631d.this.m51776a(view);
            }
        });
        this.f16340G.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.21
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C5631d.this.f16370b != null) {
                    C5631d.this.f16370b.onBackClick(C5631d.this.isIfCurrentIsFullscreen(), C5631d.this.isLockLand());
                }
            }
        });
        this.f16345L.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.22
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C5631d.this.mStartButton.setSelected(false);
                C5631d dVar = C5631d.this;
                dVar.m51775a(dVar.f16343J, 8);
            }
        });
        this.f16346M.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.23
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C5631d.this.f16370b != null) {
                    C5631d dVar = C5631d.this;
                    dVar.f16375g = true;
                    dVar.f16370b.onRefresh(C5631d.this.f16378j);
                }
            }
        });
        this.f16344K.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.2
            /* renamed from: a */
            public void m51712a(View view) {
                C5631d.this.f16370b.onAdsCLick();
            }
        });
        this.f16348O.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.3
            /* renamed from: a */
            public void m51711a(View view) {
                C5631d.this.f16370b.onOtherAdsCLick();
            }
        });
        this.f16354U.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C5631d.this.f16370b.onSpeedClick();
            }
        });
        this.f16349P.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.5
            /* renamed from: a */
            public void m51710a(View view) {
                C5631d.this.f16349P.setSelected(false);
                C5631d dVar = C5631d.this;
                dVar.m51775a(dVar.f16347N, 8);
            }
        });
        this.f16363ad.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C5631d.this.f16370b.onShareClick();
            }
        });
        this.f16364ae.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C5631d.this.f16370b.onErrorClick();
            }
        });
        this.f16365af.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C5631d.this.m51786M();
            }
        });
        this.f16352S.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.-$$Lambda$d$mjpBjj0Hq1mR55RUaSm0NAf00SM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5631d.this.m51763b(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m51763b(View view) {
        this.f16352S.setVisibility(8);
        m51738i();
    }

    /* renamed from: a */
    protected void m51775a(View view, int i) {
        if (view != null) {
            boolean z = view.getVisibility() == i;
            C5631d.super.setViewShowState(view, i);
            if (!z && !this.f16389u && getCurrentState() != 1 && getCurrentState() != 3) {
                int id = view.getId();
                if (id == C5201R.C5204id.layout_top) {
                    if (i == 0) {
                        this.mTopContainer.setAnimation(C5448a.m52115c(150));
                        ((TextView) this.f16362ac.findViewById(C5201R.C5204id.tv_video_network)).setText(NetworkUtils.getNetText());
                        return;
                    }
                    this.mTopContainer.setAnimation(C5448a.m52114d(150));
                } else if (id != C5201R.C5204id.layout_bottom) {
                } else {
                    if (i == 0) {
                        this.mBottomContainer.setAnimation(C5448a.m52112f(150));
                    } else {
                        this.mBottomContainer.setAnimation(C5448a.m52113e(150));
                    }
                }
            }
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: c */
    public void mo51759c() {
        m51787L();
    }

    /* renamed from: L */
    private void m51787L() {
        hideAllWidget();
        C5628c cVar = new C5628c(getActivityContext());
        cVar.m51841a((AbstractC5667d) new C5628c.AbstractC5630b() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.9
            @Override // com.gen.p172mh.webapp_extensions.views.player.custom.C5628c.AbstractC5630b
            /* renamed from: a */
            public void mo51709a(float f, float f2, String str, int i) {
                C5631d.this.mo51782a(f, f2, str);
                C5631d.this.f16370b.onSpeedChange(i);
                C5631d.this.f16355V.m51822g();
            }
        });
        this.f16355V.m51836a(cVar);
        this.f16355V.setCallback(new CustomPlayerDialogFrameLayout.AbstractC5619a() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.10
            @Override // com.gen.p172mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout.AbstractC5619a
            /* renamed from: a */
            public void mo51716a() {
                C5631d.this.onClickUiToggle();
            }
        });
        this.f16355V.m51830b(true);
        this.f16355V.m51826d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m51786M() {
        hideAllWidget();
        C5625b bVar = new C5625b(getActivityContext(), this.f16380l.m51693a(), this.f16376h);
        bVar.m51841a((AbstractC5667d) new C5625b.AbstractC5627a() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.11
            @Override // com.gen.p172mh.webapp_extensions.views.player.custom.C5625b.AbstractC5627a
            /* renamed from: a */
            public void mo51717a(boolean z) {
                C5631d.this.f16370b.onCollectClick(z);
            }

            @Override // com.gen.p172mh.webapp_extensions.views.player.custom.C5625b.AbstractC5627a
            /* renamed from: a */
            public void mo51718a(int i) {
                GSYVideoType.setShowType(i == 1 ? -4 : i == 2 ? 4 : 0);
                C5631d.this.changeTextureViewShowType();
                if (C5631d.this.mTextureView != null) {
                    C5631d.this.mTextureView.m32990a();
                }
            }
        });
        this.f16355V.m51836a(bVar);
        this.f16355V.setCallback(new CustomPlayerDialogFrameLayout.AbstractC5619a() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.13
            @Override // com.gen.p172mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout.AbstractC5619a
            /* renamed from: a */
            public void mo51716a() {
                C5631d.this.onClickUiToggle();
            }
        });
        this.f16355V.m51830b(true);
        this.f16355V.m51826d();
    }

    /* renamed from: e */
    public void m51748e(boolean z) {
        this.f16380l.m51692a(z);
        if (this.f16355V.getContentView() != null && (this.f16355V.getContentView() instanceof C5625b) && this.f16355V.m51821h()) {
            ((C5625b) this.f16355V.getContentView()).m51806b(z);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: a */
    public void mo51782a(float f, float f2, String str) {
        C5631d.super.onVideoSpeedPlay(f);
        this.f16354U.setText(str);
    }

    /* renamed from: s */
    public int m51726s() {
        return C5201R.mipmap.play_ic_screen_full;
    }

    /* renamed from: t */
    public int m51725t() {
        return C5201R.mipmap.icon_player_closefull;
    }

    /* renamed from: u */
    public void m51724u() {
        if (this.mLockCurScreen) {
            this.mLockScreen.setImageResource(C5201R.mipmap.playpage_ic_open);
            this.mLockCurScreen = false;
        } else {
            this.mLockScreen.setImageResource(C5201R.mipmap.playpage_ic_locking);
            this.mLockCurScreen = true;
            hideAllWidget();
        }
        setLockLand(this.mLockCurScreen);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setPreViewList(String str, List list, int i) {
        ((TextView) this.f16381m.findViewById(C5201R.C5204id.tv_preview_time)).setText(CommonUtil.stringForTime(i));
        C5660i.m51703a(str, list, (ImageView) this.f16381m.findViewById(C5201R.C5204id.preview_image));
    }

    /* renamed from: a */
    public void m51773a(SeekBar seekBar, int i) {
        float dimension = getResources().getDimension(C5201R.dimen.seekbarEx);
        float width = ((seekBar.getWidth() - (dimension * 2.0f)) / 100.0f) * i;
        int duration = (i * getDuration()) / 100;
        int[] iArr = new int[2];
        seekBar.getLocationInWindow(iArr);
        float dimension2 = getResources().getDimension(isIfCurrentIsFullscreen() ? C5201R.dimen.land_preview_with : C5201R.dimen.preview_with);
        float f = ((iArr[0] + dimension) + width) - (dimension2 / 2.0f);
        AbstractC5658g gVar = this.f16370b;
        if (gVar != null) {
            gVar.requestPreview(duration, getDuration());
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f16381m.getLayoutParams();
        if (f < iArr[0]) {
            f = iArr[0];
        }
        if (f > (iArr[0] + seekBar.getWidth()) - dimension2) {
            f = (iArr[0] + seekBar.getWidth()) - dimension2;
        }
        layoutParams.leftMargin = (int) f;
        this.f16381m.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public void m51774a(SeekBar seekBar) {
        C5631d.super.onStartTrackingTouch(seekBar);
        cancelDismissControlViewTimer();
        if (this.f16370b.isCanPreview()) {
            ImageView imageView = (ImageView) this.f16381m.findViewById(C5201R.C5204id.preview_image);
            float dimension = getResources().getDimension(C5201R.dimen.preview_with);
            if (isIfCurrentIsFullscreen()) {
                dimension = getResources().getDimension(C5201R.dimen.land_preview_with);
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.width = (int) dimension;
            double d = layoutParams.width;
            Double.isNaN(d);
            layoutParams.height = (int) (d / 1.77d);
            imageView.setLayoutParams(layoutParams);
            this.f16381m.setVisibility(0);
            m51752d(true);
            m51773a(seekBar, seekBar.getProgress());
        }
    }

    /* renamed from: b */
    public void m51762b(SeekBar seekBar) {
        C5631d.super.onStopTrackingTouch(seekBar);
        startDismissControlViewTimer();
        int progress = (seekBar.getProgress() * getDuration()) / 100;
        this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(progress));
        this.f16384p = progress;
        if (this.f16370b.isCanPreview()) {
            this.f16381m.setVisibility(8);
            m51752d(false);
        }
    }

    /* renamed from: a */
    public void m51772a(SeekBar seekBar, int i, boolean z) {
        C5631d.super.onProgressChanged(seekBar, i, z);
        if (z && this.f16370b.isCanPreview()) {
            m51773a(seekBar, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m51778a(int r3, int r4, int r5, int r6) {
        /*
            r2 = this;
            boolean r0 = r2.mChangePosition
            if (r0 == 0) goto L5
            return
        L5:
            com.gen.p172mh.webapp_extensions.views.player.custom.C5631d.super.setProgressAndTime(r3, r4, r5, r6)
            int r3 = r2.mCurrentState
            r4 = 7
            if (r3 == r4) goto L5f
            if (r5 == r6) goto L5f
            int r3 = r2.f16384p
            int r3 = r5 - r3
            r4 = 1000(0x3e8, float:1.401E-42)
            if (r3 < r4) goto L1e
            int r3 = r2.f16385q
            int r3 = r3 + r4
            r2.f16385q = r3
            r2.f16384p = r5
        L1e:
            boolean r3 = r2.f16376h
            r4 = 0
            if (r3 != 0) goto L4c
            boolean r3 = r2.f16389u
            if (r3 != 0) goto L4c
            long r5 = r2.f16379k
            r0 = -1
            int r3 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r3 == 0) goto L4c
            int r3 = r2.f16385q
            long r0 = (long) r3
            int r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r3 < 0) goto L4c
            android.widget.ImageView r3 = r2.f16349P
            boolean r3 = r3.isSelected()
            if (r3 == 0) goto L4c
            int r3 = r2.getCurrentState()
            r5 = 2
            if (r3 != r5) goto L4c
            r3 = 1
            r2.f16387s = r3
            r2.m51754d(r4)
            goto L53
        L4c:
            r2.f16387s = r4
            r3 = 8
            r2.m51754d(r3)
        L53:
            int r3 = r2.mCurrentState
            r4 = 6
            if (r3 != r4) goto L5f
            android.widget.SeekBar r3 = r2.mProgressBar
            r4 = 100
            r3.setProgress(r4)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.p172mh.webapp_extensions.views.player.custom.C5631d.m51778a(int, int, int, int):void");
    }

    /* renamed from: v */
    public void m51723v() {
        int duration = getDuration();
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying() + 15000;
        if (currentPositionWhenPlaying < duration) {
            seekTo(currentPositionWhenPlaying);
        }
    }

    /* renamed from: w */
    public void m51722w() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying() - 15000;
        if (currentPositionWhenPlaying >= 0) {
            seekTo(currentPositionWhenPlaying);
        }
    }

    /* renamed from: x */
    public void m51721x() {
        C5622a aVar = new C5622a(this.mContext, this.f16334A);
        aVar.m51840a((C5622a) this.f16371c);
        aVar.m51841a((AbstractC5667d) new C5622a.AbstractC5624a() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.14
            @Override // com.gen.p172mh.webapp_extensions.views.player.custom.C5622a.AbstractC5624a
            /* renamed from: a */
            public void mo51715a(int i) {
                C5665k kVar = C5631d.this.f16371c.get(i);
                if (kVar.m51694e() == C5631d.this.f16334A) {
                    return;
                }
                if (StringUtils.isNotEmpty(kVar.m51697b()) && !kVar.m51695d()) {
                    C5631d.this.mo51779a(kVar.m51694e());
                } else if (C5631d.this.f16370b != null) {
                    C5631d.this.f16370b.onClarityClick(kVar);
                }
            }
        });
        this.f16355V.m51836a(aVar);
        this.f16355V.m51837a().m51830b(true).m51826d();
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: a */
    public void mo51779a(int i) {
        if (this.f16355V.getContentView() instanceof C5622a) {
            this.f16355V.m51822g();
        }
        if (this.f16370b != null) {
            this.f16334A = i;
            if (getCurrentPositionWhenPlaying() != 0) {
                this.f16377i = getCurrentPositionWhenPlaying();
            }
            onVideoReset();
            setUp(this.f16370b.provideResource(i), this.mCache, this.mCachePath, this.mTitle);
            setSeekOnStart(this.f16377i);
            startPlayLogic();
            C5665k a = C5664j.m51699a(this.f16371c, i);
            this.f16393y.setText(a.m51698a());
            ToastUtils.showShort(String.format("已成功切换到%s", a.m51698a()));
            this.f16370b.onClarityChange(i);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: d */
    public void mo51755d() {
        int i = 0;
        this.f16389u = false;
        m51775a(this.mLockScreen, 0);
        m51775a(this.mFullscreenButton, 8);
        m51775a(this.f16392x, 0);
        if (getCurrentState() != 5 || !this.mStartButton.isSelected()) {
            i = 8;
        }
        m51750e(i);
        if (this.f16349P.isSelected()) {
            m51754d(this.f16343J.getVisibility());
        }
        getBackButton().setImageResource(C5201R.C5203drawable.video_back);
        this.f16340G.setImageResource(C5201R.C5203drawable.video_back);
        this.f16355V.m51827c(true);
        m51745f(!this.f16383o);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void release() {
        C5631d.super.release();
        if (this.mThumbImageViewLayout != null) {
            this.mThumbImageViewLayout.removeAllViews();
        }
        RelativeLayout relativeLayout = this.f16343J;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        C5510a aVar = this.f16351R;
        if (aVar != null) {
            aVar.m52000b();
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: e */
    public void mo51751e() {
        this.f16389u = false;
        m51775a(this.mFullscreenButton, 0);
        m51775a(this.f16392x, 0);
        m51750e((getCurrentState() != 5 || !this.mStartButton.isSelected()) ? 8 : 0);
        if (this.f16349P.isSelected()) {
            m51754d(this.f16347N.getVisibility());
        }
        getBackButton().setImageResource(C5201R.C5203drawable.video_back);
        this.f16340G.setImageResource(C5201R.C5203drawable.video_back);
        m51775a(this.mLockScreen, 8);
        m51745f(false);
        this.mFullscreenButton.setImageResource(m51726s());
        this.f16355V.m51827c(false);
        if (this.f16341H || this.f16342I) {
            m51775a(this.f16336C, 0);
            m51775a(this.f16392x, 8);
        }
    }

    /* renamed from: f */
    public void m51745f(boolean z) {
        int i = 0;
        this.f16362ac.setVisibility(z ? 0 : 8);
        this.f16366ag.setVisibility(z ? 0 : 8);
        this.f16365af.setVisibility((z || this.f16376h) ? 0 : 8);
        ImageView imageView = this.f16364ae;
        if (z || this.f16376h) {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setIfCurrentIsFullscreen(boolean z) {
        C5631d.super.setIfCurrentIsFullscreen(z);
        this.mFullscreenButton.setVisibility(z ? 8 : 0);
        int a = (int) C5450c.m52105a(getContext(), 30.0f);
        if (z) {
            getFullscreenButton().setImageResource(m51725t());
            if (!this.f16383o) {
                this.f16357X.setPadding(a, 0, 0, 0);
                this.f16358Y.setPadding(0, 0, a, 0);
                return;
            }
            return;
        }
        getFullscreenButton().setImageResource(m51726s());
        this.f16357X.setPadding(0, 0, 0, 0);
        this.f16358Y.setPadding(0, 0, 0, 0);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void startClick(View.OnClickListener onClickListener) {
        getFullscreenButton().setOnClickListener(onClickListener);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void hideAllWidget() {
        C5631d.super.hideAllWidget();
        m51775a(this.f16388t, 4);
        if (this.f16389u) {
            m51775a(this.f16392x, 8);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void onClickUiToggle() {
        if (!this.f16389u) {
            C5631d.super.onClickUiToggle();
        }
    }

    /* renamed from: y */
    protected void m51720y() {
        if (this.mStartButton instanceof ImageView) {
            ImageView imageView = (ImageView) this.mStartButton;
            if (this.mCurrentState == 2) {
                this.mStartButton.setSelected(true);
                m51750e(8);
                imageView.setImageResource(C5201R.mipmap.icon_player_pause_big);
            } else {
                imageView.setImageResource(C5201R.mipmap.icon_player_play_big);
                this.mStartButton.setSelected(false);
            }
        }
        AbstractC5658g gVar = this.f16370b;
        if (gVar != null) {
            gVar.setStatus(this.mCurrentState);
        }
    }

    /* renamed from: z */
    public void m51719z() {
        C5631d.super.clickStartIcon();
    }

    /* renamed from: A */
    protected void m51798A() {
        C5631d.super.changeUiToCompleteShow();
        if (this.mLoadingProgressBar instanceof PlayerLoadingView) {
            ((PlayerLoadingView) this.mLoadingProgressBar).setVisibility(8);
        }
    }

    /* renamed from: B */
    protected void m51797B() {
        C5631d.super.changeUiToPauseShow();
        if (this.mLoadingProgressBar instanceof PlayerLoadingView) {
            ((PlayerLoadingView) this.mLoadingProgressBar).setVisibility(8);
        }
        this.mStartButton.setSelected(true);
        if (!this.f16389u && this.f16386r == 2) {
            m51750e(0);
        }
        this.f16386r = getCurrentState();
        this.mThumbImageViewLayout.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.15
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    /* renamed from: C */
    protected void m51796C() {
        C5631d.super.changeUiToPauseClear();
    }

    /* renamed from: D */
    protected void m51795D() {
        C5631d.super.changeUiToPlayingBufferingShow();
        m51775a(this.f16388t, 0);
        if (this.mLoadingProgressBar instanceof PlayerLoadingView) {
            ((PlayerLoadingView) this.mLoadingProgressBar).setVisibility(0);
        }
    }

    /* renamed from: E */
    protected void m51794E() {
        C5631d.super.changeUiToPlayingBufferingClear();
        m51775a(this.f16388t, 4);
    }

    /* renamed from: F */
    protected void m51793F() {
        C5631d.super.changeUiToPlayingShow();
        this.f16386r = getCurrentState();
        m51775a(this.f16388t, 0);
        if (this.f16389u) {
            hideAllWidget();
        }
        if (this.mLoadingProgressBar instanceof PlayerLoadingView) {
            ((PlayerLoadingView) this.mLoadingProgressBar).setVisibility(8);
        }
    }

    /* renamed from: G */
    protected void m51792G() {
        C5631d.super.changeUiToPlayingClear();
        m51775a(this.f16388t, 4);
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    protected void m51764b(int i) {
        C5631d.super.setStateAndUi(i);
        if (i == 2 && this.mThumbImageViewLayout != null) {
            this.mThumbImageViewLayout.setVisibility(4);
        }
        if (this.f16389u) {
            hideAllWidget();
        }
        if ((getCurrentState() == 6 || getCurrentState() == 7) && !NetworkUtils.isConnected() && !this.f16376h) {
            m51789J();
        }
    }

    /* renamed from: c */
    public void m51758c(int i) {
        this.f16374f = i;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public int getCurPosition() {
        if (!isInPlayingState()) {
            return -1;
        }
        if (!this.hasHeaderAdPlay && getCurrentState() != 6) {
            return getCurrentPositionWhenPlaying();
        }
        return 0;
    }

    /* renamed from: d */
    public void m51754d(int i) {
        if (this.f16373e) {
            if (i == 0) {
                if (this.f16348O.getDrawable() == null) {
                    try {
                        SelectionSpec.getInstance().imageEngine.load(getContext(), this.f16348O, this.f16369aj);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                C5657f.m51707a(isIfCurrentIsFullscreen(), getContext(), this.f16347N);
            }
            m51775a(this.f16347N, i);
        }
    }

    /* renamed from: e */
    public void m51750e(int i) {
        if (this.f16372d) {
            if (i == 0) {
                if (this.f16347N.getVisibility() == 0) {
                    m51754d(8);
                }
                if (this.f16344K.getDrawable() == null) {
                    try {
                        SelectionSpec.getInstance().imageEngine.load(getContext(), this.f16344K, this.f16368ai);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                C5657f.m51706a(isIfCurrentIsFullscreen(), this.f16383o, getContext(), this.f16343J);
            } else if (this.f16387s && getCurrentState() == 2) {
                m51754d(0);
            }
            m51775a(this.f16343J, i);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setStatusListener(AbstractC5658g gVar) {
        this.f16370b = gVar;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setResolutions(List<C5665k> list, String str, File file) {
        m51767a(list, str, file);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: a */
    public void mo51785a() {
        m51724u();
    }

    /* renamed from: H */
    public int m51791H() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 1;
        while (true) {
            if (i <= 4) {
                for (int i2 = 0; i2 < this.f16371c.size(); i2++) {
                    int e = this.f16371c.get(i2).m51694e();
                    if (e == i && StringUtils.isNotEmpty(this.f16371c.get(i2).m51697b())) {
                        int i3 = this.f16334A;
                        if (e < i3) {
                            arrayList.add(Integer.valueOf(i));
                        } else if (e <= i3) {
                            return i3;
                        } else {
                            arrayList2.add(Integer.valueOf(i));
                        }
                    }
                }
                i++;
            } else if (!arrayList.isEmpty()) {
                this.f16334A = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
                return this.f16334A;
            } else if (!arrayList2.isEmpty()) {
                this.f16334A = ((Integer) arrayList2.get(0)).intValue();
                return this.f16334A;
            } else {
                if (!this.f16376h) {
                    ToastUtils.showShort("获取分辨率出错，请重试");
                }
                return 0;
            }
        }
    }

    /* renamed from: a */
    public void m51767a(List<C5665k> list, String str, File file) {
        int H;
        m51769a(str);
        m51790I();
        this.f16371c = list;
        if (this.f16371c.size() > 0 && (H = m51791H()) != 0) {
            m51768a(this.f16370b.provideResource(H), true, file);
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    break;
                } else if (list.get(i).m51694e() == H) {
                    this.f16393y.setText(list.get(i).m51698a());
                    break;
                } else {
                    i++;
                }
            }
            this.f16349P.setSelected(true);
            this.f16341H = false;
            m51788K();
            this.f16393y.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.d.16
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C5631d.this.f16370b != null && !C5631d.this.f16376h) {
                        C5631d.this.m51721x();
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m51768a(String str, boolean z, File file) {
        if (!StringUtils.isNotEmpty(this.f16394z) || this.f16374f != 0) {
            setUp(str, z, file, "");
            startPlayLogic();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f16394z);
        arrayList.add(str);
        setupTwoMovie(arrayList, z, file);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public boolean setUp(String str, boolean z, String str2) {
        this.f16349P.setSelected(true);
        return C5631d.super.setUp(str, z, str2);
    }

    /* renamed from: I */
    public void m51790I() {
        this.f16341H = false;
        this.f16342I = false;
        this.f16386r = -1;
        m51788K();
        m51754d(8);
        onVideoReset();
        m51739h(true);
        GSYVideoType.setShowType(0);
        this.f16355V.m51834a(false);
        this.f16335B = this.mAudioManager.getStreamVolume(3) == 0;
        this.f16356W = true;
        this.f16377i = 0L;
        this.f16384p = 0;
        this.f16385q = 0;
        this.f16387s = false;
    }

    /* renamed from: a */
    public void m51769a(String str) {
        TextView textView = (TextView) this.f16362ac.findViewById(C5201R.C5204id.tv_video_title);
        textView.setText(str);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setSingleLine(true);
        textView.setSelected(true);
    }

    /* renamed from: J */
    public void m51789J() {
        if (getCurrentPositionWhenPlaying() > 0) {
            this.f16378j = getCurrentPositionWhenPlaying();
        }
        if (!this.f16376h) {
            onVideoReset();
            this.f16342I = true;
            m51775a(this.f16337D, this.f16341H ? 0 : 8);
            m51775a(this.f16339F, 0);
            if (!this.f16389u) {
                m51775a(this.f16336C, 0);
                m51775a(this.f16392x, 8);
            }
        }
    }

    /* renamed from: K */
    public void m51788K() {
        m51775a(this.f16337D, 8);
        m51775a(this.f16339F, 8);
        m51775a(this.f16336C, 8);
        if (!this.f16389u) {
            m51775a(this.f16392x, 0);
        }
    }

    /* renamed from: a */
    public void m51776a(View view) {
        AbstractC5658g gVar = this.f16370b;
        if (gVar != null) {
            gVar.jumpToVip();
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setAdsUrl(String str) {
        this.f16372d = true;
        this.f16368ai = str;
        ((RoundCornerImageView) this.f16344K).m52017a(6.0f);
        try {
            SelectionSpec.getInstance().imageEngine.load(this.mContext, this.f16344K, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setOtherAdsUrl(String str, long j) {
        this.f16373e = true;
        this.f16369aj = str;
        ((RoundCornerImageView) this.f16348O).m52017a(6.0f);
        try {
            SelectionSpec.getInstance().imageEngine.load(this.mContext, this.f16348O, str);
            this.f16379k = j * 1000;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m51770a(C5666l lVar) {
        this.f16380l = lVar;
        this.f16367ah = (lVar.m51691b().m51705a() == null || lVar.m51691b().m51705a().m51708a() == null) ? false : true;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setCollection(boolean z) {
        m51748e(z);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setHeaderVodUrl(String str) {
        this.f16394z = str;
    }

    /* renamed from: g */
    public void m51742g(boolean z) {
        this.f16350Q.setVisibility(z ? 0 : 8);
    }

    /* renamed from: h */
    public void m51739h(boolean z) {
        this.f16352S.setVisibility(4);
        int i = 0;
        this.f16353T.setVisibility(!z ? 0 : 8);
        this.f16391w.setVisibility(!z ? 0 : 8);
        this.f16390v.setVisibility(!z ? 0 : 8);
        this.f16354U.setVisibility(!z ? 0 : 8);
        TextView textView = this.f16393y;
        if (z) {
            i = 8;
        }
        textView.setVisibility(i);
    }
}
