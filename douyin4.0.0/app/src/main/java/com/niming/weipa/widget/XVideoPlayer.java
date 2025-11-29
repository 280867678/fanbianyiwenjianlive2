package com.niming.weipa.widget;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.niming.framework.p291a.C5132b;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.utils.CommonExt;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.wechat.gogogo_0423.R;
import com.yalantis.ucrop.view.CropImageView;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* loaded from: classes2.dex */
public class XVideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: b */
    public static final int f33009b = 3;

    /* renamed from: bI */
    private TextView f33011bI;

    /* renamed from: bJ */
    private TextView f33012bJ;

    /* renamed from: bK */
    private TextView f33013bK;

    /* renamed from: bL */
    private View f33014bL;

    /* renamed from: bM */
    private TextView f33015bM;

    /* renamed from: bN */
    private TextView f33016bN;

    /* renamed from: bP */
    private VideoDetails f33018bP;

    /* renamed from: bU */
    private AbstractC6624a f33023bU;

    /* renamed from: c */
    AbstractC6625b f33024c;

    /* renamed from: d */
    private ImageView f33025d;

    /* renamed from: e */
    private RelativeLayout f33026e;

    /* renamed from: f */
    private RelativeLayout f33027f;

    /* renamed from: g */
    private ConstraintLayout f33028g;

    /* renamed from: a */
    private boolean f33010a = true;

    /* renamed from: bO */
    private int f33017bO = -1;

    /* renamed from: bQ */
    private String f33019bQ = "余额不足，去充值";

    /* renamed from: bR */
    private final int f33020bR = 0;

    /* renamed from: bS */
    private final int f33021bS = 1;

    /* renamed from: bT */
    private final int f33022bT = 2;

    /* renamed from: com.niming.weipa.widget.XVideoPlayer$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6624a {
        /* renamed from: a */
        void mo6142a();

        /* renamed from: a */
        void mo6141a(VideoDetails videoDetails);

        /* renamed from: a */
        void mo6140a(VideoDetails videoDetails, boolean z);

        /* renamed from: b */
        void mo6139b();
    }

    /* renamed from: com.niming.weipa.widget.XVideoPlayer$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6625b {
        /* renamed from: a */
        void m6138a();

        /* renamed from: a */
        void m6137a(boolean z, boolean z2);

        /* renamed from: b */
        void m6136b();
    }

    public XVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public XVideoPlayer(Context context) {
        super(context);
    }

    public XVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4351a(Context context) {
        super.mo4351a(context);
        this.f33025d = (ImageView) findViewById(R.id.thumbImage);
        this.f33026e = (RelativeLayout) findViewById(R.id.rlRootContainer);
        this.f33027f = (RelativeLayout) findViewById(R.id.thumb);
        this.f33028g = (ConstraintLayout) findViewById(R.id.llTipsContainer);
        this.f33011bI = (TextView) findViewById(R.id.tvNeedDiamond);
        this.f33012bJ = (TextView) findViewById(R.id.tvDiamondHaveVip);
        this.f33013bK = (TextView) findViewById(R.id.tvNeedVip);
        this.f33014bL = findViewById(R.id.viewNeedVip);
        this.f33016bN = (TextView) findViewById(R.id.tvNeedVipTips);
        this.f33015bM = (TextView) findViewById(R.id.tvInternetError);
        if (this.f34234bm) {
            this.f33026e.setBackgroundColor(Color.parseColor("#000000"));
            this.f33027f.setBackgroundColor(Color.parseColor("#000000"));
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getShrinkImageRes() {
        return this.f34177ac == -1 ? R.drawable.icon_video_enlarge : this.f34177ac;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getEnlargeImageRes() {
        return this.f34178ad == -1 ? R.drawable.icon_video_enlarge : this.f34178ad;
    }

    public ImageView getThumbImage() {
        return this.f33025d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4346a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4346a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        ((XVideoPlayer) gSYBaseVideoPlayer2).f33010a = ((XVideoPlayer) gSYBaseVideoPlayer).f33010a;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f33010a) {
            return super.onTouch(view, motionEvent);
        }
        return false;
    }

    public long getCurrentPosition() {
        return this.f34230bi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: d */
    public void mo4325d() {
        Debuger.m5499a("changeUiToPreparingShow");
        if (!this.f33010a) {
            mo5054a((View) this.f34164aI, 4);
            mo5054a((View) this.f34165aJ, 4);
            mo5054a(this.f34199ay, 4);
            mo5054a(this.f34156aA, 0);
            mo5054a((View) this.f34166aK, 4);
            mo5054a(this.f34167aL, 4);
            mo5054a(this.f34160aE, 8);
            if ((this.f34156aA instanceof ENDownloadView) && ((ENDownloadView) this.f34156aA).getCurrentState() == 0) {
                ((ENDownloadView) this.f34156aA).m1938b();
                return;
            }
            return;
        }
        super.mo4325d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: m */
    public void mo4315m() {
        if (!this.f33010a) {
            Debuger.m5499a("changeUiToPlayingBufferingShow");
            mo5054a((View) this.f34164aI, 4);
            mo5054a((View) this.f34165aJ, 4);
            mo5054a(this.f34199ay, 4);
            mo5054a(this.f34156aA, 0);
            mo5054a((View) this.f34166aK, 4);
            mo5054a(this.f34167aL, 4);
            mo5054a(this.f34160aE, 8);
            if ((this.f34156aA instanceof ENDownloadView) && ((ENDownloadView) this.f34156aA).getCurrentState() == 0) {
                ((ENDownloadView) this.f34156aA).m1938b();
                return;
            }
            return;
        }
        super.mo4315m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: f */
    public void mo4322f() {
        if (!this.f33010a) {
            Debuger.m5499a("changeUiToPauseShow");
            mo5054a((View) this.f34164aI, 4);
            mo5054a((View) this.f34165aJ, 4);
            mo5054a(this.f34199ay, 4);
            mo5054a(this.f34156aA, 4);
            mo5054a((View) this.f34166aK, 4);
            mo5054a(this.f34167aL, 4);
            mo5054a(this.f34160aE, 8);
            if (this.f34156aA instanceof ENDownloadView) {
                ((ENDownloadView) this.f34156aA).m1936c();
            }
            mo5098b();
            m5009aw();
            return;
        }
        super.mo4322f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: k */
    public void mo4317k() {
        if (!this.f33010a) {
            mo5054a((View) this.f34164aI, 4);
            mo5054a((View) this.f34165aJ, 4);
            mo5054a(this.f34199ay, 4);
            mo5054a(this.f34156aA, 4);
            mo5054a((View) this.f34166aK, 4);
            mo5054a(this.f34167aL, 4);
            mo5054a(this.f34160aE, (!this.f34234bm || !this.f34197aw) ? 8 : 0);
            if (this.f34156aA instanceof ENDownloadView) {
                ((ENDownloadView) this.f34156aA).m1936c();
            }
            mo5098b();
            return;
        }
        super.mo4317k();
    }

    /* renamed from: a */
    public void m6148a(int i) {
        this.f33015bM.setVisibility(8);
        this.f33013bK.setVisibility(8);
        this.f33011bI.setVisibility(8);
        this.f33012bJ.setVisibility(8);
        this.f33014bL.setVisibility(8);
        this.f33016bN.setVisibility(8);
        this.f33028g.setBackgroundColor(Color.parseColor("#33000000"));
        switch (i) {
            case 0:
                this.f33015bM.setText("没有网络,请检查网络");
                this.f33015bM.setVisibility(0);
                return;
            case 1:
                this.f33013bK.setVisibility(0);
                this.f33014bL.setVisibility(0);
                this.f33014bL.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.XVideoPlayer.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (!C5132b.m12191b().m12190c() && XVideoPlayer.this.f33023bU != null) {
                            XVideoPlayer.this.f33023bU.mo6142a();
                        }
                    }
                });
                return;
            case 2:
                if ("y".equals(CommonExt.m6550a().getIs_vip())) {
                    this.f33013bK.setVisibility(0);
                    this.f33014bL.setVisibility(0);
                    this.f33016bN.setVisibility(0);
                    TextView textView = this.f33013bK;
                    textView.setText("VIP" + this.f33018bP.getVip_coins() + "钻石 ");
                    TextView textView2 = this.f33016bN;
                    textView2.setText("原价" + this.f33018bP.getCoins() + "钻石");
                    this.f33016bN.getPaint().setFlags(17);
                    this.f33014bL.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.XVideoPlayer.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (!C5132b.m12191b().m12190c() && XVideoPlayer.this.f33023bU != null) {
                                XVideoPlayer.this.f33023bU.mo6140a(XVideoPlayer.this.f33018bP, XVideoPlayer.this.f33013bK.getText().toString().equals(XVideoPlayer.this.f33019bQ));
                            }
                        }
                    });
                    return;
                }
                this.f33011bI.setVisibility(0);
                this.f33012bJ.setVisibility(0);
                TextView textView3 = this.f33011bI;
                textView3.setText(this.f33018bP.getCoins() + "钻石购买");
                TextView textView4 = this.f33012bJ;
                textView4.setText("开通VIP" + this.f33018bP.getVip_coins() + "钻石");
                this.f33011bI.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.XVideoPlayer.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (XVideoPlayer.this.f33023bU != null) {
                            XVideoPlayer.this.f33023bU.mo6141a(XVideoPlayer.this.f33018bP);
                        }
                    }
                });
                this.f33012bJ.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.XVideoPlayer.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (XVideoPlayer.this.f33023bU != null) {
                            XVideoPlayer.this.f33023bU.mo6139b();
                        }
                    }
                });
                return;
            case 3:
                this.f33028g.setBackgroundColor(Color.parseColor("#00000000"));
                return;
            default:
                return;
        }
    }

    public void setOnErrorOption(AbstractC6624a aVar) {
        this.f33023bU = aVar;
    }

    public void setCoinNotEnoughtText(String str) {
        this.f33019bQ = str;
        this.f33013bK.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: b */
    public void mo5098b() {
        if (this.f34199ay instanceof ENPlayView) {
            ENPlayView eNPlayView = (ENPlayView) this.f34199ay;
            eNPlayView.setDuration(CropImageView.f35066b);
            if (this.f34223bb == 2) {
                eNPlayView.m1928a();
            } else if (this.f34223bb == 7) {
                eNPlayView.m1925b();
            } else {
                eNPlayView.m1925b();
            }
        } else if (this.f34199ay instanceof ImageView) {
            ImageView imageView = (ImageView) this.f34199ay;
            if (this.f34223bb == 2) {
                imageView.setImageResource(R.drawable.video_click_pause_selector);
            } else if (this.f34223bb == 7) {
                imageView.setVisibility(8);
                if (this.f34217bC.equals("NONE")) {
                    m6148a(0);
                    return;
                }
                switch (this.f33017bO) {
                    case 1001:
                        m6148a(1);
                        return;
                    case 1002:
                        m6148a(2);
                        return;
                    default:
                        return;
                }
            } else {
                imageView.setImageResource(R.drawable.video_click_play_selector);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: a */
    public void mo4353a(int i, int i2) {
        if (i == 99999) {
            this.f33017bO = i2;
        }
        if (this.f34237bp) {
            this.f34237bp = false;
            m5024aE();
            if (this.f34219bE != null) {
                this.f34219bE.mo5603g(this.f34247bz, this.f34216bB, this);
                return;
            }
            return;
        }
        if (!(i == 38 || i == -38)) {
            try {
                setStateAndUi(7);
                m5023aF();
            } catch (Exception e) {
                Log.e("--test--", "--onerror:  " + e.getLocalizedMessage());
            }
            if (this.f34219bE != null) {
                this.f34219bE.mo5603g(this.f34247bz, this.f34216bB, this);
            }
        }
        if (this.f34196av) {
            mo5060O();
            this.f34160aE.setVisibility(8);
        }
    }

    public void setPermission(VideoDetails videoDetails) {
        this.f33018bP = videoDetails;
        if (videoDetails.getAuth_error() != null) {
            mo4353a(99999, videoDetails.getAuth_error().getKey());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener
    /* renamed from: a */
    public void mo5068a(Surface surface) {
        super.mo5068a(surface);
        if (this.f34166aK != null && this.f34166aK.getVisibility() == 0) {
            this.f34166aK.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5054a(View view, int i) {
        if (view == this.f34166aK && i != 0) {
            return;
        }
        if (view == this.f34167aL && i == 0) {
            view.setVisibility(4);
        } else {
            super.mo5054a(view, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo4350a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a = super.mo4350a(context, z, z2);
        if (a != null) {
            XVideoPlayer xVideoPlayer = (XVideoPlayer) a;
            xVideoPlayer.setLockClickListener(this.f34171aP);
            xVideoPlayer.setNeedLockFull(m5039av());
            m6143e(xVideoPlayer);
            xVideoPlayer.setxVideoPlayerListener(this.f33024c);
        }
        return a;
    }

    /* renamed from: e */
    private void m6143e(XVideoPlayer xVideoPlayer) {
        if (this.f34102q != null) {
            xVideoPlayer.setBottomProgressBarDrawable(this.f34102q);
        }
        if (!(this.f34103r == null || this.f34104s == null)) {
            xVideoPlayer.m5104a(this.f34103r, this.f34104s);
        }
        if (this.f34105t != null) {
            xVideoPlayer.setDialogVolumeProgressBar(this.f34105t);
        }
        if (this.f34106u != null) {
            xVideoPlayer.setDialogProgressBar(this.f34106u);
        }
        if (this.f34107v >= 0 && this.f34108w >= 0) {
            xVideoPlayer.m5097c(this.f34107v, this.f34108w);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }

    public void setClickEnable(boolean z) {
        this.f33010a = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: W_ */
    public void mo5058W_() {
        if (this.f33010a) {
            super.mo5058W_();
        }
    }

    public void setxVideoPlayerListener(AbstractC6625b bVar) {
        this.f33024c = bVar;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: U_ */
    public void mo4357U_() {
        super.mo4357U_();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return this.f34234bm ? R.layout.video_layout_x_player : R.layout.video_layout_x_player;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        int duration = getDuration();
        if (duration > 0) {
            this.f34161aF.setText(CommonUtil.m5519a((int) ((i / 100.0f) * duration)));
        }
    }
}
