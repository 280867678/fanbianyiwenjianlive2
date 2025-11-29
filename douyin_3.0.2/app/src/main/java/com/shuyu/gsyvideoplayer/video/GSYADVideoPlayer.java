package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.shuyu.gsyvideoplayer.C5633R;
import com.shuyu.gsyvideoplayer.GSYVideoADManager;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;

/* loaded from: classes2.dex */
public class GSYADVideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: a */
    protected View f30444a;

    /* renamed from: b */
    protected TextView f30445b;

    /* renamed from: c */
    protected boolean f30446c;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: T_ */
    public void mo4448T_() {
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
    public void mo4424a(Context context) {
        super.mo4424a(context);
        this.f30444a = findViewById(C5633R.C5635id.jump_ad);
        this.f30445b = (TextView) findViewById(C5633R.C5635id.ad_time);
        View view = this.f30444a;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GSYADVideoPlayer.this.getGSYVideoManager().mo5056h() != null) {
                        GSYADVideoPlayer.this.getGSYVideoManager().mo5056h().mo5081s();
                    }
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C5633R.C5636layout.video_layout_ad;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public GSYVideoViewBridge getGSYVideoManager() {
        GSYVideoADManager.m5733a().m5698c(getContext().getApplicationContext());
        return GSYVideoADManager.m5733a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: b */
    public boolean mo5089b(Context context) {
        return GSYVideoADManager.m5731a(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4451a() {
        GSYVideoADManager.m5729b();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    protected int getFullId() {
        return GSYVideoADManager.f30031b;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    protected int getSmallId() {
        return GSYVideoADManager.f30030a;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: r */
    public void mo5082r() {
        super.mo5082r();
        this.f30446c = true;
        m5201n();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != C5633R.C5635id.start) {
            super.onClick(view);
        } else if (this.f30590bb == 7) {
            mo4405ah();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: b */
    public void mo5177b() {
        if (this.f30566ay != null && (this.f30566ay instanceof ImageView)) {
            ImageView imageView = (ImageView) this.f30566ay;
            if (this.f30590bb == 2) {
                imageView.setImageResource(C5633R.C5634drawable.empty_drawable);
            } else if (this.f30590bb == 7) {
                imageView.setImageResource(C5633R.C5634drawable.video_click_error_selector);
            } else {
                imageView.setImageResource(C5633R.C5634drawable.empty_drawable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5138a(float f, float f2, float f3) {
        if (!this.f30554am) {
            super.mo5138a(f, f2, f3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5139a(float f, float f2) {
        if (f > this.f30522W || f2 > this.f30522W) {
            int f3 = CommonUtil.m5583f(getContext());
            if (f < this.f30522W || Math.abs(f3 - this.f30547af) <= this.f30543ab) {
                super.mo5139a(f, f2);
                return;
            }
            this.f30554am = true;
            this.f30520U = getCurrentPositionWhenPlaying();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: S_ */
    public void mo5140S_() {
        if (!this.f30554am) {
            super.mo5140S_();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: g */
    public void mo4393g() {
        if (!this.f30446c) {
            super.mo4393g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo4425a(int i, int i2, int i3, int i4) {
        super.mo4425a(i, i2, i3, i4);
        TextView textView = this.f30445b;
        if (textView != null && i3 > 0) {
            textView.setText("" + ((i4 / 1000) - (i3 / 1000)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4419a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4419a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        GSYADVideoPlayer gSYADVideoPlayer = (GSYADVideoPlayer) gSYBaseVideoPlayer2;
        gSYADVideoPlayer.f30446c = ((GSYADVideoPlayer) gSYBaseVideoPlayer).f30446c;
        gSYADVideoPlayer.m5201n();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: U_ */
    public void mo5118U_() {
        super.mo5118U_();
        TextView textView = this.f30445b;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: n */
    protected void m5201n() {
        View view = this.f30444a;
        int i = 8;
        if (view != null) {
            view.setVisibility(this.f30446c ? 0 : 8);
        }
        TextView textView = this.f30445b;
        if (textView != null) {
            if (this.f30446c) {
                i = 0;
            }
            textView.setVisibility(i);
        }
        if (this.f30532aJ != null) {
            this.f30532aJ.setBackgroundColor(this.f30446c ? 0 : getContext().getResources().getColor(C5633R.color.bottom_container_bg));
        }
        int i2 = 4;
        if (this.f30528aF != null) {
            this.f30528aF.setVisibility(this.f30446c ? 4 : 0);
        }
        if (this.f30529aG != null) {
            this.f30529aG.setVisibility(this.f30446c ? 4 : 0);
        }
        if (this.f30524aB != null) {
            SeekBar seekBar = this.f30524aB;
            if (!this.f30446c) {
                i2 = 0;
            }
            seekBar.setVisibility(i2);
            this.f30524aB.setEnabled(!this.f30446c);
        }
    }

    /* renamed from: V_ */
    public void m5202V_() {
        ViewGroup viewGroup = (ViewGroup) CommonUtil.m5589b(getContext()).findViewById(16908290);
        View findViewById = viewGroup.findViewById(getFullId());
        if (!(findViewById == null || findViewById.getParent() == null)) {
            viewGroup.removeView((ViewGroup) findViewById.getParent());
        }
        this.f30601bm = false;
    }
}
