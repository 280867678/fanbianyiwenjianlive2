package com.p051ms.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.p051ms.banner.holder.BannerViewHolder;
import com.p051ms.banner.listener.OnBannerClickListener;
import com.p051ms.banner.view.ArcShapeView;
import com.p051ms.banner.view.BannerViewPager;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ms.banner.Banner */
/* loaded from: classes8.dex */
public class Banner extends FrameLayout implements ViewPager.OnPageChangeListener {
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
    private ViewPager.OnPageChangeListener mOnPageChangeListener;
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
        this.mIndicatorSelectedResId = C3505R.C3508drawable.gray_radius;
        this.mIndicatorUnselectedResId = C3505R.C3508drawable.white_radius;
        this.count = 0;
        this.currentItem = -1;
        this.mCurrentPage = 0;
        this.gravity = -1;
        this.handler = new WeakHandler();
        this.task = new Runnable() { // from class: com.ms.banner.Banner.1
            @Override // java.lang.Runnable
            public void run() {
                if (Banner.this.count > 1) {
                    Banner banner = Banner.this;
                    banner.currentItem = banner.viewPager.getCurrentItem() + 1;
                    if (Banner.this.isLoop) {
                        if (Banner.this.currentItem == Banner.this.adapter.getCount() - 1) {
                            Banner.this.currentItem = 0;
                            Banner.this.viewPager.setCurrentItem(Banner.this.currentItem, false);
                            Banner.this.handler.post(Banner.this.task);
                            return;
                        }
                        Banner.this.viewPager.setCurrentItem(Banner.this.currentItem);
                        Banner.this.handler.postDelayed(Banner.this.task, Banner.this.delayTime);
                    } else if (Banner.this.currentItem >= Banner.this.adapter.getCount()) {
                        Banner.this.stopAutoPlay();
                    } else {
                        Banner.this.viewPager.setCurrentItem(Banner.this.currentItem);
                        Banner.this.handler.postDelayed(Banner.this.task, Banner.this.delayTime);
                    }
                }
            }
        };
        this.context = context;
        this.titles = new ArrayList();
        this.mDatas = new ArrayList();
        this.indicatorImages = new ArrayList();
        this.indicatorSize = context.getResources().getDisplayMetrics().widthPixels / 80;
        initView(context, attributeSet);
    }

    private void initView(Context context, AttributeSet attributeSet) {
        handleTypedArray(context, attributeSet);
        View inflate = LayoutInflater.from(context).inflate(C3505R.C3511layout.banner, (ViewGroup) this, true);
        this.bannerDefaultImage = (ImageView) inflate.findViewById(C3505R.C3509id.bannerDefaultImage);
        ArcShapeView arcShapeView = (ArcShapeView) inflate.findViewById(C3505R.C3509id.bannerArcView);
        if (this.mArcHeight <= 0) {
            arcShapeView.setVisibility(8);
        } else {
            arcShapeView.setVisibility(0);
            arcShapeView.setArcHeight(this.mArcHeight);
            arcShapeView.setBackground(this.mArcStartColor, this.mArcEndColor);
            arcShapeView.setDirection(this.mArcDirection);
        }
        this.viewPager = (BannerViewPager) inflate.findViewById(C3505R.C3509id.bannerViewPager);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.leftMargin = this.mPageLeftMargin;
        layoutParams.rightMargin = this.mPageRightMargin;
        this.viewPager.setLayoutParams(layoutParams);
        this.titleView = (LinearLayout) inflate.findViewById(C3505R.C3509id.titleView);
        this.indicator = (LinearLayout) inflate.findViewById(C3505R.C3509id.circleIndicator);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = this.mIndicatorMargin;
        this.indicator.setLayoutParams(layoutParams2);
        this.indicatorInside = (LinearLayout) inflate.findViewById(C3505R.C3509id.indicatorInside);
        this.bannerTitle = (TextView) inflate.findViewById(C3505R.C3509id.bannerTitle);
        this.numIndicator = (TextView) inflate.findViewById(C3505R.C3509id.numIndicator);
        this.numIndicatorInside = (TextView) inflate.findViewById(C3505R.C3509id.numIndicatorInside);
        this.bannerDefaultImage.setImageResource(this.bannerBackgroundImage);
        initViewPagerScroll();
    }

    private void handleTypedArray(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3505R.styleable.Banner);
            this.mIndicatorWidth = obtainStyledAttributes.getDimensionPixelSize(C3505R.styleable.Banner_indicator_width, this.indicatorSize);
            this.mIndicatorHeight = obtainStyledAttributes.getDimensionPixelSize(C3505R.styleable.Banner_indicator_height, this.indicatorSize);
            this.mIndicatorPadding = obtainStyledAttributes.getDimensionPixelSize(C3505R.styleable.Banner_indicator_padding, 5);
            this.mIndicatorMargin = obtainStyledAttributes.getDimensionPixelSize(C3505R.styleable.Banner_indicator_margin, 10);
            this.mIndicatorSelectedResId = obtainStyledAttributes.getResourceId(C3505R.styleable.Banner_indicator_drawable_selected, C3505R.C3508drawable.gray_radius);
            this.mIndicatorUnselectedResId = obtainStyledAttributes.getResourceId(C3505R.styleable.Banner_indicator_drawable_unselected, C3505R.C3508drawable.white_radius);
            this.delayTime = obtainStyledAttributes.getInt(C3505R.styleable.Banner_delay_time, 2000);
            this.scrollTime = obtainStyledAttributes.getInt(C3505R.styleable.Banner_scroll_time, 800);
            this.isAutoPlay = obtainStyledAttributes.getBoolean(C3505R.styleable.Banner_is_auto_play, true);
            this.isLoop = obtainStyledAttributes.getBoolean(C3505R.styleable.Banner_is_loop, true);
            this.titleBackground = obtainStyledAttributes.getColor(C3505R.styleable.Banner_title_background, -1);
            this.titleHeight = obtainStyledAttributes.getDimensionPixelSize(C3505R.styleable.Banner_title_height, -1);
            this.titleTextColor = obtainStyledAttributes.getColor(C3505R.styleable.Banner_title_textcolor, -1);
            this.titleTextSize = obtainStyledAttributes.getDimensionPixelSize(C3505R.styleable.Banner_title_textsize, -1);
            this.bannerBackgroundImage = obtainStyledAttributes.getResourceId(C3505R.styleable.Banner_banner_default_image, C3505R.C3508drawable.no_banner);
            this.mPageLeftMargin = obtainStyledAttributes.getDimensionPixelSize(C3505R.styleable.Banner_page_left_margin, 0);
            this.mPageRightMargin = obtainStyledAttributes.getDimensionPixelSize(C3505R.styleable.Banner_page_right_margin, 0);
            this.mArcHeight = obtainStyledAttributes.getDimensionPixelSize(C3505R.styleable.Banner_arc_height, 0);
            this.mArcStartColor = obtainStyledAttributes.getColor(C3505R.styleable.Banner_arc_start_color, -1);
            this.mArcEndColor = obtainStyledAttributes.getColor(C3505R.styleable.Banner_arc_end_color, -1);
            this.mArcDirection = obtainStyledAttributes.getInt(C3505R.styleable.Banner_arc_direction, 0);
            obtainStyledAttributes.recycle();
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

    public Banner setBannerAnimation(Class<? extends ViewPager.PageTransformer> cls) {
        try {
            this.viewPager.setPageTransformer(true, (ViewPager.PageTransformer) cls.newInstance());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public Banner setOffscreenPageLimit(int i) {
        BannerViewPager bannerViewPager = this.viewPager;
        if (bannerViewPager != null) {
            bannerViewPager.setOffscreenPageLimit(i);
        }
        return this;
    }

    public Banner setPageTransformer(boolean z, ViewPager.PageTransformer pageTransformer) {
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
        if (list == null || list2 == null || list.size() != list2.size()) {
            update(null);
            return;
        }
        this.titles.clear();
        this.titles.addAll(list2);
        update(list);
    }

    public void update(List<?> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.mDatas.clear();
        this.indicatorImages.clear();
        if (list.size() == 0) {
            this.bannerDefaultImage.setVisibility(0);
            this.count = 0;
            BannerPagerAdapter bannerPagerAdapter = this.adapter;
            if (bannerPagerAdapter != null) {
                bannerPagerAdapter.notifyDataSetChanged();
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
            int i2 = this.titleHeight;
            if (i2 != -1) {
                this.titleView.setLayoutParams(new RelativeLayout.LayoutParams(-1, i2));
            }
            int i3 = this.titleTextColor;
            if (i3 != -1) {
                this.bannerTitle.setTextColor(i3);
            }
            int i4 = this.titleTextSize;
            if (i4 != -1) {
                this.bannerTitle.setTextSize(0, i4);
            }
            List<String> list = this.titles;
            if (list != null && list.size() > 0) {
                this.bannerTitle.setText(this.titles.get(0));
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
        if (i == 1 || i == 4 || i == 5 || i == 6) {
            createIndicator();
        } else if (i == 3) {
            TextView textView = this.numIndicatorInside;
            textView.setText("1/" + this.count);
        } else if (i == 2) {
            TextView textView2 = this.numIndicator;
            textView2.setText("1/" + this.count);
        }
    }

    private void createIndicator() {
        this.indicatorImages.clear();
        this.indicator.removeAllViews();
        this.indicatorInside.removeAllViews();
        for (int i = 0; i < this.count; i++) {
            ImageView imageView = new ImageView(this.context);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.mIndicatorWidth, this.mIndicatorHeight);
            int i2 = this.mIndicatorPadding;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            int i3 = this.mIndicatorPadding;
            layoutParams2.leftMargin = i3;
            layoutParams2.rightMargin = i3;
            if (i == 0) {
                Drawable drawable = this.mIndicatorSelectedDrawable;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                } else {
                    imageView.setImageResource(this.mIndicatorSelectedResId);
                }
            } else {
                Drawable drawable2 = this.mIndicatorUnselectedDrawable;
                if (drawable2 != null) {
                    imageView.setImageDrawable(drawable2);
                } else {
                    imageView.setImageResource(this.mIndicatorUnselectedResId);
                }
            }
            this.indicatorImages.add(imageView);
            int i4 = this.bannerStyle;
            if (i4 == 1 || i4 == 4) {
                this.indicator.addView(imageView, layoutParams);
            } else if (i4 == 5) {
                this.indicatorInside.addView(imageView, layoutParams);
            } else if (i4 == 6) {
                this.indicator.addView(imageView, layoutParams2);
            }
        }
        int i5 = this.gravity;
        if (i5 != -1) {
            this.indicator.setGravity(i5);
        }
    }

    public int dip2px(@NonNull Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void setData() {
        int i;
        if (this.isLoop) {
            int i2 = this.mCurrentPage;
            if (i2 <= 0 || i2 >= (i = this.count)) {
                this.currentItem = (DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS - (DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS % this.count)) + 1;
            } else {
                this.currentItem = (DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS - (DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS % i)) + 1 + i2;
            }
            this.lastPosition = 1;
        } else {
            int i3 = this.mCurrentPage;
            if (i3 <= 0 || i3 >= this.count) {
                this.currentItem = 0;
            } else {
                this.currentItem = i3;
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
            this.handler.postDelayed(this.task, this.delayTime);
            this.isStart = true;
        }
    }

    public void stopAutoPlay() {
        if (this.isAutoPlay) {
            this.handler.removeCallbacks(this.task);
            this.isStart = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            float x = motionEvent.getX();
            if (this.mPageLeftMargin == 0 && this.mPageRightMargin == 0) {
                stopAutoPlay();
            } else if (x > this.mPageLeftMargin && x < getWidth() - this.mPageRightMargin) {
                stopAutoPlay();
            }
        } else if (action == 1 || action == 3 || action == 4) {
            startAutoPlay();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int toRealPosition(int i) {
        int i2;
        int i3 = this.count;
        if (i3 <= 0) {
            return 0;
        }
        if (this.isLoop) {
            i2 = ((i - 1) + i3) % i3;
        } else {
            i2 = (i + i3) % i3;
        }
        return i2 < 0 ? i2 + this.count : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ms.banner.Banner$BannerPagerAdapter */
    /* loaded from: classes8.dex */
    public class BannerPagerAdapter extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        private BannerPagerAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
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

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, final int i) {
            if (Banner.this.creator != null) {
                View createView = Banner.this.creator.createView(viewGroup.getContext(), Banner.this.toRealPosition(i), Banner.this.mDatas.get(Banner.this.toRealPosition(i)));
                viewGroup.addView(createView);
                if (Banner.this.listener != null) {
                    createView.setOnClickListener(new View.OnClickListener() { // from class: com.ms.banner.Banner.BannerPagerAdapter.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            Banner.this.listener.onBannerClick(Banner.this.mDatas, Banner.this.toRealPosition(i));
                        }
                    });
                }
                return createView;
            }
            throw new RuntimeException("[Banner] --> The layout is not specified,please set holder");
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
        if (!this.isLoop || i == 0) {
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(toRealPosition(i), f, i2);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        this.currentItem = i;
        ViewPager.OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(toRealPosition(i));
        }
        int i2 = this.bannerStyle;
        if (i2 == 1 || i2 == 4 || i2 == 5 || i2 == 6) {
            if (this.isLoop) {
                if (this.mIndicatorSelectedDrawable == null || this.mIndicatorUnselectedDrawable == null) {
                    List<ImageView> list = this.indicatorImages;
                    int i3 = this.count;
                    list.get(((this.lastPosition - 1) + i3) % i3).setImageResource(this.mIndicatorUnselectedResId);
                    List<ImageView> list2 = this.indicatorImages;
                    int i4 = this.count;
                    list2.get(((i - 1) + i4) % i4).setImageResource(this.mIndicatorSelectedResId);
                } else {
                    List<ImageView> list3 = this.indicatorImages;
                    int i5 = this.count;
                    list3.get(((this.lastPosition - 1) + i5) % i5).setImageDrawable(this.mIndicatorUnselectedDrawable);
                    List<ImageView> list4 = this.indicatorImages;
                    int i6 = this.count;
                    list4.get(((i - 1) + i6) % i6).setImageDrawable(this.mIndicatorSelectedDrawable);
                }
            } else if (this.mIndicatorSelectedDrawable == null || this.mIndicatorUnselectedDrawable == null) {
                List<ImageView> list5 = this.indicatorImages;
                int i7 = this.lastPosition;
                int i8 = this.count;
                list5.get((i7 + i8) % i8).setImageResource(this.mIndicatorUnselectedResId);
                List<ImageView> list6 = this.indicatorImages;
                int realPosition = toRealPosition(i);
                int i9 = this.count;
                list6.get((realPosition + i9) % i9).setImageResource(this.mIndicatorSelectedResId);
            } else {
                List<ImageView> list7 = this.indicatorImages;
                int i10 = this.lastPosition;
                int i11 = this.count;
                list7.get((i10 + i11) % i11).setImageDrawable(this.mIndicatorUnselectedDrawable);
                List<ImageView> list8 = this.indicatorImages;
                int realPosition2 = toRealPosition(i);
                int i12 = this.count;
                list8.get((realPosition2 + i12) % i12).setImageDrawable(this.mIndicatorSelectedDrawable);
            }
            this.lastPosition = i;
        }
        switch (this.bannerStyle) {
            case 1:
            case 6:
            default:
                return;
            case 2:
                TextView textView = this.numIndicator;
                textView.setText((toRealPosition(i) + 1) + "/" + this.count);
                return;
            case 3:
                TextView textView2 = this.numIndicatorInside;
                textView2.setText((toRealPosition(i) + 1) + "/" + this.count);
                this.bannerTitle.setText(this.titles.get(toRealPosition(i)));
                return;
            case 4:
                this.bannerTitle.setText(this.titles.get(toRealPosition(i)));
                return;
            case 5:
                this.bannerTitle.setText(this.titles.get(toRealPosition(i)));
                return;
        }
    }

    public Banner setOnBannerClickListener(OnBannerClickListener onBannerClickListener) {
        this.listener = onBannerClickListener;
        return this;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.mOnPageChangeListener = onPageChangeListener;
    }

    public void releaseBanner() {
        this.handler.removeCallbacksAndMessages(null);
    }
}
