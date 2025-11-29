package com.seven.movie.comment.view;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class VideoCommentView$initLoadingStatusViewIfNeed$1 implements Runnable {
    final /* synthetic */ VideoCommentView this$0;

    VideoCommentView$initLoadingStatusViewIfNeed$1(VideoCommentView videoCommentView) {
        this.this$0 = videoCommentView;
    }

    public final void run() {
        VideoCommentView.access$onLoadRetry(this.this$0);
    }
}
