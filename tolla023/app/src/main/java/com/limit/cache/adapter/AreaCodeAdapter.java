package com.limit.cache.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.AreaCode;
import com.p490wr.p491xf0493707.R;
import java.util.Map;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class AreaCodeAdapter extends BaseQuickAdapter<AreaCode.Area, BaseViewHolder> {

    /* renamed from: a */
    private Map<String, Integer> f22885a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AreaCode.Area area) {
        View view = baseViewHolder.getView(R.id.relayout_country_title);
        C1478j.m21679o(area.getTitle(), (TextView) baseViewHolder.getView(R.id.text_item_country_name));
        C1478j.m21679o("+" + area.getCode(), (TextView) baseViewHolder.getView(R.id.text_item_country_code));
        String index = area.getIndex();
        C1478j.m21679o(area.getIndex(), (TextView) baseViewHolder.getView(R.id.text_item_country_title));
        view.setVisibility((index.equals("0") || !this.f22885a.containsKey(index) || this.f22885a.get(index).intValue() != baseViewHolder.getAdapterPosition()) ? 8 : 0);
    }
}
