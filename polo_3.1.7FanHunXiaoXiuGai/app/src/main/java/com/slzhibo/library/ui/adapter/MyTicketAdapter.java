package com.slzhibo.library.ui.adapter;

import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.slzhibo.library.utils.C5991i;

/* renamed from: com.slzhibo.library.ui.adapter.MyTicketAdapter */
/* loaded from: classes2.dex */
public class MyTicketAdapter extends BaseQuickAdapter<MyTicketEntity, BaseViewHolder> {

    /* renamed from: a */
    public boolean f5692a;

    public MyTicketAdapter(int i, boolean z) {
        super(i);
        this.f5692a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyTicketEntity myTicketEntity) {
        baseViewHolder.setText(R$id.tv_title, myTicketEntity.content).setText(R$id.tv_date, C5991i.m1479c(myTicketEntity.createTime, "yyyy-MM-dd HH:mm:ss")).setText(R$id.tv_count, this.f5692a ? this.mContext.getString(R$string.fq_ticket_add_tips, String.valueOf(myTicketEntity.lotteryTicketNum)) : this.mContext.getString(R$string.fq_ticket_sub_tips, String.valueOf(myTicketEntity.lotteryTicketNum)));
    }

    /* renamed from: a */
    public void m16958a(boolean z) {
        this.f5692a = z;
    }
}
