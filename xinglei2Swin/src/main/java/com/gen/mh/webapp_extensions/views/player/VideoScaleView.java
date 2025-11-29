package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.gen.mh.webapp_extensions.R;

public class VideoScaleView extends BasePlayerDialogView {
    public static int videoPlaySaleType = 1;
    ImageView ivVideoScaleFour;
    ImageView ivVideoScaleOne;
    ImageView ivVideoScaleThree;
    ImageView ivVideoScaleTwo;
    TextView tvVideoScaleBitFour;
    TextView tvVideoScaleBitOne;
    TextView tvVideoScaleBitThree;
    TextView tvVideoScaleBitTwo;

    public interface VideoScalePlayCallback extends PlayerDialogCallback {
        void scaleChange(int i, int i2, String str);
    }

    public VideoScaleView(Context context) {
        super(context);
    }

    public static String provideSelectName(Context context) {
        return getVideoScaledPlay(context, videoPlaySaleType).scaleSign;
    }

    protected int getViewForRes() {
        return R.layout.web_sdk_video_scale_play;
    }

    protected void initView() {
        super.initView();
        this.tvVideoScaleBitOne = (TextView) this.contentView.findViewById(R.id.tv_sdk_video_scale_bit_one);
        this.tvVideoScaleBitTwo = (TextView) this.contentView.findViewById(R.id.tv_sdk_video_scale_bit_two);
        this.tvVideoScaleBitThree = (TextView) this.contentView.findViewById(R.id.tv_sdk_video_scale_bit_three);
        this.tvVideoScaleBitFour = (TextView) this.contentView.findViewById(R.id.tv_sdk_video_scale_bit_four);
        this.ivVideoScaleOne = (ImageView) this.contentView.findViewById(R.id.iv_sdk_video_scale_bit_one);
        this.ivVideoScaleTwo = (ImageView) this.contentView.findViewById(R.id.iv_sdk_video_scale_bit_two);
        this.ivVideoScaleThree = (ImageView) this.contentView.findViewById(R.id.iv_sdk_video_scale_bit_three);
        this.ivVideoScaleFour = (ImageView) this.contentView.findViewById(R.id.iv_sdk_video_scale_bit_four);
        this.tvVideoScaleBitOne.setOnClickListener(this);
        this.tvVideoScaleBitTwo.setOnClickListener(this);
        this.tvVideoScaleBitThree.setOnClickListener(this);
        this.tvVideoScaleBitFour.setOnClickListener(this);
        setPlayScale(videoPlaySaleType, false);
    }

    protected void initData() {
        super.initData();
        setPlayScale(videoPlaySaleType, false);
    }

    public void onClick(View view) {
        view = view.getId();
        if (view == R.id.tv_sdk_video_scale_bit_one) {
            setPlayScale(1, true);
        } else if (view == R.id.tv_sdk_video_scale_bit_two) {
            setPlayScale(2, true);
        } else if (view == R.id.tv_sdk_video_scale_bit_three) {
            setPlayScale(3, true);
        } else if (view == R.id.tv_sdk_video_scale_bit_four) {
            setPlayScale(4, true);
        }
    }

    public void setPlayScale(int i, boolean z) {
        resolveNormalUI(this.tvVideoScaleBitOne);
        resolveNormalUI(this.tvVideoScaleBitTwo);
        resolveNormalUI(this.tvVideoScaleBitThree);
        resolveNormalUI(this.tvVideoScaleBitFour);
        resolveNormalUI(this.ivVideoScaleOne);
        resolveNormalUI(this.ivVideoScaleTwo);
        resolveNormalUI(this.ivVideoScaleThree);
        resolveNormalUI(this.ivVideoScaleFour);
        videoPlaySaleType = i;
        VideoScaleView$VideoScalePlay videoScaledPlay = getVideoScaledPlay(this.mContext, i);
        if (i == 1) {
            checkScaleUI(this.tvVideoScaleBitOne);
            checkScaleUI(this.ivVideoScaleOne);
        } else if (i == 2) {
            checkScaleUI(this.tvVideoScaleBitTwo);
            checkScaleUI(this.ivVideoScaleTwo);
        } else if (i == 3) {
            checkScaleUI(this.tvVideoScaleBitThree);
            checkScaleUI(this.ivVideoScaleThree);
        } else if (i == 4) {
            checkScaleUI(this.tvVideoScaleBitFour);
            checkScaleUI(this.ivVideoScaleFour);
        }
        if (videoScaledPlay != null && z) {
            i = this.playerDialogCallback;
            if (i != 0 && (i instanceof VideoScalePlayCallback)) {
                ((VideoScalePlayCallback) i).scaleChange(videoScaledPlay.videoScaleType, videoScaledPlay.checkScaleType, videoScaledPlay.scaleSign);
                Toast.makeText(this.contentView.getContext(), videoScaledPlay.scaleTip, 0).show();
            }
        }
    }

    private void resolveNormalUI(TextView textView) {
        textView.setTextColor(Color.parseColor("#333333"));
    }

    public void resolveNormalUI(ImageView imageView) {
        imageView.setVisibility(4);
    }

    private void checkScaleUI(TextView textView) {
        textView.setTextColor(Color.parseColor("#333333"));
    }

    private void checkScaleUI(ImageView imageView) {
        imageView.setVisibility(0);
    }

    public static VideoScaleView$VideoScalePlay getVideoScaledPlay(Context context, int i) {
        if (i == 1) {
            return new VideoScaleView$VideoScalePlay(0, context.getString(R.string.no_scale), 1, context.getString(R.string.no_scale));
        }
        if (i == 2) {
            return new VideoScaleView$VideoScalePlay(1, context.getString(R.string.aspect_fit), 1, context.getString(R.string.aspect_fit));
        }
        if (i == 3) {
            return new VideoScaleView$VideoScalePlay(-4, context.getString(R.string.aspect_fill), 1, context.getString(R.string.aspect_fill));
        }
        if (i != 4) {
            return new VideoScaleView$VideoScalePlay(0, context.getString(R.string.no_scale), 1, context.getString(R.string.no_scale));
        }
        return new VideoScaleView$VideoScalePlay(4, context.getString(R.string.fill), 1, context.getString(R.string.fill));
    }
}
