package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onConfirm"}, k = 3, mv = {1, 4, 0})
final class UploadVideoPresenter$initEditHelper$1$deleteAll$1 implements OnConfirm {
    final /* synthetic */ ArrayList $ids;
    final /* synthetic */ UploadVideoPresenter$initEditHelper$1 this$0;

    UploadVideoPresenter$initEditHelper$1$deleteAll$1(UploadVideoPresenter$initEditHelper$1 uploadVideoPresenter$initEditHelper$1, ArrayList arrayList) {
        this.this$0 = uploadVideoPresenter$initEditHelper$1;
        this.$ids = arrayList;
    }

    public final void onConfirm() {
        this.this$0.this$0.deleteVideo(this.$ids);
    }
}
