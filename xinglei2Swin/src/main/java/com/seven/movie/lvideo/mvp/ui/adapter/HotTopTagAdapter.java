package com.seven.movie.lvideo.mvp.ui.adapter;

import android.os.Bundle;
import android.view.View;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;

public class HotTopTagAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    int[] imgRank = new int[]{R.mipmap.iv_tag_top_1, R.mipmap.iv_tag_top_2, R.mipmap.iv_tag_top_3, R.mipmap.iv_tag_top_4, R.mipmap.iv_tag_top_10, R.mipmap.iv_tag_top_100};
    SortRankRule rule;

    public HotTopTagAdapter(SortRankRule sortRankRule) {
        super(R.layout.hot_top_tag);
        this.rule = sortRankRule;
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, LVideoPage lVideoPage) {
        int layoutPosition = hLWBaseViewHolder.getLayoutPosition();
        if (layoutPosition < 3) {
            hLWBaseViewHolder.setImageResource(R.id.img_rank, this.imgRank[layoutPosition]);
        } else if (layoutPosition < 9) {
            hLWBaseViewHolder.setImageResource(R.id.img_rank, this.imgRank[3]);
        } else if (layoutPosition < 99) {
            hLWBaseViewHolder.setImageResource(R.id.img_rank, this.imgRank[4]);
        } else {
            hLWBaseViewHolder.setImageResource(R.id.img_rank, this.imgRank[5]);
        }
        hLWBaseViewHolder.setOnClickListener(R.id.layout_main, new -$$Lambda$HotTopTagAdapter$89H_pfC18-0GGFuIb6H16ZG5spk(this, layoutPosition));
        int i = R.id.text_rank;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No.");
        stringBuilder.append(layoutPosition + 1);
        hLWBaseViewHolder.setText(i, stringBuilder.toString());
        if (lVideoPage.getShowState() == 0) {
            hLWBaseViewHolder.setText(R.id.text_title, "此视频已删除");
            hLWBaseViewHolder.setVisible(R.id.layout_del, true);
            hLWBaseViewHolder.setVisible(R.id.img_thumb, false);
            hLWBaseViewHolder.setVisible(R.id.text_author, false);
            hLWBaseViewHolder.setVisible(R.id.layout_count, false);
            return;
        }
        hLWBaseViewHolder.getView(R.id.layout_del).setVisibility(8);
        hLWBaseViewHolder.setVisible(R.id.img_thumb, true);
        hLWBaseViewHolder.setVisible(R.id.text_author, true);
        hLWBaseViewHolder.setVisible(R.id.layout_count, true);
        hLWBaseViewHolder.setImageUrl(R.id.img_thumb, lVideoPage.getCoverAddr());
        hLWBaseViewHolder.setText(R.id.text_title, lVideoPage.getTitle());
        String str = "";
        if (lVideoPage.getUpUser() != null) {
            hLWBaseViewHolder.setText(R.id.text_author, lVideoPage.getUpUser().getUpName());
            hLWBaseViewHolder.setGone(R.id.iv_sign, lVideoPage.getUpUser().isCreateFlag());
        } else {
            hLWBaseViewHolder.setText(R.id.text_author, str);
            hLWBaseViewHolder.setGone(R.id.iv_sign, false);
        }
        if (!(this.rule.getQueryType() == SortRankRule.TYPE_LIKE || this.rule.getQueryType() == SortRankRule.TYPE_PLAY)) {
            if (this.rule.getQueryType() != SortRankRule.TYPE_NEW) {
                hLWBaseViewHolder.getView(R.id.img_like).setVisibility(8);
                layoutPosition = R.id.text_count;
                StringBuilder stringBuilder2 = new StringBuilder();
                if (this.rule.getQueryType() == SortRankRule.TYPE_COMMENT) {
                    str = "讨论数：";
                }
                stringBuilder2.append(str);
                stringBuilder2.append(NumberUtils.formatThreeNumStr((long) lVideoPage.getCount()));
                hLWBaseViewHolder.setText(layoutPosition, stringBuilder2.toString());
            }
        }
        hLWBaseViewHolder.getView(R.id.img_like).setVisibility(0);
        hLWBaseViewHolder.setText(R.id.text_count, NumberUtils.formatThreeNumStr((long) lVideoPage.getCount()));
    }

    public /* synthetic */ void lambda$convert$0$HotTopTagAdapter(int i, View view) {
        view = new Bundle();
        view.putInt(ApiConstant.VIDEO_ID, ((LVideoPage) getData().get(i)).getId());
        view.putString("type", "queryShortRank");
        view.putInt(ApiConstant.CODE_NUM, 10);
        view.putParcelable(ApiConstant.DATA_EX, this.rule);
        SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(getData()));
        Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_INFO_ACTIVITY, view);
    }
}
