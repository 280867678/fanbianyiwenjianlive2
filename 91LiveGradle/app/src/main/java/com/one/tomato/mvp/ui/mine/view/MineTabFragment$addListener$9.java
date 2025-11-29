package com.one.tomato.mvp.ui.mine.view;

import android.view.View;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MineTabFragment.kt */
/* loaded from: classes3.dex */
public final class MineTabFragment$addListener$9 implements View.OnClickListener {
    public static final MineTabFragment$addListener$9 INSTANCE = new MineTabFragment$addListener$9();

    MineTabFragment$addListener$9() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AppUtil.startBrowseView(DBUtil.getSystemParam().potatoUrl);
    }
}
