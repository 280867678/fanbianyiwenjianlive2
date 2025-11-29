package com.tomatolive.library.p400ui.view.widget.bgabanner;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.view.PagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tomatolive.library.model.QMInteractTaskEntity;
import com.tomatolive.library.p400ui.view.custom.HdLotteryWindowView;
import com.tomatolive.library.p400ui.view.widget.QMNoticeWindow;
import com.tomatolive.library.p400ui.view.widget.bgabanner.BGAViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.widget.bgabanner.TopBannerUtils */
/* loaded from: classes5.dex */
public class TopBannerUtils implements ViewPager.OnPageChangeListener, BGAViewPager.AutoPlayDelegate {
    private static final int VEL_THRESHOLD = 400;
    private QMInteractTaskEntity curTaskEntity;
    private HdLotteryWindowView hdLotteryWindowView;
    private InteractWindowListener listener;
    private AutoPlayTask mAutoPlayTask;
    private Context mContext;
    private int mPageScrollPosition;
    private float mPageScrollPositionOffset;
    private QMNoticeWindow qmNoticeWindow;

    /* renamed from: vp */
    private BGAViewPager f49023vp;
    private List<View> views = new ArrayList();
    private int mAutoPlayInterval = 5000;

    /* renamed from: com.tomatolive.library.ui.view.widget.bgabanner.TopBannerUtils$InteractWindowListener */
    /* loaded from: classes5.dex */
    public interface InteractWindowListener {
        void onClick(View view);

        void onDelete(View view);
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
    }

    public TopBannerUtils(BGAViewPager bGAViewPager, Context context) {
        this.mContext = context;
        this.f49023vp = bGAViewPager;
        initVp();
    }

    public void setListener(InteractWindowListener interactWindowListener) {
        this.listener = interactWindowListener;
    }

    private void initVp() {
        this.f49023vp.setPageChangeDuration(800);
        this.f49023vp.addOnPageChangeListener(this);
        this.f49023vp.setAutoPlayDelegate(this);
        this.f49023vp.setAdapter(new MyAdapter(this.views));
        this.mAutoPlayTask = new AutoPlayTask();
    }

