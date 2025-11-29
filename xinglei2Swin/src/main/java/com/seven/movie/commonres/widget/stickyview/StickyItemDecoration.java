package com.seven.movie.commonres.widget.stickyview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.ArrayList;
import java.util.List;

public class StickyItemDecoration extends ItemDecoration {
    private Adapter<ViewHolder> mAdapter;
    private int mBindDataPosition = -1;
    private boolean mCurrentUIFindStickView;
    private LinearLayoutManager mLayoutManager;
    private Paint mPaint;
    private View mStickyItemView;
    private int mStickyItemViewHeight;
    private int mStickyItemViewMarginTop;
    private List<Integer> mStickyPositionList = new ArrayList();
    private StickyView mStickyView = new ExampleStickyView();
    private ViewHolder mViewHolder;

    public StickyItemDecoration() {
        initPaint();
    }

    private void initPaint() {
        this.mPaint = new Paint();
        this.mPaint.setAntiAlias(true);
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, State state) {
        super.onDrawOver(canvas, recyclerView, state);
        if (recyclerView.getAdapter().getItemCount() > null) {
            this.mLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            this.mCurrentUIFindStickView = false;
            clearStickyPositionList();
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (this.mStickyView.isStickyView(childAt)) {
                    this.mCurrentUIFindStickView = true;
                    getStickyViewHolder(recyclerView);
                    cacheStickyViewPosition(i);
                    if (childAt.getTop() <= 0) {
                        bindDataForStickyView(this.mLayoutManager.findFirstVisibleItemPosition(), recyclerView.getMeasuredWidth());
                    } else if (this.mStickyPositionList.size() > 0) {
                        if (this.mStickyPositionList.size() == 1) {
                            bindDataForStickyView(((Integer) this.mStickyPositionList.get(0)).intValue(), recyclerView.getMeasuredWidth());
                        } else {
                            childCount = this.mStickyPositionList.lastIndexOf(Integer.valueOf(getStickyViewPositionOfRecyclerView(i)));
                            if (childCount >= 1) {
                                bindDataForStickyView(((Integer) this.mStickyPositionList.get(childCount - 1)).intValue(), recyclerView.getMeasuredWidth());
                            }
                        }
                    }
                    if (childAt.getTop() > 0) {
                        childCount = childAt.getTop();
                        i = this.mStickyItemViewHeight;
                        if (childCount <= i) {
                            this.mStickyItemViewMarginTop = i - childAt.getTop();
                            drawStickyItemView(canvas);
                            if (!this.mCurrentUIFindStickView) {
                                this.mStickyItemViewMarginTop = 0;
                                if (this.mLayoutManager.findFirstVisibleItemPosition() + recyclerView.getChildCount() == recyclerView.getAdapter().getItemCount() && this.mStickyPositionList.size() > null) {
                                    state = this.mStickyPositionList;
                                    bindDataForStickyView(((Integer) state.get(state.size() - 1)).intValue(), recyclerView.getMeasuredWidth());
                                }
                                drawStickyItemView(canvas);
                            }
                        }
                    }
                    this.mStickyItemViewMarginTop = 0;
                    View nextStickyView = getNextStickyView(recyclerView);
                    if (nextStickyView != null) {
                        i = nextStickyView.getTop();
                        int i2 = this.mStickyItemViewHeight;
                        if (i <= i2) {
                            this.mStickyItemViewMarginTop = i2 - nextStickyView.getTop();
                        }
                    }
                    drawStickyItemView(canvas);
                    if (this.mCurrentUIFindStickView) {
                        this.mStickyItemViewMarginTop = 0;
                        state = this.mStickyPositionList;
                        bindDataForStickyView(((Integer) state.get(state.size() - 1)).intValue(), recyclerView.getMeasuredWidth());
                        drawStickyItemView(canvas);
                    }
                }
            }
            if (this.mCurrentUIFindStickView) {
                this.mStickyItemViewMarginTop = 0;
                state = this.mStickyPositionList;
                bindDataForStickyView(((Integer) state.get(state.size() - 1)).intValue(), recyclerView.getMeasuredWidth());
                drawStickyItemView(canvas);
            }
        }
    }

    private void clearStickyPositionList() {
        if (this.mLayoutManager.findFirstVisibleItemPosition() == 0) {
            this.mStickyPositionList.clear();
        }
    }

    private View getNextStickyView(RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        View view = null;
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            if (this.mStickyView.isStickyView(childAt)) {
                i++;
                view = childAt;
            }
            if (i == 2) {
                break;
            }
        }
        if (i >= 2) {
            return view;
        }
        return null;
    }

    private void bindDataForStickyView(int i, int i2) {
        ViewHolder viewHolder = this.mViewHolder;
        if (viewHolder != null) {
            this.mBindDataPosition = i;
            this.mAdapter.onBindViewHolder(viewHolder, this.mBindDataPosition);
            measureLayoutStickyItemView(i2);
            this.mStickyItemViewHeight = this.mViewHolder.itemView.getBottom() - this.mViewHolder.itemView.getTop();
        }
    }

    private void cacheStickyViewPosition(int i) {
        i = getStickyViewPositionOfRecyclerView(i);
        if (!this.mStickyPositionList.contains(Integer.valueOf(i))) {
            this.mStickyPositionList.add(Integer.valueOf(i));
        }
    }

    private int getStickyViewPositionOfRecyclerView(int i) {
        return this.mLayoutManager.findFirstVisibleItemPosition() + i;
    }

    private void getStickyViewHolder(RecyclerView recyclerView) {
        if (this.mAdapter == null) {
            this.mAdapter = recyclerView.getAdapter();
            this.mViewHolder = this.mAdapter.onCreateViewHolder(recyclerView, this.mStickyView.getStickViewType());
            this.mStickyItemView = this.mViewHolder.itemView;
        }
    }

    private void measureLayoutStickyItemView(int i) {
        View view = this.mStickyItemView;
        if (view == null) {
            return;
        }
        if (view.isLayoutRequested()) {
            int makeMeasureSpec;
            i = MeasureSpec.makeMeasureSpec(i, 1073741824);
            LayoutParams layoutParams = this.mStickyItemView.getLayoutParams();
            if (layoutParams != null) {
                int i2 = layoutParams.height;
                if (i2 > 0) {
                    makeMeasureSpec = MeasureSpec.makeMeasureSpec(i2, 1073741824);
                    this.mStickyItemView.measure(i, makeMeasureSpec);
                    i = this.mStickyItemView;
                    i.layout(0, 0, i.getMeasuredWidth(), this.mStickyItemView.getMeasuredHeight());
                }
            }
            makeMeasureSpec = MeasureSpec.makeMeasureSpec(0, 0);
            this.mStickyItemView.measure(i, makeMeasureSpec);
            i = this.mStickyItemView;
            i.layout(0, 0, i.getMeasuredWidth(), this.mStickyItemView.getMeasuredHeight());
        }
    }

    private void drawStickyItemView(Canvas canvas) {
        if (this.mStickyItemView != null) {
            int save = canvas.save();
            canvas.translate(0.0f, (float) (-this.mStickyItemViewMarginTop));
            this.mStickyItemView.draw(canvas);
            canvas.restoreToCount(save);
        }
    }
}
