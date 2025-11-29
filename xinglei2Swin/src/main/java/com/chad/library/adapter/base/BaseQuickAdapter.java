package com.chad.library.adapter.base;

import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.animation.AlphaInAnimation;
import com.chad.library.adapter.base.animation.BaseAnimation;
import com.chad.library.adapter.base.animation.ScaleInAnimation;
import com.chad.library.adapter.base.animation.SlideInBottomAnimation;
import com.chad.library.adapter.base.animation.SlideInLeftAnimation;
import com.chad.library.adapter.base.animation.SlideInRightAnimation;
import com.chad.library.adapter.base.entity.IExpandable;
import com.chad.library.adapter.base.loadmore.LoadMoreView;
import com.chad.library.adapter.base.loadmore.SimpleLoadMoreView;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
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
    private MultiTypeDelegate<T> mMultiTypeDelegate;
    private boolean mNextLoadEnable;
    private BaseQuickAdapter$OnItemChildClickListener mOnItemChildClickListener;
    private BaseQuickAdapter$OnItemChildLongClickListener mOnItemChildLongClickListener;
    private BaseQuickAdapter$OnItemClickListener mOnItemClickListener;
    private BaseQuickAdapter$OnItemLongClickListener mOnItemLongClickListener;
    private boolean mOpenAnimationEnable;
    private int mPreLoadNumber;
    private RecyclerView mRecyclerView;
    private BaseQuickAdapter$RequestLoadMoreListener mRequestLoadMoreListener;
    private BaseAnimation mSelectAnimation;
    private BaseQuickAdapter$SpanSizeLookup mSpanSizeLookup;
    private int mStartUpFetchPosition;
    private boolean mUpFetchEnable;
    private BaseQuickAdapter$UpFetchListener mUpFetchListener;
    private boolean mUpFetching;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AnimationType {
    }

    public BaseQuickAdapter() {
        this(0, null);
    }

    public BaseQuickAdapter(@LayoutRes int i) {
        this(i, null);
    }

    public BaseQuickAdapter(@LayoutRes int i, @Nullable List<T> list) {
        List arrayList;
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
            arrayList = new ArrayList();
        }
        this.mData = arrayList;
        if (i != 0) {
            this.mLayoutResId = i;
        }
    }

    public BaseQuickAdapter(@Nullable List<T> list) {
        this(0, list);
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

    private void autoLoadMore(int i) {
        if (getLoadMoreViewCount() != 0 && i >= getItemCount() - this.mPreLoadNumber && this.mLoadMoreView.getLoadMoreStatus() == 1) {
            this.mLoadMoreView.setLoadMoreStatus(2);
            if (!this.mLoading) {
                this.mLoading = true;
                if (getRecyclerView() != null) {
                    getRecyclerView().post(new BaseQuickAdapter$7(this));
                } else {
                    this.mRequestLoadMoreListener.onLoadMoreRequested();
                }
            }
        }
    }

    private void autoUpFetch(int i) {
        if (!isUpFetchEnable()) {
            return;
        }
        if (!isUpFetching()) {
            if (i <= this.mStartUpFetchPosition) {
                BaseQuickAdapter$UpFetchListener baseQuickAdapter$UpFetchListener = this.mUpFetchListener;
                if (baseQuickAdapter$UpFetchListener != null) {
                    baseQuickAdapter$UpFetchListener.onUpFetch();
                }
            }
        }
    }

    private void bindViewClickListener(BaseViewHolder baseViewHolder) {
        if (baseViewHolder != null) {
            View view = baseViewHolder.itemView;
            if (view != null) {
                if (getOnItemClickListener() != null) {
                    view.setOnClickListener(new BaseQuickAdapter$5(this, baseViewHolder));
                }
                if (getOnItemLongClickListener() != null) {
                    view.setOnLongClickListener(new BaseQuickAdapter$6(this, baseViewHolder));
                }
            }
        }
    }

    private void checkNotNull() {
        if (getRecyclerView() == null) {
            throw new IllegalStateException("please bind recyclerView first!");
        }
    }

    private void compatibilityDataSizeChanged(int i) {
        List list = this.mData;
        if ((list == null ? 0 : list.size()) == i) {
            notifyDataSetChanged();
        }
    }

    private K createGenericKInstance(Class cls, View view) {
        try {
            Constructor declaredConstructor;
            if (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
                declaredConstructor = cls.getDeclaredConstructor(new Class[]{View.class});
                declaredConstructor.setAccessible(true);
                return (BaseViewHolder) declaredConstructor.newInstance(new Object[]{view});
            }
            declaredConstructor = cls.getDeclaredConstructor(new Class[]{getClass(), View.class});
            declaredConstructor.setAccessible(true);
            return (BaseViewHolder) declaredConstructor.newInstance(new Object[]{this, view});
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (InstantiationException e3) {
            e3.printStackTrace();
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    private IExpandable getExpandableItem(int i) {
        Object item = getItem(i);
        return isExpandable(item) ? (IExpandable) item : null;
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

    private int getHeaderViewPosition() {
        return (getEmptyViewCount() != 1 || this.mHeadAndEmptyEnable) ? 0 : -1;
    }

    private Class getInstancedGenericKClass(Class cls) {
        Class cls2 = BaseViewHolder.class;
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            for (Type type : ((ParameterizedType) genericSuperclass).getActualTypeArguments()) {
                Type type2;
                Class cls3;
                if (type2 instanceof Class) {
                    cls3 = (Class) type2;
                    if (cls2.isAssignableFrom(cls3)) {
                        return cls3;
                    }
                } else if (type2 instanceof ParameterizedType) {
                    type2 = ((ParameterizedType) type2).getRawType();
                    if (type2 instanceof Class) {
                        cls3 = (Class) type2;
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

    private int getItemPosition(T t) {
        if (t != null) {
            List list = this.mData;
            if (!(list == null || list.isEmpty())) {
                return this.mData.indexOf(t);
            }
        }
        return -1;
    }

    private K getLoadingView(ViewGroup viewGroup) {
        K createBaseViewHolder = createBaseViewHolder(getItemView(this.mLoadMoreView.getLayoutId(), viewGroup));
        createBaseViewHolder.itemView.setOnClickListener(new BaseQuickAdapter$3(this));
        return createBaseViewHolder;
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

    private boolean isFullScreen(LinearLayoutManager linearLayoutManager) {
        return linearLayoutManager.findLastCompletelyVisibleItemPosition() + 1 == getItemCount() ? linearLayoutManager.findFirstCompletelyVisibleItemPosition() != 0 : true;
    }

    private void openLoadMore(BaseQuickAdapter$RequestLoadMoreListener baseQuickAdapter$RequestLoadMoreListener) {
        this.mRequestLoadMoreListener = baseQuickAdapter$RequestLoadMoreListener;
        this.mNextLoadEnable = true;
        this.mLoadMoreEnable = true;
        this.mLoading = false;
    }

    private int recursiveCollapse(@IntRange(from = 0) int i) {
        Object item = getItem(i);
        int i2 = 0;
        if (!isExpandable(item)) {
            return 0;
        }
        IExpandable iExpandable = (IExpandable) item;
        if (iExpandable.isExpanded()) {
            List subItems = iExpandable.getSubItems();
            if (subItems == null) {
                return 0;
            }
            for (int size = subItems.size() - 1; size >= 0; size--) {
                Object obj = subItems.get(size);
                int itemPosition = getItemPosition(obj);
                if (itemPosition >= 0) {
                    if (itemPosition < i) {
                        itemPosition = (i + size) + 1;
                        if (itemPosition >= this.mData.size()) {
                        }
                    }
                    if (obj instanceof IExpandable) {
                        i2 += recursiveCollapse(itemPosition);
                    }
                    this.mData.remove(itemPosition);
                    i2++;
                }
            }
        }
        return i2;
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

    private void setRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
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

    public void addData(@IntRange(from = 0) int i, @NonNull Collection<? extends T> collection) {
        this.mData.addAll(i, collection);
        notifyItemRangeInserted(i + getHeaderLayoutCount(), collection.size());
        compatibilityDataSizeChanged(collection.size());
    }

    public void addData(@NonNull T t) {
        this.mData.add(t);
        notifyItemInserted(this.mData.size() + getHeaderLayoutCount());
        compatibilityDataSizeChanged(1);
    }

    public void addData(@NonNull Collection<? extends T> collection) {
        this.mData.addAll(collection);
        notifyItemRangeInserted((this.mData.size() - collection.size()) + getHeaderLayoutCount(), collection.size());
        compatibilityDataSizeChanged(collection.size());
    }

    public int addFooterView(View view) {
        return addFooterView(view, -1, 1);
    }

    public int addFooterView(View view, int i) {
        return addFooterView(view, i, 1);
    }

    public int addFooterView(View view, int i, int i2) {
        if (this.mFooterLayout == null) {
            LinearLayout linearLayout;
            LayoutParams layoutParams;
            this.mFooterLayout = new LinearLayout(view.getContext());
            if (i2 == 1) {
                this.mFooterLayout.setOrientation(1);
                linearLayout = this.mFooterLayout;
                layoutParams = new RecyclerView.LayoutParams(-1, -2);
            } else {
                this.mFooterLayout.setOrientation(0);
                linearLayout = this.mFooterLayout;
                layoutParams = new RecyclerView.LayoutParams(-2, -1);
            }
            linearLayout.setLayoutParams(layoutParams);
        }
        i2 = this.mFooterLayout.getChildCount();
        if (i < 0 || i > i2) {
            i = i2;
        }
        this.mFooterLayout.addView(view, i);
        if (this.mFooterLayout.getChildCount() == 1) {
            int footerViewPosition = getFooterViewPosition();
            if (footerViewPosition != -1) {
                notifyItemInserted(footerViewPosition);
            }
        }
        return i;
    }

    public int addHeaderView(View view) {
        return addHeaderView(view, -1);
    }

    public int addHeaderView(View view, int i) {
        return addHeaderView(view, i, 1);
    }

    public int addHeaderView(View view, int i, int i2) {
        if (this.mHeaderLayout == null) {
            LinearLayout linearLayout;
            LayoutParams layoutParams;
            this.mHeaderLayout = new LinearLayout(view.getContext());
            if (i2 == 1) {
                this.mHeaderLayout.setOrientation(1);
                linearLayout = this.mHeaderLayout;
                layoutParams = new RecyclerView.LayoutParams(-1, -2);
            } else {
                this.mHeaderLayout.setOrientation(0);
                linearLayout = this.mHeaderLayout;
                layoutParams = new RecyclerView.LayoutParams(-2, -1);
            }
            linearLayout.setLayoutParams(layoutParams);
        }
        i2 = this.mHeaderLayout.getChildCount();
        if (i < 0 || i > i2) {
            i = i2;
        }
        this.mHeaderLayout.addView(view, i);
        if (this.mHeaderLayout.getChildCount() == 1) {
            int headerViewPosition = getHeaderViewPosition();
            if (headerViewPosition != -1) {
                notifyItemInserted(headerViewPosition);
            }
        }
        return i;
    }

    public void bindToRecyclerView(RecyclerView recyclerView) {
        if (getRecyclerView() == null) {
            setRecyclerView(recyclerView);
            getRecyclerView().setAdapter(this);
            return;
        }
        throw new IllegalStateException("Don't bind twice");
    }

    public void closeLoadAnimation() {
        this.mOpenAnimationEnable = false;
    }

    public int collapse(@IntRange(from = 0) int i) {
        return collapse(i, true, true);
    }

    public int collapse(@IntRange(from = 0) int i, boolean z) {
        return collapse(i, z, true);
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

    protected abstract void convert(K k, T t);

    protected K createBaseViewHolder(View view) {
        Class cls = getClass();
        Class cls2 = null;
        while (cls2 == null && cls != null) {
            cls2 = getInstancedGenericKClass(cls);
            cls = cls.getSuperclass();
        }
        K baseViewHolder = cls2 == null ? new BaseViewHolder(view) : createGenericKInstance(cls2, view);
        return baseViewHolder != null ? baseViewHolder : new BaseViewHolder(view);
    }

    protected K createBaseViewHolder(ViewGroup viewGroup, int i) {
        return createBaseViewHolder(getItemView(i, viewGroup));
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
                Runnable baseQuickAdapter$1;
                if (layoutManager instanceof LinearLayoutManager) {
                    baseQuickAdapter$1 = new BaseQuickAdapter$1(this, (LinearLayoutManager) layoutManager);
                } else {
                    if (layoutManager instanceof StaggeredGridLayoutManager) {
                        baseQuickAdapter$1 = new BaseQuickAdapter$2(this, (StaggeredGridLayoutManager) layoutManager);
                    }
                }
                recyclerView.postDelayed(baseQuickAdapter$1, 50);
            }
        }
    }

    public void enableLoadMoreEndClick(boolean z) {
        this.mEnableLoadMoreEndClick = z;
    }

    public int expand(@IntRange(from = 0) int i) {
        return expand(i, true, true);
    }

    public int expand(@IntRange(from = 0) int i, boolean z) {
        return expand(i, z, true);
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

    public int expandAll(int i, boolean z) {
        return expandAll(i, true, z ^ true);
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

    public void expandAll() {
        for (int size = (this.mData.size() - 1) + getHeaderLayoutCount(); size >= getHeaderLayoutCount(); size--) {
            expandAll(size, false, false);
        }
    }

    @NonNull
    public List<T> getData() {
        return this.mData;
    }

    protected int getDefItemViewType(int i) {
        MultiTypeDelegate multiTypeDelegate = this.mMultiTypeDelegate;
        return multiTypeDelegate != null ? multiTypeDelegate.getDefItemViewType(this.mData, i) : super.getItemViewType(i);
    }

    public View getEmptyView() {
        return this.mEmptyLayout;
    }

    public int getEmptyViewCount() {
        FrameLayout frameLayout = this.mEmptyLayout;
        if (frameLayout != null) {
            if (frameLayout.getChildCount() != 0) {
                return (this.mIsUseEmpty && this.mData.size() == 0) ? 1 : 0;
            }
        }
        return 0;
    }

    public LinearLayout getFooterLayout() {
        return this.mFooterLayout;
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

    @Deprecated
    public int getFooterViewsCount() {
        return getFooterLayoutCount();
    }

    public LinearLayout getHeaderLayout() {
        return this.mHeaderLayout;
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

    @Deprecated
    public int getHeaderViewsCount() {
        return getHeaderLayoutCount();
    }

    @Nullable
    public T getItem(@IntRange(from = 0) int i) {
        return (i < 0 || i >= this.mData.size()) ? null : this.mData.get(i);
    }

    public int getItemCount() {
        int i = 1;
        if (1 == getEmptyViewCount()) {
            if (this.mHeadAndEmptyEnable && getHeaderLayoutCount() != 0) {
                i = 2;
            }
            return (!this.mFootAndEmptyEnable || getFooterLayoutCount() == 0) ? i : i + 1;
        } else {
            return getLoadMoreViewCount() + ((getHeaderLayoutCount() + this.mData.size()) + getFooterLayoutCount());
        }
    }

    public long getItemId(int i) {
        return (long) i;
    }

    protected View getItemView(@LayoutRes int i, ViewGroup viewGroup) {
        return this.mLayoutInflater.inflate(i, viewGroup, false);
    }

    public int getItemViewType(int i) {
        if (getEmptyViewCount() == 1) {
            Object obj = (!this.mHeadAndEmptyEnable || getHeaderLayoutCount() == 0) ? null : 1;
            return i != 0 ? i != 1 ? i != 2 ? 1365 : 819 : obj != null ? 1365 : 819 : obj != null ? 273 : 1365;
        } else {
            int headerLayoutCount = getHeaderLayoutCount();
            if (i < headerLayoutCount) {
                return 273;
            }
            i -= headerLayoutCount;
            headerLayoutCount = this.mData.size();
            return i < headerLayoutCount ? getDefItemViewType(i) : i - headerLayoutCount < getFooterLayoutCount() ? 819 : 546;
        }
    }

    public int getLoadMoreViewCount() {
        if (this.mRequestLoadMoreListener != null) {
            if (this.mLoadMoreEnable) {
                return ((this.mNextLoadEnable || !this.mLoadMoreView.isLoadEndMoreGone()) && this.mData.size() != 0) ? 1 : 0;
            }
        }
        return 0;
    }

    public int getLoadMoreViewPosition() {
        return (getHeaderLayoutCount() + this.mData.size()) + getFooterLayoutCount();
    }

    public MultiTypeDelegate<T> getMultiTypeDelegate() {
        return this.mMultiTypeDelegate;
    }

    @Nullable
    public final BaseQuickAdapter$OnItemChildClickListener getOnItemChildClickListener() {
        return this.mOnItemChildClickListener;
    }

    @Nullable
    public final BaseQuickAdapter$OnItemChildLongClickListener getOnItemChildLongClickListener() {
        return this.mOnItemChildLongClickListener;
    }

    public final BaseQuickAdapter$OnItemClickListener getOnItemClickListener() {
        return this.mOnItemClickListener;
    }

    public final BaseQuickAdapter$OnItemLongClickListener getOnItemLongClickListener() {
        return this.mOnItemLongClickListener;
    }

    public int getParentPosition(@NonNull T t) {
        int itemPosition = getItemPosition(t);
        if (itemPosition == -1) {
            return -1;
        }
        int level = t instanceof IExpandable ? ((IExpandable) t).getLevel() : Integer.MAX_VALUE;
        if (level == 0) {
            return itemPosition;
        }
        if (level == -1) {
            return -1;
        }
        while (itemPosition >= 0) {
            Object obj = this.mData.get(itemPosition);
            if (obj instanceof IExpandable) {
                IExpandable iExpandable = (IExpandable) obj;
                if (iExpandable.getLevel() >= 0 && iExpandable.getLevel() < level) {
                    return itemPosition;
                }
            }
            itemPosition--;
        }
        return -1;
    }

    protected RecyclerView getRecyclerView() {
        return this.mRecyclerView;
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
        return baseViewHolder == null ? null : baseViewHolder.getView(i2);
    }

    public boolean hasSubItems(IExpandable iExpandable) {
        boolean z = false;
        if (iExpandable == null) {
            return false;
        }
        List subItems = iExpandable.getSubItems();
        if (subItems != null && subItems.size() > 0) {
            z = true;
        }
        return z;
    }

    public boolean isExpandable(T t) {
        return t != null && (t instanceof IExpandable);
    }

    public void isFirstOnly(boolean z) {
        this.mFirstOnlyEnable = z;
    }

    protected boolean isFixedViewType(int i) {
        if (!(i == 1365 || i == 273 || i == 819)) {
            if (i != 546) {
                return false;
            }
        }
        return true;
    }

    public boolean isFooterViewAsFlow() {
        return this.footerViewAsFlow;
    }

    public boolean isHeaderViewAsFlow() {
        return this.headerViewAsFlow;
    }

    public boolean isLoadMoreEnable() {
        return this.mLoadMoreEnable;
    }

    public boolean isLoading() {
        return this.mLoading;
    }

    public boolean isUpFetchEnable() {
        return this.mUpFetchEnable;
    }

    public boolean isUpFetching() {
        return this.mUpFetching;
    }

    public void isUseEmpty(boolean z) {
        this.mIsUseEmpty = z;
    }

    public void loadMoreComplete() {
        if (getLoadMoreViewCount() != 0) {
            this.mLoading = false;
            this.mNextLoadEnable = true;
            this.mLoadMoreView.setLoadMoreStatus(1);
            notifyItemChanged(getLoadMoreViewPosition());
        }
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

    public void loadMoreFail() {
        if (getLoadMoreViewCount() != 0) {
            this.mLoading = false;
            this.mLoadMoreView.setLoadMoreStatus(3);
            notifyItemChanged(getLoadMoreViewPosition());
        }
    }

    public void notifyLoadMoreToLoading() {
        if (this.mLoadMoreView.getLoadMoreStatus() != 2) {
            this.mLoadMoreView.setLoadMoreStatus(1);
            notifyItemChanged(getLoadMoreViewPosition());
        }
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new BaseQuickAdapter$4(this, gridLayoutManager));
        }
    }

    public void onBindViewHolder(K k, int i) {
        autoUpFetch(i);
        autoLoadMore(i);
        int itemViewType = k.getItemViewType();
        i -= getHeaderLayoutCount();
        if (itemViewType != 0) {
            if (itemViewType == 273) {
                return;
            }
            if (itemViewType == 546) {
                this.mLoadMoreView.convert(k);
                return;
            } else if (itemViewType == 819 || itemViewType == 1365) {
                return;
            }
        }
        convert(k, getItem(i));
    }

    protected K onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        int i2 = this.mLayoutResId;
        MultiTypeDelegate multiTypeDelegate = this.mMultiTypeDelegate;
        if (multiTypeDelegate != null) {
            i2 = multiTypeDelegate.getLayoutId(i);
        }
        return createBaseViewHolder(viewGroup, i2);
    }

    public K onCreateViewHolder(ViewGroup viewGroup, int i) {
        K loadingView;
        View view;
        this.mContext = viewGroup.getContext();
        this.mLayoutInflater = LayoutInflater.from(this.mContext);
        if (i != 273) {
            if (i == 546) {
                loadingView = getLoadingView(viewGroup);
            } else if (i == 819) {
                view = this.mFooterLayout;
            } else if (i != 1365) {
                loadingView = onCreateDefViewHolder(viewGroup, i);
                bindViewClickListener(loadingView);
            } else {
                view = this.mEmptyLayout;
            }
            loadingView.setAdapter(this);
            return loadingView;
        }
        view = this.mHeaderLayout;
        loadingView = createBaseViewHolder(view);
        loadingView.setAdapter(this);
        return loadingView;
    }

    public void onViewAttachedToWindow(K k) {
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

    public void openLoadAnimation() {
        this.mOpenAnimationEnable = true;
    }

    public void openLoadAnimation(int i) {
        BaseAnimation alphaInAnimation;
        this.mOpenAnimationEnable = true;
        this.mCustomAnimation = null;
        if (i == 1) {
            alphaInAnimation = new AlphaInAnimation();
        } else if (i == 2) {
            alphaInAnimation = new ScaleInAnimation();
        } else if (i == 3) {
            alphaInAnimation = new SlideInBottomAnimation();
        } else if (i == 4) {
            alphaInAnimation = new SlideInLeftAnimation();
        } else if (i == 5) {
            alphaInAnimation = new SlideInRightAnimation();
        } else {
            return;
        }
        this.mSelectAnimation = alphaInAnimation;
    }

    public void openLoadAnimation(BaseAnimation baseAnimation) {
        this.mOpenAnimationEnable = true;
        this.mCustomAnimation = baseAnimation;
    }

    public final void refreshNotifyItemChanged(int i) {
        notifyItemChanged(i + getHeaderLayoutCount());
    }

    public void remove(@IntRange(from = 0) int i) {
        this.mData.remove(i);
        i += getHeaderLayoutCount();
        notifyItemRemoved(i);
        compatibilityDataSizeChanged(0);
        notifyItemRangeChanged(i, this.mData.size() - i);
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

    public void removeAllHeaderView() {
        if (getHeaderLayoutCount() != 0) {
            this.mHeaderLayout.removeAllViews();
            int headerViewPosition = getHeaderViewPosition();
            if (headerViewPosition != -1) {
                notifyItemRemoved(headerViewPosition);
            }
        }
    }

    public void removeFooterView(View view) {
        if (getFooterLayoutCount() != 0) {
            this.mFooterLayout.removeView(view);
            if (this.mFooterLayout.getChildCount() == 0) {
                int footerViewPosition = getFooterViewPosition();
                if (footerViewPosition != -1) {
                    notifyItemRemoved(footerViewPosition);
                }
            }
        }
    }

    public void removeHeaderView(View view) {
        if (getHeaderLayoutCount() != 0) {
            this.mHeaderLayout.removeView(view);
            if (this.mHeaderLayout.getChildCount() == 0) {
                int headerViewPosition = getHeaderViewPosition();
                if (headerViewPosition != -1) {
                    notifyItemRemoved(headerViewPosition);
                }
            }
        }
    }

    public void replaceData(@NonNull Collection<? extends T> collection) {
        Collection<? extends T> collection2 = this.mData;
        if (collection != collection2) {
            collection2.clear();
            this.mData.addAll(collection);
        }
        notifyDataSetChanged();
    }

    @Deprecated
    public void setAutoLoadMoreSize(int i) {
        setPreLoadNumber(i);
    }

    public void setData(@IntRange(from = 0) int i, @NonNull T t) {
        this.mData.set(i, t);
        notifyItemChanged(i + getHeaderLayoutCount());
    }

    public void setDuration(int i) {
        this.mDuration = i;
    }

    @Deprecated
    public void setEmptyView(int i) {
        checkNotNull();
        setEmptyView(i, getRecyclerView());
    }

    public void setEmptyView(int i, ViewGroup viewGroup) {
        setEmptyView(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
    }

    public void setEmptyView(View view) {
        Object obj;
        int i = 0;
        if (this.mEmptyLayout == null) {
            this.mEmptyLayout = new FrameLayout(view.getContext());
            LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -1);
            LayoutParams layoutParams2 = view.getLayoutParams();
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
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        this.mEmptyLayout.addView(view);
        this.mIsUseEmpty = true;
        if (obj != null && getEmptyViewCount() == 1) {
            if (this.mHeadAndEmptyEnable && getHeaderLayoutCount() != 0) {
                i = 1;
            }
            notifyItemInserted(i);
        }
    }

    public void setEnableLoadMore(boolean z) {
        int loadMoreViewCount = getLoadMoreViewCount();
        this.mLoadMoreEnable = z;
        int loadMoreViewCount2 = getLoadMoreViewCount();
        if (loadMoreViewCount == 1) {
            if (loadMoreViewCount2 == 0) {
                notifyItemRemoved(getLoadMoreViewPosition());
            }
        } else if (loadMoreViewCount2 == 1) {
            this.mLoadMoreView.setLoadMoreStatus(1);
            notifyItemInserted(getLoadMoreViewPosition());
        }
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

    public void setFooterViewAsFlow(boolean z) {
        this.footerViewAsFlow = z;
    }

    protected void setFullSpan(ViewHolder viewHolder) {
        if (viewHolder.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) viewHolder.itemView.getLayoutParams()).setFullSpan(true);
        }
    }

    public void setHeaderAndEmpty(boolean z) {
        setHeaderFooterEmpty(z, false);
    }

    public void setHeaderFooterEmpty(boolean z, boolean z2) {
        this.mHeadAndEmptyEnable = z;
        this.mFootAndEmptyEnable = z2;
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

    public void setHeaderViewAsFlow(boolean z) {
        this.headerViewAsFlow = z;
    }

    public void setLayoutResId(int i) {
        if (i != 0) {
            this.mLayoutResId = i;
        }
        this.mLayoutResId = i;
    }

    public void setLoadMoreView(LoadMoreView loadMoreView) {
        this.mLoadMoreView = loadMoreView;
    }

    public void setMultiTypeDelegate(MultiTypeDelegate<T> multiTypeDelegate) {
        this.mMultiTypeDelegate = multiTypeDelegate;
    }

    public void setNewData(@Nullable List<T> list) {
        List arrayList;
        if (list == null) {
            arrayList = new ArrayList();
        }
        this.mData = arrayList;
        if (this.mRequestLoadMoreListener != null) {
            this.mNextLoadEnable = true;
            this.mLoadMoreEnable = true;
            this.mLoading = false;
            this.mLoadMoreView.setLoadMoreStatus(1);
        }
        this.mLastPosition = -1;
        notifyDataSetChanged();
    }

    public void setNotDoAnimationCount(int i) {
        this.mLastPosition = i;
    }

    public void setOnItemChildClickListener(BaseQuickAdapter$OnItemChildClickListener baseQuickAdapter$OnItemChildClickListener) {
        this.mOnItemChildClickListener = baseQuickAdapter$OnItemChildClickListener;
    }

    public void setOnItemChildLongClickListener(BaseQuickAdapter$OnItemChildLongClickListener baseQuickAdapter$OnItemChildLongClickListener) {
        this.mOnItemChildLongClickListener = baseQuickAdapter$OnItemChildLongClickListener;
    }

    public void setOnItemClick(View view, int i) {
        getOnItemClickListener().onItemClick(this, view, i);
    }

    public void setOnItemClickListener(@Nullable BaseQuickAdapter$OnItemClickListener baseQuickAdapter$OnItemClickListener) {
        this.mOnItemClickListener = baseQuickAdapter$OnItemClickListener;
    }

    public boolean setOnItemLongClick(View view, int i) {
        return getOnItemLongClickListener().onItemLongClick(this, view, i);
    }

    public void setOnItemLongClickListener(BaseQuickAdapter$OnItemLongClickListener baseQuickAdapter$OnItemLongClickListener) {
        this.mOnItemLongClickListener = baseQuickAdapter$OnItemLongClickListener;
    }

    @Deprecated
    public void setOnLoadMoreListener(BaseQuickAdapter$RequestLoadMoreListener baseQuickAdapter$RequestLoadMoreListener) {
        openLoadMore(baseQuickAdapter$RequestLoadMoreListener);
    }

    public void setOnLoadMoreListener(BaseQuickAdapter$RequestLoadMoreListener baseQuickAdapter$RequestLoadMoreListener, RecyclerView recyclerView) {
        openLoadMore(baseQuickAdapter$RequestLoadMoreListener);
        if (getRecyclerView() == null) {
            setRecyclerView(recyclerView);
        }
    }

    public void setPreLoadNumber(int i) {
        if (i > 1) {
            this.mPreLoadNumber = i;
        }
    }

    public void setSpanSizeLookup(BaseQuickAdapter$SpanSizeLookup baseQuickAdapter$SpanSizeLookup) {
        this.mSpanSizeLookup = baseQuickAdapter$SpanSizeLookup;
    }

    public void setStartUpFetchPosition(int i) {
        this.mStartUpFetchPosition = i;
    }

    public void setUpFetchEnable(boolean z) {
        this.mUpFetchEnable = z;
    }

    public void setUpFetchListener(BaseQuickAdapter$UpFetchListener baseQuickAdapter$UpFetchListener) {
        this.mUpFetchListener = baseQuickAdapter$UpFetchListener;
    }

    public void setUpFetching(boolean z) {
        this.mUpFetching = z;
    }

    protected void startAnim(Animator animator, int i) {
        animator.setDuration((long) this.mDuration).start();
        animator.setInterpolator(this.mInterpolator);
    }
}
