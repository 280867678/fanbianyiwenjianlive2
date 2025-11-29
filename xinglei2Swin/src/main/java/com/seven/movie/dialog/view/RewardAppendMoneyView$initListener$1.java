package com.seven.movie.dialog.view;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"com/seven/movie/dialog/view/RewardAppendMoneyView$initListener$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RewardAppendMoneyView$initListener$1 implements TextWatcher {
    final /* synthetic */ RewardAppendMoneyView this$0;

    public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
    }

    RewardAppendMoneyView$initListener$1(RewardAppendMoneyView rewardAppendMoneyView) {
        this.this$0 = rewardAppendMoneyView;
    }

    public void afterTextChanged(@Nullable Editable editable) {
        if (!TextUtils.isEmpty(editable) && MoneyUtils.getRealMoney(String.valueOf(editable)) > RewardAppendMoneyView.access$getMaxValue$p(this.this$0)) {
            ((EditText) this.this$0._$_findCachedViewById(R.id.tvInput)).setText(String.valueOf(RewardAppendMoneyView.access$getMaxValue$p(this.this$0)));
            ((EditText) this.this$0._$_findCachedViewById(R.id.tvInput)).setSelection(String.valueOf(RewardAppendMoneyView.access$getMaxValue$p(this.this$0)).length());
        }
    }
}
