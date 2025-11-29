package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.util.TimeUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.lvideo.bean.LocalVideoInfo;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.model.data.VideoPicManager;

public class UpLoadVideoView extends LinearLayout {
    public static final int REQUEST_ACTIVITY_CODE = 1001;
    FrameLayout flAddImg;
    FrameLayout flAddVideo;
    FrameLayout flVedio;
    private boolean isShowVideo;
    ImageView ivImg;
    ImageView ivVideoDel;
    ImageView ivVideoImg;
    private Bitmap mBitmap;
    private int position;
    FrameLayout rlImg;
    RelativeLayout rlVideoDel;
    TextView tvAddImg;
    TextView tvAddVideo;
    TextView tvPlayTime;
    TextView tvTips;
    private UpLoadVideoListener upLoadVideoListener;
    private String url;

    public interface UpLoadVideoListener {
        void isShowVideo(boolean z);
    }

    public UpLoadVideoView(Context context) {
        this(context, null);
    }

    public UpLoadVideoView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UpLoadVideoView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isShowVideo = null;
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_upload_video, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -1));
        addView(inflate);
        this.tvAddVideo = (TextView) inflate.findViewById(R.id.tv_add_video);
        this.flAddVideo = (FrameLayout) inflate.findViewById(R.id.fl_add_video);
        this.ivVideoImg = (ImageView) inflate.findViewById(R.id.iv_video_img);
        this.ivVideoDel = (ImageView) inflate.findViewById(R.id.iv_video_del);
        this.tvPlayTime = (TextView) inflate.findViewById(R.id.tv_play_time);
        this.flVedio = (FrameLayout) inflate.findViewById(R.id.fl_vedio);
        this.tvAddImg = (TextView) inflate.findViewById(R.id.tv_add_img);
        this.ivImg = (ImageView) inflate.findViewById(R.id.iv_img);
        this.rlImg = (FrameLayout) inflate.findViewById(R.id.rl_img);
        this.flAddImg = (FrameLayout) inflate.findViewById(R.id.fl_add_img);
        this.tvTips = (TextView) inflate.findViewById(R.id.tv_tips);
        this.rlVideoDel = (RelativeLayout) inflate.findViewById(R.id.rl_video_del);
        initVideo();
        showVideo(false);
    }

    public void initVideo() {
        this.flAddVideo.setOnClickListener(new UpLoadVideoView$1(this));
        this.rlVideoDel.setOnClickListener(new UpLoadVideoView$2(this));
        this.flVedio.setOnClickListener(new UpLoadVideoView$3(this, 2000));
    }

    public void setTips(UploadInfoConfig uploadInfoConfig, int i) {
        StringBuilder stringBuilder;
        int longMaxSize;
        StringBuilder stringBuilder2;
        int longMinDuration;
        StringBuilder stringBuilder3;
        int longMaxDuration;
        String str = uploadInfoConfig.isLongVideo(i) ? "长视频" : "短视频";
        String str2 = "";
        if (uploadInfoConfig.isLongVideo(i)) {
            stringBuilder = new StringBuilder();
            longMaxSize = uploadInfoConfig.getLongMaxSize();
        } else {
            stringBuilder = new StringBuilder();
            longMaxSize = uploadInfoConfig.getMaxSize();
        }
        stringBuilder.append(longMaxSize);
        stringBuilder.append(str2);
        String stringBuilder4 = stringBuilder.toString();
        if (uploadInfoConfig.isLongVideo(i)) {
            stringBuilder2 = new StringBuilder();
            longMinDuration = uploadInfoConfig.getLongMinDuration();
        } else {
            stringBuilder2 = new StringBuilder();
            longMinDuration = uploadInfoConfig.getMinDuration();
        }
        stringBuilder2.append(longMinDuration);
        stringBuilder2.append(str2);
        String stringBuilder5 = stringBuilder2.toString();
        if (uploadInfoConfig.isLongVideo(i)) {
            stringBuilder3 = new StringBuilder();
            longMaxDuration = uploadInfoConfig.getLongMaxDuration();
        } else {
            stringBuilder3 = new StringBuilder();
            longMaxDuration = uploadInfoConfig.getMaxDuration();
        }
        stringBuilder3.append(longMaxDuration);
        stringBuilder3.append(str2);
        String stringBuilder6 = stringBuilder3.toString();
        uploadInfoConfig = uploadInfoConfig.isLongVideo(i) != null ? "长" : "短";
        String string = getResources().getString(R.string.video_info_tips);
        Object[] objArr = new Object[5];
        objArr[0] = str;
        objArr[1] = stringBuilder4;
        objArr[2] = uploadInfoConfig;
        stringBuilder = new StringBuilder();
        stringBuilder.append(stringBuilder5);
        stringBuilder.append(str2);
        objArr[3] = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(stringBuilder6);
        stringBuilder.append(str2);
        objArr[4] = stringBuilder.toString();
        this.tvTips.setText(TextStyleUtils.setVipStyleText(getContext(), String.format(string, objArr), str, R.color.red));
        setImgVideoSize(i);
    }

    public void setImgVideoSize(int i) {
        if (i == 1) {
            LayoutParams layoutParams = (LayoutParams) this.flAddVideo.getLayoutParams();
            layoutParams.height = (int) DeviceUtils.dpToPixel(getContext(), 104.0f);
            layoutParams.width = (int) DeviceUtils.dpToPixel(getContext(), 134.0f);
            return;
        }
        layoutParams = (LayoutParams) this.flAddVideo.getLayoutParams();
        layoutParams.height = (int) DeviceUtils.dpToPixel(getContext(), 150.0f);
        layoutParams.width = (int) DeviceUtils.dpToPixel(getContext(), 112.0f);
    }

    public void showVideo(boolean z) {
        int i = 8;
        this.tvAddVideo.setVisibility(z ? 8 : 0);
        this.flVedio.setVisibility(z ? 0 : 8);
        this.tvAddImg.setVisibility(z ? 8 : 0);
        FrameLayout frameLayout = this.rlImg;
        if (z) {
            i = 0;
        }
        frameLayout.setVisibility(i);
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
        if (bitmap != null) {
            this.ivVideoImg.setImageBitmap(bitmap);
        }
    }

    public void setDuration(int i) {
        this.tvPlayTime.setText(TimeUtils.stringForTime(i));
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public String getUrl() {
        return this.url;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public void setListener(UpLoadVideoListener upLoadVideoListener) {
        this.upLoadVideoListener = upLoadVideoListener;
    }

    public void setShowVideo(String str) {
        this.url = str;
        setBitmap(VideoPicManager.getInstance().getFirstBitmap(str));
        setDuration(new LocalVideoInfo(str).getDuration());
        this.isShowVideo = true;
        showVideo(true);
        UpLoadVideoListener upLoadVideoListener = this.upLoadVideoListener;
        if (upLoadVideoListener != null) {
            upLoadVideoListener.isShowVideo(true);
        }
    }
}
