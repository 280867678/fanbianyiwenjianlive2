package com.one.cucumber.recyclerview.list.adapter;

import android.support.annotation.AbstractC0209ag;
import com.chad.library.adapter.base.BaseViewHolder;
import java.util.List;

/* loaded from: classes4.dex */
public class ListAdapter<T, K extends BaseViewHolder> extends BaseUpQuickAdapter<T, K> {

    /* renamed from: a */
    private AbstractC9296a<T, K> f30906a;

    public ListAdapter(int i, @AbstractC0209ag List<T> list, AbstractC9296a<T, K> aVar) {
        super(i, list);
        this.f30906a = aVar;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void convert(K k, T t) {
        AbstractC9296a<T, K> aVar = this.f30906a;
        if (aVar != null) {
            aVar.mo40521a(k, t);
        }
    }
}
