package com.one.tomato.mvp.ui.post.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.one.tomato.entity.PostList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NewPostTabListAdapter.kt */
/* loaded from: classes3.dex */
final class NewPostTabListAdapter$onRecyclerItemChildClick$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BaseQuickAdapter $adapter;
    final /* synthetic */ int $position;
    final /* synthetic */ PostList $postList;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPostTabListAdapter$onRecyclerItemChildClick$1(PostList postList, BaseQuickAdapter baseQuickAdapter, int i) {
        super(0);
        this.$postList = postList;
        this.$adapter = baseQuickAdapter;
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        PostList postList = this.$postList;
        Intrinsics.checkExpressionValueIsNotNull(postList, "postList");
        postList.setAlreadyPaid(true);
        BaseQuickAdapter baseQuickAdapter = this.$adapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.notifyItemChanged(this.$position);
        }
    }
}
