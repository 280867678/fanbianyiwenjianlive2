package com.one.tomato.mvp.p080ui.mine.view;

import android.view.View;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$9 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$addListener$9 implements View.OnClickListener {
    public static final MineTabFragment$addListener$9 INSTANCE = new MineTabFragment$addListener$9();

    MineTabFragment$addListener$9() {
    }

    public final void onClick(View view) {
        AppUtil.startBrowseView(DBUtil.getSystemParam().potatoUrl);
    }
}
