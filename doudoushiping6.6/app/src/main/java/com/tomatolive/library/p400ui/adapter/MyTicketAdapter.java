package com.tomatolive.library.p400ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.MyTicketEntity;
import com.tomatolive.library.utils.DateUtils;

/* renamed from: com.tomatolive.library.ui.adapter.MyTicketAdapter */
/* loaded from: classes5.dex */
public class MyTicketAdapter extends BaseQuickAdapter<MyTicketEntity, BaseViewHolder> {
    private boolean isGetRecord;

    public MyTicketAdapter(int i, boolean z) {
        super(i);
        this.isGetRecord = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MyTicketEntity myTicketEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_title, myTicketEntity.content).setText(C14375R.C14378id.tv_date, DateUtils.getTimeStrFromLongSecond(myTicketEntity.createTime, "yyyy-MM-dd HH:mm:ss")).setText(C14375R.C14378id.tv_count, this.isGetRecord ? this.mContext.getString(C14375R.string.fq_ticket_add_tips, String.valueOf(myTicketEntity.lotteryTicketNum)) : this.mContext.getString(C14375R.string.fq_ticket_sub_tips, String.valueOf(myTicketEntity.lotteryTicketNum)));
    }

    public boolean isGetRecord() {
        return this.isGetRecord;
    }

    public void setGetRecord(boolean z) {
        this.isGetRecord = z;
    }
}
