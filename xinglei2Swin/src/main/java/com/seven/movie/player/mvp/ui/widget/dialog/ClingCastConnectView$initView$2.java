package com.seven.movie.player.mvp.ui.widget.dialog;

import android.view.View;
import com.dlna.upnp.entity.ClingDevice;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter$HOnItemClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", "data", "Lcom/dlna/upnp/entity/ClingDevice;", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class ClingCastConnectView$initView$2<T> implements HLWBaseAdapter$HOnItemClickListener<ClingDevice> {
    final /* synthetic */ ClingCastConnectView this$0;

    ClingCastConnectView$initView$2(ClingCastConnectView clingCastConnectView) {
        this.this$0 = clingCastConnectView;
    }

    public final void onItemClick(View view, ClingDevice clingDevice) {
        view = this.this$0;
        Intrinsics.checkNotNullExpressionValue(clingDevice, "data");
        view.selectDevice(clingDevice);
    }
}
