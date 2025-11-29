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
import android.widget.TextView;
import com.shuyu.gsyvideoplayer.C6705R;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.p325f.NetworkUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* loaded from: classes2.dex */
public class StandardGSYVideoPlayer extends GSYVideoPlayer {

    /* renamed from: h */
    protected Dialog f34093h;

    /* renamed from: i */
    protected Dialog f34094i;

    /* renamed from: j */
    protected Dialog f34095j;

    /* renamed from: k */
    protected ProgressBar f34096k;

    /* renamed from: l */
    protected ProgressBar f34097l;

    /* renamed from: m */
    protected TextView f34098m;

    /* renamed from: n */
    protected TextView f34099n;

    /* renamed from: o */
    protected TextView f34100o;

    /* renamed from: p */
    protected ImageView f34101p;

    /* renamed from: q */
    protected Drawable f34102q;

    /* renamed from: r */
    protected Drawable f34103r;

    /* renamed from: s */
    protected Drawable f34104s;

    /* renamed from: t */
    protected Drawable f34105t;

    /* renamed from: u */
    protected Drawable f34106u;

    /* renamed from: v */
    protected int f34107v = -11;

    /* renamed from: w */
    protected int f34108w = -11;

    public StandardGSYVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public StandardGSYVideoPlayer(Context context) {
        super(context);
    }

