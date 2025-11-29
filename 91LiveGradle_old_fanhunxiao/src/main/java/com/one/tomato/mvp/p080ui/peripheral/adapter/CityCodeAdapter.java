package com.one.tomato.mvp.p080ui.peripheral.adapter;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.CityBean;
import com.one.tomato.mvp.p080ui.peripheral.view.CityChooseActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;
import kotlin.TypeCastException;

/* renamed from: com.one.tomato.mvp.ui.peripheral.adapter.CityCodeAdapter */
/* compiled from: CityCodeAdapter.kt */
public final class CityCodeAdapter extends BaseRecyclerViewAdapter<CityBean> {
    private final Context context;

    public CityCodeAdapter(Context context2, RecyclerView recyclerView) {
        super(context2, R.layout.item_country, recyclerView);
        this.context = context2;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, CityBean cityBean) {
        super.convert(baseViewHolder, (Object) cityBean);
        String str = null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.textView) : null;
        if (textView != null) {
            if (cityBean != null) {
                str = cityBean.getCityName();
            }
            textView.setText(str);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        Context context2 = this.context;
        if (context2 != null) {
            ((CityChooseActivity) context2).onItemClick(i);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.mvp.ui.peripheral.view.CityChooseActivity");
    }
}
