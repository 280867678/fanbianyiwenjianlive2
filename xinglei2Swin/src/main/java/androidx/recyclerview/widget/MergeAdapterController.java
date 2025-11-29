package androidx.recyclerview.widget;

import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import androidx.recyclerview.widget.MergeAdapter.Config;
import androidx.recyclerview.widget.MergeAdapter.Config.StableIdMode;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.Adapter.StateRestorationPolicy;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.StableIdStorage.IsolatedStableIdStorage;
import androidx.recyclerview.widget.StableIdStorage.NoStableIdStorage;
import androidx.recyclerview.widget.StableIdStorage.SharedPoolStableIdStorage;
import androidx.recyclerview.widget.ViewTypeStorage.IsolatedViewTypeStorage;
import androidx.recyclerview.widget.ViewTypeStorage.SharedIdRangeViewTypeStorage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

class MergeAdapterController implements Callback {
    private List<WeakReference<RecyclerView>> mAttachedRecyclerViews = new ArrayList();
    private final IdentityHashMap<ViewHolder, NestedAdapterWrapper> mBinderLookup = new IdentityHashMap();
    private final MergeAdapter mMergeAdapter;
    private WrapperAndLocalPosition mReusableHolder = new WrapperAndLocalPosition();
    @NonNull
    private final StableIdMode mStableIdMode;
    private final StableIdStorage mStableIdStorage;
    private final ViewTypeStorage mViewTypeStorage;
    private List<NestedAdapterWrapper> mWrappers = new ArrayList();

    static class WrapperAndLocalPosition {
        boolean mInUse;
        int mLocalPosition;
        NestedAdapterWrapper mWrapper;

        WrapperAndLocalPosition() {
        }
    }

    MergeAdapterController(MergeAdapter mergeAdapter, Config config) {
        this.mMergeAdapter = mergeAdapter;
        if (config.isolateViewTypes != null) {
            this.mViewTypeStorage = new IsolatedViewTypeStorage();
        } else {
            this.mViewTypeStorage = new SharedIdRangeViewTypeStorage();
        }
        mergeAdapter = config.stableIdMode;
        this.mStableIdMode = mergeAdapter;
        if (mergeAdapter == StableIdMode.NO_STABLE_IDS) {
            this.mStableIdStorage = new NoStableIdStorage();
        } else if (mergeAdapter == StableIdMode.ISOLATED_STABLE_IDS) {
            this.mStableIdStorage = new IsolatedStableIdStorage();
        } else if (mergeAdapter == StableIdMode.SHARED_STABLE_IDS) {
            this.mStableIdStorage = new SharedPoolStableIdStorage();
        } else {
            throw new IllegalArgumentException("unknown stable id mode");
        }
    }

    @Nullable
    private NestedAdapterWrapper findWrapperFor(Adapter<ViewHolder> adapter) {
        adapter = indexOfWrapper(adapter);
        if (adapter == -1) {
            return null;
        }
        return (NestedAdapterWrapper) this.mWrappers.get(adapter);
    }

    private int indexOfWrapper(Adapter<ViewHolder> adapter) {
        int size = this.mWrappers.size();
        for (int i = 0; i < size; i++) {
            if (((NestedAdapterWrapper) this.mWrappers.get(i)).adapter == adapter) {
                return i;
            }
        }
        return -1;
    }

    boolean addAdapter(Adapter<ViewHolder> adapter) {
        return addAdapter(this.mWrappers.size(), adapter);
    }

