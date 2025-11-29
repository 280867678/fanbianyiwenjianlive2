package com.seven.movie.lvideo.mvp.model.data;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
final class SVideoAdDataManager$adService$2 extends Lambda implements Function0<ADBizService> {
    public static final SVideoAdDataManager$adService$2 INSTANCE = new SVideoAdDataManager$adService$2();

    SVideoAdDataManager$adService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final ADBizService invoke() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_AD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…mponent.FETCH_AD_SERVICE)");
        return (ADBizService) convertServiceForUri;
    }
}
