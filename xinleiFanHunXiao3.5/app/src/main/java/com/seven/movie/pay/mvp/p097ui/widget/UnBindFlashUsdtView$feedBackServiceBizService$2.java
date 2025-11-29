package com.seven.movie.pay.mvp.p097ui.widget;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.widget.UnBindFlashUsdtView$feedBackServiceBizService$2 */
/* loaded from: classes2.dex */
final class UnBindFlashUsdtView$feedBackServiceBizService$2 extends Lambda implements Function0<FeedBackServiceBizService> {
    public static final UnBindFlashUsdtView$feedBackServiceBizService$2 INSTANCE = new UnBindFlashUsdtView$feedBackServiceBizService$2();

    UnBindFlashUsdtView$feedBackServiceBizService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final FeedBackServiceBizService invoke() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ERVICE_MODEL_SERVICEIMPL)");
        return (FeedBackServiceBizService) convertServiceForUri;
    }
}
