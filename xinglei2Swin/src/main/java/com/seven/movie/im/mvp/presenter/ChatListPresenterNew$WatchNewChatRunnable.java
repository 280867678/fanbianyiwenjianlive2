package com.seven.movie.im.mvp.presenter;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatListPresenterNew$WatchNewChatRunnable;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/im/mvp/presenter/ChatListPresenterNew;)V", "run", "", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListPresenterNew$WatchNewChatRunnable implements Runnable {
    final /* synthetic */ ChatListPresenterNew this$0;

    public ChatListPresenterNew$WatchNewChatRunnable(ChatListPresenterNew chatListPresenterNew) {
        this.this$0 = chatListPresenterNew;
    }

    public void run() {
        this.this$0.fetchNewChat(true);
    }
}
