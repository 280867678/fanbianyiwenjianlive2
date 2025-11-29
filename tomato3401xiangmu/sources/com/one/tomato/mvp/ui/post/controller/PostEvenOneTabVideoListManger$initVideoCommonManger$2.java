package com.one.tomato.mvp.ui.post.controller;

import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.ui.post.impl.NewPostItemOnClickCallBack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PostEvenOneTabVideoListManger.kt */
/* loaded from: classes3.dex */
public final class PostEvenOneTabVideoListManger$initVideoCommonManger$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PostEvenOneTabVideoListManger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostEvenOneTabVideoListManger$initVideoCommonManger$2(PostEvenOneTabVideoListManger postEvenOneTabVideoListManger) {
        super(0);
        this.this$0 = postEvenOneTabVideoListManger;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke */
    public final void invoke2() {
        NewPostItemOnClickCallBack newPostItemOnClickCallBack;
        PostList postList;
        newPostItemOnClickCallBack = this.this$0.newPostItemCallBack;
        if (newPostItemOnClickCallBack != null) {
            postList = this.this$0.postList;
            newPostItemOnClickCallBack.callVideoDialog(postList);
        }
    }
}
