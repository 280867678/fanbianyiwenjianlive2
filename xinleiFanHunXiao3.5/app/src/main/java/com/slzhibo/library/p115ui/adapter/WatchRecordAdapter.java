package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.blankj.utilcode.util.TimeUtils;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.p114db.WatchRecordEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.WatchRecordAdapter */
/* loaded from: classes6.dex */
public class WatchRecordAdapter extends BaseQuickAdapter<WatchRecordEntity, BaseViewHolder> {
    public WatchRecordAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, WatchRecordEntity watchRecordEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_live_title, StringUtils.formatStrLen(watchRecordEntity.title, 15)).setText(C6134R.C6139id.tv_anchor_nickname, watchRecordEntity.anchorNickname).setText(C6134R.C6139id.tv_live_label, watchRecordEntity.label).setText(C6134R.C6139id.tv_live_time, TimeUtils.getFriendlyTimeSpanByNow(watchRecordEntity.liveTime)).setVisible(C6134R.C6139id.iv_living_label, false).addOnClickListener(C6134R.C6139id.rl_content).addOnClickListener(C6134R.C6139id.tv_delete);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_cover), watchRecordEntity.coverUrl, 6, C6134R.C6138drawable.fq_ic_placeholder_corners);
    }

    public void clearAll() {
        getData().clear();
        notifyDataSetChanged();
    }
}
