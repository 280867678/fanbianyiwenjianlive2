package com.one.cucumber.widget.adapter;

import android.support.annotation.AbstractC0209ag;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.ChannelAvStarNewBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.widget.component.VideoTagView;
import java.util.List;

/* loaded from: classes4.dex */
public class AvStarAdapter extends BaseQuickAdapter<ChannelAvStarNewBean.ActorsBean, BaseViewHolder> {
    public AvStarAdapter(@AbstractC0209ag List<ChannelAvStarNewBean.ActorsBean> list) {
        super(C8607R.C8611layout.item_av_star, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, final ChannelAvStarNewBean.ActorsBean actorsBean) {
        if (actorsBean != null) {
            baseViewHolder.setText(C8607R.C8610id.tv_name, actorsBean.getNameCn());
            baseViewHolder.setText(C8607R.C8610id.tv_num, this.mContext.getString(C8607R.string.av_num, actorsBean.getVideosCount()));
            baseViewHolder.setText(C8607R.C8610id.tv_des, Html.fromHtml(this.mContext.getString(C8607R.string.av_des, Integer.valueOf(actorsBean.getHeight()), Integer.valueOf(actorsBean.getBust()), Integer.valueOf(actorsBean.getWaist()), Integer.valueOf(actorsBean.getHips()), actorsBean.getCup())));
            VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
            if (videoTagView != null) {
                videoTagView.m34968a(actorsBean);
            }
            C8930b.m41340a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), actorsBean.getCover(), C8930b.m41352a((int) C10714r.m36114a(4.0f)));
            C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), actorsBean.getThumbnail(), C8930b.m41352a((int) C10714r.m36114a(4.0f)));
            baseViewHolder.itemView.findViewById(C8607R.C8610id.iv_img).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.adapter.-$$Lambda$AvStarAdapter$ytJrLu0EHSFNC0bV5GhZvkrhWi8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AvStarAdapter.this.m35087b(actorsBean, view);
                }
            });
            baseViewHolder.itemView.findViewById(C8607R.C8610id.iv_play).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.adapter.-$$Lambda$AvStarAdapter$OgFZy-uPVkv9nlDGOZZaHECR-jY
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AvStarAdapter.this.m35088a(actorsBean, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m35087b(ChannelAvStarNewBean.ActorsBean actorsBean, View view) {
        VideoPlayActivity.m37181a(this.mContext, actorsBean.getMovId(), "", actorsBean.getAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m35088a(ChannelAvStarNewBean.ActorsBean actorsBean, View view) {
        VideoPlayActivity.m37181a(this.mContext, actorsBean.getMovId(), "", actorsBean.getAddress());
    }
}
