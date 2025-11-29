package com.niming.baseadapter;

import android.animation.Animator;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.InputDeviceCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.baseadapter.p266a.AlphaInAnimation;
import com.niming.baseadapter.p266a.BaseAnimation;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.baseadapter.p */
/* loaded from: classes2.dex */
public abstract class RecyclerSupportAdapter<T> extends RecyclerView.AbstractC0805a<BaseViewHolder> implements IAnimation, IHeaderFooter, ILayoutManager, IViewBindData<T, BaseViewHolder> {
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
    private BaseAnimation mLoadAnimation;
    private boolean mLoadAnimationEnabled;
    IMulItemViewType<T> mMulItemViewType;
    private boolean mOnlyOnce;
    RecyclerView mRecyclerView;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract View createItemView(Context context, int i, ViewGroup viewGroup);

    protected IMulItemViewType<T> offerMultiItemViewType() {
        return null;
    }

    protected abstract void onBindView(View view, int i, T t);

    public RecyclerSupportAdapter(Context context) {
        this.TYPE_HEADER = InputDeviceCompat.f4092u;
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

    public RecyclerSupportAdapter(Context context, List<T> list) {
        this.TYPE_HEADER = InputDeviceCompat.f4092u;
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

    public RecyclerSupportAdapter(Context context, List<T> list, IMulItemViewType<T> jVar) {
        this.TYPE_HEADER = InputDeviceCompat.f4092u;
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

    public Context getContext() {
        return this.mContext;
    }

    public List<T> getData() {
        return this.mData;
    }

    public void setData(List<T> list) {
        this.mData = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        List<T> list = this.mData;
        int size = list == null ? 0 : list.size();
        if (hasHeaderView()) {
            size++;
        }
        return hasFooterView() ? size + 1 : size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemViewType(int i) {
        if (isHeaderView(i)) {
            return InputDeviceCompat.f4092u;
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

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public BaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == -256 && hasHeaderView()) {
            return new BaseViewHolder(getHeaderView());
        }
        if (i != -257 || !hasFooterView()) {
            return new BaseViewHolder(createItemView(this.mContext, i, viewGroup));
        }
        return new BaseViewHolder(getFooterView());
    }

    public void onBindViewHolder(BaseViewHolder cVar, int i) {
        T t;
        int itemViewType = getItemViewType(i);
        if (itemViewType != -256 && itemViewType != -257) {
            View view = cVar.f6243a;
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

    public int getRealPosition(int i) {
        return hasHeaderView() ? i + 1 : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (!(recyclerView2 == null || recyclerView2 == recyclerView)) {
            Log.i("BaseAdapter", "Does not support multiple RecyclerViews now.");
        }
        this.mRecyclerView = recyclerView;
        ifGridLayoutManager();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = null;
    }

    public void onViewAttachedToWindow(BaseViewHolder cVar) {
        ViewGroup.LayoutParams layoutParams;
        if ((isHeaderView(cVar.m32580e()) || isFooterView(cVar.m32580e())) && (layoutParams = cVar.f6243a.getLayoutParams()) != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).m32475a(true);
        }
    }

    @Override // com.niming.baseadapter.ILayoutManager
    public boolean hasLayoutManager() {
        RecyclerView recyclerView = this.mRecyclerView;
        return (recyclerView == null || recyclerView.getLayoutManager() == null) ? false : true;
    }

    @Override // com.niming.baseadapter.ILayoutManager
    public RecyclerView.AbstractC0811g getLayoutManager() {
        if (hasLayoutManager()) {
            return this.mRecyclerView.getLayoutManager();
        }
        return null;
    }

    @Override // com.niming.baseadapter.IHeaderFooter
    public View getHeaderView() {
        return this.mHeader;
    }

    @Override // com.niming.baseadapter.IHeaderFooter
    public View getFooterView() {
        return this.mFooter;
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

    private void setLayoutParams(View view) {
        if (hasHeaderView() || hasFooterView()) {
            RecyclerView.AbstractC0811g layoutManager = getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                view.setLayoutParams(new StaggeredGridLayoutManager.LayoutParams(-1, -2));
            } else if (layoutManager instanceof GridLayoutManager) {
                view.setLayoutParams(new GridLayoutManager.LayoutParams(-1, -2));
            } else {
                view.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            }
        }
    }

    public boolean removeHeaderView() {
        if (!hasHeaderView()) {
            return false;
        }
        this.mHeader = null;
        notifyItemRemoved(0);
        return true;
    }

    public boolean removeFooterView() {
        if (!hasFooterView()) {
            return false;
        }
        this.mFooter = null;
        notifyItemRemoved(getItemCount() - 1);
        return true;
    }

    public boolean hasHeaderView() {
        return getHeaderView() != null;
    }

    public boolean hasFooterView() {
        return getFooterView() != null;
    }

    @Override // com.niming.baseadapter.IHeaderFooter
    public boolean isHeaderView(int i) {
        return hasHeaderView() && i == 0;
    }

    @Override // com.niming.baseadapter.IHeaderFooter
    public boolean isFooterView(int i) {
        return hasFooterView() && i == getItemCount() - 1;
    }

    private void ifGridLayoutManager() {
        if (hasHeaderView() || hasFooterView()) {
            final RecyclerView.AbstractC0811g layoutManager = getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                final GridLayoutManager.AbstractC0790b b = gridLayoutManager.m33106b();
                gridLayoutManager.m33114a(new GridLayoutManager.AbstractC0790b() { // from class: com.niming.baseadapter.p.1
                    @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0790b
                    /* renamed from: a */
                    public int mo9814a(int i) {
                        if (RecyclerSupportAdapter.this.isHeaderView(i) || RecyclerSupportAdapter.this.isFooterView(i)) {
                            return ((GridLayoutManager) layoutManager).m33103c();
                        }
                        return b.mo9814a(i);
                    }
                });
            }
        }
    }

    @Override // com.niming.baseadapter.IAnimation
    public void enableLoadAnimation() {
        enableLoadAnimation(this.mDuration, new AlphaInAnimation());
    }

    @Override // com.niming.baseadapter.IAnimation
    public void enableLoadAnimation(long j, BaseAnimation bVar) {
        if (j > 0) {
            this.mDuration = j;
        } else {
            Log.w("BaseAdapter", "Invalid animation duration");
        }
        this.mLoadAnimationEnabled = true;
        this.mLoadAnimation = bVar;
    }

    @Override // com.niming.baseadapter.IAnimation
    public void cancelLoadAnimation() {
        this.mLoadAnimationEnabled = false;
        this.mLoadAnimation = null;
    }

    @Override // com.niming.baseadapter.IAnimation
    public void setOnlyOnce(boolean z) {
        this.mOnlyOnce = z;
    }

    @Override // com.niming.baseadapter.IAnimation
    public void addLoadAnimation(RecyclerView.AbstractC0832u uVar) {
        Animator[] a;
        if (this.mLoadAnimationEnabled && Build.VERSION.SDK_INT >= 11) {
            if (!this.mOnlyOnce || uVar.m32580e() > this.mLastPosition) {
                BaseAnimation bVar = this.mLoadAnimation;
                if (bVar == null) {
                    bVar = new AlphaInAnimation();
                }
                for (Animator animator : bVar.mo9843a(uVar.f6243a)) {
                    animator.setInterpolator(this.mInterpolator);
                    animator.setDuration(this.mDuration).start();
                }
                this.mLastPosition = uVar.m32580e();
            }
        }
    }
}
