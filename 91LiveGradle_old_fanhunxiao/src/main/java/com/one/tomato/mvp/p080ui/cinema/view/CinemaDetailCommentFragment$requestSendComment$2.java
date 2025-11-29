package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.entity.BaseResponse;
import com.one.tomato.entity.CommentList;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.ToastUtil;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$requestSendComment$2 */
/* compiled from: CinemaDetailCommentFragment.kt */
public final class CinemaDetailCommentFragment$requestSendComment$2<T> implements Consumer<BaseResponse<CommentList>> {
    final /* synthetic */ CinemaDetailCommentFragment this$0;

    CinemaDetailCommentFragment$requestSendComment$2(CinemaDetailCommentFragment cinemaDetailCommentFragment) {
        this.this$0 = cinemaDetailCommentFragment;
    }

    public final void accept(BaseResponse<CommentList> baseResponse) {
        this.this$0.hideWaitingDialog();
        if (baseResponse instanceof BaseResponse) {
            if (baseResponse.getCode() != 0 || baseResponse.getData() == null) {
                ToastUtil.showCenterToast(baseResponse.getMessage());
                this.this$0.handlerSendCommentError(baseResponse.getCode());
                return;
            }
            this.this$0.handlerSendCommentSucss(baseResponse.getData());
        } else if (baseResponse instanceof ResponseThrowable) {
            this.this$0.handlerSendCommentError(((ResponseThrowable) baseResponse).code);
        }
    }
}
