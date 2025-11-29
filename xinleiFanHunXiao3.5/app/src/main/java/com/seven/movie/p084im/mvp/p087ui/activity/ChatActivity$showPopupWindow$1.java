package com.seven.movie.p084im.mvp.p087ui.activity;

import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "", "onConfirm"}, m103k = 3, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.ui.activity.ChatActivity$showPopupWindow$1 */
/* loaded from: classes13.dex */
public final class ChatActivity$showPopupWindow$1 implements OnConfirm {
    public static final ChatActivity$showPopupWindow$1 INSTANCE = new ChatActivity$showPopupWindow$1();

    ChatActivity$showPopupWindow$1() {
    }

    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
    public final void onConfirm() {
        StartActivityUtils.promotionVIPBuy();
    }
}
