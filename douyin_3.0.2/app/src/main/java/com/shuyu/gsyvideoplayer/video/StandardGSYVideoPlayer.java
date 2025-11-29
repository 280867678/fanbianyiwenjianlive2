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
import com.shuyu.gsyvideoplayer.C5633R;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.p296f.NetworkUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* loaded from: classes2.dex */
public class StandardGSYVideoPlayer extends GSYVideoPlayer {

    /* renamed from: h */
    protected Dialog f30460h;

    /* renamed from: i */
    protected Dialog f30461i;

    /* renamed from: j */
    protected Dialog f30462j;

    /* renamed from: k */
    protected ProgressBar f30463k;

    /* renamed from: l */
    protected ProgressBar f30464l;

    /* renamed from: m */
    protected TextView f30465m;

    /* renamed from: n */
    protected TextView f30466n;

    /* renamed from: o */
    protected TextView f30467o;

    /* renamed from: p */
    protected ImageView f30468p;

    /* renamed from: q */
    protected Drawable f30469q;

    /* renamed from: r */
    protected Drawable f30470r;

    /* renamed from: s */
    protected Drawable f30471s;

    /* renamed from: t */
    protected Drawable f30472t;

    /* renamed from: u */
    protected Drawable f30473u;

    /* renamed from: v */
    protected int f30474v = -11;

