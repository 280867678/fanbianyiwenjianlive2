package com.seven.movie.pay.mvp.p097ui.widget;

import android.view.View;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m104d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m103k = 3, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.widget.WalletModelView$initView$1 */
/* loaded from: classes2.dex */
public final class WalletModelView$initView$1 implements View.OnClickListener {
    public static final WalletModelView$initView$1 INSTANCE = new WalletModelView$initView$1();

    WalletModelView$initView$1() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        ChatUitls.setServiceShowPt(channelInfo.getRandomPrivilegePT(), 3);
    }
}
