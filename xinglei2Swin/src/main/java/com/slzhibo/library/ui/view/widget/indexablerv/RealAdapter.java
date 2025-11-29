package com.slzhibo.library.ui.view.widget.indexablerv;

import android.util.SparseArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter.OnItemContentClickListener;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter.OnItemContentLongClickListener;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter.OnItemTitleClickListener;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter.OnItemTitleLongClickListener;
import java.util.ArrayList;

class RealAdapter<T extends IndexableEntity> extends Adapter<ViewHolder> {
    private IndexableAdapter<T> mAdapter;
    private OnItemContentClickListener<T> mContentClickListener;
    private OnItemContentLongClickListener<T> mContentLongClickListener;
    private ArrayList<EntityWrapper<T>> mDatas;
    private ArrayList<EntityWrapper<T>> mDatasList = new ArrayList();
    private SparseArray<IndexableFooterAdapter> mFooterAdapterMap = new SparseArray();
    private ArrayList<EntityWrapper<T>> mFooterDatasList = new ArrayList();
    private SparseArray<IndexableHeaderAdapter> mHeaderAdapterMap = new SparseArray();
    private ArrayList<EntityWrapper<T>> mHeaderDatasList = new ArrayList();
    private OnItemTitleClickListener mTitleClickListener;
    private OnItemTitleLongClickListener mTitleLongClickListener;

    RealAdapter() {
    }

    void setIndexableAdapter(IndexableAdapter<T> indexableAdapter) {
        this.mAdapter = indexableAdapter;
    }

    void addIndexableHeaderAdapter(IndexableHeaderAdapter indexableHeaderAdapter) {
        this.mHeaderDatasList.addAll(0, indexableHeaderAdapter.getDatas());
        this.mDatasList.addAll(0, indexableHeaderAdapter.getDatas());
        this.mHeaderAdapterMap.put(indexableHeaderAdapter.getItemViewType(), indexableHeaderAdapter);
        notifyDataSetChanged();
    }

    void removeIndexableHeaderAdapter(IndexableHeaderAdapter indexableHeaderAdapter) {
        this.mHeaderDatasList.removeAll(indexableHeaderAdapter.getDatas());
        if (this.mDatasList.size() > 0) {
            this.mDatasList.removeAll(indexableHeaderAdapter.getDatas());
        }
        this.mHeaderAdapterMap.remove(indexableHeaderAdapter.getItemViewType());
        notifyDataSetChanged();
    }

    void addIndexableFooterAdapter(IndexableFooterAdapter indexableFooterAdapter) {
        this.mFooterDatasList.addAll(indexableFooterAdapter.getDatas());
        this.mDatasList.addAll(indexableFooterAdapter.getDatas());
        this.mFooterAdapterMap.put(indexableFooterAdapter.getItemViewType(), indexableFooterAdapter);
        notifyDataSetChanged();
    }

    void removeIndexableFooterAdapter(IndexableFooterAdapter indexableFooterAdapter) {
        this.mFooterDatasList.removeAll(indexableFooterAdapter.getDatas());
        if (this.mDatasList.size() > 0) {
            this.mDatasList.removeAll(indexableFooterAdapter.getDatas());
        }
        this.mFooterAdapterMap.remove(indexableFooterAdapter.getItemViewType());
        notifyDataSetChanged();
    }

    void setDatas(ArrayList<EntityWrapper<T>> arrayList) {
        if (this.mDatas != null && this.mDatasList.size() > this.mHeaderDatasList.size() + this.mFooterDatasList.size()) {
            this.mDatasList.removeAll(this.mDatas);
        }
        this.mDatas = arrayList;
        this.mDatasList.addAll(this.mHeaderDatasList.size(), arrayList);
        notifyDataSetChanged();
    }

    ArrayList<EntityWrapper<T>> getItems() {
        return this.mDatasList;
    }

