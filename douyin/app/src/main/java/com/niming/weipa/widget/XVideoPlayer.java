package com.niming.weipa.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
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
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.utils.j;
import com.shuyu.gsyvideoplayer.g.h;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.wechat.zeroone_twenty_five_0125.R;
import com.yalantis.ucrop.view.CropImageView;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* loaded from: classes2.dex */
public class XVideoPlayer extends StandardGSYVideoPlayer {
    public static final int f3 = 3;
    private ImageView N2;
    private RelativeLayout O2;
    private RelativeLayout P2;
    private ConstraintLayout Q2;
    private TextView R2;
    private TextView S2;
    private TextView T2;
    private View U2;
    private TextView V2;
    private TextView W2;
    private VideoDetails Y2;
    private e d3;
    f e3;
    private boolean M2 = true;
    private int X2 = -1;
    private String Z2 = "余额不足，去充值";
    private final int a3 = 0;
    private final int b3 = 1;
    private final int c3 = 2;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!com.niming.framework.b.b.b().a() && XVideoPlayer.this.d3 != null) {
                XVideoPlayer.this.d3.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!com.niming.framework.b.b.b().a() && XVideoPlayer.this.d3 != null) {
                XVideoPlayer.this.d3.a(XVideoPlayer.this.Y2, XVideoPlayer.this.T2.getText().toString().equals(XVideoPlayer.this.Z2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (XVideoPlayer.this.d3 != null) {
                XVideoPlayer.this.d3.a(XVideoPlayer.this.Y2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (XVideoPlayer.this.d3 != null) {
                XVideoPlayer.this.d3.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a();

        void a(VideoDetails videoDetails);

        void a(VideoDetails videoDetails, boolean z);

        void b();
    }

    /* loaded from: classes2.dex */
    public interface f {
        void a();

        void a(boolean z, boolean z2);

        void b();
    }

    public XVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    private void e(XVideoPlayer xVideoPlayer) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.F2;
        if (drawable2 != null) {
            xVideoPlayer.setBottomProgressBarDrawable(drawable2);
        }
        Drawable drawable3 = this.G2;
        if (!(drawable3 == null || (drawable = this.H2) == null)) {
            xVideoPlayer.a(drawable3, drawable);
        }
        Drawable drawable4 = this.I2;
        if (drawable4 != null) {
            xVideoPlayer.setDialogVolumeProgressBar(drawable4);
        }
        Drawable drawable5 = this.J2;
        if (drawable5 != null) {
            xVideoPlayer.setDialogProgressBar(drawable5);
        }
        int i2 = this.K2;
        if (i2 >= 0 && (i = this.L2) >= 0) {
            xVideoPlayer.c(i2, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void L() {
        super.L();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void P0() {
        View view = this.N1;
        if (view instanceof ENPlayView) {
            ENPlayView eNPlayView = (ENPlayView) view;
            eNPlayView.setDuration(CropImageView.U0);
            int i = this.x0;
            if (i == 2) {
                eNPlayView.b();
            } else if (i == 7) {
                eNPlayView.a();
            } else {
                eNPlayView.a();
            }
        } else if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            int i2 = this.x0;
            if (i2 == 2) {
                imageView.setImageResource(R.drawable.video_click_pause_selector);
            } else if (i2 == 7) {
                imageView.setVisibility(8);
                if (this.Y0.equals("NONE")) {
                    c(0);
                    return;
                }
                int i3 = this.X2;
                if (i3 == 1001) {
                    c(1);
                } else if (i3 == 1002) {
                    c(2);
                }
            } else {
                imageView.setImageResource(R.drawable.video_click_play_selector);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void U() {
        if (!this.M2) {
            com.shuyu.gsyvideoplayer.k.c.b("changeUiToPauseShow");
            a((View) this.X1, 4);
            a((View) this.Y1, 4);
            a(this.N1, 4);
            a(this.P1, 4);
            a((View) this.Z1, 4);
            a(this.a2, 4);
            a(this.T1, 8);
            View view = this.P1;
            if (view instanceof ENDownloadView) {
                ((ENDownloadView) view).b();
            }
            P0();
            O();
            return;
        }
        super.U();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void V() {
        if (!this.M2) {
            com.shuyu.gsyvideoplayer.k.c.b("changeUiToPlayingBufferingShow");
            a((View) this.X1, 4);
            a((View) this.Y1, 4);
            a(this.N1, 4);
            a(this.P1, 0);
            a((View) this.Z1, 4);
            a(this.a2, 4);
            a(this.T1, 8);
            View view = this.P1;
            if ((view instanceof ENDownloadView) && ((ENDownloadView) view).getCurrentState() == 0) {
                ((ENDownloadView) this.P1).c();
                return;
            }
            return;
        }
        super.V();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void W() {
        if (!this.M2) {
            a((View) this.X1, 4);
            a((View) this.Y1, 4);
            a(this.N1, 4);
            a(this.P1, 4);
            a((View) this.Z1, 4);
            a(this.a2, 4);
            a(this.T1, (!this.I0 || !this.L1) ? 8 : 0);
            View view = this.P1;
            if (view instanceof ENDownloadView) {
                ((ENDownloadView) view).b();
            }
            P0();
            return;
        }
        super.W();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void X() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToPreparingShow");
        if (!this.M2) {
            a((View) this.X1, 4);
            a((View) this.Y1, 4);
            a(this.N1, 4);
            a(this.P1, 0);
            a((View) this.Z1, 4);
            a(this.a2, 4);
            a(this.T1, 8);
            View view = this.P1;
            if ((view instanceof ENDownloadView) && ((ENDownloadView) view).getCurrentState() == 0) {
                ((ENDownloadView) this.P1).c();
                return;
            }
            return;
        }
        super.X();
    }

    public long getCurrentPosition() {
        return this.E0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getEnlargeImageRes() {
        int i = this.s1;
        return i == -1 ? R.drawable.icon_video_enlarge : i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        if (this.I0) {
        }
        return R.layout.video_layout_x_player;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getShrinkImageRes() {
        int i = this.r1;
        return i == -1 ? R.drawable.icon_video_enlarge : i;
    }

    public ImageView getThumbImage() {
        return this.N2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        int duration = getDuration();
        if (duration > 0) {
            this.U1.setText(com.shuyu.gsyvideoplayer.k.b.a((int) ((i / 100.0f) * duration)));
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.M2) {
            return super.onTouch(view, motionEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void s0() {
        if (this.M2) {
            super.s0();
        }
    }

    public void setClickEnable(boolean z) {
        this.M2 = z;
    }

    public void setCoinNotEnoughtText(String str) {
        this.Z2 = str;
        this.T2.setText(str);
    }

    public void setOnErrorOption(e eVar) {
        this.d3 = eVar;
    }

    public void setPermission(VideoDetails videoDetails) {
        this.Y2 = videoDetails;
        if (videoDetails.getAuth_error() != null) {
            b(99999, videoDetails.getAuth_error().getKey());
        }
    }

    public void setxVideoPlayerListener(f fVar) {
        this.e3 = fVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        ((XVideoPlayer) gSYBaseVideoPlayer2).M2 = ((XVideoPlayer) gSYBaseVideoPlayer).M2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void b(Context context) {
        super.b(context);
        this.N2 = (ImageView) findViewById(R.id.thumbImage);
        this.O2 = (RelativeLayout) findViewById(R.id.rlRootContainer);
        this.P2 = (RelativeLayout) findViewById(R.id.thumb);
        this.Q2 = (ConstraintLayout) findViewById(R.id.llTipsContainer);
        this.R2 = (TextView) findViewById(R.id.tvNeedDiamond);
        this.S2 = (TextView) findViewById(R.id.tvDiamondHaveVip);
        this.T2 = (TextView) findViewById(R.id.tvNeedVip);
        this.U2 = findViewById(R.id.viewNeedVip);
        this.W2 = (TextView) findViewById(R.id.tvNeedVipTips);
        this.V2 = (TextView) findViewById(R.id.tvInternetError);
        if (this.I0) {
            this.O2.setBackgroundColor(Color.parseColor("#000000"));
            this.P2.setBackgroundColor(Color.parseColor("#000000"));
        }
    }

    public void c(int i) {
        this.V2.setVisibility(8);
        this.T2.setVisibility(8);
        this.R2.setVisibility(8);
        this.S2.setVisibility(8);
        this.U2.setVisibility(8);
        this.W2.setVisibility(8);
        this.Q2.setBackgroundColor(Color.parseColor("#33000000"));
        if (i == 0) {
            this.V2.setText("没有网络,请检查网络");
            this.V2.setVisibility(0);
        } else if (i == 1) {
            this.T2.setVisibility(0);
            this.U2.setVisibility(0);
            this.U2.setOnClickListener(new a());
        } else if (i != 2) {
            if (i == 3) {
                this.Q2.setBackgroundColor(Color.parseColor("#00000000"));
            }
        } else if ("y".equals(j.b().getIs_vip())) {
            this.T2.setVisibility(0);
            this.U2.setVisibility(0);
            this.W2.setVisibility(0);
            TextView textView = this.T2;
            textView.setText("VIP" + this.Y2.getVip_coins() + "钻石 ");
            TextView textView2 = this.W2;
            textView2.setText("原价" + this.Y2.getCoins() + "钻石");
            this.W2.getPaint().setFlags(17);
            this.U2.setOnClickListener(new b());
        } else {
            this.R2.setVisibility(0);
            this.S2.setVisibility(0);
            TextView textView3 = this.R2;
            textView3.setText(this.Y2.getCoins() + "钻石购买");
            TextView textView4 = this.S2;
            textView4.setText("开通VIP" + this.Y2.getVip_coins() + "钻石");
            this.R2.setOnClickListener(new c());
            this.S2.setOnClickListener(new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void a(View view, int i) {
        if (view == this.Z1 && i != 0) {
            return;
        }
        if (view == this.a2 && i == 0) {
            view.setVisibility(4);
        } else {
            super.a(view, i);
        }
    }

    public XVideoPlayer(Context context) {
        super(context);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a2 = super.a(context, z, z2);
        if (a2 != null) {
            XVideoPlayer xVideoPlayer = (XVideoPlayer) a2;
            xVideoPlayer.setLockClickListener(this.e2);
            xVideoPlayer.setNeedLockFull(g0());
            e(xVideoPlayer);
            xVideoPlayer.setxVideoPlayerListener(this.e3);
        }
        return a2;
    }

    public XVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void b(int i, int i2) {
        if (i == 99999) {
            this.X2 = i2;
        }
        if (this.L0) {
            this.L0 = false;
            z();
            h hVar = this.a1;
            if (hVar != null) {
                hVar.g(this.V0, this.X0, this);
                return;
            }
            return;
        }
        if (!(i == 38 || i == -38)) {
            try {
                setStateAndUi(7);
                q();
            } catch (Exception e2) {
                Log.e("--test--", "--onerror:  " + e2.getLocalizedMessage());
            }
            h hVar2 = this.a1;
            if (hVar2 != null) {
                hVar2.g(this.V0, this.X0, this);
            }
        }
        if (this.K1) {
            l0();
            this.T1.setVisibility(8);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.b.c
    public void c(Surface surface) {
        super.c(surface);
        RelativeLayout relativeLayout = this.Z1;
        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
            this.Z1.setVisibility(4);
        }
    }
}
