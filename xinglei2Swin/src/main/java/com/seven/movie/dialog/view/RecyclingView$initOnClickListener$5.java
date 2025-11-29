package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import com.seven.movie.commonres.widget.KeyBoardView;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class RecyclingView$initOnClickListener$5 implements OnClickListener {
    final /* synthetic */ RecyclingView this$0;

    RecyclingView$initOnClickListener$5(RecyclingView recyclingView) {
        this.this$0 = recyclingView;
    }

    public final void onClick(View view) {
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tvInput);
        String str = "tvInput";
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setText(RecyclingView.access$getType$p(this.this$0) == RecyclingView.access$getBalanceInto$p(this.this$0) ? MoneyUtils.getRealMoneyCent(RecyclingView.access$getBalance$p(this.this$0)) : RecyclingView.access$getMQuotaConversionWalletp$p(this.this$0).getHandleBalance());
        KeyBoardView keyBoardView = (KeyBoardView) this.this$0._$_findCachedViewById(R.id.kvView);
        TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R.id.tvInput);
        Intrinsics.checkNotNullExpressionValue(textView2, str);
        keyBoardView.setText(textView2.getText().toString());
        view = this.this$0;
        textView2 = (TextView) view._$_findCachedViewById(R.id.tvInput);
        Intrinsics.checkNotNullExpressionValue(textView2, str);
        RecyclingView.access$setConfirmEnable(view, textView2.getText().toString().length() > 0);
    }
}
