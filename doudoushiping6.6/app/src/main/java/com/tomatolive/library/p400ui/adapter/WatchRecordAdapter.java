package com.tomatolive.library.p400ui.adapter;

import android.widget.ImageView;
import com.blankj.utilcode.util.C3652az;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.p399db.WatchRecordEntity;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.adapter.WatchRecordAdapter */
/* loaded from: classes5.dex */
public class WatchRecordAdapter extends BaseQuickAdapter<WatchRecordEntity, BaseViewHolder> {
    public WatchRecordAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, WatchRecordEntity watchRecordEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_live_title, StringUtils.formatStrLen(watchRecordEntity.title, 15)).setText(C14375R.C14378id.tv_anchor_nickname, watchRecordEntity.anchorNickname).setText(C14375R.C14378id.tv_live_label, watchRecordEntity.label).setText(C14375R.C14378id.tv_live_time, C3652az.m58925c(watchRecordEntity.liveTime)).setVisible(C14375R.C14378id.iv_living_label, false).addOnClickListener(C14375R.C14378id.rl_content).addOnClickListener(C14375R.C14378id.tv_delete);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_cover), watchRecordEntity.coverUrl, 6, C14375R.C14377drawable.fq_ic_placeholder_corners);
    }

    public void clearAll() {
        getData().clear();
        notifyDataSetChanged();
    }
}
