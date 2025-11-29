package com.xsl.exvideolib.view;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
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
import com.shuyu.gsyvideoplayer.C5633R;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.p296f.NetInfoModule;
import com.shuyu.gsyvideoplayer.p296f.NetworkUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.xsl.video.exvideolib.C5852R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* loaded from: classes2.dex */
public class XVideoPlayer2 extends GSYVideoPlayer {

    /* renamed from: a */
    XVideoPlayerListener f31171a;

    /* renamed from: b */
    protected Dialog f31172b;

    /* renamed from: c */
    protected Dialog f31177c;

    /* renamed from: d */
    protected Dialog f31178d;

    /* renamed from: e */
    protected ProgressBar f31179e;

    /* renamed from: f */
    protected ProgressBar f31180f;

    /* renamed from: g */
    protected TextView f31181g;

    /* renamed from: h */
    protected TextView f31182h;

    /* renamed from: i */
    protected TextView f31183i;

    /* renamed from: j */
    protected ImageView f31184j;

    /* renamed from: k */
    protected Drawable f31185k;

    /* renamed from: l */
    protected Drawable f31186l;

    /* renamed from: m */
    protected Drawable f31187m;

    /* renamed from: n */
    protected Drawable f31188n;

    /* renamed from: o */
    protected Drawable f31189o;

    /* renamed from: r */
    private LinearLayout f31192r;

    /* renamed from: s */
    private LinearLayout f31193s;

    /* renamed from: t */
    private LinearLayout f31194t;

    /* renamed from: u */
    private TextView f31195u;

    /* renamed from: v */
    private int f31196v;

    /* renamed from: p */
    protected int f31190p = -11;

    /* renamed from: q */
    protected int f31191q = -11;

    /* renamed from: w */
    private boolean f31197w = true;

    /* renamed from: bI */
    private boolean f31173bI = true;

    /* renamed from: bJ */
    private boolean f31174bJ = false;

    /* renamed from: bK */
    private long f31175bK = 30000;

    /* renamed from: bL */
    private boolean f31176bL = false;

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    public void setVideoPlayerListener(XVideoPlayerListener bVar) {
        this.f31171a = bVar;
    }

    public XVideoPlayer2(Context context, Boolean bool) {
        super(context, bool);
    }

    public XVideoPlayer2(Context context) {
        super(context);
    }

