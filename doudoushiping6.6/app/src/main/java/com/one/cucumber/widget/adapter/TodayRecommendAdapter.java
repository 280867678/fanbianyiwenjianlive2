package com.one.cucumber.widget.adapter;

import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.DayRecommendBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import com.tomatolive.library.utils.ConstantUtils;
import com.zhihu.matisse.internal.p455a.C17393g;
import java.util.List;

/* loaded from: classes4.dex */
public class TodayRecommendAdapter extends BaseQuickAdapter<DayRecommendBean, BaseViewHolder> {
    public TodayRecommendAdapter(@AbstractC0209ag List<DayRecommendBean> list) {
        super(list);
        setMultiTypeDelegate(new MultiTypeDelegate<DayRecommendBean>() { // from class: com.one.cucumber.widget.adapter.TodayRecommendAdapter.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public int getItemType(DayRecommendBean dayRecommendBean) {
                return dayRecommendBean.getItemType();
            }
        });
        getMultiTypeDelegate().registerItemType(110, C8607R.C8611layout.item_today_recommend_hor).registerItemType(111, C8607R.C8611layout.layout_mov_more_item);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, final DayRecommendBean dayRecommendBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType == 110) {
            imageView.getLayoutParams().height = (int) C17393g.m18468a(this.mContext, 180.0f);
            baseViewHolder.setGone(C8607R.C8610id.iv_vip, dayRecommendBean.getVipFlag() == 1);
            baseViewHolder.setText(C8607R.C8610id.tv_title, dayRecommendBean.getRecommendDesc());
            int i = C8607R.C8610id.tv_num;
            baseViewHolder.setText(i, "NO." + (baseViewHolder.getLayoutPosition() + 1));
            baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_num, m35056a(baseViewHolder.getLayoutPosition()));
            List<DayRecommendBean.RelTagNameBean> relTagName = dayRecommendBean.getRelTagName();
            if (relTagName != null && relTagName.size() > 0) {
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < relTagName.size(); i2++) {
                    sb.append(ConstantUtils.PLACEHOLDER_STR_ONE + relTagName.get(i2).getName() + ConstantUtils.PLACEHOLDER_STR_ONE);
                }
            }
            if (dayRecommendBean.getAllCovers() != null) {
                C8930b.m41335b(imageView, dayRecommendBean.getAllCovers().getHorizontal_large(), C8930b.m41352a(10));
            }
            baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.adapter.-$$Lambda$TodayRecommendAdapter$IQ09XLbDPEvVRdTEyepmy5CrC8c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TodayRecommendAdapter.this.m35054a(dayRecommendBean, view);
                }
            });
            baseViewHolder.setRating(C8607R.C8610id.rating_bar_movie, dayRecommendBean.getStoryNum() / 2.0f);
            baseViewHolder.setRating(C8607R.C8610id.rating_bar_face, dayRecommendBean.getFaceNum() / 2.0f);
            VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
            if (videoTagView != null) {
                videoTagView.m34966a(dayRecommendBean);
            }
        } else if (itemViewType == 111) {
            baseViewHolder.itemView.getLayoutParams().width = (int) C17393g.m18468a(this.mContext, 100.0f);
            baseViewHolder.itemView.getLayoutParams().height = (int) C17393g.m18468a(this.mContext, 180.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m35054a(DayRecommendBean dayRecommendBean, View view) {
        C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9064d.f29912a, dayRecommendBean.getId() + C10724x.m35987d(dayRecommendBean.getMovName()));
        VideoPlayActivity.m37181a(this.mContext, dayRecommendBean.getMovId(), dayRecommendBean.getMovName(), dayRecommendBean.getAddress());
    }

    /* renamed from: a */
    public static int m35056a(int i) {
        if (i == 0) {
            return C8607R.C8609drawable.ranked_no1_label;
        }
        if (i == 1) {
            return C8607R.C8609drawable.ranked_no2_label;
        }
        if (i == 2) {
            return C8607R.C8609drawable.ranked_no3_label;
        }
        return C8607R.C8609drawable.ranked_default_label;
    }
}
