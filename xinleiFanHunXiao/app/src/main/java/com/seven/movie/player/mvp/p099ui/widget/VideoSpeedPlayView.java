package com.seven.movie.player.mvp.p099ui.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.seven.movie.player.C5252R;

/* renamed from: com.seven.movie.player.mvp.ui.widget.VideoSpeedPlayView */
/* loaded from: classes2.dex */
public class VideoSpeedPlayView extends BasePlayerDialogView {
    public static final int VIDEO_PLAY_SPEED_0_5 = 1;
    public static final int VIDEO_PLAY_SPEED_1 = 2;
    public static final int VIDEO_PLAY_SPEED_1_5 = 3;
    public static final int VIDEO_PLAY_SPEED_2 = 4;
    public static int videoPlaySpeedType = 2;
    TextView tvVideoSpeedBitFour;
    TextView tvVideoSpeedBitOne;
    TextView tvVideoSpeedBitThree;
    TextView tvVideoSpeedBitTwo;

    /* renamed from: com.seven.movie.player.mvp.ui.widget.VideoSpeedPlayView$VideoSpeedPlayCallback */
    /* loaded from: classes2.dex */
    public interface VideoSpeedPlayCallback extends PlayerDialogCallback {
        void speedPlay(float f, float f2, String str, String str2);
    }

    public static float getVideoSpeedForType(int i) {
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 1.0f;
        }
        if (i != 3) {
            return i != 4 ? 1.0f : 2.0f;
        }
        return 1.5f;
    }

    public VideoSpeedPlayView() {
    }

    public VideoSpeedPlayView(Context context) {
        super(context);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    protected int getViewForRes() {
        return C5252R.C5259layout.view_video_speed_play;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    public void initView() {
        super.initView();
        this.tvVideoSpeedBitOne = (TextView) this.contentView.findViewById(C5252R.C5257id.tv_video_speed_bit_one);
        this.tvVideoSpeedBitTwo = (TextView) this.contentView.findViewById(C5252R.C5257id.tv_video_speed_bit_two);
        this.tvVideoSpeedBitThree = (TextView) this.contentView.findViewById(C5252R.C5257id.tv_video_speed_bit_three);
        this.tvVideoSpeedBitFour = (TextView) this.contentView.findViewById(C5252R.C5257id.tv_video_speed_bit_four);
        this.tvVideoSpeedBitOne.setOnClickListener(this);
        this.tvVideoSpeedBitTwo.setOnClickListener(this);
        this.tvVideoSpeedBitThree.setOnClickListener(this);
        this.tvVideoSpeedBitFour.setOnClickListener(this);
        setPlaySpeed(videoPlaySpeedType, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    public void initData() {
        super.initData();
        setPlaySpeed(videoPlaySpeedType, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5252R.C5257id.tv_video_speed_bit_one) {
            setPlaySpeed(1, true);
        } else if (id == C5252R.C5257id.tv_video_speed_bit_two) {
            setPlaySpeed(2, true);
        } else if (id == C5252R.C5257id.tv_video_speed_bit_three) {
            setPlaySpeed(3, true);
        } else if (id == C5252R.C5257id.tv_video_speed_bit_four) {
            setPlaySpeed(4, true);
        }
    }

    public void setPlaySpeed(int i, boolean z) {
        PlayerDialogCallback playerDialogCallback;
        resolveNormalUI(this.tvVideoSpeedBitOne);
        resolveNormalUI(this.tvVideoSpeedBitTwo);
        resolveNormalUI(this.tvVideoSpeedBitThree);
        resolveNormalUI(this.tvVideoSpeedBitFour);
        videoPlaySpeedType = i;
        VideoSpeedPlay videoSpeedPlay = getVideoSpeedPlay(i);
        if (i == 1) {
            checkSpeedUI(this.tvVideoSpeedBitOne);
        } else if (i == 2) {
            checkSpeedUI(this.tvVideoSpeedBitTwo);
        } else if (i == 3) {
            checkSpeedUI(this.tvVideoSpeedBitThree);
        } else if (i == 4) {
            checkSpeedUI(this.tvVideoSpeedBitFour);
        }
        if (videoSpeedPlay != null && z && (playerDialogCallback = this.playerDialogCallback) != null && (playerDialogCallback instanceof VideoSpeedPlayCallback)) {
            ((VideoSpeedPlayCallback) playerDialogCallback).speedPlay(videoSpeedPlay.videoSpeed, videoSpeedPlay.danmuSpeed, videoSpeedPlay.speedSign, videoSpeedPlay.speedTip);
        }
    }

    private void resolveNormalUI(TextView textView) {
        textView.setTextColor(this.mContext.getResources().getColor(C5252R.C5255color.white));
    }

    private void checkSpeedUI(TextView textView) {
        textView.setTextColor(this.mContext.getResources().getColor(C5252R.C5255color.theme));
    }

    public VideoSpeedPlay getVideoSpeedPlay(int i) {
        if (i == 1) {
            return new VideoSpeedPlay(getVideoSpeedForType(1), 1.2f, "0.5x", 1, "正在以0.5x倍速播放");
        }
        if (i == 2) {
            return new VideoSpeedPlay(getVideoSpeedForType(2), 1.0f, "倍速", 2, "正在以1.0x倍数播放");
        }
        if (i == 3) {
            return new VideoSpeedPlay(getVideoSpeedForType(3), 0.8f, "1.5x", 2, "正在以1.5x倍数播放");
        }
        if (i != 4) {
            return new VideoSpeedPlay(getVideoSpeedForType(2), 1.0f, "倍速", 1, "正在以1.0x倍速播放");
        }
        return new VideoSpeedPlay(getVideoSpeedForType(4), 0.6f, "2.0x", 2, "正在以2.0x倍数播放");
    }

    /* renamed from: com.seven.movie.player.mvp.ui.widget.VideoSpeedPlayView$VideoSpeedPlay */
    /* loaded from: classes2.dex */
    public class VideoSpeedPlay {
        public int checkSpeedType;
        public float danmuSpeed;
        public String speedSign;
        public String speedTip;
        public float videoSpeed;

        public VideoSpeedPlay(float f, float f2, String str, int i, String str2) {
            this.videoSpeed = f;
            this.danmuSpeed = f2;
            this.speedSign = str;
            this.speedTip = str2;
            this.checkSpeedType = i;
        }
    }

    public static float getVideoSpeed() {
        return getVideoSpeedForType(videoPlaySpeedType);
    }
}
