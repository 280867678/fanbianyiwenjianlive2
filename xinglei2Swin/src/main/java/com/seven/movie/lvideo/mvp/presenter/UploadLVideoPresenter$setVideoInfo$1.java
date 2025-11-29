package com.seven.movie.lvideo.mvp.presenter;

import com.ffmpeg.util.entity.VideoInfo;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "Lcom/ffmpeg/util/entity/VideoInfo;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 4, 0})
final class UploadLVideoPresenter$setVideoInfo$1<T> implements ObservableOnSubscribe<VideoInfo> {
    final /* synthetic */ String $moviePath;
    final /* synthetic */ UploadLVideoPresenter this$0;

    UploadLVideoPresenter$setVideoInfo$1(UploadLVideoPresenter uploadLVideoPresenter, String str) {
        this.this$0 = uploadLVideoPresenter;
        this.$moviePath = str;
    }

    public final void subscribe(@NotNull ObservableEmitter<VideoInfo> observableEmitter) {
        Intrinsics.checkNotNullParameter(observableEmitter, "it");
        UploadLVideoPresenter.access$getVideoInfo(this.this$0, this.$moviePath, observableEmitter);
    }
}
