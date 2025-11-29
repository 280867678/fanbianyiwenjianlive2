package com.seven.movie.community.mvp.ui.fragment;

import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.im.service.IMBizService;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onClick"}, k = 3, mv = {1, 4, 0})
final class CommunityFragment$showNoticePop$sayHelloListener$1 implements NormalListener {
    final /* synthetic */ ObjectRef $mIMBizService;

    CommunityFragment$showNoticePop$sayHelloListener$1(ObjectRef objectRef) {
        this.$mIMBizService = objectRef;
    }

    public final void onClick() {
        ((IMBizService) this.$mIMBizService.element).sayHello();
    }
}
