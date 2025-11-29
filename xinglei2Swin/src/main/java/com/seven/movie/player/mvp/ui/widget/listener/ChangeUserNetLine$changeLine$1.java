package com.seven.movie.player.mvp.ui.widget.listener;

import android.os.Handler;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.IntRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class ChangeUserNetLine$changeLine$1 implements Runnable {
    final /* synthetic */ IntRef $delayLoadTime;
    final /* synthetic */ ChangeUserNetLine this$0;

    ChangeUserNetLine$changeLine$1(ChangeUserNetLine changeUserNetLine, IntRef intRef) {
        this.this$0 = changeUserNetLine;
        this.$delayLoadTime = intRef;
    }

    public final void run() {
        this.this$0.useUserLine();
        Handler access$getViewHandler$p = this.this$0.viewHandler;
        if (access$getViewHandler$p != null) {
            access$getViewHandler$p.postDelayed(new Runnable() {
                public final void run() {
                    this.this$0.startPlay();
                }
            }, (long) this.$delayLoadTime.element);
        }
    }
}
