package com.one.cucumber.recyclerview.list.adapter;

import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0209ag;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.util.List;

/* loaded from: classes4.dex */
public class MultiListAdapter<T extends MultiItemEntity, K extends BaseViewHolder> extends BaseUpMultiItemQuickAdapter<T, K> {

    /* renamed from: a */
    private AbstractC9296a<T, K> f30907a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected /* synthetic */ void convert(BaseViewHolder baseViewHolder, Object obj) {
        m40522a((MultiListAdapter<T, K>) baseViewHolder, (BaseViewHolder) ((MultiItemEntity) obj));
    }

    public MultiListAdapter(@AbstractC0209ag List<T> list, AbstractC9296a<T, K> aVar) {
        super(list);
        this.f30907a = aVar;
    }

    /* renamed from: a */
    protected void m40522a(K k, T t) {
        AbstractC9296a<T, K> aVar = this.f30907a;
        if (aVar != null) {
            aVar.mo40521a(k, t);
        }
    }

    /* renamed from: a */
    public void m40523a(int i, @AbstractC0203aa int i2) {
        addItemType(i, i2);
    }
}
