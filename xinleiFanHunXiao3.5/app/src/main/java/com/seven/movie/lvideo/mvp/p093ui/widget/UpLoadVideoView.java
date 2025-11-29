package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.TimeUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.lvideo.bean.LocalVideoInfo;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.model.data.VideoPicManager;
import com.seven.movie.lvideo.mvp.p093ui.activity.SelectPicActivity;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.UpLoadVideoView */
/* loaded from: classes14.dex */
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

    /* renamed from: com.seven.movie.lvideo.mvp.ui.widget.UpLoadVideoView$UpLoadVideoListener */
    /* loaded from: classes14.dex */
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
        this.isShowVideo = false;
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C4717R.C4724layout.widget_upload_video, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.tvAddVideo = (TextView) inflate.findViewById(C4717R.C4722id.tv_add_video);
        this.flAddVideo = (FrameLayout) inflate.findViewById(C4717R.C4722id.fl_add_video);
        this.ivVideoImg = (ImageView) inflate.findViewById(C4717R.C4722id.iv_video_img);
        this.ivVideoDel = (ImageView) inflate.findViewById(C4717R.C4722id.iv_video_del);
        this.tvPlayTime = (TextView) inflate.findViewById(C4717R.C4722id.tv_play_time);
        this.flVedio = (FrameLayout) inflate.findViewById(C4717R.C4722id.fl_vedio);
        this.tvAddImg = (TextView) inflate.findViewById(C4717R.C4722id.tv_add_img);
        this.ivImg = (ImageView) inflate.findViewById(C4717R.C4722id.iv_img);
        this.rlImg = (FrameLayout) inflate.findViewById(C4717R.C4722id.rl_img);
        this.flAddImg = (FrameLayout) inflate.findViewById(C4717R.C4722id.fl_add_img);
        this.tvTips = (TextView) inflate.findViewById(C4717R.C4722id.tv_tips);
        this.rlVideoDel = (RelativeLayout) inflate.findViewById(C4717R.C4722id.rl_video_del);
        initVideo();
        showVideo(false);
    }

    public void initVideo() {
        this.flAddVideo.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.UpLoadVideoView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
            }
        });
        this.rlVideoDel.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.UpLoadVideoView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                UpLoadVideoView.this.showVideo(false);
                UpLoadVideoView.this.isShowVideo = false;
                if (UpLoadVideoView.this.upLoadVideoListener != null) {
                    UpLoadVideoView.this.upLoadVideoListener.isShowVideo(false);
                }
            }
        });
        this.flVedio.setOnClickListener(new HOnClickListener(2000) { // from class: com.seven.movie.lvideo.mvp.ui.widget.UpLoadVideoView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putString(ApiConstant.DATA, UpLoadVideoView.this.url);
                bundle.putInt("position", UpLoadVideoView.this.position);
                Intent intent = new Intent(AppManager.getAppManager().getTopActivity(), SelectPicActivity.class);
                intent.putExtras(bundle);
                AppManager.getAppManager().getTopActivity().startActivityForResult(intent, 1001);
            }
        });
    }

    public void setTips(UploadInfoConfig uploadInfoConfig, int i) {
        int i2;
        StringBuilder sb;
        int i3;
        StringBuilder sb2;
        int i4;
        StringBuilder sb3;
        String str = uploadInfoConfig.isLongVideo(i) ? "长视频" : "短视频";
        if (uploadInfoConfig.isLongVideo(i)) {
            sb = new StringBuilder();
            i2 = uploadInfoConfig.getLongMaxSize();
        } else {
            sb = new StringBuilder();
            i2 = uploadInfoConfig.getMaxSize();
        }
        sb.append(i2);
        sb.append("");
        String sb4 = sb.toString();
        if (uploadInfoConfig.isLongVideo(i)) {
            sb2 = new StringBuilder();
            i3 = uploadInfoConfig.getLongMinDuration();
        } else {
            sb2 = new StringBuilder();
            i3 = uploadInfoConfig.getMinDuration();
        }
        sb2.append(i3);
        sb2.append("");
        String sb5 = sb2.toString();
        if (uploadInfoConfig.isLongVideo(i)) {
            sb3 = new StringBuilder();
            i4 = uploadInfoConfig.getLongMaxDuration();
        } else {
            sb3 = new StringBuilder();
            i4 = uploadInfoConfig.getMaxDuration();
        }
        sb3.append(i4);
        sb3.append("");
        String sb6 = sb3.toString();
        String str2 = uploadInfoConfig.isLongVideo(i) ? "长" : "短";
        String string = getResources().getString(C4717R.string.video_info_tips);
        this.tvTips.setText(TextStyleUtils.setVipStyleText(getContext(), String.format(string, str, sb4, str2, sb5 + "", sb6 + ""), str, C4717R.C4720color.red));
        setImgVideoSize(i);
    }

    public void setImgVideoSize(int i) {
        if (i == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.flAddVideo.getLayoutParams();
            layoutParams.height = (int) DeviceUtils.dpToPixel(getContext(), 104.0f);
            layoutParams.width = (int) DeviceUtils.dpToPixel(getContext(), 134.0f);
            return;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.flAddVideo.getLayoutParams();
        layoutParams2.height = (int) DeviceUtils.dpToPixel(getContext(), 150.0f);
        layoutParams2.width = (int) DeviceUtils.dpToPixel(getContext(), 112.0f);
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
