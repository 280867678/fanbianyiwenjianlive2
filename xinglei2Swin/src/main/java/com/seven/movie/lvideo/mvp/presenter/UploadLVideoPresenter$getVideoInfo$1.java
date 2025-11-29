package com.seven.movie.lvideo.mvp.presenter;

import com.ffmpeg.util.ConcatVideoListener;
import com.ffmpeg.util.ConcatVideoListener.-CC;
import com.ffmpeg.util.entity.VideoInfo;
import com.seven.movie.commonservice.lvideo.bean.TranscodeBean;
import io.reactivex.Emitter;
import io.reactivex.ObservableEmitter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"com/seven/movie/lvideo/mvp/presenter/UploadLVideoPresenter$getVideoInfo$1", "Lcom/ffmpeg/util/ConcatVideoListener;", "onError", "", "p0", "", "onInfo", "videoInfo", "Lcom/ffmpeg/util/entity/VideoInfo;", "onSuccess", "", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadLVideoPresenter$getVideoInfo$1 implements ConcatVideoListener {
    final /* synthetic */ ObservableEmitter $emitter;
    final /* synthetic */ UploadLVideoPresenter this$0;

    public /* synthetic */ void onProgress(int i) {
        -CC.$default$onProgress(this, i);
    }

    UploadLVideoPresenter$getVideoInfo$1(UploadLVideoPresenter uploadLVideoPresenter, ObservableEmitter observableEmitter) {
        this.this$0 = uploadLVideoPresenter;
        this.$emitter = observableEmitter;
    }

    public void onSuccess(@Nullable String str) {
        this.$emitter.onComplete();
    }

    public void onError(int i) {
        this.$emitter.onError(new Throwable());
        UploadLVideoPresenter.access$getMRootView$p(this.this$0).showMessage("获取视频信息错误");
    }

    public void onInfo(@Nullable VideoInfo videoInfo) {
        Object obj = null;
        if ((videoInfo != null ? Integer.valueOf(videoInfo.getRotate()) : null) != null) {
            UploadLVideoPresenter.access$getTranscodeBean$p(this.this$0).setRotate(videoInfo.getRotate());
        }
        TranscodeBean access$getTranscodeBean$p = UploadLVideoPresenter.access$getTranscodeBean$p(this.this$0);
        if (videoInfo != null) {
            CharSequence codec = videoInfo.getCodec();
            if (codec != null) {
                if (codec != null) {
                    String obj2 = StringsKt.trim(codec).toString();
                    if (obj2 != null) {
                        if (obj2 != null) {
                            obj = obj2.toLowerCase();
                            Intrinsics.checkNotNullExpressionValue(obj, "(this as java.lang.String).toLowerCase()");
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        }
        access$getTranscodeBean$p.setTranscode(Intrinsics.areEqual("h264", obj) ^ 1);
        Emitter emitter = this.$emitter;
        Intrinsics.checkNotNull(videoInfo);
        emitter.onNext(videoInfo);
    }
}
