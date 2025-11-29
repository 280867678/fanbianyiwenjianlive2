package com.seven.movie.lvideo.app.service;

import android.app.Activity;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.SharePostService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "发帖子分享", path = RouterHub.LittleVideoComponent.LVIDEO_SHARE_POST)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\"\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/lvideo/app/service/SharePostServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/lvideo/service/SharePostService;", "()V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "SendPost", "", "movieId", "", "videoType", "sharePost", "title", "", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public final class SharePostServiceImpl extends HBizService implements SharePostService {
    @NotNull
    private final Lazy mPopupWindowService$delegate;

    @NotNull
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    public SharePostServiceImpl() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(SharePostServiceImpl$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy;
    }

    @Override // com.seven.movie.commonservice.lvideo.service.SharePostService
    public void sharePost(int i, int i2, @Nullable String str) {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (!sessionManager.isSVIPUP()) {
            PopupWindowService mPopupWindowService = getMPopupWindowService();
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            mPopupWindowService.centerPopupChoose(appManager.getTopActivity(), "成为【超级VIP】即可发布帖子", "去购买", SharePostServiceImpl$sharePost$1.INSTANCE, "取消", null);
            return;
        }
        AppManager appManager2 = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
        Activity topActivity = appManager2.getTopActivity();
        if (topActivity != null) {
            getMPopupWindowService().sharePostView(topActivity, i2, i, str);
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.SharePostService
    public void SendPost(int i, int i2) {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (!sessionManager.isSVIPUP()) {
            PopupWindowService mPopupWindowService = getMPopupWindowService();
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            mPopupWindowService.centerPopupChoose(appManager.getTopActivity(), "成为【超级VIP】即可发布帖子", "去购买", SharePostServiceImpl$SendPost$1.INSTANCE, "取消", null);
            return;
        }
        AppManager appManager2 = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
        Activity topActivity = appManager2.getTopActivity();
        if (topActivity != null) {
            getMPopupWindowService().sharePostView(topActivity, i2, i, "");
        }
    }
}