    /* renamed from: w */
    protected int f30475w = -11;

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
    public void mo4424a(Context context) {
        super.mo4424a(context);
        if (this.f30469q != null) {
            this.f30534aL.setProgressDrawable(this.f30469q);
        }
        if (this.f30470r != null) {
            this.f30524aB.setProgressDrawable(this.f30469q);
        }
        if (this.f30471s != null) {
            this.f30524aB.setThumb(this.f30471s);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C5633R.C5636layout.video_layout_standard;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: A */
    public void mo4441A() {
        if (this.f30586bE != null) {
            Debuger.m5578a("onClickStartThumb");
            this.f30586bE.mo5669t(this.f30614bz, this.f30583bB, this);
        }
        mo5083o();
        m5130am();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: B */
    public void mo4440B() {
        if (!NetworkUtils.m5346b(this.f30613by)) {
            mo4441A();
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivityContext());
        builder.setMessage(getResources().getString(C5633R.string.tips_not_wifi));
        builder.setPositiveButton(getResources().getString(C5633R.string.tips_not_wifi_confirm), new DialogInterface.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                StandardGSYVideoPlayer.this.mo4441A();
            }
        });
        builder.setNegativeButton(getResources().getString(C5633R.string.tips_not_wifi_cancel), new DialogInterface.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.create().show();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4427a(float f, String str, int i, String str2, int i2) {
        ProgressBar progressBar;
        TextView textView;
        TextView textView2;
        if (this.f30462j == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getProgressDialogLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getProgressDialogProgressId()) instanceof ProgressBar) {
                this.f30463k = (ProgressBar) inflate.findViewById(getProgressDialogProgressId());
                Drawable drawable = this.f30473u;
                if (drawable != null) {
                    this.f30463k.setProgressDrawable(drawable);
                }
            }
            if (inflate.findViewById(getProgressDialogCurrentDurationTextId()) instanceof TextView) {
                this.f30466n = (TextView) inflate.findViewById(getProgressDialogCurrentDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogAllDurationTextId()) instanceof TextView) {
                this.f30467o = (TextView) inflate.findViewById(getProgressDialogAllDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogImageId()) instanceof ImageView) {
                this.f30468p = (ImageView) inflate.findViewById(getProgressDialogImageId());
            }
            this.f30462j = new Dialog(getActivityContext(), C5633R.style.video_style_dialog_progress);
            this.f30462j.setContentView(inflate);
            this.f30462j.getWindow().addFlags(8);
            this.f30462j.getWindow().addFlags(32);
            this.f30462j.getWindow().addFlags(16);
            this.f30462j.getWindow().setLayout(getWidth(), getHeight());
            int i3 = this.f30475w;
            if (!(i3 == -11 || (textView2 = this.f30467o) == null)) {
                textView2.setTextColor(i3);
            }
            int i4 = this.f30474v;
            if (!(i4 == -11 || (textView = this.f30466n) == null)) {
                textView.setTextColor(i4);
            }
            WindowManager.LayoutParams attributes = this.f30462j.getWindow().getAttributes();
            attributes.gravity = 48;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f30462j.getWindow().setAttributes(attributes);
        }
        if (!this.f30462j.isShowing()) {
            this.f30462j.show();
        }
        TextView textView3 = this.f30466n;
        if (textView3 != null) {
            textView3.setText(str);
        }
        TextView textView4 = this.f30467o;
        if (textView4 != null) {
            textView4.setText(" / " + str2);
        }
        if (i2 > 0 && (progressBar = this.f30463k) != null) {
            progressBar.setProgress((i * 100) / i2);
        }
        if (f > 0.0f) {
            ImageView imageView = this.f30468p;
            if (imageView != null) {
                imageView.setBackgroundResource(C5633R.C5634drawable.video_forward_icon);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f30468p;
        if (imageView2 != null) {
            imageView2.setBackgroundResource(C5633R.C5634drawable.video_backward_icon);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: C */
    protected void mo4439C() {
        Dialog dialog = this.f30462j;
        if (dialog != null) {
            dialog.dismiss();
            this.f30462j = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4428a(float f, int i) {
        ProgressBar progressBar;
        if (this.f30461i == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getVolumeLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getVolumeProgressId()) instanceof ProgressBar) {
                this.f30464l = (ProgressBar) inflate.findViewById(getVolumeProgressId());
                Drawable drawable = this.f30472t;
                if (!(drawable == null || (progressBar = this.f30464l) == null)) {
                    progressBar.setProgressDrawable(drawable);
                }
            }
            this.f30461i = new Dialog(getActivityContext(), C5633R.style.video_style_dialog_progress);
            this.f30461i.setContentView(inflate);
            this.f30461i.getWindow().addFlags(8);
            this.f30461i.getWindow().addFlags(32);
            this.f30461i.getWindow().addFlags(16);
            this.f30461i.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.f30461i.getWindow().getAttributes();
            attributes.gravity = 51;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f30461i.getWindow().setAttributes(attributes);
        }
        if (!this.f30461i.isShowing()) {
            this.f30461i.show();
        }
        ProgressBar progressBar2 = this.f30464l;
        if (progressBar2 != null) {
            progressBar2.setProgress(i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: D */
    protected void mo4438D() {
        Dialog dialog = this.f30461i;
        if (dialog != null) {
            dialog.dismiss();
            this.f30461i = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4429a(float f) {
        if (this.f30460h == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getBrightnessLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getBrightnessTextId()) instanceof TextView) {
                this.f30465m = (TextView) inflate.findViewById(getBrightnessTextId());
            }
            this.f30460h = new Dialog(getActivityContext(), C5633R.style.video_style_dialog_progress);
            this.f30460h.setContentView(inflate);
            this.f30460h.getWindow().addFlags(8);
            this.f30460h.getWindow().addFlags(32);
            this.f30460h.getWindow().addFlags(16);
            this.f30460h.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.f30460h.getWindow().getAttributes();
            attributes.gravity = 53;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f30460h.getWindow().setAttributes(attributes);
        }
        if (!this.f30460h.isShowing()) {
            this.f30460h.show();
        }
        TextView textView = this.f30465m;
        if (textView != null) {
            textView.setText(((int) (f * 100.0f)) + "%");
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: E */
    protected void mo4437E() {
        Dialog dialog = this.f30460h;
        if (dialog != null) {
            dialog.dismiss();
            this.f30460h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4419a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4419a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        StandardGSYVideoPlayer standardGSYVideoPlayer = (StandardGSYVideoPlayer) gSYBaseVideoPlayer;
        StandardGSYVideoPlayer standardGSYVideoPlayer2 = (StandardGSYVideoPlayer) gSYBaseVideoPlayer2;
        if (!(standardGSYVideoPlayer2.f30524aB == null || standardGSYVideoPlayer.f30524aB == null)) {
            standardGSYVideoPlayer2.f30524aB.setProgress(standardGSYVideoPlayer.f30524aB.getProgress());
            standardGSYVideoPlayer2.f30524aB.setSecondaryProgress(standardGSYVideoPlayer.f30524aB.getSecondaryProgress());
        }
        if (!(standardGSYVideoPlayer2.f30529aG == null || standardGSYVideoPlayer.f30529aG == null)) {
            standardGSYVideoPlayer2.f30529aG.setText(standardGSYVideoPlayer.f30529aG.getText());
        }
        if (standardGSYVideoPlayer2.f30528aF != null && standardGSYVideoPlayer.f30528aF != null) {
            standardGSYVideoPlayer2.f30528aF.setText(standardGSYVideoPlayer.f30528aF.getText());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo4423a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a = super.mo4423a(context, z, z2);
        if (a != null) {
            StandardGSYVideoPlayer standardGSYVideoPlayer = (StandardGSYVideoPlayer) a;
            standardGSYVideoPlayer.setLockClickListener(this.f30538aP);
            standardGSYVideoPlayer.setNeedLockFull(m5121av());
            m5180a(standardGSYVideoPlayer);
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: q */
    public void mo4387q() {
        if (this.f30601bm && this.f30563av && this.f30564aw) {
            mo4446a(this.f30527aE, 0);
        } else if (this.f30590bb == 1) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                mo5175l();
            } else {
                mo4398d();
            }
        } else if (this.f30590bb == 2) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                m5187H();
            } else {
                mo4392k();
            }
        } else if (this.f30590bb == 5) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                mo4452I();
            } else {
                mo4395f();
            }
        } else if (this.f30590bb == 6) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                m5184L();
            } else {
                mo4436F();
            }
        } else if (this.f30590bb == 3 && this.f30532aJ != null) {
            if (this.f30532aJ.getVisibility() == 0) {
                m5186J();
            } else {
                mo4390m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: g */
    public void mo4393g() {
        mo4446a((View) this.f30532aJ, 4);
        mo4446a((View) this.f30531aI, 4);
        mo4446a(this.f30534aL, 0);
        mo4446a(this.f30566ay, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: p */
    public void mo4388p() {
        Debuger.m5578a("changeUiToNormal");
        int i = 0;
        mo4446a((View) this.f30531aI, 0);
        mo4446a((View) this.f30532aJ, 4);
        mo4446a(this.f30566ay, 0);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 0);
        mo4446a(this.f30534aL, 4);
        ImageView imageView = this.f30527aE;
        if (!this.f30601bm || !this.f30564aw) {
            i = 8;
        }
        mo4446a(imageView, i);
        mo5177b();
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: d */
    public void mo4398d() {
        Debuger.m5578a("changeUiToPreparingShow");
        mo4446a((View) this.f30531aI, 0);
        mo4446a((View) this.f30532aJ, 0);
        mo4446a(this.f30566ay, 4);
        mo4446a(this.f30523aA, 0);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30534aL, 4);
        mo4446a(this.f30527aE, 8);
        if ((this.f30523aA instanceof ENDownloadView) && ((ENDownloadView) this.f30523aA).getCurrentState() == 0) {
            ((ENDownloadView) this.f30523aA).m1938b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: k */
    public void mo4392k() {
        Debuger.m5578a("changeUiToPlayingShow");
        int i = 0;
        mo4446a((View) this.f30531aI, 0);
        mo4446a((View) this.f30532aJ, 0);
        mo4446a(this.f30566ay, 0);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30534aL, 4);
        ImageView imageView = this.f30527aE;
        if (!this.f30601bm || !this.f30564aw) {
            i = 8;
        }
        mo4446a(imageView, i);
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
        mo5177b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: f */
    public void mo4395f() {
        Debuger.m5578a("changeUiToPauseShow");
        int i = 0;
        mo4446a((View) this.f30531aI, 0);
        mo4446a((View) this.f30532aJ, 0);
        mo4446a(this.f30566ay, 0);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30534aL, 4);
        ImageView imageView = this.f30527aE;
        if (!this.f30601bm || !this.f30564aw) {
            i = 8;
        }
        mo4446a(imageView, i);
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
        mo5177b();
        m5094aw();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: m */
    public void mo4390m() {
        Debuger.m5578a("changeUiToPlayingBufferingShow");
        mo4446a((View) this.f30531aI, 0);
        mo4446a((View) this.f30532aJ, 0);
        mo4446a(this.f30566ay, 4);
        mo4446a(this.f30523aA, 0);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30534aL, 4);
        mo4446a(this.f30527aE, 8);
        if ((this.f30523aA instanceof ENDownloadView) && ((ENDownloadView) this.f30523aA).getCurrentState() == 0) {
            ((ENDownloadView) this.f30523aA).m1938b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: F */
    public void mo4436F() {
        Debuger.m5578a("changeUiToCompleteShow");
        int i = 0;
        mo4446a((View) this.f30531aI, 0);
        mo4446a((View) this.f30532aJ, 0);
        mo4446a(this.f30566ay, 0);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 0);
        mo4446a(this.f30534aL, 4);
        ImageView imageView = this.f30527aE;
        if (!this.f30601bm || !this.f30564aw) {
            i = 8;
        }
        mo4446a(imageView, i);
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
        mo5177b();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: G */
    protected void mo4435G() {
        Debuger.m5578a("changeUiToError");
        mo4446a((View) this.f30531aI, 4);
        mo4446a((View) this.f30532aJ, 4);
        int i = 0;
        mo4446a(this.f30566ay, 0);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30534aL, 4);
        ImageView imageView = this.f30527aE;
        if (!this.f30601bm || !this.f30564aw) {
            i = 8;
        }
        mo4446a(imageView, i);
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
        mo5177b();
    }

    protected int getProgressDialogLayoutId() {
        return C5633R.C5636layout.video_progress_dialog;
    }

    protected int getProgressDialogProgressId() {
        return C5633R.C5635id.duration_progressbar;
    }

    protected int getProgressDialogCurrentDurationTextId() {
        return C5633R.C5635id.tv_current;
    }

    protected int getProgressDialogAllDurationTextId() {
        return C5633R.C5635id.tv_duration;
    }

    protected int getProgressDialogImageId() {
        return C5633R.C5635id.duration_image_tip;
    }

    protected int getVolumeLayoutId() {
        return C5633R.C5636layout.video_volume_dialog;
    }

    protected int getVolumeProgressId() {
        return C5633R.C5635id.volume_progressbar;
    }

    protected int getBrightnessLayoutId() {
        return C5633R.C5636layout.video_brightness;
    }

    protected int getBrightnessTextId() {
        return C5633R.C5635id.app_video_brightness;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public void mo5175l() {
        Debuger.m5578a("changeUiToPrepareingClear");
        mo4446a((View) this.f30531aI, 4);
        mo4446a((View) this.f30532aJ, 4);
        mo4446a(this.f30566ay, 4);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30534aL, 4);
        mo4446a(this.f30527aE, 8);
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: H */
    public void m5187H() {
        Debuger.m5578a("changeUiToPlayingClear");
        m5185K();
        mo4446a(this.f30534aL, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: I */
    public void mo4452I() {
        Debuger.m5578a("changeUiToPauseClear");
        m5185K();
        mo4446a(this.f30534aL, 0);
        m5094aw();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: J */
    public void m5186J() {
        Debuger.m5578a("changeUiToPlayingBufferingClear");
        mo4446a((View) this.f30531aI, 4);
        mo4446a((View) this.f30532aJ, 4);
        mo4446a(this.f30566ay, 4);
        mo4446a(this.f30523aA, 0);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30534aL, 0);
        mo4446a(this.f30527aE, 8);
        if ((this.f30523aA instanceof ENDownloadView) && ((ENDownloadView) this.f30523aA).getCurrentState() == 0) {
            ((ENDownloadView) this.f30523aA).m1938b();
        }
        mo5177b();
    }

    /* renamed from: K */
    protected void m5185K() {
        Debuger.m5578a("changeUiToClear");
        mo4446a((View) this.f30531aI, 4);
        mo4446a((View) this.f30532aJ, 4);
        mo4446a(this.f30566ay, 4);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30534aL, 4);
        mo4446a(this.f30527aE, 8);
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: L */
    public void m5184L() {
        Debuger.m5578a("changeUiToCompleteClear");
        mo4446a((View) this.f30531aI, 4);
        mo4446a((View) this.f30532aJ, 4);
        int i = 0;
        mo4446a(this.f30566ay, 0);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 0);
        mo4446a(this.f30534aL, 0);
        ImageView imageView = this.f30527aE;
        if (!this.f30601bm || !this.f30564aw) {
            i = 8;
        }
        mo4446a(imageView, i);
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
        mo5177b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo5177b() {
        if (this.f30566ay instanceof ENPlayView) {
            ENPlayView eNPlayView = (ENPlayView) this.f30566ay;
            eNPlayView.setDuration(CropImageView.f31440b);
            if (this.f30590bb == 2) {
                eNPlayView.m1928a();
            } else if (this.f30590bb == 7) {
                eNPlayView.m1925b();
            } else {
                eNPlayView.m1925b();
            }
        } else if (this.f30566ay instanceof ImageView) {
            ImageView imageView = (ImageView) this.f30566ay;
            if (this.f30590bb == 2) {
                imageView.setImageResource(C5633R.C5634drawable.video_click_pause_selector);
            } else if (this.f30590bb == 7) {
                imageView.setImageResource(C5633R.C5634drawable.video_click_error_selector);
            } else {
                imageView.setImageResource(C5633R.C5634drawable.video_click_play_selector);
            }
        }
    }

    /* renamed from: a */
    private void m5180a(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.f30469q;
        if (drawable2 != null) {
            standardGSYVideoPlayer.setBottomProgressBarDrawable(drawable2);
        }
        Drawable drawable3 = this.f30470r;
        if (!(drawable3 == null || (drawable = this.f30471s) == null)) {
            standardGSYVideoPlayer.m5183a(drawable3, drawable);
        }
        Drawable drawable4 = this.f30472t;
        if (drawable4 != null) {
            standardGSYVideoPlayer.setDialogVolumeProgressBar(drawable4);
        }
        Drawable drawable5 = this.f30473u;
        if (drawable5 != null) {
            standardGSYVideoPlayer.setDialogProgressBar(drawable5);
        }
        int i2 = this.f30474v;
        if (i2 >= 0 && (i = this.f30475w) >= 0) {
            standardGSYVideoPlayer.m5176c(i2, i);
        }
    }

    /* renamed from: a */
    public void m5183a(Drawable drawable, Drawable drawable2) {
        this.f30470r = drawable;
        this.f30471s = drawable2;
        if (this.f30524aB != null) {
            this.f30524aB.setProgressDrawable(drawable);
            this.f30524aB.setThumb(drawable2);
        }
    }

    public void setBottomProgressBarDrawable(Drawable drawable) {
        this.f30469q = drawable;
        if (this.f30534aL != null) {
            this.f30534aL.setProgressDrawable(drawable);
        }
    }

    public void setDialogVolumeProgressBar(Drawable drawable) {
        this.f30472t = drawable;
    }

    public void setDialogProgressBar(Drawable drawable) {
        this.f30473u = drawable;
    }

    /* renamed from: c */
    public void m5176c(int i, int i2) {
        this.f30474v = i;
        this.f30475w = i2;
    }

    /* renamed from: a */
    public void m5182a(GSYVideoShotListener eVar) {
        m5181a(eVar, false);
    }

    /* renamed from: a */
    public void m5181a(GSYVideoShotListener eVar, boolean z) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().m5285a(eVar, z);
        }
    }

    /* renamed from: a */
    public void m5179a(File file, GSYVideoShotSaveListener fVar) {
        m5178a(file, false, fVar);
    }

    /* renamed from: a */
    public void m5178a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().m5281a(file, z, fVar);
        }
    }
}
