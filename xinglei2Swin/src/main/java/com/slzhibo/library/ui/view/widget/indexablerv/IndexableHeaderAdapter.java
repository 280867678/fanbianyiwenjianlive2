package com.slzhibo.library.ui.view.widget.indexablerv;

import java.util.List;

public abstract class IndexableHeaderAdapter<T> extends AbstractHeaderFooterAdapter<T> {

    public interface OnItemHeaderClickListener<T> extends OnItemClickListener<T> {
    }

    public interface OnItemHeaderLongClickListener<T> extends OnItemLongClickListener<T> {
    }

    int getHeaderFooterType() {
        return 1;
    }

    public /* bridge */ /* synthetic */ void addData(int i, Object obj) {
        super.addData(i, obj);
    }

    public /* bridge */ /* synthetic */ void addData(Object obj) {
        super.addData(obj);
    }

    public /* bridge */ /* synthetic */ void addDatas(int i, List list) {
        super.addDatas(i, list);
    }

    public /* bridge */ /* synthetic */ void addDatas(List list) {
        super.addDatas(list);
    }

    public /* bridge */ /* synthetic */ void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    public /* bridge */ /* synthetic */ void removeData(Object obj) {
        super.removeData(obj);
    }

    public IndexableHeaderAdapter(String str, String str2, List<T> list) {
        super(str, str2, list);
    }

    public void setOnItemHeaderClickListener(OnItemHeaderClickListener<T> onItemHeaderClickListener) {
        this.mListener = onItemHeaderClickListener;
    }

    public void setOnItemHeaderLongClickListener(OnItemHeaderLongClickListener<T> onItemHeaderLongClickListener) {
        this.mLongListener = onItemHeaderLongClickListener;
    }
}
