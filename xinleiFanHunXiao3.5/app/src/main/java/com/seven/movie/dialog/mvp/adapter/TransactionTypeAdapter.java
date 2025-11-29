package com.seven.movie.dialog.mvp.adapter;

import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.pay.bean.rep.TransactionTypep;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class TransactionTypeAdapter extends HLWBaseAdapter<TransactionTypep, HLWBaseViewHolder> {
    public TransactionTypeAdapter() {
        super(C4417R.C4424layout.item_transaction_type);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, TransactionTypep transactionTypep) {
        hLWBaseViewHolder.setText(C4417R.C4422id.tv_text, transactionTypep.getName());
        hLWBaseViewHolder.setBackgroundColor(C4417R.C4422id.tv_text, ContextCompat.getColor(this.mContext, transactionTypep.isSelect() ? C4417R.C4420color.theme2 : C4417R.C4420color.bg_color));
        hLWBaseViewHolder.setTextColor(C4417R.C4422id.tv_text, ContextCompat.getColor(this.mContext, transactionTypep.isSelect() ? C4417R.C4420color.text_button_change : C4417R.C4420color.text_title));
    }
}
