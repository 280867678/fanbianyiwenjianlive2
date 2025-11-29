package com.slzhibo.library.p115ui.view.widget.indexablerv;

import com.slzhibo.library.p115ui.view.widget.indexablerv.AbstractHeaderFooterAdapter;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.widget.indexablerv.IndexableHeaderAdapter */
/* loaded from: classes11.dex */
public abstract class IndexableHeaderAdapter<T> extends AbstractHeaderFooterAdapter<T> {

    /* renamed from: com.slzhibo.library.ui.view.widget.indexablerv.IndexableHeaderAdapter$OnItemHeaderClickListener */
    /* loaded from: classes11.dex */
    public interface OnItemHeaderClickListener<T> extends AbstractHeaderFooterAdapter.OnItemClickListener<T> {
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.indexablerv.IndexableHeaderAdapter$OnItemHeaderLongClickListener */
    /* loaded from: classes11.dex */
    public interface OnItemHeaderLongClickListener<T> extends AbstractHeaderFooterAdapter.OnItemLongClickListener<T> {
    }

    @Override // com.slzhibo.library.p115ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    int getHeaderFooterType() {
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.p115ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addData(int i, Object obj) {
        super.addData(i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.p115ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addData(Object obj) {
        super.addData(obj);
    }

    @Override // com.slzhibo.library.p115ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addDatas(int i, List list) {
        super.addDatas(i, list);
    }

    @Override // com.slzhibo.library.p115ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addDatas(List list) {
        super.addDatas(list);
    }

    @Override // com.slzhibo.library.p115ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.p115ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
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
