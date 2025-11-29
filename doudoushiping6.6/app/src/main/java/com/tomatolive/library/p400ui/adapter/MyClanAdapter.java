package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.MyClanEntity;

/* renamed from: com.tomatolive.library.ui.adapter.MyClanAdapter */
/* loaded from: classes5.dex */
public class MyClanAdapter extends BaseQuickAdapter<MyClanEntity, BaseViewHolder> {
    private int liveStatus;

    public MyClanAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MyClanEntity myClanEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_anchor_name, myClanEntity.anchorName).setText(C14375R.C14378id.tv_time, this.mContext.getString(C14375R.string.fq_last_start_time, myClanEntity.formatLiveTime(), myClanEntity.getMaxPopularity())).setText(C14375R.C14378id.tv_status, getLiveStatusStr(myClanEntity)).setTextColor(C14375R.C14378id.tv_status, ContextCompat.getColor(this.mContext, myClanEntity.liveStatus == 1 ? C14375R.color.fq_colorRed : C14375R.color.fq_text_gray));
    }

    private String getLiveStatusStr(MyClanEntity myClanEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(C14375R.array.fq_live_status_menu);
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
