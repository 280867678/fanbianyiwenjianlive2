package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.util.Pair;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes4.dex */
public class VipRightsAdapter extends QuickListRecyclerAdapter<Pair<Integer, Integer>> {
    public VipRightsAdapter() {
        super(C8607R.C8611layout.item_vip_rights);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(Integer.valueOf(C8607R.string.vip1_max_view), Integer.valueOf(C8607R.C8609drawable.vip_view)));
        arrayList.add(new Pair(Integer.valueOf(C8607R.string.vip2_max_download), Integer.valueOf(C8607R.C8609drawable.vip_download)));
        arrayList.add(new Pair(Integer.valueOf(C8607R.string.vip3_max_comment), Integer.valueOf(C8607R.C8609drawable.vip_comment)));
        arrayList.add(new Pair(Integer.valueOf(C8607R.string.vip4_no_ad), Integer.valueOf(C8607R.C8609drawable.vip_ad)));
        arrayList.add(new Pair(Integer.valueOf(C8607R.string.vip6_skip_head), Integer.valueOf(C8607R.C8609drawable.vip_skip)));
        arrayList.add(new Pair(Integer.valueOf(C8607R.string.vip7_honourable), Integer.valueOf(C8607R.C8609drawable.vip_crown1)));
        arrayList.add(new Pair(Integer.valueOf(C8607R.string.vip8_lou_feng), Integer.valueOf(C8607R.C8609drawable.ic_vip_rights_lou_feng)));
        arrayList.add(new Pair(Integer.valueOf(C8607R.string.vip9_airborne), Integer.valueOf(C8607R.C8609drawable.ic_vip_rights_airborne)));
        mo40618a((Collection) arrayList);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, Pair<Integer, Integer> pair) {
        ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_name)).setText(((Integer) pair.first).intValue());
        ((ImageView) recyclerViewHolder.m40604d(C8607R.C8610id.iv_icon)).setImageResource(((Integer) pair.second).intValue());
    }
}
