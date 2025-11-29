package com.chad.library.adapter.base.listener;

import android.os.Build;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import java.util.HashSet;
import java.util.Set;
import p006b.p028g.p038l.C1103d;

/* loaded from: classes.dex */
public abstract class SimpleClickListener implements RecyclerView.AbstractC0694s {
    public static String TAG = "SimpleClickListener";
    protected BaseQuickAdapter baseQuickAdapter;
    private C1103d mGestureDetector;
    private boolean mIsPrepressed = false;
    private boolean mIsShowPress = false;
    private View mPressedView = null;
    private RecyclerView recyclerView;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ItemTouchHelperGestureListener implements GestureDetector.OnGestureListener {
        private RecyclerView recyclerView;

        ItemTouchHelperGestureListener(RecyclerView recyclerView) {
            SimpleClickListener.this = r1;
            this.recyclerView = recyclerView;
        }

        private void resetPressedView(final View view) {
            if (view != null) {
                view.postDelayed(new Runnable() { // from class: com.chad.library.adapter.base.listener.SimpleClickListener.ItemTouchHelperGestureListener.1
                    {
                        ItemTouchHelperGestureListener.this = this;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        View view2 = view;
                        if (view2 != null) {
                            view2.setPressed(false);
                        }
                    }
                }, 50L);
            }
            SimpleClickListener.this.mIsPrepressed = false;
            SimpleClickListener.this.mPressedView = null;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            SimpleClickListener.this.mIsPrepressed = true;
            SimpleClickListener.this.mPressedView = this.recyclerView.m24803S(motionEvent.getX(), motionEvent.getY());
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
        @Override // android.view.GestureDetector.OnGestureListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onLongPress(MotionEvent motionEvent) {
            boolean z;
            if (this.recyclerView.getScrollState() == 0 && SimpleClickListener.this.mIsPrepressed && SimpleClickListener.this.mPressedView != null) {
                SimpleClickListener.this.mPressedView.performHapticFeedback(0);
                BaseViewHolder baseViewHolder = (BaseViewHolder) this.recyclerView.m24763i0(SimpleClickListener.this.mPressedView);
                int adapterPosition = baseViewHolder.getAdapterPosition();
                if (adapterPosition == -1 || SimpleClickListener.this.isHeaderOrFooterPosition(adapterPosition)) {
                    return;
                }
                HashSet<Integer> itemChildLongClickViewIds = baseViewHolder.getItemChildLongClickViewIds();
                Set<Integer> nestViews = baseViewHolder.getNestViews();
                if (itemChildLongClickViewIds != null && itemChildLongClickViewIds.size() > 0) {
                    for (Integer num : itemChildLongClickViewIds) {
                        View findViewById = SimpleClickListener.this.mPressedView.findViewById(num.intValue());
                        if (SimpleClickListener.this.inRangeOfView(findViewById, motionEvent) && findViewById.isEnabled()) {
                            if (nestViews == null || !nestViews.contains(num)) {
                                SimpleClickListener.this.setPressViewHotSpot(motionEvent, findViewById);
                                SimpleClickListener simpleClickListener = SimpleClickListener.this;
                                BaseQuickAdapter baseQuickAdapter = simpleClickListener.baseQuickAdapter;
                                simpleClickListener.onItemChildLongClick(baseQuickAdapter, findViewById, adapterPosition - baseQuickAdapter.getHeaderLayoutCount());
                                findViewById.setPressed(true);
                                SimpleClickListener.this.mIsShowPress = true;
                            }
                            z = true;
                            if (!z) {
                                return;
                            }
                            SimpleClickListener simpleClickListener2 = SimpleClickListener.this;
                            simpleClickListener2.onItemLongClick(simpleClickListener2.baseQuickAdapter, simpleClickListener2.mPressedView, adapterPosition - SimpleClickListener.this.baseQuickAdapter.getHeaderLayoutCount());
                            SimpleClickListener simpleClickListener3 = SimpleClickListener.this;
                            simpleClickListener3.setPressViewHotSpot(motionEvent, simpleClickListener3.mPressedView);
                            SimpleClickListener.this.mPressedView.setPressed(true);
                            if (itemChildLongClickViewIds != null) {
                                for (Integer num2 : itemChildLongClickViewIds) {
                                    View findViewById2 = SimpleClickListener.this.mPressedView.findViewById(num2.intValue());
                                    if (findViewById2 != null) {
                                        findViewById2.setPressed(false);
                                    }
                                }
                            }
                            SimpleClickListener.this.mIsShowPress = true;
                            return;
                        }
                    }
                }
                z = false;
                if (!z) {
                }
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
            if (!SimpleClickListener.this.mIsPrepressed || SimpleClickListener.this.mPressedView == null) {
                return;
            }
            SimpleClickListener.this.mIsShowPress = true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (SimpleClickListener.this.mIsPrepressed && SimpleClickListener.this.mPressedView != null) {
                if (this.recyclerView.getScrollState() != 0) {
                    return false;
                }
                View view = SimpleClickListener.this.mPressedView;
                BaseViewHolder baseViewHolder = (BaseViewHolder) this.recyclerView.m24763i0(view);
                int adapterPosition = baseViewHolder.getAdapterPosition();
                if (adapterPosition == -1 || SimpleClickListener.this.isHeaderOrFooterPosition(adapterPosition)) {
                    return false;
                }
                int headerLayoutCount = adapterPosition - SimpleClickListener.this.baseQuickAdapter.getHeaderLayoutCount();
                HashSet<Integer> childClickViewIds = baseViewHolder.getChildClickViewIds();
                Set<Integer> nestViews = baseViewHolder.getNestViews();
                if (childClickViewIds == null || childClickViewIds.size() <= 0) {
                    SimpleClickListener.this.setPressViewHotSpot(motionEvent, view);
                    SimpleClickListener.this.mPressedView.setPressed(true);
                    if (childClickViewIds != null && childClickViewIds.size() > 0) {
                        for (Integer num : childClickViewIds) {
                            View findViewById = view.findViewById(num.intValue());
                            if (findViewById != null) {
                                findViewById.setPressed(false);
                            }
                        }
                    }
                } else {
                    for (Integer num2 : childClickViewIds) {
                        View findViewById2 = view.findViewById(num2.intValue());
                        if (findViewById2 != null) {
                            if (SimpleClickListener.this.inRangeOfView(findViewById2, motionEvent) && findViewById2.isEnabled()) {
                                if (nestViews != null && nestViews.contains(num2)) {
                                    return false;
                                }
                                SimpleClickListener.this.setPressViewHotSpot(motionEvent, findViewById2);
                                findViewById2.setPressed(true);
                                SimpleClickListener simpleClickListener = SimpleClickListener.this;
                                simpleClickListener.onItemChildClick(simpleClickListener.baseQuickAdapter, findViewById2, headerLayoutCount);
                                resetPressedView(findViewById2);
                                return true;
                            }
                            findViewById2.setPressed(false);
                        }
                    }
                    SimpleClickListener.this.setPressViewHotSpot(motionEvent, view);
                    SimpleClickListener.this.mPressedView.setPressed(true);
                    for (Integer num3 : childClickViewIds) {
                        View findViewById3 = view.findViewById(num3.intValue());
                        if (findViewById3 != null) {
                            findViewById3.setPressed(false);
                        }
                    }
                }
                SimpleClickListener simpleClickListener2 = SimpleClickListener.this;
                simpleClickListener2.onItemClick(simpleClickListener2.baseQuickAdapter, view, headerLayoutCount);
                resetPressedView(view);
            }
            return true;
        }
    }

    public boolean isHeaderOrFooterPosition(int i) {
        if (this.baseQuickAdapter == null) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                return false;
            }
            this.baseQuickAdapter = (BaseQuickAdapter) recyclerView.getAdapter();
        }
        int itemViewType = this.baseQuickAdapter.getItemViewType(i);
        return itemViewType == 1365 || itemViewType == 273 || itemViewType == 819 || itemViewType == 546;
    }

    private boolean isHeaderOrFooterView(int i) {
        return i == 1365 || i == 273 || i == 819 || i == 546;
    }

    public void setPressViewHotSpot(MotionEvent motionEvent, View view) {
        if (Build.VERSION.SDK_INT < 21 || view == null || view.getBackground() == null) {
            return;
        }
        view.getBackground().setHotspot(motionEvent.getRawX(), motionEvent.getY() - view.getY());
    }

    public boolean inRangeOfView(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        if (view != null && view.isShown()) {
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            if (motionEvent.getRawX() >= i && motionEvent.getRawX() <= i + view.getWidth() && motionEvent.getRawY() >= i2 && motionEvent.getRawY() <= i2 + view.getHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0694s
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        C1103d c1103d;
        View view;
        BaseViewHolder baseViewHolder;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            if (recyclerView2 != recyclerView) {
                this.recyclerView = recyclerView;
                this.baseQuickAdapter = (BaseQuickAdapter) recyclerView.getAdapter();
                c1103d = new C1103d(this.recyclerView.getContext(), new ItemTouchHelperGestureListener(this.recyclerView));
            }
            if (!this.mGestureDetector.m22852a(motionEvent) && motionEvent.getActionMasked() == 1 && this.mIsShowPress) {
                view = this.mPressedView;
                if (view != null && ((baseViewHolder = (BaseViewHolder) this.recyclerView.m24763i0(view)) == null || !isHeaderOrFooterView(baseViewHolder.getItemViewType()))) {
                    this.mPressedView.setPressed(false);
                }
                this.mIsShowPress = false;
                this.mIsPrepressed = false;
            }
            return false;
        }
        this.recyclerView = recyclerView;
        this.baseQuickAdapter = (BaseQuickAdapter) recyclerView.getAdapter();
        c1103d = new C1103d(this.recyclerView.getContext(), new ItemTouchHelperGestureListener(this.recyclerView));
        this.mGestureDetector = c1103d;
        if (!this.mGestureDetector.m22852a(motionEvent)) {
            view = this.mPressedView;
            if (view != null) {
                this.mPressedView.setPressed(false);
            }
            this.mIsShowPress = false;
            this.mIsPrepressed = false;
        }
        return false;
    }

    public abstract void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

    public abstract void onItemChildLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

    public abstract void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

    public abstract void onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0694s
    /* renamed from: onRequestDisallowInterceptTouchEvent */
    public void mo13815x839c8bb2(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0694s
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.mGestureDetector.m22852a(motionEvent);
    }
}
