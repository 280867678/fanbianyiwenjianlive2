package com.seven.movie.community.mvp.presenter;

import com.ffmpeg.util.entity.VideoInfo;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.lvideo.bean.LocalVideoInfo;
import com.seven.movie.community.mvp.contract.PostCommunityContract$View;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/ffmpeg/util/entity/VideoInfo;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 4, 0})
final class PostCommunityPresenter$setVideoInfo$2<T> implements Consumer<VideoInfo> {
    final /* synthetic */ boolean $isPostContent;
    final /* synthetic */ PostContent $postContent;
    final /* synthetic */ PostCommunityPresenter this$0;

    PostCommunityPresenter$setVideoInfo$2(PostCommunityPresenter postCommunityPresenter, PostContent postContent, boolean z) {
        this.this$0 = postCommunityPresenter;
        this.$postContent = postContent;
        this.$isPostContent = z;
    }

    public final void accept(VideoInfo videoInfo) {
        ((PostCommunityContract$View) this.this$0.mRootView).hiddenLoading();
        LocalVideoInfo localVideoInfo = new LocalVideoInfo(this.$postContent.getVodPath());
        PostContent postContent = this.$postContent;
        Intrinsics.checkNotNullExpressionValue(videoInfo, "it");
        postContent.setDuration(videoInfo.getDuration());
        this.$postContent.setSize(localVideoInfo.getSize() / ((long) 1024));
        this.$postContent.setRotate(videoInfo.getRotate());
        this.$postContent.setDimension(localVideoInfo.getDimension());
        ((PostCommunityContract$View) this.this$0.mRootView).showSendPost(this.$postContent, this.$isPostContent);
    }
}
