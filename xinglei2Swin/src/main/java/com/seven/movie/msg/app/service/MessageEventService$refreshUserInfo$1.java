package com.seven.movie.msg.app.service;

import android.content.Context;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.cache.AvatarInfoCache;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.user.bean.UserInfop;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/msg/app/service/MessageEventService$refreshUserInfo$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/user/bean/UserInfop;", "onFail", "", "code", "", "onSuccess", "data", "module_msg_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MessageEventService$refreshUserInfo$1 implements NetModelCallback<UserInfop> {
    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    MessageEventService$refreshUserInfo$1() {
    }

    public void onSuccess(@Nullable UserInfop userInfop) {
        if (AvatarInfoCache.INSTANCE.isUploadAvatar()) {
            LiveBizService mLiveBizService = MessageEventService.INSTANCE.getMLiveBizService();
            if (mLiveBizService != null) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Context topActivity = appManager.getTopActivity();
                if (userInfop != null) {
                    userInfop = userInfop.getUserDetail();
                    if (userInfop != null) {
                        userInfop = userInfop.getAvatarPath();
                        mLiveBizService.onUpdateUserAvatar(topActivity, userInfop);
                    }
                }
                userInfop = null;
                mLiveBizService.onUpdateUserAvatar(topActivity, userInfop);
            }
            AvatarInfoCache.INSTANCE.setUploadAvatar(false);
        }
        MessageEventService.access$refreshMoney(MessageEventService.INSTANCE);
    }
}
