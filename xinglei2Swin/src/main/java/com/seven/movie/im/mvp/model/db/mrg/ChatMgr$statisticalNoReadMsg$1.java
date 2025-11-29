package com.seven.movie.im.mvp.model.db.mrg;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.im.mvp.model.db.service.IMService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/im/mvp/model/db/mrg/ChatMgr$statisticalNoReadMsg$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatMgr$statisticalNoReadMsg$1 implements NetModelCallback<Object> {
    final /* synthetic */ boolean $hasRecordCount;
    final /* synthetic */ ObjectRef $noReadMsgIds;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    ChatMgr$statisticalNoReadMsg$1(boolean z, ObjectRef objectRef) {
        this.$hasRecordCount = z;
        this.$noReadMsgIds = objectRef;
    }

    public void onSuccess(@Nullable Object obj) {
        if (this.$hasRecordCount != null) {
            IMService.INSTANCE.addReadMsgCount(((List) this.$noReadMsgIds.element).size());
        }
    }
}
