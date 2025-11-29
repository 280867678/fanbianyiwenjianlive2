package com.seven.movie.p084im.app.service;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m231d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "kotlin.jvm.PlatformType", "invoke"}, m230k = 3, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.app.service.RedBizServiceImpl$mWalletModelService$2 */
/* loaded from: classes13.dex */
final class RedBizServiceImpl$mWalletModelService$2 extends Lambda implements Function0<WalletModelService> {
    public static final RedBizServiceImpl$mWalletModelService$2 INSTANCE = new RedBizServiceImpl$mWalletModelService$2();

    RedBizServiceImpl$mWalletModelService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final WalletModelService invoke() {
        return (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
    }
}
