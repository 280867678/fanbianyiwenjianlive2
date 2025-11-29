package com.one.cucumber.widget.adapter;

import android.support.annotation.AbstractC0209ag;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.ChannelBean;
import com.one.cucumber.p280d.C8930b;
import com.zhihu.matisse.internal.p455a.C17393g;
import java.util.List;

/* loaded from: classes4.dex */
public class GoodColumnAdapter extends BaseQuickAdapter<ChannelBean, BaseViewHolder> {
    public GoodColumnAdapter(@AbstractC0209ag List<ChannelBean> list) {
        super(list);
        setMultiTypeDelegate(new MultiTypeDelegate<ChannelBean>() { // from class: com.one.cucumber.widget.adapter.GoodColumnAdapter.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public int getItemType(ChannelBean channelBean) {
                return channelBean.getItemType();
            }
        });
        getMultiTypeDelegate().registerItemType(110, C8607R.C8611layout.layout_good_column_item).registerItemType(111, C8607R.C8611layout.layout_mov_more_item);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ChannelBean channelBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType == 110) {
            imageView.getLayoutParams().width = (int) C17393g.m18468a(this.mContext, 210.0f);
            imageView.getLayoutParams().height = (int) C17393g.m18468a(this.mContext, 140.0f);
            boolean z = true;
            if (channelBean.getType() == 1) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            baseViewHolder.itemView.getLayoutParams().width = (int) C17393g.m18468a(this.mContext, 210.0f);
            C8930b.m41335b(imageView, channelBean.getCover(), C8930b.m41352a(10));
            baseViewHolder.setText(C8607R.C8610id.tv_length, this.mContext.getString(C8607R.string.play_times, channelBean.getBrowCntStr()));
            baseViewHolder.setVisible(C8607R.C8610id.tv_length, true);
            baseViewHolder.setText(C8607R.C8610id.tv_name, channelBean.getName());
            baseViewHolder.setGone(C8607R.C8610id.iv_vip, channelBean.getVipFlag() == 1);
            int i = C8607R.C8610id.tv_gif;
            if (channelBean.getType() != 2) {
                z = false;
            }
            baseViewHolder.setGone(i, z);
        } else if (itemViewType == 111) {
            baseViewHolder.itemView.getLayoutParams().width = (int) C17393g.m18468a(this.mContext, 100.0f);
            baseViewHolder.itemView.getLayoutParams().height = (int) C17393g.m18468a(this.mContext, 140.0f);
        }
    }
}
