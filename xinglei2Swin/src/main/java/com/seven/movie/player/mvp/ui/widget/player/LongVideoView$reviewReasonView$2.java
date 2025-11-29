package com.seven.movie.player.mvp.ui.widget.player;

import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.player.mvp.ui.widget.PlayerDialogFrameLayout.Callback;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "showControlWidget"}, k = 3, mv = {1, 4, 0})
final class LongVideoView$reviewReasonView$2 implements Callback {
    final /* synthetic */ AuditListener $auditListener;

    LongVideoView$reviewReasonView$2(AuditListener auditListener) {
        this.$auditListener = auditListener;
    }

    public final void showControlWidget() {
        this.$auditListener.dismiss();
    }
}
