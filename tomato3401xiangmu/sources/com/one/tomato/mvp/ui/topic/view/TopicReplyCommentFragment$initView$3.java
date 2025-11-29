package com.one.tomato.mvp.ui.topic.view;

import android.widget.TextView;
import com.one.tomato.entity.VideoCommentList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TopicReplyCommentFragment.kt */
/* loaded from: classes3.dex */
public final class TopicReplyCommentFragment$initView$3 extends Lambda implements Function2<VideoCommentList, TextView, Unit> {
    final /* synthetic */ TopicReplyCommentFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicReplyCommentFragment$initView$3(TopicReplyCommentFragment topicReplyCommentFragment) {
        super(2);
        this.this$0 = topicReplyCommentFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(VideoCommentList videoCommentList, TextView textView) {
        invoke2(videoCommentList, textView);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke */
    public final void invoke2(VideoCommentList videoCommentList, TextView textView) {
        this.this$0.setReply(videoCommentList, textView);
    }
}
