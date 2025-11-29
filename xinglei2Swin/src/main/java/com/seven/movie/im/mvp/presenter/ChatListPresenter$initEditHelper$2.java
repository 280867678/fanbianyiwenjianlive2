package com.seven.movie.im.mvp.presenter;

import com.seven.movie.common.helper.HEditHelper$IOnItemClick;
import com.seven.movie.im.mvp.contract.ChatListContract$View;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class ChatListPresenter$initEditHelper$2 implements HEditHelper$IOnItemClick {
    final /* synthetic */ ChatListPresenter this$0;

    ChatListPresenter$initEditHelper$2(ChatListPresenter chatListPresenter) {
        this.this$0 = chatListPresenter;
    }

    public final void onItemClick() {
        ((ChatListContract$View) this.this$0.mRootView).showSelectView();
    }
}
