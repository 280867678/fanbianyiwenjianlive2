package com.seven.movie.search.mvp.presenter;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/lvideo/service/FileCacheService;", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
final class ApplyMovieSearchPresenter$fileCacheService$2 extends Lambda implements Function0<FileCacheService> {
    public static final ApplyMovieSearchPresenter$fileCacheService$2 INSTANCE = new ApplyMovieSearchPresenter$fileCacheService$2();

    ApplyMovieSearchPresenter$fileCacheService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final FileCacheService invoke() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.SearchComponent.SEARCH_LIKE_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…nent.SEARCH_LIKE_SERVICE)");
        return (FileCacheService) convertServiceForUri;
    }
}
