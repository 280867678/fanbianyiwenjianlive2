package com.seven.movie.search.mvp.p101ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.search.C5437R;

/* renamed from: com.seven.movie.search.mvp.ui.adapter.SearchListAdapter */
/* loaded from: classes3.dex */
public class SearchListAdapter extends BaseQuickAdapter<RankInfo, BaseViewHolder> {
    public SearchListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, RankInfo rankInfo) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        baseViewHolder.setText(C5437R.C5442id.tv_search_item, StringUtils.emptyString(rankInfo.getName()));
        if (adapterPosition == 0) {
            baseViewHolder.setImageResource(C5437R.C5442id.iv_search_item, C5437R.mipmap.search_ranked_ic_1);
            baseViewHolder.setGone(C5437R.C5442id.iv_search_item, true);
            baseViewHolder.setGone(C5437R.C5442id.tv_num, false);
        } else if (adapterPosition == 1) {
            baseViewHolder.setImageResource(C5437R.C5442id.iv_search_item, C5437R.mipmap.search_ranked_ic_2);
            baseViewHolder.setGone(C5437R.C5442id.iv_search_item, true);
            baseViewHolder.setGone(C5437R.C5442id.tv_num, false);
        } else if (adapterPosition != 2) {
            baseViewHolder.setGone(C5437R.C5442id.iv_search_item, false);
            baseViewHolder.setGone(C5437R.C5442id.tv_num, true);
            int i = C5437R.C5442id.tv_num;
            baseViewHolder.setText(i, (adapterPosition + 1) + "");
        } else {
            baseViewHolder.setImageResource(C5437R.C5442id.iv_search_item, C5437R.mipmap.search_ranked_ic_3);
            baseViewHolder.setGone(C5437R.C5442id.iv_search_item, true);
            baseViewHolder.setGone(C5437R.C5442id.tv_num, false);
        }
    }
}
