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
import com.shuyu.gsyvideoplayer.C6705R;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.p325f.NetInfoModule;
import com.shuyu.gsyvideoplayer.p325f.NetworkUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.xsl.video.exvideolib.C6922R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* loaded from: classes2.dex */
public class XVideoPlayer2 extends GSYVideoPlayer {

    /* renamed from: a */
    XVideoPlayerListener f34797a;

    /* renamed from: b */
    protected Dialog f34798b;

    /* renamed from: c */
    protected Dialog f34803c;

    /* renamed from: d */
    protected Dialog f34804d;

    /* renamed from: e */
    protected ProgressBar f34805e;

    /* renamed from: f */
    protected ProgressBar f34806f;

    /* renamed from: g */
    protected TextView f34807g;

    /* renamed from: h */
    protected TextView f34808h;

    /* renamed from: i */
    protected TextView f34809i;

    /* renamed from: j */
    protected ImageView f34810j;

    /* renamed from: k */
    protected Drawable f34811k;

    /* renamed from: l */
    protected Drawable f34812l;

    /* renamed from: m */
    protected Drawable f34813m;

    /* renamed from: n */
    protected Drawable f34814n;

    /* renamed from: o */
    protected Drawable f34815o;

    /* renamed from: r */
    private LinearLayout f34818r;

    /* renamed from: s */
    private LinearLayout f34819s;

    /* renamed from: t */
    private LinearLayout f34820t;

    /* renamed from: u */
    private TextView f34821u;

    /* renamed from: v */
    private int f34822v;

    /* renamed from: p */
    protected int f34816p = -11;

    /* renamed from: q */
    protected int f34817q = -11;

    /* renamed from: w */
    private boolean f34823w = true;

    /* renamed from: bI */
    private boolean f34799bI = true;

    /* renamed from: bJ */
    private boolean f34800bJ = false;

    /* renamed from: bK */
    private long f34801bK = 30000;

