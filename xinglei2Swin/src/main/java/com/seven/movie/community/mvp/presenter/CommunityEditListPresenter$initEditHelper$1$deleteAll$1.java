package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import java.util.List;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onConfirm"}, k = 3, mv = {1, 4, 0})
final class CommunityEditListPresenter$initEditHelper$1$deleteAll$1 implements OnConfirm {
    final /* synthetic */ List $ids;
    final /* synthetic */ CommunityEditListPresenter$initEditHelper$1 this$0;

    CommunityEditListPresenter$initEditHelper$1$deleteAll$1(CommunityEditListPresenter$initEditHelper$1 communityEditListPresenter$initEditHelper$1, List list) {
        this.this$0 = communityEditListPresenter$initEditHelper$1;
        this.$ids = list;
    }

    public final void onConfirm() {
        this.this$0.this$0.deleteVideo(this.$ids);
    }
}
