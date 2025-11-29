package com.xsl.exvideolib.view;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.shuyu.gsyvideoplayer.g.e;
import com.shuyu.gsyvideoplayer.g.f;
import com.shuyu.gsyvideoplayer.g.h;
import com.shuyu.gsyvideoplayer.k.k;
import com.shuyu.gsyvideoplayer.k.l;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.xsl.video.exvideolib.R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* loaded from: classes2.dex */
public class XVideoPlayer2 extends GSYVideoPlayer {
    protected ProgressBar A2;
    protected ProgressBar B2;
    protected TextView C2;
    protected TextView D2;
    protected TextView E2;
    protected ImageView F2;
    protected Drawable G2;
    protected Drawable H2;
    protected Drawable I2;
    protected Drawable J2;
    protected Drawable K2;
    private LinearLayout N2;
    private LinearLayout O2;
    private LinearLayout P2;
    private TextView Q2;
    private int R2;
    com.xsl.exvideolib.view.b w2;
    protected Dialog x2;
    protected Dialog y2;
    protected Dialog z2;
    protected int L2 = -11;
    protected int M2 = -11;
    private boolean S2 = true;
    private boolean T2 = true;
    private boolean U2 = false;
    private long V2 = 30000;
    private boolean W2 = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            XVideoPlayer2.this.Z();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            XVideoPlayer2 xVideoPlayer2 = XVideoPlayer2.this;
            com.xsl.exvideolib.view.b bVar = xVideoPlayer2.w2;
            if (bVar != null) {
                bVar.b(((GSYVideoView) xVideoPlayer2).V0);
            }
        }
    }

    /* loaded from: classes2.dex */
    class c implements k.c {
        c() {
        }

        @Override // com.shuyu.gsyvideoplayer.k.k.c
        public void a(String str) {
            if (!((GSYVideoView) XVideoPlayer2.this).Y0.equals(str)) {
                com.shuyu.gsyvideoplayer.k.c.a("******* change network state ******* " + str);
                ((GSYVideoView) XVideoPlayer2.this).L0 = true;
                if (!str.equals("WIFI")) {
                    XVideoPlayer2.this.V0();
                    XVideoPlayer2.this.P2.setVisibility(0);
                } else if (((GSYVideoView) XVideoPlayer2.this).x0 == 5) {
                    XVideoPlayer2.this.Z();
                    XVideoPlayer2.this.P2.setVisibility(8);
                }
            }
            ((GSYVideoView) XVideoPlayer2.this).Y0 = str;
        }
    }

    public XVideoPlayer2(Context context, Boolean bool) {
        super(context, bool);
    }

    private void R0() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToTrySee");
        a((View) this.X1, 8);
        a((View) this.Y1, 8);
        a(this.N1, 8);
        a(this.P1, 8);
        a((View) this.Z1, 8);
        a(this.a2, 8);
        a(this.T1, 8);
        a((View) this.O2, 8);
        a((View) this.N2, 0);
    }

    private void S0() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToTrySeeEnd");
        a((View) this.X1, 8);
        a((View) this.Y1, 8);
        a(this.N1, 8);
        a(this.P1, 8);
        a((View) this.Z1, 8);
        a(this.a2, 8);
        a(this.T1, 8);
        a((View) this.N2, 8);
        a((View) this.O2, 0);
    }

    private void T0() {
        this.N2.setVisibility(8);
    }

    private boolean U0() {
        return this.N2.getVisibility() != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        try {
            b();
        } catch (Exception e) {
            e.printStackTrace();
        }
        setStateAndUi(5);
        if (this.a1 != null && r()) {
            if (this.I0) {
                com.shuyu.gsyvideoplayer.k.c.b("onClickStopFullscreen");
                this.a1.n(this.V0, this.X0, this);
                return;
            }
            com.shuyu.gsyvideoplayer.k.c.b("onClickStop");
            this.a1.v(this.V0, this.X0, this);
        }
    }

    private void W0() {
        try {
            b();
        } catch (Exception e) {
            e.printStackTrace();
        }
        setStateAndUi(5);
        if (this.a1 != null && r()) {
            if (this.I0) {
                com.shuyu.gsyvideoplayer.k.c.b("onClickStopFullscreen");
                this.a1.n(this.V0, this.X0, this);
                return;
            }
            com.shuyu.gsyvideoplayer.k.c.b("onClickStop");
            this.a1.v(this.V0, this.X0, this);
        }
    }

    private void X0() {
        this.N2.setVisibility(0);
    }

    private void f(XVideoPlayer2 xVideoPlayer2) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.G2;
        if (drawable2 != null) {
            xVideoPlayer2.setBottomProgressBarDrawable(drawable2);
        }
        Drawable drawable3 = this.H2;
        if (!(drawable3 == null || (drawable = this.I2) == null)) {
            xVideoPlayer2.a(drawable3, drawable);
        }
        Drawable drawable4 = this.J2;
        if (drawable4 != null) {
            xVideoPlayer2.setDialogVolumeProgressBar(drawable4);
        }
        Drawable drawable5 = this.K2;
        if (drawable5 != null) {
            xVideoPlayer2.setDialogProgressBar(drawable5);
        }
        int i2 = this.L2;
        if (i2 >= 0 && (i = this.M2) >= 0) {
            xVideoPlayer2.c(i2, i);
        }
    }

    protected void J0() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToClear");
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
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void K() {
        if (this.a1 != null && this.x0 == 0) {
            com.shuyu.gsyvideoplayer.k.c.b("onClickStartIcon");
            this.a1.p(this.V0, this.X0, this);
        } else if (this.a1 != null && this.x0 == 6) {
            com.shuyu.gsyvideoplayer.k.c.b("onClickStartIcon");
            this.a1.p(this.V0, this.X0, this);
        } else if (this.a1 != null) {
            com.shuyu.gsyvideoplayer.k.c.b("onClickStartError");
            this.a1.h(this.V0, this.X0, this);
        }
        F();
    }

    protected void K0() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToCompleteClear");
        a((View) this.X1, 4);
        a((View) this.Y1, 4);
        int i = 0;
        a(this.N1, 0);
        a(this.P1, 4);
        a((View) this.Z1, 0);
        a(this.a2, 0);
        ImageView imageView = this.T1;
        if (!this.I0 || !this.L1) {
            i = 8;
        }
        a(imageView, i);
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
        Q0();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void L() {
        if (i0()) {
            p0();
        } else if (!P0()) {
            if (this.a1 != null) {
                com.shuyu.gsyvideoplayer.k.c.b("onClickStartThumb");
                this.a1.e(this.V0, this.X0, this);
            }
            F();
            q0();
        }
    }

    protected void L0() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToPauseClear");
        J0();
        a(this.a2, 0);
        O();
    }

    protected void M0() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToPlayingBufferingClear");
        a((View) this.X1, 4);
        a((View) this.Y1, 4);
        a(this.N1, 4);
        a(this.P1, 0);
        a((View) this.Z1, 4);
        a(this.a2, 0);
        a(this.T1, 8);
        View view = this.P1;
        if ((view instanceof ENDownloadView) && ((ENDownloadView) view).getCurrentState() == 0) {
            ((ENDownloadView) this.P1).c();
        }
        Q0();
    }

    protected void N0() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToPlayingClear");
        J0();
        a(this.a2, 0);
    }

    protected void O0() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToPrepareingClear");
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
    }

    protected boolean P0() {
        return !this.T2;
    }

    protected void Q0() {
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
                this.Q2.setVisibility(8);
            } else if (i2 == 7) {
                imageView.setImageResource(R.drawable.video_click_error_selector);
                this.Q2.setVisibility(0);
                if (this.Y0.equals("NONE")) {
                    this.Q2.setText("没有网络,无法播放");
                    this.Q2.setOnClickListener(new a());
                    return;
                }
                this.Q2.setText("播放失败,反馈给我们");
                this.Q2.setOnClickListener(new b());
            } else {
                imageView.setImageResource(R.drawable.video_click_play_selector);
                this.Q2.setVisibility(8);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void R() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToCompleteShow");
        int i = 0;
        a((View) this.X1, 0);
        a((View) this.Y1, 0);
        a(this.N1, 0);
        a(this.P1, 4);
        a((View) this.Z1, 0);
        a(this.a2, 4);
        ImageView imageView = this.T1;
        if (!this.I0 || !this.L1) {
            i = 8;
        }
        a(imageView, i);
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
        Q0();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void S() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToError");
        a((View) this.X1, 4);
        a((View) this.Y1, 4);
        int i = 0;
        a(this.N1, 0);
        a(this.P1, 4);
        a((View) this.Z1, 4);
        a(this.a2, 4);
        ImageView imageView = this.T1;
        if (!this.I0 || !this.L1) {
            i = 8;
        }
        a(imageView, i);
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
        Q0();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void T() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToNormal");
        int i = 0;
        a((View) this.X1, 0);
        a((View) this.Y1, 4);
        a(this.N1, 0);
        a(this.P1, 4);
        a((View) this.Z1, 0);
        a(this.a2, 4);
        ImageView imageView = this.T1;
        if (!this.I0 || !this.L1) {
            i = 8;
        }
        a(imageView, i);
        Q0();
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void U() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToPauseShow");
        int i = 0;
        a((View) this.X1, 0);
        a((View) this.Y1, 0);
        a(this.N1, 0);
        a(this.P1, 4);
        a((View) this.Z1, 4);
        a(this.a2, 4);
        ImageView imageView = this.T1;
        if (!this.I0 || !this.L1) {
            i = 8;
        }
        a(imageView, i);
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
        Q0();
        O();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void V() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToPlayingBufferingShow");
        a((View) this.X1, 0);
        a((View) this.Y1, 0);
        a(this.N1, 4);
        a(this.P1, 0);
        a((View) this.Z1, 4);
        a(this.a2, 4);
        a(this.T1, 8);
        View view = this.P1;
        if ((view instanceof ENDownloadView) && ((ENDownloadView) view).getCurrentState() == 0) {
            ((ENDownloadView) this.P1).c();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void W() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToPlayingShow");
        int i = 0;
        a((View) this.X1, 0);
        a((View) this.Y1, 0);
        a(this.N1, 0);
        a(this.P1, 4);
        a((View) this.Z1, 4);
        a(this.a2, 4);
        ImageView imageView = this.T1;
        if (!this.I0 || !this.L1) {
            i = 8;
        }
        a(imageView, i);
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
        Q0();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void X() {
        com.shuyu.gsyvideoplayer.k.c.b("changeUiToPreparingShow");
        a((View) this.X1, 0);
        a((View) this.Y1, 0);
        a(this.N1, 4);
        a(this.P1, 0);
        a((View) this.Z1, 4);
        a(this.a2, 4);
        a(this.T1, 8);
        View view = this.P1;
        if ((view instanceof ENDownloadView) && ((ENDownloadView) view).getCurrentState() == 0) {
            ((ENDownloadView) this.P1).c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void Z() {
        if (TextUtils.isEmpty(this.W0)) {
            com.shuyu.gsyvideoplayer.k.c.a("********" + getResources().getString(com.shuyu.gsyvideoplayer.R.string.no_url));
            return;
        }
        int i = this.x0;
        if (i == 0) {
            if (i0()) {
                p0();
            } else {
                K();
            }
        } else if (i == 7) {
            K();
        } else if (i == 2) {
            try {
                b();
            } catch (Exception e) {
                e.printStackTrace();
            }
            setStateAndUi(5);
            if (this.a1 != null && r()) {
                if (this.I0) {
                    com.shuyu.gsyvideoplayer.k.c.b("onClickStopFullscreen");
                    this.a1.n(this.V0, this.X0, this);
                    return;
                }
                com.shuyu.gsyvideoplayer.k.c.b("onClickStop");
                this.a1.v(this.V0, this.X0, this);
            }
        } else if (i == 5) {
            if (this.a1 != null && r()) {
                if (this.I0) {
                    com.shuyu.gsyvideoplayer.k.c.b("onClickResumeFullscreen");
                    this.a1.r(this.V0, this.X0, this);
                } else {
                    com.shuyu.gsyvideoplayer.k.c.b("onClickResume");
                    this.a1.s(this.V0, this.X0, this);
                }
            }
            try {
                getGSYVideoManager().start();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            setStateAndUi(2);
        } else if (i == 6) {
            K();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void a0() {
        Dialog dialog = this.x2;
        if (dialog != null) {
            dialog.dismiss();
            this.x2 = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void b0() {
        Dialog dialog = this.z2;
        if (dialog != null) {
            dialog.dismiss();
            this.z2 = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void c0() {
        Dialog dialog = this.y2;
        if (dialog != null) {
            dialog.dismiss();
            this.y2 = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void d0() {
        a((View) this.Y1, 4);
        a((View) this.X1, 4);
        a(this.a2, 0);
        a(this.N1, 4);
    }

    protected int getBrightnessLayoutId() {
        return R.layout.video_brightness;
    }

    protected int getBrightnessTextId() {
        return R.id.app_video_brightness;
    }

    public long getCurrentPosition() {
        return this.E0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getEnlargeImageRes() {
        int i = this.s1;
        return i == -1 ? R.drawable.icon_video_enlarge : i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.video_layout_x_player2;
    }

    protected int getProgressDialogAllDurationTextId() {
        return R.id.tv_duration;
    }

    protected int getProgressDialogCurrentDurationTextId() {
        return R.id.tv_current;
    }

    protected int getProgressDialogImageId() {
        return R.id.duration_image_tip;
    }

    protected int getProgressDialogLayoutId() {
        return R.layout.video_progress_dialog;
    }

    protected int getProgressDialogProgressId() {
        return R.id.duration_progressbar;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getShrinkImageRes() {
        int i = this.r1;
        return i == -1 ? R.drawable.icon_video_enlarge : i;
    }

    protected int getVolumeLayoutId() {
        return R.layout.video_volume_dialog;
    }

    protected int getVolumeProgressId() {
        return R.id.volume_progressbar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void n0() {
        ViewGroup viewGroup;
        if (!this.I0 || !this.K1 || !this.L1) {
            int i = this.x0;
            if (i == 1) {
                ViewGroup viewGroup2 = this.Y1;
                if (viewGroup2 == null) {
                    return;
                }
                if (viewGroup2.getVisibility() == 0) {
                    O0();
                } else {
                    X();
                }
            } else if (i == 2) {
                ViewGroup viewGroup3 = this.Y1;
                if (viewGroup3 == null) {
                    return;
                }
                if (viewGroup3.getVisibility() == 0) {
                    N0();
                } else {
                    W();
                }
            } else if (i == 5) {
                ViewGroup viewGroup4 = this.Y1;
                if (viewGroup4 == null) {
                    return;
                }
                if (viewGroup4.getVisibility() == 0) {
                    L0();
                } else {
                    U();
                }
            } else if (i == 6) {
                ViewGroup viewGroup5 = this.Y1;
                if (viewGroup5 == null) {
                    return;
                }
                if (viewGroup5.getVisibility() == 0) {
                    K0();
                } else {
                    R();
                }
            } else if (i == 3 && (viewGroup = this.Y1) != null) {
                if (viewGroup.getVisibility() == 0) {
                    M0();
                } else {
                    V();
                }
            }
        } else {
            a(this.T1, 0);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (this.F1 && this.I0) {
            com.shuyu.gsyvideoplayer.k.b.f(this.U0);
        }
        if (id == R.id.start) {
            Z();
        } else if (id == R.id.surface_container && this.x0 == 7) {
            if (this.a1 != null) {
                com.shuyu.gsyvideoplayer.k.c.b("onClickStartError");
                this.a1.h(this.V0, this.X0, this);
                return;
            }
            F();
        } else if (id == R.id.thumb) {
            if (!this.J1) {
                com.xsl.exvideolib.view.b bVar = this.w2;
                if (bVar != null) {
                    bVar.a(this.V0);
                    return;
                }
                return;
            } else if (!TextUtils.isEmpty(this.W0)) {
                int i = this.x0;
                if (i == 0) {
                    if (i0()) {
                        p0();
                        return;
                    }
                    L();
                } else if (i == 6) {
                    n0();
                }
            } else {
                return;
            }
        } else if (id == R.id.surface_container) {
            if (this.a1 != null && r()) {
                if (this.I0) {
                    com.shuyu.gsyvideoplayer.k.c.b("onClickBlankFullscreen");
                    this.a1.b(this.V0, this.X0, this);
                } else {
                    com.shuyu.gsyvideoplayer.k.c.b("onClickBlank");
                    this.a1.u(this.V0, this.X0, this);
                }
            }
            q0();
        }
        if (id == R.id.btn_vip) {
            Toast.makeText(getContext(), "可以弹出登录页面，具体根据业务逻辑", 1).show();
        } else if (id == R.id.btn_try_see_end) {
            Toast.makeText(getContext(), "可以弹出登录页面或者购买界面什么的，具体根据业务逻辑", 1).show();
        } else if (id == R.id.btn_try_see) {
            this.U2 = true;
            Z();
            T0();
        } else if (id == R.id.btn_net_change_play) {
            F();
            q0();
            this.P2.setVisibility(8);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        this.U1.setText(com.shuyu.gsyvideoplayer.k.b.a((seekBar.getProgress() * getDuration()) / 100));
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.a1 != null && r()) {
            if (s()) {
                com.shuyu.gsyvideoplayer.k.c.b("onClickSeekbarFullscreen");
                this.a1.o(this.V0, this.X0, this);
            } else {
                com.shuyu.gsyvideoplayer.k.c.b("onClickSeekbar");
                this.a1.c(this.V0, this.X0, this);
            }
        }
        if (getGSYVideoManager() != null && this.K0) {
            try {
                getGSYVideoManager().seekTo((seekBar.getProgress() * getDuration()) / 100);
            } catch (Exception e) {
                com.shuyu.gsyvideoplayer.k.c.c(e.toString());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ad, code lost:
        if (r7 != 2) goto L_0x00f5;
     */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xsl.exvideolib.view.XVideoPlayer2.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    protected void p() {
        if (this.c1 == null) {
            this.c1 = new k(getActivityContext().getApplicationContext(), new c());
            this.Y0 = this.c1.a();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void p0() {
        if (!l.g(this.U0)) {
            Toast.makeText(this.U0.getApplicationContext(), getResources().getString(R.string.no_net), 1).show();
            return;
        }
        V0();
        this.P2.setVisibility(0);
    }

    public void setBottomProgressBarDrawable(Drawable drawable) {
        this.G2 = drawable;
        ProgressBar progressBar = this.a2;
        if (progressBar != null) {
            progressBar.setProgressDrawable(drawable);
        }
    }

    public void setDialogProgressBar(Drawable drawable) {
        this.K2 = drawable;
    }

    public void setDialogVolumeProgressBar(Drawable drawable) {
        this.J2 = drawable;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        TextView textView;
        this.x0 = i;
        if ((i == 0 && r()) || i == 6 || i == 7) {
            this.Q0 = false;
        }
        int i2 = this.x0;
        if (i2 == 0) {
            if (r()) {
                com.shuyu.gsyvideoplayer.k.c.b(hashCode() + "------------------------------ dismiss CURRENT_STATE_NORMAL");
                Q();
                getGSYVideoManager().j();
                l();
                this.B0 = 0;
                this.F0 = 0L;
            }
            AudioManager audioManager = this.S0;
            if (audioManager != null) {
                audioManager.abandonAudioFocus(this.d1);
            }
            H();
        } else if (i2 == 1) {
            o0();
        } else if (i2 != 2) {
            if (i2 == 5) {
                com.shuyu.gsyvideoplayer.k.c.b(hashCode() + "------------------------------ CURRENT_STATE_PAUSE");
                r0();
            } else if (i2 == 6) {
                com.shuyu.gsyvideoplayer.k.c.b(hashCode() + "------------------------------ dismiss CURRENT_STATE_AUTO_COMPLETE");
                Q();
                com.xsl.exvideolib.view.c.a(getContext(), this.V0, 0L);
                SeekBar seekBar = this.Q1;
                if (seekBar != null) {
                    seekBar.setProgress(100);
                }
                TextView textView2 = this.U1;
                if (!(textView2 == null || (textView = this.V1) == null)) {
                    textView2.setText(textView.getText());
                }
                ProgressBar progressBar = this.a2;
                if (progressBar != null) {
                    progressBar.setProgress(100);
                }
            } else if (i2 == 7 && r()) {
                getGSYVideoManager().j();
            }
        } else if (r()) {
            com.shuyu.gsyvideoplayer.k.c.b(hashCode() + "------------------------------ CURRENT_STATE_PLAYING");
            r0();
        }
        b(i);
    }

    public void setVideoPlayerListener(com.xsl.exvideolib.view.b bVar) {
        this.w2 = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void b(Context context) {
        super.b(context);
        Drawable drawable = this.G2;
        if (drawable != null) {
            this.a2.setProgressDrawable(drawable);
        }
        if (this.H2 != null) {
            this.Q1.setProgressDrawable(this.G2);
        }
        Drawable drawable2 = this.I2;
        if (drawable2 != null) {
            this.Q1.setThumb(drawable2);
        }
        this.Q2 = (TextView) findViewById(R.id.play_tip);
        this.Q2.setVisibility(8);
        this.N2 = (LinearLayout) findViewById(R.id.ll_try_see);
        ((Button) findViewById(R.id.btn_vip)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_try_see)).setOnClickListener(this);
        ((TextView) findViewById(R.id.tv_see_content)).setText(getContext().getString(R.string.watching_video));
        this.O2 = (LinearLayout) findViewById(R.id.ll_try_see_end);
        ((TextView) findViewById(R.id.tv_see_content_end)).setText(getContext().getString(R.string.watching_over));
        ((Button) findViewById(R.id.btn_try_see_end)).setOnClickListener(this);
        this.P2 = (LinearLayout) findViewById(R.id.ll_net_change);
        findViewById(R.id.tv_net_change_tip);
        findViewById(R.id.btn_net_change_play).setOnClickListener(this);
    }

    public void c(int i, int i2) {
        this.L2 = i;
        this.M2 = i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public boolean a(String str, boolean z, File file, String str2, boolean z2) {
        return super.a(str, z, file, str2, z2);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void a(float f, String str, int i, String str2, int i2) {
        ProgressBar progressBar;
        TextView textView;
        TextView textView2;
        if (this.z2 == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getProgressDialogLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getProgressDialogProgressId()) instanceof ProgressBar) {
                this.A2 = (ProgressBar) inflate.findViewById(getProgressDialogProgressId());
                Drawable drawable = this.K2;
                if (drawable != null) {
                    this.A2.setProgressDrawable(drawable);
                }
            }
            if (inflate.findViewById(getProgressDialogCurrentDurationTextId()) instanceof TextView) {
                this.D2 = (TextView) inflate.findViewById(getProgressDialogCurrentDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogAllDurationTextId()) instanceof TextView) {
                this.E2 = (TextView) inflate.findViewById(getProgressDialogAllDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogImageId()) instanceof ImageView) {
                this.F2 = (ImageView) inflate.findViewById(getProgressDialogImageId());
            }
            this.z2 = new Dialog(getActivityContext(), R.style.video_style_dialog_progress);
            this.z2.setContentView(inflate);
            this.z2.getWindow().addFlags(8);
            this.z2.getWindow().addFlags(32);
            this.z2.getWindow().addFlags(16);
            this.z2.getWindow().setLayout(getWidth(), getHeight());
            int i3 = this.M2;
            if (!(i3 == -11 || (textView2 = this.E2) == null)) {
                textView2.setTextColor(i3);
            }
            int i4 = this.L2;
            if (!(i4 == -11 || (textView = this.D2) == null)) {
                textView.setTextColor(i4);
            }
            WindowManager.LayoutParams attributes = this.z2.getWindow().getAttributes();
            attributes.gravity = 48;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.z2.getWindow().setAttributes(attributes);
        }
        if (!this.z2.isShowing()) {
            this.z2.show();
        }
        TextView textView3 = this.D2;
        if (textView3 != null) {
            textView3.setText(str);
        }
        TextView textView4 = this.E2;
        if (textView4 != null) {
            textView4.setText(" / " + str2);
        }
        if (i2 > 0 && (progressBar = this.A2) != null) {
            progressBar.setProgress((i * 100) / i2);
        }
        if (f > 0.0f) {
            ImageView imageView = this.F2;
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.video_forward_icon);
                return;
            }
            return;
        }
        ImageView imageView2 = this.F2;
        if (imageView2 != null) {
            imageView2.setBackgroundResource(R.drawable.video_backward_icon);
        }
    }

    public XVideoPlayer2(Context context) {
        super(context);
    }

    public XVideoPlayer2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void b(float f) {
        if (this.x2 == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getBrightnessLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getBrightnessTextId()) instanceof TextView) {
                this.C2 = (TextView) inflate.findViewById(getBrightnessTextId());
            }
            this.x2 = new Dialog(getActivityContext(), R.style.video_style_dialog_progress);
            this.x2.setContentView(inflate);
            this.x2.getWindow().addFlags(8);
            this.x2.getWindow().addFlags(32);
            this.x2.getWindow().addFlags(16);
            this.x2.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.x2.getWindow().getAttributes();
            attributes.gravity = 53;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.x2.getWindow().setAttributes(attributes);
        }
        if (!this.x2.isShowing()) {
            this.x2.show();
        }
        TextView textView = this.C2;
        if (textView != null) {
            textView.setText(((int) (f * 100.0f)) + "%");
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void a(float f, int i) {
        ProgressBar progressBar;
        if (this.y2 == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getVolumeLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getVolumeProgressId()) instanceof ProgressBar) {
                this.B2 = (ProgressBar) inflate.findViewById(getVolumeProgressId());
                Drawable drawable = this.J2;
                if (!(drawable == null || (progressBar = this.B2) == null)) {
                    progressBar.setProgressDrawable(drawable);
                }
            }
            this.y2 = new Dialog(getActivityContext(), R.style.video_style_dialog_progress);
            this.y2.setContentView(inflate);
            this.y2.getWindow().addFlags(8);
            this.y2.getWindow().addFlags(32);
            this.y2.getWindow().addFlags(16);
            this.y2.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.y2.getWindow().getAttributes();
            attributes.gravity = 51;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.y2.getWindow().setAttributes(attributes);
        }
        if (!this.y2.isShowing()) {
            this.y2.show();
        }
        ProgressBar progressBar2 = this.B2;
        if (progressBar2 != null) {
            progressBar2.setProgress(i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void b(int i) {
        if (i != 0) {
            if (i == 1) {
                X();
                q0();
            } else if (i == 2) {
                W();
                q0();
            } else if (i == 3) {
                V();
            } else if (i == 5) {
                com.xsl.exvideolib.view.c.a(getContext(), this.V0, this.E0);
                if (this.W2) {
                    S0();
                    return;
                }
                U();
                P();
            } else if (i == 6) {
                R();
                P();
            } else if (i == 7) {
                S();
            }
        } else if (P0()) {
            R0();
        } else {
            T();
            P();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void b() {
        super.b();
        com.xsl.exvideolib.view.c.a(getContext(), this.V0, this.E0);
        Log.d("stateless", "=======视频暂停了，可以保存当前的时间了");
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void b(int i, int i2) {
        if (this.L0) {
            this.L0 = false;
            z();
            return;
        }
        if (!(i == 38 || i == -38)) {
            setStateAndUi(7);
            q();
            h hVar = this.a1;
            if (hVar != null) {
                hVar.g(this.V0, this.X0, this);
            }
        }
        if (this.K1) {
            l0();
            this.T1.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        TextView textView;
        TextView textView2;
        SeekBar seekBar;
        super.a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        XVideoPlayer2 xVideoPlayer2 = (XVideoPlayer2) gSYBaseVideoPlayer;
        XVideoPlayer2 xVideoPlayer22 = (XVideoPlayer2) gSYBaseVideoPlayer2;
        SeekBar seekBar2 = xVideoPlayer22.Q1;
        if (!(seekBar2 == null || (seekBar = xVideoPlayer2.Q1) == null)) {
            seekBar2.setProgress(seekBar.getProgress());
            xVideoPlayer22.Q1.setSecondaryProgress(xVideoPlayer2.Q1.getSecondaryProgress());
        }
        TextView textView3 = xVideoPlayer22.V1;
        if (!(textView3 == null || (textView2 = xVideoPlayer2.V1) == null)) {
            textView3.setText(textView2.getText());
        }
        TextView textView4 = xVideoPlayer22.U1;
        if (textView4 != null && (textView = xVideoPlayer2.U1) != null) {
            textView4.setText(textView.getText());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a2 = super.a(context, z, z2);
        if (a2 != null) {
            XVideoPlayer2 xVideoPlayer2 = (XVideoPlayer2) a2;
            xVideoPlayer2.setLockClickListener(this.e2);
            xVideoPlayer2.setNeedLockFull(g0());
            f(xVideoPlayer2);
            xVideoPlayer2.setVideoPlayerListener(this.w2);
        }
        return a2;
    }

    public void a(Drawable drawable, Drawable drawable2) {
        this.H2 = drawable;
        this.I2 = drawable2;
        SeekBar seekBar = this.Q1;
        if (seekBar != null) {
            seekBar.setProgressDrawable(drawable);
            this.Q1.setThumb(drawable2);
        }
    }

    public void a(e eVar) {
        a(eVar, false);
    }

    public void a(e eVar, boolean z) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().a(eVar, z);
        }
    }

    public void a(File file, f fVar) {
        a(file, false, fVar);
    }

    public void a(File file, boolean z, f fVar) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().a(file, z, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void a(int i, int i2, int i3, int i4) {
        super.a(i, i2, i3, i4);
        if (P0()) {
            if (this.V2 == 0) {
                this.V2 = 30000L;
            }
            if (i3 >= this.V2) {
                W0();
                this.W2 = true;
            }
        }
    }
}
