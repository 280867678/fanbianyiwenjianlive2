package com.slzhibo.library.ui.view.widget.indexablerv;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.slzhibo.library.ui.view.widget.indexablerv.database.HeaderFooterDataObservable;
import com.slzhibo.library.ui.view.widget.indexablerv.database.HeaderFooterDataObserver;
import com.slzhibo.library.ui.view.widget.indexablerv.database.IndexBarDataObservable;
import com.slzhibo.library.ui.view.widget.indexablerv.database.IndexBarDataObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

abstract class AbstractHeaderFooterAdapter<T> {
    private final HeaderFooterDataObservable mDataSetObservable = new HeaderFooterDataObservable();
    ArrayList<EntityWrapper<T>> mEntityWrapperList = new ArrayList();
    private String mIndex;
    private final IndexBarDataObservable mIndexBarDataSetObservable = new IndexBarDataObservable();
    private String mIndexTitle;
    protected OnItemClickListener<T> mListener;
    protected OnItemLongClickListener<T> mLongListener;

    interface OnItemClickListener<T> {
        void onItemClick(View view, int i, T t);
    }

    interface OnItemLongClickListener<T> {
        boolean onItemLongClick(View view, int i, T t);
    }

    int getHeaderFooterType() {
        return 1;
    }

    public abstract int getItemViewType();

    public abstract void onBindContentViewHolder(ViewHolder viewHolder, T t);

    public abstract ViewHolder onCreateContentViewHolder(ViewGroup viewGroup);

    public AbstractHeaderFooterAdapter(String str, String str2, List<T> list) {
        this.mIndex = str;
        this.mIndexTitle = str2;
        if (str2 != null) {
            wrapEntity().setItemType(2147483646);
        }
        for (str = null; str < list.size(); str++) {
            wrapEntity().setData(list.get(str));
        }
    }

    private EntityWrapper<T> wrapEntity() {
        EntityWrapper<T> entityWrapper = new EntityWrapper();
        entityWrapper.setIndex(this.mIndex);
        entityWrapper.setIndexTitle(this.mIndexTitle);
        entityWrapper.setHeaderFooterType(getHeaderFooterType());
        this.mEntityWrapperList.add(entityWrapper);
        return entityWrapper;
    }

    private EntityWrapper<T> wrapEntity(int i) {
        EntityWrapper<T> entityWrapper = new EntityWrapper();
        entityWrapper.setIndex(this.mIndex);
        entityWrapper.setIndexTitle(this.mIndexTitle);
        entityWrapper.setHeaderFooterType(getHeaderFooterType());
        this.mEntityWrapperList.add(i, entityWrapper);
        return entityWrapper;
    }

    public void notifyDataSetChanged() {
        this.mDataSetObservable.notifyChanged();
    }

    public void addData(T t) {
        int size = this.mEntityWrapperList.size();
        EntityWrapper wrapEntity = wrapEntity();
        wrapEntity.setItemType(getItemViewType());
        wrapEntity.setData(t);
        if (size > 0) {
            this.mDataSetObservable.notifyAdd(getHeaderFooterType() == 1, this.mEntityWrapperList.get(size - 1), wrapEntity);
            this.mIndexBarDataSetObservable.notifyChanged();
        }
    }

    public void removeData(T t) {
        Iterator it = this.mEntityWrapperList.iterator();
        while (it.hasNext()) {
            EntityWrapper entityWrapper = (EntityWrapper) it.next();
            if (entityWrapper.getData() == t) {
                this.mEntityWrapperList.remove(entityWrapper);
                t = this.mDataSetObservable;
                boolean z = true;
                if (getHeaderFooterType() != 1) {
                    z = false;
                }
                t.notifyRemove(z, entityWrapper);
                this.mIndexBarDataSetObservable.notifyChanged();
                return;
            }
        }
    }

    public void addData(int i, T t) {
        int size = this.mEntityWrapperList.size();
        if (i < size) {
            EntityWrapper wrapEntity = wrapEntity(i + 1);
            wrapEntity.setItemType(getItemViewType());
            wrapEntity.setData(t);
            if (size > 0) {
                t = this.mDataSetObservable;
                boolean z = true;
                if (getHeaderFooterType() != 1) {
                    z = false;
                }
                t.notifyAdd(z, this.mEntityWrapperList.get(i), wrapEntity);
                this.mIndexBarDataSetObservable.notifyChanged();
            }
        }
    }

    public void addDatas(List<T> list) {
        for (int i = 0; i < list.size(); i++) {
            addData(list.get(i));
        }
    }

    public void addDatas(int i, List<T> list) {
        if (i < this.mEntityWrapperList.size()) {
            for (int size = list.size() - 1; size >= 0; size--) {
                addData(i, list.get(size));
            }
        }
    }

    OnItemClickListener<T> getOnItemClickListener() {
        return this.mListener;
    }

    OnItemLongClickListener getOnItemLongClickListener() {
        return this.mLongListener;
    }

    ArrayList<EntityWrapper<T>> getDatas() {
        Iterator it = this.mEntityWrapperList.iterator();
        while (it.hasNext()) {
            EntityWrapper entityWrapper = (EntityWrapper) it.next();
            if (entityWrapper.getItemType() == Integer.MAX_VALUE) {
                entityWrapper.setItemType(getItemViewType());
            }
        }
        return this.mEntityWrapperList;
    }

    void registerDataSetObserver(HeaderFooterDataObserver headerFooterDataObserver) {
        this.mDataSetObservable.registerObserver(headerFooterDataObserver);
    }

    void unregisterDataSetObserver(HeaderFooterDataObserver headerFooterDataObserver) {
        this.mDataSetObservable.unregisterObserver(headerFooterDataObserver);
    }

    void registerIndexBarDataSetObserver(IndexBarDataObserver indexBarDataObserver) {
        this.mIndexBarDataSetObservable.registerObserver(indexBarDataObserver);
    }

    void unregisterIndexBarDataSetObserver(IndexBarDataObserver indexBarDataObserver) {
        this.mIndexBarDataSetObservable.unregisterObserver(indexBarDataObserver);
    }
}
