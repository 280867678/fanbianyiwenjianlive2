package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.shuyu.gsyvideoplayer.C6705R;
import com.shuyu.gsyvideoplayer.GSYVideoADManager;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;

/* loaded from: classes2.dex */
public class GSYADVideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: a */
    protected View f34077a;

    /* renamed from: b */
    protected TextView f34078b;

    /* renamed from: c */
    protected boolean f34079c;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: W_ */
    public void mo5058W_() {
    }

    public GSYADVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public GSYADVideoPlayer(Context context) {
        super(context);
    }

    public GSYADVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4351a(Context context) {
        super.mo4351a(context);
        this.f34077a = findViewById(C6705R.C6707id.jump_ad);
        this.f34078b = (TextView) findViewById(C6705R.C6707id.ad_time);
        View view = this.f34077a;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GSYADVideoPlayer.this.getGSYVideoManager().mo4972h() != null) {
                        GSYADVideoPlayer.this.getGSYVideoManager().mo4972h().mo4997t();
                    }
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C6705R.C6708layout.video_layout_ad;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public GSYVideoViewBridge getGSYVideoManager() {
        GSYVideoADManager.m5654a().m5619c(getContext().getApplicationContext());
        return GSYVideoADManager.m5654a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: b */
    public boolean mo5004b(Context context) {
        return GSYVideoADManager.m5652a(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo5033a() {
        GSYVideoADManager.m5650b();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    protected int getFullId() {
        return GSYVideoADManager.f33664b;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    protected int getSmallId() {
        return GSYVideoADManager.f33663a;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: s */
    public void mo4998s() {
        super.mo4998s();
        this.f34079c = true;
        m5123B();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != C6705R.C6707id.start) {
            super.onClick(view);
        } else if (this.f34223bb == 7) {
            mo4314q();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: b */
    protected void mo5098b() {
        if (this.f34199ay != null && (this.f34199ay instanceof ImageView)) {
            ImageView imageView = (ImageView) this.f34199ay;
            if (this.f34223bb == 2) {
                imageView.setImageResource(C6705R.C6706drawable.empty_drawable);
            } else if (this.f34223bb == 7) {
                imageView.setImageResource(C6705R.C6706drawable.video_click_error_selector);
            } else {
                imageView.setImageResource(C6705R.C6706drawable.empty_drawable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5056a(float f, float f2, float f3) {
        if (!this.f34187am) {
            super.mo5056a(f, f2, f3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5057a(float f, float f2) {
        if (f > this.f34155W || f2 > this.f34155W) {
            int f3 = CommonUtil.m5504f(getContext());
            if (f < this.f34155W || Math.abs(f3 - this.f34180af) <= this.f34176ab) {
                super.mo5057a(f, f2);
                return;
            }
            this.f34187am = true;
            this.f34153U = getCurrentPositionWhenPlaying();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: V_ */
    public void mo5059V_() {
        if (!this.f34187am) {
            super.mo5059V_();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: g */
    public void mo4320g() {
        if (!this.f34079c) {
            super.mo4320g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo4352a(int i, int i2, int i3, int i4) {
        super.mo4352a(i, i2, i3, i4);
        TextView textView = this.f34078b;
        if (textView != null && i3 > 0) {
            textView.setText("" + ((i4 / 1000) - (i3 / 1000)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4346a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4346a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        GSYADVideoPlayer gSYADVideoPlayer = (GSYADVideoPlayer) gSYBaseVideoPlayer2;
        gSYADVideoPlayer.f34079c = ((GSYADVideoPlayer) gSYBaseVideoPlayer).f34079c;
        gSYADVideoPlayer.m5123B();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: A */
    public void mo5035A() {
        super.mo5035A();
        TextView textView = this.f34078b;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: B */
    protected void m5123B() {
        View view = this.f34077a;
        int i = 8;
        if (view != null) {
            view.setVisibility(this.f34079c ? 0 : 8);
        }
        TextView textView = this.f34078b;
        if (textView != null) {
            if (this.f34079c) {
                i = 0;
            }
            textView.setVisibility(i);
        }
        if (this.f34165aJ != null) {
            this.f34165aJ.setBackgroundColor(this.f34079c ? 0 : getContext().getResources().getColor(C6705R.color.bottom_container_bg));
        }
        int i2 = 4;
        if (this.f34161aF != null) {
            this.f34161aF.setVisibility(this.f34079c ? 4 : 0);
        }
        if (this.f34162aG != null) {
            this.f34162aG.setVisibility(this.f34079c ? 4 : 0);
        }
        if (this.f34157aB != null) {
            SeekBar seekBar = this.f34157aB;
            if (!this.f34079c) {
                i2 = 0;
            }
            seekBar.setVisibility(i2);
            this.f34157aB.setEnabled(!this.f34079c);
        }
    }

    /* renamed from: X_ */
    public void m5122X_() {
        ViewGroup viewGroup = (ViewGroup) CommonUtil.m5510b(getContext()).findViewById(16908290);
        View findViewById = viewGroup.findViewById(getFullId());
        if (!(findViewById == null || findViewById.getParent() == null)) {
            viewGroup.removeView((ViewGroup) findViewById.getParent());
        }
        this.f34234bm = false;
    }
}
