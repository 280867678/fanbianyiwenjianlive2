package com.one.cucumber.adapter.square.holder;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.RequestOptions;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.SquareAdapter;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.function.DownloadImageActivity;
import com.one.cucumber.p292ui.square.detail.SquareDetailActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.utils.C10708m;
import java.util.List;

/* loaded from: classes4.dex */
public class GifViewHolder extends AbstractSquareViewHolder {

    /* renamed from: a */
    private TextView f28654a = (TextView) m40604d(C8607R.C8610id.tv_content);

    /* renamed from: b */
    private ImageView f28655b = (ImageView) m40604d(C8607R.C8610id.iv_image);

    public GifViewHolder(RecyclerView.Adapter<?> adapter, @AbstractC0208af ViewGroup viewGroup, boolean z) {
        super(adapter, viewGroup, C8607R.C8611layout.item_square_gif);
        m41600c(0);
        float f = m40607a().getDisplayMetrics().widthPixels;
        this.f28655b.setMaxHeight((int) (0.65f * f));
        this.f28655b.setMinimumHeight((int) (f * 0.55f));
        if (z) {
            m41607a(0);
        }
    }

    @Override // com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder, com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public void mo41580a(SquareBean squareBean, int i) {
        super.mo41580a(squareBean, i);
        this.f28654a.setText(C10708m.m36146b(squareBean.getTitle()));
        List<String> cover = squareBean.getCover();
        if (cover == null || cover.isEmpty()) {
            C8930b.m41347a(this.f28655b, C8607R.C8609drawable.img_placeholder);
        } else {
            C8930b.m41335b(this.f28655b, cover.get(0), (RequestOptions) null);
        }
        if (squareBean.getOriginalMovid() > 0) {
            m41601b(C8607R.string.txt_watch_ori);
        } else {
            m41601b(C8607R.string.txt_provide_num2);
        }
    }

    @Override // com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder
    /* renamed from: c */
    protected void mo41577c(SquareBean squareBean, int i) {
        squareBean.setDownCnt(squareBean.getDownCnt() + 1);
        m41598a(i, SquareAdapter.C8783a.f28570c);
        DownloadImageActivity.m39892a(m40605b(), squareBean.getId());
    }

    @Override // com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder
    /* renamed from: b */
    protected void mo41578b(SquareBean squareBean, int i) {
        if (squareBean.getOriginalMovid() > 0) {
            VideoPlayActivity.m37182a(m40605b(), squareBean.getOriginalMovid());
        } else {
            SquareDetailActivity.m38009a(m40605b(), squareBean);
        }
    }
}
