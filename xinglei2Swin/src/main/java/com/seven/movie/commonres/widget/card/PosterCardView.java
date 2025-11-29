package com.seven.movie.commonres.widget.card;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$dimen;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.utils.AVNumUtils;
import com.seven.movie.commonres.view.HPreVideoView;
import com.seven.movie.commonres.widget.card.GifStateView.IGifState;
import java.util.List;

public class PosterCardView extends LinearLayout implements ICardDataSetHelper {
    public static final int CARD_TYPE_GIF = 2;
    public static final int CARD_TYPE_IMAGE_VIEW = 1;
    public static final int CARD_TYPE_VIDEO = 3;
    private int bottomViewPaddingHorizontal;
    private int defaultCardType;
    private FrameLayout flCardContainer;
    private float height;
    private boolean isShowSubtitle;
    private ImageView ivCardCollect;
    private View ivCardImage;
    private String leftTips;
    private int leftTipsBg;
    private int leftTipsFontColor;
    private LinearLayout llBottomView;
    private LinearLayout llCardBottom;
    private LabelView lvCardLeft;
    private GifStateView mGifStateView;
    private OnClickListener onCollectClickListener;
    private boolean playGif;
    private View rootView;
    private int titleLines;
    private int titleTextSize;
    private TextView tvCardSubtitle;
    private ImageView tvCardTipOne;
    private ImageView tvCardTipTwo;
    private TextView tvCardTitle;
    private TextView tvVideoDuration;

    public void setLabelData(List<String> list) {
    }

    public void showTipOne(boolean z) {
    }

    public void showTipTwo(boolean z) {
    }

    public PosterCardView(Context context) {
        this(context, null);
    }

