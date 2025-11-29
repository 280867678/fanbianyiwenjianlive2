package com.one.tomato.mvp.ui.topic.view;

import com.one.tomato.entity.VideoCommentList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TopicReplyCommentFragment.kt */
/* loaded from: classes3.dex */
public final class TopicReplyCommentFragment$initView$2 extends Lambda implements Function2<Integer, VideoCommentList, Unit> {
    final /* synthetic */ TopicReplyCommentFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicReplyCommentFragment$initView$2(TopicReplyCommentFragment topicReplyCommentFragment) {
        super(2);
        this.this$0 = topicReplyCommentFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, VideoCommentList videoCommentList) {
        invoke(num.intValue(), videoCommentList);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, VideoCommentList videoCommentList) {
        this.this$0.onItemContentClick(i, videoCommentList);
    }
}
