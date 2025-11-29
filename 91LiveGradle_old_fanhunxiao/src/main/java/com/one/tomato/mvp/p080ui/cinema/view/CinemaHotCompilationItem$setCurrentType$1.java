package com.one.tomato.mvp.p080ui.cinema.view;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.p080ui.cinema.view.CinemaHotCompilationDetailActivity;
import com.one.tomato.mvp.p080ui.peripheral.view.PeripheralDetailActivity;
import kotlin.TypeCastException;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationItem$setCurrentType$1 */
/* compiled from: CinemaHotCompilationItem.kt */
public final class CinemaHotCompilationItem$setCurrentType$1 implements BaseQuickAdapter.OnItemClickListener {
    final /* synthetic */ CinemaHotCompilationItem this$0;

    CinemaHotCompilationItem$setCurrentType$1(CinemaHotCompilationItem cinemaHotCompilationItem) {
        this.this$0 = cinemaHotCompilationItem;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Object item = baseQuickAdapter.getItem(i);
        if (item != null) {
            CinemaBean cinemaBean = (CinemaBean) item;
            String str = this.this$0.currentType;
            int hashCode = str.hashCode();
            if (hashCode != -2141281128) {
                if (hashCode == -489691951 && str.equals("hot_compilation")) {
                    CinemaHotCompilationDetailActivity.Companion companion = CinemaHotCompilationDetailActivity.Companion;
                    Context context = this.this$0.getContext();
                    int id = cinemaBean.getId();
                    String albumName = cinemaBean.getAlbumName();
                    if (albumName == null) {
                        albumName = "";
                    }
                    companion.startAct(context, id, albumName);
                }
            } else if (str.equals("item_peri")) {
                PeripheralDetailActivity.Companion.startAct(this.this$0.getContext(), cinemaBean.getUid());
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.CinemaBean");
        }
    }
}