    public PosterCardView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PosterCardView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.defaultCardType = 1;
        this.playGif = false;
        if (attributeSet != null) {
            initData(context, attributeSet);
        }
        initView();
        setupView();
    }

    public void initData(Context context, AttributeSet attributeSet) {
        attributeSet = context.obtainStyledAttributes(attributeSet, R$styleable.PosterCardView);
        this.height = (float) attributeSet.getDimensionPixelOffset(R$styleable.PosterCardView_imageHeight, context.getResources().getDimensionPixelOffset(R$dimen.default_av_image_height));
        this.isShowSubtitle = attributeSet.getBoolean(R$styleable.PosterCardView_showSubTitle, true);
        this.titleLines = attributeSet.getInteger(R$styleable.PosterCardView_titleLines, 1);
        this.leftTipsBg = attributeSet.getColor(R$styleable.PosterCardView_leftTipsBg, ContextCompat.getColor(getContext(), R$color.public_white));
        this.bottomViewPaddingHorizontal = attributeSet.getLayoutDimension(R$styleable.PosterCardView_bottom_view_padding_horizontal, (int) context.getResources().getDimension(R$dimen.public_pad_horizontal_12dp));
        this.titleTextSize = attributeSet.getDimensionPixelOffset(R$styleable.PosterCardView_titleTextDp, (int) context.getResources().getDimension(R$dimen.public_font_15dp));
        this.leftTips = attributeSet.getString(R$styleable.PosterCardView_titleString);
        this.defaultCardType = attributeSet.getInt(R$styleable.PosterCardView_cardType, 1);
        if (StringUtils.isEmpty(this.leftTips) != null) {
            this.leftTips = "限免";
        }
        attributeSet.recycle();
    }

    public void initView() {
        removeAllViews();
        this.rootView = LinearLayout.inflate(getContext(), R$layout.widget_card_single, this);
        this.flCardContainer = (FrameLayout) this.rootView.findViewById(R$id.iv_card_image);
        this.lvCardLeft = (LabelView) this.rootView.findViewById(R$id.lv_card_left);
        this.ivCardCollect = (ImageView) this.rootView.findViewById(R$id.iv_card_collect);
        this.tvCardTitle = (TextView) this.rootView.findViewById(R$id.tv_card_title);
        this.llCardBottom = (LinearLayout) this.rootView.findViewById(R$id.ll_card_bottom);
        this.tvCardSubtitle = (TextView) this.rootView.findViewById(R$id.tv_card_subtitle);
        this.tvVideoDuration = (TextView) this.rootView.findViewById(R$id.tv_card_video_duration);
        this.llBottomView = (LinearLayout) this.rootView.findViewById(R$id.ll_bottom_view);
        this.mGifStateView = (GifStateView) this.rootView.findViewById(R$id.gsv_card_video_gif_loading);
    }

    private void setupView() {
        initCardView(this.defaultCardType);
        setSubTitleShow(this.isShowSubtitle);
        setLeftTipsBg(this.leftTipsBg);
        bottomViewPaddingHorizontal(this.bottomViewPaddingHorizontal);
        setLeftTips(this.leftTips);
        this.tvCardTitle.setTextSize(0, (float) this.titleTextSize);
        this.tvCardTitle.setMaxLines(this.titleLines);
        OnClickListener onClickListener = this.onCollectClickListener;
        if (onClickListener != null) {
            this.ivCardCollect.setOnClickListener(onClickListener);
        }
        this.mGifStateView.hidden();
    }

    private void initCardView(int i) {
        if (this.defaultCardType != 3) {
            addPosterView(i);
        }
    }

    public void addPosterView(int i) {
        this.defaultCardType = i;
        LayoutParams layoutParams = (LayoutParams) this.flCardContainer.getLayoutParams();
        layoutParams.height = (int) this.height;
        this.flCardContainer.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        this.flCardContainer.removeAllViewsInLayout();
        if (i == 1) {
            this.ivCardImage = new ImageView(getContext());
            ((ImageView) this.ivCardImage).setScaleType(ScaleType.CENTER_CROP);
            this.flCardContainer.addView(this.ivCardImage, layoutParams2);
        } else if (i == 2) {
        } else {
            if (i == 3) {
                this.ivCardImage = new HPreVideoView(getContext());
                this.flCardContainer.addView(this.ivCardImage, layoutParams2);
            }
        }
    }

    public void setTitle(String str) {
        TextView textView = this.tvCardTitle;
        if (textView != null) {
            textView.setCompoundDrawables(null, null, null, null);
            this.tvCardTitle.setText(str);
        }
    }

    public void setSubTitle(String str) {
        TextView textView = this.tvCardSubtitle;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setLeftTips(String str) {
        if (this.lvCardLeft != null && !StringUtils.isEmpty(str)) {
            this.lvCardLeft.setTextContent(str);
        }
    }

    public void setLeftTipsBg(int i) {
        LabelView labelView = this.lvCardLeft;
        if (labelView != null) {
            labelView.setLabelBackGroundColor(i);
        }
    }

    public void setLeftFontColor(int i) {
        LabelView labelView = this.lvCardLeft;
        if (labelView != null) {
            labelView.setContentColor(i);
        }
    }

    public void setLeftShow(boolean z) {
        View view = this.lvCardLeft;
        if (view != null) {
            view.setVisibility(z ? false : true);
        }
    }

    public void setSubTitleShow(boolean z) {
        this.isShowSubtitle = z;
        z = this.tvCardSubtitle;
        if (z) {
            z.setVisibility(this.isShowSubtitle ? 0 : 8);
            this.tvCardTitle.setMaxLines(this.titleLines);
        }
    }

    public void setVideoDuration(String str) {
        if (!StringUtils.isEmpty(str)) {
            this.tvVideoDuration.setVisibility(0);
            this.tvVideoDuration.setText(str);
        }
    }

    public void hiddenVideoDuration() {
        this.tvVideoDuration.setVisibility(8);
    }

    public LabelView getLeftTipsView() {
        return this.lvCardLeft;
    }

    public void setRightCheck(boolean z) {
        ImageView imageView = this.ivCardCollect;
        if (imageView != null) {
            if (z) {
                imageView.setImageResource(R$mipmap.iv_ic_like_red);
            } else {
                imageView.setImageResource(R$mipmap.iv_ic_like_gray);
            }
        }
    }

    public void setRightCheckVisible(boolean z) {
        ImageView imageView = this.ivCardCollect;
        if (imageView != null) {
            imageView.setVisibility(z ? false : true);
        }
    }

    public void bottomViewPaddingHorizontal(int i) {
        i = this.llBottomView;
        if (i != 0) {
            i.setPadding(this.bottomViewPaddingHorizontal, i.getPaddingTop(), this.bottomViewPaddingHorizontal, this.llBottomView.getPaddingBottom());
        }
    }

    public void showGifState(int i) {
        switch (i) {
            case 1:
                this.mGifStateView.normalGif();
                return;
            case 2:
                this.mGifStateView.loadingGif();
                return;
            case 3:
                this.mGifStateView.playGif();
                return;
            case 4:
                this.mGifStateView.releaseGif();
                return;
            case 5:
                this.mGifStateView.hidden();
                return;
            case 6:
                this.mGifStateView.show();
                return;
            case 7:
                this.mGifStateView.showRetryState();
                return;
            default:
                return;
        }
    }

    public void onClickGifLoading(IGifState iGifState) {
        if (iGifState != null) {
            this.mGifStateView.setiGifState(iGifState);
        }
    }

    public View getPicView() {
        return this.ivCardImage;
    }

    public void setTitle(String str, String str2) {
        if (this.tvCardTitle != null) {
            AVNumUtils.setTitle(getContext(), this.tvCardTitle, str2, str);
        }
    }

    public void setOnCollectClickListener(HOnClickListener hOnClickListener) {
        this.onCollectClickListener = hOnClickListener;
        ImageView imageView = this.ivCardCollect;
        if (imageView != null) {
            imageView.setOnClickListener(hOnClickListener);
        }
    }

    public void setCardType(int i) {
        this.defaultCardType = i;
    }

    public int getCardType() {
        return this.defaultCardType;
    }

    public boolean isPlayGif() {
        return this.playGif;
    }

    public void setPlayGif(boolean z) {
        this.playGif = z;
    }
}
