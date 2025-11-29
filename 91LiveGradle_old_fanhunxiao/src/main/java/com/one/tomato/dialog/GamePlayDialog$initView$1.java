package com.one.tomato.dialog;

import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.R$id;
import com.one.tomato.adapter.GameDialogAdapter;
import com.one.tomato.entity.p079db.SubGamesBean;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GamePlayDialog.kt */
final class GamePlayDialog$initView$1 implements BaseQuickAdapter.OnItemClickListener {
    final /* synthetic */ GamePlayDialog this$0;

    GamePlayDialog$initView$1(GamePlayDialog gamePlayDialog) {
        this.this$0 = gamePlayDialog;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        GameDialogAdapter access$getAdapter$p = GamePlayDialog.access$getAdapter$p(this.this$0);
        List data = access$getAdapter$p != null ? access$getAdapter$p.getData() : null;
        if (data != null) {
            int size = data.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (i == i2) {
                    Object obj = data.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj, "it[position]");
                    ((SubGamesBean) obj).setSelector(true);
                } else {
                    Object obj2 = data.get(i2);
                    Intrinsics.checkExpressionValueIsNotNull(obj2, "it[its]");
                    ((SubGamesBean) obj2).setSelector(false);
                }
            }
            GameDialogAdapter access$getAdapter$p2 = GamePlayDialog.access$getAdapter$p(this.this$0);
            if (access$getAdapter$p2 != null) {
                access$getAdapter$p2.notifyDataSetChanged();
            }
        }
        RecyclerView recyclerView = (RecyclerView) this.this$0.findViewById(R$id.game_recycler);
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(i);
        }
        GamePlayDialog gamePlayDialog = this.this$0;
        Intrinsics.checkExpressionValueIsNotNull(baseQuickAdapter, "subAdapter");
        Object obj3 = baseQuickAdapter.getData().get(i);
        if (obj3 != null) {
            GamePlayDialog.access$loadGame(gamePlayDialog, (SubGamesBean) obj3);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.db.SubGamesBean");
    }
}
