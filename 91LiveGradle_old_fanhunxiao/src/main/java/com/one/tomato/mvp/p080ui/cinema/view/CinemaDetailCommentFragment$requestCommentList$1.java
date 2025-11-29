package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.entity.CommentList;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.cinema.adapter.PostDetailCommentAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$requestCommentList$1 */
/* compiled from: CinemaDetailCommentFragment.kt */
public final class CinemaDetailCommentFragment$requestCommentList$1 extends ApiDisposableObserver<ArrayList<CommentList>> {
    final /* synthetic */ CinemaDetailCommentFragment this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CinemaDetailCommentFragment$requestCommentList$1(CinemaDetailCommentFragment cinemaDetailCommentFragment) {
        this.this$0 = cinemaDetailCommentFragment;
    }

    public void onResult(ArrayList<CommentList> arrayList) {
        this.this$0.updateData(arrayList);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        List data;
        PostDetailCommentAdapter access$getAdapter$p;
        PostDetailCommentAdapter access$getAdapter$p2;
        SmartRefreshLayout smartRefreshLayout;
        if (this.this$0.getState() == this.this$0.getGET_LIST_REFRESH() && (smartRefreshLayout = this.this$0.getRefreshLayout()) != null) {
            smartRefreshLayout.finishRefresh();
        }
        if (this.this$0.getState() == this.this$0.getGET_LIST_LOAD() && (access$getAdapter$p2 = CinemaDetailCommentFragment.access$getAdapter$p(this.this$0)) != null) {
            access$getAdapter$p2.loadMoreFail();
        }
        PostDetailCommentAdapter access$getAdapter$p3 = CinemaDetailCommentFragment.access$getAdapter$p(this.this$0);
        if (access$getAdapter$p3 != null && (data = access$getAdapter$p3.getData()) != null && data.size() == 0 && (access$getAdapter$p = CinemaDetailCommentFragment.access$getAdapter$p(this.this$0)) != null) {
            access$getAdapter$p.setEmptyViewState(1, this.this$0.getRefreshLayout());
        }
    }
}
