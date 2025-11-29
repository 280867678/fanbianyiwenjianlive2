package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class FirstNotNetWorkView$initView$1 implements OnClickListener {
    final /* synthetic */ FirstNotNetWorkView this$0;

    FirstNotNetWorkView$initView$1(FirstNotNetWorkView firstNotNetWorkView) {
        this.this$0 = firstNotNetWorkView;
    }

    public final void onClick(View view) {
        view = this.this$0.getContext();
        ServiceTransfer instance = ServiceTransfer.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "ServiceTransfer.getInstance()");
        WebViewUtils.startNoParamsWebViewActivity(view, instance.getDownloadDomain(), "链接地址错误");
    }
}
