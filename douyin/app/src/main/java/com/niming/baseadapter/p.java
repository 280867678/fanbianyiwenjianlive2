package com.niming.baseadapter;

import android.animation.Animator;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.i;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.baseadapter.r.b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RecyclerSupportAdapter.java */
/* loaded from: classes2.dex */
public abstract class p<T> extends RecyclerView.Adapter<c> implements k<T, c>, h, i, g {
    final String TAG;
    private final int TYPE_FOOTER;
    private final int TYPE_HEADER;
    private Context mContext;
    protected List<T> mData;
    private long mDuration;
    View mFooter;
    View mHeader;
    private Interpolator mInterpolator;
    private int mLastPosition;
    private b mLoadAnimation;
    private boolean mLoadAnimationEnabled;
    j<T> mMulItemViewType;
    private boolean mOnlyOnce;
    RecyclerView mRecyclerView;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecyclerSupportAdapter.java */
    /* loaded from: classes2.dex */
    public class a extends GridLayoutManager.b {
        final /* synthetic */ RecyclerView.m e;
        final /* synthetic */ GridLayoutManager.b f;

        a(RecyclerView.m mVar, GridLayoutManager.b bVar) {
            this.e = mVar;
            this.f = bVar;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int a(int i) {
            if (p.this.isHeaderView(i) || p.this.isFooterView(i)) {
                return ((GridLayoutManager) this.e).f();
            }
            return this.f.a(i);
        }
    }

    public p(Context context) {
        this.TYPE_HEADER = i.u;
        this.TYPE_FOOTER = -257;
        this.mInterpolator = new LinearInterpolator();
        this.mDuration = 300L;
        this.mOnlyOnce = true;
        this.mLastPosition = -1;
        this.TAG = "BaseAdapter";
        this.mContext = context;
        this.mData = new ArrayList();
        this.mMulItemViewType = offerMultiItemViewType();
    }

    private void ifGridLayoutManager() {
        if (hasHeaderView() || hasFooterView()) {
            RecyclerView.m layoutManager = getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                gridLayoutManager.a(new a(layoutManager, gridLayoutManager.g()));
            }
        }
    }

