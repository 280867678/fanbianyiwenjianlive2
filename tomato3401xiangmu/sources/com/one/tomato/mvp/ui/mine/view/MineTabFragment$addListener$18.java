package com.one.tomato.mvp.ui.mine.view;

import android.view.View;
import com.one.tomato.entity.db.SystemParam;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MineTabFragment.kt */
/* loaded from: classes3.dex */
public final class MineTabFragment$addListener$18 implements View.OnClickListener {
    public static final MineTabFragment$addListener$18 INSTANCE = new MineTabFragment$addListener$18();

    MineTabFragment$addListener$18() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SystemParam systemParam = DBUtil.getSystemParam();
        Intrinsics.checkExpressionValueIsNotNull(systemParam, "DBUtil.getSystemParam()");
        AppUtil.startBrowseView(systemParam.getPotatoUrl());
    }
}
