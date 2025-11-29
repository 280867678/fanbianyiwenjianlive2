package com.ms.banner;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager.PageTransformer;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.ms.banner.holder.BannerViewHolder;
import com.ms.banner.listener.OnBannerClickListener;
import com.ms.banner.view.ArcShapeView;
import com.ms.banner.view.BannerViewPager;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Banner extends FrameLayout implements OnPageChangeListener {
    private static final int NUM = 5000;
    private BannerPagerAdapter adapter;
    private int bannerBackgroundImage;
    private ImageView bannerDefaultImage;
    private int bannerStyle;
    private TextView bannerTitle;
    private Context context;
    private int count;
    private BannerViewHolder creator;
    private int currentItem;
    private int delayTime;
    private int gravity;
    private WeakHandler handler;
    private LinearLayout indicator;
    private List<ImageView> indicatorImages;
    private LinearLayout indicatorInside;
    private int indicatorSize;
    private boolean isAutoPlay;
    private boolean isLoop;
    private boolean isPrepare;
    private boolean isScroll;
    private boolean isStart;
    private int lastPosition;
    private OnBannerClickListener listener;
    private int mArcDirection;
    private int mArcEndColor;
    private int mArcHeight;
    private int mArcStartColor;
    private int mCurrentPage;
    private List mDatas;
    private int mIndicatorHeight;
    private int mIndicatorMargin;
    private int mIndicatorPadding;
    private Drawable mIndicatorSelectedDrawable;
    private int mIndicatorSelectedResId;
    private Drawable mIndicatorUnselectedDrawable;
    private int mIndicatorUnselectedResId;
    private int mIndicatorWidth;
    private OnPageChangeListener mOnPageChangeListener;
    private int mPageLeftMargin;
    private int mPageRightMargin;
    private TextView numIndicator;
    private TextView numIndicatorInside;
    private int scrollTime;
    private final Runnable task;
    private int titleBackground;
    private int titleHeight;
    private int titleTextColor;
    private int titleTextSize;
    private LinearLayout titleView;
    private List<String> titles;
    private BannerViewPager viewPager;

    private class BannerPagerAdapter extends PagerAdapter {
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        private BannerPagerAdapter() {
        }

        public int getCount() {
            if (Banner.this.mDatas.size() == 1) {
                return Banner.this.mDatas.size();
            }
            if (Banner.this.mDatas.size() < 1) {
                return 0;
            }
            if (Banner.this.isLoop) {
                return 5000;
            }
            return Banner.this.mDatas.size();
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            if (Banner.this.creator != null) {
                View createView = Banner.this.creator.createView(viewGroup.getContext(), Banner.this.toRealPosition(i), Banner.this.mDatas.get(Banner.this.toRealPosition(i)));
                viewGroup.addView(createView);
                if (Banner.this.listener != null) {
                    createView.setOnClickListener(new Banner$BannerPagerAdapter$1(this, i));
                }
                return createView;
            }
            throw new RuntimeException("[Banner] --> The layout is not specified,please set holder");
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }
    }

    public Banner(Context context) {
        this(context, null);
    }

    public Banner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Banner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIndicatorPadding = 5;
        this.mIndicatorMargin = 10;
        this.bannerStyle = 1;
        this.delayTime = 2000;
        this.scrollTime = 800;
        this.isAutoPlay = true;
        this.isStart = false;
        this.isPrepare = false;
        this.isScroll = true;
        this.isLoop = true;
        this.mIndicatorSelectedResId = R.drawable.gray_radius;
        this.mIndicatorUnselectedResId = R.drawable.white_radius;
        this.count = 0;
        this.currentItem = -1;
        this.mCurrentPage = 0;
        this.gravity = -1;
        this.handler = new WeakHandler();
        this.task = new Banner$1(this);
        this.context = context;
        this.titles = new ArrayList();
        this.mDatas = new ArrayList();
        this.indicatorImages = new ArrayList();
        this.indicatorSize = context.getResources().getDisplayMetrics().widthPixels / 80;
        initView(context, attributeSet);
    }

    private void initView(Context context, AttributeSet attributeSet) {
        handleTypedArray(context, attributeSet);
        context = LayoutInflater.from(context).inflate(R.layout.banner, this, true);
        this.bannerDefaultImage = (ImageView) context.findViewById(R.id.bannerDefaultImage);
        ArcShapeView arcShapeView = (ArcShapeView) context.findViewById(R.id.bannerArcView);
        if (this.mArcHeight <= 0) {
            arcShapeView.setVisibility(8);
        } else {
            arcShapeView.setVisibility(0);
            arcShapeView.setArcHeight(this.mArcHeight);
            arcShapeView.setBackground(this.mArcStartColor, this.mArcEndColor);
            arcShapeView.setDirection(this.mArcDirection);
        }
        this.viewPager = (BannerViewPager) context.findViewById(R.id.bannerViewPager);
        attributeSet = new LayoutParams(-1, -1);
        attributeSet.leftMargin = this.mPageLeftMargin;
        attributeSet.rightMargin = this.mPageRightMargin;
        this.viewPager.setLayoutParams(attributeSet);
        this.titleView = (LinearLayout) context.findViewById(R.id.titleView);
        this.indicator = (LinearLayout) context.findViewById(R.id.circleIndicator);
        attributeSet = new LayoutParams(-1, -2);
        attributeSet.bottomMargin = this.mIndicatorMargin;
        this.indicator.setLayoutParams(attributeSet);
        this.indicatorInside = (LinearLayout) context.findViewById(R.id.indicatorInside);
        this.bannerTitle = (TextView) context.findViewById(R.id.bannerTitle);
        this.numIndicator = (TextView) context.findViewById(R.id.numIndicator);
        this.numIndicatorInside = (TextView) context.findViewById(R.id.numIndicatorInside);
        this.bannerDefaultImage.setImageResource(this.bannerBackgroundImage);
        initViewPagerScroll();
    }

    private void handleTypedArray(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            context = context.obtainStyledAttributes(attributeSet, R.styleable.Banner);
            this.mIndicatorWidth = context.getDimensionPixelSize(R.styleable.Banner_indicator_width, this.indicatorSize);
            this.mIndicatorHeight = context.getDimensionPixelSize(R.styleable.Banner_indicator_height, this.indicatorSize);
            this.mIndicatorPadding = context.getDimensionPixelSize(R.styleable.Banner_indicator_padding, 5);
            this.mIndicatorMargin = context.getDimensionPixelSize(R.styleable.Banner_indicator_margin, 10);
            this.mIndicatorSelectedResId = context.getResourceId(R.styleable.Banner_indicator_drawable_selected, R.drawable.gray_radius);
            this.mIndicatorUnselectedResId = context.getResourceId(R.styleable.Banner_indicator_drawable_unselected, R.drawable.white_radius);
            this.delayTime = context.getInt(R.styleable.Banner_delay_time, 2000);
            this.scrollTime = context.getInt(R.styleable.Banner_scroll_time, 800);
            this.isAutoPlay = context.getBoolean(R.styleable.Banner_is_auto_play, true);
            this.isLoop = context.getBoolean(R.styleable.Banner_is_loop, true);
            this.titleBackground = context.getColor(R.styleable.Banner_title_background, -1);
            this.titleHeight = context.getDimensionPixelSize(R.styleable.Banner_title_height, -1);
            this.titleTextColor = context.getColor(R.styleable.Banner_title_textcolor, -1);
            this.titleTextSize = context.getDimensionPixelSize(R.styleable.Banner_title_textsize, -1);
            this.bannerBackgroundImage = context.getResourceId(R.styleable.Banner_banner_default_image, R.drawable.no_banner);
            this.mPageLeftMargin = context.getDimensionPixelSize(R.styleable.Banner_page_left_margin, 0);
            this.mPageRightMargin = context.getDimensionPixelSize(R.styleable.Banner_page_right_margin, 0);
            this.mArcHeight = context.getDimensionPixelSize(R.styleable.Banner_arc_height, 0);
            this.mArcStartColor = context.getColor(R.styleable.Banner_arc_start_color, -1);
            this.mArcEndColor = context.getColor(R.styleable.Banner_arc_end_color, -1);
            this.mArcDirection = context.getInt(R.styleable.Banner_arc_direction, 0);
            context.recycle();
        }
    }

    private void initViewPagerScroll() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            BannerScroller bannerScroller = new BannerScroller(this.viewPager.getContext());
            bannerScroller.setDuration(this.scrollTime);
            declaredField.set(this.viewPager, bannerScroller);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Banner setAutoPlay(boolean z) {
        this.isAutoPlay = z;
        return this;
    }

    public Banner setLoop(boolean z) {
        this.isLoop = z;
        return this;
    }

    public Banner setDelayTime(int i) {
        this.delayTime = i;
        return this;
    }

    public Banner setIndicatorGravity(int i) {
        if (i == 5) {
            this.gravity = 19;
        } else if (i == 6) {
            this.gravity = 17;
        } else if (i == 7) {
            this.gravity = 21;
        }
        return this;
    }

    public Banner setBannerAnimation(Class<? extends PageTransformer> cls) {
        try {
            this.viewPager.setPageTransformer(true, (PageTransformer) cls.newInstance());
        } catch (Class<? extends PageTransformer> cls2) {
            cls2.printStackTrace();
        }
        return this;
    }

    public Banner setOffscreenPageLimit(int i) {
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            viewPager.setOffscreenPageLimit(i);
        }
        return this;
    }

    public Banner setPageTransformer(boolean z, PageTransformer pageTransformer) {
        this.viewPager.setPageTransformer(z, pageTransformer);
        return this;
    }

    public Banner setBannerTitles(List<String> list) {
        this.titles = list;
        return this;
    }

    public Banner setBannerStyle(int i) {
        this.bannerStyle = i;
        return this;
    }

    public Banner setViewPagerIsScroll(boolean z) {
        this.isScroll = z;
        return this;
    }

    public Banner setCurrentPage(@IntRange(from = 0) int i) {
        this.mCurrentPage = i;
        return this;
    }

    public Banner setPages(List<?> list, BannerViewHolder bannerViewHolder) {
        this.mDatas.clear();
        this.mDatas.addAll(list);
        this.creator = bannerViewHolder;
        this.count = list.size();
        return this;
    }

    public void update(List<?> list, List<String> list2) {
        if (!(list == null || list2 == null)) {
            if (list.size() == list2.size()) {
                this.titles.clear();
                this.titles.addAll(list2);
                update(list);
                return;
            }
        }
        update(null);
    }

    public void update(List<?> list) {
        if (list == null) {
            list = new ArrayList();
        }
        this.mDatas.clear();
        this.indicatorImages.clear();
        if (list.size() == 0) {
            this.bannerDefaultImage.setVisibility(0);
            this.count = 0;
            list = this.adapter;
            if (list != null) {
                list.notifyDataSetChanged();
                return;
            }
            return;
        }
        this.mDatas.addAll(list);
        this.count = this.mDatas.size();
        setOffscreenPageLimit(list.size());
        start();
    }

    public void updateBannerStyle(int i) {
        this.indicator.setVisibility(8);
        this.numIndicator.setVisibility(8);
        this.numIndicatorInside.setVisibility(8);
        this.indicatorInside.setVisibility(8);
        this.bannerTitle.setVisibility(8);
        this.titleView.setVisibility(8);
        this.bannerStyle = i;
        start();
    }

    public Banner start() {
        if (this.count > 0) {
            setStyleUI();
            setImageList();
            setData();
        } else {
            this.bannerDefaultImage.setVisibility(0);
        }
        this.isPrepare = true;
        return this;
    }

    public boolean isPrepare() {
        return this.isPrepare;
    }

    public boolean isStart() {
        return this.isStart;
    }

    public Banner setIndicatorRes(int i, int i2) {
        if (i < 0) {
            throw new RuntimeException("[Banner] --> The select res is not exist");
        } else if (i2 >= 0) {
            this.mIndicatorSelectedResId = i;
            this.mIndicatorUnselectedResId = i2;
            return this;
        } else {
            throw new RuntimeException("[Banner] --> The unSelect res is not exist");
        }
    }

    public Banner setIndicatorRes(Drawable drawable, Drawable drawable2) {
        if (drawable == null || drawable2 == null) {
            throw new RuntimeException("[Banner] --> The Drawable res is null");
        }
        this.mIndicatorSelectedDrawable = drawable;
        this.mIndicatorUnselectedDrawable = drawable2;
        return this;
    }

    private void setStyleUI() {
        int i = this.count > 1 ? 0 : 8;
        switch (this.bannerStyle) {
            case 1:
                this.indicator.setVisibility(i);
                return;
            case 2:
                this.numIndicator.setVisibility(i);
                return;
            case 3:
                this.numIndicatorInside.setVisibility(i);
                setTitleStyleUI();
                return;
            case 4:
                this.indicator.setVisibility(i);
                setTitleStyleUI();
                return;
            case 5:
                this.indicatorInside.setVisibility(i);
                setTitleStyleUI();
                return;
            case 6:
                this.indicator.setVisibility(i);
                return;
            default:
                return;
        }
    }

    private void setTitleStyleUI() {
        if (this.titles.size() == this.mDatas.size()) {
            int i = this.titleBackground;
            if (i != -1) {
                this.titleView.setBackgroundColor(i);
            }
            i = this.titleHeight;
            if (i != -1) {
                this.titleView.setLayoutParams(new LayoutParams(-1, i));
            }
            i = this.titleTextColor;
            if (i != -1) {
                this.bannerTitle.setTextColor(i);
            }
            i = this.titleTextSize;
            if (i != -1) {
                this.bannerTitle.setTextSize(0, (float) i);
            }
            List list = this.titles;
            if (list != null && list.size() > 0) {
                this.bannerTitle.setText((CharSequence) this.titles.get(0));
                this.bannerTitle.setVisibility(0);
                this.titleView.setVisibility(0);
                return;
            }
            return;
        }
        throw new RuntimeException("[Banner] --> The number of titles and images is different");
    }

    private void setImageList() {
        this.bannerDefaultImage.setVisibility(8);
        int i = this.bannerStyle;
        if (!(i == 1 || i == 4 || i == 5)) {
            if (i != 6) {
                String str = "1/";
                TextView textView;
                StringBuilder stringBuilder;
                if (i == 3) {
                    textView = this.numIndicatorInside;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(this.count);
                    textView.setText(stringBuilder.toString());
                    return;
                } else if (i == 2) {
                    textView = this.numIndicator;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(this.count);
                    textView.setText(stringBuilder.toString());
                    return;
                } else {
                    return;
                }
            }
        }
        createIndicator();
    }

    private void createIndicator() {
        int i;
        this.indicatorImages.clear();
        this.indicator.removeAllViews();
        this.indicatorInside.removeAllViews();
        for (i = 0; i < this.count; i++) {
            View imageView = new ImageView(this.context);
            imageView.setScaleType(ScaleType.CENTER_CROP);
            ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.mIndicatorWidth, this.mIndicatorHeight);
            int i2 = this.mIndicatorPadding;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
            ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            int i3 = this.mIndicatorPadding;
            layoutParams2.leftMargin = i3;
            layoutParams2.rightMargin = i3;
            Drawable drawable;
            if (i == 0) {
                drawable = this.mIndicatorSelectedDrawable;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                } else {
                    imageView.setImageResource(this.mIndicatorSelectedResId);
                }
            } else {
                drawable = this.mIndicatorUnselectedDrawable;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                } else {
                    imageView.setImageResource(this.mIndicatorUnselectedResId);
                }
            }
            this.indicatorImages.add(imageView);
            i3 = this.bannerStyle;
            if (i3 != 1) {
                if (i3 != 4) {
                    if (i3 == 5) {
                        this.indicatorInside.addView(imageView, layoutParams);
                    } else if (i3 == 6) {
                        this.indicator.addView(imageView, layoutParams2);
                    }
                }
            }
            this.indicator.addView(imageView, layoutParams);
        }
        i = this.gravity;
        if (i != -1) {
            this.indicator.setGravity(i);
        }
    }

    public int dip2px(@NonNull Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void setData() {
        int i;
        if (this.isLoop) {
            i = this.mCurrentPage;
            if (i > 0) {
                int i2 = this.count;
                if (i < i2) {
                    this.currentItem = ((DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS - (DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS % i2)) + 1) + i;
                    this.lastPosition = 1;
                }
            }
            this.currentItem = (DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS - (DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS % this.count)) + 1;
            this.lastPosition = 1;
        } else {
            i = this.mCurrentPage;
            if (i <= 0 || i >= this.count) {
                this.currentItem = 0;
            } else {
                this.currentItem = i;
            }
            this.lastPosition = 0;
        }
        if (this.adapter == null) {
            this.adapter = new BannerPagerAdapter();
            this.viewPager.addOnPageChangeListener(this);
        }
        this.viewPager.setAdapter(this.adapter);
        this.viewPager.setCurrentItem(this.currentItem);
        if (!this.isScroll || this.count <= 1) {
            this.viewPager.setScrollable(false);
        } else {
            this.viewPager.setScrollable(true);
        }
        startAutoPlay();
    }

    public void startAutoPlay() {
        if (this.isAutoPlay) {
            this.handler.removeCallbacks(this.task);
            this.handler.postDelayed(this.task, (long) this.delayTime);
            this.isStart = true;
        }
    }

    public void stopAutoPlay() {
        if (this.isAutoPlay) {
            this.handler.removeCallbacks(this.task);
            this.isStart = false;
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            float x = motionEvent.getX();
            if (this.mPageLeftMargin == 0) {
                if (this.mPageRightMargin == 0) {
                    stopAutoPlay();
                }
            }
            if (x > ((float) this.mPageLeftMargin) && x < ((float) (getWidth() - this.mPageRightMargin))) {
                stopAutoPlay();
            }
        } else if (action == 1 || action == 3 || action == 4) {
            startAutoPlay();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private int toRealPosition(int i) {
        int i2 = this.count;
        if (i2 <= 0) {
            return 0;
        }
        if (this.isLoop) {
            i = ((i - 1) + i2) % i2;
        } else {
            i = (i + i2) % i2;
        }
        if (i < 0) {
            i += this.count;
        }
        return i;
    }

    public void onPageScrollStateChanged(int i) {
        OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
        if (this.isLoop && i != 0) {
        }
    }

    public void onPageScrolled(int i, float f, int i2) {
        OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(toRealPosition(i), f, i2);
        }
    }

    public void onPageSelected(int i) {
        this.currentItem = i;
        OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(toRealPosition(i));
        }
        int i2 = this.bannerStyle;
        if (i2 == 1 || i2 == 4 || i2 == 5 || i2 == 6) {
            List list;
            int i3;
            int i4;
            if (this.isLoop) {
                if (this.mIndicatorSelectedDrawable == null || this.mIndicatorUnselectedDrawable == null) {
                    list = this.indicatorImages;
                    i3 = this.lastPosition - 1;
                    i4 = this.count;
                    ((ImageView) list.get((i3 + i4) % i4)).setImageResource(this.mIndicatorUnselectedResId);
                    list = this.indicatorImages;
                    i3 = i - 1;
                    i4 = this.count;
                    ((ImageView) list.get((i3 + i4) % i4)).setImageResource(this.mIndicatorSelectedResId);
                } else {
                    list = this.indicatorImages;
                    i3 = this.lastPosition - 1;
                    i4 = this.count;
                    ((ImageView) list.get((i3 + i4) % i4)).setImageDrawable(this.mIndicatorUnselectedDrawable);
                    list = this.indicatorImages;
                    i3 = i - 1;
                    i4 = this.count;
                    ((ImageView) list.get((i3 + i4) % i4)).setImageDrawable(this.mIndicatorSelectedDrawable);
                }
            } else if (this.mIndicatorSelectedDrawable == null || this.mIndicatorUnselectedDrawable == null) {
                list = this.indicatorImages;
                i3 = this.lastPosition;
                i4 = this.count;
                ((ImageView) list.get((i3 + i4) % i4)).setImageResource(this.mIndicatorUnselectedResId);
                list = this.indicatorImages;
                i3 = toRealPosition(i);
                i4 = this.count;
                ((ImageView) list.get((i3 + i4) % i4)).setImageResource(this.mIndicatorSelectedResId);
            } else {
                list = this.indicatorImages;
                i3 = this.lastPosition;
                i4 = this.count;
                ((ImageView) list.get((i3 + i4) % i4)).setImageDrawable(this.mIndicatorUnselectedDrawable);
                list = this.indicatorImages;
                i3 = toRealPosition(i);
                i4 = this.count;
                ((ImageView) list.get((i3 + i4) % i4)).setImageDrawable(this.mIndicatorSelectedDrawable);
            }
            this.lastPosition = i;
        }
        String str = "/";
        TextView textView;
        StringBuilder stringBuilder;
        switch (this.bannerStyle) {
            case 1:
            case 6:
                return;
            case 2:
                textView = this.numIndicator;
                stringBuilder = new StringBuilder();
                stringBuilder.append(toRealPosition(i) + 1);
                stringBuilder.append(str);
                stringBuilder.append(this.count);
                textView.setText(stringBuilder.toString());
                return;
            case 3:
                textView = this.numIndicatorInside;
                stringBuilder = new StringBuilder();
                stringBuilder.append(toRealPosition(i) + 1);
                stringBuilder.append(str);
                stringBuilder.append(this.count);
                textView.setText(stringBuilder.toString());
                this.bannerTitle.setText((CharSequence) this.titles.get(toRealPosition(i)));
                return;
            case 4:
                this.bannerTitle.setText((CharSequence) this.titles.get(toRealPosition(i)));
                return;
            case 5:
                this.bannerTitle.setText((CharSequence) this.titles.get(toRealPosition(i)));
                return;
            default:
                return;
        }
    }

    public Banner setOnBannerClickListener(OnBannerClickListener onBannerClickListener) {
        this.listener = onBannerClickListener;
        return this;
    }

    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.mOnPageChangeListener = onPageChangeListener;
    }

    public void releaseBanner() {
        this.handler.removeCallbacksAndMessages(null);
    }
}
