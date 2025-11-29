package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "kotlin.jvm.PlatformType", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class OneDollarDatingPresenter$communityModelService$2 extends Lambda implements Function0<CommunityModelService> {
    public static final OneDollarDatingPresenter$communityModelService$2 INSTANCE = new OneDollarDatingPresenter$communityModelService$2();

    OneDollarDatingPresenter$communityModelService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final CommunityModelService invoke() {
        return (CommunityModelService) ARouterUtils.convertServiceForUri(RouterHub.CommunityComponent.COMMUNITY_MODEL_SERVICE);
    }
}