    public XVideoPlayer2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: n */
    protected boolean m4389n() {
        return !this.f31173bI;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getShrinkImageRes() {
        if (this.f30544ac == -1) {
            return C5852R.C5853drawable.icon_video_enlarge;
        }
        return this.f30544ac;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getEnlargeImageRes() {
        if (this.f30545ad == -1) {
            return C5852R.C5853drawable.icon_video_enlarge;
        }
        return this.f30545ad;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4424a(Context context) {
        super.mo4424a(context);
        if (this.f31185k != null) {
            this.f30534aL.setProgressDrawable(this.f31185k);
        }
        if (this.f31186l != null) {
            this.f30524aB.setProgressDrawable(this.f31185k);
        }
        if (this.f31187m != null) {
            this.f30524aB.setThumb(this.f31187m);
        }
        this.f31195u = (TextView) findViewById(C5852R.C5854id.play_tip);
        this.f31195u.setVisibility(8);
        this.f31192r = (LinearLayout) findViewById(C5852R.C5854id.ll_try_see);
        ((Button) findViewById(C5852R.C5854id.btn_vip)).setOnClickListener(this);
        ((Button) findViewById(C5852R.C5854id.btn_try_see)).setOnClickListener(this);
        ((TextView) findViewById(C5852R.C5854id.tv_see_content)).setText(getContext().getString(C5852R.string.watching_video));
        this.f31193s = (LinearLayout) findViewById(C5852R.C5854id.ll_try_see_end);
        ((TextView) findViewById(C5852R.C5854id.tv_see_content_end)).setText(getContext().getString(C5852R.string.watching_over));
        ((Button) findViewById(C5852R.C5854id.btn_try_see_end)).setOnClickListener(this);
        this.f31194t = (LinearLayout) findViewById(C5852R.C5854id.ll_net_change);
        findViewById(C5852R.C5854id.tv_net_change_tip);
        findViewById(C5852R.C5854id.btn_net_change_play).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public boolean mo4413a(String str, boolean z, File file, String str2, boolean z2) {
        return super.mo4413a(str, z, file, str2, z2);
    }

    /* renamed from: b */
    private void m4403b() {
        this.f31192r.setVisibility(0);
    }

    /* renamed from: l */
    private void m4391l() {
        this.f31192r.setVisibility(8);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C5852R.C5855layout.video_layout_x_player2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: B */
    protected void mo4440B() {
        if (!NetworkUtils.m5346b(this.f30613by)) {
            Toast.makeText(this.f30613by.getApplicationContext(), getResources().getString(C5852R.string.no_net), 1).show();
            return;
        }
        m4407aW();
        this.f31194t.setVisibility(0);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4427a(float f, String str, int i, String str2, int i2) {
        ProgressBar progressBar;
        TextView textView;
        TextView textView2;
        if (this.f31178d == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getProgressDialogLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getProgressDialogProgressId()) instanceof ProgressBar) {
                this.f31179e = (ProgressBar) inflate.findViewById(getProgressDialogProgressId());
                Drawable drawable = this.f31189o;
                if (drawable != null) {
                    this.f31179e.setProgressDrawable(drawable);
                }
            }
            if (inflate.findViewById(getProgressDialogCurrentDurationTextId()) instanceof TextView) {
                this.f31182h = (TextView) inflate.findViewById(getProgressDialogCurrentDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogAllDurationTextId()) instanceof TextView) {
                this.f31183i = (TextView) inflate.findViewById(getProgressDialogAllDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogImageId()) instanceof ImageView) {
                this.f31184j = (ImageView) inflate.findViewById(getProgressDialogImageId());
            }
            this.f31178d = new Dialog(getActivityContext(), C5852R.style.video_style_dialog_progress);
            this.f31178d.setContentView(inflate);
            this.f31178d.getWindow().addFlags(8);
            this.f31178d.getWindow().addFlags(32);
            this.f31178d.getWindow().addFlags(16);
            this.f31178d.getWindow().setLayout(getWidth(), getHeight());
            int i3 = this.f31191q;
            if (!(i3 == -11 || (textView2 = this.f31183i) == null)) {
                textView2.setTextColor(i3);
            }
            int i4 = this.f31190p;
            if (!(i4 == -11 || (textView = this.f31182h) == null)) {
                textView.setTextColor(i4);
            }
            WindowManager.LayoutParams attributes = this.f31178d.getWindow().getAttributes();
            attributes.gravity = 48;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f31178d.getWindow().setAttributes(attributes);
        }
        if (!this.f31178d.isShowing()) {
            this.f31178d.show();
        }
        TextView textView3 = this.f31182h;
        if (textView3 != null) {
            textView3.setText(str);
        }
        TextView textView4 = this.f31183i;
        if (textView4 != null) {
            textView4.setText(" / " + str2);
        }
        if (i2 > 0 && (progressBar = this.f31179e) != null) {
            progressBar.setProgress((i * 100) / i2);
        }
        if (f > 0.0f) {
            ImageView imageView = this.f31184j;
            if (imageView != null) {
                imageView.setBackgroundResource(C5852R.C5853drawable.video_forward_icon);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f31184j;
        if (imageView2 != null) {
            imageView2.setBackgroundResource(C5852R.C5853drawable.video_backward_icon);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: C */
    protected void mo4439C() {
        Dialog dialog = this.f31178d;
        if (dialog != null) {
            dialog.dismiss();
            this.f31178d = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4428a(float f, int i) {
        ProgressBar progressBar;
        if (this.f31177c == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getVolumeLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getVolumeProgressId()) instanceof ProgressBar) {
                this.f31180f = (ProgressBar) inflate.findViewById(getVolumeProgressId());
                Drawable drawable = this.f31188n;
                if (!(drawable == null || (progressBar = this.f31180f) == null)) {
                    progressBar.setProgressDrawable(drawable);
                }
            }
            this.f31177c = new Dialog(getActivityContext(), C5852R.style.video_style_dialog_progress);
            this.f31177c.setContentView(inflate);
            this.f31177c.getWindow().addFlags(8);
            this.f31177c.getWindow().addFlags(32);
            this.f31177c.getWindow().addFlags(16);
            this.f31177c.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.f31177c.getWindow().getAttributes();
            attributes.gravity = 51;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f31177c.getWindow().setAttributes(attributes);
        }
        if (!this.f31177c.isShowing()) {
            this.f31177c.show();
        }
        ProgressBar progressBar2 = this.f31180f;
        if (progressBar2 != null) {
            progressBar2.setProgress(i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: D */
    protected void mo4438D() {
        Dialog dialog = this.f31177c;
        if (dialog != null) {
            dialog.dismiss();
            this.f31177c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4429a(float f) {
        if (this.f31172b == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getBrightnessLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getBrightnessTextId()) instanceof TextView) {
                this.f31181g = (TextView) inflate.findViewById(getBrightnessTextId());
            }
            this.f31172b = new Dialog(getActivityContext(), C5852R.style.video_style_dialog_progress);
            this.f31172b.setContentView(inflate);
            this.f31172b.getWindow().addFlags(8);
            this.f31172b.getWindow().addFlags(32);
            this.f31172b.getWindow().addFlags(16);
            this.f31172b.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.f31172b.getWindow().getAttributes();
            attributes.gravity = 53;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f31172b.getWindow().setAttributes(attributes);
        }
        if (!this.f31172b.isShowing()) {
            this.f31172b.show();
        }
        TextView textView = this.f31181g;
        if (textView != null) {
            textView.setText(((int) (f * 100.0f)) + "%");
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: E */
    protected void mo4437E() {
        Dialog dialog = this.f31172b;
        if (dialog != null) {
            dialog.dismiss();
            this.f31172b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4419a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4419a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        XVideoPlayer2 xVideoPlayer2 = (XVideoPlayer2) gSYBaseVideoPlayer;
        XVideoPlayer2 xVideoPlayer22 = (XVideoPlayer2) gSYBaseVideoPlayer2;
        if (!(xVideoPlayer22.f30524aB == null || xVideoPlayer2.f30524aB == null)) {
            xVideoPlayer22.f30524aB.setProgress(xVideoPlayer2.f30524aB.getProgress());
            xVideoPlayer22.f30524aB.setSecondaryProgress(xVideoPlayer2.f30524aB.getSecondaryProgress());
        }
        if (!(xVideoPlayer22.f30529aG == null || xVideoPlayer2.f30529aG == null)) {
            xVideoPlayer22.f30529aG.setText(xVideoPlayer2.f30529aG.getText());
        }
        if (xVideoPlayer22.f30528aF != null && xVideoPlayer2.f30528aF != null) {
            xVideoPlayer22.f30528aF.setText(xVideoPlayer2.f30528aF.getText());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo4423a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a = super.mo4423a(context, z, z2);
        if (a != null) {
            XVideoPlayer2 xVideoPlayer2 = (XVideoPlayer2) a;
            xVideoPlayer2.setLockClickListener(this.f30538aP);
            xVideoPlayer2.setNeedLockFull(m5121av());
            m4394f(xVideoPlayer2);
            xVideoPlayer2.setVideoPlayerListener(this.f31171a);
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
                m4385z();
            } else {
                mo4398d();
            }
        } else if (this.f30590bb == 2) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                m4434H();
            } else {
                mo4392k();
            }
        } else if (this.f30590bb == 5) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                m4433I();
            } else {
                mo4395f();
            }
        } else if (this.f30590bb == 6) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                m4430L();
            } else {
                mo4436F();
            }
        } else if (this.f30590bb == 3 && this.f30532aJ != null) {
            if (this.f30532aJ.getVisibility() == 0) {
                m4432J();
            } else {
                mo4390m();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: g */
    protected void mo4393g() {
        mo4446a((View) this.f30532aJ, 4);
        mo4446a((View) this.f30531aI, 4);
        mo4446a(this.f30534aL, 0);
        mo4446a(this.f30566ay, 4);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: p */
    protected void mo4388p() {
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
        m4411aS();
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: d */
    protected void mo4398d() {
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

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: k */
    protected void mo4392k() {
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
        m4411aS();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: f */
    protected void mo4395f() {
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
        m4411aS();
        m5094aw();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: m */
    protected void mo4390m() {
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

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: F */
    protected void mo4436F() {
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
        m4411aS();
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
        m4411aS();
    }

    protected int getProgressDialogLayoutId() {
        return C5852R.C5855layout.video_progress_dialog;
    }

    protected int getProgressDialogProgressId() {
        return C5852R.C5854id.duration_progressbar;
    }

    protected int getProgressDialogCurrentDurationTextId() {
        return C5852R.C5854id.tv_current;
    }

    protected int getProgressDialogAllDurationTextId() {
        return C5852R.C5854id.tv_duration;
    }

    protected int getProgressDialogImageId() {
        return C5852R.C5854id.duration_image_tip;
    }

    protected int getVolumeLayoutId() {
        return C5852R.C5855layout.video_volume_dialog;
    }

    protected int getVolumeProgressId() {
        return C5852R.C5854id.volume_progressbar;
    }

    protected int getBrightnessLayoutId() {
        return C5852R.C5855layout.video_brightness;
    }

    protected int getBrightnessTextId() {
        return C5852R.C5854id.app_video_brightness;
    }

    /* renamed from: z */
    protected void m4385z() {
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

    /* renamed from: H */
    protected void m4434H() {
        Debuger.m5578a("changeUiToPlayingClear");
        m4431K();
        mo4446a(this.f30534aL, 0);
    }

    /* renamed from: I */
    protected void m4433I() {
        Debuger.m5578a("changeUiToPauseClear");
        m4431K();
        mo4446a(this.f30534aL, 0);
        m5094aw();
    }

    /* renamed from: J */
    protected void m4432J() {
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
        m4411aS();
    }

    /* renamed from: K */
    protected void m4431K() {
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

    /* renamed from: L */
    protected void m4430L() {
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
        m4411aS();
    }

    /* renamed from: aS */
    protected void m4411aS() {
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
                imageView.setImageResource(C5852R.C5853drawable.video_click_pause_selector);
                this.f31195u.setVisibility(8);
            } else if (this.f30590bb == 7) {
                imageView.setImageResource(C5852R.C5853drawable.video_click_error_selector);
                this.f31195u.setVisibility(0);
                if (this.f30584bC.equals("NONE")) {
                    this.f31195u.setText("没有网络,无法播放");
                    this.f31195u.setOnClickListener(new View.OnClickListener() { // from class: com.xsl.exvideolib.view.XVideoPlayer2.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            XVideoPlayer2.this.mo4405ah();
                        }
                    });
                    return;
                }
                this.f31195u.setText("播放失败,反馈给我们");
                this.f31195u.setOnClickListener(new View.OnClickListener() { // from class: com.xsl.exvideolib.view.XVideoPlayer2.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (XVideoPlayer2.this.f31171a != null) {
                            XVideoPlayer2.this.f31171a.m4369a(XVideoPlayer2.this.f30614bz);
                        }
                    }
                });
            } else {
                imageView.setImageResource(C5852R.C5853drawable.video_click_play_selector);
                this.f31195u.setVisibility(8);
            }
        }
    }

    /* renamed from: f */
    private void m4394f(XVideoPlayer2 xVideoPlayer2) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.f31185k;
        if (drawable2 != null) {
            xVideoPlayer2.setBottomProgressBarDrawable(drawable2);
        }
        Drawable drawable3 = this.f31186l;
        if (!(drawable3 == null || (drawable = this.f31187m) == null)) {
            xVideoPlayer2.m4422a(drawable3, drawable);
        }
        Drawable drawable4 = this.f31188n;
        if (drawable4 != null) {
            xVideoPlayer2.setDialogVolumeProgressBar(drawable4);
        }
        Drawable drawable5 = this.f31189o;
        if (drawable5 != null) {
            xVideoPlayer2.setDialogProgressBar(drawable5);
        }
        int i2 = this.f31190p;
        if (i2 >= 0 && (i = this.f31191q) >= 0) {
            xVideoPlayer2.m4400c(i2, i);
        }
    }

    /* renamed from: a */
    public void m4422a(Drawable drawable, Drawable drawable2) {
        this.f31186l = drawable;
        this.f31187m = drawable2;
        if (this.f30524aB != null) {
            this.f30524aB.setProgressDrawable(drawable);
            this.f30524aB.setThumb(drawable2);
        }
    }

    public void setBottomProgressBarDrawable(Drawable drawable) {
        this.f31185k = drawable;
        if (this.f30534aL != null) {
            this.f30534aL.setProgressDrawable(drawable);
        }
    }

    public void setDialogVolumeProgressBar(Drawable drawable) {
        this.f31188n = drawable;
    }

    public void setDialogProgressBar(Drawable drawable) {
        this.f31189o = drawable;
    }

    /* renamed from: c */
    public void m4400c(int i, int i2) {
        this.f31190p = i;
        this.f31191q = i2;
    }

    /* renamed from: a */
    public void m4421a(GSYVideoShotListener eVar) {
        m4420a(eVar, false);
    }

    /* renamed from: a */
    public void m4420a(GSYVideoShotListener eVar, boolean z) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().m5285a(eVar, z);
        }
    }

    /* renamed from: a */
    public void m4415a(File file, GSYVideoShotSaveListener fVar) {
        m4414a(file, false, fVar);
    }

    /* renamed from: a */
    public void m4414a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().m5281a(file, z, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        this.f30590bb = i;
        if ((i == 0 && m5106aH()) || i == 6 || i == 7) {
            this.f30609bu = false;
        }
        switch (this.f30590bb) {
            case 0:
                if (m5106aH()) {
                    Debuger.m5578a(hashCode() + "------------------------------ dismiss CURRENT_STATE_NORMAL");
                    m5133aj();
                    getGSYVideoManager().mo5054j();
                    mo5095ag();
                    this.f30594bf = 0;
                    this.f30598bj = 0L;
                }
                if (this.f30611bw != null) {
                    this.f30611bw.abandonAudioFocus(this.f30589bH);
                }
                m5103aL();
                break;
            case 1:
                m5132ak();
                break;
            case 2:
                if (m5106aH()) {
                    Debuger.m5578a(hashCode() + "------------------------------ CURRENT_STATE_PLAYING");
                    m5134ai();
                    break;
                }
                break;
            case 5:
                Debuger.m5578a(hashCode() + "------------------------------ CURRENT_STATE_PAUSE");
                m5134ai();
                break;
            case 6:
                Debuger.m5578a(hashCode() + "------------------------------ dismiss CURRENT_STATE_AUTO_COMPLETE");
                m5133aj();
                XVideoPlayerUtils.m4365a(getContext(), this.f30614bz, 0L);
                if (this.f30524aB != null) {
                    this.f30524aB.setProgress(100);
                }
                if (!(this.f30528aF == null || this.f30529aG == null)) {
                    this.f30528aF.setText(this.f30529aG.getText());
                }
                if (this.f30534aL != null) {
                    this.f30534aL.setProgress(100);
                    break;
                }
                break;
            case 7:
                if (m5106aH()) {
                    getGSYVideoManager().mo5054j();
                    break;
                }
                break;
        }
        mo4402b(i);
    }

    /* renamed from: aT */
    private void m4410aT() {
        Debuger.m5578a("changeUiToTrySee");
        mo4446a((View) this.f30531aI, 8);
        mo4446a((View) this.f30532aJ, 8);
        mo4446a(this.f30566ay, 8);
        mo4446a(this.f30523aA, 8);
        mo4446a((View) this.f30533aK, 8);
        mo4446a(this.f30534aL, 8);
        mo4446a(this.f30527aE, 8);
        mo4446a((View) this.f31193s, 8);
        mo4446a((View) this.f31192r, 0);
    }

    /* renamed from: aU */
    private void m4409aU() {
        Debuger.m5578a("changeUiToTrySeeEnd");
        mo4446a((View) this.f30531aI, 8);
        mo4446a((View) this.f30532aJ, 8);
        mo4446a(this.f30566ay, 8);
        mo4446a(this.f30523aA, 8);
        mo4446a((View) this.f30533aK, 8);
        mo4446a(this.f30534aL, 8);
        mo4446a(this.f30527aE, 8);
        mo4446a((View) this.f31192r, 8);
        mo4446a((View) this.f31193s, 0);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: A */
    public void mo4441A() {
        if (m5128ao()) {
            mo4440B();
        } else if (!m4389n()) {
            if (this.f30586bE != null) {
                Debuger.m5578a("onClickStartThumb");
                this.f30586bE.mo5669t(this.f30614bz, this.f30583bB, this);
            }
            mo5083o();
            m5130am();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: b */
    protected void mo4402b(int i) {
        switch (i) {
            case 0:
                if (m4389n()) {
                    m4410aT();
                    return;
                }
                mo4388p();
                m5129an();
                return;
            case 1:
                mo4398d();
                m5130am();
                return;
            case 2:
                mo4392k();
                m5130am();
                return;
            case 3:
                mo4390m();
                return;
            case 4:
            default:
                return;
            case 5:
                XVideoPlayerUtils.m4365a(getContext(), this.f30614bz, this.f30597bi);
                if (this.f31176bL) {
                    m4409aU();
                    return;
                }
                mo4395f();
                m5129an();
                return;
            case 6:
                mo4436F();
                m5129an();
                return;
            case 7:
                mo4435G();
                return;
        }
    }

    public long getCurrentPosition() {
        return this.f30597bi;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: x */
    public void mo4386x() {
        super.mo4386x();
        XVideoPlayerUtils.m4365a(getContext(), this.f30614bz, this.f30597bi);
        Log.d("stateless", "=======视频暂停了，可以保存当前的时间了");
    }

    /* renamed from: aV */
    private boolean m4408aV() {
        return this.f31192r.getVisibility() != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e6 A[LOOP:1: B:52:0x00e4->B:53:0x00e6, LOOP_END] */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            int r7 = r7.getId()
            float r0 = r8.getX()
            float r1 = r8.getY()
            boolean r2 = r6.f30601bm
            r3 = 1
            if (r2 == 0) goto L_0x0020
            boolean r2 = r6.f30563av
            if (r2 == 0) goto L_0x0020
            boolean r2 = r6.f30564aw
            if (r2 == 0) goto L_0x0020
            r6.mo4387q()
            r6.m5130am()
            return r3
        L_0x0020:
            int r2 = com.xsl.video.exvideolib.C5852R.C5854id.fullscreen
            r4 = 0
            if (r7 != r2) goto L_0x0026
            return r4
        L_0x0026:
            int r2 = com.xsl.video.exvideolib.C5852R.C5854id.surface_container
            if (r7 != r2) goto L_0x009d
            boolean r7 = r6.m4408aV()
            if (r7 == 0) goto L_0x00ee
            int r7 = r8.getAction()
            switch(r7) {
                case 0: goto L_0x0094;
                case 1: goto L_0x006a;
                case 2: goto L_0x0038;
                default: goto L_0x0037;
            }
        L_0x0037:
            goto L_0x0097
        L_0x0038:
            float r7 = r6.f30547af
            float r0 = r0 - r7
            float r7 = r6.f30548ag
            float r7 = r1 - r7
            float r2 = java.lang.Math.abs(r0)
            float r3 = java.lang.Math.abs(r7)
            boolean r5 = r6.f30601bm
            if (r5 == 0) goto L_0x004f
            boolean r5 = r6.f30561at
            if (r5 != 0) goto L_0x0057
        L_0x004f:
            boolean r5 = r6.f30560as
            if (r5 == 0) goto L_0x0066
            boolean r5 = r6.f30601bm
            if (r5 != 0) goto L_0x0066
        L_0x0057:
            boolean r5 = r6.f30554am
            if (r5 != 0) goto L_0x0066
            boolean r5 = r6.f30553al
            if (r5 != 0) goto L_0x0066
            boolean r5 = r6.f30556ao
            if (r5 != 0) goto L_0x0066
            r6.mo5139a(r2, r3)
        L_0x0066:
            r6.mo5138a(r0, r7, r1)
            goto L_0x0097
        L_0x006a:
            r6.m5130am()
            r6.mo5140S_()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r0 = r6.hashCode()
            r7.append(r0)
            java.lang.String r0 = "------------------------------ surface_container ACTION_UP"
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            com.shuyu.gsyvideoplayer.p296f.Debuger.m5578a(r7)
            r6.m5134ai()
            boolean r7 = r6.f30558aq
            if (r7 == 0) goto L_0x0097
            boolean r7 = r6.f30555an
            if (r7 == 0) goto L_0x0097
            return r3
        L_0x0094:
            r6.m5119b(r0, r1)
        L_0x0097:
            android.view.GestureDetector r7 = r6.f30541aS
            r7.onTouchEvent(r8)
            goto L_0x00ee
        L_0x009d:
            int r0 = com.xsl.video.exvideolib.C5852R.C5854id.progress
            if (r7 != r0) goto L_0x00ee
            int r7 = r8.getAction()
            switch(r7) {
                case 0: goto L_0x00da;
                case 1: goto L_0x00a9;
                case 2: goto L_0x00dd;
                default: goto L_0x00a8;
            }
        L_0x00a8:
            goto L_0x00ee
        L_0x00a9:
            r6.m5130am()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r8 = r6.hashCode()
            r7.append(r8)
            java.lang.String r8 = "------------------------------ progress ACTION_UP"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.shuyu.gsyvideoplayer.p296f.Debuger.m5578a(r7)
            r6.m5134ai()
            android.view.ViewParent r7 = r6.getParent()
        L_0x00cb:
            if (r7 == 0) goto L_0x00d5
            r7.requestDisallowInterceptTouchEvent(r4)
            android.view.ViewParent r7 = r7.getParent()
            goto L_0x00cb
        L_0x00d5:
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r6.f30550ai = r7
            goto L_0x00ee
        L_0x00da:
            r6.m5129an()
        L_0x00dd:
            r6.m5133aj()
            android.view.ViewParent r7 = r6.getParent()
        L_0x00e4:
            if (r7 == 0) goto L_0x00ee
            r7.requestDisallowInterceptTouchEvent(r3)
            android.view.ViewParent r7 = r7.getParent()
            goto L_0x00e4
        L_0x00ee:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xsl.exvideolib.view.XVideoPlayer2.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: a */
    public void mo4426a(int i, int i2) {
        if (this.f30604bp) {
            this.f30604bp = false;
            m5109aE();
            return;
        }
        if (!(i == 38 || i == -38)) {
            setStateAndUi(7);
            m5108aF();
            if (this.f30586bE != null) {
                this.f30586bE.mo5682g(this.f30614bz, this.f30583bB, this);
            }
        }
        if (this.f30563av) {
            mo5141N();
            this.f30527aE.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: ah */
    public void mo4405ah() {
        if (TextUtils.isEmpty(this.f30582bA)) {
            Debuger.m5571c("********" + getResources().getString(C5633R.string.no_url));
        } else if (this.f30590bb == 0) {
            if (m5128ao()) {
                mo4440B();
            } else {
                mo4404ax();
            }
        } else if (this.f30590bb == 7) {
            mo4404ax();
        } else if (this.f30590bb == 2) {
            try {
                mo4386x();
            } catch (Exception e) {
                e.printStackTrace();
            }
            setStateAndUi(5);
            if (this.f30586bE != null && m5106aH()) {
                if (this.f30601bm) {
                    Debuger.m5578a("onClickStopFullscreen");
                    this.f30586bE.mo5679j(this.f30614bz, this.f30583bB, this);
                    return;
                }
                Debuger.m5578a("onClickStop");
                this.f30586bE.mo5680i(this.f30614bz, this.f30583bB, this);
            }
        } else if (this.f30590bb == 5) {
            if (this.f30586bE != null && m5106aH()) {
                if (this.f30601bm) {
                    Debuger.m5578a("onClickResumeFullscreen");
                    this.f30586bE.mo5677l(this.f30614bz, this.f30583bB, this);
                } else {
                    Debuger.m5578a("onClickResume");
                    this.f30586bE.mo5678k(this.f30614bz, this.f30583bB, this);
                }
            }
            try {
                getGSYVideoManager().mo5044t();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            setStateAndUi(2);
        } else if (this.f30590bb == 6) {
            mo4404ax();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: aI */
    protected void mo4412aI() {
        if (this.f30588bG == null) {
            this.f30588bG = new NetInfoModule(getActivityContext().getApplicationContext(), new NetInfoModule.AbstractC5672b() { // from class: com.xsl.exvideolib.view.XVideoPlayer2.3
                @Override // com.shuyu.gsyvideoplayer.p296f.NetInfoModule.AbstractC5672b
                /* renamed from: a */
                public void mo4384a(String str) {
                    if (!XVideoPlayer2.this.f30584bC.equals(str)) {
                        Debuger.m5571c("******* change network state ******* " + str);
                        XVideoPlayer2.this.f30604bp = true;
                        if (!str.equals("WIFI")) {
                            XVideoPlayer2.this.m4407aW();
                            XVideoPlayer2.this.f31194t.setVisibility(0);
                        } else if (XVideoPlayer2.this.f30590bb == 5) {
                            XVideoPlayer2.this.mo4405ah();
                            XVideoPlayer2.this.f31194t.setVisibility(8);
                        }
                    }
                    XVideoPlayer2.this.f30584bC = str;
                }
            });
            this.f30584bC = this.f30588bG.m5354f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aW */
    public void m4407aW() {
        try {
            mo4386x();
        } catch (Exception e) {
            e.printStackTrace();
        }
        setStateAndUi(5);
        if (this.f30586bE != null && m5106aH()) {
            if (this.f30601bm) {
                Debuger.m5578a("onClickStopFullscreen");
                this.f30586bE.mo5679j(this.f30614bz, this.f30583bB, this);
                return;
            }
            Debuger.m5578a("onClickStop");
            this.f30586bE.mo5680i(this.f30614bz, this.f30583bB, this);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (this.f30558aq && this.f30601bm) {
            CommonUtil.m5585d(this.f30613by);
        }
        if (id == C5852R.C5854id.start) {
            mo4405ah();
        } else if (id == C5852R.C5854id.surface_container && this.f30590bb == 7) {
            if (this.f30586bE != null) {
                Debuger.m5578a("onClickStartError");
                this.f30586bE.mo5685d(this.f30614bz, this.f30583bB, this);
                return;
            }
            mo5083o();
        } else if (id == C5852R.C5854id.thumb) {
            if (!this.f30562au) {
                XVideoPlayerListener bVar = this.f31171a;
                if (bVar != null) {
                    bVar.m4368b(this.f30614bz);
                    return;
                }
                return;
            } else if (!TextUtils.isEmpty(this.f30582bA)) {
                if (this.f30590bb == 0) {
                    if (m5128ao()) {
                        mo4440B();
                        return;
                    }
                    mo4441A();
                } else if (this.f30590bb == 6) {
                    mo4387q();
                }
            } else {
                return;
            }
        } else if (id == C5852R.C5854id.surface_container) {
            if (this.f30586bE != null && m5106aH()) {
                if (this.f30601bm) {
                    Debuger.m5578a("onClickBlankFullscreen");
                    this.f30586bE.mo5667v(this.f30614bz, this.f30583bB, this);
                } else {
                    Debuger.m5578a("onClickBlank");
                    this.f30586bE.mo5668u(this.f30614bz, this.f30583bB, this);
                }
            }
            m5130am();
        }
        if (id == C5852R.C5854id.btn_vip) {
            Toast.makeText(getContext(), "可以弹出登录页面，具体根据业务逻辑", 1).show();
        } else if (id == C5852R.C5854id.btn_try_see_end) {
            Toast.makeText(getContext(), "可以弹出登录页面或者购买界面什么的，具体根据业务逻辑", 1).show();
        } else if (id == C5852R.C5854id.btn_try_see) {
            this.f31174bJ = true;
            mo4405ah();
            m4391l();
        } else if (id == C5852R.C5854id.btn_net_change_play) {
            mo5083o();
            m5130am();
            this.f31194t.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: ax */
    public void mo4404ax() {
        if (this.f30586bE != null && this.f30590bb == 0) {
            Debuger.m5578a("onClickStartIcon");
            this.f30586bE.mo5681h(this.f30614bz, this.f30583bB, this);
        } else if (this.f30586bE != null && this.f30590bb == 6) {
            Debuger.m5578a("onClickStartIcon");
            this.f30586bE.mo5681h(this.f30614bz, this.f30583bB, this);
        } else if (this.f30586bE != null) {
            Debuger.m5578a("onClickStartError");
            this.f30586bE.mo5685d(this.f30614bz, this.f30583bB, this);
        }
        mo5083o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo4425a(int i, int i2, int i3, int i4) {
        super.mo4425a(i, i2, i3, i4);
        if (m4389n()) {
            if (this.f31175bK == 0) {
                this.f31175bK = 30000L;
            }
            if (i3 >= this.f31175bK) {
                m4406aX();
                this.f31176bL = true;
            }
        }
    }

    /* renamed from: aX */
    private void m4406aX() {
        try {
            mo4386x();
        } catch (Exception e) {
            e.printStackTrace();
        }
        setStateAndUi(5);
        if (this.f30586bE != null && m5106aH()) {
            if (this.f30601bm) {
                Debuger.m5578a("onClickStopFullscreen");
                this.f30586bE.mo5679j(this.f30614bz, this.f30583bB, this);
                return;
            }
            Debuger.m5578a("onClickStop");
            this.f30586bE.mo5680i(this.f30614bz, this.f30583bB, this);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        this.f30528aF.setText(CommonUtil.m5598a((seekBar.getProgress() * getDuration()) / 100));
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.f30586bE != null && m5106aH()) {
            if (m5101aN()) {
                Debuger.m5578a("onClickSeekbarFullscreen");
                this.f30586bE.mo5675n(this.f30614bz, this.f30583bB, this);
            } else {
                Debuger.m5578a("onClickSeekbar");
                this.f30586bE.mo5676m(this.f30614bz, this.f30583bB, this);
            }
        }
        if (getGSYVideoManager() != null && this.f30603bo) {
            try {
                getGSYVideoManager().mo5069a((seekBar.getProgress() * getDuration()) / 100);
            } catch (Exception e) {
                Debuger.m5574b(e.toString());
            }
        }
    }
}
