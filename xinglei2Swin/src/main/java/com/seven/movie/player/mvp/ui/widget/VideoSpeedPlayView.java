package com.seven.movie.player.mvp.ui.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.seven.movie.player.R;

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

    public interface VideoSpeedPlayCallback extends PlayerDialogCallback {
        void speedPlay(float f, float f2, String str, String str2);
    }

    public static float getVideoSpeedForType(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? 1.0f : 2.0f : 1.5f : 1.0f : 0.5f;
    }

    public VideoSpeedPlayView(Context context) {
        super(context);
    }

    protected int getViewForRes() {
        return R.layout.view_video_speed_play;
    }

    protected void initView() {
        super.initView();
        this.tvVideoSpeedBitOne = (TextView) this.contentView.findViewById(R.id.tv_video_speed_bit_one);
        this.tvVideoSpeedBitTwo = (TextView) this.contentView.findViewById(R.id.tv_video_speed_bit_two);
        this.tvVideoSpeedBitThree = (TextView) this.contentView.findViewById(R.id.tv_video_speed_bit_three);
        this.tvVideoSpeedBitFour = (TextView) this.contentView.findViewById(R.id.tv_video_speed_bit_four);
        this.tvVideoSpeedBitOne.setOnClickListener(this);
        this.tvVideoSpeedBitTwo.setOnClickListener(this);
        this.tvVideoSpeedBitThree.setOnClickListener(this);
        this.tvVideoSpeedBitFour.setOnClickListener(this);
        setPlaySpeed(videoPlaySpeedType, false);
    }

    protected void initData() {
        super.initData();
        setPlaySpeed(videoPlaySpeedType, false);
    }

    public void onClick(View view) {
        view = view.getId();
        if (view == R.id.tv_video_speed_bit_one) {
            setPlaySpeed(1, true);
        } else if (view == R.id.tv_video_speed_bit_two) {
            setPlaySpeed(2, true);
        } else if (view == R.id.tv_video_speed_bit_three) {
            setPlaySpeed(3, true);
        } else if (view == R.id.tv_video_speed_bit_four) {
            setPlaySpeed(4, true);
        }
    }

    public void setPlaySpeed(int i, boolean z) {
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
        if (videoSpeedPlay != null && z) {
            i = this.playerDialogCallback;
            if (i != 0 && (i instanceof VideoSpeedPlayCallback)) {
                ((VideoSpeedPlayCallback) i).speedPlay(videoSpeedPlay.videoSpeed, videoSpeedPlay.danmuSpeed, videoSpeedPlay.speedSign, videoSpeedPlay.speedTip);
            }
        }
    }

    private void resolveNormalUI(TextView textView) {
        textView.setTextColor(this.mContext.getResources().getColor(R.color.white));
    }

    private void checkSpeedUI(TextView textView) {
        textView.setTextColor(this.mContext.getResources().getColor(R.color.theme));
    }

    public VideoSpeedPlay getVideoSpeedPlay(int i) {
        int i2 = i;
        if (i2 == 1) {
            return new VideoSpeedPlay(getVideoSpeedForType(1), 1.2f, "0.5x", 1, "正在以0.5x倍速播放");
        }
        if (i2 == 2) {
            return new VideoSpeedPlay(getVideoSpeedForType(2), 1.0f, "倍速", 2, "正在以1.0x倍数播放");
        }
        if (i2 == 3) {
            return new VideoSpeedPlay(getVideoSpeedForType(3), 0.8f, "1.5x", 2, "正在以1.5x倍数播放");
        }
        if (i2 != 4) {
            return new VideoSpeedPlay(getVideoSpeedForType(2), 1.0f, "倍速", 1, "正在以1.0x倍速播放");
        }
        return new VideoSpeedPlay(getVideoSpeedForType(4), 0.6f, "2.0x", 2, "正在以2.0x倍数播放");
    }

    public static float getVideoSpeed() {
        return getVideoSpeedForType(videoPlaySpeedType);
    }
}
