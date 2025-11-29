package com.seven.movie.ad.app.service;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class NoticeMessageBizServiceImpl$handlerNoticeMsg$1 implements Runnable {
    final /* synthetic */ NoticeMessageBizServiceImpl this$0;

    NoticeMessageBizServiceImpl$handlerNoticeMsg$1(NoticeMessageBizServiceImpl noticeMessageBizServiceImpl) {
        this.this$0 = noticeMessageBizServiceImpl;
    }

    public final void run() {
        this.this$0.popNoticeMsg();
    }
}
