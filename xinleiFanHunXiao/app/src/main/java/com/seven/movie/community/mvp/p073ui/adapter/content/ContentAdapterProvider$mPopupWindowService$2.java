package com.seven.movie.community.mvp.p073ui.adapter.content;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m231d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "kotlin.jvm.PlatformType", "invoke"}, m230k = 3, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.content.ContentAdapterProvider$mPopupWindowService$2 */
/* loaded from: classes11.dex */
final class ContentAdapterProvider$mPopupWindowService$2 extends Lambda implements Function0<PopupWindowService> {
    public static final ContentAdapterProvider$mPopupWindowService$2 INSTANCE = new ContentAdapterProvider$mPopupWindowService$2();

    ContentAdapterProvider$mPopupWindowService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final PopupWindowService invoke() {
        return (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    }
}
