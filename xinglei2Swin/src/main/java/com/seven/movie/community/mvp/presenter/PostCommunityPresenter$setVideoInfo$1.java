package com.seven.movie.community.mvp.presenter;

import com.ffmpeg.util.entity.VideoInfo;
import com.seven.movie.commonservice.community.bean.PostContent;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "Lcom/ffmpeg/util/entity/VideoInfo;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 4, 0})
final class PostCommunityPresenter$setVideoInfo$1<T> implements ObservableOnSubscribe<VideoInfo> {
    final /* synthetic */ PostContent $postContent;
    final /* synthetic */ PostCommunityPresenter this$0;

    PostCommunityPresenter$setVideoInfo$1(PostCommunityPresenter postCommunityPresenter, PostContent postContent) {
        this.this$0 = postCommunityPresenter;
        this.$postContent = postContent;
    }

    public final void subscribe(@NotNull ObservableEmitter<VideoInfo> observableEmitter) {
        Intrinsics.checkNotNullParameter(observableEmitter, "it");
        this.this$0.getVideoInfo(this.$postContent.getVodPath(), observableEmitter);
    }
}
