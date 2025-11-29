package com.limit.cache.p342ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.limit.cache.p336d.C5379k;
import com.limit.shortvideo.p347dc.LongAdData;
import com.limit.shortvideo.p347dc.LongAdDataItem;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.C6212a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1454b0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.widget.GSYADVideoPlayer */
/* loaded from: classes.dex */
public class GSYADVideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: a */
    public TextView f24537a;

    /* renamed from: b */
    protected TextView f24538b;

    /* renamed from: c */
    protected boolean f24539c;

    /* renamed from: com.limit.cache.ui.widget.GSYADVideoPlayer$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC6126a implements View.OnClickListener {
        View$OnClickListenerC6126a() {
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
        return C6212a.m5041p(context);
    }

    protected void changeAdUIState() {
        TextView textView = this.f24537a;
        int i = 0;
        if (textView != null) {
            textView.setText("");
            this.f24537a.setVisibility(0);
        }
        TextView textView2 = this.f24538b;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (this.mBottomContainer != null) {
            this.mBottomContainer.setBackgroundColor(this.f24539c ? 0 : getContext().getResources().getColor(R.color.bottom_container_bg));
        }
        TextView textView3 = this.mCurrentTimeTextView;
        if (textView3 != null) {
            textView3.setVisibility(this.f24539c ? 4 : 0);
        }
        TextView textView4 = this.mTotalTimeTextView;
        if (textView4 != null) {
            textView4.setVisibility(this.f24539c ? 4 : 0);
        }
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null) {
            if (this.f24539c) {
                i = 4;
            }
            seekBar.setVisibility(i);
            this.mProgressBar.setEnabled(!this.f24539c);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        GSYADVideoPlayer gSYADVideoPlayer = (GSYADVideoPlayer) gSYBaseVideoPlayer;
        GSYADVideoPlayer gSYADVideoPlayer2 = (GSYADVideoPlayer) gSYBaseVideoPlayer2;
        gSYADVideoPlayer2.f24539c = gSYADVideoPlayer.f24539c;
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
        LongAdData m7461i = C5379k.m7461i();
        return m7461i != null ? m7461i.getList() : new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public int getFullId() {
        return C6212a.f25137u;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public GSYVideoViewBridge getGSYVideoManager() {
        C6212a.m5040q().m5029i(getContext().getApplicationContext());
        return C6212a.m5040q();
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
        return C6212a.f25136t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void hideAllWidget() {
        if (this.f24539c) {
            return;
        }
        super.hideAllWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        TextView textView = (TextView) findViewById(R.id.jump_ad);
        this.f24537a = textView;
        textView.setText("");
        this.f24537a.setWidth(C1454b0.m20689a(context, 50));
        this.f24537a.setGravity(17);
        this.f24538b = (TextView) findViewById(R.id.ad_time);
        TextView textView2 = this.f24537a;
        if (textView2 != null) {
            textView2.setOnClickListener(new View$OnClickListenerC6126a());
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

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
    public void onPrepared() {
        super.onPrepared();
        this.f24539c = true;
        changeAdUIState();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p358m.AbstractC6237a
    public void onSeekComplete() {
        super.onSeekComplete();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void release() {
        super.release();
        TextView textView = this.f24538b;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void releaseVideos() {
        C6212a.m5037t();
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
        if (this.f24537a == null || i3 <= 0) {
            return;
        }
        String str = "跳过";
        if (getAdJumpTime() - (i3 / IjkMediaCodecInfo.RANK_MAX) <= 0) {
            this.f24537a.setClickable(true);
            textView = this.f24537a;
        } else if (this.f24537a.getText().equals(str)) {
            return;
        } else {
            this.f24537a.setClickable(false);
            textView = this.f24537a;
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
