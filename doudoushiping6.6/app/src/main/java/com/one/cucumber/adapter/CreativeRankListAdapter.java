package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.CreativeCenterRankItemBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.C10724x;
import com.success.wtsecret.base.C11999d;

/* loaded from: classes4.dex */
public class CreativeRankListAdapter extends QuickListRecyclerAdapter<CreativeCenterRankItemBean> {

    /* renamed from: a */
    private int f28137a = 0;

    public CreativeRankListAdapter() {
        super(C8607R.C8611layout.item_creative_center_rank_user);
        setOnItemClickListener(new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.adapter.CreativeRankListAdapter.1
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                UserSpaceActivity.m38659b(view.getContext(), CreativeRankListAdapter.this.mo40616b(i).getUserId());
            }
        });
    }

    /* renamed from: c */
    public void m41885c(int i) {
        this.f28137a = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, CreativeCenterRankItemBean creativeCenterRankItemBean) {
        ImageView imageView = (ImageView) recyclerViewHolder.m40604d(C8607R.C8610id.iv_rank);
        TextView textView = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_rank);
        ImageView imageView2 = (ImageView) recyclerViewHolder.m40604d(C8607R.C8610id.iv_avatar);
        TextView textView2 = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_nickname);
        TextView textView3 = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_info);
        if (C11999d.m31839a(creativeCenterRankItemBean.getUserId())) {
            C8930b.m41348a(imageView2);
            imageView.setImageBitmap(null);
            textView3.setText("");
            textView2.setText("");
            imageView2.setOnClickListener(null);
            return;
        }
        if (i < 3) {
            textView.setVisibility(8);
            imageView.setVisibility(0);
            if (i == 0) {
                imageView.setImageResource(C8607R.C8609drawable.img_creative_center_rank1);
            } else if (i == 1) {
                imageView.setImageResource(C8607R.C8609drawable.img_creative_center_rank2);
            } else {
                imageView.setImageResource(C8607R.C8609drawable.img_creative_center_rank3);
            }
        } else {
            textView.setVisibility(0);
            imageView.setVisibility(8);
            textView.setText(String.valueOf(i + 1));
        }
        C8930b.m41342a(imageView2, creativeCenterRankItemBean.getIcon());
        textView2.setText(creativeCenterRankItemBean.getAliasName());
        int i2 = this.f28137a;
        if (i2 == 1) {
            textView3.setText(recyclerViewHolder.m40606a(C8607R.string.f_fans, C10724x.m36001a(creativeCenterRankItemBean.getCount())));
        } else if (i2 == 2) {
            textView3.setText(recyclerViewHolder.m40606a(C8607R.string.text_mov_num, Integer.valueOf(creativeCenterRankItemBean.getCount())));
        } else if (i2 != 3) {
            textView3.setText(recyclerViewHolder.m40606a(C8607R.string.f_yuan, C10724x.m35990c(creativeCenterRankItemBean.getCount())));
        } else {
            textView3.setText(recyclerViewHolder.m40606a(C8607R.string.f_like, C10724x.m36001a(creativeCenterRankItemBean.getCount())));
        }
    }
}
