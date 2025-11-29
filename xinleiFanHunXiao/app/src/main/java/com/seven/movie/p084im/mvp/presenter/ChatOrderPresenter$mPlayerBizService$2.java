package com.seven.movie.p084im.mvp.presenter;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.p069ad.service.PlayerBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m231d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "kotlin.jvm.PlatformType", "invoke"}, m230k = 3, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$mPlayerBizService$2 */
/* loaded from: classes13.dex */
final class ChatOrderPresenter$mPlayerBizService$2 extends Lambda implements Function0<PlayerBizService> {
    public static final ChatOrderPresenter$mPlayerBizService$2 INSTANCE = new ChatOrderPresenter$mPlayerBizService$2();

    ChatOrderPresenter$mPlayerBizService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final PlayerBizService invoke() {
        return (PlayerBizService) ARouterUtils.convertServiceForUri(RouterHub.PlayerComponent.PLAYER_BIZ_SERVICE);
    }
}
