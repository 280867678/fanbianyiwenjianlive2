package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.view.View;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipRightActivity$initVipExplain$1 */
/* compiled from: VipRightActivity.kt */
public final class VipRightActivity$initVipExplain$1 implements View.OnClickListener {
    public static final VipRightActivity$initVipExplain$1 INSTANCE = new VipRightActivity$initVipExplain$1();

    VipRightActivity$initVipExplain$1() {
    }

    public final void onClick(View view) {
        AppUtil.startBrowseView(DBUtil.getSystemParam().potatoUrl);
    }
}
