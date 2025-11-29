package com.scwang.smartrefresh.layout.impl;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smartrefresh.layout.api.RefreshContent;
import com.scwang.smartrefresh.layout.api.RefreshKernel;
import com.scwang.smartrefresh.layout.api.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.listener.CoordinatorLayoutListener;
import com.scwang.smartrefresh.layout.util.DesignUtil;
import com.scwang.smartrefresh.layout.util.ScrollBoundaryUtil;
import com.scwang.smartrefresh.layout.util.SmartUtil;
import java.util.LinkedList;
import java.util.List;

public class RefreshContentWrapper implements RefreshContent, CoordinatorLayoutListener, AnimatorUpdateListener {
    protected ScrollBoundaryDeciderAdapter mBoundaryAdapter = new ScrollBoundaryDeciderAdapter();
    protected View mContentView;
    protected boolean mEnableLoadMore = true;
    protected boolean mEnableRefresh = true;
    protected View mFixedFooter;
    protected View mFixedHeader;
    protected int mLastSpinner = 0;
    protected View mOriginalContentView;
    protected View mScrollableView;

    public RefreshContentWrapper(@NonNull View view) {
        this.mScrollableView = view;
        this.mOriginalContentView = view;
        this.mContentView = view;
    }

    protected void findScrollableView(View view, RefreshKernel refreshKernel) {
        boolean isInEditMode = this.mContentView.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = findScrollableViewInternal(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                DesignUtil.checkCoordinatorLayout(view, refreshKernel, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.mScrollableView = view2;
        }
    }

    public void onCoordinatorUpdate(boolean z, boolean z2) {
        this.mEnableRefresh = z;
        this.mEnableLoadMore = z2;
    }

    protected View findScrollableViewInternal(View view, boolean z) {
        List linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && SmartUtil.isContentView(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        linkedList.add(viewGroup.getChildAt(i));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    protected View findScrollableViewByPoint(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (ScrollBoundaryUtil.isTransformedTouchPointInView(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if ((childAt instanceof ViewPager) != null || SmartUtil.isContentView(childAt) == null) {
                        pointF.offset(pointF2.x, pointF2.y);
                        childAt = findScrollableViewByPoint(childAt, pointF, view2);
                        pointF.offset(-pointF2.x, -pointF2.y);
                    }
                    return childAt;
                }
            }
        }
        return view2;
    }

    @NonNull
    public View getView() {
        return this.mContentView;
    }

    @NonNull
    public View getScrollableView() {
        return this.mScrollableView;
    }

    public void moveSpinner(int i, int i2, int i3) {
        if (i2 != -1) {
            i2 = this.mOriginalContentView.findViewById(i2);
            if (i2 != 0) {
                if (i > 0) {
                    i2.setTranslationY((float) i);
                    i2 = 1;
                    if (i3 != -1) {
                        i3 = this.mOriginalContentView.findViewById(i3);
                        if (i3 != 0) {
                            if (i < 0) {
                                i3.setTranslationY((float) i);
                                i2 = 1;
                            } else if (i3.getTranslationY() < 0.0f) {
                                i3.setTranslationY(0.0f);
                            }
                        }
                    }
                    if (i2 != 0) {
                        this.mOriginalContentView.setTranslationY((float) i);
                    } else {
                        this.mOriginalContentView.setTranslationY(0.0f);
                    }
                    i2 = this.mFixedHeader;
                    if (i2 != 0) {
                        i2.setTranslationY((float) Math.max(0, i));
                    }
                    i2 = this.mFixedFooter;
                    if (i2 != 0) {
                        i2.setTranslationY((float) Math.min(0, i));
                    }
                } else if (i2.getTranslationY() > 0.0f) {
                    i2.setTranslationY(0.0f);
                }
            }
        }
        i2 = 0;
        if (i3 != -1) {
            i3 = this.mOriginalContentView.findViewById(i3);
            if (i3 != 0) {
                if (i < 0) {
                    i3.setTranslationY((float) i);
                    i2 = 1;
                } else if (i3.getTranslationY() < 0.0f) {
                    i3.setTranslationY(0.0f);
                }
            }
        }
        if (i2 != 0) {
            this.mOriginalContentView.setTranslationY(0.0f);
        } else {
            this.mOriginalContentView.setTranslationY((float) i);
        }
        i2 = this.mFixedHeader;
        if (i2 != 0) {
            i2.setTranslationY((float) Math.max(0, i));
        }
        i2 = this.mFixedFooter;
        if (i2 != 0) {
            i2.setTranslationY((float) Math.min(0, i));
        }
    }

    public boolean canRefresh() {
        return this.mEnableRefresh && this.mBoundaryAdapter.canRefresh(this.mContentView);
    }

    public boolean canLoadMore() {
        return this.mEnableLoadMore && this.mBoundaryAdapter.canLoadMore(this.mContentView);
    }

    public void onActionDown(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset((float) (-this.mContentView.getLeft()), (float) (-this.mContentView.getTop()));
        motionEvent = this.mScrollableView;
        MotionEvent motionEvent2 = this.mContentView;
        if (motionEvent != motionEvent2) {
            this.mScrollableView = findScrollableViewByPoint(motionEvent2, pointF, motionEvent);
        }
        if (this.mScrollableView == this.mContentView) {
            this.mBoundaryAdapter.mActionEvent = null;
        } else {
            this.mBoundaryAdapter.mActionEvent = pointF;
        }
    }

    public void setUpComponent(RefreshKernel refreshKernel, View view, View view2) {
        findScrollableView(this.mContentView, refreshKernel);
        if (view != null || view2 != null) {
            this.mFixedHeader = view;
            this.mFixedFooter = view2;
            View frameLayout = new FrameLayout(this.mContentView.getContext());
            refreshKernel.getRefreshLayout().getLayout().removeView(this.mContentView);
            LayoutParams layoutParams = this.mContentView.getLayoutParams();
            frameLayout.addView(this.mContentView, -1, -1);
            refreshKernel.getRefreshLayout().getLayout().addView(frameLayout, layoutParams);
            this.mContentView = frameLayout;
            if (view != null) {
                view.setClickable(true);
                layoutParams = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams.height = SmartUtil.measureViewHeight(view);
                viewGroup.addView(new Space(this.mContentView.getContext()), indexOfChild, layoutParams);
                frameLayout.addView(view);
            }
            if (view2 != null) {
                view2.setClickable(true);
                refreshKernel = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild2 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                LayoutParams layoutParams2 = new FrameLayout.LayoutParams(refreshKernel);
                refreshKernel.height = SmartUtil.measureViewHeight(view2);
                viewGroup2.addView(new Space(this.mContentView.getContext()), indexOfChild2, refreshKernel);
                layoutParams2.gravity = 80;
                frameLayout.addView(view2, layoutParams2);
            }
        }
    }

    public void setScrollBoundaryDecider(ScrollBoundaryDecider scrollBoundaryDecider) {
        if (scrollBoundaryDecider instanceof ScrollBoundaryDeciderAdapter) {
            this.mBoundaryAdapter = (ScrollBoundaryDeciderAdapter) scrollBoundaryDecider;
        } else {
            this.mBoundaryAdapter.boundary = scrollBoundaryDecider;
        }
    }

    public void setEnableLoadMoreWhenContentNotFull(boolean z) {
        this.mBoundaryAdapter.mEnableLoadMoreWhenContentNotFull = z;
    }

    public AnimatorUpdateListener scrollContentWhenFinished(int i) {
        View view = this.mScrollableView;
        if (view == null || i == 0 || ((i >= 0 || !ScrollBoundaryUtil.canScrollDown(view)) && (i <= 0 || !ScrollBoundaryUtil.canScrollUp(this.mScrollableView)))) {
            return 0;
        }
        this.mLastSpinner = i;
        return this;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r4 = r4.getAnimatedValue();
        r4 = (java.lang.Integer) r4;
        r4 = r4.intValue();
        r0 = r3.mScrollableView;	 Catch:{ all -> 0x0026 }
        r0 = r0 instanceof android.widget.AbsListView;	 Catch:{ all -> 0x0026 }
        if (r0 == 0) goto L_0x001c;	 Catch:{ all -> 0x0026 }
    L_0x0010:
        r0 = r3.mScrollableView;	 Catch:{ all -> 0x0026 }
        r0 = (android.widget.AbsListView) r0;	 Catch:{ all -> 0x0026 }
        r1 = r3.mLastSpinner;	 Catch:{ all -> 0x0026 }
        r1 = r4 - r1;	 Catch:{ all -> 0x0026 }
        com.scwang.smartrefresh.layout.util.SmartUtil.scrollListBy(r0, r1);	 Catch:{ all -> 0x0026 }
        goto L_0x0026;	 Catch:{ all -> 0x0026 }
    L_0x001c:
        r0 = r3.mScrollableView;	 Catch:{ all -> 0x0026 }
        r1 = 0;	 Catch:{ all -> 0x0026 }
        r2 = r3.mLastSpinner;	 Catch:{ all -> 0x0026 }
        r2 = r4 - r2;	 Catch:{ all -> 0x0026 }
        r0.scrollBy(r1, r2);	 Catch:{ all -> 0x0026 }
    L_0x0026:
        r3.mLastSpinner = r4;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.impl.RefreshContentWrapper.onAnimationUpdate(android.animation.ValueAnimator):void");
    }
}
