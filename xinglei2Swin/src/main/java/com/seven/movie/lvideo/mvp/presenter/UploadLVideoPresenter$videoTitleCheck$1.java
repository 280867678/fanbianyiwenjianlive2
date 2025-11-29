package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/lvideo/mvp/presenter/UploadLVideoPresenter$videoTitleCheck$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Ljava/lang/Object;", "onFail", "", "code", "", "onSuccess", "data", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadLVideoPresenter$videoTitleCheck$1 implements NetModelCallback<Object> {
    final /* synthetic */ String $videoUrl;
    final /* synthetic */ UploadLVideoPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    UploadLVideoPresenter$videoTitleCheck$1(UploadLVideoPresenter uploadLVideoPresenter, String str) {
        this.this$0 = uploadLVideoPresenter;
        this.$videoUrl = str;
    }

    public void onSuccess(@Nullable Object obj) {
        UploadLVideoPresenter.access$savePic(this.this$0, this.$videoUrl);
        this.this$0.setVideoInfo(this.$videoUrl);
    }

    public void onFail(@Nullable String str) {
        UploadLVideoPresenter.access$getMRootView$p(this.this$0).setSubmitEnable(true);
        UploadLVideoPresenter.access$getMRootView$p(this.this$0).hiddenLoading();
    }
}
