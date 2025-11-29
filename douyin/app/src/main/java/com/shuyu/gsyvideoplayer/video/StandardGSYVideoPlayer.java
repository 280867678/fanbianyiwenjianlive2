package com.shuyu.gsyvideoplayer.video;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.shuyu.gsyvideoplayer.R;
import com.shuyu.gsyvideoplayer.g.e;
import com.shuyu.gsyvideoplayer.g.f;
import com.shuyu.gsyvideoplayer.k.c;
import com.shuyu.gsyvideoplayer.k.l;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* loaded from: classes2.dex */
public class StandardGSYVideoPlayer extends GSYVideoPlayer {
    protected ProgressBar A2;
    protected TextView B2;
    protected TextView C2;
    protected TextView D2;
    protected ImageView E2;
    protected Drawable F2;
    protected Drawable G2;
    protected Drawable H2;
    protected Drawable I2;
    protected Drawable J2;
    protected int K2 = -11;
    protected int L2 = -11;
    protected Dialog w2;
    protected Dialog x2;
    protected Dialog y2;
    protected ProgressBar z2;

    /* loaded from: classes2.dex */
    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            StandardGSYVideoPlayer.this.L();
        }
    }

    /* loaded from: classes2.dex */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public StandardGSYVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    protected void J0() {
        c.b("changeUiToClear");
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
    public void K0() {
        c.b("changeUiToCompleteClear");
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
        P0();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void L() {
        if (this.a1 != null) {
            c.b("onClickStartThumb");
            this.a1.e(this.V0, this.X0, this);
        }
        F();
        q0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void L0() {
        c.b("changeUiToPauseClear");
        J0();
        a(this.a2, 0);
        O();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void M0() {
        c.b("changeUiToPlayingBufferingClear");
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
        P0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void N0() {
        c.b("changeUiToPlayingClear");
        J0();
        a(this.a2, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void O0() {
        c.b("changeUiToPrepareingClear");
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

    protected void P0() {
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
                imageView.setImageResource(R.drawable.video_click_error_selector);
            } else {
                imageView.setImageResource(R.drawable.video_click_play_selector);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void R() {
        c.b("changeUiToCompleteShow");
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
        P0();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void S() {
        c.b("changeUiToError");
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
        P0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void T() {
        c.b("changeUiToNormal");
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
        P0();
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void U() {
        c.b("changeUiToPauseShow");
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
        P0();
        O();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void V() {
        c.b("changeUiToPlayingBufferingShow");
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
    public void W() {
        c.b("changeUiToPlayingShow");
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
        P0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void X() {
        c.b("changeUiToPreparingShow");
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
    protected void a(float f, String str, int i, String str2, int i2) {
        ProgressBar progressBar;
        TextView textView;
        TextView textView2;
        if (this.y2 == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getProgressDialogLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getProgressDialogProgressId()) instanceof ProgressBar) {
                this.z2 = (ProgressBar) inflate.findViewById(getProgressDialogProgressId());
                Drawable drawable = this.J2;
                if (drawable != null) {
                    this.z2.setProgressDrawable(drawable);
                }
            }
            if (inflate.findViewById(getProgressDialogCurrentDurationTextId()) instanceof TextView) {
                this.C2 = (TextView) inflate.findViewById(getProgressDialogCurrentDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogAllDurationTextId()) instanceof TextView) {
                this.D2 = (TextView) inflate.findViewById(getProgressDialogAllDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogImageId()) instanceof ImageView) {
                this.E2 = (ImageView) inflate.findViewById(getProgressDialogImageId());
            }
            this.y2 = new Dialog(getActivityContext(), R.style.video_style_dialog_progress);
            this.y2.setContentView(inflate);
            this.y2.getWindow().addFlags(8);
            this.y2.getWindow().addFlags(32);
            this.y2.getWindow().addFlags(16);
            this.y2.getWindow().setLayout(getWidth(), getHeight());
            int i3 = this.L2;
            if (!(i3 == -11 || (textView2 = this.D2) == null)) {
                textView2.setTextColor(i3);
            }
            int i4 = this.K2;
            if (!(i4 == -11 || (textView = this.C2) == null)) {
                textView.setTextColor(i4);
            }
            WindowManager.LayoutParams attributes = this.y2.getWindow().getAttributes();
            attributes.gravity = 48;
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
        TextView textView3 = this.C2;
        if (textView3 != null) {
            textView3.setText(str);
        }
        TextView textView4 = this.D2;
        if (textView4 != null) {
            textView4.setText(" / " + str2);
        }
        if (i2 > 0 && (progressBar = this.z2) != null) {
            progressBar.setProgress((i * 100) / i2);
        }
        if (f > 0.0f) {
            ImageView imageView = this.E2;
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.video_forward_icon);
                return;
            }
            return;
        }
        ImageView imageView2 = this.E2;
        if (imageView2 != null) {
            imageView2.setBackgroundResource(R.drawable.video_backward_icon);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void a0() {
        Dialog dialog = this.w2;
        if (dialog != null) {
            dialog.dismiss();
            this.w2 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void b(Context context) {
        super.b(context);
        Drawable drawable = this.F2;
        if (drawable != null) {
            this.a2.setProgressDrawable(drawable);
        }
        if (this.G2 != null) {
            this.Q1.setProgressDrawable(this.F2);
        }
        Drawable drawable2 = this.H2;
        if (drawable2 != null) {
            this.Q1.setThumb(drawable2);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void b0() {
        Dialog dialog = this.y2;
        if (dialog != null) {
            dialog.dismiss();
            this.y2 = null;
        }
    }

    public void c(int i, int i2) {
        this.K2 = i;
        this.L2 = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void c0() {
        Dialog dialog = this.x2;
        if (dialog != null) {
            dialog.dismiss();
            this.x2 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void d0() {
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

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.video_layout_standard;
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void p0() {
        if (!l.g(this.U0)) {
            L();
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivityContext());
        builder.setMessage(getResources().getString(R.string.tips_not_wifi));
        builder.setPositiveButton(getResources().getString(R.string.tips_not_wifi_confirm), new a());
        builder.setNegativeButton(getResources().getString(R.string.tips_not_wifi_cancel), new b());
        builder.create().show();
    }

    public void setBottomProgressBarDrawable(Drawable drawable) {
        this.F2 = drawable;
        ProgressBar progressBar = this.a2;
        if (progressBar != null) {
            progressBar.setProgressDrawable(drawable);
        }
    }

    public void setDialogProgressBar(Drawable drawable) {
        this.J2 = drawable;
    }

    public void setDialogVolumeProgressBar(Drawable drawable) {
        this.I2 = drawable;
    }

    public StandardGSYVideoPlayer(Context context) {
        super(context);
    }

    public StandardGSYVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void b(float f) {
        if (this.w2 == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getBrightnessLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getBrightnessTextId()) instanceof TextView) {
                this.B2 = (TextView) inflate.findViewById(getBrightnessTextId());
            }
            this.w2 = new Dialog(getActivityContext(), R.style.video_style_dialog_progress);
            this.w2.setContentView(inflate);
            this.w2.getWindow().addFlags(8);
            this.w2.getWindow().addFlags(32);
            this.w2.getWindow().addFlags(16);
            this.w2.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.w2.getWindow().getAttributes();
            attributes.gravity = 53;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.w2.getWindow().setAttributes(attributes);
        }
        if (!this.w2.isShowing()) {
            this.w2.show();
        }
        TextView textView = this.B2;
        if (textView != null) {
            textView.setText(((int) (f * 100.0f)) + "%");
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void a(float f, int i) {
        ProgressBar progressBar;
        if (this.x2 == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getVolumeLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getVolumeProgressId()) instanceof ProgressBar) {
                this.A2 = (ProgressBar) inflate.findViewById(getVolumeProgressId());
                Drawable drawable = this.I2;
                if (!(drawable == null || (progressBar = this.A2) == null)) {
                    progressBar.setProgressDrawable(drawable);
                }
            }
            this.x2 = new Dialog(getActivityContext(), R.style.video_style_dialog_progress);
            this.x2.setContentView(inflate);
            this.x2.getWindow().addFlags(8);
            this.x2.getWindow().addFlags(32);
            this.x2.getWindow().addFlags(16);
            this.x2.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.x2.getWindow().getAttributes();
            attributes.gravity = 51;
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
        ProgressBar progressBar2 = this.A2;
        if (progressBar2 != null) {
            progressBar2.setProgress(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        TextView textView;
        TextView textView2;
        SeekBar seekBar;
        super.a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        StandardGSYVideoPlayer standardGSYVideoPlayer = (StandardGSYVideoPlayer) gSYBaseVideoPlayer;
        StandardGSYVideoPlayer standardGSYVideoPlayer2 = (StandardGSYVideoPlayer) gSYBaseVideoPlayer2;
        SeekBar seekBar2 = standardGSYVideoPlayer2.Q1;
        if (!(seekBar2 == null || (seekBar = standardGSYVideoPlayer.Q1) == null)) {
            seekBar2.setProgress(seekBar.getProgress());
            standardGSYVideoPlayer2.Q1.setSecondaryProgress(standardGSYVideoPlayer.Q1.getSecondaryProgress());
        }
        TextView textView3 = standardGSYVideoPlayer2.V1;
        if (!(textView3 == null || (textView2 = standardGSYVideoPlayer.V1) == null)) {
            textView3.setText(textView2.getText());
        }
        TextView textView4 = standardGSYVideoPlayer2.U1;
        if (textView4 != null && (textView = standardGSYVideoPlayer.U1) != null) {
            textView4.setText(textView.getText());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a2 = super.a(context, z, z2);
        if (a2 != null) {
            StandardGSYVideoPlayer standardGSYVideoPlayer = (StandardGSYVideoPlayer) a2;
            standardGSYVideoPlayer.setLockClickListener(this.e2);
            standardGSYVideoPlayer.setNeedLockFull(g0());
            a(standardGSYVideoPlayer);
        }
        return a2;
    }

    private void a(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.F2;
        if (drawable2 != null) {
            standardGSYVideoPlayer.setBottomProgressBarDrawable(drawable2);
        }
        Drawable drawable3 = this.G2;
        if (!(drawable3 == null || (drawable = this.H2) == null)) {
            standardGSYVideoPlayer.a(drawable3, drawable);
        }
        Drawable drawable4 = this.I2;
        if (drawable4 != null) {
            standardGSYVideoPlayer.setDialogVolumeProgressBar(drawable4);
        }
        Drawable drawable5 = this.J2;
        if (drawable5 != null) {
            standardGSYVideoPlayer.setDialogProgressBar(drawable5);
        }
        int i2 = this.K2;
        if (i2 >= 0 && (i = this.L2) >= 0) {
            standardGSYVideoPlayer.c(i2, i);
        }
    }

    public void a(Drawable drawable, Drawable drawable2) {
        this.G2 = drawable;
        this.H2 = drawable2;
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
}
