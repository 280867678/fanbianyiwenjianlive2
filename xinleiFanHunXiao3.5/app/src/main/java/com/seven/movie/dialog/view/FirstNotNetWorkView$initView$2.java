package com.seven.movie.dialog.view;

import android.view.View;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m104d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
final class FirstNotNetWorkView$initView$2 implements View.OnClickListener {
    public static final FirstNotNetWorkView$initView$2 INSTANCE = new FirstNotNetWorkView$initView$2();

    FirstNotNetWorkView$initView$2() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ServiceTransfer instance = ServiceTransfer.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "ServiceTransfer.getInstance()");
        String pt = instance.getPt();
        ServiceTransfer instance2 = ServiceTransfer.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance2, "ServiceTransfer.getInstance()");
        ChatUitls.setShowDialog(pt, instance2.getPotatoDownloadUrl());
    }
}
