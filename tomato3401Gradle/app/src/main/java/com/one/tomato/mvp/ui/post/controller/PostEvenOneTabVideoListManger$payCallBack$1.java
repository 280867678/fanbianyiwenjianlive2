package com.one.tomato.mvp.ui.post.controller;

import android.graphics.Rect;
import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.ui.post.impl.NewPostItemOnClickCallBack;
import com.one.tomato.mvp.ui.post.item.PostVideoLookPayItem;
import com.one.tomato.mvp.ui.up.PostRewardPayUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PostEvenOneTabVideoListManger.kt */
/* loaded from: classes3.dex */
public final class PostEvenOneTabVideoListManger$payCallBack$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PostEvenOneTabVideoListManger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostEvenOneTabVideoListManger$payCallBack$1(PostEvenOneTabVideoListManger postEvenOneTabVideoListManger) {
        super(0);
        this.this$0 = postEvenOneTabVideoListManger;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
        r0 = r4.this$0.controller;
     */
    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void invoke2() {
        PostList postList;
        PostList postList2;
        NewPostItemOnClickCallBack newPostItemOnClickCallBack;
        PostVideoLookPayItem postVideoLookPayItem;
        NewPostVideoController newPostVideoController;
        NewPostVideoController newPostVideoController2;
        PostVideoLookPayItem postVideoLookPayItem2;
        PostList postList3;
        try {
            postList = this.this$0.postList;
            if (postList != null) {
                postList.setAlreadyPaid(true);
            }
            PostRewardPayUtils postRewardPayUtils = PostRewardPayUtils.INSTANCE;
            postList2 = this.this$0.postList;
            if (postList2 != null) {
                postRewardPayUtils.setPayPost(postList2.getId());
                newPostItemOnClickCallBack = this.this$0.newPostItemCallBack;
                if (newPostItemOnClickCallBack != null) {
                    postList3 = this.this$0.postList;
                    newPostItemOnClickCallBack.itemPostPayComplete(postList3);
                }
                postVideoLookPayItem = this.this$0.showRewardVideoView;
                if (!(postVideoLookPayItem == null || newPostVideoController2 == null)) {
                    postVideoLookPayItem2 = this.this$0.showRewardVideoView;
                    newPostVideoController2.removeView(postVideoLookPayItem2);
                }
                newPostVideoController = this.this$0.controller;
                if (newPostVideoController != null) {
                    newPostVideoController.postDelayed(new Runnable() { // from class: com.one.tomato.mvp.ui.post.controller.PostEvenOneTabVideoListManger$payCallBack$1.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            NewPostVideoController newPostVideoController3;
                            NewPostVideoController newPostVideoController4;
                            newPostVideoController3 = PostEvenOneTabVideoListManger$payCallBack$1.this.this$0.controller;
                            Boolean bool = null;
                            Boolean valueOf = newPostVideoController3 != null ? Boolean.valueOf(newPostVideoController3.isShown()) : null;
                            Rect rect = new Rect();
                            newPostVideoController4 = PostEvenOneTabVideoListManger$payCallBack$1.this.this$0.controller;
                            if (newPostVideoController4 != null) {
                                bool = Boolean.valueOf(newPostVideoController4.getGlobalVisibleRect(rect));
                            }
                            if (Intrinsics.areEqual(valueOf, true) && Intrinsics.areEqual(bool, true)) {
                                PostEvenOneTabVideoListManger$payCallBack$1.this.this$0.isVideoResume = true;
                                PostEvenOneTabVideoListManger$payCallBack$1.this.this$0.resumeVideo();
                            }
                        }
                    }, 500L);
                    return;
                }
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        } catch (Exception unused) {
        }
    }
}