    public void addHdLotteryWindowView(boolean z, String str, long j) {
        HdLotteryWindowView hdLotteryWindowView = this.hdLotteryWindowView;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.initDrawInfo(z, j);
            return;
        }
        this.hdLotteryWindowView = new HdLotteryWindowView(this.mContext);
        this.hdLotteryWindowView.setOnHdLotteryCallback(this.listener);
        this.hdLotteryWindowView.initDrawInfo(z, j);
        this.hdLotteryWindowView.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.widget.bgabanner.TopBannerUtils.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopBannerUtils.this.listener != null) {
                    TopBannerUtils.this.listener.onClick(view);
                }
            }
        });
        this.views.add(this.hdLotteryWindowView);
        this.f49023vp.setAdapter(new MyAdapter(this.views));
        checkPlay();
    }

    public void onDeleteHdLotteryWindowView() {
        HdLotteryWindowView hdLotteryWindowView = this.hdLotteryWindowView;
        if (hdLotteryWindowView != null) {
            this.views.remove(hdLotteryWindowView);
            this.hdLotteryWindowView = null;
            this.f49023vp.setAdapter(new MyAdapter(this.views));
            checkPlay();
        }
    }

    public boolean isEmpty() {
        List<View> list = this.views;
        return list == null || list.isEmpty();
    }

    private void checkPlay() {
        if (this.views.size() > 1) {
            startPlay();
            this.f49023vp.setCurrentItem(this.views.size() - 1);
        } else if (this.views.size() == 0) {
            stopPlay();
        } else {
            stopPlay();
            this.f49023vp.setCurrentItem(0);
        }
    }

    public void addQMNoticeWindow(QMInteractTaskEntity qMInteractTaskEntity) {
        this.curTaskEntity = qMInteractTaskEntity;
        QMNoticeWindow qMNoticeWindow = this.qmNoticeWindow;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.show(this.curTaskEntity);
            return;
        }
        this.qmNoticeWindow = new QMNoticeWindow(this.mContext);
        this.qmNoticeWindow.show(this.curTaskEntity);
        this.qmNoticeWindow.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.widget.bgabanner.TopBannerUtils.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopBannerUtils.this.listener != null) {
                    TopBannerUtils.this.listener.onClick(view);
                }
            }
        });
        this.views.add(this.qmNoticeWindow);
        this.f49023vp.setAdapter(new MyAdapter(this.views));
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tomatolive.library.ui.view.widget.bgabanner.TopBannerUtils$MyAdapter */
    /* loaded from: classes5.dex */
    public static class MyAdapter extends PagerAdapter {
        private List<View> views;

        @Override // android.support.p019v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getItemPosition(@AbstractC0208af Object obj) {
            return -2;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public boolean isViewFromObject(@AbstractC0208af View view, @AbstractC0208af Object obj) {
            return view == obj;
        }

        public MyAdapter(List<View> list) {
            this.views = list;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            if (this.views.size() > 1) {
                return Integer.MAX_VALUE;
            }
            return this.views.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        @AbstractC0208af
        public Object instantiateItem(@AbstractC0208af ViewGroup viewGroup, int i) {
            View view = this.views.get(i % this.views.size());
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }
    }

    public void onReleaseData() {
        stopPlay();
        this.views.clear();
        this.f49023vp.setAdapter(null);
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
            this.f49023vp.setAdapter(new MyAdapter(this.views));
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
            this.f49023vp.setAdapter(new MyAdapter(this.views));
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

    @Override // com.tomatolive.library.p400ui.view.widget.bgabanner.BGAViewPager.AutoPlayDelegate
    public void handleAutoPlayActionUpOrCancel(float f) {
        BGAViewPager bGAViewPager = this.f49023vp;
        if (bGAViewPager == null) {
            return;
        }
        if (this.mPageScrollPosition < bGAViewPager.getCurrentItem()) {
            if (f > 400.0f || (this.mPageScrollPositionOffset < 0.7f && f > -400.0f)) {
                this.f49023vp.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
            } else {
                this.f49023vp.setBannerCurrentItemInternal(this.mPageScrollPosition + 1, true);
            }
        } else if (this.mPageScrollPosition != this.f49023vp.getCurrentItem()) {
            this.f49023vp.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
        } else if (f < -400.0f || (this.mPageScrollPositionOffset > 0.3f && f < 400.0f)) {
            this.f49023vp.setBannerCurrentItemInternal(this.mPageScrollPosition + 1, true);
        } else {
            this.f49023vp.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
        }
    }

    @Override // com.tomatolive.library.p400ui.view.widget.bgabanner.BGAViewPager.AutoPlayDelegate
    public void onTouchListener(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            startPlay();
        } else {
            stopPlay();
        }
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tomatolive.library.ui.view.widget.bgabanner.TopBannerUtils$AutoPlayTask */
    /* loaded from: classes5.dex */
    public static class AutoPlayTask implements Runnable {
        private final WeakReference<TopBannerUtils> ref;

        private AutoPlayTask(TopBannerUtils topBannerUtils) {
            this.ref = new WeakReference<>(topBannerUtils);
        }

        @Override // java.lang.Runnable
        public void run() {
            TopBannerUtils topBannerUtils = this.ref.get();
            if (topBannerUtils != null) {
                topBannerUtils.setNextItem();
                topBannerUtils.startPlay();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPlay() {
        stopPlay();
        if (this.views.size() > 1) {
            this.f49023vp.postDelayed(this.mAutoPlayTask, this.mAutoPlayInterval);
        }
    }

    private void stopPlay() {
        AutoPlayTask autoPlayTask = this.mAutoPlayTask;
        if (autoPlayTask != null) {
            this.f49023vp.removeCallbacks(autoPlayTask);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextItem() {
        BGAViewPager bGAViewPager = this.f49023vp;
        bGAViewPager.setCurrentItem(bGAViewPager.getCurrentItem() + 1);
    }
}
