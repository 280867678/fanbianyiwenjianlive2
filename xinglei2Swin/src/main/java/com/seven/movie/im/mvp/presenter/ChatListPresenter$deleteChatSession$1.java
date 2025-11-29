package com.seven.movie.im.mvp.presenter;

import com.common.use.util.ToastUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.im.mvp.contract.ChatListContract$View;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/im/mvp/presenter/ChatListPresenter$deleteChatSession$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListPresenter$deleteChatSession$1 implements NetModelCallback<Object> {
    final /* synthetic */ ChatListPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ChatListPresenter$deleteChatSession$1(ChatListPresenter chatListPresenter) {
        this.this$0 = chatListPresenter;
    }

    public void onSuccess(@Nullable Object obj) {
        ToastUtils.showShort("删除成功");
        this.this$0.loadFirstData();
        ((ChatListContract$View) this.this$0.mRootView).showDeleteSuccess();
        ((ChatListContract$View) this.this$0.mRootView).hiddenLoading();
    }

    public void onFail(@Nullable String str) {
        ((ChatListContract$View) this.this$0.mRootView).hiddenLoading();
    }
}
