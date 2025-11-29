package com.tomatolive.library.p400ui.adapter;

import android.text.Html;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.TotalAccountEntity;
import com.tomatolive.library.utils.AppUtils;

/* renamed from: com.tomatolive.library.ui.adapter.IncomeMenuAdapter */
/* loaded from: classes5.dex */
public class IncomeMenuAdapter extends BaseQuickAdapter<TotalAccountEntity, BaseViewHolder> {
    public IncomeMenuAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, TotalAccountEntity totalAccountEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_type, totalAccountEntity.getTitleRes()).setText(C14375R.C14378id.tv_total, Html.fromHtml(this.mContext.getString(C14375R.string.fq_income_total, formatPrice(totalAccountEntity)))).setImageResource(C14375R.C14378id.iv_logo, totalAccountEntity.getImgRes()).setVisible(C14375R.C14378id.tv_total, totalAccountEntity.isShowTotal());
    }

    private String formatPrice(TotalAccountEntity totalAccountEntity) {
        if (totalAccountEntity.getType() == 7) {
            return totalAccountEntity.getTotalAccount();
        }
        return AppUtils.formatDisplayPrice(totalAccountEntity.getTotalAccount(), true);
    }
}
