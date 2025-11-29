package com.seven.movie.lvideo.app.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.SharePostService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\"\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/seven/movie/lvideo/app/service/SharePostServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/lvideo/service/SharePostService;", "()V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "SendPost", "", "movieId", "", "videoType", "sharePost", "title", "", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(name = "发帖子分享", path = "/lvideo/service/SharePostServiceImpl")
public final class SharePostServiceImpl extends HBizService implements SharePostService {
    @NotNull
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(SharePostServiceImpl$mPopupWindowService$2.INSTANCE);

    @NotNull
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    public void sharePost(int i, int i2, @Nullable String str) {
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        String str2 = "AppManager.getAppManager()";
        if (iSessionUser.isSVIPUP()) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, str2);
            Context topActivity = appManager.getTopActivity();
            if (topActivity != null) {
                getMPopupWindowService().sharePostView(topActivity, i2, i, str);
            }
            return;
        }
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        i = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(i, str2);
        mPopupWindowService.centerPopupChoose(i.getTopActivity(), "成为【超级VIP】即可发布帖子", "去购买", SharePostServiceImpl$sharePost$1.INSTANCE, "取消", null);
    }

    public void SendPost(int i, int i2) {
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        String str = "AppManager.getAppManager()";
        if (iSessionUser.isSVIPUP()) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, str);
            Context topActivity = appManager.getTopActivity();
            if (topActivity != null) {
                getMPopupWindowService().sharePostView(topActivity, i2, i, "");
            }
            return;
        }
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        i = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(i, str);
        mPopupWindowService.centerPopupChoose(i.getTopActivity(), "成为【超级VIP】即可发布帖子", "去购买", SharePostServiceImpl$SendPost$1.INSTANCE, "取消", null);
    }
}
