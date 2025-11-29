package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class AddressView$initView$5 implements OnClickListener {
    final /* synthetic */ AddressView this$0;

    AddressView$initView$5(AddressView addressView) {
        this.this$0 = addressView;
    }

    public final void onClick(View view) {
        view = AddressView.access$getCallBack$p(this.this$0);
        if (view != null) {
            view.getAddress(this.this$0.getProvince(), this.this$0.getCity(), this.this$0.getArea());
        }
        this.this$0.dismiss();
    }
}
