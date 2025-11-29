package com.seven.movie.community.mvp.presenter;

import com.seven.movie.community.mvp.contract.PostCommunityContract$View;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 4, 0})
final class PostCommunityPresenter$setVideoInfo$3<T> implements Consumer<Throwable> {
    final /* synthetic */ PostCommunityPresenter this$0;

    PostCommunityPresenter$setVideoInfo$3(PostCommunityPresenter postCommunityPresenter) {
        this.this$0 = postCommunityPresenter;
    }

    public final void accept(Throwable th) {
        ((PostCommunityContract$View) this.this$0.mRootView).hiddenLoading();
    }
}
