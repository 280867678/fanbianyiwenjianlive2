package com.seven.movie.im.mvp.presenter;

import com.seven.movie.common.helper.HEditHelper$IEditListener;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0018\u00010\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/im/mvp/presenter/ChatListPresenterNew$initEditHelper$1", "Lcom/seven/movie/common/helper/HEditHelper$IEditListener;", "deleteAll", "", "list", "", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", "refresh", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListPresenterNew$initEditHelper$1 implements HEditHelper$IEditListener {
    final /* synthetic */ ChatListPresenterNew this$0;

    ChatListPresenterNew$initEditHelper$1(ChatListPresenterNew chatListPresenterNew) {
        this.this$0 = chatListPresenterNew;
    }

    public void deleteAll(@Nullable List<? extends HEditBean<?>> list) {
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            List arrayList = new ArrayList();
            List arrayList2 = new ArrayList();
            int size = list.size();
            while (true) {
                size--;
                if (size >= 0) {
                    Object data = ((HEditBean) list.get(size)).getData();
                    if (data != null) {
                        ChatInfo chatInfo = (ChatInfo) data;
                        Object obj = null;
                        arrayList.add(chatInfo != null ? chatInfo.getChatId() : null);
                        if (chatInfo != null) {
                            obj = Integer.valueOf(chatInfo.getOtherUid());
                        }
                        arrayList2.add(obj);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.im.bean.ChatInfo");
                    }
                }
                this.this$0.deleteChatSession(arrayList, arrayList2);
                return;
            }
        }
    }

    public void refresh() {
        this.this$0.mAdapter.notifyDataSetChanged();
    }
}
