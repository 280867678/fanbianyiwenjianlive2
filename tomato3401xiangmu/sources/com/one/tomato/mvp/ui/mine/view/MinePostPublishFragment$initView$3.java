package com.one.tomato.mvp.ui.mine.view;

import com.one.tomato.entity.PostList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MinePostPublishFragment.kt */
/* loaded from: classes3.dex */
public final class MinePostPublishFragment$initView$3 extends Lambda implements Function1<PostList, Unit> {
    final /* synthetic */ MinePostPublishFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinePostPublishFragment$initView$3(MinePostPublishFragment minePostPublishFragment) {
        super(1);
        this.this$0 = minePostPublishFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PostList postList) {
        invoke2(postList);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke */
    public final void invoke2(PostList it2) {
        Intrinsics.checkParameterIsNotNull(it2, "it");
        this.this$0.selectTextNum();
    }
}
