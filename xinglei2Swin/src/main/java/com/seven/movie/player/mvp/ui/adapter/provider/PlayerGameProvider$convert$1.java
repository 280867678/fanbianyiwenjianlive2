package com.seven.movie.player.mvp.ui.adapter.provider;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class PlayerGameProvider$convert$1 implements OnClickListener {
    final /* synthetic */ ObjectRef $gamep;
    final /* synthetic */ int $position;
    final /* synthetic */ PlayerGameProvider this$0;

    PlayerGameProvider$convert$1(PlayerGameProvider playerGameProvider, ObjectRef objectRef, int i) {
        this.this$0 = playerGameProvider;
        this.$gamep = objectRef;
        this.$position = i;
    }

    public final void onClick(View view) {
        view = this.this$0.gameListener;
        if (view != null) {
            view.getGameData((Gamep) this.$gamep.element, this.$position);
        }
    }
}
