package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.HotChannel;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class SpecialPageAdapter extends BaseQuickAdapter<HotChannel, BaseViewHolder> {
    public SpecialPageAdapter(int i, List<HotChannel> list) {
        super(i, list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, HotChannel hotChannel) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_type_one);
        C1478j.m21679o(hotChannel.getTitle(), (TextView) baseViewHolder.getView(R.id.tx_type_one));
        if (TextUtils.isEmpty(hotChannel.getIcon())) {
            imageView.setImageResource(R.drawable.bg_defaults);
        } else {
            ComponentCallbacks2C3509c.m15083u(ApplicationC5437b.f23061h).mo8357x(hotChannel.getIcon()).mo8408c0(R.drawable.bg_defaults).mo8397h().m14929B0(imageView);
        }
    }
}
