package com.slzhibo.library.utils.adapter.listener;

import android.os.Build.VERSION;
import android.view.GestureDetector.OnGestureListener;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnItemTouchListener;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.Set;

public abstract class SimpleClickListener implements OnItemTouchListener {
    public static String TAG = "SimpleClickListener";
    protected BaseQuickAdapter baseQuickAdapter;
    private GestureDetectorCompat mGestureDetector;
    private boolean mIsPrepressed = false;
    private boolean mIsShowPress = false;
    private View mPressedView = null;
    private RecyclerView recyclerView;

    private class ItemTouchHelperGestureListener implements OnGestureListener {
        private RecyclerView recyclerView;

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        public boolean onDown(MotionEvent motionEvent) {
            SimpleClickListener.this.mIsPrepressed = true;
            SimpleClickListener.this.mPressedView = this.recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            return null;
        }

        public void onShowPress(MotionEvent motionEvent) {
            if (SimpleClickListener.this.mIsPrepressed != null && SimpleClickListener.this.mPressedView != null) {
                SimpleClickListener.this.mIsShowPress = true;
            }
        }

        ItemTouchHelperGestureListener(RecyclerView recyclerView) {
            this.recyclerView = recyclerView;
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (SimpleClickListener.this.mIsPrepressed && SimpleClickListener.this.mPressedView != null) {
                if (this.recyclerView.getScrollState() != 0) {
                    return false;
                }
                View access$100 = SimpleClickListener.this.mPressedView;
                BaseViewHolder baseViewHolder = (BaseViewHolder) this.recyclerView.getChildViewHolder(access$100);
                int adapterPosition = baseViewHolder.getAdapterPosition();
                if (adapterPosition == -1 || SimpleClickListener.this.isHeaderOrFooterPosition(adapterPosition)) {
                    return false;
                }
                adapterPosition -= SimpleClickListener.this.baseQuickAdapter.getHeaderLayoutCount();
                Set<Integer> childClickViewIds = baseViewHolder.getChildClickViewIds();
                Set nestViews = baseViewHolder.getNestViews();
                View findViewById;
                if (childClickViewIds == null || childClickViewIds.size() <= 0) {
                    SimpleClickListener.this.setPressViewHotSpot(motionEvent, access$100);
                    SimpleClickListener.this.mPressedView.setPressed(true);
                    if (childClickViewIds != null && childClickViewIds.size() > null) {
                        for (Integer intValue : childClickViewIds) {
                            findViewById = access$100.findViewById(intValue.intValue());
                            if (findViewById != null) {
                                findViewById.setPressed(false);
                            }
                        }
                    }
                    motionEvent = SimpleClickListener.this;
                    motionEvent.onItemClick(motionEvent.baseQuickAdapter, access$100, adapterPosition);
                } else {
                    for (Integer num : childClickViewIds) {
                        View findViewById2 = access$100.findViewById(num.intValue());
                        if (findViewById2 != null) {
                            if (!SimpleClickListener.this.inRangeOfView(findViewById2, motionEvent) || !findViewById2.isEnabled()) {
                                findViewById2.setPressed(false);
                            } else if (nestViews != null && nestViews.contains(num)) {
                                return false;
                            } else {
                                SimpleClickListener.this.setPressViewHotSpot(motionEvent, findViewById2);
                                findViewById2.setPressed(true);
                                motionEvent = SimpleClickListener.this;
                                motionEvent.onItemChildClick(motionEvent.baseQuickAdapter, findViewById2, adapterPosition);
                                resetPressedView(findViewById2);
                                return true;
                            }
                        }
                    }
                    SimpleClickListener.this.setPressViewHotSpot(motionEvent, access$100);
                    SimpleClickListener.this.mPressedView.setPressed(true);
                    for (Integer intValue2 : childClickViewIds) {
                        findViewById = access$100.findViewById(intValue2.intValue());
                        if (findViewById != null) {
                            findViewById.setPressed(false);
                        }
                    }
                    motionEvent = SimpleClickListener.this;
                    motionEvent.onItemClick(motionEvent.baseQuickAdapter, access$100, adapterPosition);
                }
                resetPressedView(access$100);
            }
            return true;
        }

        private void resetPressedView(final View view) {
            if (view != null) {
                view.postDelayed(new Runnable() {
                    public void run() {
                        View view = view;
                        if (view != null) {
                            view.setPressed(false);
                        }
                    }
                }, 50);
            }
            SimpleClickListener.this.mIsPrepressed = false;
            SimpleClickListener.this.mPressedView = null;
        }