    boolean addAdapter(int i, Adapter<ViewHolder> adapter) {
        if (i < 0 || i > this.mWrappers.size()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Index must be between 0 and ");
            stringBuilder.append(this.mWrappers.size());
            stringBuilder.append(". Given:");
            stringBuilder.append(i);
            throw new IndexOutOfBoundsException(stringBuilder.toString());
        }
        if (hasStableIds()) {
            Preconditions.checkArgument(adapter.hasStableIds(), "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
        } else if (adapter.hasStableIds()) {
            Log.w("MergeAdapter", "Stable ids in the adapter will be ignored as the MergeAdapter is configured not to have stable ids");
        }
        if (findWrapperFor(adapter) != null) {
            return false;
        }
        NestedAdapterWrapper nestedAdapterWrapper = new NestedAdapterWrapper(adapter, this, this.mViewTypeStorage, this.mStableIdStorage.createStableIdLookup());
        this.mWrappers.add(i, nestedAdapterWrapper);
        for (WeakReference weakReference : this.mAttachedRecyclerViews) {
            RecyclerView recyclerView = (RecyclerView) weakReference.get();
            if (recyclerView != null) {
                adapter.onAttachedToRecyclerView(recyclerView);
            }
        }
        if (nestedAdapterWrapper.getCachedItemCount() > 0) {
            this.mMergeAdapter.notifyItemRangeInserted(countItemsBefore(nestedAdapterWrapper), nestedAdapterWrapper.getCachedItemCount());
        }
        calculateAndUpdateStateRestorationPolicy();
        return true;
    }

    boolean removeAdapter(Adapter<ViewHolder> adapter) {
        int indexOfWrapper = indexOfWrapper(adapter);
        if (indexOfWrapper == -1) {
            return null;
        }
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.mWrappers.get(indexOfWrapper);
        int countItemsBefore = countItemsBefore(nestedAdapterWrapper);
        this.mWrappers.remove(indexOfWrapper);
        this.mMergeAdapter.notifyItemRangeRemoved(countItemsBefore, nestedAdapterWrapper.getCachedItemCount());
        for (WeakReference weakReference : this.mAttachedRecyclerViews) {
            RecyclerView recyclerView = (RecyclerView) weakReference.get();
            if (recyclerView != null) {
                adapter.onDetachedFromRecyclerView(recyclerView);
            }
        }
        nestedAdapterWrapper.dispose();
        calculateAndUpdateStateRestorationPolicy();
        return true;
    }

    private int countItemsBefore(NestedAdapterWrapper nestedAdapterWrapper) {
        int i = 0;
        for (NestedAdapterWrapper nestedAdapterWrapper2 : this.mWrappers) {
            if (nestedAdapterWrapper2 == nestedAdapterWrapper) {
                break;
            }
            i += nestedAdapterWrapper2.getCachedItemCount();
        }
        return i;
    }

    public long getItemId(int i) {
        i = findWrapperAndLocalPosition(i);
        long itemId = i.mWrapper.getItemId(i.mLocalPosition);
        releaseWrapperAndLocalPosition(i);
        return itemId;
    }

    public void onChanged(@NonNull NestedAdapterWrapper nestedAdapterWrapper) {
        this.mMergeAdapter.notifyDataSetChanged();
        calculateAndUpdateStateRestorationPolicy();
    }

    public void onItemRangeChanged(@NonNull NestedAdapterWrapper nestedAdapterWrapper, int i, int i2) {
        this.mMergeAdapter.notifyItemRangeChanged(i + countItemsBefore(nestedAdapterWrapper), i2);
    }

    public void onItemRangeChanged(@NonNull NestedAdapterWrapper nestedAdapterWrapper, int i, int i2, @Nullable Object obj) {
        this.mMergeAdapter.notifyItemRangeChanged(i + countItemsBefore(nestedAdapterWrapper), i2, obj);
    }

    public void onItemRangeInserted(@NonNull NestedAdapterWrapper nestedAdapterWrapper, int i, int i2) {
        this.mMergeAdapter.notifyItemRangeInserted(i + countItemsBefore(nestedAdapterWrapper), i2);
    }

    public void onItemRangeRemoved(@NonNull NestedAdapterWrapper nestedAdapterWrapper, int i, int i2) {
        this.mMergeAdapter.notifyItemRangeRemoved(i + countItemsBefore(nestedAdapterWrapper), i2);
    }

    public void onItemRangeMoved(@NonNull NestedAdapterWrapper nestedAdapterWrapper, int i, int i2) {
        nestedAdapterWrapper = countItemsBefore(nestedAdapterWrapper);
        this.mMergeAdapter.notifyItemMoved(i + nestedAdapterWrapper, i2 + nestedAdapterWrapper);
    }

    public void onStateRestorationPolicyChanged(NestedAdapterWrapper nestedAdapterWrapper) {
        calculateAndUpdateStateRestorationPolicy();
    }

    private void calculateAndUpdateStateRestorationPolicy() {
        StateRestorationPolicy computeStateRestorationPolicy = computeStateRestorationPolicy();
        if (computeStateRestorationPolicy != this.mMergeAdapter.getStateRestorationPolicy()) {
            this.mMergeAdapter.internalSetStateRestorationPolicy(computeStateRestorationPolicy);
        }
    }

    private StateRestorationPolicy computeStateRestorationPolicy() {
        for (NestedAdapterWrapper nestedAdapterWrapper : this.mWrappers) {
            StateRestorationPolicy stateRestorationPolicy = nestedAdapterWrapper.adapter.getStateRestorationPolicy();
            StateRestorationPolicy stateRestorationPolicy2 = StateRestorationPolicy.PREVENT;
            if (stateRestorationPolicy == stateRestorationPolicy2) {
                return stateRestorationPolicy2;
            }
            if (stateRestorationPolicy == StateRestorationPolicy.PREVENT_WHEN_EMPTY && nestedAdapterWrapper.getCachedItemCount() == 0) {
                return StateRestorationPolicy.PREVENT;
            }
        }
        return StateRestorationPolicy.ALLOW;
    }

    public int getTotalCount() {
        int i = 0;
        for (NestedAdapterWrapper cachedItemCount : this.mWrappers) {
            i += cachedItemCount.getCachedItemCount();
        }
        return i;
    }

    public int getItemViewType(int i) {
        i = findWrapperAndLocalPosition(i);
        int itemViewType = i.mWrapper.getItemViewType(i.mLocalPosition);
        releaseWrapperAndLocalPosition(i);
        return itemViewType;
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.mViewTypeStorage.getWrapperForGlobalType(i).onCreateViewHolder(viewGroup, i);
    }

    @NonNull
    private WrapperAndLocalPosition findWrapperAndLocalPosition(int i) {
        WrapperAndLocalPosition wrapperAndLocalPosition = this.mReusableHolder;
        if (wrapperAndLocalPosition.mInUse) {
            wrapperAndLocalPosition = new WrapperAndLocalPosition();
        } else {
            wrapperAndLocalPosition.mInUse = true;
        }
        int i2 = i;
        for (NestedAdapterWrapper nestedAdapterWrapper : this.mWrappers) {
            if (nestedAdapterWrapper.getCachedItemCount() > i2) {
                wrapperAndLocalPosition.mWrapper = nestedAdapterWrapper;
                wrapperAndLocalPosition.mLocalPosition = i2;
                break;
            }
            i2 -= nestedAdapterWrapper.getCachedItemCount();
        }
        if (wrapperAndLocalPosition.mWrapper != null) {
            return wrapperAndLocalPosition;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot find wrapper for ");
        stringBuilder.append(i);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private void releaseWrapperAndLocalPosition(WrapperAndLocalPosition wrapperAndLocalPosition) {
        wrapperAndLocalPosition.mInUse = false;
        wrapperAndLocalPosition.mWrapper = null;
        wrapperAndLocalPosition.mLocalPosition = -1;
        this.mReusableHolder = wrapperAndLocalPosition;
    }

    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        i = findWrapperAndLocalPosition(i);
        this.mBinderLookup.put(viewHolder, i.mWrapper);
        i.mWrapper.onBindViewHolder(viewHolder, i.mLocalPosition);
        releaseWrapperAndLocalPosition(i);
    }

    public boolean canRestoreState() {
        for (NestedAdapterWrapper nestedAdapterWrapper : this.mWrappers) {
            if (!nestedAdapterWrapper.adapter.canRestoreState()) {
                return false;
            }
        }
        return true;
    }

    public void onViewAttachedToWindow(ViewHolder viewHolder) {
        getWrapper(viewHolder).adapter.onViewAttachedToWindow(viewHolder);
    }

    public void onViewDetachedFromWindow(ViewHolder viewHolder) {
        getWrapper(viewHolder).adapter.onViewDetachedFromWindow(viewHolder);
    }

    public void onViewRecycled(ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.mBinderLookup.remove(viewHolder);
        if (nestedAdapterWrapper != null) {
            nestedAdapterWrapper.adapter.onViewRecycled(viewHolder);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot find wrapper for ");
        stringBuilder.append(viewHolder);
        stringBuilder.append(", seems like it is not bound by this adapter: ");
        stringBuilder.append(this);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public boolean onFailedToRecycleView(ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.mBinderLookup.remove(viewHolder);
        if (nestedAdapterWrapper != null) {
            return nestedAdapterWrapper.adapter.onFailedToRecycleView(viewHolder);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot find wrapper for ");
        stringBuilder.append(viewHolder);
        stringBuilder.append(", seems like it is not bound by this adapter: ");
        stringBuilder.append(this);
        throw new IllegalStateException(stringBuilder.toString());
    }

    @NonNull
    private NestedAdapterWrapper getWrapper(ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.mBinderLookup.get(viewHolder);
        if (nestedAdapterWrapper != null) {
            return nestedAdapterWrapper;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot find wrapper for ");
        stringBuilder.append(viewHolder);
        stringBuilder.append(", seems like it is not bound by this adapter: ");
        stringBuilder.append(this);
        throw new IllegalStateException(stringBuilder.toString());
    }

    private boolean isAttachedTo(RecyclerView recyclerView) {
        for (WeakReference weakReference : this.mAttachedRecyclerViews) {
            if (weakReference.get() == recyclerView) {
                return true;
            }
        }
        return null;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (!isAttachedTo(recyclerView)) {
            this.mAttachedRecyclerViews.add(new WeakReference(recyclerView));
            for (NestedAdapterWrapper nestedAdapterWrapper : this.mWrappers) {
                nestedAdapterWrapper.adapter.onAttachedToRecyclerView(recyclerView);
            }
        }
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        for (int size = this.mAttachedRecyclerViews.size() - 1; size >= 0; size--) {
            WeakReference weakReference = (WeakReference) this.mAttachedRecyclerViews.get(size);
            if (weakReference.get() == null) {
                this.mAttachedRecyclerViews.remove(size);
            } else if (weakReference.get() == recyclerView) {
                this.mAttachedRecyclerViews.remove(size);
                break;
            }
        }
        for (NestedAdapterWrapper nestedAdapterWrapper : this.mWrappers) {
            nestedAdapterWrapper.adapter.onDetachedFromRecyclerView(recyclerView);
        }
    }

    public int getLocalAdapterPosition(Adapter<? extends ViewHolder> adapter, ViewHolder viewHolder, int i) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.mBinderLookup.get(viewHolder);
        if (nestedAdapterWrapper == null) {
            return -1;
        }
        i -= countItemsBefore(nestedAdapterWrapper);
        if (i >= 0 && i < nestedAdapterWrapper.adapter.getItemCount()) {
            return nestedAdapterWrapper.adapter.findRelativeAdapterPositionIn(adapter, viewHolder, i);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Detected inconsistent adapter updates. The local position of the view holder maps to ");
        stringBuilder.append(i);
        stringBuilder.append(" which is out of bounds for the adapter with size ");
        stringBuilder.append(nestedAdapterWrapper.getCachedItemCount());
        stringBuilder.append(".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:");
        stringBuilder.append(viewHolder);
        stringBuilder.append("adapter:");
        stringBuilder.append(adapter);
        throw new IllegalStateException(stringBuilder.toString());
    }

    @Nullable
    public Adapter<? extends ViewHolder> getBoundAdapter(ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.mBinderLookup.get(viewHolder);
        if (nestedAdapterWrapper == null) {
            return null;
        }
        return nestedAdapterWrapper.adapter;
    }

    public List<Adapter<? extends ViewHolder>> getCopyOfAdapters() {
        if (this.mWrappers.isEmpty()) {
            return Collections.emptyList();
        }
        List<Adapter<? extends ViewHolder>> arrayList = new ArrayList(this.mWrappers.size());
        for (NestedAdapterWrapper nestedAdapterWrapper : this.mWrappers) {
            arrayList.add(nestedAdapterWrapper.adapter);
        }
        return arrayList;
    }

    public boolean hasStableIds() {
        return this.mStableIdMode != StableIdMode.NO_STABLE_IDS;
    }
}
