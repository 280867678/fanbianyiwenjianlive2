package com.one.tomato.mvp.ui.post.view;

import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.ui.post.impl.IPostCommentContact$IAdapterItemToViewCallBack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NewCommentHeadView.kt */
/* loaded from: classes3.dex */
public final class NewCommentHeadView$clickPostPay$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ NewCommentHeadView this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCommentHeadView$clickPostPay$1(NewCommentHeadView newCommentHeadView) {
        super(0);
        this.this$0 = newCommentHeadView;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        PostList postList;
        IPostCommentContact$IAdapterItemToViewCallBack iPostCommentContact$IAdapterItemToViewCallBack;
        PostList postList2;
        postList = this.this$0.intentPostList;
        if (postList != null) {
            postList.setAlreadyPaid(true);
        }
        iPostCommentContact$IAdapterItemToViewCallBack = this.this$0.itemToViewCallBack;
        if (iPostCommentContact$IAdapterItemToViewCallBack != null) {
            postList2 = this.this$0.intentPostList;
            iPostCommentContact$IAdapterItemToViewCallBack.callRewardFinsh(postList2);
        }
    }
}