    private void setLayoutParams(View view) {
        if (hasHeaderView() || hasFooterView()) {
            RecyclerView.m layoutManager = getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                view.setLayoutParams(new StaggeredGridLayoutManager.LayoutParams(-1, -2));
            } else if (layoutManager instanceof GridLayoutManager) {
                view.setLayoutParams(new GridLayoutManager.LayoutParams(-1, -2));
            } else {
                view.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            }
        }
    }

    public void addFooterView(View view) {
        if (!hasFooterView()) {
            this.mFooter = view;
            setLayoutParams(this.mFooter);
            ifGridLayoutManager();
            notifyItemInserted(getItemCount() - 1);
            return;
        }
        throw new IllegalStateException("You have already added a footer view.");
    }

    public void addHeaderView(View view) {
        if (!hasHeaderView()) {
            this.mHeader = view;
            setLayoutParams(this.mHeader);
            ifGridLayoutManager();
            notifyItemInserted(0);
            return;
        }
        throw new IllegalStateException("You have already added a header view.");
    }

    @Override // com.niming.baseadapter.g
    public void addLoadAnimation(RecyclerView.a0 a0Var) {
        Animator[] a2;
        if (this.mLoadAnimationEnabled && Build.VERSION.SDK_INT >= 11) {
            if (!this.mOnlyOnce || a0Var.getLayoutPosition() > this.mLastPosition) {
                b bVar = this.mLoadAnimation;
                if (bVar == null) {
                    bVar = new com.niming.baseadapter.r.a();
                }
                for (Animator animator : bVar.a(a0Var.itemView)) {
                    animator.setInterpolator(this.mInterpolator);
                    animator.setDuration(this.mDuration).start();
                }
                this.mLastPosition = a0Var.getLayoutPosition();
            }
        }
    }

    @Override // com.niming.baseadapter.g
    public void cancelLoadAnimation() {
        this.mLoadAnimationEnabled = false;
        this.mLoadAnimation = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract View createItemView(Context context, int i, ViewGroup viewGroup);

    @Override // com.niming.baseadapter.g
    public void enableLoadAnimation() {
        enableLoadAnimation(this.mDuration, new com.niming.baseadapter.r.a());
    }

    public Context getContext() {
        return this.mContext;
    }

    public List<T> getData() {
        return this.mData;
    }

    @Override // com.niming.baseadapter.h
    public View getFooterView() {
        return this.mFooter;
    }

    @Override // com.niming.baseadapter.h
    public View getHeaderView() {
        return this.mHeader;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<T> list = this.mData;
        int size = list == null ? 0 : list.size();
        if (hasHeaderView()) {
            size++;
        }
        return hasFooterView() ? size + 1 : size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (isHeaderView(i)) {
            return i.u;
        }
        if (isFooterView(i)) {
            return -257;
        }
        if (this.mMulItemViewType == null) {
            return 0;
        }
        if (hasHeaderView()) {
            i--;
        }
        return this.mMulItemViewType.getItemViewType(i, this.mData.size() == 0 ? null : this.mData.get(i));
    }

    @Override // com.niming.baseadapter.i
    public RecyclerView.m getLayoutManager() {
        if (hasLayoutManager()) {
            return this.mRecyclerView.getLayoutManager();
        }
        return null;
    }

    public int getRealPosition(int i) {
        return hasHeaderView() ? i + 1 : i;
    }

    public boolean hasFooterView() {
        return getFooterView() != null;
    }

    public boolean hasHeaderView() {
        return getHeaderView() != null;
    }

    @Override // com.niming.baseadapter.i
    public boolean hasLayoutManager() {
        RecyclerView recyclerView = this.mRecyclerView;
        return (recyclerView == null || recyclerView.getLayoutManager() == null) ? false : true;
    }

    @Override // com.niming.baseadapter.h
    public boolean isFooterView(int i) {
        return hasFooterView() && i == getItemCount() - 1;
    }

    @Override // com.niming.baseadapter.h
    public boolean isHeaderView(int i) {
        return hasHeaderView() && i == 0;
    }

    protected j<T> offerMultiItemViewType() {
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (!(recyclerView2 == null || recyclerView2 == recyclerView)) {
            Log.i("BaseAdapter", "Does not support multiple RecyclerViews now.");
        }
        this.mRecyclerView = recyclerView;
        ifGridLayoutManager();
    }

    protected abstract void onBindView(View view, int i, T t);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = null;
    }

    public boolean removeFooterView() {
        if (!hasFooterView()) {
            return false;
        }
        this.mFooter = null;
        notifyItemRemoved(getItemCount() - 1);
        return true;
    }

    public boolean removeHeaderView() {
        if (!hasHeaderView()) {
            return false;
        }
        this.mHeader = null;
        notifyItemRemoved(0);
        return true;
    }

    public void setData(List<T> list) {
        this.mData = list;
        notifyDataSetChanged();
    }

    @Override // com.niming.baseadapter.g
    public void setOnlyOnce(boolean z) {
        this.mOnlyOnce = z;
    }

    @Override // com.niming.baseadapter.g
    public void enableLoadAnimation(long j, b bVar) {
        if (j > 0) {
            this.mDuration = j;
        } else {
            Log.w("BaseAdapter", "Invalid animation duration");
        }
        this.mLoadAnimationEnabled = true;
        this.mLoadAnimation = bVar;
    }

    public void onBindViewHolder(c cVar, int i) {
        T t;
        int itemViewType = getItemViewType(i);
        if (itemViewType != -256 && itemViewType != -257) {
            View view = cVar.itemView;
            int i2 = hasHeaderView() ? i - 1 : i;
            if (this.mData.size() == 0 || (!hasHeaderView() && i >= this.mData.size())) {
                t = null;
            } else {
                List<T> list = this.mData;
                if (hasHeaderView()) {
                    i--;
                }
                t = list.get(i);
            }
            onBindView(view, i2, t);
            addLoadAnimation(cVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public c onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == -256 && hasHeaderView()) {
            return new c(getHeaderView());
        }
        if (i != -257 || !hasFooterView()) {
            return new c(createItemView(this.mContext, i, viewGroup));
        }
        return new c(getFooterView());
    }

    public void onViewAttachedToWindow(c cVar) {
        ViewGroup.LayoutParams layoutParams;
        if ((isHeaderView(cVar.getLayoutPosition()) || isFooterView(cVar.getLayoutPosition())) && (layoutParams = cVar.itemView.getLayoutParams()) != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).a(true);
        }
    }

    public p(Context context, List<T> list) {
        this.TYPE_HEADER = i.u;
        this.TYPE_FOOTER = -257;
        this.mInterpolator = new LinearInterpolator();
        this.mDuration = 300L;
        this.mOnlyOnce = true;
        this.mLastPosition = -1;
        this.TAG = "BaseAdapter";
        this.mContext = context;
        this.mData = list == null ? new ArrayList<>() : list;
        this.mMulItemViewType = offerMultiItemViewType();
    }

    public p(Context context, List<T> list, j<T> jVar) {
        this.TYPE_HEADER = i.u;
        this.TYPE_FOOTER = -257;
        this.mInterpolator = new LinearInterpolator();
        this.mDuration = 300L;
        this.mOnlyOnce = true;
        this.mLastPosition = -1;
        this.TAG = "BaseAdapter";
        this.mContext = context;
        this.mData = list == null ? new ArrayList<>() : list;
        this.mMulItemViewType = jVar == null ? offerMultiItemViewType() : jVar;
    }
}
