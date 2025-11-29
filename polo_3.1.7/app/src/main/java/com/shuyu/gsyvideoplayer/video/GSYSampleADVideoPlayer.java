package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.shuyu.gsyvideoplayer.R$color;
import com.shuyu.gsyvideoplayer.R$drawable;
import com.shuyu.gsyvideoplayer.R$id;
import com.shuyu.gsyvideoplayer.R$layout;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import e.s.a.g.b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class GSYSampleADVideoPlayer extends ListGSYVideoPlayer {
    public boolean isAdModel = false;
    public boolean isFirstPrepared = false;
    public TextView mADTime;
    public View mJumpAd;
    public ViewGroup mWidgetContainer;

    /* loaded from: classes2.dex */
    public static class GSYADVideoModel extends b {
        public static int TYPE_AD = 1;
        public static int TYPE_NORMAL;
        public boolean isSkip;
        public int mType;

        public GSYADVideoModel(String str, String str2, int i2) {
            this(str, str2, i2, false);
        }

        public int getType() {
            return this.mType;
        }

        public boolean isSkip() {
            return this.isSkip;
        }

        public void setSkip(boolean z) {
            this.isSkip = z;
        }

        public void setType(int i2) {
            this.mType = i2;
        }

        public GSYADVideoModel(String str, String str2, int i2, boolean z) {
            super(str, str2);
            this.mType = TYPE_NORMAL;
            this.mType = i2;
            this.isSkip = z;
        }
    }

    public GSYSampleADVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public void changeAdUIState() {
        View view = this.mJumpAd;
        int i2 = 8;
        boolean z = false;
        if (view != null) {
            view.setVisibility((!this.isFirstPrepared || !this.isAdModel) ? 8 : 0);
        }
        TextView textView = this.mADTime;
        if (textView != null) {
            textView.setVisibility((!this.isFirstPrepared || !this.isAdModel) ? 8 : 0);
        }
        ViewGroup viewGroup = this.mWidgetContainer;
        if (viewGroup != null) {
            if (!this.isFirstPrepared || !this.isAdModel) {
                i2 = 0;
            }
            viewGroup.setVisibility(i2);
        }
        if (this.mBottomContainer != null) {
            this.mBottomContainer.setBackgroundColor((!this.isFirstPrepared || !this.isAdModel) ? getContext().getResources().getColor(R$color.bottom_container_bg) : 0);
        }
        TextView textView2 = this.mCurrentTimeTextView;
        int i3 = 4;
        if (textView2 != null) {
            textView2.setVisibility((!this.isFirstPrepared || !this.isAdModel) ? 0 : 4);
        }
        TextView textView3 = this.mTotalTimeTextView;
        if (textView3 != null) {
            textView3.setVisibility((!this.isFirstPrepared || !this.isAdModel) ? 0 : 4);
        }
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null) {
            if (!this.isFirstPrepared || !this.isAdModel) {
                i3 = 0;
            }
            seekBar.setVisibility(i3);
            SeekBar seekBar2 = this.mProgressBar;
            if (!this.isFirstPrepared || !this.isAdModel) {
                z = true;
            }
            seekBar2.setEnabled(z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        GSYSampleADVideoPlayer gSYSampleADVideoPlayer = (GSYSampleADVideoPlayer) gSYBaseVideoPlayer;
        GSYSampleADVideoPlayer gSYSampleADVideoPlayer2 = (GSYSampleADVideoPlayer) gSYBaseVideoPlayer2;
        gSYSampleADVideoPlayer2.isAdModel = gSYSampleADVideoPlayer.isAdModel;
        gSYSampleADVideoPlayer2.isFirstPrepared = gSYSampleADVideoPlayer.isFirstPrepared;
        gSYSampleADVideoPlayer2.changeAdUIState();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R$layout.video_layout_sample_ad;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void hideAllWidget() {
        if (!this.isFirstPrepared || !this.isAdModel) {
            super.hideAllWidget();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        this.mJumpAd = findViewById(R$id.jump_ad);
        this.mADTime = (TextView) findViewById(R$id.ad_time);
        this.mWidgetContainer = (ViewGroup) findViewById(R$id.widget_container);
        View view = this.mJumpAd;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.GSYSampleADVideoPlayer.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    GSYSampleADVideoPlayer.this.playNext();
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, e.s.a.f.a
    public void onPrepared() {
        super.onPrepared();
        this.isFirstPrepared = true;
        changeAdUIState();
    }

    public boolean setAdUp(ArrayList<GSYADVideoModel> arrayList, boolean z, int i2) {
        return setUp((ArrayList) arrayList.clone(), z, i2);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setProgressAndTime(int i2, int i3, int i4, int i5) {
        super.setProgressAndTime(i2, i3, i4, i5);
        TextView textView = this.mADTime;
        if (textView != null && i4 > 0) {
            textView.setText("" + ((i5 / 1000) - (i4 / 1000)));
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    public boolean setUp(List<b> list, boolean z, int i2) {
        return setUp(list, z, i2, (File) null);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchDoubleUp() {
        if (!this.isAdModel) {
            super.touchDoubleUp();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMove(float f2, float f3, float f4) {
        if (!this.mChangePosition || !this.isAdModel) {
            super.touchSurfaceMove(f2, f3, f4);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMoveFullLogic(float f2, float f3) {
        int i2 = this.mThreshold;
        if (f2 > i2 || f3 > i2) {
            int screenWidth = CommonUtil.getScreenWidth(getContext());
            if (!this.isAdModel || f2 < this.mThreshold || Math.abs(screenWidth - this.mDownX) <= this.mSeekEndOffset) {
                super.touchSurfaceMoveFullLogic(f2, f3);
                return;
            }
            this.mChangePosition = true;
            this.mDownPosition = getCurrentPositionWhenPlaying();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceUp() {
        if (!this.mChangePosition || !this.isAdModel) {
            super.touchSurfaceUp();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void updateStartImage() {
        View view = this.mStartButton;
        if (view != null && (view instanceof ImageView)) {
            ImageView imageView = (ImageView) view;
            int i2 = this.mCurrentState;
            if (i2 == 2) {
                imageView.setImageResource(R$drawable.video_click_pause_selector);
            } else if (i2 == 7) {
                imageView.setImageResource(R$drawable.video_click_play_selector);
            } else {
                imageView.setImageResource(R$drawable.video_click_play_selector);
            }
        }
    }

    public boolean setAdUp(ArrayList<GSYADVideoModel> arrayList, boolean z, int i2, File file) {
        return setUp((ArrayList) arrayList.clone(), z, i2, file);
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    public boolean setUp(List<b> list, boolean z, int i2, File file) {
        return setUp(list, z, i2, file, new HashMap());
    }

    public boolean setAdUp(ArrayList<GSYADVideoModel> arrayList, boolean z, int i2, File file, Map<String, String> map) {
        return setUp((ArrayList) arrayList.clone(), z, i2, file, map);
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    public boolean setUp(List<b> list, boolean z, int i2, File file, Map<String, String> map) {
        return setUp(list, z, i2, file, map, true);
    }

    public GSYSampleADVideoPlayer(Context context) {
        super(context);
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    public boolean setUp(List<b> list, boolean z, int i2, File file, Map<String, String> map, boolean z2) {
        b bVar = list.get(i2);
        if (bVar instanceof GSYADVideoModel) {
            GSYADVideoModel gSYADVideoModel = (GSYADVideoModel) bVar;
            boolean z3 = true;
            if (gSYADVideoModel.isSkip() && i2 < list.size() - 1) {
                return setUp(list, z, i2 + 1, file, map, z2);
            }
            if (gSYADVideoModel.getType() != GSYADVideoModel.TYPE_AD) {
                z3 = false;
            }
            this.isAdModel = z3;
        }
        changeAdUIState();
        return super.setUp(list, z, i2, file, map, z2);
    }

    public GSYSampleADVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
