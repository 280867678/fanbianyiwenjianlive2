package com.seven.movie.community.mvp.presenter;

import com.ffmpeg.util.ConcatVideoListener;
import com.ffmpeg.util.ConcatVideoListener.-CC;
import com.ffmpeg.util.entity.VideoInfo;
import com.seven.movie.community.mvp.contract.PostCommunityContract$View;
import io.reactivex.Emitter;
import io.reactivex.ObservableEmitter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"com/seven/movie/community/mvp/presenter/PostCommunityPresenter$getVideoInfo$1", "Lcom/ffmpeg/util/ConcatVideoListener;", "onError", "", "p0", "", "onInfo", "videoInfo", "Lcom/ffmpeg/util/entity/VideoInfo;", "onSuccess", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostCommunityPresenter$getVideoInfo$1 implements ConcatVideoListener {
    final /* synthetic */ ObservableEmitter $emitter;
    final /* synthetic */ PostCommunityPresenter this$0;

    public /* synthetic */ void onProgress(int i) {
        -CC.$default$onProgress(this, i);
    }

    PostCommunityPresenter$getVideoInfo$1(PostCommunityPresenter postCommunityPresenter, ObservableEmitter observableEmitter) {
        this.this$0 = postCommunityPresenter;
        this.$emitter = observableEmitter;
    }

    public void onSuccess(@Nullable String str) {
        this.$emitter.onComplete();
    }

    public void onError(int i) {
        this.$emitter.onError(new Throwable());
        ((PostCommunityContract$View) this.this$0.mRootView).showMessage("获取视频信息错误");
        ((PostCommunityContract$View) this.this$0.mRootView).hiddenLoading();
    }

    public void onInfo(@Nullable VideoInfo videoInfo) {
        Emitter emitter = this.$emitter;
        Intrinsics.checkNotNull(videoInfo);
        emitter.onNext(videoInfo);
    }
}
