package com.slzhibo.library.p018ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.LotteryTopAnchorAdapter */
/* loaded from: classes2.dex */
public class LotteryTopAnchorAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public LotteryTopAnchorAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 3);
        String sb2 = sb.toString();
        baseViewHolder.setText(R$id.tv_anchor_name, m16978a(anchorEntity) ? AppUtils.formatUserNickName(anchorEntity.nickname) : "").setText(R$id.tv_anchor_price, m16978a(anchorEntity) ? NumberUtils.formatThreeNumStr(String.valueOf(anchorEntity.count)) : "").setVisible(R$id.v_divider, m16978a(anchorEntity));
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_top_number);
        Context context = this.mContext;
        if (!m16978a(anchorEntity)) {
            sb2 = "";
        }
        AppUtils.formatTvNumTypeface(context, textView, sb2);
    }

    /* renamed from: a */
    public final boolean m16978a(AnchorEntity anchorEntity) {
        return !TextUtils.isEmpty(anchorEntity.nickname);
    }
}
