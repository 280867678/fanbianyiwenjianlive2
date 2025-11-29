package com.seven.movie.im.mvp.presenter;

import com.seven.movie.common.helper.HEditHelper$IOnItemClick;
import com.seven.movie.im.mvp.contract.ChatListContract$View;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class ChatListPresenterNew$initEditHelper$2 implements HEditHelper$IOnItemClick {
    final /* synthetic */ ChatListPresenterNew this$0;

    ChatListPresenterNew$initEditHelper$2(ChatListPresenterNew chatListPresenterNew) {
        this.this$0 = chatListPresenterNew;
    }

    public final void onItemClick() {
        ((ChatListContract$View) this.this$0.mRootView).showSelectView();
    }
}
