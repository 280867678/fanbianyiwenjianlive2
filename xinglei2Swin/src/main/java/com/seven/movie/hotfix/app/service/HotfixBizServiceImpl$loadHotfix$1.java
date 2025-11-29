package com.seven.movie.hotfix.app.service;

import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/hotfix/app/service/HotfixBizServiceImpl$loadHotfix$1", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "onError", "", "onSuccess", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HotfixBizServiceImpl$loadHotfix$1 implements BizCallback<Object> {
    public /* synthetic */ void onError(int i) {
        -CC.$default$onError(this, i);
    }

    public /* synthetic */ void onError(String str) {
        -CC.$default$onError(this, str);
    }

    public /* synthetic */ void onProgress() {
        -CC.$default$onProgress(this);
    }

    public /* synthetic */ void onSuccess(T t) {
        -CC.$default$onSuccess(this, t);
    }

    HotfixBizServiceImpl$loadHotfix$1() {
    }

    public void onSuccess() {
        -CC.$default$onSuccess(this);
        NoticePopManager instance = NoticePopManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "NoticePopManager.getInstance()");
        boolean empty = instance.getSessionNoticeStack().empty();
        String str = NoticePopManager.NOTICE_POP_HOTFIX;
        if (empty) {
            NoticePopManager.getInstance().pushHeader(str);
            instance = NoticePopManager.getInstance();
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            instance.nextPop(appManager.getTopActivity());
            return;
        }
        NoticePopManager.getInstance().pushHeader(str);
    }

    public void onError() {
        -CC.$default$onError(this);
    }
}
