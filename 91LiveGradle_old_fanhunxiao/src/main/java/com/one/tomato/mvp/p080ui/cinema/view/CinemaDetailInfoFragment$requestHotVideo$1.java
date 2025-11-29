package com.one.tomato.mvp.p080ui.cinema.view;

import android.widget.RelativeLayout;
import com.one.tomato.R$id;
import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.cinema.adapter.CinemaDetailHotAdapter;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailInfoFragment$requestHotVideo$1 */
/* compiled from: CinemaDetailInfoFragment.kt */
public final class CinemaDetailInfoFragment$requestHotVideo$1 extends ApiDisposableObserver<ArrayList<PostList>> {
    final /* synthetic */ CinemaDetailInfoFragment this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CinemaDetailInfoFragment$requestHotVideo$1(CinemaDetailInfoFragment cinemaDetailInfoFragment) {
        this.this$0 = cinemaDetailInfoFragment;
    }

    public void onResult(ArrayList<PostList> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_hot_video);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
                return;
            }
            return;
        }
        CinemaDetailHotAdapter cinemaDetailHotAdapter = this.this$0.hotVideoAdapter;
        if (cinemaDetailHotAdapter != null) {
            cinemaDetailHotAdapter.setNewData(arrayList);
        }
        CinemaDetailHotAdapter cinemaDetailHotAdapter2 = this.this$0.hotVideoAdapter;
        if (cinemaDetailHotAdapter2 != null) {
            cinemaDetailHotAdapter2.setEnableLoadMore(false);
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_hot_video);
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_hot_video);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }
}
