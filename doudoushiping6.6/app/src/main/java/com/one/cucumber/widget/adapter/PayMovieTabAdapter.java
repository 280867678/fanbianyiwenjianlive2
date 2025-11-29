package com.one.cucumber.widget.adapter;

import android.support.annotation.AbstractC0209ag;
import android.widget.ImageView;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import com.zhihu.matisse.internal.p455a.C17393g;
import java.util.List;

/* loaded from: classes4.dex */
public class PayMovieTabAdapter extends BaseQuickAdapter<MovBean, BaseViewHolder> {
    public PayMovieTabAdapter(@AbstractC0209ag List<MovBean> list) {
        super(list);
        setMultiTypeDelegate(new MultiTypeDelegate<MovBean>() { // from class: com.one.cucumber.widget.adapter.PayMovieTabAdapter.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public int getItemType(MovBean movBean) {
                return movBean.getItemType();
            }
        });
        getMultiTypeDelegate().registerItemType(110, C8607R.C8611layout.layout_pay_movie_item).registerItemType(111, C8607R.C8611layout.layout_mov_more_item);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MovBean movBean) {
        baseViewHolder.setVisible(C8607R.C8610id.ll_score, true);
        baseViewHolder.setText(C8607R.C8610id.tv_length, C10724x.m35985e(movBean.getMins()));
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType == 110) {
            C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), movBean.getCover(), (RequestOptions) null);
            VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
            if (videoTagView != null) {
                videoTagView.m34956a(movBean);
            }
        } else if (itemViewType == 111) {
            baseViewHolder.itemView.getLayoutParams().width = (int) C17393g.m18468a(this.mContext, 100.0f);
            baseViewHolder.itemView.getLayoutParams().height = (int) C17393g.m18468a(this.mContext, 200.0f);
        }
    }
}
