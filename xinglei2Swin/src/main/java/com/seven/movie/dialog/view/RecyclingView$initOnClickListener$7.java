package com.seven.movie.dialog.view;

import android.text.TextUtils;
import android.widget.TextView;
import com.seven.movie.commonres.widget.KeyBoardView.OnClickNumListener;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "num", "", "kotlin.jvm.PlatformType", "onInputNum"}, k = 3, mv = {1, 4, 0})
final class RecyclingView$initOnClickListener$7 implements OnClickNumListener {
    final /* synthetic */ RecyclingView this$0;

    RecyclingView$initOnClickListener$7(RecyclingView recyclingView) {
        this.this$0 = recyclingView;
    }

    public final void onInputNum(String str) {
        this.this$0.setConfirmEnable(TextUtils.isEmpty(str) ^ 1);
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tvInput);
        Intrinsics.checkNotNullExpressionValue(textView, "tvInput");
        textView.setText(str);
    }
}
