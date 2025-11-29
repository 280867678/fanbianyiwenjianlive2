package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub.GAME;
import com.seven.movie.commonsdk.core.EventBusHub.MAIN;
import kotlin.Metadata;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class RecyclingView$requestTransfer$2$onFail$1 implements OnClickListener {
    final /* synthetic */ JumpDialog $mJumpDialog;
    final /* synthetic */ RecyclingView$requestTransfer$2 this$0;

    RecyclingView$requestTransfer$2$onFail$1(RecyclingView$requestTransfer$2 recyclingView$requestTransfer$2, JumpDialog jumpDialog) {
        this.this$0 = recyclingView$requestTransfer$2;
        this.$mJumpDialog = jumpDialog;
    }

    public final void onClick(View view) {
        this.$mJumpDialog.dismiss();
        this.this$0.this$0.dismiss();
        EventBus.getDefault().post("", GAME.CLOSE_QUOTA);
        EventBus.getDefault().post(Integer.valueOf(9), MAIN.PAGE_TO_INDEX_ID);
    }
}
