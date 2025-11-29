package com.slzhibo.library.p115ui.adapter;

import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.MyClanEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MyClanAdapter */
/* loaded from: classes6.dex */
public class MyClanAdapter extends BaseQuickAdapter<MyClanEntity, BaseViewHolder> {
    private int liveStatus;

    public MyClanAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MyClanEntity myClanEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_anchor_name, myClanEntity.anchorName).setText(C6134R.C6139id.tv_time, this.mContext.getString(C6134R.string.fq_last_start_time, myClanEntity.formatLiveTime(), myClanEntity.getMaxPopularity())).setText(C6134R.C6139id.tv_status, getLiveStatusStr(myClanEntity)).setTextColor(C6134R.C6139id.tv_status, ContextCompat.getColor(this.mContext, myClanEntity.liveStatus == 1 ? C6134R.C6137color.fq_colorRed : C6134R.C6137color.fq_text_gray));
    }

    private String getLiveStatusStr(MyClanEntity myClanEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(C6134R.array.fq_live_status_menu);
        int i = myClanEntity.liveStatus;
        if (i != 0) {
            return i != 1 ? "" : stringArray[1];
        }
        return stringArray[2];
    }

    public int getLiveStatus() {
        return this.liveStatus;
    }

    public void setLiveStatus(int i) {
        this.liveStatus = i;
    }
}
