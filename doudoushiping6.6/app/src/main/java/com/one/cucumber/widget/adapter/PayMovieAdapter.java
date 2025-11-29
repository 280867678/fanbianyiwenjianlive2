package com.one.cucumber.widget.adapter;

import android.support.annotation.AbstractC0209ag;
import android.widget.ImageView;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.PayMovieListBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import com.zhihu.matisse.internal.p455a.C17393g;
import java.util.List;

/* loaded from: classes4.dex */
public class PayMovieAdapter extends BaseQuickAdapter<PayMovieListBean, BaseViewHolder> {
    public PayMovieAdapter(@AbstractC0209ag List<PayMovieListBean> list) {
        super(list);
        setMultiTypeDelegate(new MultiTypeDelegate<PayMovieListBean>() { // from class: com.one.cucumber.widget.adapter.PayMovieAdapter.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public int getItemType(PayMovieListBean payMovieListBean) {
                return payMovieListBean.getItemType();
            }
        });
        getMultiTypeDelegate().registerItemType(110, C8607R.C8611layout.layout_pay_movie_item).registerItemType(111, C8607R.C8611layout.layout_mov_more_item);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, PayMovieListBean payMovieListBean) {
        baseViewHolder.setVisible(C8607R.C8610id.ll_score, true);
        baseViewHolder.setText(C8607R.C8610id.tv_length, C10724x.m35985e(payMovieListBean.getMins()));
        VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
        if (videoTagView != null) {
            videoTagView.m34960a(payMovieListBean, true);
        }
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType == 110) {
            C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), payMovieListBean.getCover(), (RequestOptions) null);
        } else if (itemViewType == 111) {
            baseViewHolder.itemView.getLayoutParams().width = (int) C17393g.m18468a(this.mContext, 100.0f);
            baseViewHolder.itemView.getLayoutParams().height = (int) C17393g.m18468a(this.mContext, 200.0f);
        }
    }
}
