package com.seven.movie.dialog.view;

import android.widget.TextView;
import com.seven.movie.commonres.widget.WheelView.OnWheelViewListener;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/dialog/view/BankView$initView$1", "Lcom/seven/movie/commonres/widget/WheelView$OnWheelViewListener;", "Lcom/seven/movie/commonservice/pay/bean/BankInfop;", "onSelected", "", "selectedIndex", "", "item", "setText", "", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class BankView$initView$1 implements OnWheelViewListener<BankInfop> {
    final /* synthetic */ BankView this$0;

    BankView$initView$1(BankView bankView) {
        this.this$0 = bankView;
    }

    public void onSelected(int i, @Nullable BankInfop bankInfop) {
        this.this$0.setBankName(bankInfop != null ? bankInfop.getBankName() : null);
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
        textView.setText(this.this$0.getBankName());
        this.this$0.setSelectBankInfo(bankInfop);
    }

    @NotNull
    public String setText(@Nullable BankInfop bankInfop) {
        if (bankInfop != null) {
            bankInfop = bankInfop.getBankName();
            if (bankInfop != null) {
                return bankInfop;
            }
        }
        return "";
    }
}
