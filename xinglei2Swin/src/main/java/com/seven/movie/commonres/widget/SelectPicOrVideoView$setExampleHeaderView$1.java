package com.seven.movie.commonres.widget;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class SelectPicOrVideoView$setExampleHeaderView$1 implements OnClickListener {
    final /* synthetic */ ObjectRef $img;

    SelectPicOrVideoView$setExampleHeaderView$1(ObjectRef objectRef) {
        this.$img = objectRef;
    }

    public final void onClick(View view) {
        PopupWindowService popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        popupWindowService.imageViewerPopupView(appManager.getTopActivity(), (ImageView) this.$img.element, "file:///android_asset/fb_rchg_example.png");
    }
}
