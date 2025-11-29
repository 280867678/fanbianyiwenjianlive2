package com.seven.movie.uploadfilm.mvp.p111ui.activity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m231d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m230k = 3, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.uploadfilm.mvp.ui.activity.UploadTipsPcActivity$initWidget$1 */
/* loaded from: classes5.dex */
final class UploadTipsPcActivity$initWidget$1 implements View.OnClickListener {
    public static final UploadTipsPcActivity$initWidget$1 INSTANCE = new UploadTipsPcActivity$initWidget$1();

    UploadTipsPcActivity$initWidget$1() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        Bundle bundle = new Bundle();
        String[] strArr = PermissionUtil.CAMERA;
        Utils.navigation(topActivity, RouterHub.USER_SCAN_LOGIN, bundle, (String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
