package com.seven.movie.dialog.mvp.adapter;

import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.pay.bean.rep.TransactionTypep;
import com.seven.movie.dialog.R;

/* loaded from: classes11.dex */
public class TransactionTypeAdapter extends HLWBaseAdapter<TransactionTypep, HLWBaseViewHolder> {
    public TransactionTypeAdapter() {
        super(R.layout.item_transaction_type);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, TransactionTypep transactionTypep) {
        hLWBaseViewHolder.setText(R.id.tv_text, transactionTypep.getName());
        hLWBaseViewHolder.setBackgroundColor(R.id.tv_text, ContextCompat.getColor(this.mContext, transactionTypep.isSelect() ? R.color.theme2 : R.color.bg_color));
        hLWBaseViewHolder.setTextColor(R.id.tv_text, ContextCompat.getColor(this.mContext, transactionTypep.isSelect() ? R.color.text_button_change : R.color.text_title));
    }
}
