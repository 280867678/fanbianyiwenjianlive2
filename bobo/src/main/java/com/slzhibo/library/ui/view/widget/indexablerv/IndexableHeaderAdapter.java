package com.slzhibo.library.ui.view.widget.indexablerv;

import com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter;
import java.util.List;

public abstract class IndexableHeaderAdapter<T> extends AbstractHeaderFooterAdapter<T> {

    public interface OnItemHeaderClickListener<T> extends AbstractHeaderFooterAdapter.OnItemClickListener<T> {
    }

    public interface OnItemHeaderLongClickListener<T> extends AbstractHeaderFooterAdapter.OnItemLongClickListener<T> {
    }

    /* access modifiers changed from: package-private */
    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public int getHeaderFooterType() {
        return 1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addData(int i, Object obj) {
        super.addData(i, obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addData(Object obj) {
        super.addData(obj);
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addDatas(int i, List list) {
        super.addDatas(i, list);
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addDatas(List list) {
        super.addDatas(list);
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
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
