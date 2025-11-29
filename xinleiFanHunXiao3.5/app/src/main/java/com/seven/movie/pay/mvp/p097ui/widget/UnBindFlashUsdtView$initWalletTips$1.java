package com.seven.movie.pay.mvp.p097ui.widget;

import android.view.View;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m104d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m103k = 3, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.widget.UnBindFlashUsdtView$initWalletTips$1 */
/* loaded from: classes2.dex */
final class UnBindFlashUsdtView$initWalletTips$1 implements View.OnClickListener {
    public static final UnBindFlashUsdtView$initWalletTips$1 INSTANCE = new UnBindFlashUsdtView$initWalletTips$1();

    UnBindFlashUsdtView$initWalletTips$1() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Utils.navigation(appManager.getTopActivity(), RouterHub.PAY_WITHDRAW_TUTORIALS);
    }
}
