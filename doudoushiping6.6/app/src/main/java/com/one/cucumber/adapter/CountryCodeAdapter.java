package com.one.cucumber.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.entity.CountryCodeBean;
import com.one.cucumber.p292ui.login.CountryCodeActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.utils.C10633an;
import com.success.wtsecret.base.C11999d;

/* loaded from: classes4.dex */
public class CountryCodeAdapter extends BaseRecyclerViewAdapter<CountryCodeBean> {

    /* renamed from: a */
    private Context f28127a;

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo35595b(int i) {
    }

    public CountryCodeAdapter(Context context, int i) {
        super(context, i);
        this.f28127a = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, CountryCodeBean countryCodeBean) {
        super.convert(baseViewHolder, countryCodeBean);
        TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_country_title);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(C8607R.C8610id.relayout_country_title);
        View view = baseViewHolder.getView(C8607R.C8610id.country_view_lin);
        ((TextView) baseViewHolder.getView(C8607R.C8610id.text_item_country_name)).setText(countryCodeBean.getCountryName());
        ((TextView) baseViewHolder.getView(C8607R.C8610id.text_item_country_code)).setText(countryCodeBean.getCountryCode());
        view.setVisibility(0);
        String nameFirstpinyin = countryCodeBean.getNameFirstpinyin();
        int layoutPosition = baseViewHolder.getLayoutPosition();
        if (C11999d.m31839a(nameFirstpinyin)) {
            relativeLayout.setVisibility(8);
        } else if (layoutPosition == m41891a(nameFirstpinyin)) {
            relativeLayout.setVisibility(0);
            textView.setText(countryCodeBean.getNameFirstpinyin().toUpperCase());
        } else {
            relativeLayout.setVisibility(8);
        }
        if (relativeLayout.getVisibility() == 0) {
            view.setVisibility(8);
        }
        if (layoutPosition == 0) {
            view.setVisibility(8);
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: a */
    public void mo36967a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.mo36967a(baseQuickAdapter, view, i);
        CountryCodeBean countryCodeBean = (CountryCodeBean) baseQuickAdapter.getItem(i);
        Intent intent = new Intent();
        intent.putExtra("numbercode", countryCodeBean.getCountryCode());
        intent.putExtra("countryname", countryCodeBean.getCountryName());
        ((CountryCodeActivity) this.f28127a).setResult(-1, intent);
        C10633an.m36595a().m36582a(C8911g.f29014X, countryCodeBean.getCountryCode());
        ((CountryCodeActivity) this.f28127a).finish();
    }

    /* renamed from: a */
    private int m41891a(String str) {
        for (int i = 0; i < getItemCount(); i++) {
            if (str.equalsIgnoreCase(getData().get(i).getNameFirstpinyin())) {
                return i;
            }
        }
        return -1;
    }
}
