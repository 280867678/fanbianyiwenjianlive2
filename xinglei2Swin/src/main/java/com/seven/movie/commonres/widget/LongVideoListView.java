package com.seven.movie.commonres.widget;

import android.content.Context;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.InputFilter.LengthFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonres.widget.tag.TagView.LabelTextProvider;
import com.seven.movie.commonres.widget.tag.TagView.OnLabelClickListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonsdk.core.RouterHub.PlayerComponent;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import org.simple.eventbus.EventBus;

public class LongVideoListView extends LinearLayout {
    public static final int TYPE_FILTER = 0;
    public static final int TYPE_UP = 1;
    CardView cvView;
    FrameLayout flPoster;
    ImageView ivLabel;
    ImageView ivPoster;
    ImageView ivSign;
    ImageView ivTop;
    LinearLayout llUserDownload;
    private OnLabelClickListener mOnClickListener;
    private VideoDataBean mVideoDataBean;
    LinearLayout rlMovieInfoContainers;
    TagView tagType;
    TextView tvFilmName;
    TextView tvLikeCount;
    TextView tvPlayNum;
    TextView tvPrice;
    TextView tvTitle;
    TextView tvVideoDuration;
    TextView tvVideoType;

    public LongVideoListView(Context context) {
        this(context, null);
    }

    public LongVideoListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LongVideoListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.view_long_video, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -1));
        addView(inflate);
        this.ivPoster = (ImageView) inflate.findViewById(R$id.iv_img_poster);
        this.tvLikeCount = (TextView) inflate.findViewById(R$id.tv_like_count);
        this.tvVideoDuration = (TextView) inflate.findViewById(R$id.tv_video_duration);
        this.flPoster = (FrameLayout) inflate.findViewById(R$id.fl_img_poster);
        this.cvView = (CardView) inflate.findViewById(R$id.cv_img);
        this.tvTitle = (TextView) inflate.findViewById(R$id.tv_title);
        this.tvFilmName = (TextView) inflate.findViewById(R$id.tv_film_name);
        this.tvPrice = (TextView) inflate.findViewById(R$id.tv_price);
        this.tvPlayNum = (TextView) inflate.findViewById(R$id.tv_play_num);
        this.rlMovieInfoContainers = (LinearLayout) inflate.findViewById(R$id.rl_movie_info_containers);
        this.llUserDownload = (LinearLayout) inflate.findViewById(R$id.ll_user_download);
        this.tagType = (TagView) inflate.findViewById(R$id.tag_type);
        this.tvVideoType = (TextView) inflate.findViewById(R$id.tv_video_type_label);
        this.ivSign = (ImageView) inflate.findViewById(R$id.iv_sign);
        this.ivLabel = (ImageView) inflate.findViewById(R$id.iv_label);
        this.ivTop = (ImageView) inflate.findViewById(R$id.iv_top);
        this.tagType.setMaxLine(1);
    }

    public void setOnItemClick(OnLabelClickListener onLabelClickListener) {
        this.mOnClickListener = onLabelClickListener;
    }

    public void openVideoPlayFragment(int i, int i2) {
        openVideoPlayFragment(i, i2, "");
    }

    public void openVideoPlayFragment(int i, int i2, String str) {
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.SEARCH_RESULT);
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(i);
        addressInfoq.setPlayType(i2);
        addressInfoq.setSearchKey(StringUtils.emptyString(str));
        EventBus.getDefault().post(addressInfoq, PLAY_SCREEN.ENTRY_PLAY);
    }

    public void openVideoPlayActivity(int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("args_video_id", i);
        bundle.putInt(PlayerComponent.ARGS_VIDEO_PLAY_TYPE_ID, i2);
        ARouter.getInstance().build(PlayerComponent.PLAYER_DETAIL_ACTIVITY).with(bundle).withFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR).navigation(AppManager.getAppManager().getTopActivity());
    }

    public void setData(VideoDataBean videoDataBean, boolean z) {
        this.mVideoDataBean = videoDataBean;
        HImageConfig hImageConfig = new HImageConfig(getContext());
        hImageConfig.loadRounderImage(this.ivPoster, videoDataBean.getImgUrl(), 4);
        TextView textView = this.tvLikeCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(videoDataBean.getStringLikeNum());
        stringBuilder.append("");
        textView.setText(stringBuilder.toString());
        this.tvVideoDuration.setText(videoDataBean.getFilmTime());
        this.tvTitle.setText(videoDataBean.getName());
        this.tvPlayNum.setText(videoDataBean.getStringPlayNum());
        setVodIssuer(videoDataBean, z);
        setTag(videoDataBean);
        if (z) {
            this.ivTop.setVisibility(videoDataBean.isTop() ? 0 : 8);
        } else {
            this.ivTop.setVisibility(8);
        }
        if (TextUtils.isEmpty(videoDataBean.getLabelUrl())) {
            this.ivLabel.setVisibility(8);
        } else {
            this.ivLabel.setVisibility(0);
            hImageConfig.loadImg(this.ivLabel, videoDataBean.getLabelUrl());
        }
        videoDataBean = videoDataBean.getType();
        if (videoDataBean == true) {
            this.tvVideoType.setText("AV");
            this.tvVideoType.setVisibility(0);
        } else if (videoDataBean == true) {
            this.tvVideoType.setText("短片");
            this.tvVideoType.setVisibility(0);
        } else if (videoDataBean == true) {
            this.tvVideoType.setText("三级");
            this.tvVideoType.setVisibility(0);
        } else if (videoDataBean != 4) {
            this.tvVideoType.setVisibility(8);
        } else {
            this.tvVideoType.setText("动漫");
            this.tvVideoType.setVisibility(0);
        }
    }

    public void setVodIssuer(VideoDataBean videoDataBean, boolean z) {
        searchResult(videoDataBean);
        int i = 0;
        this.tvFilmName.setVisibility(videoDataBean.isVodIssuerOrUpName() ? 0 : 8);
        this.tvFilmName.setText(videoDataBean.getVodIssuerOrUpName(z));
        ImageView imageView = this.ivSign;
        if (videoDataBean.isCreateFlag() == null || z) {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public void searchResult(VideoDataBean videoDataBean) {
        this.tvPrice.setVisibility(0);
        if (videoDataBean.getIsFree() == 2) {
            TextView textView = this.tvPrice;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("¥");
            stringBuilder.append(SessionManager.getDefault().getSessionUser().getBuyRealPrice((long) videoDataBean.getPrice()));
            textView.setText(stringBuilder.toString());
        } else if (videoDataBean.getIsFree() == null) {
            this.tvPrice.setText("免费");
        } else {
            this.tvPrice.setVisibility(8);
        }
    }

    public void setTag(VideoDataBean videoDataBean) {
        if (videoDataBean.getTypeNameList() == null || videoDataBean.getTypeNameList().size() <= 0) {
            this.tagType.setVisibility(8);
            return;
        }
        this.tagType.setVisibility(0);
        this.tagType.setLabels(videoDataBean.getTypeNameList(), new LabelTextProvider<String>() {
            public CharSequence getLabelText(TextView textView, int i, String str) {
                return str;
            }
        });
        this.tagType.setOnLabelClickListener(new OnLabelClickListener() {
            public void onLabelClick(TextView textView, Object obj, int i) {
                textView.setFilters(new InputFilter[]{new LengthFilter(4) {
                }});
                if (LongVideoListView.this.mOnClickListener != null) {
                    LongVideoListView.this.mOnClickListener.onLabelClick(textView, obj, i);
                }
            }
        });
    }
}