    public StandardGSYVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4351a(Context context) {
        super.mo4351a(context);
        if (this.f34102q != null) {
            this.f34167aL.setProgressDrawable(this.f34102q);
        }
        if (this.f34103r != null) {
            this.f34157aB.setProgressDrawable(this.f34102q);
        }
        if (this.f34104s != null) {
            this.f34157aB.setThumb(this.f34104s);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C6705R.C6708layout.video_layout_standard;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: U_ */
    public void mo4357U_() {
        if (this.f34219bE != null) {
            Debuger.m5499a("onClickStartThumb");
            this.f34219bE.mo5590t(this.f34247bz, this.f34216bB, this);
        }
        mo5034C();
        m5048am();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: E */
    public void mo4366E() {
        if (!NetworkUtils.m5267b(this.f34246by)) {
            mo4357U_();
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivityContext());
        builder.setMessage(getResources().getString(C6705R.string.tips_not_wifi));
        builder.setPositiveButton(getResources().getString(C6705R.string.tips_not_wifi_confirm), new DialogInterface.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                StandardGSYVideoPlayer.this.mo4357U_();
            }
        });
        builder.setNegativeButton(getResources().getString(C6705R.string.tips_not_wifi_cancel), new DialogInterface.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.create().show();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4354a(float f, String str, int i, String str2, int i2) {
        ProgressBar progressBar;
        TextView textView;
        TextView textView2;
        if (this.f34095j == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getProgressDialogLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getProgressDialogProgressId()) instanceof ProgressBar) {
                this.f34096k = (ProgressBar) inflate.findViewById(getProgressDialogProgressId());
                Drawable drawable = this.f34106u;
                if (drawable != null) {
                    this.f34096k.setProgressDrawable(drawable);
                }
            }
            if (inflate.findViewById(getProgressDialogCurrentDurationTextId()) instanceof TextView) {
                this.f34099n = (TextView) inflate.findViewById(getProgressDialogCurrentDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogAllDurationTextId()) instanceof TextView) {
                this.f34100o = (TextView) inflate.findViewById(getProgressDialogAllDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogImageId()) instanceof ImageView) {
                this.f34101p = (ImageView) inflate.findViewById(getProgressDialogImageId());
            }
            this.f34095j = new Dialog(getActivityContext(), C6705R.style.video_style_dialog_progress);
            this.f34095j.setContentView(inflate);
            this.f34095j.getWindow().addFlags(8);
            this.f34095j.getWindow().addFlags(32);
            this.f34095j.getWindow().addFlags(16);
            this.f34095j.getWindow().setLayout(getWidth(), getHeight());
            int i3 = this.f34108w;
            if (!(i3 == -11 || (textView2 = this.f34100o) == null)) {
                textView2.setTextColor(i3);
            }
            int i4 = this.f34107v;
            if (!(i4 == -11 || (textView = this.f34099n) == null)) {
                textView.setTextColor(i4);
            }
            WindowManager.LayoutParams attributes = this.f34095j.getWindow().getAttributes();
            attributes.gravity = 48;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f34095j.getWindow().setAttributes(attributes);
        }
        if (!this.f34095j.isShowing()) {
            this.f34095j.show();
        }
        TextView textView3 = this.f34099n;
        if (textView3 != null) {
            textView3.setText(str);
        }
        TextView textView4 = this.f34100o;
        if (textView4 != null) {
            textView4.setText(" / " + str2);
        }
        if (i2 > 0 && (progressBar = this.f34096k) != null) {
            progressBar.setProgress((i * 100) / i2);
        }
        if (f > 0.0f) {
            ImageView imageView = this.f34101p;
            if (imageView != null) {
                imageView.setBackgroundResource(C6705R.C6706drawable.video_forward_icon);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f34101p;
        if (imageView2 != null) {
            imageView2.setBackgroundResource(C6705R.C6706drawable.video_backward_icon);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: F */
    protected void mo4365F() {
        Dialog dialog = this.f34095j;
        if (dialog != null) {
            dialog.dismiss();
            this.f34095j = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4355a(float f, int i) {
        ProgressBar progressBar;
        if (this.f34094i == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getVolumeLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getVolumeProgressId()) instanceof ProgressBar) {
                this.f34097l = (ProgressBar) inflate.findViewById(getVolumeProgressId());
                Drawable drawable = this.f34105t;
                if (!(drawable == null || (progressBar = this.f34097l) == null)) {
                    progressBar.setProgressDrawable(drawable);
                }
            }
            this.f34094i = new Dialog(getActivityContext(), C6705R.style.video_style_dialog_progress);
            this.f34094i.setContentView(inflate);
            this.f34094i.getWindow().addFlags(8);
            this.f34094i.getWindow().addFlags(32);
            this.f34094i.getWindow().addFlags(16);
            this.f34094i.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.f34094i.getWindow().getAttributes();
            attributes.gravity = 51;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f34094i.getWindow().setAttributes(attributes);
        }
        if (!this.f34094i.isShowing()) {
            this.f34094i.show();
        }
        ProgressBar progressBar2 = this.f34097l;
        if (progressBar2 != null) {
            progressBar2.setProgress(i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: G */
    protected void mo4364G() {
        Dialog dialog = this.f34094i;
        if (dialog != null) {
            dialog.dismiss();
            this.f34094i = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4356a(float f) {
        if (this.f34093h == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getBrightnessLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getBrightnessTextId()) instanceof TextView) {
                this.f34098m = (TextView) inflate.findViewById(getBrightnessTextId());
            }
            this.f34093h = new Dialog(getActivityContext(), C6705R.style.video_style_dialog_progress);
            this.f34093h.setContentView(inflate);
            this.f34093h.getWindow().addFlags(8);
            this.f34093h.getWindow().addFlags(32);
            this.f34093h.getWindow().addFlags(16);
            this.f34093h.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.f34093h.getWindow().getAttributes();
            attributes.gravity = 53;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f34093h.getWindow().setAttributes(attributes);
        }
        if (!this.f34093h.isShowing()) {
            this.f34093h.show();
        }
        TextView textView = this.f34098m;
        if (textView != null) {
            textView.setText(((int) (f * 100.0f)) + "%");
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: H */
    protected void mo4363H() {
        Dialog dialog = this.f34093h;
        if (dialog != null) {
            dialog.dismiss();
            this.f34093h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4346a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4346a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        StandardGSYVideoPlayer standardGSYVideoPlayer = (StandardGSYVideoPlayer) gSYBaseVideoPlayer;
        StandardGSYVideoPlayer standardGSYVideoPlayer2 = (StandardGSYVideoPlayer) gSYBaseVideoPlayer2;
        if (!(standardGSYVideoPlayer2.f34157aB == null || standardGSYVideoPlayer.f34157aB == null)) {
            standardGSYVideoPlayer2.f34157aB.setProgress(standardGSYVideoPlayer.f34157aB.getProgress());
            standardGSYVideoPlayer2.f34157aB.setSecondaryProgress(standardGSYVideoPlayer.f34157aB.getSecondaryProgress());
        }
        if (!(standardGSYVideoPlayer2.f34162aG == null || standardGSYVideoPlayer.f34162aG == null)) {
            standardGSYVideoPlayer2.f34162aG.setText(standardGSYVideoPlayer.f34162aG.getText());
        }
        if (standardGSYVideoPlayer2.f34161aF != null && standardGSYVideoPlayer.f34161aF != null) {
            standardGSYVideoPlayer2.f34161aF.setText(standardGSYVideoPlayer.f34161aF.getText());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo4350a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a = super.mo4350a(context, z, z2);
        if (a != null) {
            StandardGSYVideoPlayer standardGSYVideoPlayer = (StandardGSYVideoPlayer) a;
            standardGSYVideoPlayer.setLockClickListener(this.f34171aP);
            standardGSYVideoPlayer.setNeedLockFull(m5039av());
            m5101a(standardGSYVideoPlayer);
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: r */
    public void mo4313r() {
        if (this.f34234bm && this.f34196av && this.f34197aw) {
            mo5054a(this.f34160aE, 0);
        } else if (this.f34223bb == 1) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                mo5095l();
            } else {
                mo4325d();
            }
        } else if (this.f34223bb == 2) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                m5108J();
            } else {
                mo4317k();
            }
        } else if (this.f34223bb == 5) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                mo5096i();
            } else {
                mo4322f();
            }
        } else if (this.f34223bb == 6) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                m5105M();
            } else {
                mo4362I();
            }
        } else if (this.f34223bb == 3 && this.f34165aJ != null) {
            if (this.f34165aJ.getVisibility() == 0) {
                m5107K();
            } else {
                mo4315m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: g */
    public void mo4320g() {
        mo5054a((View) this.f34165aJ, 4);
        mo5054a((View) this.f34164aI, 4);
        mo5054a(this.f34167aL, 0);
        mo5054a(this.f34199ay, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: h */
    public void mo4319h() {
        Debuger.m5499a("changeUiToNormal");
        int i = 0;
        mo5054a((View) this.f34164aI, 0);
        mo5054a((View) this.f34165aJ, 4);
        mo5054a(this.f34199ay, 0);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 0);
        mo5054a(this.f34167aL, 4);
        ImageView imageView = this.f34160aE;
        if (!this.f34234bm || !this.f34197aw) {
            i = 8;
        }
        mo5054a(imageView, i);
        mo5098b();
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: d */
    public void mo4325d() {
        Debuger.m5499a("changeUiToPreparingShow");
        mo5054a((View) this.f34164aI, 0);
        mo5054a((View) this.f34165aJ, 0);
        mo5054a(this.f34199ay, 4);
        mo5054a(this.f34156aA, 0);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 4);
        mo5054a(this.f34160aE, 8);
        if ((this.f34156aA instanceof ENDownloadView) && ((ENDownloadView) this.f34156aA).getCurrentState() == 0) {
            ((ENDownloadView) this.f34156aA).m1938b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: k */
    public void mo4317k() {
        Debuger.m5499a("changeUiToPlayingShow");
        int i = 0;
        mo5054a((View) this.f34164aI, 0);
        mo5054a((View) this.f34165aJ, 0);
        mo5054a(this.f34199ay, 0);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 4);
        ImageView imageView = this.f34160aE;
        if (!this.f34234bm || !this.f34197aw) {
            i = 8;
        }
        mo5054a(imageView, i);
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
        mo5098b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: f */
    public void mo4322f() {
        Debuger.m5499a("changeUiToPauseShow");
        int i = 0;
        mo5054a((View) this.f34164aI, 0);
        mo5054a((View) this.f34165aJ, 0);
        mo5054a(this.f34199ay, 0);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 4);
        ImageView imageView = this.f34160aE;
        if (!this.f34234bm || !this.f34197aw) {
            i = 8;
        }
        mo5054a(imageView, i);
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
        mo5098b();
        m5009aw();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: m */
    public void mo4315m() {
        Debuger.m5499a("changeUiToPlayingBufferingShow");
        mo5054a((View) this.f34164aI, 0);
        mo5054a((View) this.f34165aJ, 0);
        mo5054a(this.f34199ay, 4);
        mo5054a(this.f34156aA, 0);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 4);
        mo5054a(this.f34160aE, 8);
        if ((this.f34156aA instanceof ENDownloadView) && ((ENDownloadView) this.f34156aA).getCurrentState() == 0) {
            ((ENDownloadView) this.f34156aA).m1938b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: I */
    public void mo4362I() {
        Debuger.m5499a("changeUiToCompleteShow");
        int i = 0;
        mo5054a((View) this.f34164aI, 0);
        mo5054a((View) this.f34165aJ, 0);
        mo5054a(this.f34199ay, 0);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 0);
        mo5054a(this.f34167aL, 4);
        ImageView imageView = this.f34160aE;
        if (!this.f34234bm || !this.f34197aw) {
            i = 8;
        }
        mo5054a(imageView, i);
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
        mo5098b();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: c */
    protected void mo4329c() {
        Debuger.m5499a("changeUiToError");
        mo5054a((View) this.f34164aI, 4);
        mo5054a((View) this.f34165aJ, 4);
        int i = 0;
        mo5054a(this.f34199ay, 0);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 4);
        ImageView imageView = this.f34160aE;
        if (!this.f34234bm || !this.f34197aw) {
            i = 8;
        }
        mo5054a(imageView, i);
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
        mo5098b();
    }

    protected int getProgressDialogLayoutId() {
        return C6705R.C6708layout.video_progress_dialog;
    }

    protected int getProgressDialogProgressId() {
        return C6705R.C6707id.duration_progressbar;
    }

    protected int getProgressDialogCurrentDurationTextId() {
        return C6705R.C6707id.tv_current;
    }

    protected int getProgressDialogAllDurationTextId() {
        return C6705R.C6707id.tv_duration;
    }

    protected int getProgressDialogImageId() {
        return C6705R.C6707id.duration_image_tip;
    }

    protected int getVolumeLayoutId() {
        return C6705R.C6708layout.video_volume_dialog;
    }

    protected int getVolumeProgressId() {
        return C6705R.C6707id.volume_progressbar;
    }

    protected int getBrightnessLayoutId() {
        return C6705R.C6708layout.video_brightness;
    }

    protected int getBrightnessTextId() {
        return C6705R.C6707id.app_video_brightness;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public void mo5095l() {
        Debuger.m5499a("changeUiToPrepareingClear");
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
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: J */
    public void m5108J() {
        Debuger.m5499a("changeUiToPlayingClear");
        m5106L();
        mo5054a(this.f34167aL, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public void mo5096i() {
        Debuger.m5499a("changeUiToPauseClear");
        m5106L();
        mo5054a(this.f34167aL, 0);
        m5009aw();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: K */
    public void m5107K() {
        Debuger.m5499a("changeUiToPlayingBufferingClear");
        mo5054a((View) this.f34164aI, 4);
        mo5054a((View) this.f34165aJ, 4);
        mo5054a(this.f34199ay, 4);
        mo5054a(this.f34156aA, 0);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 0);
        mo5054a(this.f34160aE, 8);
        if ((this.f34156aA instanceof ENDownloadView) && ((ENDownloadView) this.f34156aA).getCurrentState() == 0) {
            ((ENDownloadView) this.f34156aA).m1938b();
        }
        mo5098b();
    }

    /* renamed from: L */
    protected void m5106L() {
        Debuger.m5499a("changeUiToClear");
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
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: M */
    public void m5105M() {
        Debuger.m5499a("changeUiToCompleteClear");
        mo5054a((View) this.f34164aI, 4);
        mo5054a((View) this.f34165aJ, 4);
        int i = 0;
        mo5054a(this.f34199ay, 0);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 0);
        mo5054a(this.f34167aL, 0);
        ImageView imageView = this.f34160aE;
        if (!this.f34234bm || !this.f34197aw) {
            i = 8;
        }
        mo5054a(imageView, i);
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
        mo5098b();
    }

    /* renamed from: b */
    protected void mo5098b() {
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
                imageView.setImageResource(C6705R.C6706drawable.video_click_pause_selector);
            } else if (this.f34223bb == 7) {
                imageView.setImageResource(C6705R.C6706drawable.video_click_error_selector);
            } else {
                imageView.setImageResource(C6705R.C6706drawable.video_click_play_selector);
            }
        }
    }

    /* renamed from: a */
    private void m5101a(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.f34102q;
        if (drawable2 != null) {
            standardGSYVideoPlayer.setBottomProgressBarDrawable(drawable2);
        }
        Drawable drawable3 = this.f34103r;
        if (!(drawable3 == null || (drawable = this.f34104s) == null)) {
            standardGSYVideoPlayer.m5104a(drawable3, drawable);
        }
        Drawable drawable4 = this.f34105t;
        if (drawable4 != null) {
            standardGSYVideoPlayer.setDialogVolumeProgressBar(drawable4);
        }
        Drawable drawable5 = this.f34106u;
        if (drawable5 != null) {
            standardGSYVideoPlayer.setDialogProgressBar(drawable5);
        }
        int i2 = this.f34107v;
        if (i2 >= 0 && (i = this.f34108w) >= 0) {
            standardGSYVideoPlayer.m5097c(i2, i);
        }
    }

    /* renamed from: a */
    public void m5104a(Drawable drawable, Drawable drawable2) {
        this.f34103r = drawable;
        this.f34104s = drawable2;
        if (this.f34157aB != null) {
            this.f34157aB.setProgressDrawable(drawable);
            this.f34157aB.setThumb(drawable2);
        }
    }

    public void setBottomProgressBarDrawable(Drawable drawable) {
        this.f34102q = drawable;
        if (this.f34167aL != null) {
            this.f34167aL.setProgressDrawable(drawable);
        }
    }

    public void setDialogVolumeProgressBar(Drawable drawable) {
        this.f34105t = drawable;
    }

    public void setDialogProgressBar(Drawable drawable) {
        this.f34106u = drawable;
    }

    /* renamed from: c */
    public void m5097c(int i, int i2) {
        this.f34107v = i;
        this.f34108w = i2;
    }

    /* renamed from: a */
    public void m5103a(GSYVideoShotListener eVar) {
        m5102a(eVar, false);
    }

    /* renamed from: a */
    public void m5102a(GSYVideoShotListener eVar, boolean z) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().m5206a(eVar, z);
        }
    }

    /* renamed from: a */
    public void m5100a(File file, GSYVideoShotSaveListener fVar) {
        m5099a(file, false, fVar);
    }

    /* renamed from: a */
    public void m5099a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().m5202a(file, z, fVar);
        }
    }
}
