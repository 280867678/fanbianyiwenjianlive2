package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class BindFlashUsdtPresenter$mPayModelService$2 extends Lambda implements Function0<PayModelService> {
    public static final BindFlashUsdtPresenter$mPayModelService$2 INSTANCE = new BindFlashUsdtPresenter$mPayModelService$2();

    BindFlashUsdtPresenter$mPayModelService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final PayModelService invoke() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ponent.PAY_MODEL_SERVICE)");
        return (PayModelService) convertServiceForUri;
    }
}
