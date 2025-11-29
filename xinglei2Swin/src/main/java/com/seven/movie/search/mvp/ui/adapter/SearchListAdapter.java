package com.seven.movie.search.mvp.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.search.R;

public class SearchListAdapter extends BaseQuickAdapter<RankInfo, BaseViewHolder> {
    public SearchListAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, RankInfo rankInfo) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        baseViewHolder.setText(R.id.tv_search_item, StringUtils.emptyString(rankInfo.getName()));
        if (adapterPosition == 0) {
            baseViewHolder.setImageResource(R.id.iv_search_item, R.mipmap.search_ranked_ic_1);
            baseViewHolder.setGone(R.id.iv_search_item, true);
            baseViewHolder.setGone(R.id.tv_num, false);
        } else if (adapterPosition == 1) {
            baseViewHolder.setImageResource(R.id.iv_search_item, R.mipmap.search_ranked_ic_2);
            baseViewHolder.setGone(R.id.iv_search_item, true);
            baseViewHolder.setGone(R.id.tv_num, false);
        } else if (adapterPosition != 2) {
            baseViewHolder.setGone(R.id.iv_search_item, false);
            baseViewHolder.setGone(R.id.tv_num, true);
            rankInfo = R.id.tv_num;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(adapterPosition + 1);
            stringBuilder.append("");
            baseViewHolder.setText(rankInfo, stringBuilder.toString());
        } else {
            baseViewHolder.setImageResource(R.id.iv_search_item, R.mipmap.search_ranked_ic_3);
            baseViewHolder.setGone(R.id.iv_search_item, true);
            baseViewHolder.setGone(R.id.tv_num, false);
        }
    }
}
