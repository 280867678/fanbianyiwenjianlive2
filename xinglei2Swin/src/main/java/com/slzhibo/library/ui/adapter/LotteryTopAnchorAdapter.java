package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class LotteryTopAnchorAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public LotteryTopAnchorAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(adapterPosition + 3);
        String stringBuilder2 = stringBuilder.toString();
        String str = "";
        baseViewHolder.setText(R.id.tv_anchor_name, isShowView(anchorEntity) ? AppUtils.formatUserNickName(anchorEntity.nickname) : str).setText(R.id.tv_anchor_price, isShowView(anchorEntity) ? NumberUtils.formatThreeNumStr(String.valueOf(anchorEntity.count)) : str).setVisible(R.id.v_divider, isShowView(anchorEntity));
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_top_number);
        Context context = this.mContext;
        if (isShowView(anchorEntity) == null) {
            stringBuilder2 = str;
        }
        AppUtils.formatTvNumTypeface(context, textView, stringBuilder2);
    }

    private boolean isShowView(AnchorEntity anchorEntity) {
        return TextUtils.isEmpty(anchorEntity.nickname) ^ 1;
    }
}
