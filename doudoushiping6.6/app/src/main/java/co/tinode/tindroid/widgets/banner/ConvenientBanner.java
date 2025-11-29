package co.tinode.tindroid.widgets.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUITemplateUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ConvenientBanner<T> extends RelativeLayout {
    public AdSwitchTask adSwitchTask;
    public long autoTurningTime;
    public boolean canLoop;
    public boolean canTurn;
    public CBLoopScaleHelper cbLoopScaleHelper;
    public boolean isVertical;
    public ViewGroup loPageTurningPoint;
    public List<T> mDatas;
    public ArrayList<ImageView> mPointViews;
    public OnPageChangeListener onPageChangeListener;
    public CBPageAdapter pageAdapter;
    public CBPageChangeListener pageChangeListener;
    public int[] page_indicatorId;
    public float startX;
    public float startY;
    public boolean turning;
    public CBLoopViewPager viewPager;

    /* loaded from: classes2.dex */
    public static class AdSwitchTask implements Runnable {
        public final WeakReference<ConvenientBanner> reference;

        public AdSwitchTask(ConvenientBanner convenientBanner) {
            this.reference = new WeakReference<>(convenientBanner);
        }

        @Override // java.lang.Runnable
        public void run() {
            ConvenientBanner convenientBanner = this.reference.get();
            if (convenientBanner != null && convenientBanner.viewPager != null && convenientBanner.turning) {
                convenientBanner.cbLoopScaleHelper.setCurrentItem(convenientBanner.cbLoopScaleHelper.getCurrentItem() + 1, true);
                convenientBanner.postDelayed(convenientBanner.adSwitchTask, convenientBanner.autoTurningTime);
            }
        }
    }

    /* loaded from: classes2.dex */
    public enum PageIndicatorAlign {
        ALIGN_PARENT_LEFT,
        ALIGN_PARENT_RIGHT,
        CENTER_HORIZONTAL
    }

    public ConvenientBanner(Context context) {
        super(context);
        this.mPointViews = new ArrayList<>();
        this.autoTurningTime = -1L;
        this.canTurn = false;
        this.canLoop = true;
        this.isVertical = false;
        init(context);
    }

    public ConvenientBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPointViews = new ArrayList<>();
        this.autoTurningTime = -1L;
        this.canTurn = false;
        this.canLoop = true;
        this.isVertical = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1528R.styleable.ui_ConvenientBanner);
        this.canLoop = obtainStyledAttributes.getBoolean(C1528R.styleable.ui_ConvenientBanner_canLoop, true);
        this.autoTurningTime = obtainStyledAttributes.getInteger(C1528R.styleable.ui_ConvenientBanner_autoTurningTime, -1);
        obtainStyledAttributes.recycle();
        init(context);
    }

    private void init(Context context) {
        View inflate = LayoutInflater.from(context).inflate(C1528R.C1532layout.ui_include_viewpager, (ViewGroup) this, true);
        this.viewPager = (CBLoopViewPager) inflate.findViewById(C1528R.C1531id.cbLoopViewPager);
        this.loPageTurningPoint = (ViewGroup) inflate.findViewById(C1528R.C1531id.loPageTurningPoint);
        this.viewPager.setLayoutManager(new LinearLayoutManager(context, 0, false));
        this.cbLoopScaleHelper = new CBLoopScaleHelper();
        this.adSwitchTask = new AdSwitchTask(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3 || action == 4) {
            if (this.canTurn) {
                startTurning(this.autoTurningTime);
            }
        } else if (action == 0 && this.canTurn) {
            stopTurning();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getCurrentItem() {
        return this.cbLoopScaleHelper.getRealCurrentItem();
    }

    public OnPageChangeListener getOnPageChangeListener() {
        return this.onPageChangeListener;
    }

    public boolean isCanLoop() {
        return this.canLoop;
    }

    public boolean isTurning() {
        return this.turning;
    }

    public void notifyDataSetChanged() {
        this.viewPager.getAdapter().notifyDataSetChanged();
        int[] iArr = this.page_indicatorId;
        if (iArr != null) {
            setPageIndicator(iArr);
        }
        this.cbLoopScaleHelper.setCurrentItem(this.canLoop ? this.mDatas.size() : 0);
    }

    public ConvenientBanner setCanLoop(boolean z) {
        this.canLoop = z;
        this.pageAdapter.setCanLoop(z);
        notifyDataSetChanged();
        return this;
    }

    public ConvenientBanner setCurrentItem(int i, boolean z) {
        CBLoopScaleHelper cBLoopScaleHelper = this.cbLoopScaleHelper;
        if (this.canLoop) {
            i += this.mDatas.size();
        }
        cBLoopScaleHelper.setCurrentItem(i, z);
        return this;
    }

    public ConvenientBanner setFirstItemPos(int i) {
        CBLoopScaleHelper cBLoopScaleHelper = this.cbLoopScaleHelper;
        if (this.canLoop) {
            i += this.mDatas.size();
        }
        cBLoopScaleHelper.setFirstItemPos(i);
        return this;
    }

    public void setIndicator() {
        int i;
        ViewGroup viewGroup;
        List<T> list = this.mDatas;
        if (list == null || list.size() < 2) {
            viewGroup = this.loPageTurningPoint;
            i = 8;
        } else {
            viewGroup = this.loPageTurningPoint;
            i = 0;
        }
        viewGroup.setVisibility(i);
    }

    public ConvenientBanner setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.viewPager.setLayoutManager(layoutManager);
        return this;
    }

    public ConvenientBanner setOnItemClickListener(OnItemClickListener onItemClickListener) {
        if (onItemClickListener == null) {
            this.pageAdapter.setOnItemClickListener(null);
            return this;
        }
        this.pageAdapter.setOnItemClickListener(onItemClickListener);
        return this;
    }

    public ConvenientBanner setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.onPageChangeListener = onPageChangeListener;
        CBPageChangeListener cBPageChangeListener = this.pageChangeListener;
        if (cBPageChangeListener != null) {
            cBPageChangeListener.setOnPageChangeListener(onPageChangeListener);
        } else {
            this.cbLoopScaleHelper.setOnPageChangeListener(onPageChangeListener);
        }
        return this;
    }

    public ConvenientBanner setPageIndicator(int[] iArr) {
        this.loPageTurningPoint.removeAllViews();
        this.mPointViews.clear();
        this.page_indicatorId = iArr;
        if (this.mDatas == null) {
            return this;
        }
        for (int i = 0; i < this.mDatas.size(); i++) {
            ImageView imageView = new ImageView(getContext());
            imageView.setPadding(12, 0, 12, 0);
            if (this.cbLoopScaleHelper.getFirstItemPos() % this.mDatas.size() == i) {
                imageView.setImageResource(iArr[1]);
                if (JCUITemplateUtil.getInstance().getTpl() == JCUITemplateUtil.TPL.DEFAULT) {
                    imageView.setColorFilter(JCUITemplateUtil.getInstance().getThemeColor());
                }
            } else {
                imageView.setImageResource(iArr[0]);
            }
            this.mPointViews.add(imageView);
            this.loPageTurningPoint.addView(imageView);
        }
        CBPageChangeListener cBPageChangeListener = new CBPageChangeListener(this.mPointViews, iArr);
        this.pageChangeListener = cBPageChangeListener;
        this.cbLoopScaleHelper.setOnPageChangeListener(cBPageChangeListener);
        OnPageChangeListener onPageChangeListener = this.onPageChangeListener;
        if (onPageChangeListener != null) {
            this.pageChangeListener.setOnPageChangeListener(onPageChangeListener);
        }
        return this;
    }

    public ConvenientBanner setPageIndicatorAlign(PageIndicatorAlign pageIndicatorAlign) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.loPageTurningPoint.getLayoutParams();
        int i = -1;
        layoutParams.addRule(9, pageIndicatorAlign == PageIndicatorAlign.ALIGN_PARENT_LEFT ? -1 : 0);
        layoutParams.addRule(11, pageIndicatorAlign == PageIndicatorAlign.ALIGN_PARENT_RIGHT ? -1 : 0);
        if (pageIndicatorAlign != PageIndicatorAlign.CENTER_HORIZONTAL) {
            i = 0;
        }
        layoutParams.addRule(14, i);
        this.loPageTurningPoint.setLayoutParams(layoutParams);
        return this;
    }

    public ConvenientBanner setPages(CBViewHolderCreator cBViewHolderCreator, List<T> list) {
        this.mDatas = list;
        CBPageAdapter cBPageAdapter = new CBPageAdapter(cBViewHolderCreator, list, this.canLoop);
        this.pageAdapter = cBPageAdapter;
        this.viewPager.setAdapter(cBPageAdapter);
        int[] iArr = this.page_indicatorId;
        if (iArr != null) {
            setPageIndicator(iArr);
        }
        this.cbLoopScaleHelper.setFirstItemPos(this.canLoop ? this.mDatas.size() : 0);
        this.cbLoopScaleHelper.attachToRecyclerView(this.viewPager);
        return this;
    }

    public ConvenientBanner setPointViewVisible(boolean z) {
        this.loPageTurningPoint.setVisibility(z ? 0 : 8);
        return this;
    }

    public ConvenientBanner startTurning() {
        startTurning(this.autoTurningTime);
        return this;
    }

    public ConvenientBanner startTurning(long j) {
        if (j < 0) {
            return this;
        }
        if (this.turning) {
            stopTurning();
        }
        this.canTurn = true;
        this.autoTurningTime = j;
        this.turning = true;
        postDelayed(this.adSwitchTask, j);
        return this;
    }

    public void stopTurning() {
        this.turning = false;
        removeCallbacks(this.adSwitchTask);
    }

    public void update(List<T> list) {
        if (list != null) {
            this.mDatas = list;
            CBPageAdapter cBPageAdapter = this.pageAdapter;
            if (cBPageAdapter != null) {
                cBPageAdapter.update(list);
                setIndicator();
            }
        }
    }
}
