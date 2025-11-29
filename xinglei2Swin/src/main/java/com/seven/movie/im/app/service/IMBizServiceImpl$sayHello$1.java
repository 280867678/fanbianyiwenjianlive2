package com.seven.movie.im.app.service;

import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/im/app/service/IMBizServiceImpl$sayHello$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class IMBizServiceImpl$sayHello$1 implements NetModelCallback<List<ChatInfo>> {
    final /* synthetic */ IMBizServiceImpl this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    IMBizServiceImpl$sayHello$1(IMBizServiceImpl iMBizServiceImpl) {
        this.this$0 = iMBizServiceImpl;
    }

    public void onSuccess(@Nullable List<ChatInfo> list) {
        Object obj;
        PopupWindowService access$getMPopupWindowService$p;
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                if (obj == null) {
                    access$getMPopupWindowService$p = this.this$0.mPopupWindowService;
                    if (access$getMPopupWindowService$p != null) {
                        AppManager appManager = AppManager.getAppManager();
                        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                        access$getMPopupWindowService$p.chatHelloView(appManager.getTopActivity(), list);
                    }
                }
            }
        }
        obj = 1;
        if (obj == null) {
            access$getMPopupWindowService$p = this.this$0.mPopupWindowService;
            if (access$getMPopupWindowService$p != null) {
                AppManager appManager2 = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
                access$getMPopupWindowService$p.chatHelloView(appManager2.getTopActivity(), list);
            }
        }
    }
}
