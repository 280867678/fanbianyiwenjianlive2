package com.seven.movie.commonres.widget.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.AVNumUtils;
import com.seven.movie.commonres.view.HPreVideoView;
import com.seven.movie.commonres.widget.card.GifStateView;
import java.util.List;

/* loaded from: classes10.dex */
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
    private View.OnClickListener onCollectClickListener;
    private boolean playGif;
    private View rootView;
    private int titleLines;
    private int titleTextSize;
    private TextView tvCardSubtitle;
    private ImageView tvCardTipOne;
    private ImageView tvCardTipTwo;
    private TextView tvCardTitle;
    private TextView tvVideoDuration;

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void setLabelData(List<String> list) {
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void showTipOne(boolean z) {
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4053R.styleable.PosterCardView);
        this.height = obtainStyledAttributes.getDimensionPixelOffset(C4053R.styleable.PosterCardView_imageHeight, context.getResources().getDimensionPixelOffset(C4053R.dimen.default_av_image_height));
        this.isShowSubtitle = obtainStyledAttributes.getBoolean(C4053R.styleable.PosterCardView_showSubTitle, true);
        this.titleLines = obtainStyledAttributes.getInteger(C4053R.styleable.PosterCardView_titleLines, 1);
        this.leftTipsBg = obtainStyledAttributes.getColor(C4053R.styleable.PosterCardView_leftTipsBg, ContextCompat.getColor(getContext(), C4053R.C4056color.public_white));
        this.bottomViewPaddingHorizontal = obtainStyledAttributes.getLayoutDimension(C4053R.styleable.PosterCardView_bottom_view_padding_horizontal, (int) context.getResources().getDimension(C4053R.dimen.public_pad_horizontal_12dp));
        this.titleTextSize = obtainStyledAttributes.getDimensionPixelOffset(C4053R.styleable.PosterCardView_titleTextDp, (int) context.getResources().getDimension(C4053R.dimen.public_font_15dp));
        this.leftTips = obtainStyledAttributes.getString(C4053R.styleable.PosterCardView_titleString);
        this.defaultCardType = obtainStyledAttributes.getInt(C4053R.styleable.PosterCardView_cardType, 1);
        if (StringUtils.isEmpty(this.leftTips)) {
            this.leftTips = "限免";
        }
        obtainStyledAttributes.recycle();
    }

    public void initView() {
        removeAllViews();
        this.rootView = LinearLayout.inflate(getContext(), C4053R.C4060layout.widget_card_single, this);
        this.flCardContainer = (FrameLayout) this.rootView.findViewById(C4053R.C4058id.iv_card_image);
        this.lvCardLeft = (LabelView) this.rootView.findViewById(C4053R.C4058id.lv_card_left);
        this.ivCardCollect = (ImageView) this.rootView.findViewById(C4053R.C4058id.iv_card_collect);
        this.tvCardTitle = (TextView) this.rootView.findViewById(C4053R.C4058id.tv_card_title);
        this.llCardBottom = (LinearLayout) this.rootView.findViewById(C4053R.C4058id.ll_card_bottom);
        this.tvCardSubtitle = (TextView) this.rootView.findViewById(C4053R.C4058id.tv_card_subtitle);
        this.tvVideoDuration = (TextView) this.rootView.findViewById(C4053R.C4058id.tv_card_video_duration);
        this.llBottomView = (LinearLayout) this.rootView.findViewById(C4053R.C4058id.ll_bottom_view);
        this.mGifStateView = (GifStateView) this.rootView.findViewById(C4053R.C4058id.gsv_card_video_gif_loading);
    }

    private void setupView() {
        initCardView(this.defaultCardType);
        setSubTitleShow(this.isShowSubtitle);
        setLeftTipsBg(this.leftTipsBg);
        bottomViewPaddingHorizontal(this.bottomViewPaddingHorizontal);
        setLeftTips(this.leftTips);
        this.tvCardTitle.setTextSize(0, this.titleTextSize);
        this.tvCardTitle.setMaxLines(this.titleLines);
        View.OnClickListener onClickListener = this.onCollectClickListener;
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
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.flCardContainer.getLayoutParams();
        layoutParams.height = (int) this.height;
        this.flCardContainer.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        this.flCardContainer.removeAllViewsInLayout();
        if (i == 1) {
            this.ivCardImage = new ImageView(getContext());
            ((ImageView) this.ivCardImage).setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.flCardContainer.addView(this.ivCardImage, layoutParams2);
        } else if (i != 2 && i == 3) {
            this.ivCardImage = new HPreVideoView(getContext());
            this.flCardContainer.addView(this.ivCardImage, layoutParams2);
        }
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void setTitle(String str) {
        TextView textView = this.tvCardTitle;
        if (textView != null) {
            textView.setCompoundDrawables(null, null, null, null);
            this.tvCardTitle.setText(str);
        }
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void setSubTitle(String str) {
        TextView textView = this.tvCardSubtitle;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void setLeftTips(String str) {
        if (this.lvCardLeft != null && !StringUtils.isEmpty(str)) {
            this.lvCardLeft.setTextContent(str);
        }
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void setLeftTipsBg(int i) {
        LabelView labelView = this.lvCardLeft;
        if (labelView != null) {
            labelView.setLabelBackGroundColor(i);
        }
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void setLeftFontColor(int i) {
        LabelView labelView = this.lvCardLeft;
        if (labelView != null) {
            labelView.setContentColor(i);
        }
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void setLeftShow(boolean z) {
        LabelView labelView = this.lvCardLeft;
        if (labelView != null) {
            labelView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void setSubTitleShow(boolean z) {
        this.isShowSubtitle = z;
        TextView textView = this.tvCardSubtitle;
        if (textView != null) {
            textView.setVisibility(this.isShowSubtitle ? 0 : 8);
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

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public LabelView getLeftTipsView() {
        return this.lvCardLeft;
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void setRightCheck(boolean z) {
        ImageView imageView = this.ivCardCollect;
        if (imageView != null) {
            if (z) {
                imageView.setImageResource(C4053R.mipmap.iv_ic_like_red);
            } else {
                imageView.setImageResource(C4053R.mipmap.iv_ic_like_gray);
            }
        }
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void setRightCheckVisible(boolean z) {
        ImageView imageView = this.ivCardCollect;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public void bottomViewPaddingHorizontal(int i) {
        LinearLayout linearLayout = this.llBottomView;
        if (linearLayout != null) {
            linearLayout.setPadding(this.bottomViewPaddingHorizontal, linearLayout.getPaddingTop(), this.bottomViewPaddingHorizontal, this.llBottomView.getPaddingBottom());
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

    public void onClickGifLoading(GifStateView.IGifState iGifState) {
        if (iGifState != null) {
            this.mGifStateView.setiGifState(iGifState);
        }
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
    public View getPicView() {
        return this.ivCardImage;
    }

    @Override // com.seven.movie.commonres.widget.card.ICardDataSetHelper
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
