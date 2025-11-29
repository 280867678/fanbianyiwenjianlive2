package com.seven.movie.p084im.app.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.commonservice.p071im.service.IMBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.p084im.mvp.model.p086db.service.IMService;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.ChatComponent.CHAT_BIZ_SERVICE)
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m231d2 = {"Lcom/seven/movie/im/app/service/IMBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/im/service/IMBizService;", "()V", "mIMModelService", "Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "cleanIMCache", "", "init", "context", "Landroid/content/Context;", "sayHello", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.app.service.IMBizServiceImpl */
/* loaded from: classes13.dex */
public final class IMBizServiceImpl extends HBizService implements IMBizService {
    private IMModelServiceImpl mIMModelService = new IMModelServiceImpl();
    private PopupWindowService mPopupWindowService;

    @Override // com.seven.movie.commonservice.common.HBizService, com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
        super.init(context);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    }

    @Override // com.seven.movie.commonservice.p071im.service.IMBizService
    public void sayHello() {
        this.mIMModelService.recommendChatInfoList(new NetModelCallback<List<ChatInfo>>() { // from class: com.seven.movie.im.app.service.IMBizServiceImpl$sayHello$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
            }

            /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
                r0 = r3.this$0.mPopupWindowService;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onSuccess(@org.jetbrains.annotations.Nullable java.util.List<com.seven.movie.commonservice.p071im.bean.ChatInfo> r4) {
                /*
                    r3 = this;
                    if (r4 == 0) goto Lb
                    boolean r0 = r4.isEmpty()
                    if (r0 == 0) goto L9
                    goto Lb
                L9:
                    r0 = 0
                    goto Lc
                Lb:
                    r0 = 1
                Lc:
                    if (r0 != 0) goto L26
                    com.seven.movie.im.app.service.IMBizServiceImpl r0 = com.seven.movie.p084im.app.service.IMBizServiceImpl.this
                    com.seven.movie.commonservice.dialog.service.PopupWindowService r0 = com.seven.movie.p084im.app.service.IMBizServiceImpl.access$getMPopupWindowService$p(r0)
                    if (r0 == 0) goto L26
                    com.jess.arms.integration.AppManager r1 = com.jess.arms.integration.AppManager.getAppManager()
                    java.lang.String r2 = "AppManager.getAppManager()"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                    android.app.Activity r1 = r1.getTopActivity()
                    r0.chatHelloView(r1, r4)
                L26:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.p084im.app.service.IMBizServiceImpl$sayHello$1.onSuccess(java.util.List):void");
            }
        });
    }

    @Override // com.seven.movie.commonservice.p071im.service.IMBizService
    public void cleanIMCache() {
        IMService.INSTANCE.clearIMData();
    }
}
