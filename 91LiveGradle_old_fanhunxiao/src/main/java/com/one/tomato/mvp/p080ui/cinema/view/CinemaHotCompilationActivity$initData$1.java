package com.one.tomato.mvp.p080ui.cinema.view;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.p080ui.cinema.view.CinemaHotCompilationDetailActivity;
import kotlin.TypeCastException;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationActivity$initData$1 */
/* compiled from: CinemaHotCompilationActivity.kt */
final class CinemaHotCompilationActivity$initData$1 implements BaseQuickAdapter.OnItemClickListener {
    final /* synthetic */ CinemaHotCompilationActivity this$0;

    CinemaHotCompilationActivity$initData$1(CinemaHotCompilationActivity cinemaHotCompilationActivity) {
        this.this$0 = cinemaHotCompilationActivity;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Object item = baseQuickAdapter.getItem(i);
        if (item != null) {
            CinemaBean cinemaBean = (CinemaBean) item;
            CinemaHotCompilationDetailActivity.Companion companion = CinemaHotCompilationDetailActivity.Companion;
            CinemaHotCompilationActivity cinemaHotCompilationActivity = this.this$0;
            int id = cinemaBean.getId();
            String albumName = cinemaBean.getAlbumName();
            if (albumName == null) {
                albumName = "";
            }
            companion.startAct(cinemaHotCompilationActivity, id, albumName);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.CinemaBean");
    }
}
