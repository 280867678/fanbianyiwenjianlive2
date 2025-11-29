package com.slzhibo.library.ui.view.widget.indexablerv;

import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableEntity;
import java.util.ArrayList;

/* access modifiers changed from: package-private */
public class RealAdapter<T extends IndexableEntity> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private IndexableAdapter<T> mAdapter;
    private IndexableAdapter.OnItemContentClickListener<T> mContentClickListener;
    private IndexableAdapter.OnItemContentLongClickListener<T> mContentLongClickListener;
    private ArrayList<EntityWrapper<T>> mDatas;
    private ArrayList<EntityWrapper<T>> mDatasList = new ArrayList<>();
    private SparseArray<IndexableFooterAdapter> mFooterAdapterMap = new SparseArray<>();
    private ArrayList<EntityWrapper<T>> mFooterDatasList = new ArrayList<>();
    private SparseArray<IndexableHeaderAdapter> mHeaderAdapterMap = new SparseArray<>();
    private ArrayList<EntityWrapper<T>> mHeaderDatasList = new ArrayList<>();
    private IndexableAdapter.OnItemTitleClickListener mTitleClickListener;
    private IndexableAdapter.OnItemTitleLongClickListener mTitleLongClickListener;

    RealAdapter() {
    }

    /* access modifiers changed from: package-private */
    public void setIndexableAdapter(IndexableAdapter<T> indexableAdapter) {
        this.mAdapter = indexableAdapter;
    }

    /* access modifiers changed from: package-private */
    public void addIndexableHeaderAdapter(IndexableHeaderAdapter indexableHeaderAdapter) {
        this.mHeaderDatasList.addAll(0, indexableHeaderAdapter.getDatas());
        this.mDatasList.addAll(0, indexableHeaderAdapter.getDatas());
        this.mHeaderAdapterMap.put(indexableHeaderAdapter.getItemViewType(), indexableHeaderAdapter);
        notifyDataSetChanged();
    }

    /* access modifiers changed from: package-private */
    public void removeIndexableHeaderAdapter(IndexableHeaderAdapter indexableHeaderAdapter) {
        this.mHeaderDatasList.removeAll(indexableHeaderAdapter.getDatas());
        if (this.mDatasList.size() > 0) {
            this.mDatasList.removeAll(indexableHeaderAdapter.getDatas());
        }
        this.mHeaderAdapterMap.remove(indexableHeaderAdapter.getItemViewType());
        notifyDataSetChanged();
    }

    /* access modifiers changed from: package-private */
    public void addIndexableFooterAdapter(IndexableFooterAdapter indexableFooterAdapter) {
        this.mFooterDatasList.addAll(indexableFooterAdapter.getDatas());
        this.mDatasList.addAll(indexableFooterAdapter.getDatas());
        this.mFooterAdapterMap.put(indexableFooterAdapter.getItemViewType(), indexableFooterAdapter);
        notifyDataSetChanged();
    }

    /* access modifiers changed from: package-private */
    public void removeIndexableFooterAdapter(IndexableFooterAdapter indexableFooterAdapter) {
        this.mFooterDatasList.removeAll(indexableFooterAdapter.getDatas());
        if (this.mDatasList.size() > 0) {
            this.mDatasList.removeAll(indexableFooterAdapter.getDatas());
        }
        this.mFooterAdapterMap.remove(indexableFooterAdapter.getItemViewType());
        notifyDataSetChanged();
    }

    /* access modifiers changed from: package-private */
    public void setDatas(ArrayList<EntityWrapper<T>> arrayList) {
        if (this.mDatas != null && this.mDatasList.size() > this.mHeaderDatasList.size() + this.mFooterDatasList.size()) {
            this.mDatasList.removeAll(this.mDatas);
        }
        this.mDatas = arrayList;
        this.mDatasList.addAll(this.mHeaderDatasList.size(), arrayList);
        notifyDataSetChanged();
    }

    /* access modifiers changed from: package-private */
    public ArrayList<EntityWrapper<T>> getItems() {
        return this.mDatasList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.mDatasList.get(i).getItemType();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, final int i) {
        final RecyclerView.ViewHolder viewHolder;
        IndexableFooterAdapter indexableFooterAdapter;
        if (i == 2147483646) {
            viewHolder = this.mAdapter.onCreateTitleViewHolder(viewGroup);
        } else if (i == Integer.MAX_VALUE) {
            viewHolder = this.mAdapter.onCreateContentViewHolder(viewGroup);
        } else {
            if (this.mHeaderAdapterMap.indexOfKey(i) >= 0) {
                indexableFooterAdapter = this.mHeaderAdapterMap.get(i);
            } else {
                indexableFooterAdapter = this.mFooterAdapterMap.get(i);
            }
            viewHolder = indexableFooterAdapter.onCreateContentViewHolder(viewGroup);
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.widget.indexablerv.RealAdapter.AnonymousClass1 */

            public void onClick(View view) {
                AbstractHeaderFooterAdapter abstractHeaderFooterAdapter;
                AbstractHeaderFooterAdapter.OnItemClickListener onItemClickListener;
                int adapterPosition = viewHolder.getAdapterPosition();
                if (adapterPosition != -1) {
                    EntityWrapper entityWrapper = (EntityWrapper) RealAdapter.this.mDatasList.get(adapterPosition);
                    int i = i;
                    if (i == 2147483646) {
                        if (RealAdapter.this.mTitleClickListener != null) {
                            RealAdapter.this.mTitleClickListener.onItemClick(view, adapterPosition, entityWrapper.getIndexTitle());
                        }
                    } else if (i != Integer.MAX_VALUE) {
                        if (RealAdapter.this.mHeaderAdapterMap.indexOfKey(i) >= 0) {
                            abstractHeaderFooterAdapter = (AbstractHeaderFooterAdapter) RealAdapter.this.mHeaderAdapterMap.get(i);
                        } else {
                            abstractHeaderFooterAdapter = (AbstractHeaderFooterAdapter) RealAdapter.this.mFooterAdapterMap.get(i);
                        }
                        if (abstractHeaderFooterAdapter != null && (onItemClickListener = abstractHeaderFooterAdapter.getOnItemClickListener()) != null) {
                            onItemClickListener.onItemClick(view, adapterPosition, entityWrapper.getData());
                        }
                    } else if (RealAdapter.this.mContentClickListener != null) {
                        RealAdapter.this.mContentClickListener.onItemClick(view, entityWrapper.getOriginalPosition(), adapterPosition, entityWrapper.getData());
                    }
                }
            }
        });
        viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            /* class com.slzhibo.library.ui.view.widget.indexablerv.RealAdapter.AnonymousClass2 */

            public boolean onLongClick(View view) {
                AbstractHeaderFooterAdapter abstractHeaderFooterAdapter;
                AbstractHeaderFooterAdapter.OnItemLongClickListener onItemLongClickListener;
                int adapterPosition = viewHolder.getAdapterPosition();
                EntityWrapper entityWrapper = (EntityWrapper) RealAdapter.this.mDatasList.get(adapterPosition);
                int i = i;
                if (i == 2147483646) {
                    if (RealAdapter.this.mTitleLongClickListener != null) {
                        return RealAdapter.this.mTitleLongClickListener.onItemLongClick(view, adapterPosition, entityWrapper.getIndexTitle());
                    }
                    return true;
                } else if (i != Integer.MAX_VALUE) {
                    if (RealAdapter.this.mHeaderAdapterMap.indexOfKey(i) >= 0) {
                        abstractHeaderFooterAdapter = (AbstractHeaderFooterAdapter) RealAdapter.this.mHeaderAdapterMap.get(i);
                    } else {
                        abstractHeaderFooterAdapter = (AbstractHeaderFooterAdapter) RealAdapter.this.mFooterAdapterMap.get(i);
                    }
                    if (abstractHeaderFooterAdapter == null || (onItemLongClickListener = abstractHeaderFooterAdapter.getOnItemLongClickListener()) == null) {
                        return false;
                    }
                    return onItemLongClickListener.onItemLongClick(view, adapterPosition, entityWrapper.getData());
                } else if (RealAdapter.this.mContentLongClickListener != null) {
                    return RealAdapter.this.mContentLongClickListener.onItemLongClick(view, entityWrapper.getOriginalPosition(), adapterPosition, entityWrapper.getData());
                } else {
                    return true;
                }
            }
        });
        return viewHolder;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IndexableFooterAdapter indexableFooterAdapter;
        EntityWrapper<T> entityWrapper = this.mDatasList.get(i);
        int itemViewType = getItemViewType(i);
        if (itemViewType == 2147483646) {
            if (4 == viewHolder.itemView.getVisibility()) {
                viewHolder.itemView.setVisibility(0);
            }
            this.mAdapter.onBindTitleViewHolder(viewHolder, entityWrapper.getIndexTitle());
        } else if (itemViewType == Integer.MAX_VALUE) {
            this.mAdapter.onBindContentViewHolder(viewHolder, entityWrapper.getData());
        } else {
            if (this.mHeaderAdapterMap.indexOfKey(itemViewType) >= 0) {
                indexableFooterAdapter = this.mHeaderAdapterMap.get(itemViewType);
            } else {
                indexableFooterAdapter = this.mFooterAdapterMap.get(itemViewType);
            }
            indexableFooterAdapter.onBindContentViewHolder(viewHolder, entityWrapper.getData());
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mDatasList.size();
    }

    /* access modifiers changed from: package-private */
    public void setOnItemTitleClickListener(IndexableAdapter.OnItemTitleClickListener onItemTitleClickListener) {
        this.mTitleClickListener = onItemTitleClickListener;
    }

    /* access modifiers changed from: package-private */
    public void setOnItemContentClickListener(IndexableAdapter.OnItemContentClickListener<T> onItemContentClickListener) {
        this.mContentClickListener = onItemContentClickListener;
    }

    /* access modifiers changed from: package-private */
    public void setOnItemTitleLongClickListener(IndexableAdapter.OnItemTitleLongClickListener onItemTitleLongClickListener) {
        this.mTitleLongClickListener = onItemTitleLongClickListener;
    }

    /* access modifiers changed from: package-private */
    public void setOnItemContentLongClickListener(IndexableAdapter.OnItemContentLongClickListener<T> onItemContentLongClickListener) {
        this.mContentLongClickListener = onItemContentLongClickListener;
    }

    /* access modifiers changed from: package-private */
    public void addHeaderFooterData(boolean z, EntityWrapper entityWrapper, EntityWrapper entityWrapper2) {
        processAddHeaderFooterData(z ? this.mHeaderDatasList : this.mFooterDatasList, entityWrapper, entityWrapper2);
    }

    private void processAddHeaderFooterData(ArrayList<EntityWrapper<T>> arrayList, EntityWrapper entityWrapper, EntityWrapper entityWrapper2) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) == entityWrapper) {
                int i2 = i + 1;
                arrayList.add(i2, entityWrapper2);
                this.mDatasList.add(arrayList == this.mFooterDatasList ? (this.mDatasList.size() - this.mFooterDatasList.size()) + 1 + i2 : i2, entityWrapper2);
                notifyItemInserted(i2);
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void removeHeaderFooterData(boolean z, EntityWrapper entityWrapper) {
        processremoveHeaderFooterData(z ? this.mHeaderDatasList : this.mFooterDatasList, entityWrapper);
    }

    private void processremoveHeaderFooterData(ArrayList<EntityWrapper<T>> arrayList, EntityWrapper entityWrapper) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) == entityWrapper) {
                arrayList.remove(entityWrapper);
                this.mDatasList.remove(entityWrapper);
                notifyItemRemoved(i);
                return;
            }
        }
    }
}
