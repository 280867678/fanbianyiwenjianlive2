package com.seven.movie.player.mvp.ui.widget.player;

import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.player.mvp.ui.widget.PlayerDialogFrameLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J \u0010\u0004\u001a\u00020\u00032\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/seven/movie/player/mvp/ui/widget/player/LongVideoView$reviewReasonView$1", "Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "dismiss", "", "getAuditData", "types", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "isSelectData", "select", "", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LongVideoView$reviewReasonView$1 implements AuditListener {
    final /* synthetic */ AuditListener $auditListener;
    final /* synthetic */ LongVideoView this$0;

    LongVideoView$reviewReasonView$1(LongVideoView longVideoView, AuditListener auditListener) {
        this.this$0 = longVideoView;
        this.$auditListener = auditListener;
    }

    public void getAuditData(@NotNull ArrayList<Integer> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "types");
        this.$auditListener.getAuditData(arrayList);
    }

    public void isSelectData(boolean z) {
        this.$auditListener.isSelectData(z);
    }

    public void dismiss() {
        this.$auditListener.dismiss();
        PlayerDialogFrameLayout playerDialogFrameLayout = this.this$0.getPlayerDialogFrameLayout();
        Intrinsics.checkNotNull(playerDialogFrameLayout);
        playerDialogFrameLayout.dismissView();
    }
}
