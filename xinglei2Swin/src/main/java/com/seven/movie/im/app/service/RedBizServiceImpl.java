package com.seven.movie.im.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.common.Transformer;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.im.service.IMModelService;
import com.seven.movie.commonservice.im.service.RedBizService;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\u0018\u0010\u0018\u001a\u00020\u00152\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/seven/movie/im/app/service/RedBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/im/service/RedBizService;", "()V", "mIMModelService", "Lcom/seven/movie/commonservice/im/service/IMModelService;", "getMIMModelService", "()Lcom/seven/movie/commonservice/im/service/IMModelService;", "mIMModelService$delegate", "Lkotlin/Lazy;", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "getMWalletModelService", "()Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "mWalletModelService$delegate", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "refreshChatRedPoint", "", "refreshFeedbackRedPoint", "refreshMessageRedPoint", "refreshMoney", "netModelCallback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/wallet/bean/FindMyWalletp;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/chat/service/RedBizServelImpl")
public final class RedBizServiceImpl extends HBizService implements RedBizService {
    private final Lazy mIMModelService$delegate = LazyKt.lazy(RedBizServiceImpl$mIMModelService$2.INSTANCE);
    private final Lazy mWalletModelService$delegate = LazyKt.lazy(RedBizServiceImpl$mWalletModelService$2.INSTANCE);
    private final Lazy userModelService$delegate = LazyKt.lazy(RedBizServiceImpl$userModelService$2.INSTANCE);

    private final IMModelService getMIMModelService() {
        return (IMModelService) this.mIMModelService$delegate.getValue();
    }

    private final WalletModelService getMWalletModelService() {
        return (WalletModelService) this.mWalletModelService$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    public void refreshChatRedPoint() {
        BadgeManager badgeManager = (BadgeManager) Singleton.getSingleton(BadgeManager.class);
        if (badgeManager != null) {
            badgeManager.removeGroup(7);
        }
        IMModelService mIMModelService = getMIMModelService();
        if (mIMModelService != null) {
            mIMModelService.hasNoReadMsg(false, new RedBizServiceImpl$refreshChatRedPoint$1());
        }
        mIMModelService = getMIMModelService();
        if (mIMModelService != null) {
            mIMModelService.hasNoReadMsg(true, new RedBizServiceImpl$refreshChatRedPoint$2());
        }
    }

    public void refreshFeedbackRedPoint() {
        UserModelService userModelService = getUserModelService();
        if (userModelService != null) {
            userModelService.workOrderMsgCount(Transformer.getInstance().composeNoLoading(), new RedBizServiceImpl$refreshFeedbackRedPoint$1());
        }
    }

    public void refreshMessageRedPoint() {
        UserModelService userModelService = getUserModelService();
        if (userModelService != null) {
            userModelService.queryUserMessageHome(Transformer.getInstance().composeNoLoading(), new RedBizServiceImpl$refreshMessageRedPoint$1());
        }
    }

    public void refreshMoney(@Nullable NetModelCallback<FindMyWalletp> netModelCallback) {
        getMWalletModelService().findMyWallet(Transformer.getInstance().composeNoLoading(), new RedBizServiceImpl$refreshMoney$1(netModelCallback));
    }
}
