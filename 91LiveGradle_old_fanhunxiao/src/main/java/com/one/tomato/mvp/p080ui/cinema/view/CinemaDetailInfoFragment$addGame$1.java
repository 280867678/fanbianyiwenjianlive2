package com.one.tomato.mvp.p080ui.cinema.view;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.adapter.GameDialogAdapter;
import com.one.tomato.dialog.GamePlayDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailInfoFragment$addGame$1 */
/* compiled from: CinemaDetailInfoFragment.kt */
public final class CinemaDetailInfoFragment$addGame$1 implements BaseQuickAdapter.OnItemClickListener {
    final /* synthetic */ GameDialogAdapter $gameDialogAdapter;
    final /* synthetic */ CinemaDetailInfoFragment this$0;

    CinemaDetailInfoFragment$addGame$1(CinemaDetailInfoFragment cinemaDetailInfoFragment, GameDialogAdapter gameDialogAdapter) {
        this.this$0 = cinemaDetailInfoFragment;
        this.$gameDialogAdapter = gameDialogAdapter;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Context context = this.this$0.getMContext();
        if (context != null) {
            GamePlayDialog gamePlayDialog = new GamePlayDialog(context);
            List data = this.$gameDialogAdapter.getData();
            if (data != null) {
                gamePlayDialog.showGame((ArrayList) data, i);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.one.tomato.entity.db.SubGamesBean> /* = java.util.ArrayList<com.one.tomato.entity.db.SubGamesBean> */");
        }
        Intrinsics.throwNpe();
        throw null;
    }
}
