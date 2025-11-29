package com.seven.movie.player.mvp.ui.widget.dialog;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.player.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class ClingCastConnectView$addDeviceList$1 implements Runnable {
    final /* synthetic */ List $clingDevices;
    final /* synthetic */ ClingCastConnectView this$0;

    ClingCastConnectView$addDeviceList$1(ClingCastConnectView clingCastConnectView, List list) {
        this.this$0 = clingCastConnectView;
        this.$clingDevices = list;
    }

    public final void run() {
        this.this$0.deviceList.clear();
        this.this$0.deviceList.addAll(this.$clingDevices);
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tvDeviceConnectTitle);
        Intrinsics.checkNotNullExpressionValue(textView, "tvDeviceConnectTitle");
        textView.setText("请选择投屏设备");
        LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R.id.llDeviceConnectWifiContainer);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llDeviceConnectWifiContainer");
        linearLayout.setVisibility(8);
        RecyclerView recyclerView = (RecyclerView) this.this$0._$_findCachedViewById(R.id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvDeviceConnect");
        recyclerView.setVisibility(0);
        ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.ivDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(imageView, "ivDeviceConnectScan");
        imageView.setVisibility(0);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.this$0._$_findCachedViewById(R.id.lavDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "lavDeviceConnectScan");
        lottieAnimationView.setVisibility(8);
        ((LottieAnimationView) this.this$0._$_findCachedViewById(R.id.lavDeviceConnectScan)).cancelAnimation();
        BaseQuickAdapter deviceAdapter = this.this$0.getDeviceAdapter();
        (deviceAdapter != null ? deviceAdapter.getData() : null).clear();
        deviceAdapter = this.this$0.getDeviceAdapter();
        if (deviceAdapter != null) {
            List data = deviceAdapter.getData();
            if (data != null) {
                data.addAll(this.this$0.deviceList);
            }
        }
        this.this$0.getDeviceAdapter().notifyDataSetChanged();
    }
}
