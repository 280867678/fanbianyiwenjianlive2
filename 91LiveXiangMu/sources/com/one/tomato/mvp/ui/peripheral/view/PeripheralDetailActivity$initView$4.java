package com.one.tomato.mvp.ui.peripheral.view;

import android.view.View;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PeripheralDetailActivity.kt */
/* loaded from: classes3.dex */
final class PeripheralDetailActivity$initView$4 implements View.OnClickListener {
    public static final PeripheralDetailActivity$initView$4 INSTANCE = new PeripheralDetailActivity$initView$4();

    PeripheralDetailActivity$initView$4() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StringBuilder sb = new StringBuilder();
        DomainServer instance = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
        sb.append(instance.getH5Url());
        sb.append("/author/LouFengRules");
        AppUtil.startBrowseView(sb.toString());
    }
}
