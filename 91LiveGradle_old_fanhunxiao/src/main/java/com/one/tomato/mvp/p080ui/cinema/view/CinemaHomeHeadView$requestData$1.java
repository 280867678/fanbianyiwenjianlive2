package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.R$id;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHomeHeadView$requestData$1 */
/* compiled from: CinemaHomeHeadView.kt */
public final class CinemaHomeHeadView$requestData$1 extends ApiDisposableObserver<ArrayList<CinemaBean>> {
    final /* synthetic */ CinemaHomeHeadView this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CinemaHomeHeadView$requestData$1(CinemaHomeHeadView cinemaHomeHeadView) {
        this.this$0 = cinemaHomeHeadView;
    }

    public void onResult(ArrayList<CinemaBean> arrayList) {
        if (!(arrayList == null || arrayList.isEmpty())) {
            CinemaHotCompilationItem cinemaHotCompilationItem = (CinemaHotCompilationItem) this.this$0._$_findCachedViewById(R$id.cinema_item_hot);
            if (cinemaHotCompilationItem != null) {
                cinemaHotCompilationItem.setVisibility(0);
            }
            if (arrayList.size() > 6) {
                ArrayList<CinemaBean> arrayList2 = new ArrayList<>();
                List<CinemaBean> subList = arrayList.subList(0, 6);
                Intrinsics.checkExpressionValueIsNotNull(subList, "t.subList(0, 6)");
                arrayList2.addAll(subList);
                CinemaHotCompilationItem cinemaHotCompilationItem2 = (CinemaHotCompilationItem) this.this$0._$_findCachedViewById(R$id.cinema_item_hot);
                if (cinemaHotCompilationItem2 != null) {
                    cinemaHotCompilationItem2.setListData(arrayList2);
                    return;
                }
                return;
            }
            CinemaHotCompilationItem cinemaHotCompilationItem3 = (CinemaHotCompilationItem) this.this$0._$_findCachedViewById(R$id.cinema_item_hot);
            if (cinemaHotCompilationItem3 != null) {
                cinemaHotCompilationItem3.setListData(arrayList);
            }
        }
    }
}
