package com.seven.movie.dialog.view;

import android.view.View.OnClickListener;
import android.widget.ImageView;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.dialog.R;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onConfirm"}, k = 3, mv = {1, 4, 0})
final class CountDownView$showCancelDialog$1 implements OnConfirm {
    final /* synthetic */ CountDownView this$0;

    CountDownView$showCancelDialog$1(CountDownView countDownView) {
        this.this$0 = countDownView;
    }

    public final void onConfirm() {
        OnClickListener onmClickListener = this.this$0.getOnmClickListener();
        if (onmClickListener != null) {
            onmClickListener.onClick((ImageView) this.this$0._$_findCachedViewById(R.id.iv_cancel));
        }
        this.this$0.dismiss();
    }
}