    /* renamed from: bL */
    private boolean f34802bL = false;

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    public void setVideoPlayerListener(XVideoPlayerListener bVar) {
        this.f34797a = bVar;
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

    /* renamed from: l */
    protected boolean m4316l() {
        return !this.f34799bI;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getShrinkImageRes() {
        if (this.f34177ac == -1) {
            return C6922R.C6923drawable.icon_video_enlarge;
        }
        return this.f34177ac;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getEnlargeImageRes() {
        if (this.f34178ad == -1) {
            return C6922R.C6923drawable.icon_video_enlarge;
        }
        return this.f34178ad;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4351a(Context context) {
        super.mo4351a(context);
        if (this.f34811k != null) {
            this.f34167aL.setProgressDrawable(this.f34811k);
        }
        if (this.f34812l != null) {
            this.f34157aB.setProgressDrawable(this.f34811k);
        }
        if (this.f34813m != null) {
            this.f34157aB.setThumb(this.f34813m);
        }
        this.f34821u = (TextView) findViewById(C6922R.C6924id.play_tip);
        this.f34821u.setVisibility(8);
        this.f34818r = (LinearLayout) findViewById(C6922R.C6924id.ll_try_see);
        ((Button) findViewById(C6922R.C6924id.btn_vip)).setOnClickListener(this);
        ((Button) findViewById(C6922R.C6924id.btn_try_see)).setOnClickListener(this);
        ((TextView) findViewById(C6922R.C6924id.tv_see_content)).setText(getContext().getString(C6922R.string.watching_video));
        this.f34819s = (LinearLayout) findViewById(C6922R.C6924id.ll_try_see_end);
        ((TextView) findViewById(C6922R.C6924id.tv_see_content_end)).setText(getContext().getString(C6922R.string.watching_over));
        ((Button) findViewById(C6922R.C6924id.btn_try_see_end)).setOnClickListener(this);
        this.f34820t = (LinearLayout) findViewById(C6922R.C6924id.ll_net_change);
        findViewById(C6922R.C6924id.tv_net_change_tip);
        findViewById(C6922R.C6924id.btn_net_change_play).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public boolean mo4340a(String str, boolean z, File file, String str2, boolean z2) {
        return super.mo4340a(str, z, file, str2, z2);
    }

    /* renamed from: b */
    private void m4331b() {
        this.f34818r.setVisibility(0);
    }

    /* renamed from: i */
    private void m4318i() {
        this.f34818r.setVisibility(8);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C6922R.C6925layout.video_layout_x_player2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: E */
    protected void mo4366E() {
        if (!NetworkUtils.m5267b(this.f34246by)) {
            Toast.makeText(this.f34246by.getApplicationContext(), getResources().getString(C6922R.string.no_net), 1).show();
            return;
        }
        m4334aW();
        this.f34820t.setVisibility(0);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4354a(float f, String str, int i, String str2, int i2) {
        ProgressBar progressBar;
        TextView textView;
        TextView textView2;
        if (this.f34804d == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getProgressDialogLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getProgressDialogProgressId()) instanceof ProgressBar) {
                this.f34805e = (ProgressBar) inflate.findViewById(getProgressDialogProgressId());
                Drawable drawable = this.f34815o;
                if (drawable != null) {
                    this.f34805e.setProgressDrawable(drawable);
                }
            }
            if (inflate.findViewById(getProgressDialogCurrentDurationTextId()) instanceof TextView) {
                this.f34808h = (TextView) inflate.findViewById(getProgressDialogCurrentDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogAllDurationTextId()) instanceof TextView) {
                this.f34809i = (TextView) inflate.findViewById(getProgressDialogAllDurationTextId());
            }
            if (inflate.findViewById(getProgressDialogImageId()) instanceof ImageView) {
                this.f34810j = (ImageView) inflate.findViewById(getProgressDialogImageId());
            }
            this.f34804d = new Dialog(getActivityContext(), C6922R.style.video_style_dialog_progress);
            this.f34804d.setContentView(inflate);
            this.f34804d.getWindow().addFlags(8);
            this.f34804d.getWindow().addFlags(32);
            this.f34804d.getWindow().addFlags(16);
            this.f34804d.getWindow().setLayout(getWidth(), getHeight());
            int i3 = this.f34817q;
            if (!(i3 == -11 || (textView2 = this.f34809i) == null)) {
                textView2.setTextColor(i3);
            }
            int i4 = this.f34816p;
            if (!(i4 == -11 || (textView = this.f34808h) == null)) {
                textView.setTextColor(i4);
            }
            WindowManager.LayoutParams attributes = this.f34804d.getWindow().getAttributes();
            attributes.gravity = 48;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f34804d.getWindow().setAttributes(attributes);
        }
        if (!this.f34804d.isShowing()) {
            this.f34804d.show();
        }
        TextView textView3 = this.f34808h;
        if (textView3 != null) {
            textView3.setText(str);
        }
        TextView textView4 = this.f34809i;
        if (textView4 != null) {
            textView4.setText(" / " + str2);
        }
        if (i2 > 0 && (progressBar = this.f34805e) != null) {
            progressBar.setProgress((i * 100) / i2);
        }
        if (f > 0.0f) {
            ImageView imageView = this.f34810j;
            if (imageView != null) {
                imageView.setBackgroundResource(C6922R.C6923drawable.video_forward_icon);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f34810j;
        if (imageView2 != null) {
            imageView2.setBackgroundResource(C6922R.C6923drawable.video_backward_icon);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: F */
    protected void mo4365F() {
        Dialog dialog = this.f34804d;
        if (dialog != null) {
            dialog.dismiss();
            this.f34804d = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4355a(float f, int i) {
        ProgressBar progressBar;
        if (this.f34803c == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getVolumeLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getVolumeProgressId()) instanceof ProgressBar) {
                this.f34806f = (ProgressBar) inflate.findViewById(getVolumeProgressId());
                Drawable drawable = this.f34814n;
                if (!(drawable == null || (progressBar = this.f34806f) == null)) {
                    progressBar.setProgressDrawable(drawable);
                }
            }
            this.f34803c = new Dialog(getActivityContext(), C6922R.style.video_style_dialog_progress);
            this.f34803c.setContentView(inflate);
            this.f34803c.getWindow().addFlags(8);
            this.f34803c.getWindow().addFlags(32);
            this.f34803c.getWindow().addFlags(16);
            this.f34803c.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.f34803c.getWindow().getAttributes();
            attributes.gravity = 51;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f34803c.getWindow().setAttributes(attributes);
        }
        if (!this.f34803c.isShowing()) {
            this.f34803c.show();
        }
        ProgressBar progressBar2 = this.f34806f;
        if (progressBar2 != null) {
            progressBar2.setProgress(i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: G */
    protected void mo4364G() {
        Dialog dialog = this.f34803c;
        if (dialog != null) {
            dialog.dismiss();
            this.f34803c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    protected void mo4356a(float f) {
        if (this.f34798b == null) {
            View inflate = LayoutInflater.from(getActivityContext()).inflate(getBrightnessLayoutId(), (ViewGroup) null);
            if (inflate.findViewById(getBrightnessTextId()) instanceof TextView) {
                this.f34807g = (TextView) inflate.findViewById(getBrightnessTextId());
            }
            this.f34798b = new Dialog(getActivityContext(), C6922R.style.video_style_dialog_progress);
            this.f34798b.setContentView(inflate);
            this.f34798b.getWindow().addFlags(8);
            this.f34798b.getWindow().addFlags(32);
            this.f34798b.getWindow().addFlags(16);
            this.f34798b.getWindow().setLayout(-2, -2);
            WindowManager.LayoutParams attributes = this.f34798b.getWindow().getAttributes();
            attributes.gravity = 53;
            attributes.width = getWidth();
            attributes.height = getHeight();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = iArr[1];
            this.f34798b.getWindow().setAttributes(attributes);
        }
        if (!this.f34798b.isShowing()) {
            this.f34798b.show();
        }
        TextView textView = this.f34807g;
        if (textView != null) {
            textView.setText(((int) (f * 100.0f)) + "%");
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: H */
    protected void mo4363H() {
        Dialog dialog = this.f34798b;
        if (dialog != null) {
            dialog.dismiss();
            this.f34798b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4346a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4346a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        XVideoPlayer2 xVideoPlayer2 = (XVideoPlayer2) gSYBaseVideoPlayer;
        XVideoPlayer2 xVideoPlayer22 = (XVideoPlayer2) gSYBaseVideoPlayer2;
        if (!(xVideoPlayer22.f34157aB == null || xVideoPlayer2.f34157aB == null)) {
            xVideoPlayer22.f34157aB.setProgress(xVideoPlayer2.f34157aB.getProgress());
            xVideoPlayer22.f34157aB.setSecondaryProgress(xVideoPlayer2.f34157aB.getSecondaryProgress());
        }
        if (!(xVideoPlayer22.f34162aG == null || xVideoPlayer2.f34162aG == null)) {
            xVideoPlayer22.f34162aG.setText(xVideoPlayer2.f34162aG.getText());
        }
        if (xVideoPlayer22.f34161aF != null && xVideoPlayer2.f34161aF != null) {
            xVideoPlayer22.f34161aF.setText(xVideoPlayer2.f34161aF.getText());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo4350a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a = super.mo4350a(context, z, z2);
        if (a != null) {
            XVideoPlayer2 xVideoPlayer2 = (XVideoPlayer2) a;
            xVideoPlayer2.setLockClickListener(this.f34171aP);
            xVideoPlayer2.setNeedLockFull(m5039av());
            m4321f(xVideoPlayer2);
            xVideoPlayer2.setVideoPlayerListener(this.f34797a);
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
                m4368B();
            } else {
                mo4325d();
            }
        } else if (this.f34223bb == 2) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                m4367D();
            } else {
                mo4317k();
            }
        } else if (this.f34223bb == 5) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                m4361J();
            } else {
                mo4322f();
            }
        } else if (this.f34223bb == 6) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                m4358M();
            } else {
                mo4362I();
            }
        } else if (this.f34223bb == 3 && this.f34165aJ != null) {
            if (this.f34165aJ.getVisibility() == 0) {
                m4360K();
            } else {
                mo4315m();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: g */
    protected void mo4320g() {
        mo5054a((View) this.f34165aJ, 4);
        mo5054a((View) this.f34164aI, 4);
        mo5054a(this.f34167aL, 0);
        mo5054a(this.f34199ay, 4);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: h */
    protected void mo4319h() {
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
        m4338aS();
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: d */
    protected void mo4325d() {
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

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: k */
    protected void mo4317k() {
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
        m4338aS();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: f */
    protected void mo4322f() {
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
        m4338aS();
        m5009aw();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: m */
    protected void mo4315m() {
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

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: I */
    protected void mo4362I() {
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
        m4338aS();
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
        m4338aS();
    }

    protected int getProgressDialogLayoutId() {
        return C6922R.C6925layout.video_progress_dialog;
    }

    protected int getProgressDialogProgressId() {
        return C6922R.C6924id.duration_progressbar;
    }

    protected int getProgressDialogCurrentDurationTextId() {
        return C6922R.C6924id.tv_current;
    }

    protected int getProgressDialogAllDurationTextId() {
        return C6922R.C6924id.tv_duration;
    }

    protected int getProgressDialogImageId() {
        return C6922R.C6924id.duration_image_tip;
    }

    protected int getVolumeLayoutId() {
        return C6922R.C6925layout.video_volume_dialog;
    }

    protected int getVolumeProgressId() {
        return C6922R.C6924id.volume_progressbar;
    }

    protected int getBrightnessLayoutId() {
        return C6922R.C6925layout.video_brightness;
    }

    protected int getBrightnessTextId() {
        return C6922R.C6924id.app_video_brightness;
    }

    /* renamed from: B */
    protected void m4368B() {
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

    /* renamed from: D */
    protected void m4367D() {
        Debuger.m5499a("changeUiToPlayingClear");
        m4359L();
        mo5054a(this.f34167aL, 0);
    }

    /* renamed from: J */
    protected void m4361J() {
        Debuger.m5499a("changeUiToPauseClear");
        m4359L();
        mo5054a(this.f34167aL, 0);
        m5009aw();
    }

    /* renamed from: K */
    protected void m4360K() {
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
        m4338aS();
    }

    /* renamed from: L */
    protected void m4359L() {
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

    /* renamed from: M */
    protected void m4358M() {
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
        m4338aS();
    }

    /* renamed from: aS */
    protected void m4338aS() {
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
                imageView.setImageResource(C6922R.C6923drawable.video_click_pause_selector);
                this.f34821u.setVisibility(8);
            } else if (this.f34223bb == 7) {
                imageView.setImageResource(C6922R.C6923drawable.video_click_error_selector);
                this.f34821u.setVisibility(0);
                if (this.f34217bC.equals("NONE")) {
                    this.f34821u.setText("没有网络,无法播放");
                    this.f34821u.setOnClickListener(new View.OnClickListener() { // from class: com.xsl.exvideolib.view.XVideoPlayer2.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            XVideoPlayer2.this.mo4314q();
                        }
                    });
                    return;
                }
                this.f34821u.setText("播放失败,反馈给我们");
                this.f34821u.setOnClickListener(new View.OnClickListener() { // from class: com.xsl.exvideolib.view.XVideoPlayer2.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (XVideoPlayer2.this.f34797a != null) {
                            XVideoPlayer2.this.f34797a.m4296a(XVideoPlayer2.this.f34247bz);
                        }
                    }
                });
            } else {
                imageView.setImageResource(C6922R.C6923drawable.video_click_play_selector);
                this.f34821u.setVisibility(8);
            }
        }
    }

    /* renamed from: f */
    private void m4321f(XVideoPlayer2 xVideoPlayer2) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.f34811k;
        if (drawable2 != null) {
            xVideoPlayer2.setBottomProgressBarDrawable(drawable2);
        }
        Drawable drawable3 = this.f34812l;
        if (!(drawable3 == null || (drawable = this.f34813m) == null)) {
            xVideoPlayer2.m4349a(drawable3, drawable);
        }
        Drawable drawable4 = this.f34814n;
        if (drawable4 != null) {
            xVideoPlayer2.setDialogVolumeProgressBar(drawable4);
        }
        Drawable drawable5 = this.f34815o;
        if (drawable5 != null) {
            xVideoPlayer2.setDialogProgressBar(drawable5);
        }
        int i2 = this.f34816p;
        if (i2 >= 0 && (i = this.f34817q) >= 0) {
            xVideoPlayer2.m4327c(i2, i);
        }
    }

    /* renamed from: a */
    public void m4349a(Drawable drawable, Drawable drawable2) {
        this.f34812l = drawable;
        this.f34813m = drawable2;
        if (this.f34157aB != null) {
            this.f34157aB.setProgressDrawable(drawable);
            this.f34157aB.setThumb(drawable2);
        }
    }

    public void setBottomProgressBarDrawable(Drawable drawable) {
        this.f34811k = drawable;
        if (this.f34167aL != null) {
            this.f34167aL.setProgressDrawable(drawable);
        }
    }

    public void setDialogVolumeProgressBar(Drawable drawable) {
        this.f34814n = drawable;
    }

    public void setDialogProgressBar(Drawable drawable) {
        this.f34815o = drawable;
    }

    /* renamed from: c */
    public void m4327c(int i, int i2) {
        this.f34816p = i;
        this.f34817q = i2;
    }

    /* renamed from: a */
    public void m4348a(GSYVideoShotListener eVar) {
        m4347a(eVar, false);
    }

    /* renamed from: a */
    public void m4347a(GSYVideoShotListener eVar, boolean z) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().m5206a(eVar, z);
        }
    }

    /* renamed from: a */
    public void m4342a(File file, GSYVideoShotSaveListener fVar) {
        m4341a(file, false, fVar);
    }

    /* renamed from: a */
    public void m4341a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().m5202a(file, z, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        this.f34223bb = i;
        if ((i == 0 && m5021aH()) || i == 6 || i == 7) {
            this.f34242bu = false;
        }
        switch (this.f34223bb) {
            case 0:
                if (m5021aH()) {
                    Debuger.m5499a(hashCode() + "------------------------------ dismiss CURRENT_STATE_NORMAL");
                    m5051aj();
                    getGSYVideoManager().mo4970j();
                    mo5010ah();
                    this.f34227bf = 0;
                    this.f34231bj = 0L;
                }
                if (this.f34244bw != null) {
                    this.f34244bw.abandonAudioFocus(this.f34222bH);
                }
                m5018aL();
                break;
            case 1:
                m5050ak();
                break;
            case 2:
                if (m5021aH()) {
                    Debuger.m5499a(hashCode() + "------------------------------ CURRENT_STATE_PLAYING");
                    m5052ai();
                    break;
                }
                break;
            case 5:
                Debuger.m5499a(hashCode() + "------------------------------ CURRENT_STATE_PAUSE");
                m5052ai();
                break;
            case 6:
                Debuger.m5499a(hashCode() + "------------------------------ dismiss CURRENT_STATE_AUTO_COMPLETE");
                m5051aj();
                XVideoPlayerUtils.m4292a(getContext(), this.f34247bz, 0L);
                if (this.f34157aB != null) {
                    this.f34157aB.setProgress(100);
                }
                if (!(this.f34161aF == null || this.f34162aG == null)) {
                    this.f34161aF.setText(this.f34162aG.getText());
                }
                if (this.f34167aL != null) {
                    this.f34167aL.setProgress(100);
                    break;
                }
                break;
            case 7:
                if (m5021aH()) {
                    getGSYVideoManager().mo4970j();
                    break;
                }
                break;
        }
        mo4328c(i);
    }

    /* renamed from: aT */
    private void m4337aT() {
        Debuger.m5499a("changeUiToTrySee");
        mo5054a((View) this.f34164aI, 8);
        mo5054a((View) this.f34165aJ, 8);
        mo5054a(this.f34199ay, 8);
        mo5054a(this.f34156aA, 8);
        mo5054a((View) this.f34166aK, 8);
        mo5054a(this.f34167aL, 8);
        mo5054a(this.f34160aE, 8);
        mo5054a((View) this.f34819s, 8);
        mo5054a((View) this.f34818r, 0);
    }

    /* renamed from: aU */
    private void m4336aU() {
        Debuger.m5499a("changeUiToTrySeeEnd");
        mo5054a((View) this.f34164aI, 8);
        mo5054a((View) this.f34165aJ, 8);
        mo5054a(this.f34199ay, 8);
        mo5054a(this.f34156aA, 8);
        mo5054a((View) this.f34166aK, 8);
        mo5054a(this.f34167aL, 8);
        mo5054a(this.f34160aE, 8);
        mo5054a((View) this.f34818r, 8);
        mo5054a((View) this.f34819s, 0);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: U_ */
    public void mo4357U_() {
        if (m5046ao()) {
            mo4366E();
        } else if (!m4316l()) {
            if (this.f34219bE != null) {
                Debuger.m5499a("onClickStartThumb");
                this.f34219bE.mo5590t(this.f34247bz, this.f34216bB, this);
            }
            mo5034C();
            m5048am();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: c */
    protected void mo4328c(int i) {
        switch (i) {
            case 0:
                if (m4316l()) {
                    m4337aT();
                    return;
                }
                mo4319h();
                m5047an();
                return;
            case 1:
                mo4325d();
                m5048am();
                return;
            case 2:
                mo4317k();
                m5048am();
                return;
            case 3:
                mo4315m();
                return;
            case 4:
            default:
                return;
            case 5:
                XVideoPlayerUtils.m4292a(getContext(), this.f34247bz, this.f34230bi);
                if (this.f34802bL) {
                    m4336aU();
                    return;
                }
                mo4322f();
                m5047an();
                return;
            case 6:
                mo4362I();
                m5047an();
                return;
            case 7:
                mo4329c();
                return;
        }
    }

    public long getCurrentPosition() {
        return this.f34230bi;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: y */
    public void mo4312y() {
        super.mo4312y();
        XVideoPlayerUtils.m4292a(getContext(), this.f34247bz, this.f34230bi);
        Log.d("stateless", "=======视频暂停了，可以保存当前的时间了");
    }

    /* renamed from: aV */
    private boolean m4335aV() {
        return this.f34818r.getVisibility() != 0;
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
            boolean r2 = r6.f34234bm
            r3 = 1
            if (r2 == 0) goto L_0x0020
            boolean r2 = r6.f34196av
            if (r2 == 0) goto L_0x0020
            boolean r2 = r6.f34197aw
            if (r2 == 0) goto L_0x0020
            r6.mo4313r()
            r6.m5048am()
            return r3
        L_0x0020:
            int r2 = com.xsl.video.exvideolib.C6922R.C6924id.fullscreen
            r4 = 0
            if (r7 != r2) goto L_0x0026
            return r4
        L_0x0026:
            int r2 = com.xsl.video.exvideolib.C6922R.C6924id.surface_container
            if (r7 != r2) goto L_0x009d
            boolean r7 = r6.m4335aV()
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
            float r7 = r6.f34180af
            float r0 = r0 - r7
            float r7 = r6.f34181ag
            float r7 = r1 - r7
            float r2 = java.lang.Math.abs(r0)
            float r3 = java.lang.Math.abs(r7)
            boolean r5 = r6.f34234bm
            if (r5 == 0) goto L_0x004f
            boolean r5 = r6.f34194at
            if (r5 != 0) goto L_0x0057
        L_0x004f:
            boolean r5 = r6.f34193as
            if (r5 == 0) goto L_0x0066
            boolean r5 = r6.f34234bm
            if (r5 != 0) goto L_0x0066
        L_0x0057:
            boolean r5 = r6.f34187am
            if (r5 != 0) goto L_0x0066
            boolean r5 = r6.f34186al
            if (r5 != 0) goto L_0x0066
            boolean r5 = r6.f34189ao
            if (r5 != 0) goto L_0x0066
            r6.mo5057a(r2, r3)
        L_0x0066:
            r6.mo5056a(r0, r7, r1)
            goto L_0x0097
        L_0x006a:
            r6.m5048am()
            r6.mo5059V_()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r0 = r6.hashCode()
            r7.append(r0)
            java.lang.String r0 = "------------------------------ surface_container ACTION_UP"
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            com.shuyu.gsyvideoplayer.p325f.Debuger.m5499a(r7)
            r6.m5052ai()
            boolean r7 = r6.f34191aq
            if (r7 == 0) goto L_0x0097
            boolean r7 = r6.f34188an
            if (r7 == 0) goto L_0x0097
            return r3
        L_0x0094:
            r6.m5037b(r0, r1)
        L_0x0097:
            android.view.GestureDetector r7 = r6.f34174aS
            r7.onTouchEvent(r8)
            goto L_0x00ee
        L_0x009d:
            int r0 = com.xsl.video.exvideolib.C6922R.C6924id.progress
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
            r6.m5048am()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r8 = r6.hashCode()
            r7.append(r8)
            java.lang.String r8 = "------------------------------ progress ACTION_UP"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.shuyu.gsyvideoplayer.p325f.Debuger.m5499a(r7)
            r6.m5052ai()
            android.view.ViewParent r7 = r6.getParent()
        L_0x00cb:
            if (r7 == 0) goto L_0x00d5
            r7.requestDisallowInterceptTouchEvent(r4)
            android.view.ViewParent r7 = r7.getParent()
            goto L_0x00cb
        L_0x00d5:
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r6.f34183ai = r7
            goto L_0x00ee
        L_0x00da:
            r6.m5047an()
        L_0x00dd:
            r6.m5051aj()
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

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: a */
    public void mo4353a(int i, int i2) {
        if (this.f34237bp) {
            this.f34237bp = false;
            m5024aE();
            return;
        }
        if (!(i == 38 || i == -38)) {
            setStateAndUi(7);
            m5023aF();
            if (this.f34219bE != null) {
                this.f34219bE.mo5603g(this.f34247bz, this.f34216bB, this);
            }
        }
        if (this.f34196av) {
            mo5060O();
            this.f34160aE.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: q */
    public void mo4314q() {
        if (TextUtils.isEmpty(this.f34215bA)) {
            Debuger.m5492c("********" + getResources().getString(C6705R.string.no_url));
        } else if (this.f34223bb == 0) {
            if (m5046ao()) {
                mo4366E();
            } else {
                mo4332ax();
            }
        } else if (this.f34223bb == 7) {
            mo4332ax();
        } else if (this.f34223bb == 2) {
            try {
                mo4312y();
            } catch (Exception e) {
                e.printStackTrace();
            }
            setStateAndUi(5);
            if (this.f34219bE != null && m5021aH()) {
                if (this.f34234bm) {
                    Debuger.m5499a("onClickStopFullscreen");
                    this.f34219bE.mo5600j(this.f34247bz, this.f34216bB, this);
                    return;
                }
                Debuger.m5499a("onClickStop");
                this.f34219bE.mo5601i(this.f34247bz, this.f34216bB, this);
            }
        } else if (this.f34223bb == 5) {
            if (this.f34219bE != null && m5021aH()) {
                if (this.f34234bm) {
                    Debuger.m5499a("onClickResumeFullscreen");
                    this.f34219bE.mo5598l(this.f34247bz, this.f34216bB, this);
                } else {
                    Debuger.m5499a("onClickResume");
                    this.f34219bE.mo5599k(this.f34247bz, this.f34216bB, this);
                }
            }
            try {
                getGSYVideoManager().mo4960t();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            setStateAndUi(2);
        } else if (this.f34223bb == 6) {
            mo4332ax();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: aI */
    protected void mo4339aI() {
        if (this.f34221bG == null) {
            this.f34221bG = new NetInfoModule(getActivityContext().getApplicationContext(), new NetInfoModule.AbstractC6744b() { // from class: com.xsl.exvideolib.view.XVideoPlayer2.3
                @Override // com.shuyu.gsyvideoplayer.p325f.NetInfoModule.AbstractC6744b
                /* renamed from: a */
                public void mo4311a(String str) {
                    if (!XVideoPlayer2.this.f34217bC.equals(str)) {
                        Debuger.m5492c("******* change network state ******* " + str);
                        XVideoPlayer2.this.f34237bp = true;
                        if (!str.equals("WIFI")) {
                            XVideoPlayer2.this.m4334aW();
                            XVideoPlayer2.this.f34820t.setVisibility(0);
                        } else if (XVideoPlayer2.this.f34223bb == 5) {
                            XVideoPlayer2.this.mo4314q();
                            XVideoPlayer2.this.f34820t.setVisibility(8);
                        }
                    }
                    XVideoPlayer2.this.f34217bC = str;
                }
            });
            this.f34217bC = this.f34221bG.m5275f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aW */
    public void m4334aW() {
        try {
            mo4312y();
        } catch (Exception e) {
            e.printStackTrace();
        }
        setStateAndUi(5);
        if (this.f34219bE != null && m5021aH()) {
            if (this.f34234bm) {
                Debuger.m5499a("onClickStopFullscreen");
                this.f34219bE.mo5600j(this.f34247bz, this.f34216bB, this);
                return;
            }
            Debuger.m5499a("onClickStop");
            this.f34219bE.mo5601i(this.f34247bz, this.f34216bB, this);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (this.f34191aq && this.f34234bm) {
            CommonUtil.m5506d(this.f34246by);
        }
        if (id == C6922R.C6924id.start) {
            mo4314q();
        } else if (id == C6922R.C6924id.surface_container && this.f34223bb == 7) {
            if (this.f34219bE != null) {
                Debuger.m5499a("onClickStartError");
                this.f34219bE.mo5606d(this.f34247bz, this.f34216bB, this);
                return;
            }
            mo5034C();
        } else if (id == C6922R.C6924id.thumb) {
            if (!this.f34195au) {
                XVideoPlayerListener bVar = this.f34797a;
                if (bVar != null) {
                    bVar.m4295b(this.f34247bz);
                    return;
                }
                return;
            } else if (!TextUtils.isEmpty(this.f34215bA)) {
                if (this.f34223bb == 0) {
                    if (m5046ao()) {
                        mo4366E();
                        return;
                    }
                    mo4357U_();
                } else if (this.f34223bb == 6) {
                    mo4313r();
                }
            } else {
                return;
            }
        } else if (id == C6922R.C6924id.surface_container) {
            if (this.f34219bE != null && m5021aH()) {
                if (this.f34234bm) {
                    Debuger.m5499a("onClickBlankFullscreen");
                    this.f34219bE.mo5588v(this.f34247bz, this.f34216bB, this);
                } else {
                    Debuger.m5499a("onClickBlank");
                    this.f34219bE.mo5589u(this.f34247bz, this.f34216bB, this);
                }
            }
            m5048am();
        }
        if (id == C6922R.C6924id.btn_vip) {
            Toast.makeText(getContext(), "可以弹出登录页面，具体根据业务逻辑", 1).show();
        } else if (id == C6922R.C6924id.btn_try_see_end) {
            Toast.makeText(getContext(), "可以弹出登录页面或者购买界面什么的，具体根据业务逻辑", 1).show();
        } else if (id == C6922R.C6924id.btn_try_see) {
            this.f34800bJ = true;
            mo4314q();
            m4318i();
        } else if (id == C6922R.C6924id.btn_net_change_play) {
            mo5034C();
            m5048am();
            this.f34820t.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: ax */
    public void mo4332ax() {
        if (this.f34219bE != null && this.f34223bb == 0) {
            Debuger.m5499a("onClickStartIcon");
            this.f34219bE.mo5602h(this.f34247bz, this.f34216bB, this);
        } else if (this.f34219bE != null && this.f34223bb == 6) {
            Debuger.m5499a("onClickStartIcon");
            this.f34219bE.mo5602h(this.f34247bz, this.f34216bB, this);
        } else if (this.f34219bE != null) {
            Debuger.m5499a("onClickStartError");
            this.f34219bE.mo5606d(this.f34247bz, this.f34216bB, this);
        }
        mo5034C();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo4352a(int i, int i2, int i3, int i4) {
        super.mo4352a(i, i2, i3, i4);
        if (m4316l()) {
            if (this.f34801bK == 0) {
                this.f34801bK = 30000L;
            }
            if (i3 >= this.f34801bK) {
                m4333aX();
                this.f34802bL = true;
            }
        }
    }

    /* renamed from: aX */
    private void m4333aX() {
        try {
            mo4312y();
        } catch (Exception e) {
            e.printStackTrace();
        }
        setStateAndUi(5);
        if (this.f34219bE != null && m5021aH()) {
            if (this.f34234bm) {
                Debuger.m5499a("onClickStopFullscreen");
                this.f34219bE.mo5600j(this.f34247bz, this.f34216bB, this);
                return;
            }
            Debuger.m5499a("onClickStop");
            this.f34219bE.mo5601i(this.f34247bz, this.f34216bB, this);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        this.f34161aF.setText(CommonUtil.m5519a((seekBar.getProgress() * getDuration()) / 100));
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.f34219bE != null && m5021aH()) {
            if (m5016aN()) {
                Debuger.m5499a("onClickSeekbarFullscreen");
                this.f34219bE.mo5596n(this.f34247bz, this.f34216bB, this);
            } else {
                Debuger.m5499a("onClickSeekbar");
                this.f34219bE.mo5597m(this.f34247bz, this.f34216bB, this);
            }
        }
        if (getGSYVideoManager() != null && this.f34236bo) {
            try {
                getGSYVideoManager().mo4985a((seekBar.getProgress() * getDuration()) / 100);
            } catch (Exception e) {
                Debuger.m5495b(e.toString());
            }
        }
    }
}
