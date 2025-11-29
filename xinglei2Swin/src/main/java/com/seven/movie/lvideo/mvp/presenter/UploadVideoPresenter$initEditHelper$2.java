package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.common.helper.HEditHelper$IOnItemClick;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class UploadVideoPresenter$initEditHelper$2 implements HEditHelper$IOnItemClick {
    final /* synthetic */ UploadVideoPresenter this$0;

    UploadVideoPresenter$initEditHelper$2(UploadVideoPresenter uploadVideoPresenter) {
        this.this$0 = uploadVideoPresenter;
    }

    public final void onItemClick() {
        UploadVideoPresenter.access$getMRootView$p(this.this$0).showItemSelectState();
    }
}