    public int getItemViewType(int i) {
        return ((EntityWrapper) this.mDatasList.get(i)).getItemType();
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, final int i) {
        if (i == 2147483646) {
            viewGroup = this.mAdapter.onCreateTitleViewHolder(viewGroup);
        } else if (i == Integer.MAX_VALUE) {
            viewGroup = this.mAdapter.onCreateContentViewHolder(viewGroup);
        } else {
            AbstractHeaderFooterAdapter abstractHeaderFooterAdapter;
            if (this.mHeaderAdapterMap.indexOfKey(i) >= 0) {
                abstractHeaderFooterAdapter = (AbstractHeaderFooterAdapter) this.mHeaderAdapterMap.get(i);
            } else {
                abstractHeaderFooterAdapter = (AbstractHeaderFooterAdapter) this.mFooterAdapterMap.get(i);
            }
            viewGroup = abstractHeaderFooterAdapter.onCreateContentViewHolder(viewGroup);
        }
        viewGroup.itemView.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                int adapterPosition = viewGroup.getAdapterPosition();
                if (adapterPosition != -1) {
                    EntityWrapper entityWrapper = (EntityWrapper) RealAdapter.this.mDatasList.get(adapterPosition);
                    int i = i;
                    if (i == 2147483646) {
                        if (RealAdapter.this.mTitleClickListener != null) {
                            RealAdapter.this.mTitleClickListener.onItemClick(view, adapterPosition, entityWrapper.getIndexTitle());
                        }
                    } else if (i != Integer.MAX_VALUE) {
                        AbstractHeaderFooterAdapter abstractHeaderFooterAdapter;
                        if (RealAdapter.this.mHeaderAdapterMap.indexOfKey(i) >= 0) {
                            abstractHeaderFooterAdapter = (AbstractHeaderFooterAdapter) RealAdapter.this.mHeaderAdapterMap.get(i);
                        } else {
                            abstractHeaderFooterAdapter = (AbstractHeaderFooterAdapter) RealAdapter.this.mFooterAdapterMap.get(i);
                        }
                        if (abstractHeaderFooterAdapter != null) {
                            OnItemClickListener onItemClickListener = abstractHeaderFooterAdapter.getOnItemClickListener();
                            if (onItemClickListener != null) {
                                onItemClickListener.onItemClick(view, adapterPosition, entityWrapper.getData());
                            }
                        }
                    } else if (RealAdapter.this.mContentClickListener != null) {
                        RealAdapter.this.mContentClickListener.onItemClick(view, entityWrapper.getOriginalPosition(), adapterPosition, entityWrapper.getData());
                    }
                }
            }
        });
        viewGroup.itemView.setOnLongClickListener(new OnLongClickListener() {
            public boolean onLongClick(View view) {
                int adapterPosition = viewGroup.getAdapterPosition();
                EntityWrapper entityWrapper = (EntityWrapper) RealAdapter.this.mDatasList.get(adapterPosition);
                int i = i;
                if (i == 2147483646) {
                    if (RealAdapter.this.mTitleLongClickListener != null) {
                        return RealAdapter.this.mTitleLongClickListener.onItemLongClick(view, adapterPosition, entityWrapper.getIndexTitle());
                    }
                    return true;
                } else if (i != Integer.MAX_VALUE) {
                    AbstractHeaderFooterAdapter abstractHeaderFooterAdapter;
                    if (RealAdapter.this.mHeaderAdapterMap.indexOfKey(i) >= 0) {
                        abstractHeaderFooterAdapter = (AbstractHeaderFooterAdapter) RealAdapter.this.mHeaderAdapterMap.get(i);
                    } else {
                        abstractHeaderFooterAdapter = (AbstractHeaderFooterAdapter) RealAdapter.this.mFooterAdapterMap.get(i);
                    }
                    if (abstractHeaderFooterAdapter != null) {
                        OnItemLongClickListener onItemLongClickListener = abstractHeaderFooterAdapter.getOnItemLongClickListener();
                        if (onItemLongClickListener != null) {
                            return onItemLongClickListener.onItemLongClick(view, adapterPosition, entityWrapper.getData());
                        }
                    }
                    return null;
                } else if (RealAdapter.this.mContentLongClickListener != null) {
                    return RealAdapter.this.mContentLongClickListener.onItemLongClick(view, entityWrapper.getOriginalPosition(), adapterPosition, entityWrapper.getData());
                } else {
                    return true;
                }
            }
        });
        return viewGroup;
    }

    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        EntityWrapper entityWrapper = (EntityWrapper) this.mDatasList.get(i);
        i = getItemViewType(i);
        if (i == 2147483646) {
            if (4 == viewHolder.itemView.getVisibility()) {
                viewHolder.itemView.setVisibility(0);
            }
            this.mAdapter.onBindTitleViewHolder(viewHolder, entityWrapper.getIndexTitle());
        } else if (i == Integer.MAX_VALUE) {
            this.mAdapter.onBindContentViewHolder(viewHolder, (IndexableEntity) entityWrapper.getData());
        } else {
            if (this.mHeaderAdapterMap.indexOfKey(i) >= 0) {
                i = (AbstractHeaderFooterAdapter) this.mHeaderAdapterMap.get(i);
            } else {
                i = (AbstractHeaderFooterAdapter) this.mFooterAdapterMap.get(i);
            }
            i.onBindContentViewHolder(viewHolder, entityWrapper.getData());
        }
    }

    public int getItemCount() {
        return this.mDatasList.size();
    }

    void setOnItemTitleClickListener(OnItemTitleClickListener onItemTitleClickListener) {
        this.mTitleClickListener = onItemTitleClickListener;
    }

    void setOnItemContentClickListener(OnItemContentClickListener<T> onItemContentClickListener) {
        this.mContentClickListener = onItemContentClickListener;
    }

    void setOnItemTitleLongClickListener(OnItemTitleLongClickListener onItemTitleLongClickListener) {
        this.mTitleLongClickListener = onItemTitleLongClickListener;
    }

    void setOnItemContentLongClickListener(OnItemContentLongClickListener<T> onItemContentLongClickListener) {
        this.mContentLongClickListener = onItemContentLongClickListener;
    }

    void addHeaderFooterData(boolean z, EntityWrapper entityWrapper, EntityWrapper entityWrapper2) {
        processAddHeaderFooterData(z ? this.mHeaderDatasList : this.mFooterDatasList, entityWrapper, entityWrapper2);
    }

    private void processAddHeaderFooterData(ArrayList<EntityWrapper<T>> arrayList, EntityWrapper entityWrapper, EntityWrapper entityWrapper2) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (((EntityWrapper) arrayList.get(i)) == entityWrapper) {
                i++;
                arrayList.add(i, entityWrapper2);
                this.mDatasList.add(arrayList == this.mFooterDatasList ? ((this.mDatasList.size() - this.mFooterDatasList.size()) + 1) + i : i, entityWrapper2);
                notifyItemInserted(i);
                return;
            }
        }
    }

    void removeHeaderFooterData(boolean z, EntityWrapper entityWrapper) {
        processremoveHeaderFooterData(z ? this.mHeaderDatasList : this.mFooterDatasList, entityWrapper);
    }

    private void processremoveHeaderFooterData(ArrayList<EntityWrapper<T>> arrayList, EntityWrapper entityWrapper) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (((EntityWrapper) arrayList.get(i)) == entityWrapper) {
                arrayList.remove(entityWrapper);
                this.mDatasList.remove(entityWrapper);
                notifyItemRemoved(i);
                return;
            }
        }
    }
}
