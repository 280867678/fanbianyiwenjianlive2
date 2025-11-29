package com.one.tomato.mvp.ui.post.controller;

import android.graphics.Rect;
import com.one.tomato.mvp.ui.post.item.PostVideoLookPayItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PostEvenOneTabVideoListManger.kt */
/* loaded from: classes3.dex */
public final class PostEvenOneTabVideoListManger$callBack$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PostEvenOneTabVideoListManger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostEvenOneTabVideoListManger$callBack$1(PostEvenOneTabVideoListManger postEvenOneTabVideoListManger) {
        super(0);
        this.this$0 = postEvenOneTabVideoListManger;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
        r0 = r4.this$0.controller;
     */
    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void invoke2() {
        PostVideoLookPayItem postVideoLookPayItem;
        NewPostVideoController newPostVideoController;
        NewPostVideoController newPostVideoController2;
        PostVideoLookPayItem postVideoLookPayItem2;
        try {
            postVideoLookPayItem = this.this$0.postVideoLookPayItem;
            if (!(postVideoLookPayItem == null || newPostVideoController2 == null)) {
                postVideoLookPayItem2 = this.this$0.postVideoLookPayItem;
                newPostVideoController2.removeView(postVideoLookPayItem2);
            }
            newPostVideoController = this.this$0.controller;
            if (newPostVideoController != null) {
                newPostVideoController.postDelayed(new Runnable() { // from class: com.one.tomato.mvp.ui.post.controller.PostEvenOneTabVideoListManger$callBack$1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        NewPostVideoController newPostVideoController3;
                        NewPostVideoController newPostVideoController4;
                        newPostVideoController3 = PostEvenOneTabVideoListManger$callBack$1.this.this$0.controller;
                        Boolean bool = null;
                        Boolean valueOf = newPostVideoController3 != null ? Boolean.valueOf(newPostVideoController3.isShown()) : null;
                        Rect rect = new Rect();
                        newPostVideoController4 = PostEvenOneTabVideoListManger$callBack$1.this.this$0.controller;
                        if (newPostVideoController4 != null) {
                            bool = Boolean.valueOf(newPostVideoController4.getGlobalVisibleRect(rect));
                        }
                        if (Intrinsics.areEqual(valueOf, true) && Intrinsics.areEqual(bool, true)) {
                            PostEvenOneTabVideoListManger$callBack$1.this.this$0.isVideoResume = true;
                            PostEvenOneTabVideoListManger$callBack$1.this.this$0.resumeVideo();
                        }
                    }
                }, 500L);
            }
        } catch (Exception unused) {
        }
    }
}
