package com.slzhibo.library.p115ui.adapter;

import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MyTicketAdapter */
/* loaded from: classes10.dex */
public class MyTicketAdapter extends BaseQuickAdapter<MyTicketEntity, BaseViewHolder> {
    private boolean isGetRecord;

    public MyTicketAdapter(int i, boolean z) {
        super(i);
        this.isGetRecord = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MyTicketEntity myTicketEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_title, myTicketEntity.content).setText(C6128R.C6133id.tv_date, DateUtils.getTimeStrFromLongSecond(myTicketEntity.createTime, DateUtils.C_TIME_PATTON_DEFAULT)).setText(C6128R.C6133id.tv_count, this.isGetRecord ? this.mContext.getString(C6128R.string.fq_ticket_add_tips, String.valueOf(myTicketEntity.lotteryTicketNum)) : this.mContext.getString(C6128R.string.fq_ticket_sub_tips, String.valueOf(myTicketEntity.lotteryTicketNum)));
    }

    public boolean isGetRecord() {
        return this.isGetRecord;
    }

    public void setGetRecord(boolean z) {
        this.isGetRecord = z;
    }
}
