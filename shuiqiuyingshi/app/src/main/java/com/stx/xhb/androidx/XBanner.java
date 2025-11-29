package com.stx.xhb.androidx;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.stx.xhb.androidx.XBannerViewPager;
import com.stx.xhb.androidx.entity.BaseBannerInfo;
import com.stx.xhb.androidx.holder.HolderCreator;
import com.stx.xhb.androidx.holder.ViewHolder;
import com.stx.xhb.androidx.listener.OnDoubleClickListener;
import com.stx.xhb.androidx.transformers.BasePageTransformer;
import com.stx.xhb.androidx.transformers.Transformer;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public class XBanner extends RelativeLayout implements XBannerViewPager.AutoPlayDelegate, ViewPager.OnPageChangeListener {
    private static final int BOTTOM = 12;
    private static final int CENTER = 1;
    private static final int LEFT = 0;
    private static final int LWC = -2;
    private static final int MAX_VALUE = Integer.MAX_VALUE;
    private static final int NO_PLACE_HOLDER = -1;
    private static final int RIGHT = 2;
    private static final int RMP = -1;
    private static final int RWC = -2;
    private static final int TOP = 10;
    private static final int VEL_THRESHOLD = 400;
    private static final ImageView.ScaleType[] sScaleTypeArray = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    private int currentPos;
    private HolderCreator holderCreator;
    private boolean isCanClickSide;
    private int layoutResId;
    private XBannerAdapter mAdapter;
    private int mAutoPlayTime;
    private AutoSwitchTask mAutoSwitchTask;
    private int mBannerBottomMargin;
    private int mClipChildrenLeftMargin;
    private int mClipChildrenRightMargin;
    private int mClipChildrenTopBottomMargin;
    private List<?> mData;
    private boolean mIsAllowUserScroll;
    private boolean mIsAutoPlay;
    private boolean mIsClipChildrenMode;
    private boolean mIsClipChildrenModeLessThree;
    private boolean mIsFirstInvisible;
    private boolean mIsHandLoop;
    private boolean mIsNumberIndicator;
    private boolean mIsOneImg;
    private boolean mIsShowIndicatorOnlyOne;
    private boolean mIsShowTips;
    private boolean mIsTipsMarquee;
    private Drawable mNumberIndicatorBackground;
    private TextView mNumberIndicatorTv;
    private OnItemClickListener mOnItemClickListener;
    private ViewPager.OnPageChangeListener mOnPageChangeListener;
    private int mPageChangeDuration;
    private int mPageScrollPosition;
    private float mPageScrollPositionOffset;
    private Bitmap mPlaceholderBitmap;
    private int mPlaceholderDrawableResId;
    private ImageView mPlaceholderImg;
    private Drawable mPointContainerBackgroundDrawable;
    private int mPointContainerLeftRightPadding;
    private RelativeLayout.LayoutParams mPointContainerLp;
    private int mPointContainerPosition;
    private int mPointLeftRightPadding;
    private int mPointNormal;
    private int mPointPosition;
    private LinearLayout mPointRealContainerLl;
    private RelativeLayout.LayoutParams mPointRealContainerLp;
    private int mPointSelected;
    private int mPointTopBottomPadding;
    private boolean mPointsIsVisible;
    private ImageView.ScaleType mScaleType;
    private boolean mShowIndicatorInCenter;
    private int mSlideScrollMode;
    private List<String> mTipData;
    private int mTipTextColor;
    private int mTipTextSize;
    private TextView mTipTv;
    private Transformer mTransformer;
    private XBannerViewPager mViewPager;
    private int mViewPagerMargin;
    private boolean overlapStyle;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes6.dex */
    public @interface INDICATOR_GRAVITY {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes6.dex */
    public @interface INDICATOR_POSITION {
    }

    /* loaded from: classes6.dex */
    public interface OnItemClickListener {
        void onItemClick(XBanner xBanner, Object obj, View view, int i);
    }

    /* loaded from: classes6.dex */
    public interface XBannerAdapter {
        void loadBanner(XBanner xBanner, Object obj, View view, int i);
    }

    @Deprecated
    public void setmAdapter(XBannerAdapter xBannerAdapter) {
        this.mAdapter = xBannerAdapter;
    }

    public void loadImage(XBannerAdapter xBannerAdapter) {
        this.mAdapter = xBannerAdapter;
    }

    public XBanner(Context context) {
        this(context, null);
    }

    public XBanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public XBanner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsOneImg = false;
        this.mIsAutoPlay = true;
        this.mAutoPlayTime = 5000;
        this.mIsAllowUserScroll = true;
        this.mSlideScrollMode = 0;
        this.mPointPosition = 1;
        this.mPointsIsVisible = true;
        this.mPointContainerPosition = 12;
        this.mIsNumberIndicator = false;
        this.mIsShowIndicatorOnlyOne = false;
        this.mPageChangeDuration = 1000;
        this.mIsTipsMarquee = false;
        this.mIsFirstInvisible = true;
        this.mIsHandLoop = false;
        this.mPlaceholderBitmap = null;
        this.mBannerBottomMargin = 0;
        this.currentPos = 0;
        this.layoutResId = -1;
        this.isCanClickSide = true;
        this.overlapStyle = false;
        this.mScaleType = ImageView.ScaleType.FIT_XY;
        init(context);
        initCustomAttrs(context, attributeSet);
        initView();
    }

    private void init(Context context) {
        this.mAutoSwitchTask = new AutoSwitchTask();
        this.mPointLeftRightPadding = XBannerUtils.dp2px(context, 3.0f);
        this.mPointTopBottomPadding = XBannerUtils.dp2px(context, 6.0f);
        this.mPointContainerLeftRightPadding = XBannerUtils.dp2px(context, 10.0f);
        this.mClipChildrenLeftMargin = XBannerUtils.dp2px(context, 30.0f);
        this.mClipChildrenRightMargin = XBannerUtils.dp2px(context, 30.0f);
        this.mClipChildrenTopBottomMargin = XBannerUtils.dp2px(context, 10.0f);
        this.mViewPagerMargin = XBannerUtils.dp2px(context, 10.0f);
        this.mTipTextSize = XBannerUtils.sp2px(context, 10.0f);
        this.mTransformer = Transformer.Default;
        this.mTipTextColor = -1;
        this.mPointContainerBackgroundDrawable = new ColorDrawable(Color.parseColor("#44aaaaaa"));
    }

    private void initCustomAttrs(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.XBanner);
        if (obtainStyledAttributes != null) {
            this.mIsAutoPlay = obtainStyledAttributes.getBoolean(R.styleable.XBanner_isAutoPlay, true);
            this.mIsHandLoop = obtainStyledAttributes.getBoolean(R.styleable.XBanner_isHandLoop, false);
            this.mIsTipsMarquee = obtainStyledAttributes.getBoolean(R.styleable.XBanner_isTipsMarquee, false);
            this.mAutoPlayTime = obtainStyledAttributes.getInteger(R.styleable.XBanner_AutoPlayTime, 5000);
            this.mPointsIsVisible = obtainStyledAttributes.getBoolean(R.styleable.XBanner_pointsVisibility, true);
            this.mPointPosition = obtainStyledAttributes.getInt(R.styleable.XBanner_pointsPosition, 1);
            this.mPointContainerLeftRightPadding = obtainStyledAttributes.getDimensionPixelSize(R.styleable.XBanner_pointContainerLeftRightPadding, this.mPointContainerLeftRightPadding);
            this.mPointLeftRightPadding = obtainStyledAttributes.getDimensionPixelSize(R.styleable.XBanner_pointLeftRightPadding, this.mPointLeftRightPadding);
            this.mPointTopBottomPadding = obtainStyledAttributes.getDimensionPixelSize(R.styleable.XBanner_pointTopBottomPadding, this.mPointTopBottomPadding);
            this.mPointContainerPosition = obtainStyledAttributes.getInt(R.styleable.XBanner_pointContainerPosition, 12);
            this.mPointContainerBackgroundDrawable = obtainStyledAttributes.getDrawable(R.styleable.XBanner_pointsContainerBackground);
            this.mPointNormal = obtainStyledAttributes.getResourceId(R.styleable.XBanner_pointNormal, R.drawable.shape_point_normal);
            this.mPointSelected = obtainStyledAttributes.getResourceId(R.styleable.XBanner_pointSelect, R.drawable.shape_point_select);
            this.mTipTextColor = obtainStyledAttributes.getColor(R.styleable.XBanner_tipTextColor, this.mTipTextColor);
            this.mTipTextSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.XBanner_tipTextSize, this.mTipTextSize);
            this.mIsNumberIndicator = obtainStyledAttributes.getBoolean(R.styleable.XBanner_isShowNumberIndicator, this.mIsNumberIndicator);
            this.mNumberIndicatorBackground = obtainStyledAttributes.getDrawable(R.styleable.XBanner_numberIndicatorBacgroud);
            this.mIsShowIndicatorOnlyOne = obtainStyledAttributes.getBoolean(R.styleable.XBanner_isShowIndicatorOnlyOne, this.mIsShowIndicatorOnlyOne);
            this.mPageChangeDuration = obtainStyledAttributes.getInt(R.styleable.XBanner_pageChangeDuration, this.mPageChangeDuration);
            this.mPlaceholderDrawableResId = obtainStyledAttributes.getResourceId(R.styleable.XBanner_placeholderDrawable, -1);
            this.mIsClipChildrenMode = obtainStyledAttributes.getBoolean(R.styleable.XBanner_isClipChildrenMode, false);
            this.mClipChildrenLeftMargin = obtainStyledAttributes.getDimensionPixelSize(R.styleable.XBanner_clipChildrenLeftMargin, this.mClipChildrenLeftMargin);
            this.mClipChildrenRightMargin = obtainStyledAttributes.getDimensionPixelSize(R.styleable.XBanner_clipChildrenRightMargin, this.mClipChildrenRightMargin);
            this.mClipChildrenTopBottomMargin = obtainStyledAttributes.getDimensionPixelSize(R.styleable.XBanner_clipChildrenTopBottomMargin, this.mClipChildrenTopBottomMargin);
            this.mViewPagerMargin = obtainStyledAttributes.getDimensionPixelSize(R.styleable.XBanner_viewpagerMargin, this.mViewPagerMargin);
            this.mIsClipChildrenModeLessThree = obtainStyledAttributes.getBoolean(R.styleable.XBanner_isClipChildrenModeLessThree, false);
            this.mIsShowTips = obtainStyledAttributes.getBoolean(R.styleable.XBanner_isShowTips, false);
            this.mBannerBottomMargin = obtainStyledAttributes.getDimensionPixelSize(R.styleable.XBanner_bannerBottomMargin, this.mBannerBottomMargin);
            this.mShowIndicatorInCenter = obtainStyledAttributes.getBoolean(R.styleable.XBanner_showIndicatorInCenter, true);
            int i = obtainStyledAttributes.getInt(R.styleable.XBanner_android_scaleType, -1);
            if (i >= 0) {
                ImageView.ScaleType[] scaleTypeArr = sScaleTypeArray;
                if (i < scaleTypeArr.length) {
                    this.mScaleType = scaleTypeArr[i];
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    private void initView() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        if (Build.VERSION.SDK_INT >= 16) {
            relativeLayout.setBackground(this.mPointContainerBackgroundDrawable);
        } else {
            relativeLayout.setBackgroundDrawable(this.mPointContainerBackgroundDrawable);
        }
        int i = this.mPointContainerLeftRightPadding;
        int i2 = this.mPointTopBottomPadding;
        relativeLayout.setPadding(i, i2, i, i2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        this.mPointContainerLp = layoutParams;
        layoutParams.addRule(this.mPointContainerPosition);
        if (this.mIsClipChildrenMode && this.mShowIndicatorInCenter) {
            if (this.mIsShowTips) {
                this.mPointContainerLp.setMargins(this.mClipChildrenLeftMargin, 0, this.mClipChildrenRightMargin, 0);
            } else {
                this.mPointContainerLp.setMargins(0, 0, 0, 0);
            }
        }
        addView(relativeLayout, this.mPointContainerLp);
        this.mPointRealContainerLp = new RelativeLayout.LayoutParams(-2, -2);
        if (this.mIsNumberIndicator) {
            TextView textView = new TextView(getContext());
            this.mNumberIndicatorTv = textView;
            textView.setId(R.id.xbanner_pointId);
            this.mNumberIndicatorTv.setGravity(17);
            this.mNumberIndicatorTv.setSingleLine(true);
            this.mNumberIndicatorTv.setEllipsize(TextUtils.TruncateAt.END);
            this.mNumberIndicatorTv.setTextColor(this.mTipTextColor);
            this.mNumberIndicatorTv.setTextSize(0, this.mTipTextSize);
            this.mNumberIndicatorTv.setVisibility(4);
            if (this.mNumberIndicatorBackground != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    this.mNumberIndicatorTv.setBackground(this.mNumberIndicatorBackground);
                } else {
                    this.mNumberIndicatorTv.setBackgroundDrawable(this.mNumberIndicatorBackground);
                }
            }
            relativeLayout.addView(this.mNumberIndicatorTv, this.mPointRealContainerLp);
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.mPointRealContainerLl = linearLayout;
            linearLayout.setOrientation(0);
            this.mPointRealContainerLl.setId(R.id.xbanner_pointId);
            relativeLayout.addView(this.mPointRealContainerLl, this.mPointRealContainerLp);
        }
        LinearLayout linearLayout2 = this.mPointRealContainerLl;
        if (linearLayout2 != null) {
            if (this.mPointsIsVisible) {
                linearLayout2.setVisibility(0);
            } else {
                linearLayout2.setVisibility(8);
            }
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        if (this.mIsShowTips) {
            TextView textView2 = new TextView(getContext());
            this.mTipTv = textView2;
            textView2.setGravity(16);
            this.mTipTv.setSingleLine(true);
            if (this.mIsTipsMarquee) {
                this.mTipTv.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                this.mTipTv.setMarqueeRepeatLimit(3);
                this.mTipTv.setSelected(true);
            } else {
                this.mTipTv.setEllipsize(TextUtils.TruncateAt.END);
            }
            this.mTipTv.setTextColor(this.mTipTextColor);
            this.mTipTv.setTextSize(0, this.mTipTextSize);
            relativeLayout.addView(this.mTipTv, layoutParams2);
        }
        int i3 = this.mPointPosition;
        if (1 == i3) {
            this.mPointRealContainerLp.addRule(14);
            layoutParams2.addRule(0, R.id.xbanner_pointId);
        } else if (i3 == 0) {
            this.mPointRealContainerLp.addRule(9);
            TextView textView3 = this.mTipTv;
            if (textView3 != null) {
                textView3.setGravity(21);
            }
            layoutParams2.addRule(1, R.id.xbanner_pointId);
        } else if (2 == i3) {
            this.mPointRealContainerLp.addRule(11);
            layoutParams2.addRule(0, R.id.xbanner_pointId);
        }
        setBannerPlaceholderDrawable();
    }

    private void setBannerPlaceholderDrawable() {
        if (this.mPlaceholderDrawableResId != -1) {
            this.mPlaceholderBitmap = BitmapFactory.decodeResource(getResources(), this.mPlaceholderDrawableResId);
        }
        if (this.mPlaceholderBitmap == null || this.mPlaceholderImg != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.mPlaceholderImg = imageView;
        imageView.setScaleType(this.mScaleType);
        this.mPlaceholderImg.setImageBitmap(this.mPlaceholderBitmap);
        addView(this.mPlaceholderImg, new RelativeLayout.LayoutParams(-1, -1));
    }

    private void removeBannerPlaceHolderDrawable() {
        ImageView imageView = this.mPlaceholderImg;
        if (imageView == null || !equals(imageView.getParent())) {
            return;
        }
        removeView(this.mPlaceholderImg);
        this.mPlaceholderImg = null;
    }

    @Deprecated
    public void setData(int i, List<?> list, List<String> list2) {
        if (list == null) {
            list = new ArrayList<>();
        }
        boolean z = false;
        if (list.isEmpty()) {
            this.mIsAutoPlay = false;
            this.mIsClipChildrenMode = false;
        }
        if (!this.mIsClipChildrenModeLessThree && list.size() < 3) {
            this.mIsClipChildrenMode = false;
        }
        this.layoutResId = i;
        this.mData = list;
        this.mTipData = list2;
        if (list.size() == 1) {
            z = true;
        }
        this.mIsOneImg = z;
        initPoints();
        initViewPager();
        if (!list.isEmpty()) {
            removeBannerPlaceHolderDrawable();
        } else {
            setBannerPlaceholderDrawable();
        }
    }

    @Deprecated
    public void setData(List<?> list, List<String> list2) {
        setData(R.layout.xbanner_item_image, list, list2);
    }

    public void setBannerData(int i, List<? extends BaseBannerInfo> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        boolean z = false;
        if (list.isEmpty()) {
            this.mIsAutoPlay = false;
            this.mIsClipChildrenMode = false;
        }
        if (!this.mIsClipChildrenModeLessThree && list.size() < 3) {
            this.mIsClipChildrenMode = false;
        }
        this.layoutResId = i;
        this.mData = list;
        if (list.size() == 1) {
            z = true;
        }
        this.mIsOneImg = z;
        initPoints();
        initViewPager();
        if (!list.isEmpty()) {
            removeBannerPlaceHolderDrawable();
        } else {
            setBannerPlaceholderDrawable();
        }
    }

    public void setBannerData(List<? extends BaseBannerInfo> list, HolderCreator holderCreator) {
        this.holderCreator = holderCreator;
        if (list == null) {
            list = new ArrayList<>();
        }
        boolean z = false;
        if (list.isEmpty()) {
            this.mIsAutoPlay = false;
            this.mIsClipChildrenMode = false;
        }
        if (!this.mIsClipChildrenModeLessThree && list.size() < 3) {
            this.mIsClipChildrenMode = false;
        }
        this.mData = list;
        if (list.size() == 1) {
            z = true;
        }
        this.mIsOneImg = z;
        initPoints();
        initViewPager();
        if (!list.isEmpty()) {
            removeBannerPlaceHolderDrawable();
        } else {
            setBannerPlaceholderDrawable();
        }
    }

    public void setBannerData(List<? extends BaseBannerInfo> list) {
        setBannerData(R.layout.xbanner_item_image, list);
    }

    public void setPointsIsVisible(boolean z) {
        LinearLayout linearLayout = this.mPointRealContainerLl;
        if (linearLayout != null) {
            if (z) {
                linearLayout.setVisibility(0);
            } else {
                linearLayout.setVisibility(8);
            }
        }
    }

    public void setPointPosition(int i) {
        if (1 == i) {
            this.mPointRealContainerLp.addRule(14);
        } else if (i == 0) {
            this.mPointRealContainerLp.addRule(9);
        } else if (2 != i) {
        } else {
            this.mPointRealContainerLp.addRule(11);
        }
    }

    public void setPointContainerPosition(int i) {
        if (12 == i) {
            this.mPointContainerLp.addRule(12);
        } else if (10 != i) {
        } else {
            this.mPointContainerLp.addRule(10);
        }
    }

    private void initViewPager() {
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null && equals(xBannerViewPager.getParent())) {
            removeView(this.mViewPager);
            this.mViewPager = null;
        }
        this.currentPos = 0;
        XBannerViewPager xBannerViewPager2 = new XBannerViewPager(getContext());
        this.mViewPager = xBannerViewPager2;
        xBannerViewPager2.setAdapter(new XBannerPageAdapter());
        this.mViewPager.clearOnPageChangeListeners();
        this.mViewPager.addOnPageChangeListener(this);
        this.mViewPager.setOverScrollMode(this.mSlideScrollMode);
        this.mViewPager.setIsAllowUserScroll(this.mIsAllowUserScroll);
        this.mViewPager.setPageTransformer(true, BasePageTransformer.getPageTransformer(this.mTransformer));
        setPageChangeDuration(this.mPageChangeDuration);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, this.mBannerBottomMargin);
        if (this.mIsClipChildrenMode) {
            setClipChildren(false);
            this.mViewPager.setClipToPadding(false);
            this.mViewPager.setOffscreenPageLimit(2);
            this.mViewPager.setClipChildren(false);
            this.mViewPager.setPadding(this.mClipChildrenLeftMargin, this.mClipChildrenTopBottomMargin, this.mClipChildrenRightMargin, this.mBannerBottomMargin);
            this.mViewPager.setOverlapStyle(this.overlapStyle);
            this.mViewPager.setPageMargin(this.overlapStyle ? -this.mViewPagerMargin : this.mViewPagerMargin);
        }
        addView(this.mViewPager, 0, layoutParams);
        if (this.mIsAutoPlay && getRealCount() != 0) {
            int realCount = 1073741823 - (1073741823 % getRealCount());
            this.currentPos = realCount;
            this.mViewPager.setCurrentItem(realCount);
            this.mViewPager.setAutoPlayDelegate(this);
            startAutoPlay();
            return;
        }
        if (this.mIsHandLoop && getRealCount() != 0) {
            int realCount2 = 1073741823 - (1073741823 % getRealCount());
            this.currentPos = realCount2;
            this.mViewPager.setCurrentItem(realCount2);
        }
        switchToPoint(0);
    }

    public int getRealCount() {
        List<?> list = this.mData;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public XBannerViewPager getViewPager() {
        return this.mViewPager;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        List<String> list;
        List<?> list2;
        this.mPageScrollPosition = i;
        this.mPageScrollPositionOffset = f;
        if (this.mTipTv == null || (list2 = this.mData) == null || list2.size() == 0 || !(this.mData.get(0) instanceof BaseBannerInfo)) {
            if (this.mTipTv != null && (list = this.mTipData) != null && !list.isEmpty()) {
                if (f > 0.5d) {
                    this.mTipTv.setText(this.mTipData.get(getRealPosition(i + 1)));
                    this.mTipTv.setAlpha(f);
                } else {
                    this.mTipTv.setText(this.mTipData.get(getRealPosition(i)));
                    this.mTipTv.setAlpha(1.0f - f);
                }
            }
        } else if (f > 0.5d) {
            this.mTipTv.setText(((BaseBannerInfo) this.mData.get(getRealPosition(i + 1))).getXBannerTitle());
            this.mTipTv.setAlpha(f);
        } else {
            this.mTipTv.setText(((BaseBannerInfo) this.mData.get(getRealPosition(i))).getXBannerTitle());
            this.mTipTv.setAlpha(1.0f - f);
        }
        if (this.mOnPageChangeListener == null || getRealCount() == 0) {
            return;
        }
        this.mOnPageChangeListener.onPageScrolled(i % getRealCount(), f, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        if (getRealCount() == 0) {
            return;
        }
        int realPosition = getRealPosition(i);
        this.currentPos = realPosition;
        switchToPoint(realPosition);
        ViewPager.OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener == null) {
            return;
        }
        onPageChangeListener.onPageSelected(this.currentPos);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
    }

    @Override // com.stx.xhb.androidx.XBannerViewPager.AutoPlayDelegate
    public void handleAutoPlayActionUpOrCancel(float f) {
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null) {
            if (this.mPageScrollPosition < xBannerViewPager.getCurrentItem()) {
                if (f > 400.0f || (this.mPageScrollPositionOffset < 0.7f && f > -400.0f)) {
                    this.mViewPager.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
                } else {
                    this.mViewPager.setBannerCurrentItemInternal(this.mPageScrollPosition + 1, true);
                }
            } else if (this.mPageScrollPosition == this.mViewPager.getCurrentItem()) {
                if (f < -400.0f || (this.mPageScrollPositionOffset > 0.3f && f < 400.0f)) {
                    this.mViewPager.setBannerCurrentItemInternal(this.mPageScrollPosition + 1, true);
                } else {
                    this.mViewPager.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
                }
            } else if (this.mIsClipChildrenMode) {
                setBannerCurrentItem(getRealPosition(this.mPageScrollPosition), true);
            } else {
                this.mViewPager.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRealPosition(int i) {
        return i % getRealCount();
    }

    private void initPoints() {
        LinearLayout linearLayout = this.mPointRealContainerLl;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            if (getRealCount() > 0 && (this.mIsShowIndicatorOnlyOne || !this.mIsOneImg)) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 16;
                int i = this.mPointLeftRightPadding;
                int i2 = this.mPointTopBottomPadding;
                layoutParams.setMargins(i, i2, i, i2);
                for (int i3 = 0; i3 < getRealCount(); i3++) {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setLayoutParams(layoutParams);
                    int i4 = this.mPointNormal;
                    if (i4 != 0 && this.mPointSelected != 0) {
                        imageView.setImageResource(i4);
                    }
                    this.mPointRealContainerLl.addView(imageView);
                }
            }
        }
        if (this.mNumberIndicatorTv != null) {
            if (getRealCount() > 0 && (this.mIsShowIndicatorOnlyOne || !this.mIsOneImg)) {
                this.mNumberIndicatorTv.setVisibility(0);
            } else {
                this.mNumberIndicatorTv.setVisibility(8);
            }
        }
    }

    private void switchToPoint(int i) {
        List<String> list;
        List<?> list2;
        if ((this.mPointRealContainerLl != null) & (this.mData != null)) {
            for (int i2 = 0; i2 < this.mPointRealContainerLl.getChildCount(); i2++) {
                if (i2 == i) {
                    ((ImageView) this.mPointRealContainerLl.getChildAt(i2)).setImageResource(this.mPointSelected);
                } else {
                    ((ImageView) this.mPointRealContainerLl.getChildAt(i2)).setImageResource(this.mPointNormal);
                }
                this.mPointRealContainerLl.getChildAt(i2).requestLayout();
            }
        }
        if (this.mTipTv != null && (list2 = this.mData) != null && list2.size() != 0 && (this.mData.get(0) instanceof BaseBannerInfo)) {
            this.mTipTv.setText(((BaseBannerInfo) this.mData.get(i)).getXBannerTitle());
        } else if (this.mTipTv != null && (list = this.mTipData) != null && !list.isEmpty()) {
            this.mTipTv.setText(this.mTipData.get(i));
        }
        TextView textView = this.mNumberIndicatorTv;
        if (textView == null || this.mData == null) {
            return;
        }
        if (!this.mIsShowIndicatorOnlyOne && this.mIsOneImg) {
            return;
        }
        textView.setText(String.valueOf((i + 1) + "/" + this.mData.size()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
        if (r0 != 4) goto L19;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mViewPager != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                float rawX = motionEvent.getRawX();
                int left = this.mViewPager.getLeft();
                if (rawX >= left && rawX < XBannerUtils.getScreenWidth(getContext()) - left) {
                    stopAutoPlay();
                }
            } else if (action == 1) {
                startAutoPlay();
            } else {
                if (action == 3) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                startAutoPlay();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void startAutoPlay() {
        stopAutoPlay();
        if (this.mIsAutoPlay) {
            postDelayed(this.mAutoSwitchTask, this.mAutoPlayTime);
        }
    }

    public void stopAutoPlay() {
        AutoSwitchTask autoSwitchTask = this.mAutoSwitchTask;
        if (autoSwitchTask != null) {
            removeCallbacks(autoSwitchTask);
        }
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.mOnPageChangeListener = onPageChangeListener;
    }

    public void setSlideScrollMode(int i) {
        this.mSlideScrollMode = i;
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null) {
            xBannerViewPager.setOverScrollMode(i);
        }
    }

    public void setAllowUserScrollable(boolean z) {
        this.mIsAllowUserScroll = z;
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null) {
            xBannerViewPager.setIsAllowUserScroll(z);
        }
    }

    public void setAutoPlayAble(boolean z) {
        this.mIsAutoPlay = z;
        stopAutoPlay();
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager == null || xBannerViewPager.getAdapter() == null) {
            return;
        }
        this.mViewPager.getAdapter().notifyDataSetChanged();
    }

    public void setAutoPlayTime(int i) {
        this.mAutoPlayTime = i;
    }

    public void setPageTransformer(Transformer transformer) {
        this.mTransformer = transformer;
        if (this.mViewPager == null || transformer == null) {
            return;
        }
        initViewPager();
    }

    public void setViewPagerMargin(int i) {
        this.mViewPagerMargin = i;
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null) {
            xBannerViewPager.setPageMargin(XBannerUtils.dp2px(getContext(), i));
        }
    }

    public void setCustomPageTransformer(ViewPager.PageTransformer pageTransformer) {
        XBannerViewPager xBannerViewPager;
        if (pageTransformer == null || (xBannerViewPager = this.mViewPager) == null) {
            return;
        }
        xBannerViewPager.setPageTransformer(true, pageTransformer);
    }

    public void setPageChangeDuration(int i) {
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null) {
            xBannerViewPager.setScrollDuration(i);
        }
    }

    public void setHandLoop(boolean z) {
        this.mIsHandLoop = z;
    }

    public void setIsClipChildrenMode(boolean z) {
        this.mIsClipChildrenMode = z;
    }

    public void setShowIndicatorOnlyOne(boolean z) {
        this.mIsShowIndicatorOnlyOne = z;
    }

    public int getBannerCurrentItem() {
        List<?> list;
        if (this.mViewPager == null || (list = this.mData) == null || list.size() == 0) {
            return -1;
        }
        return this.mViewPager.getCurrentItem() % getRealCount();
    }

    public void setBannerCurrentItem(int i) {
        setBannerCurrentItem(i, false);
    }

    public void setBannerCurrentItem(int i, boolean z) {
        if (this.mViewPager == null || this.mData == null) {
            return;
        }
        if (i > getRealCount() - 1) {
            return;
        }
        if (this.mIsAutoPlay || this.mIsHandLoop) {
            int currentItem = this.mViewPager.getCurrentItem();
            int realPosition = i - getRealPosition(currentItem);
            if (realPosition < 0) {
                for (int i2 = -1; i2 >= realPosition; i2--) {
                    this.mViewPager.setCurrentItem(currentItem + i2, z);
                }
            } else if (realPosition > 0) {
                for (int i3 = 1; i3 <= realPosition; i3++) {
                    this.mViewPager.setCurrentItem(currentItem + i3, z);
                }
            }
            startAutoPlay();
            return;
        }
        this.mViewPager.setCurrentItem(i, z);
    }

    public void setCanClickSide(boolean z) {
        this.isCanClickSide = z;
    }

    public void setBannerPlaceholderImg(int i, ImageView.ScaleType scaleType) {
        this.mScaleType = scaleType;
        this.mPlaceholderDrawableResId = i;
        setBannerPlaceholderDrawable();
    }

    public void setBannerPlaceholderImg(Bitmap bitmap, ImageView.ScaleType scaleType) {
        this.mScaleType = scaleType;
        this.mPlaceholderBitmap = bitmap;
        setBannerPlaceholderDrawable();
    }

    public void setOverlapStyle(boolean z) {
        this.overlapStyle = z;
        if (z) {
            this.mTransformer = Transformer.OverLap;
        }
    }

    public void setClipChildrenLeftRightMargin(int i, int i2) {
        this.mClipChildrenLeftMargin = i;
        this.mClipChildrenRightMargin = i2;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            startAutoPlay();
        } else if (8 != i && 4 != i) {
        } else {
            onInvisibleToUser();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        onInvisibleToUser();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAutoPlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes6.dex */
    public static class AutoSwitchTask implements Runnable {
        private final WeakReference<XBanner> mXBanner;

        private AutoSwitchTask(XBanner xBanner) {
            this.mXBanner = new WeakReference<>(xBanner);
        }

        @Override // java.lang.Runnable
        public void run() {
            XBanner xBanner = this.mXBanner.get();
            if (xBanner != null) {
                if (xBanner.mViewPager != null) {
                    xBanner.mViewPager.setCurrentItem(xBanner.mViewPager.getCurrentItem() + 1);
                }
                xBanner.startAutoPlay();
            }
        }
    }

    private void onInvisibleToUser() {
        stopAutoPlay();
        if (!this.mIsFirstInvisible && this.mIsAutoPlay && this.mViewPager != null && getRealCount() > 0 && this.mPageScrollPositionOffset != 0.0f) {
            XBannerViewPager xBannerViewPager = this.mViewPager;
            xBannerViewPager.setCurrentItem(xBannerViewPager.getCurrentItem() - 1, false);
            XBannerViewPager xBannerViewPager2 = this.mViewPager;
            xBannerViewPager2.setCurrentItem(xBannerViewPager2.getCurrentItem() + 1, false);
        }
        this.mIsFirstInvisible = false;
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes6.dex */
    public class XBannerPageAdapter extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        private XBannerPageAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            if (!XBanner.this.mIsAutoPlay && !XBanner.this.mIsHandLoop) {
                return XBanner.this.getRealCount();
            }
            return Integer.MAX_VALUE;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View view;
            final int realPosition = XBanner.this.getRealPosition(i);
            if (XBanner.this.holderCreator == null) {
                view = LayoutInflater.from(XBanner.this.getContext()).inflate(XBanner.this.layoutResId, viewGroup, false);
                if (XBanner.this.mOnItemClickListener != null && !XBanner.this.mData.isEmpty()) {
                    view.setOnClickListener(new OnDoubleClickListener() { // from class: com.stx.xhb.androidx.XBanner.XBannerPageAdapter.1
                        @Override // com.stx.xhb.androidx.listener.OnDoubleClickListener
                        public void onNoDoubleClick(View view2) {
                            if (XBanner.this.isCanClickSide) {
                                XBanner.this.setBannerCurrentItem(realPosition, true);
                            }
                            XBanner.this.mOnItemClickListener.onItemClick(XBanner.this, XBanner.this.mData.get(realPosition), view2, realPosition);
                        }
                    });
                }
                if (XBanner.this.mAdapter != null && !XBanner.this.mData.isEmpty()) {
                    XBannerAdapter xBannerAdapter = XBanner.this.mAdapter;
                    XBanner xBanner = XBanner.this;
                    xBannerAdapter.loadBanner(xBanner, xBanner.mData.get(realPosition), view, realPosition);
                }
            } else {
                view = XBanner.this.getView(viewGroup, realPosition);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void finishUpdate(ViewGroup viewGroup) {
            super.finishUpdate(viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getView(ViewGroup viewGroup, int i) {
        HolderCreator holderCreator = this.holderCreator;
        ViewHolder createViewHolder = holderCreator.createViewHolder(holderCreator.getViewType(i));
        Objects.requireNonNull(createViewHolder, "Can not return a null holder");
        return createView(createViewHolder, i, viewGroup);
    }

    private View createView(ViewHolder viewHolder, int i, ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(viewHolder.getLayoutId(), viewGroup, false);
        List<?> list = this.mData;
        if (list != null && list.size() > 0) {
            setViewListener(inflate, i);
            viewHolder.onBind(inflate, this.mData.get(i), i);
        }
        return inflate;
    }

    private void setViewListener(View view, final int i) {
        if (view != null) {
            view.setOnClickListener(new OnDoubleClickListener() { // from class: com.stx.xhb.androidx.XBanner.1
                @Override // com.stx.xhb.androidx.listener.OnDoubleClickListener
                public void onNoDoubleClick(View view2) {
                    if (XBanner.this.mOnItemClickListener != null) {
                        OnItemClickListener onItemClickListener = XBanner.this.mOnItemClickListener;
                        XBanner xBanner = XBanner.this;
                        onItemClickListener.onItemClick(xBanner, xBanner.mData.get(i), view2, i);
                    }
                }
            });
        }
    }
}
