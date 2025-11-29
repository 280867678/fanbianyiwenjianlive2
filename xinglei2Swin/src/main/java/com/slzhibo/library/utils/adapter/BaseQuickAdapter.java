package com.slzhibo.library.utils.adapter;

import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.DiffUtil.DiffResult;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.adapter.animation.AlphaInAnimation;
import com.slzhibo.library.utils.adapter.animation.BaseAnimation;
import com.slzhibo.library.utils.adapter.animation.ScaleInAnimation;
import com.slzhibo.library.utils.adapter.animation.SlideInBottomAnimation;
import com.slzhibo.library.utils.adapter.animation.SlideInLeftAnimation;
import com.slzhibo.library.utils.adapter.animation.SlideInRightAnimation;
import com.slzhibo.library.utils.adapter.diff.BaseQuickAdapterListUpdateCallback;
import com.slzhibo.library.utils.adapter.diff.BaseQuickDiffCallback;
import com.slzhibo.library.utils.adapter.entity.IExpandable;
import com.slzhibo.library.utils.adapter.loadmore.LoadMoreView;
import com.slzhibo.library.utils.adapter.loadmore.SimpleLoadMoreView;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class BaseQuickAdapter<T, K extends BaseViewHolder> extends Adapter<K> {
    public static final int ALPHAIN = 1;
    public static final int EMPTY_VIEW = 1365;
    public static final int FOOTER_VIEW = 819;
    public static final int HEADER_VIEW = 273;
    public static final int LOADING_VIEW = 546;
    public static final int SCALEIN = 2;
    public static final int SLIDEIN_BOTTOM = 3;
    public static final int SLIDEIN_LEFT = 4;
    public static final int SLIDEIN_RIGHT = 5;
    protected static final String TAG = "BaseQuickAdapter";
    private boolean footerViewAsFlow;
    private boolean headerViewAsFlow;
    protected Context mContext;
    private BaseAnimation mCustomAnimation;
    protected List<T> mData;
    private int mDuration;
    private FrameLayout mEmptyLayout;
    private boolean mEnableLoadMoreEndClick;
    private boolean mFirstOnlyEnable;
    private boolean mFootAndEmptyEnable;
    private LinearLayout mFooterLayout;
    private boolean mHeadAndEmptyEnable;
    private LinearLayout mHeaderLayout;
    private Interpolator mInterpolator;
    private boolean mIsUseEmpty;
    private int mLastPosition;
    protected LayoutInflater mLayoutInflater;
    protected int mLayoutResId;
    private boolean mLoadMoreEnable;
    private LoadMoreView mLoadMoreView;
    private boolean mLoading;
    private boolean mNextLoadEnable;
    private OnItemChildClickListener mOnItemChildClickListener;
    private OnItemChildLongClickListener mOnItemChildLongClickListener;
    private OnItemClickListener mOnItemClickListener;
    private OnItemLongClickListener mOnItemLongClickListener;
    private boolean mOpenAnimationEnable;
    private int mPreLoadNumber;
    private RecyclerView mRecyclerView;
    private RequestLoadMoreListener mRequestLoadMoreListener;
    private BaseAnimation mSelectAnimation;
    private SpanSizeLookup mSpanSizeLookup;
    private int mStartUpFetchPosition;
    private boolean mUpFetchEnable;
    private UpFetchListener mUpFetchListener;
    private boolean mUpFetching;

    public interface OnItemChildClickListener {
        void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i);
    }

    public interface OnItemChildLongClickListener {
        boolean onItemChildLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i);
    }

    public interface OnItemClickListener {
        void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i);
    }

    public interface OnItemLongClickListener {
        boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i);
    }

    public interface RequestLoadMoreListener {
        void onLoadMoreRequested();
    }

    public interface SpanSizeLookup {
        int getSpanSize(GridLayoutManager gridLayoutManager, int i);
    }

    public interface UpFetchListener {
        void onUpFetch();
    }

    protected abstract void convert(@NonNull K k, T t);

    protected void convertPayloads(@NonNull K k, T t, @NonNull List<Object> list) {
    }

    public long getItemId(int i) {
        return (long) i;
    }

    protected boolean isFixedViewType(int i) {
        if (!(i == 1365 || i == 273 || i == 819)) {
            if (i != 546) {
                return false;
            }
        }
        return true;
    }

    protected RecyclerView getRecyclerView() {
        return this.mRecyclerView;
    }

    private void setRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
    }

    private void checkNotNull() {
        if (getRecyclerView() == null) {
            throw new IllegalStateException("please bind recyclerView first!");
        }
    }

    public void bindToRecyclerView(RecyclerView recyclerView) {
        if (getRecyclerView() != recyclerView) {
            setRecyclerView(recyclerView);
            getRecyclerView().setAdapter(this);
            return;
        }
        throw new IllegalStateException("Don't bind twice");
    }

    @Deprecated
    public void setOnLoadMoreListener(RequestLoadMoreListener requestLoadMoreListener) {
        openLoadMore(requestLoadMoreListener);
    }

    private void openLoadMore(RequestLoadMoreListener requestLoadMoreListener) {
        this.mRequestLoadMoreListener = requestLoadMoreListener;
        this.mNextLoadEnable = true;
        this.mLoadMoreEnable = true;
        this.mLoading = null;
    }

    public void setOnLoadMoreListener(RequestLoadMoreListener requestLoadMoreListener, RecyclerView recyclerView) {
        openLoadMore(requestLoadMoreListener);
        if (getRecyclerView() == null) {
            setRecyclerView(recyclerView);
        }
    }

    public void disableLoadMoreIfNotFullPage() {
        checkNotNull();
        disableLoadMoreIfNotFullPage(getRecyclerView());
    }

    public void disableLoadMoreIfNotFullPage(RecyclerView recyclerView) {
        setEnableLoadMore(false);
        if (recyclerView != null) {
            LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                if (layoutManager instanceof LinearLayoutManager) {
                    final LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    recyclerView.postDelayed(new Runnable() {
                        public void run() {
                            if (BaseQuickAdapter.this.isFullScreen(linearLayoutManager)) {
                                BaseQuickAdapter.this.setEnableLoadMore(true);
                            }
                        }
                    }, 50);
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    final StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                    recyclerView.postDelayed(new Runnable() {
                        public void run() {
                            int[] iArr = new int[staggeredGridLayoutManager.getSpanCount()];
                            staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(iArr);
                            if (BaseQuickAdapter.this.getTheBiggestNumber(iArr) + 1 != BaseQuickAdapter.this.getItemCount()) {
                                BaseQuickAdapter.this.setEnableLoadMore(true);
                            }
                        }
                    }, 50);
                }
            }
        }
    }

    private boolean isFullScreen(LinearLayoutManager linearLayoutManager) {
        if (linearLayoutManager.findLastCompletelyVisibleItemPosition() + 1 != getItemCount()) {
            return true;
        }
        if (linearLayoutManager.findFirstCompletelyVisibleItemPosition() != null) {
            return true;
        }
        return false;
    }

    private int getTheBiggestNumber(int[] iArr) {
        int i = -1;
        if (iArr != null) {
            if (iArr.length != 0) {
                for (int i2 : iArr) {
                    if (i2 > i) {
                        i = i2;
                    }
                }
            }
        }
        return i;
    }

    public void setUpFetchEnable(boolean z) {
        this.mUpFetchEnable = z;
    }

    public boolean isUpFetchEnable() {
        return this.mUpFetchEnable;
    }

    public void setStartUpFetchPosition(int i) {
        this.mStartUpFetchPosition = i;
    }

    private void autoUpFetch(int i) {
        if (!isUpFetchEnable()) {
            return;
        }
        if (!isUpFetching()) {
            if (i <= this.mStartUpFetchPosition) {
                i = this.mUpFetchListener;
                if (i != 0) {
                    i.onUpFetch();
                }
            }
        }
    }

    public boolean isUpFetching() {
        return this.mUpFetching;
    }

    public void setUpFetching(boolean z) {
        this.mUpFetching = z;
    }

    public void setUpFetchListener(UpFetchListener upFetchListener) {
        this.mUpFetchListener = upFetchListener;
    }

    public void setNotDoAnimationCount(int i) {
        this.mLastPosition = i;
    }

    public void setLoadMoreView(LoadMoreView loadMoreView) {
        this.mLoadMoreView = loadMoreView;
    }

    public int getLoadMoreViewCount() {
        if (this.mRequestLoadMoreListener != null) {
            if (this.mLoadMoreEnable) {
                if ((this.mNextLoadEnable || !this.mLoadMoreView.isLoadEndMoreGone()) && this.mData.size() != 0) {
                    return 1;
                }
                return 0;
            }
        }
        return 0;
    }

    public int getLoadMoreViewPosition() {
        return (getHeaderLayoutCount() + this.mData.size()) + getFooterLayoutCount();
    }

    public boolean isLoading() {
        return this.mLoading;
    }

    public void loadMoreEnd() {
        loadMoreEnd(false);
    }

    public void loadMoreEnd(boolean z) {
        if (getLoadMoreViewCount() != 0) {
            this.mLoading = false;
            this.mNextLoadEnable = false;
            this.mLoadMoreView.setLoadMoreEndGone(z);
            if (z) {
                notifyItemRemoved(getLoadMoreViewPosition());
            } else {
                this.mLoadMoreView.setLoadMoreStatus(4);
                notifyItemChanged(getLoadMoreViewPosition());
            }
        }
    }

    public void loadMoreComplete() {
        if (getLoadMoreViewCount() != 0) {
            this.mLoading = false;
            this.mNextLoadEnable = true;
            this.mLoadMoreView.setLoadMoreStatus(1);
            notifyItemChanged(getLoadMoreViewPosition());
        }
    }

    public void loadMoreFail() {
        if (getLoadMoreViewCount() != 0) {
            this.mLoading = false;
            this.mLoadMoreView.setLoadMoreStatus(3);
            notifyItemChanged(getLoadMoreViewPosition());
        }
    }

    public void setEnableLoadMore(boolean z) {
        int loadMoreViewCount = getLoadMoreViewCount();
        this.mLoadMoreEnable = z;
        z = getLoadMoreViewCount();
        if (loadMoreViewCount == 1) {
            if (!z) {
                notifyItemRemoved(getLoadMoreViewPosition());
            }
        } else if (z) {
            this.mLoadMoreView.setLoadMoreStatus(1);
            notifyItemInserted(getLoadMoreViewPosition());
        }
    }

    public boolean isLoadMoreEnable() {
        return this.mLoadMoreEnable;
    }

    public void setDuration(int i) {
        this.mDuration = i;
    }

    public final void refreshNotifyItemChanged(int i) {
        notifyItemChanged(i + getHeaderLayoutCount());
    }

    public final void refreshNotifyItemChanged(int i, @Nullable Object obj) {
        notifyItemChanged(i + getHeaderLayoutCount(), obj);
    }

    public BaseQuickAdapter(@LayoutRes int i, @Nullable List<T> list) {
        this.mNextLoadEnable = false;
        this.mLoadMoreEnable = false;
        this.mLoading = false;
        this.mLoadMoreView = new SimpleLoadMoreView();
        this.mEnableLoadMoreEndClick = false;
        this.mFirstOnlyEnable = true;
        this.mOpenAnimationEnable = false;
        this.mInterpolator = new LinearInterpolator();
        this.mDuration = 300;
        this.mLastPosition = -1;
        this.mSelectAnimation = new AlphaInAnimation();
        this.mIsUseEmpty = true;
        this.mPreLoadNumber = 1;
        this.mStartUpFetchPosition = 1;
        if (list == null) {
            list = new ArrayList();
        }
        this.mData = list;
        if (i != 0) {
            this.mLayoutResId = i;
        }
    }

    public BaseQuickAdapter(@Nullable List<T> list) {
        this(0, list);
    }

    public BaseQuickAdapter(@LayoutRes int i) {
        this(i, null);
    }

    public void setNewData(@Nullable List<T> list) {
        if (list == null) {
            list = new ArrayList();
        }
        this.mData = list;
        if (this.mRequestLoadMoreListener != null) {
            this.mNextLoadEnable = true;
            this.mLoadMoreEnable = true;
            this.mLoading = false;
            this.mLoadMoreView.setLoadMoreStatus(1);
        }
        this.mLastPosition = -1;
        notifyDataSetChanged();
    }

    public void setNewDiffData(@NonNull BaseQuickDiffCallback<T> baseQuickDiffCallback) {
        setNewDiffData((BaseQuickDiffCallback) baseQuickDiffCallback, false);
    }

    public void setNewDiffData(@NonNull BaseQuickDiffCallback<T> baseQuickDiffCallback, boolean z) {
        if (getEmptyViewCount() == 1) {
            setNewData(baseQuickDiffCallback.getNewList());
            return;
        }
        baseQuickDiffCallback.setOldList(getData());
        DiffUtil.calculateDiff(baseQuickDiffCallback, z).dispatchUpdatesTo(new BaseQuickAdapterListUpdateCallback(this));
        this.mData = baseQuickDiffCallback.getNewList();
    }

    public void setNewDiffData(@NonNull DiffResult diffResult, @NonNull List<T> list) {
        if (getEmptyViewCount() == 1) {
            setNewData(list);
            return;
        }
        diffResult.dispatchUpdatesTo(new BaseQuickAdapterListUpdateCallback(this));
        this.mData = list;
    }

    @Deprecated
    public void add(@IntRange(from = 0) int i, @NonNull T t) {
        addData(i, (Object) t);
    }

    public void addData(@IntRange(from = 0) int i, @NonNull T t) {
        this.mData.add(i, t);
        notifyItemInserted(i + getHeaderLayoutCount());
        compatibilityDataSizeChanged(1);
    }

    public void addData(@NonNull T t) {
        this.mData.add(t);
        notifyItemInserted(this.mData.size() + getHeaderLayoutCount());
        compatibilityDataSizeChanged(1);
    }

    public void remove(@IntRange(from = 0) int i) {
        this.mData.remove(i);
        i += getHeaderLayoutCount();
        notifyItemRemoved(i);
        compatibilityDataSizeChanged(0);
        notifyItemRangeChanged(i, this.mData.size() - i);
    }

    public void setData(@IntRange(from = 0) int i, @NonNull T t) {
        this.mData.set(i, t);
        notifyItemChanged(i + getHeaderLayoutCount());
    }

    public void addData(@IntRange(from = 0) int i, @NonNull Collection<? extends T> collection) {
        this.mData.addAll(i, collection);
        notifyItemRangeInserted(i + getHeaderLayoutCount(), collection.size());
        compatibilityDataSizeChanged(collection.size());
    }

    public void addData(@NonNull Collection<? extends T> collection) {
        this.mData.addAll(collection);
        notifyItemRangeInserted((this.mData.size() - collection.size()) + getHeaderLayoutCount(), collection.size());
        compatibilityDataSizeChanged(collection.size());
    }

    public void replaceData(@NonNull Collection<? extends T> collection) {
        Collection<? extends T> collection2 = this.mData;
        if (collection != collection2) {
            collection2.clear();
            this.mData.addAll(collection);
        }
        notifyDataSetChanged();
    }

    private void compatibilityDataSizeChanged(int i) {
        List list = this.mData;
        if ((list == null ? 0 : list.size()) == i) {
            notifyDataSetChanged();
        }
    }

    @NonNull
    public List<T> getData() {
        return this.mData;
    }

    @Nullable
    public T getItem(@IntRange(from = 0) int i) {
        return (i < 0 || i >= this.mData.size()) ? null : this.mData.get(i);
    }

    @Deprecated
    public int getHeaderViewsCount() {
        return getHeaderLayoutCount();
    }

    @Deprecated
    public int getFooterViewsCount() {
        return getFooterLayoutCount();
    }

    public int getHeaderLayoutCount() {
        LinearLayout linearLayout = this.mHeaderLayout;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() != 0) {
                return 1;
            }
        }
        return 0;
    }

    public int getFooterLayoutCount() {
        LinearLayout linearLayout = this.mFooterLayout;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() != 0) {
                return 1;
            }
        }
        return 0;
    }

    public int getEmptyViewCount() {
        FrameLayout frameLayout = this.mEmptyLayout;
        if (frameLayout != null) {
            if (frameLayout.getChildCount() != 0) {
                if (this.mIsUseEmpty && this.mData.size() == 0) {
                    return 1;
                }
                return 0;
            }
        }
        return 0;
    }

    public int getItemCount() {
        int i = 1;
        if (1 == getEmptyViewCount()) {
            if (this.mHeadAndEmptyEnable && getHeaderLayoutCount() != 0) {
                i = 2;
            }
            if (!this.mFootAndEmptyEnable || getFooterLayoutCount() == 0) {
                return i;
            }
            return i + 1;
        }
        return getLoadMoreViewCount() + ((getHeaderLayoutCount() + this.mData.size()) + getFooterLayoutCount());
    }

    public int getItemViewType(int i) {
        if (getEmptyViewCount() == 1) {
            Object obj = (!this.mHeadAndEmptyEnable || getHeaderLayoutCount() == 0) ? null : 1;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return 1365;
                    }
                    return 819;
                } else if (obj != null) {
                    return 1365;
                } else {
                    return 819;
                }
            } else if (obj != null) {
                return 273;
            } else {
                return 1365;
            }
        }
        int headerLayoutCount = getHeaderLayoutCount();
        if (i < headerLayoutCount) {
            return 273;
        }
        i -= headerLayoutCount;
        headerLayoutCount = this.mData.size();
        if (i < headerLayoutCount) {
            return getDefItemViewType(i);
        }
        if (i - headerLayoutCount < getFooterLayoutCount()) {
            return 819;
        }
        return 546;
    }

    protected int getDefItemViewType(int i) {
        return super.getItemViewType(i);
    }

    @NonNull
    public K onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        this.mContext = viewGroup.getContext();
        this.mLayoutInflater = LayoutInflater.from(this.mContext);
        if (i == 273) {
            viewGroup = this.mHeaderLayout.getParent();
            if ((viewGroup instanceof ViewGroup) != 0) {
                viewGroup.removeView(this.mHeaderLayout);
            }
            viewGroup = createBaseViewHolder(this.mHeaderLayout);
        } else if (i == 546) {
            viewGroup = getLoadingView(viewGroup);
        } else if (i == 819) {
            viewGroup = this.mFooterLayout.getParent();
            if ((viewGroup instanceof ViewGroup) != 0) {
                viewGroup.removeView(this.mFooterLayout);
            }
            viewGroup = createBaseViewHolder(this.mFooterLayout);
        } else if (i != 1365) {
            viewGroup = onCreateDefViewHolder(viewGroup, i);
            bindViewClickListener(viewGroup);
        } else {
            viewGroup = this.mEmptyLayout.getParent();
            if ((viewGroup instanceof ViewGroup) != 0) {
                viewGroup.removeView(this.mEmptyLayout);
            }
            viewGroup = createBaseViewHolder(this.mEmptyLayout);
        }
        viewGroup.setAdapter(this);
        return viewGroup;
    }

    private K getLoadingView(ViewGroup viewGroup) {
        viewGroup = createBaseViewHolder(getItemView(this.mLoadMoreView.getLayoutId(), viewGroup));
        viewGroup.itemView.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (BaseQuickAdapter.this.mLoadMoreView.getLoadMoreStatus() == 3) {
                    BaseQuickAdapter.this.notifyLoadMoreToLoading();
                }
                if (BaseQuickAdapter.this.mEnableLoadMoreEndClick != null && BaseQuickAdapter.this.mLoadMoreView.getLoadMoreStatus() == 4) {
                    BaseQuickAdapter.this.notifyLoadMoreToLoading();
                }
            }
        });
        return viewGroup;
    }

    public void notifyLoadMoreToLoading() {
        if (this.mLoadMoreView.getLoadMoreStatus() != 2) {
            this.mLoadMoreView.setLoadMoreStatus(1);
            notifyItemChanged(getLoadMoreViewPosition());
        }
    }

    public void enableLoadMoreEndClick(boolean z) {
        this.mEnableLoadMoreEndClick = z;
    }

    public void onViewAttachedToWindow(@NonNull K k) {
        super.onViewAttachedToWindow(k);
        int itemViewType = k.getItemViewType();
        if (!(itemViewType == 1365 || itemViewType == 273 || itemViewType == 819)) {
            if (itemViewType != 546) {
                addAnimation(k);
                return;
            }
        }
        setFullSpan(k);
    }

    protected void setFullSpan(ViewHolder viewHolder) {
        if (viewHolder.itemView.getLayoutParams() instanceof LayoutParams) {
            ((LayoutParams) viewHolder.itemView.getLayoutParams()).setFullSpan(true);
        }
    }

    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView = recyclerView.getLayoutManager();
        if (recyclerView instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView;
            final androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup() {
                public int getSpanSize(int i) {
                    int itemViewType = BaseQuickAdapter.this.getItemViewType(i);
                    if (itemViewType == 273 && BaseQuickAdapter.this.isHeaderViewAsFlow()) {
                        return 1;
                    }
                    if (itemViewType == 819 && BaseQuickAdapter.this.isFooterViewAsFlow()) {
                        return 1;
                    }
                    if (BaseQuickAdapter.this.mSpanSizeLookup == null) {
                        return BaseQuickAdapter.this.isFixedViewType(itemViewType) ? gridLayoutManager.getSpanCount() : spanSizeLookup.getSpanSize(i);
                    }
                    return BaseQuickAdapter.this.isFixedViewType(itemViewType) ? gridLayoutManager.getSpanCount() : BaseQuickAdapter.this.mSpanSizeLookup.getSpanSize(gridLayoutManager, i - BaseQuickAdapter.this.getHeaderLayoutCount());
                }
            });
        }
    }

    public void setHeaderViewAsFlow(boolean z) {
        this.headerViewAsFlow = z;
    }

    public boolean isHeaderViewAsFlow() {
        return this.headerViewAsFlow;
    }

    public void setFooterViewAsFlow(boolean z) {
        this.footerViewAsFlow = z;
    }

    public boolean isFooterViewAsFlow() {
        return this.footerViewAsFlow;
    }

    public void setSpanSizeLookup(SpanSizeLookup spanSizeLookup) {
        this.mSpanSizeLookup = spanSizeLookup;
    }

    public void onBindViewHolder(@NonNull K k, int i) {
        autoUpFetch(i);
        autoLoadMore(i);
        int itemViewType = k.getItemViewType();
        if (itemViewType == 0) {
            convert(k, getItem(i - getHeaderLayoutCount()));
        } else if (itemViewType == 273) {
        } else {
            if (itemViewType == 546) {
                this.mLoadMoreView.convert(k);
            } else if (itemViewType != 819 && itemViewType != 1365) {
                convert(k, getItem(i - getHeaderLayoutCount()));
            }
        }
    }

    public void onBindViewHolder(@NonNull K k, int i, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            onBindViewHolder((BaseViewHolder) k, i);
            return;
        }
        autoUpFetch(i);
        autoLoadMore(i);
        int itemViewType = k.getItemViewType();
        if (itemViewType == 0) {
            convertPayloads(k, getItem(i - getHeaderLayoutCount()), list);
        } else if (itemViewType != 273) {
            if (itemViewType == 546) {
                this.mLoadMoreView.convert(k);
            } else if (!(itemViewType == 819 || itemViewType == 1365)) {
                convertPayloads(k, getItem(i - getHeaderLayoutCount()), list);
            }
        }
    }

    protected void bindViewClickListener(final K k) {
        if (k != null) {
            View view = k.itemView;
            if (getOnItemClickListener() != null) {
                RxViewUtils.getInstance().throttleFirst(view, 500, new -$$Lambda$BaseQuickAdapter$RQu5OVu5kVTJsA2Avp77siy3Asc(this, k, view));
            }
            if (getOnItemLongClickListener() != null) {
                view.setOnLongClickListener(new OnLongClickListener() {
                    public boolean onLongClick(View view) {
                        int adapterPosition = k.getAdapterPosition();
                        if (adapterPosition == -1) {
                            return null;
                        }
                        return BaseQuickAdapter.this.setOnItemLongClick(view, adapterPosition - BaseQuickAdapter.this.getHeaderLayoutCount());
                    }
                });
            }
        }
    }

    public /* synthetic */ void lambda$bindViewClickListener$0$BaseQuickAdapter(BaseViewHolder baseViewHolder, View view, Object obj) {
        baseViewHolder = baseViewHolder.getAdapterPosition();
        if (baseViewHolder != -1) {
            setOnItemClick(view, baseViewHolder - getHeaderLayoutCount());
        }
    }

    public void setOnItemClick(View view, int i) {
        getOnItemClickListener().onItemClick(this, view, i);
    }

    public boolean setOnItemLongClick(View view, int i) {
        return getOnItemLongClickListener().onItemLongClick(this, view, i);
    }

    protected K onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        return createBaseViewHolder(viewGroup, this.mLayoutResId);
    }

    protected K createBaseViewHolder(ViewGroup viewGroup, int i) {
        return createBaseViewHolder(getItemView(i, viewGroup));
    }

    protected K createBaseViewHolder(View view) {
        K baseViewHolder;
        Class cls = getClass();
        Class cls2 = null;
        while (cls2 == null && cls != null) {
            cls2 = getInstancedGenericKClass(cls);
            cls = cls.getSuperclass();
        }
        if (cls2 == null) {
            baseViewHolder = new BaseViewHolder(view);
        } else {
            baseViewHolder = createGenericKInstance(cls2, view);
        }
        return baseViewHolder != null ? baseViewHolder : new BaseViewHolder(view);
    }

    private K createGenericKInstance(Class cls, View view) {
        try {
            if (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
                cls = cls.getDeclaredConstructor(new Class[]{View.class});
                cls.setAccessible(true);
                return (BaseViewHolder) cls.newInstance(new Object[]{view});
            }
            cls = cls.getDeclaredConstructor(new Class[]{getClass(), View.class});
            cls.setAccessible(true);
            return (BaseViewHolder) cls.newInstance(new Object[]{this, view});
        } catch (Class cls2) {
            cls2.printStackTrace();
            return null;
        } catch (Class cls22) {
            cls22.printStackTrace();
            return null;
        } catch (Class cls222) {
            cls222.printStackTrace();
            return null;
        } catch (Class cls2222) {
            cls2222.printStackTrace();
            return null;
        }
    }

    private Class getInstancedGenericKClass(Class cls) {
        Class cls2 = BaseViewHolder.class;
        cls = cls.getGenericSuperclass();
        if (cls instanceof ParameterizedType) {
            for (Object obj : ((ParameterizedType) cls).getActualTypeArguments()) {
                Class cls3;
                if (obj instanceof Class) {
                    cls3 = (Class) obj;
                    if (cls2.isAssignableFrom(cls3)) {
                        return cls3;
                    }
                } else if (obj instanceof ParameterizedType) {
                    Type rawType = ((ParameterizedType) obj).getRawType();
                    if (rawType instanceof Class) {
                        cls3 = (Class) rawType;
                        if (cls2.isAssignableFrom(cls3)) {
                            return cls3;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    public LinearLayout getHeaderLayout() {
        return this.mHeaderLayout;
    }

    public LinearLayout getFooterLayout() {
        return this.mFooterLayout;
    }

    public int addHeaderView(View view) {
        return addHeaderView(view, -1);
    }

    public int addHeaderView(View view, int i) {
        return addHeaderView(view, i, 1);
    }

    public int addHeaderView(View view, int i, int i2) {
        if (this.mHeaderLayout == null) {
            this.mHeaderLayout = new LinearLayout(view.getContext());
            if (i2 == 1) {
                this.mHeaderLayout.setOrientation(1);
                this.mHeaderLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            } else {
                this.mHeaderLayout.setOrientation(0);
                this.mHeaderLayout.setLayoutParams(new RecyclerView.LayoutParams(-2, -1));
            }
        }
        i2 = this.mHeaderLayout.getChildCount();
        if (i < 0 || i > i2) {
            i = i2;
        }
        this.mHeaderLayout.addView(view, i);
        if (this.mHeaderLayout.getChildCount() == 1) {
            view = getHeaderViewPosition();
            if (view != -1) {
                notifyItemInserted(view);
            }
        }
        return i;
    }

    public int setHeaderView(View view) {
        return setHeaderView(view, 0, 1);
    }

    public int setHeaderView(View view, int i) {
        return setHeaderView(view, i, 1);
    }

    public int setHeaderView(View view, int i, int i2) {
        LinearLayout linearLayout = this.mHeaderLayout;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > i) {
                this.mHeaderLayout.removeViewAt(i);
                this.mHeaderLayout.addView(view, i);
                return i;
            }
        }
        return addHeaderView(view, i, i2);
    }

    public int addFooterView(View view) {
        return addFooterView(view, -1, 1);
    }

    public int addFooterView(View view, int i) {
        return addFooterView(view, i, 1);
    }

    public int addFooterView(View view, int i, int i2) {
        if (this.mFooterLayout == null) {
            this.mFooterLayout = new LinearLayout(view.getContext());
            if (i2 == 1) {
                this.mFooterLayout.setOrientation(1);
                this.mFooterLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            } else {
                this.mFooterLayout.setOrientation(0);
                this.mFooterLayout.setLayoutParams(new RecyclerView.LayoutParams(-2, -1));
            }
        }
        i2 = this.mFooterLayout.getChildCount();
        if (i < 0 || i > i2) {
            i = i2;
        }
        this.mFooterLayout.addView(view, i);
        if (this.mFooterLayout.getChildCount() == 1) {
            view = getFooterViewPosition();
            if (view != -1) {
                notifyItemInserted(view);
            }
        }
        return i;
    }

    public int setFooterView(View view) {
        return setFooterView(view, 0, 1);
    }

    public int setFooterView(View view, int i) {
        return setFooterView(view, i, 1);
    }

    public int setFooterView(View view, int i, int i2) {
        LinearLayout linearLayout = this.mFooterLayout;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > i) {
                this.mFooterLayout.removeViewAt(i);
                this.mFooterLayout.addView(view, i);
                return i;
            }
        }
        return addFooterView(view, i, i2);
    }

    public void removeHeaderView(View view) {
        if (getHeaderLayoutCount() != 0) {
            this.mHeaderLayout.removeView(view);
            if (this.mHeaderLayout.getChildCount() == null) {
                view = getHeaderViewPosition();
                if (view != -1) {
                    notifyItemRemoved(view);
                }
            }
        }
    }

    public void removeFooterView(View view) {
        if (getFooterLayoutCount() != 0) {
            this.mFooterLayout.removeView(view);
            if (this.mFooterLayout.getChildCount() == null) {
                view = getFooterViewPosition();
                if (view != -1) {
                    notifyItemRemoved(view);
                }
            }
        }
    }

    public void removeAllHeaderView() {
        if (getHeaderLayoutCount() != 0) {
            this.mHeaderLayout.removeAllViews();
            int headerViewPosition = getHeaderViewPosition();
            if (headerViewPosition != -1) {
                notifyItemRemoved(headerViewPosition);
            }
        }
    }

    public void removeAllFooterView() {
        if (getFooterLayoutCount() != 0) {
            this.mFooterLayout.removeAllViews();
            int footerViewPosition = getFooterViewPosition();
            if (footerViewPosition != -1) {
                notifyItemRemoved(footerViewPosition);
            }
        }
    }

    private int getHeaderViewPosition() {
        if (getEmptyViewCount() != 1 || this.mHeadAndEmptyEnable) {
            return 0;
        }
        return -1;
    }

    private int getFooterViewPosition() {
        int i = 1;
        if (getEmptyViewCount() != 1) {
            return getHeaderLayoutCount() + this.mData.size();
        }
        if (this.mHeadAndEmptyEnable && getHeaderLayoutCount() != 0) {
            i = 2;
        }
        return this.mFootAndEmptyEnable ? i : -1;
    }

    public void setEmptyView(int i, ViewGroup viewGroup) {
        setEmptyView(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
    }

    @Deprecated
    public void setEmptyView(int i) {
        checkNotNull();
        setEmptyView(i, getRecyclerView());
    }

    public void setEmptyView(View view) {
        Object obj;
        int itemCount = getItemCount();
        int i = 0;
        if (this.mEmptyLayout == null) {
            this.mEmptyLayout = new FrameLayout(view.getContext());
            ViewGroup.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -1);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams.width = layoutParams2.width;
                layoutParams.height = layoutParams2.height;
            }
            this.mEmptyLayout.setLayoutParams(layoutParams);
            obj = 1;
        } else {
            obj = null;
        }
        this.mEmptyLayout.removeAllViews();
        this.mEmptyLayout.addView(view);
        this.mIsUseEmpty = true;
        if (obj != null && getEmptyViewCount() == 1) {
            if (!(this.mHeadAndEmptyEnable == null || getHeaderLayoutCount() == null)) {
                i = 1;
            }
            if (getItemCount() > itemCount) {
                notifyItemInserted(i);
            } else {
                notifyDataSetChanged();
            }
        }
    }

    public void setHeaderAndEmpty(boolean z) {
        setHeaderFooterEmpty(z, false);
    }

    public void setHeaderFooterEmpty(boolean z, boolean z2) {
        this.mHeadAndEmptyEnable = z;
        this.mFootAndEmptyEnable = z2;
    }

    public void isUseEmpty(boolean z) {
        this.mIsUseEmpty = z;
    }

    public View getEmptyView() {
        return this.mEmptyLayout;
    }

    @Deprecated
    public void setAutoLoadMoreSize(int i) {
        setPreLoadNumber(i);
    }

    public void setPreLoadNumber(int i) {
        if (i > 1) {
            this.mPreLoadNumber = i;
        }
    }

    private void autoLoadMore(int i) {
        if (getLoadMoreViewCount() != 0 && i >= getItemCount() - this.mPreLoadNumber && this.mLoadMoreView.getLoadMoreStatus() == 1) {
            this.mLoadMoreView.setLoadMoreStatus(2);
            if (this.mLoading == 0) {
                this.mLoading = true;
                if (getRecyclerView() != 0) {
                    getRecyclerView().post(new Runnable() {
                        public void run() {
                            BaseQuickAdapter.this.mRequestLoadMoreListener.onLoadMoreRequested();
                        }
                    });
                } else {
                    this.mRequestLoadMoreListener.onLoadMoreRequested();
                }
            }
        }
    }

    private void addAnimation(ViewHolder viewHolder) {
        if (!this.mOpenAnimationEnable) {
            return;
        }
        if (!this.mFirstOnlyEnable || viewHolder.getLayoutPosition() > this.mLastPosition) {
            BaseAnimation baseAnimation = this.mCustomAnimation;
            if (baseAnimation == null) {
                baseAnimation = this.mSelectAnimation;
            }
            for (Animator startAnim : r0.getAnimators(viewHolder.itemView)) {
                startAnim(startAnim, viewHolder.getLayoutPosition());
            }
            this.mLastPosition = viewHolder.getLayoutPosition();
        }
    }

    protected void startAnim(Animator animator, int i) {
        animator.setDuration((long) this.mDuration).start();
        animator.setInterpolator(this.mInterpolator);
    }

    protected View getItemView(@LayoutRes int i, ViewGroup viewGroup) {
        return this.mLayoutInflater.inflate(i, viewGroup, false);
    }

    public void openLoadAnimation(int i) {
        this.mOpenAnimationEnable = true;
        this.mCustomAnimation = null;
        if (i == 1) {
            this.mSelectAnimation = new AlphaInAnimation();
        } else if (i == 2) {
            this.mSelectAnimation = new ScaleInAnimation();
        } else if (i == 3) {
            this.mSelectAnimation = new SlideInBottomAnimation();
        } else if (i == 4) {
            this.mSelectAnimation = new SlideInLeftAnimation();
        } else if (i == 5) {
            this.mSelectAnimation = new SlideInRightAnimation();
        }
    }

    public void openLoadAnimation(BaseAnimation baseAnimation) {
        this.mOpenAnimationEnable = true;
        this.mCustomAnimation = baseAnimation;
    }

    public void openLoadAnimation() {
        this.mOpenAnimationEnable = true;
    }

    public void closeLoadAnimation() {
        this.mOpenAnimationEnable = false;
    }

    public void isFirstOnly(boolean z) {
        this.mFirstOnlyEnable = z;
    }

    @Nullable
    public View getViewByPosition(int i, @IdRes int i2) {
        checkNotNull();
        return getViewByPosition(getRecyclerView(), i, i2);
    }

    @Nullable
    public View getViewByPosition(RecyclerView recyclerView, int i, @IdRes int i2) {
        if (recyclerView == null) {
            return null;
        }
        BaseViewHolder baseViewHolder = (BaseViewHolder) recyclerView.findViewHolderForLayoutPosition(i);
        if (baseViewHolder == null) {
            return null;
        }
        return baseViewHolder.getView(i2);
    }

    private int recursiveExpand(int i, @NonNull List list) {
        int size = list.size();
        i = (i + list.size()) - 1;
        int size2 = list.size() - 1;
        while (size2 >= 0) {
            if (list.get(size2) instanceof IExpandable) {
                IExpandable iExpandable = (IExpandable) list.get(size2);
                if (iExpandable.isExpanded() && hasSubItems(iExpandable)) {
                    Object subItems = iExpandable.getSubItems();
                    int i2 = i + 1;
                    this.mData.addAll(i2, subItems);
                    size += recursiveExpand(i2, subItems);
                }
            }
            size2--;
            i--;
        }
        return size;
    }

    public int expand(@IntRange(from = 0) int i, boolean z, boolean z2) {
        i -= getHeaderLayoutCount();
        IExpandable expandableItem = getExpandableItem(i);
        int i2 = 0;
        if (expandableItem == null) {
            return 0;
        }
        if (hasSubItems(expandableItem)) {
            if (!expandableItem.isExpanded()) {
                Object subItems = expandableItem.getSubItems();
                int i3 = i + 1;
                this.mData.addAll(i3, subItems);
                i2 = 0 + recursiveExpand(i3, subItems);
                expandableItem.setExpanded(true);
            }
            i += getHeaderLayoutCount();
            if (z2) {
                if (z) {
                    notifyItemChanged(i);
                    notifyItemRangeInserted(i + 1, i2);
                } else {
                    notifyDataSetChanged();
                }
            }
            return i2;
        }
        expandableItem.setExpanded(true);
        notifyItemChanged(i);
        return 0;
    }

    public int expand(@IntRange(from = 0) int i, boolean z) {
        return expand(i, z, true);
    }

    public int expand(@IntRange(from = 0) int i) {
        return expand(i, true, true);
    }

    public int expandAll(int i, boolean z, boolean z2) {
        i -= getHeaderLayoutCount();
        int i2 = i + 1;
        Object item = i2 < this.mData.size() ? getItem(i2) : null;
        IExpandable expandableItem = getExpandableItem(i);
        if (expandableItem == null) {
            return 0;
        }
        if (hasSubItems(expandableItem)) {
            int expand = expand(getHeaderLayoutCount() + i, false, false);
            while (i2 < this.mData.size()) {
                Object item2 = getItem(i2);
                if (item2 != null && item2.equals(item)) {
                    break;
                }
                if (isExpandable(item2)) {
                    expand += expand(getHeaderLayoutCount() + i2, false, false);
                }
                i2++;
            }
            if (z2) {
                if (z) {
                    notifyItemRangeInserted((i + getHeaderLayoutCount()) + 1, expand);
                } else {
                    notifyDataSetChanged();
                }
            }
            return expand;
        }
        expandableItem.setExpanded(true);
        notifyItemChanged(i);
        return 0;
    }

    public int expandAll(int i, boolean z) {
        return expandAll(i, true, z ^ true);
    }

    public void expandAll() {
        for (int size = (this.mData.size() - 1) + getHeaderLayoutCount(); size >= getHeaderLayoutCount(); size--) {
            expandAll(size, false, false);
        }
    }

    private int recursiveCollapse(@IntRange(from = 0) int i) {
        Object item = getItem(i);
        if (item != null) {
            if (isExpandable(item)) {
                IExpandable iExpandable = (IExpandable) item;
                if (!iExpandable.isExpanded()) {
                    return 0;
                }
                Object arrayList = new ArrayList();
                int level = iExpandable.getLevel();
                int size = this.mData.size();
                for (i++; i < size; i++) {
                    Object obj = this.mData.get(i);
                    if ((obj instanceof IExpandable) && ((IExpandable) obj).getLevel() <= level) {
                        break;
                    }
                    arrayList.add(obj);
                }
                this.mData.removeAll(arrayList);
                return arrayList.size();
            }
        }
        return 0;
    }

    public int collapse(@IntRange(from = 0) int i, boolean z, boolean z2) {
        i -= getHeaderLayoutCount();
        IExpandable expandableItem = getExpandableItem(i);
        if (expandableItem == null) {
            return 0;
        }
        int recursiveCollapse = recursiveCollapse(i);
        expandableItem.setExpanded(false);
        i += getHeaderLayoutCount();
        if (z2) {
            if (z) {
                notifyItemChanged(i);
                notifyItemRangeRemoved(i + 1, recursiveCollapse);
            } else {
                notifyDataSetChanged();
            }
        }
        return recursiveCollapse;
    }

    public int collapse(@IntRange(from = 0) int i) {
        return collapse(i, true, true);
    }

    public int collapse(@IntRange(from = 0) int i, boolean z) {
        return collapse(i, z, true);
    }

    private int getItemPosition(T t) {
        if (t != null) {
            List list = this.mData;
            if (!(list == null || list.isEmpty())) {
                return this.mData.indexOf(t);
            }
        }
        return -1;
    }

    public boolean hasSubItems(IExpandable iExpandable) {
        boolean z = false;
        if (iExpandable == null) {
            return false;
        }
        iExpandable = iExpandable.getSubItems();
        if (iExpandable != null && iExpandable.size() > null) {
            z = true;
        }
        return z;
    }

    public boolean isExpandable(T t) {
        return (t == null || (t instanceof IExpandable) == null) ? null : true;
    }

    private IExpandable getExpandableItem(int i) {
        i = getItem(i);
        return isExpandable(i) ? (IExpandable) i : 0;
    }

    public int getParentPosition(@NonNull T t) {
        int itemPosition = getItemPosition(t);
        if (itemPosition == -1) {
            return -1;
        }
        t = t instanceof IExpandable ? ((IExpandable) t).getLevel() : Integer.MAX_VALUE;
        if (t == null) {
            return itemPosition;
        }
        if (t == -1) {
            return -1;
        }
        while (itemPosition >= 0) {
            Object obj = this.mData.get(itemPosition);
            if (obj instanceof IExpandable) {
                IExpandable iExpandable = (IExpandable) obj;
                if (iExpandable.getLevel() >= 0 && iExpandable.getLevel() < t) {
                    return itemPosition;
                }
            }
            itemPosition--;
        }
        return -1;
    }

    public void setOnItemClickListener(@Nullable OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    public void setOnItemChildClickListener(OnItemChildClickListener onItemChildClickListener) {
        this.mOnItemChildClickListener = onItemChildClickListener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        this.mOnItemLongClickListener = onItemLongClickListener;
    }

    public void setOnItemChildLongClickListener(OnItemChildLongClickListener onItemChildLongClickListener) {
        this.mOnItemChildLongClickListener = onItemChildLongClickListener;
    }

    public final OnItemLongClickListener getOnItemLongClickListener() {
        return this.mOnItemLongClickListener;
    }

    public final OnItemClickListener getOnItemClickListener() {
        return this.mOnItemClickListener;
    }

    @Nullable
    public final OnItemChildClickListener getOnItemChildClickListener() {
        return this.mOnItemChildClickListener;
    }

    @Nullable
    public final OnItemChildLongClickListener getOnItemChildLongClickListener() {
        return this.mOnItemChildLongClickListener;
    }
}
