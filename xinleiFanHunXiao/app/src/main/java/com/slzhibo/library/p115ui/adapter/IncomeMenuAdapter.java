package com.slzhibo.library.p115ui.adapter;

import android.text.Html;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.TotalAccountEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.IncomeMenuAdapter */
/* loaded from: classes10.dex */
public class IncomeMenuAdapter extends BaseQuickAdapter<TotalAccountEntity, BaseViewHolder> {
    public IncomeMenuAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, TotalAccountEntity totalAccountEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_type, totalAccountEntity.getTitleRes()).setText(C6128R.C6133id.tv_total, Html.fromHtml(this.mContext.getString(C6128R.string.fq_income_total, formatPrice(totalAccountEntity)))).setImageResource(C6128R.C6133id.iv_logo, totalAccountEntity.getImgRes()).setVisible(C6128R.C6133id.tv_total, totalAccountEntity.isShowTotal());
    }

    private String formatPrice(TotalAccountEntity totalAccountEntity) {
        if (totalAccountEntity.getType() == 7) {
            return totalAccountEntity.getTotalAccount();
        }
        return AppUtils.formatDisplayPrice(totalAccountEntity.getTotalAccount(), true);
    }
}
