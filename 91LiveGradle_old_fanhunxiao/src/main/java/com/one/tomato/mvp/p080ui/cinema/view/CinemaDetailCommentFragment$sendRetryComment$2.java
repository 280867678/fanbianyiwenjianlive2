package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.entity.CommentList;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$sendRetryComment$2 */
/* compiled from: CinemaDetailCommentFragment.kt */
public final class CinemaDetailCommentFragment$sendRetryComment$2 extends ApiDisposableObserver<CommentList> {
    final /* synthetic */ int $position;
    final /* synthetic */ CinemaDetailCommentFragment this$0;

    CinemaDetailCommentFragment$sendRetryComment$2(CinemaDetailCommentFragment cinemaDetailCommentFragment, int i) {
        this.this$0 = cinemaDetailCommentFragment;
        this.$position = i;
    }

    public void onResult(CommentList commentList) {
        this.this$0.dismissDialog();
        this.this$0.handlerReplyComment(commentList, this.$position);
        this.this$0.replySending = false;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.dismissDialog();
        this.this$0.handlerReplyCommentError(responseThrowable, this.$position);
        this.this$0.replySending = false;
    }
}
