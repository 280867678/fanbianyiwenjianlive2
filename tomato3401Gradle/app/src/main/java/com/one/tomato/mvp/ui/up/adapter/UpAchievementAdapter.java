package com.one.tomato.mvp.ui.up.adapter;

import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ApplyConditionBean;
import com.one.tomato.utils.FormatUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpAchievementAdapter.kt */
/* loaded from: classes3.dex */
public final class UpAchievementAdapter extends BaseQuickAdapter<ApplyConditionBean, BaseViewHolder> {
    public UpAchievementAdapter() {
        super((int) R.layout.item_up_achivement);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, ApplyConditionBean applyConditionBean) {
        TextView textView;
        TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_num) : null;
        if (baseViewHolder != null) {
            textView = (TextView) baseViewHolder.getView(R.id.text_name);
        } else {
            textView = null;
        }
        if (getData().indexOf(applyConditionBean) == 0) {
            if (textView2 != null) {
                if (applyConditionBean != null) {
                    textView2.setText(FormatUtil.formatTomato2RMB(applyConditionBean.getCurrentCount()));
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        } else if (textView2 != null) {
            if (applyConditionBean != null) {
                textView2.setText(FormatUtil.formatNumOverTenThousand(applyConditionBean.getCurrentCount()));
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
        if (textView != null) {
            textView.setText(applyConditionBean.getTitleName());
        }
    }
}
