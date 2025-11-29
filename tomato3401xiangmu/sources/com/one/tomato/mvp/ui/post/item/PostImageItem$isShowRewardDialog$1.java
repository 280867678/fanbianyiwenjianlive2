package com.one.tomato.mvp.ui.post.item;

import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.ui.post.adapter.NewPostImageItemAdapter;
import com.one.tomato.mvp.ui.post.impl.NewPostItemOnClickCallBack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PostImageItem.kt */
/* loaded from: classes3.dex */
public final class PostImageItem$isShowRewardDialog$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PostImageItem this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostImageItem$isShowRewardDialog$1(PostImageItem postImageItem) {
        super(0);
        this.this$0 = postImageItem;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke */
    public final void invoke2() {
        NewPostItemOnClickCallBack newPostItemOnClickCallBack;
        PostList postList = this.this$0.postList;
        if (postList != null) {
            postList.setAlreadyPaid(true);
        }
        NewPostImageItemAdapter newPostImageItemAdapter = this.this$0.adapter;
        if (newPostImageItemAdapter != null) {
            newPostImageItemAdapter.isReward(false);
        }
        newPostItemOnClickCallBack = this.this$0.newPostItemOnClickCallBack;
        if (newPostItemOnClickCallBack != null) {
            newPostItemOnClickCallBack.itemPostPayComplete(this.this$0.postList);
        }
    }
}
