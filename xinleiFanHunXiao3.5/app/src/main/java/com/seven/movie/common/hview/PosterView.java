package com.seven.movie.common.hview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.C3954R;
import com.seven.movie.commonres.view.HPreVideoView;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class PosterView extends FrameLayout {
    public static final int POSTER_VIEW_TYPE_HORIZONTAL = 2;
    public static final int POSTER_VIEW_TYPE_HORIZONTAL_NO_PRE = 7;
    public static final int POSTER_VIEW_TYPE_ONLY_LARGE_AD_GROUP = 6;
    public static final int POSTER_VIEW_TYPE_ONLY_LARGE_AD_TOP = 5;
    public static final int POSTER_VIEW_TYPE_ONLY_LARGE_HORIZONTAL = 4;
    public static final int POSTER_VIEW_TYPE_ONLY_LARGE_VERTICAL = 3;
    public static final int POSTER_VIEW_TYPE_VERTICAL = 1;
    private CardView flPosterContainer;
    private int groupCount;
    private int horizontalPaddingDP;
    private ImageView ivPosterTag;
    private LinearLayout llBottomContainer;
    private LinearLayout llHPosterContainer;
    private PosterViewHelper posterViewHelper;
    private int posterViewType;
    private TextView tvGood;
    private TextView tvPlayNum;
    private TextView tvPosterSubTitle;
    private TextView tvPosterTitle;
    private TextView tvVideoDuration;
    private View vPosterMargin;

    public PosterView(@NonNull Context context) {
        super(context);
        this.posterViewType = 1;
        this.groupCount = 0;
        this.horizontalPaddingDP = 0;
    }

    public PosterView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.posterViewType = 1;
        this.groupCount = 0;
        this.horizontalPaddingDP = 0;
        LayoutInflater.from(context).inflate(C3954R.C3961layout.hview_poster, (ViewGroup) this, true);
        init();
        this.posterViewHelper = new PosterViewHelper(getContext());
        this.posterViewHelper.setCommonView(this.llHPosterContainer, this.ivPosterTag, this.tvPosterTitle, this.tvPosterSubTitle);
    }

    private void init() {
        this.llHPosterContainer = (LinearLayout) findViewById(C3954R.C3959id.ll_h_poster_container);
        this.flPosterContainer = (CardView) findViewById(C3954R.C3959id.fl_poster_poster_container);
        this.llBottomContainer = (LinearLayout) findViewById(C3954R.C3959id.ll_poster_bottom_container);
        this.ivPosterTag = (ImageView) findViewById(C3954R.C3959id.iv_poster_tag);
        this.tvPosterTitle = (TextView) findViewById(C3954R.C3959id.tv_poster_title);
        this.tvPosterSubTitle = (TextView) findViewById(C3954R.C3959id.tv_poster_sub_title);
        this.vPosterMargin = findViewById(C3954R.C3959id.v_poster_margin);
    }

    public void showPosterType(int i) {
        this.posterViewType = i;
        Timber.Tree tag = Timber.tag("HHH");
        tag.mo18i("showPosterType:" + i + ", groupCount:" + this.groupCount, new Object[0]);
        switch (i) {
            case 1:
                showVerticalPoster();
                return;
            case 2:
                showHorizontalPoster();
                return;
            case 3:
                showOnlyLargeVertical();
                return;
            case 4:
                showOnlyLargeHorizontal();
                return;
            case 5:
                showOnlyLargeADTop();
                return;
            case 6:
                showOnlyLargeADGroup();
                return;
            case 7:
                showHorizontalNoPrePoster();
                return;
            default:
                return;
        }
    }

    public void showPosterType(int i, int i2) {
        this.groupCount = i2;
        showPosterType(i);
    }

    private void showVerticalPoster() {
        posterContainer(162);
        addHPreVideoView();
        addCardViewDurationBottom();
        this.llBottomContainer.setVisibility(0);
        this.vPosterMargin.setVisibility(8);
        this.tvPosterTitle.setTextSize(2, 14.0f);
        changeTitleLines(2);
        int i = this.groupCount;
        if (i % 3 == 0) {
            setPadding(ArmsUtils.dip2px(getContext(), 2.5f), 0, getPaddingHorizontal(), 0);
        } else if (i % 3 == 1) {
            setPadding(getPaddingHorizontal(), 0, ArmsUtils.dip2px(getContext(), 2.5f), 0);
        } else if (i % 3 == 2) {
            setPadding(ArmsUtils.dip2px(getContext(), 2.5f), 0, ArmsUtils.dip2px(getContext(), 2.5f), 0);
        }
    }

    private void showHorizontalPoster() {
        posterContainer(116);
        addHPreVideoView();
        addCardViewBottom();
        this.llBottomContainer.setVisibility(0);
        this.vPosterMargin.setVisibility(8);
        this.tvPosterTitle.setTextSize(2, 14.0f);
        changeTitleLines(2);
        if (this.groupCount % 2 != 0) {
            setPadding(getPaddingHorizontal(), 0, ArmsUtils.dip2px(getContext(), 2.5f), 0);
        } else {
            setPadding(ArmsUtils.dip2px(getContext(), 2.5f), 0, getPaddingHorizontal(), 0);
        }
    }

    private void showHorizontalNoPrePoster() {
        posterContainer(116);
        addHPreVideoView();
        this.llBottomContainer.setVisibility(0);
        this.vPosterMargin.setVisibility(8);
        this.tvPosterTitle.setTextSize(2, 14.0f);
        changeTitleLines(2);
        if (this.groupCount % 2 != 0) {
            setPadding(getPaddingHorizontal(), 0, ArmsUtils.dip2px(getContext(), 2.5f), 0);
        } else {
            setPadding(ArmsUtils.dip2px(getContext(), 2.5f), 0, getPaddingHorizontal(), 0);
        }
    }

    private void showOnlyLargeVertical() {
        posterContainer(197);
        addImageView();
        this.llBottomContainer.setVisibility(0);
        this.vPosterMargin.setVisibility(8);
        this.tvPosterTitle.setTextSize(2, 16.0f);
        changeTitleLines(1);
        setPadding(getPaddingHorizontal(), 0, getPaddingHorizontal(), 0);
    }

    private void showOnlyLargeHorizontal() {
        posterContainer(197);
        addHPreVideoView();
        addCardViewBottom();
        this.llBottomContainer.setVisibility(0);
        this.vPosterMargin.setVisibility(8);
        this.tvPosterTitle.setTextSize(2, 16.0f);
        changeTitleLines(1);
        setPadding(getPaddingHorizontal(), 0, getPaddingHorizontal(), 0);
    }

    private void showOnlyLargeADTop() {
        posterContainer(88);
        addImageView();
        this.ivPosterTag.setVisibility(8);
        this.llBottomContainer.setVisibility(8);
        this.vPosterMargin.setVisibility(8);
        setPadding(getPaddingHorizontal(), 0, getPaddingHorizontal(), 0);
    }

    private void showOnlyLargeADGroup() {
        posterContainer(197);
        addImageView();
        this.ivPosterTag.setVisibility(8);
        this.llBottomContainer.setVisibility(8);
        this.vPosterMargin.setVisibility(0);
        this.tvPosterTitle.setTextSize(2, 16.0f);
        setPadding(getPaddingHorizontal(), 0, getPaddingHorizontal(), 0);
    }

    private void changeTitleLines(int i) {
        TextView textView = this.tvPosterTitle;
        if (textView != null && i != 0) {
            textView.setMaxLines(i);
        }
    }

    private int getPaddingHorizontal() {
        int i = this.horizontalPaddingDP;
        if (i == 0) {
            return 0;
        }
        return getPxForDP(i);
    }

    private int getPxForDP(int i) {
        return ArmsUtils.dip2px(getContext(), i);
    }

    private void addImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.flPosterContainer.removeAllViewsInLayout();
        this.flPosterContainer.addView(imageView, layoutParams);
        this.posterViewHelper.setPosterView(imageView);
        addLabel();
    }

    private void addLabel() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.flPosterContainer.addView(imageView, new FrameLayout.LayoutParams((int) DeviceUtils.dpToPixel(getContext(), 56.0f), (int) DeviceUtils.dpToPixel(getContext(), 56.0f)));
        this.posterViewHelper.setIvLabel(imageView);
    }

    private void addCardViewBottom() {
        View inflate = LayoutInflater.from(getContext()).inflate(C3954R.C3961layout.hview_poster_info, (ViewGroup) null, false);
        this.flPosterContainer.addView(inflate);
        this.tvVideoDuration = (TextView) inflate.findViewById(C3954R.C3959id.tv_poster_video_duration);
        this.tvPlayNum = (TextView) inflate.findViewById(C3954R.C3959id.tv_play_num);
        this.tvGood = (TextView) inflate.findViewById(C3954R.C3959id.tv_good);
        this.posterViewHelper.setTvVideoDuration(this.tvVideoDuration);
        this.posterViewHelper.setGoodView(this.tvGood);
        this.posterViewHelper.setPlayNum(this.tvPlayNum);
    }

    private void addCardViewDurationBottom() {
        View inflate = LayoutInflater.from(getContext()).inflate(C3954R.C3961layout.hview_poster_info_duration, (ViewGroup) null, false);
        this.flPosterContainer.addView(inflate);
        this.tvVideoDuration = (TextView) inflate.findViewById(C3954R.C3959id.tv_poster_video_duration);
        this.tvGood = (TextView) inflate.findViewById(C3954R.C3959id.tv_good);
        this.posterViewHelper.setTvVideoDuration(this.tvVideoDuration);
        this.posterViewHelper.setGoodView(this.tvGood);
    }

    private void addHPreVideoView() {
        HPreVideoView hPreVideoView = new HPreVideoView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.flPosterContainer.removeAllViewsInLayout();
        this.flPosterContainer.addView(hPreVideoView, layoutParams);
        this.posterViewHelper.setPosterHVidePlayer(hPreVideoView);
        addLabel();
    }

    private void posterContainer(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.flPosterContainer.getLayoutParams();
        layoutParams.height = ArmsUtils.dip2px(getContext(), i);
        this.flPosterContainer.setLayoutParams(layoutParams);
    }

    public void setHorizontalPaddingDP(int i) {
        this.horizontalPaddingDP = i;
    }

    public PosterViewHelper posterViewHelper() {
        return this.posterViewHelper;
    }
}
