package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class FirstNotNetWorkView$initView$2 implements OnClickListener {
    public static final FirstNotNetWorkView$initView$2 INSTANCE = new FirstNotNetWorkView$initView$2();

    FirstNotNetWorkView$initView$2() {
    }

    public final void onClick(View view) {
        view = ServiceTransfer.getInstance();
        String str = "ServiceTransfer.getInstance()";
        Intrinsics.checkNotNullExpressionValue(view, str);
        view = view.getPt();
        ServiceTransfer instance = ServiceTransfer.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, str);
        ChatUitls.setShowDialog(view, instance.getPotatoDownloadUrl());
    }
}