        public void onLongPress(MotionEvent motionEvent) {
            if (this.recyclerView.getScrollState() == 0 && SimpleClickListener.this.mIsPrepressed && SimpleClickListener.this.mPressedView != null) {
                SimpleClickListener.this.mPressedView.performHapticFeedback(0);
                BaseViewHolder baseViewHolder = (BaseViewHolder) this.recyclerView.getChildViewHolder(SimpleClickListener.this.mPressedView);
                int adapterPosition = baseViewHolder.getAdapterPosition();
                if (!(adapterPosition == -1 || SimpleClickListener.this.isHeaderOrFooterPosition(adapterPosition))) {
                    SimpleClickListener simpleClickListener;
                    Object obj;
                    View findViewById;
                    Set<Integer> itemChildLongClickViewIds = baseViewHolder.getItemChildLongClickViewIds();
                    Set nestViews = baseViewHolder.getNestViews();
                    if (itemChildLongClickViewIds != null && itemChildLongClickViewIds.size() > 0) {
                        for (Integer num : itemChildLongClickViewIds) {
                            View findViewById2 = SimpleClickListener.this.mPressedView.findViewById(num.intValue());
                            if (SimpleClickListener.this.inRangeOfView(findViewById2, motionEvent) && findViewById2.isEnabled()) {
                                if (nestViews == null || !nestViews.contains(num)) {
                                    SimpleClickListener.this.setPressViewHotSpot(motionEvent, findViewById2);
                                    simpleClickListener = SimpleClickListener.this;
                                    BaseQuickAdapter baseQuickAdapter = simpleClickListener.baseQuickAdapter;
                                    simpleClickListener.onItemChildLongClick(baseQuickAdapter, findViewById2, adapterPosition - baseQuickAdapter.getHeaderLayoutCount());
                                    findViewById2.setPressed(true);
                                    SimpleClickListener.this.mIsShowPress = true;
                                }
                                obj = 1;
                                if (obj == null) {
                                    simpleClickListener = SimpleClickListener.this;
                                    simpleClickListener.onItemLongClick(simpleClickListener.baseQuickAdapter, simpleClickListener.mPressedView, adapterPosition - SimpleClickListener.this.baseQuickAdapter.getHeaderLayoutCount());
                                    simpleClickListener = SimpleClickListener.this;
                                    simpleClickListener.setPressViewHotSpot(motionEvent, simpleClickListener.mPressedView);
                                    SimpleClickListener.this.mPressedView.setPressed(true);
                                    if (itemChildLongClickViewIds != null) {
                                        for (Integer intValue : itemChildLongClickViewIds) {
                                            findViewById = SimpleClickListener.this.mPressedView.findViewById(intValue.intValue());
                                            if (findViewById != null) {
                                                findViewById.setPressed(false);
                                            }
                                        }
                                    }
                                    SimpleClickListener.this.mIsShowPress = true;
                                }
                            }
                        }
                    }
                    obj = null;
                    if (obj == null) {
                        simpleClickListener = SimpleClickListener.this;
                        simpleClickListener.onItemLongClick(simpleClickListener.baseQuickAdapter, simpleClickListener.mPressedView, adapterPosition - SimpleClickListener.this.baseQuickAdapter.getHeaderLayoutCount());
                        simpleClickListener = SimpleClickListener.this;
                        simpleClickListener.setPressViewHotSpot(motionEvent, simpleClickListener.mPressedView);
                        SimpleClickListener.this.mPressedView.setPressed(true);
                        if (itemChildLongClickViewIds != null) {
                            while (motionEvent.hasNext()) {
                                findViewById = SimpleClickListener.this.mPressedView.findViewById(intValue.intValue());
                                if (findViewById != null) {
                                    findViewById.setPressed(false);
                                }
                            }
                        }
                        SimpleClickListener.this.mIsShowPress = true;
                    }
                }
            }
        }
    }

    private boolean isHeaderOrFooterView(int i) {
        if (!(i == 1365 || i == 273 || i == 819)) {
            if (i != 546) {
                return false;
            }
        }
        return true;
    }

    public abstract void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

    public abstract void onItemChildLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

    public abstract void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

    public abstract void onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            this.recyclerView = recyclerView;
            this.baseQuickAdapter = (BaseQuickAdapter) this.recyclerView.getAdapter();
            this.mGestureDetector = new GestureDetectorCompat(this.recyclerView.getContext(), new ItemTouchHelperGestureListener(this.recyclerView));
        } else if (recyclerView2 != recyclerView) {
            this.recyclerView = recyclerView;
            this.baseQuickAdapter = (BaseQuickAdapter) this.recyclerView.getAdapter();
            this.mGestureDetector = new GestureDetectorCompat(this.recyclerView.getContext(), new ItemTouchHelperGestureListener(this.recyclerView));
        }
        if (this.mGestureDetector.onTouchEvent(motionEvent) == null && motionEvent.getActionMasked() == 1 && this.mIsShowPress != null) {
            recyclerView = this.mPressedView;
            if (recyclerView != null) {
                BaseViewHolder baseViewHolder = (BaseViewHolder) this.recyclerView.getChildViewHolder(recyclerView);
                if (baseViewHolder == null || isHeaderOrFooterView(baseViewHolder.getItemViewType()) == null) {
                    this.mPressedView.setPressed(false);
                }
            }
            this.mIsShowPress = false;
            this.mIsPrepressed = false;
        }
        return false;
    }

    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.mGestureDetector.onTouchEvent(motionEvent);
    }

    private void setPressViewHotSpot(MotionEvent motionEvent, View view) {
        if (VERSION.SDK_INT >= 21 && view != null && view.getBackground() != null) {
            view.getBackground().setHotspot(motionEvent.getRawX(), motionEvent.getY() - view.getY());
        }
    }

    public boolean inRangeOfView(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        if (view == null) {
            return false;
        }
        if (!view.isShown()) {
            return false;
        }
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        if (motionEvent.getRawX() < ((float) i) || motionEvent.getRawX() > ((float) (i + view.getWidth())) || motionEvent.getRawY() < ((float) i2) || motionEvent.getRawY() > ((float) (i2 + view.getHeight()))) {
            return false;
        }
        return true;
    }

    private boolean isHeaderOrFooterPosition(int i) {
        boolean z = false;
        if (this.baseQuickAdapter == null) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                return false;
            }
            this.baseQuickAdapter = (BaseQuickAdapter) recyclerView.getAdapter();
        }
        i = this.baseQuickAdapter.getItemViewType(i);
        if (i == 1365 || i == 273 || i == 819 || i == 546) {
            z = true;
        }
        return z;
    }
}
