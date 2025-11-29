package com.seven.movie.p084im.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.common.Transformer;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p071im.service.IMModelService;
import com.seven.movie.commonservice.p071im.service.RedBizService;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.ChatComponent.RED_BIZ_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\u0018\u0010\u0018\u001a\u00020\u00152\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, m104d2 = {"Lcom/seven/movie/im/app/service/RedBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/im/service/RedBizService;", "()V", "mIMModelService", "Lcom/seven/movie/commonservice/im/service/IMModelService;", "getMIMModelService", "()Lcom/seven/movie/commonservice/im/service/IMModelService;", "mIMModelService$delegate", "Lkotlin/Lazy;", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "getMWalletModelService", "()Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "mWalletModelService$delegate", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "refreshChatRedPoint", "", "refreshFeedbackRedPoint", "refreshMessageRedPoint", "refreshMoney", "netModelCallback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/wallet/bean/FindMyWalletp;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.app.service.RedBizServiceImpl */
/* loaded from: classes13.dex */
public final class RedBizServiceImpl extends HBizService implements RedBizService {
    private final Lazy mIMModelService$delegate;
    private final Lazy mWalletModelService$delegate;
    private final Lazy userModelService$delegate;

    private final IMModelService getMIMModelService() {
        return (IMModelService) this.mIMModelService$delegate.getValue();
    }

    private final WalletModelService getMWalletModelService() {
        return (WalletModelService) this.mWalletModelService$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    public RedBizServiceImpl() {
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        lazy = LazyKt__LazyJVMKt.lazy(RedBizServiceImpl$userModelService$2.INSTANCE);
        this.userModelService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(RedBizServiceImpl$mIMModelService$2.INSTANCE);
        this.mIMModelService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(RedBizServiceImpl$mWalletModelService$2.INSTANCE);
        this.mWalletModelService$delegate = lazy3;
    }

    @Override // com.seven.movie.commonservice.p071im.service.RedBizService
    public void refreshChatRedPoint() {
        BadgeManager badgeManager = (BadgeManager) Singleton.getSingleton(BadgeManager.class);
        if (badgeManager != null) {
            badgeManager.removeGroup(7);
        }
        IMModelService mIMModelService = getMIMModelService();
        if (mIMModelService != null) {
            mIMModelService.hasNoReadMsg(false, new NetModelCallback<Integer>() { // from class: com.seven.movie.im.app.service.RedBizServiceImpl$refreshChatRedPoint$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@NotNull String code) {
                    Intrinsics.checkNotNullParameter(code, "code");
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                }
            });
        }
        IMModelService mIMModelService2 = getMIMModelService();
        if (mIMModelService2 != null) {
            mIMModelService2.hasNoReadMsg(true, new NetModelCallback<Integer>() { // from class: com.seven.movie.im.app.service.RedBizServiceImpl$refreshChatRedPoint$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@NotNull String code) {
                    Intrinsics.checkNotNullParameter(code, "code");
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.p071im.service.RedBizService
    public void refreshFeedbackRedPoint() {
        UserModelService userModelService = getUserModelService();
        if (userModelService != null) {
            userModelService.workOrderMsgCount(Transformer.getInstance().composeNoLoading(), new NetModelCallback<Integer>() { // from class: com.seven.movie.im.app.service.RedBizServiceImpl$refreshFeedbackRedPoint$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@NotNull String code) {
                    Intrinsics.checkNotNullParameter(code, "code");
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.p071im.service.RedBizService
    public void refreshMessageRedPoint() {
        UserModelService userModelService = getUserModelService();
        if (userModelService != null) {
            userModelService.queryUserMessageHome(Transformer.getInstance().composeNoLoading(), new NetModelCallback<Map<String, ? extends Integer>>() { // from class: com.seven.movie.im.app.service.RedBizServiceImpl$refreshMessageRedPoint$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@NotNull String code) {
                    Intrinsics.checkNotNullParameter(code, "code");
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                /* renamed from: onSuccess  reason: avoid collision after fix types in other method */
                public void onSuccess2(@NotNull Map<String, Integer> data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* bridge */ /* synthetic */ void onSuccess(Map<String, ? extends Integer> map) {
                    onSuccess2((Map<String, Integer>) map);
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.p071im.service.RedBizService
    public void refreshMoney(@Nullable final NetModelCallback<FindMyWalletp> netModelCallback) {
        getMWalletModelService().findMyWallet(Transformer.getInstance().composeNoLoading(), new NetModelCallback<FindMyWalletp>() { // from class: com.seven.movie.im.app.service.RedBizServiceImpl$refreshMoney$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(code);
                }
            }

            public void onSuccess(@Nullable FindMyWalletp findMyWalletp) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(findMyWalletp);
                }
                EventBus.getDefault().post(findMyWalletp, EventBusHub.REFRESH_WALLET_BALANCE);
            }
        });
    }
}
