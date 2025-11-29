package com.one.tomato.mvp.p080ui.peripheral.adapter;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.PeripheralBean;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.peripheral.adapter.PeripheralHomeAdapter */
/* compiled from: PeripheralHomeAdapter.kt */
public final class PeripheralHomeAdapter extends BaseRecyclerViewAdapter<PeripheralBean> {
    public PeripheralHomeAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.peri_home_item, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, PeripheralBean peripheralBean) {
        String str;
        String str2;
        String str3;
        super.convert(baseViewHolder, (Object) peripheralBean);
        String str4 = null;
        RoundedImageView roundedImageView = baseViewHolder != null ? (RoundedImageView) baseViewHolder.getView(R.id.round_view) : null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_title) : null;
        TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_des) : null;
        TextView textView3 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_des1) : null;
        if (roundedImageView != null) {
            roundedImageView.setImageBitmap(null);
        }
        Context context = this.mContext;
        if (peripheralBean != null) {
            str4 = peripheralBean.getImgUrl();
        }
        ImageLoaderUtil.loadRecyclerThumbImage(context, roundedImageView, new ImageBean(str4));
        if (textView != null) {
            if (peripheralBean == null || (str3 = peripheralBean.getTitle()) == null) {
                str3 = "";
            }
            textView.setText(str3);
        }
        if (textView2 != null) {
            if (peripheralBean == null || (str2 = peripheralBean.getService()) == null) {
                str2 = "";
            }
            textView2.setText(str2);
        }
        if (textView3 != null) {
            if (peripheralBean == null || (str = peripheralBean.getPrice()) == null) {
                str = "";
            }
            textView3.setText(str);
        }
    }
}
