package com.limit.cache.p343ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.limit.cache.p337d.C5354k;
import com.limit.shortvideo.p348dc.LongAdData;
import com.limit.shortvideo.p348dc.LongAdDataItem;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.C6185a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1436b0;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.widget.GSYADVideoPlayer */
/* loaded from: classes.dex */
public class GSYADVideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: a */
    public TextView f22385a;

    /* renamed from: b */
    protected TextView f22386b;

    /* renamed from: c */
    protected boolean f22387c;

    /* renamed from: com.limit.cache.ui.widget.GSYADVideoPlayer$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC6099a implements View.OnClickListener {
        View$OnClickListenerC6099a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (GSYADVideoPlayer.this.getGSYVideoManager().listener() != null) {
                GSYADVideoPlayer.this.getGSYVideoManager().listener().onAutoCompletion();
            }
        }
    }

    public GSYADVideoPlayer(Context context) {
        super(context);
    }

    public GSYADVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYADVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public boolean backFromFull(Context context) {
        return C6185a.m26973p(context);
    }

    protected void changeAdUIState() {
        TextView textView = this.f22385a;
        int i = 0;
        if (textView != null) {
            textView.setText("");
            this.f22385a.setVisibility(0);
        }
        TextView textView2 = this.f22386b;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (this.mBottomContainer != null) {
            this.mBottomContainer.setBackgroundColor(this.f22387c ? 0 : getContext().getResources().getColor(R.color.bottom_container_bg));
        }
        TextView textView3 = this.mCurrentTimeTextView;
        if (textView3 != null) {
            textView3.setVisibility(this.f22387c ? 4 : 0);
        }
        TextView textView4 = this.mTotalTimeTextView;
        if (textView4 != null) {
            textView4.setVisibility(this.f22387c ? 4 : 0);
        }
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null) {
            if (this.f22387c) {
                i = 4;
            }
            seekBar.setVisibility(i);
            this.mProgressBar.setEnabled(!this.f22387c);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        GSYADVideoPlayer gSYADVideoPlayer = (GSYADVideoPlayer) gSYBaseVideoPlayer;
        GSYADVideoPlayer gSYADVideoPlayer2 = (GSYADVideoPlayer) gSYBaseVideoPlayer2;
        gSYADVideoPlayer2.f22387c = gSYADVideoPlayer.f22387c;
        gSYADVideoPlayer2.changeAdUIState();
        gSYADVideoPlayer.changeAdUIState();
    }

    public int getAdJumpTime() {
        for (LongAdDataItem longAdDataItem : getAdList()) {
            if (longAdDataItem.getUrl_path().equals(this.mUrl)) {
                return longAdDataItem.getTime();
            }
        }
        return 0;
    }

    public List<LongAdDataItem> getAdList() {
        LongAdData m23869i = C5354k.m23869i();
        return m23869i != null ? m23869i.getList() : new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public int getFullId() {
        return C6185a.f22985u;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public GSYVideoViewBridge getGSYVideoManager() {
        C6185a.m26974q().mo22485i(getContext().getApplicationContext());
        return C6185a.m26974q();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.video_layout_ad;
    }

    public String getPlayUrl() {
        return this.mUrl;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    protected int getSmallId() {
        return C6185a.f22984t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void hideAllWidget() {
        if (this.f22387c) {
            return;
        }
        super.hideAllWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        TextView textView = (TextView) findViewById(R.id.jump_ad);
        this.f22385a = textView;
        textView.setText("");
        this.f22385a.setWidth(C1436b0.m7349a(context, 50));
        this.f22385a.setGravity(17);
        this.f22386b = (TextView) findViewById(R.id.ad_time);
        TextView textView2 = this.f22385a;
        if (textView2 != null) {
            textView2.setOnClickListener(new View$OnClickListenerC6099a());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.start) {
            super.onClick(view);
        } else if (this.mCurrentState != 7) {
        } else {
            clickStartIcon();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
    public void onPrepared() {
        super.onPrepared();
        this.f22387c = true;
        changeAdUIState();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p359m.AbstractC6210a
    public void onSeekComplete() {
        super.onSeekComplete();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void release() {
        super.release();
        TextView textView = this.f22386b;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void releaseVideos() {
        C6185a.m26977t();
    }

    public void removeFullWindowViewOnly() {
        ViewGroup viewGroup = (ViewGroup) CommonUtil.scanForActivity(getContext()).findViewById(16908290);
        View findViewById = viewGroup.findViewById(getFullId());
        if (findViewById != null && findViewById.getParent() != null) {
            viewGroup.removeView((ViewGroup) findViewById.getParent());
        }
        this.mIfCurrentIsFullscreen = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setProgressAndTime(int i, int i2, int i3, int i4, boolean z) {
        int i5;
        TextView textView;
        super.setProgressAndTime(i, i2, i3, i4, z);
        if (this.f22385a == null || i3 <= 0) {
            return;
        }
        String str = "跳过";
        if (getAdJumpTime() - (i3 / IjkMediaCodecInfo.RANK_MAX) <= 0) {
            this.f22385a.setClickable(true);
            textView = this.f22385a;
        } else if (this.f22385a.getText().equals(str)) {
            return;
        } else {
            this.f22385a.setClickable(false);
            textView = this.f22385a;
            str = (getAdJumpTime() - i5) + "";
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMove(float f, float f2, float f3) {
        if (this.mChangePosition) {
            return;
        }
        super.touchSurfaceMove(f, f2, f3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMoveFullLogic(float f, float f2) {
        int i = this.mThreshold;
        if (f > i || f2 > i) {
            int screenWidth = CommonUtil.getScreenWidth(getContext());
            if (f < this.mThreshold || Math.abs(screenWidth - this.mDownX) <= this.mSeekEndOffset) {
                super.touchSurfaceMoveFullLogic(f, f2);
                return;
            }
            this.mChangePosition = true;
            this.mDownPosition = getCurrentPositionWhenPlaying();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceUp() {
        if (this.mChangePosition) {
            return;
        }
        super.touchSurfaceUp();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void updateStartImage() {
        View view = this.mStartButton;
        if (view == null || !(view instanceof ImageView)) {
            return;
        }
        ImageView imageView = (ImageView) view;
        int i = this.mCurrentState;
        if (i != 2 && i == 7) {
            imageView.setImageResource(R.drawable.video_click_error_selector);
        } else {
            imageView.setImageResource(R.drawable.empty_drawable);
        }
    }
}
