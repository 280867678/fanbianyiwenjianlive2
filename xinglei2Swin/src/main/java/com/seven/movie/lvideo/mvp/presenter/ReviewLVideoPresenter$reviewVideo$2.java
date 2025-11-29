package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$View;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/seven/movie/lvideo/mvp/presenter/ReviewLVideoPresenter$reviewVideo$2", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "(Ljava/lang/Boolean;)V", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ReviewLVideoPresenter$reviewVideo$2 implements NetModelCallback<Boolean> {
    final /* synthetic */ ReviewLVideoPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ReviewLVideoPresenter$reviewVideo$2(ReviewLVideoPresenter reviewLVideoPresenter) {
        this.this$0 = reviewLVideoPresenter;
    }

    public void onSuccess(@Nullable Boolean bool) {
        ((ReviewLVideoContract$View) this.this$0.mRootView).showMessage("审核成功");
        ((ReviewLVideoContract$View) this.this$0.mRootView).releasePlayer();
        this.this$0.queryReviewVideo();
    }

    public void onFail(@Nullable String str) {
        ((ReviewLVideoContract$View) this.this$0.mRootView).releasePlayer();
        ((ReviewLVideoContract$View) this.this$0.mRootView).showErrorView();
    }
}
