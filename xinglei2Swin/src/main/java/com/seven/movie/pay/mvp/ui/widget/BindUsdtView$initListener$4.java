package com.seven.movie.pay.mvp.ui.widget;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import com.seven.movie.commonres.utils.NumberUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class BindUsdtView$initListener$4 implements OnClickListener {
    final /* synthetic */ BindUsdtView this$0;

    BindUsdtView$initListener$4(BindUsdtView bindUsdtView) {
        this.this$0 = bindUsdtView;
    }

    public final void onClick(View view) {
        view = this.this$0;
        EditText edtMoney = view.getEdtMoney();
        CharSequence valueOf = String.valueOf(edtMoney != null ? edtMoney.getText() : null);
        int length = valueOf.length() - 1;
        int i = 0;
        Object obj = null;
        while (i <= length) {
            Object obj2 = Intrinsics.compare(valueOf.charAt(obj == null ? i : length), 32) <= 0 ? 1 : null;
            if (obj == null) {
                if (obj2 == null) {
                    obj = 1;
                } else {
                    i++;
                }
            } else if (obj2 == null) {
                break;
            } else {
                length--;
            }
        }
        view.payInfo(NumberUtils.getStrintToInt(valueOf.subSequence(i, length + 1).toString()));
    }
}
