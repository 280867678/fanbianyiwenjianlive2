package com.one.tomato.mvp.ui.post.view;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.one.tomato.dialog.ReviewPostChooseDialog;
import com.one.tomato.entity.PostList;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StartReviewPostActivity.kt */
/* loaded from: classes3.dex */
public final class StartReviewPostActivity$initView$1 implements View.OnClickListener {
    final /* synthetic */ StartReviewPostActivity this$0;

    public StartReviewPostActivity$initView$1(StartReviewPostActivity startReviewPostActivity) {
        this.this$0 = startReviewPostActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        int i2;
        arrayList = this.this$0.originData;
        int size = arrayList.size();
        i = this.this$0.currentIndex;
        if (size > i) {
            Context mContext = this.this$0.getMContext();
            if (mContext != null) {
                arrayList2 = this.this$0.originData;
                i2 = this.this$0.currentIndex;
                new ReviewPostChooseDialog(mContext, (PostList) arrayList2.get(i2)).addCallBackReviewCom(new AnonymousClass1());
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StartReviewPostActivity.kt */
    /* renamed from: com.one.tomato.mvp.ui.post.view.StartReviewPostActivity$initView$1$1 */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1() {
            super(0);
            StartReviewPostActivity$initView$1.this = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: invoke */
        public final void invoke2() {
            RecyclerView recyclerView;
            recyclerView = StartReviewPostActivity$initView$1.this.this$0.getRecyclerView();
            if (recyclerView != null) {
                recyclerView.post(new Runnable() { // from class: com.one.tomato.mvp.ui.post.view.StartReviewPostActivity.initView.1.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        StartReviewPostActivity$initView$1.this.this$0.nextPost();
                    }
                });
            }
        }
    }
}
