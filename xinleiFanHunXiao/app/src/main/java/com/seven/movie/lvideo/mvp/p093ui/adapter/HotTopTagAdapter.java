package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.os.Bundle;
import android.view.View;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.HotTopTagAdapter */
/* loaded from: classes14.dex */
public class HotTopTagAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    int[] imgRank = {C4721R.mipmap.iv_tag_top_1, C4721R.mipmap.iv_tag_top_2, C4721R.mipmap.iv_tag_top_3, C4721R.mipmap.iv_tag_top_4, C4721R.mipmap.iv_tag_top_10, C4721R.mipmap.iv_tag_top_100};
    SortRankRule rule;

    public HotTopTagAdapter(SortRankRule sortRankRule) {
        super(C4721R.C4728layout.hot_top_tag);
        this.rule = sortRankRule;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, LVideoPage lVideoPage) {
        final int layoutPosition = hLWBaseViewHolder.getLayoutPosition();
        if (layoutPosition < 3) {
            hLWBaseViewHolder.setImageResource(C4721R.C4726id.img_rank, this.imgRank[layoutPosition]);
        } else if (layoutPosition < 9) {
            hLWBaseViewHolder.setImageResource(C4721R.C4726id.img_rank, this.imgRank[3]);
        } else if (layoutPosition < 99) {
            hLWBaseViewHolder.setImageResource(C4721R.C4726id.img_rank, this.imgRank[4]);
        } else {
            hLWBaseViewHolder.setImageResource(C4721R.C4726id.img_rank, this.imgRank[5]);
        }
        hLWBaseViewHolder.setOnClickListener(C4721R.C4726id.layout_main, new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.adapter.-$$Lambda$HotTopTagAdapter$89H_pfC18-0GGFuIb6H16ZG5spk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HotTopTagAdapter.this.lambda$convert$0$HotTopTagAdapter(layoutPosition, view);
            }
        });
        int i = C4721R.C4726id.text_rank;
        hLWBaseViewHolder.setText(i, "No." + (layoutPosition + 1));
        if (lVideoPage.getShowState() == 0) {
            hLWBaseViewHolder.setText(C4721R.C4726id.text_title, "此视频已删除");
            hLWBaseViewHolder.setVisible(C4721R.C4726id.layout_del, true);
            hLWBaseViewHolder.setVisible(C4721R.C4726id.img_thumb, false);
            hLWBaseViewHolder.setVisible(C4721R.C4726id.text_author, false);
            hLWBaseViewHolder.setVisible(C4721R.C4726id.layout_count, false);
            return;
        }
        hLWBaseViewHolder.getView(C4721R.C4726id.layout_del).setVisibility(8);
        hLWBaseViewHolder.setVisible(C4721R.C4726id.img_thumb, true);
        hLWBaseViewHolder.setVisible(C4721R.C4726id.text_author, true);
        hLWBaseViewHolder.setVisible(C4721R.C4726id.layout_count, true);
        hLWBaseViewHolder.setImageUrl(C4721R.C4726id.img_thumb, lVideoPage.getCoverAddr());
        hLWBaseViewHolder.setText(C4721R.C4726id.text_title, lVideoPage.getTitle());
        String str = "";
        if (lVideoPage.getUpUser() != null) {
            hLWBaseViewHolder.setText(C4721R.C4726id.text_author, lVideoPage.getUpUser().getUpName());
            hLWBaseViewHolder.setGone(C4721R.C4726id.iv_sign, lVideoPage.getUpUser().isCreateFlag());
        } else {
            hLWBaseViewHolder.setText(C4721R.C4726id.text_author, str);
            hLWBaseViewHolder.setGone(C4721R.C4726id.iv_sign, false);
        }
        if (this.rule.getQueryType() == SortRankRule.TYPE_LIKE || this.rule.getQueryType() == SortRankRule.TYPE_PLAY || this.rule.getQueryType() == SortRankRule.TYPE_NEW) {
            hLWBaseViewHolder.getView(C4721R.C4726id.img_like).setVisibility(0);
            hLWBaseViewHolder.setText(C4721R.C4726id.text_count, NumberUtils.formatThreeNumStr(lVideoPage.getCount()));
            return;
        }
        hLWBaseViewHolder.getView(C4721R.C4726id.img_like).setVisibility(8);
        int i2 = C4721R.C4726id.text_count;
        StringBuilder sb = new StringBuilder();
        if (this.rule.getQueryType() == SortRankRule.TYPE_COMMENT) {
            str = "讨论数：";
        }
        sb.append(str);
        sb.append(NumberUtils.formatThreeNumStr(lVideoPage.getCount()));
        hLWBaseViewHolder.setText(i2, sb.toString());
    }

    public /* synthetic */ void lambda$convert$0$HotTopTagAdapter(int i, View view) {
        Bundle bundle = new Bundle();
        bundle.putInt(ApiConstant.VIDEO_ID, getData().get(i).getId());
        bundle.putString("type", "queryShortRank");
        bundle.putInt(ApiConstant.CODE_NUM, 10);
        bundle.putParcelable(ApiConstant.DATA_EX, this.rule);
        SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(getData()));
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, bundle);
    }
}
