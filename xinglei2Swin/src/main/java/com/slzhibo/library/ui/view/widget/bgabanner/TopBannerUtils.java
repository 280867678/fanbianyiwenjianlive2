package com.slzhibo.library.ui.view.widget.bgabanner;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.view.custom.HdLotteryWindowView;
import com.slzhibo.library.ui.view.widget.QMNoticeWindow;
import com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager.AutoPlayDelegate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class TopBannerUtils implements AutoPlayDelegate, OnPageChangeListener {
    private static final int VEL_THRESHOLD = 400;
    private QMInteractTaskEntity curTaskEntity;
    private HdLotteryWindowView hdLotteryWindowView;
    private InteractWindowListener listener;
    private int mAutoPlayInterval = 5000;
    private AutoPlayTask mAutoPlayTask;
    private Context mContext;
    private int mPageScrollPosition;
    private float mPageScrollPositionOffset;
    private QMNoticeWindow qmNoticeWindow;
    private List<View> views = new ArrayList();
    private BGAViewPager vp;

    private static class AutoPlayTask implements Runnable {
        private final WeakReference<TopBannerUtils> ref;

        private AutoPlayTask(TopBannerUtils topBannerUtils) {
            this.ref = new WeakReference(topBannerUtils);
        }

        public void run() {
            TopBannerUtils topBannerUtils = (TopBannerUtils) this.ref.get();
            if (topBannerUtils != null) {
                topBannerUtils.setNextItem();
                topBannerUtils.startPlay();
            }
        }
    }

    public interface InteractWindowListener {
        void onClick(View view);

        void onDelete(View view);
    }

    static class MyAdapter extends PagerAdapter {
        private List<View> views;

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        }

        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }

        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view == obj;
        }

        public MyAdapter(List<View> list) {
            this.views = list;
        }

        public int getCount() {
            return this.views.size() > 1 ? Integer.MAX_VALUE : this.views.size();
        }

        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            View view = (View) this.views.get(i % this.views.size());
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }
    }

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageSelected(int i) {
    }

    public TopBannerUtils(BGAViewPager bGAViewPager, Context context) {
        this.mContext = context;
        this.vp = bGAViewPager;
        initVp();
    }

    public void setListener(InteractWindowListener interactWindowListener) {
        this.listener = interactWindowListener;
    }

    private void initVp() {
        this.vp.setPageChangeDuration(800);
        this.vp.addOnPageChangeListener(this);
        this.vp.setAutoPlayDelegate(this);
        this.vp.setAdapter(new MyAdapter(this.views));
        this.mAutoPlayTask = new AutoPlayTask();
    }

    public void addHdLotteryWindowView(boolean z, String str, long j) {
        str = this.hdLotteryWindowView;
        if (str != null) {
            str.initDrawInfo(z, j);
            return;
        }
        this.hdLotteryWindowView = new HdLotteryWindowView(this.mContext);
        this.hdLotteryWindowView.setOnHdLotteryCallback(this.listener);
        this.hdLotteryWindowView.initDrawInfo(z, j);
        this.hdLotteryWindowView.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (TopBannerUtils.this.listener != null) {
                    TopBannerUtils.this.listener.onClick(view);
                }
            }
        });
        this.views.add(this.hdLotteryWindowView);
        this.vp.setAdapter(new MyAdapter(this.views));
        checkPlay();
    }

    public void onDeleteHdLotteryWindowView() {
        HdLotteryWindowView hdLotteryWindowView = this.hdLotteryWindowView;
        if (hdLotteryWindowView != null) {
            this.views.remove(hdLotteryWindowView);
            this.hdLotteryWindowView = null;
            this.vp.setAdapter(new MyAdapter(this.views));
            checkPlay();
        }
    }

    public boolean isEmpty() {
        List list = this.views;
        if (list != null) {
            if (!list.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private void checkPlay() {
        if (this.views.size() > 1) {
            startPlay();
            this.vp.setCurrentItem(this.views.size() - 1);
        } else if (this.views.size() == 0) {
            stopPlay();
        } else {
            stopPlay();
            this.vp.setCurrentItem(0);
        }
    }

    public void addQMNoticeWindow(QMInteractTaskEntity qMInteractTaskEntity) {
        this.curTaskEntity = qMInteractTaskEntity;
        qMInteractTaskEntity = this.qmNoticeWindow;
        if (qMInteractTaskEntity != null) {
            qMInteractTaskEntity.show(this.curTaskEntity);
            return;
        }
        this.qmNoticeWindow = new QMNoticeWindow(this.mContext);
        this.qmNoticeWindow.show(this.curTaskEntity);
        this.qmNoticeWindow.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (TopBannerUtils.this.listener != null) {
                    TopBannerUtils.this.listener.onClick(view);
                }
            }
        });
        this.views.add(this.qmNoticeWindow);
        this.vp.setAdapter(new MyAdapter(this.views));
        checkPlay();
    }

    public void showRedPoint() {
        QMNoticeWindow qMNoticeWindow = this.qmNoticeWindow;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.showRedPoint();
        }
    }

    public void hideRedPoint() {
        QMNoticeWindow qMNoticeWindow = this.qmNoticeWindow;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.hideRedPoint();
        }
    }

    public void onReleaseData() {
        stopPlay();
        this.views.clear();
        this.vp.setAdapter(null);
        HdLotteryWindowView hdLotteryWindowView = this.hdLotteryWindowView;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.onReleaseData();
            this.hdLotteryWindowView = null;
        }
        QMNoticeWindow qMNoticeWindow = this.qmNoticeWindow;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.onRelease();
            this.curTaskEntity = null;
            this.qmNoticeWindow = null;
        }
    }

    public void onReleaseLotteryWindowView() {
        HdLotteryWindowView hdLotteryWindowView = this.hdLotteryWindowView;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.onReleaseData();
            this.views.remove(this.hdLotteryWindowView);
            this.hdLotteryWindowView = null;
            this.vp.setAdapter(new MyAdapter(this.views));
            checkPlay();
        }
    }

    public void onReleaseQMNoticeWindow() {
        QMNoticeWindow qMNoticeWindow = this.qmNoticeWindow;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.onRelease();
            this.views.remove(this.qmNoticeWindow);
            this.qmNoticeWindow = null;
            this.curTaskEntity = null;
            this.vp.setAdapter(new MyAdapter(this.views));
            checkPlay();
        }
    }

    public void onLotteryEnd() {
        HdLotteryWindowView hdLotteryWindowView = this.hdLotteryWindowView;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.onLotteryEnd();
        }
    }

    public void setProgressValue(int i) {
        QMNoticeWindow qMNoticeWindow = this.qmNoticeWindow;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.setProgressValue(i);
        }
    }

    public void handleAutoPlayActionUpOrCancel(float f) {
        ViewPager viewPager = this.vp;
        if (viewPager == null) {
            return;
        }
        if (this.mPageScrollPosition < viewPager.getCurrentItem()) {
            if (f <= 400.0f) {
                if (this.mPageScrollPositionOffset >= 0.7f || f <= -400.0f) {
                    this.vp.setBannerCurrentItemInternal(this.mPageScrollPosition + 1, true);
                    return;
                }
            }
            this.vp.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
        } else if (this.mPageScrollPosition == this.vp.getCurrentItem()) {
            if (f >= -400.0f) {
                if (this.mPageScrollPositionOffset <= 0.3f || f >= 400.0f) {
                    this.vp.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
                    return;
                }
            }
            this.vp.setBannerCurrentItemInternal(this.mPageScrollPosition + 1, true);
        } else {
            this.vp.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
        }
    }

    public void onTouchListener(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() != 3) {
                stopPlay();
                return;
            }
        }
        startPlay();
    }

    public void onPageScrolled(int i, float f, int i2) {
        this.mPageScrollPosition = i;
        this.mPageScrollPositionOffset = f;
    }

    public boolean hasQMTaskView() {
        QMNoticeWindow qMNoticeWindow = this.qmNoticeWindow;
        return qMNoticeWindow != null && this.views.contains(qMNoticeWindow);
    }

    public QMInteractTaskEntity getCurTaskEntity() {
        return this.curTaskEntity;
    }

    private void startPlay() {
        stopPlay();
        if (this.views.size() > 1) {
            this.vp.postDelayed(this.mAutoPlayTask, (long) this.mAutoPlayInterval);
        }
    }

    private void stopPlay() {
        Runnable runnable = this.mAutoPlayTask;
        if (runnable != null) {
            this.vp.removeCallbacks(runnable);
        }
    }

    private void setNextItem() {
        ViewPager viewPager = this.vp;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
    }
}
