package com.seven.movie.im.mvp.presenter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.im.mvp.contract.ChatListContract$View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/im/mvp/presenter/ChatListPresenterNew$deleteChatSession$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListPresenterNew$deleteChatSession$1 implements NetModelCallback<Object> {
    final /* synthetic */ List $chatIds;
    final /* synthetic */ List $otherIds;
    final /* synthetic */ ChatListPresenterNew this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ChatListPresenterNew$deleteChatSession$1(ChatListPresenterNew chatListPresenterNew, List list, List list2) {
        this.this$0 = chatListPresenterNew;
        this.$chatIds = list;
        this.$otherIds = list2;
    }

    public void onSuccess(@Nullable Object obj) {
        ToastUtils.showShort("删除成功");
        Object<HEditBean> arrayList = new ArrayList();
        BaseQuickAdapter access$getMAdapter$p = this.this$0.mAdapter;
        Integer num = null;
        Object data = access$getMAdapter$p != null ? access$getMAdapter$p.getData() : null;
        if (data != null) {
            arrayList.addAll(TypeIntrinsics.asMutableList(data));
            List<Number> arrayList2 = new ArrayList();
            int i = 0;
            for (HEditBean hEditBean : arrayList) {
                if (this.$chatIds.contains((hEditBean != null ? (ChatInfo) hEditBean.getData() : null).getChatId())) {
                    arrayList2.add(Integer.valueOf(i));
                }
                i++;
            }
            if (arrayList2.size() > 1) {
                CollectionsKt.sortWith(arrayList2, new ChatListPresenterNew$deleteChatSession$1$onSuccess$$inlined$sortByDescending$1());
            }
            for (Number intValue : arrayList2) {
                int intValue2 = intValue.intValue();
                BaseQuickAdapter access$getMAdapter$p2 = this.this$0.mAdapter;
                if (access$getMAdapter$p2 != null) {
                    access$getMAdapter$p2.remove(intValue2);
                }
            }
            obj = this.this$0.getMChatListMgr();
            if (obj != null) {
                obj = obj.getMChatListDB();
                if (obj != null) {
                    obj.deleteChatListByChatId(this.$chatIds);
                }
            }
            this.this$0.deleteChat(this.$chatIds, this.$otherIds);
            obj = this.this$0.mAdapter;
            if (obj != null) {
                obj.notifyDataSetChanged();
            }
            ((ChatListContract$View) this.this$0.mRootView).showDeleteSuccess();
            ((ChatListContract$View) this.this$0.mRootView).hiddenLoading();
            EventBus.getDefault().post(Integer.valueOf(this.this$0.isLf()), EventBusHub.TITLE_EDIT_CHANGE);
            obj = this.this$0.mAdapter;
            if (obj != null) {
                obj = obj.getData();
                if (obj != null) {
                    num = Integer.valueOf(obj.size());
                }
            }
            if (num != null) {
                if (num.intValue() == null) {
                    ((ChatListContract$View) this.this$0.mRootView).showEmptyView();
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.common.mvp.model.entity.HEditBean<com.seven.movie.commonservice.im.bean.ChatInfo>>");
    }

    public void onFail(@Nullable String str) {
        ((ChatListContract$View) this.this$0.mRootView).hiddenLoading();
    }
}
