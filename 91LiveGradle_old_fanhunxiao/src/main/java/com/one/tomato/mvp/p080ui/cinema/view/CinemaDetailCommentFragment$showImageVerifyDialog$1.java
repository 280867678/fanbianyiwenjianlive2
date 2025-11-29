package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.dialog.ImageVerifyDialog;
import com.one.tomato.entity.CommentList;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$showImageVerifyDialog$1 */
/* compiled from: CinemaDetailCommentFragment.kt */
public final class CinemaDetailCommentFragment$showImageVerifyDialog$1 implements ImageVerifyDialog.ImageVerifyConfirmListener {
    final /* synthetic */ CommentList $itemData;
    final /* synthetic */ int $position;
    final /* synthetic */ CinemaDetailCommentFragment this$0;

    CinemaDetailCommentFragment$showImageVerifyDialog$1(CinemaDetailCommentFragment cinemaDetailCommentFragment, CommentList commentList, int i) {
        this.this$0 = cinemaDetailCommentFragment;
        this.$itemData = commentList;
        this.$position = i;
    }

    @Override // com.one.tomato.dialog.ImageVerifyDialog.ImageVerifyConfirmListener
    public final void imageVerifyConfirm(String str) {
        CommentList commentList = this.$itemData;
        if (commentList != null) {
            this.this$0.sendRetryComment(commentList, this.$position, str);
        }
    }
}
