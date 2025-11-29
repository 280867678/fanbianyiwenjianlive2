package com.seven.movie.community.mvp.ui.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"com/seven/movie/community/mvp/ui/widget/AmountInvestedView$initOnClickListener$5", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class AmountInvestedView$initOnClickListener$5 implements TextWatcher {
    final /* synthetic */ AmountInvestedView this$0;

    public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
    }

    AmountInvestedView$initOnClickListener$5(AmountInvestedView amountInvestedView) {
        this.this$0 = amountInvestedView;
    }

    public void afterTextChanged(@Nullable Editable editable) {
        Object obj;
        EditText editText;
        CharSequence valueOf = String.valueOf(editable);
        if (valueOf != null) {
            if (valueOf.length() != 0) {
                obj = null;
                if (obj == null) {
                    this.this$0.setmMoney(0);
                }
                editable = String.valueOf(editable);
                if (editable.length() <= 1 && Intrinsics.areEqual(String.valueOf(editable.charAt(0)), "0")) {
                    editText = (EditText) this.this$0._$_findCachedViewById(R.id.tv_value);
                    int length = editable.length();
                    if (editable != null) {
                        editable = editable.substring(1, length);
                        Intrinsics.checkNotNullExpressionValue(editable, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        editText.setText(editable);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                } else if (editable.length() > 5) {
                    ((EditText) this.this$0._$_findCachedViewById(R.id.tv_value)).setText("99999");
                }
                EditText editText2 = (EditText) this.this$0._$_findCachedViewById(R.id.tv_value);
                editText = (EditText) this.this$0._$_findCachedViewById(R.id.tv_value);
                Intrinsics.checkNotNullExpressionValue(editText, "tv_value");
                editText2.setSelection(editText.getText().length());
                if (this.this$0.getValueMoney() != null) {
                    this.this$0.setNoInvestedMoney();
                } else {
                    this.this$0.setInvestedMoney();
                }
                return;
            }
        }
        obj = 1;
        if (obj == null) {
            editable = String.valueOf(editable);
            if (editable.length() <= 1) {
            }
            if (editable.length() > 5) {
                ((EditText) this.this$0._$_findCachedViewById(R.id.tv_value)).setText("99999");
            }
            EditText editText22 = (EditText) this.this$0._$_findCachedViewById(R.id.tv_value);
            editText = (EditText) this.this$0._$_findCachedViewById(R.id.tv_value);
            Intrinsics.checkNotNullExpressionValue(editText, "tv_value");
            editText22.setSelection(editText.getText().length());
            if (this.this$0.getValueMoney() != null) {
                this.this$0.setInvestedMoney();
            } else {
                this.this$0.setNoInvestedMoney();
            }
            return;
        }
        this.this$0.setmMoney(0);
    }
}
