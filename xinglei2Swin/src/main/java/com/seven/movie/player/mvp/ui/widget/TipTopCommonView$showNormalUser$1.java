package com.seven.movie.player.mvp.ui.widget;

import android.widget.TextView;
import com.common.use.util.RandomUtils;
import com.seven.movie.player.mvp.ui.widget.listener.IChangeUserLine;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class TipTopCommonView$showNormalUser$1 implements Runnable {
    final /* synthetic */ TipTopCommonView this$0;

    TipTopCommonView$showNormalUser$1(TipTopCommonView tipTopCommonView) {
        this.this$0 = tipTopCommonView;
    }

    public final void run() {
        TextView tvTipTopCommon = this.this$0.getTvTipTopCommon();
        if (tvTipTopCommon != null) {
            tvTipTopCommon.setText(this.this$0.providerNormalUserChangeSuccess());
        }
        this.this$0.getViewHandler().postDelayed(new Runnable() {
            public final void run() {
                this.this$0.setVisibility(8);
            }
        }, 1000);
        this.this$0.getViewHandler().postDelayed(new Runnable() {
            public final void run() {
                IChangeUserLine changeUserLine = this.this$0.getChangeUserLine();
                if (changeUserLine != null) {
                    changeUserLine.useUserLine();
                }
            }
        }, (long) (RandomUtils.nextInt(2, 5) * 1000));
    }
}
