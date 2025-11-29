package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.ChatUitls;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class DedicatedServiceView$initView$2 implements OnClickListener {
    final /* synthetic */ DedicatedServiceView this$0;

    DedicatedServiceView$initView$2(DedicatedServiceView dedicatedServiceView) {
        this.this$0 = dedicatedServiceView;
    }

    public final void onClick(View view) {
        view = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(view, "ChannelInfoMgr.getChannelInfo()");
        ChatUitls.setServiceShowPt(view.getRandomPrivilegePT(), this.this$0.getServiceType(), new OnClickListener() {
            public final void onClick(View view) {
                this.this$0.dismiss();
            }
        });
    }
}
