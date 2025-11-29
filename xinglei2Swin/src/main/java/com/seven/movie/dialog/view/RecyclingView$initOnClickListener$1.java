package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonres.widget.KeyBoardView;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class RecyclingView$initOnClickListener$1 implements OnClickListener {
    final /* synthetic */ RecyclingView this$0;

    RecyclingView$initOnClickListener$1(RecyclingView recyclingView) {
        this.this$0 = recyclingView;
    }

    public final void onClick(View view) {
        KeyBoardView keyBoardView = (KeyBoardView) this.this$0._$_findCachedViewById(R.id.kvView);
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tvInput);
        Intrinsics.checkNotNullExpressionValue(textView, "tvInput");
        keyBoardView.setText(textView.getText().toString());
        AnimationUtil.startMoveToBottom((KeyBoardView) this.this$0._$_findCachedViewById(R.id.kvView), 200);
        keyBoardView = (KeyBoardView) this.this$0._$_findCachedViewById(R.id.kvView);
        Intrinsics.checkNotNullExpressionValue(keyBoardView, "kvView");
        keyBoardView.setVisibility(0);
    }
}
